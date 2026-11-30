package gk0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import g1.u7;
import java.util.List;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.o1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\u0010\u0010\b\u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$OptionPickerInput;", "optionPickerInput", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "", "c", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$OptionPickerInput;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Landroidx/compose/runtime/Composer;I)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "selectedItem", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormOptionPickerInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormOptionPickerInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormOptionPickerInputKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,33:1\n1282#2,6:34\n1282#2,6:40\n85#3:46\n117#3,2:47\n*S KotlinDebug\n*F\n+ 1 FormOptionPickerInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormOptionPickerInputKt\n*L\n17#1:34,6\n25#1:40,6\n17#1:46\n17#1:47,2\n*E\n"})
public final class h {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(final Input.OptionPickerInput optionPickerInput, Input.ValidationError validationError, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Input.ValidationError validationError2;
        Intrinsics.checkNotNullParameter(optionPickerInput, "optionPickerInput");
        Composer composerD = composer.D(1456354193);
        if ((i & 6) == 0) {
            i2 = (composerD.R(optionPickerInput) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(validationError) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1456354193, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormOptionPickerInput (FormOptionPickerInput.kt:15)");
            }
            boolean zChanged = composerD.changed(optionPickerInput.getId());
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = d0.i(optionPickerInput.getValue(), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            optionPickerInput.setValue(d(o1Var));
            List optionItems = optionPickerInput.getOptionItems();
            OptionItem.TypedOptionItem.TitleOptionItem titleOptionItemD = d(o1Var);
            i2.d dVarI = pk0.k.k(u7.a, composerD, u7.b).i(composerD, 0);
            boolean zChanged2 = composerD.changed(o1Var);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: gk0.f
                    public final Object invoke(Object obj) {
                        return h.f(o1Var, (OptionItem.TypedOptionItem.TitleOptionItem) obj);
                    }
                };
                composerD.I(objO2);
            }
            validationError2 = validationError;
            n.f(optionItems, titleOptionItemD, validationError2, dVarI, (Function1) objO2, composerD, (i2 << 3) & 896, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            validationError2 = validationError;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gk0.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.g(optionPickerInput, validationError2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final OptionItem.TypedOptionItem.TitleOptionItem d(o1<OptionItem.TypedOptionItem.TitleOptionItem> o1Var) {
        return (OptionItem.TypedOptionItem.TitleOptionItem) o1Var.getValue();
    }

    private static final void e(o1<OptionItem.TypedOptionItem.TitleOptionItem> o1Var, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) {
        o1Var.setValue(titleOptionItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f(o1 o1Var, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(titleOptionItem, "it");
        boolean zAreEqual = Intrinsics.areEqual(d(o1Var), titleOptionItem);
        if (zAreEqual) {
            titleOptionItem = null;
        } else if (zAreEqual) {
            throw new NoWhenBranchMatchedException();
        }
        e(o1Var, titleOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g(Input.OptionPickerInput optionPickerInput, Input.ValidationError validationError, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        c(optionPickerInput, validationError, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
