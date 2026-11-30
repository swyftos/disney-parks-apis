package com.disney.wdpro.dine.mvvm.modify.party;

import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.mvvm.common.util.AvatarUtil;
import com.disney.wdpro.dine.mvvm.modify.party.host.DineFriendManager;
import com.disney.wdpro.dine.mvvm.modify.party.navigator.UpdatePartyNavigator;
import com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapper;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.google.common.base.p;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyViewModel_Factory implements tk0.e<UpdatePartyViewModel> {
    private final j<AvatarUtil> avatarUtilProvider;
    private final j<CBCommerceDineDetailManager> cbCommerceDineDetailManagerProvider;
    private final j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final j<DineBookingManager> dineBookingManagerProvider;
    private final j<DineCrashHelper> dineCrashHelperProvider;
    private final j<p<DineFriendManager>> dineFriendManagerOptionalProvider;
    private final j<DineItineraryCacheManager> itineraryCacheManagerProvider;
    private final j<UpdatePartyResourceWrapper> resourceWrapperProvider;
    private final j<UpdatePartyNavigator> updatePartyNavigatorProvider;

    private UpdatePartyViewModel_Factory(j<UpdatePartyNavigator> jVar, j<UpdatePartyResourceWrapper> jVar2, j<p<DineFriendManager>> jVar3, j<DineAnalyticsHelper> jVar4, j<AvatarUtil> jVar5, j<DineBookingManager> jVar6, j<DineItineraryCacheManager> jVar7, j<DineCrashHelper> jVar8, j<CBCommerceDineDetailManager> jVar9) {
        this.updatePartyNavigatorProvider = jVar;
        this.resourceWrapperProvider = jVar2;
        this.dineFriendManagerOptionalProvider = jVar3;
        this.dineAnalyticsHelperProvider = jVar4;
        this.avatarUtilProvider = jVar5;
        this.dineBookingManagerProvider = jVar6;
        this.itineraryCacheManagerProvider = jVar7;
        this.dineCrashHelperProvider = jVar8;
        this.cbCommerceDineDetailManagerProvider = jVar9;
    }

    public static UpdatePartyViewModel_Factory create(j<UpdatePartyNavigator> jVar, j<UpdatePartyResourceWrapper> jVar2, j<p<DineFriendManager>> jVar3, j<DineAnalyticsHelper> jVar4, j<AvatarUtil> jVar5, j<DineBookingManager> jVar6, j<DineItineraryCacheManager> jVar7, j<DineCrashHelper> jVar8, j<CBCommerceDineDetailManager> jVar9) {
        return new UpdatePartyViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static UpdatePartyViewModel newInstance(UpdatePartyNavigator updatePartyNavigator, UpdatePartyResourceWrapper updatePartyResourceWrapper, p<DineFriendManager> pVar, DineAnalyticsHelper dineAnalyticsHelper, AvatarUtil avatarUtil, DineBookingManager dineBookingManager, DineItineraryCacheManager dineItineraryCacheManager, DineCrashHelper dineCrashHelper, CBCommerceDineDetailManager cBCommerceDineDetailManager) {
        return new UpdatePartyViewModel(updatePartyNavigator, updatePartyResourceWrapper, pVar, dineAnalyticsHelper, avatarUtil, dineBookingManager, dineItineraryCacheManager, dineCrashHelper, cBCommerceDineDetailManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdatePartyViewModel m335get() {
        return newInstance((UpdatePartyNavigator) this.updatePartyNavigatorProvider.get(), (UpdatePartyResourceWrapper) this.resourceWrapperProvider.get(), (p) this.dineFriendManagerOptionalProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (AvatarUtil) this.avatarUtilProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (DineItineraryCacheManager) this.itineraryCacheManagerProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (CBCommerceDineDetailManager) this.cbCommerceDineDetailManagerProvider.get());
    }
}
