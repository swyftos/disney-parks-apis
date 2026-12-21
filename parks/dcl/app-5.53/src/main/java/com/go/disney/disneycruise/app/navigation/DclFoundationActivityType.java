package com.go.disney.disneycruise.app.navigation;

import androidx.fragment.app.Fragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclFoundationActivityType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/app/navigation/DclFoundationActivityType;", "", "stepToTheRight", "", "fragment", "Landroidx/fragment/app/Fragment;", "selectTabById", "tabValue", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "navButtonTapped", "", "isClearingBackStack", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DclFoundationActivityType {
    boolean isClearingBackStack();

    void selectTabById(TabValue tabValue, boolean navButtonTapped);

    void stepToTheRight(Fragment fragment);

    static /* synthetic */ void selectTabById$default(DclFoundationActivityType dclFoundationActivityType, TabValue tabValue, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectTabById");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        dclFoundationActivityType.selectTabById(tabValue, z);
    }
}
