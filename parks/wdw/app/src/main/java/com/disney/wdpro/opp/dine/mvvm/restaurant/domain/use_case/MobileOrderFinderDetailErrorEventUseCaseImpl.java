package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import gp.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailErrorEventUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailErrorEventUseCase;", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "oppCrashHelper", "<init>", "(Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "recordDeepLinkFacilityDetailsErrorEvent", "(Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "throwable", "Lgp/x;", "finderItem", "recordInitializationFreezeArrivalWindowsErrorEvent", "(Ljava/lang/Throwable;Lgp/x;)V", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderFinderDetailErrorEventUseCaseImpl implements MobileOrderFinderDetailErrorEventUseCase {
    public static final int $stable = 8;

    @NotNull
    private final OppCrashHelper oppCrashHelper;

    @Inject
    public MobileOrderFinderDetailErrorEventUseCaseImpl(@NotNull OppCrashHelper oppCrashHelper) {
        Intrinsics.checkNotNullParameter(oppCrashHelper, "oppCrashHelper");
        this.oppCrashHelper = oppCrashHelper;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailErrorEventUseCase
    public void recordDeepLinkFacilityDetailsErrorEvent(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.oppCrashHelper.recordDeepLinkFacilityDetailsErrorEvent(facilityId);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailErrorEventUseCase
    public void recordInitializationFreezeArrivalWindowsErrorEvent(@NotNull Throwable throwable, @NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        OppCrashHelper oppCrashHelper = this.oppCrashHelper;
        OppCrashHelper.recordInitializationFreezeArrivalWindowsErrorEvent$default(oppCrashHelper, throwable, oppCrashHelper.checkFinderItemId(finderItem), (String) null, 4, (Object) null);
    }
}
