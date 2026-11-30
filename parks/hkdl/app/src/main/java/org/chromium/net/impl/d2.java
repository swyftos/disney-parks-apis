package org.chromium.net.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class d2 extends org.chromium.net.f0.a {
    private final org.chromium.net.f0.a b;

    public d2(org.chromium.net.f0.a aVar) {
        super(aVar.a());
        this.b = aVar;
    }

    @Override // org.chromium.net.f0.a
    public Executor a() {
        return this.b.a();
    }

    @Override // org.chromium.net.f0.a
    public void b(org.chromium.net.f0 f0Var) {
        this.b.b(f0Var);
    }
}
