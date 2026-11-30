package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.DinePlanStatus;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityCoupon;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.CouponDetail;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.ui.model.CouponPair;
import com.disney.wdpro.opp.dine.util.OppDinePlanUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0086\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildFacilityAndGuestCouponMapUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;)V", "invoke", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "buildFacilityAndGuestCouponMap", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "getGuestFacilityCouponMap", "Ljava/util/HashMap;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/CouponPair;", "Lkotlin/collections/HashMap;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBuildFacilityAndGuestCouponMapUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuildFacilityAndGuestCouponMapUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildFacilityAndGuestCouponMapUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n774#2:53\n865#2,2:54\n1869#2,2:56\n1869#2,2:58\n*S KotlinDebug\n*F\n+ 1 BuildFacilityAndGuestCouponMapUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildFacilityAndGuestCouponMapUseCase\n*L\n28#1:53\n28#1:54,2\n28#1:56,2\n38#1:58,2\n*E\n"})
public final class BuildFacilityAndGuestCouponMapUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderDinePlanCartRepository repository;

    @Inject
    public BuildFacilityAndGuestCouponMapUseCase(@NotNull MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartRepository, "repository");
        this.repository = mobileOrderDinePlanCartRepository;
    }

    private final void buildFacilityAndGuestCouponMap(OppSession oppSession) {
        List<FacilityCoupon> facilityCoupons;
        this.repository.resetGuestFacilityCouponMap();
        HashMap map = new HashMap();
        DinePlanStatus dinePlanStatus = oppSession.getDinePlanStatus();
        DinePlan dinePlan = dinePlanStatus != null ? dinePlanStatus.getDinePlan() : null;
        List couponDetails = dinePlan != null ? dinePlan.getCouponDetails() : null;
        if (couponDetails != null) {
            ArrayList<CouponDetail> arrayList = new ArrayList();
            for (Object obj : couponDetails) {
                if (((CouponDetail) obj).getAvailable() > 0) {
                    arrayList.add(obj);
                }
            }
            for (CouponDetail couponDetail : arrayList) {
                map.put(OppDinePlanUtils.generateCouponKey(couponDetail.getCouponCode(), couponDetail.getCouponYear()), couponDetail);
            }
        }
        Facility facility = oppSession.getFacility();
        if (facility == null || (facilityCoupons = facility.getFacilityCoupons()) == null) {
            return;
        }
        for (FacilityCoupon facilityCoupon : facilityCoupons) {
            String strGenerateCouponKey = OppDinePlanUtils.generateCouponKey(facilityCoupon.getCouponCode(), facilityCoupon.getYear());
            CouponDetail couponDetail2 = (CouponDetail) map.get(strGenerateCouponKey);
            if (couponDetail2 != null) {
                MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository = this.repository;
                Intrinsics.checkNotNull(strGenerateCouponKey);
                mobileOrderDinePlanCartRepository.addCouponToMap(strGenerateCouponKey, new CouponPair(couponDetail2, facilityCoupon));
            }
        }
    }

    @NotNull
    public final HashMap<String, CouponPair> getGuestFacilityCouponMap() {
        return this.repository.getGuestFacilityCouponMap();
    }

    public final void invoke() {
        buildFacilityAndGuestCouponMap(this.repository.getSession());
    }
}
