package com.vividtech.common.data.machines.structure;

import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;

public class PrecisionPhotonManipulatorStructure {

    /** 控制器位于正面底层的唯一开口处；切片顺序使结构向控制器背面展开。 */
    public static final FactoryBlockPattern PRECISION_PHOTON_MANIPULATOR = FactoryBlockPattern.start()
            .aisle("AAAAAAAAAAA", "ACCCCCCCCCA", "ACCCCCCCCCA", "ACCCCCCCCCA", "AAAAAAAAAAA", "           ")
            .aisle("ADDDDDDDDDA", "A E  E  E A", "A E EFE E A", "A E  E  E A", "ADDDDDDDDDA", "AAAAAAAAAAA")
            .aisle("ADDDDDDDDDA", "A   EFE   A", "AGGGFFFGGGA", "A   EFE   A", "ADDDDDDDDDA", "AAAAAAAAAAA")
            .aisle("ADDDDDDDDDA", "A E  E  E A", "A E EFE E A", "A E  E  E A", "ADDDDDDDDDA", "AAAAAAAAAAA")
            .aisle("AAAAA~AAAAA", "ACCCCCCCCCA", "ACCCCCCCCCA", "ACCCCCCCCCA", "AAAAAAAAAAA", "           ");
}
