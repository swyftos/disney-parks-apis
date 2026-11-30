package com.launchdarkly.sdk;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class c {
    private d a;
    private String b;
    private String c;
    private b d;
    private boolean e;
    private List<AttributeRef> f;
    private boolean g;
    private boolean h;
    private boolean i;

    c() {
    }

    private void h() {
        if (this.h) {
            this.f = new ArrayList(this.f);
            this.h = false;
        } else if (this.f == null) {
            this.f = new ArrayList();
        }
    }

    public c a(boolean z) {
        this.e = z;
        return this;
    }

    public LDContext b() {
        b bVar = this.d;
        this.g = bVar != null;
        List<AttributeRef> list = this.f;
        this.h = list != null;
        return LDContext.e(this.a, this.b, this.c, bVar, this.e, list, this.i);
    }

    c c(LDContext lDContext) {
        this.a = lDContext.o();
        this.b = lDContext.n();
        this.c = lDContext.p();
        this.e = lDContext.u();
        b bVar = lDContext.attributes;
        this.d = bVar;
        List<AttributeRef> list = lDContext.privateAttributes;
        this.f = list;
        this.g = bVar != null;
        this.h = list != null;
        return this;
    }

    public c d(String str) {
        this.b = str;
        return this;
    }

    public c e(d dVar) {
        this.a = dVar;
        return this;
    }

    public c f(String str) {
        return e(d.d(str));
    }

    public c g(String str) {
        this.c = str;
        return this;
    }

    public c i(AttributeRef... attributeRefArr) {
        if (attributeRefArr != null && attributeRefArr.length != 0) {
            h();
            for (AttributeRef attributeRef : attributeRefArr) {
                this.f.add(attributeRef);
            }
        }
        return this;
    }

    public c j(String str, LDValue lDValue) {
        l(str, lDValue);
        return this;
    }

    void k(boolean z) {
        this.i = z;
    }

    public boolean l(String str, LDValue lDValue) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        switch (str) {
            case "anonymous":
                if (lDValue.h() != i.BOOLEAN) {
                    return false;
                }
                this.e = lDValue.a();
                return true;
            case "key":
                if (!lDValue.m()) {
                    return false;
                }
                this.b = lDValue.x();
                return true;
            case "kind":
                if (!lDValue.m()) {
                    return false;
                }
                this.a = d.d(lDValue.x());
                return true;
            case "name":
                if (!lDValue.m() && !lDValue.k()) {
                    return false;
                }
                this.c = lDValue.x();
                return true;
            case "_meta":
                return false;
            default:
                if (this.g) {
                    this.d = new b(this.d);
                    this.g = false;
                }
                if (lDValue == null || lDValue.k()) {
                    b bVar = this.d;
                    if (bVar != null) {
                        bVar.e(str);
                    }
                } else {
                    if (this.d == null) {
                        this.d = new b();
                    }
                    this.d.d(str, lDValue);
                }
                return true;
        }
    }

    c(d dVar, String str) {
        this.a = dVar;
        this.b = str;
    }
}
