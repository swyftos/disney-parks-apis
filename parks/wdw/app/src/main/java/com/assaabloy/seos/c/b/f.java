package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.AkeKeysetObject;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.KeyPermission;
import com.assaabloy.seos.access.domain.KeysetObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosConstants;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class f implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    static final SeosTag b;
    private static final SeosTag c;
    static final SeosTag d;
    static final byte[] e;
    private static int g;
    private static long i;
    private static int k;
    private static int l;
    private static int m;
    private static char n;
    private static int o;
    private final com.assaabloy.seos.access.internal.b.a a;
    private final boolean f;
    private final boolean h;
    private final KeyNumber j;

    public static class a implements ac<z> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static long c;
        private static int d;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r7, int r8, short r9) {
            /*
                int r7 = r7 + 4
                int r9 = r9 * 57
                int r9 = 122 - r9
                byte[] r0 = com.assaabloy.seos.c.b.f.a.$$a
                int r8 = r8 * 3
                int r8 = r8 + 1
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L16
                r9 = r7
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2d
            L16:
                r3 = r2
            L17:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r8) goto L24
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L24:
                int r7 = r7 + 1
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r3
                r3 = r0
                r0 = r6
            L2d:
                int r7 = -r7
                int r7 = r7 + r0
                r0 = r9
                r9 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.f.a.$$c(short, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            b = 0;
            d = 1;
            c = 7722861394732451517L;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x021f  */
        /* JADX WARN: Code duplicated, block: B:51:0x0220  */
        /* JADX WARN: Code duplicated, block: B:8:0x0015  */
        /* JADX WARN: Code duplicated, block: B:9:0x0022  */
        private static void f(String str, int i, Object[] objArr) throws Throwable {
            Object charArray;
            Throwable cause;
            float f;
            long j;
            int i2 = $10 + 119;
            $11 = i2 % 128;
            int i3 = 0;
            if (i2 % 2 == 0) {
                int i4 = 31 / 0;
                if (str != null) {
                    charArray = str.toCharArray();
                    $11 = ($10 + 17) % 128;
                } else {
                    charArray = str;
                }
            } else if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 17) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = (char[]) charArray;
            com.e.b.j jVar = new com.e.b.j();
            jVar.c = i;
            int length = cArr.length;
            long[] jArr = new long[length];
            jVar.d = 0;
            $11 = ($10 + 15) % 128;
            while (true) {
                int i5 = jVar.d;
                if (i5 >= cArr.length) {
                    break;
                }
                int i10 = $11 + 109;
                $10 = i10 % 128;
                int i11 = i10 % 2;
                Class cls = Integer.TYPE;
                if (i11 != 0) {
                    char c2 = cArr[i5];
                    try {
                        Object[] objArr2 = new Object[3];
                        objArr2[2] = jVar;
                        objArr2[1] = jVar;
                        objArr2[i3] = Integer.valueOf(c2);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                        if (objE == null) {
                            f = 0.0f;
                            j = -7096014240360990763L;
                            byte b2 = (byte) (-1);
                            byte b3 = (byte) (b2 + 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1237 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), View.combineMeasuredStates(i3, i3) + 19, (char) ExpandableListView.getPackedPositionType(0L), 699471353, false, $$c(b2, b3, b3), new Class[]{cls, Object.class, Object.class});
                        } else {
                            f = 0.0f;
                            j = -7096014240360990763L;
                        }
                        jArr[i5] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() * (c | j);
                        Object[] objArr3 = new Object[2];
                        objArr3[1] = jVar;
                        objArr3[i3] = jVar;
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                        if (objE2 == null) {
                            byte b4 = (byte) (-1);
                            byte b5 = (byte) (b4 + 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (TypedValue.complexToFloat(i3) > f ? 1 : (TypedValue.complexToFloat(i3) == f ? 0 : -1)), (ViewConfiguration.getTouchSlop() >> 8) + 19, (char) (8784 - (ViewConfiguration.getPressedStateDuration() >> 16)), 15327058, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE2).invoke(null, objArr3);
                        i3 = i3;
                    } catch (Throwable th2) {
                        cause = th2.getCause();
                        if (cause != null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    int i12 = i3;
                    char c3 = cArr[i5];
                    Object[] objArr4 = new Object[3];
                    objArr4[2] = jVar;
                    objArr4[1] = jVar;
                    objArr4[i12] = Integer.valueOf(c3);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE3 == null) {
                        byte b10 = (byte) (-1);
                        byte b11 = (byte) (b10 + 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.rgb(i12, i12, i12) + 16778452, 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 699471353, false, $$c(b10, b11, b11), new Class[]{cls, Object.class, Object.class});
                    }
                    jArr[i5] = ((Long) ((Method) objE3).invoke(null, objArr4)).longValue() ^ (c ^ (-7096014240360990763L));
                    Object[] objArr5 = {jVar, jVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE4 == null) {
                        byte b12 = (byte) (-1);
                        byte b13 = (byte) (b12 + 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(975 - ((byte) KeyEvent.getModifierMetaStateMask()), (ViewConfiguration.getPressedStateDuration() >> 16) + 19, (char) (8784 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 15327058, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    i3 = 0;
                }
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            char[] cArr2 = new char[length];
            jVar.d = 0;
            while (true) {
                int i13 = jVar.d;
                if (i13 >= cArr.length) {
                    objArr[0] = new String(cArr2);
                    return;
                }
                cArr2[i13] = (char) jArr[i13];
                Object[] objArr6 = {jVar, jVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE5 == null) {
                    byte b14 = (byte) (-1);
                    byte b15 = (byte) (b14 + 1);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 976, KeyEvent.getDeadChar(0, 0) + 19, (char) (8784 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 15327058, false, $$c(b14, b15, (byte) (b15 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
                $11 = ($10 + 83) % 128;
            }
        }

        static void init$0() {
            $$a = new byte[]{97, 67, 11, -59};
            $$b = 89;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            byte b2 = (byte) (bVar.b() & (-65));
            if (bVar.o() && bVar.c() == -121 && (b2 == 1 || b2 == 2 || b2 == -126)) {
                b = (d + 25) % 128;
                return true;
            }
            d = (b + 89) % 128;
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.assaabloy.seos.access.domain.KeyNumber] */
        @Override // com.assaabloy.seos.c.b.ac
        public final z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) throws Throwable {
            com.assaabloy.seos.access.internal.b.a aVarC;
            boolean z;
            boolean z2;
            byte bA = bVar.a();
            long j = 0;
            try {
                KeyNumber keyNumberFromKeyRef = KeyNumber.fromKeyRef(bA);
                int i = d + 119;
                b = i % 128;
                try {
                    if (i % 2 != 0) {
                        aVarC = com.assaabloy.seos.access.internal.b.a.c(bArr);
                        int i2 = 71 / 0;
                    } else {
                        aVarC = com.assaabloy.seos.access.internal.b.a.c(bArr);
                    }
                    j = KeyNumber.KEY_GENESIS_AKE;
                    if (keyNumberFromKeyRef == j || KeyNumber.isGlobalKeyRef(bVar.a())) {
                        d = (b + 125) % 128;
                        z = true;
                    } else {
                        z = false;
                    }
                    byte b2 = (byte) (bVar.b() & (-65));
                    if (bVar.b() != b2) {
                        z2 = true;
                    } else {
                        d = (b + 3) % 128;
                        z2 = false;
                    }
                    if (b2 == -126) {
                        return new m(keyNumberFromKeyRef, z, aVarC, z2);
                    }
                    if (b2 == 1) {
                        return new f(keyNumberFromKeyRef, z, aVarC, z2);
                    }
                    if (b2 == 2) {
                        return new h(keyNumberFromKeyRef, z, aVarC, z2);
                    }
                    Object[] objArr = new Object[1];
                    f("焪\ue4de嫩냻⛄鱃\uf253栮\ude11㗴ꯄǌ瞩\ued82䍧륋⼬蕛\uf8fc滔쒠㪀邏٨籎퉣䠧뿒ᗹ诿\ue186坬쵸⍎餽", 38371 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr);
                    throw com.assaabloy.seos.c.j.x.b(((String) objArr[0]).intern());
                } catch (IllegalArgumentException e) {
                    StringBuilder sb = new StringBuilder();
                    int i3 = (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 34840;
                    Object[] objArr2 = new Object[1];
                    f("焩滑愮\ue94b兩\ud97b䆊즮㇃맨⇦ꠒါ顃\u0016衫\uf09d碬\ue0da棟탽嬑쌫䭷덝㭸ꎎ⮭鎻ᯏ菫ਊ爬恵戚", i3, objArr2);
                    sb.append(((String) objArr2[0]).intern());
                    sb.append(e.getMessage());
                    throw com.assaabloy.seos.c.j.x.a(sb.toString());
                }
            } catch (EnumConstantNotPresentException unused) {
                StringBuilder sb2 = new StringBuilder();
                Object[] objArr3 = new Object[1];
                f("無ృ讔ۆ萐͘麒ᶫ鬫ᙠ閣Ⴟ긦ⶌ\ua8c8☆ꕊₘ뿜㴔롩㟻늦", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 32068, objArr3);
                sb2.append(((String) objArr3[0]).intern());
                sb2.append(HexUtils.toHex(bA));
                throw com.assaabloy.seos.c.j.x.a(sb2.toString());
            }
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean e() {
            d = (b + 5) % 128;
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.seos.c.b.f.$$a
            int r6 = 121 - r6
            int r7 = r7 * 3
            int r1 = r7 + 1
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r0
            r0 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r6 = -r6
            int r8 = r8 + 1
            int r6 = r6 + r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.f.$$c(short, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        m = 0;
        l = 1;
        o = 0;
        k = 1;
        e();
        c = new SeosTag(160);
        b = new SeosTag(128);
        d = new SeosTag(129);
        e = new byte[]{9, 9};
        int i2 = l + 41;
        m = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
    }

    public f(KeyNumber keyNumber, boolean z, com.assaabloy.seos.access.internal.b.a aVar, boolean z2) {
        this.j = keyNumber;
        this.f = z;
        this.a = aVar;
        this.h = z2;
    }

    static byte[] b(AkeKeysetObject akeKeysetObject) {
        o = (k + 15) % 128;
        if (akeKeysetObject.getKeyFlags().isDynamicKekRequired()) {
            return new byte[]{4, 6, 5, 7};
        }
        byte[] bArr = {4, 6};
        o = (k + 7) % 128;
        return bArr;
    }

    static com.assaabloy.seos.c.g.a c(com.assaabloy.seos.c.g gVar, com.assaabloy.seos.c.d.a aVar, AkeKeysetObject akeKeysetObject, AkeKeysetObject akeKeysetObject2, EccKeyPair eccKeyPair, boolean z, byte[] bArr, b bVar, boolean z2) {
        byte[] bArrUncompressedPoint;
        boolean z3;
        EccPublicKey eccPublicKeyIfdRootKey;
        boolean z4;
        Object objA;
        try {
            bVar.e();
            bArrUncompressedPoint = bVar.b();
            z3 = true;
        } catch (Exception unused) {
            bArrUncompressedPoint = akeKeysetObject2.ifdRootKey().uncompressedPoint();
            z3 = false;
        }
        try {
            eccPublicKeyIfdRootKey = gVar.e().a(bArr);
            z4 = z3;
        } catch (Exception unused2) {
            eccPublicKeyIfdRootKey = akeKeysetObject2.ifdRootKey();
            z4 = false;
        }
        byte[] bArrD = d(bArrUncompressedPoint);
        byte[] bArrC = c(eccKeyPair.getPublicKey());
        byte[] bArr2 = e;
        Map<Byte, SymmetricKey> mapDeriveKeys = eccKeyPair.deriveKeys(bArrUncompressedPoint, com.assaabloy.seos.c.j.j.b(bArr2, bArrD, bArrC), 1, 2);
        byte[] bArrCmac = mapDeriveKeys.get((byte) 2).cmac(new byte[]{0});
        byte[] bArrEncrypt = mapDeriveKeys.get((byte) 1).encrypt(bVar.c(), new byte[16], true);
        byte[] bArrB = b(akeKeysetObject);
        EccPrivateKey eccPrivateKeyC = com.assaabloy.seos.c.j.t.c(gVar.e(), gVar.b().c(), akeKeysetObject.privateKey());
        byte[] bArrC2 = c(eccPublicKeyIfdRootKey);
        Map<Byte, SymmetricKey> mapDeriveKeys2 = eccPrivateKeyC.deriveKeys(bArr, com.assaabloy.seos.c.j.j.b(bArr2, bArrD, bArrC, bArrC2, bArrCmac), bArrB);
        byte[] bArrCmac2 = mapDeriveKeys2.get((byte) 6).cmac(com.assaabloy.seos.c.j.j.b(bArr2, bArrD, bArrC, bArrC2, SeosConstants.getSeosRootOid()));
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
        if (z2) {
            int i2 = k + 87;
            o = i2 % 128;
            if (i2 % 2 != 0) {
                objA = com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar, 30370, eccKeyPair.getPublicKey().uncompressedPoint()}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis());
            } else {
                objA = com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar, 129, eccKeyPair.getPublicKey().uncompressedPoint()}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis());
            }
            o = (k + 89) % 128;
        }
        byte[] bArr3 = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), Integer.valueOf(com.assaabloy.seos.access.internal.b.a.d.tag()), dVar}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        c(gVar, aVar, akeKeysetObject, z, z4, mapDeriveKeys2.get((byte) 4), mapDeriveKeys2.get((byte) 6), com.assaabloy.seos.c.j.r.e(mapDeriveKeys2.get((byte) 5)), com.assaabloy.seos.c.j.r.e(mapDeriveKeys2.get((byte) 7)), bArrCmac2);
        gVar.g().a(com.assaabloy.seos.c.j.r.a(new com.assaabloy.seos.c.d.o(bVar.d(), bArrUncompressedPoint)));
        return new com.assaabloy.seos.c.g.c(bArr3);
    }

    static byte[] d(byte[] bArr) {
        k = (o + 45) % 128;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 1, 9);
        o = (k + 107) % 128;
        return bArrCopyOfRange;
    }

    static void e() {
        i = -5063132714524906105L;
        g = 739601799;
        n = (char) 29035;
    }

    static void init$0() {
        $$a = new byte[]{46, 8, 38, 105};
        $$b = 57;
    }

    private static void p(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char c3;
        int i3 = ($10 + 45) % 128;
        $11 = i3;
        int i4 = 2;
        int i5 = 0;
        if (str3 != null) {
            int i10 = i3 + 47;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                charArray = str3.toCharArray();
                int i11 = 40 / 0;
            } else {
                charArray = str3.toCharArray();
            }
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        if (str2 != null) {
            $11 = ($10 + 69) % 128;
            charArray2 = str2.toCharArray();
            $11 = ($10 + 113) % 128;
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr3 = new char[length];
        int length2 = charArray3.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(charArray3, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i2));
        int length3 = cArr2.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $10 = ($11 + 33) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 16 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (((Process.getThreadPriority(i5) + 20) >> 6) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    c3 = 1;
                    byte b2 = (byte) i5;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1200 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 18 - (ViewConfiguration.getTapTimeout() >> 16), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1884845281, false, $$c($$a[1], b2, b2), new Class[]{Object.class});
                } else {
                    c3 = 1;
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i12 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[c3] = Integer.valueOf(i12);
                objArr4[i5] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b3 = (byte) i5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - (KeyEvent.getMaxKeyCode() >> 16), 20 - (CdmaCellLocation.convertQuartSecToDecDegrees(i5) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i5) == 0.0d ? 0 : -1)), (char) (ViewConfiguration.getTouchSlop() >> 8), -668933860, false, $$c((byte) ($$b & 15), b3, b3), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i13 = cArr3[iIntValue2] * 32718;
                char c4 = cArr4[iIntValue];
                int i14 = i4;
                Object[] objArr5 = new Object[i14];
                objArr5[c3] = Integer.valueOf(c4);
                objArr5[0] = Integer.valueOf(i13);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 2041, 20 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 1325999519, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c5 = hVar.e;
                cArr3[iIntValue2] = c5;
                int i15 = hVar.d;
                cArr5[i15] = (char) (((((long) (c5 ^ cArr2[i15])) ^ (i ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) g) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) n) ^ (-5063132714524906105L)))));
                hVar.d = i15 + 1;
                i4 = i14;
                length3 = length3;
                i5 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) throws Throwable {
        com.assaabloy.seos.c.g gVar2;
        com.assaabloy.seos.c.d.a aVar;
        EccKeyPair eccKeyPairA;
        boolean z;
        boolean z2;
        Object[] objArr = {gVar.e(), this.j};
        AkeKeysetObject akeKeysetObject = (AkeKeysetObject) com.assaabloy.seos.c.l.a((int) Runtime.getRuntime().maxMemory(), 291002192, Thread.activeCount(), -291002185, (int) Process.getStartElapsedRealtime(), objArr, (int) Process.getStartElapsedRealtime());
        com.assaabloy.seos.c.j.b.d dVar = (com.assaabloy.seos.c.j.b.d) com.assaabloy.seos.c.j.b.c(new Object[]{gVar, this.j, Boolean.valueOf(this.f), new e0(), akeKeysetObject}, -1799072000, (int) Runtime.getRuntime().freeMemory(), (int) Process.getElapsedCpuTime(), new Random().nextInt(), 1799072001, Thread.activeCount());
        AkeKeysetObject akeKeysetObject2 = (AkeKeysetObject) dVar.d;
        com.assaabloy.seos.access.internal.b.a aVar2 = this.a;
        SeosTag seosTag = c;
        if (aVar2.c(seosTag)) {
            o = (k + 49) % 128;
            com.assaabloy.seos.access.internal.b.a aVar3 = this.a;
            SeosTag seosTag2 = d;
            if (aVar3.c(seosTag2)) {
                byte[] bArrD = this.a.d(seosTag);
                byte[] bArrD2 = this.a.d(seosTag2);
                b bVarC = b.c(this.h, dVar.b, akeKeysetObject2, bArrD);
                try {
                    bVarC.a();
                    int i2 = k + 113;
                    o = i2 % 128;
                    if (i2 % 2 != 0) {
                        aVar = dVar.b;
                        eccKeyPairA = gVar.u().a();
                        z = this.f;
                        z2 = true;
                        gVar2 = gVar;
                    } else {
                        gVar2 = gVar;
                        aVar = dVar.b;
                        eccKeyPairA = gVar2.u().a();
                        z = this.f;
                        z2 = true;
                    }
                    return c(gVar2, aVar, akeKeysetObject2, akeKeysetObject, eccKeyPairA, z, bArrD2, bVarC, z2);
                } catch (Exception unused) {
                    Object[] objArr2 = new Object[1];
                    p(476081439 - (ViewConfiguration.getDoubleTapTimeout() >> 16), "\u0000\u0000\u0000\u0000", "䫉ఠ䃅柂鍄폽㋗ﺢ荧乸㜽㞎瘕샧킊悔\uee51ꎲ\uede0獘宣哠\ude14ꥣ徧ᣕ摣ﱏ齀", (char) (51345 - (Process.myPid() >> 22)), "ᾄ恭鄜毈", objArr2);
                    throw com.assaabloy.seos.c.j.x.a(((String) objArr2[0]).intern());
                }
            }
        }
        Object[] objArr3 = new Object[1];
        p(View.MeasureSpec.getSize(0) - 271146087, "\u0000\u0000\u0000\u0000", "Ჽ\u1af8\uf122璔暩ᓡ\uf89a엢ࡁ㫤昃睾掷짐껃렖\ueaea䷹葶⠑跮\uf53d我덚瀨튕鶂ꃺ慞壝\ueb96皝랙", (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "饈횣毯ร", objArr3);
        throw com.assaabloy.seos.c.j.x.a(((String) objArr3[0]).intern());
    }

    static void c(com.assaabloy.seos.c.g gVar, com.assaabloy.seos.c.d.a aVar, KeysetObject<AuthenticationKeysetFlags> keysetObject, boolean z, boolean z2, SymmetricKey symmetricKey, SymmetricKey symmetricKey2, com.assaabloy.seos.c.j.r<SymmetricKey> rVar, com.assaabloy.seos.c.j.r<SymmetricKey> rVar2, byte[] bArr) {
        com.assaabloy.seos.c.c.g gVarH = gVar.h();
        com.assaabloy.seos.c.j.b.c(new Object[]{gVar, gVarH, aVar, keysetObject, Boolean.valueOf(z), Boolean.valueOf(z2)}, -1445410833, new Random().nextInt(1875731464), (int) Process.getStartElapsedRealtime(), Process.myPid(), 1445410833, Process.myPid());
        gVar.a(gVarH);
        gVar.g().d(new com.assaabloy.seos.c.e(new KeyPermission(keysetObject.getKeyNumber(), z, ((AuthenticationKeysetFlags) keysetObject.getKeyFlags()).isOptional()), (AuthenticationKeysetFlags) keysetObject.getKeyFlags()), symmetricKey, symmetricKey2, rVar, rVar2, bArr);
        int i2 = o + 95;
        k = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    static byte[] c(EccPublicKey eccPublicKey) {
        o = (k + 11) % 128;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(eccPublicKey.getX(), 0, 8);
        k = (o + 67) % 128;
        return bArrCopyOfRange;
    }
}
