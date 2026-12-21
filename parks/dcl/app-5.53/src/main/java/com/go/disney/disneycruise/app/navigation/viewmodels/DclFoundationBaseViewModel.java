package com.go.disney.disneycruise.app.navigation.viewmodels;

import android.view.MenuItem;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import com.go.disney.disneycruise.util.badge.BadgeModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclFoundationBaseViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/app/navigation/viewmodels/DclFoundationBaseViewModel;", "Landroidx/lifecycle/ViewModel;", "badgeHelper", "Lcom/go/disney/disneycruise/util/badge/BadgeHelper;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/util/badge/BadgeHelper;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "currentItem", "Landroidx/lifecycle/MutableLiveData;", "Landroid/view/MenuItem;", "getCurrentItem", "()Landroidx/lifecycle/MutableLiveData;", "setCurrentItem", "(Landroidx/lifecycle/MutableLiveData;)V", "badgeHelperListener", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/util/badge/BadgeModel;", "getBadgeHelperListener", "()Landroidx/lifecycle/LiveData;", "recordHandledException", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class DclFoundationBaseViewModel extends ViewModel {
    private final AppMetricsHelper appMetricsHelper;
    private final LiveData<BadgeModel> badgeHelperListener;
    public MutableLiveData<MenuItem> currentItem;

    @Inject
    public DclFoundationBaseViewModel(BadgeHelper badgeHelper, AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(badgeHelper, "badgeHelper");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
        this.badgeHelperListener = badgeHelper.getBadgeListener();
        setCurrentItem(new MutableLiveData<>());
    }

    public final MutableLiveData<MenuItem> getCurrentItem() {
        MutableLiveData<MenuItem> mutableLiveData = this.currentItem;
        if (mutableLiveData != null) {
            return mutableLiveData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentItem");
        return null;
    }

    public final void setCurrentItem(MutableLiveData<MenuItem> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.currentItem = mutableLiveData;
    }

    public final LiveData<BadgeModel> getBadgeHelperListener() {
        return this.badgeHelperListener;
    }

    public final void recordHandledException(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.appMetricsHelper.recordHandledException(exception);
    }
}
