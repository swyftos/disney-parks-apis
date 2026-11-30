package com.newrelic.com.google.gson;

import com.newrelic.com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class f {
    private String h;
    private di0.d a = di0.d.g;
    private u b = u.DEFAULT;
    private d c = c.IDENTITY;
    private final Map<Type, g<?>> d = new HashMap();
    private final List<y> e = new ArrayList();
    private final List<y> f = new ArrayList();
    private boolean g = false;
    private int i = 2;
    private int j = 2;
    private boolean k = false;
    private boolean l = false;
    private boolean m = true;
    private boolean n = false;
    private boolean o = false;
    private boolean p = false;
    private w q = v.DOUBLE;
    private w r = v.LAZILY_PARSED_NUMBER;

    private void a(String str, int i, int i2, List<y> list) {
        y yVarB;
        y yVarB2;
        boolean z = hi0.d.a;
        y yVarA = null;
        if (str != null && !str.trim().isEmpty()) {
            yVarB = ei0.d.b.b.b(str);
            if (z) {
                yVarA = hi0.d.c.b(str);
                yVarB2 = hi0.d.b.b(str);
            } else {
                yVarB2 = null;
            }
        } else {
            if (i == 2 || i2 == 2) {
                return;
            }
            y yVarA2 = ei0.d.b.b.a(i, i2);
            if (z) {
                yVarA = hi0.d.c.a(i, i2);
                y yVarA3 = hi0.d.b.a(i, i2);
                yVarB = yVarA2;
                yVarB2 = yVarA3;
            } else {
                yVarB = yVarA2;
                yVarB2 = null;
            }
        }
        list.add(yVarB);
        if (z) {
            list.add(yVarA);
            list.add(yVarB2);
        }
    }

    public e b() {
        List<y> arrayList = new ArrayList<>(this.e.size() + this.f.size() + 3);
        arrayList.addAll(this.e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.h, this.i, this.j, arrayList);
        return new e(this.a, this.c, this.d, this.g, this.k, this.o, this.m, this.n, this.p, this.l, this.b, this.h, this.i, this.j, this.e, this.f, arrayList, this.q, this.r);
    }

    public f c() {
        this.k = true;
        return this;
    }

    public f d(Type type, Object obj) {
        boolean z = obj instanceof s;
        di0.a.a(z || (obj instanceof j) || (obj instanceof g) || (obj instanceof x));
        if (obj instanceof g) {
            this.d.put(type, (g) obj);
        }
        if (z || (obj instanceof j)) {
            this.e.add(ei0.l.f(TypeToken.get(type), obj));
        }
        if (obj instanceof x) {
            this.e.add(ei0.n.a(TypeToken.get(type), (x) obj));
        }
        return this;
    }

    public f e() {
        this.g = true;
        return this;
    }

    public f f() {
        this.n = true;
        return this;
    }
}
