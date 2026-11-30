package com.google.ar.core;

import java.util.function.Consumer;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class z implements x {
    final /* synthetic */ Consumer a;
    final /* synthetic */ a0 b;

    z(a0 a0Var, Consumer consumer) {
        this.a = consumer;
        this.b = a0Var;
    }

    @Override // com.google.ar.core.x
    public final void a(ArCoreApk.Availability availability) {
        this.b.e().post(new m(this.a, availability, 1));
    }
}
