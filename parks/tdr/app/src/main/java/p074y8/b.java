package p074y8;

import A8.AbstractC0287t;
import A8.H;
import G7.F;
import M8.d;
import T7.f;
import U7.C1946s;
import U7.e1;
import U7.l;
import h8.k;
import i8.h;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.utils.C1294p;
import jp.tokyodisneyresort.portalapp.utils.O;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.N;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;
import p8.a;
import p8.q;

/* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u0000 R2\u00020\u0001:\u0001RJ-\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010\u001eJ\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010\u001eJ\u000f\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010\u001eJ\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u001eJ\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u001eJ+\u0010(\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u001e\u0010O\u001a\u0004\u0018\u00010J8&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00108&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00108&@&X¦\u000e¢\u0006\f\u001a\u0004\bT\u0010Q\"\u0004\bU\u0010SR\u0014\u0010W\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010\u001e¨\u0006X"}, d2 = {"Ly8/b;", "", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTickets", "Lp8/a;", "y", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;)Ljava/util/List;", "LO7/N;", "parkType", "Lw8/b;", "r", "(LO7/N;)Lw8/b;", "categoryType", "", "facilityCode", "mobileOrderId", "c", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "s", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Lw8/b;", "ticket", "D", "(Lp8/a;)Lw8/b;", "encryptTicketNo", "g", "(Ljava/lang/String;)Lw8/b;", "q", "()Lw8/b;", "l", "n", "k", "C", "z", "e", "t", "i", "orderId", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "LU7/l;", "B", "()LU7/l;", "fastPassLogic", "Lh8/k;", "x", "()Lh8/k;", "premierAccessLogic", "Lp8/q;", "o", "()Lp8/q;", "ticketLogic", "LT7/f;", "E", "()LT7/f;", "facilityLogic", "Lq8/a;", "j", "()Lq8/a;", "ticketAndHistoryLogic", "Li8/h;", "G", "()Li8/h;", "priorityPassLogic", "Lb8/f;", "w", "()Lb8/f;", "mobileOrderLogic", "LM8/d;", "A", "()LM8/d;", "serviceType", "LO7/l;", "a6", "()LO7/l;", "F", "(LO7/l;)V", "facilityCategory", "a4", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "h", "m", "b", "fetchTicketGroupActionCreate", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: y8.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Ly8/b$a;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "tag", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b() {
            return "TicketSelectScreenActionCreator";
        }
    }

    /* JADX INFO: renamed from: y8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0213b {

        /* JADX INFO: renamed from: y8.b$b$a */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$clearScannedTicketNo$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class a extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;

            a(Ca.e<? super a> eVar) {
                super(1, eVar);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new a(eVar);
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
                return y8.a.d.a;
            }
        }

        /* JADX INFO: renamed from: y8.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$clearTicketDeleteTypes$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class C0214b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;

            C0214b(Ca.e<? super C0214b> eVar) {
                super(1, eVar);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new C0214b(eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p066w8.a> eVar) {
                return ((C0214b) create(eVar)).invokeSuspend(G.a);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return y8.a.h.a;
            }
        }

        /* JADX INFO: renamed from: y8.b$b$c */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$clearTicketSpecificCategories$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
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
                return y8.a.k.a;
            }
        }

        /* JADX INFO: renamed from: y8.b$b$d */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$deselectAllTickets$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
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
                return y8.a.f.a;
            }
        }

        /* JADX INFO: renamed from: y8.b$b$e */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$fetchMobileOrderAvailableTicketResponse$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ b k;
            final /* synthetic */ String l;
            final /* synthetic */ String m;
            final /* synthetic */ String n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(b bVar, String str, String str2, String str3, Ca.e<? super e> eVar) {
                super(1, eVar);
                this.k = bVar;
                this.l = str;
                this.m = str2;
                this.n = str3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G f(b bVar, String str, String str2, String str3) {
                bVar.getMobileOrderLogic().o(bVar.getMobileOrderLogic().m(str, C1321q.e(str2), str3));
                return G.a;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new e(this.k, this.l, this.m, this.n, eVar);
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
                String strB = b.INSTANCE.b();
                final b bVar = this.k;
                final String str = this.l;
                final String str2 = this.m;
                final String str3 = this.n;
                O.c(strB, new Ka.a() { // from class: y8.c
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.C0213b.e.f(bVar, str, str2, str3);
                    }
                });
                return H.d.a;
            }
        }

        /* JADX INFO: renamed from: y8.b$b$f */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$fetchPhotosNew$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ b k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            f(b bVar, Ca.e<? super f> eVar) {
                super(1, eVar);
                this.k = bVar;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new f(this.k, eVar);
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
                return new AbstractC0287t.PhotoNewImage(this.k.getTicketAndHistoryLogic().e());
            }
        }

        /* JADX INFO: renamed from: y8.b$b$g */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$fetchReservation$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ b k;

            /* JADX INFO: renamed from: y8.b$b$g$a */
            /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public /* synthetic */ class a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[M8.d.values().length];
                    try {
                        iArr[M8.d.STANDBY_PASS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            g(b bVar, Ca.e<? super g> eVar) {
                super(1, eVar);
                this.k = bVar;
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
                return a.a[this.k.getServiceType().ordinal()] == 1 ? y8.a.i.a : new AbstractC0287t.ReservationHistories(this.k.getTicketAndHistoryLogic().f());
            }
        }

        /* JADX INFO: renamed from: y8.b$b$h */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$fetchTicketGroupActionCreate$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ b k;

            /* JADX INFO: renamed from: y8.b$b$h$a */
            /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public /* synthetic */ class a {
                public static final /* synthetic */ int[] a;
                public static final /* synthetic */ int[] b;

                static {
                    int[] iArr = new int[O7.l.values().length];
                    try {
                        iArr[O7.l.b.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[O7.l.f.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[O7.l.e.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                    int[] iArr2 = new int[M8.d.values().length];
                    try {
                        iArr2[M8.d.STANDBY_PASS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr2[M8.d.PREMIER_ACCESS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr2[M8.d.PRIORITY_PASS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr2[M8.d.MOBILE_ORDER.ordinal()] = 4;
                    } catch (NoSuchFieldError unused7) {
                    }
                    b = iArr2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(b bVar, Ca.e<? super h> eVar) {
                super(1, eVar);
                this.k = bVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G j(b bVar) {
                bVar.getTicketLogic().v0(true);
                return G.a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G k(b bVar, TicketGroupV3 ticketGroupV3) throws IOException {
                W wK;
                W wK2;
                PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponseM;
                int i = a.b[bVar.getServiceType().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        h8.k kVarX = bVar.getPremierAccessLogic();
                        if (ticketGroupV3 == null || (wK = ticketGroupV3.an()) == null) {
                            wK = C1321q.k();
                        }
                        F fQ = kVarX.q(wK);
                        h8.k kVarX2 = bVar.getPremierAccessLogic();
                        if (fQ == null || (wK2 = fQ.a()) == null) {
                            wK2 = C1321q.k();
                        }
                        kVarX2.x(wK2);
                    } else if (i != 3) {
                        if (i == 4 && ticketGroupV3 != null) {
                            bVar.getMobileOrderLogic().d();
                            b8.f fVarW = bVar.getMobileOrderLogic();
                            String strA4 = bVar.getFacilityCode();
                            W wAn = ticketGroupV3.an();
                            ArrayList arrayList = new ArrayList(C1321q.v(wAn, 10));
                            Iterator it = wAn.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
                            }
                            bVar.getMobileOrderLogic().o(fVarW.m(strA4, arrayList, bVar.getMobileOrderId()));
                        }
                    } else if (ticketGroupV3 != null && (priorityPassSelectionTimeResponseM = bVar.getPriorityPassLogic().m(ticketGroupV3.an())) != null) {
                        bVar.getPriorityPassLogic().r(priorityPassSelectionTimeResponseM);
                    }
                } else if (ticketGroupV3 != null) {
                    O7.l lVarA6 = bVar.getFacilityCategory();
                    int i2 = lVarA6 == null ? -1 : a.a[lVarA6.ordinal()];
                    if (i2 == 1) {
                        SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponseD = bVar.getFastPassLogic().D(ticketGroupV3.an());
                        if (sbpAttractionSelectionTimeResponseD != null) {
                            bVar.getFastPassLogic().Q(sbpAttractionSelectionTimeResponseD.Zm());
                        }
                    } else {
                        if (i2 != 2 && i2 != 3) {
                            throw new IOException();
                        }
                        StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponseJ = bVar.getFastPassLogic().J(bVar.getFacilityCategory(), ticketGroupV3.an());
                        if (standbyPassSelectionTimeResponseJ != null) {
                            bVar.getFastPassLogic().S(standbyPassSelectionTimeResponseJ.Zm());
                        }
                    }
                }
                return G.a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G l(b bVar, TicketGroupTicketV3 ticketGroupTicketV3) {
                bVar.getTicketLogic().u(ticketGroupTicketV3.Zm());
                return G.a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G n(b bVar, TicketGroupV3 ticketGroupV3) {
                bVar.getTicketLogic().z0(ticketGroupV3.an());
                return G.a;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new h(this.k, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p066w8.a> eVar) {
                return ((h) create(eVar)).invokeSuspend(G.a);
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.List] */
            /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.List] */
            /* JADX WARN: Type inference failed for: r5v2, types: [T, java.util.List] */
            /* JADX WARN: Type inference failed for: r5v3, types: [T, java.util.List] */
            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                ArrayList arrayList = new ArrayList();
                String strB = b.INSTANCE.b();
                final b bVar = this.k;
                arrayList.add(O.c(strB, new Ka.a() { // from class: y8.d
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.C0213b.h.j(bVar);
                    }
                }));
                final TicketGroupV3 ticketGroupV3B = this.k.getTicketAndHistoryLogic().b(C1294p.b());
                N n = new N();
                n.a = C1321q.k();
                N n2 = new N();
                n2.a = C1321q.k();
                if (ticketGroupV3B != null) {
                    final b bVar2 = this.k;
                    n.a = e1.l(ticketGroupV3B);
                    n2.a = e1.m(ticketGroupV3B);
                    for (final TicketGroupTicketV3 ticketGroupTicketV3 : bVar2.getTicketLogic().E(C1321q.e(ticketGroupV3B))) {
                        arrayList.add(O.c(b.INSTANCE.b(), new Ka.a() { // from class: y8.e
                            @Override // Ka.a
                            public final Object invoke() {
                                return b.C0213b.h.l(bVar2, ticketGroupTicketV3);
                            }
                        }));
                        bVar2.getTicketLogic().c0(ticketGroupTicketV3.Zm());
                        p8.q.a0(bVar2.getTicketLogic(), C1321q.e(ticketGroupTicketV3.Zm()), false, 2, (Object) null);
                    }
                    arrayList.add(O.c(b.INSTANCE.b(), new Ka.a() { // from class: y8.f
                        @Override // Ka.a
                        public final Object invoke() {
                            return b.C0213b.h.n(bVar2, ticketGroupV3B);
                        }
                    }));
                }
                String strB2 = b.INSTANCE.b();
                final b bVar3 = this.k;
                arrayList.add(O.c(strB2, new Ka.a() { // from class: y8.g
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.C0213b.h.k(bVar3, ticketGroupV3B);
                    }
                }));
                v7.f.a.E1(this.k.getTicketLogic().P());
                Exception excK = C1946s.k(arrayList);
                return new p074y8.a.TicketsFetched((List) n.a, (List) n2.a, excK != null ? new B8.b(excK, new ActionCreate[]{this.k.b()}, null, 4, null) : null);
            }
        }

        /* JADX INFO: renamed from: y8.b$b$i */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$getAllTicketEntryHistories$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class i extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ b k;

            /* JADX INFO: renamed from: y8.b$b$i$a */
            /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public /* synthetic */ class a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[M8.d.values().length];
                    try {
                        iArr[M8.d.STANDBY_PASS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            i(b bVar, Ca.e<? super i> eVar) {
                super(1, eVar);
                this.k = bVar;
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
                return a.a[this.k.getServiceType().ordinal()] == 1 ? y8.a.i.a : new AbstractC0287t.GetEntryHistories(this.k.getTicketAndHistoryLogic().a());
            }
        }

        /* JADX INFO: renamed from: y8.b$b$j */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$initialize$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class j extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ b k;
            final /* synthetic */ String l;
            final /* synthetic */ O7.N m;
            final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            j(b bVar, String str, O7.N n, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, Ca.e<? super j> eVar) {
                super(1, eVar);
                this.k = bVar;
                this.l = str;
                this.m = n;
                this.n = bVar2;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new j(this.k, this.l, this.m, this.n, eVar);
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
                s.b(obj);
                return new p074y8.a.Initialized(this.k.getFacilityLogic().i(this.l), this.m, this.n);
            }
        }

        /* JADX INFO: renamed from: y8.b$b$k */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$initializeForRestaurant$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class k extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ b k;
            final /* synthetic */ String l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            k(b bVar, String str, Ca.e<? super k> eVar) {
                super(1, eVar);
                this.k = bVar;
                this.l = str;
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
                s.b(obj);
                Restaurant restaurantC = this.k.getFacilityLogic().C(this.l);
                if (restaurantC != null) {
                    return new p074y8.a.Initialized(null, restaurantC.K6(), jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.j);
                }
                throw new IllegalArgumentException("cannot find restaurant " + this.l);
            }
        }

        /* JADX INFO: renamed from: y8.b$b$l */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$loadTickets$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class l extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ b k;
            final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            l(b bVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, Ca.e<? super l> eVar) {
                super(1, eVar);
                this.k = bVar;
                this.l = bVar2;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new l(this.k, this.l, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p066w8.a> eVar) {
                return ((l) create(eVar)).invokeSuspend(G.a);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                List<TicketGroupTicketV3> listK;
                Da.b.f();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                TicketGroupV3 ticketGroupV3K = this.k.getTicketLogic().K(C1294p.b());
                if (ticketGroupV3K == null || (listK = e1.b(ticketGroupV3K)) == null) {
                    listK = C1321q.k();
                }
                return new p074y8.a.TicketsLoaded(this.k.y(this.l, listK));
            }
        }

        /* JADX INFO: renamed from: y8.b$b$m */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$selectAllCheckedTickets$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class m extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;

            m(Ca.e<? super m> eVar) {
                super(1, eVar);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new m(eVar);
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
                s.b(obj);
                return p074y8.a.C0212a.a;
            }
        }

        /* JADX INFO: renamed from: y8.b$b$n */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$selectAllTickets$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class n extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;

            n(Ca.e<? super n> eVar) {
                super(1, eVar);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new n(eVar);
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
                s.b(obj);
                return y8.a.g.a;
            }
        }

        /* JADX INFO: renamed from: y8.b$b$o */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$selectPark$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class o extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ O7.N k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            o(O7.N n, Ca.e<? super o> eVar) {
                super(1, eVar);
                this.k = n;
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
                s.b(obj);
                O7.N n = this.k;
                if (n == O7.N.d) {
                    n = O7.N.b;
                }
                return new p074y8.a.ParkSelected(n);
            }
        }

        /* JADX INFO: renamed from: y8.b$b$p */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$selectTicket$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class p extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ p8.a k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            p(p8.a aVar, Ca.e<? super p> eVar) {
                super(1, eVar);
                this.k = aVar;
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
                s.b(obj);
                return new p074y8.a.TicketSelected(this.k);
            }
        }

        /* JADX INFO: renamed from: y8.b$b$q */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$selectTicket$2", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class q extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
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
            public final Object invoke(Ca.e<? super p066w8.a> eVar) {
                return ((q) create(eVar)).invokeSuspend(G.a);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return new p074y8.a.ScannedTicketSelected(this.k);
            }
        }

        public static ActionCreate a(b bVar) {
            return new ActionCreate(new a(null));
        }

        public static ActionCreate b(b bVar) {
            return new ActionCreate(new C0214b(null));
        }

        public static ActionCreate c(b bVar) {
            return new ActionCreate(new c(null));
        }

        public static ActionCreate d(b bVar) {
            return new ActionCreate(new d(null));
        }

        public static ActionCreate e(b bVar, String str, String encryptTicketNo, String str2) {
            C1346t.f(encryptTicketNo, "encryptTicketNo");
            return new ActionCreate(new e(bVar, str, encryptTicketNo, str2, null));
        }

        public static ActionCreate f(b bVar) {
            return new ActionCreate(new f(bVar, null));
        }

        public static ActionCreate g(b bVar) {
            return new ActionCreate(new g(bVar, null));
        }

        public static ActionCreate h(b bVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, String str, String str2) {
            bVar.F(bVar2 != null ? jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(bVar2) : null);
            bVar.a(str);
            bVar.m(str2);
            return bVar.b();
        }

        public static /* synthetic */ ActionCreate i(b bVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, String str, String str2, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTicketGroup");
            }
            if ((i2 & 2) != 0) {
                str = null;
            }
            if ((i2 & 4) != 0) {
                str2 = null;
            }
            return bVar.c(bVar2, str, str2);
        }

        public static ActionCreate j(b bVar) {
            return new ActionCreate(new i(bVar, null));
        }

        public static ActionCreate k(b bVar) {
            return new ActionCreate(new h(bVar, null));
        }

        public static ActionCreate l(b bVar, String str, O7.N parkType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
            C1346t.f(parkType, "parkType");
            C1346t.f(categoryType, "categoryType");
            return new ActionCreate(new j(bVar, str, parkType, categoryType, null));
        }

        public static ActionCreate m(b bVar, String str) {
            return new ActionCreate(new k(bVar, str, null));
        }

        public static ActionCreate n(b bVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2) {
            return new ActionCreate(new l(bVar, bVar2, null));
        }

        public static ActionCreate o(b bVar) {
            return new ActionCreate(new m(null));
        }

        public static ActionCreate p(b bVar) {
            return new ActionCreate(new n(null));
        }

        public static ActionCreate q(b bVar, O7.N parkType) {
            C1346t.f(parkType, "parkType");
            return new ActionCreate(new o(parkType, null));
        }

        public static ActionCreate r(b bVar, String encryptTicketNo) {
            C1346t.f(encryptTicketNo, "encryptTicketNo");
            return new ActionCreate(new q(encryptTicketNo, null));
        }

        public static ActionCreate s(b bVar, p8.a ticket) {
            C1346t.f(ticket, "ticket");
            return new ActionCreate(new p(ticket, null));
        }
    }

    /* JADX INFO: renamed from: A */
    d getServiceType();

    /* JADX INFO: renamed from: B */
    l getFastPassLogic();

    ActionCreate C();

    ActionCreate D(a ticket);

    /* JADX INFO: renamed from: E */
    f getFacilityLogic();

    void F(O7.l lVar);

    /* JADX INFO: renamed from: G */
    h getPriorityPassLogic();

    void a(String str);

    /* JADX INFO: renamed from: a4 */
    String getFacilityCode();

    /* JADX INFO: renamed from: a6 */
    O7.l getFacilityCategory();

    ActionCreate b();

    ActionCreate c(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, String facilityCode, String mobileOrderId);

    ActionCreate d(String facilityCode, String encryptTicketNo, String orderId);

    ActionCreate e();

    ActionCreate g(String encryptTicketNo);

    /* JADX INFO: renamed from: h */
    String getMobileOrderId();

    ActionCreate i();

    /* JADX INFO: renamed from: j */
    q8.a getTicketAndHistoryLogic();

    ActionCreate k();

    ActionCreate l();

    void m(String str);

    ActionCreate n();

    /* JADX INFO: renamed from: o */
    q getTicketLogic();

    ActionCreate q();

    ActionCreate r(O7.N parkType);

    ActionCreate s(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type);

    ActionCreate t();

    /* JADX INFO: renamed from: w */
    b8.f getMobileOrderLogic();

    /* JADX INFO: renamed from: x */
    k getPremierAccessLogic();

    List<a> y(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<? extends TicketGroupTicketV3> ticketGroupTickets);

    ActionCreate z();
}
