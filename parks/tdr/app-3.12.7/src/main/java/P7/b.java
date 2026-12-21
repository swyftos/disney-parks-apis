package P7;

import A7.DissolvePartyGroupRequest;
import A7.InviteToPartyGroupRequest;
import A7.JoinPartyGroupRequest;
import A7.LeavePartyGroupRequest;
import A7.RegisterPartyGroupRequest;
import L7.EnumC1431b;
import io.realm.C3483f0;
import io.realm.M;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationExperienceShareService;
import jp.tokyodisneyresort.portalapp.domain.apis.ExperienceShareService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupInvitationResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupListResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5737p;
import p337za.G;

/* JADX INFO: compiled from: ExperienceShareLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020#2\u0006\u0010)\u001a\u00020\b¢\u0006\u0004\b*\u0010+J\u0013\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0004\b,\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00101¨\u00062"}, d2 = {"LP7/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;", "experienceShareService", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService;", "authExperienceShareService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupListResponse;", "n", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupListResponse;", "e", "Ljava/util/Date;", "date", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "d", "(Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "", "f", "()Ljava/util/List;", "LA7/V;", "request", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse;", "m", "(LA7/V;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse;", "LA7/k;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupInvitationResponse;", "j", "(LA7/k;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupInvitationResponse;", "LL7/b;", "scene", "LA7/l;", "k", "(LL7/b;LA7/l;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse;", "LA7/m;", "Lza/G;", "l", "(LA7/m;)V", "LA7/d;", "i", "(LA7/d;)V", "response", "b", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupListResponse;)V", "h", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ExperienceShareService experienceShareService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AuthorizationExperienceShareService authExperienceShareService;

    @p139k7.a
    public b(ExperienceShareService experienceShareService, AuthorizationExperienceShareService authExperienceShareService) {
        C4448t.f(experienceShareService, "experienceShareService");
        C4448t.f(authExperienceShareService, "authExperienceShareService");
        this.experienceShareService = experienceShareService;
        this.authExperienceShareService = authExperienceShareService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(M m10, PartyGroupListResponse partyGroupListResponse, M m11) {
        C3483f0<PartyGroupListResponse> c3483f0W = m10.x1(PartyGroupListResponse.class).w();
        C4448t.c(c3483f0W);
        for (PartyGroupListResponse partyGroupListResponse2 : c3483f0W) {
            Iterator<PartyGroup> it = partyGroupListResponse2.Fn().iterator();
            while (it.hasNext()) {
                it.next().Hn().n();
            }
            partyGroupListResponse2.Fn().n();
        }
        c3483f0W.a();
        m10.t1(partyGroupListResponse);
    }

    public final void b(final PartyGroupListResponse response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: P7.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    b.c(mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final PartyGroup d(Date date) throws IOException {
        C4448t.f(date, "date");
        PartyGroupListResponse partyGroupListResponseE = e();
        PartyGroup partyGroup = null;
        if (partyGroupListResponseE == null) {
            return null;
        }
        for (PartyGroup partyGroup2 : partyGroupListResponseE.Fn()) {
            if (C5737p.l(partyGroup2.Fn(), date)) {
                partyGroup = partyGroup2;
                break;
            }
        }
        return partyGroup;
    }

    public final PartyGroupListResponse e() throws IOException {
        M mC = B0.f46809a.c();
        try {
            PartyGroupListResponse partyGroupListResponse = (PartyGroupListResponse) mC.x1(PartyGroupListResponse.class).x();
            PartyGroupListResponse partyGroupListResponse2 = partyGroupListResponse != null ? (PartyGroupListResponse) mC.N0(partyGroupListResponse) : null;
            Ia.b.a(mC, null);
            return partyGroupListResponse2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Date> f() throws IOException {
        PartyGroupListResponse partyGroupListResponseE = e();
        if (partyGroupListResponseE == null) {
            return C4423q.k();
        }
        W<PartyGroup> wFn = partyGroupListResponseE.Fn();
        ArrayList arrayList = new ArrayList(C4423q.v(wFn, 10));
        Iterator<PartyGroup> it = wFn.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().Fn());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ExperienceShareService getExperienceShareService() {
        return this.experienceShareService;
    }

    public final List<PartyGroup> h() throws IOException {
        List<PartyGroup> listK;
        M mC = B0.f46809a.c();
        try {
            PartyGroupListResponse partyGroupListResponse = (PartyGroupListResponse) mC.x1(PartyGroupListResponse.class).x();
            if (partyGroupListResponse == null || (listK = ((PartyGroupListResponse) mC.N0(partyGroupListResponse)).Fn()) == null) {
                listK = C4423q.k();
            }
            Ia.b.a(mC, null);
            return listK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void i(DissolvePartyGroupRequest request) {
        C4448t.f(request, "request");
        this.experienceShareService.requestExperienceShareGroupDissolve(request).execute().body();
    }

    public final PartyGroupInvitationResponse j(InviteToPartyGroupRequest request) throws ServerErrorException {
        C4448t.f(request, "request");
        PartyGroupInvitationResponse partyGroupInvitationResponseBody = this.experienceShareService.requestExperienceShareGroupInvite(request).execute().body();
        if (partyGroupInvitationResponseBody != null) {
            return partyGroupInvitationResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PartyGroupResponse k(EnumC1431b scene, JoinPartyGroupRequest request) throws ServerErrorException {
        C4448t.f(scene, "scene");
        C4448t.f(request, "request");
        PartyGroupResponse partyGroupResponseBody = this.authExperienceShareService.requestExperienceShareGroupJoin(scene, request).execute().body();
        if (partyGroupResponseBody != null) {
            return partyGroupResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void l(LeavePartyGroupRequest request) {
        C4448t.f(request, "request");
        this.experienceShareService.requestExperienceShareGroupLeave(request).execute().body();
    }

    public final PartyGroupResponse m(RegisterPartyGroupRequest request) throws ServerErrorException {
        C4448t.f(request, "request");
        PartyGroupResponse partyGroupResponseBody = this.authExperienceShareService.requestExperienceShareGroupRegister(request).execute().body();
        if (partyGroupResponseBody != null) {
            return partyGroupResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PartyGroupListResponse n() throws ServerErrorException {
        PartyGroupListResponse partyGroupListResponseBody = this.experienceShareService.requestExperienceShareGroups().execute().body();
        if (partyGroupListResponseBody != null) {
            return partyGroupListResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }
}
