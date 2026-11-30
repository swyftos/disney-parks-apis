package com.baidu.location.b;

import android.os.Bundle;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f11331a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static h f11332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11333c = -1;

    public static h a() {
        h hVar;
        synchronized (f11331a) {
            try {
                if (f11332b == null) {
                    f11332b = new h();
                }
                hVar = f11332b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public void a(int i6, int i7, String str) {
        if (i7 != this.f11333c) {
            this.f11333c = i7;
            Bundle bundle = new Bundle();
            bundle.putInt("loctype", i6);
            bundle.putInt("diagtype", i7);
            bundle.putByteArray("diagmessage", str.getBytes());
            d.a().a(bundle, 303);
        }
    }
}
