package com.disney.wdpro.eservices_ui.key.business.destination;

import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyAccommodation;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyOlciEligibility;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyOlciEligibilityKt;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations;
import com.disney.wdpro.eservices_ui.key.dto.register.DeviceRegistrationDetails;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import com.disney.wdpro.eservices_ui.key.utils.DeviceUtils;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\tH\u0016J\u0012\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/business/destination/WDWResortKeyValidation;", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyValidations;", "commonsManager", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "resortKeyManager", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;)V", CommonNewRelicUtils.IS_VALID_RESERVATION_KEY, "", "accommodations", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyAccommodation;", "shouldCheckOlciStatus", "getRoomDetails", "", "resortItem", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "isFirstTapAvailable", "isOlciFlowCompleted", "olciEligibility", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyOlciEligibility;", "retrieveInvitationCode", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WDWResortKeyValidation implements ResortKeyValidations {

    @NotNull
    private final CommonsManager commonsManager;

    @NotNull
    private final ResortKeyManager resortKeyManager;

    @Inject
    public WDWResortKeyValidation(@NotNull CommonsManager commonsManager, @NotNull ResortKeyManager resortKeyManager) {
        Intrinsics.checkNotNullParameter(commonsManager, "commonsManager");
        Intrinsics.checkNotNullParameter(resortKeyManager, "resortKeyManager");
        this.commonsManager = commonsManager;
        this.resortKeyManager = resortKeyManager;
    }

    @Override // com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations
    public void getRoomDetails(@Nullable DisneyResortItem resortItem) {
        CommonsManager.fetchRoomDetails$default(this.commonsManager, resortItem != null ? resortItem.getReservationNumber() : null, resortItem != null ? resortItem.getFacilityId() : null, null, 4, null);
    }

    @Override // com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations
    public boolean isFirstTapAvailable() {
        return true;
    }

    @Override // com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations
    public boolean isOlciFlowCompleted(@Nullable DisneyOlciEligibility olciEligibility) {
        if (olciEligibility != null) {
            return DisneyOlciEligibilityKt.isOlciFlowCompleted(olciEligibility);
        }
        return false;
    }

    @Override // com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations
    public boolean isValidReservation(@Nullable List<? extends DisneyAccommodation> accommodations) {
        return true;
    }

    @Override // com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations
    public void retrieveInvitationCode() {
        this.resortKeyManager.retrieveInvitationCode(DeviceUtils.getDeviceModel(), DeviceRegistrationDetails.APPLICATION_NAME, null);
    }

    @Override // com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations
    public boolean shouldCheckOlciStatus() {
        return true;
    }
}
