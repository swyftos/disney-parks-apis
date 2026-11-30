package com.baidu.location.b;

import android.location.Location;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f11368a = "NULL";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11369b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f11370c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11371d = -1;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final j f11372a = new j();
    }

    private String b(Location location) {
        StringBuilder sb = new StringBuilder();
        sb.append(location.getAccuracy());
        sb.append("|");
        sb.append(com.baidu.location.c.f.d);
        sb.append("|");
        Bundle extras = location.getExtras();
        if (extras == null || !extras.containsKey("meanCn0")) {
            sb.append(-1);
        } else {
            sb.append(extras.get("meanCn0"));
        }
        sb.append("|");
        if (extras == null || !extras.containsKey("SourceType")) {
            sb.append(-1);
        } else {
            sb.append(extras.get("SourceType"));
        }
        sb.append("|");
        sb.append(f11368a);
        return sb.toString();
    }

    private void d() {
        String strA = com.baidu.location.e.c.i.a().a(com.baidu.location.e.c.i.d.f);
        if (strA != null && f.a(strA, e.b().f11290v2) == 0) {
            this.f11369b = true;
        }
    }

    public int a(Location location) {
        if (location == null) {
            return -1;
        }
        this.f11370c = System.currentTimeMillis() / 1000;
        if (!b()) {
            d();
        }
        int iA = b() ? a(b(location)) : -1;
        this.f11371d = iA;
        return iA;
    }

    public void c() {
        f.b();
        this.f11369b = false;
        f11368a = "";
        this.f11370c = -1L;
        this.f11371d = -1;
    }

    private int a(String str) {
        return f.a(str);
    }

    public boolean b() {
        return this.f11369b;
    }

    public static j a() {
        return a.f11372a;
    }

    public void a(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        StringBuilder sb = new StringBuilder();
        if (arrayList.size() == 0) {
            string = "NULL";
        } else {
            boolean z6 = true;
            for (ArrayList<Float> arrayList2 : arrayList) {
                if (arrayList2.size() == 6) {
                    if (z6) {
                        z6 = false;
                    } else {
                        sb.append(";");
                    }
                    sb.append(String.format("%.1f,", arrayList2.get(2)));
                    sb.append(String.format("%.0f", arrayList2.get(3)));
                }
            }
            string = sb.toString();
        }
        f11368a = string;
    }
}
