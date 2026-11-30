package gk0;

import androidx.compose.runtime.Composer;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.twobigears.audio360.AudioEngine;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "input", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "Lkotlin/Function0;", "", "onInputChanged", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class s {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    public static final void b(final Input input, Input.ValidationError validationError, Function0<Unit> function0, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Input.ValidationError validationError2;
        final Function0<Unit> function1;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(function0, "onInputChanged");
        Composer composerD = composer.D(496635660);
        if ((i & 6) == 0) {
            i2 = (composerD.R(input) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(validationError) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function0) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(496635660, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormSingleInput (FormSingleInput.kt:10)");
            }
            if (input instanceof Input.DatePickerInput) {
                composerD.v(525505045);
                e.g((Input.DatePickerInput) input, validationError, composerD, i2 & 126);
                composerD.t();
            } else if (input instanceof Input.OptionPickerInput) {
                composerD.v(525508639);
                h.c((Input.OptionPickerInput) input, validationError, composerD, i2 & 126);
                composerD.t();
            } else {
                if (input instanceof Input.SelectInput) {
                    composerD.v(525512339);
                    q.c((Input.SelectInput) input, validationError, composerD, i2 & 126);
                    composerD.t();
                } else {
                    if (!(input instanceof Input.TextInput)) {
                        composerD.v(525503827);
                        composerD.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerD.v(525515632);
                    validationError2 = validationError;
                    function1 = function0;
                    a0.h(null, (Input.TextInput) input, validationError2, function1, composerD, (i2 << 3) & 8176, 1);
                    composerD.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }
            validationError2 = validationError;
            function1 = function0;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            validationError2 = validationError;
            function1 = function0;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gk0.r
                public final Object invoke(Object obj, Object obj2) {
                    return s.c(input, validationError2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit c(Input input, Input.ValidationError validationError, Function0 function0, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        b(input, validationError, function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
