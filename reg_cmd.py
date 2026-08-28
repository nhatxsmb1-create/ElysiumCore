import re

with open(r'src/main/java/dev/elysium/core/ElysiumCore.java', 'r', encoding='utf-8') as f:
    text = f.read()

import_cmd = 'import dev.elysium.core.command.MetaCommand;\n'
if 'MetaCommand' not in text:
    text = text.replace('import org.bukkit.plugin.java.JavaPlugin;', 'import org.bukkit.plugin.java.JavaPlugin;\n' + import_cmd)

reg_cmd = '''        getCommand("elysium").setExecutor(new ElysiumCommand(this));
        getCommand("meta").setExecutor(new MetaCommand(this));'''
text = text.replace('        getCommand("elysium").setExecutor(new ElysiumCommand(this));', reg_cmd)

with open(r'src/main/java/dev/elysium/core/ElysiumCore.java', 'w', encoding='utf-8') as f:
    f.write(text)

print("Registered MetaCommand in ElysiumCore!")