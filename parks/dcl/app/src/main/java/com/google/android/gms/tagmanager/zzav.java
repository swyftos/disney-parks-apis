package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes5.dex */
final class zzav implements Runnable {
    private final /* synthetic */ zzat zzagd;
    private final /* synthetic */ zzaq zzage;

    zzav(zzat zzatVar, zzaq zzaqVar) {
        this.zzagd = zzatVar;
        this.zzage = zzaqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzage.zzc(this.zzagd.zzht());
    }
}
