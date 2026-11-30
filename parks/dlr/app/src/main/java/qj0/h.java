package qj0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import i1.z7;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\u0010\u0010\b\u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$OptionPickerInput;", "optionPickerInput", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "", "c", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$OptionPickerInput;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Ln1/m;I)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "selectedItem", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormOptionPickerInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormOptionPickerInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormOptionPickerInputKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,33:1\n1282#2,6:34\n1282#2,6:40\n85#3:46\n117#3,2:47\n*S KotlinDebug\n*F\n+ 1 FormOptionPickerInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormOptionPickerInputKt\n*L\n17#1:34,6\n25#1:40,6\n17#1:46\n17#1:47,2\n*E\n"})
public final class h {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(@NotNull final Input.OptionPickerInput optionPickerInput, @Nullable Input.ValidationError validationError, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Input.ValidationError validationError2;
        Intrinsics.checkNotNullParameter(optionPickerInput, "optionPickerInput");
        n1.m mVarA = mVar.A(1456354193);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(optionPickerInput) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(validationError) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1456354193, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormOptionPickerInput (FormOptionPickerInput.kt:15)");
            }
            boolean zChanged = mVarA.changed(optionPickerInput.getId());
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = j4.i(optionPickerInput.getValue(), (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            optionPickerInput.setValue(d(b2Var));
            List optionItems = optionPickerInput.getOptionItems();
            OptionItem.TypedOptionItem.TitleOptionItem titleOptionItemD = d(b2Var);
            l2.d dVarI = zj0.k.k(z7.a, mVarA, z7.b).i(mVarA, 0);
            boolean zChanged2 = mVarA.changed(b2Var);
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: qj0.f
                    public final Object invoke(Object obj) {
                        return h.f(b2Var, (OptionItem.TypedOptionItem.TitleOptionItem) obj);
                    }
                };
                mVarA.G(objN2);
            }
            validationError2 = validationError;
            n.f(optionItems, titleOptionItemD, validationError2, dVarI, (Function1) objN2, mVarA, (i2 << 3) & 896, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            validationError2 = validationError;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qj0.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.g(optionPickerInput, validationError2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final OptionItem.TypedOptionItem.TitleOptionItem d(b2<OptionItem.TypedOptionItem.TitleOptionItem> b2Var) {
        return (OptionItem.TypedOptionItem.TitleOptionItem) b2Var.getValue();
    }

    private static final void e(b2<OptionItem.TypedOptionItem.TitleOptionItem> b2Var, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) {
        b2Var.setValue(titleOptionItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f(b2 b2Var, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(titleOptionItem, "it");
        boolean zAreEqual = Intrinsics.areEqual(d(b2Var), titleOptionItem);
        if (zAreEqual) {
            titleOptionItem = null;
        } else if (zAreEqual) {
            throw new NoWhenBranchMatchedException();
        }
        e(b2Var, titleOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g(Input.OptionPickerInput optionPickerInput, Input.ValidationError validationError, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        c(optionPickerInput, validationError, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
