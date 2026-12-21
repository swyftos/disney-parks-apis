package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class wwjjwj extends wwwwjj {

    /* JADX INFO: renamed from: b043704370437з0437ззз, reason: contains not printable characters */
    private static final int f1453b0437043704370437 = 63488;

    /* JADX INFO: renamed from: b0437з0437з0437ззз, reason: contains not printable characters */
    private static final int f1454b043704370437 = 2048;

    /* JADX INFO: renamed from: bз04370437з0437ззз, reason: contains not printable characters */
    private static final int f1455b043704370437 = 65536;

    /* JADX INFO: renamed from: b043704370437зз0437зз, reason: contains not printable characters */
    private static int m1429b0437043704370437(int i, int i2) {
        int i3 = i % i2;
        return i3 < 0 ? i3 + i2 : i3;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b04370437ззз0437зз */
    public int mo1415b043704370437(int i) {
        return m1429b0437043704370437(i, f1453b0437043704370437) + f1454b043704370437;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b0437з0437зз0437зз */
    public int mo1416b043704370437() {
        return f1453b0437043704370437;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз04370437зз0437зз */
    public boolean mo1417b043704370437(int i) {
        return i >= f1454b043704370437 && i < 65536;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз0437ззз0437зз */
    public int mo1418b04370437(int i) {
        return i - 2048;
    }
}
