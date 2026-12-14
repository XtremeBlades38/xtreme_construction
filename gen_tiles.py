import json, os

MOD = "xtreme_construction"
COLORS = ["white","orange","magenta","light_blue","yellow","lime","pink","gray",
          "light_gray","cyan","purple","blue","brown","green","red","black"]

assets = f"common/src/main/resources/assets/{MOD}"
data = f"common/src/main/resources/data/{MOD}"

def write(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w") as f:
        json.dump(obj, f, indent=2)

tag_values, lang = [], []
for c in COLORS:
    name = f"{c}_tiles"
    write(f"{assets}/blockstates/{name}.json",
          {"variants": {"": {"model": f"{MOD}:block/{name}"}}})
    write(f"{assets}/models/block/{name}.json",
          {"parent": "minecraft:block/cube_all",
           "textures": {"all": f"{MOD}:block/{name}"}})
    write(f"{assets}/models/item/{name}.json",
          {"parent": f"{MOD}:block/{name}"})
    write(f"{data}/loot_tables/blocks/{name}.json",
          {"type": "minecraft:block",
           "pools": [{"rolls": 1.0, "bonus_rolls": 0.0,
                      "entries": [{"type": "minecraft:item", "name": f"{MOD}:{name}"}],
                      "conditions": [{"condition": "minecraft:survives_explosion"}]}]})
    tag_values.append(f"{MOD}:{name}")
    lang.append(f'"block.{MOD}.{name}": "{c.replace("_", " ").title()} Tiles",')

print("Paste into pickaxe.json values:")
print(json.dumps(tag_values, indent=2))
print("Paste into needs_stone_tool.json values:")
print(json.dumps(tag_values, indent=2))
print("\nPaste into en_us.json:")
print("\n".join(lang))