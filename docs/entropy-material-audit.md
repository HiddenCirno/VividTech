# 天熵逆变仪 · 熵变操控材料审计

数据来源：GTCEu 1.4.4 与 GTLCore 的 Material.Builder，以及整合包 `kubejs/probe/generated/globals.d.ts` 中的实际物品/流体 ID。MOLTEN 以实际 `molten_*_bucket` 为准。

## 汇总

- 熔融材料（MOLTEN）：**95**
  - 有锭：94
  - 有板：76
  - 有球/round：5
- 等离子材料（PLASMA）：**34**
  - 有常规流体输出：28
  - 有锭：19
  - 有板：20
  - 有球/round：3

## 熔融材料例外

- 无锭：`calcium_salts`
- 无板：`artherium_sn`, `calcium_salts`, `energetic_alloy`, `fall_king`, `indalloy_140`, `lumiium`, `magnesium_diboride`, `manganese_phosphide`, `mercury_barium_calcium_cuprate`, `periodicium`, `rareearth`, `rtm_alloy`, `samarium_iron_arsenic_oxide`, `tairitsu`, `tantalloy_61`, `transition`, `uranium_triplatinum`, `vibrant_alloy`, `woods_glass`

## 等离子材料

| 材料 | 等离子体 | 常规输出 | 锭 | 板 | 球 |
|---|---|---|---|---|---|
| `actinium_superhydride` | `gtceu:actinium_superhydride_plasma` | — | — | — | — |
| `adamantium` | `gtceu:adamantium_plasma` | LIQUID: `gtceu:adamantium` | `gtceu:adamantium_ingot` | `gtceu:adamantium_plate` | — |
| `argon` | `gtceu:argon_plasma` | GAS: `gtceu:argon` | — | — | — |
| `astraltitanium` | `gtceu:astraltitanium_plasma` | LIQUID: `gtceu:astraltitanium` | `gtceu:astraltitanium_ingot` | `gtceu:astraltitanium_plate` | — |
| `celestialtungsten` | `gtceu:celestialtungsten_plasma` | LIQUID: `gtceu:celestialtungsten` | `gtceu:celestialtungsten_ingot` | `gtceu:celestialtungsten_plate` | — |
| `chaos` | `gtceu:chaos_plasma` | LIQUID: `gtceu:chaos` | `gtceu:chaos_ingot` | `gtceu:chaos_plate` | — |
| `cosmic_mesh` | `gtceu:cosmic_mesh_plasma` | LIQUID: `gtceu:liquid_cosmic_mesh` | — | — | — |
| `crystalmatrix` | `gtceu:crystalmatrix_plasma` | LIQUID: `gtceu:crystalmatrix` | `gtceu:crystalmatrix_ingot` | `gtceu:crystalmatrix_plate` | — |
| `degenerate_rhenium` | `gtceu:degenerate_rhenium_plasma` | LIQUID: `gtceu:liquid_degenerate_rhenium` | — | `gtceu:degenerate_rhenium_plate` | — |
| `dense_neutron` | `gtceu:dense_neutron_plasma` | — | — | — | — |
| `draconiumawakened` | `gtceu:draconiumawakened_plasma` | LIQUID: `gtceu:draconiumawakened` | `gtceu:draconiumawakened_ingot` | `gtceu:draconiumawakened_plate` | — |
| `echoite` | `gtceu:echoite_plasma` | LIQUID: `gtceu:echoite` | `gtceu:echoite_ingot` | `gtceu:echoite_plate` | — |
| `enderium` | `gtceu:enderium_plasma` | LIQUID: `gtceu:enderium` | `gtceu:enderium_ingot` | `gtceu:enderium_plate` | — |
| `flyb` | `gtceu:flyb_plasma` | — | — | — | — |
| `heavy_quark_degenerate_matter` | `gtceu:heavy_quark_degenerate_matter_plasma` | LIQUID: `gtceu:heavy_quark_degenerate_matter` | `gtceu:heavy_quark_degenerate_matter_ingot` | `gtceu:heavy_quark_degenerate_matter_plate` | — |
| `helium` | `gtceu:helium_plasma` | GAS: `gtceu:helium` | — | — | — |
| `high_energy_quark_gluon` | `gtceu:high_energy_quark_gluon_plasma` | — | — | — | — |
| `infuscolium` | `gtceu:infuscolium_plasma` | LIQUID: `gtceu:infuscolium` | `gtceu:infuscolium_ingot` | `gtceu:infuscolium_plate` | `gtceu:infuscolium_round` |
| `iron` | `gtceu:iron_plasma` | LIQUID: `gtceu:iron` | `minecraft:iron_ingot` | `gtceu:iron_plate` | `gtceu:iron_round` |
| `legendarium` | `gtceu:legendarium_plasma` | LIQUID: `gtceu:legendarium` | `gtceu:legendarium_ingot` | `gtceu:legendarium_plate` | — |
| `metastable_hassium` | `gtceu:metastable_hassium_plasma` | LIQUID: `gtceu:liquid_metastable_hassium` | — | — | — |
| `mithril` | `gtceu:mithril_plasma` | LIQUID: `gtceu:mithril` | `gtceu:mithril_ingot` | `gtceu:mithril_plate` | — |
| `nickel` | `gtceu:nickel_plasma` | LIQUID: `gtceu:nickel` | `gtceu:nickel_ingot` | `gtceu:nickel_plate` | — |
| `nitrogen` | `gtceu:nitrogen_plasma` | GAS: `gtceu:nitrogen` | — | — | — |
| `orichalcum` | `gtceu:orichalcum_plasma` | LIQUID: `gtceu:orichalcum` | `gtceu:orichalcum_ingot` | `gtceu:orichalcum_plate` | `gtceu:orichalcum_round` |
| `oxygen` | `gtceu:oxygen_plasma` | GAS: `gtceu:oxygen` | — | — | — |
| `quantumchromodynamically_confined_matter` | `gtceu:quantumchromodynamically_confined_matter_plasma` | LIQUID: `gtceu:quantumchromodynamically_confined_matter` | `gtceu:quantumchromodynamically_confined_matter_ingot` | `gtceu:quantumchromodynamically_confined_matter_plate` | — |
| `quark_gluon` | `gtceu:quark_gluon_plasma` | — | — | — | — |
| `quasifissioning` | `gtceu:quasifissioning_plasma` | LIQUID: `gtceu:liquid_quasifissioning` | — | — | — |
| `raw_star_matter` | `gtceu:raw_star_matter_plasma` | — | — | — | — |
| `silver` | `gtceu:silver_plasma` | LIQUID: `gtceu:silver` | `gtceu:silver_ingot` | `gtceu:silver_plate` | — |
| `starmetal` | `gtceu:starmetal_plasma` | LIQUID: `gtceu:starmetal` | `gtceu:starmetal_ingot` | `gtceu:starmetal_plate` | — |
| `taranium_rich_liquid_helium_4` | `gtceu:taranium_rich_liquid_helium_4_plasma` | LIQUID: `gtceu:taranium_rich_liquid_helium_4` | — | — | — |
| `vibranium` | `gtceu:vibranium_plasma` | LIQUID: `gtceu:vibranium` | `gtceu:vibranium_ingot` | `gtceu:vibranium_plate` | — |

