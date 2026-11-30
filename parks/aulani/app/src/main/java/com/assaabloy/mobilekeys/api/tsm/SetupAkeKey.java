package com.assaabloy.mobilekeys.api.tsm;

import com.assaabloy.mobilekeys.common.tools.HexUtils;
import νεββρλνλοϕγώγθθ.ήήήήςήή;
import νεββρλνλοϕγώγθθ.ψϕϕψψϕψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public abstract class SetupAkeKey extends ήήήήςήή {
    SetupAkeKey(String str, ψϕϕψψϕψ.ψψψϕψϕψ r2) {
        this(HexUtils.toBytes(str), r2);
    }

    SetupAkeKey(byte[] bArr, ψϕϕψψϕψ.ψψψϕψϕψ r2) {
        super(bArr, r2);
    }
}
