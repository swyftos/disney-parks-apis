package S7;

import D7.DissolvePartyGroupRequest;
import D7.InviteToPartyGroupRequest;
import D7.JoinPartyGroupRequest;
import D7.LeavePartyGroupRequest;
import D7.RegisterPartyGroupRequest;
import O7.EnumC0699b;
import io.realm.C1508f0;
import io.realm.M;
import io.realm.W;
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
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import ya.p;
import za.G;

/* JADX INFO: compiled from: ExperienceShareLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020#2\u0006\u0010)\u001a\u00020\b¢\u0006\u0004\b*\u0010+J\u0013\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0004\b,\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00101¨\u00062"}, d2 = {"LS7/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;", "experienceShareService", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService;", "authExperienceShareService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupListResponse;", "n", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupListResponse;", "e", "Ljava/util/Date;", "date", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "d", "(Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "", "f", "()Ljava/util/List;", "LD7/V;", "request", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse;", "m", "(LD7/V;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse;", "LD7/k;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupInvitationResponse;", "j", "(LD7/k;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupInvitationResponse;", "LO7/b;", "scene", "LD7/l;", "k", "(LO7/b;LD7/l;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse;", "LD7/m;", "Lza/G;", "l", "(LD7/m;)V", "LD7/d;", "i", "(LD7/d;)V", "response", "b", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupListResponse;)V", "h", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ExperienceShareService experienceShareService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AuthorizationExperienceShareService authExperienceShareService;

    @p042o7.a
    public b(ExperienceShareService experienceShareService, AuthorizationExperienceShareService authorizationExperienceShareService) {
        t.f(experienceShareService, "experienceShareService");
        t.f(authorizationExperienceShareService, "authExperienceShareService");
        this.experienceShareService = experienceShareService;
        this.authExperienceShareService = authorizationExperienceShareService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(M m, PartyGroupListResponse partyGroupListResponse, M m2) {
        C1508f0<PartyGroupListResponse> c1508f0W = m.x1(PartyGroupListResponse.class).w();
        t.c(c1508f0W);
        for (PartyGroupListResponse partyGroupListResponse2 : c1508f0W) {
            Iterator<PartyGroup> it = partyGroupListResponse2.Zm().iterator();
            while (it.hasNext()) {
                it.next().bn().n();
            }
            partyGroupListResponse2.Zm().n();
        }
        c1508f0W.a();
        m.t1(partyGroupListResponse);
    }

    public final void b(final PartyGroupListResponse response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: S7.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    b.c(mC, response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final PartyGroup d(Date date) {
        t.f(date, "date");
        PartyGroupListResponse partyGroupListResponseE = e();
        PartyGroup partyGroup = null;
        if (partyGroupListResponseE == null) {
            return null;
        }
        for (PartyGroup partyGroup2 : partyGroupListResponseE.Zm()) {
            if (p.l(partyGroup2.Zm(), date)) {
                partyGroup = partyGroup2;
                break;
            }
        }
        return partyGroup;
    }

    public final PartyGroupListResponse e() {
        M mC = z0.a.c();
        try {
            PartyGroupListResponse partyGroupListResponse = (PartyGroupListResponse) mC.x1(PartyGroupListResponse.class).x();
            PartyGroupListResponse partyGroupListResponse2 = partyGroupListResponse != null ? (PartyGroupListResponse) mC.U0(partyGroupListResponse) : null;
            Ia.b.a(mC, (Throwable) null);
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

    public final List<Date> f() {
        PartyGroupListResponse partyGroupListResponseE = e();
        if (partyGroupListResponseE == null) {
            return q.k();
        }
        W<PartyGroup> wZm = partyGroupListResponseE.Zm();
        ArrayList arrayList = new ArrayList(q.v(wZm, 10));
        Iterator<PartyGroup> it = wZm.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().Zm());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ExperienceShareService getExperienceShareService() {
        return this.experienceShareService;
    }

    public final List<PartyGroup> h() {
        List<PartyGroup> listK;
        M mC = z0.a.c();
        try {
            PartyGroupListResponse partyGroupListResponse = (PartyGroupListResponse) mC.x1(PartyGroupListResponse.class).x();
            if (partyGroupListResponse == null || (listK = ((PartyGroupListResponse) mC.U0(partyGroupListResponse)).Zm()) == null) {
                listK = q.k();
            }
            Ia.b.a(mC, (Throwable) null);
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
        t.f(request, "request");
        this.experienceShareService.requestExperienceShareGroupDissolve(request).execute().body();
    }

    public final PartyGroupInvitationResponse j(InviteToPartyGroupRequest request) throws ServerErrorException {
        t.f(request, "request");
        PartyGroupInvitationResponse partyGroupInvitationResponse = (PartyGroupInvitationResponse) this.experienceShareService.requestExperienceShareGroupInvite(request).execute().body();
        if (partyGroupInvitationResponse != null) {
            return partyGroupInvitationResponse;
        }
        throw new ServerErrorException();
    }

    public final PartyGroupResponse k(EnumC0699b scene, JoinPartyGroupRequest request) throws ServerErrorException {
        t.f(scene, "scene");
        t.f(request, "request");
        PartyGroupResponse partyGroupResponse = (PartyGroupResponse) this.authExperienceShareService.requestExperienceShareGroupJoin(scene, request).execute().body();
        if (partyGroupResponse != null) {
            return partyGroupResponse;
        }
        throw new ServerErrorException();
    }

    public final void l(LeavePartyGroupRequest request) {
        t.f(request, "request");
        this.experienceShareService.requestExperienceShareGroupLeave(request).execute().body();
    }

    public final PartyGroupResponse m(RegisterPartyGroupRequest request) throws ServerErrorException {
        t.f(request, "request");
        PartyGroupResponse partyGroupResponse = (PartyGroupResponse) this.authExperienceShareService.requestExperienceShareGroupRegister(request).execute().body();
        if (partyGroupResponse != null) {
            return partyGroupResponse;
        }
        throw new ServerErrorException();
    }

    public final PartyGroupListResponse n() throws ServerErrorException {
        PartyGroupListResponse partyGroupListResponse = (PartyGroupListResponse) this.experienceShareService.requestExperienceShareGroups().execute().body();
        if (partyGroupListResponse != null) {
            return partyGroupListResponse;
        }
        throw new ServerErrorException();
    }
}
