package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.bdhttpdns.BDHttpDns;
import com.baidu.bdhttpdns.BDHttpDnsResult;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.Dns;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f11435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BDHttpDns f11436d;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final n f11437a = new n();
    }

    public static class c implements Dns {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static c f11438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BDHttpDns f11439b;

        private c(BDHttpDns bDHttpDns) {
            this.f11439b = bDHttpDns;
        }

        public static c a(BDHttpDns bDHttpDns) {
            if (f11438a == null) {
                f11438a = new c(bDHttpDns);
            }
            return f11438a;
        }

        public List<InetAddress> lookup(String str) throws UnknownHostException {
            String str2;
            if (!com.baidu.location.e.e.a.equals(str)) {
                return Dns.SYSTEM.lookup(str);
            }
            BDHttpDnsResult bDHttpDnsResultSyncResolve = this.f11439b.syncResolve(str, true);
            ArrayList ipv6List = bDHttpDnsResultSyncResolve.getIpv6List();
            ArrayList ipv4List = bDHttpDnsResultSyncResolve.getIpv4List();
            if (ipv6List == null || ipv6List.isEmpty()) {
                str2 = (ipv4List == null || ipv4List.isEmpty()) ? null : (String) ipv4List.get(0);
            } else {
                str2 = "[" + ((String) ipv6List.get(0)) + "]";
            }
            return str2 != null ? Arrays.asList(InetAddress.getAllByName(str2)) : Dns.SYSTEM.lookup(str);
        }
    }

    private n() {
        this.f11433a = true;
        this.f11434b = 0L;
    }

    public static n a() {
        return b.f11437a;
    }

    public int b() {
        return this.f11433a ? 1 : 0;
    }

    public Dns c() {
        return this.f11433a ? Dns.SYSTEM : c.a(this.f11436d);
    }

    public void a(Context context) {
        if (e.b().f11298w4 == 0) {
            return;
        }
        this.f11435c = context;
        this.f11433a = u.a(context).getBoolean("IsDomestic", true);
        this.f11434b = u.a(context).getLong("update_result_time", 0L);
        if (this.f11433a) {
            com.baidu.location.e.e.a();
            return;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList("loc.map.baidu.com"));
        BDHttpDns service = BDHttpDns.getService(context);
        this.f11436d = service;
        try {
            service.setAccountID("110001");
            this.f11436d.setSecret("nHpsFU98hcqhzFWY17Ht");
        } catch (IllegalArgumentException e7) {
            e7.printStackTrace();
        }
        this.f11436d.setHttpsRequestEnable(true);
        this.f11436d.setNetworkSwitchPolicy(true, true);
        this.f11436d.setCachePolicy(BDHttpDns.CachePolicy.POLICY_TOLERANT);
        this.f11436d.setPreResolveHosts(arrayList);
    }

    public String b(String str) {
        String str2;
        if (!this.f11433a) {
            try {
                String host = new URL(str).getHost();
                if (host != null && !host.isEmpty()) {
                    BDHttpDnsResult bDHttpDnsResultSyncResolve = this.f11436d.syncResolve(host, true);
                    ArrayList ipv6List = bDHttpDnsResultSyncResolve.getIpv6List();
                    ArrayList ipv4List = bDHttpDnsResultSyncResolve.getIpv4List();
                    if (ipv6List == null || ipv6List.isEmpty()) {
                        str2 = (ipv4List == null || ipv4List.isEmpty()) ? null : (String) ipv4List.get(0);
                    } else {
                        str2 = "[" + ((String) ipv6List.get(0)) + "]";
                    }
                    if (str2 != null) {
                        return str.replaceFirst(host, str2);
                    }
                }
            } catch (MalformedURLException e7) {
                e7.printStackTrace();
            }
        }
        return str;
    }

    public void a(BDLocation bDLocation) {
        if (e.b().f11298w4 != 1 || bDLocation.getLongitude() == Double.MIN_VALUE || bDLocation.getLatitude() == Double.MIN_VALUE || System.currentTimeMillis() - this.f11434b <= e.b().f11304x4) {
            return;
        }
        a(bDLocation, this.f11435c);
    }

    private void a(BDLocation bDLocation, Context context) {
        double longitude;
        double latitude;
        String str;
        double[] dArrCoorEncrypt = new double[2];
        String coorType = bDLocation.getCoorType();
        if ("wgs84".equals(coorType)) {
            dArrCoorEncrypt[0] = bDLocation.getLongitude();
            dArrCoorEncrypt[1] = bDLocation.getLatitude();
        } else {
            double[] dArrCoorEncrypt2 = new double[2];
            if (BDLocation.BDLOCATION_GCJ02_TO_BD09LL.equals(coorType)) {
                longitude = bDLocation.getLongitude();
                latitude = bDLocation.getLatitude();
                str = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
            } else {
                if ("bd09".equals(coorType)) {
                    longitude = bDLocation.getLongitude();
                    latitude = bDLocation.getLatitude();
                    str = BDLocation.BDLOCATION_BD09_TO_GCJ02;
                } else {
                    dArrCoorEncrypt2[0] = bDLocation.getLongitude();
                    dArrCoorEncrypt2[1] = bDLocation.getLatitude();
                }
                dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt2[0], dArrCoorEncrypt2[1], "gcj2wgs");
            }
            dArrCoorEncrypt2 = Jni.coorEncrypt(longitude, latitude, str);
            dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt2[0], dArrCoorEncrypt2[1], "gcj2wgs");
        }
        boolean zA = com.baidu.location.e.f.a().a(dArrCoorEncrypt[0], dArrCoorEncrypt[1]);
        try {
            this.f11434b = System.currentTimeMillis();
            SharedPreferences sharedPreferencesA = u.a(context);
            if (sharedPreferencesA != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                editorEdit.putBoolean("IsDomestic", zA);
                editorEdit.putLong("update_result_time", this.f11434b);
                editorEdit.apply();
            }
        } catch (Exception unused) {
        }
    }

    public boolean a(String str) {
        try {
            return !this.f11433a && com.baidu.location.e.e.a.equals(new URL(str).getHost());
        } catch (Exception e7) {
            e7.printStackTrace();
            return false;
        }
    }
}
