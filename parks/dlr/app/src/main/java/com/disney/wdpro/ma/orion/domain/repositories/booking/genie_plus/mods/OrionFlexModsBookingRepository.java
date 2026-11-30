package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.ma.orion.services.ea.models.CreateModificationFlexBookingRequestBodyV2;
import com.disney.wdpro.ma.orion.services.ea.models.EntitlementBody;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001Jb\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingRepository;", "", "createModificationBooking", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionModificationBooking;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "offerId", "", "existingEntitlements", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/EntitlementBody;", "guestIdsToExclude", "modificationType", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationFlexBookingRequestBodyV2$ModificationType;", "date", "Ljava/time/LocalDate;", "publicKeyString", "publicKeyVersion", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationFlexBookingRequestBodyV2$ModificationType;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionFlexModsBookingRepository {
    @Nullable
    Object createModificationBooking(@NotNull String str, @NotNull List<EntitlementBody> list, @NotNull List<String> list2, @NotNull CreateModificationFlexBookingRequestBodyV2.ModificationType modificationType, @NotNull LocalDate localDate, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Result<OrionModificationBooking>> continuation);
}
