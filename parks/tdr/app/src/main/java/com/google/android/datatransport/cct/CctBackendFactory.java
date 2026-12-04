package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import j4.h;
import j4.m;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Keep
public class CctBackendFactory implements j4.d {
    @Override // j4.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
