package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class jwjjwj extends wwwwjj {

    /* JADX INFO: renamed from: b04370437зз0437ззз, reason: contains not printable characters */
    private static final int f1475b043704370437 = 127;

    /* JADX INFO: renamed from: b0437ззз0437ззз, reason: contains not printable characters */
    private static final int f1476b04370437 = 1;

    /* JADX INFO: renamed from: bз0437зз0437ззз, reason: contains not printable characters */
    private static final int f1477b04370437 = 128;

    /* JADX INFO: renamed from: bзз0437з0437ззз, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1478b04370437 = true;

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b04370437ззз0437зз */
    public int mo6256b043704370437(int i) {
        int i2 = i % 127;
        if (i2 < 0) {
            i2 += 127;
        }
        int i3 = i2 + 1;
        if (f1478b04370437 || i3 > 0) {
            return i3;
        }
        throw new AssertionError("An expanded codepoint is always expected to be > 0");
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b0437з0437зз0437зз */
    public int mo6257b043704370437() {
        return 127;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз04370437зз0437зз */
    public boolean mo6258b043704370437(int i) {
        return i >= 1 && i < 128;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз0437ззз0437зз */
    public int mo6259b04370437(int i) {
        return i - 1;
    }
}
