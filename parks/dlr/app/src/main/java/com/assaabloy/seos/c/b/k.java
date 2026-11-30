package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.assaabloy.seos.access.domain.AccessListObject;
import com.assaabloy.seos.access.domain.AkeKeysetObject;
import com.assaabloy.seos.access.domain.DataObjectRaw;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class k implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final byte[] a;
    private static final byte[] b;
    private static int f;
    private static int g;
    private static byte[] i;
    private static int j;
    private static int k;
    private static int l;
    private static short[] m;
    private static int n;
    private static int o;
    private final SeosTag c;
    private final SeosTag d;
    private final KeyNumber e;
    private final com.assaabloy.seos.c.j.r<SeosTag> h;

    public static class b implements ac<k> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static long b;
        private static int c;
        private static int d;
        private static char e;
        private static int g;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, byte r8) {
            /*
                byte[] r0 = com.assaabloy.seos.c.b.k.b.$$a
                int r7 = r7 * 3
                int r7 = 1 - r7
                int r6 = 121 - r6
                int r8 = r8 * 4
                int r8 = 3 - r8
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2c
            L15:
                r3 = r2
            L16:
                int r8 = r8 + 1
                byte r4 = (byte) r6
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                r4 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2c:
                int r8 = -r8
                int r6 = r6 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.k.b.$$c(short, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            g = 0;
            j = 1;
            a = 0;
            d = 1;
            a();
            TextUtils.lastIndexOf("", '0', 0, 0);
            Gravity.getAbsoluteGravity(0, 0);
            g = (j + 95) % 128;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0047 A[PHI: r2
  0x0047: PHI (r2v16 java.util.List<com.assaabloy.seos.c.j.d.c$a>) = (r2v15 java.util.List<com.assaabloy.seos.c.j.d.c$a>), (r2v25 java.util.List<com.assaabloy.seos.c.j.d.c$a>) binds: [B:10:0x0045, B:7:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:13:0x0056  */
        /* JADX WARN: Code duplicated, block: B:15:0x0068  */
        /* JADX WARN: Code duplicated, block: B:17:0x0075  */
        /* JADX WARN: Code duplicated, block: B:19:0x0083  */
        /* JADX WARN: Code duplicated, block: B:20:0x0092  */
        private static k a(com.assaabloy.seos.c.d.b bVar, byte[] bArr) throws Throwable {
            List<com.assaabloy.seos.c.j.d.c.a> listC;
            com.assaabloy.seos.c.j.d.c.a aVar;
            com.assaabloy.seos.c.j.d.c.a aVar2;
            com.assaabloy.seos.c.j.r rVarE;
            try {
                KeyNumber keyNumberFromKeyRef = KeyNumber.fromKeyRef(bVar.a());
                int i = d + 15;
                a = i % 128;
                if (i % 2 != 0) {
                    listC = com.assaabloy.seos.c.j.d.c.b(bArr, bArr.length, 47).c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.h0
                        @Override // com.assaabloy.seos.c.j.q
                        public final Object get() {
                            return k.b.c();
                        }
                    });
                    if (listC.size() >= 2) {
                        a = (d + 87) % 128;
                        if (listC.size() <= 3) {
                            aVar = listC.get(0);
                            aVar2 = listC.get(1);
                            if (aVar.d == 144) {
                                a = (d + 1) % 128;
                                if (aVar2.d == 145) {
                                    SeosTag seosTagE = e(bArr, aVar);
                                    SeosTag seosTagE2 = e(bArr, aVar2);
                                    if (listC.size() == 3) {
                                        rVarE = com.assaabloy.seos.c.j.r.a(e(bArr, listC.get(2)));
                                    } else {
                                        rVarE = com.assaabloy.seos.c.j.r.e();
                                    }
                                    return new k(keyNumberFromKeyRef, seosTagE, seosTagE2, rVarE);
                                }
                            }
                            Object[] objArr = new Object[1];
                            f(View.resolveSizeAndState(0, 0, 0) + 608831605, "\u0000\u0000\u0000\u0000", "ꃕ쭆읆䊩큌ᦁ澢꿒햮쁁鬕ᩰ됖꾵騨盷đ䕉\udce9谻恹訓迢\ud95c휊\ue626쟾\uede9ꮳ츾뇇⼌娐끃謬ⰱనﷶ䯕\ue945䎈\ueb09睍χ죷柛㼯Ꞝ稙湤뮧", (char) ((Process.getThreadPriority(0) + 20) >> 6), "甹䨈\ue624ฏ", objArr);
                            throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
                        }
                    }
                } else {
                    listC = com.assaabloy.seos.c.j.d.c.b(bArr, bArr.length, 77).c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.h0
                        @Override // com.assaabloy.seos.c.j.q
                        public final Object get() {
                            return k.b.c();
                        }
                    });
                    if (listC.size() >= 2) {
                        a = (d + 87) % 128;
                        if (listC.size() <= 3) {
                            aVar = listC.get(0);
                            aVar2 = listC.get(1);
                            if (aVar.d == 144) {
                                a = (d + 1) % 128;
                                if (aVar2.d == 145) {
                                    SeosTag seosTagE3 = e(bArr, aVar);
                                    SeosTag seosTagE4 = e(bArr, aVar2);
                                    if (listC.size() == 3) {
                                        rVarE = com.assaabloy.seos.c.j.r.a(e(bArr, listC.get(2)));
                                    } else {
                                        rVarE = com.assaabloy.seos.c.j.r.e();
                                    }
                                    return new k(keyNumberFromKeyRef, seosTagE3, seosTagE4, rVarE);
                                }
                            }
                            Object[] objArr2 = new Object[1];
                            f(View.resolveSizeAndState(0, 0, 0) + 608831605, "\u0000\u0000\u0000\u0000", "ꃕ쭆읆䊩큌ᦁ澢꿒햮쁁鬕ᩰ됖꾵騨盷đ䕉\udce9谻恹訓迢\ud95c휊\ue626쟾\uede9ꮳ츾뇇⼌娐끃謬ⰱనﷶ䯕\ue945䎈\ueb09睍χ죷柛㼯Ꞝ稙湤뮧", (char) ((Process.getThreadPriority(0) + 20) >> 6), "甹䨈\ue624ฏ", objArr2);
                            throw com.assaabloy.seos.c.j.x.a(((String) objArr2[0]).intern());
                        }
                    }
                }
                Object[] objArr3 = new Object[1];
                f(608831604 - TextUtils.lastIndexOf("", '0'), "\u0000\u0000\u0000\u0000", "ꃕ쭆읆䊩큌ᦁ澢꿒햮쁁鬕ᩰ됖꾵騨盷đ䕉\udce9谻恹訓迢\ud95c휊\ue626쟾\uede9ꮳ츾뇇⼌娐끃謬ⰱనﷶ䯕\ue945䎈\ueb09睍χ죷柛㼯Ꞝ稙湤뮧", (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), "甹䨈\ue624ฏ", objArr3);
                throw com.assaabloy.seos.c.j.x.a(((String) objArr3[0]).intern());
            } catch (EnumConstantNotPresentException unused) {
                StringBuilder sb = new StringBuilder();
                Object[] objArr4 = new Object[1];
                f((ViewConfiguration.getDoubleTapTimeout() >> 16) - 1723518994, "\u0000\u0000\u0000\u0000", "ﭥ\ue596堛", (char) (33709 - View.getDefaultSize(0, 0)), "\ueedc䔯궙\uf383", objArr4);
                sb.append(((String) objArr4[0]).intern());
                sb.append((int) bVar.a());
                Object[] objArr5 = new Object[1];
                f(View.MeasureSpec.getSize(0), "\u0000\u0000\u0000\u0000", "䡼\ud832\u1afc鰙媇﨧㭕\uf5f5닿จ㏈蹏ﴎ\ud93e좚ꎷ쌚嵡㮶\uec9b佻얨⫖\u1bf4枱\ue774", (char) (36130 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), "ꢕ䨟≼\uf48d", objArr5);
                sb.append(((String) objArr5[0]).intern());
                throw com.assaabloy.seos.c.j.x.c(sb.toString());
            }
        }

        private static SeosTag e(byte[] bArr, com.assaabloy.seos.c.j.d.c.a aVar) {
            SeosTag seosTag = new SeosTag(com.assaabloy.seos.c.j.j.a(bArr, aVar.b, aVar.e));
            a = (d + 71) % 128;
            return seosTag;
        }

        private static void f(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            String str4 = "";
            $10 = ($11 + 103) % 128;
            if (str3 != null) {
                charArray = str3.toCharArray();
                $10 = ($11 + 87) % 128;
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
            if (str != null) {
                $11 = ($10 + 69) % 128;
                charArray2 = str.toCharArray();
            } else {
                charArray2 = str;
            }
            char[] cArr2 = charArray2;
            com.e.b.h hVar = new com.e.b.h();
            int length = cArr.length;
            char[] cArr3 = new char[length];
            int length2 = cArr2.length;
            char[] cArr4 = new char[length2];
            int i2 = 0;
            System.arraycopy(cArr, 0, cArr3, 0, length);
            System.arraycopy(cArr2, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c2);
            int i3 = 2;
            cArr4[2] = (char) (cArr4[2] + ((char) i));
            int length3 = charArray3.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            $10 = ($11 + 69) % 128;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 839, ExpandableListView.getPackedPositionChild(0L) + 17, (char) (59308 - TextUtils.indexOf(str4, str4)), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) i2;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getFadingEdgeLength() >> 16), 19 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) ExpandableListView.getPackedPositionGroup(0L), 1884845281, false, $$c((byte) ($$b & 28), b2, b2), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i4 = cArr3[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i4);
                    objArr4[i2] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b3 = (byte) i2;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getWindowTouchSlop() >> 8) + 20, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -668933860, false, $$c((byte) ($$b & 29), b3, b3), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i5 = cArr3[iIntValue2] * 32718;
                    int i10 = i3;
                    Object[] objArr5 = new Object[i10];
                    objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                    objArr5[0] = Integer.valueOf(i5);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 2040, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 19, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 1325999519, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr3[iIntValue2] = c3;
                    int i11 = hVar.d;
                    cArr5[i11] = (char) (((((long) (c3 ^ charArray3[i11])) ^ (b ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) c) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) e) ^ (-5063132714524906105L)))));
                    hVar.d = i11 + 1;
                    i3 = i10;
                    str4 = str4;
                    i2 = 0;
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

        static void init$0() {
            $$a = new byte[]{31, 35, 35, -21};
            $$b = 235;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b() {
            int i = d + 115;
            a = i % 128;
            if (i % 2 == 0) {
                return true;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) throws Throwable {
            a = (d + 29) % 128;
            k kVarA = a(bVar, bArr);
            a = (d + 13) % 128;
            return kVarA;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.assaabloy.seos.c.a c() throws Throwable {
            Object obj;
            int i = d + 119;
            a = i % 128;
            if (i % 2 != 0) {
                Object[] objArr = new Object[1];
                f(608831606 >>> MotionEvent.axisFromString(""), "\u0000\u0000\u0000\u0000", "ꃕ쭆읆䊩큌ᦁ澢꿒햮쁁鬕ᩰ됖꾵騨盷đ䕉\udce9谻恹訓迢\ud95c휊\ue626쟾\uede9ꮳ츾뇇⼌娐끃謬ⰱనﷶ䯕\ue945䎈\ueb09睍χ죷柛㼯Ꞝ稙湤뮧", (char) ((-1) >>> (AudioTrack.getMaxVolume() > 1.0f ? 1 : (AudioTrack.getMaxVolume() == 1.0f ? 0 : -1))), "甹䨈\ue624ฏ", objArr);
                obj = objArr[0];
            } else {
                Object[] objArr2 = new Object[1];
                f(MotionEvent.axisFromString("") + 608831606, "\u0000\u0000\u0000\u0000", "ꃕ쭆읆䊩큌ᦁ澢꿒햮쁁鬕ᩰ됖꾵騨盷đ䕉\udce9谻恹訓迢\ud95c휊\ue626쟾\uede9ꮳ츾뇇⼌娐끃謬ⰱనﷶ䯕\ue945䎈\ueb09睍χ죷柛㼯Ꞝ稙湤뮧", (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), "甹䨈\ue624ฏ", objArr2);
                obj = objArr2[0];
            }
            com.assaabloy.seos.c.a aVarA = com.assaabloy.seos.c.j.x.a(((String) obj).intern());
            int i2 = d + 19;
            a = i2 % 128;
            if (i2 % 2 == 0) {
                return aVarA;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            if (!bVar.d(b())) {
                return false;
            }
            int i = d + 59;
            a = i % 128;
            if (i % 2 != 0) {
                if (bVar.c() != 21) {
                    return false;
                }
            } else if (bVar.c() != 71) {
                return false;
            }
            if (bVar.b() != 0) {
                return false;
            }
            d = (a + 23) % 128;
            return true;
        }

        static void a() {
            b = -5063132714524906105L;
            c = 739601799;
            e = (char) 4301;
        }
    }

    private static String $$c(byte b2, int i2, byte b3) {
        int i3 = 4 - (b2 * 2);
        byte[] bArr = $$a;
        int i4 = b3 * 4;
        int i5 = 101 - i2;
        byte[] bArr2 = new byte[i4 + 1];
        int i10 = -1;
        if (bArr == null) {
            i5 = i3 + i4;
            i3++;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i5;
            if (i11 == i4) {
                return new String(bArr2, 0);
            }
            int i12 = i5;
            byte[] bArr3 = bArr;
            i5 = bArr[i3] + i12;
            i3++;
            bArr = bArr3;
            i10 = i11;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        n = 0;
        k = 1;
        l = 0;
        o = 1;
        a();
        b = new byte[]{0};
        Object[] objArr = new Object[1];
        p((byte) (TextUtils.getOffsetAfter("", 0) - 87), 436421754 + (ViewConfiguration.getScrollBarFadeDuration() >> 16), View.resolveSize(0, 0) - 1362768962, (short) ((-16777291) - Color.rgb(0, 0, 0)), (-9) - Color.green(0), objArr);
        a = HexUtils.toBytes(((String) objArr[0]).intern());
        int i2 = n + 7;
        k = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 76 / 0;
        }
    }

    public k(KeyNumber keyNumber, SeosTag seosTag, SeosTag seosTag2, com.assaabloy.seos.c.j.r<SeosTag> rVar) {
        this.e = keyNumber;
        this.c = seosTag;
        this.d = seosTag2;
        this.h = rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.assaabloy.seos.c.a c() throws Throwable {
        l = (o + 37) % 128;
        Object[] objArr = new Object[1];
        p((byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 99), 436421777 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1362768982, (short) (80 - (Process.myTid() >> 22)), (-9) - (ViewConfiguration.getLongPressTimeout() >> 16), objArr);
        com.assaabloy.seos.c.a aVarC = com.assaabloy.seos.c.j.x.c(((String) objArr[0]).intern());
        int i2 = o + 15;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 76 / 0;
        }
        return aVarC;
    }

    public static byte[] d(byte[] bArr) throws Throwable {
        o = (l + 51) % 128;
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
        com.assaabloy.seos.c.j.a.d dVar2 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
        Object[] objArr = new Object[1];
        p((byte) (105 - (KeyEvent.getMaxKeyCode() >> 16)), 436421752 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (-1362769032) - Color.alpha(0), (short) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) - 114), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 8, objArr);
        byte[] bArr2 = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{dVar, 32585, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar2, 6, HexUtils.toBytes(((String) objArr[0]).intern())}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis()), 134, bArr}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        int i2 = o + 55;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return bArr2;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{83, -75, 117, 11};
        $$b = 105;
    }

    /* JADX WARN: Failed to calculate best type for var: r17v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r17v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r17v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v0 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    private static void p(byte r31, int r32, int r33, short r34, int r35, java.lang.Object[] r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.k.p(byte, int, int, short, int, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) throws Throwable {
        int i2 = o + 3;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            com.assaabloy.seos.c.d.a aVarI = gVar.i();
            aVarI.akeKey(this.e).c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.g0
                @Override // com.assaabloy.seos.c.j.q
                public final Object get() {
                    return k.c();
                }
            });
            d.b(gVar, aVarI, this.e.seosTag(), AccessListObject.AccessType.PUT);
            throw null;
        }
        com.assaabloy.seos.c.d.a aVarI2 = gVar.i();
        AkeKeysetObject akeKeysetObjectC = aVarI2.akeKey(this.e).c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.g0
            @Override // com.assaabloy.seos.c.j.q
            public final Object get() {
                return k.c();
            }
        });
        if (!d.b(gVar, aVarI2, this.e.seosTag(), AccessListObject.AccessType.PUT)) {
            o = (l + 3) % 128;
            Object[] objArr = new Object[1];
            p((byte) (20 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), Color.alpha(0) + 436421779, TextUtils.getTrimmedLength("") - 1362769075, (short) (Process.getGidForName("") + 34), (-9) - KeyEvent.getDeadChar(0, 0), objArr);
            throw com.assaabloy.seos.c.j.x.d(((String) objArr[0]).intern());
        }
        byte[] bytes = gVar.t().getBytes(StandardCharsets.US_ASCII);
        EccKeyPair eccKeyPairA = gVar.u().a();
        com.assaabloy.seos.c.c.g gVarH = gVar.h();
        gVarH.a(aVarI2, new AkeKeysetObject(this.e, akeKeysetObjectC.getKeyFlags(), eccKeyPairA.getPrivateKey(), this.c, this.d));
        if (this.h.b()) {
            gVarH.a(aVarI2, new DataObjectRaw(this.h.c(), b(eccKeyPairA, bytes, gVar.r())));
        }
        byte[] bArrD = d(eccKeyPairA.getPublicKey().uncompressedPoint());
        gVarH.e((com.assaabloy.seos.c.c.e) com.assaabloy.seos.c.c.e.c(1862283666, new Object[]{gVar.n(), c(aVarI2, this.e), bArrD}, Process.myPid(), (int) Process.getElapsedCpuTime(), -1862283656, (int) Runtime.getRuntime().freeMemory(), (int) Process.getElapsedCpuTime()));
        gVar.a(gVarH);
        return new com.assaabloy.seos.c.g.c(bArrD);
    }

    private static byte[] b(EccKeyPair eccKeyPair, byte[] bArr, byte[] bArr2) throws Throwable {
        l = (o + 19) % 128;
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
        com.assaabloy.seos.c.j.a.d dVar2 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), 2, b}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis()), 48, c(bArr)}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis());
        com.assaabloy.seos.c.j.a.d dVar3 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
        com.assaabloy.seos.c.j.a.d dVar4 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
        Object[] objArr = new Object[1];
        p((byte) (Color.rgb(0, 0, 0) + 16777329), 436421751 - View.getDefaultSize(0, 0), (-1362769046) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (short) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 110), View.resolveSizeAndState(0, 0, 0) - 9, objArr);
        com.assaabloy.seos.c.j.a.d dVar5 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar4, 6, HexUtils.toBytes(((String) objArr[0]).intern())}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis());
        Object[] objArr2 = new Object[1];
        p((byte) (View.getDefaultSize(0, 0) + 105), 436421750 - TextUtils.indexOf((CharSequence) "", '0'), (-1362769031) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (short) ((ViewConfiguration.getLongPressTimeout() >> 16) - 115), (-10) - MotionEvent.axisFromString(""), objArr2);
        byte[] bArr3 = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{dVar, 48, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{dVar2, 48, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{dVar3, 48, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar5, 6, HexUtils.toBytes(((String) objArr2[0]).intern())}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime()), 3, a(eccKeyPair.getPublicKey())}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime()), 160, bArr2}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        com.assaabloy.seos.c.j.a.d dVar6 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
        com.assaabloy.seos.c.j.a.d dVar7 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), bArr3}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory());
        com.assaabloy.seos.c.j.a.d dVar8 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
        Object[] objArr3 = new Object[1];
        p((byte) ((ViewConfiguration.getEdgeSlop() >> 16) - 82), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 436421750, (-1362769016) - TextUtils.getCapsMode("", 0, 0), (short) (ImageFormat.getBitsPerPixel(0) - 6), (-9) - (ViewConfiguration.getLongPressTimeout() >> 16), objArr3);
        byte[] bArr4 = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{dVar6, 48, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{dVar7, 48, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{dVar8, 6, HexUtils.toBytes(((String) objArr3[0]).intern())}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime()), 3, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().freeMemory(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), (byte) 0}, -1064462206, 1064462206, Process.myUid(), new Random().nextInt(1137216557), (int) SystemClock.uptimeMillis()), eccKeyPair.sign(bArr3).encodeAsn1()}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        int i2 = o + 101;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return bArr4;
        }
        throw null;
    }

    private static byte[] c(byte[] bArr) {
        l = (o + 67) % 128;
        int priority = Thread.currentThread().getPriority();
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime());
        int priority2 = Thread.currentThread().getPriority();
        com.assaabloy.seos.c.j.a.d dVar2 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority2, Process.myUid(), (int) Process.getStartElapsedRealtime());
        int priority3 = Thread.currentThread().getPriority();
        Object[] objArr = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority3, Process.myUid(), (int) Process.getStartElapsedRealtime()), 6, a};
        int id = (int) Thread.currentThread().getId();
        Object[] objArr2 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), objArr, -1081651442, 1081651454, id, new Random().nextInt(60876626), (int) Process.getStartUptimeMillis()), 19, bArr};
        int id2 = (int) Thread.currentThread().getId();
        Object[] objArr3 = {dVar2, 48, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), objArr2, -1081651442, 1081651454, id2, new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())};
        int iNextInt = new Random().nextInt(256431775);
        Object[] objArr4 = {dVar, 49, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), objArr3, -1054305327, 1054305338, iNextInt, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())};
        int iNextInt2 = new Random().nextInt(256431775);
        Object[] objArr5 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), objArr4, -1054305327, 1054305338, iNextInt2, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        byte[] bArr2 = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), objArr5, 1453502828, -1453502824, iFreeMemory, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        int i2 = o + 101;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 74 / 0;
        }
        return bArr2;
    }

    public static String c(com.assaabloy.seos.c.d.a aVar, KeyNumber keyNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.oid().dataAsHex());
        Object[] objArr = new Object[1];
        p((byte) (AndroidCharacter.getMirror('0') - 17), 436421747 + ExpandableListView.getPackedPositionChild(0L), Drawable.resolveOpacity(0, 0) - 1362769000, (short) (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (-10) - TextUtils.indexOf((CharSequence) "", '0'), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(keyNumber.seosTag().toHexString());
        String string = sb.toString();
        int i2 = o + 107;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    private static byte[] a(EccPublicKey eccPublicKey) {
        o = (l + 105) % 128;
        byte[] bArrB = com.assaabloy.seos.c.j.j.b(new byte[1], eccPublicKey.uncompressedPoint());
        l = (o + 93) % 128;
        return bArrB;
    }

    static void a() {
        f = 494361759;
        g = 1280141348;
        j = -1447963753;
        i = new byte[]{57, -42, -23, -31, -13, -31, 18, -126, -31, -47, 56, -88, -30, 51, -76, -33, -43, -39, -33, -39, 24, -94, -24, -46, -18, -30, 14, -88, 56, 42, 46, 13, 41, 3, -34, 29, 41, 32, 43, 13, 13, 52, 60, 36, -51, 37, -9, 43, -15, -44, -57, -42, -14, -7, -52, 38, 38, 61, -11, 36, -97, 118, -104, 117, -99, 101, -22, 107, -97, -128, -99, 123, 123, 76, -124, 38, -6, SeosApduFactory.INS_RESPONSE, 53, -13, -13, -51, 60, -57, 117, -119, 35, -52, 8, -6, -56, 56, 6, 32, 99, 104, 51, 17, -89, -50, -81, -5, 57, 108, 52, 105, -90, -50, 109, 48, 56, 22, 24, -46, -39, -116, -44, -79, -40};
    }
}
