package p004i1;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.focus.k;
import androidx.compose.ui.focus.l;
import j1.CalendarDate;
import j1.DateInputFormat;
import j1.a2;
import j1.s0;
import j3.e3;
import j3.f3;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import o3.TextFieldValue;
import o3.a0;
import o3.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g0;
import p002g3.u;
import p008n1.b2;
import p008n1.b3;
import p008n1.m;
import p008n1.q4;
import p008n1.w;
import p008n1.w3;
import p009p0.KeyboardOptions;
import v1.v;
import x1.z;
import x3.h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ap\u0010\u0014\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002#\u0010\u0007\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0095\u0001\u0010%\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00002\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00192\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\n\u0010$\u001a\u00060\"j\u0002`#2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b%\u0010&\"\u001a\u0010,\u001a\u00020'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063²\u0006\u000e\u00102\u001a\u0002018\n@\nX\u008a\u008e\u0002"}, d2 = {"", "selectedDateMillis", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "dateInMillis", "", "onDateSelectionChange", "Lj1/s0;", "calendarModel", "Lkotlin/ranges/IntRange;", "yearRange", "Li1/i3;", "dateFormatter", "Li1/qc;", "selectableDates", "Li1/d3;", "colors", "Landroidx/compose/ui/focus/k;", "focusRequester", "g", "(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lj1/s0;Lkotlin/ranges/IntRange;Li1/i3;Li1/qc;Li1/d3;Landroidx/compose/ui/focus/k;Ln1/m;I)V", "Landroidx/compose/ui/e;", "modifier", "initialDateMillis", "Lkotlin/Function0;", "label", "placeholder", "Li1/t7;", "inputIdentifier", "Li1/b3;", "dateInputValidator", "Lj1/c1;", "dateInputFormat", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "i", "(Landroidx/compose/ui/e;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lj1/s0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILi1/b3;Lj1/c1;Ljava/util/Locale;Li1/d3;Landroidx/compose/ui/focus/k;Ln1/m;II)V", "Landroidx/compose/foundation/layout/s2;", "a", "Landroidx/compose/foundation/layout/s2;", "getInputTextFieldPadding", "()Landroidx/compose/foundation/layout/s2;", "InputTextFieldPadding", "Lx3/h;", "b", "F", "InputTextNonErroneousBottomPadding", "Lo3/t0;", "text", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,446:1\n1282#2,6:447\n1282#2,6:456\n1282#2,6:463\n1282#2,6:469\n1282#2,6:477\n1282#2,6:483\n1282#2,6:489\n1282#2,6:495\n144#3:453\n147#3:454\n141#3:455\n132#3:462\n49#4:475\n52#4:476\n85#5:501\n117#5,2:502\n1069#6,2:504\n113#7:506\n113#7:507\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt\n*L\n71#1:447,6\n76#1:456,6\n131#1:463,6\n133#1:469,6\n165#1:477,6\n206#1:483,6\n229#1:489,6\n238#1:495,6\n72#1:453\n73#1:454\n74#1:455\n89#1:462\n161#1:475\n160#1:476\n131#1:501\n131#1:502,2\n168#1:504,2\n441#1:506\n445#1:507\n*E\n"})
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final s2 f15345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f15346b = h.h(16);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,446:1\n1282#2,6:447\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$2\n*L\n96#1:447,6\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f15347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f15348b;

        a(String str, String str2) {
            this.f15347a = str;
            this.f15348b = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(String str, String str2, g0 g0Var) {
            d0.f0(g0Var, str + ", " + str2);
            return Unit.INSTANCE;
        }

        public final void b(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-752164549, i6, -1, "androidx.compose.material3.DateInputContent.<anonymous> (DateInput.kt:93)");
            }
            String str = this.f15347a;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            boolean zChanged = mVar.changed(str) | mVar.changed(this.f15348b);
            final String str2 = this.f15347a;
            final String str3 = this.f15348b;
            Object objN = mVar.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.y2
                    public final Object invoke(Object obj) {
                        return z2.a.c(str2, str3, (g0) obj);
                    }
                };
                mVar.G(objN);
            }
            jg.j(str, u.f(companion, false, (Function1) objN, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262140);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$3\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,446:1\n1282#2,6:447\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$3\n*L\n99#1:447,6\n*E\n"})
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f15349a;

        b(String str) {
            this.f15349a = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(g0 g0Var) {
            return Unit.INSTANCE;
        }

        public final void b(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1179434278, i6, -1, "androidx.compose.material3.DateInputContent.<anonymous> (DateInput.kt:98)");
            }
            String str = this.f15349a;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.a3
                    public final Object invoke(Object obj) {
                        return z2.b.c((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            jg.j(str, u.c(companion, (Function1) objN), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262140);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b2<String> f15350a;

        c(b2<String> b2Var) {
            this.f15350a = b2Var;
        }

        public final void a(m mVar, int i6) {
            m mVar2 = mVar;
            if (!mVar2.e((i6 & 3) != 2, i6 & 1)) {
                mVar2.n();
                return;
            }
            if (w.P()) {
                w.Y(-357881838, i6, -1, "androidx.compose.material3.DateInputTextField.<anonymous> (DateInput.kt:215)");
            }
            if (StringsKt.isBlank(this.f15350a.getValue())) {
                mVar2.s(-1548950640);
            } else {
                mVar2.s(-327061465);
                jg.j(this.f15350a.getValue(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262142);
                mVar2 = mVar;
            }
            mVar2.q();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DateInputKt$DateInputTextField$4$1", f = "DateInput.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15351o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k f15352p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k kVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f15352p = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f15352p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f15351o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f15352p != null) {
                    this.f15351o = 1;
                    if (z0.b(300L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            k.g(this.f15352p, 0, 1, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DateInputKt$DateInputTextField$5$1", f = "DateInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15353o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Long f15354p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ s0 f15355q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ DateInputFormat f15356r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Locale f15357s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ b2<TextFieldValue> f15358t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Long l6, s0 s0Var, DateInputFormat dateInputFormat, Locale locale, b2<TextFieldValue> b2Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f15354p = l6;
            this.f15355q = s0Var;
            this.f15356r = dateInputFormat;
            this.f15357s = locale;
            this.f15358t = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f15354p, this.f15355q, this.f15356r, this.f15357s, this.f15358t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f15353o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Long l6 = this.f15354p;
            if (l6 != null) {
                s0 s0Var = this.f15355q;
                DateInputFormat dateInputFormat = this.f15356r;
                Locale locale = this.f15357s;
                b2<TextFieldValue> b2Var = this.f15358t;
                String strA = s0Var.a(l6.longValue(), dateInputFormat.getPatternWithoutDelimiters(), locale);
                z2.o(b2Var, new TextFieldValue(strA, strA.length() == 0 ? e3.INSTANCE.a() : f3.b(strA.length(), strA.length()), (e3) null, 4, (DefaultConstructorMarker) null));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        float f6 = 24;
        f15345a = p2.i(h.h(f6), h.h(10), h.h(f6), 0.0f, 8, null);
    }

    public static final void g(@Nullable final Long l6, @NotNull final Function1<? super Long, Unit> function1, @NotNull final s0 s0Var, @NotNull final IntRange intRange, @NotNull final i3 i3Var, @NotNull final qc qcVar, @NotNull final d3 d3Var, @Nullable final k kVar, @Nullable m mVar, final int i6) {
        int i7;
        IntRange intRange2;
        qc qcVar2;
        m mVar2;
        int i8;
        DateInputFormat dateInputFormat;
        int i9;
        m mVarA = mVar.A(-432341251);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(l6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(s0Var) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            intRange2 = intRange;
            i7 |= mVarA.P(intRange2) ? 2048 : 1024;
        } else {
            intRange2 = intRange;
        }
        if ((i6 & 24576) == 0) {
            i7 |= (i6 & 32768) == 0 ? mVarA.changed(i3Var) : mVarA.P(i3Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            qcVar2 = qcVar;
            i7 |= mVarA.changed(qcVar2) ? 131072 : 65536;
        } else {
            qcVar2 = qcVar;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.changed(d3Var) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= mVarA.changed(kVar) ? 8388608 : 4194304;
        }
        if (mVarA.e((4793491 & i7) != 4793490, i7 & 1)) {
            if (w.P()) {
                w.Y(-432341251, i7, -1, "androidx.compose.material3.DateInputContent (DateInput.kt:67)");
            }
            boolean zChanged = mVarA.changed(s0Var.getLocale());
            Object objN = mVarA.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                objN = s0Var.c(s0Var.getLocale());
                mVarA.G(objN);
            }
            DateInputFormat dateInputFormat2 = (DateInputFormat) objN;
            a2.Companion companion = a2.INSTANCE;
            String strB = j1.b2.b(a2.a(wa.m3c_date_input_invalid_for_pattern), mVarA, 0);
            String strB2 = j1.b2.b(a2.a(wa.m3c_date_input_invalid_year_range), mVarA, 0);
            String strB3 = j1.b2.b(a2.a(wa.m3c_date_input_invalid_not_allowed), mVarA, 0);
            boolean zChanged2 = mVarA.changed(dateInputFormat2) | ((i7 & 57344) == 16384 || ((i7 & 32768) != 0 && mVarA.changed(i3Var)));
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == m.INSTANCE.a()) {
                i8 = i7;
                dateInputFormat = dateInputFormat2;
                i9 = 0;
                b3 b3Var = new b3(intRange2, qcVar2, dateInputFormat, i3Var, strB, strB2, strB3, "");
                mVarA.G(b3Var);
                objN2 = b3Var;
            } else {
                i8 = i7;
                dateInputFormat = dateInputFormat2;
                i9 = 0;
            }
            b3 b3Var2 = (b3) objN2;
            String upperCase = dateInputFormat.getPatternWithDelimiters().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            String strB4 = j1.b2.b(a2.a(wa.m3c_date_input_label), mVarA, i9);
            androidx.compose.ui.e eVarL = p2.l(i3.h(androidx.compose.ui.e.INSTANCE, 0.0f, 1, null), f15345a);
            int iB = t7.INSTANCE.b();
            b3Var2.a(l6);
            int i10 = i8 << 3;
            mVar2 = mVarA;
            DateInputFormat dateInputFormat3 = dateInputFormat;
            i(eVarL, l6, function1, s0Var, v.e(-752164549, true, new a(strB4, upperCase), mVarA, 54), v.e(-1179434278, true, new b(upperCase), mVarA, 54), iB, b3Var2, dateInputFormat3, s0Var.getLocale(), d3Var, kVar, mVar2, (i10 & 7168) | (i10 & 112) | 1794054 | (i10 & 896), (i8 >> 18) & 126);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.s2
                public final Object invoke(Object obj, Object obj2) {
                    return z2.h(l6, function1, s0Var, intRange, i3Var, qcVar, d3Var, kVar, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Long l6, Function1 function1, s0 s0Var, IntRange intRange, i3 i3Var, qc qcVar, d3 d3Var, k kVar, int i6, m mVar, int i7) {
        g(l6, function1, s0Var, intRange, i3Var, qcVar, d3Var, kVar, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void i(@NotNull final androidx.compose.ui.e eVar, @Nullable Long l6, @NotNull final Function1<? super Long, Unit> function1, @NotNull final s0 s0Var, @Nullable final Function2<? super m, ? super Integer, Unit> function2, @Nullable final Function2<? super m, ? super Integer, Unit> function3, final int i6, @NotNull final b3 b3Var, @NotNull final DateInputFormat dateInputFormat, @NotNull final Locale locale, @NotNull final d3 d3Var, @Nullable final k kVar, @Nullable m mVar, final int i7, final int i8) {
        int i9;
        int i10;
        Long l7;
        m mVar2;
        b2 b2Var;
        float fH;
        Object obj;
        final DateInputFormat dateInputFormat2;
        Object eVar2;
        final s0 s0Var2 = s0Var;
        final Locale locale2 = locale;
        m mVarA = mVar.A(1456309913);
        if ((i7 & 6) == 0) {
            i9 = (mVarA.changed(eVar) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= mVarA.changed(l6) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i9 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i9 |= mVarA.P(s0Var2) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i9 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if ((i7 & 196608) == 0) {
            i9 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if ((i7 & 1572864) == 0) {
            i9 |= mVarA.w(i6) ? 1048576 : 524288;
        }
        if ((i7 & 12582912) == 0) {
            i9 |= mVarA.changed(b3Var) ? 8388608 : 4194304;
        }
        if ((i7 & 100663296) == 0) {
            i9 |= mVarA.changed(dateInputFormat) ? 67108864 : 33554432;
        }
        if ((i7 & 805306368) == 0) {
            i9 |= mVarA.P(locale2) ? 536870912 : 268435456;
        }
        if ((i8 & 6) == 0) {
            i10 = i8 | (mVarA.changed(d3Var) ? 4 : 2);
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= mVarA.changed(kVar) ? 32 : 16;
        }
        int i11 = i10;
        if (mVarA.e(((i9 & 306783379) == 306783378 && (i11 & 19) == 18) ? false : true, i9 & 1)) {
            if (w.P()) {
                w.Y(1456309913, i9, i11, "androidx.compose.material3.DateInputTextField (DateInput.kt:128)");
            }
            Object[] objArr = new Object[0];
            z<TextFieldValue, Object> zVarA = TextFieldValue.INSTANCE.a();
            Object objN = mVarA.N();
            m.Companion companion = m.INSTANCE;
            int i12 = i9;
            if (objN == companion.a()) {
                objN = new Function0() { // from class: i1.t2
                    public final Object invoke() {
                        return z2.m();
                    }
                };
                mVarA.G(objN);
            }
            final b2 b2VarJ = x1.h.j(objArr, zVarA, (Function0) objN, mVarA, 384);
            Object[] objArr2 = {n(b2VarJ)};
            int i13 = i12 & 29360128;
            int i14 = i12 & 234881024;
            int i15 = i12 & 3670016;
            boolean zChanged = mVarA.changed(b2VarJ) | (i13 == 8388608) | mVarA.P(s0Var2) | (i14 == 67108864) | mVarA.P(locale2) | (i15 == 1048576);
            Object objN2 = mVarA.N();
            if (zChanged || objN2 == companion.a()) {
                objN2 = new Function0() { // from class: i1.u2
                    public final Object invoke() {
                        return z2.p(b3Var, s0Var2, dateInputFormat, locale2, i6, b2VarJ);
                    }
                };
                b2Var = b2VarJ;
                mVarA.G(objN2);
            } else {
                b2Var = b2VarJ;
            }
            final b2 b2Var2 = (b2) x1.h.g(objArr2, (Function0) objN2, mVarA, 0);
            if (StringsKt.isBlank((CharSequence) b2Var2.getValue())) {
                fH = f15346b;
            } else {
                s2 s2VarU = qf.u(qf.f14129a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                fH = h.h(f15346b - h.h(s2VarU.getBottom() + s2VarU.getTop()));
            }
            float f6 = fH;
            TextFieldValue textFieldValueN = n(b2Var);
            boolean zChanged2 = (i15 == 1048576) | (i14 == 67108864) | mVarA.changed(b2Var) | mVarA.changed(b2Var2) | ((i12 & 896) == 256) | mVarA.P(s0Var2) | mVarA.P(locale2) | (i13 == 8388608);
            Object objN3 = mVarA.N();
            if (zChanged2 || objN3 == companion.a()) {
                dateInputFormat2 = dateInputFormat;
                final b2 b2Var3 = b2Var;
                obj = new Function1() { // from class: i1.v2
                    public final Object invoke(Object obj2) {
                        return z2.j(dateInputFormat2, b2Var2, function1, s0Var2, locale2, b3Var, i6, b2Var3, (TextFieldValue) obj2);
                    }
                };
                s0Var2 = s0Var2;
                locale2 = locale2;
                b2Var = b2Var3;
                mVarA.G(obj);
            } else {
                obj = objN3;
                dateInputFormat2 = dateInputFormat;
            }
            Function1 function4 = (Function1) obj;
            androidx.compose.ui.e eVarR = p2.r(eVar, 0.0f, 0.0f, 0.0f, f6, 7, null);
            boolean zChanged3 = mVarA.changed(b2Var2);
            Object objN4 = mVarA.N();
            if (zChanged3 || objN4 == companion.a()) {
                objN4 = new Function1() { // from class: i1.w2
                    public final Object invoke(Object obj2) {
                        return z2.k(b2Var2, (g0) obj2);
                    }
                };
                mVarA.G(objN4);
            }
            ca.g(textFieldValueN, function4, u.f(eVarR, false, (Function1) objN4, 1, null).then(kVar != null ? l.a(androidx.compose.ui.e.INSTANCE, kVar) : androidx.compose.ui.e.INSTANCE), false, false, null, function2, function3, null, null, null, null, v.e(-357881838, true, new c(b2Var2), mVarA, 54), !StringsKt.isBlank((CharSequence) b2Var2.getValue()), new m5(dateInputFormat2), new KeyboardOptions(0, Boolean.FALSE, a0.INSTANCE.d(), t.INSTANCE.b(), null, null, null, 113, null), null, true, 0, 0, null, null, d3Var.getDateTextFieldColors(), mVarA, (i12 << 6) & 33030144, 12779904, 0, 4001592);
            mVar2 = mVarA;
            Unit unit = Unit.INSTANCE;
            boolean z5 = (i11 & 112) == 32;
            Object objN5 = mVar2.N();
            if (z5 || objN5 == companion.a()) {
                objN5 = new d(kVar, null);
                mVar2.G(objN5);
            }
            p008n1.Function0.g(unit, (Function2) objN5, mVar2, 6);
            boolean zP = ((i12 & 112) == 32) | mVar2.P(s0Var2) | (i14 == 67108864) | mVar2.P(locale2) | mVar2.changed(b2Var);
            Object objN6 = mVar2.N();
            if (zP || objN6 == companion.a()) {
                l7 = l6;
                eVar2 = new e(l7, s0Var2, dateInputFormat2, locale, b2Var, null);
                mVar2.G(eVar2);
            } else {
                eVar2 = objN6;
                l7 = l6;
            }
            p008n1.Function0.g(l7, (Function2) eVar2, mVar2, (i12 >> 3) & 14);
            if (w.P()) {
                w.X();
            }
        } else {
            l7 = l6;
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            final Long l8 = l7;
            w3VarC.a(new Function2() { // from class: i1.x2
                public final Object invoke(Object obj2, Object obj3) {
                    return z2.l(eVar, l8, function1, s0Var, function2, function3, i6, b3Var, dateInputFormat, locale, d3Var, kVar, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(DateInputFormat dateInputFormat, b2 b2Var, Function1 function1, s0 s0Var, Locale locale, b3 b3Var, int i6, b2 b2Var2, TextFieldValue textFieldValue) {
        if (textFieldValue.m().length() <= dateInputFormat.getPatternWithoutDelimiters().length()) {
            String strM = textFieldValue.m();
            for (int i7 = 0; i7 < strM.length(); i7++) {
                if (Character.isDigit(strM.charAt(i7))) {
                }
            }
            o(b2Var2, textFieldValue);
            String string = StringsKt.trim(textFieldValue.m()).toString();
            Long lValueOf = null;
            if (string.length() != 0 && string.length() >= dateInputFormat.getPatternWithoutDelimiters().length()) {
                CalendarDate calendarDateL = s0Var.l(string, dateInputFormat.getPatternWithoutDelimiters(), locale);
                b2Var.setValue(b3Var.b(calendarDateL, i6, locale));
                if (((CharSequence) b2Var.getValue()).length() == 0 && calendarDateL != null) {
                    lValueOf = Long.valueOf(calendarDateL.getUtcTimeMillis());
                }
                function1.invoke(lValueOf);
            } else {
                b2Var.setValue("");
                function1.invoke((Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(b2 b2Var, g0 g0Var) {
        if (!StringsKt.isBlank((CharSequence) b2Var.getValue())) {
            d0.n(g0Var, (String) b2Var.getValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.e eVar, Long l6, Function1 function1, s0 s0Var, Function2 function2, Function2 function3, int i6, b3 b3Var, DateInputFormat dateInputFormat, Locale locale, d3 d3Var, k kVar, int i7, int i8, m mVar, int i9) {
        i(eVar, l6, function1, s0Var, function2, function3, i6, b3Var, dateInputFormat, locale, d3Var, kVar, mVar, b3.a(i7 | 1), b3.a(i8));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 m() {
        return q4.d(new TextFieldValue((String) null, 0L, (e3) null, 7, (DefaultConstructorMarker) null), null, 2, null);
    }

    private static final TextFieldValue n(b2<TextFieldValue> b2Var) {
        return b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(b2<TextFieldValue> b2Var, TextFieldValue textFieldValue) {
        b2Var.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 p(b3 b3Var, s0 s0Var, DateInputFormat dateInputFormat, Locale locale, int i6, b2 b2Var) {
        return q4.d(n(b2Var).m().length() > 0 ? b3Var.b(s0Var.l(n(b2Var).m(), dateInputFormat.getPatternWithoutDelimiters(), locale), i6, locale) : "", null, 2, null);
    }
}
