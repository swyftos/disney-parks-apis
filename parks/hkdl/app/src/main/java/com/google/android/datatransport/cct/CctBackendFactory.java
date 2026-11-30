package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import n90.h;
import n90.m;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Keep
public class CctBackendFactory implements n90.d {
    @Override // n90.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
