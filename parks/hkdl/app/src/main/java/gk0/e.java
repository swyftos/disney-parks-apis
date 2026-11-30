package gk0;

import android.content.Context;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.cf;
import g1.d3;
import g1.e3;
import g1.e5;
import g1.he;
import g1.lg;
import g1.n4;
import g1.u7;
import g1.ug;
import g1.wb;
import g1.x5;
import g3.z2;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import k1.c0;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import o0.i3;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a?\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput;", "dateInput", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Landroidx/compose/runtime/Composer;I)V", "", "startTime", "minimumDate", "maximumDate", "e", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Landroidx/compose/runtime/Composer;I)V", "", "format", "Ljava/util/Date;", "j", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;", "l", "(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;", "R", "Lkotlin/Function1;", "Ljava/text/SimpleDateFormat;", "cb", "i", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormDatePickerInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormDatePickerInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormDatePickerInputKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n87#2:124\n83#2,10:125\n94#2:167\n80#3,6:135\n87#3,3:150\n90#3,2:159\n94#3:166\n391#4,9:141\n400#4:161\n401#4,2:164\n4360#5,6:153\n75#6:162\n1#7:163\n*S KotlinDebug\n*F\n+ 1 FormDatePickerInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormDatePickerInputKt\n*L\n85#1:124\n85#1:125,10\n85#1:167\n85#1:135,6\n85#1:150,3\n85#1:159,2\n85#1:166\n85#1:141,9\n85#1:161\n85#1:164,2\n85#1:153,6\n97#1:162\n*E\n"})
public final class e {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"gk0/e$a", "Lg1/wb;", "", "utcTimeMillis", "", "a", "(J)Z", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFormDatePickerInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormDatePickerInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormDatePickerInputKt$FormDatePicker$datePickerState$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
    public static final class a implements wb {
        final /* synthetic */ Long a;
        final /* synthetic */ Long b;

        a(Long l, Long l2) {
            this.a = l;
            this.b = l2;
        }

        public boolean a(long utcTimeMillis) {
            Long l = this.a;
            boolean z = l == null || utcTimeMillis >= l.longValue();
            Long l2 = this.b;
            return z && (l2 == null || (utcTimeMillis > l2.longValue() ? 1 : (utcTimeMillis == l2.longValue() ? 0 : -1)) <= 0);
        }

