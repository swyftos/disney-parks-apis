package p005g1;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.k;
import androidx.compose.ui.focus.l;
import com.baidu.location.LocationConst;
import g3.x2;
import g3.y2;
import h1.CalendarDate;
import h1.DateInputFormat;
import h1.a2;
import h1.b2;
import h1.s0;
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
import l3.TextFieldValue;
import l3.a0;
import l3.t;
import p004d3.d0;
import p004d3.f0;
import p004d3.u;
import p008k1.d3;
import p008k1.k2;
import p008k1.o1;
import p009o0.KeyboardOptions;
import s1.v;
import u1.z;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ap\u0010\u0014\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002#\u0010\u0007\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0095\u0001\u0010%\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00002\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00192\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\n\u0010$\u001a\u00060\"j\u0002`#2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b%\u0010&\"\u001a\u0010,\u001a\u00020'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063²\u0006\u000e\u00102\u001a\u0002018\n@\nX\u008a\u008e\u0002"}, d2 = {"", "selectedDateMillis", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "dateInMillis", "", "onDateSelectionChange", "Lh1/s0;", "calendarModel", "Lkotlin/ranges/IntRange;", "yearRange", "Lg1/e3;", "dateFormatter", "Lg1/wb;", "selectableDates", "Lg1/z2;", "colors", "Landroidx/compose/ui/focus/k;", "focusRequester", "g", "(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lh1/s0;Lkotlin/ranges/IntRange;Lg1/e3;Lg1/wb;Lg1/z2;Landroidx/compose/ui/focus/k;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "initialDateMillis", "Lkotlin/Function0;", "label", "placeholder", "Lg1/o7;", "inputIdentifier", "Lg1/x2;", "dateInputValidator", "Lh1/c1;", "dateInputFormat", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "i", "(Landroidx/compose/ui/Modifier;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lh1/s0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILg1/x2;Lh1/c1;Ljava/util/Locale;Lg1/z2;Landroidx/compose/ui/focus/k;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/r2;", "a", "Landroidx/compose/foundation/layout/r2;", "getInputTextFieldPadding", "()Landroidx/compose/foundation/layout/r2;", "InputTextFieldPadding", "Lu3/h;", "b", "F", "InputTextNonErroneousBottomPadding", "Ll3/t0;", "text", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,446:1\n1282#2,6:447\n1282#2,6:456\n1282#2,6:463\n1282#2,6:469\n1282#2,6:477\n1282#2,6:483\n1282#2,6:489\n1282#2,6:495\n144#3:453\n147#3:454\n141#3:455\n132#3:462\n49#4:475\n52#4:476\n85#5:501\n117#5,2:502\n1069#6,2:504\n113#7:506\n113#7:507\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt\n*L\n71#1:447,6\n76#1:456,6\n131#1:463,6\n133#1:469,6\n165#1:477,6\n206#1:483,6\n229#1:489,6\n238#1:495,6\n72#1:453\n73#1:454\n74#1:455\n89#1:462\n161#1:475\n160#1:476\n131#1:501\n131#1:502,2\n168#1:504,2\n441#1:506\n445#1:507\n*E\n"})
public final class v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r2 f15085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f15086b = h.h(16);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,446:1\n1282#2,6:447\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$2\n*L\n96#1:447,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f15087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f15088b;

        a(String str, String str2) {
            this.f15087a = str;
            this.f15088b = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(String str, String str2, f0 f0Var) {
            d0.d0(f0Var, str + ", " + str2);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-752164549, i6, -1, "androidx.compose.material3.DateInputContent.<anonymous> (DateInput.kt:93)");
            }
            String str = this.f15087a;
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zChanged = composer.changed(str) | composer.changed(this.f15088b);
            final String str2 = this.f15087a;
            final String str3 = this.f15088b;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.u2
                    public final Object invoke(Object obj) {
                        return v2.a.c(str2, str3, (f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(str, u.f(companion, false, (Function1) objO, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262140);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$3\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,446:1\n1282#2,6:447\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$3\n*L\n99#1:447,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f15089a;

        b(String str) {
            this.f15089a = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(f0 f0Var) {
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1179434278, i6, -1, "androidx.compose.material3.DateInputContent.<anonymous> (DateInput.kt:98)");
            }
            String str = this.f15089a;
            Modifier.Companion companion = Modifier.INSTANCE;
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.w2
                    public final Object invoke(Object obj) {
                        return v2.b.c((f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(str, u.c(companion, (Function1) objO), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262140);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1<String> f15090a;

        c(o1<String> o1Var) {
            this.f15090a = o1Var;
        }

        public final void a(Composer composer, int i6) {
            Composer composer2 = composer;
            if (!composer2.g((i6 & 3) != 2, i6 & 1)) {
                composer2.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-357881838, i6, -1, "androidx.compose.material3.DateInputTextField.<anonymous> (DateInput.kt:215)");
            }
            if (StringsKt.isBlank(this.f15090a.getValue())) {
                composer2.v(-1548950640);
            } else {
                composer2.v(-327061465);
                af.g(this.f15090a.getValue(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                composer2 = composer;
            }
            composer2.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DateInputKt$DateInputTextField$4$1", f = "DateInput.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f15091j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ k f15092k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k kVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f15092k = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f15092k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f15091j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f15092k != null) {
                    this.f15091j = 1;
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
            k.g(this.f15092k, 0, 1, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DateInputKt$DateInputTextField$5$1", f = "DateInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f15093j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Long f15094k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ s0 f15095l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ DateInputFormat f15096m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Locale f15097n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ o1<TextFieldValue> f15098o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Long l6, s0 s0Var, DateInputFormat dateInputFormat, Locale locale, o1<TextFieldValue> o1Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f15094k = l6;
            this.f15095l = s0Var;
            this.f15096m = dateInputFormat;
            this.f15097n = locale;
            this.f15098o = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f15094k, this.f15095l, this.f15096m, this.f15097n, this.f15098o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f15093j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Long l6 = this.f15094k;
            if (l6 != null) {
                s0 s0Var = this.f15095l;
                DateInputFormat dateInputFormat = this.f15096m;
                Locale locale = this.f15097n;
                o1<TextFieldValue> o1Var = this.f15098o;
                String strA = s0Var.a(l6.longValue(), dateInputFormat.getPatternWithoutDelimiters(), locale);
                v2.o(o1Var, new TextFieldValue(strA, strA.length() == 0 ? x2.INSTANCE.a() : y2.b(strA.length(), strA.length()), (x2) null, 4, (DefaultConstructorMarker) null));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        float f6 = 24;
        f15085a = o2.i(h.h(f6), h.h(10), h.h(f6), 0.0f, 8, null);
    }

    public static final void g(final Long l6, final Function1<? super Long, Unit> function1, final s0 s0Var, final IntRange intRange, final e3 e3Var, final wb wbVar, final z2 z2Var, final k kVar, Composer composer, final int i6) {
        int i7;
        IntRange intRange2;
        wb wbVar2;
        Composer composer2;
        int i8;
        DateInputFormat dateInputFormat;
        int i9;
        Composer composerD = composer.D(-432341251);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(l6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(s0Var) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            intRange2 = intRange;
            i7 |= composerD.R(intRange2) ? 2048 : 1024;
        } else {
            intRange2 = intRange;
        }
        if ((i6 & 24576) == 0) {
            i7 |= (i6 & 32768) == 0 ? composerD.changed(e3Var) : composerD.R(e3Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            wbVar2 = wbVar;
            i7 |= composerD.changed(wbVar2) ? 131072 : 65536;
        } else {
            wbVar2 = wbVar;
        }
        if ((1572864 & i6) == 0) {
            i7 |= composerD.changed(z2Var) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= composerD.changed(kVar) ? 8388608 : 4194304;
        }
        if (composerD.g((4793491 & i7) != 4793490, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-432341251, i7, -1, "androidx.compose.material3.DateInputContent (DateInput.kt:67)");
            }
            boolean zChanged = composerD.changed(s0Var.getLocale());
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = s0Var.c(s0Var.getLocale());
                composerD.I(objO);
            }
            DateInputFormat dateInputFormat2 = (DateInputFormat) objO;
            a2.Companion companion = a2.INSTANCE;
            String strB = b2.b(a2.a(ra.f14694h), composerD, 0);
            String strB2 = b2.b(a2.a(ra.f14696j), composerD, 0);
            String strB3 = b2.b(a2.a(ra.f14695i), composerD, 0);
            boolean zChanged2 = composerD.changed(dateInputFormat2) | ((i7 & 57344) == 16384 || ((i7 & 32768) != 0 && composerD.changed(e3Var)));
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                i8 = i7;
                dateInputFormat = dateInputFormat2;
                i9 = 0;
                x2 x2Var = new x2(intRange2, wbVar2, dateInputFormat, e3Var, strB, strB2, strB3, "");
                composerD.I(x2Var);
                objO2 = x2Var;
            } else {
                i8 = i7;
                dateInputFormat = dateInputFormat2;
                i9 = 0;
            }
            x2 x2Var2 = (x2) objO2;
            String upperCase = dateInputFormat.getPatternWithDelimiters().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            String strB4 = b2.b(a2.a(ra.f14697k), composerD, i9);
            Modifier modifierL = o2.l(g3.h(Modifier.INSTANCE, 0.0f, 1, null), f15085a);
            int iB = o7.INSTANCE.b();
            x2Var2.a(l6);
            int i10 = i8 << 3;
            composer2 = composerD;
            DateInputFormat dateInputFormat3 = dateInputFormat;
            i(modifierL, l6, function1, s0Var, v.e(-752164549, true, new a(strB4, upperCase), composerD, 54), v.e(-1179434278, true, new b(upperCase), composerD, 54), iB, x2Var2, dateInputFormat3, s0Var.getLocale(), z2Var, kVar, composer2, (i10 & 7168) | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 1794054 | (i10 & 896), (i8 >> 18) & 126);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.o2
                public final Object invoke(Object obj, Object obj2) {
                    return v2.h(l6, function1, s0Var, intRange, e3Var, wbVar, z2Var, kVar, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Long l6, Function1 function1, s0 s0Var, IntRange intRange, e3 e3Var, wb wbVar, z2 z2Var, k kVar, int i6, Composer composer, int i7) {
        g(l6, function1, s0Var, intRange, e3Var, wbVar, z2Var, kVar, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void i(final Modifier modifier, Long l6, final Function1<? super Long, Unit> function1, final s0 s0Var, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, final int i6, final x2 x2Var, final DateInputFormat dateInputFormat, final Locale locale, final z2 z2Var, final k kVar, Composer composer, final int i7, final int i8) {
        int i9;
        int i10;
        Long l7;
        Composer composer2;
        o1 o1Var;
        float fH;
        Object obj;
        final DateInputFormat dateInputFormat2;
        Object eVar;
        final s0 s0Var2 = s0Var;
        final Locale locale2 = locale;
        Composer composerD = composer.D(1456309913);
        if ((i7 & 6) == 0) {
            i9 = (composerD.changed(modifier) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= composerD.changed(l6) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i9 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i9 |= composerD.R(s0Var2) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i9 |= composerD.R(function2) ? 16384 : 8192;
        }
        if ((i7 & 196608) == 0) {
            i9 |= composerD.R(function3) ? 131072 : 65536;
        }
        if ((i7 & 1572864) == 0) {
            i9 |= composerD.z(i6) ? 1048576 : 524288;
        }
        if ((i7 & 12582912) == 0) {
            i9 |= composerD.changed(x2Var) ? 8388608 : 4194304;
        }
        if ((i7 & 100663296) == 0) {
            i9 |= composerD.changed(dateInputFormat) ? 67108864 : 33554432;
        }
        if ((i7 & 805306368) == 0) {
            i9 |= composerD.R(locale2) ? 536870912 : 268435456;
        }
        if ((i8 & 6) == 0) {
            i10 = i8 | (composerD.changed(z2Var) ? 4 : 2);
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= composerD.changed(kVar) ? 32 : 16;
        }
        int i11 = i10;
        if (composerD.g(((i9 & 306783379) == 306783378 && (i11 & 19) == 18) ? false : true, i9 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1456309913, i9, i11, "androidx.compose.material3.DateInputTextField (DateInput.kt:128)");
            }
            Object[] objArr = new Object[0];
            z<TextFieldValue, Object> zVarA = TextFieldValue.INSTANCE.a();
            Object objO = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            int i12 = i9;
            if (objO == companion.a()) {
                objO = new Function0() { // from class: g1.p2
                    public final Object invoke() {
                        return v2.m();
                    }
                };
                composerD.I(objO);
            }
            final o1 o1VarJ = u1.h.j(objArr, zVarA, (Function0) objO, composerD, 384);
            Object[] objArr2 = {n(o1VarJ)};
            int i13 = i12 & 29360128;
            int i14 = i12 & 234881024;
            int i15 = i12 & 3670016;
            boolean zChanged = composerD.changed(o1VarJ) | (i13 == 8388608) | composerD.R(s0Var2) | (i14 == 67108864) | composerD.R(locale2) | (i15 == 1048576);
            Object objO2 = composerD.O();
            if (zChanged || objO2 == companion.a()) {
                objO2 = new Function0() { // from class: g1.q2
                    public final Object invoke() {
                        return v2.p(x2Var, s0Var2, dateInputFormat, locale2, i6, o1VarJ);
                    }
                };
                o1Var = o1VarJ;
                composerD.I(objO2);
            } else {
                o1Var = o1VarJ;
            }
            final o1 o1Var2 = (o1) u1.h.g(objArr2, (Function0) objO2, composerD, 0);
            if (StringsKt.isBlank((CharSequence) o1Var2.getValue())) {
                fH = f15086b;
            } else {
                r2 r2VarU = ke.u(ke.f13800a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                fH = h.h(f15086b - h.h(r2VarU.getBottom() + r2VarU.getTop()));
            }
            float f6 = fH;
            TextFieldValue textFieldValueN = n(o1Var);
            boolean zChanged2 = (i15 == 1048576) | (i14 == 67108864) | composerD.changed(o1Var) | composerD.changed(o1Var2) | ((i12 & 896) == 256) | composerD.R(s0Var2) | composerD.R(locale2) | (i13 == 8388608);
            Object objO3 = composerD.O();
            if (zChanged2 || objO3 == companion.a()) {
                dateInputFormat2 = dateInputFormat;
                final o1 o1Var3 = o1Var;
                obj = new Function1() { // from class: g1.r2
                    public final Object invoke(Object obj2) {
                        return v2.j(dateInputFormat2, o1Var2, function1, s0Var2, locale2, x2Var, i6, o1Var3, (TextFieldValue) obj2);
                    }
                };
                s0Var2 = s0Var2;
                locale2 = locale2;
                o1Var = o1Var3;
                composerD.I(obj);
            } else {
                obj = objO3;
                dateInputFormat2 = dateInputFormat;
            }
            Function1 function4 = (Function1) obj;
            Modifier modifierR = o2.r(modifier, 0.0f, 0.0f, 0.0f, f6, 7, null);
            boolean zChanged3 = composerD.changed(o1Var2);
            Object objO4 = composerD.O();
            if (zChanged3 || objO4 == companion.a()) {
                objO4 = new Function1() { // from class: g1.s2
                    public final Object invoke(Object obj2) {
                        return v2.k(o1Var2, (f0) obj2);
                    }
                };
                composerD.I(objO4);
            }
            x9.g(textFieldValueN, function4, u.f(modifierR, false, (Function1) objO4, 1, null).then(kVar != null ? l.a(Modifier.INSTANCE, kVar) : Modifier.INSTANCE), false, false, null, function2, function3, null, null, null, null, v.e(-357881838, true, new c(o1Var2), composerD, 54), !StringsKt.isBlank((CharSequence) o1Var2.getValue()), new i5(dateInputFormat2), new KeyboardOptions(0, Boolean.FALSE, a0.INSTANCE.d(), t.INSTANCE.b(), null, null, null, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED, null), null, true, 0, 0, null, null, z2Var.getDateTextFieldColors(), composerD, (i12 << 6) & 33030144, 12779904, 0, 4001592);
            composer2 = composerD;
            Unit unit = Unit.INSTANCE;
            boolean z6 = (i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32;
            Object objO5 = composer2.O();
            if (z6 || objO5 == companion.a()) {
                objO5 = new d(kVar, null);
                composer2.I(objO5);
            }
            p008k1.Function0.g(unit, (Function2) objO5, composer2, 6);
            boolean zR = ((i12 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) | composer2.R(s0Var2) | (i14 == 67108864) | composer2.R(locale2) | composer2.changed(o1Var);
            Object objO6 = composer2.O();
            if (zR || objO6 == companion.a()) {
                l7 = l6;
                eVar = new e(l7, s0Var2, dateInputFormat2, locale, o1Var, null);
                composer2.I(eVar);
            } else {
                eVar = objO6;
                l7 = l6;
            }
            p008k1.Function0.g(l7, (Function2) eVar, composer2, (i12 >> 3) & 14);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            l7 = l6;
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            final Long l8 = l7;
            d3VarF.a(new Function2() { // from class: g1.t2
                public final Object invoke(Object obj2, Object obj3) {
                    return v2.l(modifier, l8, function1, s0Var, function2, function3, i6, x2Var, dateInputFormat, locale, z2Var, kVar, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(DateInputFormat dateInputFormat, o1 o1Var, Function1 function1, s0 s0Var, Locale locale, x2 x2Var, int i6, o1 o1Var2, TextFieldValue textFieldValue) {
        if (textFieldValue.m().length() <= dateInputFormat.getPatternWithoutDelimiters().length()) {
            String strM = textFieldValue.m();
            for (int i7 = 0; i7 < strM.length(); i7++) {
                if (Character.isDigit(strM.charAt(i7))) {
                }
            }
            o(o1Var2, textFieldValue);
            String string = StringsKt.trim(textFieldValue.m()).toString();
            Long lValueOf = null;
            if (string.length() != 0 && string.length() >= dateInputFormat.getPatternWithoutDelimiters().length()) {
                CalendarDate calendarDateL = s0Var.l(string, dateInputFormat.getPatternWithoutDelimiters(), locale);
                o1Var.setValue(x2Var.b(calendarDateL, i6, locale));
                if (((CharSequence) o1Var.getValue()).length() == 0 && calendarDateL != null) {
                    lValueOf = Long.valueOf(calendarDateL.getUtcTimeMillis());
                }
                function1.invoke(lValueOf);
            } else {
                o1Var.setValue("");
                function1.invoke((Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(o1 o1Var, f0 f0Var) {
        if (!StringsKt.isBlank((CharSequence) o1Var.getValue())) {
            d0.m(f0Var, (String) o1Var.getValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Modifier modifier, Long l6, Function1 function1, s0 s0Var, Function2 function2, Function2 function3, int i6, x2 x2Var, DateInputFormat dateInputFormat, Locale locale, z2 z2Var, k kVar, int i7, int i8, Composer composer, int i9) {
        i(modifier, l6, function1, s0Var, function2, function3, i6, x2Var, dateInputFormat, locale, z2Var, kVar, composer, k2.a(i7 | 1), k2.a(i8));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1 m() {
        return k0.d(new TextFieldValue((String) null, 0L, (x2) null, 7, (DefaultConstructorMarker) null), null, 2, null);
    }

    private static final TextFieldValue n(o1<TextFieldValue> o1Var) {
        return o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(o1<TextFieldValue> o1Var, TextFieldValue textFieldValue) {
        o1Var.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1 p(x2 x2Var, s0 s0Var, DateInputFormat dateInputFormat, Locale locale, int i6, o1 o1Var) {
        return k0.d(n(o1Var).m().length() > 0 ? x2Var.b(s0Var.l(n(o1Var).m(), dateInputFormat.getPatternWithoutDelimiters(), locale), i6, locale) : "", null, 2, null);
    }
}
