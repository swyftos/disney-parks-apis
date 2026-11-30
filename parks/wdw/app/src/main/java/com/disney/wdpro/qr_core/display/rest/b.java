package com.disney.wdpro.qr_core.display.rest;

import com.disney.wdpro.qr_core.display.data.QRCodeData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\b2\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/qr_core/display/rest/b;", "", "", "clientId", "swid", "Lcom/disney/wdpro/qr_core/display/data/QRCodeData;", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "primarySwid", "Lcom/disney/wdpro/qr_core/display/rest/c;", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    @GET("/profile-service/v4/guest/{clientId}/fnf/linkedGuest/{swid}/status")
    @Nullable
    Object a(@Path("clientId") @NotNull String str, @Path("swid") @NotNull String str2, @NotNull @Query("ageBand") AgeBand ageBand, @Nullable @Query("primarySwid") String str3, @NotNull Continuation<? super QRStatusResponse> continuation);

    @GET("/profile-service/v4/guest/{clientId}/vault/qrcode/{swid}")
    @Nullable
    Object b(@Path("clientId") @NotNull String str, @Path("swid") @NotNull String str2, @NotNull Continuation<? super QRCodeData> continuation);
}
