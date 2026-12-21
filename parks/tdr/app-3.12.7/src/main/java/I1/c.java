package I1;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: WebvttCssStyle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2679f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2681h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f2688o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2674a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2675b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f2676c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2677d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2678e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2680g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2682i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2683j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2684k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2685l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2686m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2687n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2689p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2690q = false;

    private static int B(int i10, String str, String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    public c A(boolean z10) {
        this.f2684k = z10 ? 1 : 0;
        return this;
    }

    public int a() {
        if (this.f2682i) {
            return this.f2681h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.f2690q;
    }

    public int c() {
        if (this.f2680g) {
            return this.f2679f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public String d() {
        return this.f2678e;
    }

    public float e() {
        return this.f2688o;
    }

    public int f() {
        return this.f2687n;
    }

    public int g() {
        return this.f2689p;
    }

    public int h(String str, String str2, Set<String> set, String str3) {
        if (this.f2674a.isEmpty() && this.f2675b.isEmpty() && this.f2676c.isEmpty() && this.f2677d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iB = B(B(B(0, this.f2674a, str, 1073741824), this.f2675b, str2, 2), this.f2677d, str3, 4);
        if (iB == -1 || !set.containsAll(this.f2676c)) {
            return 0;
        }
        return iB + (this.f2676c.size() * 4);
    }

    public int i() {
        int i10 = this.f2685l;
        if (i10 == -1 && this.f2686m == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f2686m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.f2682i;
    }

    public boolean k() {
        return this.f2680g;
    }

    public boolean l() {
        return this.f2683j == 1;
    }

    public boolean m() {
        return this.f2684k == 1;
    }

    public c n(int i10) {
        this.f2681h = i10;
        this.f2682i = true;
        return this;
    }

    public c o(boolean z10) {
        this.f2685l = z10 ? 1 : 0;
        return this;
    }

    public c p(boolean z10) {
        this.f2690q = z10;
        return this;
    }

    public c q(int i10) {
        this.f2679f = i10;
        this.f2680g = true;
        return this;
    }

    public c r(String str) {
        this.f2678e = str == null ? null : p254t5.b.e(str);
        return this;
    }

    public c s(float f10) {
        this.f2688o = f10;
        return this;
    }

    public c t(int i10) {
        this.f2687n = i10;
        return this;
    }

    public c u(boolean z10) {
        this.f2686m = z10 ? 1 : 0;
        return this;
    }

    public c v(int i10) {
        this.f2689p = i10;
        return this;
    }

    public void w(String[] strArr) {
        this.f2676c = new HashSet(Arrays.asList(strArr));
    }

    public void x(String str) {
        this.f2674a = str;
    }

    public void y(String str) {
        this.f2675b = str;
    }

    public void z(String str) {
        this.f2677d = str;
    }
}
