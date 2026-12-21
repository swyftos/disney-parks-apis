package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import p110i4.h;
import p110i4.m;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
public class CctBackendFactory implements p110i4.d {
    @Override // p110i4.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
