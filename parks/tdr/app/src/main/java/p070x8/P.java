package p070x8;

import A8.AbstractC0278m;
import D7.f0;
import Da.b;
import G7.d;
import O7.K0;
import O7.N;
import U7.C1946s;
import U7.W0;
import U7.e1;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.utils.C1294p;
import jp.tokyodisneyresort.portalapp.utils.O;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.a;
import p079za.G;
import retrofit2.Response;

/* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0011\u0018\u0000 c2\u00020\u0001:\u0001WB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010#\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\u00102\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00102\u0006\u00101\u001a\u00020\f¢\u0006\u0004\b2\u0010\u0014J\u0015\u00105\u001a\u00020\u00102\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0010¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b9\u0010\u0016J\u0015\u0010;\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u001c¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\f¢\u0006\u0004\b>\u0010\u0014J\u0015\u0010?\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\f¢\u0006\u0004\b?\u0010\u0014J\r\u0010@\u001a\u00020\u0010¢\u0006\u0004\b@\u00108J\r\u0010A\u001a\u00020\u0010¢\u0006\u0004\bA\u00108J\r\u0010B\u001a\u00020\u0010¢\u0006\u0004\bB\u00108J+\u0010D\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\bD\u0010EJ\u0015\u0010F\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\bF\u0010$J\r\u0010G\u001a\u00020\u0010¢\u0006\u0004\bG\u00108J\u0017\u0010J\u001a\u00020\u00102\b\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u0010¢\u0006\u0004\bL\u00108J#\u0010N\u001a\u00020\u00102\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010M\u001a\u00020%¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%¢\u0006\u0004\bP\u0010(J\u0015\u0010R\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020)¢\u0006\u0004\bR\u0010,J\u0017\u0010U\u001a\u00020\u00102\b\u0010T\u001a\u0004\u0018\u00010S¢\u0006\u0004\bU\u0010VR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\ba\u00108¨\u0006d"}, d2 = {"Lx8/P;", "", "LR7/e;", "entryRequestLogic", "Lp8/q;", "ticketLogic", "LT7/f;", "facilityLogic", "Lc8/e;", "myPlanLogic", "<init>", "(LR7/e;Lp8/q;LT7/f;Lc8/e;)V", "", "facilityCode", "LO7/N;", "parkType", "Lw8/b;", "m", "(Ljava/lang/String;LO7/N;)Lw8/b;", "x", "(Ljava/lang/String;)Lw8/b;", "D", "(LO7/N;)Lw8/b;", "LO7/l;", "facilityCategory", "B", "(LO7/l;)Lw8/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "H", "(Ljava/util/List;)Lw8/b;", "z", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "entryRequestFacility", "F", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "stage", "G", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "area", "C", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;)Lw8/b;", "LR7/h;", "winningEntryRequest", "I", "(LR7/h;)Lw8/b;", "matchedEntitlementId", "y", "", "isLoggedIn", "k", "(Z)Lw8/b;", "o", "()Lw8/b;", "s", "ticket", "w", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)Lw8/b;", "encryptTicketNo", "v", "A", "p", "j", "q", "selectedTickets", "n", "(LO7/N;LO7/l;Ljava/util/List;)Lw8/b;", "t", "h", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "item", "u", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)Lw8/b;", "i", "selectedStage", "J", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;)Lw8/b;", "g", "entryRequestAreaInfo", "r", "", "showId", "E", "(Ljava/lang/Long;)Lw8/b;", "a", "LR7/e;", "b", "Lp8/q;", "c", "LT7/f;", "d", "Lc8/e;", "e", "Z", "l", "fetchTicketGroupActionCreate", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class P {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final R7.e entryRequestLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p8.q ticketLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final T7.f facilityLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final c8.e myPlanLogic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isLoggedIn;

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateSelectedStageId$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class A extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ EntryRequestFacilityStage k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        A(EntryRequestFacilityStage entryRequestFacilityStage, Ca.e<? super A> eVar) {
            super(1, eVar);
            this.k = entryRequestFacilityStage;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new A(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((A) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            EntryRequestFacilityStage entryRequestFacilityStage = this.k;
            return new AbstractC0278m.SelectedStageIdUpdated(entryRequestFacilityStage != null ? entryRequestFacilityStage.in() : null);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateSelectedTicketEncryptNos$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class B extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ List<TicketGroupTicketV3> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        B(List<? extends TicketGroupTicketV3> list, Ca.e<? super B> eVar) {
            super(1, eVar);
            this.k = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new B(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((B) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            List<TicketGroupTicketV3> list = this.k;
            ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
            }
            v7.f.a.F0(arrayList);
            return new AbstractC0278m.SelectedTicketEncryptNosUpdated(arrayList);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateWinningEntryRequestGroupId$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ R7.h k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C(R7.h hVar, Ca.e<? super C> eVar) {
            super(1, eVar);
            this.k = hVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new C(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((C) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.WinningEntryRequestGroupIdUpdated(this.k.e());
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$validateTickets$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class D extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ List<TicketGroupTicketV3> k;
        final /* synthetic */ P l;
        final /* synthetic */ EntryRequestFacilityStage m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        D(List<? extends TicketGroupTicketV3> list, P p, EntryRequestFacilityStage entryRequestFacilityStage, Ca.e<? super D> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = p;
            this.m = entryRequestFacilityStage;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new D(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((D) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException {
            Object next;
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            List<TicketGroupTicketV3> list = this.k;
            ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
            }
            G7.e eVar = (G7.e) this.l.ticketLogic.C().requestTicketEntryStatus(new f0(arrayList), this.m.in()).execute().body();
            if (eVar == null) {
                throw new ServerErrorException();
            }
            List<TicketGroupTicketV3> list2 = this.k;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) obj2;
                Iterator it2 = eVar.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!C1346t.a(((EntryRequestTicketStatusInfo) next).Zm(), ticketGroupTicketV3.Zm()));
                EntryRequestTicketStatusInfo entryRequestTicketStatusInfo = (EntryRequestTicketStatusInfo) next;
                boolean z = false;
                if (entryRequestTicketStatusInfo != null && W0.d(entryRequestTicketStatusInfo)) {
                    z = true;
                }
                if (!z) {
                    arrayList2.add(obj2);
                }
            }
            return new AbstractC0278m.TicketValidated(arrayList2);
        }
    }

    /* JADX INFO: renamed from: x8.P$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$checkConflict$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1699b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ EntryRequestFacilityStage k;
        final /* synthetic */ P l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1699b(EntryRequestFacilityStage entryRequestFacilityStage, P p, Ca.e<? super C1699b> eVar) {
            super(1, eVar);
            this.k = entryRequestFacilityStage;
            this.l = p;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new C1699b(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((C1699b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.ConflictChecked(this.l.myPlanLogic.e(W0.a(this.k)));
        }
    }

    /* JADX INFO: renamed from: x8.P$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$clearSelectedShow$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1700c extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        C1700c(Ca.e<? super C1700c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new C1700c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((C1700c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return AbstractC0278m.n.a;
        }
    }

    /* JADX INFO: renamed from: x8.P$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$clearSelectedShowStageTime$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1701d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        C1701d(Ca.e<? super C1701d> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new C1701d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((C1701d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return AbstractC0278m.r.a;
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$deselectAll$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        e(Ca.e<? super e> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new e(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return AbstractC0278m.v.a;
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$fetchTicketGroupActionCreate$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        f(Ca.e<? super f> eVar) {
            super(1, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(P p) {
            p.ticketLogic.v0(p.isLoggedIn);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G j(P p, TicketGroupTicketV3 ticketGroupTicketV3) {
            p.ticketLogic.u(ticketGroupTicketV3.Zm());
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G k(P p, TicketGroupV3 ticketGroupV3) {
            p.ticketLogic.z0(ticketGroupV3.an());
            return G.a;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return P.this.new f(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List<K0> listK;
            List<p058ta.l> listK2;
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            ArrayList arrayList = new ArrayList();
            final P p = P.this;
            arrayList.add(O.c("EntryRequestScreenActionCreator", new Ka.a() { // from class: x8.Q
                @Override // Ka.a
                public final Object invoke() {
                    return P.f.i(p);
                }
            }));
            final TicketGroupV3 ticketGroupV3K = P.this.ticketLogic.K(C1294p.b());
            if (ticketGroupV3K == null || (listK = e1.m(ticketGroupV3K)) == null) {
                listK = C1321q.k();
            }
            if (ticketGroupV3K == null || (listK2 = e1.l(ticketGroupV3K)) == null) {
                listK2 = C1321q.k();
            }
            if (ticketGroupV3K != null) {
                final P p2 = P.this;
                for (final TicketGroupTicketV3 ticketGroupTicketV3 : p2.ticketLogic.E(C1321q.e(ticketGroupV3K))) {
                    if (p2.isLoggedIn) {
                        arrayList.add(O.c("EntryRequestScreenActionCreator", new Ka.a() { // from class: x8.S
                            @Override // Ka.a
                            public final Object invoke() {
                                return P.f.j(p2, ticketGroupTicketV3);
                            }
                        }));
                    }
                    p2.ticketLogic.c0(ticketGroupTicketV3.Zm());
                    p8.q.a0(p2.ticketLogic, C1321q.e(ticketGroupTicketV3.Zm()), false, 2, (Object) null);
                }
                arrayList.add(O.c("EntryRequestScreenActionCreator", new Ka.a() { // from class: x8.T
                    @Override // Ka.a
                    public final Object invoke() {
                        return P.f.k(p2, ticketGroupV3K);
                    }
                }));
            }
            v7.f.a.E1(P.this.ticketLogic.P());
            Exception excK = C1946s.k(arrayList);
            return new AbstractC0278m.TicketGroupFetched(listK2, listK, excK != null ? new B8.b(excK, new ActionCreate[]{P.this.l()}, null, 4, null) : null);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$initialize$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ N m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, N n, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return P.this.new g(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            N nK6;
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            Entertainment entertainmentM = P.this.facilityLogic.m(this.l);
            if (entertainmentM == null || (nK6 = entertainmentM.K6()) == null) {
                N n = this.m;
                nK6 = null;
                if (n != null) {
                    if (n == N.d) {
                        n = null;
                    }
                    nK6 = n;
                }
                if (nK6 == null) {
                    nK6 = N.b;
                }
            }
            return new AbstractC0278m.Initialized(entertainmentM, nK6);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$loadShows$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<TicketGroupTicketV3> k;
        final /* synthetic */ P l;
        final /* synthetic */ N m;
        final /* synthetic */ O7.l n;

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d(Long.valueOf(((EntryRequestFacilityV2) t).N9()), Long.valueOf(((EntryRequestFacilityV2) t2).N9()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(List<? extends TicketGroupTicketV3> list, P p, N n, O7.l lVar, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = p;
            this.m = n;
            this.n = lVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.k, this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            List<TicketGroupTicketV3> list = this.k;
            ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
            }
            Response responseExecute = this.l.entryRequestLogic.f().requestEntryRequestFacilities(this.m, this.n, new f0(arrayList)).execute();
            if (responseExecute.code() != 200) {
                responseExecute = null;
            }
            d dVarK = responseExecute != null ? (d) responseExecute.body() : null;
            if (dVarK != null) {
                this.l.entryRequestLogic.n(dVarK);
            }
            if (dVarK == null) {
                dVarK = C1321q.k();
            }
            N n = this.m;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : dVarK) {
                if (((EntryRequestFacilityV2) obj2).K6() == n) {
                    arrayList2.add(obj2);
                }
            }
            return new AbstractC0278m.FacilitiesGotten(C1321q.T0(arrayList2, new a()));
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$loadTickets$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class i extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        i(Ca.e<? super i> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return P.this.new i(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((i) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List<TicketGroupTicketV3> listK;
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            TicketGroupV3 ticketGroupV3K = P.this.ticketLogic.K(C1294p.b());
            if (ticketGroupV3K == null || (listK = e1.b(ticketGroupV3K)) == null) {
                listK = C1321q.k();
            }
            return new AbstractC0278m.TicketsLoaded(listK);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$selectAll$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class j extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        j(Ca.e<? super j> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new j(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((j) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return AbstractC0278m.w.a;
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$selectCheckedTickets$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class k extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        k(Ca.e<? super k> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new k(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((k) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return AbstractC0278m.C0279a.a;
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$selectEntryRequestArea$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class l extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ EntryRequestAreaInfo k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(EntryRequestAreaInfo entryRequestAreaInfo, Ca.e<? super l> eVar) {
            super(1, eVar);
            this.k = entryRequestAreaInfo;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new l(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((l) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.d(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$selectPark$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class m extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ N k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(N n, Ca.e<? super m> eVar) {
            super(1, eVar);
            this.k = n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new m(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((m) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.ParkSelected(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$selectShow$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class n extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ EntryRequestFacilityV2 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(EntryRequestFacilityV2 entryRequestFacilityV2, Ca.e<? super n> eVar) {
            super(1, eVar);
            this.k = entryRequestFacilityV2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new n(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((n) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.FacilitySelected(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$selectShowStageTime$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class o extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.entryrequest.a k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVar, Ca.e<? super o> eVar) {
            super(1, eVar);
            this.k = aVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new o(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((o) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.ShowStageTimeSelected(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$selectTicket$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class p extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ TicketGroupTicketV3 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(TicketGroupTicketV3 ticketGroupTicketV3, Ca.e<? super p> eVar) {
            super(1, eVar);
            this.k = ticketGroupTicketV3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new p(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((p) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.TicketSelected(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$selectTicket$2", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class q extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(String str, Ca.e<? super q> eVar) {
            super(1, eVar);
            this.k = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new q(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((q) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.ScannedTicketSelected(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateEntertainmentIdFromDetail$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class r extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(String str, Ca.e<? super r> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return P.this.new r(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((r) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            P7.a aVarI = P.this.facilityLogic.i(this.l);
            P7.a aVarY = P.this.facilityLogic.y(this.l);
            P7.a aVarM = P.this.facilityLogic.m(this.l);
            if (aVarI == null) {
                aVarI = aVarY != null ? aVarY : aVarM;
            }
            return new AbstractC0278m.EntertainmentIdFromDetailUpdated(aVarI != null ? aVarI.getId() : -1L);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateEntryRequestResponseEntitlementId$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class s extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(String str, Ca.e<? super s> eVar) {
            super(1, eVar);
            this.k = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new s(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((s) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.WinningEntryEntitlementIdUpdated(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateFixedTicketEncryptNos$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class t extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ List<TicketGroupTicketV3> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(List<? extends TicketGroupTicketV3> list, Ca.e<? super t> eVar) {
            super(1, eVar);
            this.k = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new t(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((t) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            List<TicketGroupTicketV3> list = this.k;
            ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
            }
            v7.f.a.F0(arrayList);
            return new AbstractC0278m.FixedTicketEncryptNosUpdated(arrayList);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateScannedTicketNo$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class u extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(String str, Ca.e<? super u> eVar) {
            super(1, eVar);
            this.k = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new u(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((u) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.ScannedTicketNoUpdated(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateSelected$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class v extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ O7.l k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(O7.l lVar, Ca.e<? super v> eVar) {
            super(1, eVar);
            this.k = lVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new v(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((v) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.FacilityCategorySelected(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateSelectedAreaId$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class w extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ EntryRequestAreaInfo k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(EntryRequestAreaInfo entryRequestAreaInfo, Ca.e<? super w> eVar) {
            super(1, eVar);
            this.k = entryRequestAreaInfo;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new w(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((w) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            EntryRequestAreaInfo entryRequestAreaInfo = this.k;
            return new AbstractC0278m.SelectedAreaIdUpdated(entryRequestAreaInfo != null ? entryRequestAreaInfo.getId() : null);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateSelectedParkType$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class x extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ N k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(N n, Ca.e<? super x> eVar) {
            super(1, eVar);
            this.k = n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new x(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((x) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new AbstractC0278m.SelectedParkTypeUpdated(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateSelectedSeatTypeInfo$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class y extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ Long l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(Long l, Ca.e<? super y> eVar) {
            super(1, eVar);
            this.l = l;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return P.this.new y(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((y) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            W wLn;
            EntryRequestSeatTypeInfo entryRequestSeatTypeInfo;
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            R7.e eVar = P.this.entryRequestLogic;
            Long l = this.l;
            EntryRequestFacilityV2 entryRequestFacilityV2G = eVar.g(l != null ? l.longValue() : 0L);
            if (entryRequestFacilityV2G == null || (wLn = entryRequestFacilityV2G.ln()) == null || (entryRequestSeatTypeInfo = (EntryRequestSeatTypeInfo) wLn.first()) == null) {
                throw new IllegalStateException();
            }
            return new AbstractC0278m.SelectedSeatTypeInfoUpdated(entryRequestSeatTypeInfo);
        }
    }

    /* JADX INFO: compiled from: EntryRequestScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestScreenActionCreator$updateSelectedShowId$1", f = "EntryRequestScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class z extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ EntryRequestFacilityV2 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(EntryRequestFacilityV2 entryRequestFacilityV2, Ca.e<? super z> eVar) {
            super(1, eVar);
            this.k = entryRequestFacilityV2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new z(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((z) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            EntryRequestFacilityV2 entryRequestFacilityV2 = this.k;
            return new AbstractC0278m.SelectedShowIdUpdated(entryRequestFacilityV2 != null ? p032kotlin.coroutines.jvm.internal.b.c(entryRequestFacilityV2.mn()) : null);
        }
    }

    public P(R7.e entryRequestLogic, p8.q ticketLogic, T7.f facilityLogic, c8.e myPlanLogic) {
        C1346t.f(entryRequestLogic, "entryRequestLogic");
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(myPlanLogic, "myPlanLogic");
        this.entryRequestLogic = entryRequestLogic;
        this.ticketLogic = ticketLogic;
        this.facilityLogic = facilityLogic;
        this.myPlanLogic = myPlanLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActionCreate l() {
        return new ActionCreate(new f(null));
    }

    public final ActionCreate A(String encryptTicketNo) {
        C1346t.f(encryptTicketNo, "encryptTicketNo");
        return new ActionCreate(new u(encryptTicketNo, null));
    }

    public final ActionCreate B(O7.l facilityCategory) {
        C1346t.f(facilityCategory, "facilityCategory");
        return new ActionCreate(new v(facilityCategory, null));
    }

    public final ActionCreate C(EntryRequestAreaInfo area) {
        return new ActionCreate(new w(area, null));
    }

    public final ActionCreate D(N parkType) {
        C1346t.f(parkType, "parkType");
        return new ActionCreate(new x(parkType, null));
    }

    public final ActionCreate E(Long showId) {
        return new ActionCreate(new y(showId, null));
    }

    public final ActionCreate F(EntryRequestFacilityV2 entryRequestFacility) {
        return new ActionCreate(new z(entryRequestFacility, null));
    }

    public final ActionCreate G(EntryRequestFacilityStage stage) {
        return new ActionCreate(new A(stage, null));
    }

    public final ActionCreate H(List<? extends TicketGroupTicketV3> tickets) {
        C1346t.f(tickets, "tickets");
        return new ActionCreate(new B(tickets, null));
    }

    public final ActionCreate I(R7.h winningEntryRequest) {
        C1346t.f(winningEntryRequest, "winningEntryRequest");
        return new ActionCreate(new C(winningEntryRequest, null));
    }

    public final ActionCreate J(List<? extends TicketGroupTicketV3> selectedTickets, EntryRequestFacilityStage selectedStage) {
        C1346t.f(selectedTickets, "selectedTickets");
        C1346t.f(selectedStage, "selectedStage");
        return new ActionCreate(new D(selectedTickets, this, selectedStage, null));
    }

    public final ActionCreate g(EntryRequestFacilityStage stage) {
        C1346t.f(stage, "stage");
        return new ActionCreate(new C1699b(stage, this, null));
    }

    public final ActionCreate h() {
        return new ActionCreate(new C1700c(null));
    }

    public final ActionCreate i() {
        return new ActionCreate(new C1701d(null));
    }

    public final ActionCreate j() {
        return new ActionCreate(new e(null));
    }

    public final ActionCreate k(boolean isLoggedIn) {
        this.isLoggedIn = isLoggedIn;
        return l();
    }

    public final ActionCreate m(String facilityCode, N parkType) {
        return new ActionCreate(new g(facilityCode, parkType, null));
    }

    public final ActionCreate n(N parkType, O7.l facilityCategory, List<? extends TicketGroupTicketV3> selectedTickets) {
        C1346t.f(parkType, "parkType");
        C1346t.f(facilityCategory, "facilityCategory");
        C1346t.f(selectedTickets, "selectedTickets");
        return new ActionCreate(new h(selectedTickets, this, parkType, facilityCategory, null));
    }

    public final ActionCreate o() {
        return new ActionCreate(new i(null));
    }

    public final ActionCreate p() {
        return new ActionCreate(new j(null));
    }

    public final ActionCreate q() {
        return new ActionCreate(new k(null));
    }

    public final ActionCreate r(EntryRequestAreaInfo entryRequestAreaInfo) {
        C1346t.f(entryRequestAreaInfo, "entryRequestAreaInfo");
        return new ActionCreate(new l(entryRequestAreaInfo, null));
    }

    public final ActionCreate s(N parkType) {
        C1346t.f(parkType, "parkType");
        return new ActionCreate(new m(parkType, null));
    }

    public final ActionCreate t(EntryRequestFacilityV2 entryRequestFacility) {
        C1346t.f(entryRequestFacility, "entryRequestFacility");
        return new ActionCreate(new n(entryRequestFacility, null));
    }

    public final ActionCreate u(jp.tokyodisneyresort.portalapp.ui.entryrequest.a item) {
        return new ActionCreate(new o(item, null));
    }

    public final ActionCreate v(String encryptTicketNo) {
        C1346t.f(encryptTicketNo, "encryptTicketNo");
        return new ActionCreate(new q(encryptTicketNo, null));
    }

    public final ActionCreate w(TicketGroupTicketV3 ticket) {
        C1346t.f(ticket, "ticket");
        return new ActionCreate(new p(ticket, null));
    }

    public final ActionCreate x(String facilityCode) {
        return new ActionCreate(new r(facilityCode, null));
    }

    public final ActionCreate y(String matchedEntitlementId) {
        C1346t.f(matchedEntitlementId, "matchedEntitlementId");
        return new ActionCreate(new s(matchedEntitlementId, null));
    }

    public final ActionCreate z(List<? extends TicketGroupTicketV3> tickets) {
        C1346t.f(tickets, "tickets");
        return new ActionCreate(new t(tickets, null));
    }
}
