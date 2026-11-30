package com.disney.wdpro.service.business;

import com.disney.wdpro.service.model.cag.AssignCastEntitlement;
import com.disney.wdpro.service.model.cag.CastAsGuestDto;
import com.disney.wdpro.service.utils.Constants;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/service/business/CastAsGuestApiClient;", "", "lookUpClaimableCastEntitlement", "Lcom/disney/wdpro/service/model/cag/CastAsGuestDto;", Constants.LAST_NAME, "", "visualId", "assignCastEntitlement", "", "Lcom/disney/wdpro/service/model/cag/AssignCastEntitlement;", "getAffiliationByPernr", "pernr", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CastAsGuestApiClient {
    boolean assignCastEntitlement(@NotNull AssignCastEntitlement assignCastEntitlement) throws IOException;

    @NotNull
    CastAsGuestDto getAffiliationByPernr(@NotNull String pernr) throws IOException;

    @NotNull
    CastAsGuestDto lookUpClaimableCastEntitlement(@NotNull String lastName, @NotNull String visualId) throws IOException;
}
