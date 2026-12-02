package com.beanblaster.command;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BlasterCommandTest {
    @Test
    void documentedCommandsParseAndOldNameIsUnclaimed() {
        var dispatcher = new CommandDispatcher<FabricClientCommandSource>();
        BlasterCommand.registerCommands(dispatcher);
        assertNull(dispatcher.getRoot().getChild("blaster"));
        for (String name : new String[]{"bb", "beanblaster"}) {
            assertNotNull(dispatcher.getRoot().getChild(name).getCommand());
            for (String args : new String[]{"setup", "help", "1250 -840", "-30000000 30000000"}) {
                var parsed = dispatcher.parse(name + " " + args, null);
                assertFalse(parsed.getReader().canRead(), name + " " + args);
                assertTrue(parsed.getExceptions().isEmpty());
            }
            for (String args : new String[]{"30000001 0", "0 -30000001", "nope 0"}) {
                var parsed = dispatcher.parse(name + " " + args, null);
                assertTrue(parsed.getReader().canRead());
                assertFalse(parsed.getExceptions().isEmpty());
            }
        }
    }
}
