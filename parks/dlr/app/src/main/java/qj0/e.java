package qj0;

import android.content.Context;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import i1.b6;
import i1.ci;
import i1.h3;
import i1.i3;
import i1.i5;
import i1.jg;
import i1.lg;
import i1.nf;
import i1.qc;
import i1.r4;
import i1.th;
import i1.z7;
import j3.g3;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z4;
import n3.e0;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a?\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput;", "dateInput", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Ln1/m;I)V", "", "startTime", "minimumDate", "maximumDate", "e", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Ln1/m;I)V", "", "format", "Ljava/util/Date;", "j", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;", "l", "(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;", "R", "Lkotlin/Function1;", "Ljava/text/SimpleDateFormat;", "cb", "i", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormDatePickerInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormDatePickerInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormDatePickerInputKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n87#2:124\n83#2,10:125\n94#2:167\n80#3,6:135\n87#3,3:150\n90#3,2:159\n94#3:166\n391#4,9:141\n400#4:161\n401#4,2:164\n4360#5,6:153\n75#6:162\n1#7:163\n*S KotlinDebug\n*F\n+ 1 FormDatePickerInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormDatePickerInputKt\n*L\n85#1:124\n85#1:125,10\n85#1:167\n85#1:135,6\n85#1:150,3\n85#1:159,2\n85#1:166\n85#1:141,9\n85#1:161\n85#1:164,2\n85#1:153,6\n97#1:162\n*E\n"})
public final class e {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"qj0/e$a", "Li1/qc;", "", "utcTimeMillis", "", "a", "(J)Z", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFormDatePickerInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormDatePickerInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormDatePickerInputKt$FormDatePicker$datePickerState$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
    public static final class a implements qc {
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
    private static final void e(final Input.DatePickerInput datePickerInput, final Long l, final Long l2, final Long l3, final Input.ValidationError validationError, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Long l4;
        n1.m mVar2;
        String strL;
        n1.m mVarA = mVar.A(578839402);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(datePickerInput) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            l4 = l;
            i2 |= mVarA.changed(l4) ? 32 : 16;
        } else {
            l4 = l;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.changed(l2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(l3) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(validationError) ? 16384 : 8192;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(578839402, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormDatePicker (FormDatePickerInput.kt:54)");
            }
            i5 i5VarS0 = r4.S0(l4, (Long) null, (IntRange) null, b6.b.b(), new a(l2, l3), mVarA, (i2 >> 3) & 14, 6);
            ci ciVarK1 = th.k1(0, 0, false, mVarA, 0, 7);
            Long lD = i5VarS0.d();
            String strA = null;
            if (lD != null) {
                long jLongValue = lD.longValue();
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
                calendar.setTimeInMillis(jLongValue);
                calendar.set(11, ciVarK1.a());
                calendar.set(12, ciVarK1.f());
                strL = l(calendar.getTime(), datePickerInput.getDateOrTimeFormat());
            } else {
                strL = null;
            }
            datePickerInput.setValue(strL);
            b2.e.b bVarG = b2.e.a.g();
            androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(zj0.a.c.a.e());
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            d0 d0VarA = c0.a(fVarR, bVarG, mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            h3 h3Var = h3.a;
            z7 z7Var = z7.a;
            int i3 = z7.b;
            r4.K(i5VarS0, (androidx.compose.ui.e) null, (i3) null, h3Var.j(0L, zj0.k.j(z7Var, mVarA, i3).getForm().getFormDatePickerIcon(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, (nf) null, mVarA, 0, 0, 196608, 33554429), (Function2) null, (Function2) null, false, (androidx.compose.ui.focus.k) null, mVarA, 1794048, 134);
            n1.m mVar3 = mVarA;
            if (datePickerInput.isDateTimeValue()) {
                mVar3.s(-195005165);
                th.o0(ciVarK1, (androidx.compose.ui.e) null, (lg) null, 0, mVar3, 0, 14);
                mVar3 = mVar3;
            } else {
                mVar3.s(-198902578);
            }
            mVar3.q();
            if (validationError == null) {
                mVar3.s(-194921652);
            } else {
                mVar3.s(270806869);
                strA = rj0.a.a(validationError, (Context) mVar3.l(AndroidCompositionLocals_androidKt.g()));
            }
            mVar3.q();
            String str = strA;
            if (str == null) {
                mVar3.s(-194885971);
                mVar3.q();
                mVar2 = mVar3;
            } else {
                mVar3.s(-194885970);
                n1.m mVar4 = mVar3;
                jg.j(str, (androidx.compose.ui.e) null, z7Var.a(mVar3, i3).t(), (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar4, 0, 0, 262138);
                mVar2 = mVar4;
                mVar2.q();
            }
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qj0.c
                public final Object invoke(Object obj, Object obj2) {
                    return e.f(datePickerInput, l, l2, l3, validationError, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f(Input.DatePickerInput datePickerInput, Long l, Long l2, Long l3, Input.ValidationError validationError, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        e(datePickerInput, l, l2, l3, validationError, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void g(@NotNull Input.DatePickerInput datePickerInput, @Nullable Input.ValidationError validationError, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Input.DatePickerInput datePickerInput2;
        final Input.ValidationError validationError2;
        Date dateJ;
        Intrinsics.checkNotNullParameter(datePickerInput, "dateInput");
        n1.m mVarA = mVar.A(654676860);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(datePickerInput) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(validationError) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(654676860, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormDatePickerInput (FormDatePickerInput.kt:31)");
            }
            String value = datePickerInput.getValue();
            Long lValueOf = ((value == null || (dateJ = j(value, datePickerInput.getDateOrTimeFormat())) == null) && (dateJ = j(datePickerInput.getStartDate(), datePickerInput.getDateOrTimeFormat())) == null) ? null : Long.valueOf(dateJ.getTime());
            Date dateJ2 = j(datePickerInput.getMinimumDate(), datePickerInput.getDateOrTimeFormat());
            Long lValueOf2 = dateJ2 != null ? Long.valueOf(dateJ2.getTime()) : null;
            Date dateJ3 = j(datePickerInput.getMaximumDate(), datePickerInput.getDateOrTimeFormat());
            datePickerInput2 = datePickerInput;
            validationError2 = validationError;
            e(datePickerInput2, lValueOf, lValueOf2, dateJ3 != null ? Long.valueOf(dateJ3.getTime()) : null, validationError2, mVarA, (i2 & 14) | ((i2 << 9) & 57344));
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            datePickerInput2 = datePickerInput;
            validationError2 = validationError;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qj0.a
                public final Object invoke(Object obj, Object obj2) {
                    return e.h(datePickerInput2, validationError2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(Input.DatePickerInput datePickerInput, Input.ValidationError validationError, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        g(datePickerInput, validationError, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final <R> R i(String str, Function1<? super SimpleDateFormat, ? extends R> function1) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, yi0.d.a.a());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return (R) function1.invoke(simpleDateFormat);
        } catch (Exception unused) {
            return null;
        }
    }

    private static final Date j(final String str, String str2) {
        if (str != null) {
            return (Date) i(str2, new Function1() { // from class: qj0.b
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
            return (String) i(str, new Function1() { // from class: qj0.d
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
