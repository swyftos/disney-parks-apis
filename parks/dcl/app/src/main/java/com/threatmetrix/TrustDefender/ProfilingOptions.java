package com.threatmetrix.TrustDefender;

import android.location.Location;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ProfilingOptions {

    /* JADX INFO: renamed from: b0423042304230423УУ, reason: contains not printable characters */
    public static int f1004b0423042304230423 = 0;

    /* JADX INFO: renamed from: b0423УУУ0423У, reason: contains not printable characters */
    public static int f1005b04230423 = 2;

    /* JADX INFO: renamed from: bУ042304230423УУ, reason: contains not printable characters */
    public static int f1006b042304230423 = 81;

    /* JADX INFO: renamed from: bУУУУ0423У, reason: contains not printable characters */
    public static int f1007b0423 = 1;

    /* JADX INFO: renamed from: b04230423У0423УУ, reason: contains not printable characters */
    private String f1008b042304230423;

    /* JADX INFO: renamed from: b0423У04230423УУ, reason: contains not printable characters */
    private ggdgdg.GenericLocation f1009b042304230423;

    /* JADX INFO: renamed from: bУУ04230423УУ, reason: contains not printable characters */
    private List<String> f1010b04230423;

    /* JADX INFO: renamed from: b044D044Dээээ, reason: contains not printable characters */
    public static int m5949b044D044D() {
        return 0;
    }

    /* JADX INFO: renamed from: b044Dэ044Dэээ, reason: contains not printable characters */
    public static int m5950b044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bээ044Dэээ, reason: contains not printable characters */
    public static int m5951b044D() {
        return 83;
    }

    /* JADX INFO: renamed from: b044D044D044Dэээ, reason: contains not printable characters */
    public ggdgdg.GenericLocation m5952b044D044D044D() {
        int i = f1006b042304230423;
        if ((i * (f1007b0423 + i)) % f1005b04230423 != 0) {
            f1006b042304230423 = 31;
            f1004b0423042304230423 = m5951b044D();
        }
        return this.f1009b042304230423;
    }

    /* JADX INFO: renamed from: bэ044D044Dэээ, reason: contains not printable characters */
    public List<String> m5953b044D044D() {
        List<String> list = this.f1010b04230423;
        int iM5951b044D = m5951b044D();
        int i = f1007b0423;
        int i2 = iM5951b044D + i;
        int i3 = f1006b042304230423;
        if (((i + i3) * i3) % m5950b044D044D() != m5949b044D044D()) {
            f1006b042304230423 = 93;
            f1004b0423042304230423 = m5951b044D();
        }
        if ((iM5951b044D * i2) % f1005b04230423 != 0) {
            f1006b042304230423 = m5951b044D();
            f1004b0423042304230423 = 40;
        }
        return list;
    }

    /* JADX INFO: renamed from: bэээ044Dээ, reason: contains not printable characters */
    public String m5954b044D() {
        String str = this.f1008b042304230423;
        int i = f1006b042304230423;
        int i2 = f1007b0423;
        int i3 = f1005b04230423;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f1004b0423042304230423;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1006b042304230423 = m5951b044D();
                f1004b0423042304230423 = m5951b044D();
            }
            f1006b042304230423 = 4;
            f1004b0423042304230423 = m5951b044D();
        }
        return str;
    }

    public ProfilingOptions setCustomAttributes(List<String> list) {
        int i = f1006b042304230423;
        int i2 = f1007b0423 + i;
        int iM5951b044D = m5951b044D();
        if ((iM5951b044D * (f1007b0423 + iM5951b044D)) % f1005b04230423 != 0) {
            f1006b042304230423 = 71;
            f1004b0423042304230423 = m5951b044D();
        }
        if ((i2 * i) % f1005b04230423 != f1004b0423042304230423) {
            f1006b042304230423 = 0;
            f1004b0423042304230423 = m5951b044D();
        }
        this.f1010b04230423 = list;
        return this;
    }

    public ProfilingOptions setLocation(Location location) {
        if (xxxxkk.xkkxxk.m7037b041E041E()) {
            ggdgdg.GenericLocation genericLocationM6530b042D042D042D042D = kkxkxx.m6530b042D042D042D042D(location, true);
            int iM5951b044D = m5951b044D();
            if ((iM5951b044D * (f1007b0423 + iM5951b044D)) % f1005b04230423 != 0) {
                f1006b042304230423 = m5951b044D();
                f1004b0423042304230423 = m5951b044D();
            }
            int i = f1006b042304230423;
            if (((f1007b0423 + i) * i) % f1005b04230423 != f1004b0423042304230423) {
                f1006b042304230423 = 19;
                f1004b0423042304230423 = 69;
            }
            this.f1009b042304230423 = genericLocationM6530b042D042D042D042D;
        }
        return this;
    }

    public ProfilingOptions setSessionID(String str) {
        int i = f1006b042304230423;
        if (((f1007b0423 + i) * i) % m5950b044D044D() != f1004b0423042304230423) {
            f1006b042304230423 = 11;
            f1004b0423042304230423 = 5;
        }
        this.f1008b042304230423 = str;
        int i2 = f1006b042304230423;
        if (((f1007b0423 + i2) * i2) % f1005b04230423 != f1004b0423042304230423) {
            f1006b042304230423 = m5951b044D();
            f1004b0423042304230423 = m5951b044D();
        }
        return this;
    }
}
