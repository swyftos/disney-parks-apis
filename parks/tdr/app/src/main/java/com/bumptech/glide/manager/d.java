package com.bumptech.glide.manager;

import android.content.Context;

/* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b.a f16000b;

    d(Context context, b.a aVar) {
        this.f15999a = context.getApplicationContext();
        this.f16000b = aVar;
    }

    private void b() {
        q.a(this.f15999a).d(this.f16000b);
    }

    private void f() {
        q.a(this.f15999a).e(this.f16000b);
    }

    @Override // com.bumptech.glide.manager.k
    public void o() {
        b();
    }

    @Override // com.bumptech.glide.manager.k
    public void w() {
        f();
    }

    @Override // com.bumptech.glide.manager.k
    public void r() {
    }
}
