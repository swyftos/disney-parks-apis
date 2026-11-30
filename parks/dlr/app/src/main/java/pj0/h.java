package pj0;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import g3.g0;
import g3.u;
import i1.va;
import i1.z7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.w;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aQ\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016²\u0006\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "progress", "Lkotlin/Function1;", "Lpj0/o;", "", "moveSection", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SingleInputSection;", "section", "h", "(Landroidx/compose/ui/e;FLkotlin/jvm/functions/Function1;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SingleInputSection;Ln1/m;II)V", "", "submitSection", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "Landroidx/compose/ui/focus/k;", "nextScreenFocusRequester", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "onValidationError", "p", "(ZLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/k;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "validationError", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormMessageSectionContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormMessageSectionContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/FormMessageSectionContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,176:1\n1282#2,6:177\n1282#2,6:184\n1282#2,6:190\n1282#2,6:303\n1282#2,6:309\n1282#2,6:315\n1282#2,6:329\n1282#2,6:339\n75#3:183\n87#4,6:196\n94#4:328\n80#5,6:202\n87#5,3:217\n90#5,2:226\n80#5,6:239\n87#5,3:254\n90#5,2:263\n94#5:268\n80#5,6:276\n87#5,3:291\n90#5,2:300\n94#5:323\n94#5:327\n391#6,9:208\n400#6:228\n391#6,9:245\n400#6,3:265\n391#6,9:282\n400#6:302\n401#6,2:321\n401#6,2:325\n4360#7,6:220\n4360#7,6:257\n4360#7,6:294\n99#8:229\n96#8,9:230\n106#8:269\n99#8,6:270\n106#8:324\n1#9:335\n85#10:336\n117#10,2:337\n*S KotlinDebug\n*F\n+ 1 FormMessageSectionContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/FormMessageSectionContainerKt\n*L\n51#1:177,6\n64#1:184,6\n74#1:190,6\n96#1:303,6\n103#1:309,6\n111#1:315,6\n145#1:329,6\n173#1:339,6\n55#1:183\n66#1:196,6\n66#1:328\n66#1:202,6\n66#1:217,3\n66#1:226,2\n80#1:239,6\n80#1:254,3\n80#1:263,2\n80#1:268\n88#1:276,6\n88#1:291,3\n88#1:300,2\n88#1:323\n66#1:327\n66#1:208,9\n66#1:228\n80#1:245,9\n80#1:265,3\n88#1:282,9\n88#1:302\n88#1:321,2\n66#1:325,2\n66#1:220,6\n80#1:257,6\n88#1:294,6\n80#1:229\n80#1:230,9\n80#1:269\n88#1:270,6\n88#1:324\n51#1:336\n51#1:337,2\n*E\n"})
public final class h {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void h(@Nullable androidx.compose.ui.e eVar, final float f, @NotNull final Function1<? super o, Unit> function1, @NotNull final InputSection.SingleInputSection singleInputSection, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        String strA;
        n1.m mVar3;
        Intrinsics.checkNotNullParameter(function1, "moveSection");
        Intrinsics.checkNotNullParameter(singleInputSection, "section");
        n1.m mVarA = mVar.A(16229763);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.u(f) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(singleInputSection) ? NewHope.SENDB_BYTES : 1024;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 1171) != 1170, i5 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(16229763, i5, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.FormMessageSectionContainer (FormMessageSectionContainer.kt:49)");
            }
            boolean zChanged = mVarA.changed(singleInputSection);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            View view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
            Context context = view.getContext();
            int i6 = ui0.h.U;
            String title = singleInputSection.getInput().getLabel().getTitle();
            Input.ValidationError validationErrorI = i(b2Var);
            if (validationErrorI != null) {
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                strA = rj0.a.a(validationErrorI, context2);
            } else {
                strA = null;
            }
            final String string = context.getString(i6, title, strA);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Boolean submitForm = singleInputSection.getSubmitForm();
            boolean zBooleanValue = submitForm != null ? submitForm.booleanValue() : false;
            Object objN2 = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN2 == aVar.a()) {
                objN2 = new androidx.compose.ui.focus.k();
                mVarA.G(objN2);
            }
            androidx.compose.ui.focus.k kVar = (androidx.compose.ui.focus.k) objN2;
            b2.e.a aVar2 = b2.e.a;
            b2.e.b bVarG = aVar2.g();
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.foundation.layout.j.f fVarR = jVar.r(cVar.a());
            androidx.compose.ui.e eVarN = p2.n(i3.f(eVar4, 0.0f, 1, (Object) null), cVar.a());
            z7 z7Var = z7.a;
            int i7 = z7.b;
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(eVarN, zj0.k.j(z7Var, mVarA, i7).getForm().getFormBackground(), (x1) null, 2, (Object) null);
            boolean zChanged2 = mVarA.changed(string);
            Object objN3 = mVarA.N();
            if (zChanged2 || objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: pj0.a
                    public final Object invoke(Object obj) {
                        return h.k(string, (g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVar5 = eVar4;
            androidx.compose.ui.e eVarA = androidx.compose.ui.focus.l.a(u.f(eVarD, false, (Function1) objN3, 1, (Object) null), kVar);
            d0 d0VarA = c0.a(fVarR, bVarG, mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarA);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarC = f0.c(g0Var, i3.h(aVar4, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null);
            d0 d0VarB = c3.b(jVar.j(), aVar2.l(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarC);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            int i8 = (i5 >> 6) & 112;
            n.f(null, singleInputSection, i(b2Var), mVarA, i8, 1);
            mVarA.i();
            androidx.compose.foundation.layout.j.f fVarR2 = jVar.r(cVar.a());
            b2.e.c cVarI = aVar2.i();
            androidx.compose.ui.e eVarH = i3.h(aVar4, 0.0f, 1, (Object) null);
            d0 d0VarB2 = c3.b(fVarR2, cVarI, mVarA, 54);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarH);
            Function0 function0A3 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            n1.m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarB2, aVar3.e());
            z4.b(mVarA4, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar3.f());
            String strA2 = e3.h.a(ui0.h.a0, mVarA, 0);
            long formBackButton = zj0.k.j(z7Var, mVarA, i7).getForm().getFormBackButton();
            long formBackButtonText = zj0.k.j(z7Var, mVarA, i7).getForm().getFormBackButtonText();
            s2 s2VarE = p2.e(cVar.e());
            t tVarA = androidx.compose.foundation.u.a(zj0.a.f.a.a(), zj0.k.j(z7Var, mVarA, i7).getCommon().getButtonBorder());
            int i9 = i5 & 896;
            boolean z = i9 == 256;
            Object objN4 = mVarA.N();
            if (z || objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: pj0.b
                    public final Object invoke() {
                        return h.l(function1);
                    }
                };
                mVar3 = mVarA;
                mVar3.G(objN4);
            } else {
                mVar3 = mVarA;
            }
            n1.m mVar4 = mVar3;
            p004xi0.d.g(null, strA2, false, formBackButton, formBackButtonText, null, null, tVarA, false, s2VarE, (Function0) objN4, mVar4, 805306752, 0, 353);
            boolean z2 = (i5 & 112) == 32;
            Object objN5 = mVar4.N();
            if (z2 || objN5 == aVar.a()) {
                objN5 = new Function0() { // from class: pj0.c
                    public final Object invoke() {
                        return Float.valueOf(h.m(f));
                    }
                };
                mVar4.G(objN5);
            }
            va.p((Function0) objN5, f3.d(g3Var, i3.h(aVar4, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), zj0.k.j(z7Var, mVar4, i7).getForm().getFormProgressBarForeground(), zj0.k.j(z7Var, mVar4, i7).getForm().getFormCellIconBackgroundDisabled(), 0, 0.0f, (Function1) null, mVar4, 0, 112);
            boolean zChanged3 = mVar4.changed(b2Var);
            Object objN6 = mVar4.N();
            if (zChanged3 || objN6 == aVar.a()) {
                objN6 = new Function1() { // from class: pj0.d
                    public final Object invoke(Object obj) {
                        return h.n(b2Var, (Input.ValidationError) obj);
                    }
                };
                mVar4.G(objN6);
            }
            p(zBooleanValue, singleInputSection, function1, kVar, (Function1) objN6, mVar4, i8 | 3072 | i9);
            mVar2 = mVar4;
            mVar2.i();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: pj0.e
                public final Object invoke(Object obj, Object obj2) {
                    return h.o(eVar3, f, function1, singleInputSection, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Input.ValidationError i(b2<Input.ValidationError> b2Var) {
        return (Input.ValidationError) b2Var.getValue();
    }

    private static final void j(b2<Input.ValidationError> b2Var, Input.ValidationError validationError) {
        b2Var.setValue(validationError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        g3.d0.l0(g0Var, g3.g.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function1 function1) {
        function1.invoke(o.Back);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float m(float f) {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(b2 b2Var, Input.ValidationError validationError) {
        j(b2Var, validationError);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit o(androidx.compose.ui.e eVar, float f, Function1 function1, InputSection.SingleInputSection singleInputSection, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        h(eVar, f, function1, singleInputSection, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void p(final boolean z, final InputSection inputSection, final Function1<? super o, Unit> function1, final androidx.compose.ui.focus.k kVar, final Function1<? super Input.ValidationError, Unit> function2, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        androidx.compose.ui.focus.k kVar2;
        Function1<? super Input.ValidationError, Unit> function3;
        n1.m mVar2;
        long formNextButton;
        long formNextButtonText;
        int i3;
        n1.m mVarA = mVar.A(1138133913);
        if ((i & 6) == 0) {
            i2 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(inputSection) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            kVar2 = kVar;
            i2 |= mVarA.changed(kVar2) ? NewHope.SENDB_BYTES : 1024;
        } else {
            kVar2 = kVar;
        }
        if ((i & 24576) == 0) {
            function3 = function2;
            i2 |= mVarA.P(function3) ? 16384 : 8192;
        } else {
            function3 = function2;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (w.P()) {
                w.Y(1138133913, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.FormProgressButton (FormMessageSectionContainer.kt:124)");
            }
            if (z) {
                mVarA.s(-1469959479);
                formNextButton = zj0.k.j(z7.a, mVarA, z7.b).getForm().getFormSubmitButton();
                mVarA.q();
            } else {
                if (z) {
                    mVarA.s(-1469961606);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-1469957369);
                formNextButton = zj0.k.j(z7.a, mVarA, z7.b).getForm().getFormNextButton();
                mVarA.q();
            }
            if (z) {
                mVarA.s(-1469953395);
                formNextButtonText = zj0.k.j(z7.a, mVarA, z7.b).getForm().getFormSubmitButtonText();
                mVarA.q();
            } else {
                if (z) {
                    mVarA.s(-1469955518);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-1469951157);
                formNextButtonText = zj0.k.j(z7.a, mVarA, z7.b).getForm().getFormNextButtonText();
                mVarA.q();
            }
            if (z) {
                i3 = ui0.h.c0;
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                i3 = ui0.h.b0;
            }
            String strA = e3.h.a(i3, mVarA, 0);
            s2 s2VarE = p2.e(zj0.a.c.a.e());
            t tVarA = androidx.compose.foundation.u.a(zj0.a.f.a.a(), zj0.k.j(z7.a, mVarA, z7.b).getCommon().getButtonBorder());
            boolean zP = mVarA.P(inputSection) | ((57344 & i2) == 16384) | ((i2 & 14) == 4) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                final androidx.compose.ui.focus.k kVar3 = kVar2;
                final Function1<? super Input.ValidationError, Unit> function4 = function3;
                Function0 function0 = new Function0() { // from class: pj0.f
                    public final Object invoke() {
                        return h.q(inputSection, function4, z, function1, kVar3);
                    }
                };
                mVarA.G(function0);
                objN = function0;
            }
            p004xi0.d.g(null, strA, false, formNextButton, formNextButtonText, null, null, tVarA, true, s2VarE, (Function0) objN, mVarA, 905970048, 0, 97);
            mVar2 = mVarA;
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: pj0.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.r(z, inputSection, function1, kVar, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit q(InputSection inputSection, Function1 function1, boolean z, Function1 function2, androidx.compose.ui.focus.k kVar) throws NoWhenBranchMatchedException {
        Input.ValidationError validationErrorValidate = inputSection.validate();
        function1.invoke(validationErrorValidate);
        if (validationErrorValidate == null) {
            if (z) {
                function2.invoke(o.Submit);
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                function2.invoke(o.Next);
            }
            androidx.compose.ui.focus.k.g(kVar, 0, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit r(boolean z, InputSection inputSection, Function1 function1, androidx.compose.ui.focus.k kVar, Function1 function2, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        p(z, inputSection, function1, kVar, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
