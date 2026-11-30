package com.assaabloy.mobilekeys.api.internal.r;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.statistics.ad;
import com.assaabloy.mobilekeys.api.internal.statistics.p;
import com.assaabloy.mobilekeys.api.internal.statistics.r;
import com.assaabloy.mobilekeys.api.internal.statistics.v;
import com.assaabloy.mobilekeys.api.internal.statistics.w;
import com.assaabloy.mobilekeys.api.internal.statistics.y;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommandType;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class f {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long e;
    private static char f;
    private static int h;
    private static int i;
    private final com.assaabloy.mobilekeys.api.internal.statistics.h b;
    private int c = 0;
    private int d = 0;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.r.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SetupCommandType.values().length];
            a = iArr;
            try {
                iArr[SetupCommandType.CDM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SetupCommandType.POLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SetupCommandType.PERSONALIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SetupCommandType.AKE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r6, byte r7, byte r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.r.f.$$c
            int r7 = r7 + 4
            int r6 = 121 - r6
            int r8 = r8 * 4
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r6 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2b
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            int r7 = r7 + 1
            r1[r3] = r4
            if (r3 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r4 = r0[r7]
            int r3 = r3 + 1
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2b:
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.f.$$e(short, byte, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        i = 0;
        h = 1;
        e = -5063132714524906105L;
        a = 739601799;
        f = (char) 34756;
    }

    public f(com.assaabloy.mobilekeys.api.internal.statistics.h hVar) {
        this.b = hVar;
    }

    private static void g(int i2, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
        int i3 = 2;
        int i4 = 0;
        if (str2 != null) {
            int i5 = $10 + 59;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                charArray = str2.toCharArray();
                int i10 = 36 / 0;
            } else {
                charArray = str2.toCharArray();
            }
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
        System.arraycopy(charArray2, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c);
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = cArr.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        $10 = ($11 + 117) % 128;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - ExpandableListView.getPackedPositionType(0L), 16 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 59307), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b = (byte) (-1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(AndroidCharacter.getMirror('0') + 1151, 18 - View.getDefaultSize(i4, i4), (char) (ViewConfiguration.getEdgeSlop() >> 16), 1884845281, false, $$e((byte) 8, b, (byte) (b + 1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i11 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i11);
                objArr4[i4] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b2 = (byte) (-1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - Color.blue(i4), (ExpandableListView.getPackedPositionForChild(i4, i4) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(i4, i4) == 0 ? 0 : -1)) + 21, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), -668933860, false, $$e((byte) 9, b2, (byte) (b2 + 1)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i12 = cArr2[iIntValue2] * 32718;
                int i13 = i3;
                Object[] objArr5 = new Object[i13];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[i4] = Integer.valueOf(i12);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int i14 = i4;
                    byte b3 = (byte) i14;
                    byte b4 = (byte) (b3 - 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i14, i14), 20 - KeyEvent.normalizeMetaState(i14), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)) - 1), 1325999519, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c2 = hVar.e;
                cArr2[iIntValue2] = c2;
                int i15 = hVar.d;
                cArr4[i15] = (char) (((((long) (c2 ^ cArr[i15])) ^ (e ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) a) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) f) ^ (-5063132714524906105L)))));
                hVar.d = i15 + 1;
                $10 = ($11 + 3) % 128;
                i3 = i13;
                i4 = 0;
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

    static void init$0() {
        $$a = new byte[]{19, -56, 36, 117};
        $$b = 79;
    }

    static void init$1() {
        $$c = new byte[]{53, -94, -48, SeosApduFactory.INS_CORE_ADMINISTRATION};
        $$d = 179;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void j(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 4
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.r.f.$$a
            int r8 = r8 * 2
            int r8 = 1 - r8
            int r6 = 100 - r6
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r7
            r5 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r3 = r0[r7]
        L26:
            int r7 = r7 + 1
            int r6 = r6 + r3
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.f.j(short, int, byte, java.lang.Object[]):void");
    }

    public final void a(ApiException apiException, int i2, String str) {
        this.b.c(new p(apiException, Integer.valueOf(i2), str));
        int i3 = i + 29;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void b() {
        this.b.c(new r());
        int i2 = h + 19;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final void c(SetupCommand setupCommand, int i2) {
        int i3 = AnonymousClass1.a[setupCommand.getCommandType().ordinal()];
        if (i3 == 1) {
            this.b.c(new v(i2));
            h = (i + 99) % 128;
            return;
        }
        if (i3 == 2) {
            this.c++;
            return;
        }
        if (i3 == 3) {
            this.b.c(new ad(i2, this.c));
            return;
        }
        if (i3 == 4) {
            com.assaabloy.mobilekeys.api.internal.statistics.h hVar = this.b;
            int i4 = this.d + 1;
            this.d = i4;
            hVar.c(new y(i2, i4));
        }
        i = (h + 91) % 128;
    }

    public final void d(SetupCommand setupCommand, InternalErrorCode internalErrorCode, int i2) {
        i = (h + 59) % 128;
        InternalErrorCode internalErrorCodeD = d(internalErrorCode);
        int i3 = AnonymousClass1.a[setupCommand.getCommandType().ordinal()];
        if (i3 == 1) {
            this.b.c(new v(i2, internalErrorCodeD));
            h = (i + 107) % 128;
            return;
        }
        if (i3 == 2) {
            this.c++;
            int i4 = i + 77;
            h = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            return;
        }
        if (i3 == 3) {
            this.b.c(new ad(i2, internalErrorCodeD, this.c));
        } else {
            if (i3 != 4) {
                return;
            }
            com.assaabloy.mobilekeys.api.internal.statistics.h hVar = this.b;
            int i5 = this.d + 1;
            this.d = i5;
            hVar.c(new y(i2, i5, internalErrorCodeD));
        }
    }

    public final void e(int i2) {
        this.b.c(new w(i2));
        int i3 = h + 117;
        i = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 75 / 0;
        }
    }

    public final void b(String str, Region region) {
        int i2 = i + 83;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            this.b.b(str, region);
        } else {
            this.b.b(str, region);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x035a A[Catch: all -> 0x0390, TryCatch #0 {all -> 0x0390, blocks: (B:48:0x034d, B:50:0x035a, B:53:0x0393), top: B:94:0x034d, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0451  */
    /* JADX WARN: Code duplicated, block: B:58:0x0454  */
    /* JADX WARN: Code duplicated, block: B:63:0x045f A[Catch: Exception -> 0x0454, TRY_LEAVE, TryCatch #4 {Exception -> 0x0454, blocks: (B:42:0x0318, B:47:0x0325, B:55:0x03da, B:59:0x0457, B:61:0x045d, B:62:0x045e, B:63:0x045f, B:70:0x04de, B:71:0x050a, B:73:0x0510, B:74:0x0511, B:45:0x031f, B:48:0x034d, B:50:0x035a, B:53:0x0393, B:64:0x048a, B:66:0x0497, B:69:0x04d8), top: B:102:0x0316, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0497 A[Catch: all -> 0x04d6, TryCatch #2 {all -> 0x04d6, blocks: (B:64:0x048a, B:66:0x0497, B:69:0x04d8), top: B:98:0x048a, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0514  */
    /* JADX WARN: Code duplicated, block: B:78:0x056a  */
    public static Object[] c(Context context, int i2, int i3, int i4) throws Throwable {
        Object[] objArr;
        int i5;
        boolean zEquals;
        Object objE;
        Object objE2;
        int i10;
        int i11;
        int iMaxMemory;
        int i12;
        if (context == null) {
            Object[] objArr2 = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
            int i13 = ~(i2 | (-219314441));
            int i14 = i4 + (((-1030913966) | i13) * (-196)) + 372322072 + ((i13 | 811599525) * 196);
            int i15 = i14 ^ (i14 << 13);
            int i16 = i15 ^ (i15 >>> 17);
            return objArr2;
        }
        i = (h + 51) % 128;
        try {
            Object[] objArr3 = new Object[1];
            g((-1883527296) - (KeyEvent.getMaxKeyCode() >> 16), "\u0000\u0000\u0000\u0000", "뒖鸬ഖ\ue7fe髷ᄋ\ue446쪓ᷲ᪾\uf610\uf1d4昨濅禇ጥ썶嵪\ue513꽕\ue66e절᫉", (char) KeyEvent.normalizeMetaState(0), "耭뮧뺏稏", objArr3);
            Class<?> cls = Class.forName(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            g(Color.green(0), "\u0000\u0000\u0000\u0000", "瀡⎵\uf1f7ⳋ㶧Ԍ麱뒹䩁㓞䟅嵽ﭾ䞉釗\u1755∕罾", (char) (ExpandableListView.getPackedPositionChild(0L) + 49060), "욡᷋ꎑᢿ", objArr4);
            Object objInvoke = cls.getMethod(((String) objArr4[0]).intern(), null).invoke(context, null);
            Object[] objArr5 = new Object[1];
            g(Color.alpha(0), "\u0000\u0000\u0000\u0000", "ᘤ䦡蜑泤鷛뗦啻湁坫텙䬚꽓ꣷ堒壼ཨ셠\ue4d6稴銬杬䙼宓頼胷ʵ겘\uda3e喹\ue05e숽緸磤\uf2d7", (char) View.combineMeasuredStates(0, 0), "⺠蒒⽥诺", objArr5);
            Class<?> cls2 = Class.forName(((String) objArr5[0]).intern());
            Object[] objArr6 = new Object[1];
            g((ViewConfiguration.getMinimumFlingVelocity() >> 16) - 2021670742, "\u0000\u0000\u0000\u0000", "巿婶\ue102壘乣", (char) (29052 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "ꪂ翀箇족", objArr6);
            if ((cls2.getField(((String) objArr6[0]).intern()).getInt(objInvoke) & 2) != 0) {
                objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[]{i ^ (i << 5)}};
                int i17 = i4 + (-1823402588) + (((~(243501557 | i2)) | 828379146) * 576) + (((~((~i2) | 1071880703)) | 142835856) * 576) + 405018256;
                int i18 = (i17 << 13) ^ i17;
                int i19 = i18 ^ (i18 >>> 17);
            } else {
                objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                int i20 = ~((-690567819) | i2);
                int i21 = ~i2;
                int i22 = i20 | (~(37145626 | i21));
                int i23 = ~(690567818 | i21);
                int i24 = i4 + (-1408851868) + ((i22 | i23) * (-516)) + (((~((-2099211) | i2)) | (~(i21 | (-35046417)))) * 516) + ((35046416 | i23) * 516);
                int i25 = (i24 << 13) ^ i24;
                int i26 = i25 ^ (i25 >>> 17);
                i = (h + 57) % 128;
            }
            if (((int[]) objArr[1])[0] != i2) {
                int i27 = i + 63;
                h = i27 % 128;
                if (i27 % 2 == 0) {
                    int i28 = 31 / 0;
                }
                return objArr;
            }
            try {
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1423865670);
                if (objE3 == null) {
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1797;
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 20;
                    char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    byte b = (byte) ($$b & 1);
                    byte b2 = (byte) (b - 1);
                    Object[] objArr7 = new Object[1];
                    j(b, b2, b2, objArr7);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, windowTouchSlop, maximumDrawingCacheSize, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE3).invoke(null, null);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1759989526);
                if (objE4 == null) {
                    int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 1796;
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 21;
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    byte b3 = (byte) ($$b & 2);
                    byte b4 = (byte) (b3 - 2);
                    Object[] objArr8 = new Object[1];
                    j(b3, b4, b4, objArr8);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, iIndexOf, cCombineMeasuredStates, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE4).get(null))) {
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1758142484);
                    if (objE5 == null) {
                        int i29 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1796;
                        int iResolveOpacity = 20 - Drawable.resolveOpacity(0, 0);
                        char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        Object[] objArr9 = new Object[1];
                        j(b5, b10, b10, objArr9);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i29, iResolveOpacity, cIndexOf, 827385589, false, (String) objArr9[0], null);
                    }
                    if (set.contains(((Field) objE5).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            Object[] objArr10 = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                            int i30 = (~((-433925663) | i2)) | 293603334;
                            int i31 = ~i2;
                            int i32 = i4 + (-577426856) + ((i30 | (~(434110110 | i31))) * 886) + (((~(i31 | 433925662)) | 293787782) * (-1772)) + ((~(i31 | 293787782)) * 886);
                            int i33 = i32 ^ (i32 << 13);
                            int i34 = i33 ^ (i33 >>> 17);
                            h = (i + 1) % 128;
                            return objArr10;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    Object[] objArr11 = {new int[]{i2}, new int[]{i2}, null, new int[]{i34 ^ (i34 << 5)}};
                    int i35 = (~((-433925663) | i2)) | 293603334;
                    int i36 = ~i2;
                    int i37 = i4 + (-577426856) + ((i35 | (~(434110110 | i36))) * 886) + (((~(i36 | 433925662)) | 293787782) * (-1772)) + ((~(i36 | 293787782)) * 886);
                    int i38 = i37 ^ (i37 << 13);
                    int i39 = i38 ^ (i38 >>> 17);
                    h = (i + 1) % 128;
                    return objArr11;
                }
                if ((i3 & 32) == 0) {
                    int i40 = i + 83;
                    h = i40 % 128;
                    try {
                        if (i40 % 2 == 0) {
                            if (Build.VERSION.SDK_INT > 40) {
                                Object[] objArr12 = new Object[1];
                                g(Color.red(0), "\u0000\u0000\u0000\u0000", "浬˺烖ᅬ躂㫬㛳⌐\uf533霧镳蓗䁵蔾⏭\u245f퇝㐰ꄭꆢ\u1cbb\uf209㹄᾿፸̃窸\ud80c", (char) (47575 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "↻⯠힞즹", objArr12);
                                try {
                                    Object[] objArr13 = {((String) objArr12[0]).intern()};
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                    if (objE2 == null) {
                                        int i41 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2098;
                                        int iGreen = Color.green(0) + 19;
                                        char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(0) + 60986);
                                        byte b11 = (byte) ($$b & 1);
                                        byte b12 = (byte) (b11 - 1);
                                        Object[] objArr14 = new Object[1];
                                        j(b11, b12, b12, objArr14);
                                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i41, iGreen, cNormalizeMetaState, -2008793813, false, (String) objArr14[0], new Class[]{String.class});
                                    }
                                    long jLongValue = ((Long) ((Method) objE2).invoke(null, objArr13)).longValue();
                                    long j = -351697998;
                                    long j2 = (((long) 980) * j) + (((long) (-978)) * jLongValue);
                                    long j3 = 979;
                                    long j4 = -1;
                                    long j5 = jLongValue ^ j4;
                                    long j10 = i2;
                                    long j11 = j10 ^ j4;
                                    long j12 = j2 + (((j5 | j11) ^ j4) * j3) + (((long) (-979)) * (j | j10)) + (j3 * (((j5 | j10) ^ j4) | ((j11 | j) ^ j4))) + ((long) 1260232446);
                                    int i42 = (int) (j12 >> 32);
                                    int i43 = (int) Runtime.getRuntime().totalMemory();
                                    int i44 = ~i43;
                                    i10 = i42 & ((-535680190) + (((~(i43 | 2122668114)) | (~((-1443125329) | i44)) | 5898917) * (-68)) + ((~(2128567031 | i44)) * (-68)) + (((~((-2122668115) | i44)) | 685441703) * 68));
                                    i11 = (int) j12;
                                    iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                    i12 = ~iMaxMemory;
                                    if ((i10 | (i11 & ((-1972008908) + (((~((-59743466) | i12)) | (~(1496969875 | i12))) * (-867)) + (((~((-59743466) | iMaxMemory)) | 42339432 | (~(1496969875 | iMaxMemory))) * (-1734)) + (((~(iMaxMemory | 1539309307)) | (~(i12 | (-42339433))) | (~((-17404034) | iMaxMemory))) * 867)))) == 1) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } catch (Throwable th2) {
                                    Throwable cause = th2.getCause();
                                    if (cause != null) {
                                        throw cause;
                                    }
                                    throw th2;
                                }
                            } else {
                                Object[] objArr15 = new Object[1];
                                g((-1410722783) - View.combineMeasuredStates(0, 0), "\u0000\u0000\u0000\u0000", "乺\ue4e6녴\uda1a暽\udebe\ud9bb靂腨⑆ヒ끚밺", (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 60113), "℥\uea14톫ꏪ", objArr15);
                                try {
                                    Object[] objArr16 = {((String) objArr15[0]).intern()};
                                    objE = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                    if (objE == null) {
                                        int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 976;
                                        int i45 = 18 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                                        char packedPositionGroup = (char) (8784 - ExpandableListView.getPackedPositionGroup(0L));
                                        byte b13 = (byte) ($$b & 2);
                                        byte b14 = (byte) (b13 - 2);
                                        Object[] objArr17 = new Object[1];
                                        j(b13, b14, b14, objArr17);
                                        objE = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, i45, packedPositionGroup, 396302935, false, (String) objArr17[0], new Class[]{String.class});
                                    }
                                    Object objInvoke2 = ((Method) objE).invoke(null, objArr16);
                                    Object[] objArr18 = new Object[1];
                                    g(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 944778005, "\u0000\u0000\u0000\u0000", "翉", (char) (25419 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), "ᐫ倫䨸ᕣ", objArr18);
                                    zEquals = objInvoke2.equals(((String) objArr18[0]).intern());
                                } catch (Throwable th3) {
                                    Throwable cause2 = th3.getCause();
                                    if (cause2 != null) {
                                        throw cause2;
                                    }
                                    throw th3;
                                }
                            }
                            if (zEquals) {
                                Object[] objArr19 = {new int[]{i2}, new int[]{i2 ^ 10}, null, new int[]{i ^ (i << 5)}};
                                int i46 = ~i2;
                                int i47 = i4 + (-2009361116) + (((~(i46 | 696231442)) | 31482002) * (-1042)) + ((696231442 | i2) * 521) + (((~(i46 | 704636562)) | (~(i2 | (-31482003))) | 23076882) * 521) + 16;
                                int i48 = i47 ^ (i47 << 13);
                                int i49 = i48 ^ (i48 >>> 17);
                                return objArr19;
                            }
                            i5 = i2;
                        } else {
                            if (Build.VERSION.SDK_INT > 33) {
                                Object[] objArr110 = new Object[1];
                                g(Color.red(0), "\u0000\u0000\u0000\u0000", "浬˺烖ᅬ躂㫬㛳⌐\uf533霧镳蓗䁵蔾⏭\u245f퇝㐰ꄭꆢ\u1cbb\uf209㹄᾿፸̃窸\ud80c", (char) (47575 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "↻⯠힞즹", objArr110);
                                Object[] objArr111 = {((String) objArr110[0]).intern()};
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                if (objE2 == null) {
                                    int i410 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2098;
                                    int iGreen2 = Color.green(0) + 19;
                                    char cNormalizeMetaState2 = (char) (KeyEvent.normalizeMetaState(0) + 60986);
                                    byte b15 = (byte) ($$b & 1);
                                    byte b16 = (byte) (b15 - 1);
                                    Object[] objArr112 = new Object[1];
                                    j(b15, b16, b16, objArr112);
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i410, iGreen2, cNormalizeMetaState2, -2008793813, false, (String) objArr112[0], new Class[]{String.class});
                                }
                                long jLongValue2 = ((Long) ((Method) objE2).invoke(null, objArr111)).longValue();
                                long j13 = -351697998;
                                long j14 = (((long) 980) * j13) + (((long) (-978)) * jLongValue2);
                                long j15 = 979;
                                long j16 = -1;
                                long j17 = jLongValue2 ^ j16;
                                long j18 = i2;
                                long j19 = j18 ^ j16;
                                long j110 = j14 + (((j17 | j19) ^ j16) * j15) + (((long) (-979)) * (j13 | j18)) + (j15 * (((j17 | j18) ^ j16) | ((j19 | j13) ^ j16))) + ((long) 1260232446);
                                int i411 = (int) (j110 >> 32);
                                int i412 = (int) Runtime.getRuntime().totalMemory();
                                int i413 = ~i412;
                                i10 = i411 & ((-535680190) + (((~(i412 | 2122668114)) | (~((-1443125329) | i413)) | 5898917) * (-68)) + ((~(2128567031 | i413)) * (-68)) + (((~((-2122668115) | i413)) | 685441703) * 68));
                                i11 = (int) j110;
                                iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                i12 = ~iMaxMemory;
                                if ((i10 | (i11 & ((-1972008908) + (((~((-59743466) | i12)) | (~(1496969875 | i12))) * (-867)) + (((~((-59743466) | iMaxMemory)) | 42339432 | (~(1496969875 | iMaxMemory))) * (-1734)) + (((~(iMaxMemory | 1539309307)) | (~(i12 | (-42339433))) | (~((-17404034) | iMaxMemory))) * 867)))) == 1) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else {
                                Object[] objArr113 = new Object[1];
                                g((-1410722783) - View.combineMeasuredStates(0, 0), "\u0000\u0000\u0000\u0000", "乺\ue4e6녴\uda1a暽\udebe\ud9bb靂腨⑆ヒ끚밺", (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 60113), "℥\uea14톫ꏪ", objArr113);
                                Object[] objArr114 = {((String) objArr113[0]).intern()};
                                objE = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                if (objE == null) {
                                    int threadPriority2 = ((Process.getThreadPriority(0) + 20) >> 6) + 976;
                                    int i414 = 18 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                                    char packedPositionGroup2 = (char) (8784 - ExpandableListView.getPackedPositionGroup(0L));
                                    byte b17 = (byte) ($$b & 2);
                                    byte b18 = (byte) (b17 - 2);
                                    Object[] objArr115 = new Object[1];
                                    j(b17, b18, b18, objArr115);
                                    objE = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority2, i414, packedPositionGroup2, 396302935, false, (String) objArr115[0], new Class[]{String.class});
                                }
                                Object objInvoke3 = ((Method) objE).invoke(null, objArr114);
                                Object[] objArr116 = new Object[1];
                                g(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 944778005, "\u0000\u0000\u0000\u0000", "翉", (char) (25419 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), "ᐫ倫䨸ᕣ", objArr116);
                                zEquals = objInvoke3.equals(((String) objArr116[0]).intern());
                            }
                            if (zEquals) {
                                Object[] objArr117 = {new int[]{i2}, new int[]{i2 ^ 10}, null, new int[]{i49 ^ (i49 << 5)}};
                                int i415 = ~i2;
                                int i416 = i4 + (-2009361116) + (((~(i415 | 696231442)) | 31482002) * (-1042)) + ((696231442 | i2) * 521) + (((~(i415 | 704636562)) | (~(i2 | (-31482003))) | 23076882) * 521) + 16;
                                int i417 = i416 ^ (i416 << 13);
                                int i418 = i417 ^ (i417 >>> 17);
                                return objArr117;
                            }
                            i5 = i2;
                        }
                    } catch (Exception unused) {
                    }
                } else {
                    i5 = i2;
                }
                Object[] objArr20 = {new int[]{i5}, new int[]{i5}, null, new int[1]};
                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                int i50 = ~startUptimeMillis;
                int i51 = 1726100596 + (((~((-385591979) | i50)) | 341838506 | (~((-342121467) | i50)) | (~(385874938 | startUptimeMillis))) * (-84));
                int i52 = (~(startUptimeMillis | (-342121467))) | 385591978;
                int i53 = ~(i50 | 342121466);
                int i54 = i4 + i51 + ((i52 | i53) * (-84)) + (((-385874939) | i53) * 84);
                int i55 = i54 ^ (i54 << 13);
                int i56 = i55 ^ (i55 >>> 17);
                ((int[]) objArr20[r3])[0] = i56 ^ (i56 << 5);
                return objArr20;
            } catch (Throwable th4) {
                Throwable cause3 = th4.getCause();
                if (cause3 != null) {
                    throw cause3;
                }
                throw th4;
            }
        } catch (Throwable th5) {
            Throwable cause4 = th5.getCause();
            if (cause4 != null) {
                throw cause4;
            }
            throw th5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
    
        return com.assaabloy.mobilekeys.api.internal.InternalErrorCode.UNKNOWN_ERROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r2 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r2 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        r1 = r1 + 65;
        com.assaabloy.mobilekeys.api.internal.r.f.h = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if ((r1 % 2) == 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.assaabloy.mobilekeys.api.internal.InternalErrorCode d(com.assaabloy.mobilekeys.api.internal.InternalErrorCode r2) {
        /*
            int r0 = com.assaabloy.mobilekeys.api.internal.r.f.h
            int r0 = r0 + 71
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.r.f.i = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L13
            r0 = 94
            int r0 = r0 / 0
            if (r2 == 0) goto L22
            goto L15
        L13:
            if (r2 == 0) goto L22
        L15:
            int r1 = r1 + 65
            int r0 = r1 % 128
            com.assaabloy.mobilekeys.api.internal.r.f.h = r0
            int r1 = r1 % 2
            if (r1 == 0) goto L20
            return r2
        L20:
            r2 = 0
            throw r2
        L22:
            com.assaabloy.mobilekeys.api.internal.InternalErrorCode r2 = com.assaabloy.mobilekeys.api.internal.InternalErrorCode.UNKNOWN_ERROR
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.f.d(com.assaabloy.mobilekeys.api.internal.InternalErrorCode):com.assaabloy.mobilekeys.api.internal.InternalErrorCode");
    }
}
