package com.baidu.mshield.x0.d.h;

import android.annotation.TargetApi;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@TargetApi(9)
public abstract class b implements a<b> {
    public int a;

    public b() {
        this(5);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        try {
            return bVar.a - this.a;
        } catch (Throwable th2) {
            com.baidu.mshield.x0.d.d.a(th2);
            return 0;
        }
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    public b(int i) {
        this.a = i;
    }
}
