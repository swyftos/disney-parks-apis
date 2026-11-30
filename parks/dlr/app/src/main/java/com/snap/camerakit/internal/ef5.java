package com.snap.camerakit.internal;

import java.util.HashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ef5 implements Runnable {
    public final /* synthetic */ sv0 a;
    public final /* synthetic */ HashSet b;

    public ef5(sv0 sv0Var, HashSet hashSet) {
        this.a = sv0Var;
        this.b = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.e.a(new h55(this.b));
    }
}
