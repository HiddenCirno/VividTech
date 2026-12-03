package com.vividtech.common.data.machines.structure;

import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;

import static com.gregtechceu.gtceu.api.pattern.util.RelativeDirection.*;

public class SuperenergyMatterReassemblerStructure {

    /**
     * 结构来自导出图，控制器占位符为激光蚀刻工厂（导出图中的 E），这里替换成 ~。
     * 使用 (FRONT, UP, RIGHT) 轴序让控制器位于结构外侧，正面朝外。
     */
    public static final FactoryBlockPattern SUPERENERGY_MATTER_REASSEMBLER = FactoryBlockPattern
            .start(FRONT, UP, RIGHT)
            .aisle(" AAAAA ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " AAAAA ")
            .aisle("AAAAAAA", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "AAAAAAA")
            .aisle("AAAAAAA", "B CCC B", "B     B", "B CCC B", "B     B", "B     B", "B  D  B", "B DBD B", "B  D  B", "B     B", "B     B", "B CCC B", "B     B", "B CCC B", "AAAAAAA")
            .aisle("AAAAAA~", "B CFC B", "B  F  B", "B CFC B", "B  F  B", "B     B", "B DBD B", "B BBB B", "B DBD B", "B     B", "B  F  B", "B CFC B", "B  F  B", "B CFC B", "AAAAAAA")
            .aisle("AAAAAAA", "B CCC B", "B     B", "B CCC B", "B     B", "B     B", "B  D  B", "B DBD B", "B  D  B", "B     B", "B     B", "B CCC B", "B     B", "B CCC B", "AAAAAAA")
            .aisle("AAAAAAA", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "B     B", "AAAAAAA")
            .aisle(" AAAAA ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " BBBBB ", " AAAAA ");
}
