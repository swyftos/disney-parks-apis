package com.assaabloy.mobilekeys.api.tsm;

import com.assaabloy.mobilekeys.api.internal.f.j;
import com.assaabloy.mobilekeys.common.tools.HexUtils;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SetupAkeKeyUnprotected extends SetupAkeKey {
    public SetupAkeKeyUnprotected(byte[] bArr) {
        super(bArr, j.a.a);
    }

    public SetupAkeKeyUnprotected(String str) {
        this(HexUtils.toBytes(str));
    }
}