## 特殊项

- 无常规流体的等离子体（只保留原特殊配方或跳过）：`actinium_superhydride`, `dense_neutron`, `flyb`, `high_energy_quark_gluon`, `quark_gluon`, `raw_star_matter`
- 只有板、没有锭的等离子材料：简并态铼（`degenerate_rhenium`）。
- 需要额外物品/容器的原配方：中子素球、量子色动力学防护层、各类等离子体容器配方，不纳入通用批量生成。
- 原等离子冷凝配方对高温金属输出 `hot_*_ingot`；熵变操控按你的要求直接输出冷锭。

## 生成规则建议

- 电路 1：`MOLTEN 144mB → 常规流体 144mB`
- 电路 2：`MOLTEN + 形状力场 → 冷固态`
- 电路 3：`PLASMA 144mB → 常规流体 144mB`
- 电路 4：`PLASMA + 形状力场 → 冷固态`
- 固态输入量按 `TagPrefix` 的 material amount 计算：锭/板 144mB，球/round 16mB。
- 力场模具全部 `notConsumable`。

## 前置物品

现有 `kubejs:ingot_field_shape`、`kubejs:ball_field_shape`；需要新增：

```text
kubejs:plate_field_shape
  texture: gtceu:item/plate_casting_mold
  unstackable
```

装配机配方：

```text
2x polyphenylene_sulfide_plate
2x polybenzimidazole_plate
1x uv_field_generator
1x plate_casting_mold
→ 1x kubejs:plate_field_shape
EUt 30720, 200t
```

## 预计配方量（第一版：锭/板，不含球）

- 熔融→液态：95
- 熔融→锭：94
- 熔融→板：76
- 等离子→常规流体：28
- 等离子→锭：19
- 等离子→板：20

球/round 为可选项：熔融材料 5 个、等离子材料 3 个。
