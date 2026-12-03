package p047q6;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.a;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GsonBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class f {
    private Excluder a = Excluder.g;
    private r b = r.a;
    private d c = c.a;
    private final Map<Type, g<?>> d = new HashMap();
    private final List<w> e = new ArrayList();
    private final List<w> f = new ArrayList();
    private boolean g = false;
    private String h = e.z;
    private int i = 2;
    private int j = 2;
    private boolean k = false;
    private boolean l = false;
    private boolean m = true;
    private boolean n = false;
    private boolean o = false;
    private boolean p = false;
    private boolean q = true;
    private u r = e.B;
    private u s = e.C;
    private final LinkedList<s> t = new LinkedList<>();

    private void a(String str, int i, int i2, List<w> list) {
        w wVarB;
        w wVarB2;
        boolean z = a.a;
        w wVarA = null;
        if (str != null && !str.trim().isEmpty()) {
            wVarB = com.google.gson.internal.bind.a.b.b.b(str);
            if (z) {
                wVarA = a.c.b(str);
                wVarB2 = a.b.b(str);
            } else {
                wVarB2 = null;
            }
        } else {
            if (i == 2 || i2 == 2) {
                return;
            }
            w wVarA2 = com.google.gson.internal.bind.a.b.b.a(i, i2);
            if (z) {
                wVarA = a.c.a(i, i2);
                w wVarA3 = a.b.a(i, i2);
                wVarB = wVarA2;
                wVarB2 = wVarA3;
            } else {
                wVarB = wVarA2;
                wVarB2 = null;
            }
        }
        list.add(wVarB);
        if (z) {
            list.add(wVarA);
            list.add(wVarB2);
        }
    }

    public e b() {
        List<w> arrayList = new ArrayList<>(this.e.size() + this.f.size() + 3);
        arrayList.addAll(this.e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.h, this.i, this.j, arrayList);
        return new e(this.a, this.c, new HashMap(this.d), this.g, this.k, this.o, this.m, this.n, this.p, this.l, this.q, this.b, this.h, this.i, this.j, new ArrayList(this.e), new ArrayList(this.f), arrayList, this.r, this.s, new ArrayList(this.t));
    }

    public f c() {
        this.m = false;
        return this;
    }

    public f d(Type type, Object obj) {
        boolean z = obj instanceof q;
        p053s6.a.a(z || (obj instanceof j) || (obj instanceof g) || (obj instanceof v));
        if (obj instanceof g) {
            this.d.put(type, (g) obj);
        }
        if (z || (obj instanceof j)) {
            this.e.add(TreeTypeAdapter.f(TypeToken.get(type), obj));
        }
        if (obj instanceof v) {
            this.e.add(TypeAdapters.a(TypeToken.get(type), (v) obj));
        }
        return this;
    }

    public f e() {
        this.g = true;
        return this;
    }

    public f f(String str) {
        this.h = str;
        return this;
    }

    public f g(a... aVarArr) {
        for (a aVar : aVarArr) {
            this.a = this.a.r(aVar, true, true);
        }
        return this;
    }

    public f h() {
        this.n = true;
        return this;
    }

    public f i(double d) {
        this.a = this.a.s(d);
        return this;
    }
}
