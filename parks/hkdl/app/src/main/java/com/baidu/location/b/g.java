package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.util.Base64;
import com.baidu.location.BDLocation;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f11321a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11322b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Deque<String> f11323c = new LinkedList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Deque<String> f11324d = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Deque<String> f11325e = new LinkedList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11326f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11327g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11328h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11329i = 1;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static g f11330a = new g();
    }

    public static g a() {
        return a.f11330a;
    }

    public String b() {
        return a(this.f11329i, this.f11328h);
    }

    public synchronized String c() {
        return a(this.f11329i, this.f11328h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private String a(int i6, int i7) {
        String str;
        if (i6 == 1) {
            String strC = c(this.f11325e);
            if ("".equals(strC)) {
                str = "";
            } else {
                str = "&ll_pre=" + strC;
            }
        } else {
            str = "";
        }
        if (i7 == 1) {
            String strB = b(this.f11323c);
            if (!"".equals(strB)) {
                str = str + "&cl_pre=" + strB;
            }
            String strB2 = b(this.f11324d);
            if (!"".equals(strB2)) {
                return str + "&wf_pre=" + strB2;
            }
        }
        return str;
    }

    private String b(Deque<String> deque) {
        if (deque == null || deque.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String strPeekFirst = deque.peekFirst();
        if (strPeekFirst != null) {
            try {
                String[] strArrSplit = strPeekFirst.split(",");
                int i6 = 0;
                for (String str : deque) {
                    if (strArrSplit.length != 3) {
                        break;
                    }
                    String[] strArrSplit2 = str.split(",");
                    if (i6 == 0) {
                        sb.append(strPeekFirst);
                    } else {
                        if (strArrSplit2.length == 3) {
                            try {
                                sb.append((int) ((Double.parseDouble(strArrSplit[0]) - Double.parseDouble(strArrSplit2[0])) * Math.pow(10.0d, 6.0d)));
                                sb.append(",");
                                sb.append((int) ((Double.parseDouble(strArrSplit[1]) - Double.parseDouble(strArrSplit2[1])) * Math.pow(10.0d, 6.0d)));
                                sb.append(",");
                                sb.append(Long.parseLong(strArrSplit[2]) - Long.parseLong(strArrSplit2[2]));
                            } catch (Exception unused) {
                            }
                        }
                        i6++;
                    }
                    if (i6 != deque.size() - 1) {
                        sb.append("|");
                    }
                    i6++;
                }
            } catch (Exception unused2) {
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x010c A[Catch: Exception -> 0x0116, TRY_LEAVE, TryCatch #1 {Exception -> 0x0116, blocks: (B:9:0x0019, B:10:0x0023, B:12:0x0029, B:15:0x0035, B:17:0x003c, B:29:0x0104, B:31:0x010c, B:19:0x0044), top: B:42:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0111 A[SYNTHETIC] */
    private String c(Deque<String> deque) {
        int i6;
        if (deque == null || deque.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String strPeekFirst = deque.peekFirst();
        if (strPeekFirst != null) {
            try {
                String[] strArrSplit = strPeekFirst.split(",");
                char c7 = 0;
                int i7 = 0;
                for (String str : deque) {
                    if (strArrSplit.length != 7) {
                        break;
                    }
                    String[] strArrSplit2 = str.split(",");
                    if (i7 == 0) {
                        sb.append(strPeekFirst);
                    } else {
                        if (strArrSplit2.length != 7) {
                            i6 = i7;
                        } else {
                            try {
                                sb.append(Integer.parseInt(strArrSplit[c7]) - Integer.parseInt(strArrSplit2[c7]));
                                sb.append(",");
                                sb.append(Integer.parseInt(strArrSplit[1]) - Integer.parseInt(strArrSplit2[1]));
                                sb.append(",");
                                sb.append(new BigDecimal(strArrSplit[2]).subtract(new BigDecimal(strArrSplit2[2])));
                                sb.append(",");
                                sb.append(Long.parseLong(strArrSplit[3]) - Long.parseLong(strArrSplit2[3]));
                                sb.append(",");
                                sb.append(new BigDecimal(strArrSplit[4]).subtract(new BigDecimal(strArrSplit2[4])));
                                sb.append(",");
                                double dDoubleValue = new BigDecimal(strArrSplit[5]).subtract(new BigDecimal(strArrSplit2[5])).doubleValue();
                                double dDoubleValue2 = new BigDecimal(strArrSplit[6]).subtract(new BigDecimal(strArrSplit2[6])).doubleValue();
                                try {
                                    i6 = i7;
                                    try {
                                        sb.append((int) (dDoubleValue * Math.pow(10.0d, 6.0d)));
                                        sb.append(",");
                                        sb.append((int) (dDoubleValue2 * Math.pow(10.0d, 6.0d)));
                                    } catch (Exception unused) {
                                    }
                                } catch (Exception unused2) {
                                    i6 = i7;
                                }
                            } catch (Exception unused3) {
                                i6 = i7;
                            }
                            if (i6 != deque.size() - 1) {
                                sb.append("|");
                            }
                        }
                        i7 = i6 + 1;
                        c7 = 0;
                    }
                    i6 = i7;
                    if (i6 != deque.size() - 1) {
                        sb.append("|");
                    }
                    i7 = i6 + 1;
                    c7 = 0;
                }
            } catch (Exception unused4) {
            }
        }
        return sb.toString();
    }

    private void b(String str, Deque<String> deque) {
        if (str == null || "".equals(str)) {
            return;
        }
        deque.addAll(Arrays.asList(new String(Base64.decode(str.getBytes(), 0)).split("\\|")));
    }

    public void a(Context context) {
        if (this.f11321a == null) {
            this.f11321a = u.a().b(context);
        }
        SharedPreferences sharedPreferences = this.f11321a;
        if (sharedPreferences == null || this.f11322b) {
            return;
        }
        try {
            String string = sharedPreferences.getString("cl_pre", "");
            String string2 = this.f11321a.getString("wf_pre", "");
            String string3 = this.f11321a.getString("ll_pre", "");
            a(string, this.f11323c);
            a(string2, this.f11324d);
            b(string3, this.f11325e);
        } catch (Exception unused) {
        }
        this.f11322b = true;
    }

    public synchronized void a(BDLocation bDLocation, String str, Location location) {
        Deque<String> deque;
        String str2;
        if (bDLocation != null) {
            if (BDLocation.BDLOCATION_COOR_TYPE_GCJ02.equals(str)) {
                String networkLocationType = bDLocation.getNetworkLocationType();
                int locType = bDLocation.getLocType();
                if (locType == 61 || locType == 161) {
                    if (networkLocationType == null) {
                        networkLocationType = "null";
                    }
                    try {
                        if (!networkLocationType.contains("wf") || this.f11328h != 1) {
                            if (networkLocationType.contains("cl") && this.f11328h == 1) {
                                this.f11323c.offerFirst(bDLocation.getLongitude() + "," + bDLocation.getLatitude() + "," + com.baidu.location.e.i.c(bDLocation.getTime()));
                                deque = this.f11323c;
                                str2 = "cl";
                            } else if (locType == 61 && this.f11329i == 1 && location != null) {
                                int radius = (int) bDLocation.getRadius();
                                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                                DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
                                DecimalFormat decimalFormat3 = new DecimalFormat("0.000000");
                                this.f11325e.offerFirst(bDLocation.getSatelliteNumber() + "," + radius + "," + decimalFormat.format(bDLocation.getAltitude()) + "," + com.baidu.location.e.i.c(bDLocation.getTime()) + "," + decimalFormat2.format(bDLocation.getSpeed()) + "," + decimalFormat3.format(location.getLongitude()) + "," + decimalFormat3.format(location.getLatitude()));
                                a(this.f11325e);
                            }
                        }
                        this.f11324d.offerFirst(bDLocation.getLongitude() + "," + bDLocation.getLatitude() + "," + com.baidu.location.e.i.c(bDLocation.getTime()));
                        deque = this.f11324d;
                        str2 = "wf";
                        a(deque, str2);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    private void a(String str, Deque<String> deque) {
        if (str == null || "".equals(str)) {
            return;
        }
        deque.addAll(Arrays.asList(new String(Base64.decode(str.getBytes(), 0)).split("\\|")));
    }

    private void a(Deque<String> deque) {
        if (deque == null || deque.isEmpty()) {
            return;
        }
        while (deque.size() > this.f11327g) {
            deque.pollLast();
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = deque.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            sb.append(it.next());
            if (i6 != deque.size() - 1) {
                sb.append("|");
            }
            i6++;
        }
        try {
            String str = new String(Base64.encode(sb.toString().getBytes(), 0));
            SharedPreferences.Editor editorEdit = this.f11321a.edit();
            editorEdit.putString("ll_pre", str);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }

    private void a(Deque<String> deque, String str) {
        if (deque == null || deque.isEmpty()) {
            return;
        }
        while (deque.size() > this.f11326f) {
            deque.pollLast();
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = deque.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            sb.append(it.next());
            if (i6 != deque.size() - 1) {
                sb.append("|");
            }
            i6++;
        }
        try {
            String str2 = new String(Base64.encode(sb.toString().getBytes(), 0));
            SharedPreferences.Editor editorEdit = this.f11321a.edit();
            editorEdit.putString(str + "_pre", str2);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }
}
