package J1;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: WebvttCssStyle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1376f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1378h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f1385o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1371a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1372b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f1373c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1374d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1375e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1377g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1379i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1380j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1381k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1382l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1383m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1384n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1386p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1387q = false;

    private static int B(int i5, String str, String str2, int i6) {
        if (str.isEmpty() || i5 == -1) {
            return i5;
        }
        if (str.equals(str2)) {
            return i5 + i6;
        }
        return -1;
    }

    public c A(boolean z4) {
        this.f1381k = z4 ? 1 : 0;
        return this;
    }

    public int a() {
        if (this.f1379i) {
            return this.f1378h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.f1387q;
    }

    public int c() {
        if (this.f1377g) {
            return this.f1376f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public String d() {
        return this.f1375e;
    }

    public float e() {
        return this.f1385o;
    }

    public int f() {
        return this.f1384n;
    }

    public int g() {
        return this.f1386p;
    }

    public int h(String str, String str2, Set<String> set, String str3) {
        if (this.f1371a.isEmpty() && this.f1372b.isEmpty() && this.f1373c.isEmpty() && this.f1374d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iB = B(B(B(0, this.f1371a, str, 1073741824), this.f1372b, str2, 2), this.f1374d, str3, 4);
        if (iB == -1 || !set.containsAll(this.f1373c)) {
            return 0;
        }
        return iB + (this.f1373c.size() * 4);
    }

    public int i() {
        int i5 = this.f1382l;
        if (i5 == -1 && this.f1383m == -1) {
            return -1;
        }
        return (i5 == 1 ? 1 : 0) | (this.f1383m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.f1379i;
    }

    public boolean k() {
        return this.f1377g;
    }

    public boolean l() {
        return this.f1380j == 1;
    }

    public boolean m() {
        return this.f1381k == 1;
    }

    public c n(int i5) {
        this.f1378h = i5;
        this.f1379i = true;
        return this;
    }

    public c o(boolean z4) {
        this.f1382l = z4 ? 1 : 0;
        return this;
    }

    public c p(boolean z4) {
        this.f1387q = z4;
        return this;
    }

    public c q(int i5) {
        this.f1376f = i5;
        this.f1377g = true;
        return this;
    }

    public c r(String str) {
        this.f1375e = str == null ? null : u5.b.e(str);
        return this;
    }

    public c s(float f5) {
        this.f1385o = f5;
        return this;
    }

    public c t(int i5) {
        this.f1384n = i5;
        return this;
    }

    public c u(boolean z4) {
        this.f1383m = z4 ? 1 : 0;
        return this;
    }

    public c v(int i5) {
        this.f1386p = i5;
        return this;
    }

    public void w(String[] strArr) {
        this.f1373c = new HashSet(Arrays.asList(strArr));
    }

    public void x(String str) {
        this.f1371a = str;
    }

    public void y(String str) {
        this.f1372b = str;
    }

    public void z(String str) {
        this.f1374d = str;
    }
}
