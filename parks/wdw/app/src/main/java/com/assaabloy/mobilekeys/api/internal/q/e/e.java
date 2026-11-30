package com.assaabloy.mobilekeys.api.internal.q.e;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MigrationException;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.b.a;
import com.assaabloy.mobilekeys.api.internal.d.b;
import com.assaabloy.mobilekeys.api.internal.d.i;
import com.assaabloy.mobilekeys.api.internal.statistics.h;
import com.assaabloy.mobilekeys.api.internal.statistics.l;
import com.assaabloy.mobilekeys.api.internal.statistics.o;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class e implements b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int g;
    private static int[] h;
    private static int i;

    @Nullable
    private final MobileKeysCallback a;

    @NotNull
    private final a b;

    @NotNull
    private final Log4KeysLogger c;

    @Nullable
    private final h d;

    @NotNull
    private final List<d> e;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.q.e.e$e, reason: collision with other inner class name */
    public /* synthetic */ class C0105e {
        public static final /* synthetic */ int[] a;
        private static int d = 0;
        private static int e = 1;

        static {
            int[] iArr = new int[d.EnumC0104d.values().length];
            try {
                iArr[d.EnumC0104d.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.EnumC0104d.d.ordinal()] = 2;
                int i = e;
                d = (((i | 21) << 1) - (i ^ 21)) % 128;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.EnumC0104d.a.ordinal()] = 3;
                int i2 = e;
                d = ((i2 & 57) + (i2 | 57)) % 128;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int i3 = d;
            e = (((i3 | 5) << 1) - (i3 ^ 5)) % 128;
        }
    }

    private static String $$c(short s, short s2, short s3) {
        int i2 = s2 + 66;
        byte[] bArr = $$a;
        int i3 = s + 4;
        int i4 = s3 * 3;
        byte[] bArr2 = new byte[i4 + 1];
        int i5 = -1;
        if (bArr == null) {
            i2 = (-i3) + i2;
            i3 = i3;
            bArr = bArr;
            i5 = -1;
        }
        while (true) {
            int i10 = i5 + 1;
            bArr2[i10] = (byte) i2;
            int i11 = i3 + 1;
            if (i10 == i4) {
                return new String(bArr2, 0);
            }
            byte[] bArr3 = bArr;
            i2 = (-bArr[i11]) + i2;
            i3 = i11;
            bArr = bArr3;
            i5 = i10;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        g = 1;
        h = new int[]{751412508, 1326833087, -1399012400, 500469427, -135272390, 1509683394, 27592700, -2020319213, -1488944278, -412908840, 438559434, 1678766578, -137063497, 487503407, 463200721, -1445118926, -2106024487, 233561272};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull List<? extends d> list, @Nullable h hVar, @Nullable MobileKeysCallback mobileKeysCallback, @NotNull a aVar) throws Throwable {
        Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = list;
        this.d = hVar;
        this.a = mobileKeysCallback;
        this.b = aVar;
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.c = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTapTimeout() >> 16) + 704, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 43, (char) (4770 - KeyEvent.normalizeMetaState(0)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private final Void e(List<String> list, String str, ApiException apiException) throws Throwable {
        Log4KeysLogger log4KeysLogger = this.c;
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        f(new int[]{776803830, 263693563, 1928315764, 576818741, -797487913, -977397059}, 10 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(str);
        Object[] objArr2 = new Object[1];
        f(new int[]{-1621145082, -1697688662, -1608136753, 1934951314}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 7, objArr2);
        sb.append(((String) objArr2[0]).intern());
        log4KeysLogger.error(sb.toString());
        h hVar = this.d;
        if (hVar != null) {
            hVar.c(new l(list, str, this.b.t()));
        } else {
            i = (g + 83) % 128;
        }
        if (apiException != null) {
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr3 = new Object[1];
            f(new int[]{776803830, 263693563, 1928315764, 576818741, -360998394, 1360272571, 228980671, -1961465772, -173915881, 163924897, 1323407898, -2090842606, 1112690453, 950149511, 786906154, 1610877039, -1293229526, 1481181146}, 36 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr3);
            sb2.append(((String) objArr3[0]).intern());
            sb2.append(str);
            throw new MigrationException(sb2.toString(), apiException);
        }
        StringBuilder sb3 = new StringBuilder();
        Object[] objArr4 = new Object[1];
        f(new int[]{776803830, 263693563, 1928315764, 576818741, -360998394, 1360272571, 228980671, -1961465772, -173915881, 163924897, 1323407898, -2090842606, 1112690453, 950149511, 786906154, 1610877039, -1293229526, 1481181146}, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 35, objArr4);
        sb3.append(((String) objArr4[0]).intern());
        sb3.append(str);
        throw new MigrationException(sb3.toString());
    }

    private static void f(int[] iArr, int i2, Object[] objArr) throws Throwable {
        long j;
        int length;
        int[] iArr2;
        n nVar = new n();
        char[] cArr = new char[4];
        int i3 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = h;
        int i4 = 451735595;
        Class cls = Integer.TYPE;
        int i5 = 0;
        if (iArr3 != null) {
            int i10 = $10 + 23;
            $11 = i10 % 128;
            if (i10 % 2 == 0) {
                length = iArr3.length;
                iArr2 = new int[length];
            } else {
                length = iArr3.length;
                iArr2 = new int[length];
            }
            int i11 = 0;
            j = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE == null) {
                        int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2218;
                        int size = View.MeasureSpec.getSize(i5) + 20;
                        char c = (char) (ExpandableListView.getPackedPositionForGroup(i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i5) == 0L ? 0 : -1));
                        byte b = $$a[i5];
                        byte b2 = (byte) (b - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, size, c, -1131886286, false, $$c(b2, (byte) (b2 + 3), b), new Class[]{cls});
                    }
                    iArr2[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i11++;
                    i4 = i4;
                    i3 = i3;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr2;
        } else {
            j = 0;
        }
        int i12 = i3;
        int i13 = i4;
        int length2 = iArr3.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = h;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i14])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i13);
                if (objE2 == null) {
                    int gidForName2 = 2216 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + SeosApduFactory.INS_CORE_ADMINISTRATION;
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    byte b3 = $$a[0];
                    byte b4 = (byte) (b3 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName2, modifierMetaStateMask, cResolveSize, -1131886286, false, $$c(b4, (byte) (b4 + 3), b3), new Class[]{cls});
                }
                iArr6[i14] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i14++;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i15 = nVar.d;
            if (i15 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            $11 = ($10 + 19) % 128;
            int i16 = iArr[i15];
            char c2 = (char) (i16 >> 16);
            cArr3[0] = c2;
            char c3 = (char) i16;
            char c4 = 1;
            cArr3[1] = c3;
            int i17 = 16;
            char c5 = (char) (iArr[i15 + 1] >> 16);
            cArr3[i12] = c5;
            char c10 = (char) iArr[i15 + 1];
            cArr3[3] = c10;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c5 << 16) + c10;
            n.a(iArr4);
            int i18 = 0;
            while (i18 < i17) {
                int i19 = nVar.e ^ iArr4[i18];
                nVar.e = i19;
                int iD = n.d(i19);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i12] = nVar;
                objArr4[c4] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    int i20 = (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1)) + 1199;
                    int i21 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 17;
                    char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                    byte b5 = $$a[0];
                    byte b10 = (byte) (b5 - 1);
                    byte b11 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i20, i21, cIndexOf, -1545368315, false, $$c(b10, b11, b11), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i18++;
                $10 = ($11 + 107) % 128;
                c4 = c4;
                i17 = i17;
            }
            char c11 = c4;
            int i22 = nVar.e;
            int i23 = nVar.b;
            nVar.e = i23;
            nVar.b = i22;
            int i24 = i22 ^ iArr4[i17];
            nVar.b = i24;
            int i25 = iArr4[17] ^ i23;
            nVar.e = i25;
            cArr3[0] = (char) (i25 >>> 16);
            cArr3[c11] = (char) i25;
            cArr3[i12] = (char) (i24 >>> 16);
            cArr3[3] = (char) i24;
            n.a(iArr4);
            int i26 = nVar.d;
            cArr2[i26 * 2] = cArr3[0];
            cArr2[(i26 * 2) + 1] = cArr3[c11];
            cArr2[(i26 * 2) + 2] = cArr3[i12];
            cArr2[(i26 * 2) + 3] = cArr3[3];
            int i27 = i12;
            Object[] objArr5 = new Object[i27];
            objArr5[c11] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                int i28 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1198;
                int windowTouchSlop = 18 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                char windowTouchSlop2 = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                byte b12 = $$a[0];
                byte b13 = (byte) (b12 - 1);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i28, windowTouchSlop, windowTouchSlop2, -898472669, false, $$c(b13, (byte) (-b13), b12), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            i12 = i27;
        }
    }

    static void init$0() {
        $$a = new byte[]{0, -12, -24, SeosApduFactory.INS_PUT_DATA};
        $$b = 111;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.b
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.d.e d() {
        Log4KeysLogger log4KeysLogger = this.c;
        StringBuilder sb = new StringBuilder();
        sb.append(this.e.size());
        Object[] objArr = new Object[1];
        f(new int[]{-134366925, 2018766957, 1510497935, 1210935147, 550442541, -838137145, -1357049440, -642662190}, Color.rgb(0, 0, 0) + 16777229, objArr);
        sb.append(((String) objArr[0]).intern());
        log4KeysLogger.debug(sb.toString());
        ArrayList arrayList = new ArrayList();
        for (d dVar : this.e) {
            Log4KeysLogger log4KeysLogger2 = this.c;
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr2 = new Object[1];
            f(new int[]{1322209846, 1210426351, 1084734078, -670550043, -988020626, 1814128825, 1928315764, 576818741, 1049187888, 1279425543}, 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr2);
            sb2.append(((String) objArr2[0]).intern());
            sb2.append(com.assaabloy.mobilekeys.common.c.e.h.e(dVar));
            log4KeysLogger2.debug(sb2.toString());
            try {
                int i2 = C0105e.a[dVar.b().ordinal()];
                if (i2 == 1) {
                    Log4KeysLogger log4KeysLogger3 = this.c;
                    StringBuilder sb3 = new StringBuilder();
                    Object[] objArr3 = new Object[1];
                    f(new int[]{-163080530, 777781133, 598035093, 1757763086, -988020626, 1814128825, 1928315764, 576818741, 1049187888, 1279425543}, 19 - View.combineMeasuredStates(0, 0), objArr3);
                    sb3.append(((String) objArr3[0]).intern());
                    sb3.append(com.assaabloy.mobilekeys.common.c.e.h.e(dVar));
                    log4KeysLogger3.debug(sb3.toString());
                    i = (g + 61) % 128;
                } else if (i2 == 2) {
                    arrayList.add(com.assaabloy.mobilekeys.common.c.e.h.e(dVar));
                    g = (i + 83) % 128;
                } else if (i2 == 3) {
                    e(arrayList, com.assaabloy.mobilekeys.common.c.e.h.e(dVar), null);
                    throw new KotlinNothingValueException();
                }
            } catch (ApiException e) {
                e(arrayList, com.assaabloy.mobilekeys.common.c.e.h.e(dVar), e);
                throw new KotlinNothingValueException();
            }
        }
        if (!arrayList.isEmpty()) {
            g = (i + 73) % 128;
            h hVar = this.d;
            if (hVar != null) {
                hVar.c(new o(arrayList));
            }
        }
        MobileKeysCallback mobileKeysCallback = this.a;
        if (mobileKeysCallback == null) {
            return new i();
        }
        com.assaabloy.mobilekeys.api.internal.d.o oVar = new com.assaabloy.mobilekeys.api.internal.d.o(mobileKeysCallback);
        int i3 = i + 107;
        g = i3 % 128;
        if (i3 % 2 != 0) {
            return oVar;
        }
        throw null;
    }
}
