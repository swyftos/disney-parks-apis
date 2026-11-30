package com.disney.wdpro.smed_ui.ui.fragment;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/fragment/TCViewModel;", "Landroidx/lifecycle/ViewModel;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "_tcDialogState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/smed_ui/ui/fragment/TCFragmentState;", "tcDialogState", "Landroidx/lifecycle/LiveData;", "getTcDialogState", "()Landroidx/lifecycle/LiveData;", "changeState", "", "state", "getTCTitle", "", "getTCContent", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class TCViewModel extends ViewModel {
    private final MutableLiveData _tcDialogState;
    private final ACPUtils acpUtils;

    @Inject
    public TCViewModel(ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.acpUtils = acpUtils;
        this._tcDialogState = new MutableLiveData(TCFragmentState.Dismiss);
    }

    public final void changeState(TCFragmentState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._tcDialogState.setValue(state);
    }

    public final String getTCContent() {
        return this.acpUtils.getHarmonyTermAndCondition().getLuckyDrawTC();
    }

    public final String getTCTitle() {
        return this.acpUtils.getHarmonyTermAndCondition().getLuckyDrawTCTitle();
    }

    public final LiveData getTcDialogState() {
        return this._tcDialogState;
    }
}
