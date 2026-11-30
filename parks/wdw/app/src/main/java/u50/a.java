package u50;

import com.disney.wdpro.qr_core.display.rest.AgeBand;
import com.disney.wdpro.qr_core.display.rest.QRStatusResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import t50.GetProfileByQRCodeResponse;
import t50.LinkAccountByQRCodeRequest;
import t50.LinkAccountByQRCodeResponse;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\t2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\r\u0010\u000eJ8\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lu50/a;", "", "", "clientId", "qrcode", "Lt50/a;", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swid", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "primarySwid", "Lcom/disney/wdpro/qr_core/display/rest/c;", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt50/c;", "body", "Lt50/d;", "c", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Lt50/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @GET("/profile-service/v4/guest/{clientId}/fnf/linkedGuest/{swid}/status")
    @Nullable
    Object a(@Path("clientId") @NotNull String str, @Path("swid") @NotNull String str2, @NotNull @Query("ageBand") AgeBand ageBand, @Nullable @Query("primarySwid") String str3, @NotNull Continuation<? super QRStatusResponse> continuation);

    @GET("/profile-service/v4/guest/{clientId}/vault/qrcode/profile/{qrcode}")
    @Nullable
    Object b(@Path("clientId") @NotNull String str, @Path("qrcode") @NotNull String str2, @NotNull Continuation<? super GetProfileByQRCodeResponse> continuation);

    @POST("/profile-service/v4/guest/{clientId}/vault/qrcode/{swid}")
    @Nullable
    Object c(@Path("clientId") @NotNull String str, @Path("swid") @NotNull String str2, @NotNull @Query("ageBand") AgeBand ageBand, @Body @NotNull LinkAccountByQRCodeRequest linkAccountByQRCodeRequest, @NotNull Continuation<? super LinkAccountByQRCodeResponse> continuation);
}
