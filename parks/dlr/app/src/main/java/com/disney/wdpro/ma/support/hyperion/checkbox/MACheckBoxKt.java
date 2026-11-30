package com.disney.wdpro.ma.support.hyperion.checkbox;

import com.disney.wdpro.ma.view_commons.state.MAToggledState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"setToggledState", "", "Lcom/disney/wdpro/ma/support/hyperion/checkbox/MACheckBox;", "toggledState", "Lcom/disney/wdpro/ma/view_commons/state/MAToggledState;", "ma-hyperion_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MACheckBoxKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setToggledState(@NotNull MACheckBox mACheckBox, @NotNull MAToggledState mAToggledState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mACheckBox, "<this>");
        Intrinsics.checkNotNullParameter(mAToggledState, "toggledState");
        mACheckBox.setClickable(false);
        if (Intrinsics.areEqual(mAToggledState, MAToggledState.Hidden.INSTANCE)) {
            mACheckBox.setVisibility(8);
            return;
        }
        if (mAToggledState instanceof MAToggledState.Disabled) {
            mACheckBox.setChecked(((MAToggledState.Disabled) mAToggledState).isSelected());
            mACheckBox.setEnabled(false);
        } else {
            if (!(mAToggledState instanceof MAToggledState.Enabled)) {
                throw new NoWhenBranchMatchedException();
            }
            mACheckBox.setChecked(((MAToggledState.Enabled) mAToggledState).isSelected());
            mACheckBox.setEnabled(true);
        }
    }
}
