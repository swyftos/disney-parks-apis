package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.JoinPartyGroupRequest;
import D7.RegisterPartyGroupRequest;
import O7.EnumC0699b;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupResponse;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: compiled from: AuthorizationExperienceShareService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService;", "", "LD7/V;", "partyGroupRegisterRequest", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse;", "requestExperienceShareGroupRegister", "(LD7/V;)Lretrofit2/Call;", "LO7/b;", "scene", "LD7/l;", "partyGroupJoinRequest", "requestExperienceShareGroupJoin", "(LO7/b;LD7/l;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AuthorizationExperienceShareService {
    @POST("rest/v2/party/groups/join")
    Call<PartyGroupResponse> requestExperienceShareGroupJoin(@Query("scene") EnumC0699b scene, @Body JoinPartyGroupRequest partyGroupJoinRequest);

    @POST("rest/v2/party/groups")
    Call<PartyGroupResponse> requestExperienceShareGroupRegister(@Body RegisterPartyGroupRequest partyGroupRegisterRequest);
}
