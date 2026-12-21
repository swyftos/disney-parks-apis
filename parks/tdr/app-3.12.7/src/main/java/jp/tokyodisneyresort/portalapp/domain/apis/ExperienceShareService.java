package jp.tokyodisneyresort.portalapp.domain.apis;

import A7.DissolvePartyGroupRequest;
import A7.InviteToPartyGroupRequest;
import A7.LeavePartyGroupRequest;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupInvitationResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupListResponse;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* JADX INFO: compiled from: ExperienceShareService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0001\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0001\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;", "", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupListResponse;", "requestExperienceShareGroups", "()Lretrofit2/Call;", "LA7/k;", "partyGroupInviteRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupInvitationResponse;", "requestExperienceShareGroupInvite", "(LA7/k;)Lretrofit2/Call;", "LA7/m;", "partyGroupLeaveRequest", "Ljava/lang/Void;", "requestExperienceShareGroupLeave", "(LA7/m;)Lretrofit2/Call;", "LA7/d;", "partyGroupDissolveRequest", "requestExperienceShareGroupDissolve", "(LA7/d;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ExperienceShareService {
    @POST("rest/v1/party/groups/dissolve")
    Call<Void> requestExperienceShareGroupDissolve(@Body DissolvePartyGroupRequest partyGroupDissolveRequest);

    @POST("rest/v1/party/groups/invite")
    Call<PartyGroupInvitationResponse> requestExperienceShareGroupInvite(@Body InviteToPartyGroupRequest partyGroupInviteRequest);

    @POST("rest/v1/party/groups/leave")
    Call<Void> requestExperienceShareGroupLeave(@Body LeavePartyGroupRequest partyGroupLeaveRequest);

    @GET("rest/v1/party/groups")
    Call<PartyGroupListResponse> requestExperienceShareGroups();
}
