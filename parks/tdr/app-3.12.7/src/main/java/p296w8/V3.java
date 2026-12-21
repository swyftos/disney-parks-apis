package p296w8;

import D7.SbpAttractionFacilityResponseV2;
import L7.EnumC1451l;
import L7.N;
import L7.SbpAttractionUnavailableFacilityV2;
import P8.ContentTimeAvailableEntry;
import P8.ContentTimeRangeEntry;
import R7.FastPassTicket;
import R7.StandbyPassAttraction;
import R7.StandbyPassOffer;
import R7.StandbyPassRestaurant;
import R7.StandbyPassShop;
import R7.UnavailableStandbyPassAttraction;
import R7.v;
import io.realm.W;
import java.io.IOException;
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
import p050d9.e0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.C;
import p205p8.InterfaceC4805a;
import p283v8.ActionCreate;
import p311xa.C5737p;
import p335z8.AbstractC5815t;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020$2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u001d\u0010.\u001a\u00020$2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020$2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020$2\u0006\u00105\u001a\u0002042\b\u00106\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b7\u00108J\u001d\u0010;\u001a\u00020$2\u0006\u0010:\u001a\u0002092\u0006\u00106\u001a\u00020\u0019¢\u0006\u0004\b;\u0010<J+\u0010@\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010>\u001a\u00020=2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002040\u001b¢\u0006\u0004\b@\u0010AJ/\u0010F\u001a\u00020$2\u0006\u0010B\u001a\u0002042\u0006\u0010D\u001a\u00020C2\b\u0010E\u001a\u0004\u0018\u00010+2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bF\u0010GJE\u0010J\u001a\u00020$2\u0006\u0010B\u001a\u0002042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u0010H\u001a\u00020+2\u0006\u0010I\u001a\u00020+2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bJ\u0010KJ;\u0010N\u001a\u00020$2\u0006\u0010L\u001a\u0002042\u0006\u00105\u001a\u0002042\u0006\u0010M\u001a\u0002042\f\u0010?\u001a\b\u0012\u0004\u0012\u0002040\u001b2\u0006\u0010B\u001a\u000204¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020$¢\u0006\u0004\bP\u0010QJ\u0015\u0010T\u001a\u00020$2\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ)\u0010X\u001a\u00020$2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\f\u0010W\u001a\b\u0012\u0004\u0012\u0002040\u001b¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020$¢\u0006\u0004\bZ\u0010QR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010wR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u001c\u0010\u0081\u0001\u001a\u00020|8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R*\u0010>\u001a\u0004\u0018\u00010=8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010B\u001a\u0004\u0018\u0001048\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R(\u0010\u008e\u0001\u001a\u0004\u0018\u0001048\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\be\u0010\u0089\u0001\u001a\u0005\bo\u0010\u008b\u0001\"\u0005\b}\u0010\u008d\u0001¨\u0006\u008f\u0001"}, d2 = {"Lw8/V3;", "Lx8/b;", "Ly8/b;", "LR7/l;", "fastPassLogic", "Lg8/k;", "premierAccessLogic", "Lp8/C;", "ticketLogic", "LQ7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Lh8/h;", "priorityPassLogic", "La8/f;", "mobileOrderLogic", "Lb8/e;", "myPlanLogic", "LK7/a;", "creditLogic", "Lf8/f;", "parkLogic", "<init>", "(LR7/l;Lg8/k;Lp8/C;LQ7/f;Lq8/a;Lh8/h;La8/f;Lb8/e;LK7/a;Lf8/f;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTickets", "LR7/r;", "x", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;)Ljava/util/List;", "LL7/N;", "parkType", "tickets", "Lv8/b;", "Q", "(LL7/N;Ljava/util/List;)Lv8/b;", "LR7/v;", "facility", "U", "(LR7/v;)Lv8/b;", "Ljava/util/Date;", "startAt", "endAt", "J", "(Ljava/util/Date;Ljava/util/Date;)Lv8/b;", "", "enabled", "V", "(Z)Lv8/b;", "", "requestId", "categoryType", "I", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Lv8/b;", "LR7/w;", "offerInfo", "M", "(LR7/w;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Lv8/b;", "LL7/l;", "facilityCategory", "encryptTicketNoList", "R", "(LL7/N;LL7/l;Ljava/util/List;)Lv8/b;", "facilityCode", "", "partySize", "targetDate", "S", "(Ljava/lang/String;ILjava/util/Date;LL7/l;)Lv8/b;", "targetStartDate", "targetEndDate", "T", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;LL7/l;)Lv8/b;", "offerId", "targetDateTime", "P", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lv8/b;", "L", "()Lv8/b;", "Ld9/e0;", "mode", "W", "(Ld9/e0;)Lv8/b;", "ticketList", "conflictTicketNoList", "K", "(Ljava/util/List;Ljava/util/List;)Lv8/b;", "N", "b", "LR7/l;", "A", "()LR7/l;", "c", "Lg8/k;", "v", "()Lg8/k;", "d", "Lp8/C;", "o", "()Lp8/C;", "e", "LQ7/f;", "D", "()LQ7/f;", "f", "Lq8/a;", "i", "()Lq8/a;", "g", "Lh8/h;", "F", "()Lh8/h;", "h", "La8/f;", "u", "()La8/f;", "Lb8/e;", "j", "LK7/a;", "k", "Lf8/f;", "LL8/d;", "l", "LL8/d;", "z", "()LL8/d;", "serviceType", "m", "LL7/l;", "a6", "()LL7/l;", "E", "(LL7/l;)V", "n", "Ljava/lang/String;", "a4", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "mobileOrderId", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class V3 implements p309x8.b, p322y8.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final R7.l fastPassLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p088g8.k premierAccessLogic;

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
    private final K7.a creditLogic;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final p075f8.f parkLogic;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final L8.d serviceType;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private EnumC1451l facilityCategory;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String facilityCode;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String mobileOrderId;

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$cancelOffer$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58926j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f58927k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b f58928l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ V3 f58929m;

        /* JADX INFO: renamed from: w8.V3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0551a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58930a;

            static {
                int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44175i.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44176j.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f58930a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, V3 v10, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.f58927k = str;
            this.f58928l = bVar;
            this.f58929m = v10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(this.f58927k, this.f58928l, this.f58929m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58926j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (this.f58927k.length() > 0) {
                jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = this.f58928l;
                int i10 = bVar == null ? -1 : C0551a.f58930a[bVar.ordinal()];
                if (i10 == 1) {
                    this.f58929m.getFastPassLogic().i(this.f58927k);
                } else if (i10 == 2 || i10 == 3) {
                    this.f58929m.getFastPassLogic().l(this.f58927k);
                } else {
                    G g10 = G.f62060a;
                }
            }
            return AbstractC5815t.h.f61846a;
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$checkConflict$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58931j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Date f58932k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Date f58933l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ V3 f58934m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Date date, Date date2, V3 v10, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.f58932k = date;
            this.f58933l = date2;
            this.f58934m = v10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(this.f58932k, this.f58933l, this.f58934m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58931j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5815t.ConflictChecked(this.f58934m.myPlanLogic.e(C5737p.c(this.f58932k, this.f58933l)));
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$checkConflictTicket$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58935j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ List<FastPassTicket> f58936k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ List<String> f58937l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List<FastPassTicket> list, List<String> list2, Ca.e<? super c> eVar) {
            super(1, eVar);
            this.f58936k = list;
            this.f58937l = list2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(this.f58936k, this.f58937l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58935j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            List<FastPassTicket> list = this.f58936k;
            List<String> list2 = this.f58937l;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                TicketInfoV7 ticketInfoV7Hn = ((FastPassTicket) obj2).getTicket().Hn();
                if (C4423q.Z(list2, ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null)) {
                    arrayList.add(obj2);
                }
            }
            return new AbstractC5815t.ConflictTicketListGot(arrayList);
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$clearStandbyPassAvailableTimeAndOffer$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58938j;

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
            if (this.f58938j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return AbstractC5815t.l.f61850a;
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$confirmTicketingStandbyPass$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class e extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58939j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b f58940k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ V3 f58941l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ StandbyPassOffer f58942m;

        /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58943a;

            static {
                int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44175i.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44176j.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f58943a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, V3 v10, StandbyPassOffer wVar, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.f58940k = bVar;
            this.f58941l = v10;
            this.f58942m = wVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new e(this.f58940k, this.f58941l, this.f58942m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException, IOException {
            Da.b.f();
            if (this.f58939j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            int i10 = a.f58943a[this.f58940k.ordinal()];
            if (i10 == 1) {
                SbpAttractionBookOfferResponse sbpAttractionBookOfferResponseB = this.f58941l.getFastPassLogic().B(this.f58942m.getOfferId());
                this.f58941l.getFastPassLogic().N(sbpAttractionBookOfferResponseB);
                return new AbstractC5815t.StandbyPassTicketingConfirmed(sbpAttractionBookOfferResponseB != null ? sbpAttractionBookOfferResponseB.Fn() : null, sbpAttractionBookOfferResponseB != null ? sbpAttractionBookOfferResponseB.Gn() : null);
            }
            if (i10 != 2 && i10 != 3) {
                return new AbstractC5815t.StandbyPassTicketingConfirmed(null, new W());
            }
            StandbyPassBookResponseV3 standbyPassBookResponseV3I = this.f58941l.getFastPassLogic().I(this.f58942m.getOfferId());
            this.f58941l.getFastPassLogic().L(standbyPassBookResponseV3I);
            return new AbstractC5815t.StandbyPassTicketingConfirmed(standbyPassBookResponseV3I.Fn(), new W());
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$getParkCondition$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class f extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58944j;

        f(Ca.e<? super f> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return V3.this.new f(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58944j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5815t.ParkConditionGot(V3.this.parkLogic.h());
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$requestStandbyPassAttractionOffer$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class g extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58946j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58948l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f58949m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f58950n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ List<String> f58951o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f58952p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, String str2, String str3, List<String> list, String str4, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.f58948l = str;
            this.f58949m = str2;
            this.f58950n = str3;
            this.f58951o = list;
            this.f58952p = str4;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return V3.this.new g(this.f58948l, this.f58949m, this.f58950n, this.f58951o, this.f58952p, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException {
            Da.b.f();
            if (this.f58946j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            SbpAttractionOffersResponse sbpAttractionOffersResponseD = V3.this.getFastPassLogic().D(this.f58948l, this.f58949m, this.f58950n, this.f58951o, this.f58952p);
            if (sbpAttractionOffersResponseD != null) {
                return new AbstractC5815t.StandbyPassOffered(new StandbyPassOffer(sbpAttractionOffersResponseD));
            }
            throw new ServerErrorException(null, null, 3, null);
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$requestStandbyPassAttractions$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class h extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58953j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ List<FastPassTicket> f58954k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ V3 f58955l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ N f58956m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(List<FastPassTicket> list, V3 v10, N n10, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.f58954k = list;
            this.f58955l = v10;
            this.f58956m = n10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.f58954k, this.f58955l, this.f58956m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            SbpAttractionFacilityResponseV2 sbpAttractionFacilityResponseV2C;
            Collection collectionK;
            Collection collectionK2;
            String requestId;
            List<SbpAttractionUnavailableFacilityV2> listC;
            List<SbpAttractionOffer> listA;
            StandbyPassAttraction standbyPassAttraction;
            Da.b.f();
            if (this.f58953j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (this.f58954k.isEmpty()) {
                sbpAttractionFacilityResponseV2C = null;
            } else {
                R7.l fastPassLogic = this.f58955l.getFastPassLogic();
                N n10 = this.f58956m;
                List<FastPassTicket> list = this.f58954k;
                ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FastPassTicket) it.next()).getTicket().Fn());
                }
                sbpAttractionFacilityResponseV2C = fastPassLogic.C(n10, arrayList);
            }
            String str = "";
            if (sbpAttractionFacilityResponseV2C == null || (listA = sbpAttractionFacilityResponseV2C.a()) == null) {
                collectionK = C4423q.k();
            } else {
                V3 v10 = this.f58955l;
                collectionK = new ArrayList();
                for (SbpAttractionOffer sbpAttractionOffer : listA) {
                    AttractionV2 attractionV2K = v10.getFacilityLogic().k(sbpAttractionOffer.a4());
                    if (attractionV2K != null) {
                        String strHn = sbpAttractionOffer.Hn();
                        Date dateIn = sbpAttractionOffer.In();
                        Date dateGn = sbpAttractionOffer.Gn();
                        W<RealmString> wFn = sbpAttractionOffer.Fn();
                        ArrayList arrayList2 = new ArrayList(C4423q.v(wFn, 10));
                        Iterator<RealmString> it2 = wFn.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(it2.next().Fn());
                        }
                        String strC4 = sbpAttractionOffer.c4();
                        standbyPassAttraction = new StandbyPassAttraction(attractionV2K, strHn, dateIn, dateGn, arrayList2, strC4 == null ? "" : strC4);
                    } else {
                        standbyPassAttraction = null;
                    }
                    if (standbyPassAttraction != null) {
                        collectionK.add(standbyPassAttraction);
                    }
                }
            }
            if (sbpAttractionFacilityResponseV2C == null || (listC = sbpAttractionFacilityResponseV2C.c()) == null) {
                collectionK2 = C4423q.k();
            } else {
                V3 v11 = this.f58955l;
                collectionK2 = new ArrayList();
                Iterator<T> it3 = listC.iterator();
                while (it3.hasNext()) {
                    AttractionV2 attractionV2K2 = v11.getFacilityLogic().k(((SbpAttractionUnavailableFacilityV2) it3.next()).getFacilityCode());
                    UnavailableStandbyPassAttraction zVar = attractionV2K2 != null ? new UnavailableStandbyPassAttraction(attractionV2K2) : null;
                    if (zVar != null) {
                        collectionK2.add(zVar);
                    }
                }
            }
            List listJ0 = C4423q.J0(collectionK, collectionK2);
            if (sbpAttractionFacilityResponseV2C != null && (requestId = sbpAttractionFacilityResponseV2C.getRequestId()) != null) {
                str = requestId;
            }
            return new AbstractC5815t.FacilitiesRequested(listJ0, str);
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$requestStandbyPassAvailableFacilityResponse$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class i extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58957j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ N f58959l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ EnumC1451l f58960m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ List<String> f58961n;

        /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58962a;

            static {
                int[] iArr = new int[EnumC1451l.values().length];
                try {
                    iArr[EnumC1451l.SHOP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1451l.RESTAURANT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f58962a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(N n10, EnumC1451l enumC1451l, List<String> list, Ca.e<? super i> eVar) {
            super(1, eVar);
            this.f58959l = n10;
            this.f58960m = enumC1451l;
            this.f58961n = list;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return V3.this.new i(this.f58959l, this.f58960m, this.f58961n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((i) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Object standbyPassShop;
            AttractionV2 attractionV2K;
            Da.b.f();
            if (this.f58957j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            W<StandbyPassAvailableFacility> wFn = V3.this.getFastPassLogic().G(this.f58959l, this.f58960m, this.f58961n).Fn();
            EnumC1451l enumC1451l = this.f58960m;
            V3 v10 = V3.this;
            ArrayList arrayList = new ArrayList();
            for (StandbyPassAvailableFacility standbyPassAvailableFacility : wFn) {
                int i10 = a.f58962a[enumC1451l.ordinal()];
                Object obj2 = null;
                if (i10 == 1) {
                    AttractionV2 attractionV2K2 = v10.getFacilityLogic().k(standbyPassAvailableFacility.a4());
                    if (attractionV2K2 != null) {
                        String strC4 = standbyPassAvailableFacility.c4();
                        boolean zFn = standbyPassAvailableFacility.Fn();
                        W<RealmString> wGn = standbyPassAvailableFacility.Gn();
                        ArrayList arrayList2 = new ArrayList(C4423q.v(wGn, 10));
                        Iterator<RealmString> it = wGn.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(it.next().Fn());
                        }
                        standbyPassShop = new StandbyPassShop(attractionV2K2, strC4, zFn, arrayList2);
                        obj2 = standbyPassShop;
                    }
                } else if (i10 == 2 && (attractionV2K = v10.getFacilityLogic().k(standbyPassAvailableFacility.a4())) != null) {
                    String strC5 = standbyPassAvailableFacility.c4();
                    boolean zFn2 = standbyPassAvailableFacility.Fn();
                    W<RealmString> wGn2 = standbyPassAvailableFacility.Gn();
                    ArrayList arrayList3 = new ArrayList(C4423q.v(wGn2, 10));
                    Iterator<RealmString> it2 = wGn2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(it2.next().Fn());
                    }
                    standbyPassShop = new StandbyPassRestaurant(attractionV2K, strC5, zFn2, arrayList3);
                    obj2 = standbyPassShop;
                }
                if (obj2 != null) {
                    arrayList.add(obj2);
                }
            }
            return new AbstractC5815t.FacilitiesRequested(arrayList, "");
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$requestStandbyPassAvailableTimeAndOffer$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class j extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58963j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58965l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f58966m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Date f58967n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ EnumC1451l f58968o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, int i10, Date date, EnumC1451l enumC1451l, Ca.e<? super j> eVar) {
            super(1, eVar);
            this.f58965l = str;
            this.f58966m = i10;
            this.f58967n = date;
            this.f58968o = enumC1451l;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return V3.this.new j(this.f58965l, this.f58966m, this.f58967n, this.f58968o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((j) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException {
            Da.b.f();
            if (this.f58963j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5815t.StandbyPassAvailableTimeAndOfferRequested(this.f58967n, V3.this.getFastPassLogic().H(this.f58965l, this.f58966m, this.f58967n, this.f58968o));
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$requestStandbyPassOffer$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class k extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58969j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58971l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ List<FastPassTicket> f58972m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Date f58973n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ Date f58974o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f58975p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ EnumC1451l f58976q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, List<FastPassTicket> list, Date date, Date date2, String str2, EnumC1451l enumC1451l, Ca.e<? super k> eVar) {
            super(1, eVar);
            this.f58971l = str;
            this.f58972m = list;
            this.f58973n = date;
            this.f58974o = date2;
            this.f58975p = str2;
            this.f58976q = enumC1451l;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return V3.this.new k(this.f58971l, this.f58972m, this.f58973n, this.f58974o, this.f58975p, this.f58976q, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((k) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58969j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            R7.l fastPassLogic = V3.this.getFastPassLogic();
            String str = this.f58971l;
            List<FastPassTicket> list = this.f58972m;
            ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FastPassTicket) it.next()).getTicket());
            }
            return new AbstractC5815t.StandbyPassOffered(new StandbyPassOffer(fastPassLogic.J(str, arrayList, this.f58973n, this.f58974o, this.f58975p, this.f58976q)));
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$selectFacility$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class l extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58977j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ v f58978k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(v vVar, Ca.e<? super l> eVar) {
            super(1, eVar);
            this.f58978k = vVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new l(this.f58978k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((l) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58977j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5815t.FacilitySelected(this.f58978k);
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$updateAvailableSubmit$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class m extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58979j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f58980k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(boolean z10, Ca.e<? super m> eVar) {
            super(1, eVar);
            this.f58980k = z10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new m(this.f58980k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((m) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58979j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5815t.AvailableSubmitUpdated(this.f58980k);
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RefactoredFastPassScreenActionCreator$updateStandbyPassRequestMode$1", f = "RefactoredFastPassScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class n extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58981j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e0 f58982k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(e0 e0Var, Ca.e<? super n> eVar) {
            super(1, eVar);
            this.f58982k = e0Var;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new n(this.f58982k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((n) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58981j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5815t.StandbyPassRequestModeUpdated(this.f58982k);
        }
    }

    public V3(R7.l fastPassLogic, p088g8.k premierAccessLogic, C ticketLogic, Q7.f facilityLogic, p218q8.a ticketAndHistoryLogic, p101h8.h priorityPassLogic, p009a8.f mobileOrderLogic, p023b8.e myPlanLogic, K7.a creditLogic, p075f8.f parkLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(premierAccessLogic, "premierAccessLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C4448t.f(priorityPassLogic, "priorityPassLogic");
        C4448t.f(mobileOrderLogic, "mobileOrderLogic");
        C4448t.f(myPlanLogic, "myPlanLogic");
        C4448t.f(creditLogic, "creditLogic");
        C4448t.f(parkLogic, "parkLogic");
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
        this.serviceType = L8.d.STANDBY_PASS;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: A, reason: from getter */
    public R7.l getFastPassLogic() {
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

    public final ActionCreate I(String requestId, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C4448t.f(requestId, "requestId");
        return new ActionCreate(new a(requestId, categoryType, this, null));
    }

    public final ActionCreate J(Date startAt, Date endAt) {
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        return new ActionCreate(new b(startAt, endAt, this, null));
    }

    public final ActionCreate K(List<FastPassTicket> ticketList, List<String> conflictTicketNoList) {
        C4448t.f(ticketList, "ticketList");
        C4448t.f(conflictTicketNoList, "conflictTicketNoList");
        return new ActionCreate(new c(ticketList, conflictTicketNoList, null));
    }

    public final ActionCreate L() {
        return new ActionCreate(new d(null));
    }

    public final ActionCreate M(StandbyPassOffer offerInfo, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C4448t.f(offerInfo, "offerInfo");
        C4448t.f(categoryType, "categoryType");
        return new ActionCreate(new e(categoryType, this, offerInfo, null));
    }

    public final ActionCreate N() {
        return new ActionCreate(new f(null));
    }

    public ActionCreate O(String str, N n10, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return p309x8.b.C0570b.k(this, str, n10, bVar);
    }

    public final ActionCreate P(String offerId, String requestId, String targetDateTime, List<String> encryptTicketNoList, String facilityCode) {
        C4448t.f(offerId, "offerId");
        C4448t.f(requestId, "requestId");
        C4448t.f(targetDateTime, "targetDateTime");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        C4448t.f(facilityCode, "facilityCode");
        return new ActionCreate(new g(offerId, requestId, targetDateTime, encryptTicketNoList, facilityCode, null));
    }

    public final ActionCreate Q(N parkType, List<FastPassTicket> tickets) {
        C4448t.f(parkType, "parkType");
        C4448t.f(tickets, "tickets");
        return new ActionCreate(new h(tickets, this, parkType, null));
    }

    public final ActionCreate R(N parkType, EnumC1451l facilityCategory, List<String> encryptTicketNoList) {
        C4448t.f(parkType, "parkType");
        C4448t.f(facilityCategory, "facilityCategory");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        return new ActionCreate(new i(parkType, facilityCategory, encryptTicketNoList, null));
    }

    public final ActionCreate S(String facilityCode, int partySize, Date targetDate, EnumC1451l facilityCategory) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(facilityCategory, "facilityCategory");
        return new ActionCreate(new j(facilityCode, partySize, targetDate, facilityCategory, null));
    }

    public final ActionCreate T(String facilityCode, List<FastPassTicket> tickets, Date targetStartDate, Date targetEndDate, String requestId, EnumC1451l facilityCategory) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(tickets, "tickets");
        C4448t.f(targetStartDate, "targetStartDate");
        C4448t.f(targetEndDate, "targetEndDate");
        C4448t.f(facilityCategory, "facilityCategory");
        return new ActionCreate(new k(facilityCode, tickets, targetStartDate, targetEndDate, requestId, facilityCategory, null));
    }

    public final ActionCreate U(v facility) {
        C4448t.f(facility, "facility");
        return new ActionCreate(new l(facility, null));
    }

    public final ActionCreate V(boolean enabled) {
        return new ActionCreate(new m(enabled, null));
    }

    public final ActionCreate W(e0 mode) {
        C4448t.f(mode, "mode");
        return new ActionCreate(new n(mode, null));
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

    @Override // p322y8.b
    public ActionCreate e() {
        return y8.b.a.a(this);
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

    @Override // p322y8.b
    public ActionCreate m(ContentTimeAvailableEntry contentTimeAvailableEntry) {
        return y8.b.a.d(this, contentTimeAvailableEntry);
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

    @Override // p322y8.b
    public ActionCreate s() {
        return y8.b.a.b(this);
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
    public p088g8.k getPremierAccessLogic() {
        return this.premierAccessLogic;
    }

    @Override // p322y8.b
    public ActionCreate w(ContentTimeRangeEntry contentTimeRangeEntry) {
        return y8.b.a.c(this, contentTimeRangeEntry);
    }

    @Override // p309x8.b
    public List<FastPassTicket> x(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<? extends TicketGroupTicketV3> ticketGroupTickets) {
        List<FastPassTicket> listY;
        C4448t.f(ticketGroupTickets, "ticketGroupTickets");
        return (type == null || (listY = getFastPassLogic().y(ticketGroupTickets, type)) == null) ? C4423q.k() : listY;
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
