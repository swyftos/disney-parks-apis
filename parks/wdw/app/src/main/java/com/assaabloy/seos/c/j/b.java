package com.assaabloy.seos.c.j;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.KeysetObject;
import com.assaabloy.seos.access.domain.Oid;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static int a = 0;
    private static int c = 1;

    public static final class d<K> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static char[] c;
        private static boolean e;
        private static char f;
        private static char g;
        private static char h;
        private static boolean i;
        private static char j;
        public final com.assaabloy.seos.c.d.a b;
        public final K d;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r5, int r6, short r7) {
            /*
                int r5 = r5 * 3
                int r5 = r5 + 4
                int r6 = r6 * 11
                int r6 = 114 - r6
                byte[] r0 = com.assaabloy.seos.c.j.b.d.$$a
                int r7 = r7 * 3
                int r1 = r7 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r6
                r6 = r7
                r4 = r2
                goto L27
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L25
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L25:
                r3 = r0[r5]
            L27:
                int r6 = r6 + r3
                int r5 = r5 + 1
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.b.d.$$c(short, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            c = new char[]{10314, 10307, 10678, 10676, 10254, 10673, 10311, 10305, 10679, 10674, 10315, 10672, 10683, 10308, 10359, 10252, 10324, 10348, 10318, 10316, 10312, 10337, 10350, 10367, 10339, 10304, 10317, 10268, 10336, 10306, 10309, 10248, 10349, 10327, 10321, 10313, 10351, 10319, 10347, 10310, 10363};
            a = 359802940;
            e = true;
            i = true;
            g = (char) 23745;
            h = (char) 32401;
            j = (char) 39703;
            f = (char) 65305;
        }

        public d(com.assaabloy.seos.c.d.a aVar, K k) {
            this.b = aVar;
            this.d = k;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(android.content.Context r24, int r25, int r26) {
            /*
                Method dump skipped, instruction units count: 1118
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.b.d.a(android.content.Context, int, int):java.lang.Object[]");
        }

        static void init$0() {
            $$a = new byte[]{60, -2, 33, -93};
            $$b = 181;
        }

        private static void k(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
            int length;
            char[] cArr;
            String str3 = str2;
            Object bytes = str3;
            if (str3 != null) {
                bytes = str3.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.i iVar = new com.e.b.i();
            char[] cArr2 = c;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                int i3 = $10 + 89;
                $11 = i3 % 128;
                if (i3 % 2 == 0) {
                    length = cArr2.length;
                    cArr = new char[length];
                } else {
                    length = cArr2.length;
                    cArr = new char[length];
                }
                for (int i4 = 0; i4 < length; i4++) {
                    $11 = ($10 + 87) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i4])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE == null) {
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(281 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), 46 - (ViewConfiguration.getScrollBarSize() >> 8), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr2 = cArr;
            }
            Object[] objArr3 = {Integer.valueOf(a)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
            if (objE2 == null) {
                byte b = (byte) 0;
                byte b2 = (byte) (b + 1);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1679 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 19, (char) (8385 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 716742762, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            if (i) {
                int i5 = $10;
                $11 = (i5 + 79) % 128;
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr3 = new char[length2];
                iVar.a = 0;
                $11 = (i5 + 7) % 128;
                while (true) {
                    int i10 = iVar.a;
                    int i11 = iVar.d;
                    if (i10 >= i11) {
                        objArr[0] = new String(cArr3);
                        return;
                    }
                    cArr3[i10] = (char) (cArr2[bArr[(i11 - 1) - i10] + i2] - iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (ViewConfiguration.getFadingEdgeLength() >> 16), 47 - (SystemClock.elapsedRealtimeNanos() > r12 ? 1 : (SystemClock.elapsedRealtimeNanos() == r12 ? 0 : -1)), (char) (ExpandableListView.getPackedPositionGroup(0L) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
            } else if (e) {
                int length3 = charArray.length;
                iVar.d = length3;
                char[] cArr4 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i12 = iVar.a;
                    int i13 = iVar.d;
                    if (i12 >= i13) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    cArr4[i12] = (char) (cArr2[charArray[(i13 - 1) - i12] - i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (SystemClock.elapsedRealtimeNanos() > r12 ? 1 : (SystemClock.elapsedRealtimeNanos() == r12 ? 0 : -1)) + 45, (char) ((AudioTrack.getMinVolume() > 0 ? 1 : (AudioTrack.getMinVolume() == 0 ? 0 : -1)) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr5 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i14 = iVar.a;
                    int i15 = iVar.d;
                    if (i14 >= i15) {
                        objArr[0] = new String(cArr5);
                        return;
                    } else {
                        cArr5[i14] = (char) (cArr2[iArr[(i15 - 1) - i14] - i2] - iIntValue);
                        iVar.a = i14 + 1;
                    }
                }
            }
        }

        private static void l(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.k kVar = new com.e.b.k();
            char[] cArr = new char[charArray.length];
            int i3 = 0;
            kVar.c = 0;
            int i4 = 2;
            char[] cArr2 = new char[2];
            $11 = ($10 + 31) % 128;
            while (true) {
                int i5 = kVar.c;
                if (i5 >= charArray.length) {
                    objArr[0] = new String(cArr, 0, i2);
                    return;
                }
                $10 = ($11 + 67) % 128;
                cArr2[i3] = charArray[i5];
                char c2 = 1;
                cArr2[1] = charArray[i5 + 1];
                int i10 = 58224;
                int i11 = i3;
                while (i11 < 16) {
                    char c3 = cArr2[c2];
                    char c4 = cArr2[i3];
                    char c5 = c2;
                    int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) j) ^ (-6802317001536085062L))));
                    int i13 = c4 >>> 5;
                    int i14 = i4;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(f);
                        objArr2[i14] = Integer.valueOf(i13);
                        objArr2[c5] = Integer.valueOf(i12);
                        objArr2[i3] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            int i15 = 2002 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                            int size = 19 - View.MeasureSpec.getSize(i3);
                            char c10 = (char) (36921 - (ExpandableListView.getPackedPositionForGroup(i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i3) == 0L ? 0 : -1)));
                            byte b = (byte) i3;
                            byte b2 = b;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(i15, size, c10, -1173732311, false, $$c(b, b2, b2), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr2[c5] = cCharValue;
                        char c11 = cArr2[i3];
                        int i16 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) g) ^ (-6802317001536085062L))));
                        int i17 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(h);
                        objArr3[i14] = Integer.valueOf(i17);
                        objArr3[c5] = Integer.valueOf(i16);
                        objArr3[i3] = Integer.valueOf(c11);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            int i18 = i3;
                            byte b3 = (byte) i18;
                            byte b4 = b3;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (TypedValue.complexToFloat(i3) > 0.0f ? 1 : (TypedValue.complexToFloat(i3) == 0.0f ? 0 : -1)), View.combineMeasuredStates(i18, i18) + 19, (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 36921), -1173732311, false, $$c(b3, b4, b4), new Class[]{cls, cls, cls, cls});
                        }
                        cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i10 -= 40503;
                        i11++;
                        c2 = c5;
                        i4 = i14;
                        i3 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i19 = i4;
                char c12 = c2;
                int i20 = kVar.c;
                cArr[i20] = cArr2[0];
                cArr[i20 + 1] = cArr2[c12];
                Object[] objArr4 = new Object[i19];
                objArr4[c12] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 17, (char) (52121 - ExpandableListView.getPackedPositionGroup(0L)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = i19;
                i3 = 0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0065  */
    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    /* JADX WARN: Code duplicated, block: B:19:0x0086  */
    /* JADX WARN: Code duplicated, block: B:21:0x0092  */
    /* JADX WARN: Code duplicated, block: B:23:0x009c  */
    /* JADX WARN: Code duplicated, block: B:24:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00db  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f4  */
    private static /* synthetic */ Object b(Object[] objArr) throws Throwable {
        int i;
        r<Oid> rVarE;
        int i2;
        int i3 = 0;
        com.assaabloy.seos.c.g gVar = (com.assaabloy.seos.c.g) objArr[0];
        com.assaabloy.seos.c.c.g gVar2 = (com.assaabloy.seos.c.c.g) objArr[1];
        com.assaabloy.seos.c.d.a aVar = (com.assaabloy.seos.c.d.a) objArr[2];
        KeysetObject keysetObject = (KeysetObject) objArr[3];
        boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[5]).booleanValue();
        int i4 = a;
        int i5 = i4 & 81;
        int i10 = -(-((i4 ^ 81) | i5));
        int i11 = (i5 & i10) + (i10 | i5);
        c = i11 % 128;
        if (i11 % 2 == 0) {
            gVar.b(aVar);
            throw null;
        }
        if (!gVar.b(aVar) && !zBooleanValue) {
            int i12 = a;
            int i13 = (i12 & 119) + (i12 | 119);
            c = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = 82 / 0;
                if (gVar.c() == com.assaabloy.seos.c.n.d) {
                    int i15 = a;
                    i = (((i15 | 26) << 1) - (i15 ^ 26)) - 1;
                    c = i % 128;
                    if (i % 2 == 0) {
                        int i16 = 34 / 0;
                        if (!((AuthenticationKeysetFlags) keysetObject.getKeyFlags()).isLastAuthenticationInfoDisabled()) {
                            com.assaabloy.seos.c.c.e eVarN = gVar.n();
                            int iC = eVarN.c();
                            if (zBooleanValue2) {
                                int i17 = c;
                                int i18 = i17 & 31;
                                a = (i18 + ((i17 ^ 31) | i18)) % 128;
                                i3 = 1;
                            } else {
                                int i19 = c;
                                int i20 = i19 ^ 117;
                                a = ((((i19 & 117) | i20) << 1) - i20) % 128;
                            }
                            int i21 = -(-i3);
                            int i22 = iC & i21;
                            short s = (short) ((i22 - (~(-(-((i21 ^ iC) | i22))))) - 1);
                            rVarE = eVarN.e();
                            if (zBooleanValue2) {
                                int i23 = c;
                                int i24 = i23 & 49;
                                int i25 = i23 | 49;
                                i2 = ((i24 | i25) << 1) - (i25 ^ i24);
                                a = i2 % 128;
                                if (i2 % 2 == 0) {
                                    r.a(aVar.oid());
                                    throw null;
                                }
                                rVarE = r.a(aVar.oid());
                                a = (c + 99) % 128;
                            } else {
                                a = (c + 85) % 128;
                            }
                            gVar2.e(new com.assaabloy.seos.c.c.e(eVarN.d(), rVarE, s, eVarN.b()));
                            int i26 = c;
                            a = (((i26 & 68) + (i26 | 68)) - 1) % 128;
                        }
                    } else if (!((AuthenticationKeysetFlags) keysetObject.getKeyFlags()).isLastAuthenticationInfoDisabled()) {
                        com.assaabloy.seos.c.c.e eVarN2 = gVar.n();
                        int iC2 = eVarN2.c();
                        if (zBooleanValue2) {
                            int i110 = c;
                            int i111 = i110 & 31;
                            a = (i111 + ((i110 ^ 31) | i111)) % 128;
                            i3 = 1;
                        } else {
                            int i112 = c;
                            int i27 = i112 ^ 117;
                            a = ((((i112 & 117) | i27) << 1) - i27) % 128;
                        }
                        int i28 = -(-i3);
                        int i29 = iC2 & i28;
                        short s2 = (short) ((i29 - (~(-(-((i28 ^ iC2) | i29))))) - 1);
                        rVarE = eVarN2.e();
                        if (zBooleanValue2) {
                            int i210 = c;
                            int i211 = i210 & 49;
                            int i212 = i210 | 49;
                            i2 = ((i211 | i212) << 1) - (i212 ^ i211);
                            a = i2 % 128;
                            if (i2 % 2 == 0) {
                                r.a(aVar.oid());
                                throw null;
                            }
                            rVarE = r.a(aVar.oid());
                            a = (c + 99) % 128;
                        } else {
                            a = (c + 85) % 128;
                        }
                        gVar2.e(new com.assaabloy.seos.c.c.e(eVarN2.d(), rVarE, s2, eVarN2.b()));
                        int i213 = c;
                        a = (((i213 & 68) + (i213 | 68)) - 1) % 128;
                    }
                }
            } else if (gVar.c() == com.assaabloy.seos.c.n.d) {
                int i113 = a;
                i = (((i113 | 26) << 1) - (i113 ^ 26)) - 1;
                c = i % 128;
                if (i % 2 == 0) {
                    int i114 = 34 / 0;
                    if (!((AuthenticationKeysetFlags) keysetObject.getKeyFlags()).isLastAuthenticationInfoDisabled()) {
                        com.assaabloy.seos.c.c.e eVarN3 = gVar.n();
                        int iC3 = eVarN3.c();
                        if (zBooleanValue2) {
                            int i115 = c;
                            int i116 = i115 & 31;
                            a = (i116 + ((i115 ^ 31) | i116)) % 128;
                            i3 = 1;
                        } else {
                            int i117 = c;
                            int i214 = i117 ^ 117;
                            a = ((((i117 & 117) | i214) << 1) - i214) % 128;
                        }
                        int i215 = -(-i3);
                        int i216 = iC3 & i215;
                        short s3 = (short) ((i216 - (~(-(-((i215 ^ iC3) | i216))))) - 1);
                        rVarE = eVarN3.e();
                        if (zBooleanValue2) {
                            int i217 = c;
                            int i218 = i217 & 49;
                            int i219 = i217 | 49;
                            i2 = ((i218 | i219) << 1) - (i219 ^ i218);
                            a = i2 % 128;
                            if (i2 % 2 == 0) {
                                r.a(aVar.oid());
                                throw null;
                            }
                            rVarE = r.a(aVar.oid());
                            a = (c + 99) % 128;
                        } else {
                            a = (c + 85) % 128;
                        }
                        gVar2.e(new com.assaabloy.seos.c.c.e(eVarN3.d(), rVarE, s3, eVarN3.b()));
                        int i2110 = c;
                        a = (((i2110 & 68) + (i2110 | 68)) - 1) % 128;
                    }
                } else if (!((AuthenticationKeysetFlags) keysetObject.getKeyFlags()).isLastAuthenticationInfoDisabled()) {
                    com.assaabloy.seos.c.c.e eVarN4 = gVar.n();
                    int iC4 = eVarN4.c();
                    if (zBooleanValue2) {
                        int i118 = c;
                        int i119 = i118 & 31;
                        a = (i119 + ((i118 ^ 31) | i119)) % 128;
                        i3 = 1;
                    } else {
                        int i1110 = c;
                        int i2111 = i1110 ^ 117;
                        a = ((((i1110 & 117) | i2111) << 1) - i2111) % 128;
                    }
                    int i2112 = -(-i3);
                    int i2113 = iC4 & i2112;
                    short s4 = (short) ((i2113 - (~(-(-((i2112 ^ iC4) | i2113))))) - 1);
                    rVarE = eVarN4.e();
                    if (zBooleanValue2) {
                        int i2114 = c;
                        int i2115 = i2114 & 49;
                        int i2116 = i2114 | 49;
                        i2 = ((i2115 | i2116) << 1) - (i2116 ^ i2115);
                        a = i2 % 128;
                        if (i2 % 2 == 0) {
                            r.a(aVar.oid());
                            throw null;
                        }
                        rVarE = r.a(aVar.oid());
                        a = (c + 99) % 128;
                    } else {
                        a = (c + 85) % 128;
                    }
                    gVar2.e(new com.assaabloy.seos.c.c.e(eVarN4.d(), rVarE, s4, eVarN4.b()));
                    int i2117 = c;
                    a = (((i2117 & 68) + (i2117 | 68)) - 1) % 128;
                }
            }
        }
        int i30 = a;
        int i31 = i30 | 59;
        c = ((i31 << 1) - ((~(i30 & 59)) & i31)) % 128;
        return null;
    }

    public static /* synthetic */ Object c(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~i5;
        int i12 = ~i4;
        int i13 = ~(i11 | i12);
        int i14 = ~(i11 | i);
        int i15 = i13 | i14 | (~(i12 | i));
        int i16 = i14 | i4;
        int i17 = ~i;
        int i18 = (~(i4 | i17 | i5)) | (~(i11 | i17 | i12)) | (~(i12 | i5 | i));
        int i19 = i5 + i + i10 + ((-1329026341) * i2) + ((-1277752516) * i3);
        int i20 = i19 * i19;
        int i21 = ((1212708917 * i5) - 1912602624) + ((-659060787) * i) + ((-1871769704) * i15) + (i16 * 935884852) + (935884852 * i18) + (276824064 * i10) + (494927872 * i2) + (1577058304 * i3) + ((-1783103488) * i20);
        int i22 = (i5 * 595972471) + 129777640 + (i * 595971967) + (i15 * (-504)) + (i16 * 252) + (i18 * 252) + (i10 * 595972219) + (i2 * (-1341978823)) + (i3 * 731850196) + (i20 * 1869086720);
        int i23 = i21 + (i22 * i22 * (-846725120));
        if (i23 == 1) {
            return d(objArr);
        }
        if (i23 == 2) {
            return e(objArr);
        }
        if (i23 != 3) {
            return i23 != 4 ? b(objArr) : a(objArr);
        }
        return c(objArr);
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        final com.assaabloy.seos.c.g gVar = (com.assaabloy.seos.c.g) objArr[0];
        KeyNumber keyNumber = (KeyNumber) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        c cVar = (c) objArr[3];
        KeysetObject keysetObject = (KeysetObject) objArr[4];
        int i = a;
        int i2 = ((i | 117) << 1) - (i ^ 117);
        c = i2 % 128;
        if (i2 % 2 == 0) {
            gVar.i();
            throw null;
        }
        com.assaabloy.seos.c.d.a aVarI = gVar.i();
        if ((aVarI instanceof com.assaabloy.seos.c.l) || !zBooleanValue) {
            int i3 = a;
            int i4 = i3 ^ 123;
            int i5 = ((i3 & 123) | i4) << 1;
            int i10 = -i4;
            c = ((i5 ^ i10) + ((i5 & i10) << 1)) % 128;
        } else {
            aVarI = gVar.p();
            a = (c + 97) % 128;
        }
        d dVar = new d(aVarI, (KeysetObject) ((r) cVar.apply(aVarI, keyNumber)).e(new s() { // from class: com.assaabloy.seos.c.j.u
            @Override // com.assaabloy.seos.c.j.s
            public final boolean test(Object obj) {
                return b.c(gVar, (KeysetObject) obj);
            }
        }).c(keysetObject));
        int i11 = c;
        int i12 = i11 & 15;
        int i13 = (i11 ^ 15) | i12;
        int i14 = ((i12 | i13) << 1) - (i13 ^ i12);
        a = i14 % 128;
        if (i14 % 2 == 0) {
            return dVar;
        }
        throw null;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        com.assaabloy.seos.c.g gVar = (com.assaabloy.seos.c.g) objArr[0];
        KeysetObject keysetObject = (KeysetObject) objArr[1];
        Process.myPid();
        SystemClock.elapsedRealtime();
        if (((Boolean) c(new Object[]{gVar.c(), keysetObject}, 137907108, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), new Random().nextInt(1230606529), -137907104, (int) SystemClock.uptimeMillis())).booleanValue()) {
            int i = a;
            int i2 = i ^ 75;
            int i3 = ((i & 75) | i2) << 1;
            int i4 = -i2;
            c = (((i3 | i4) << 1) - (i3 ^ i4)) % 128;
            if (((Boolean) c(new Object[]{keysetObject}, 931568779, (int) Process.getStartUptimeMillis(), Process.myUid(), Thread.currentThread().getPriority(), -931568776, (int) Runtime.getRuntime().maxMemory())).booleanValue()) {
                int i5 = c;
                int i10 = ((i5 ^ 122) + ((i5 & 122) << 1)) - 1;
                a = i10 % 128;
                if (i10 % 2 == 0) {
                    return Boolean.TRUE;
                }
                throw null;
            }
        }
        int i11 = a;
        int i12 = ((i11 | 115) << 1) - (i11 ^ 115);
        c = i12 % 128;
        if (i12 % 2 != 0) {
            return Boolean.FALSE;
        }
        int i13 = 35 / 0;
        return Boolean.FALSE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r1 == com.assaabloy.seos.c.n.d) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object a(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            com.assaabloy.seos.c.n r1 = (com.assaabloy.seos.c.n) r1
            r2 = 1
            r6 = r6[r2]
            com.assaabloy.seos.access.domain.KeysetObject r6 = (com.assaabloy.seos.access.domain.KeysetObject) r6
            int r3 = com.assaabloy.seos.c.j.b.a
            int r3 = r3 + 75
            int r4 = r3 % 128
            com.assaabloy.seos.c.j.b.c = r4
            int r3 = r3 % 2
            r4 = 0
            if (r3 == 0) goto L84
            com.assaabloy.seos.access.domain.KeysetFlags r6 = r6.getKeyFlags()
            boolean r3 = r6.isKeyDisabled()
            if (r3 != 0) goto L6a
            boolean r3 = r6.isContactEnabled()
            if (r3 == 0) goto L33
            int r3 = com.assaabloy.seos.c.j.b.c
            int r3 = r3 + 25
            int r3 = r3 % 128
            com.assaabloy.seos.c.j.b.a = r3
            com.assaabloy.seos.c.n r3 = com.assaabloy.seos.c.n.b
            if (r1 == r3) goto L53
        L33:
            boolean r6 = r6.isContactlessEnabled()
            if (r6 == 0) goto L6a
            int r6 = com.assaabloy.seos.c.j.b.c
            r3 = r6 & 115(0x73, float:1.61E-43)
            r6 = r6 ^ 115(0x73, float:1.61E-43)
            r6 = r6 | r3
            int r6 = -r6
            int r6 = -r6
            r5 = r3 ^ r6
            r6 = r6 & r3
            int r6 = r6 << r2
            int r5 = r5 + r6
            int r6 = r5 % 128
            com.assaabloy.seos.c.j.b.a = r6
            int r5 = r5 % 2
            if (r5 != 0) goto L67
            com.assaabloy.seos.c.n r6 = com.assaabloy.seos.c.n.d
            if (r1 != r6) goto L6a
        L53:
            int r6 = com.assaabloy.seos.c.j.b.a
            r0 = r6 ^ 63
            r6 = r6 & 63
            int r6 = r6 << r2
            int r0 = r0 + r6
            int r6 = r0 % 128
            com.assaabloy.seos.c.j.b.c = r6
            int r0 = r0 % 2
            if (r0 == 0) goto L66
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L66:
            throw r4
        L67:
            com.assaabloy.seos.c.n r6 = com.assaabloy.seos.c.n.b
            throw r4
        L6a:
            int r6 = com.assaabloy.seos.c.j.b.a
            r1 = r6 & 119(0x77, float:1.67E-43)
            r6 = r6 | 119(0x77, float:1.67E-43)
            int r6 = ~r6
            int r1 = r1 - r6
            int r1 = r1 - r2
            int r6 = r1 % 128
            com.assaabloy.seos.c.j.b.c = r6
            int r1 = r1 % 2
            if (r1 != 0) goto L81
            r6 = 29
            int r6 = r6 / r0
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L81:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L84:
            com.assaabloy.seos.access.domain.KeysetFlags r6 = r6.getKeyFlags()
            r6.isKeyDisabled()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.b.a(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0047, code lost:
    
        if (r5.pseudoRandomSeed() != (-1)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
    
        if (r5.pseudoRandomSeed() != (-1)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        com.assaabloy.seos.c.j.b.a = ((-2) - ((com.assaabloy.seos.c.j.b.c + 38) ^ (-1))) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object c(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            com.assaabloy.seos.access.domain.KeysetObject r5 = (com.assaabloy.seos.access.domain.KeysetObject) r5
            int r1 = com.assaabloy.seos.c.j.b.a
            r2 = r1 & 49
            r1 = r1 | 49
            int r1 = -r1
            int r1 = -r1
            r3 = r2 ^ r1
            r1 = r1 & r2
            int r1 = r1 << 1
            int r3 = r3 + r1
            int r1 = r3 % 128
            com.assaabloy.seos.c.j.b.c = r1
            int r3 = r3 % 2
            r1 = 0
            if (r3 == 0) goto L7d
            com.assaabloy.seos.access.domain.KeysetFlags r5 = r5.getKeyFlags()
            boolean r2 = r5 instanceof com.assaabloy.seos.access.domain.AuthenticationKeysetFlags
            if (r2 == 0) goto L5f
            com.assaabloy.seos.access.domain.AuthenticationKeysetFlags r5 = (com.assaabloy.seos.access.domain.AuthenticationKeysetFlags) r5
            boolean r2 = r5.isPseudoRandomMode()
            if (r2 == 0) goto L5f
            int r2 = com.assaabloy.seos.c.j.b.c
            r3 = r2 & 61
            int r4 = ~r3
            r2 = r2 | 61
            r2 = r2 & r4
            int r3 = r3 << 1
            int r2 = r2 + r3
            int r3 = r2 % 128
            com.assaabloy.seos.c.j.b.a = r3
            int r2 = r2 % 2
            r3 = -1
            if (r2 == 0) goto L4a
            short r5 = r5.pseudoRandomSeed()
            r2 = 66
            int r2 = r2 / r0
            if (r5 == r3) goto L51
            goto L5f
        L4a:
            short r5 = r5.pseudoRandomSeed()
            if (r5 == r3) goto L51
            goto L5f
        L51:
            int r5 = com.assaabloy.seos.c.j.b.c
            int r5 = r5 + 38
            r5 = r5 ^ r3
            int r5 = (-2) - r5
            int r5 = r5 % 128
            com.assaabloy.seos.c.j.b.a = r5
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L5f:
            int r5 = com.assaabloy.seos.c.j.b.c
            r0 = r5 ^ 41
            r2 = r5 & 41
            r0 = r0 | r2
            int r0 = r0 << 1
            int r2 = ~r2
            r5 = r5 | 41
            r5 = r5 & r2
            int r5 = -r5
            r2 = r0 & r5
            r5 = r5 | r0
            int r2 = r2 + r5
            int r5 = r2 % 128
            com.assaabloy.seos.c.j.b.a = r5
            int r2 = r2 % 2
            if (r2 != 0) goto L7c
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L7c:
            throw r1
        L7d:
            r5.getKeyFlags()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.b.c(java.lang.Object[]):java.lang.Object");
    }

    public static <K extends KeysetObject<AuthenticationKeysetFlags>> void e(com.assaabloy.seos.c.g gVar, com.assaabloy.seos.c.c.g gVar2, com.assaabloy.seos.c.d.a aVar, K k, boolean z, boolean z2) {
        c(new Object[]{gVar, gVar2, aVar, k, Boolean.valueOf(z), Boolean.valueOf(z2)}, -1445410833, new Random().nextInt(1875731464), (int) Process.getStartElapsedRealtime(), Process.myPid(), 1445410833, Process.myPid());
    }

    private static boolean e(KeysetObject<?> keysetObject) {
        return ((Boolean) c(new Object[]{keysetObject}, 931568779, (int) Process.getStartUptimeMillis(), Process.myUid(), Thread.currentThread().getPriority(), -931568776, (int) Runtime.getRuntime().maxMemory())).booleanValue();
    }

    public static <K extends KeysetObject<?>> d<K> e(com.assaabloy.seos.c.g gVar, KeyNumber keyNumber, boolean z, c<com.assaabloy.seos.c.d.a, KeyNumber, r<K>> cVar, K k) {
        return (d) c(new Object[]{gVar, keyNumber, Boolean.valueOf(z), cVar, k}, -1799072000, (int) Runtime.getRuntime().freeMemory(), (int) Process.getElapsedCpuTime(), new Random().nextInt(), 1799072001, Thread.activeCount());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(com.assaabloy.seos.c.g gVar, KeysetObject keysetObject) {
        return ((Boolean) c(new Object[]{gVar, keysetObject}, 248323948, Process.myTid(), (int) Thread.currentThread().getId(), (int) SystemClock.uptimeMillis(), -248323946, (int) Runtime.getRuntime().freeMemory())).booleanValue();
    }

    public static boolean d(com.assaabloy.seos.c.n nVar, KeysetObject<?> keysetObject) {
        return ((Boolean) c(new Object[]{nVar, keysetObject}, 137907108, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), new Random().nextInt(1230606529), -137907104, (int) SystemClock.uptimeMillis())).booleanValue();
    }
}
