package com.disney.wdpro.eservices_ui.olci.ui.components.utils;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressCard;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"addressToDisplay", "", "checkInUserInfo", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInAddressInfo;", "addressCardCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressCard;", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class InfoDisplayUtilsKt {
    @Nullable
    public static final String addressToDisplay(@NotNull CheckInInfo.CheckInAddressInfo checkInAddressInfo, @Nullable AddressCard addressCard) {
        Intrinsics.checkNotNullParameter(checkInAddressInfo, "checkInUserInfo");
        String firstLine = checkInAddressInfo.getFirstLine();
        if (firstLine == null || firstLine.length() == 0) {
            if (addressCard != null) {
                return addressCard.getNoInformationProvided();
            }
            return null;
        }
        String secondLine = checkInAddressInfo.getSecondLine();
        if (secondLine == null || secondLine.length() == 0) {
            String firstLine2 = checkInAddressInfo.getFirstLine();
            String thirdLine = checkInAddressInfo.getThirdLine();
            return firstLine2 + "\n" + (thirdLine != null ? thirdLine : "");
        }
        String firstLine3 = checkInAddressInfo.getFirstLine();
        String secondLine2 = checkInAddressInfo.getSecondLine();
        String thirdLine2 = checkInAddressInfo.getThirdLine();
        return firstLine3 + "\n" + secondLine2 + "\n" + (thirdLine2 != null ? thirdLine2 : "");
    }
}
