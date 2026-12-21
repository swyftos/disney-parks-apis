package com.go.disney.disneycruise.actionsheet.viewmodels;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionSheetViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u000fJ\u0006\u0010\u001c\u001a\u00020\u0013R'\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/viewmodels/ActionSheetViewModel;", "Landroidx/lifecycle/ViewModel;", OnBoardMetricsAnalyticsConstants.ITEMS, "Ljava/util/ArrayList;", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "actionItems", "Landroidx/lifecycle/MutableLiveData;", "getActionItems", "()Landroidx/lifecycle/MutableLiveData;", "selectedActionItem", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "Lkotlin/Pair;", "", "getSelectedActionItem", "()Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "actionSheetClosed", "", "getActionSheetClosed", "value", "", "executeDelayedClose", "getExecuteDelayedClose", "()Z", "selectActionItem", "position", "closeActionSheet", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ActionSheetViewModel extends ViewModel {
    private final MutableLiveData<ArrayList<ActionItem>> actionItems;
    private final SingleLiveEvent<Unit> actionSheetClosed;
    private boolean executeDelayedClose;
    private final SingleLiveEvent<Pair<Integer, ActionItem>> selectedActionItem;

    public ActionSheetViewModel(ArrayList<ActionItem> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, OnBoardMetricsAnalyticsConstants.ITEMS);
        MutableLiveData<ArrayList<ActionItem>> mutableLiveData = new MutableLiveData<>();
        this.actionItems = mutableLiveData;
        this.selectedActionItem = new SingleLiveEvent<>();
        this.actionSheetClosed = new SingleLiveEvent<>();
        mutableLiveData.setValue(arrayList);
    }

    public final MutableLiveData<ArrayList<ActionItem>> getActionItems() {
        return this.actionItems;
    }

    public final SingleLiveEvent<Pair<Integer, ActionItem>> getSelectedActionItem() {
        return this.selectedActionItem;
    }

    public final SingleLiveEvent<Unit> getActionSheetClosed() {
        return this.actionSheetClosed;
    }

    public final boolean getExecuteDelayedClose() {
        return this.executeDelayedClose;
    }

    public final void selectActionItem(int position) {
        ArrayList arrayList;
        if (this.selectedActionItem.getValue() != null || (arrayList = (ArrayList) this.actionItems.getValue()) == null) {
            return;
        }
        this.executeDelayedClose = true;
        Object obj = arrayList.get(position);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        closeActionSheet();
        this.selectedActionItem.setValue(new Pair(Integer.valueOf(position), (ActionItem) obj));
    }

    public final void closeActionSheet() {
        this.executeDelayedClose = false;
        this.actionSheetClosed.call();
    }
}
