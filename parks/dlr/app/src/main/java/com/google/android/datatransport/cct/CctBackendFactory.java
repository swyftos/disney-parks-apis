package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import w80.h;
import w80.m;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Keep
public class CctBackendFactory implements w80.d {
    @Override // w80.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
