package com.assaabloy.seos.c.b;

import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.AkeKeysetObject;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.util.SeosConstants;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class m implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] b;
    private static int g;
    private static int h;
    private final boolean a;
    private final boolean c;
    private final com.assaabloy.seos.access.internal.b.a d;
    private final KeyNumber e;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, byte r7, byte r8) {
        /*
            int r6 = r6 * 2
            int r0 = 1 - r6
            byte[] r1 = com.assaabloy.seos.c.b.m.$$a
            int r8 = r8 + 117
            int r7 = r7 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            int r7 = r7 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r3 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2a:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.m.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        g = 1;
        b = new char[]{31666, 31612, 31610, 31606, 31614, 31614, 31609, 31612, 31642, 31639, 31614, 31612, 31614, 31610, 31602, 31606, 31614, 31585, 31609, 31606, 31614, 31588, 31611, 31632, 31634, 31606, 31610, 31606, 31611, 31586, 31627, 31597, 31427, 31426, 31430, 31426, 31426, 31454, 31453, 31485, 31487, 31432, 31428, 31430, 31426, 31449, 31429, 31459, 31515, 31492, 31493, 31515, 31456, 31426, 31451, 31451, 31454, 31430, 31428, 31451, 31481, 31458, 31431, 31429, 31429, 31426, 31433, 31435, 31457, 31515, 31492, 31492, 31476, 31442, 31428, 31428, 31426, 31433, 31427, 31481, 31495, 31485, 31487, 31497, 31458, 31431, 31429, 31429, 31483, 31608, 31465, 31451, 31451, 31449, 31424, 31450, 31472, 31518, 31476, 31478, 31488, 31481, 31454, 31452, 31452, 31474, 31480, 31450, 31449, 31453, 31449, 31449, 31445, 31444, 31476, 31478, 31455, 31451, 31453, 31449, 31440, 31452, 31482, 31506, 31515, 31515, 31506, 31479, 31449, 31442, 31442, 31445, 31453, 31451, 31442, 31472, 31481, 31454, 31452, 31452, 31449, 31424, 31426, 31480, 31506, 31514, 31515};
    }

    public m(KeyNumber keyNumber, boolean z, com.assaabloy.seos.access.internal.b.a aVar, boolean z2) {
        this.e = keyNumber;
        this.a = z;
        this.d = aVar;
        this.c = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.assaabloy.seos.c.g.a b(com.assaabloy.seos.c.g gVar) throws Throwable {
        com.assaabloy.seos.c.c cVarG = gVar.g();
        EccKeyPair eccKeyPairC = cVarG.c().c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.r0
            @Override // com.assaabloy.seos.c.j.q
            public final Object get() {
                return m.d();
            }
        });
        byte[] bArrD = this.d.d(f.d);
        SymmetricKey symmetricKey = eccKeyPairC.deriveKeys(bArrD, com.assaabloy.seos.c.j.j.b(f.e, f.c(eccKeyPairC.getPublicKey()), f.d(bArrD)), 0).get((byte) 0);
        Object[] objArr = {gVar.e(), this.e};
        AkeKeysetObject akeKeysetObject = (AkeKeysetObject) com.assaabloy.seos.c.l.a((int) Runtime.getRuntime().maxMemory(), 291002192, Thread.activeCount(), -291002185, (int) Process.getStartElapsedRealtime(), objArr, (int) Process.getStartElapsedRealtime());
        com.assaabloy.seos.c.j.b.d dVar = (com.assaabloy.seos.c.j.b.d) com.assaabloy.seos.c.j.b.c(new Object[]{gVar, this.e, Boolean.valueOf(this.a), new e0(), akeKeysetObject}, -1799072000, (int) Runtime.getRuntime().freeMemory(), (int) Process.getElapsedCpuTime(), new Random().nextInt(), 1799072001, Thread.activeCount());
        byte[] bArrEncrypt = symmetricKey.encrypt(b.c(this.c, dVar.b, (AkeKeysetObject) dVar.d, new byte[0]).c(), com.assaabloy.seos.c.j.j.e(), true);
        cVarG.e(bArrD);
        com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c(new com.assaabloy.seos.access.internal.b.a(f.b, bArrEncrypt).d());
        int i = g + 11;
        h = i % 128;
        if (i % 2 == 0) {
            return cVar;
        }
        throw null;
    }

    private com.assaabloy.seos.c.g.a c(com.assaabloy.seos.c.g gVar) {
        EccKeyPair eccKeyPairE = gVar.e().e();
        gVar.g().d(this.e, this.a, eccKeyPairE);
        com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c(new com.assaabloy.seos.access.internal.b.a(f.d, eccKeyPairE.getPublicKey().uncompressedPoint()).d());
        int i = g + 29;
        h = i % 128;
        if (i % 2 == 0) {
            return cVar;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.assaabloy.seos.c.a d() throws Throwable {
        h = (g + 89) % 128;
        Object[] objArr = new Object[1];
        f(false, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000", new int[]{89, 58, 190, 0}, objArr);
        com.assaabloy.seos.c.a aVarC = com.assaabloy.seos.c.j.x.c(((String) objArr[0]).intern());
        h = (g + 3) % 128;
        return aVarC;
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        long j;
        int i;
        String str2 = str;
        int i2 = $11 + 25;
        $10 = i2 % 128;
        Object bytes = str2;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr = b;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            j = 0;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        int packedPositionGroup = 1934 - ExpandableListView.getPackedPositionGroup(0L);
                        int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 20;
                        char cResolveSizeAndState = (char) View.resolveSizeAndState(i3, i3, i3);
                        byte b2 = (byte) i3;
                        byte b3 = (byte) (b2 - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, pressedStateDuration, cResolveSizeAndState, -1365535612, false, $$c(b2, b3, (byte) (b3 + 4)), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    bArr = bArr;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        } else {
            j = 0;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            $10 = ($11 + 115) % 128;
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c = 0;
            while (true) {
                int i13 = sVar.e;
                if (i13 >= i5) {
                    break;
                }
                $10 = ($11 + 35) % 128;
                if (bArr2[i13] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1658 - ImageFormat.getBitsPerPixel(0), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1), 1956421081, false, $$c(b4, b5, (byte) (-b5)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = (byte) (b10 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - KeyEvent.normalizeMetaState(0), 18 - (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1)), (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), -1206098790, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - (Process.myPid() >> 22), 55 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) View.MeasureSpec.getSize(0), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i14 = i5 - i11;
            System.arraycopy(cArr5, 0, cArr3, i14, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i14);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i5) {
                    break;
                }
                cArr6[i15] = cArr3[(i5 - i15) - 1];
                sVar.e = i15 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            int i16 = $10 + 83;
            $11 = i16 % 128;
            int i17 = i16 % 2;
            sVar.e = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i5) {
                    break;
                }
                cArr3[i18] = (char) (cArr3[i18] - iArr[2]);
                sVar.e = i18 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{24, -43, -50, 102};
        $$b = 138;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.assaabloy.seos.c.g.a d(com.assaabloy.seos.c.g gVar) throws Throwable {
        byte[] bArrUncompressedPoint;
        boolean z;
        g = (h + 1) % 128;
        com.assaabloy.seos.c.c cVarG = gVar.g();
        com.assaabloy.seos.c.j.r<EccKeyPair> rVarC = cVarG.c();
        com.assaabloy.seos.c.j.r<byte[]> rVarA = cVarG.a();
        if (!rVarC.b() || !rVarA.b()) {
            Object[] objArr = new Object[1];
            f(false, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000", new int[]{31, 58, 199, 41}, objArr);
            throw com.assaabloy.seos.c.j.x.c(((String) objArr[0]).intern());
        }
        EccKeyPair eccKeyPairC = rVarC.c();
        byte[] bArrC = rVarA.c();
        AkeKeysetObject akeKeysetObject = (AkeKeysetObject) com.assaabloy.seos.c.l.a((int) Runtime.getRuntime().maxMemory(), 291002192, Thread.activeCount(), -291002185, (int) Process.getStartElapsedRealtime(), new Object[]{gVar.e(), this.e}, (int) Process.getStartElapsedRealtime());
        com.assaabloy.seos.c.j.b.d dVar = (com.assaabloy.seos.c.j.b.d) com.assaabloy.seos.c.j.b.c(new Object[]{gVar, this.e, Boolean.valueOf(this.a), new e0(), akeKeysetObject}, -1799072000, (int) Runtime.getRuntime().freeMemory(), (int) Process.getElapsedCpuTime(), new Random().nextInt(), 1799072001, Thread.activeCount());
        AkeKeysetObject akeKeysetObject2 = (AkeKeysetObject) dVar.d;
        byte[] bArrD = this.d.d(f.b);
        b bVarC = b.c(this.c, dVar.b, akeKeysetObject2, new byte[0]);
        EccPrivateKey eccPrivateKeyC = com.assaabloy.seos.c.j.t.c(gVar.e(), gVar.b().c(), akeKeysetObject2.privateKey());
        byte[] bArrD2 = f.d(bArrC);
        byte[] bArrC2 = f.c(eccKeyPairC.getPublicKey());
        byte[] bArrD3 = bVarC.d();
        byte[] bArrD4 = f.d(bArrD3);
        Map<Byte, SymmetricKey> mapDeriveKeys = eccPrivateKeyC.deriveKeys(bArrC, com.assaabloy.seos.c.j.j.b(f.e, bArrD4, bArrD2), 1, 2);
        bVarC.d(mapDeriveKeys.get((byte) 1).decrypt(bArrD, com.assaabloy.seos.c.j.j.e(), true));
        try {
            bVarC.e();
            bArrUncompressedPoint = bVarC.b();
            z = true;
        } catch (Exception unused) {
            bArrUncompressedPoint = akeKeysetObject.ifdRootKey().uncompressedPoint();
            z = false;
        }
        byte[] bArrCmac = mapDeriveKeys.get((byte) 2).cmac(new byte[]{0});
        byte[] bArr = f.e;
        Map<Byte, SymmetricKey> mapDeriveKeys2 = eccKeyPairC.deriveKeys(bArrUncompressedPoint, com.assaabloy.seos.c.j.j.b(bArr, bArrD4, bArrD2, bArrC2, bArrCmac), f.b(akeKeysetObject2));
        byte[] bArrCmac2 = mapDeriveKeys2.get((byte) 6).cmac(com.assaabloy.seos.c.j.j.b(bArr, bArrD4, bArrD2, bArrC2, SeosConstants.getSeosRootOid()));
        SymmetricKey symmetricKey = mapDeriveKeys2.get((byte) 4);
        SymmetricKey symmetricKey2 = mapDeriveKeys2.get((byte) 6);
        SymmetricKey symmetricKey3 = mapDeriveKeys2.get((byte) 5);
        SymmetricKey symmetricKey4 = mapDeriveKeys2.get((byte) 7);
        com.assaabloy.seos.c.j.a.d dVar2 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
        int i = 130;
        if (symmetricKey3 != null) {
            int i2 = g + 53;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                i = 145;
            } else {
                i = 131;
            }
        }
        if (symmetricKey4 != null) {
            h = (g + 117) % 128;
            int i3 = i + 1;
            i = i3;
        }
        byte[] bArr2 = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), Integer.valueOf(com.assaabloy.seos.access.internal.b.a.d.tag()), (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), 224, dVar2}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        f.c(gVar, dVar.b, akeKeysetObject2, this.a, z, symmetricKey, symmetricKey2, com.assaabloy.seos.c.j.r.e(symmetricKey3), com.assaabloy.seos.c.j.r.e(symmetricKey4), bArrCmac2);
        gVar.g().a(com.assaabloy.seos.c.j.r.a(new com.assaabloy.seos.c.d.o(bArrD3, bArrUncompressedPoint)));
        return new com.assaabloy.seos.c.g.c(bArr2);
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) throws Throwable {
        int i = h + 99;
        g = i % 128;
        if (i % 2 == 0) {
            this.d.c(f.d);
            throw null;
        }
        com.assaabloy.seos.access.internal.b.a aVar = this.d;
        SeosTag seosTag = f.d;
        if (!aVar.c(seosTag)) {
            if (!this.d.c(f.b)) {
                Object[] objArr = new Object[1];
                f(true, "\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001", new int[]{0, 31, 32, 0}, objArr);
                throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
            }
            int i2 = h + 73;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                return d(gVar);
            }
            com.assaabloy.seos.c.g.a aVarD = d(gVar);
            int i3 = 90 / 0;
            return aVarD;
        }
        if (this.d.d(seosTag).length != 0) {
            com.assaabloy.seos.c.g.a aVarB = b(gVar);
            int i4 = h + 33;
            g = i4 % 128;
            if (i4 % 2 != 0) {
                return aVarB;
            }
            throw null;
        }
        int i5 = g + 93;
        h = i5 % 128;
        if (i5 % 2 == 0) {
            return c(gVar);
        }
        com.assaabloy.seos.c.g.a aVarC = c(gVar);
        int i10 = 30 / 0;
        return aVarC;
    }
}
