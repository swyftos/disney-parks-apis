package com.disney.id.android.services;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.JsonElement;
import java.util.Map;
import kotlin.Metadata;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: compiled from: GCService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001JT\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\u0019\b\u0001\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u00070\u0006H'¢\u0006\u0004\b\u000b\u0010\fJV\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0019\b\u0001\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u00070\u0006H'¢\u0006\u0004\b\u0010\u0010\u0011JJ\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\u0019\b\u0001\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u00070\u0006H'¢\u0006\u0004\b\u0010\u0010\u0012J9\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/services/GCService;", "", "", "eventId", "actionName", "swid", "", "Lkotlin/jvm/JvmSuppressWildcards;", "bodyJSON", "Lcom/disney/id/android/services/GCErrorHandlingAdapter$GCCall;", "Lcom/disney/id/android/services/BaseGCResponse;", "logout", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/disney/id/android/services/GCErrorHandlingAdapter$GCCall;", "", "isJwtEnabled", "Lcom/google/gson/JsonElement;", "refreshAuth", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)Lcom/disney/id/android/services/GCErrorHandlingAdapter$GCCall;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/disney/id/android/services/GCErrorHandlingAdapter$GCCall;", "getGuest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/services/GCErrorHandlingAdapter$GCCall;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface GCService {
    @GET("guest/{swid}")
    GCErrorHandlingAdapter$GCCall<BaseGCResponse<JsonElement>> getGuest(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Path("swid") String swid);

    @Headers({"Authorization: replaceWithApiKey"})
    @POST("guest/{swid}/logout")
    GCErrorHandlingAdapter$GCCall<BaseGCResponse<String>> logout(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Path("swid") String swid, @Body Map<String, Object> bodyJSON);

    @POST("guest/refresh-auth")
    GCErrorHandlingAdapter$GCCall<BaseGCResponse<JsonElement>> refreshAuth(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Header("X-Feature-Flag-Return-Jwt-Allowed") Boolean isJwtEnabled, @Body Map<String, Object> bodyJSON);

    @POST("guest/refresh-auth")
    GCErrorHandlingAdapter$GCCall<BaseGCResponse<JsonElement>> refreshAuth(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Body Map<String, Object> bodyJSON);
}
