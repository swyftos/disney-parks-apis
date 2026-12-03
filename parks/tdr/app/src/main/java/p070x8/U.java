package p070x8;

import A8.AbstractC0282n;
import D7.V;
import U7.C1940p;
import io.realm.W;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupListResponse;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.O;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p000a9.J;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import q8.a;
import retrofit2.Response;

/* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00112\u00020\u0001:\u0001;B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0012J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b&\u0010!J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u001e¢\u0006\u0004\b,\u0010!J\u0015\u0010.\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u001e¢\u0006\u0004\b.\u0010!J\u0015\u00100\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u001e¢\u0006\u0004\b0\u0010!J\u0015\u00101\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u001e¢\u0006\u0004\b1\u0010!J\u0015\u00102\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u001e¢\u0006\u0004\b2\u0010!J\u0015\u00105\u001a\u00020\u000e2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\u000e2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lx8/U;", "", "LS7/b;", "experienceShareLogic", "Le8/n;", "onlineCheckInLogic", "Lq8/a;", "ticketAndHistoryLogic", "<init>", "(LS7/b;Le8/n;Lq8/a;)V", "Ljava/util/Date;", "date", "", "isGroupDissolve", "Lw8/b;", "p", "(Ljava/util/Date;Z)Lw8/b;", "d", "()Lw8/b;", "n", "requestErrorIgnored", "h", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "group", "t", "(Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)Lw8/b;", "registerDate", "m", "(Ljava/util/Date;)Lw8/b;", "", "groupUuid", "k", "(Ljava/lang/String;)Lw8/b;", "", "userUuids", "l", "(Ljava/lang/String;Ljava/util/List;)Lw8/b;", "j", "La9/J;", "mode", "u", "(La9/J;)Lw8/b;", "id", "s", "smartKeyId", "g", "reservationNumber", "r", "f", "i", "LD7/r;", "onlineCheckInGroupAssignRequest", "o", "(LD7/r;)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "v", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)Lw8/b;", "a", "LS7/b;", "b", "Le8/n;", "c", "Lq8/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class U {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final S7.b experienceShareLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final e8.n onlineCheckInLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final a ticketAndHistoryLogic;

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$fetchTicketAndHistories$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U.this.new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            U.this.ticketAndHistoryLogic.i(U.this.ticketAndHistoryLogic.f());
            U.this.ticketAndHistoryLogic.k(true);
            U.this.ticketAndHistoryLogic.j();
            U.this.ticketAndHistoryLogic.g(U.this.ticketAndHistoryLogic.c());
            U.this.ticketAndHistoryLogic.h(U.this.ticketAndHistoryLogic.d());
            return new AbstractC0282n.TicketAndHistoriesUpdated(false);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$getExperienceShareGroups$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            W wK;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            PartyGroupListResponse partyGroupListResponseE = U.this.experienceShareLogic.e();
            if (partyGroupListResponseE == null || (wK = partyGroupListResponseE.Zm()) == null) {
                wK = C1321q.k();
            }
            return new AbstractC0282n.ExperienceShareGroupsRequested(wK);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$getOnlineCheckInGroup$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U.this.new d(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0282n.OnlineCheckInGroupGot(U.this.onlineCheckInLogic.I(this.l));
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$getSmartKey$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U.this.new e(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0282n.SmartKeyGot(U.this.onlineCheckInLogic.K(this.l));
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$requestAndGetSpecificDayExperienceShareGroup$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean k;
        final /* synthetic */ U l;
        final /* synthetic */ Date m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z, U u, Date date, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.k = z;
            this.l = u;
            this.m = date;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
        public static final G f(U u) throws ServerErrorException, IOException {
            Response responseExecute = u.experienceShareLogic.g().requestExperienceShareGroups().execute();
            if (responseExecute.code() != 200) {
                responseExecute = null;
            }
            if (responseExecute != null) {
                PartyGroupListResponse partyGroupListResponse = (PartyGroupListResponse) responseExecute.body();
                if (partyGroupListResponse == null) {
                    throw new ServerErrorException();
                }
                u.experienceShareLogic.b(partyGroupListResponse);
            }
            return G.a;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object next;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            Object obj2 = null;
            if (!this.k) {
                PartyGroupListResponse partyGroupListResponseN = this.l.experienceShareLogic.n();
                this.l.experienceShareLogic.b(partyGroupListResponseN);
                W wZm = partyGroupListResponseN.Zm();
                Date date = this.m;
                Iterator it = wZm.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (C1940p.l(((PartyGroup) next).Zm(), date)) {
                        return new AbstractC0282n.SpecificDateExperienceShareGroupRequestedAndGot((PartyGroup) next, null);
                    }
                }
                next = null;
                return new AbstractC0282n.SpecificDateExperienceShareGroupRequestedAndGot((PartyGroup) next, null);
            }
            final U u = this.l;
            Exception excC = O.c("ExperienceShareScreenActionCreator", new Ka.a() { // from class: x8.V
                @Override // Ka.a
                public final Object invoke() {
                    return U.f.f(u);
                }
            });
            PartyGroupListResponse partyGroupListResponseE = this.l.experienceShareLogic.e();
            if (partyGroupListResponseE == null) {
                partyGroupListResponseE = new PartyGroupListResponse((W) null, 1, (C1338k) null);
            }
            W wZm2 = partyGroupListResponseE.Zm();
            Date date2 = this.m;
            for (Object obj3 : wZm2) {
                if (C1940p.l(((PartyGroup) obj3).Zm(), date2)) {
                    obj2 = obj3;
                    break;
                }
            }
            return new AbstractC0282n.SpecificDateExperienceShareGroupRequestedAndGot((PartyGroup) obj2, excC);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$requestAndSaveOnlineCheckInGroup$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U.this.new g(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            OnlineCheckinGroup onlineCheckinGroupZm = U.this.onlineCheckInLogic.c0(this.l).Zm();
            if (onlineCheckinGroupZm != null) {
                U.this.onlineCheckInLogic.g0(onlineCheckinGroupZm);
            }
            return new AbstractC0282n.OnlineCheckInGroupGot(onlineCheckinGroupZm);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$requestExperienceShareGroupDissolve$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ U l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str, U u, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = u;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            this.l.experienceShareLogic.i(new D7.d(this.k));
            return new AbstractC0282n.ExperienceShareGroupDissolveRequested(true);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$requestExperienceShareGroupInvite$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class i extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ U l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, U u, Ca.e<? super i> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = u;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new i(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((i) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0282n.ExperienceShareGroupInviteRequested(this.l.experienceShareLogic.j(new D7.k(this.k)));
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$requestExperienceShareGroupLeave$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class j extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ U l;
        final /* synthetic */ List<String> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, U u, List<String> list, Ca.e<? super j> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = u;
            this.m = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new j(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((j) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            String str = this.k;
            W w = new W();
            Iterator<T> it = this.m.iterator();
            while (it.hasNext()) {
                w.add(new RealmString((String) it.next()));
            }
            this.l.experienceShareLogic.l(new D7.m(str, w));
            return new AbstractC0282n.ExperienceShareGroupLeaveRequested(true);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$requestExperienceShareGroupRegister$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class k extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ Date k;
        final /* synthetic */ U l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Date date, U u, Ca.e<? super k> eVar) {
            super(1, eVar);
            this.k = date;
            this.l = u;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new k(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((k) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            PartyGroup partyGroupZm = this.l.experienceShareLogic.m(new V(this.k)).Zm();
            if (partyGroupZm == null) {
                partyGroupZm = new PartyGroup((String) null, (Date) null, (W) null, 7, (C1338k) null);
            }
            return new AbstractC0282n.ExperienceShareGroupRegisterRequested(partyGroupZm);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$requestExperienceShareGroups$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class l extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        l(Ca.e<? super l> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U.this.new l(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((l) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            PartyGroupListResponse partyGroupListResponseN = U.this.experienceShareLogic.n();
            U.this.experienceShareLogic.b(partyGroupListResponseN);
            return new AbstractC0282n.ExperienceShareGroupsRequested(partyGroupListResponseN.Zm());
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$requestOnlineCheckInGroupMembersUpdate$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class m extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ D7.r l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(D7.r rVar, Ca.e<? super m> eVar) {
            super(1, eVar);
            this.l = rVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U.this.new m(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((m) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0282n.OnlineCheckInGroupMembersUpdateRequested(U.this.onlineCheckInLogic.d0(this.l));
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$requestTicketAndHistories$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class n extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ Date l;
        final /* synthetic */ boolean m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(Date date, boolean z, Ca.e<? super n> eVar) {
            super(1, eVar);
            this.l = date;
            this.m = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U.this.new n(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((n) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            U.this.ticketAndHistoryLogic.f();
            U.this.ticketAndHistoryLogic.a();
            U.this.ticketAndHistoryLogic.b(this.l);
            U.this.ticketAndHistoryLogic.c();
            U.this.ticketAndHistoryLogic.d();
            return new AbstractC0282n.TicketAndHistoriesUpdated(this.m);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$saveReservationNumber$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class o extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(String str, Ca.e<? super o> eVar) {
            super(1, eVar);
            this.k = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new o(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((o) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0282n.ReservationNumberSaved(this.k);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$saveSmartKeyId$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class p extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(String str, Ca.e<? super p> eVar) {
            super(1, eVar);
            this.k = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new p(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((p) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0282n.SmartKeyIdSaved(this.k);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$setExperienceShareGroup$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class q extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ PartyGroup k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(PartyGroup partyGroup, Ca.e<? super q> eVar) {
            super(1, eVar);
            this.k = partyGroup;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new q(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((q) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0282n.SpecificDateExperienceShareGroupRequestedAndGot(this.k, null);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$setExperienceShareGroupMemberListMode$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class r extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ J k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(J j, Ca.e<? super r> eVar) {
            super(1, eVar);
            this.k = j;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new r(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((r) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0282n.ExperienceShareGroupMemberListModeChanged(this.k);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ExperienceShareScreenActionCreator$setOnlineCheckInGroup$1", f = "ExperienceShareScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class s extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ OnlineCheckinGroup k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(OnlineCheckinGroup onlineCheckinGroup, Ca.e<? super s> eVar) {
            super(1, eVar);
            this.k = onlineCheckinGroup;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new s(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((s) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0282n.OnlineCheckInGroupGot(this.k);
        }
    }

    public U(S7.b experienceShareLogic, e8.n onlineCheckInLogic, a ticketAndHistoryLogic) {
        C1346t.f(experienceShareLogic, "experienceShareLogic");
        C1346t.f(onlineCheckInLogic, "onlineCheckInLogic");
        C1346t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        this.experienceShareLogic = experienceShareLogic;
        this.onlineCheckInLogic = onlineCheckInLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
    }

    public static /* synthetic */ ActionCreate q(U u, Date date, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return u.p(date, z);
    }

    public final ActionCreate d() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate e() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate f(String reservationNumber) {
        C1346t.f(reservationNumber, "reservationNumber");
        return new ActionCreate(new d(reservationNumber, null));
    }

    public final ActionCreate g(String smartKeyId) {
        C1346t.f(smartKeyId, "smartKeyId");
        return new ActionCreate(new e(smartKeyId, null));
    }

    public final ActionCreate h(Date date, boolean requestErrorIgnored) {
        C1346t.f(date, "date");
        return new ActionCreate(new f(requestErrorIgnored, this, date, null));
    }

    public final ActionCreate i(String reservationNumber) {
        C1346t.f(reservationNumber, "reservationNumber");
        return new ActionCreate(new g(reservationNumber, null));
    }

    public final ActionCreate j(String groupUuid) {
        C1346t.f(groupUuid, "groupUuid");
        return new ActionCreate(new h(groupUuid, this, null));
    }

    public final ActionCreate k(String groupUuid) {
        C1346t.f(groupUuid, "groupUuid");
        return new ActionCreate(new i(groupUuid, this, null));
    }

    public final ActionCreate l(String groupUuid, List<String> userUuids) {
        C1346t.f(groupUuid, "groupUuid");
        C1346t.f(userUuids, "userUuids");
        return new ActionCreate(new j(groupUuid, this, userUuids, null));
    }

    public final ActionCreate m(Date registerDate) {
        C1346t.f(registerDate, "registerDate");
        return new ActionCreate(new k(registerDate, this, null));
    }

    public final ActionCreate n() {
        return new ActionCreate(new l(null));
    }

    public final ActionCreate o(D7.r onlineCheckInGroupAssignRequest) {
        C1346t.f(onlineCheckInGroupAssignRequest, "onlineCheckInGroupAssignRequest");
        return new ActionCreate(new m(onlineCheckInGroupAssignRequest, null));
    }

    public final ActionCreate p(Date date, boolean isGroupDissolve) {
        C1346t.f(date, "date");
        return new ActionCreate(new n(date, isGroupDissolve, null));
    }

    public final ActionCreate r(String reservationNumber) {
        C1346t.f(reservationNumber, "reservationNumber");
        return new ActionCreate(new o(reservationNumber, null));
    }

    public final ActionCreate s(String id) {
        C1346t.f(id, "id");
        return new ActionCreate(new p(id, null));
    }

    public final ActionCreate t(PartyGroup group) {
        C1346t.f(group, "group");
        return new ActionCreate(new q(group, null));
    }

    public final ActionCreate u(J mode) {
        C1346t.f(mode, "mode");
        return new ActionCreate(new r(mode, null));
    }

    public final ActionCreate v(OnlineCheckinGroup onlineCheckInGroup) {
        C1346t.f(onlineCheckInGroup, "onlineCheckInGroup");
        return new ActionCreate(new s(onlineCheckInGroup, null));
    }
}
