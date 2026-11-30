package fk0;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.t;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import com.twobigears.audio360.AudioEngine;
import d3.f0;
import d3.u;
import g1.qa;
import g1.u7;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aQ\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016²\u0006\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "progress", "Lkotlin/Function1;", "Lfk0/o;", "", "moveSection", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SingleInputSection;", "section", "h", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function1;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SingleInputSection;Landroidx/compose/runtime/Composer;II)V", "", "submitSection", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "Landroidx/compose/ui/focus/k;", "nextScreenFocusRequester", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "onValidationError", "p", "(ZLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "validationError", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormMessageSectionContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormMessageSectionContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/FormMessageSectionContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,176:1\n1282#2,6:177\n1282#2,6:184\n1282#2,6:190\n1282#2,6:303\n1282#2,6:309\n1282#2,6:315\n1282#2,6:329\n1282#2,6:339\n75#3:183\n87#4,6:196\n94#4:328\n80#5,6:202\n87#5,3:217\n90#5,2:226\n80#5,6:239\n87#5,3:254\n90#5,2:263\n94#5:268\n80#5,6:276\n87#5,3:291\n90#5,2:300\n94#5:323\n94#5:327\n391#6,9:208\n400#6:228\n391#6,9:245\n400#6,3:265\n391#6,9:282\n400#6:302\n401#6,2:321\n401#6,2:325\n4360#7,6:220\n4360#7,6:257\n4360#7,6:294\n99#8:229\n96#8,9:230\n106#8:269\n99#8,6:270\n106#8:324\n1#9:335\n85#10:336\n117#10,2:337\n*S KotlinDebug\n*F\n+ 1 FormMessageSectionContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/FormMessageSectionContainerKt\n*L\n51#1:177,6\n64#1:184,6\n74#1:190,6\n96#1:303,6\n103#1:309,6\n111#1:315,6\n145#1:329,6\n173#1:339,6\n55#1:183\n66#1:196,6\n66#1:328\n66#1:202,6\n66#1:217,3\n66#1:226,2\n80#1:239,6\n80#1:254,3\n80#1:263,2\n80#1:268\n88#1:276,6\n88#1:291,3\n88#1:300,2\n88#1:323\n66#1:327\n66#1:208,9\n66#1:228\n80#1:245,9\n80#1:265,3\n88#1:282,9\n88#1:302\n88#1:321,2\n66#1:325,2\n66#1:220,6\n80#1:257,6\n88#1:294,6\n80#1:229\n80#1:230,9\n80#1:269\n88#1:270,6\n88#1:324\n51#1:336\n51#1:337,2\n*E\n"})
public final class h {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void h(Modifier modifier, final float f, final Function1<? super o, Unit> function1, final InputSection.SingleInputSection singleInputSection, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        String strA;
        Composer composer3;
        Intrinsics.checkNotNullParameter(function1, "moveSection");
        Intrinsics.checkNotNullParameter(singleInputSection, "section");
        Composer composerD = composer.D(16229763);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.x(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(singleInputSection) ? 2048 : 1024;
        }
        int i5 = i3;
        if (composerD.g((i5 & 1171) != 1170, i5 & 1)) {
            Modifier modifier4 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(16229763, i5, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.FormMessageSectionContainer (FormMessageSectionContainer.kt:49)");
            }
            boolean zChanged = composerD.changed(singleInputSection);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = d0.i((Object) null, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            View view = (View) composerD.p(AndroidCompositionLocals_androidKt.k());
            Context context = view.getContext();
            int i6 = kj0.h.U;
            String title = singleInputSection.getInput().getLabel().getTitle();
            Input.ValidationError validationErrorI = i(o1Var);
            if (validationErrorI != null) {
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                strA = hk0.a.a(validationErrorI, context2);
            } else {
                strA = null;
            }
            final String string = context.getString(i6, title, strA);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Boolean submitForm = singleInputSection.getSubmitForm();
            boolean zBooleanValue = submitForm != null ? submitForm.booleanValue() : false;
            Object objO2 = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO2 == aVar.a()) {
                objO2 = new androidx.compose.ui.focus.k();
                composerD.I(objO2);
            }
            androidx.compose.ui.focus.k kVar = (androidx.compose.ui.focus.k) objO2;
            y1.e.a aVar2 = y1.e.a;
            y1.e.b bVarG = aVar2.g();
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            pk0.a.c cVar = pk0.a.c.a;
            androidx.compose.foundation.layout.i.f fVarR = iVar.r(cVar.a());
            Modifier modifierN = o2.n(g3.f(modifier4, 0.0f, 1, (Object) null), cVar.a());
            u7 u7Var = u7.a;
            int i7 = u7.b;
            Modifier modifierD = androidx.compose.foundation.h.d(modifierN, pk0.k.j(u7Var, composerD, i7).getForm().getFormBackground(), (x1) null, 2, (Object) null);
            boolean zChanged2 = composerD.changed(string);
            Object objO3 = composerD.O();
            if (zChanged2 || objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: fk0.a
                    public final Object invoke(Object obj) {
                        return h.k(string, (f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifier5 = modifier4;
            Modifier modifierA = androidx.compose.ui.focus.l.a(u.f(modifierD, false, (Function1) objO3, 1, (Object) null), kVar);
            u2.d0 d0VarA = b0.a(fVarR, bVarG, composerD, 54);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierA);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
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
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            Modifier.a aVar4 = Modifier.a;
            Modifier modifierC = e0.c(f0Var, g3.h(aVar4, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null);
            u2.d0 d0VarB = b3.b(iVar.j(), aVar2.l(), composerD, 0);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierC);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            f3 f3Var = f3.a;
            int i8 = (i5 >> 6) & 112;
            n.f(null, singleInputSection, i(o1Var), composerD, i8, 1);
            composerD.l();
            androidx.compose.foundation.layout.i.f fVarR2 = iVar.r(cVar.a());
            y1.e.c cVarI = aVar2.i();
            Modifier modifierH = g3.h(aVar4, 0.0f, 1, (Object) null);
            u2.d0 d0VarB2 = b3.b(fVarR2, cVarI, composerD, 54);
            int iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierH);
            Function0 function0A3 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarB2, aVar3.e());
            q3.b(composerA3, c0VarI3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar3.f());
            String strA2 = b3.h.a(kj0.h.a0, composerD, 0);
            long formBackButton = pk0.k.j(u7Var, composerD, i7).getForm().getFormBackButton();
            long formBackButtonText = pk0.k.j(u7Var, composerD, i7).getForm().getFormBackButtonText();
            r2 r2VarE = o2.e(cVar.e());
            t tVarA = androidx.compose.foundation.u.a(pk0.a.f.a.a(), pk0.k.j(u7Var, composerD, i7).getCommon().getButtonBorder());
            int i9 = i5 & 896;
            boolean z = i9 == 256;
            Object objO4 = composerD.O();
            if (z || objO4 == aVar.a()) {
                objO4 = new Function0() { // from class: fk0.b
                    public final Object invoke() {
                        return h.l(function1);
                    }
                };
                composer3 = composerD;
                composer3.I(objO4);
            } else {
                composer3 = composerD;
            }
            Composer composer4 = composer3;
            k1.d.g(null, strA2, false, formBackButton, formBackButtonText, null, null, tVarA, false, r2VarE, (Function0) objO4, composer4, 805306752, 0, 353);
            boolean z2 = (i5 & 112) == 32;
            Object objO5 = composer4.O();
            if (z2 || objO5 == aVar.a()) {
                objO5 = new Function0() { // from class: fk0.c
                    public final Object invoke() {
                        return Float.valueOf(h.m(f));
                    }
                };
                composer4.I(objO5);
            }
            qa.p((Function0) objO5, e3.c(f3Var, g3.h(aVar4, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), pk0.k.j(u7Var, composer4, i7).getForm().getFormProgressBarForeground(), pk0.k.j(u7Var, composer4, i7).getForm().getFormCellIconBackgroundDisabled(), 0, 0.0f, (Function1) null, composer4, 0, 112);
            boolean zChanged3 = composer4.changed(o1Var);
            Object objO6 = composer4.O();
            if (zChanged3 || objO6 == aVar.a()) {
                objO6 = new Function1() { // from class: fk0.d
                    public final Object invoke(Object obj) {
                        return h.n(o1Var, (Input.ValidationError) obj);
                    }
                };
                composer4.I(objO6);
            }
            p(zBooleanValue, singleInputSection, function1, kVar, (Function1) objO6, composer4, i8 | 3072 | i9);
            composer2 = composer4;
            composer2.l();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: fk0.e
                public final Object invoke(Object obj, Object obj2) {
                    return h.o(modifier3, f, function1, singleInputSection, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Input.ValidationError i(o1<Input.ValidationError> o1Var) {
        return (Input.ValidationError) o1Var.getValue();
    }

    private static final void j(o1<Input.ValidationError> o1Var, Input.ValidationError validationError) {
        o1Var.setValue(validationError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        d3.d0.j0(f0Var, d3.g.b.a());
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
    public static final Unit n(o1 o1Var, Input.ValidationError validationError) {
        j(o1Var, validationError);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit o(Modifier modifier, float f, Function1 function1, InputSection.SingleInputSection singleInputSection, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        h(modifier, f, function1, singleInputSection, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void p(final boolean z, final InputSection inputSection, final Function1<? super o, Unit> function1, final androidx.compose.ui.focus.k kVar, final Function1<? super Input.ValidationError, Unit> function2, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        androidx.compose.ui.focus.k kVar2;
        Function1<? super Input.ValidationError, Unit> function3;
        Composer composer2;
        long formNextButton;
        long formNextButtonText;
        int i3;
        Composer composerD = composer.D(1138133913);
        if ((i & 6) == 0) {
            i2 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(inputSection) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            kVar2 = kVar;
            i2 |= composerD.changed(kVar2) ? 2048 : 1024;
        } else {
            kVar2 = kVar;
        }
        if ((i & 24576) == 0) {
            function3 = function2;
            i2 |= composerD.R(function3) ? 16384 : 8192;
        } else {
            function3 = function2;
        }
        if (composerD.g((i2 & 9363) != 9362, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1138133913, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.FormProgressButton (FormMessageSectionContainer.kt:124)");
            }
            if (z) {
                composerD.v(-1469959479);
                formNextButton = pk0.k.j(u7.a, composerD, u7.b).getForm().getFormSubmitButton();
                composerD.t();
            } else {
                if (z) {
                    composerD.v(-1469961606);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-1469957369);
                formNextButton = pk0.k.j(u7.a, composerD, u7.b).getForm().getFormNextButton();
                composerD.t();
            }
            if (z) {
                composerD.v(-1469953395);
                formNextButtonText = pk0.k.j(u7.a, composerD, u7.b).getForm().getFormSubmitButtonText();
                composerD.t();
            } else {
                if (z) {
                    composerD.v(-1469955518);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-1469951157);
                formNextButtonText = pk0.k.j(u7.a, composerD, u7.b).getForm().getFormNextButtonText();
                composerD.t();
            }
            if (z) {
                i3 = kj0.h.c0;
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                i3 = kj0.h.b0;
            }
            String strA = b3.h.a(i3, composerD, 0);
            r2 r2VarE = o2.e(pk0.a.c.a.e());
            t tVarA = androidx.compose.foundation.u.a(pk0.a.f.a.a(), pk0.k.j(u7.a, composerD, u7.b).getCommon().getButtonBorder());
            boolean zR = composerD.R(inputSection) | ((57344 & i2) == 16384) | ((i2 & 14) == 4) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                final androidx.compose.ui.focus.k kVar3 = kVar2;
                final Function1<? super Input.ValidationError, Unit> function4 = function3;
                Function0 function0 = new Function0() { // from class: fk0.f
                    public final Object invoke() {
                        return h.q(inputSection, function4, z, function1, kVar3);
                    }
                };
                composerD.I(function0);
                objO = function0;
            }
            k1.d.g(null, strA, false, formNextButton, formNextButtonText, null, null, tVarA, true, r2VarE, (Function0) objO, composerD, 905970048, 0, 97);
            composer2 = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: fk0.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.r(z, inputSection, function1, kVar, function2, i, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit r(boolean z, InputSection inputSection, Function1 function1, androidx.compose.ui.focus.k kVar, Function1 function2, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        p(z, inputSection, function1, kVar, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
