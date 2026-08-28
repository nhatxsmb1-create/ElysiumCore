import re

with open(r'src/main/java/dev/elysium/core/ElysiumCore.java', 'r', encoding='utf-8') as f:
    text = f.read()

imports = 'import dev.elysium.core.meta.MetaManager;\n'
if 'MetaManager' not in text:
    text = text.replace('import org.bukkit.plugin.java.JavaPlugin;', 'import org.bukkit.plugin.java.JavaPlugin;\n' + imports)

fields = '''    private SeasonManager seasonManager;
    private MetaManager metaManager;'''
text = text.replace('    private SeasonManager seasonManager;', fields)

init = '''        seasonManager = new SeasonManager(this);
        metaManager = new MetaManager(this);'''
text = text.replace('        seasonManager = new SeasonManager(this);', init)

getters = '''    public SeasonManager getSeasonManager() { return seasonManager; }
    public MetaManager getMetaManager() { return metaManager; }'''
text = text.replace('    public SeasonManager getSeasonManager() { return seasonManager; }', getters)

with open(r'src/main/java/dev/elysium/core/ElysiumCore.java', 'w', encoding='utf-8') as f:
    f.write(text)

with open(r'src/main/java/dev/elysium/core/api/CoreAPI.java', 'r', encoding='utf-8') as f:
    api = f.read()

api_methods = '''    // ── Season ────────────────────────────────────────────────────────────────
    public static int    getCurrentSeason() { return core.getSeasonManager().getCurrentSeason(); }
    public static String getSeasonName()    { return core.getSeasonManager().getSeasonName(); }

    // ── Meta Rotation ─────────────────────────────────────────────────────────
    public static String getMetaSeasonName() { return core.getMetaManager().getCurrentSeason(); }
    public static double getMetaMultiplier(String key) { return core.getMetaManager().getMultiplier(key); }
    public static java.util.Map<String, Double> getAllMetaMultipliers() { return core.getMetaManager().getAllMultipliers(); }'''

api = api.replace('    // ── Season ────────────────────────────────────────────────────────────────\n    public static int    getCurrentSeason() { return core.getSeasonManager().getCurrentSeason(); }\n    public static String getSeasonName()    { return core.getSeasonManager().getSeasonName(); }', api_methods)

with open(r'src/main/java/dev/elysium/core/api/CoreAPI.java', 'w', encoding='utf-8') as f:
    f.write(api)

print("MetaManager added to ElysiumCore and CoreAPI!")