package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class wwjjwj extends wwwwjj {

    /* JADX INFO: renamed from: b043704370437з0437ззз, reason: contains not printable characters */
    private static final int f1494b0437043704370437 = 63488;

    /* JADX INFO: renamed from: b0437з0437з0437ззз, reason: contains not printable characters */
    private static final int f1495b043704370437 = 2048;

    /* JADX INFO: renamed from: bз04370437з0437ззз, reason: contains not printable characters */
    private static final int f1496b043704370437 = 65536;

    /* JADX INFO: renamed from: b043704370437зз0437зз, reason: contains not printable characters */
    private static int m6270b0437043704370437(int i, int i2) {
        int i3 = i % i2;
        return i3 < 0 ? i3 + i2 : i3;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b04370437ззз0437зз */
    public int mo6256b043704370437(int i) {
        return m6270b0437043704370437(i, f1494b0437043704370437) + 2048;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b0437з0437зз0437зз */
    public int mo6257b043704370437() {
        return f1494b0437043704370437;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз04370437зз0437зз */
    public boolean mo6258b043704370437(int i) {
        return i >= 2048 && i < 65536;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз0437ззз0437зз */
    public int mo6259b04370437(int i) {
        return i - 2048;
    }
}
