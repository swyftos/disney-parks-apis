package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
abstract class a<T> {
    final v a;
    final b0 b;
    final WeakReference<T> c;
    final boolean d;
    final int e;
    final int f;
    final int g;
    final Drawable h;
    final String i;
    final Object j;
    boolean k;
    boolean l;

    /* JADX INFO: renamed from: com.squareup.picasso.a$a, reason: collision with other inner class name */
    static class C0010a<M> extends WeakReference<M> {
        final a a;

        C0010a(a aVar, M m, ReferenceQueue<? super M> referenceQueue) {
            super(m, referenceQueue);
            this.a = aVar;
        }
    }

    a(v vVar, T t, b0 b0Var, int i, int i2, int i3, Drawable drawable, String str, Object obj, boolean z) {
        this.a = vVar;
        this.b = b0Var;
        this.c = t == null ? null : new C0010a(this, t, vVar.j);
        this.e = i;
        this.f = i2;
        this.d = z;
        this.g = i3;
        this.h = drawable;
        this.i = str;
        this.j = obj == null ? this : obj;
    }

    void a() {
        this.l = true;
    }

    abstract void b(Bitmap bitmap, v.e eVar);

    abstract void c(Exception exc);

    String d() {
        return this.i;
    }

    int e() {
        return this.e;
    }

    int f() {
        return this.f;
    }

    v g() {
        return this.a;
    }

    v.f h() {
        return this.b.t;
    }

    b0 i() {
        return this.b;
    }

    Object j() {
        return this.j;
    }

    T k() {
        WeakReference<T> weakReference = this.c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    boolean l() {
        return this.l;
    }

    boolean m() {
        return this.k;
    }
}
