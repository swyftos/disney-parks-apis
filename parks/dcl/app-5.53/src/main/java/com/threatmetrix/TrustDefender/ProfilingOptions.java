package com.threatmetrix.TrustDefender;

import android.location.Location;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ProfilingOptions {

    /* JADX INFO: renamed from: b0423042304230423УУ, reason: contains not printable characters */
    public static int f963b0423042304230423 = 0;

    /* JADX INFO: renamed from: b0423УУУ0423У, reason: contains not printable characters */
    public static int f964b04230423 = 2;

    /* JADX INFO: renamed from: bУ042304230423УУ, reason: contains not printable characters */
    public static int f965b042304230423 = 81;

    /* JADX INFO: renamed from: bУУУУ0423У, reason: contains not printable characters */
    public static int f966b0423 = 1;

    /* JADX INFO: renamed from: b04230423У0423УУ, reason: contains not printable characters */
    private String f967b042304230423;

    /* JADX INFO: renamed from: b0423У04230423УУ, reason: contains not printable characters */
    private ggdgdg.GenericLocation f968b042304230423;

    /* JADX INFO: renamed from: bУУ04230423УУ, reason: contains not printable characters */
    private List<String> f969b04230423;

    /* JADX INFO: renamed from: b044D044Dээээ, reason: contains not printable characters */
    public static int m1108b044D044D() {
        return 0;
    }

    /* JADX INFO: renamed from: b044Dэ044Dэээ, reason: contains not printable characters */
    public static int m1109b044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bээ044Dэээ, reason: contains not printable characters */
    public static int m1110b044D() {
        return 83;
    }

    /* JADX INFO: renamed from: b044D044D044Dэээ, reason: contains not printable characters */
    public ggdgdg.GenericLocation m1111b044D044D044D() {
        int i = f965b042304230423;
        if ((i * (f966b0423 + i)) % f964b04230423 != 0) {
            f965b042304230423 = 31;
            f963b0423042304230423 = m1110b044D();
        }
        return this.f968b042304230423;
    }

    /* JADX INFO: renamed from: bэ044D044Dэээ, reason: contains not printable characters */
    public List<String> m1112b044D044D() {
        List<String> list = this.f969b04230423;
        int iM1110b044D = m1110b044D();
        int i = f966b0423;
        int i2 = iM1110b044D + i;
        int i3 = f965b042304230423;
        if (((i + i3) * i3) % m1109b044D044D() != m1108b044D044D()) {
            f965b042304230423 = 93;
            f963b0423042304230423 = m1110b044D();
        }
        if ((iM1110b044D * i2) % f964b04230423 != 0) {
            f965b042304230423 = m1110b044D();
            f963b0423042304230423 = 40;
        }
        return list;
    }

    /* JADX INFO: renamed from: bэээ044Dээ, reason: contains not printable characters */
    public String m1113b044D() {
        String str = this.f967b042304230423;
        int i = f965b042304230423;
        int i2 = f966b0423;
        int i3 = f964b04230423;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f963b0423042304230423;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f965b042304230423 = m1110b044D();
                f963b0423042304230423 = m1110b044D();
            }
            f965b042304230423 = 4;
            f963b0423042304230423 = m1110b044D();
        }
        return str;
    }

    public ProfilingOptions setCustomAttributes(List<String> list) {
        int i = f965b042304230423;
        int i2 = f966b0423 + i;
        int iM1110b044D = m1110b044D();
        if ((iM1110b044D * (f966b0423 + iM1110b044D)) % f964b04230423 != 0) {
            f965b042304230423 = 71;
            f963b0423042304230423 = m1110b044D();
        }
        if ((i2 * i) % f964b04230423 != f963b0423042304230423) {
            f965b042304230423 = 0;
            f963b0423042304230423 = m1110b044D();
        }
        this.f969b04230423 = list;
        return this;
    }

    public ProfilingOptions setLocation(Location location) {
        if (xxxxkk.xkkxxk.m2196b041E041E()) {
            ggdgdg.GenericLocation genericLocationM1689b042D042D042D042D = kkxkxx.m1689b042D042D042D042D(location, true);
            int iM1110b044D = m1110b044D();
            if ((iM1110b044D * (f966b0423 + iM1110b044D)) % f964b04230423 != 0) {
                f965b042304230423 = m1110b044D();
                f963b0423042304230423 = m1110b044D();
            }
            int i = f965b042304230423;
            if (((f966b0423 + i) * i) % f964b04230423 != f963b0423042304230423) {
                f965b042304230423 = 19;
                f963b0423042304230423 = 69;
            }
            this.f968b042304230423 = genericLocationM1689b042D042D042D042D;
        }
        return this;
    }

    public ProfilingOptions setSessionID(String str) {
        int i = f965b042304230423;
        if (((f966b0423 + i) * i) % m1109b044D044D() != f963b0423042304230423) {
            f965b042304230423 = 11;
            f963b0423042304230423 = 5;
        }
        this.f967b042304230423 = str;
        int i2 = f965b042304230423;
        if (((f966b0423 + i2) * i2) % f964b04230423 != f963b0423042304230423) {
            f965b042304230423 = m1110b044D();
            f963b0423042304230423 = m1110b044D();
        }
        return this;
    }
}
