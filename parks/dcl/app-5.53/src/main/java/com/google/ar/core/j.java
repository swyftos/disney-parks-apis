package com.google.ar.core;

import java.util.function.Consumer;

/* JADX INFO: compiled from: ArCoreApkImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class j implements h {
    final /* synthetic */ Consumer a;
    final /* synthetic */ k b;

    j(k kVar, Consumer consumer) {
        this.a = consumer;
        this.b = kVar;
    }

    @Override // com.google.ar.core.h
    public final void a(ArCoreApk.Availability availability) {
        this.b.e().post(new al(this.a, availability, 1));
    }
}
