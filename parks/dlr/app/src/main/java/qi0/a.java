package qi0;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.remote.internal.dto.request.CreateConversationRequest;
import com.salesforce.android.smi.remote.internal.dto.request.QueryConversationEntriesRequest;
import com.salesforce.android.smi.remote.internal.dto.request.QueryConversationsRequest;
import com.salesforce.android.smi.remote.internal.dto.request.RegisterDeviceRequest;
import com.salesforce.android.smi.remote.internal.dto.request.TypingStartedIndicatorRequest;
import com.salesforce.android.smi.remote.internal.dto.request.acknowledgement.DeliveryAcknowledgeEntriesRequest;
import com.salesforce.android.smi.remote.internal.dto.request.acknowledgement.ReadAcknowledgeEntriesRequest;
import com.salesforce.android.smi.remote.internal.dto.response.ConversationEntriesQueryResponse;
import com.salesforce.android.smi.remote.internal.dto.response.ConversationsQueryResponse;
import com.salesforce.android.smi.remote.internal.dto.response.InternalCoreConversation;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0003\u001a\u00020\rH§@¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0012\u001a\u00020\u0011H§@¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0001\u0010\u0003\u001a\u00020\u00162\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001c\u001a\u00020\u00132\b\b\u0001\u0010\u0003\u001a\u00020\u001b2\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u001c\u0010\u001dJ4\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0001\u0010\u001f\u001a\u00020\u001e2\b\b\u0001\u0010!\u001a\u00020 2\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\"\u0010#J$\u0010%\u001a\u00020\u00132\b\b\u0001\u0010\u0003\u001a\u00020$2\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b%\u0010&J$\u0010(\u001a\u00020\u00132\b\b\u0001\u0010\u0003\u001a\u00020'2\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\u00132\b\b\u0001\u0010\u0003\u001a\u00020*H§@¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\u00132\b\b\u0001\u0010\u0003\u001a\u00020-H§@¢\u0006\u0004\b.\u0010/J \u00101\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0001\u00100\u001a\u00020\u0011H§@¢\u0006\u0004\b1\u00102J \u00103\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"Lqi0/a;", "", "Lcom/salesforce/android/smi/remote/internal/dto/request/QueryConversationsRequest;", "body", "Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationsQueryResponse;", "j", "(Lcom/salesforce/android/smi/remote/internal/dto/request/QueryConversationsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/request/QueryConversationEntriesRequest;", "Ljava/util/UUID;", "conversationId", "Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntriesQueryResponse;", "b", "(Lcom/salesforce/android/smi/remote/internal/dto/request/QueryConversationEntriesRequest;Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequest;", "Lcom/salesforce/android/smi/remote/internal/dto/response/InternalCoreConversation;", "h", "(Lcom/salesforce/android/smi/remote/internal/dto/request/CreateConversationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "developerName", "", "a", "(Ljava/util/UUID;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "e", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/request/TypingStartedIndicatorRequest;", "d", "(Lcom/salesforce/android/smi/remote/internal/dto/request/TypingStartedIndicatorRequest;Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/RequestBody;", "messageEntry", "Lokhttp3/MultipartBody$Part;", "file", "g", "(Lokhttp3/RequestBody;Lokhttp3/MultipartBody$Part;Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/request/acknowledgement/DeliveryAcknowledgeEntriesRequest;", "l", "(Lcom/salesforce/android/smi/remote/internal/dto/request/acknowledgement/DeliveryAcknowledgeEntriesRequest;Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/request/acknowledgement/ReadAcknowledgeEntriesRequest;", "k", "(Lcom/salesforce/android/smi/remote/internal/dto/request/acknowledgement/ReadAcknowledgeEntriesRequest;Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest$RegisterPushNotificationsRequest;", "c", "(Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest$RegisterPushNotificationsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest$RegisterCapabilitiesRequest;", "f", "(Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest$RegisterCapabilitiesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ItineraryHybridActivity.URL_PARAM, "i", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {
    @DELETE("iamessage/v1/conversation/{conversationId}/session")
    @Nullable
    Object a(@Path("conversationId") @NotNull UUID uuid, @NotNull @Query("esDeveloperName") String str, @NotNull Continuation<? super Unit> continuation);

    @POST("iamessage/v1/queries/conversation/{conversationId}/entries")
    @Nullable
    Object b(@Body @NotNull QueryConversationEntriesRequest queryConversationEntriesRequest, @Path("conversationId") @NotNull UUID uuid, @NotNull Continuation<? super ConversationEntriesQueryResponse> continuation);

    @POST("iamessage/v1/device/registerDeviceCapabilities")
    @Nullable
    Object c(@Body @NotNull RegisterDeviceRequest.RegisterPushNotificationsRequest registerPushNotificationsRequest, @NotNull Continuation<? super Unit> continuation);

    @POST("iamessage/v1/conversation/{conversationId}/entry")
    @Nullable
    Object d(@Body @NotNull TypingStartedIndicatorRequest typingStartedIndicatorRequest, @Path("conversationId") @NotNull UUID uuid, @NotNull Continuation<? super Unit> continuation);

    @POST("iamessage/v1/conversation/{conversationId}/message")
    @Nullable
    Object e(@Body @NotNull Message message, @Path("conversationId") @NotNull UUID uuid, @NotNull Continuation<? super Response<ResponseBody>> continuation);

    @POST("iamessage/v1/device/registerDeviceCapabilities")
    @Nullable
    Object f(@Body @NotNull RegisterDeviceRequest.RegisterCapabilitiesRequest registerCapabilitiesRequest, @NotNull Continuation<? super Unit> continuation);

    @POST("iamessage/v1/conversation/{conversationId}/file")
    @Nullable
    @Multipart
    Object g(@NotNull @Part("messageEntry") RequestBody requestBody, @NotNull @Part MultipartBody.Part part, @Path("conversationId") @NotNull UUID uuid, @NotNull Continuation<? super Response<ResponseBody>> continuation);

    @POST("iamessage/v1/conversation")
    @Nullable
    Object h(@Body @NotNull CreateConversationRequest createConversationRequest, @NotNull Continuation<? super InternalCoreConversation> continuation);

    @Streaming
    @GET
    @Nullable
    Object i(@Url @NotNull String str, @NotNull Continuation<? super Response<ResponseBody>> continuation);

    @POST("iamessage/v1/queries/conversation/list")
    @Nullable
    Object j(@Body @NotNull QueryConversationsRequest queryConversationsRequest, @NotNull Continuation<? super ConversationsQueryResponse> continuation);

    @POST("iamessage/v1/conversation/{conversationId}/readAcknowledgeEntry")
    @Nullable
    Object k(@Body @NotNull ReadAcknowledgeEntriesRequest readAcknowledgeEntriesRequest, @Path("conversationId") @NotNull UUID uuid, @NotNull Continuation<? super Unit> continuation);

    @POST("iamessage/v1/conversation/{conversationId}/deliveryAcknowledgeEntries")
    @Nullable
    Object l(@Body @NotNull DeliveryAcknowledgeEntriesRequest deliveryAcknowledgeEntriesRequest, @Path("conversationId") @NotNull UUID uuid, @NotNull Continuation<? super Unit> continuation);

    @Streaming
    @GET("iamessage/v1/conversation/{conversationId}/transcript")
    @Nullable
    Object m(@Path("conversationId") @NotNull UUID uuid, @NotNull Continuation<? super Response<ResponseBody>> continuation);
}
