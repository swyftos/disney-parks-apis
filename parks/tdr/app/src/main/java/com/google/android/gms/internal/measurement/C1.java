package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1 {
    public final C1 a;
    final C1035y b;
    final Map c = new HashMap();
    final Map d = new HashMap();

    public C1(C1 c1, C1035y c1035y) {
        this.a = c1;
        this.b = c1035y;
    }

    public final C1 a() {
        return new C1(this, this.b);
    }

    public final InterfaceC0980q b(InterfaceC0980q interfaceC0980q) {
        return this.b.a(this, interfaceC0980q);
    }

    public final InterfaceC0980q c(C0896f c0896f) {
        InterfaceC0980q interfaceC0980qA = InterfaceC0980q.N;
        Iterator itV = c0896f.v();
        while (itV.hasNext()) {
            interfaceC0980qA = this.b.a(this, c0896f.t(((Integer) itV.next()).intValue()));
            if (interfaceC0980qA instanceof C0912h) {
                break;
            }
        }
        return interfaceC0980qA;
    }

    public final InterfaceC0980q d(String str) {
        if (this.c.containsKey(str)) {
            return (InterfaceC0980q) this.c.get(str);
        }
        C1 c1 = this.a;
        if (c1 != null) {
            return c1.d(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    public final void e(String str, InterfaceC0980q interfaceC0980q) {
        if (this.d.containsKey(str)) {
            return;
        }
        if (interfaceC0980q == null) {
            this.c.remove(str);
        } else {
            this.c.put(str, interfaceC0980q);
        }
    }

    public final void f(String str, InterfaceC0980q interfaceC0980q) {
        e(str, interfaceC0980q);
        this.d.put(str, Boolean.TRUE);
    }

    public final void g(String str, InterfaceC0980q interfaceC0980q) {
        C1 c1;
        if (!this.c.containsKey(str) && (c1 = this.a) != null && c1.h(str)) {
            this.a.g(str, interfaceC0980q);
        } else {
            if (this.d.containsKey(str)) {
                return;
            }
            if (interfaceC0980q == null) {
                this.c.remove(str);
            } else {
                this.c.put(str, interfaceC0980q);
            }
        }
    }

    public final boolean h(String str) {
        if (this.c.containsKey(str)) {
            return true;
        }
        C1 c1 = this.a;
        if (c1 != null) {
            return c1.h(str);
        }
        return false;
    }
}
