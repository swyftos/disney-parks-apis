package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0872c {
    private C0864b a;
    private C0864b b;
    private final List c;

    public C0872c() {
        this.a = new C0864b("", 0L, null);
        this.b = new C0864b("", 0L, null);
        this.c = new ArrayList();
    }

    public final C0864b a() {
        return this.a;
    }

    public final C0864b b() {
        return this.b;
    }

    public final List c() {
        return this.c;
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        C0872c c0872c = new C0872c(this.a.clone());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            c0872c.c.add(((C0864b) it.next()).clone());
        }
        return c0872c;
    }

    public final void d(C0864b c0864b) {
        this.a = c0864b;
        this.b = c0864b.clone();
        this.c.clear();
    }

    public final void e(String str, long j, Map map) {
        this.c.add(new C0864b(str, j, map));
    }

    public final void f(C0864b c0864b) {
        this.b = c0864b;
    }

    public C0872c(C0864b c0864b) {
        this.a = c0864b;
        this.b = c0864b.clone();
        this.c = new ArrayList();
    }
}
