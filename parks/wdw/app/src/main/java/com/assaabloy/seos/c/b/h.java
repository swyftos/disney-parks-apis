package com.assaabloy.seos.c.b;

import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.domain.AkeKeysetObject;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SeosTag;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class h implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int h;
    private static int j;
    private final KeyNumber b;
    private final boolean c;
    private final com.assaabloy.seos.access.internal.b.a d;
    private final boolean e;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, short r7, int r8) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r8 = r8 * 2
            int r8 = 104 - r8
            byte[] r0 = com.assaabloy.seos.c.b.h.$$a
            int r7 = r7 * 4
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L18
            r8 = r6
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2d
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r3 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r0
            r0 = r5
        L2d:
            int r6 = -r6
            int r6 = r6 + r0
            int r8 = r8 + 1
            r0 = r8
            r8 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.h.$$c(short, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        h = 1;
        a = -2108220169;
    }

    public h(KeyNumber keyNumber, boolean z, com.assaabloy.seos.access.internal.b.a aVar, boolean z2) {
        this.b = keyNumber;
        this.c = z;
        this.d = aVar;
        this.e = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.assaabloy.seos.c.g.a b(com.assaabloy.seos.c.g gVar) throws Throwable {
        com.assaabloy.seos.c.c cVarG = gVar.g();
        com.assaabloy.seos.c.j.r<EccKeyPair> rVarC = cVarG.c();
        com.assaabloy.seos.c.j.r<byte[]> rVarA = cVarG.a();
        if (rVarC.b()) {
            int i = j + 69;
            h = i % 128;
            if (i % 2 == 0) {
                rVarA.b();
                throw null;
            }
            if (rVarA.b()) {
                EccKeyPair eccKeyPairC = rVarC.c();
                byte[] bArrC = rVarA.c();
                Object[] objArr = {gVar.e(), this.b};
                AkeKeysetObject akeKeysetObject = (AkeKeysetObject) com.assaabloy.seos.c.l.a((int) Runtime.getRuntime().maxMemory(), 291002192, Thread.activeCount(), -291002185, (int) Process.getStartElapsedRealtime(), objArr, (int) Process.getStartElapsedRealtime());
                com.assaabloy.seos.c.j.b.d dVar = (com.assaabloy.seos.c.j.b.d) com.assaabloy.seos.c.j.b.c(new Object[]{gVar, this.b, Boolean.valueOf(this.c), new e0(), akeKeysetObject}, -1799072000, (int) Runtime.getRuntime().freeMemory(), (int) Process.getElapsedCpuTime(), new Random().nextInt(), 1799072001, Thread.activeCount());
                AkeKeysetObject akeKeysetObject2 = (AkeKeysetObject) dVar.d;
                b bVarC = b.c(this.e, dVar.b, akeKeysetObject2, eccKeyPairC.deriveKeys(bArrC, com.assaabloy.seos.c.j.j.b(f.e, f.d(bArrC), f.c(eccKeyPairC.getPublicKey())), 0).get((byte) 0).decrypt(this.d.d(f.b), com.assaabloy.seos.c.j.j.e(), true));
                try {
                    bVarC.a();
                    com.assaabloy.seos.c.g.a aVarC = f.c(gVar, dVar.b, akeKeysetObject2, akeKeysetObject, eccKeyPairC, this.c, bArrC, bVarC, false);
                    h = (j + 103) % 128;
                    return aVarC;
                } catch (Exception unused) {
                    Object[] objArr2 = new Object[1];
                    f(16 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), true, "\ufffe\u0010\r\u000f\u000eﾻ\u0000\u000f￼\ufffe\u0004\u0001\u0004\u000f\r\u0000\uffde\uffff\u0004\u0007￼\u0011\t\u0004ﾻ\u0000\r\u0010\u000f", 'M' - AndroidCharacter.getMirror('0'), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 197, objArr2);
                    throw com.assaabloy.seos.c.j.x.a(((String) objArr2[0]).intern());
                }
            }
        }
        Object[] objArr3 = new Object[1];
        f(46 - (ViewConfiguration.getJumpTapTimeout() >> 16), false, " \u0012\u001d\u0011\uffc9\u001d\u000e\u001b\u0016\u0012\u0017\n\u0015\uffc9\u0019\u001b\u0012\u001f\n\f\"\uffc9\uffd1ￛￒ\uffc9\u001b\u000e\f\u000e\u0012\u001f\u000e\r\uffc9 \u0012\u001d\u0011\u0018\u001e\u001d\uffc9\uffd1ￚￒ￪\ufff4￮\uffc9", View.MeasureSpec.getSize(0) + 50, 182 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr3);
        throw com.assaabloy.seos.c.j.x.c(((String) objArr3[0]).intern());
    }

    private com.assaabloy.seos.c.g.a e(com.assaabloy.seos.c.g gVar) {
        EccKeyPair eccKeyPairE = gVar.e().e();
        com.assaabloy.seos.access.internal.b.a aVar = this.d;
        SeosTag seosTag = f.d;
        gVar.g().a(this.b, this.c, eccKeyPairE, aVar.d(seosTag));
        com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c(new com.assaabloy.seos.access.internal.b.a(seosTag, eccKeyPairE.getPublicKey().uncompressedPoint()).d());
        int i = j + 99;
        h = i % 128;
        if (i % 2 != 0) {
            return cVar;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0170  */
    /* JADX WARN: Code duplicated, block: B:39:0x0171  */
    private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        char[] charArray;
        int i4;
        Throwable cause;
        long j2;
        if (str != null) {
            charArray = str.toCharArray();
            $11 = ($10 + 41) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i2];
        int i5 = 0;
        mVar.d = 0;
        $11 = ($10 + 3) % 128;
        while (true) {
            int i10 = mVar.d;
            if (i10 >= i2) {
                break;
            }
            char c = cArr[i10];
            mVar.e = c;
            char c2 = (char) (i3 + c);
            cArr2[i10] = c2;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(a);
                objArr2[i5] = Integer.valueOf(c2);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int keyRepeatTimeout = 1274 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int mode = View.MeasureSpec.getMode(i5) + 19;
                    j2 = 0;
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    byte b = (byte) i5;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, (byte) (b2 + 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, mode, edgeSlop, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    j2 = 0;
                }
                cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i5] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    byte b3 = (byte) i5;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1)), 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (4786 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), -1425669691, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i5 = 0;
            } catch (Throwable th2) {
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        if (i > 0) {
            mVar.c = i;
            char[] cArr3 = new char[i2];
            i4 = 0;
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            int i11 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i11, i11);
            int i12 = mVar.c;
            System.arraycopy(cArr3, i12, cArr2, 0, i2 - i12);
        } else {
            i4 = 0;
        }
        if (z) {
            char[] cArr4 = new char[i2];
            mVar.d = i4;
            while (true) {
                int i13 = mVar.d;
                if (i13 >= i2) {
                    break;
                }
                $10 = ($11 + 9) % 128;
                cArr4[i13] = cArr2[(i2 - i13) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - ExpandableListView.getPackedPositionGroup(0L), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19, (char) (4786 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), -1425669691, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $10 = ($11 + 119) % 128;
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    static void init$0() {
        $$a = new byte[]{107, 8, -89, -111};
        $$b = 53;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        return e(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (r8.d.c(com.assaabloy.seos.c.b.f.b) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        r0 = com.assaabloy.seos.c.b.h.j + 43;
        com.assaabloy.seos.c.b.h.h = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if ((r0 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        return b(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        b(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        r7 = new java.lang.Object[1];
        f(8 - (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), true, "\uffff\u0004\u0007￼\u0011\t￤\u0000\u000f￼\u0007\u000b\b\u0000\u000fﾻ\t\n\u0004\u000f￼\ufffe\u0004\u000f\t\u0000\u0003\u000f\u0010￼ﾻ", android.text.TextUtils.indexOf((java.lang.CharSequence) com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, '0') + 32, android.view.View.combineMeasuredStates(0, 0) + 196, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        throw com.assaabloy.seos.c.j.x.a(((java.lang.String) r7[0]).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r8.d.c(com.assaabloy.seos.c.b.f.d) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        if (r8.d.c(com.assaabloy.seos.c.b.f.d) != false) goto L9;
     */
    @Override // com.assaabloy.seos.c.b.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g r9) throws java.lang.Throwable {
        /*
            r8 = this;
            int r0 = com.assaabloy.seos.c.b.h.h
            int r0 = r0 + 81
            int r1 = r0 % 128
            com.assaabloy.seos.c.b.h.j = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L1b
            com.assaabloy.seos.access.internal.b.a r0 = r8.d
            com.assaabloy.seos.access.domain.SeosTag r2 = com.assaabloy.seos.c.b.f.d
            boolean r0 = r0.c(r2)
            r2 = 79
            int r2 = r2 / r1
            if (r0 == 0) goto L2a
            goto L25
        L1b:
            com.assaabloy.seos.access.internal.b.a r0 = r8.d
            com.assaabloy.seos.access.domain.SeosTag r2 = com.assaabloy.seos.c.b.f.d
            boolean r0 = r0.c(r2)
            if (r0 == 0) goto L2a
        L25:
            com.assaabloy.seos.c.g.a r8 = r8.e(r9)
            return r8
        L2a:
            com.assaabloy.seos.access.internal.b.a r0 = r8.d
            com.assaabloy.seos.access.domain.SeosTag r2 = com.assaabloy.seos.c.b.f.b
            boolean r0 = r0.c(r2)
            if (r0 == 0) goto L4a
            int r0 = com.assaabloy.seos.c.b.h.j
            int r0 = r0 + 43
            int r1 = r0 % 128
            com.assaabloy.seos.c.b.h.h = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L45
            com.assaabloy.seos.c.g.a r8 = r8.b(r9)
            return r8
        L45:
            r8.b(r9)
            r8 = 0
            throw r8
        L4a:
            float r8 = android.view.ViewConfiguration.getScrollFriction()
            r9 = 0
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            int r2 = 8 - r8
            java.lang.String r8 = ""
            r9 = 48
            int r8 = android.text.TextUtils.indexOf(r8, r9)
            int r5 = r8 + 32
            int r8 = android.view.View.combineMeasuredStates(r1, r1)
            int r6 = r8 + 196
            r8 = 1
            java.lang.Object[] r7 = new java.lang.Object[r8]
            r3 = 1
            java.lang.String r4 = "\uffff\u0004\u0007￼\u0011\t￤\u0000\u000f￼\u0007\u000b\b\u0000\u000fﾻ\t\n\u0004\u000f￼\ufffe\u0004\u000f\t\u0000\u0003\u000f\u0010￼ﾻ"
            f(r2, r3, r4, r5, r6, r7)
            r8 = r7[r1]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r8 = r8.intern()
            com.assaabloy.seos.c.a r8 = com.assaabloy.seos.c.j.x.a(r8)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.h.a(com.assaabloy.seos.c.g):com.assaabloy.seos.c.g.a");
    }
}
