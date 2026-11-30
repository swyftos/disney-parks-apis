package com.assaabloy.seos.c.g;

import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.c.j.f;

/* JADX INFO: loaded from: classes13.dex */
public final class c implements a {
    private static int b = 0;
    private static int d = 1;
    private final StatusWord a;
    private final byte[] c;
    private final boolean e;

    public c(byte[] bArr, StatusWord statusWord, boolean z) {
        this.c = bArr;
        this.a = statusWord;
        this.e = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        r0 = 47 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        if (r4.g().i() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r4.g().i() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        r5 = new com.assaabloy.seos.c.g.d(r3.a, r4.g().a(r3.c, r3.a));
        r3 = com.assaabloy.seos.c.g.c.b + 14;
        r4 = (r3 ^ (-1)) + (r3 << 1);
        com.assaabloy.seos.c.g.c.d = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        if ((r4 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r3.e == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        r4 = new com.assaabloy.seos.c.g.d(r3.a, r3.c);
        r3 = com.assaabloy.seos.c.g.c.d;
        r0 = r3 & 79;
        r5 = ((r3 ^ 79) | r0) << 1;
        r3 = -((r3 | 79) & (~r0));
        r0 = (r5 ^ r3) + ((r3 & r5) << 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0085, code lost:
    
        com.assaabloy.seos.c.g.c.b = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        r3 = r3.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        if (r3 != com.assaabloy.seos.access.apdu.StatusWord.NO_ERROR) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0090, code lost:
    
        com.assaabloy.seos.c.g.c.b = (com.assaabloy.seos.c.g.c.d + 39) % 128;
        r3 = com.assaabloy.seos.access.apdu.StatusWord.SECURITY_STATUS_NOT_SATISFIED;
        r4 = com.assaabloy.seos.c.g.c.b;
        com.assaabloy.seos.c.g.c.d = (((r4 ^ 55) - (~((r4 & 55) << 1))) - 1) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ab, code lost:
    
        r4 = com.assaabloy.seos.c.g.c.b;
        r0 = r4 & 1;
        com.assaabloy.seos.c.g.c.d = (((((r4 ^ 1) | r0) << 1) - (~(-((r4 | 1) & (~r0))))) - 1) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c1, code lost:
    
        r4 = new com.assaabloy.seos.c.g.d(r3);
        r3 = com.assaabloy.seos.c.g.c.d;
        r5 = r3 & 73;
        r3 = (r3 | 73) & (~r5);
        r5 = r5 << 1;
        r0 = ((r3 | r5) << 1) - (r3 ^ r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d7, code lost:
    
        r4 = new com.assaabloy.seos.c.g.d(r3.a, r3.c);
        r3 = com.assaabloy.seos.c.g.c.d;
        r5 = (r3 ^ 67) + ((r3 & 67) << 1);
        com.assaabloy.seos.c.g.c.b = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ef, code lost:
    
        if ((r5 % 2) != 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f1, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f2, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (r5 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        if (r5 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r0 = r0 + 59;
        com.assaabloy.seos.c.g.c.d = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if ((r0 % 2) != 0) goto L13;
     */
    @Override // com.assaabloy.seos.c.g.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.assaabloy.seos.c.g.d b(com.assaabloy.seos.c.g r4, boolean r5) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.g.c.b(com.assaabloy.seos.c.g, boolean):com.assaabloy.seos.c.g.d");
    }

    public c(byte[] bArr, StatusWord statusWord) {
        this(bArr, statusWord, false);
    }

    public c(byte[] bArr) {
        this(bArr, StatusWord.NO_ERROR);
    }

    public c() {
        this(f.c);
    }
}
