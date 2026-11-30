package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.android.mdx.contentprovider.model.constants.MDXFacilityType;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.mvvm.modify.party.host.DineFriendManager;
import com.disney.wdpro.dine.service.manager.DineSearchCalendarManager;
import com.disney.wdpro.dine.service.manager.searchcalendar.DineSearchCalendarDaysAndResort;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManagerImpl;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.ui.activity.AddGuestActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.wayfindingui.ui.activities.LocationSelectionActivity;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class w2 {
    public static final String DINE_SYNCHRONOUS_FRIEND_MANAGER_INJECT_PARAM = "DineSyncFriendManager";
    private static final int TIME_RANGE_SEARCH_RESULTS = 120;

    class a implements DineConfiguration.Navigation {
        final /* synthetic */ Context val$context;

        a(Context context) {
            this.val$context = context;
        }

        public IntentNavigationEntry getAddGuestIntentNavigationEntry(List<? extends UIPerson> list) {
            if (list == null) {
                list = com.google.common.collect.q1.i();
            }
            return new IntentNavigationEntry.b(AddGuestActivity.createIntent(this.val$context, new FragmentNavigationEntry.b(AddGuestFragment.newInstance(list)).m().k())).m();
        }

        public Intent getWayFindingIntent(Context context, String str) {
            Intent intent = new Intent(context, (Class<?>) LocationSelectionActivity.class);
            intent.putExtra("destination_facility", str);
            return intent;
        }
    }

    @Singleton
    DestinationCode a() {
        return DestinationCode.WDW;
    }

    @Singleton
    DineCheckInServiceEnvironment b(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    DineConfiguration c(Context context, DestinationCode destinationCode, GlobalResourceManager globalResourceManager) {
        return new DineConfiguration.Builder().setIsFriendsEnabled(true).setIsWayFindingEnabled(true).setCakeBannerUrl(context.getString(vk.k.dine_celebration_cake_learn_more_url)).setCakeBannerPhoneNumber(context.getString(vk.k.dine_celebration_cake_phone_number)).setDiningAssistancePhoneNumber(globalResourceManager.getHelpDeskNumber("dine")).setSpecialDietaryRestrictionsLink(context.getString(vk.k.dine_ui_more_about_special_req)).setTimeRangeSearchResultsDisclaimerNumberOfMinutes(TIME_RANGE_SEARCH_RESULTS).setNavigation(new a(context)).setDestinationCode(destinationCode).build();
    }

    @Singleton
    DineFriendManager d(ProxyFactory proxyFactory, tl.a aVar) {
        return (DineFriendManager) proxyFactory.createProxy(aVar);
    }

    @Singleton
    DineItineraryCacheManager e(tl.c cVar) {
        return cVar;
    }

    @Singleton
    DineSearchCalendarManager f(DineSearchCalendarDaysAndResort dineSearchCalendarDaysAndResort) {
        return dineSearchCalendarDaysAndResort;
    }

    @Singleton
    @Named("DiningFacilityType")
    gp.w g() {
        return MDXFacilityType.DINING;
    }

    @Singleton
    @Named(DINE_SYNCHRONOUS_FRIEND_MANAGER_INJECT_PARAM)
    FriendManager h(FriendManagerImpl friendManagerImpl) {
        return friendManagerImpl;
    }

    @Singleton
    DineSearchCalendarDaysAndResort.SearchConfig i(RemoteConfiguration remoteConfiguration) {
        return new DineSearchCalendarDaysAndResort.SearchConfig(remoteConfiguration);
    }
}
