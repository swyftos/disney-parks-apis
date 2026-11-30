package gk0;

import a1.o2;
import android.content.Context;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.twobigears.audio360.AudioEngine;
import com.venuenext.vnfmdata.data.Order;
import d3.f0;
import g1.af;
import g1.he;
import g1.q9;
import g1.u7;
import g1.x9;
import g3.x2;
import g3.y2;
import g3.z2;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import l3.e1;
import l3.l0;
import l3.t0;
import o0.i3;
import o0.m2;
import o0.n2;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;", "textInput", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "Lkotlin/Function0;", "", "onInputChanged", "h", "(Landroidx/compose/ui/Modifier;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "keyboardType", "Ll3/a0;", "p", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;)I", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormTextInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormTextInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormTextInputKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,141:1\n1282#2,6:142\n1282#2,6:148\n1282#2,6:154\n1282#2,6:202\n1#3:160\n99#4:161\n97#4,8:162\n106#4:201\n80#5,6:170\n87#5,3:185\n90#5,2:194\n94#5:200\n391#6,9:176\n400#6:196\n401#6,2:198\n4360#7,6:188\n75#8:197\n*S KotlinDebug\n*F\n+ 1 FormTextInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormTextInputKt\n*L\n41#1:142,6\n71#1:148,6\n74#1:154,6\n138#1:202,6\n96#1:161\n96#1:162,8\n96#1:201\n96#1:170,6\n96#1:185,3\n96#1:194,2\n96#1:200\n96#1:176,9\n96#1:196\n96#1:198,2\n96#1:188,6\n97#1:197\n*E\n"})
public final class a0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Input.TextInput.TextInputType.values().length];
            try {
                iArr[Input.TextInput.TextInputType.Multiline.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
            int[] iArr2 = new int[Input.TextInput.TextKeyboardType.values().length];
            try {
                iArr2[Input.TextInput.TextKeyboardType.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Input.TextInput.TextKeyboardType.AsciiCapable.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Input.TextInput.TextKeyboardType.NumbersAndPunctuation.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Input.TextInput.TextKeyboardType.URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Input.TextInput.TextKeyboardType.NumberPad.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Input.TextInput.TextKeyboardType.PhonePad.ordinal()] = 6;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Input.TextInput.TextKeyboardType.NamePhonePad.ordinal()] = 7;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Input.TextInput.TextKeyboardType.EmailAddress.ordinal()] = 8;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Input.TextInput.TextKeyboardType.DecimalPad.ordinal()] = 9;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[Input.TextInput.TextKeyboardType.Twitter.ordinal()] = 10;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[Input.TextInput.TextKeyboardType.WebSearch.ordinal()] = 11;
            } catch (NoSuchFieldError unused12) {
            }
            b = iArr2;
        }
    }

    public static final void h(Modifier modifier, final Input.TextInput textInput, Input.ValidationError validationError, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        String title;
        final String strB;
        final Input.ValidationError validationError2 = validationError;
        Intrinsics.checkNotNullParameter(textInput, "textInput");
        Intrinsics.checkNotNullParameter(function0, "onInputChanged");
        Composer composerD = composer.D(-558141602);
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
            i3 |= composerD.R(textInput) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(validationError2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function0) ? 2048 : 1024;
        }
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            Modifier modifier4 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-558141602, i3, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormTextInput (FormTextInput.kt:38)");
            }
            boolean zChanged = composerD.changed(textInput.getId());
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                String value = textInput.getValue();
                if (value == null) {
                    value = "";
                }
                String str = value;
                String value2 = textInput.getValue();
                objO = d0.i(new t0(str, y2.a(value2 != null ? value2.length() : 0), (x2) null, 4, (DefaultConstructorMarker) null), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            textInput.setValue(((t0) o1Var.getValue()).m());
            Input.TextInput.TextInputType textInputType = textInput.getTextInputType();
            boolean z = (textInputType != null ? a.a[textInputType.ordinal()] : -1) != 1;
            Boolean required = textInput.getRequired();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(required, bool)) {
                composerD.v(496855244);
                title = b3.h.b(kj0.h.e0, new Object[]{textInput.getLabel().getTitle()}, composerD, 0);
                composerD.t();
            } else {
                composerD.v(496858851);
                composerD.t();
                title = textInput.getLabel().getTitle();
            }
            if (Intrinsics.areEqual(textInput.getRequired(), bool)) {
                composerD.v(496862373);
                strB = b3.h.b(kj0.h.l0, new Object[]{textInput.getLabel().getTitle()}, composerD, 0);
                composerD.t();
            } else {
                composerD.v(496866332);
                strB = b3.h.b(kj0.h.k0, new Object[]{textInput.getLabel().getTitle()}, composerD, 0);
                composerD.t();
            }
            Modifier modifierH = g3.h(modifier4, 0.0f, 1, (Object) null);
            boolean zChanged2 = composerD.changed(strB);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: gk0.t
                    public final Object invoke(Object obj) {
                        return a0.i(strB, (f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = d3.u.f(modifierH, false, (Function1) objO2, 1, (Object) null);
            t0 t0Var = (t0) o1Var.getValue();
            n2 n2VarC = n2.c(n2.g.a(), 0, (Boolean) null, p(textInput.getKeyboardType()), 0, (l0) null, (Boolean) null, (n3.e) null, 123, (Object) null);
            Modifier modifier5 = modifier4;
            q9 q9Var = q9.a;
            u7 u7Var = u7.a;
            int i5 = u7.b;
            long formTitleText = pk0.k.j(u7Var, composerD, i5).getForm().getFormTitleText();
            long formTitleText2 = pk0.k.j(u7Var, composerD, i5).getForm().getFormTitleText();
            int i6 = i3;
            final String str2 = title;
            he heVarH = q9Var.h(pk0.k.j(u7Var, composerD, i5).getForm().getFormInputText(), pk0.k.j(u7Var, composerD, i5).getForm().getFormInputText(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, (o2) null, pk0.k.j(u7Var, composerD, i5).getForm().getFormInputBorderActive(), pk0.k.j(u7Var, composerD, i5).getForm().getFormInputBorder(), 0L, pk0.k.j(u7Var, composerD, i5).getForm().getFormInputBorderError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, formTitleText2, formTitleText, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, 0, 0, 3072, 2122295292, 4095);
            boolean z2 = validationError != null;
            boolean zChanged3 = composerD.changed(o1Var) | composerD.R(textInput) | ((i6 & 7168) == 2048);
            Object objO3 = composerD.O();
            if (zChanged3 || objO3 == Composer.a.a()) {
                objO3 = new Function1() { // from class: gk0.u
                    public final Object invoke(Object obj) {
                        return a0.j(o1Var, textInput, function0, (t0) obj);
                    }
                };
                composerD.I(objO3);
            }
            validationError2 = validationError;
            x9.g(t0Var, (Function1) objO3, modifierF, false, false, (z2) null, s1.v.e(514294008, true, new Function2() { // from class: gk0.v
                public final Object invoke(Object obj, Object obj2) {
                    return a0.k(str2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), s1.v.e(-522822569, true, new Function2() { // from class: gk0.w
                public final Object invoke(Object obj, Object obj2) {
                    return a0.l(textInput, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), (Function2) null, (Function2) null, s1.v.e(-139335161, true, new Function2() { // from class: gk0.x
                public final Object invoke(Object obj, Object obj2) {
                    return a0.m(textInput, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), (Function2) null, s1.v.e(2081398981, true, new Function2() { // from class: gk0.y
                public final Object invoke(Object obj, Object obj2) {
                    return a0.n(validationError2, textInput, o1Var, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), z2, (e1) null, n2VarC, (m2) null, z, 0, 0, (e0.m) null, (x1) null, heVarH, composerD, 14155776, 390, 0, 4016952);
            composer2 = composerD;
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
            d3VarF.a(new Function2() { // from class: gk0.z
                public final Object invoke(Object obj, Object obj2) {
                    return a0.o(modifier3, textInput, validationError2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(o1 o1Var, Input.TextInput textInput, Function0 function0, t0 t0Var) {
        t0 t0Var2;
        t0 t0Var3;
        Intrinsics.checkNotNullParameter(t0Var, "value");
        Integer maximumCharacterCount = textInput.getMaximumCharacterCount();
        if (maximumCharacterCount != null) {
            String strSubstring = t0Var.m().substring(0, RangesKt.coerceAtMost(maximumCharacterCount.intValue(), t0Var.m().length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            t0Var2 = t0Var;
            t0 t0VarI = t0.i(t0Var2, strSubstring, 0L, (x2) null, 6, (Object) null);
            if (t0VarI != null) {
                t0Var3 = t0VarI;
            }
            o1Var.setValue(t0Var3);
            function0.invoke();
            return Unit.INSTANCE;
        }
        t0Var2 = t0Var;
        t0Var3 = t0Var2;
        o1Var.setValue(t0Var3);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(514294008, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormTextInput.<anonymous> (FormTextInput.kt:79)");
            }
            af.g(str, (Modifier) null, 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 262142);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Input.TextInput textInput, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-522822569, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormTextInput.<anonymous> (FormTextInput.kt:81)");
            }
            String placeholder = textInput.getPlaceholder();
            if (placeholder == null) {
                composer.v(-1855712486);
                composer.t();
            } else {
                composer.v(-1855712485);
                af.g(placeholder, (Modifier) null, 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 262142);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Input.TextInput textInput, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-139335161, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormTextInput.<anonymous> (FormTextInput.kt:82)");
            }
            String prefixText = textInput.getPrefixText();
            if (prefixText == null) {
                composer.v(-1995349110);
                composer.t();
            } else {
                composer.v(-1995349109);
                af.g(prefixText, (Modifier) null, 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 262142);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:31:0x013a  */
    public static final Unit n(Input.ValidationError validationError, Input.TextInput textInput, o1 o1Var, Composer composer, int i) throws NoWhenBranchMatchedException {
        long jZ;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2081398981, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormTextInput.<anonymous> (FormTextInput.kt:95)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.h(), y1.e.a.l(), composer, 6);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierH);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            String strA = hk0.a.a(validationError, (Context) composer.p(AndroidCompositionLocals_androidKt.g()));
            if (strA == null) {
                strA = "";
            }
            i0 i0VarL = null;
            af.g(strA, e3.c(f3Var, aVar, 1.0f, false, 2, (Object) null), 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 262140);
            Integer maximumCharacterCount = textInput.getMaximumCharacterCount();
            if (maximumCharacterCount != null) {
                if (((double) ((t0) o1Var.getValue()).m().length()) / ((double) maximumCharacterCount.intValue()) < 0.8d) {
                    maximumCharacterCount = null;
                }
            } else {
                maximumCharacterCount = null;
            }
            if (maximumCharacterCount == null) {
                composer.v(-13306596);
                composer.t();
            } else {
                composer.v(-13306595);
                String strB = b3.h.b(kj0.h.V, new Object[]{Integer.valueOf(((t0) o1Var.getValue()).m().length()), Integer.valueOf(maximumCharacterCount.intValue())}, composer, 0);
                int iB = r3.j.b.b();
                u7 u7Var = u7.a;
                int i2 = u7.b;
                z2 z2VarW = u7Var.e(composer, i2).w();
                if (validationError == null) {
                    composer.v(50308679);
                    composer.t();
                } else {
                    composer.v(50308680);
                    long jQ = u7Var.a(composer, i2).q();
                    composer.t();
                    i0VarL = i0.l(jQ);
                }
                if (i0VarL == null) {
                    composer.v(1525646791);
                    jZ = pk0.k.j(u7Var, composer, i2).getForm().getFormInputFooterLabel();
                    composer.t();
                } else {
                    composer.v(1525643071);
                    composer.t();
                    jZ = i0VarL.z();
                }
                af.g(strB, (Modifier) null, jZ, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iB), 0L, 0, false, 0, 0, (Function1) null, z2VarW, composer, 0, 0, 130042);
                composer.t();
            }
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Modifier modifier, Input.TextInput textInput, Input.ValidationError validationError, Function0 function0, int i, int i2, Composer composer, int i3) {
        h(modifier, textInput, validationError, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final int p(Input.TextInput.TextKeyboardType textKeyboardType) throws NoWhenBranchMatchedException {
        switch (textKeyboardType == null ? -1 : a.b[textKeyboardType.ordinal()]) {
            case -1:
            case 1:
                return l3.a0.b.h();
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 2:
                return l3.a0.b.a();
            case 3:
                return l3.a0.b.b();
            case 4:
                return l3.a0.b.j();
            case 5:
                return l3.a0.b.d();
            case 6:
                return l3.a0.b.g();
            case 7:
                return l3.a0.b.h();
            case 8:
                return l3.a0.b.c();
            case Order.State.DeliveryFailed /* 9 */:
                return l3.a0.b.b();
            case Order.State.SubmissionFailed /* 10 */:
                return l3.a0.b.h();
            case Order.State.PaymentFailed /* 11 */:
                return l3.a0.b.h();
        }
    }
}
