package com.baidu.mshield.x6.f.m;

import android.annotation.TargetApi;
import com.baidu.mshield.x6.f.f;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@TargetApi(9)
public abstract class a implements d<a> {
    public int a;

    public a() {
        this(5);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(a aVar) {
        try {
            return aVar.a - this.a;
        } catch (Throwable th2) {
            f.b(th2);
            return 0;
        }
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    public a(int i) {
        this.a = i;
    }
}
