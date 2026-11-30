package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.KeyPermission;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class g implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static int d;
    private static int h;
    private final com.assaabloy.seos.c.j.r<KeyNumber> a;
    private final boolean c;
    private final com.assaabloy.seos.access.internal.b.a e;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, byte r7, byte r8) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 102
            byte[] r0 = com.assaabloy.seos.c.b.g.$$a
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r8 = r8 * 4
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r6 = r7
            r4 = r8
            r3 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r7 = r7 + 1
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r5
        L2c:
            int r7 = r7 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.g.$$c(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        h = 1;
        b = -2108220281;
    }

    public g(com.assaabloy.seos.c.j.r<KeyNumber> rVar, boolean z, byte[] bArr) throws Throwable {
        this.a = rVar;
        this.c = z;
        try {
            this.e = com.assaabloy.seos.access.internal.b.a.c(bArr);
        } catch (IllegalArgumentException unused) {
            Object[] objArr = new Object[1];
            f(2 - KeyEvent.normalizeMetaState(0), true, "\t￤\u0000\u000f￼\u0007\u000b\b\u0000\u000fﾻ\t\n\u0004\u000f￼\ufffe\u0004\u000f\t\u0000\u0003\u000f\u0010￼ﾻ\uffff\u0004\u0007￼\u0011", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 31, KeyEvent.getDeadChar(0, 0) + 148, objArr);
            throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0165  */
    /* JADX WARN: Code duplicated, block: B:46:0x016a  */
    /* JADX WARN: Code duplicated, block: B:48:0x016e  */
    /* JADX WARN: Code duplicated, block: B:51:0x017a  */
    /* JADX WARN: Multi-variable type inference failed */
    private byte[] c(com.assaabloy.seos.c.g gVar, com.assaabloy.seos.c.d.a aVar, com.assaabloy.seos.access.internal.b.a aVar2, com.assaabloy.seos.c.d.d dVar, com.assaabloy.seos.c.d.d dVar2, com.assaabloy.seos.c.c cVar) throws Throwable {
        SymmetricKey symmetricKey;
        com.assaabloy.seos.c.d.d dVarC;
        com.assaabloy.seos.c.d.d dVar3;
        com.assaabloy.seos.c.d.a aVar3;
        com.assaabloy.seos.c.d.d dVar4;
        int iPow;
        int i;
        if (!cVar.c(dVar.getKeyNumber())) {
            Object[] objArr = new Object[1];
            f(34 - (ViewConfiguration.getScrollBarSize() >> 8), false, "ￅￍￖￎ\uffd1ￅ\u0014\u0017ￅ\u001c\u000e\u0019\rￅ\u0012\u000e\u0018\u0012\u0006\u0019\b\r\u000e\u0013\fￅ\u0010\n\u001eￅ\u0017\n\u000b\u0018￬\n\u0013\n\u0017\u0006\u0011ￅ\u0006\u001a\u0019\r\n\u0013\u0019\u000e\b\u0006\u0019\nￅￍￗￎￅ\u0017\n\b\n\u000e\u001b\n\tￅ\u001c\u000e\u0019\r\u0014\u001a\u0019", 75 - Drawable.resolveOpacity(0, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 138, objArr);
            throw com.assaabloy.seos.c.j.x.c(((String) objArr[0]).intern());
        }
        byte[] bArrE = com.assaabloy.seos.c.j.l.e(40);
        byte[] bArrCopyOf = Arrays.copyOf(bArrE, bArrE.length - 8);
        byte[] bArrD = aVar2.d(com.assaabloy.seos.access.internal.b.a.b);
        if (bArrD.length >= 40) {
            bArrE = bArrD;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrE, bArrE.length - 8, bArrE.length);
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrE, bArrE.length - 8);
        SymmetricKey symmetricKey2 = (SymmetricKey) com.assaabloy.seos.c.d.d.e(2142706779, -2142706778, new Random().nextInt(1674644479), Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime(), new Object[]{dVar}, (int) SystemClock.elapsedRealtime());
        byte[] bArrCmac = symmetricKey2.cmac(bArrCopyOf2);
        boolean zB = com.assaabloy.seos.c.j.j.b(bArrCopyOfRange, bArrCmac != null ? Arrays.copyOf(bArrCmac, 8) : null);
        if (zB) {
            bArrCopyOf = bArrCopyOf2;
        }
        SymmetricKey symmetricKeyE = dVar.e();
        com.assaabloy.seos.c.j.e eVar = new com.assaabloy.seos.c.j.e(symmetricKeyE.decrypt(bArrCopyOf, new byte[symmetricKeyE.algorithm().blockSize()], false));
        byte[] bArrA = eVar.a(8);
        byte[] bArrA2 = eVar.a(8);
        byte[] bArrA3 = eVar.a(16);
        AuthenticationKeysetFlags authenticationKeysetFlags = (AuthenticationKeysetFlags) dVar.getKeyFlags();
        byte[] bArrCopy = authenticationKeysetFlags.isPseudoRandomMode() ? ArrayUtils.copy(c(authenticationKeysetFlags.pseudoRandomSeed(), symmetricKeyE, symmetricKey2).b) : gVar.u().d();
        boolean zD = cVar.d(gVar.e(), dVar, dVar2, new com.assaabloy.seos.c.e(new KeyPermission(dVar.getKeyNumber(), this.c, authenticationKeysetFlags.isOptional()), authenticationKeysetFlags), aVar.a(), zB, bArrA, bArrA3, bArrA2, bArrCopy);
        if (zD) {
            symmetricKey = symmetricKey2;
        } else {
            symmetricKeyE = dVar2.e();
            symmetricKey = (SymmetricKey) com.assaabloy.seos.c.d.d.e(2142706779, -2142706778, new Random().nextInt(1674644479), Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime(), new Object[]{dVar2}, (int) SystemClock.elapsedRealtime());
        }
        com.assaabloy.seos.access.internal.b.a aVarD = com.assaabloy.seos.access.internal.b.e.d(new SymmetricKeyPair(symmetricKeyE, symmetricKey), bArrA2, bArrA, bArrCopy);
        boolean z = authenticationKeysetFlags.isPseudoRandomMode() && zD;
        int iG = dVar.g();
        boolean z2 = (iG != 0 && zD) || !(iG == 15 || zD);
        com.assaabloy.seos.c.c.g gVarH = gVar.h();
        if (z) {
            if (z) {
                dVarC = dVar.j();
            } else {
                dVarC = dVar;
            }
            if (z2) {
                dVarC = dVarC.c(zD);
            }
            dVar3 = dVar;
            aVar3 = aVar;
            if (dVar3 != dVar2) {
                gVarH.c(aVar3, dVarC);
                dVar4 = dVarC;
            } else {
                dVar4 = dVar3;
            }
        } else {
            int i2 = h + 85;
            d = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (z2) {
                if (z) {
                    dVarC = dVar.j();
                } else {
                    dVarC = dVar;
                }
                if (z2) {
                    dVarC = dVarC.c(zD);
                }
                dVar3 = dVar;
                aVar3 = aVar;
                if (dVar3 != dVar2) {
                    gVarH.c(aVar3, dVarC);
                    dVar4 = dVarC;
                }
            } else {
                dVar3 = dVar;
                aVar3 = aVar;
            }
            dVar4 = dVar3;
        }
        int iG2 = dVar4.g();
        if (iG2 > 0) {
            int i3 = h + 5;
            d = i3 % 128;
            if (i3 % 2 != 0) {
                iPow = (int) Math.pow(2.0d, iG2);
                i = 1;
            } else {
                iPow = (int) Math.pow(2.0d, iG2);
                i = 0;
            }
            while (i < iPow) {
                try {
                    Thread.sleep(110L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                i++;
            }
        }
        com.assaabloy.seos.c.j.b.c(new Object[]{gVar, gVarH, aVar3, dVar4, Boolean.valueOf(this.c), Boolean.valueOf(zD)}, -1445410833, new Random().nextInt(1875731464), (int) Process.getStartElapsedRealtime(), Process.myPid(), 1445410833, Process.myPid());
        gVar.a(gVarH);
        return aVarD.d();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x01cf  */
    private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        char[] charArray;
        int i4;
        Throwable cause;
        if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 7) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i2];
        int i5 = 0;
        mVar.d = 0;
        while (true) {
            int i10 = mVar.d;
            if (i10 >= i2) {
                break;
            }
            $10 = ($11 + 97) % 128;
            char c = cArr[i10];
            mVar.e = c;
            char c2 = (char) (i3 + c);
            cArr2[i10] = c2;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(b);
                objArr2[i5] = Integer.valueOf(c2);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 1274;
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                    char c3 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                    byte b2 = (byte) i5;
                    byte b3 = b2;
                    String str$$c = $$c(b2, b3, b3);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop, maximumFlingVelocity, c3, 852698796, false, str$$c, new Class[]{cls, cls});
                }
                cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i5] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    int i11 = i5;
                    int defaultSize = View.getDefaultSize(i11, i11) + 1161;
                    int packedPositionGroup = ExpandableListView.getPackedPositionGroup(r10) + 19;
                    char c4 = (char) ((ExpandableListView.getPackedPositionForGroup(i11) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(i11) == 0 ? 0 : -1)) + 4786);
                    byte b4 = (byte) ($$b & 5);
                    byte b5 = (byte) (b4 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize, packedPositionGroup, c4, -1425669691, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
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
            int i12 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i12, i12);
            int i13 = mVar.c;
            System.arraycopy(cArr3, i13, cArr2, 0, i2 - i13);
        } else {
            i4 = 0;
        }
        if (z) {
            char[] cArr4 = new char[i2];
            mVar.d = i4;
            while (true) {
                int i14 = mVar.d;
                if (i14 >= i2) {
                    break;
                }
                int i15 = $10 + 107;
                $11 = i15 % 128;
                if (i15 % 2 == 0) {
                    cArr4[i14] = cArr2[i2 % i14];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1161;
                        int iLastIndexOf = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        char threadPriority = (char) (4786 - ((Process.getThreadPriority(0) + 20) >> 6));
                        byte b10 = (byte) ($$b & 5);
                        byte b11 = (byte) (b10 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, iLastIndexOf, threadPriority, -1425669691, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr4[i14] = cArr2[(i2 - i14) - 1];
                    Object[] objArr5 = {mVar, mVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE4 == null) {
                        int i16 = 1162 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 19;
                        char c5 = (char) (4786 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                        byte b12 = (byte) ($$b & 5);
                        byte b13 = (byte) (b12 - 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i16, doubleTapTimeout, c5, -1425669691, false, $$c(b12, b13, b13), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
            cArr2 = cArr4;
        }
        String str2 = new String(cArr2);
        $10 = ($11 + 95) % 128;
        objArr[0] = str2;
    }

    static void init$0() {
        $$a = new byte[]{44, -27, 107, SeosApduFactory.INS_CORE_ADMINISTRATION};
        $$b = 51;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) throws Throwable {
        KeyNumber keyNumberC = this.a.c(KeyNumber.KEY_0);
        com.assaabloy.seos.c.l lVarD = gVar.d();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        com.assaabloy.seos.c.d.d dVar = (com.assaabloy.seos.c.d.d) com.assaabloy.seos.c.l.a(iFreeMemory, -1706327435, iElapsedRealtime, 1706327446, (int) Runtime.getRuntime().totalMemory(), new Object[]{lVarD, keyNumberC}, elapsedCpuTime);
        boolean z = this.c;
        com.assaabloy.seos.c.j.b.d dVar2 = (com.assaabloy.seos.c.j.b.d) com.assaabloy.seos.c.j.b.c(new Object[]{gVar, keyNumberC, Boolean.valueOf(z), new com.assaabloy.seos.c.j.c() { // from class: com.assaabloy.seos.c.b.f0
            @Override // com.assaabloy.seos.c.j.c
            public final Object apply(Object obj, Object obj2) {
                return ((com.assaabloy.seos.c.d.a) obj).authenticationKey((KeyNumber) obj2);
            }
        }, dVar}, -1799072000, (int) Runtime.getRuntime().freeMemory(), (int) Process.getElapsedCpuTime(), new Random().nextInt(), 1799072001, Thread.activeCount());
        com.assaabloy.seos.c.j.b.d dVar3 = new com.assaabloy.seos.c.j.b.d(lVarD, dVar);
        if (this.a.b()) {
            int i = d + 61;
            h = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        } else {
            dVar2 = dVar3;
        }
        com.assaabloy.seos.c.d.d dVar4 = (com.assaabloy.seos.c.d.d) dVar2.d;
        com.assaabloy.seos.access.internal.b.a aVar = this.e;
        SeosTag seosTag = com.assaabloy.seos.access.internal.b.a.a;
        if (!aVar.c(seosTag)) {
            if (this.e.c(com.assaabloy.seos.access.internal.b.a.b)) {
                return new com.assaabloy.seos.c.g.c(c(gVar, dVar2.b, this.e, dVar4, dVar, gVar.g()));
            }
            Object[] objArr = new Object[1];
            f(Color.green(0) + 4, false, "\u0000�\u0010�￥\n\uffff\u000b\u000e\u000e\u0001\uffff\u0010ﾼ�\u0011\u0010\u0004\u0001\n\u0010\u0005\uffff�\u0010\u0005\u000b\nﾼ", 29 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 146 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr);
            throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
        }
        byte[] bArrA = a(gVar.u(), (AuthenticationKeysetFlags) dVar4.getKeyFlags(), dVar4.e(), (SymmetricKey) com.assaabloy.seos.c.d.d.e(2142706779, -2142706778, new Random().nextInt(1674644479), Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime(), new Object[]{dVar4}, (int) SystemClock.elapsedRealtime()));
        gVar.g().b(keyNumberC, this.c, bArrA);
        com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c(new com.assaabloy.seos.access.internal.b.a(seosTag, bArrA).d(), StatusWord.NO_ERROR, true);
        d = (h + 71) % 128;
        return cVar;
    }

    public static class d implements ac<g> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static boolean a;
        private static int b;
        private static char[] c;
        private static long d;
        private static boolean e;
        private static int f;
        private static int g;
        private static int h;
        private static char j;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r6, int r7, short r8) {
            /*
                int r8 = r8 * 3
                int r0 = r8 + 1
                byte[] r1 = com.assaabloy.seos.c.b.g.d.$$a
                int r7 = r7 * 2
                int r7 = 3 - r7
                int r6 = r6 + 103
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L16
                r6 = r8
                r3 = r1
                r4 = r2
                r1 = r7
                goto L2d
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r6
                int r7 = r7 + 1
                r0[r3] = r4
                if (r3 != r8) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L24:
                int r3 = r3 + 1
                r4 = r1[r7]
                r5 = r1
                r1 = r7
                r7 = r4
                r4 = r3
                r3 = r5
            L2d:
                int r7 = -r7
                int r6 = r6 + r7
                r7 = r1
                r1 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.g.d.$$c(int, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            f = 0;
            g = 1;
            c = new char[]{10288, 10441, 10300, 10274, 10484, 10303, 10445, 10447, 10301, 10296, 10289, 10302, 10273, 10290, 10493, 10490, 10434, 10458, 10292, 10298, 10294, 10446, 10299, 10479, 10293, 10295, 10291, 10453, 10449, 10444, 10476, 10463, 10465};
            b = 359803050;
            e = true;
            a = true;
            d = -5063132714524906105L;
            h = 1482040544;
            j = (char) 28039;
        }

        private static void i(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
            String str3 = str2;
            int i2 = $11;
            int i3 = i2 + 37;
            $10 = i3 % 128;
            Object bytes = str3;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (str3 != null) {
                $10 = (i2 + 37) % 128;
                bytes = str3.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.i iVar = new com.e.b.i();
            char[] cArr = c;
            Class cls = Integer.TYPE;
            float f2 = 0.0f;
            if (cArr != null) {
                $11 = ($10 + 95) % 128;
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i4 = 0;
                while (i4 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i4])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE == null) {
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > f2 ? 1 : (AudioTrack.getMaxVolume() == f2 ? 0 : -1)) + 281, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 47, (char) ExpandableListView.getPackedPositionGroup(0L), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr2[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i4++;
                        $11 = ($10 + 81) % 128;
                        f2 = 0.0f;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr = cArr2;
            }
            Object[] objArr3 = {Integer.valueOf(b)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
            if (objE2 == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1678 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 19 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (Color.argb(0, 0, 0, 0) + 8384), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            if (a) {
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr3 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i5 = iVar.a;
                    int i10 = iVar.d;
                    if (i5 >= i10) {
                        objArr[0] = new String(cArr3);
                        return;
                    }
                    cArr3[i5] = (char) (cArr[bArr[(i10 - 1) - i5] + i] - iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 236, View.getDefaultSize(0, 0) + 46, (char) (Color.green(0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    $11 = ($10 + 101) % 128;
                }
            } else if (e) {
                int length3 = charArray.length;
                iVar.d = length3;
                char[] cArr4 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    $10 = ($11 + 29) % 128;
                    cArr4[i11] = (char) (cArr[charArray[(i12 - 1) - i11] - i] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((KeyEvent.getMaxKeyCode() >> 16) + 236, 46 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (41138 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr5 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i13 = iVar.a;
                    int i14 = iVar.d;
                    if (i13 >= i14) {
                        objArr[0] = new String(cArr5);
                        return;
                    } else {
                        cArr5[i13] = (char) (cArr[iArr[(i14 - 1) - i13] - i] - iIntValue);
                        iVar.a = i13 + 1;
                    }
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{88, -35, 81, 42};
            $$b = 251;
        }

        private static void k(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            float f2;
            $10 = ($11 + 37) % 128;
            char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
            if (str2 != null) {
                $10 = ($11 + 59) % 128;
                charArray = str2.toCharArray();
            } else {
                charArray = str2;
            }
            char[] cArr = charArray;
            char[] charArray3 = str != null ? str.toCharArray() : str;
            com.e.b.h hVar = new com.e.b.h();
            int length = charArray2.length;
            char[] cArr2 = new char[length];
            int length2 = charArray3.length;
            char[] cArr3 = new char[length2];
            int i2 = 0;
            System.arraycopy(charArray2, 0, cArr2, 0, length);
            System.arraycopy(charArray3, 0, cArr3, 0, length2);
            cArr2[0] = (char) (cArr2[0] ^ c2);
            int i3 = 2;
            cArr3[2] = (char) (cArr3[2] + ((char) i));
            int length3 = cArr.length;
            char[] cArr4 = new char[length3];
            hVar.d = 0;
            $10 = ($11 + 33) % 128;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - ExpandableListView.getPackedPositionGroup(0L), 17 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (59307 - ((byte) KeyEvent.getModifierMetaStateMask())), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        f2 = 0.0f;
                        byte b2 = (byte) i2;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i2, i2) + 1200, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18, (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1884845281, false, $$c((byte) ($$b & 14), b2, b2), new Class[]{Object.class});
                    } else {
                        f2 = 0.0f;
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i4 = cArr2[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                    objArr4[1] = Integer.valueOf(i4);
                    objArr4[i2] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b3 = (byte) i2;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(i2) > f2 ? 1 : (TypedValue.complexToFloat(i2) == f2 ? 0 : -1)) + 2138, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 20, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), -668933860, false, $$c((byte) ($$b & 13), b3, b3), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i5 = cArr2[iIntValue2] * 32718;
                    int i10 = i3;
                    Object[] objArr5 = new Object[i10];
                    objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                    objArr5[0] = Integer.valueOf(i5);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b4 = (byte) 0;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 2040, 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) View.MeasureSpec.getMode(0), 1325999519, false, $$c((byte) ($$b & 22), b4, b4), new Class[]{cls, cls});
                    }
                    cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr2[iIntValue2] = c3;
                    int i11 = hVar.d;
                    cArr4[i11] = (char) (((((long) (c3 ^ cArr[i11])) ^ (d ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) h) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) j) ^ (-5063132714524906105L)))));
                    hVar.d = i11 + 1;
                    i3 = i10;
                    i2 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr4);
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            int i = g + 5;
            f = i % 128;
            if (i % 2 != 0) {
                bVar.n();
                throw null;
            }
            if (!bVar.n() || bVar.c() != -121) {
                return false;
            }
            f = (g + 107) % 128;
            if (bVar.b() != 0) {
                return false;
            }
            f = (g + 87) % 128;
            return true;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            f = (g + 87) % 128;
            g gVarB = b(bVar, bArr);
            int i = g + 87;
            f = i % 128;
            if (i % 2 == 0) {
                return gVarB;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean e() {
            int i = g + 63;
            f = i % 128;
            return i % 2 == 0;
        }

        private static g b(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            com.assaabloy.seos.c.j.r rVarE;
            boolean zIsGlobalKeyRef;
            f = (g + 17) % 128;
            byte bA = bVar.a();
            try {
                zIsGlobalKeyRef = KeyNumber.isGlobalKeyRef(bA);
                rVarE = com.assaabloy.seos.c.j.r.a(KeyNumber.fromKeyRef(bA));
            } catch (EnumConstantNotPresentException | IllegalArgumentException unused) {
                rVarE = com.assaabloy.seos.c.j.r.e();
                zIsGlobalKeyRef = false;
            }
            if (bVar.m()) {
                int i = g + 83;
                f = i % 128;
                if (i % 2 != 0) {
                    rVarE = com.assaabloy.seos.c.j.r.e();
                    int i2 = 69 / 0;
                } else {
                    rVarE = com.assaabloy.seos.c.j.r.e();
                }
            }
            return new g(rVarE, zIsGlobalKeyRef, bArr);
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] b(android.content.Context r29, int r30, int r31) {
            /*
                Method dump skipped, instruction units count: 1294
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.g.d.b(android.content.Context, int, int):java.lang.Object[]");
        }
    }

    private static byte[] a(com.assaabloy.seos.c.j.l lVar, AuthenticationKeysetFlags authenticationKeysetFlags, SymmetricKey symmetricKey, SymmetricKey symmetricKey2) {
        int i = h + 71;
        d = i % 128;
        if (i % 2 != 0) {
            authenticationKeysetFlags.isPseudoRandomMode();
            throw null;
        }
        if (authenticationKeysetFlags.isPseudoRandomMode()) {
            return ArrayUtils.copy(c(authenticationKeysetFlags.pseudoRandomSeed(), symmetricKey, symmetricKey2).c);
        }
        byte[] bArrB = lVar.b();
        int i2 = d + 77;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return bArrB;
        }
        throw null;
    }

    private static com.assaabloy.seos.access.internal.b.g.e c(short s, SymmetricKey symmetricKey, SymmetricKey symmetricKey2) throws IOException {
        com.assaabloy.seos.access.internal.b.g.e eVarA = com.assaabloy.seos.access.internal.b.g.a(new SymmetricKeyPair(symmetricKey, symmetricKey2), s);
        int i = h + 87;
        d = i % 128;
        if (i % 2 == 0) {
            return eVarA;
        }
        throw null;
    }
}
