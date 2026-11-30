package com.assaabloy.seos.c.d;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.KeysetFlags;
import com.assaabloy.seos.access.domain.Parsable;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.SharedSecretKeysetFlags;
import com.assaabloy.seos.access.domain.SymmetricKeysetObject;
import com.assaabloy.seos.c.j.x;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class i extends SymmetricKeysetObject<SharedSecretKeysetFlags> implements l<i> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static final byte[] $$g = null;
    private static final int $$h = 0;
    private static int $10;
    private static int $11;
    private static int f;
    private static long g;
    private static int h;
    private static char[] i;
    private static char j;
    private final EncryptionAlgorithm a;
    private final com.assaabloy.seos.c.c.a b;
    private final com.assaabloy.seos.c.c.i c;
    private final byte[] d;
    private final byte[] e;

    public static final class d implements Parsable<i> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static long a;
        private static int b;
        private static int g;
        private final com.assaabloy.seos.c.j.r<SymmetricKeyPair> c;
        private final com.assaabloy.seos.c.c.i d;
        private final com.assaabloy.seos.c.c.a e;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, int r8) {
            /*
                int r8 = r8 * 2
                int r0 = 1 - r8
                int r7 = r7 * 2
                int r7 = r7 + 4
                int r6 = r6 * 57
                int r6 = r6 + 65
                byte[] r1 = com.assaabloy.seos.c.d.i.d.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r8 = 0 - r8
                if (r1 != 0) goto L19
                r3 = r1
                r4 = r2
                r1 = r7
                goto L2e
            L19:
                r3 = r2
            L1a:
                byte r4 = (byte) r6
                r0[r3] = r4
                if (r3 != r8) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L25:
                int r3 = r3 + 1
                r4 = r1[r7]
                r5 = r1
                r1 = r7
                r7 = r4
                r4 = r3
                r3 = r5
            L2e:
                int r7 = -r7
                int r1 = r1 + 1
                int r6 = r6 + r7
                r7 = r1
                r1 = r3
                r3 = r4
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.i.d.$$c(short, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            b = 0;
            g = 1;
            a = -3020602374933666085L;
        }

        public d(com.assaabloy.seos.c.j.r<SymmetricKeyPair> rVar, com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.c.i iVar) {
            this.c = rVar;
            this.e = aVar;
            this.d = iVar;
        }

        private i a(SeosTag seosTag, byte[] bArr) throws Throwable {
            byte[] bArrD;
            int i = g + 103;
            b = i % 128;
            if (i % 2 != 0) {
                this.c.b();
                throw null;
            }
            com.assaabloy.seos.c.j.k.e eVar = (com.assaabloy.seos.c.j.k.e) com.assaabloy.seos.c.j.k.b(1734524959, new Object[]{seosTag, bArr, new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.d.w
                @Override // com.assaabloy.seos.c.j.n
                public final Object apply(Object obj) {
                    return SharedSecretKeysetFlags.fromKeysetData((byte[]) obj);
                }
            }}, (int) Thread.currentThread().getId(), new Random().nextInt(701935838), (int) Thread.currentThread().getId(), -1734524959, new Random().nextInt(1700542202));
            if (this.c.b()) {
                int i2 = g + 19;
                b = i2 % 128;
                if (i2 % 2 != 0) {
                    eVar.e(this.c.c().macKey());
                    throw null;
                }
                if (!eVar.e(this.c.c().macKey())) {
                    Object[] objArr = new Object[1];
                    f("텇퐱\u103e92쐸쯩캍\uf45aﯲﻷ\ue467\ueb38\uee83鑐魀黗葱謝躜둆묟뻠ꗘꬹ껤喈孀廠䖱䭗丕疥笎縔斩此渙", ExpandableListView.getPackedPositionType(0L) + 1361, objArr);
                    throw x.d(((String) objArr[0]).intern());
                }
                bArrD = com.assaabloy.seos.c.b.d(this.c.c().encryptionKey(), eVar.d);
                g = (b + 61) % 128;
            } else {
                bArrD = eVar.d;
                b = (g + 73) % 128;
            }
            byte[] bArr2 = bArrD;
            if (bArr2.length >= 16) {
                g = (b + 13) % 128;
                if (bArr2.length <= 64) {
                    return new i(eVar.c, (SharedSecretKeysetFlags) eVar.a, eVar.b, bArr2, eVar.e, this.e, this.d);
                }
            }
            StringBuilder sb = new StringBuilder();
            Object[] objArr2 = new Object[1];
            f("텝怽동앭ᐇꞭ奈࠘害\ued44㲠例脯탿掓딯쓖ᘥ꤆\uf8a0੦嵙\uecbe㹆燲肚퉕旲뒔왡ᦕꬽ祈ු彶\uee1b⇢猟芸헽朖뛜즃ᬳ꫟\ufd90༸庛遭⌌犲葊흈曹", Drawable.resolveOpacity(0, 0) + 45403, objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(bArr2.length);
            throw x.a(sb.toString());
        }

        /* JADX WARN: Code duplicated, block: B:46:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:47:0x01ec  */
        private static void f(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            long j;
            int i2 = ($11 + 103) % 128;
            $10 = i2;
            if (str != null) {
                $11 = (i2 + 77) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.j jVar = new com.e.b.j();
            jVar.c = i;
            int length = cArr.length;
            long[] jArr = new long[length];
            jVar.d = 0;
            while (true) {
                int i3 = jVar.d;
                if (i3 >= cArr.length) {
                    break;
                }
                int i4 = $11 + 67;
                $10 = i4 % 128;
                int i5 = i4 % 2;
                Class cls = Integer.TYPE;
                if (i5 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i3]), jVar, jVar};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                        if (objE == null) {
                            int iMyTid = (Process.myTid() >> 22) + 1236;
                            int i10 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18;
                            char cBlue = (char) Color.blue(0);
                            byte b2 = (byte) ($$b & 1);
                            j = -7096014240360990763L;
                            byte b3 = (byte) (b2 - 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, i10, cBlue, 699471353, false, $$c(b2, b3, b3), new Class[]{cls, Object.class, Object.class});
                        } else {
                            j = -7096014240360990763L;
                        }
                        jArr[i3] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() - (a & j);
                        Object[] objArr3 = {jVar, jVar};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), Color.red(0) + 19, (char) (8784 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 15327058, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE2).invoke(null, objArr3);
                    } catch (Throwable th2) {
                        cause = th2.getCause();
                        if (cause != null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr[i3]), jVar, jVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE3 == null) {
                        int iIndexOf = 1236 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 19;
                        char cRed = (char) Color.red(0);
                        byte b10 = (byte) ($$b & 1);
                        byte b11 = (byte) (b10 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iNormalizeMetaState, cRed, 699471353, false, $$c(b10, b11, b11), new Class[]{cls, Object.class, Object.class});
                    }
                    jArr[i3] = ((Long) ((Method) objE3).invoke(null, objArr4)).longValue() ^ (a ^ (-7096014240360990763L));
                    Object[] objArr5 = {jVar, jVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(0, 0) + 976, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19, (char) (8784 - (ViewConfiguration.getLongPressTimeout() >> 16)), 15327058, false, $$c(b12, b13, b13), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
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
                int i11 = jVar.d;
                if (i11 >= cArr.length) {
                    objArr[0] = new String(cArr2);
                    return;
                }
                cArr2[i11] = (char) jArr[i11];
                Object[] objArr6 = {jVar, jVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE5 == null) {
                    byte b14 = (byte) 0;
                    byte b15 = b14;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(0) + 977, 19 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (8784 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0)), 15327058, false, $$c(b14, b15, b15), new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
                $10 = ($11 + 21) % 128;
            }
        }

        static void init$0() {
            $$a = new byte[]{44, -21, -35, 109};
            $$b = SignalFilter.MAX_RSSI;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public final boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            b = (g + 3) % 128;
            if (KeyNumber.isKeysetTag(seosTag) && KeysetFlags.getKeyType(bArr) == KeysetFlags.KeyType.SHARED_SECRET) {
                return true;
            }
            g = (b + 5) % 128;
            return false;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public final /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) throws Throwable {
            b = (g + 93) % 128;
            i iVarA = a(seosTag, bArr);
            int i = b + 83;
            g = i % 128;
            if (i % 2 != 0) {
                return iVarA;
            }
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$o(byte r7, short r8, short r9) {
        /*
            int r8 = 108 - r8
            byte[] r0 = com.assaabloy.seos.c.d.i.$$c
            int r9 = r9 + 4
            int r7 = r7 * 4
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r7
            r8 = r9
            r5 = r2
            goto L28
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L21
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L21:
            int r9 = r9 + 1
            r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r6
        L28:
            int r9 = r9 + r3
            r3 = r9
            r9 = r8
            r8 = r3
            r3 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.i.$$o(byte, short, short):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        h = 0;
        f = 1;
        b();
        i = new char[]{62973, 62969, 62939, 62954, 62912, 62974, 62950, 62962, 62949, 62936, 62940, 62930, 62963, 62971, 62913, 62915, 62951, 62945, 62975, 62985, 62909, 62944, 62961, 62928, 62968, 62929, 62970, 62967, 62965, 62903, 62960, 62966, 62947, 62964, 62972, 62919};
        j = (char) 49167;
    }

    public i(KeyNumber keyNumber, SharedSecretKeysetFlags sharedSecretKeysetFlags, EncryptionAlgorithm encryptionAlgorithm, byte[] bArr, byte[] bArr2, com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.c.i iVar) {
        super(keyNumber, sharedSecretKeysetFlags);
        this.a = encryptionAlgorithm;
        this.e = bArr;
        this.d = bArr2;
        this.b = aVar;
        this.c = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0316  */
    /* JADX WARN: Code duplicated, block: B:33:0x036e  */
    /* JADX WARN: Multi-variable type inference failed */
    private i b(com.assaabloy.seos.c.c.j jVar) throws Throwable {
        float f2;
        Class<?> cls;
        Object[] objArr;
        Object[] objArr2;
        Object obj;
        int i2;
        Object obj2;
        int i3;
        i iVar = new i(getKeyNumber(), (SharedSecretKeysetFlags) getKeyFlags(), this.a, jVar.c(this.e), this.d, this.b, this.c);
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE == null) {
            int keyRepeatTimeout = 1293 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            int i4 = 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
            char cResolveSize = (char) View.resolveSize(0, 0);
            byte length = (byte) $$a.length;
            byte b = (byte) (length - 4);
            Object[] objArr3 = new Object[1];
            k(length, b, (byte) (b - 1), objArr3);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, i4, cResolveSize, 844058451, false, (String) objArr3[0], null);
        }
        long j2 = ((Field) objE).getLong(null);
        try {
            try {
                if (j2 != -1) {
                    long j3 = j2 + 1959;
                    Object[] objArr4 = new Object[1];
                    l((byte) (93 - (ViewConfiguration.getScrollBarSize() >> 8)), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 23, "\u0006\u0001\u001d\u000f \u001c\u001a\u0015!\u0016\u0016\u0002\t\u001b\r\"\u000b\u001d\u0016\u001e\u0000\u001e", objArr4);
                    Class<?> cls2 = Class.forName(((String) objArr4[0]).intern());
                    f2 = 0.0f;
                    Object[] objArr5 = new Object[1];
                    l((byte) (106 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 15 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\u001e\u0013\b\u001f\u0013!\u001a\u000f\u0001\r\u0016\f\u001d\u0002㙪", objArr5);
                    if (j3 >= ((Long) cls2.getDeclaredMethod(((String) objArr5[0]).intern(), null).invoke(null, null)).longValue()) {
                        f = (h + 9) % 128;
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE2 == null) {
                            int keyRepeatTimeout2 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1293;
                            int jumpTapTimeout = 19 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                            char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                            byte b2 = (byte) 0;
                            Object[] objArr6 = new Object[1];
                            k($$a[2], b2, (byte) (b2 - 1), objArr6);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout2, jumpTapTimeout, c, 899096927, false, (String) objArr6[0], null);
                        }
                        Object[] objArr7 = (Object[]) ((Field) objE2).get(null);
                        objArr2 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                        int i5 = ((int[]) objArr7[0])[0];
                        int i10 = ((int[]) objArr7[1])[0];
                        int iIdentityHashCode = System.identityHashCode(this);
                        int i11 = ((((~(iIdentityHashCode | 470365851)) * 420) - 2069649800) + (((~((~iIdentityHashCode) | 470365851)) | 67638417) * 420)) - 1762365376;
                        int i12 = (i11 << 13) ^ i11;
                        int i13 = i12 ^ (i12 >>> 17);
                        ((int[]) objArr2[2])[0] = i13 ^ (i13 << 5);
                    }
                    obj = objArr2[1];
                    i2 = ((int[]) obj)[0];
                    obj2 = objArr2[0];
                    i3 = ((int[]) obj2)[0];
                    if (i3 == i2) {
                        h = (f + 29) % 128;
                        Object[] objArr8 = {new int[1], new int[1], new int[1]};
                        int i14 = ((int[]) objArr2[2])[0];
                        int i15 = ((int[]) obj2)[0];
                        int i16 = ((int[]) obj)[0];
                        ((int[]) objArr8[0])[0] = i15;
                        ((int[]) objArr8[1])[0] = i16;
                        int i17 = ~((~System.identityHashCode(this)) | 896596139);
                        int i18 = i14 + ((270542890 | i17) * (-374)) + 766631250 + ((i17 | 626053249) * 374);
                        int i19 = (i18 << 13) ^ i18;
                        int i20 = i19 ^ (i19 >>> 17);
                        ((int[]) objArr8[2])[0] = i20 ^ (i20 << 5);
                        return iVar;
                    }
                    Toast.makeText((Context) null, i3 / (((i3 - 1) * i3) % 2), 0).show();
                    Object[] objArr9 = {new int[1], new int[1], new int[1]};
                    int i21 = ((int[]) objArr2[2])[0];
                    int i22 = ((int[]) objArr2[0])[0];
                    int i23 = ((int[]) objArr2[1])[0];
                    ((int[]) objArr9[0])[0] = i22;
                    ((int[]) objArr9[1])[0] = i23;
                    int id = (int) Thread.currentThread().getId();
                    int i24 = i21 + (-586658484) + (((~((~id) | (-916147769))) | (-332628428)) * (-235)) + (((~((-916147769) | id)) | (-332628428)) * (-470)) + (((~(id | (-311623689))) | (-937152508)) * 235);
                    int i25 = i24 ^ (i24 << 13);
                    int i26 = i25 ^ (i25 >>> 17);
                    ((int[]) objArr9[2])[0] = i26 ^ (i26 << 5);
                    return iVar;
                }
                f2 = 0.0f;
                byte bMakeMeasureSpec = (byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 93);
                int i27 = (ViewConfiguration.getZoomControlsTimeout() > r8 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r8 ? 0 : -1)) + 21;
                Object[] objArr10 = new Object[1];
                l(bMakeMeasureSpec, i27, "\u0006\u0001\u001d\u000f \u001c\u001a\u0015!\u0016\u0016\u0002\t\u001b\r\"\u000b\u001d\u0016\u001e\u0000\u001e", objArr10);
                Class<?> cls3 = Class.forName(((String) objArr10[0]).intern());
                Object[] objArr11 = new Object[1];
                l((byte) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 106), ((Process.getThreadPriority(0) + 20) >> 6) + 15, "\u001e\u0013\b\u001f\u0013!\u001a\u000f\u0001\r\u0016\f\u001d\u0002㙪", objArr11);
                Long lValueOf = Long.valueOf(((Long) cls3.getDeclaredMethod(((String) objArr11[0]).intern(), null).invoke(null, null)).longValue());
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE3 == null) {
                    int mode = View.MeasureSpec.getMode(0) + 1293;
                    int i28 = 19 - (AudioTrack.getMinVolume() > f2 ? 1 : (AudioTrack.getMinVolume() == f2 ? 0 : -1));
                    char c2 = (char) (TypedValue.complexToFloat(0) > f2 ? 1 : (TypedValue.complexToFloat(0) == f2 ? 0 : -1));
                    byte length2 = (byte) $$a.length;
                    byte b3 = (byte) (length2 - 4);
                    Object[] objArr12 = new Object[1];
                    k(length2, b3, (byte) (b3 - 1), objArr12);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(mode, i28, c2, 844058451, false, (String) objArr12[0], null);
                }
                ((Field) objE3).set(null, lValueOf);
                obj = objArr2[1];
                i2 = ((int[]) obj)[0];
                obj2 = objArr2[0];
                i3 = ((int[]) obj2)[0];
                if (i3 == i2) {
                    h = (f + 29) % 128;
                    Object[] objArr13 = {new int[1], new int[1], new int[1]};
                    int i110 = ((int[]) objArr2[2])[0];
                    int i111 = ((int[]) obj2)[0];
                    int i112 = ((int[]) obj)[0];
                    ((int[]) objArr13[0])[0] = i111;
                    ((int[]) objArr13[1])[0] = i112;
                    int i113 = ~((~System.identityHashCode(this)) | 896596139);
                    int i114 = i110 + ((270542890 | i113) * (-374)) + 766631250 + ((i113 | 626053249) * 374);
                    int i115 = (i114 << 13) ^ i114;
                    int i29 = i115 ^ (i115 >>> 17);
                    ((int[]) objArr13[2])[0] = i29 ^ (i29 << 5);
                    return iVar;
                }
                Toast.makeText((Context) null, i3 / (((i3 - 1) * i3) % 2), 0).show();
                Object[] objArr14 = {new int[1], new int[1], new int[1]};
                int i210 = ((int[]) objArr2[2])[0];
                int i211 = ((int[]) objArr2[0])[0];
                int i212 = ((int[]) objArr2[1])[0];
                ((int[]) objArr14[0])[0] = i211;
                ((int[]) objArr14[1])[0] = i212;
                int id2 = (int) Thread.currentThread().getId();
                int i213 = i210 + (-586658484) + (((~((~id2) | (-916147769))) | (-332628428)) * (-235)) + (((~((-916147769) | id2)) | (-332628428)) * (-470)) + (((~(id2 | (-311623689))) | (-937152508)) * 235);
                int i214 = i213 ^ (i213 << 13);
                int i215 = i214 ^ (i214 >>> 17);
                ((int[]) objArr14[2])[0] = i215 ^ (i215 << 5);
                return iVar;
            } catch (Exception unused) {
                throw new RuntimeException();
            }
            Object[] objArr15 = {Integer.valueOf(((Integer) cls.getMethod(((String) objArr[0]).intern(), Object.class).invoke(null, this)).intValue()), -1762365376};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE4 == null) {
                int capsMode = 1293 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                int iLastIndexOf = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                char cMyTid = (char) (Process.myTid() >> 22);
                byte b4 = (byte) 0;
                Object[] objArr16 = new Object[1];
                k((byte) ($$a[2] - 1), b4, (byte) (b4 - 1), objArr16);
                String str = (String) objArr16[0];
                Class cls4 = Integer.TYPE;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, iLastIndexOf, cMyTid, -753260241, false, str, new Class[]{cls4, cls4});
            }
            objArr2 = (Object[]) ((Method) objE4).invoke(null, objArr15);
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE5 == null) {
                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1293;
                int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                byte b5 = (byte) 0;
                Object[] objArr17 = new Object[1];
                k($$a[2], b5, (byte) (b5 - 1), objArr17);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, trimmedLength, absoluteGravity, 899096927, false, (String) objArr17[0], null);
            }
            ((Field) objE5).set(null, objArr2);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
        Object[] objArr18 = new Object[1];
        l((byte) (96 - View.resolveSize(0, 0)), 16 - (ViewConfiguration.getKeyRepeatDelay() >> 16), "\u0007\r\t\b\u0015\u0013\u0006\u0001 \u0015\u0005\u0004\u0016\u000f#\u0001", objArr18);
        cls = Class.forName(((String) objArr18[0]).intern());
        objArr = new Object[1];
        l((byte) (14 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 17, "\u001b\u001c\u001e\u0001\u000e\u001c\u000f\u0004\u0001\b\u0013\u000f\u0016#\u0019!", objArr);
    }

    static void init$0() {
        $$a = new byte[]{85, 29, 8, -33};
        $$b = 45;
    }

    static void init$1() {
        $$g = new byte[]{15, -17, 118, -113, 14, 0, -61, 53, 20, 2, -16, 2, 3, 12, 5, 12, -73, SeosApduFactory.INS_AMR, 4, -11, 9, 5, -5, 8, -4, 22, -4, -67, 53, 17, -5, -57, 61, 7, 8, -13, 15, -2, -11, 13, -60, 73, 1, -9, 5, -60, 53};
        $$h = 115;
    }

    static void init$2() {
        $$c = new byte[]{78, 118, -102, 0};
        $$f = 21;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void k(byte r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 2
            int r0 = r7 + 1
            int r6 = 105 - r6
            int r8 = r8 + 4
            byte[] r1 = com.assaabloy.seos.c.d.i.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L13
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2c
        L13:
            r3 = r2
        L14:
            int r8 = r8 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            r3 = r1[r8]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r1
            r1 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.i.k(byte, int, byte, java.lang.Object[]):void");
    }

    private static void l(byte b, int i2, String str, Object[] objArr) throws Throwable {
        int i3;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr = i;
        Class cls = Integer.TYPE;
        int i4 = -725354824;
        char c = 3;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE == null) {
                        int iMyPid = (Process.myPid() >> 22) + 2118;
                        int i10 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 20;
                        char cKeyCodeFromString = (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 15338);
                        byte b2 = $$c[c];
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, i10, cKeyCodeFromString, 1923600289, false, $$o(b3, (byte) (b3 | 38), (byte) (b2 - 1)), new Class[]{cls});
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
                    i4 = i4;
                    c = c;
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
        int i11 = i4;
        char c2 = c;
        Object[] objArr3 = {Integer.valueOf(j)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i11);
        if (objE2 == null) {
            int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 2118;
            int iGreen = 20 - Color.green(0);
            char scrollDefaultDelay = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 15338);
            byte b4 = $$c[c2];
            byte b5 = b4;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, iGreen, scrollDefaultDelay, 1923600289, false, $$o(b5, (byte) (b5 | 38), (byte) (b4 - 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i2];
        char c3 = 2;
        if (i2 % 2 != 0) {
            int i12 = $11 + 31;
            $10 = i12 % 128;
            if (i12 % 2 != 0) {
                i3 = i2 + 108;
                cArr3[i3] = (char) (charArray[i3] * b);
            } else {
                i3 = i2 - 1;
                cArr3[i3] = (char) (charArray[i3] - b);
            }
        } else {
            i3 = i2;
        }
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i13 = fVar.a;
                if (i13 >= i3) {
                    break;
                }
                char c4 = charArray[i13];
                fVar.c = c4;
                char c5 = charArray[i13 + 1];
                fVar.d = c5;
                if (c4 == c5) {
                    $11 = ($10 + 91) % 128;
                    cArr3[i13] = (char) (c4 - b);
                    cArr3[i13 + 1] = (char) (c5 - b);
                    c3 = c3;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[c2] = fVar;
                    objArr4[c3] = Integer.valueOf(cCharValue);
                    objArr4[1] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 2386;
                        int iArgb = Color.argb(0, 0, 0, 0) + 17;
                        char c10 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 4679);
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, iArgb, c10, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i14 = fVar.j;
                    if (iIntValue == i14) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[c2] = Integer.valueOf(cCharValue);
                        objArr5[c3] = Integer.valueOf(cCharValue);
                        objArr5[1] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 1199;
                            int i15 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 18;
                            char c11 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                            byte b10 = $$c[c2];
                            byte b11 = b10;
                            String str$$o = $$o(b11, (byte) (b11 | 39), (byte) (b10 - 1));
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity, i15, c11, -1162113200, false, str$$o, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i16 = (fVar.e * cCharValue) + fVar.j;
                        int i17 = fVar.a;
                        cArr3[i17] = cArr[iIntValue2];
                        cArr3[i17 + 1] = cArr[i16];
                    } else {
                        int i18 = fVar.b;
                        int i19 = fVar.e;
                        if (i18 == i19) {
                            int i20 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i20;
                            int i21 = ((i14 + cCharValue) - 1) % cCharValue;
                            fVar.j = i21;
                            int i22 = (i19 * cCharValue) + i21;
                            int i23 = fVar.a;
                            cArr3[i23] = cArr[(i18 * cCharValue) + i20];
                            cArr3[i23 + 1] = cArr[i22];
                        } else {
                            int i24 = (i18 * cCharValue) + i14;
                            int i25 = (i19 * cCharValue) + fVar.h;
                            int i26 = fVar.a;
                            cArr3[i26] = cArr[i24];
                            cArr3[i26 + 1] = cArr[i25];
                        }
                        fVar.a += 2;
                        c3 = c3;
                    }
                }
                fVar.a += 2;
                c3 = c3;
            }
        }
        for (int i27 = 0; i27 < i2; i27++) {
            cArr3[i27] = (char) (cArr3[i27] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void m(short r5, short r6, int r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 * 43
            int r6 = 47 - r6
            int r5 = r5 * 2
            int r5 = r5 + 97
            byte[] r0 = com.assaabloy.seos.c.d.i.$$g
            int r7 = r7 * 43
            int r1 = 44 - r7
            byte[] r1 = new byte[r1]
            int r7 = 43 - r7
            r2 = 0
            if (r0 != 0) goto L18
            r4 = r7
            r3 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L26:
            int r3 = r3 + 1
            r4 = r0[r6]
        L2a:
            int r5 = r5 + r4
            int r6 = r6 + 1
            int r5 = r5 + (-2)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.i.m(short, short, int, java.lang.Object[]):void");
    }

    private static void n(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(g ^ (-8505602535158831873L), charArray, i2);
        qVar.b = 4;
        while (true) {
            int i3 = qVar.b;
            if (i3 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            int i4 = i3 - 4;
            qVar.e = i4;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(g)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1982;
                    int maximumFlingVelocity = 19 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                    byte b = $$c[3];
                    byte b2 = b;
                    String str$$o = $$o(b, b2, (byte) (b2 - 1));
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, maximumFlingVelocity, deadChar, 1999382606, false, str$$o, new Class[]{cls, cls, cls});
                }
                cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    int maximumDrawingCacheSize = 2079 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int i5 = 21 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    char packedPositionType = (char) (ExpandableListView.getPackedPositionType(0L) + 56878);
                    byte b3 = $$c[3];
                    byte b4 = (byte) (b3 + 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, i5, packedPositionType, 1600006126, false, $$o(b3, b4, (byte) (-b4)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0187  */
    /* JADX WARN: Code duplicated, block: B:17:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:19:0x01db  */
    /* JADX WARN: Code duplicated, block: B:21:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:24:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:25:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:27:0x0200  */
    /* JADX WARN: Code duplicated, block: B:31:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:33:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:38:0x0343  */
    /* JADX WARN: Code duplicated, block: B:39:0x0382  */
    /* JADX WARN: Code duplicated, block: B:58:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0651  */
    /* JADX WARN: Code duplicated, block: B:67:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:93:0x097c  */
    @Override // com.assaabloy.seos.c.d.l
    public final /* synthetic */ SymmetricKeysetObject a(com.assaabloy.seos.c.c.j jVar) throws Throwable {
        char c;
        int i2;
        Context applicationContext;
        float f2;
        Object[] objArr;
        Object objE;
        Object objE2;
        int i3;
        Object[] objArr2;
        Object objE3;
        Object objE4;
        Object[] objArr3;
        Object[] objArr4 = new Object[1];
        l((byte) (92 - ((byte) KeyEvent.getModifierMetaStateMask())), 22 - (ViewConfiguration.getTouchSlop() >> 8), "\u0006\u0001\u001d\u000f \u001c\u001a\u0015!\u0016\u0016\u0002\t\u001b\r\"\u000b\u001d\u0016\u001e\u0000\u001e", objArr4);
        String strIntern = ((String) objArr4[0]).intern();
        Object[] objArr5 = new Object[1];
        l((byte) (ExpandableListView.getPackedPositionType(0L) + 107), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 14, "\u001e\u0013\b\u001f\u0013!\u001a\u000f\u0001\r\u0016\f\u001d\u0002㙪", objArr5);
        String strIntern2 = ((String) objArr5[0]).intern();
        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        int i4 = 2;
        if (objE5 == null) {
            int doubleTapTimeout = 1105 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int gidForName = 17 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
            char cIndexOf = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
            byte b = (byte) 0;
            Object[] objArr6 = new Object[1];
            k($$a[2], b, (byte) (b - 1), objArr6);
            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, gidForName, cIndexOf, -335408735, false, (String) objArr6[0], null);
        }
        long j2 = ((Field) objE5).getLong(null);
        if (j2 != -1) {
            h = (f + 115) % 128;
            if (j2 + 1921 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                h = (f + 15) % 128;
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE6 == null) {
                    int doubleTapTimeout2 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1105;
                    int capsMode = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16780402);
                    byte b2 = (byte) ($$b & 23);
                    byte b3 = (byte) (b2 - 5);
                    c = '*';
                    i2 = 3;
                    Object[] objArr7 = new Object[1];
                    k(b2, b3, (byte) (b3 - 1), objArr7);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout2, capsMode, cRgb, -319531486, false, (String) objArr7[0], null);
                } else {
                    c = '*';
                    i2 = 3;
                }
                Object[] objArr8 = (Object[]) ((Field) objE6).get(null);
                objArr = new Object[4];
                objArr[0] = new int[]{i};
                objArr[1] = new int[]{i};
                objArr[i2] = new int[1];
                int i5 = ((int[]) objArr8[0])[0];
                int i10 = ((int[]) objArr8[1])[0];
                objArr[2] = (String) objArr8[2];
                int iIdentityHashCode = System.identityHashCode(this);
                int i11 = ~iIdentityHashCode;
                int i12 = ((((-332358502) + (((~(285419368 | i11)) | (~((-16777569) | iIdentityHashCode))) * (-831))) + ((~(1029910381 | iIdentityHashCode)) * (-1662))) + (((~(iIdentityHashCode | (-285419369))) | ((~(i11 | (-1013132814))) | (~(1013132813 | iIdentityHashCode)))) * 831)) - 2006854813;
                int i13 = (i12 << 13) ^ i12;
                int i14 = i13 ^ (i13 >>> 17);
                ((int[]) objArr[i2])[0] = i14 ^ (i14 << 5);
                f2 = 0.0f;
            } else {
                c = '*';
                i2 = 3;
                Object[] objArr9 = new Object[1];
                l((byte) (25 - Color.alpha(0)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 26, "\u0006\u0001\u001d\u000f \u001c\u001a\u0015\b\u001f\u0002\u001a\u0006#\u000e\u001c\u000e \u000f\u0004\u001f\u0011\r#\t\u0019", objArr9);
                Class<?> cls = Class.forName(((String) objArr9[0]).intern());
                Object[] objArr10 = new Object[1];
                l((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 29), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18, "\u0000\f㘅㘅\u001e\u0001\u0011\n㘇㘇\u0014\u0018\u001f\u0006\u000e\u001c\u001e\u0004", objArr10);
                applicationContext = (Context) cls.getMethod(((String) objArr10[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        i3 = h + 73;
                        f = i3 % 128;
                        if (i3 % 2 != 0) {
                            ((ContextWrapper) applicationContext).getBaseContext();
                            throw null;
                        }
                        if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            h = (f + 123) % 128;
                            applicationContext = null;
                        }
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                Object[] objArr11 = new Object[1];
                l((byte) (AndroidCharacter.getMirror('0') + '0'), 16 - (ViewConfiguration.getKeyRepeatDelay() >> 16), "\u0007\r\t\b\u0015\u0013\u0006\u0001 \u0015\u0005\u0004\u0016\u000f#\u0001", objArr11);
                Class<?> cls2 = Class.forName(((String) objArr11[0]).intern());
                Object[] objArr12 = new Object[1];
                l((byte) (14 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 16, "\u001b\u001c\u001e\u0001\u000e\u001c\u000f\u0004\u0001\b\u0013\u000f\u0016#\u0019!", objArr12);
                try {
                    Object[] objArr13 = {applicationContext, Integer.valueOf(((Integer) cls2.getMethod(((String) objArr12[0]).intern(), Object.class).invoke(null, this)).intValue()), 0, -2006854813};
                    Object[] objArr14 = new Object[1];
                    l((byte) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 11), 44 - (KeyEvent.getMaxKeyCode() >> 16), "\u001f#\u0002\u0017\t\u0013\u0013\t\n\u0013\u0016\u001e\u0002\u0015\u0013!!\u0016\u0013\b㘄㘄!\u0013\u0016\u0015\u001c!\u0001\u000b\u0018\u0002\u0016\b\u000e\"\u0018\u001a\b\u0018\u0015\u0018#\r", objArr14);
                    Class<?> cls3 = Class.forName(((String) objArr14[0]).intern());
                    byte[] bArr = $$g;
                    byte b4 = bArr[9];
                    byte b5 = bArr[42];
                    f2 = 0.0f;
                    Object[] objArr15 = new Object[1];
                    m(b4, b5, b5, objArr15);
                    String str = (String) objArr15[0];
                    Object[] objArr16 = new Object[1];
                    n("撥擄ⅽ\ue452楌됱칲환あ좾髺窌췖ἠ㝨Ŏ饘뎩쏺햜㛆왐願碾쉨\u1acf㓊", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr16);
                    Class<?> cls4 = Class.forName((String) objArr16[0]);
                    Class cls5 = Integer.TYPE;
                    objArr = (Object[]) cls3.getMethod(str, cls4, cls5, cls5, cls5).invoke(null, objArr13);
                    if (applicationContext != null) {
                        f = (h + 1) % 128;
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE == null) {
                            int iBlue = 1105 - Color.blue(0);
                            int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 18;
                            char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 3187);
                            byte b10 = (byte) ($$b & 23);
                            byte b11 = (byte) (b10 - 5);
                            Object[] objArr17 = new Object[1];
                            k(b10, b11, (byte) (b11 - 1), objArr17);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, scrollDefaultDelay, cIndexOf2, -319531486, false, (String) objArr17[0], null);
                        }
                        ((Field) objE).set(null, objArr);
                        try {
                            Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE2 == null) {
                                int i15 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1105;
                                int windowTouchSlop = 18 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                                char c2 = (char) (3187 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                                byte b12 = (byte) 0;
                                Object[] objArr18 = new Object[1];
                                k($$a[2], b12, (byte) (b12 - 1), objArr18);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i15, windowTouchSlop, c2, -335408735, false, (String) objArr18[0], null);
                            }
                            ((Field) objE2).set(null, lValueOf);
                        } catch (Exception unused) {
                            throw new RuntimeException();
                        }
                    }
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            }
            i4 = 2;
        } else {
            c = '*';
            i2 = 3;
            Object[] objArr19 = new Object[1];
            l((byte) (25 - Color.alpha(0)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 26, "\u0006\u0001\u001d\u000f \u001c\u001a\u0015\b\u001f\u0002\u001a\u0006#\u000e\u001c\u000e \u000f\u0004\u001f\u0011\r#\t\u0019", objArr19);
            Class<?> cls6 = Class.forName(((String) objArr19[0]).intern());
            Object[] objArr110 = new Object[1];
            l((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 29), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18, "\u0000\f㘅㘅\u001e\u0001\u0011\n㘇㘇\u0014\u0018\u001f\u0006\u000e\u001c\u001e\u0004", objArr110);
            applicationContext = (Context) cls6.getMethod(((String) objArr110[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    i3 = h + 73;
                    f = i3 % 128;
                    if (i3 % 2 != 0) {
                        ((ContextWrapper) applicationContext).getBaseContext();
                        throw null;
                    }
                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        h = (f + 123) % 128;
                        applicationContext = null;
                    }
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr111 = new Object[1];
            l((byte) (AndroidCharacter.getMirror('0') + '0'), 16 - (ViewConfiguration.getKeyRepeatDelay() >> 16), "\u0007\r\t\b\u0015\u0013\u0006\u0001 \u0015\u0005\u0004\u0016\u000f#\u0001", objArr111);
            Class<?> cls7 = Class.forName(((String) objArr111[0]).intern());
            Object[] objArr112 = new Object[1];
            l((byte) (14 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 16, "\u001b\u001c\u001e\u0001\u000e\u001c\u000f\u0004\u0001\b\u0013\u000f\u0016#\u0019!", objArr112);
            Object[] objArr113 = {applicationContext, Integer.valueOf(((Integer) cls7.getMethod(((String) objArr112[0]).intern(), Object.class).invoke(null, this)).intValue()), 0, -2006854813};
            Object[] objArr114 = new Object[1];
            l((byte) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 11), 44 - (KeyEvent.getMaxKeyCode() >> 16), "\u001f#\u0002\u0017\t\u0013\u0013\t\n\u0013\u0016\u001e\u0002\u0015\u0013!!\u0016\u0013\b㘄㘄!\u0013\u0016\u0015\u001c!\u0001\u000b\u0018\u0002\u0016\b\u000e\"\u0018\u001a\b\u0018\u0015\u0018#\r", objArr114);
            Class<?> cls8 = Class.forName(((String) objArr114[0]).intern());
            byte[] bArr2 = $$g;
            byte b13 = bArr2[9];
            byte b14 = bArr2[42];
            f2 = 0.0f;
            Object[] objArr115 = new Object[1];
            m(b13, b14, b14, objArr115);
            String str2 = (String) objArr115[0];
            Object[] objArr116 = new Object[1];
            n("撥擄ⅽ\ue452楌됱칲환あ좾髺窌췖ἠ㝨Ŏ饘뎩쏺햜㛆왐願碾쉨\u1acf㓊", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr116);
            Class<?> cls9 = Class.forName((String) objArr116[0]);
            Class cls10 = Integer.TYPE;
            objArr = (Object[]) cls8.getMethod(str2, cls9, cls10, cls10, cls10).invoke(null, objArr113);
            if (applicationContext != null) {
                f = (h + 1) % 128;
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE == null) {
                    int iBlue2 = 1105 - Color.blue(0);
                    int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 18;
                    char cIndexOf3 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 3187);
                    byte b15 = (byte) ($$b & 23);
                    byte b16 = (byte) (b15 - 5);
                    Object[] objArr117 = new Object[1];
                    k(b15, b16, (byte) (b16 - 1), objArr117);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iBlue2, scrollDefaultDelay2, cIndexOf3, -319531486, false, (String) objArr117[0], null);
                }
                ((Field) objE).set(null, objArr);
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE2 == null) {
                    int i16 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1105;
                    int windowTouchSlop2 = 18 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    char c3 = (char) (3187 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                    byte b17 = (byte) 0;
                    Object[] objArr118 = new Object[1];
                    k($$a[2], b17, (byte) (b17 - 1), objArr118);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i16, windowTouchSlop2, c3, -335408735, false, (String) objArr118[0], null);
                }
                ((Field) objE2).set(null, lValueOf2);
            } else {
                i4 = 2;
            }
        }
        int i17 = ((int[]) objArr[1])[0];
        int i18 = ((int[]) objArr[0])[0];
        if (i18 == i17) {
            f = (h + 61) % 128;
            Object[] objArr20 = new Object[4];
            objArr20[0] = new int[]{i};
            objArr20[1] = new int[]{i};
            objArr20[i2] = new int[1];
            int i19 = ((int[]) objArr[i2])[0];
            int i20 = ((int[]) objArr[0])[0];
            int i21 = ((int[]) objArr[1])[0];
            objArr20[i4] = (String) objArr[i4];
            int i22 = ~System.identityHashCode(this);
            int i23 = ~(123447801 | i22);
            int i24 = i19 + 652619032 + ((i23 | 604265643) * 764) + (((~(i22 | 604265643)) | 56336720) * (-1528)) + ((593491282 | i23) * 764);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr20[i2])[0] = i26 ^ (i26 << 5);
        } else {
            Toast.makeText((Context) null, i18 / (((i18 - 1) * i18) % 2), 0).show();
            Object[] objArr21 = new Object[4];
            objArr21[0] = new int[]{i};
            objArr21[1] = new int[]{i};
            objArr21[i2] = new int[1];
            int i27 = ((int[]) objArr[i2])[0];
            int i28 = ((int[]) objArr[0])[0];
            int i29 = ((int[]) objArr[1])[0];
            objArr21[i4] = (String) objArr[i4];
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i30 = ~((-50471668) | startUptimeMillis);
            int i31 = ~startUptimeMillis;
            int i32 = i27 + 1063217076 + ((i30 | (~(677241777 | i31))) * (-1808)) + (((~((-8882) | startUptimeMillis)) | (~(i31 | 727704563))) * 904) + (((~(startUptimeMillis | (-677241778))) | 50462786 | (~(50471667 | i31))) * 904);
            int i33 = (i32 << 13) ^ i32;
            int i34 = i33 ^ (i33 >>> 17);
            ((int[]) objArr21[i2])[0] = i34 ^ (i34 << 5);
        }
        Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE7 == null) {
            int mode = 1105 - View.MeasureSpec.getMode(0);
            int iArgb = Color.argb(0, 0, 0, 0) + 18;
            char maxKeyCode = (char) ((KeyEvent.getMaxKeyCode() >> 16) + 3186);
            byte b18 = (byte) 0;
            Object[] objArr22 = new Object[1];
            k((byte) 6, b18, (byte) (b18 - 1), objArr22);
            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(mode, iArgb, maxKeyCode, -320442717, false, (String) objArr22[0], null);
        }
        long j3 = ((Field) objE7).getLong(null);
        char c4 = 5;
        if (j3 != -1) {
            h = (f + 39) % 128;
            if (j3 + 1897 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE8 == null) {
                    int offsetBefore = 1105 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int capsMode2 = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char touchSlop = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                    byte b19 = (byte) 0;
                    byte b20 = b19;
                    Object[] objArr23 = new Object[1];
                    k(b19, b20, (byte) (b20 - 1), objArr23);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore, capsMode2, touchSlop, -323822119, false, (String) objArr23[0], null);
                }
                Object[] objArr24 = (Object[]) ((Field) objE8).get(null);
                objArr2 = new Object[4];
                objArr2[0] = new int[]{i};
                objArr2[1] = new int[]{i};
                objArr2[i2] = new int[1];
                int i35 = ((int[]) objArr24[0])[0];
                int i36 = ((int[]) objArr24[1])[0];
                objArr2[i4] = (String) objArr24[i4];
                int iActiveCount = Thread.activeCount();
                int i37 = ~iActiveCount;
                int i38 = (((100472896 + (((~((-279074169) | i37)) | 448639276) * 226)) + (((~(i37 | (-148561))) | ((~((-448639277) | iActiveCount)) | 169713668)) * (-113))) + ((~(iActiveCount | (-279074169))) * 113)) - 141997704;
                int i39 = (i38 << 13) ^ i38;
                int i40 = i39 ^ (i39 >>> 17);
                ((int[]) objArr2[i2])[0] = i40 ^ (i40 << 5);
                c4 = 5;
            } else {
                Object[] objArr25 = new Object[1];
                l((byte) (97 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 16, "\u0007\r\t\b\u0015\u0013\u0006\u0001 \u0015\u0005\u0004\u0016\u000f#\u0001", objArr25);
                Class<?> cls11 = Class.forName(((String) objArr25[0]).intern());
                Object[] objArr26 = new Object[1];
                l((byte) ((ViewConfiguration.getEdgeSlop() >> 16) + 14), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 17, "\u001b\u001c\u001e\u0001\u000e\u001c\u000f\u0004\u0001\b\u0013\u000f\u0016#\u0019!", objArr26);
                int iIntValue = ((Integer) cls11.getMethod(((String) objArr26[0]).intern(), Object.class).invoke(null, this)).intValue();
                Object[] objArr27 = new Object[i4];
                objArr27[1] = -141997704;
                objArr27[0] = Integer.valueOf(iIntValue);
                byte[] bArr3 = $$g;
                byte b21 = bArr3[c];
                Object[] objArr28 = new Object[1];
                m(b21, b21, bArr3[5], objArr28);
                Class<?> cls12 = Class.forName((String) objArr28[0]);
                byte b22 = bArr3[5];
                Object[] objArr29 = new Object[1];
                m(b22, b22, bArr3[c], objArr29);
                String str3 = (String) objArr29[0];
                Class cls13 = Integer.TYPE;
                objArr2 = (Object[]) cls12.getMethod(str3, cls13, cls13).invoke(null, objArr27);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE3 == null) {
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                    int iRgb = Color.rgb(0, 0, 0) + 16777234;
                    char tapTimeout = (char) (3186 - (ViewConfiguration.getTapTimeout() >> 16));
                    byte b23 = (byte) 0;
                    byte b24 = b23;
                    Object[] objArr30 = new Object[1];
                    k(b23, b24, (byte) (b24 - 1), objArr30);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iRgb, tapTimeout, -323822119, false, (String) objArr30[0], null);
                }
                ((Field) objE3).set(null, objArr2);
                try {
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE4 == null) {
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                        int i41 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 17;
                        char absoluteGravity = (char) (3186 - Gravity.getAbsoluteGravity(0, 0));
                        byte b25 = (byte) 0;
                        Object[] objArr31 = new Object[1];
                        k((byte) 6, b25, (byte) (b25 - 1), objArr31);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout, i41, absoluteGravity, -320442717, false, (String) objArr31[0], null);
                    }
                    ((Field) objE4).set(null, lValueOf3);
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object[] objArr210 = new Object[1];
            l((byte) (97 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 16, "\u0007\r\t\b\u0015\u0013\u0006\u0001 \u0015\u0005\u0004\u0016\u000f#\u0001", objArr210);
            Class<?> cls14 = Class.forName(((String) objArr210[0]).intern());
            Object[] objArr211 = new Object[1];
            l((byte) ((ViewConfiguration.getEdgeSlop() >> 16) + 14), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 17, "\u001b\u001c\u001e\u0001\u000e\u001c\u000f\u0004\u0001\b\u0013\u000f\u0016#\u0019!", objArr211);
            int iIntValue2 = ((Integer) cls14.getMethod(((String) objArr211[0]).intern(), Object.class).invoke(null, this)).intValue();
            Object[] objArr212 = new Object[i4];
            objArr212[1] = -141997704;
            objArr212[0] = Integer.valueOf(iIntValue2);
            byte[] bArr4 = $$g;
            byte b26 = bArr4[c];
            Object[] objArr213 = new Object[1];
            m(b26, b26, bArr4[5], objArr213);
            Class<?> cls15 = Class.forName((String) objArr213[0]);
            byte b27 = bArr4[5];
            Object[] objArr214 = new Object[1];
            m(b27, b27, bArr4[c], objArr214);
            String str4 = (String) objArr214[0];
            Class cls16 = Integer.TYPE;
            objArr2 = (Object[]) cls15.getMethod(str4, cls16, cls16).invoke(null, objArr212);
            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE3 == null) {
                int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                int iRgb2 = Color.rgb(0, 0, 0) + 16777234;
                char tapTimeout2 = (char) (3186 - (ViewConfiguration.getTapTimeout() >> 16));
                byte b28 = (byte) 0;
                byte b29 = b28;
                Object[] objArr32 = new Object[1];
                k(b28, b29, (byte) (b29 - 1), objArr32);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf2, iRgb2, tapTimeout2, -323822119, false, (String) objArr32[0], null);
            }
            ((Field) objE3).set(null, objArr2);
            Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE4 == null) {
                int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                int i42 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 17;
                char absoluteGravity2 = (char) (3186 - Gravity.getAbsoluteGravity(0, 0));
                byte b210 = (byte) 0;
                Object[] objArr33 = new Object[1];
                k((byte) 6, b210, (byte) (b210 - 1), objArr33);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout2, i42, absoluteGravity2, -320442717, false, (String) objArr33[0], null);
            }
            ((Field) objE4).set(null, lValueOf4);
        }
        int i43 = ((int[]) objArr2[1])[0];
        int i44 = ((int[]) objArr2[0])[0];
        if (i44 == i43) {
            h = (f + 47) % 128;
            Object[] objArr34 = new Object[4];
            objArr34[0] = new int[]{i};
            objArr34[1] = new int[]{i};
            objArr34[i2] = new int[1];
            int i45 = ((int[]) objArr2[i2])[0];
            int i46 = ((int[]) objArr2[0])[0];
            int i47 = ((int[]) objArr2[1])[0];
            objArr34[2] = (String) objArr2[2];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i48 = ~iIdentityHashCode2;
            int i49 = i45 + 591095158 + (((~((-69208337) | iIdentityHashCode2)) | (~(i48 | 69433748)) | (-658505109)) * 717) + (((~(iIdentityHashCode2 | 69433748)) | (~(i48 | (-69208337))) | (-658505109)) * 717);
            int i50 = (i49 << 13) ^ i49;
            int i51 = i50 ^ (i50 >>> 17);
            ((int[]) objArr34[i2])[0] = i51 ^ (i51 << 5);
        } else {
            new ArrayList().add((String) objArr2[2]);
            Toast.makeText((Context) null, i44 / (((i44 - 1) * i44) % 2), 0).show();
            Object[] objArr35 = new Object[4];
            objArr35[0] = new int[]{i};
            objArr35[1] = new int[]{i};
            objArr35[i2] = new int[1];
            int i52 = ((int[]) objArr2[i2])[0];
            int i53 = ((int[]) objArr2[0])[0];
            int i54 = ((int[]) objArr2[1])[0];
            objArr35[2] = (String) objArr2[2];
            int i55 = (int) Runtime.getRuntime().totalMemory();
            int i56 = i52 + 1328171682 + (((~((~i55) | (-45584591))) | 682128854) * (-235)) + (((~((-45584591) | i55)) | 682128854) * (-470)) + (((~(i55 | (-35094537))) | 671638800) * 235);
            int i57 = (i56 << 13) ^ i56;
            int i58 = i57 ^ (i57 >>> 17);
            ((int[]) objArr35[i2])[0] = i58 ^ (i58 << 5);
        }
        Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE9 == null) {
            int offsetAfter = 1105 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
            int longPressTimeout = 18 - (ViewConfiguration.getLongPressTimeout() >> 16);
            char packedPositionChild = (char) (3185 - ExpandableListView.getPackedPositionChild(0L));
            byte b30 = (byte) 0;
            Object[] objArr36 = new Object[1];
            k((byte) ($$a[2] - 1), b30, (byte) (b30 - 1), objArr36);
            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, longPressTimeout, packedPositionChild, -334464736, false, (String) objArr36[0], null);
        }
        long j4 = ((Field) objE9).getLong(null);
        if (j4 == -1 || j4 + 1923 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            float f3 = f2;
            Object[] objArr37 = new Object[1];
            l((byte) (25 - (PointF.length(f3, f3) > f3 ? 1 : (PointF.length(f3, f3) == f3 ? 0 : -1))), 26 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), "\u0006\u0001\u001d\u000f \u001c\u001a\u0015\b\u001f\u0002\u001a\u0006#\u000e\u001c\u000e \u000f\u0004\u001f\u0011\r#\t\u0019", objArr37);
            Class<?> cls17 = Class.forName(((String) objArr37[0]).intern());
            Object[] objArr38 = new Object[1];
            l((byte) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 28), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 18, "\u0000\f㘅㘅\u001e\u0001\u0011\n㘇㘇\u0014\u0018\u001f\u0006\u000e\u001c\u001e\u0004", objArr38);
            Context applicationContext2 = (Context) cls17.getMethod(((String) objArr38[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                if (applicationContext2 instanceof ContextWrapper) {
                    f = (h + 71) % 128;
                    if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    } else {
                        applicationContext2 = null;
                    }
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                }
            }
            Object[] objArr39 = new Object[1];
            l((byte) (96 - View.resolveSize(0, 0)), 16 - (ViewConfiguration.getTapTimeout() >> 16), "\u0007\r\t\b\u0015\u0013\u0006\u0001 \u0015\u0005\u0004\u0016\u000f#\u0001", objArr39);
            Class<?> cls18 = Class.forName(((String) objArr39[0]).intern());
            Object[] objArr40 = new Object[1];
            l((byte) (14 - (ViewConfiguration.getTouchSlop() >> 8)), Color.rgb(0, 0, 0) + 16777232, "\u001b\u001c\u001e\u0001\u000e\u001c\u000f\u0004\u0001\b\u0013\u000f\u0016#\u0019!", objArr40);
            int iIntValue3 = ((Integer) cls18.getMethod(((String) objArr40[0]).intern(), Object.class).invoke(null, this)).intValue();
            Object[] objArr41 = new Object[i2];
            objArr41[2] = 769556732;
            objArr41[1] = Integer.valueOf(iIntValue3);
            objArr41[0] = applicationContext2;
            Object[] objArr42 = new Object[1];
            l((byte) (13 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 65, "\u001f#\u0002\u0017\t\u0013\u0013\t\n\u0013\u0016\u001e\u0002\u0015\u0013!!\u0016\u0013\b㘆㘆!\u0013\u0016\u0015\u001c!\u0001\u000b\u0018\u0002\u0015\u000e\u0013\u0006\u0018\u0002\u0006\u0007\u0011\u000e\u001e\u0001\u000e\u001c\u001f\u0006\u000e\u001c\u001e\u0004\u0007!\t\u001b\"\r\u0010\u001c\u0007\u0001\"\f", objArr42);
            Class<?> cls19 = Class.forName(((String) objArr42[0]).intern());
            byte[] bArr5 = $$g;
            byte b31 = bArr5[c];
            Object[] objArr43 = new Object[1];
            m(b31, bArr5[c4], b31, objArr43);
            String str5 = (String) objArr43[0];
            Object[] objArr44 = new Object[1];
            n("撥擄ⅽ\ue452楌됱칲환あ좾髺窌췖ἠ㝨Ŏ饘뎩쏺햜㛆왐願碾쉨\u1acf㓊", ExpandableListView.getPackedPositionType(0L), objArr44);
            Class<?> cls20 = Class.forName((String) objArr44[0]);
            Class cls21 = Integer.TYPE;
            Object[] objArr45 = (Object[]) cls19.getMethod(str5, cls20, cls21, cls21).invoke(null, objArr41);
            if (applicationContext2 != null) {
                Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE10 == null) {
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1105;
                    int size = View.MeasureSpec.getSize(0) + 18;
                    char keyRepeatTimeout = (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 3186);
                    byte length = (byte) $$a.length;
                    byte b32 = (byte) (length - 4);
                    Object[] objArr46 = new Object[1];
                    k(length, b32, (byte) (b32 - 1), objArr46);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, size, keyRepeatTimeout, -319111259, false, (String) objArr46[0], null);
                }
                ((Field) objE10).set(null, objArr45);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE11 == null) {
                        int iMyPid = 1105 - (Process.myPid() >> 22);
                        int offsetBefore2 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                        char scrollBarFadeDuration = (char) (3186 - (ViewConfiguration.getScrollBarFadeDuration() >> 16));
                        byte b33 = (byte) 0;
                        Object[] objArr47 = new Object[1];
                        k((byte) ($$a[2] - 1), b33, (byte) (b33 - 1), objArr47);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, offsetBefore2, scrollBarFadeDuration, -334464736, false, (String) objArr47[0], null);
                    }
                    ((Field) objE11).set(null, lValueOf5);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            }
            objArr3 = objArr45;
        } else {
            h = (f + 3) % 128;
            Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE12 == null) {
                int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
                int keyRepeatTimeout2 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 18;
                char cArgb = (char) (Color.argb(0, 0, 0, 0) + 3186);
                byte length2 = (byte) $$a.length;
                byte b34 = (byte) (length2 - 4);
                Object[] objArr48 = new Object[1];
                k(length2, b34, (byte) (b34 - 1), objArr48);
                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, keyRepeatTimeout2, cArgb, -319111259, false, (String) objArr48[0], null);
            }
            Object[] objArr49 = (Object[]) ((Field) objE12).get(null);
            objArr3 = new Object[4];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[i2] = new int[1];
            int i59 = ((int[]) objArr49[0])[0];
            int i60 = ((int[]) objArr49[1])[0];
            objArr3[2] = (String) objArr49[2];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i61 = ~iIdentityHashCode3;
            int i62 = (-63868179) + (((~((-799955052) | i61)) | (~(72241606 | iIdentityHashCode3))) * 217) + (((~(iIdentityHashCode3 | (-799955052))) | 731908137) * 217) + (((~(72241606 | i61)) | 799955051) * 217) + 769556732;
            int i63 = (i62 << 13) ^ i62;
            int i64 = i63 ^ (i63 >>> 17);
            ((int[]) objArr3[i2])[0] = i64 ^ (i64 << 5);
        }
        int i65 = ((int[]) objArr3[1])[0];
        int i66 = ((int[]) objArr3[0])[0];
        if (i66 == i65) {
            Object[] objArr50 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i67 = ((int[]) objArr3[3])[0];
            int i68 = ((int[]) objArr3[0])[0];
            int i69 = ((int[]) objArr3[1])[0];
            String str6 = (String) objArr3[2];
            int iActiveCount2 = Thread.activeCount();
            int i70 = i67 + (((~((-633117011) | iActiveCount2)) | 538742784) * (-566)) + 713451172 + ((~(iActiveCount2 | (-94374227))) * 566);
            int i71 = (i70 << 13) ^ i70;
            int i72 = i71 ^ (i71 >>> 17);
            ((int[]) objArr50[3])[0] = i72 ^ (i72 << 5);
        } else {
            Toast.makeText((Context) null, i66 / (((i66 - 1) * i66) % 2), 0).show();
            Object[] objArr51 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i73 = ((int[]) objArr3[3])[0];
            int i74 = ((int[]) objArr3[0])[0];
            int i75 = ((int[]) objArr3[1])[0];
            String str7 = (String) objArr3[2];
            int iIdentityHashCode4 = System.identityHashCode(this);
            int i76 = ~iIdentityHashCode4;
            int i77 = i73 + (-1891048364) + (((~((-146801060) | i76)) | 874514504) * 220) + (((~(i76 | (-147539880))) | 875253324) * (-440)) + ((iIdentityHashCode4 | (-146801060)) * 220);
            int i78 = (i77 << 13) ^ i77;
            int i79 = i78 ^ (i78 >>> 17);
            ((int[]) objArr51[3])[0] = i79 ^ (i79 << 5);
        }
        return b(jVar);
    }

    public final SymmetricKey d() {
        h = (f + 123) % 128;
        SymmetricKey symmetricKeyE = com.assaabloy.seos.c.j.o.e(this.e, this.b, this.c);
        int i2 = f + 77;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return symmetricKeyE;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.c.d.l
    public final List<byte[]> i() {
        int i2 = f + 17;
        h = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArr = this.e;
        if (i3 == 0) {
            return Collections.singletonList(bArr);
        }
        Collections.singletonList(bArr);
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject
    public final List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm) {
        h = (f + 79) % 128;
        List<SymmetricKey> listSingletonList = Collections.singletonList(d());
        int i2 = h + 51;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return listSingletonList;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.assaabloy.seos.access.domain.KeysetFlags] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.assaabloy.seos.access.domain.KeysetFlags] */
    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject, com.assaabloy.seos.access.domain.KeysetObject, com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final byte[] seosData() {
        int i2 = f + 65;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            int priority = Thread.currentThread().getPriority();
            Object[] objArr = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime()), getKeyFlags().encode()};
            int i3 = (int) Runtime.getRuntime().totalMemory();
            Object[] objArr2 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr, 254970047, -254970034, i3, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), this.e};
            int i4 = (int) Runtime.getRuntime().totalMemory();
            Object[] objArr3 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr2, 254970047, -254970034, i4, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), this.d};
            int i5 = (int) Runtime.getRuntime().totalMemory();
            Object[] objArr4 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr3, 254970047, -254970034, i5, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())};
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            throw null;
        }
        int priority2 = Thread.currentThread().getPriority();
        Object[] objArr5 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority2, Process.myUid(), (int) Process.getStartElapsedRealtime()), getKeyFlags().encode()};
        int i10 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr6 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr5, 254970047, -254970034, i10, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), this.e};
        int i11 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr7 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr6, 254970047, -254970034, i11, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), this.d};
        int i12 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr8 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), objArr7, 254970047, -254970034, i12, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())};
        int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
        byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), objArr8, 1453502828, -1453502824, iFreeMemory2, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        int i13 = h + 119;
        f = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 32 / 0;
        }
        return bArr;
    }

    static void b() {
        g = -6913212656930344483L;
    }
}
