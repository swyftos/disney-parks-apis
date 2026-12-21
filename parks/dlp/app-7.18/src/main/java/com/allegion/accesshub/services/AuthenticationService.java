package com.allegion.accesshub.services;

import com.allegion.accesshub.models.AuthenticationMAHResponse;
import com.allegion.accesshub.models.AuthenticationMAHWebRequest;
import io.reactivex.Single;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\nH'¨\u0006\u000b"}, d2 = {"Lcom/allegion/accesshub/services/AuthenticationService;", "", "validateSecret", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lcom/allegion/accesshub/models/AuthenticationMAHResponse;", "subscriptionKey", "", "inviteId", "inviteSecret", "Lcom/allegion/accesshub/models/AuthenticationMAHWebRequest;", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public interface AuthenticationService {
    @POST("invitetoken/api/Invites/{inviteId}/tokens")
    @NotNull
    Single<Response<AuthenticationMAHResponse>> validateSecret(@Header("alle-subscription-key") @NotNull String subscriptionKey, @Path("inviteId") @NotNull String inviteId, @Body @NotNull AuthenticationMAHWebRequest inviteSecret);
}
