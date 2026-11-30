package com.baidu.location.b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double[] f11529a = {1999.0d, 8.0d, 22.0d, 0.0d, 0.0d, 0.0d};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, c> f11530b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, String> f11531c = new HashMap<>();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static v f11532a = new v();
    }

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11533a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f11534b = 0.0d;

        public b() {
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f11537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f11538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f11539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f11540e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ArrayList<String> f11541f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ArrayList<Integer> f11542g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f11543h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private double f11544i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private double f11545j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private double f11546k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f11547l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f11548m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private b f11549n;

        public c(int i6, int i7) {
            a(i6, i7);
            this.f11543h = 0;
            this.f11544i = 0.0d;
            this.f11545j = 0.0d;
            this.f11546k = 0.0d;
            this.f11547l = 0;
            this.f11548m = 0;
            this.f11549n = v.this.new b();
        }

        private b a(int i6, double d7) {
            b bVarA = a(v.f11529a);
            if (d7 < -1.0E9d || 1.0E9d < d7) {
                d7 = 0.0d;
            }
            int i7 = (int) d7;
            bVarA.f11533a += (i6 * 604800) + i7;
            bVarA.f11534b = d7 - ((double) i7);
            return bVarA;
        }

        @TargetApi(24)
        private String b(GnssNavigationMessage gnssNavigationMessage) {
            StringBuilder sb = new StringBuilder();
            byte[] data = gnssNavigationMessage.getData();
            int length = data.length;
            for (int i6 = 0; i6 < length; i6++) {
                String strReplace = String.format("%8s", Integer.toBinaryString(data[i6] & 255)).replace(' ', '0');
                if (i6 % 4 == 0) {
                    strReplace = strReplace.substring(2, 8);
                }
                sb.append(strReplace);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String c() {
            StringBuilder sb = new StringBuilder();
            if (!this.f11537b) {
                return sb.toString();
            }
            if (this.f11540e == 1537) {
                d();
            }
            sb.append(this.f11549n.f11533a);
            sb.append('|');
            boolean z6 = true;
            for (int i6 = 0; i6 < this.f11541f.size(); i6++) {
                if (z6) {
                    z6 = false;
                } else {
                    sb.append(',');
                }
                sb.append(this.f11541f.get(i6));
            }
            this.f11536a = true;
            return sb.toString();
        }

        private void d() {
            int i6;
            b bVarA = a(this.f11543h, this.f11544i);
            b bVarA2 = a(this.f11543h, this.f11545j);
            double d7 = (((double) (bVarA2.f11533a - bVarA.f11533a)) + bVarA2.f11534b) - bVarA.f11534b;
            if (d7 <= 302400.0d) {
                if (d7 < -302400.0d) {
                    i6 = this.f11543h + 1;
                }
                this.f11549n = a(this.f11543h, this.f11546k);
                this.f11548m = this.f11543h + 1024;
            }
            i6 = this.f11543h - 1;
            this.f11543h = i6;
            this.f11549n = a(this.f11543h, this.f11546k);
            this.f11548m = this.f11543h + 1024;
        }

        private void e(String str) {
            this.f11547l = Integer.parseInt(str.substring(42, 46), 2);
        }

        private b a(double[] dArr) {
            int[] iArr = {1, 32, 60, 91, 121, 152, 182, 213, 244, 274, 305, 335};
            b bVar = v.this.new b();
            int i6 = 0;
            int i7 = (int) dArr[0];
            int i8 = (int) dArr[1];
            int i9 = (int) dArr[2];
            if (i7 >= 1970 && 2099 >= i7 && i8 >= 1 && 12 >= i8) {
                int i10 = (((((i7 - 1970) * 365) + ((i7 - 1969) / 4)) + iArr[i8 - 1]) + i9) - 2;
                if (i7 % 4 == 0 && i8 >= 3) {
                    i6 = 1;
                }
                int iFloor = (int) Math.floor(dArr[5]);
                bVar.f11533a = ((i10 + i6) * 86400) + (((int) dArr[3]) * 3600) + (((int) dArr[4]) * 60) + iFloor;
                bVar.f11534b = dArr[5] - ((double) iFloor);
            }
            return bVar;
        }

        private void b(String str) {
            this.f11543h = Integer.parseInt(str.substring(96, 108), 2);
            this.f11544i = Long.parseLong(str.substring(108, 128), 2);
        }

        private void c(String str) {
            this.f11545j = Long.parseLong(str.substring(16, 30), 2) * 60.0d;
        }

        private void d(String str) {
            this.f11546k = Long.parseLong(str.substring(54, 68), 2) * 60;
        }

        @TargetApi(24)
        private String a(GnssNavigationMessage gnssNavigationMessage) {
            StringBuilder sb = new StringBuilder();
            for (byte b7 : gnssNavigationMessage.getData()) {
                sb.append(String.format("%8s", Integer.toBinaryString(b7 & 255)).replace(' ', '0'));
            }
            return sb.toString();
        }

        private boolean b() {
            if (this.f11542g == null) {
                return false;
            }
            for (int i6 = 0; i6 < this.f11542g.size(); i6++) {
                if (this.f11542g.get(i6).intValue() != i6) {
                    return false;
                }
            }
            return true;
        }

        private void a() {
            if (this.f11541f.size() != 0) {
                for (int i6 = 0; i6 < this.f11541f.size(); i6++) {
                    if (!this.f11541f.get(i6).contains("None")) {
                    }
                }
                this.f11537b = true;
                return;
            }
            this.f11537b = false;
        }

        private void a(int i6, int i7) {
            int i8;
            int i9 = this.f11540e;
            if (i9 == 257 || i9 == 769) {
                i8 = 5;
            } else if (i9 == 1537) {
                i8 = 6;
            } else if (i9 != 1281) {
                i8 = i9 != 1282 ? 0 : 10;
            } else {
                i8 = 3;
            }
            ArrayList<String> arrayList = this.f11541f;
            if (arrayList != null) {
                arrayList.clear();
            } else {
                this.f11541f = new ArrayList<>();
            }
            ArrayList<Integer> arrayList2 = this.f11542g;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                this.f11542g = new ArrayList<>();
            }
            for (int i10 = 0; i10 < i8; i10++) {
                this.f11541f.add("None");
            }
            this.f11539d = i6;
            this.f11540e = i7;
            this.f11536a = false;
            this.f11537b = false;
            this.f11538c = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @TargetApi(24)
        public void a(GnssNavigationMessage gnssNavigationMessage, long j6) {
            int type = gnssNavigationMessage.getType();
            int svid = gnssNavigationMessage.getSvid();
            int submessageId = gnssNavigationMessage.getSubmessageId();
            byte[] data = gnssNavigationMessage.getData();
            if (j6 - this.f11538c > 1200 || this.f11536a || this.f11541f.size() == 0 || type != this.f11540e || svid != this.f11539d) {
                a(svid, type);
            }
            if ((type == 1282 || type == 1281) && !b()) {
                a(svid, type);
            }
            if (this.f11541f.size() == 0) {
                return;
            }
            int i6 = this.f11540e;
            boolean z6 = true;
            int i7 = i6 == 1537 ? 0 : 1;
            if (i6 == 1282) {
                if (submessageId != 1) {
                    return;
                }
                e(b(gnssNavigationMessage));
                submessageId = this.f11547l;
            }
            int i8 = submessageId - i7;
            if (i8 >= this.f11541f.size()) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (byte b7 : data) {
                if (z6) {
                    z6 = false;
                } else {
                    sb.append(',');
                }
                sb.append((int) b7);
            }
            this.f11541f.set(i8, sb.toString());
            if (type == 1281 || type == 1282) {
                this.f11542g.add(Integer.valueOf(i8));
            }
            if (this.f11540e == 1537) {
                a(a(gnssNavigationMessage));
            }
            a();
            this.f11538c = j6;
        }

        private void a(String str) {
            StringBuilder sb;
            int i6;
            char cCharAt = str.charAt(0);
            char cCharAt2 = str.charAt(120);
            if (cCharAt == '1' && cCharAt2 == '0') {
                sb = new StringBuilder();
                sb.append(str.substring(2, 18));
                i6 = 234;
            } else {
                if (cCharAt != '0' || cCharAt2 != '1') {
                    return;
                }
                sb = new StringBuilder();
                sb.append(str.substring(2, 114));
                i6 = 138;
            }
            sb.append(str.substring(122, i6));
            String string = sb.toString();
            int i7 = Integer.parseInt(string.substring(0, 6), 2);
            if (i7 == 0) {
                b(string);
            } else if (i7 == 1) {
                c(string);
            } else if (i7 == 4) {
                d(string);
            }
        }
    }

    public static v a() {
        return a.f11532a;
    }

    public ArrayList<String> b() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (Map.Entry<String, c> entry : this.f11530b.entrySet()) {
            String key = entry.getKey();
            String strC = entry.getValue().c();
            if (strC != null && strC.length() != 0) {
                if (this.f11531c.containsKey(key)) {
                    if (strC.substring(0, 100).equals(this.f11531c.get(key).substring(0, 100))) {
                    }
                } else {
                    this.f11531c.put(key, strC);
                }
                arrayList.add(key + '|' + strC);
            }
        }
        return arrayList;
    }

    @TargetApi(24)
    public void a(GnssNavigationMessage gnssNavigationMessage, long j6) {
        String str;
        HashMap<String, c> map;
        int svid = gnssNavigationMessage.getSvid();
        int type = gnssNavigationMessage.getType();
        if (type == 257) {
            str = "G";
        } else if (type == 769) {
            str = "R";
        } else if (type == 1537) {
            str = "E";
        } else if (type != 1281) {
            str = type != 1282 ? "none" : "CT";
        } else {
            str = "CO";
        }
        String str2 = str + svid;
        if (str2.contains("none") || (map = this.f11530b) == null) {
            return;
        }
        if (!map.containsKey(str2)) {
            this.f11530b.put(str2, new c(svid, type));
        }
        this.f11530b.get(str2).a(gnssNavigationMessage, j6);
    }
}
