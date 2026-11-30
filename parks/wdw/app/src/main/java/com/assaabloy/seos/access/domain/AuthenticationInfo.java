package com.assaabloy.seos.access.domain;

import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes13.dex */
public final class AuthenticationInfo extends SeosObjectBase {
    public static final SeosTag AUTHENTICATION_INFO_TAG = new SeosTag(65344);
    private int authenticationCounter;
    private boolean changedFlag;
    private Oid lastAuthenticatedOid;

    public static class Parser implements Parsable<AuthenticationInfo> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int d;
        private static char[] e;

        private static String $$e(short s, int i, short s2) {
            int i2 = (i * 3) + 4;
            int i3 = s2 + 117;
            int i4 = s * 2;
            byte[] bArr = $$c;
            byte[] bArr2 = new byte[1 - i4];
            int i5 = 0 - i4;
            int i10 = -1;
            if (bArr == null) {
                i2++;
                i3 = i2 + (-i3);
            }
            while (true) {
                int i11 = i3;
                int i12 = i2;
                i10++;
                bArr2[i10] = (byte) i11;
                if (i10 == i5) {
                    return new String(bArr2, 0);
                }
                i2 = i12 + 1;
                i3 = i11 + (-bArr[i12]);
            }
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            a = 1;
            e = new char[]{31664, 31631, 31601, 31609, 31622, 31647, 31630, 31606, 31609, 31602, 31601, 31606, 31621, 31620, 31609, 31609, 31604, 31631, 31606, 31687, 31616, 31659, 31652, 31635, 31643, 31646, 31639, 31638, 31643, 31620, 31644, 31637, 31646, 31646, 31643, 31642, 31654, 31574, 31532, 31505, 31511, 31514, 31532, 31510, 31529, 31535, 31517, 31530, 31533, 31564, 31574, 31515, 31511, 31692, 31622, 31649, 31648, 31643, 31636, 31634, 31641, 31619, 31641, 31641, 31617, 31641, 31643, 31618, 31619, 31644, 31673, 31675, 31642, 31643, 31638, 31634, 31641, 31619, 31649, 31675, 31646, 31643, 31635, 31636, 31673, 31677, 31640, 31641, 31616, 31643, 31640, 31677, 31649, 31688, 31647, 31646, 31711, 31634, 31641, 31639, 31633, 31639, 31640, 31636, 31673, 31679, 31617, 31616, 31641, 31673, 31649, 31622, 31622, 31649, 31677, 31640, 31643, 31616, 31641, 31640, 31677, 31674, 31645, 31619, 31641, 31634, 31636, 31634, 31682, 31640, 31677, 31673, 31636, 31635, 31643, 31646, 31675, 31649, 31619, 31641, 31634, 31638, 31643, 31642, 31675, 31649, 31619, 31641, 31634, 31638, 31643, 31642, 31635, 31639, 31646, 31678, 31649, 31622, 31622, 31649, 31677, 31640, 31643, 31616};
        }

        Parser() {
        }

