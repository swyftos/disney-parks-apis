package p165m6;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Excluder f47859a = Excluder.f32116g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r f47860b = r.f47883a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f47861c = c.f47816a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Type, g<?>> f47862d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<w> f47863e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<w> f47864f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f47865g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f47866h = e.f47828z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f47867i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f47868j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f47869k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f47870l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f47871m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f47872n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f47873o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f47874p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f47875q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private u f47876r = e.f47825B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private u f47877s = e.f47826C;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final LinkedList<s> f47878t = new LinkedList<>();

    private void a(String str, int i10, int i11, List<w> list) {
        w wVarB;
        w wVarB2;
        boolean z10 = a.f32278a;
        w wVarA = null;
        if (str != null && !str.trim().isEmpty()) {
            wVarB = com.google.gson.internal.bind.a.b.f32256b.b(str);
            if (z10) {
                wVarA = a.f32280c.b(str);
                wVarB2 = a.f32279b.b(str);
            } else {
                wVarB2 = null;
            }
        } else {
            if (i10 == 2 || i11 == 2) {
                return;
            }
            w wVarA2 = com.google.gson.internal.bind.a.b.f32256b.a(i10, i11);
            if (z10) {
                wVarA = a.f32280c.a(i10, i11);
                w wVarA3 = a.f32279b.a(i10, i11);
                wVarB = wVarA2;
                wVarB2 = wVarA3;
            } else {
                wVarB = wVarA2;
                wVarB2 = null;
            }
        }
        list.add(wVarB);
        if (z10) {
            list.add(wVarA);
            list.add(wVarB2);
        }
    }

    public e b() {
        List<w> arrayList = new ArrayList<>(this.f47863e.size() + this.f47864f.size() + 3);
        arrayList.addAll(this.f47863e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f47864f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.f47866h, this.f47867i, this.f47868j, arrayList);
        return new e(this.f47859a, this.f47861c, new HashMap(this.f47862d), this.f47865g, this.f47869k, this.f47873o, this.f47871m, this.f47872n, this.f47874p, this.f47870l, this.f47875q, this.f47860b, this.f47866h, this.f47867i, this.f47868j, new ArrayList(this.f47863e), new ArrayList(this.f47864f), arrayList, this.f47876r, this.f47877s, new ArrayList(this.f47878t));
    }

    public f c() {
        this.f47871m = false;
        return this;
    }

    public f d(Type type, Object obj) {
        boolean z10 = obj instanceof q;
        p190o6.a.a(z10 || (obj instanceof j) || (obj instanceof g) || (obj instanceof v));
        if (obj instanceof g) {
            this.f47862d.put(type, (g) obj);
        }
        if (z10 || (obj instanceof j)) {
            this.f47863e.add(TreeTypeAdapter.f(TypeToken.get(type), obj));
        }
        if (obj instanceof v) {
            this.f47863e.add(TypeAdapters.a(TypeToken.get(type), (v) obj));
        }
        return this;
    }

    public f e() {
        this.f47865g = true;
        return this;
    }

    public f f(String str) {
        this.f47866h = str;
        return this;
    }

    public f g(a... aVarArr) {
        for (a aVar : aVarArr) {
            this.f47859a = this.f47859a.r(aVar, true, true);
        }
        return this;
    }

    public f h() {
        this.f47872n = true;
        return this;
    }

    public f i(double d10) {
        this.f47859a = this.f47859a.s(d10);
        return this;
    }
}
