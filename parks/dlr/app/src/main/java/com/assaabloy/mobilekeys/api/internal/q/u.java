package com.assaabloy.mobilekeys.api.internal.q;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class u extends q {
    private static int a = 0;
    private static int d = 1;

    u() {
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.q
    final byte[] a() {
        int i = a;
        byte[] bArr = new byte[16];
        d = ((i ^ 9) + ((i & 9) << 1)) % 128;
        return bArr;
    }
}
