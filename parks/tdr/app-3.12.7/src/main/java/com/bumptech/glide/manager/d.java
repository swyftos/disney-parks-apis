package com.bumptech.glide.manager;

import android.content.Context;

/* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b.a f25478b;

    d(Context context, b.a aVar) {
        this.f25477a = context.getApplicationContext();
        this.f25478b = aVar;
    }

    private void b() {
        q.a(this.f25477a).d(this.f25478b);
    }

    private void d() {
        q.a(this.f25477a).e(this.f25478b);
    }

    @Override // com.bumptech.glide.manager.k
    public void o() {
        b();
    }

    @Override // com.bumptech.glide.manager.k
    public void w() {
        d();
    }

    @Override // com.bumptech.glide.manager.k
    public void r() {
    }
}
