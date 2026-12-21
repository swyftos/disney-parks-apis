package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1 f27069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C2824y f27070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f27071c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f27072d = new HashMap();

    public C1(C1 c10, C2824y c2824y) {
        this.f27069a = c10;
        this.f27070b = c2824y;
    }

    public final C1 a() {
        return new C1(this, this.f27070b);
    }

    public final InterfaceC2769q b(InterfaceC2769q interfaceC2769q) {
        return this.f27070b.a(this, interfaceC2769q);
    }

    public final InterfaceC2769q c(C2685f c2685f) {
        InterfaceC2769q interfaceC2769qA = InterfaceC2769q.f27557N;
        Iterator itV = c2685f.v();
        while (itV.hasNext()) {
            interfaceC2769qA = this.f27070b.a(this, c2685f.t(((Integer) itV.next()).intValue()));
            if (interfaceC2769qA instanceof C2701h) {
                break;
            }
        }
        return interfaceC2769qA;
    }

    public final InterfaceC2769q d(String str) {
        if (this.f27071c.containsKey(str)) {
            return (InterfaceC2769q) this.f27071c.get(str);
        }
        C1 c10 = this.f27069a;
        if (c10 != null) {
            return c10.d(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    public final void e(String str, InterfaceC2769q interfaceC2769q) {
        if (this.f27072d.containsKey(str)) {
            return;
        }
        if (interfaceC2769q == null) {
            this.f27071c.remove(str);
        } else {
            this.f27071c.put(str, interfaceC2769q);
        }
    }

    public final void f(String str, InterfaceC2769q interfaceC2769q) {
        e(str, interfaceC2769q);
        this.f27072d.put(str, Boolean.TRUE);
    }

    public final void g(String str, InterfaceC2769q interfaceC2769q) {
        C1 c10;
        if (!this.f27071c.containsKey(str) && (c10 = this.f27069a) != null && c10.h(str)) {
            this.f27069a.g(str, interfaceC2769q);
        } else {
            if (this.f27072d.containsKey(str)) {
                return;
            }
            if (interfaceC2769q == null) {
                this.f27071c.remove(str);
            } else {
                this.f27071c.put(str, interfaceC2769q);
            }
        }
    }

    public final boolean h(String str) {
        if (this.f27071c.containsKey(str)) {
            return true;
        }
        C1 c10 = this.f27069a;
        if (c10 != null) {
            return c10.h(str);
        }
        return false;
    }
}
