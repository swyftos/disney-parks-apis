package p070x8;

import A8.AbstractC0287t;
import G7.J;
import O7.N;
import O7.t0;
import Q8.ContentTimeAvailableEntry;
import Q8.ContentTimeRangeEntry;
import U7.C1940p;
import U7.r;
import U7.v;
import U7.w;
import U7.x;
import U7.y;
import U7.z;
import io.realm.W;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionBookOfferResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassBookResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p011e9.e0;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;
import p8.q;

/* JADX INFO: renamed from: x8.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020$2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u001d\u0010.\u001a\u00020$2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020$2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020$2\u0006\u00105\u001a\u0002042\b\u00106\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b7\u00108J\u001d\u0010;\u001a\u00020$2\u0006\u0010:\u001a\u0002092\u0006\u00106\u001a\u00020\u0019¢\u0006\u0004\b;\u0010<J+\u0010@\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010>\u001a\u00020=2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002040\u001b¢\u0006\u0004\b@\u0010AJ/\u0010F\u001a\u00020$2\u0006\u0010B\u001a\u0002042\u0006\u0010D\u001a\u00020C2\b\u0010E\u001a\u0004\u0018\u00010+2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bF\u0010GJE\u0010J\u001a\u00020$2\u0006\u0010B\u001a\u0002042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u0010H\u001a\u00020+2\u0006\u0010I\u001a\u00020+2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bJ\u0010KJ;\u0010N\u001a\u00020$2\u0006\u0010L\u001a\u0002042\u0006\u00105\u001a\u0002042\u0006\u0010M\u001a\u0002042\f\u0010?\u001a\b\u0012\u0004\u0012\u0002040\u001b2\u0006\u0010B\u001a\u000204¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020$¢\u0006\u0004\bP\u0010QJ\u0015\u0010T\u001a\u00020$2\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ)\u0010X\u001a\u00020$2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\f\u0010W\u001a\b\u0012\u0004\u0012\u0002040\u001b¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020$¢\u0006\u0004\bZ\u0010QR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010yR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u001c\u0010\u0081\u0001\u001a\u00020|8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R*\u0010>\u001a\u0004\u0018\u00010=8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010B\u001a\u0004\u0018\u0001048\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010\u008e\u0001\u001a\u0004\u0018\u0001048\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\be\u0010\u0089\u0001\u001a\u0005\bs\u0010\u008b\u0001\"\u0006\b\u0082\u0001\u0010\u008d\u0001¨\u0006\u008f\u0001"}, d2 = {"Lx8/v3;", "Ly8/b;", "Lz8/b;", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "Lp8/q;", "ticketLogic", "LT7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Li8/h;", "priorityPassLogic", "Lb8/f;", "mobileOrderLogic", "Lc8/e;", "myPlanLogic", "LN7/a;", "creditLogic", "Lg8/f;", "parkLogic", "<init>", "(LU7/l;Lh8/k;Lp8/q;LT7/f;Lq8/a;Li8/h;Lb8/f;Lc8/e;LN7/a;Lg8/f;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTickets", "LU7/r;", "y", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;)Ljava/util/List;", "LO7/N;", "parkType", "tickets", "Lw8/b;", "R", "(LO7/N;Ljava/util/List;)Lw8/b;", "LU7/v;", "facility", "V", "(LU7/v;)Lw8/b;", "Ljava/util/Date;", "startAt", "endAt", "K", "(Ljava/util/Date;Ljava/util/Date;)Lw8/b;", "", "enabled", "W", "(Z)Lw8/b;", "", "requestId", "categoryType", "J", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Lw8/b;", "LU7/w;", "offerInfo", "N", "(LU7/w;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Lw8/b;", "LO7/l;", "facilityCategory", "encryptTicketNoList", "S", "(LO7/N;LO7/l;Ljava/util/List;)Lw8/b;", "facilityCode", "", "partySize", "targetDate", "T", "(Ljava/lang/String;ILjava/util/Date;LO7/l;)Lw8/b;", "targetStartDate", "targetEndDate", "U", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;LO7/l;)Lw8/b;", "offerId", "targetDateTime", "Q", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lw8/b;", "M", "()Lw8/b;", "Le9/e0;", "mode", "X", "(Le9/e0;)Lw8/b;", "ticketList", "conflictTicketNoList", "L", "(Ljava/util/List;Ljava/util/List;)Lw8/b;", "O", "b", "LU7/l;", "B", "()LU7/l;", "c", "Lh8/k;", "x", "()Lh8/k;", "d", "Lp8/q;", "o", "()Lp8/q;", "e", "LT7/f;", "E", "()LT7/f;", "f", "Lq8/a;", "j", "()Lq8/a;", "g", "Li8/h;", "G", "()Li8/h;", "h", "Lb8/f;", "w", "()Lb8/f;", "i", "Lc8/e;", "LN7/a;", "k", "Lg8/f;", "LM8/d;", "l", "LM8/d;", "A", "()LM8/d;", "serviceType", "m", "LO7/l;", "a6", "()LO7/l;", "F", "(LO7/l;)V", "n", "Ljava/lang/String;", "a4", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "mobileOrderId", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1847v3 implements p074y8.b, p077z8.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final U7.l fastPassLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final h8.k premierAccessLogic;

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
    private final N7.a creditLogic;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final g8.f parkLogic;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final M8.d serviceType;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private O7.l facilityCategory;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private String facilityCode;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private String mobileOrderId;

    /* JADX INFO: renamed from: x8.v3$a */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$cancelOffer$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b l;
        final /* synthetic */ C1847v3 m;

        /* JADX INFO: renamed from: x8.v3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0208a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.i.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.j.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, C1847v3 c1847v3, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = bVar;
            this.m = c1847v3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(this.k, this.l, this.m, eVar);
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
                jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = this.l;
                int i = bVar == null ? -1 : C0208a.a[bVar.ordinal()];
                if (i == 1) {
                    this.m.getFastPassLogic().i(this.k);
                } else if (i == 2 || i == 3) {
                    this.m.getFastPassLogic().l(this.k);
                } else {
                    G g = G.a;
                }
            }
            return AbstractC0287t.h.a;
        }
    }

    /* JADX INFO: renamed from: x8.v3$b */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$checkConflict$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ Date k;
        final /* synthetic */ Date l;
        final /* synthetic */ C1847v3 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Date date, Date date2, C1847v3 c1847v3, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.k = date;
            this.l = date2;
            this.m = c1847v3;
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
            return new AbstractC0287t.ConflictChecked(this.m.myPlanLogic.e(C1940p.c(this.k, this.l)));
        }
    }

    /* JADX INFO: renamed from: x8.v3$c */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$checkConflictTicket$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<r> k;
        final /* synthetic */ List<String> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List<r> list, List<String> list2, Ca.e<? super c> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = list2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(this.k, this.l, eVar);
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
            List<r> list = this.k;
            List<String> list2 = this.l;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                TicketInfoV7 ticketInfoV7Bn = ((r) obj2).g().bn();
                if (C1321q.Z(list2, ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null)) {
                    arrayList.add(obj2);
                }
            }
            return new AbstractC0287t.ConflictTicketListGot(arrayList);
        }
    }

    /* JADX INFO: renamed from: x8.v3$d */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$clearStandbyPassAvailableTimeAndOffer$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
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
            return AbstractC0287t.l.a;
        }
    }

    /* JADX INFO: renamed from: x8.v3$e */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$confirmTicketingStandbyPass$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b k;
        final /* synthetic */ C1847v3 l;
        final /* synthetic */ w m;

        /* JADX INFO: renamed from: x8.v3$e$a */
        /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.i.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.j.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, C1847v3 c1847v3, w wVar, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.k = bVar;
            this.l = c1847v3;
            this.m = wVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new e(this.k, this.l, this.m, eVar);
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
            int i = a.a[this.k.ordinal()];
            if (i == 1) {
                SbpAttractionBookOfferResponse sbpAttractionBookOfferResponseA = this.l.getFastPassLogic().A(this.m.d());
                this.l.getFastPassLogic().M(sbpAttractionBookOfferResponseA);
                return new AbstractC0287t.StandbyPassTicketingConfirmed(sbpAttractionBookOfferResponseA != null ? sbpAttractionBookOfferResponseA.Zm() : null, sbpAttractionBookOfferResponseA != null ? sbpAttractionBookOfferResponseA.an() : null);
            }
            if (i != 2 && i != 3) {
                return new AbstractC0287t.StandbyPassTicketingConfirmed(null, new W());
            }
            StandbyPassBookResponseV3 standbyPassBookResponseV3H = this.l.getFastPassLogic().H(this.m.d());
            this.l.getFastPassLogic().K(standbyPassBookResponseV3H);
            return new AbstractC0287t.StandbyPassTicketingConfirmed(standbyPassBookResponseV3H.Zm(), new W());
        }
    }

    /* JADX INFO: renamed from: x8.v3$f */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$getParkCondition$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        f(Ca.e<? super f> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1847v3.this.new f(eVar);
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
            return new AbstractC0287t.ParkConditionGot(C1847v3.this.parkLogic.g());
        }
    }

    /* JADX INFO: renamed from: x8.v3$g */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$requestStandbyPassAttractionOffer$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ List<String> o;
        final /* synthetic */ String p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, String str2, String str3, List<String> list, String str4, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = str2;
            this.n = str3;
            this.o = list;
            this.p = str4;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1847v3.this.new g(this.l, this.m, this.n, this.o, this.p, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            SbpAttractionOffersResponse sbpAttractionOffersResponseC = C1847v3.this.getFastPassLogic().C(this.l, this.m, this.n, this.o, this.p);
            if (sbpAttractionOffersResponseC != null) {
                return new AbstractC0287t.StandbyPassOffered(new w(sbpAttractionOffersResponseC));
            }
            throw new ServerErrorException();
        }
    }

    /* JADX INFO: renamed from: x8.v3$h */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$requestStandbyPassAttractions$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<r> k;
        final /* synthetic */ C1847v3 l;
        final /* synthetic */ N m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(List<r> list, C1847v3 c1847v3, N n, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = c1847v3;
            this.m = n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            J jB;
            Collection collectionK;
            Collection collectionK2;
            String strB;
            List listC;
            List<SbpAttractionOffer> listA;
            U7.s sVar;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (this.k.isEmpty()) {
                jB = null;
            } else {
                U7.l fastPassLogic = this.l.getFastPassLogic();
                N n = this.m;
                List<r> list = this.k;
                ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((r) it.next()).g().Zm());
                }
                jB = fastPassLogic.B(n, arrayList);
            }
            String str = "";
            if (jB == null || (listA = jB.a()) == null) {
                collectionK = C1321q.k();
            } else {
                C1847v3 c1847v3 = this.l;
                collectionK = new ArrayList();
                for (SbpAttractionOffer sbpAttractionOffer : listA) {
                    AttractionV2 attractionV2I = c1847v3.getFacilityLogic().i(sbpAttractionOffer.a4());
                    if (attractionV2I != null) {
                        String strBn = sbpAttractionOffer.bn();
                        Date dateCn = sbpAttractionOffer.cn();
                        Date dateAn = sbpAttractionOffer.an();
                        W wZm = sbpAttractionOffer.Zm();
                        ArrayList arrayList2 = new ArrayList(C1321q.v(wZm, 10));
                        Iterator it2 = wZm.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((RealmString) it2.next()).Zm());
                        }
                        String strC4 = sbpAttractionOffer.c4();
                        sVar = new U7.s(attractionV2I, strBn, dateCn, dateAn, arrayList2, strC4 == null ? "" : strC4);
                    } else {
                        sVar = null;
                    }
                    if (sVar != null) {
                        collectionK.add(sVar);
                    }
                }
            }
            if (jB == null || (listC = jB.c()) == null) {
                collectionK2 = C1321q.k();
            } else {
                C1847v3 c1847v4 = this.l;
                collectionK2 = new ArrayList();
                Iterator it3 = listC.iterator();
                while (it3.hasNext()) {
                    AttractionV2 attractionV2I2 = c1847v4.getFacilityLogic().i(((t0) it3.next()).a());
                    z zVar = attractionV2I2 != null ? new z(attractionV2I2) : null;
                    if (zVar != null) {
                        collectionK2.add(zVar);
                    }
                }
            }
            List listJ0 = C1321q.J0(collectionK, collectionK2);
            if (jB != null && (strB = jB.b()) != null) {
                str = strB;
            }
            return new AbstractC0287t.FacilitiesRequested(listJ0, str);
        }
    }

    /* JADX INFO: renamed from: x8.v3$i */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$requestStandbyPassAvailableFacilityResponse$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class i extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ N l;
        final /* synthetic */ O7.l m;
        final /* synthetic */ List<String> n;

        /* JADX INFO: renamed from: x8.v3$i$a */
        /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[O7.l.values().length];
                try {
                    iArr[O7.l.e.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[O7.l.f.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(N n, O7.l lVar, List<String> list, Ca.e<? super i> eVar) {
            super(1, eVar);
            this.l = n;
            this.m = lVar;
            this.n = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1847v3.this.new i(this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((i) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            x yVar;
            AttractionV2 attractionV2I;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            W<StandbyPassAvailableFacility> wZm = C1847v3.this.getFastPassLogic().F(this.l, this.m, this.n).Zm();
            O7.l lVar = this.m;
            C1847v3 c1847v3 = C1847v3.this;
            ArrayList arrayList = new ArrayList();
            for (StandbyPassAvailableFacility standbyPassAvailableFacility : wZm) {
                int i = a.a[lVar.ordinal()];
                x xVar = null;
                if (i == 1) {
                    AttractionV2 attractionV2I2 = c1847v3.getFacilityLogic().i(standbyPassAvailableFacility.a4());
                    if (attractionV2I2 != null) {
                        String strC4 = standbyPassAvailableFacility.c4();
                        boolean zZm = standbyPassAvailableFacility.Zm();
                        W wAn = standbyPassAvailableFacility.an();
                        ArrayList arrayList2 = new ArrayList(C1321q.v(wAn, 10));
                        Iterator it = wAn.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((RealmString) it.next()).Zm());
                        }
                        yVar = new y(attractionV2I2, strC4, zZm, arrayList2);
                        xVar = yVar;
                    }
                } else if (i == 2 && (attractionV2I = c1847v3.getFacilityLogic().i(standbyPassAvailableFacility.a4())) != null) {
                    String strC5 = standbyPassAvailableFacility.c4();
                    boolean zZm2 = standbyPassAvailableFacility.Zm();
                    W wAn2 = standbyPassAvailableFacility.an();
                    ArrayList arrayList3 = new ArrayList(C1321q.v(wAn2, 10));
                    Iterator it2 = wAn2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((RealmString) it2.next()).Zm());
                    }
                    yVar = new x(attractionV2I, strC5, zZm2, arrayList3);
                    xVar = yVar;
                }
                if (xVar != null) {
                    arrayList.add(xVar);
                }
            }
            return new AbstractC0287t.FacilitiesRequested(arrayList, "");
        }
    }

    /* JADX INFO: renamed from: x8.v3$j */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$requestStandbyPassAvailableTimeAndOffer$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class j extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ int m;
        final /* synthetic */ Date n;
        final /* synthetic */ O7.l o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, int i, Date date, O7.l lVar, Ca.e<? super j> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = i;
            this.n = date;
            this.o = lVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1847v3.this.new j(this.l, this.m, this.n, this.o, eVar);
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
            return new AbstractC0287t.StandbyPassAvailableTimeAndOfferRequested(this.n, C1847v3.this.getFastPassLogic().G(this.l, this.m, this.n, this.o));
        }
    }

    /* JADX INFO: renamed from: x8.v3$k */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$requestStandbyPassOffer$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class k extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ List<r> m;
        final /* synthetic */ Date n;
        final /* synthetic */ Date o;
        final /* synthetic */ String p;
        final /* synthetic */ O7.l q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, List<r> list, Date date, Date date2, String str2, O7.l lVar, Ca.e<? super k> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = list;
            this.n = date;
            this.o = date2;
            this.p = str2;
            this.q = lVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1847v3.this.new k(this.l, this.m, this.n, this.o, this.p, this.q, eVar);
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
            U7.l fastPassLogic = C1847v3.this.getFastPassLogic();
            String str = this.l;
            List<r> list = this.m;
            ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((r) it.next()).g());
            }
            return new AbstractC0287t.StandbyPassOffered(new w(fastPassLogic.I(str, arrayList, this.n, this.o, this.p, this.q)));
        }
    }

    /* JADX INFO: renamed from: x8.v3$l */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$selectFacility$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class l extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ v k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(v vVar, Ca.e<? super l> eVar) {
            super(1, eVar);
            this.k = vVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new l(this.k, eVar);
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
            s.b(obj);
            return new AbstractC0287t.FacilitySelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.v3$m */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$updateAvailableSubmit$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class m extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(boolean z, Ca.e<? super m> eVar) {
            super(1, eVar);
            this.k = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new m(this.k, eVar);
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
            return new AbstractC0287t.AvailableSubmitUpdated(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.v3$n */
    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$updateStandbyPassRequestMode$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class n extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ e0 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(e0 e0Var, Ca.e<? super n> eVar) {
            super(1, eVar);
            this.k = e0Var;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new n(this.k, eVar);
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
            return new AbstractC0287t.StandbyPassRequestModeUpdated(this.k);
        }
    }

    public C1847v3(U7.l fastPassLogic, h8.k premierAccessLogic, q ticketLogic, T7.f facilityLogic, q8.a ticketAndHistoryLogic, i8.h priorityPassLogic, b8.f mobileOrderLogic, c8.e myPlanLogic, N7.a creditLogic, g8.f parkLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(premierAccessLogic, "premierAccessLogic");
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C1346t.f(priorityPassLogic, "priorityPassLogic");
        C1346t.f(mobileOrderLogic, "mobileOrderLogic");
        C1346t.f(myPlanLogic, "myPlanLogic");
        C1346t.f(creditLogic, "creditLogic");
        C1346t.f(parkLogic, "parkLogic");
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.ticketLogic = ticketLogic;
        this.facilityLogic = facilityLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
        this.priorityPassLogic = priorityPassLogic;
        this.mobileOrderLogic = mobileOrderLogic;
        this.myPlanLogic = myPlanLogic;
        this.creditLogic = creditLogic;
        this.parkLogic = parkLogic;
        this.serviceType = M8.d.STANDBY_PASS;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: A, reason: from getter */
    public M8.d getServiceType() {
        return this.serviceType;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: B, reason: from getter */
    public U7.l getFastPassLogic() {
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

    public final ActionCreate J(String requestId, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(requestId, "requestId");
        return new ActionCreate(new a(requestId, categoryType, this, null));
    }

    public final ActionCreate K(Date startAt, Date endAt) {
        C1346t.f(startAt, "startAt");
        C1346t.f(endAt, "endAt");
        return new ActionCreate(new b(startAt, endAt, this, null));
    }

    public final ActionCreate L(List<r> ticketList, List<String> conflictTicketNoList) {
        C1346t.f(ticketList, "ticketList");
        C1346t.f(conflictTicketNoList, "conflictTicketNoList");
        return new ActionCreate(new c(ticketList, conflictTicketNoList, null));
    }

    public final ActionCreate M() {
        return new ActionCreate(new d(null));
    }

    public final ActionCreate N(w offerInfo, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(offerInfo, "offerInfo");
        C1346t.f(categoryType, "categoryType");
        return new ActionCreate(new e(categoryType, this, offerInfo, null));
    }

    public final ActionCreate O() {
        return new ActionCreate(new f(null));
    }

    public ActionCreate P(String str, N n2, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return p074y8.b.C0213b.l(this, str, n2, bVar);
    }

    public final ActionCreate Q(String offerId, String requestId, String targetDateTime, List<String> encryptTicketNoList, String facilityCode) {
        C1346t.f(offerId, "offerId");
        C1346t.f(requestId, "requestId");
        C1346t.f(targetDateTime, "targetDateTime");
        C1346t.f(encryptTicketNoList, "encryptTicketNoList");
        C1346t.f(facilityCode, "facilityCode");
        return new ActionCreate(new g(offerId, requestId, targetDateTime, encryptTicketNoList, facilityCode, null));
    }

    public final ActionCreate R(N parkType, List<r> tickets) {
        C1346t.f(parkType, "parkType");
        C1346t.f(tickets, "tickets");
        return new ActionCreate(new h(tickets, this, parkType, null));
    }

    public final ActionCreate S(N parkType, O7.l facilityCategory, List<String> encryptTicketNoList) {
        C1346t.f(parkType, "parkType");
        C1346t.f(facilityCategory, "facilityCategory");
        C1346t.f(encryptTicketNoList, "encryptTicketNoList");
        return new ActionCreate(new i(parkType, facilityCategory, encryptTicketNoList, null));
    }

    public final ActionCreate T(String facilityCode, int partySize, Date targetDate, O7.l facilityCategory) {
        C1346t.f(facilityCode, "facilityCode");
        C1346t.f(facilityCategory, "facilityCategory");
        return new ActionCreate(new j(facilityCode, partySize, targetDate, facilityCategory, null));
    }

    public final ActionCreate U(String facilityCode, List<r> tickets, Date targetStartDate, Date targetEndDate, String requestId, O7.l facilityCategory) {
        C1346t.f(facilityCode, "facilityCode");
        C1346t.f(tickets, "tickets");
        C1346t.f(targetStartDate, "targetStartDate");
        C1346t.f(targetEndDate, "targetEndDate");
        C1346t.f(facilityCategory, "facilityCategory");
        return new ActionCreate(new k(facilityCode, tickets, targetStartDate, targetEndDate, requestId, facilityCategory, null));
    }

    public final ActionCreate V(v facility) {
        C1346t.f(facility, "facility");
        return new ActionCreate(new l(facility, null));
    }

    public final ActionCreate W(boolean enabled) {
        return new ActionCreate(new m(enabled, null));
    }

    public final ActionCreate X(e0 mode) {
        C1346t.f(mode, "mode");
        return new ActionCreate(new n(mode, null));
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

    @Override // p077z8.b
    public ActionCreate f() {
        return z8.b.a.a(this);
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

    @Override // p077z8.b
    public ActionCreate p(ContentTimeRangeEntry contentTimeRangeEntry) {
        return z8.b.a.c(this, contentTimeRangeEntry);
    }

    @Override // p074y8.b
    public ActionCreate q() {
        return p074y8.b.C0213b.p(this);
    }

    @Override // p074y8.b
    public ActionCreate r(N n2) {
        return p074y8.b.C0213b.q(this, n2);
    }

    @Override // p074y8.b
    public ActionCreate s(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return p074y8.b.C0213b.n(this, bVar);
    }

    @Override // p074y8.b
    public ActionCreate t() {
        return p074y8.b.C0213b.j(this);
    }

    @Override // p077z8.b
    public ActionCreate u(ContentTimeAvailableEntry contentTimeAvailableEntry) {
        return z8.b.a.d(this, contentTimeAvailableEntry);
    }

    @Override // p077z8.b
    public ActionCreate v() {
        return z8.b.a.b(this);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: w, reason: from getter */
    public b8.f getMobileOrderLogic() {
        return this.mobileOrderLogic;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: x, reason: from getter */
    public h8.k getPremierAccessLogic() {
        return this.premierAccessLogic;
    }

    @Override // p074y8.b
    public List<r> y(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<? extends TicketGroupTicketV3> ticketGroupTickets) {
        List<r> listX;
        C1346t.f(ticketGroupTickets, "ticketGroupTickets");
        return (type == null || (listX = getFastPassLogic().x(ticketGroupTickets, type)) == null) ? C1321q.k() : listX;
    }

    @Override // p074y8.b
    public ActionCreate z() {
        return p074y8.b.C0213b.a(this);
    }
}
