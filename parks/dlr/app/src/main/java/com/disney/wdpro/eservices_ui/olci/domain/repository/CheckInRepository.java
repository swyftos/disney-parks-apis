package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001JB\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0006H&J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H¦@¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u0018¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInRepository;", "", "getCheckInData", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainData;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "sourceCheckIn", "localeAsString", "pageKey", "refreshData", "", "getCheckInData-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCheckInData", "guestCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "checkInSourceProcess", "byPassCardAuth", "saveCheckInData-BWLJW6A", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotificationSelections", "isValidSession", "isValidSession-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCheckInCards", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckInRepository {
    @Nullable
    /* JADX INFO: renamed from: getCheckInData-hUnOzRk */
    Object mo169getCheckInDatahUnOzRk(@Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, boolean z, @NotNull Continuation<? super Result<CheckInMainData>> continuation);

    @NotNull
    String getNotificationSelections();

    @Nullable
    /* JADX INFO: renamed from: isValidSession-IoAF18A */
    Object mo170isValidSessionIoAF18A(@NotNull Continuation<? super Result<Boolean>> continuation);

    @Nullable
    /* JADX INFO: renamed from: saveCheckInData-BWLJW6A */
    Object mo171saveCheckInDataBWLJW6A(@Nullable GuestCheckInDetails guestCheckInDetails, @NotNull String str, boolean z, @NotNull Continuation<? super Result<Boolean>> continuation);

    @Nullable
    Object updateCheckInCards(@NotNull Continuation<? super CheckInMainData> continuation);
}
