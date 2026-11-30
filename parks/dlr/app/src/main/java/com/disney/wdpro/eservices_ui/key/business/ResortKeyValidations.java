package com.disney.wdpro.eservices_ui.key.business;

import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyAccommodation;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyOlciEligibility;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\b\u0010\u0010\u001a\u00020\tH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyValidations;", "", CommonNewRelicUtils.IS_VALID_RESERVATION_KEY, "", "accommodations", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyAccommodation;", "shouldCheckOlciStatus", "getRoomDetails", "", "resortItem", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "isFirstTapAvailable", "isOlciFlowCompleted", "olciEligibility", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyOlciEligibility;", "retrieveInvitationCode", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortKeyValidations {
    void getRoomDetails(@Nullable DisneyResortItem resortItem);

    boolean isFirstTapAvailable();

    boolean isOlciFlowCompleted(@Nullable DisneyOlciEligibility olciEligibility);

    boolean isValidReservation(@Nullable List<? extends DisneyAccommodation> accommodations);

    void retrieveInvitationCode();

    boolean shouldCheckOlciStatus();
}
