package com.disney.wdpro.opp.dine.mvvm.commons.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.n;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.o;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.commons.entity.FacilityData;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/commons/use_case/BaseBuildFacilityHeaderUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "parkOrResort", "landArea", "buildFacilityAncestorInfo", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", "getFacilityData", "()Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", "facilityData", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/o;", "getAccessibilityModel", "(Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;)Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/o;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "withClockIcon", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", "getLocationBanner", "(Z)Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "getCopyProvider", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseBuildFacilityHeaderUseCase {

    @NotNull
    private static final String ANCESTOR_AND_LAND_SEPARATOR = ", ";

    @NotNull
    private final MobileOrderCopyProvider copyProvider;
    public static final int $stable = 8;

    public BaseBuildFacilityHeaderUseCase(@NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.copyProvider = mobileOrderCopyProvider;
    }

    private final String buildFacilityAncestorInfo(String parkOrResort, String landArea) {
        StringBuilder sb = new StringBuilder();
        boolean z = parkOrResort == null || StringsKt.isBlank(parkOrResort);
        if (!z) {
            sb.append(parkOrResort);
        }
        if (landArea != null && !StringsKt.isBlank(landArea)) {
            if (!z) {
                sb.append(ANCESTOR_AND_LAND_SEPARATOR);
            }
            sb.append(landArea);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ n getLocationBanner$default(BaseBuildFacilityHeaderUseCase baseBuildFacilityHeaderUseCase, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLocationBanner");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        return baseBuildFacilityHeaderUseCase.getLocationBanner(z);
    }

    @NotNull
    public o getAccessibilityModel(@NotNull FacilityData facilityData) {
        Intrinsics.checkNotNullParameter(facilityData, "facilityData");
        return new o((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MobileOrderCopyProvider getCopyProvider() {
        return this.copyProvider;
    }

    @NotNull
    public abstract FacilityData getFacilityData();

    @NotNull
    public final n getLocationBanner(boolean withClockIcon) {
        FacilityData facilityData = getFacilityData();
        String name = facilityData.getName();
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return new n(name, buildFacilityAncestorInfo(facilityData.getParkOrResort(), facilityData.getLandArea()), this.copyProvider.buildMealPeriodNameWithFormat(facilityData.getMealPeriodName()), withClockIcon, getAccessibilityModel(facilityData));
    }
}