        private static void b(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
            int i;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            s sVar = new s();
            int i2 = iArr[0];
            byte b = 1;
            int i3 = iArr[1];
            int i4 = 2;
            int i5 = iArr[2];
            int i10 = iArr[3];
            char[] cArr = e;
            char c = '0';
            Class cls = Integer.TYPE;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i11 = 0;
                while (i11 < length) {
                    int i12 = $11 + 25;
                    $10 = i12 % 128;
                    if (i12 % 2 != 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr[i11])};
                            Object objE = e.e(150973853);
                            if (objE == null) {
                                byte b2 = (byte) 0;
                                byte b3 = b2;
                                objE = e.a(1935 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), -1365535612, false, $$e(b2, b3, (byte) (b3 + 3)), new Class[]{cls});
                            }
                            cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                            bArr = bArr;
                            i11 = i11;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        byte[] bArr2 = bArr;
                        int i13 = i11;
                        Object[] objArr3 = {Integer.valueOf(cArr[i13])};
                        Object objE2 = e.e(150973853);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = b4;
                            objE2 = e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1934, 21 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), -1365535612, false, $$e(b4, b5, (byte) (b5 + 3)), new Class[]{cls});
                        }
                        cArr2[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i11 = i13 + 1;
                        bArr = bArr2;
                    }
                    c = '0';
                }
                cArr = cArr2;
            }
            byte[] bArr3 = bArr;
            char[] cArr3 = new char[i3];
            System.arraycopy(cArr, i2, cArr3, 0, i3);
            if (bArr3 != null) {
                char[] cArr4 = new char[i3];
                sVar.e = 0;
                char c2 = 0;
                while (true) {
                    int i14 = sVar.e;
                    if (i14 >= i3) {
                        cArr3 = cArr4;
                        break;
                    }
                    if (bArr3[i14] == b) {
                        int i15 = $10 + 69;
                        $11 = i15 % 128;
                        if (i15 % 2 == 0) {
                            char c3 = cArr3[i14];
                            Object[] objArr4 = new Object[i4];
                            objArr4[1] = Integer.valueOf(c2);
                            objArr4[0] = Integer.valueOf(c3);
                            Object objE3 = e.e(-755456832);
                            if (objE3 == null) {
                                byte b10 = (byte) 0;
                                byte b11 = b10;
                                objE3 = e.a((ViewConfiguration.getFadingEdgeLength() >> 16) + 1659, 19 - (ViewConfiguration.getTapTimeout() >> 16), (char) ExpandableListView.getPackedPositionGroup(0L), 1956421081, false, $$e(b10, b11, (byte) (b11 + 1)), new Class[]{cls, cls});
                            }
                            cArr4[i14] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                            throw null;
                        }
                        Object[] objArr5 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                        Object objE4 = e.e(-755456832);
                        if (objE4 == null) {
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            objE4 = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1660, (Process.myPid() >> 22) + 19, (char) (KeyEvent.getMaxKeyCode() >> 16), 1956421081, false, $$e(b12, b13, (byte) (b13 + 1)), new Class[]{cls, cls});
                        }
                        cArr4[i14] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    } else {
                        Object[] objArr6 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                        Object objE5 = e.e(511204739);
                        if (objE5 == null) {
                            byte b14 = (byte) 0;
                            byte b15 = b14;
                            objE5 = e.a(AndroidCharacter.getMirror('0') + 1573, 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), -1206098790, false, $$e(b14, b15, b15), new Class[]{cls, cls});
                        }
                        cArr4[i14] = ((Character) ((Method) objE5).invoke(null, objArr6)).charValue();
                    }
                    c2 = cArr4[sVar.e];
                    Object[] objArr7 = {sVar, sVar};
                    Object objE6 = e.e(-258857249);
                    if (objE6 == null) {
                        objE6 = e.a(421 - (ViewConfiguration.getLongPressTimeout() >> 16), Drawable.resolveOpacity(0, 0) + 55, (char) View.MeasureSpec.getSize(0), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE6).invoke(null, objArr7);
                    i4 = 2;
                    b = 1;
                }
            }
            if (i10 > 0) {
                char[] cArr5 = new char[i3];
                i = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i3);
                int i16 = i3 - i10;
                System.arraycopy(cArr5, 0, cArr3, i16, i10);
                System.arraycopy(cArr5, i10, cArr3, 0, i16);
            } else {
                i = 0;
            }
            if (z) {
                char[] cArr6 = new char[i3];
                sVar.e = i;
                while (true) {
                    int i17 = sVar.e;
                    if (i17 >= i3) {
                        break;
                    }
                    int i18 = $11 + 43;
                    $10 = i18 % 128;
                    if (i18 % 2 != 0) {
                        cArr6[i17] = cArr3[i3 % i17];
                    } else {
                        cArr6[i17] = cArr3[(i3 - i17) - 1];
                        i17++;
                    }
                    sVar.e = i17;
                }
                cArr3 = cArr6;
            }
            if (i5 > 0) {
                sVar.e = 0;
                while (true) {
                    int i19 = sVar.e;
                    if (i19 >= i3) {
                        break;
                    }
                    cArr3[i19] = (char) (cArr3[i19] - iArr[2]);
                    sVar.e = i19 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void c(int r6, int r7, byte r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 * 4
                int r8 = 99 - r8
                byte[] r0 = com.assaabloy.seos.access.domain.AuthenticationInfo.Parser.$$a
                int r6 = r6 * 4
                int r1 = r6 + 1
                int r7 = r7 * 4
                int r7 = r7 + 4
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L18
                r3 = r0
                r4 = r2
                r0 = r8
                r8 = r7
                goto L2f
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L28
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L28:
                r3 = r0[r7]
                r5 = r8
                r8 = r7
                r7 = r3
                r3 = r0
                r0 = r5
            L2f:
                int r7 = -r7
                int r7 = r7 + r0
                int r8 = r8 + 1
                r0 = r8
                r8 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AuthenticationInfo.Parser.c(int, int, byte, java.lang.Object[]):void");
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] d(int r30, int r31) {
            /*
                Method dump skipped, instruction units count: 1994
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AuthenticationInfo.Parser.d(int, int):java.lang.Object[]");
        }

        static void init$0() {
            $$a = new byte[]{17, -77, 27, -122};
            $$b = 96;
        }

        static void init$1() {
            $$c = new byte[]{76, 106, -98, 40};
            $$d = 59;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            a = (d + 115) % 128;
            boolean zEquals = seosTag.equals(AuthenticationInfo.AUTHENTICATION_INFO_TAG);
            a = (d + 81) % 128;
            return zEquals;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public /* bridge */ /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i = d + 63;
            a = i % 128;
            if (i % 2 != 0) {
                return parse(seosTag, seosTag2, bArr);
            }
            parse(seosTag, seosTag2, bArr);
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public AuthenticationInfo parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            AuthenticationInfo authenticationInfo = new AuthenticationInfo(bArr);
            int i = d + 59;
            a = i % 128;
            if (i % 2 != 0) {
                return authenticationInfo;
            }
            throw null;
        }
    }

    AuthenticationInfo(byte[] bArr) {
        super(AUTHENTICATION_INFO_TAG, bArr);
        try {
            SeosInputStream seosInputStream = new SeosInputStream(bArr);
            SeosObject object = seosInputStream.readObject();
            if (object instanceof Oid) {
                this.lastAuthenticatedOid = (Oid) object;
                object = seosInputStream.readObject();
            }
            this.authenticationCounter = new BigInteger(object.seosData()).intValue();
            SeosObject object2 = seosInputStream.readObject();
            if (object2 instanceof AdfChangedFlag) {
                this.changedFlag = ((AdfChangedFlag) object2).isChanged();
            }
        } catch (IOException e) {
            StringBuilder sb = new StringBuilder("Failed to read authentication info from stream, data: ");
            sb.append(HexUtils.toHex(bArr));
            throw new SeosException(sb.toString(), e);
        }
    }

    public final int authenticationCounter() {
        return this.authenticationCounter;
    }

    public final boolean dataChangedFlag() {
        return this.changedFlag;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public final Oid lastAuthenticatedOid() {
        return this.lastAuthenticatedOid;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
