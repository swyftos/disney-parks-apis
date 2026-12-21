package com.go.disney.disneycruise.athome.model.more;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaRM;
import com.go.disney.disneycruise.common.adapter.ListItemCtaRM;
import com.go.disney.disneycruise.more.data.MoreDataManager;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeMoreViewModelDataManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/more/AtHomeMoreViewModelDataManager;", "Lcom/go/disney/disneycruise/more/data/MoreDataManager;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "<init>", "(Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;)V", "getFeaturedSection", "", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaRM;", "getListItemsCta", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaRM;", "getListItems", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeMoreViewModelDataManager implements MoreDataManager {
    public static final int $stable = 8;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private final AuthenticationManager authenticationManager;
    private final ResourceProvider resourceProvider;

    @Override // com.go.disney.disneycruise.more.data.MoreDataManager
    public /* bridge */ /* synthetic */ String buildRoutingUrl(String str) {
        return super.buildRoutingUrl(str);
    }

    @Override // com.go.disney.disneycruise.more.data.MoreDataManager
    public /* bridge */ /* synthetic */ String generateContextDescription(String str, int i, int i2, ResourceProvider resourceProvider) {
        return super.generateContextDescription(str, i, i2, resourceProvider);
    }

    @Override // com.go.disney.disneycruise.more.data.MoreDataManager
    public /* bridge */ /* synthetic */ List generateListRecyclerView(List list, List list2, ResourceProvider resourceProvider) {
        return super.generateListRecyclerView(list, list2, resourceProvider);
    }

    @Inject
    public AtHomeMoreViewModelDataManager(AtHomeConfigPreference atHomeConfigPreference, ResourceProvider resourceProvider, AuthenticationManager authenticationManager, AtHomeGuestData atHomeGuestData) {
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.resourceProvider = resourceProvider;
        this.authenticationManager = authenticationManager;
        this.atHomeGuestData = atHomeGuestData;
    }

    private final List<FeaturedListItemCtaRM> getFeaturedSection() {
        ArrayList arrayList = new ArrayList();
        if (this.atHomeConfigPreference.isOnboardGiftFeatureEnabled()) {
            arrayList.add(new FeaturedListItemCtaRM("\ue01d", ResourceProvider.getString$default(this.resourceProvider, R$string.more_screen_featured_list_item_shop_onboard_gifts, null, 2, null), buildRoutingUrl("more/onboard_gifts"), null, null, null, 56, null));
        }
        arrayList.add(new FeaturedListItemCtaRM("\ue301", ResourceProvider.getString$default(this.resourceProvider, R$string.more_screen_featured_list_item_add_reservation, null, 2, null), buildRoutingUrl("more/add_reservation"), null, null, null, 56, null));
        if (this.atHomeConfigPreference.isMagicBandFeatureEnabled()) {
            arrayList.add(new FeaturedListItemCtaRM("\ue104", ResourceProvider.getString$default(this.resourceProvider, R$string.more_screen_list_item_magic_band, null, 2, null), buildRoutingUrl("magic-bands/halfstack"), null, null, null, 56, null));
        }
        return arrayList;
    }

    private final List<ListItemCtaRM> getListItemsCta() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ListItemCtaRM("\ue101", ResourceProvider.getString$default(this.resourceProvider, R$string.more_screen_list_item_my_account, null, 2, null), buildRoutingUrl("more/myAccountProfile"), null, null, null, null, null, null, false, null, null, null, null, 16376, null));
        arrayList.add(new ListItemCtaRM("\ue33a", ResourceProvider.getString$default(this.resourceProvider, R$string.more_screen_list_item_help, null, 2, null), buildRoutingUrl("more/help"), null, null, null, null, null, null, false, null, null, null, null, 16376, null));
        arrayList.add(new ListItemCtaRM("\ue384", ResourceProvider.getString$default(this.resourceProvider, R$string.more_screen_list_item_privacy_legal, null, 2, null), buildRoutingUrl("more/privacy_legal"), null, null, null, null, null, null, false, null, null, null, null, 16376, null));
        if (this.atHomeConfigPreference.isVideoPreferenceCenterEnabled() && this.authenticationManager.isUserAuthenticated() && this.atHomeGuestData.getUserData() != null) {
            UserData userData = this.atHomeGuestData.getUserData();
            if (userData != null ? Intrinsics.areEqual(Boolean.TRUE, userData.isAdult()) : false) {
                arrayList.add(new ListItemCtaRM("\ue086", ResourceProvider.getString$default(this.resourceProvider, R$string.more_screen_list_item_communication_preferences, null, 2, null), buildRoutingUrl("more/preference_center"), null, null, null, null, null, null, false, null, null, null, null, 16376, null));
            }
        }
        return arrayList;
    }

    @Override // com.go.disney.disneycruise.more.data.MoreDataManager
    public List<RecyclerViewType> getListItems() {
        return generateListRecyclerView(getListItemsCta(), getFeaturedSection(), this.resourceProvider);
    }
}
