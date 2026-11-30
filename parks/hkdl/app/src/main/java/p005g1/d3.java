package p005g1;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import com.baidu.location.LocationConst;
import d0.f;
import d0.m;
import d0.n;
import h1.a2;
import h1.b2;
import j1.o;
import j1.q;
import j1.t;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import p002c0.f2;
import p002c0.w0;
import p004d3.d0;
import p004d3.f0;
import p004d3.g;
import p004d3.u;
import p008k1.k2;
import z.a0;
import z.c0;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u008b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b\"\u0010#J+\u0010)\u001a\u00020(2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020$¢\u0006\u0004\b)\u0010*J+\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020\u0007H\u0007¢\u0006\u0004\b1\u00102J=\u00106\u001a\u0002002\b\u00104\u001a\u0004\u0018\u0001032\u0006\u0010,\u001a\u00020+2\u0006\u00105\u001a\u00020(2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020\u0007H\u0007¢\u0006\u0004\b6\u00107J'\u0010>\u001a\u00020=2\u0006\u00109\u001a\u0002082\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0001¢\u0006\u0004\b>\u0010?R\u0017\u0010E\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010K\u001a\u00020F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010P\u001a\u00020L8\u0006¢\u0006\f\n\u0004\b6\u0010M\u001a\u0004\bN\u0010OR\u0018\u0010T\u001a\u00020\u0004*\u00020Q8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lg1/d3;", "", "<init>", "()V", "Lg1/z2;", "i", "(Landroidx/compose/runtime/Composer;I)Lg1/z2;", "Landroidx/compose/ui/graphics/i0;", "containerColor", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContentColor", "dayInSelectionRangeContainerColor", "dividerColor", "Lg1/he;", "dateTextFieldColors", "j", "(JJJJJJJJJJJJJJJJJJJJJJJJLg1/he;Landroidx/compose/runtime/Composer;IIII)Lg1/z2;", "", "yearSelectionSkeleton", "selectedDateSkeleton", "selectedDateDescriptionSkeleton", "Lg1/e3;", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lg1/e3;", "Lg1/x5;", "displayMode", "Landroidx/compose/ui/Modifier;", "modifier", "contentColor", "", "g", "(ILandroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "", "selectedDateMillis", "dateFormatter", "d", "(Ljava/lang/Long;ILg1/e3;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lz/a0;", "", "decayAnimationSpec", "Lc0/w0;", "p", "(Landroidx/compose/foundation/lazy/LazyListState;Lz/a0;Landroidx/compose/runtime/Composer;II)Lc0/w0;", "Lkotlin/ranges/IntRange;", "b", "Lkotlin/ranges/IntRange;", "o", "()Lkotlin/ranges/IntRange;", "YearRange", "Lu3/h;", "c", "F", "getTonalElevation-D9Ej5fM", "()F", "TonalElevation", "Lg1/wb;", "Lg1/wb;", "m", "()Lg1/wb;", "AllDates", "Lg1/a2;", "n", "(Lg1/a2;Landroidx/compose/runtime/Composer;I)Lg1/z2;", "defaultDatePickerColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 DatePicker.jvm.kt\nandroidx/compose/material3/DatePicker_jvmKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1#2:2306\n87#3:2307\n126#3:2308\n114#3:2309\n138#3:2310\n90#3:2311\n129#3:2312\n111#3:2313\n135#3:2314\n35#4:2315\n1282#5,6:2316\n1282#5,6:2322\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerDefaults\n*L\n654#1:2307\n660#1:2308\n696#1:2309\n697#1:2310\n704#1:2311\n705#1:2312\n712#1:2313\n713#1:2314\n710#1:2315\n722#1:2316,6\n745#1:2322,6\n*E\n"})
public final class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d3 f12943a = new d3();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final IntRange YearRange = new IntRange(1900, 2100);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float TonalElevation = t.f18131a.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final wb AllDates = new a();

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"g1/d3$a", "Lg1/wb;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements wb {
        a() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"g1/d3$b", "Ld0/n;", "", "velocity", "decayOffset", "b", "(FF)F", "a", "(F)F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ n f12947a;

        b(n nVar) {
            this.f12947a = nVar;
        }

        @Override // d0.n
        public float a(float velocity) {
            return this.f12947a.a(velocity);
        }

        @Override // d0.n
        public float b(float velocity, float decayOffset) {
            return 0.0f;
        }
    }

    private d3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, f0 f0Var) {
        d0.j0(f0Var, g.INSTANCE.b());
        d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(d3 d3Var, Long l6, int i6, e3 e3Var, Modifier modifier, long j6, int i7, int i8, Composer composer, int i9) {
        d3Var.d(l6, i6, e3Var, modifier, j6, composer, k2.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(d3 d3Var, int i6, Modifier modifier, long j6, int i7, int i8, Composer composer, int i9) {
        d3Var.g(i6, modifier, j6, composer, k2.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ e3 l(d3 d3Var, String str, String str2, String str3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = "yMMMM";
        }
        if ((i6 & 2) != 0) {
            str2 = "yMMMd";
        }
        if ((i6 & 4) != 0) {
            str3 = "yMMMMEEEEd";
        }
        return d3Var.k(str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0159  */
    /* JADX WARN: Code duplicated, block: B:101:0x016f  */
    /* JADX WARN: Code duplicated, block: B:103:0x017d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0188  */
    /* JADX WARN: Code duplicated, block: B:107:0x019a  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01de  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:117:0x0209  */
    /* JADX WARN: Code duplicated, block: B:119:0x0213  */
    /* JADX WARN: Code duplicated, block: B:120:0x0229  */
    /* JADX WARN: Code duplicated, block: B:125:0x0256  */
    /* JADX WARN: Code duplicated, block: B:128:0x029c  */
    /* JADX WARN: Code duplicated, block: B:130:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:133:0x02af  */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:95:0x0127  */
    /* JADX WARN: Code duplicated, block: B:97:0x0139  */
    /* JADX WARN: Code duplicated, block: B:98:0x014f  */
    public final void d(Long l6, final int i6, e3 e3Var, Modifier modifier, long j6, Composer composer, final int i7, final int i8) {
        int i9;
        Modifier modifier2;
        long headlineContentColor;
        int i10;
        boolean z6;
        Composer composer2;
        final Modifier modifier3;
        final long j7;
        p008k1.d3 d3VarF;
        Modifier modifier4;
        int i11;
        long j8;
        Modifier modifier5;
        String strB;
        String strC;
        String strB2;
        x5.Companion companion;
        final String str;
        boolean zChanged;
        Object objO;
        x5.Companion companion2;
        x5.Companion companion3;
        final Long l7 = l6;
        final e3 e3Var2 = e3Var;
        Composer composerD = composer.D(1913724796);
        if ((i8 & 1) != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = (composerD.changed(l7) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        if ((i8 & 2) != 0) {
            i9 |= 48;
        } else if ((i7 & 48) == 0) {
            i9 |= composerD.z(i6) ? 32 : 16;
        }
        if ((i8 & 4) != 0) {
            i9 |= 384;
        } else if ((i7 & 384) == 0) {
            i9 |= (i7 & 512) == 0 ? composerD.changed(e3Var2) : composerD.R(e3Var2) ? 256 : 128;
        }
        int i12 = i8 & 8;
        if (i12 == 0) {
            if ((i7 & 3072) == 0) {
                modifier2 = modifier;
                i9 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            if ((i7 & 24576) == 0) {
                if ((i8 & 16) == 0) {
                    headlineContentColor = j6;
                    int i13 = composerD.A(headlineContentColor) ? 16384 : 8192;
                    i9 |= i13;
                } else {
                    headlineContentColor = j6;
                }
                i9 |= i13;
            } else {
                headlineContentColor = j6;
            }
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i7 & 196608) == 0) {
                if (composerD.changed(this)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i9 |= i10;
            }
            if ((74899 & i9) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0 || composerD.s()) {
                    if (i12 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 16) != 0) {
                        headlineContentColor = i(composerD, (i9 >> 15) & 14).getHeadlineContentColor();
                        i9 &= -57345;
                    }
                    i11 = i9;
                    j8 = headlineContentColor;
                    modifier5 = modifier4;
                } else {
                    composerD.r();
                    if ((i8 & 16) != 0) {
                        i9 &= -57345;
                    }
                    i11 = i9;
                    j8 = headlineContentColor;
                    modifier5 = modifier2;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(1913724796, i11, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:684)");
                }
                Locale localeA = a1.a(composerD, 0);
                strB = e3.b(e3Var, l7, localeA, false, 4, null);
                e3Var2 = e3Var;
                l7 = l7;
                strC = e3Var2.c(l7, localeA, true);
                strB2 = "";
                if (strC == null) {
                    composerD.v(380185931);
                    companion3 = x5.INSTANCE;
                    if (x5.f(i6, companion3.b())) {
                        composerD.v(843549871);
                        a2.Companion companion4 = a2.INSTANCE;
                        strC = b2.b(a2.a(ra.f14703q), composerD, 0);
                        composerD.t();
                    } else if (x5.f(i6, companion3.a())) {
                        composerD.v(843552842);
                        a2.Companion companion5 = a2.INSTANCE;
                        strC = b2.b(a2.a(ra.f14698l), composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(380407362);
                        composerD.t();
                        strC = "";
                    }
                    composerD.t();
                } else {
                    composerD.v(843542258);
                    composerD.t();
                }
                if (strB == null) {
                    composerD.v(380507587);
                    companion2 = x5.INSTANCE;
                    if (x5.f(i6, companion2.b())) {
                        composerD.v(843560257);
                        a2.Companion companion6 = a2.INSTANCE;
                        strB = b2.b(a2.a(ra.f14700n), composerD, 0);
                        composerD.t();
                    } else if (x5.f(i6, companion2.a())) {
                        composerD.v(843562784);
                        a2.Companion companion7 = a2.INSTANCE;
                        strB = b2.b(a2.a(ra.f14692f), composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(380705954);
                        composerD.t();
                        strB = "";
                    }
                    composerD.t();
                } else {
                    composerD.v(843557408);
                    composerD.t();
                }
                companion = x5.INSTANCE;
                if (x5.f(i6, companion.b())) {
                    composerD.v(843570444);
                    a2.Companion companion8 = a2.INSTANCE;
                    strB2 = b2.b(a2.a(ra.f14701o), composerD, 0);
                    composerD.t();
                } else if (x5.f(i6, companion.a())) {
                    composerD.v(843573323);
                    a2.Companion companion9 = a2.INSTANCE;
                    strB2 = b2.b(a2.a(ra.f14693g), composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(381043234);
                    composerD.t();
                }
                str = String.format(strB2, Arrays.copyOf(new Object[]{strC}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                zChanged = composerD.changed(str);
                objO = composerD.O();
                if (zChanged || objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: g1.a3
                        public final Object invoke(Object obj) {
                            return d3.e(str, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composer2 = composerD;
                Modifier modifier6 = modifier5;
                af.g(strB, u.f(modifier5, false, (Function1) objO, 1, null), j8, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, composer2, (i11 >> 6) & 896, 24576, 245752);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier6;
                j7 = j8;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                j7 = headlineContentColor;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.b3
                    public final Object invoke(Object obj, Object obj2) {
                        return d3.f(this.f12762a, l7, i6, e3Var2, modifier3, j7, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        modifier2 = modifier;
        if ((i7 & 24576) == 0) {
            if ((i8 & 16) == 0) {
                headlineContentColor = j6;
                if (composerD.A(headlineContentColor)) {
                }
                i9 |= i13;
            } else {
                headlineContentColor = j6;
            }
            i9 |= i13;
        } else {
            headlineContentColor = j6;
        }
        if ((i8 & 32) != 0) {
            i9 |= 196608;
        } else if ((i7 & 196608) == 0) {
            if (composerD.changed(this)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i9 |= i10;
        }
        if ((74899 & i9) != 74898) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i9 & 1)) {
            composerD.S();
            if ((i7 & 1) != 0) {
                if (i12 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 16) != 0) {
                    headlineContentColor = i(composerD, (i9 >> 15) & 14).getHeadlineContentColor();
                    i9 &= -57345;
                }
                i11 = i9;
                j8 = headlineContentColor;
                modifier5 = modifier4;
            } else {
                if (i12 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 16) != 0) {
                    headlineContentColor = i(composerD, (i9 >> 15) & 14).getHeadlineContentColor();
                    i9 &= -57345;
                }
                i11 = i9;
                j8 = headlineContentColor;
                modifier5 = modifier4;
            }
            composerD.J();
            if (d.P()) {
                d.Y(1913724796, i11, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:684)");
            }
            Locale localeA2 = a1.a(composerD, 0);
            strB = e3.b(e3Var, l7, localeA2, false, 4, null);
            e3Var2 = e3Var;
            l7 = l7;
            strC = e3Var2.c(l7, localeA2, true);
            strB2 = "";
            if (strC == null) {
                composerD.v(380185931);
                companion3 = x5.INSTANCE;
                if (x5.f(i6, companion3.b())) {
                    composerD.v(843549871);
                    a2.Companion companion10 = a2.INSTANCE;
                    strC = b2.b(a2.a(ra.f14703q), composerD, 0);
                    composerD.t();
                } else if (x5.f(i6, companion3.a())) {
                    composerD.v(843552842);
                    a2.Companion companion11 = a2.INSTANCE;
                    strC = b2.b(a2.a(ra.f14698l), composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(380407362);
                    composerD.t();
                    strC = "";
                }
                composerD.t();
            } else {
                composerD.v(843542258);
                composerD.t();
            }
            if (strB == null) {
                composerD.v(380507587);
                companion2 = x5.INSTANCE;
                if (x5.f(i6, companion2.b())) {
                    composerD.v(843560257);
                    a2.Companion companion12 = a2.INSTANCE;
                    strB = b2.b(a2.a(ra.f14700n), composerD, 0);
                    composerD.t();
                } else if (x5.f(i6, companion2.a())) {
                    composerD.v(843562784);
                    a2.Companion companion13 = a2.INSTANCE;
                    strB = b2.b(a2.a(ra.f14692f), composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(380705954);
                    composerD.t();
                    strB = "";
                }
                composerD.t();
            } else {
                composerD.v(843557408);
                composerD.t();
            }
            companion = x5.INSTANCE;
            if (x5.f(i6, companion.b())) {
                composerD.v(843570444);
                a2.Companion companion14 = a2.INSTANCE;
                strB2 = b2.b(a2.a(ra.f14701o), composerD, 0);
                composerD.t();
            } else if (x5.f(i6, companion.a())) {
                composerD.v(843573323);
                a2.Companion companion15 = a2.INSTANCE;
                strB2 = b2.b(a2.a(ra.f14693g), composerD, 0);
                composerD.t();
            } else {
                composerD.v(381043234);
                composerD.t();
            }
            str = String.format(strB2, Arrays.copyOf(new Object[]{strC}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            zChanged = composerD.changed(str);
            objO = composerD.O();
            if (zChanged) {
                objO = new Function1() { // from class: g1.a3
                    public final Object invoke(Object obj) {
                        return d3.e(str, (f0) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: g1.a3
                    public final Object invoke(Object obj) {
                        return d3.e(str, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            Modifier modifier7 = modifier5;
            af.g(strB, u.f(modifier5, false, (Function1) objO, 1, null), j8, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, composer2, (i11 >> 6) & 896, 24576, 245752);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier7;
            j7 = j8;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            j7 = headlineContentColor;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.b3
                public final Object invoke(Object obj, Object obj2) {
                    return d3.f(this.f12762a, l7, i6, e3Var2, modifier3, j7, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x0116  */
    /* JADX WARN: Code duplicated, block: B:76:0x0120  */
    /* JADX WARN: Code duplicated, block: B:77:0x015f  */
    /* JADX WARN: Code duplicated, block: B:80:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0173  */
    /* JADX WARN: Code duplicated, block: B:85:0x017e  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public final void g(final int i6, Modifier modifier, long j6, Composer composer, final int i7, final int i8) {
        int i9;
        Modifier modifier2;
        long j7;
        int i10;
        boolean z6;
        final long j8;
        Modifier modifier3;
        p008k1.d3 d3VarF;
        Modifier modifier4;
        long j9;
        x5.Companion companion;
        Composer composerD = composer.D(-390880814);
        if ((i8 & 1) != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = (composerD.z(i6) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i11 = i8 & 2;
        if (i11 == 0) {
            if ((i7 & 48) == 0) {
                modifier2 = modifier;
                i9 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i7 & 384) == 0) {
                if ((i8 & 4) == 0) {
                    j7 = j6;
                    int i12 = composerD.A(j7) ? 256 : 128;
                    i9 |= i12;
                } else {
                    j7 = j6;
                }
                i9 |= i12;
            } else {
                j7 = j6;
            }
            if ((i8 & 8) != 0) {
                i9 |= 3072;
            } else if ((i7 & 3072) == 0) {
                if (composerD.changed(this)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i9 |= i10;
            }
            if ((i9 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0 || composerD.s()) {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 4) != 0) {
                        long titleContentColor = i(composerD, (i9 >> 9) & 14).getTitleContentColor();
                        i9 &= -897;
                        j9 = titleContentColor;
                    } else {
                        j9 = j7;
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    if ((i8 & 4) != 0) {
                        i9 &= -897;
                    }
                    j9 = j7;
                    modifier3 = modifier2;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-390880814, i9, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:649)");
                }
                companion = x5.INSTANCE;
                if (x5.f(i6, companion.b())) {
                    composerD.v(-1974299164);
                    a2.Companion companion2 = a2.INSTANCE;
                    af.g(b2.b(a2.a(ra.f14710x), composerD, 0), modifier3, j9, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerD, i9 & 1008, 0, 262136);
                    composerD.t();
                } else if (x5.f(i6, companion.a())) {
                    composerD.v(-1974291869);
                    a2.Companion companion3 = a2.INSTANCE;
                    af.g(b2.b(a2.a(ra.f14699m), composerD, 0), modifier3, j9, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerD, i9 & 1008, 0, 262136);
                    composerD.t();
                } else {
                    composerD.v(-1073325776);
                    composerD.t();
                }
                if (d.P()) {
                    d.X();
                }
                j8 = j9;
            } else {
                composerD.r();
                j8 = j7;
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier5 = modifier3;
                d3VarF.a(new Function2() { // from class: g1.c3
                    public final Object invoke(Object obj, Object obj2) {
                        return d3.h(this.f12847a, i6, modifier5, j8, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        modifier2 = modifier;
        if ((i7 & 384) == 0) {
            if ((i8 & 4) == 0) {
                j7 = j6;
                if (composerD.A(j7)) {
                }
                i9 |= i12;
            } else {
                j7 = j6;
            }
            i9 |= i12;
        } else {
            j7 = j6;
        }
        if ((i8 & 8) != 0) {
            i9 |= 3072;
        } else if ((i7 & 3072) == 0) {
            if (composerD.changed(this)) {
                i10 = 2048;
            } else {
                i10 = 1024;
            }
            i9 |= i10;
        }
        if ((i9 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i9 & 1)) {
            composerD.S();
            if ((i7 & 1) != 0) {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 4) != 0) {
                    long titleContentColor2 = i(composerD, (i9 >> 9) & 14).getTitleContentColor();
                    i9 &= -897;
                    j9 = titleContentColor2;
                } else {
                    j9 = j7;
                }
                modifier3 = modifier4;
            } else {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 4) != 0) {
                    long titleContentColor3 = i(composerD, (i9 >> 9) & 14).getTitleContentColor();
                    i9 &= -897;
                    j9 = titleContentColor3;
                } else {
                    j9 = j7;
                }
                modifier3 = modifier4;
            }
            composerD.J();
            if (d.P()) {
                d.Y(-390880814, i9, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:649)");
            }
            companion = x5.INSTANCE;
            if (x5.f(i6, companion.b())) {
                composerD.v(-1974299164);
                a2.Companion companion4 = a2.INSTANCE;
                af.g(b2.b(a2.a(ra.f14710x), composerD, 0), modifier3, j9, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerD, i9 & 1008, 0, 262136);
                composerD.t();
            } else if (x5.f(i6, companion.a())) {
                composerD.v(-1974291869);
                a2.Companion companion5 = a2.INSTANCE;
                af.g(b2.b(a2.a(ra.f14699m), composerD, 0), modifier3, j9, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerD, i9 & 1008, 0, 262136);
                composerD.t();
            } else {
                composerD.v(-1073325776);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
            j8 = j9;
        } else {
            composerD.r();
            j8 = j7;
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier6 = modifier3;
            d3VarF.a(new Function2() { // from class: g1.c3
                public final Object invoke(Object obj, Object obj2) {
                    return d3.h(this.f12847a, i6, modifier6, j8, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final z2 i(Composer composer, int i6) throws NoWhenBranchMatchedException {
        if (d.P()) {
            d.Y(-275219611, i6, -1, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:447)");
        }
        z2 z2VarN = n(u7.f14993a.a(composer, 6), composer, (i6 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
        if (d.P()) {
            d.X();
        }
        return z2VarN;
    }

    public final z2 j(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, he heVar, Composer composer, int i6, int i7, int i8, int i9) {
        long jI = (i9 & 1) != 0 ? i0.INSTANCE.i() : j6;
        long jI2 = (i9 & 2) != 0 ? i0.INSTANCE.i() : j7;
        long jI3 = (i9 & 4) != 0 ? i0.INSTANCE.i() : j8;
        long jI4 = (i9 & 8) != 0 ? i0.INSTANCE.i() : j9;
        long jI5 = (i9 & 16) != 0 ? i0.INSTANCE.i() : j10;
        long jI6 = (i9 & 32) != 0 ? i0.INSTANCE.i() : j11;
        long jI7 = (i9 & 64) != 0 ? i0.INSTANCE.i() : j12;
        long j30 = jI;
        long jI8 = (i9 & 128) != 0 ? i0.INSTANCE.i() : j13;
        long jI9 = (i9 & 256) != 0 ? i0.INSTANCE.i() : j14;
        long jI10 = (i9 & 512) != 0 ? i0.INSTANCE.i() : j15;
        long jI11 = (i9 & 1024) != 0 ? i0.INSTANCE.i() : j16;
        long jI12 = (i9 & 2048) != 0 ? i0.INSTANCE.i() : j17;
        long jI13 = (i9 & 4096) != 0 ? i0.INSTANCE.i() : j18;
        long jI14 = (i9 & 8192) != 0 ? i0.INSTANCE.i() : j19;
        long jI15 = (i9 & 16384) != 0 ? i0.INSTANCE.i() : j20;
        long jI16 = (i9 & 32768) != 0 ? i0.INSTANCE.i() : j21;
        long jI17 = (i9 & 65536) != 0 ? i0.INSTANCE.i() : j22;
        long jI18 = (i9 & 131072) != 0 ? i0.INSTANCE.i() : j23;
        long jI19 = (i9 & 262144) != 0 ? i0.INSTANCE.i() : j24;
        long jI20 = (i9 & 524288) != 0 ? i0.INSTANCE.i() : j25;
        long jI21 = (i9 & 1048576) != 0 ? i0.INSTANCE.i() : j26;
        long jI22 = (i9 & 2097152) != 0 ? i0.INSTANCE.i() : j27;
        long jI23 = (i9 & 4194304) != 0 ? i0.INSTANCE.i() : j28;
        long jI24 = (i9 & 8388608) != 0 ? i0.INSTANCE.i() : j29;
        he heVar2 = (i9 & 16777216) != 0 ? null : heVar;
        if (d.P()) {
            d.Y(1991626358, i6, i7, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:516)");
        }
        z2 z2VarB = n(u7.f14993a.a(composer, 6), composer, (i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA).b(j30, jI2, jI3, jI4, jI5, jI6, jI7, jI8, jI9, jI10, jI11, jI12, jI13, jI14, jI15, jI16, jI17, jI18, jI19, jI20, jI21, jI23, jI22, jI24, heVar2);
        if (d.P()) {
            d.X();
        }
        return z2VarB;
    }

    public final e3 k(String yearSelectionSkeleton, String selectedDateSkeleton, String selectedDateDescriptionSkeleton) {
        return new f3(yearSelectionSkeleton, selectedDateSkeleton, selectedDateDescriptionSkeleton);
    }

    public final wb m() {
        return AllDates;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmName(name = "getDefaultDatePickerColors")
    public final z2 n(ColorScheme colorScheme, Composer composer, int i6) throws NoWhenBranchMatchedException {
        if (d.P()) {
            d.Y(1180555308, i6, -1, "androidx.compose.material3.DatePickerDefaults.<get-defaultDatePickerColors> (DatePicker.kt:546)");
        }
        z2 defaultDatePickerColorsCached = colorScheme.getDefaultDatePickerColorsCached();
        if (defaultDatePickerColorsCached == null) {
            composer.v(642416503);
            o oVar = o.f17976a;
            z2 z2Var = new z2(d2.l(colorScheme, oVar.a()), d2.l(colorScheme, oVar.p()), d2.l(colorScheme, oVar.n()), d2.l(colorScheme, oVar.B()), d2.l(colorScheme, oVar.s()), colorScheme.getOnSurfaceVariant(), d2.l(colorScheme, oVar.A()), i0.p(d2.l(colorScheme, oVar.A()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, oVar.k()), d2.l(colorScheme, oVar.y()), i0.p(d2.l(colorScheme, oVar.y()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, oVar.x()), i0.p(d2.l(colorScheme, oVar.x()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, oVar.l()), i0.p(d2.l(colorScheme, oVar.l()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, oVar.h()), i0.p(d2.l(colorScheme, oVar.h()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, oVar.g()), i0.p(d2.l(colorScheme, oVar.g()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, oVar.k()), d2.l(colorScheme, oVar.i()), d2.l(colorScheme, oVar.r()), d2.l(colorScheme, oVar.t()), d2.l(colorScheme, q.f18042a.a()), q9.f14541a.k(colorScheme, composer, (i6 & 14) | 48), null);
            colorScheme.o0(z2Var);
            composer.t();
            defaultDatePickerColorsCached = z2Var;
        } else {
            composer.v(642290457);
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        return defaultDatePickerColorsCached;
    }

    public final IntRange o() {
        return YearRange;
    }

    public final w0 p(LazyListState lazyListState, a0<Float> a0Var, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            a0Var = c0.c(0.0f, 0.0f, 3, null);
        }
        if (d.P()) {
            d.Y(-2036003494, i6, -1, "androidx.compose.material3.DatePickerDefaults.rememberSnapFlingBehavior (DatePicker.kt:741)");
        }
        h0 h0VarB = n9.b(j1.a0.DefaultEffects, composer, 6);
        boolean zChanged = ((((i6 & 14) ^ 6) > 4 && composer.changed(lazyListState)) || (i6 & 6) == 4) | composer.changed(a0Var);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = m.p(new b(f.b(lazyListState, null, 2, null)), a0Var, h0VarB);
            composer.I(objO);
        }
        f2 f2Var = (f2) objO;
        if (d.P()) {
            d.X();
        }
        return f2Var;
    }
}
