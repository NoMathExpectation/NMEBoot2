package NoMathExpectation.NMEBoot.command.impl.command.admin

import NoMathExpectation.NMEBoot.command.impl.AnyExecuteContext
import NoMathExpectation.NMEBoot.command.impl.requiresPermission
import NoMathExpectation.NMEBoot.command.parser.node.*

suspend fun LiteralSelectionCommandNode<AnyExecuteContext>.commandSudo(root: CommandNode<AnyExecuteContext>) =
    literal("sudo")
        .requiresPermission("command.admin.sudo")
        .forkWithSource {
            listOf(it.copy(bypassPermission = true, requiresCommandPrefix = false, bypassCooldown = true))
        }.forward(root, "提权执行指令")