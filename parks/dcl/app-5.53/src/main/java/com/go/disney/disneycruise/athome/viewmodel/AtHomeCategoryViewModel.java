package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: AtHomeCategoryViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeCategoryViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "onActionEvent", "", "actionEvent", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeCategoryViewModel extends ViewModel {
    public static final int $stable = 0;

    @Inject
    public AtHomeCategoryViewModel() {
    }

    public final void onActionEvent(ActionEvent actionEvent) {
        if (actionEvent != null) {
            ActionEvent.ActionType.Companion companion = ActionEvent.ActionType.INSTANCE;
            actionEvent.getActionType();
        }
    }
}
