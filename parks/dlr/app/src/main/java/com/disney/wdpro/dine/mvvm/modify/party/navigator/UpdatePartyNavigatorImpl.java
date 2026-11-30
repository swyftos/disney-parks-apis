package com.disney.wdpro.dine.mvvm.modify.party.navigator;

import android.app.Activity;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyFragment;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\t2\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/navigator/UpdatePartyNavigatorImpl;", "Lcom/disney/wdpro/dine/mvvm/modify/party/navigator/UpdatePartyNavigator;", "navigatorProvider", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "dineConfiguration", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;Lcom/disney/wdpro/dine/host/DineConfiguration;)V", "toAddNewGuest", "", "friends", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "dismiss", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdatePartyNavigatorImpl implements UpdatePartyNavigator {
    public static final int ADD_GUEST_REQUEST_CODE = 600;

    @NotNull
    public static final String UPDATE_DINING_ASSET_INTENT_EXTRA = "result_dining_asset";

    @NotNull
    public static final String UPDATE_PARTY_RESULT_INTENT_EXTRA = "result_dining_item";

    @NotNull
    private final DineConfiguration dineConfiguration;

    @NotNull
    private final NavigatorProvider navigatorProvider;

    @Inject
    public UpdatePartyNavigatorImpl(@NotNull NavigatorProvider navigatorProvider, @NotNull DineConfiguration dineConfiguration) {
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        this.navigatorProvider = navigatorProvider;
        this.dineConfiguration = dineConfiguration;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.party.navigator.UpdatePartyNavigator
    public void dismiss(@NotNull DiningItem diningItem) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            Activity activityH = navigator.h();
            Intent intent = new Intent();
            intent.putExtra(UPDATE_PARTY_RESULT_INTENT_EXTRA, (Serializable) diningItem);
            intent.putExtra(UPDATE_DINING_ASSET_INTENT_EXTRA, diningItem.getDiningAsset());
            activityH.setResult(-1, intent);
            activityH.finish();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.party.navigator.UpdatePartyNavigator
    public void toAddNewGuest(@Nullable List<? extends UIPerson> friends) {
        IntentNavigationEntry addGuestIntentNavigationEntry;
        c navigator;
        DineConfiguration.Navigation navigation = this.dineConfiguration.getNavigation();
        if (navigation == null || (addGuestIntentNavigationEntry = navigation.getAddGuestIntentNavigationEntry(friends)) == null || (navigator = this.navigatorProvider.getNavigator()) == null) {
            return;
        }
        navigator.o(new IntentNavigationEntry.b(addGuestIntentNavigationEntry).v(600).s(UpdatePartyFragment.TAG).m());
    }
}
