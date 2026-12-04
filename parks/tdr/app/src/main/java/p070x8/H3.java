package p070x8;

import A8.f0;
import O7.K0;
import O7.N;
import O7.v0;
import U7.C1946s;
import U7.e1;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.utils.C1294p;
import jp.tokyodisneyresort.portalapp.utils.O;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;
import p8.q;
import q8.a;

/* JADX INFO: compiled from: TpsTicketSelectActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u0000 \u00112\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u0014J\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u0014J\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0014¨\u0006+"}, d2 = {"Lx8/H3;", "", "Lp8/q;", "ticketLogic", "Lq8/a;", "ticketAndHistoryLogic", "<init>", "(Lp8/q;Lq8/a;)V", "LO7/N;", "parkType", "Lw8/b;", "k", "(LO7/N;)Lw8/b;", "", "isInPark", "isLoggedIn", "selectedParkType", "f", "(ZZLO7/N;)Lw8/b;", "i", "()Lw8/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "m", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)Lw8/b;", "", "encryptTicketNo", "o", "(Ljava/lang/String;)Lw8/b;", "j", "l", "n", "a", "Lp8/q;", "b", "Lq8/a;", "c", "Z", "d", "e", "LO7/N;", "h", "fetchTicketsActionCreate", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class H3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a ticketAndHistoryLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isInPark;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isLoggedIn;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private N selectedParkType;

    /* JADX INFO: compiled from: TpsTicketSelectActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsTicketSelectActionCreator$fetchTicketsActionCreate$1", f = "TpsTicketSelectActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(H3 h3) {
            h3.ticketLogic.v0(h3.isLoggedIn);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G j(H3 h3, TicketGroupTicketV3 ticketGroupTicketV3) {
            h3.ticketLogic.u(ticketGroupTicketV3.Zm());
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G k(H3 h3, TicketGroupV3 ticketGroupV3) {
            h3.ticketLogic.z0(C1321q.c1(ticketGroupV3.an()));
            return G.a;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return H3.this.new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List<p058ta.l> listK;
            List<K0> listK2;
            Boolean boolA;
            Boolean boolA2;
            W wAn;
            boolean z;
            W wAn2;
            boolean z2;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            ArrayList arrayList = new ArrayList();
            final H3 h3 = H3.this;
            arrayList.add(O.c("TpsTicketSelectActionCreator", new Ka.a() { // from class: x8.I3
                @Override // Ka.a
                public final Object invoke() {
                    return H3.b.i(h3);
                }
            }));
            final TicketGroupV3 ticketGroupV3K = H3.this.ticketLogic.K(C1294p.b());
            if (ticketGroupV3K == null || (listK = e1.l(ticketGroupV3K)) == null) {
                listK = C1321q.k();
            }
            if (ticketGroupV3K == null || (listK2 = e1.m(ticketGroupV3K)) == null) {
                listK2 = C1321q.k();
            }
            if (ticketGroupV3K != null) {
                final H3 h4 = H3.this;
                for (final TicketGroupTicketV3 ticketGroupTicketV3 : h4.ticketLogic.E(C1321q.e(ticketGroupV3K))) {
                    if (h4.isLoggedIn) {
                        arrayList.add(O.c("TpsTicketSelectActionCreator", new Ka.a() { // from class: x8.J3
                            @Override // Ka.a
                            public final Object invoke() {
                                return H3.b.j(h4, ticketGroupTicketV3);
                            }
                        }));
                    }
                    h4.ticketLogic.c0(ticketGroupTicketV3.Zm());
                    q.a0(h4.ticketLogic, C1321q.e(ticketGroupTicketV3.Zm()), false, 2, (Object) null);
                }
                arrayList.add(O.c("TpsTicketSelectActionCreator", new Ka.a() { // from class: x8.K3
                    @Override // Ka.a
                    public final Object invoke() {
                        return H3.b.k(h4, ticketGroupV3K);
                    }
                }));
            }
            v7.f.a.E1(H3.this.ticketLogic.P());
            N n = H3.this.selectedParkType;
            if (n == null) {
                if (H3.this.isInPark) {
                    n = N.b;
                } else {
                    if (ticketGroupV3K == null || (wAn2 = ticketGroupV3K.an()) == null) {
                        boolA = null;
                    } else {
                        if (wAn2.isEmpty()) {
                            z2 = false;
                            break;
                        }
                        Iterator it = wAn2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) it.next()).bn();
                            if (ticketInfoV7Bn != null && e1.F(ticketInfoV7Bn)) {
                                z2 = true;
                                break;
                            }
                        }
                        boolA = p032kotlin.coroutines.jvm.internal.b.a(z2);
                    }
                    if (ticketGroupV3K == null || (wAn = ticketGroupV3K.an()) == null) {
                        boolA2 = null;
                    } else {
                        if (wAn.isEmpty()) {
                            z = false;
                            break;
                        }
                        Iterator it2 = wAn.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = false;
                                break;
                            }
                            TicketInfoV7 ticketInfoV7Bn2 = ((TicketGroupTicketV3) it2.next()).bn();
                            if (ticketInfoV7Bn2 != null && e1.G(ticketInfoV7Bn2)) {
                                z = true;
                                break;
                            }
                        }
                        boolA2 = p032kotlin.coroutines.jvm.internal.b.a(z);
                    }
                    n = (C1346t.a(boolA, p032kotlin.coroutines.jvm.internal.b.a(false)) && C1346t.a(boolA2, p032kotlin.coroutines.jvm.internal.b.a(true))) ? N.c : N.b;
                }
            }
            Exception excK = C1946s.k(arrayList);
            return new f0.TicketsFetched(n, listK, listK2, excK != null ? new B8.b(excK, new ActionCreate[]{H3.this.h()}, null, 4, null) : null);
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsTicketSelectActionCreator$loadTickets$1", f = "TpsTicketSelectActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable h(TicketGroupTicketV3 ticketGroupTicketV3) {
            TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
            return Boolean.valueOf((ticketInfoV7Bn != null ? ticketInfoV7Bn.on() : null) != v0.c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable i(TicketGroupTicketV3 ticketGroupTicketV3) {
            Date dateNn;
            TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
            return Long.valueOf(-((ticketInfoV7Bn == null || (dateNn = ticketInfoV7Bn.nn()) == null) ? Long.MAX_VALUE : dateNn.getTime()));
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return H3.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            TicketGroupV3 ticketGroupV3K = H3.this.ticketLogic.K(C1294p.b());
            if (ticketGroupV3K == null) {
                ticketGroupV3K = new TicketGroupV3((Date) null, (W) null, 3, (C1338k) null);
            }
            return new f0.TicketsLoaded(C1321q.T0(ticketGroupV3K.an(), Ba.a.b(new Ka.l() { // from class: x8.L3
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return H3.c.h((TicketGroupTicketV3) obj2);
                }
            }, new Ka.l() { // from class: x8.M3
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return H3.c.i((TicketGroupTicketV3) obj2);
                }
            })));
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsTicketSelectActionCreator$selectCheckedTicket$1", f = "TpsTicketSelectActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        d(Ca.e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(eVar);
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
            s.b(obj);
            return f0.a.a;
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsTicketSelectActionCreator$selectPark$1", f = "TpsTicketSelectActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ N k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(N n, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.k = n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new e(this.k, eVar);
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
            s.b(obj);
            return new f0.ParkSelected(this.k);
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsTicketSelectActionCreator$selectScannedTicket$1", f = "TpsTicketSelectActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        f(Ca.e<? super f> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return f0.e.a;
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsTicketSelectActionCreator$selectTicket$1", f = "TpsTicketSelectActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ TicketGroupTicketV3 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(TicketGroupTicketV3 ticketGroupTicketV3, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.k = ticketGroupTicketV3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new g(this.k, eVar);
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
            s.b(obj);
            return new f0.TicketSelected(this.k);
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsTicketSelectActionCreator$startRefreshing$1", f = "TpsTicketSelectActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        h(Ca.e<? super h> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(eVar);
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
            s.b(obj);
            return new f0.Reloaded(true);
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsTicketSelectActionCreator$updateScannedTicketNo$1", f = "TpsTicketSelectActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class i extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, Ca.e<? super i> eVar) {
            super(1, eVar);
            this.k = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new i(this.k, eVar);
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
            s.b(obj);
            return new f0.ScannedTicketNumberUpdated(this.k);
        }
    }

    public H3(q ticketLogic, a ticketAndHistoryLogic) {
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        this.ticketLogic = ticketLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
    }

    public static /* synthetic */ ActionCreate g(H3 h3, boolean z, boolean z2, N n, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            n = null;
        }
        return h3.f(z, z2, n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActionCreate h() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate f(boolean isInPark, boolean isLoggedIn, N selectedParkType) {
        this.isInPark = isInPark;
        this.isLoggedIn = isLoggedIn;
        this.selectedParkType = selectedParkType;
        return h();
    }

    public final ActionCreate i() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate j() {
        return new ActionCreate(new d(null));
    }

    public final ActionCreate k(N parkType) {
        C1346t.f(parkType, "parkType");
        return new ActionCreate(new e(parkType, null));
    }

    public final ActionCreate l() {
        return new ActionCreate(new f(null));
    }

    public final ActionCreate m(TicketGroupTicketV3 ticket) {
        C1346t.f(ticket, "ticket");
        return new ActionCreate(new g(ticket, null));
    }

    public final ActionCreate n() {
        return new ActionCreate(new h(null));
    }

    public final ActionCreate o(String encryptTicketNo) {
        C1346t.f(encryptTicketNo, "encryptTicketNo");
        return new ActionCreate(new i(encryptTicketNo, null));
    }
}
