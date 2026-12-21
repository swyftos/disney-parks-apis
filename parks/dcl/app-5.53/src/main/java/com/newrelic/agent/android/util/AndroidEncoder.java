package com.newrelic.agent.android.util;

import android.util.Base64;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class AndroidEncoder implements Encoder {
    @Override // com.newrelic.agent.android.util.Encoder
    public String encode(byte[] bArr) {
        return Base64.encodeToString(bArr, 0);
    }

    @Override // com.newrelic.agent.android.util.Encoder
    public String encodeNoWrap(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }
}
