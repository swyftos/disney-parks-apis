package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class jwjjwj extends wwwwjj {

    /* JADX INFO: renamed from: b04370437зз0437ззз, reason: contains not printable characters */
    private static final int f1434b043704370437 = 127;

    /* JADX INFO: renamed from: b0437ззз0437ззз, reason: contains not printable characters */
    private static final int f1435b04370437 = 1;

    /* JADX INFO: renamed from: bз0437зз0437ззз, reason: contains not printable characters */
    private static final int f1436b04370437 = 128;

    /* JADX INFO: renamed from: bзз0437з0437ззз, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1437b04370437 = true;

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b04370437ззз0437зз */
    public int mo1415b043704370437(int i) {
        int i2 = i % f1434b043704370437;
        if (i2 < 0) {
            i2 += f1434b043704370437;
        }
        int i3 = i2 + 1;
        if (f1437b04370437 || i3 > 0) {
            return i3;
        }
        throw new AssertionError("An expanded codepoint is always expected to be > 0");
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b0437з0437зз0437зз */
    public int mo1416b043704370437() {
        return f1434b043704370437;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз04370437зз0437зз */
    public boolean mo1417b043704370437(int i) {
        return i >= 1 && i < f1436b04370437;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз0437ззз0437зз */
    public int mo1418b04370437(int i) {
        return i - 1;
    }
}
