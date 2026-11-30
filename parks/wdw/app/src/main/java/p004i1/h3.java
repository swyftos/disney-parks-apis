package p004i1;

import a0.a0;
import a0.c0;
import a0.h0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.core.app.NotificationCompat;
import e0.f;
import e0.n;
import j1.a2;
import j1.b2;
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
import m1.b0;
import m1.o;
import m1.q;
import m1.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.g2;
import p001d0.w0;
import p002g3.d0;
import p002g3.g;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.m;
import p008n1.w;
import p008n1.w3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u008b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b\"\u0010#J+\u0010)\u001a\u00020(2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020$¢\u0006\u0004\b)\u0010*J+\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020\u0007H\u0007¢\u0006\u0004\b1\u00102J=\u00106\u001a\u0002002\b\u00104\u001a\u0004\u0018\u0001032\u0006\u0010,\u001a\u00020+2\u0006\u00105\u001a\u00020(2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020\u0007H\u0007¢\u0006\u0004\b6\u00107J'\u0010>\u001a\u00020=2\u0006\u00109\u001a\u0002082\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0001¢\u0006\u0004\b>\u0010?R\u0017\u0010E\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010K\u001a\u00020F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010P\u001a\u00020L8\u0006¢\u0006\f\n\u0004\b6\u0010M\u001a\u0004\bN\u0010OR\u0018\u0010T\u001a\u00020\u0004*\u00020Q8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006U"}, d2 = {"Li1/h3;", "", "<init>", "()V", "Li1/d3;", "i", "(Ln1/m;I)Li1/d3;", "Landroidx/compose/ui/graphics/i0;", "containerColor", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContentColor", "dayInSelectionRangeContainerColor", "dividerColor", "Li1/nf;", "dateTextFieldColors", "j", "(JJJJJJJJJJJJJJJJJJJJJJJJLi1/nf;Ln1/m;IIII)Li1/d3;", "", "yearSelectionSkeleton", "selectedDateSkeleton", "selectedDateDescriptionSkeleton", "Li1/i3;", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Li1/i3;", "Li1/b6;", "displayMode", "Landroidx/compose/ui/e;", "modifier", "contentColor", "", "g", "(ILandroidx/compose/ui/e;JLn1/m;II)V", "", "selectedDateMillis", "dateFormatter", "d", "(Ljava/lang/Long;ILi1/i3;Landroidx/compose/ui/e;JLn1/m;II)V", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "La0/a0;", "", "decayAnimationSpec", "Ld0/w0;", "p", "(Landroidx/compose/foundation/lazy/LazyListState;La0/a0;Ln1/m;II)Ld0/w0;", "Lkotlin/ranges/IntRange;", "b", "Lkotlin/ranges/IntRange;", "o", "()Lkotlin/ranges/IntRange;", "YearRange", "Lx3/h;", "c", "F", "getTonalElevation-D9Ej5fM", "()F", "TonalElevation", "Li1/qc;", "Li1/qc;", "m", "()Li1/qc;", "AllDates", "Li1/e2;", "n", "(Li1/e2;Ln1/m;I)Li1/d3;", "defaultDatePickerColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 DatePicker.jvm.kt\nandroidx/compose/material3/DatePicker_jvmKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1#2:2306\n87#3:2307\n126#3:2308\n114#3:2309\n138#3:2310\n90#3:2311\n129#3:2312\n111#3:2313\n135#3:2314\n35#4:2315\n1282#5,6:2316\n1282#5,6:2322\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerDefaults\n*L\n654#1:2307\n660#1:2308\n696#1:2309\n697#1:2310\n704#1:2311\n705#1:2312\n712#1:2313\n713#1:2314\n710#1:2315\n722#1:2316,6\n745#1:2322,6\n*E\n"})
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h3 f13031a = new h3();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final IntRange YearRange = new IntRange(1900, 2100);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float TonalElevation = t.f18104a.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final qc AllDates = new a();

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"i1/h3$a", "Li1/qc;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements qc {
        a() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"i1/h3$b", "Le0/n;", "", "velocity", "decayOffset", "b", "(FF)F", "a", "(F)F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ n f13035a;

        b(n nVar) {
            this.f13035a = nVar;
        }

        @Override // e0.n
        public float a(float velocity) {
            return this.f13035a.a(velocity);
        }

        @Override // e0.n
        public float b(float velocity, float decayOffset) {
            return 0.0f;
        }
    }

    private h3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, g0 g0Var) {
        d0.l0(g0Var, g.INSTANCE.b());
        d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(h3 h3Var, Long l6, int i6, i3 i3Var, e eVar, long j6, int i7, int i8, m mVar, int i9) {
        h3Var.d(l6, i6, i3Var, eVar, j6, mVar, b3.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(h3 h3Var, int i6, e eVar, long j6, int i7, int i8, m mVar, int i9) {
        h3Var.g(i6, eVar, j6, mVar, b3.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ i3 l(h3 h3Var, String str, String str2, String str3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = "yMMMM";
        }
        if ((i6 & 2) != 0) {
            str2 = "yMMMd";
        }
        if ((i6 & 4) != 0) {
            str3 = "yMMMMEEEEd";
        }
        return h3Var.k(str, str2, str3);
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
    public final void d(@Nullable Long l6, final int i6, @NotNull i3 i3Var, @Nullable e eVar, long j6, @Nullable m mVar, final int i7, final int i8) {
        int i9;
        e eVar2;
        long headlineContentColor;
        int i10;
        boolean z5;
        m mVar2;
        final e eVar3;
        final long j7;
        w3 w3VarC;
        e eVar4;
        int i11;
        long j8;
        e eVar5;
        String strA;
        String strC;
        String strB;
        b6.Companion companion;
        final String str;
        boolean zChanged;
        Object objN;
        b6.Companion companion2;
        b6.Companion companion3;
        final Long l7 = l6;
        final i3 i3Var2 = i3Var;
        m mVarA = mVar.A(1913724796);
        if ((i8 & 1) != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = (mVarA.changed(l7) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        if ((i8 & 2) != 0) {
            i9 |= 48;
        } else if ((i7 & 48) == 0) {
            i9 |= mVarA.w(i6) ? 32 : 16;
        }
        if ((i8 & 4) != 0) {
            i9 |= 384;
        } else if ((i7 & 384) == 0) {
            i9 |= (i7 & 512) == 0 ? mVarA.changed(i3Var2) : mVarA.P(i3Var2) ? 256 : 128;
        }
        int i12 = i8 & 8;
        if (i12 == 0) {
            if ((i7 & 3072) == 0) {
                eVar2 = eVar;
                i9 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i7 & 24576) == 0) {
                if ((i8 & 16) == 0) {
                    headlineContentColor = j6;
                    int i13 = mVarA.x(headlineContentColor) ? 16384 : 8192;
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
                if (mVarA.changed(this)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i9 |= i10;
            }
            if ((74899 & i9) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0 || mVarA.p()) {
                    if (i12 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 16) != 0) {
                        headlineContentColor = i(mVarA, (i9 >> 15) & 14).getHeadlineContentColor();
                        i9 &= -57345;
                    }
                    i11 = i9;
                    j8 = headlineContentColor;
                    eVar5 = eVar4;
                } else {
                    mVarA.n();
                    if ((i8 & 16) != 0) {
                        i9 &= -57345;
                    }
                    i11 = i9;
                    j8 = headlineContentColor;
                    eVar5 = eVar2;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1913724796, i11, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:684)");
                }
                Locale localeA = z0.a(mVarA, 0);
                strA = i3.a(i3Var, l7, localeA, false, 4, null);
                i3Var2 = i3Var;
                l7 = l7;
                strC = i3Var2.c(l7, localeA, true);
                strB = "";
                if (strC == null) {
                    mVarA.s(380185931);
                    companion3 = b6.INSTANCE;
                    if (b6.f(i6, companion3.b())) {
                        mVarA.s(843549871);
                        a2.Companion companion4 = a2.INSTANCE;
                        strC = b2.b(a2.a(wa.m3c_date_picker_no_selection_description), mVarA, 0);
                        mVarA.q();
                    } else if (b6.f(i6, companion3.a())) {
                        mVarA.s(843552842);
                        a2.Companion companion5 = a2.INSTANCE;
                        strC = b2.b(a2.a(wa.m3c_date_input_no_input_description), mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(380407362);
                        mVarA.q();
                        strC = "";
                    }
                    mVarA.q();
                } else {
                    mVarA.s(843542258);
                    mVarA.q();
                }
                if (strA == null) {
                    mVarA.s(380507587);
                    companion2 = b6.INSTANCE;
                    if (b6.f(i6, companion2.b())) {
                        mVarA.s(843560257);
                        a2.Companion companion6 = a2.INSTANCE;
                        strA = b2.b(a2.a(wa.m3c_date_picker_headline), mVarA, 0);
                        mVarA.q();
                    } else if (b6.f(i6, companion2.a())) {
                        mVarA.s(843562784);
                        a2.Companion companion7 = a2.INSTANCE;
                        strA = b2.b(a2.a(wa.m3c_date_input_headline), mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(380705954);
                        mVarA.q();
                        strA = "";
                    }
                    mVarA.q();
                } else {
                    mVarA.s(843557408);
                    mVarA.q();
                }
                companion = b6.INSTANCE;
                if (b6.f(i6, companion.b())) {
                    mVarA.s(843570444);
                    a2.Companion companion8 = a2.INSTANCE;
                    strB = b2.b(a2.a(wa.m3c_date_picker_headline_description), mVarA, 0);
                    mVarA.q();
                } else if (b6.f(i6, companion.a())) {
                    mVarA.s(843573323);
                    a2.Companion companion9 = a2.INSTANCE;
                    strB = b2.b(a2.a(wa.m3c_date_input_headline_description), mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(381043234);
                    mVarA.q();
                }
                str = String.format(strB, Arrays.copyOf(new Object[]{strC}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                zChanged = mVarA.changed(str);
                objN = mVarA.N();
                if (zChanged || objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.e3
                        public final Object invoke(Object obj) {
                            return h3.e(str, (g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                mVar2 = mVarA;
                e eVar6 = eVar5;
                jg.j(strA, u.f(eVar5, false, (Function1) objN, 1, null), j8, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, mVar2, (i11 >> 6) & 896, 24576, 245752);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar6;
                j7 = j8;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                j7 = headlineContentColor;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.f3
                    public final Object invoke(Object obj, Object obj2) {
                        return h3.f(this.f12695a, l7, i6, i3Var2, eVar3, j7, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        eVar2 = eVar;
        if ((i7 & 24576) == 0) {
            if ((i8 & 16) == 0) {
                headlineContentColor = j6;
                if (mVarA.x(headlineContentColor)) {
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
            if (mVarA.changed(this)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i9 |= i10;
        }
        if ((74899 & i9) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i9 & 1)) {
            mVarA.Q();
            if ((i7 & 1) != 0) {
                if (i12 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 16) != 0) {
                    headlineContentColor = i(mVarA, (i9 >> 15) & 14).getHeadlineContentColor();
                    i9 &= -57345;
                }
                i11 = i9;
                j8 = headlineContentColor;
                eVar5 = eVar4;
            } else {
                if (i12 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 16) != 0) {
                    headlineContentColor = i(mVarA, (i9 >> 15) & 14).getHeadlineContentColor();
                    i9 &= -57345;
                }
                i11 = i9;
                j8 = headlineContentColor;
                eVar5 = eVar4;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(1913724796, i11, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:684)");
            }
            Locale localeA2 = z0.a(mVarA, 0);
            strA = i3.a(i3Var, l7, localeA2, false, 4, null);
            i3Var2 = i3Var;
            l7 = l7;
            strC = i3Var2.c(l7, localeA2, true);
            strB = "";
            if (strC == null) {
                mVarA.s(380185931);
                companion3 = b6.INSTANCE;
                if (b6.f(i6, companion3.b())) {
                    mVarA.s(843549871);
                    a2.Companion companion10 = a2.INSTANCE;
                    strC = b2.b(a2.a(wa.m3c_date_picker_no_selection_description), mVarA, 0);
                    mVarA.q();
                } else if (b6.f(i6, companion3.a())) {
                    mVarA.s(843552842);
                    a2.Companion companion11 = a2.INSTANCE;
                    strC = b2.b(a2.a(wa.m3c_date_input_no_input_description), mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(380407362);
                    mVarA.q();
                    strC = "";
                }
                mVarA.q();
            } else {
                mVarA.s(843542258);
                mVarA.q();
            }
            if (strA == null) {
                mVarA.s(380507587);
                companion2 = b6.INSTANCE;
                if (b6.f(i6, companion2.b())) {
                    mVarA.s(843560257);
                    a2.Companion companion12 = a2.INSTANCE;
                    strA = b2.b(a2.a(wa.m3c_date_picker_headline), mVarA, 0);
                    mVarA.q();
                } else if (b6.f(i6, companion2.a())) {
                    mVarA.s(843562784);
                    a2.Companion companion13 = a2.INSTANCE;
                    strA = b2.b(a2.a(wa.m3c_date_input_headline), mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(380705954);
                    mVarA.q();
                    strA = "";
                }
                mVarA.q();
            } else {
                mVarA.s(843557408);
                mVarA.q();
            }
            companion = b6.INSTANCE;
            if (b6.f(i6, companion.b())) {
                mVarA.s(843570444);
                a2.Companion companion14 = a2.INSTANCE;
                strB = b2.b(a2.a(wa.m3c_date_picker_headline_description), mVarA, 0);
                mVarA.q();
            } else if (b6.f(i6, companion.a())) {
                mVarA.s(843573323);
                a2.Companion companion15 = a2.INSTANCE;
                strB = b2.b(a2.a(wa.m3c_date_input_headline_description), mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(381043234);
                mVarA.q();
            }
            str = String.format(strB, Arrays.copyOf(new Object[]{strC}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            zChanged = mVarA.changed(str);
            objN = mVarA.N();
            if (zChanged) {
                objN = new Function1() { // from class: i1.e3
                    public final Object invoke(Object obj) {
                        return h3.e(str, (g0) obj);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function1() { // from class: i1.e3
                    public final Object invoke(Object obj) {
                        return h3.e(str, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            e eVar7 = eVar5;
            jg.j(strA, u.f(eVar5, false, (Function1) objN, 1, null), j8, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, mVar2, (i11 >> 6) & 896, 24576, 245752);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar7;
            j7 = j8;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            j7 = headlineContentColor;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.f3
                public final Object invoke(Object obj, Object obj2) {
                    return h3.f(this.f12695a, l7, i6, i3Var2, eVar3, j7, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
    public final void g(final int i6, @Nullable e eVar, long j6, @Nullable m mVar, final int i7, final int i8) {
        int i9;
        e eVar2;
        long j7;
        int i10;
        boolean z5;
        final long j8;
        e eVar3;
        w3 w3VarC;
        e eVar4;
        long j9;
        b6.Companion companion;
        m mVarA = mVar.A(-390880814);
        if ((i8 & 1) != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = (mVarA.w(i6) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i11 = i8 & 2;
        if (i11 == 0) {
            if ((i7 & 48) == 0) {
                eVar2 = eVar;
                i9 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            if ((i7 & 384) == 0) {
                if ((i8 & 4) == 0) {
                    j7 = j6;
                    int i12 = mVarA.x(j7) ? 256 : 128;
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
                if (mVarA.changed(this)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i9 |= i10;
            }
            if ((i9 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0 || mVarA.p()) {
                    if (i11 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 4) != 0) {
                        long titleContentColor = i(mVarA, (i9 >> 9) & 14).getTitleContentColor();
                        i9 &= -897;
                        j9 = titleContentColor;
                    } else {
                        j9 = j7;
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    if ((i8 & 4) != 0) {
                        i9 &= -897;
                    }
                    j9 = j7;
                    eVar3 = eVar2;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-390880814, i9, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:649)");
                }
                companion = b6.INSTANCE;
                if (b6.f(i6, companion.b())) {
                    mVarA.s(-1974299164);
                    a2.Companion companion2 = a2.INSTANCE;
                    jg.j(b2.b(a2.a(wa.m3c_date_picker_title), mVarA, 0), eVar3, j9, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVarA, i9 & 1008, 0, 262136);
                    mVarA.q();
                } else if (b6.f(i6, companion.a())) {
                    mVarA.s(-1974291869);
                    a2.Companion companion3 = a2.INSTANCE;
                    jg.j(b2.b(a2.a(wa.m3c_date_input_title), mVarA, 0), eVar3, j9, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVarA, i9 & 1008, 0, 262136);
                    mVarA.q();
                } else {
                    mVarA.s(-1073325776);
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
                j8 = j9;
            } else {
                mVarA.n();
                j8 = j7;
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar5 = eVar3;
                w3VarC.a(new Function2() { // from class: i1.g3
                    public final Object invoke(Object obj, Object obj2) {
                        return h3.h(this.f12896a, i6, eVar5, j8, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        eVar2 = eVar;
        if ((i7 & 384) == 0) {
            if ((i8 & 4) == 0) {
                j7 = j6;
                if (mVarA.x(j7)) {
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
            if (mVarA.changed(this)) {
                i10 = 2048;
            } else {
                i10 = 1024;
            }
            i9 |= i10;
        }
        if ((i9 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i9 & 1)) {
            mVarA.Q();
            if ((i7 & 1) != 0) {
                if (i11 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 4) != 0) {
                    long titleContentColor2 = i(mVarA, (i9 >> 9) & 14).getTitleContentColor();
                    i9 &= -897;
                    j9 = titleContentColor2;
                } else {
                    j9 = j7;
                }
                eVar3 = eVar4;
            } else {
                if (i11 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 4) != 0) {
                    long titleContentColor3 = i(mVarA, (i9 >> 9) & 14).getTitleContentColor();
                    i9 &= -897;
                    j9 = titleContentColor3;
                } else {
                    j9 = j7;
                }
                eVar3 = eVar4;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-390880814, i9, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:649)");
            }
            companion = b6.INSTANCE;
            if (b6.f(i6, companion.b())) {
                mVarA.s(-1974299164);
                a2.Companion companion4 = a2.INSTANCE;
                jg.j(b2.b(a2.a(wa.m3c_date_picker_title), mVarA, 0), eVar3, j9, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVarA, i9 & 1008, 0, 262136);
                mVarA.q();
            } else if (b6.f(i6, companion.a())) {
                mVarA.s(-1974291869);
                a2.Companion companion5 = a2.INSTANCE;
                jg.j(b2.b(a2.a(wa.m3c_date_input_title), mVarA, 0), eVar3, j9, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVarA, i9 & 1008, 0, 262136);
                mVarA.q();
            } else {
                mVarA.s(-1073325776);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
            j8 = j9;
        } else {
            mVarA.n();
            j8 = j7;
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final e eVar6 = eVar3;
            w3VarC.a(new Function2() { // from class: i1.g3
                public final Object invoke(Object obj, Object obj2) {
                    return h3.h(this.f12896a, i6, eVar6, j8, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final d3 i(@Nullable m mVar, int i6) throws NoWhenBranchMatchedException {
        if (w.P()) {
            w.Y(-275219611, i6, -1, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:447)");
        }
        d3 d3VarN = n(z7.f15373a.a(mVar, 6), mVar, (i6 << 3) & 112);
        if (w.P()) {
            w.X();
        }
        return d3VarN;
    }

    @NotNull
    public final d3 j(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, @Nullable nf nfVar, @Nullable m mVar, int i6, int i7, int i8, int i9) {
        long j30 = (i9 & 1) != 0 ? i0.INSTANCE.j() : j6;
        long j31 = (i9 & 2) != 0 ? i0.INSTANCE.j() : j7;
        long j32 = (i9 & 4) != 0 ? i0.INSTANCE.j() : j8;
        long j33 = (i9 & 8) != 0 ? i0.INSTANCE.j() : j9;
        long j34 = (i9 & 16) != 0 ? i0.INSTANCE.j() : j10;
        long j35 = (i9 & 32) != 0 ? i0.INSTANCE.j() : j11;
        long j36 = (i9 & 64) != 0 ? i0.INSTANCE.j() : j12;
        long j37 = j30;
        long j38 = (i9 & 128) != 0 ? i0.INSTANCE.j() : j13;
        long j39 = (i9 & 256) != 0 ? i0.INSTANCE.j() : j14;
        long j40 = (i9 & 512) != 0 ? i0.INSTANCE.j() : j15;
        long j41 = (i9 & 1024) != 0 ? i0.INSTANCE.j() : j16;
        long j42 = (i9 & 2048) != 0 ? i0.INSTANCE.j() : j17;
        long j43 = (i9 & NotificationCompat.FLAG_BUBBLE) != 0 ? i0.INSTANCE.j() : j18;
        long j44 = (i9 & 8192) != 0 ? i0.INSTANCE.j() : j19;
        long j45 = (i9 & 16384) != 0 ? i0.INSTANCE.j() : j20;
        long j46 = (i9 & 32768) != 0 ? i0.INSTANCE.j() : j21;
        long j47 = (i9 & 65536) != 0 ? i0.INSTANCE.j() : j22;
        long j48 = (i9 & 131072) != 0 ? i0.INSTANCE.j() : j23;
        long j49 = (i9 & 262144) != 0 ? i0.INSTANCE.j() : j24;
        long j50 = (i9 & 524288) != 0 ? i0.INSTANCE.j() : j25;
        long j51 = (i9 & 1048576) != 0 ? i0.INSTANCE.j() : j26;
        long j52 = (i9 & 2097152) != 0 ? i0.INSTANCE.j() : j27;
        long j53 = (i9 & 4194304) != 0 ? i0.INSTANCE.j() : j28;
        long j54 = (i9 & 8388608) != 0 ? i0.INSTANCE.j() : j29;
        nf nfVar2 = (i9 & 16777216) != 0 ? null : nfVar;
        if (w.P()) {
            w.Y(1991626358, i6, i7, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:516)");
        }
        d3 d3VarB = n(z7.f15373a.a(mVar, 6), mVar, (i8 >> 12) & 112).b(j37, j31, j32, j33, j34, j35, j36, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j53, j52, j54, nfVar2);
        if (w.P()) {
            w.X();
        }
        return d3VarB;
    }

    @NotNull
    public final i3 k(@NotNull String yearSelectionSkeleton, @NotNull String selectedDateSkeleton, @NotNull String selectedDateDescriptionSkeleton) {
        return new j3(yearSelectionSkeleton, selectedDateSkeleton, selectedDateDescriptionSkeleton);
    }

    @NotNull
    public final qc m() {
        return AllDates;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmName(name = "getDefaultDatePickerColors")
    @NotNull
    public final d3 n(@NotNull ColorScheme colorScheme, @Nullable m mVar, int i6) throws NoWhenBranchMatchedException {
        if (w.P()) {
            w.Y(1180555308, i6, -1, "androidx.compose.material3.DatePickerDefaults.<get-defaultDatePickerColors> (DatePicker.kt:546)");
        }
        d3 defaultDatePickerColorsCached = colorScheme.getDefaultDatePickerColorsCached();
        if (defaultDatePickerColorsCached == null) {
            mVar.s(642416503);
            o oVar = o.f17936a;
            d3 d3Var = new d3(h2.l(colorScheme, oVar.a()), h2.l(colorScheme, oVar.p()), h2.l(colorScheme, oVar.n()), h2.l(colorScheme, oVar.B()), h2.l(colorScheme, oVar.s()), colorScheme.getOnSurfaceVariant(), h2.l(colorScheme, oVar.A()), i0.q(h2.l(colorScheme, oVar.A()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, oVar.k()), h2.l(colorScheme, oVar.y()), i0.q(h2.l(colorScheme, oVar.y()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, oVar.x()), i0.q(h2.l(colorScheme, oVar.x()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, oVar.l()), i0.q(h2.l(colorScheme, oVar.l()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, oVar.h()), i0.q(h2.l(colorScheme, oVar.h()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, oVar.g()), i0.q(h2.l(colorScheme, oVar.g()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, oVar.k()), h2.l(colorScheme, oVar.i()), h2.l(colorScheme, oVar.r()), h2.l(colorScheme, oVar.t()), h2.l(colorScheme, q.f18013a.a()), v9.f14924a.k(colorScheme, mVar, (i6 & 14) | 48), null);
            colorScheme.r0(d3Var);
            mVar.q();
            defaultDatePickerColorsCached = d3Var;
        } else {
            mVar.s(642290457);
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return defaultDatePickerColorsCached;
    }

    @NotNull
    public final IntRange o() {
        return YearRange;
    }

    @NotNull
    public final w0 p(@NotNull LazyListState lazyListState, @Nullable a0<Float> a0Var, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 2) != 0) {
            a0Var = c0.c(0.0f, 0.0f, 3, null);
        }
        if (w.P()) {
            w.Y(-2036003494, i6, -1, "androidx.compose.material3.DatePickerDefaults.rememberSnapFlingBehavior (DatePicker.kt:741)");
        }
        h0 h0VarB = s9.b(b0.DefaultEffects, mVar, 6);
        boolean zChanged = ((((i6 & 14) ^ 6) > 4 && mVar.changed(lazyListState)) || (i6 & 6) == 4) | mVar.changed(a0Var);
        Object objN = mVar.N();
        if (zChanged || objN == m.INSTANCE.a()) {
            objN = e0.m.p(new b(f.b(lazyListState, null, 2, null)), a0Var, h0VarB);
            mVar.G(objN);
        }
        g2 g2Var = (g2) objN;
        if (w.P()) {
            w.X();
        }
        return g2Var;
    }
}
