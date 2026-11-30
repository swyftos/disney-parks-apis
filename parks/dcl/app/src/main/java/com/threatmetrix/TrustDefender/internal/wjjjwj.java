package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class wjjjwj extends wwwwjj {

    /* JADX INFO: renamed from: b0437043704370437зззз, reason: contains not printable characters */
    private static final int f1490b0437043704370437 = 1048576;

    /* JADX INFO: renamed from: b0437з04370437зззз, reason: contains not printable characters */
    private static final int f1491b043704370437 = 65536;

    /* JADX INFO: renamed from: bз043704370437зззз, reason: contains not printable characters */
    private static final int f1492b043704370437 = 1114112;

    /* JADX INFO: renamed from: bзззз0437ззз, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1493b0437 = true;

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b04370437ззз0437зз */
    public int mo6256b043704370437(int i) {
        int i2 = i % 1048576;
        if (i2 < 0) {
            i2 += 1048576;
        }
        return i2 + 65536;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: b0437з0437зз0437зз */
    public int mo6257b043704370437() {
        return 1048576;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз04370437зз0437зз */
    public boolean mo6258b043704370437(int i) {
        return i >= 65536 && i < 1114112;
    }

    @Override // com.threatmetrix.TrustDefender.internal.wwwwjj
    /* JADX INFO: renamed from: bз0437ззз0437зз */
    public int mo6259b04370437(int i) {
        if (f1493b0437 || i >= 65536) {
            return i - 65536;
        }
        throw new AssertionError("A pre-compacted codepoint should be greater than 65536");
    }
}
