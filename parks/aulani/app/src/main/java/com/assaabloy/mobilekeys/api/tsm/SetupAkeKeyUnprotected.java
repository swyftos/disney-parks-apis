package com.assaabloy.mobilekeys.api.tsm;

import com.assaabloy.mobilekeys.common.tools.HexUtils;
import νεββρλνλοϕγώγθθ.ψϕϕψψϕψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class SetupAkeKeyUnprotected extends SetupAkeKey {
    public SetupAkeKeyUnprotected(String str) {
        this(HexUtils.toBytes(str));
    }

    public SetupAkeKeyUnprotected(byte[] bArr) {
        super(bArr, ψϕϕψψϕψ.ψψψϕψϕψ.Ѳ0472Ѳ04720472ѲѲ);
    }
}
