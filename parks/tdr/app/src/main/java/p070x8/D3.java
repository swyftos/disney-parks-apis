package p070x8;

import A8.d0;
import D7.j;
import U7.l;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p052ra.I;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;
import p8.q;

/* JADX INFO: compiled from: TicketDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000f¢\u0006\u0004\b$\u0010#J\u0015\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lx8/D3;", "", "Lp8/q;", "ticketLogic", "LU7/l;", "fastPassLogic", "<init>", "(Lp8/q;LU7/l;)V", "Ljava/util/Date;", "date", "", "", "targetTicketEncryptNos", "", "isLoggedIn", "Lw8/b;", "f", "(Ljava/util/Date;Ljava/util/List;Z)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "selectedTicketGroup", "LG7/g;", "ticketInfo", "j", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;LG7/g;)Lw8/b;", "Lra/I;", "displayedViewType", "c", "(Lra/I;)Lw8/b;", "needsAnimation", "d", "(Z)Lw8/b;", "encryptTicketNo", "h", "(Ljava/lang/String;)Lw8/b;", "e", "()Lw8/b;", "g", "LD7/j;", "ticketInfoForm", "i", "(LD7/j;)Lw8/b;", "a", "Lp8/q;", "b", "LU7/l;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class D3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: compiled from: TicketDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketDetailScreenActionCreator$changeDisplayedViewType$1", f = "TicketDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ I k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(I i, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.k = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new d0.ViewTypeDisplayed(this.k);
        }
    }

    /* JADX INFO: compiled from: TicketDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketDetailScreenActionCreator$changeNicknameAnimationNeedFlag$1", f = "TicketDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.k = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(this.k, eVar);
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
            s.b(obj);
            return new d0.NicknameAnimationNeeded(this.k);
        }
    }

    /* JADX INFO: compiled from: TicketDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketDetailScreenActionCreator$clearOpenTicketsChangeAbility$1", f = "TicketDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(eVar);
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
            return new d0.OpenTicketsAbilityCanChanged(false);
        }
    }

    /* JADX INFO: compiled from: TicketDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketDetailScreenActionCreator$getTicketGroups$1", f = "TicketDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ Date l;
        final /* synthetic */ List<String> m;
        final /* synthetic */ boolean n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Date date, List<String> list, boolean z, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.l = date;
            this.m = list;
            this.n = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return D3.this.new d(this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            W w;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            TicketGroupV3 ticketGroupV3K = D3.this.ticketLogic.K(this.l);
            if (ticketGroupV3K != null) {
                D3 d3 = D3.this;
                d3.ticketLogic.t0(C1321q.e(ticketGroupV3K), this.n);
            }
            TicketGroupV3 ticketGroupV3K2 = D3.this.ticketLogic.K(this.l);
            if (!this.m.isEmpty() && ticketGroupV3K2 != null) {
                W wAn = ticketGroupV3K2.an();
                if (wAn != null) {
                    List<String> list = this.m;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : wAn) {
                        if (list.contains(((TicketGroupTicketV3) obj2).Zm())) {
                            arrayList.add(obj2);
                        }
                    }
                    TicketGroupTicketV3[] ticketGroupTicketV3Arr = (TicketGroupTicketV3[]) arrayList.toArray(new TicketGroupTicketV3[0]);
                    w = new W(Arrays.copyOf(ticketGroupTicketV3Arr, ticketGroupTicketV3Arr.length));
                } else {
                    w = new W();
                }
                ticketGroupV3K2.cn(w);
            }
            if (ticketGroupV3K2 == null) {
                ticketGroupV3K2 = new TicketGroupV3((Date) null, (W) null, 3, (C1338k) null);
            }
            return new d0.TicketGroupSelected(ticketGroupV3K2);
        }
    }

    /* JADX INFO: compiled from: TicketDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketDetailScreenActionCreator$requestFastPassEntitlements$1", f = "TicketDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        e(Ca.e<? super e> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return D3.this.new e(eVar);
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
            return new d0.FastPassEntitlementResponseRequested(D3.this.fastPassLogic.z());
        }
    }

    /* JADX INFO: compiled from: TicketDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketDetailScreenActionCreator$requestOpenTicketsChangeAbility$1", f = "TicketDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return D3.this.new f(this.l, eVar);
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
            D3.this.ticketLogic.g0(this.l);
            return new d0.OpenTicketsAbilityCanChanged(true);
        }
    }

    /* JADX INFO: compiled from: TicketDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketDetailScreenActionCreator$requestTicketInfo$1", f = "TicketDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ j l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(j jVar, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.l = jVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return D3.this.new g(this.l, eVar);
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
            return new d0.TicketInfoRequested(D3.this.ticketLogic.k0(this.l));
        }
    }

    /* JADX INFO: compiled from: TicketDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketDetailScreenActionCreator$updateSelectedTicketGroup$1", f = "TicketDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ G7.g k;
        final /* synthetic */ TicketGroupV3 l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(G7.g gVar, TicketGroupV3 ticketGroupV3, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.k = gVar;
            this.l = ticketGroupV3;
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
            List<TicketInfoV7> listB;
            W<TicketGroupTicketV3> wAn;
            List<TicketInfoV7> listA;
            W<TicketGroupTicketV3> wAn2;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            G7.g gVar = this.k;
            if (gVar != null && (listA = gVar.a()) != null) {
                TicketGroupV3 ticketGroupV3 = this.l;
                for (TicketInfoV7 ticketInfoV7 : listA) {
                    if (ticketGroupV3 != null && (wAn2 = ticketGroupV3.an()) != null) {
                        for (TicketGroupTicketV3 ticketGroupTicketV3 : wAn2) {
                            TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
                            if (C1346t.a(ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null, ticketInfoV7.eh())) {
                                ticketGroupTicketV3.dn(ticketInfoV7);
                            }
                        }
                    }
                }
            }
            G7.g gVar2 = this.k;
            if (gVar2 != null && (listB = gVar2.b()) != null) {
                TicketGroupV3 ticketGroupV4 = this.l;
                for (TicketInfoV7 ticketInfoV8 : listB) {
                    if (ticketGroupV4 != null && (wAn = ticketGroupV4.an()) != null) {
                        for (TicketGroupTicketV3 ticketGroupTicketV4 : wAn) {
                            TicketInfoV7 ticketInfoV7Bn2 = ticketGroupTicketV4.bn();
                            if (C1346t.a(ticketInfoV7Bn2 != null ? ticketInfoV7Bn2.eh() : null, ticketInfoV8.eh())) {
                                ticketGroupTicketV4.dn(ticketInfoV8);
                            }
                        }
                    }
                }
            }
            TicketGroupV3 ticketGroupV5 = this.l;
            if (ticketGroupV5 == null) {
                ticketGroupV5 = new TicketGroupV3((Date) null, (W) null, 3, (C1338k) null);
            }
            return new d0.TicketGroupSelected(ticketGroupV5);
        }
    }

    public D3(q ticketLogic, l fastPassLogic) {
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(fastPassLogic, "fastPassLogic");
        this.ticketLogic = ticketLogic;
        this.fastPassLogic = fastPassLogic;
    }

    public final ActionCreate c(I displayedViewType) {
        C1346t.f(displayedViewType, "displayedViewType");
        return new ActionCreate(new a(displayedViewType, null));
    }

    public final ActionCreate d(boolean needsAnimation) {
        return new ActionCreate(new b(needsAnimation, null));
    }

    public final ActionCreate e() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate f(Date date, List<String> targetTicketEncryptNos, boolean isLoggedIn) {
        C1346t.f(date, "date");
        C1346t.f(targetTicketEncryptNos, "targetTicketEncryptNos");
        return new ActionCreate(new d(date, targetTicketEncryptNos, isLoggedIn, null));
    }

    public final ActionCreate g() {
        return new ActionCreate(new e(null));
    }

    public final ActionCreate h(String encryptTicketNo) {
        C1346t.f(encryptTicketNo, "encryptTicketNo");
        return new ActionCreate(new f(encryptTicketNo, null));
    }

    public final ActionCreate i(j ticketInfoForm) {
        C1346t.f(ticketInfoForm, "ticketInfoForm");
        return new ActionCreate(new g(ticketInfoForm, null));
    }

    public final ActionCreate j(TicketGroupV3 selectedTicketGroup, G7.g ticketInfo) {
        return new ActionCreate(new h(ticketInfo, selectedTicketGroup, null));
    }
}
