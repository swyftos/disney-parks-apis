package qj0;

import android.content.Context;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b1.o2;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import g3.d0;
import g3.g0;
import i1.ca;
import i1.jg;
import i1.nf;
import i1.v9;
import i1.z7;
import j3.e3;
import j3.f3;
import j3.g3;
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
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import n3.e0;
import o3.e1;
import o3.l0;
import o3.t0;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.m2;
import p0.n2;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;", "textInput", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "Lkotlin/Function0;", "", "onInputChanged", "h", "(Landroidx/compose/ui/e;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "keyboardType", "Lo3/a0;", "p", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;)I", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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

    public static final void h(@Nullable androidx.compose.ui.e eVar, @NotNull final Input.TextInput textInput, @Nullable Input.ValidationError validationError, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        String title;
        final String strB;
        final Input.ValidationError validationError2 = validationError;
        Intrinsics.checkNotNullParameter(textInput, "textInput");
        Intrinsics.checkNotNullParameter(function0, "onInputChanged");
        n1.m mVarA = mVar.A(-558141602);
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
            i3 |= mVarA.P(textInput) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(validationError2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function0) ? NewHope.SENDB_BYTES : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-558141602, i3, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormTextInput (FormTextInput.kt:38)");
            }
            boolean zChanged = mVarA.changed(textInput.getId());
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                String value = textInput.getValue();
                if (value == null) {
                    value = "";
                }
                String str = value;
                String value2 = textInput.getValue();
                objN = j4.i(new t0(str, f3.a(value2 != null ? value2.length() : 0), (e3) null, 4, (DefaultConstructorMarker) null), (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            textInput.setValue(((t0) b2Var.getValue()).m());
            Input.TextInput.TextInputType textInputType = textInput.getTextInputType();
            boolean z = (textInputType != null ? a.a[textInputType.ordinal()] : -1) != 1;
            Boolean required = textInput.getRequired();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(required, bool)) {
                mVarA.s(496855244);
                title = e3.h.b(ui0.h.e0, new Object[]{textInput.getLabel().getTitle()}, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(496858851);
                mVarA.q();
                title = textInput.getLabel().getTitle();
            }
            if (Intrinsics.areEqual(textInput.getRequired(), bool)) {
                mVarA.s(496862373);
                strB = e3.h.b(ui0.h.l0, new Object[]{textInput.getLabel().getTitle()}, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(496866332);
                strB = e3.h.b(ui0.h.k0, new Object[]{textInput.getLabel().getTitle()}, mVarA, 0);
                mVarA.q();
            }
            androidx.compose.ui.e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
            boolean zChanged2 = mVarA.changed(strB);
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: qj0.t
                    public final Object invoke(Object obj) {
                        return a0.i(strB, (g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarF = g3.u.f(eVarH, false, (Function1) objN2, 1, (Object) null);
            t0 t0Var = (t0) b2Var.getValue();
            n2 n2VarC = n2.c(n2.g.a(), 0, (Boolean) null, p(textInput.getKeyboardType()), 0, (l0) null, (Boolean) null, (q3.e) null, 123, (Object) null);
            androidx.compose.ui.e eVar5 = eVar4;
            v9 v9Var = v9.a;
            z7 z7Var = z7.a;
            int i5 = z7.b;
            long formTitleText = zj0.k.j(z7Var, mVarA, i5).getForm().getFormTitleText();
            long formTitleText2 = zj0.k.j(z7Var, mVarA, i5).getForm().getFormTitleText();
            int i6 = i3;
            final String str2 = title;
            nf nfVarH = v9Var.h(zj0.k.j(z7Var, mVarA, i5).getForm().getFormInputText(), zj0.k.j(z7Var, mVarA, i5).getForm().getFormInputText(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, (o2) null, zj0.k.j(z7Var, mVarA, i5).getForm().getFormInputBorderActive(), zj0.k.j(z7Var, mVarA, i5).getForm().getFormInputBorder(), 0L, zj0.k.j(z7Var, mVarA, i5).getForm().getFormInputBorderError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, formTitleText2, formTitleText, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, 0, 0, 3072, 2122295292, 4095);
            boolean z2 = validationError != null;
            boolean zChanged3 = mVarA.changed(b2Var) | mVarA.P(textInput) | ((i6 & 7168) == 2048);
            Object objN3 = mVarA.N();
            if (zChanged3 || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: qj0.u
                    public final Object invoke(Object obj) {
                        return a0.j(b2Var, textInput, function0, (t0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            validationError2 = validationError;
            ca.g(t0Var, (Function1) objN3, eVarF, false, false, (g3) null, v1.v.e(514294008, true, new Function2() { // from class: qj0.v
                public final Object invoke(Object obj, Object obj2) {
                    return a0.k(str2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v1.v.e(-522822569, true, new Function2() { // from class: qj0.w
                public final Object invoke(Object obj, Object obj2) {
                    return a0.l(textInput, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (Function2) null, (Function2) null, v1.v.e(-139335161, true, new Function2() { // from class: qj0.x
                public final Object invoke(Object obj, Object obj2) {
                    return a0.m(textInput, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (Function2) null, v1.v.e(2081398981, true, new Function2() { // from class: qj0.y
                public final Object invoke(Object obj, Object obj2) {
                    return a0.n(validationError2, textInput, b2Var, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), z2, (e1) null, n2VarC, (m2) null, z, 0, 0, (f0.m) null, (x1) null, nfVarH, mVarA, 14155776, 390, 0, 4016952);
            mVar2 = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar5;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qj0.z
                public final Object invoke(Object obj, Object obj2) {
                    return a0.o(eVar3, textInput, validationError2, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(b2 b2Var, Input.TextInput textInput, Function0 function0, t0 t0Var) {
        t0 t0Var2;
        t0 t0Var3;
        Intrinsics.checkNotNullParameter(t0Var, "value");
        Integer maximumCharacterCount = textInput.getMaximumCharacterCount();
        if (maximumCharacterCount != null) {
            String strSubstring = t0Var.m().substring(0, RangesKt.coerceAtMost(maximumCharacterCount.intValue(), t0Var.m().length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            t0Var2 = t0Var;
            t0 t0VarI = t0.i(t0Var2, strSubstring, 0L, (e3) null, 6, (Object) null);
            if (t0VarI != null) {
                t0Var3 = t0VarI;
            }
            b2Var.setValue(t0Var3);
            function0.invoke();
            return Unit.INSTANCE;
        }
        t0Var2 = t0Var;
        t0Var3 = t0Var2;
        b2Var.setValue(t0Var3);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(514294008, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormTextInput.<anonymous> (FormTextInput.kt:79)");
            }
            jg.j(str, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262142);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Input.TextInput textInput, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-522822569, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormTextInput.<anonymous> (FormTextInput.kt:81)");
            }
            String placeholder = textInput.getPlaceholder();
            if (placeholder == null) {
                mVar.s(-1855712486);
                mVar.q();
            } else {
                mVar.s(-1855712485);
                jg.j(placeholder, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262142);
                mVar.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Input.TextInput textInput, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-139335161, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormTextInput.<anonymous> (FormTextInput.kt:82)");
            }
            String prefixText = textInput.getPrefixText();
            if (prefixText == null) {
                mVar.s(-1995349110);
                mVar.q();
            } else {
                mVar.s(-1995349109);
                jg.j(prefixText, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262142);
                mVar.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:31:0x013a  */
    public static final Unit n(Input.ValidationError validationError, Input.TextInput textInput, b2 b2Var, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        long jA;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2081398981, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormTextInput.<anonymous> (FormTextInput.kt:95)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.h(), b2.e.a.l(), mVar, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarH);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            String strA = rj0.a.a(validationError, (Context) mVar.l(AndroidCompositionLocals_androidKt.g()));
            if (strA == null) {
                strA = "";
            }
            androidx.compose.ui.graphics.i0 i0VarM = null;
            jg.j(strA, androidx.compose.foundation.layout.f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), 0L, (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262140);
            Integer maximumCharacterCount = textInput.getMaximumCharacterCount();
            if (maximumCharacterCount != null) {
                if (((double) ((t0) b2Var.getValue()).m().length()) / ((double) maximumCharacterCount.intValue()) < 0.8d) {
                    maximumCharacterCount = null;
                }
            } else {
                maximumCharacterCount = null;
            }
            if (maximumCharacterCount == null) {
                mVar.s(-13306596);
                mVar.q();
            } else {
                mVar.s(-13306595);
                String strB = e3.h.b(ui0.h.V, new Object[]{Integer.valueOf(((t0) b2Var.getValue()).m().length()), Integer.valueOf(maximumCharacterCount.intValue())}, mVar, 0);
                int iB = u3.j.b.b();
                z7 z7Var = z7.a;
                int i2 = z7.b;
                g3 g3VarY = z7Var.e(mVar, i2).y();
                if (validationError == null) {
                    mVar.s(50308679);
                    mVar.q();
                } else {
                    mVar.s(50308680);
                    long jT = z7Var.a(mVar, i2).t();
                    mVar.q();
                    i0VarM = androidx.compose.ui.graphics.i0.m(jT);
                }
                if (i0VarM == null) {
                    mVar.s(1525646791);
                    jA = zj0.k.j(z7Var, mVar, i2).getForm().getFormInputFooterLabel();
                    mVar.q();
                } else {
                    mVar.s(1525643071);
                    mVar.q();
                    jA = i0VarM.A();
                }
                jg.j(strB, (androidx.compose.ui.e) null, jA, (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iB), 0L, 0, false, 0, 0, (Function1) null, g3VarY, mVar, 0, 0, 130042);
                mVar.q();
            }
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(androidx.compose.ui.e eVar, Input.TextInput textInput, Input.ValidationError validationError, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        h(eVar, textInput, validationError, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final int p(Input.TextInput.TextKeyboardType textKeyboardType) throws NoWhenBranchMatchedException {
        switch (textKeyboardType == null ? -1 : a.b[textKeyboardType.ordinal()]) {
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
            case 1:
                return o3.a0.b.h();
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 2:
                return o3.a0.b.a();
            case 3:
                return o3.a0.b.b();
            case 4:
                return o3.a0.b.j();
            case 5:
                return o3.a0.b.d();
            case 6:
                return o3.a0.b.g();
            case 7:
                return o3.a0.b.h();
            case 8:
                return o3.a0.b.c();
            case 9:
                return o3.a0.b.b();
            case 10:
                return o3.a0.b.h();
            case 11:
                return o3.a0.b.h();
        }
    }
}
