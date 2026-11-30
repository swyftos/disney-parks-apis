package com.disney.wdpro.ma.das.domain.repositories.mapper;

import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.services.models.response.DasEntitlementResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toDetailAdmissionType", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "Lcom/disney/wdpro/ma/das/services/models/response/DasEntitlementResponse;", "ma-das-domain_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DasEntitlementResponseAdmissionTypeMapperKt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static final DasGuestModel.AdmissionType toDetailAdmissionType(@NotNull DasEntitlementResponse dasEntitlementResponse) {
        Intrinsics.checkNotNullParameter(dasEntitlementResponse, "<this>");
        String guestType = dasEntitlementResponse.getGuestType();
        if (guestType == null) {
            return null;
        }
        switch (guestType.hashCode()) {
            case -1855151529:
                if (!guestType.equals("SPECIAL_EVENT_TICKET")) {
                    return null;
                }
                break;
            case -1820631284:
                if (!guestType.equals("TICKET")) {
                    return null;
                }
                return DasGuestModel.AdmissionType.TICKET;
            case -822733996:
                if (!guestType.equals("SPECIAL_EVENT")) {
                    return null;
                }
                break;
            case 2448401:
                if (guestType.equals("PASS")) {
                    return DasGuestModel.AdmissionType.PASS;
                }
                return null;
            case 264426823:
                if (!guestType.equals("ticket-visual-id")) {
                    return null;
                }
                return DasGuestModel.AdmissionType.TICKET;
            default:
                return null;
        }
        return DasGuestModel.AdmissionType.SPECIAL_EVENT;
    }
}
