package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class wjjjwj extends wwwwjj {

    /* JADX INFO: renamed from: b0437043704370437зззз, reason: contains not printable characters */
    private static final int f1449b0437043704370437 = 1048576;

    /* JADX INFO: renamed from: b0437з04370437зззз, reason: contains not printable characters */
    private static final int f1450b043704370437 = 65536;

    /* JADX INFO: renamed from: bз043704370437зззз, reason: contains not printable characters */
    private static final int f1451b043704370437 = 1114112;

    /* JADX INFO: renamed from: bзззз0437ззз, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1452b0437 = true;

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b04370437ззз0437зз */
    public int mo1415b043704370437(int i) {
        int i2 = i % 1048576;
        if (i2 < 0) {
            i2 += 1048576;
        }
        return i2 + 65536;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b0437з0437зз0437зз */
    public int mo1416b043704370437() {
        return 1048576;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз04370437зз0437зз */
    public boolean mo1417b043704370437(int i) {
        return i >= 65536 && i < 1114112;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз0437ззз0437зз */
    public int mo1418b04370437(int i) {
        if (f1452b0437 || i >= 65536) {
            return i - 65536;
        }
        throw new AssertionError("A pre-compacted codepoint should be greater than 65536");
    }
}
