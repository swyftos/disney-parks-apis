package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2661c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2653b f27367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C2653b f27368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f27369c;

    public C2661c() {
        this.f27367a = new C2653b("", 0L, null);
        this.f27368b = new C2653b("", 0L, null);
        this.f27369c = new ArrayList();
    }

    public final C2653b a() {
        return this.f27367a;
    }

    public final C2653b b() {
        return this.f27368b;
    }

    public final List c() {
        return this.f27369c;
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        C2661c c2661c = new C2661c(this.f27367a.clone());
        Iterator it = this.f27369c.iterator();
        while (it.hasNext()) {
            c2661c.f27369c.add(((C2653b) it.next()).clone());
        }
        return c2661c;
    }

    public final void d(C2653b c2653b) {
        this.f27367a = c2653b;
        this.f27368b = c2653b.clone();
        this.f27369c.clear();
    }

    public final void e(String str, long j10, Map map) {
        this.f27369c.add(new C2653b(str, j10, map));
    }

    public final void f(C2653b c2653b) {
        this.f27368b = c2653b;
    }

    public C2661c(C2653b c2653b) {
        this.f27367a = c2653b;
        this.f27368b = c2653b.clone();
        this.f27369c = new ArrayList();
    }
}
