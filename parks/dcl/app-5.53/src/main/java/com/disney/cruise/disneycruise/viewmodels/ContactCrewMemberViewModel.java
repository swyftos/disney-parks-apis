package com.disney.cruise.disneycruise.viewmodels;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.analytics.ContactCrewMemberAnalytics;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.halfstack.adapter.items.IconHalfStackItem;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactCrewMemberViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/ContactCrewMemberViewModel;", "Landroidx/lifecycle/ViewModel;", "navigationExecutor", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "contactCrewMemberAnalytics", "Lcom/disney/cruise/disneycruise/analytics/ContactCrewMemberAnalytics;", "<init>", "(Lcom/disney/wdpro/commons/navigation/NavigationExecutor;Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;Lcom/disney/cruise/disneycruise/analytics/ContactCrewMemberAnalytics;)V", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "kotlin.jvm.PlatformType", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "_dismissHalfStackDialog", "Landroidx/lifecycle/MutableLiveData;", "", "dismissHalfStackDialog", "Landroidx/lifecycle/LiveData;", "getDismissHalfStackDialog", "()Landroidx/lifecycle/LiveData;", "onItemClicked", "", "item", "", "handleItemClick", "iconHalfStackItem", "Lcom/go/disney/disneycruise/halfstack/adapter/items/IconHalfStackItem;", "trackNewRelicDeepLinkInvalid", Constants.BRAZE_WEBVIEW_URL_EXTRA, "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ContactCrewMemberViewModel extends ViewModel {
    private MutableLiveData<Boolean> _dismissHalfStackDialog;
    private final AppMetricsHelper appMetricsHelper;
    private final ContactCrewMemberAnalytics contactCrewMemberAnalytics;
    private final NavigationExecutor navigationExecutor;
    private final OnBoardDclRouter onBoardDclRouter;

    @Inject
    public ContactCrewMemberViewModel(NavigationExecutor navigationExecutor, OnBoardDclRouter onBoardDclRouter, ContactCrewMemberAnalytics contactCrewMemberAnalytics) {
        Intrinsics.checkNotNullParameter(navigationExecutor, "navigationExecutor");
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "onBoardDclRouter");
        Intrinsics.checkNotNullParameter(contactCrewMemberAnalytics, "contactCrewMemberAnalytics");
        this.navigationExecutor = navigationExecutor;
        this.onBoardDclRouter = onBoardDclRouter;
        this.contactCrewMemberAnalytics = contactCrewMemberAnalytics;
        this.appMetricsHelper = DclApplication.getInstance().getDclCommonsComponent().provideAppMetricsHelper();
        this._dismissHalfStackDialog = new MutableLiveData<>();
    }

    public final LiveData<Boolean> getDismissHalfStackDialog() {
        return this._dismissHalfStackDialog;
    }

    public final void onItemClicked(Object item) {
        if (item == null || !(item instanceof IconHalfStackItem)) {
            return;
        }
        IconHalfStackItem iconHalfStackItem = (IconHalfStackItem) item;
        String tag = iconHalfStackItem.getTag();
        if (Intrinsics.areEqual(tag, "CHAT_NOW")) {
            this.contactCrewMemberAnalytics.trackChatNowAction();
            handleItemClick(iconHalfStackItem);
        } else if (Intrinsics.areEqual(tag, "BOOK_APPOINTMENT")) {
            this.contactCrewMemberAnalytics.trackMakeAppointmentAction();
            handleItemClick(iconHalfStackItem);
        }
    }

    private final void handleItemClick(IconHalfStackItem iconHalfStackItem) {
        NavigationEntry<?> navigationEntry;
        this._dismissHalfStackDialog.setValue(Boolean.TRUE);
        if (iconHalfStackItem.getDeepLink() != null) {
            OnBoardDclRouter onBoardDclRouter = this.onBoardDclRouter;
            Uri uri = Uri.parse(iconHalfStackItem.getDeepLink());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            navigationEntry = onBoardDclRouter.getNavigationEntry(uri);
        } else {
            navigationEntry = null;
        }
        if (navigationEntry == null) {
            trackNewRelicDeepLinkInvalid(iconHalfStackItem.getDeepLink());
        }
        this.navigationExecutor.navigate(null, navigationEntry);
    }

    private final void trackNewRelicDeepLinkInvalid(String url) {
        HashMap map = new HashMap();
        if (url == null) {
            map.put("errorInfo", "");
        } else {
            map.put("errorInfo", url);
        }
        this.appMetricsHelper.recordCustomEvent("deepLinkEvent", "invalid.url", map);
    }
}
