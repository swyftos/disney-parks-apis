package com.google.ar.core;

import java.util.function.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
final class a0 implements y {
    final /* synthetic */ Consumer a;
    final /* synthetic */ b0 b;

    a0(b0 b0Var, Consumer consumer) {
        this.a = consumer;
        this.b = b0Var;
    }

    @Override // com.google.ar.core.y
    public final void a(ArCoreApk.Availability availability) {
        this.b.e().post(new m(this.a, availability, 1));
    }
}