        public /* bridge */ boolean b(int i) {
            return super.b(i);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void e(final Input.DatePickerInput datePickerInput, final Long l, final Long l2, final Long l3, final Input.ValidationError validationError, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Long l4;
        Composer composer2;
        String strL;
        Composer composerD = composer.D(578839402);
        if ((i & 6) == 0) {
            i2 = (composerD.R(datePickerInput) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            l4 = l;
            i2 |= composerD.changed(l4) ? 32 : 16;
        } else {
            l4 = l;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(l2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.changed(l3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(validationError) ? 16384 : 8192;
        }
        if (composerD.g((i2 & 9363) != 9362, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(578839402, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormDatePicker (FormDatePickerInput.kt:54)");
            }
            e5 e5VarS0 = n4.S0(l4, (Long) null, (IntRange) null, x5.b.b(), new a(l2, l3), composerD, (i2 >> 3) & 14, 6);
            ug ugVarK1 = lg.k1(0, 0, false, composerD, 0, 7);
            Long lD = e5VarS0.d();
            String strA = null;
            if (lD != null) {
                long jLongValue = lD.longValue();
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
                calendar.setTimeInMillis(jLongValue);
                calendar.set(11, ugVarK1.a());
                calendar.set(12, ugVarK1.f());
                strL = l(calendar.getTime(), datePickerInput.getDateOrTimeFormat());
            } else {
                strL = null;
            }
            datePickerInput.setValue(strL);
            y1.e.b bVarG = y1.e.a.g();
            androidx.compose.foundation.layout.i.f fVarR = androidx.compose.foundation.layout.i.a.r(pk0.a.c.a.e());
            Modifier.a aVar = Modifier.a;
            d0 d0VarA = b0.a(fVarR, bVarG, composerD, 54);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f0 f0Var = f0.a;
            d3 d3Var = d3.a;
            u7 u7Var = u7.a;
            int i3 = u7.b;
            n4.K(e5VarS0, (Modifier) null, (e3) null, d3Var.j(0L, pk0.k.j(u7Var, composerD, i3).getForm().getFormDatePickerIcon(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, (he) null, composerD, 0, 0, 196608, 33554429), (Function2) null, (Function2) null, false, (androidx.compose.ui.focus.k) null, composerD, 1794048, 134);
            Composer composer3 = composerD;
            if (datePickerInput.isDateTimeValue()) {
                composer3.v(-195005165);
                lg.o0(ugVarK1, (Modifier) null, (cf) null, 0, composer3, 0, 14);
                composer3 = composer3;
            } else {
                composer3.v(-198902578);
            }
            composer3.t();
            if (validationError == null) {
                composer3.v(-194921652);
            } else {
                composer3.v(270806869);
                strA = hk0.a.a(validationError, (Context) composer3.p(AndroidCompositionLocals_androidKt.g()));
            }
            composer3.t();
            String str = strA;
            if (str == null) {
                composer3.v(-194885971);
                composer3.t();
                composer2 = composer3;
            } else {
                composer3.v(-194885970);
                Composer composer4 = composer3;
                af.g(str, (Modifier) null, u7Var.a(composer3, i3).q(), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer4, 0, 0, 262138);
                composer2 = composer4;
                composer2.t();
            }
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        k1.d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gk0.c
                public final Object invoke(Object obj, Object obj2) {
                    return e.f(datePickerInput, l, l2, l3, validationError, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f(Input.DatePickerInput datePickerInput, Long l, Long l2, Long l3, Input.ValidationError validationError, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        e(datePickerInput, l, l2, l3, validationError, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void g(Input.DatePickerInput datePickerInput, Input.ValidationError validationError, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Input.DatePickerInput datePickerInput2;
        final Input.ValidationError validationError2;
        Date dateJ;
        Intrinsics.checkNotNullParameter(datePickerInput, "dateInput");
        Composer composerD = composer.D(654676860);
        if ((i & 6) == 0) {
            i2 = (composerD.R(datePickerInput) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(validationError) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(654676860, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormDatePickerInput (FormDatePickerInput.kt:31)");
            }
            String value = datePickerInput.getValue();
            Long lValueOf = ((value == null || (dateJ = j(value, datePickerInput.getDateOrTimeFormat())) == null) && (dateJ = j(datePickerInput.getStartDate(), datePickerInput.getDateOrTimeFormat())) == null) ? null : Long.valueOf(dateJ.getTime());
            Date dateJ2 = j(datePickerInput.getMinimumDate(), datePickerInput.getDateOrTimeFormat());
            Long lValueOf2 = dateJ2 != null ? Long.valueOf(dateJ2.getTime()) : null;
            Date dateJ3 = j(datePickerInput.getMaximumDate(), datePickerInput.getDateOrTimeFormat());
            datePickerInput2 = datePickerInput;
            validationError2 = validationError;
            e(datePickerInput2, lValueOf, lValueOf2, dateJ3 != null ? Long.valueOf(dateJ3.getTime()) : null, validationError2, composerD, (i2 & 14) | ((i2 << 9) & 57344));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            datePickerInput2 = datePickerInput;
            validationError2 = validationError;
            composerD.r();
        }
        k1.d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gk0.a
                public final Object invoke(Object obj, Object obj2) {
                    return e.h(datePickerInput2, validationError2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(Input.DatePickerInput datePickerInput, Input.ValidationError validationError, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        g(datePickerInput, validationError, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final <R> R i(String str, Function1<? super SimpleDateFormat, ? extends R> function1) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, oj0.d.a.a());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return (R) function1.invoke(simpleDateFormat);
        } catch (Exception unused) {
            return null;
        }
    }

    private static final Date j(final String str, String str2) {
        if (str != null) {
            return (Date) i(str2, new Function1() { // from class: gk0.b
                public final Object invoke(Object obj) {
                    return e.k(str, (SimpleDateFormat) obj);
                }
            });
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Date k(String str, SimpleDateFormat simpleDateFormat) {
        Intrinsics.checkNotNullParameter(simpleDateFormat, "it");
        return simpleDateFormat.parse(str);
    }

    private static final String l(final Date date, String str) {
        if (date != null) {
            return (String) i(str, new Function1() { // from class: gk0.d
                public final Object invoke(Object obj) {
                    return e.m(date, (SimpleDateFormat) obj);
                }
            });
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String m(Date date, SimpleDateFormat simpleDateFormat) {
        Intrinsics.checkNotNullParameter(simpleDateFormat, "it");
        return simpleDateFormat.format(date);
    }
}
