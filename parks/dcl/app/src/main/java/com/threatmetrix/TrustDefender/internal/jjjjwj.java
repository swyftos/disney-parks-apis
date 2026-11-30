package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class jjjjwj extends wwwwjj {

    /* JADX INFO: renamed from: b04370437з0437зззз, reason: contains not printable characters */
    private static final int f1471b043704370437 = 1921;

    /* JADX INFO: renamed from: b0437зз0437зззз, reason: contains not printable characters */
    private static final int f1472b04370437 = 127;

    /* JADX INFO: renamed from: bз0437з0437зззз, reason: contains not printable characters */
    private static final int f1473b04370437 = 2048;

    /* JADX INFO: renamed from: bзз04370437зззз, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1474b04370437 = true;

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b04370437ззз0437зз, reason: contains not printable characters */
    public int mo6256b043704370437(int i) {
        int i2 = i % f1471b043704370437;
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            i2 += f1471b043704370437;
        }
        int i3 = i2 + 127;
        if (f1474b04370437 || i3 >= 127) {
            return i3;
        }
        throw new AssertionError("An expanded 11-bit code point should be greater than 127");
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b0437з0437зз0437зз, reason: contains not printable characters */
    public int mo6257b043704370437() {
        return f1471b043704370437;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз04370437зз0437зз, reason: contains not printable characters */
    public boolean mo6258b043704370437(int i) {
        if (i >= 0) {
            return (i <= 0 || i >= 128) && i < 2048;
        }
        return false;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз0437ззз0437зз, reason: contains not printable characters */
    public int mo6259b04370437(int i) {
        if (i == 0) {
            return 0;
        }
        if (f1474b04370437 || i - 127 > 0) {
            return i - 127;
        }
        throw new AssertionError("A compacted codepoint is always expected to be > 0");
    }
}
