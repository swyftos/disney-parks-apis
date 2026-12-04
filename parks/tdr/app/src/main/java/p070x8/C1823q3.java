package p070x8;

import A8.X;
import O7.N;
import O7.m0;
import U7.C1940p;
import U7.l;
import h8.k;
import i8.j;
import i8.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassOffer;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;
import p8.q;

/* JADX INFO: renamed from: x8.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b \u0010!J+\u0010(\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00162\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J;\u00102\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020$2\u0006\u00100\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00162\u0006\u00101\u001a\u00020$¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020$¢\u0006\u0004\b4\u00105J\u001d\u00109\u001a\u00020\u001f2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u000206¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u001f¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010c\u001a\u00020_8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010`\u001a\u0004\ba\u0010bR$\u0010k\u001a\u0004\u0018\u00010d8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR$\u00101\u001a\u0004\u0018\u00010$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010s\u001a\u0004\u0018\u00010$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010m\u001a\u0004\bY\u0010o\"\u0004\br\u0010q¨\u0006t"}, d2 = {"Lx8/q3;", "Ly8/b;", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "Lp8/q;", "ticketLogic", "LT7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Li8/h;", "priorityPassLogic", "Lb8/f;", "mobileOrderLogic", "Lc8/e;", "myPlanLogic", "<init>", "(LU7/l;Lh8/k;Lp8/q;LT7/f;Lq8/a;Li8/h;Lb8/f;Lc8/e;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTickets", "Li8/k;", "y", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;)Ljava/util/List;", "Li8/j;", "offerInfo", "categoryType", "Lw8/b;", "H", "(Li8/j;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Lw8/b;", "LO7/N;", "parkType", "", "encryptTicketNoList", "Lg8/a;", "openState", "J", "(LO7/N;Ljava/util/List;Lg8/a;)Lw8/b;", "LO8/c;", "facilityInfo", "L", "(LO8/c;)Lw8/b;", "offerId", "requestId", "targetDateTime", "facilityCode", "K", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lw8/b;", "p", "(Ljava/lang/String;)Lw8/b;", "Ljava/util/Date;", "startAt", "endAt", "u", "(Ljava/util/Date;Ljava/util/Date;)Lw8/b;", "v", "()Lw8/b;", "", "enabled", "M", "(Z)Lw8/b;", "b", "LU7/l;", "B", "()LU7/l;", "c", "Lh8/k;", "x", "()Lh8/k;", "d", "Lp8/q;", "o", "()Lp8/q;", "e", "LT7/f;", "E", "()LT7/f;", "f", "Lq8/a;", "j", "()Lq8/a;", "g", "Li8/h;", "G", "()Li8/h;", "h", "Lb8/f;", "w", "()Lb8/f;", "i", "Lc8/e;", "LM8/d;", "LM8/d;", "A", "()LM8/d;", "serviceType", "LO7/l;", "k", "LO7/l;", "a6", "()LO7/l;", "F", "(LO7/l;)V", "facilityCategory", "l", "Ljava/lang/String;", "a4", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "m", "mobileOrderId", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1823q3 implements p074y8.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final T7.f facilityLogic;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final q8.a ticketAndHistoryLogic;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final i8.h priorityPassLogic;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final b8.f mobileOrderLogic;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final c8.e myPlanLogic;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final M8.d serviceType;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private O7.l facilityCategory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private String facilityCode;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private String mobileOrderId;

    /* JADX INFO: renamed from: x8.q3$a */
    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$cancelPriorityPassOffer$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ C1823q3 l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, C1823q3 c1823q3, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = c1823q3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(this.k, this.l, eVar);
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
            if (this.k.length() > 0) {
                this.l.getPriorityPassLogic().g(this.k);
            }
            return X.f.a;
        }
    }

    /* JADX INFO: renamed from: x8.q3$b */
    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$checkConflict$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ Date k;
        final /* synthetic */ Date l;
        final /* synthetic */ C1823q3 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Date date, Date date2, C1823q3 c1823q3, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.k = date;
            this.l = date2;
            this.m = c1823q3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(this.k, this.l, this.m, eVar);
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
            return new X.ConflictChecked(this.m.myPlanLogic.e(C1940p.c(this.k, this.l)));
        }
    }

    /* JADX INFO: renamed from: x8.q3$c */
    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$clearConflict$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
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
            return X.c.a;
        }
    }

    /* JADX INFO: renamed from: x8.q3$d */
    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$confirmTicketingPriorityPass$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b k;
        final /* synthetic */ C1823q3 l;
        final /* synthetic */ j m;

        /* JADX INFO: renamed from: x8.q3$d$a */
        /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, C1823q3 c1823q3, j jVar, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.k = bVar;
            this.l = c1823q3;
            this.m = jVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(this.k, this.l, this.m, eVar);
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
            if (a.a[this.k.ordinal()] != 1) {
                return new X.PriorityPassTicketingConfirmed(null, null, 2, null);
            }
            PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2K = this.l.getPriorityPassLogic().k(this.m.c());
            this.l.getPriorityPassLogic().p(priorityPassBookOfferResponseV2K);
            return new X.PriorityPassTicketingConfirmed(priorityPassBookOfferResponseV2K.Zm(), priorityPassBookOfferResponseV2K.an());
        }
    }

    /* JADX INFO: renamed from: x8.q3$e */
    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$requestPriorityPassFacilities$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<String> k;
        final /* synthetic */ C1823q3 l;
        final /* synthetic */ N m;
        final /* synthetic */ g8.a n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(List<String> list, C1823q3 c1823q3, N n, g8.a aVar, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = c1823q3;
            this.m = n;
            this.n = aVar;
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
            Collection collectionK;
            Collection collectionK2;
            String strB;
            List listC;
            List<PriorityPassOffer> listA;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            List<String> list = this.k;
            if (list.isEmpty()) {
                list = null;
            }
            G7.G gL = list != null ? this.l.getPriorityPassLogic().l(this.m, list) : null;
            if (gL == null || (listA = gL.a()) == null) {
                collectionK = C1321q.k();
            } else {
                C1823q3 c1823q3 = this.l;
                g8.a aVar = this.n;
                collectionK = new ArrayList();
                for (PriorityPassOffer priorityPassOffer : listA) {
                    AttractionV2 attractionV2I = c1823q3.getFacilityLogic().i(priorityPassOffer.a4());
                    i8.a aVar2 = attractionV2I != null ? new i8.a(attractionV2I, priorityPassOffer.bn(), priorityPassOffer.cn(), priorityPassOffer.an(), priorityPassOffer.c4(), aVar) : null;
                    if (aVar2 != null) {
                        collectionK.add(aVar2);
                    }
                }
            }
            if (gL == null || (listC = gL.c()) == null) {
                collectionK2 = C1321q.k();
            } else {
                C1823q3 c1823q4 = this.l;
                g8.a aVar3 = this.n;
                collectionK2 = new ArrayList();
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    AttractionV2 attractionV2I2 = c1823q4.getFacilityLogic().i(((m0) it.next()).a());
                    m mVar = attractionV2I2 != null ? new m(attractionV2I2, aVar3) : null;
                    if (mVar != null) {
                        collectionK2.add(mVar);
                    }
                }
            }
            List listJ0 = C1321q.J0(collectionK, collectionK2);
            if (gL == null || (strB = gL.b()) == null) {
                strB = "";
            }
            return new X.FacilitiesRequested(listJ0, strB);
        }
    }

    /* JADX INFO: renamed from: x8.q3$f */
    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$requestPriorityPassOffer$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ List<String> o;
        final /* synthetic */ String p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, String str2, String str3, List<String> list, String str4, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = str2;
            this.n = str3;
            this.o = list;
            this.p = str4;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1823q3.this.new f(this.l, this.m, this.n, this.o, this.p, eVar);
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
            PriorityPassOffersResponse priorityPassOffersResponseN = C1823q3.this.getPriorityPassLogic().n(this.l, this.m, this.n, this.o, this.p);
            return new X.PriorityPassOffered(new j(priorityPassOffersResponseN.an(), priorityPassOffersResponseN.bn(), priorityPassOffersResponseN.a4(), priorityPassOffersResponseN.cn(), priorityPassOffersResponseN.Zm()));
        }
    }

    /* JADX INFO: renamed from: x8.q3$g */
    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$selectFacility$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ O8.c k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(O8.c cVar, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.k = cVar;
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
            return new X.FacilitySelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.q3$h */
    /* JADX INFO: compiled from: PriorityPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PriorityPassScreenActionCreator$updateAvailableSubmit$1", f = "PriorityPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(boolean z, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.k = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.k, eVar);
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
            return new X.AvailableSubmitUpdated(this.k);
        }
    }

    @o7.a
    public C1823q3(l fastPassLogic, k premierAccessLogic, q ticketLogic, T7.f facilityLogic, q8.a ticketAndHistoryLogic, i8.h priorityPassLogic, b8.f mobileOrderLogic, c8.e myPlanLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(premierAccessLogic, "premierAccessLogic");
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C1346t.f(priorityPassLogic, "priorityPassLogic");
        C1346t.f(mobileOrderLogic, "mobileOrderLogic");
        C1346t.f(myPlanLogic, "myPlanLogic");
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.ticketLogic = ticketLogic;
        this.facilityLogic = facilityLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
        this.priorityPassLogic = priorityPassLogic;
        this.mobileOrderLogic = mobileOrderLogic;
        this.myPlanLogic = myPlanLogic;
        this.serviceType = M8.d.PRIORITY_PASS;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: A, reason: from getter */
    public M8.d getServiceType() {
        return this.serviceType;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: B, reason: from getter */
    public l getFastPassLogic() {
        return this.fastPassLogic;
    }

    @Override // p074y8.b
    public ActionCreate C() {
        return p074y8.b.C0213b.c(this);
    }

    @Override // p074y8.b
    public ActionCreate D(p8.a aVar) {
        return p074y8.b.C0213b.s(this, aVar);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: E, reason: from getter */
    public T7.f getFacilityLogic() {
        return this.facilityLogic;
    }

    @Override // p074y8.b
    public void F(O7.l lVar) {
        this.facilityCategory = lVar;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: G, reason: from getter */
    public i8.h getPriorityPassLogic() {
        return this.priorityPassLogic;
    }

    public final ActionCreate H(j offerInfo, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(offerInfo, "offerInfo");
        C1346t.f(categoryType, "categoryType");
        return new ActionCreate(new d(categoryType, this, offerInfo, null));
    }

    public ActionCreate I(String str, N n, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return p074y8.b.C0213b.l(this, str, n, bVar);
    }

    public final ActionCreate J(N parkType, List<String> encryptTicketNoList, g8.a openState) {
        C1346t.f(parkType, "parkType");
        C1346t.f(encryptTicketNoList, "encryptTicketNoList");
        C1346t.f(openState, "openState");
        return new ActionCreate(new e(encryptTicketNoList, this, parkType, openState, null));
    }

    public final ActionCreate K(String offerId, String requestId, String targetDateTime, List<String> encryptTicketNoList, String facilityCode) {
        C1346t.f(offerId, "offerId");
        C1346t.f(requestId, "requestId");
        C1346t.f(targetDateTime, "targetDateTime");
        C1346t.f(encryptTicketNoList, "encryptTicketNoList");
        C1346t.f(facilityCode, "facilityCode");
        return new ActionCreate(new f(offerId, requestId, targetDateTime, encryptTicketNoList, facilityCode, null));
    }

    public final ActionCreate L(O8.c facilityInfo) {
        C1346t.f(facilityInfo, "facilityInfo");
        return new ActionCreate(new g(facilityInfo, null));
    }

    public final ActionCreate M(boolean enabled) {
        return new ActionCreate(new h(enabled, null));
    }

    @Override // p074y8.b
    public void a(String str) {
        this.facilityCode = str;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: a4, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: a6, reason: from getter */
    public O7.l getFacilityCategory() {
        return this.facilityCategory;
    }

    @Override // p074y8.b
    public ActionCreate b() {
        return p074y8.b.C0213b.k(this);
    }

    @Override // p074y8.b
    public ActionCreate c(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, String str, String str2) {
        return p074y8.b.C0213b.h(this, bVar, str, str2);
    }

    @Override // p074y8.b
    public ActionCreate d(String str, String str2, String str3) {
        return p074y8.b.C0213b.e(this, str, str2, str3);
    }

    @Override // p074y8.b
    public ActionCreate e() {
        return p074y8.b.C0213b.g(this);
    }

    @Override // p074y8.b
    public ActionCreate g(String str) {
        return p074y8.b.C0213b.r(this, str);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getMobileOrderId() {
        return this.mobileOrderId;
    }

    @Override // p074y8.b
    public ActionCreate i() {
        return p074y8.b.C0213b.f(this);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: j, reason: from getter */
    public q8.a getTicketAndHistoryLogic() {
        return this.ticketAndHistoryLogic;
    }

    @Override // p074y8.b
    public ActionCreate k() {
        return p074y8.b.C0213b.b(this);
    }

    @Override // p074y8.b
    public ActionCreate l() {
        return p074y8.b.C0213b.d(this);
    }

    @Override // p074y8.b
    public void m(String str) {
        this.mobileOrderId = str;
    }

    @Override // p074y8.b
    public ActionCreate n() {
        return p074y8.b.C0213b.o(this);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: o, reason: from getter */
    public q getTicketLogic() {
        return this.ticketLogic;
    }

    public final ActionCreate p(String requestId) {
        C1346t.f(requestId, "requestId");
        return new ActionCreate(new a(requestId, this, null));
    }

    @Override // p074y8.b
    public ActionCreate q() {
        return p074y8.b.C0213b.p(this);
    }

    @Override // p074y8.b
    public ActionCreate r(N n) {
        return p074y8.b.C0213b.q(this, n);
    }

    @Override // p074y8.b
    public ActionCreate s(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return p074y8.b.C0213b.n(this, bVar);
    }

    @Override // p074y8.b
    public ActionCreate t() {
        return p074y8.b.C0213b.j(this);
    }

    public final ActionCreate u(Date startAt, Date endAt) {
        C1346t.f(startAt, "startAt");
        C1346t.f(endAt, "endAt");
        return new ActionCreate(new b(startAt, endAt, this, null));
    }

    public final ActionCreate v() {
        return new ActionCreate(new c(null));
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: w, reason: from getter */
    public b8.f getMobileOrderLogic() {
        return this.mobileOrderLogic;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: x, reason: from getter */
    public k getPremierAccessLogic() {
        return this.premierAccessLogic;
    }

    @Override // p074y8.b
    public List<i8.k> y(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<? extends TicketGroupTicketV3> ticketGroupTickets) {
        List<i8.k> listJ;
        C1346t.f(ticketGroupTickets, "ticketGroupTickets");
        return (type == null || (listJ = getPriorityPassLogic().j(ticketGroupTickets, type)) == null) ? C1321q.k() : listJ;
    }

    @Override // p074y8.b
    public ActionCreate z() {
        return p074y8.b.C0213b.a(this);
    }
}
