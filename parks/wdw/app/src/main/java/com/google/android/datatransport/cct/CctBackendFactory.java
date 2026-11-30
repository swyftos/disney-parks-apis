package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import ea0.h;
import ea0.m;

/* JADX INFO: loaded from: classes30.dex */
@Keep
public class CctBackendFactory implements ea0.d {
    @Override // ea0.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
