package p309x8;

import D7.PremierAccessSelectionTimeResponse;
import L7.EnumC1451l;
import L8.d;
import Q7.f;
import R7.l;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.utils.Q;
import jp.tokyodisneyresort.portalapp.utils.r;
import p088g8.k;
import p101h8.h;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;
import p205p8.C;
import p205p8.InterfaceC4805a;
import p218q8.a;
import p283v8.ActionCreate;
import p311xa.C5744t;
import p311xa.g1;
import p335z8.AbstractC5815t;
import p335z8.H;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u0000 Q2\u00020\u0001:\u0001QJ-\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010\u001eJ\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010\u001eJ\u000f\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010\u001eJ\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u001eJ+\u0010'\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001e\u0010N\u001a\u0004\u0018\u00010I8&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00108&@&X¦\u000e¢\u0006\f\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00108&@&X¦\u000e¢\u0006\f\u001a\u0004\bS\u0010P\"\u0004\bT\u0010RR\u0014\u0010V\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u001e¨\u0006W"}, d2 = {"Lx8/b;", "", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTickets", "Lp8/a;", "x", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;)Ljava/util/List;", "LL7/N;", "parkType", "Lv8/b;", "t", "(LL7/N;)Lv8/b;", "categoryType", "", "facilityCode", "mobileOrderId", "c", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/lang/String;Ljava/lang/String;)Lv8/b;", "q", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Lv8/b;", "ticket", "C", "(Lp8/a;)Lv8/b;", "encryptTicketNo", "f", "(Ljava/lang/String;)Lv8/b;", "p", "()Lv8/b;", "k", "n", "j", "B", "y", "r", "h", "orderId", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lv8/b;", "LR7/l;", "A", "()LR7/l;", "fastPassLogic", "Lg8/k;", "v", "()Lg8/k;", "premierAccessLogic", "Lp8/C;", "o", "()Lp8/C;", "ticketLogic", "LQ7/f;", "D", "()LQ7/f;", "facilityLogic", "Lq8/a;", "i", "()Lq8/a;", "ticketAndHistoryLogic", "Lh8/h;", "F", "()Lh8/h;", "priorityPassLogic", "La8/f;", "u", "()La8/f;", "mobileOrderLogic", "LL8/d;", "z", "()LL8/d;", "serviceType", "LL7/l;", "a6", "()LL7/l;", "E", "(LL7/l;)V", "facilityCategory", "a4", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "g", "l", "b", "fetchTicketGroupActionCreate", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f60414a;

    /* JADX INFO: renamed from: x8.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lx8/b$a;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "tag", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f60414a = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b() {
            return "TicketSelectScreenActionCreator";
        }
    }

    /* JADX INFO: renamed from: x8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0570b {

        /* JADX INFO: renamed from: x8.b$b$a */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$clearScannedTicketNo$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class a extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60415j;

            a(Ca.e<? super a> eVar) {
                super(1, eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new a(eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((a) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60415j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return x8.a.d.f60401a;
            }
        }

        /* JADX INFO: renamed from: x8.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$clearTicketDeleteTypes$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class C0571b extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60416j;

            C0571b(Ca.e<? super C0571b> eVar) {
                super(1, eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new C0571b(eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((C0571b) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60416j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return x8.a.h.f60405a;
            }
        }

        /* JADX INFO: renamed from: x8.b$b$c */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$clearTicketSpecificCategories$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class c extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60417j;

            c(Ca.e<? super c> eVar) {
                super(1, eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new c(eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((c) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60417j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return x8.a.k.f60408a;
            }
        }

        /* JADX INFO: renamed from: x8.b$b$d */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$deselectAllTickets$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class d extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60418j;

            d(Ca.e<? super d> eVar) {
                super(1, eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new d(eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((d) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60418j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return x8.a.f.f60403a;
            }
        }

        /* JADX INFO: renamed from: x8.b$b$e */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$fetchMobileOrderAvailableTicketResponse$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class e extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60419j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ b f60420k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ String f60421l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ String f60422m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ String f60423n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(b bVar, String str, String str2, String str3, Ca.e<? super e> eVar) {
                super(1, eVar);
                this.f60420k = bVar;
                this.f60421l = str;
                this.f60422m = str2;
                this.f60423n = str3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G d(b bVar, String str, String str2, String str3) {
                bVar.getMobileOrderLogic().o(bVar.getMobileOrderLogic().m(str, C4423q.e(str2), str3));
                return G.f62060a;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new e(this.f60420k, this.f60421l, this.f60422m, this.f60423n, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((e) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60419j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                String strB = b.INSTANCE.b();
                final b bVar = this.f60420k;
                final String str = this.f60421l;
                final String str2 = this.f60422m;
                final String str3 = this.f60423n;
                Q.e(strB, new Ka.a() { // from class: x8.c
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.C0570b.e.d(bVar, str, str2, str3);
                    }
                });
                return H.d.f61389a;
            }
        }

        /* JADX INFO: renamed from: x8.b$b$f */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$fetchPhotosNew$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class f extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60424j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ b f60425k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            f(b bVar, Ca.e<? super f> eVar) {
                super(1, eVar);
                this.f60425k = bVar;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new f(this.f60425k, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((f) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60424j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return new AbstractC5815t.PhotoNewImage(this.f60425k.getTicketAndHistoryLogic().e());
            }
        }

        /* JADX INFO: renamed from: x8.b$b$g */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$fetchTicketGroupActionCreate$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class g extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60426j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ b f60427k;

            /* JADX INFO: renamed from: x8.b$b$g$a */
            /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f60428a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final /* synthetic */ int[] f60429b;

                static {
                    int[] iArr = new int[EnumC1451l.values().length];
                    try {
                        iArr[EnumC1451l.ATTRACTION.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC1451l.RESTAURANT.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC1451l.SHOP.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f60428a = iArr;
                    int[] iArr2 = new int[L8.d.values().length];
                    try {
                        iArr2[L8.d.STANDBY_PASS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr2[L8.d.PREMIER_ACCESS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr2[L8.d.PRIORITY_PASS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr2[L8.d.MOBILE_ORDER.ordinal()] = 4;
                    } catch (NoSuchFieldError unused7) {
                    }
                    f60429b = iArr2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            g(b bVar, Ca.e<? super g> eVar) {
                super(1, eVar);
                this.f60427k = bVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G g(List list, b bVar) {
                C4423q.B(list, bVar.getTicketAndHistoryLogic().j(true).b());
                return G.f62060a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G k(b bVar, TicketGroupV3 ticketGroupV3) throws IOException {
                List<? extends TicketGroupTicketV3> listK;
                List<? extends PremierAccessSelectionTime> listK2;
                PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponseM;
                int i10 = a.f60429b[bVar.getServiceType().ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        p088g8.k kVarV = bVar.getPremierAccessLogic();
                        if (ticketGroupV3 == null || (listK = ticketGroupV3.Gn()) == null) {
                            listK = C4423q.k();
                        }
                        PremierAccessSelectionTimeResponse fQ = kVarV.q(listK);
                        p088g8.k kVarV2 = bVar.getPremierAccessLogic();
                        if (fQ == null || (listK2 = fQ.a()) == null) {
                            listK2 = C4423q.k();
                        }
                        kVarV2.x(listK2);
                    } else if (i10 != 3) {
                        if (i10 == 4 && ticketGroupV3 != null) {
                            bVar.getMobileOrderLogic().d();
                            p009a8.f fVarU = bVar.getMobileOrderLogic();
                            String strA4 = bVar.getFacilityCode();
                            W<TicketGroupTicketV3> wGn = ticketGroupV3.Gn();
                            ArrayList arrayList = new ArrayList(C4423q.v(wGn, 10));
                            Iterator<TicketGroupTicketV3> it = wGn.iterator();
                            while (it.hasNext()) {
                                arrayList.add(it.next().Fn());
                            }
                            bVar.getMobileOrderLogic().o(fVarU.m(strA4, arrayList, bVar.getMobileOrderId()));
                        }
                    } else if (ticketGroupV3 != null && (priorityPassSelectionTimeResponseM = bVar.getPriorityPassLogic().m(ticketGroupV3.Gn())) != null) {
                        bVar.getPriorityPassLogic().r(priorityPassSelectionTimeResponseM);
                    }
                } else if (ticketGroupV3 != null) {
                    EnumC1451l enumC1451lA6 = bVar.getFacilityCategory();
                    int i11 = enumC1451lA6 == null ? -1 : a.f60428a[enumC1451lA6.ordinal()];
                    if (i11 == 1) {
                        SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponseE = bVar.getFastPassLogic().E(ticketGroupV3.Gn());
                        if (sbpAttractionSelectionTimeResponseE != null) {
                            bVar.getFastPassLogic().R(sbpAttractionSelectionTimeResponseE.Fn());
                        }
                    } else {
                        if (i11 != 2 && i11 != 3) {
                            throw new IOException();
                        }
                        StandbyPassSelectionTimeResponse standbyPassSelectionTimeResponseK = bVar.getFastPassLogic().K(bVar.getFacilityCategory(), ticketGroupV3.Gn());
                        if (standbyPassSelectionTimeResponseK != null) {
                            bVar.getFastPassLogic().T(standbyPassSelectionTimeResponseK.Fn());
                        }
                    }
                }
                return G.f62060a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G n(b bVar, TicketGroupTicketV3 ticketGroupTicketV3) throws IOException {
                bVar.getTicketLogic().A(ticketGroupTicketV3.Fn());
                return G.f62060a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G q(b bVar, TicketGroupV3 ticketGroupV3) {
                bVar.getTicketLogic().P0(ticketGroupV3.Gn());
                return G.f62060a;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new g(this.f60427k, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((g) create(eVar)).invokeSuspend(G.f62060a);
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.List] */
            /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.List] */
            /* JADX WARN: Type inference failed for: r5v2, types: [T, java.util.List] */
            /* JADX WARN: Type inference failed for: r5v3, types: [T, java.util.List] */
            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) throws IOException {
                Da.b.f();
                if (this.f60426j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                final ArrayList arrayList = new ArrayList();
                String strB = b.INSTANCE.b();
                final b bVar = this.f60427k;
                arrayList.add(Q.e(strB, new Ka.a() { // from class: x8.d
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.C0570b.g.g(arrayList, bVar);
                    }
                }));
                final TicketGroupV3 ticketGroupV3B = this.f60427k.getTicketAndHistoryLogic().b(r.b());
                N n10 = new N();
                n10.f47257a = C4423q.k();
                N n11 = new N();
                n11.f47257a = C4423q.k();
                if (ticketGroupV3B != null) {
                    final b bVar2 = this.f60427k;
                    n10.f47257a = g1.l(ticketGroupV3B);
                    n11.f47257a = g1.m(ticketGroupV3B);
                    for (final TicketGroupTicketV3 ticketGroupTicketV3 : bVar2.getTicketLogic().L(C4423q.e(ticketGroupV3B))) {
                        arrayList.add(Q.e(b.INSTANCE.b(), new Ka.a() { // from class: x8.e
                            @Override // Ka.a
                            public final Object invoke() {
                                return b.C0570b.g.n(bVar2, ticketGroupTicketV3);
                            }
                        }));
                        bVar2.getTicketLogic().i0(ticketGroupTicketV3.Fn());
                        C.g0(bVar2.getTicketLogic(), C4423q.e(ticketGroupTicketV3.Fn()), false, 2, null);
                    }
                    arrayList.add(Q.e(b.INSTANCE.b(), new Ka.a() { // from class: x8.f
                        @Override // Ka.a
                        public final Object invoke() {
                            return b.C0570b.g.q(bVar2, ticketGroupV3B);
                        }
                    }));
                }
                String strB2 = b.INSTANCE.b();
                final b bVar3 = this.f60427k;
                arrayList.add(Q.e(strB2, new Ka.a() { // from class: x8.g
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.C0570b.g.k(bVar3, ticketGroupV3B);
                    }
                }));
                p230r7.g.f51057a.E1(this.f60427k.getTicketLogic().W());
                Exception excA = C5744t.a(arrayList);
                return new p309x8.a.TicketsFetched((List) n10.f47257a, (List) n11.f47257a, excA != null ? new A8.b(excA, new ActionCreate[]{this.f60427k.b()}, null, null, 12, null) : null);
            }
        }

        /* JADX INFO: renamed from: x8.b$b$h */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$getAllTicketEntryHistories$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class h extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60430j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ b f60431k;

            /* JADX INFO: renamed from: x8.b$b$h$a */
            /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f60432a;

                static {
                    int[] iArr = new int[L8.d.values().length];
                    try {
                        iArr[L8.d.STANDBY_PASS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f60432a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(b bVar, Ca.e<? super h> eVar) {
                super(1, eVar);
                this.f60431k = bVar;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new h(this.f60431k, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((h) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60430j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return a.f60432a[this.f60431k.getServiceType().ordinal()] == 1 ? x8.a.i.f60406a : new AbstractC5815t.GetEntryHistories(this.f60431k.getTicketAndHistoryLogic().a());
            }
        }

        /* JADX INFO: renamed from: x8.b$b$i */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$initialize$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class i extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60433j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ b f60434k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ String f60435l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ L7.N f60436m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b f60437n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            i(b bVar, String str, L7.N n10, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, Ca.e<? super i> eVar) {
                super(1, eVar);
                this.f60434k = bVar;
                this.f60435l = str;
                this.f60436m = n10;
                this.f60437n = bVar2;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new i(this.f60434k, this.f60435l, this.f60436m, this.f60437n, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((i) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60433j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return new p309x8.a.Initialized(this.f60434k.getFacilityLogic().k(this.f60435l), this.f60436m, this.f60437n);
            }
        }

        /* JADX INFO: renamed from: x8.b$b$j */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$initializeForRestaurant$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class j extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60438j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ b f60439k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ String f60440l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            j(b bVar, String str, Ca.e<? super j> eVar) {
                super(1, eVar);
                this.f60439k = bVar;
                this.f60440l = str;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new j(this.f60439k, this.f60440l, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((j) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) throws IOException {
                Da.b.f();
                if (this.f60438j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                Restaurant restaurantE = this.f60439k.getFacilityLogic().E(this.f60440l);
                if (restaurantE != null) {
                    return new p309x8.a.Initialized(null, restaurantE.getParkType(), jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44176j);
                }
                throw new IllegalArgumentException("cannot find restaurant " + this.f60440l);
            }
        }

        /* JADX INFO: renamed from: x8.b$b$k */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$loadTickets$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class k extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60441j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ b f60442k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b f60443l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            k(b bVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, Ca.e<? super k> eVar) {
                super(1, eVar);
                this.f60442k = bVar;
                this.f60443l = bVar2;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new k(this.f60442k, this.f60443l, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((k) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) throws IOException {
                List<TicketGroupTicketV3> listK;
                Da.b.f();
                if (this.f60441j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                TicketGroupV3 ticketGroupV3R = this.f60442k.getTicketLogic().R(r.b());
                if (ticketGroupV3R == null || (listK = g1.b(ticketGroupV3R)) == null) {
                    listK = C4423q.k();
                }
                return new p309x8.a.TicketsLoaded(this.f60442k.x(this.f60443l, listK));
            }
        }

        /* JADX INFO: renamed from: x8.b$b$l */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$selectAllCheckedTickets$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class l extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60444j;

            l(Ca.e<? super l> eVar) {
                super(1, eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new l(eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((l) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60444j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return p309x8.a.C0569a.f60396a;
            }
        }

        /* JADX INFO: renamed from: x8.b$b$m */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$selectAllTickets$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class m extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60445j;

            m(Ca.e<? super m> eVar) {
                super(1, eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new m(eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((m) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60445j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return x8.a.g.f60404a;
            }
        }

        /* JADX INFO: renamed from: x8.b$b$n */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$selectPark$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class n extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60446j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ L7.N f60447k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            n(L7.N n10, Ca.e<? super n> eVar) {
                super(1, eVar);
                this.f60447k = n10;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new n(this.f60447k, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((n) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60446j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                L7.N n10 = this.f60447k;
                if (n10 == L7.N.TDR) {
                    n10 = L7.N.TDL;
                }
                return new p309x8.a.ParkSelected(n10);
            }
        }

        /* JADX INFO: renamed from: x8.b$b$o */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$selectTicket$1", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class o extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60448j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ InterfaceC4805a f60449k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            o(InterfaceC4805a interfaceC4805a, Ca.e<? super o> eVar) {
                super(1, eVar);
                this.f60449k = interfaceC4805a;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new o(this.f60449k, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((o) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60448j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return new p309x8.a.TicketSelected(this.f60449k);
            }
        }

        /* JADX INFO: renamed from: x8.b$b$p */
        /* JADX INFO: compiled from: TicketSelectScreenActionCreator.kt */
        @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.ticketSelect.TicketSelectScreenActionCreator$selectTicket$2", f = "TicketSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class p extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60450j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ String f60451k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            p(String str, Ca.e<? super p> eVar) {
                super(1, eVar);
                this.f60451k = str;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Ca.e<?> eVar) {
                return new p(this.f60451k, eVar);
            }

            @Override // Ka.l
            public final Object invoke(Ca.e<? super p283v8.a> eVar) {
                return ((p) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60450j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return new p309x8.a.ScannedTicketSelected(this.f60451k);
            }
        }

        public static ActionCreate a(b bVar) {
            return new ActionCreate(new a(null));
        }

        public static ActionCreate b(b bVar) {
            return new ActionCreate(new C0571b(null));
        }

        public static ActionCreate c(b bVar) {
            return new ActionCreate(new c(null));
        }

        public static ActionCreate d(b bVar) {
            return new ActionCreate(new d(null));
        }

        public static ActionCreate e(b bVar, String str, String encryptTicketNo, String str2) {
            C4448t.f(encryptTicketNo, "encryptTicketNo");
            return new ActionCreate(new e(bVar, str, encryptTicketNo, str2, null));
        }

        public static ActionCreate f(b bVar) {
            return new ActionCreate(new f(bVar, null));
        }

        public static ActionCreate g(b bVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, String str, String str2) {
            bVar.E(bVar2 != null ? jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(bVar2) : null);
            bVar.a(str);
            bVar.l(str2);
            return bVar.b();
        }

        public static /* synthetic */ ActionCreate h(b bVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTicketGroup");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            return bVar.c(bVar2, str, str2);
        }

        public static ActionCreate i(b bVar) {
            return new ActionCreate(new h(bVar, null));
        }

        public static ActionCreate j(b bVar) {
            return new ActionCreate(new g(bVar, null));
        }

        public static ActionCreate k(b bVar, String str, L7.N parkType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
            C4448t.f(parkType, "parkType");
            C4448t.f(categoryType, "categoryType");
            return new ActionCreate(new i(bVar, str, parkType, categoryType, null));
        }

        public static ActionCreate l(b bVar, String str) {
            return new ActionCreate(new j(bVar, str, null));
        }

        public static ActionCreate m(b bVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar2) {
            return new ActionCreate(new k(bVar, bVar2, null));
        }

        public static ActionCreate n(b bVar) {
            return new ActionCreate(new l(null));
        }

        public static ActionCreate o(b bVar) {
            return new ActionCreate(new m(null));
        }

        public static ActionCreate p(b bVar, L7.N parkType) {
            C4448t.f(parkType, "parkType");
            return new ActionCreate(new n(parkType, null));
        }

        public static ActionCreate q(b bVar, String encryptTicketNo) {
            C4448t.f(encryptTicketNo, "encryptTicketNo");
            return new ActionCreate(new p(encryptTicketNo, null));
        }

        public static ActionCreate r(b bVar, InterfaceC4805a ticket) {
            C4448t.f(ticket, "ticket");
            return new ActionCreate(new o(ticket, null));
        }
    }

    /* JADX INFO: renamed from: A */
    l getFastPassLogic();

    ActionCreate B();

    ActionCreate C(InterfaceC4805a ticket);

    /* JADX INFO: renamed from: D */
    f getFacilityLogic();

    void E(EnumC1451l enumC1451l);

    /* JADX INFO: renamed from: F */
    h getPriorityPassLogic();

    void a(String str);

    /* JADX INFO: renamed from: a4 */
    String getFacilityCode();

    /* JADX INFO: renamed from: a6 */
    EnumC1451l getFacilityCategory();

    ActionCreate b();

    ActionCreate c(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, String facilityCode, String mobileOrderId);

    ActionCreate d(String facilityCode, String encryptTicketNo, String orderId);

    ActionCreate f(String encryptTicketNo);

    /* JADX INFO: renamed from: g */
    String getMobileOrderId();

    ActionCreate h();

    /* JADX INFO: renamed from: i */
    a getTicketAndHistoryLogic();

    ActionCreate j();

    ActionCreate k();

    void l(String str);

    ActionCreate n();

    /* JADX INFO: renamed from: o */
    C getTicketLogic();

    ActionCreate p();

    ActionCreate q(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type);

    ActionCreate r();

    ActionCreate t(L7.N parkType);

    /* JADX INFO: renamed from: u */
    p009a8.f getMobileOrderLogic();

    /* JADX INFO: renamed from: v */
    k getPremierAccessLogic();

    List<InterfaceC4805a> x(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<? extends TicketGroupTicketV3> ticketGroupTickets);

    ActionCreate y();

    /* JADX INFO: renamed from: z */
    d getServiceType();
}
