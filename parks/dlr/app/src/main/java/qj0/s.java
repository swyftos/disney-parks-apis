package qj0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.w3;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "input", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "Lkotlin/Function0;", "", "onInputChanged", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class s {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    public static final void b(@NotNull final Input input, @Nullable Input.ValidationError validationError, @NotNull Function0<Unit> function0, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Input.ValidationError validationError2;
        final Function0<Unit> function1;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(function0, "onInputChanged");
        n1.m mVarA = mVar.A(496635660);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(input) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(validationError) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function0) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(496635660, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormSingleInput (FormSingleInput.kt:10)");
            }
            if (input instanceof Input.DatePickerInput) {
                mVarA.s(525505045);
                e.g((Input.DatePickerInput) input, validationError, mVarA, i2 & 126);
                mVarA.q();
            } else if (input instanceof Input.OptionPickerInput) {
                mVarA.s(525508639);
                h.c((Input.OptionPickerInput) input, validationError, mVarA, i2 & 126);
                mVarA.q();
            } else {
                if (input instanceof Input.SelectInput) {
                    mVarA.s(525512339);
                    q.c((Input.SelectInput) input, validationError, mVarA, i2 & 126);
                    mVarA.q();
                } else {
                    if (!(input instanceof Input.TextInput)) {
                        mVarA.s(525503827);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(525515632);
                    validationError2 = validationError;
                    function1 = function0;
                    a0.h(null, (Input.TextInput) input, validationError2, function1, mVarA, (i2 << 3) & 8176, 1);
                    mVarA.q();
                }
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
            validationError2 = validationError;
            function1 = function0;
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            validationError2 = validationError;
            function1 = function0;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qj0.r
                public final Object invoke(Object obj, Object obj2) {
                    return s.c(input, validationError2, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit c(Input input, Input.ValidationError validationError, Function0 function0, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        b(input, validationError, function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
