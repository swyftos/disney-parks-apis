package jp.tokyodisneyresort.portalapp.domain.apis;

import A7.JoinPartyGroupRequest;
import A7.RegisterPartyGroupRequest;
import L7.EnumC1431b;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupResponse;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: compiled from: AuthorizationExperienceShareService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService;", "", "LA7/V;", "partyGroupRegisterRequest", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse;", "requestExperienceShareGroupRegister", "(LA7/V;)Lretrofit2/Call;", "LL7/b;", "scene", "LA7/l;", "partyGroupJoinRequest", "requestExperienceShareGroupJoin", "(LL7/b;LA7/l;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AuthorizationExperienceShareService {
    @POST("rest/v2/party/groups/join")
    Call<PartyGroupResponse> requestExperienceShareGroupJoin(@Query("scene") EnumC1431b scene, @Body JoinPartyGroupRequest partyGroupJoinRequest);

    @POST("rest/v2/party/groups")
    Call<PartyGroupResponse> requestExperienceShareGroupRegister(@Body RegisterPartyGroupRequest partyGroupRegisterRequest);
}
