package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ResortMessagingData;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortMessagingRepository;", "", "fetchScreenInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ResortMessagingData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveInfo", "", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "", OlciAnalyticsUtils.MOBILE_KEY, "isAlreadySaved", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortMessagingRepository {
    @Nullable
    Object fetchScreenInfo(@NotNull Continuation<? super ResortMessagingData> continuation);

    boolean isAlreadySaved();

    void saveInfo(@Nullable String email, @Nullable String mobile);
}
