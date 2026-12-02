package com.disney.dtss.unid;

import android.annotation.SuppressLint;
import android.os.Build;

/* JADX INFO: compiled from: DeviceDetails.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16148a = Build.VERSION.RELEASE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16149b = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16150c = Build.VERSION.CODENAME;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16151d = Build.BOOTLOADER;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f16152e = Build.DISPLAY;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f16153f = Build.HARDWARE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f16154g = Build.HOST;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f16155h = Build.ID;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f16156i = Build.MANUFACTURER;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f16157j = Build.MODEL;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f16158k = Build.PRODUCT;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f16159l;

    @SuppressLint({"HardwareIds"})
    a() {
    }

    public String a() {
        return this.f16151d;
    }

    public String b() {
        return this.f16152e;
    }

    public String c() {
        return this.f16153f;
    }

    public String d() {
        return this.f16154g;
    }

    public String e() {
        return this.f16155h;
    }

    public boolean equals(Object obj) {
        boolean zEqualsIgnoreCase;
        if (!(obj instanceof a)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        a aVar = (a) obj;
        String str = this.f16159l;
        if (str != null) {
            zEqualsIgnoreCase = str.equalsIgnoreCase(aVar.f16159l);
        } else {
            zEqualsIgnoreCase = aVar.f16159l == null;
        }
        return this.f16148a.equalsIgnoreCase(aVar.f16148a) && this.f16149b == aVar.f16149b && this.f16150c.equalsIgnoreCase(aVar.f16150c) && this.f16151d.equalsIgnoreCase(aVar.f16151d) && this.f16152e.equalsIgnoreCase(aVar.f16152e) && this.f16154g.equalsIgnoreCase(aVar.f16154g) && this.f16155h.equalsIgnoreCase(aVar.f16155h) && this.f16156i.equalsIgnoreCase(aVar.f16156i) && this.f16157j.equalsIgnoreCase(aVar.f16157j) && this.f16158k.equalsIgnoreCase(aVar.f16158k) && zEqualsIgnoreCase;
    }

    public String f() {
        return this.f16156i;
    }

    public String g() {
        return this.f16158k;
    }

    public int h() {
        return this.f16149b;
    }

    public int hashCode() {
        String str = this.f16148a;
        int iHashCode = (str == null ? 0 : str.hashCode()) + this.f16149b;
        String str2 = this.f16150c;
        int iHashCode2 = iHashCode + (str2 == null ? 0 : str2.hashCode());
        String str3 = this.f16151d;
        int iHashCode3 = iHashCode2 + (str3 == null ? 0 : str3.hashCode());
        String str4 = this.f16152e;
        int iHashCode4 = iHashCode3 + (str4 == null ? 0 : str4.hashCode());
        String str5 = this.f16154g;
        int iHashCode5 = iHashCode4 + (str5 == null ? 0 : str5.hashCode());
        String str6 = this.f16155h;
        int iHashCode6 = iHashCode5 + (str6 == null ? 0 : str6.hashCode());
        String str7 = this.f16156i;
        int iHashCode7 = iHashCode6 + (str7 == null ? 0 : str7.hashCode());
        String str8 = this.f16157j;
        int iHashCode8 = iHashCode7 + (str8 == null ? 0 : str8.hashCode());
        String str9 = this.f16158k;
        int iHashCode9 = iHashCode8 + (str9 == null ? 0 : str9.hashCode());
        String str10 = this.f16159l;
        return 217 + iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public String i() {
        return this.f16159l;
    }

    void j(String str) {
        this.f16151d = str;
    }

    void k(String str) {
        this.f16152e = str;
    }

    void l(String str) {
        this.f16153f = str;
    }

    void m(String str) {
        this.f16154g = str;
    }

    void n(String str) {
        this.f16155h = str;
    }

    void o(String str) {
        this.f16156i = str;
    }

    void p(String str) {
        this.f16158k = str;
    }

    void q(int i5) {
        this.f16149b = i5;
    }

    void r(String str) {
        this.f16159l = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f16148a;
        if (str != null) {
            sb.append(str);
        }
        int i5 = this.f16149b;
        if (i5 > 0) {
            sb.append(Integer.toString(i5));
        }
        String str2 = this.f16150c;
        if (str2 != null) {
            sb.append(str2);
        }
        String str3 = this.f16151d;
        if (str3 != null) {
            sb.append(str3);
        }
        String str4 = this.f16152e;
        if (str4 != null) {
            sb.append(str4);
        }
        String str5 = this.f16153f;
        if (str5 != null) {
            sb.append(str5);
        }
        String str6 = this.f16154g;
        if (str6 != null) {
            sb.append(str6);
        }
        String str7 = this.f16155h;
        if (str7 != null) {
            sb.append(str7);
        }
        String str8 = this.f16156i;
        if (str8 != null) {
            sb.append(str8);
        }
        String str9 = this.f16157j;
        if (str9 != null) {
            sb.append(str9);
        }
        String str10 = this.f16158k;
        if (str10 != null) {
            sb.append(str10);
        }
        String str11 = this.f16159l;
        if (str11 != null) {
            sb.append(str11);
        }
        return sb.toString();
    }
}
