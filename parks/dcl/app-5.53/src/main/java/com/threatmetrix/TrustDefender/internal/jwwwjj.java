package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class jwwwjj {

    /* JADX INFO: renamed from: b04370437зззззз, reason: contains not printable characters */
    public static final int f1438b04370437 = 56320;

    /* JADX INFO: renamed from: b0437з0437ззззз, reason: contains not printable characters */
    public static final int f1439b04370437 = 57344;

    /* JADX INFO: renamed from: bз0437зззззз, reason: contains not printable characters */
    public static final int f1440b0437 = 55296;

    /* JADX INFO: renamed from: bзз0437ззззз, reason: contains not printable characters */
    public static final int f1441b0437 = 56320;

    /* JADX INFO: renamed from: b0432в043204320432043204320432, reason: contains not printable characters */
    public final String f1442b0432043204320432043204320432;

    /* JADX INFO: renamed from: b0437ззззззз, reason: contains not printable characters */
    private int f1443b0437;

    /* JADX INFO: renamed from: bв0432043204320432043204320432, reason: contains not printable characters */
    public final int f1444b0432043204320432043204320432;

    public jwwwjj(String str) {
        this.f1442b0432043204320432043204320432 = str;
        this.f1444b0432043204320432043204320432 = str.length();
    }

    /* JADX INFO: renamed from: b0437зззз0437зз, reason: contains not printable characters */
    public int m1419b04370437() {
        char cCharAt = this.f1442b0432043204320432043204320432.charAt(this.f1443b0437);
        this.f1443b0437++;
        return 65535 & cCharAt;
    }

    /* JADX INFO: renamed from: bззззз0437зз, reason: contains not printable characters */
    public boolean m1420b0437() {
        return this.f1443b0437 < this.f1444b0432043204320432043204320432;
    }
}
