package p296w8;

import D7.PriorityPassFacilityResponseV2;
import L7.EnumC1451l;
import L7.N;
import L7.PriorityPassUnavailableFacilityV2;
import R7.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import p075f8.OpenState;
import p088g8.k;
import p101h8.PriorityPassAttraction;
import p101h8.PriorityPassOffer;
import p101h8.PriorityPassTicket;
import p101h8.UnavailablePriorityPassAttraction;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.C;
import p205p8.InterfaceC4805a;
import p283v8.ActionCreate;
import p311xa.C5737p;
import p335z8.X;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b \u0010!J+\u0010(\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00162\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J;\u00102\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020$2\u0006\u00100\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00162\u0006\u00101\u001a\u00020$¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020$¢\u0006\u0004\b4\u00105J\u001d\u00109\u001a\u00020\u001f2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u000206¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u001f¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010]R\u001a\u0010c\u001a\u00020^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR$\u0010k\u001a\u0004\u0018\u00010d8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR$\u00101\u001a\u0004\u0018\u00010$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010r\u001a\u0004\u0018\u00010$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010m\u001a\u0004\bU\u0010o\"\u0004\bl\u0010q¨\u0006s"}, d2 = {"Lw8/Q3;", "Lx8/b;", "LR7/l;", "fastPassLogic", "Lg8/k;", "premierAccessLogic", "Lp8/C;", "ticketLogic", "LQ7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Lh8/h;", "priorityPassLogic", "La8/f;", "mobileOrderLogic", "Lb8/e;", "myPlanLogic", "<init>", "(LR7/l;Lg8/k;Lp8/C;LQ7/f;Lq8/a;Lh8/h;La8/f;Lb8/e;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTickets", "Lh8/k;", "x", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;)Ljava/util/List;", "Lh8/j;", "offerInfo", "categoryType", "Lv8/b;", "G", "(Lh8/j;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Lv8/b;", "LL7/N;", "parkType", "", "encryptTicketNoList", "Lf8/a;", "openState", "I", "(LL7/N;Ljava/util/List;Lf8/a;)Lv8/b;", "LN8/c;", "facilityInfo", "K", "(LN8/c;)Lv8/b;", "offerId", "requestId", "targetDateTime", "facilityCode", "J", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lv8/b;", "m", "(Ljava/lang/String;)Lv8/b;", "Ljava/util/Date;", "startAt", "endAt", "s", "(Ljava/util/Date;Ljava/util/Date;)Lv8/b;", "w", "()Lv8/b;", "", "enabled", "L", "(Z)Lv8/b;", "b", "LR7/l;", "A", "()LR7/l;", "c", "Lg8/k;", "v", "()Lg8/k;", "d", "Lp8/C;", "o", "()Lp8/C;", "e", "LQ7/f;", "D", "()LQ7/f;", "f", "Lq8/a;", "i", "()Lq8/a;", "g", "Lh8/h;", "F", "()Lh8/h;", "h", "La8/f;", "u", "()La8/f;", "Lb8/e;", "LL8/d;", "j", "LL8/d;", "z", "()LL8/d;", "serviceType", "LL7/l;", "k", "LL7/l;", "a6", "()LL7/l;", "E", "(LL7/l;)V", "facilityCategory", "l", "Ljava/lang/String;", "a4", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "mobileOrderId", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Q3 implements p309x8.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C ticketLogic;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Q7.f facilityLogic;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p218q8.a ticketAndHistoryLogic;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final p101h8.h priorityPassLogic;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p009a8.f mobileOrderLogic;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p023b8.e myPlanLogic;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final L8.d serviceType;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private EnumC1451l facilityCategory;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private String facilityCode;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private String mobileOrderId;

    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$cancelPriorityPassOffer$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58722j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f58723k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Q3 f58724l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Q3 q10, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.f58723k = str;
            this.f58724l = q10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(this.f58723k, this.f58724l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58722j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (this.f58723k.length() > 0) {
                this.f58724l.getPriorityPassLogic().g(this.f58723k);
            }
            return X.f.f61592a;
        }
    }

    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$checkConflict$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58725j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Date f58726k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Date f58727l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Q3 f58728m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Date date, Date date2, Q3 q10, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.f58726k = date;
            this.f58727l = date2;
            this.f58728m = q10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(this.f58726k, this.f58727l, this.f58728m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58725j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new X.ConflictChecked(this.f58728m.myPlanLogic.e(C5737p.c(this.f58726k, this.f58727l)));
        }
    }

    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$clearConflict$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58729j;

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
            if (this.f58729j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return X.c.f61588a;
        }
    }

    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$confirmTicketingPriorityPass$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58730j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b f58731k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Q3 f58732l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ PriorityPassOffer f58733m;

        /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58734a;

            static {
                int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f58734a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, Q3 q10, PriorityPassOffer priorityPassOffer, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.f58731k = bVar;
            this.f58732l = q10;
            this.f58733m = priorityPassOffer;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(this.f58731k, this.f58732l, this.f58733m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException, IOException {
            Da.b.f();
            if (this.f58730j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (a.f58734a[this.f58731k.ordinal()] == 1) {
                PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2K = this.f58732l.getPriorityPassLogic().k(this.f58733m.getOfferId());
                this.f58732l.getPriorityPassLogic().p(priorityPassBookOfferResponseV2K);
                return new X.PriorityPassTicketingConfirmed(priorityPassBookOfferResponseV2K.Fn(), priorityPassBookOfferResponseV2K.Gn());
            }
            return new X.PriorityPassTicketingConfirmed(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$requestPriorityPassFacilities$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class e extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58735j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ List<String> f58736k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Q3 f58737l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ N f58738m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ OpenState f58739n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(List<String> list, Q3 q10, N n10, OpenState openState, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.f58736k = list;
            this.f58737l = q10;
            this.f58738m = n10;
            this.f58739n = openState;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new e(this.f58736k, this.f58737l, this.f58738m, this.f58739n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException, IOException {
            Collection collectionK;
            Collection collectionK2;
            String requestId;
            List<PriorityPassUnavailableFacilityV2> listC;
            List<jp.tokyodisneyresort.portalapp.domain.data.PriorityPassOffer> listA;
            Da.b.f();
            if (this.f58735j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            List<String> list = this.f58736k;
            if (list.isEmpty()) {
                list = null;
            }
            PriorityPassFacilityResponseV2 priorityPassFacilityResponseV2L = list != null ? this.f58737l.getPriorityPassLogic().l(this.f58738m, list) : null;
            if (priorityPassFacilityResponseV2L == null || (listA = priorityPassFacilityResponseV2L.a()) == null) {
                collectionK = C4423q.k();
            } else {
                Q3 q10 = this.f58737l;
                OpenState openState = this.f58739n;
                collectionK = new ArrayList();
                for (jp.tokyodisneyresort.portalapp.domain.data.PriorityPassOffer priorityPassOffer : listA) {
                    AttractionV2 attractionV2K = q10.getFacilityLogic().k(priorityPassOffer.a4());
                    PriorityPassAttraction priorityPassAttraction = attractionV2K != null ? new PriorityPassAttraction(attractionV2K, priorityPassOffer.Hn(), priorityPassOffer.In(), priorityPassOffer.Gn(), priorityPassOffer.c4(), openState) : null;
                    if (priorityPassAttraction != null) {
                        collectionK.add(priorityPassAttraction);
                    }
                }
            }
            if (priorityPassFacilityResponseV2L == null || (listC = priorityPassFacilityResponseV2L.c()) == null) {
                collectionK2 = C4423q.k();
            } else {
                Q3 q11 = this.f58737l;
                OpenState openState2 = this.f58739n;
                collectionK2 = new ArrayList();
                Iterator<T> it = listC.iterator();
                while (it.hasNext()) {
                    AttractionV2 attractionV2K2 = q11.getFacilityLogic().k(((PriorityPassUnavailableFacilityV2) it.next()).getFacilityCode());
                    UnavailablePriorityPassAttraction mVar = attractionV2K2 != null ? new UnavailablePriorityPassAttraction(attractionV2K2, openState2) : null;
                    if (mVar != null) {
                        collectionK2.add(mVar);
                    }
                }
            }
            List listJ0 = C4423q.J0(collectionK, collectionK2);
            if (priorityPassFacilityResponseV2L == null || (requestId = priorityPassFacilityResponseV2L.getRequestId()) == null) {
                requestId = "";
            }
            return new X.FacilitiesRequested(listJ0, requestId);
        }
    }

    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$requestPriorityPassOffer$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class f extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58740j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58742l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f58743m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f58744n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ List<String> f58745o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f58746p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, String str2, String str3, List<String> list, String str4, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.f58742l = str;
            this.f58743m = str2;
            this.f58744n = str3;
            this.f58745o = list;
            this.f58746p = str4;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return Q3.this.new f(this.f58742l, this.f58743m, this.f58744n, this.f58745o, this.f58746p, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException {
            Da.b.f();
            if (this.f58740j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            PriorityPassOffersResponse priorityPassOffersResponseN = Q3.this.getPriorityPassLogic().n(this.f58742l, this.f58743m, this.f58744n, this.f58745o, this.f58746p);
            return new X.PriorityPassOffered(new PriorityPassOffer(priorityPassOffersResponseN.Gn(), priorityPassOffersResponseN.Hn(), priorityPassOffersResponseN.a4(), priorityPassOffersResponseN.In(), priorityPassOffersResponseN.Fn()));
        }
    }

    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$selectFacility$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class g extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58747j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ N8.c f58748k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(N8.c cVar, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.f58748k = cVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new g(this.f58748k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58747j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new X.FacilitySelected(this.f58748k);
        }
    }

    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$updateAvailableSubmit$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class h extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58749j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f58750k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(boolean z10, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.f58750k = z10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.f58750k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58749j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new X.AvailableSubmitUpdated(this.f58750k);
        }
    }

    @p139k7.a
    public Q3(l fastPassLogic, k premierAccessLogic, C ticketLogic, Q7.f facilityLogic, p218q8.a ticketAndHistoryLogic, p101h8.h priorityPassLogic, p009a8.f mobileOrderLogic, p023b8.e myPlanLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(premierAccessLogic, "premierAccessLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C4448t.f(priorityPassLogic, "priorityPassLogic");
        C4448t.f(mobileOrderLogic, "mobileOrderLogic");
        C4448t.f(myPlanLogic, "myPlanLogic");
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.ticketLogic = ticketLogic;
        this.facilityLogic = facilityLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
        this.priorityPassLogic = priorityPassLogic;
        this.mobileOrderLogic = mobileOrderLogic;
        this.myPlanLogic = myPlanLogic;
        this.serviceType = L8.d.PRIORITY_PASS;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: A, reason: from getter */
    public l getFastPassLogic() {
        return this.fastPassLogic;
    }

    @Override // p309x8.b
    public ActionCreate B() {
        return p309x8.b.C0570b.c(this);
    }

    @Override // p309x8.b
    public ActionCreate C(InterfaceC4805a interfaceC4805a) {
        return p309x8.b.C0570b.r(this, interfaceC4805a);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: D, reason: from getter */
    public Q7.f getFacilityLogic() {
        return this.facilityLogic;
    }

    @Override // p309x8.b
    public void E(EnumC1451l enumC1451l) {
        this.facilityCategory = enumC1451l;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: F, reason: from getter */
    public p101h8.h getPriorityPassLogic() {
        return this.priorityPassLogic;
    }

    public final ActionCreate G(PriorityPassOffer offerInfo, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C4448t.f(offerInfo, "offerInfo");
        C4448t.f(categoryType, "categoryType");
        return new ActionCreate(new d(categoryType, this, offerInfo, null));
    }

    public ActionCreate H(String str, N n10, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return p309x8.b.C0570b.k(this, str, n10, bVar);
    }

    public final ActionCreate I(N parkType, List<String> encryptTicketNoList, OpenState openState) {
        C4448t.f(parkType, "parkType");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        C4448t.f(openState, "openState");
        return new ActionCreate(new e(encryptTicketNoList, this, parkType, openState, null));
    }

    public final ActionCreate J(String offerId, String requestId, String targetDateTime, List<String> encryptTicketNoList, String facilityCode) {
        C4448t.f(offerId, "offerId");
        C4448t.f(requestId, "requestId");
        C4448t.f(targetDateTime, "targetDateTime");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        C4448t.f(facilityCode, "facilityCode");
        return new ActionCreate(new f(offerId, requestId, targetDateTime, encryptTicketNoList, facilityCode, null));
    }

    public final ActionCreate K(N8.c facilityInfo) {
        C4448t.f(facilityInfo, "facilityInfo");
        return new ActionCreate(new g(facilityInfo, null));
    }

    public final ActionCreate L(boolean enabled) {
        return new ActionCreate(new h(enabled, null));
    }

    @Override // p309x8.b
    public void a(String str) {
        this.facilityCode = str;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: a4, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: a6, reason: from getter */
    public EnumC1451l getFacilityCategory() {
        return this.facilityCategory;
    }

    @Override // p309x8.b
    public ActionCreate b() {
        return p309x8.b.C0570b.j(this);
    }

    @Override // p309x8.b
    public ActionCreate c(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, String str, String str2) {
        return p309x8.b.C0570b.g(this, bVar, str, str2);
    }

    @Override // p309x8.b
    public ActionCreate d(String str, String str2, String str3) {
        return p309x8.b.C0570b.e(this, str, str2, str3);
    }

    @Override // p309x8.b
    public ActionCreate f(String str) {
        return p309x8.b.C0570b.q(this, str);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getMobileOrderId() {
        return this.mobileOrderId;
    }

    @Override // p309x8.b
    public ActionCreate h() {
        return p309x8.b.C0570b.f(this);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: i, reason: from getter */
    public p218q8.a getTicketAndHistoryLogic() {
        return this.ticketAndHistoryLogic;
    }

    @Override // p309x8.b
    public ActionCreate j() {
        return p309x8.b.C0570b.b(this);
    }

    @Override // p309x8.b
    public ActionCreate k() {
        return p309x8.b.C0570b.d(this);
    }

    @Override // p309x8.b
    public void l(String str) {
        this.mobileOrderId = str;
    }

    public final ActionCreate m(String requestId) {
        C4448t.f(requestId, "requestId");
        return new ActionCreate(new a(requestId, this, null));
    }

    @Override // p309x8.b
    public ActionCreate n() {
        return p309x8.b.C0570b.n(this);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: o, reason: from getter */
    public C getTicketLogic() {
        return this.ticketLogic;
    }

    @Override // p309x8.b
    public ActionCreate p() {
        return p309x8.b.C0570b.o(this);
    }

    @Override // p309x8.b
    public ActionCreate q(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return p309x8.b.C0570b.m(this, bVar);
    }

    @Override // p309x8.b
    public ActionCreate r() {
        return p309x8.b.C0570b.i(this);
    }

    public final ActionCreate s(Date startAt, Date endAt) {
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        return new ActionCreate(new b(startAt, endAt, this, null));
    }

    @Override // p309x8.b
    public ActionCreate t(N n10) {
        return p309x8.b.C0570b.p(this, n10);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: u, reason: from getter */
    public p009a8.f getMobileOrderLogic() {
        return this.mobileOrderLogic;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: v, reason: from getter */
    public k getPremierAccessLogic() {
        return this.premierAccessLogic;
    }

    public final ActionCreate w() {
        return new ActionCreate(new c(null));
    }

    @Override // p309x8.b
    public List<PriorityPassTicket> x(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<? extends TicketGroupTicketV3> ticketGroupTickets) {
        List<PriorityPassTicket> listJ;
        C4448t.f(ticketGroupTickets, "ticketGroupTickets");
        return (type == null || (listJ = getPriorityPassLogic().j(ticketGroupTickets, type)) == null) ? C4423q.k() : listJ;
    }

    @Override // p309x8.b
    public ActionCreate y() {
        return p309x8.b.C0570b.a(this);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: z, reason: from getter */
    public L8.d getServiceType() {
        return this.serviceType;
    }
}
