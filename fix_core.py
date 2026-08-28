import re

with open(r'src/main/java/dev/elysium/core/ElysiumCore.java', 'r', encoding='utf-8') as f:
    text = f.read()

# Fields
text = re.sub(r'(    private SeasonManager\s+seasonManager;)', r'\1\n    private MetaManager metaManager;', text)

# Init
text = re.sub(r'(        seasonManager\s*=\s*new SeasonManager\(this\);)', r'\1\n        metaManager = new MetaManager(this);', text)

# Getter
text = re.sub(r'(    public SeasonManager\s+getSeasonManager\(\)\s*\{ return seasonManager; \})', r'\1\n    public MetaManager getMetaManager() { return metaManager; }', text)

with open(r'src/main/java/dev/elysium/core/ElysiumCore.java', 'w', encoding='utf-8') as f:
    f.write(text)

print("Injected MetaManager properly!")