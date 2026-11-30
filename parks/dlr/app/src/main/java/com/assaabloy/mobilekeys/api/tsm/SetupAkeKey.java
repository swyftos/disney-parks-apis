package com.assaabloy.mobilekeys.api.tsm;

import com.assaabloy.mobilekeys.api.internal.r.j;
import com.assaabloy.mobilekeys.common.tools.HexUtils;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class SetupAkeKey extends j {
    SetupAkeKey(byte[] bArr, com.assaabloy.mobilekeys.api.internal.f.j.a aVar) {
        super(bArr, aVar);
    }

    SetupAkeKey(String str, com.assaabloy.mobilekeys.api.internal.f.j.a aVar) {
        this(HexUtils.toBytes(str), aVar);
    }
}
