package p296w8;

import A7.PremierAccessAuthorizeRequestV5;
import A7.PremierAccessAvailableFacilityRequestV2;
import A7.PremierAccessCheckoutAuthorizeRequest;
import D7.PremierAccessAuthorizeResponseV4;
import D7.PremierAccessAvailableHoursAndOfferResponseV2;
import D7.PremierAccessCheckoutAuthorizeResponseV3;
import G7.d;
import L7.EnumC1431b;
import L7.EnumC1451l;
import L7.N;
import L7.PremierAccessArea;
import L7.PremierAccessAvailablePerformance;
import L7.PremierAccessCardParamV2;
import L7.PremierAccessFacilityV2;
import L7.PremierAccessProduct;
import P8.ContentTimeAvailableEntry;
import P8.ContentTimeRangeEntry;
import Q7.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV9;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import p023b8.e;
import p088g8.PremierAccessAttraction;
import p088g8.PremierAccessEntertainment;
import p088g8.PremierAccessGreeting;
import p088g8.PremierAccessTicket;
import p088g8.k;
import p101h8.h;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;
import p218q8.a;
import p230r7.g;
import p283v8.ActionCreate;
import p309x8.b;
import p311xa.C5737p;
import p335z8.W;

/* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BY\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J7\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020'2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J#\u00100\u001a\u00020'2\u0006\u0010.\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b¢\u0006\u0004\b0\u00101J5\u00105\u001a\u00020'2\u0006\u0010.\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010#¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020'2\u0006\u00104\u001a\u00020#¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020'¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020'¢\u0006\u0004\b;\u0010:J-\u0010@\u001a\u00020'2\u0006\u0010<\u001a\u00020#2\u0006\u0010=\u001a\u00020#2\u0006\u0010>\u001a\u00020#2\u0006\u0010?\u001a\u00020#¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020'¢\u0006\u0004\bB\u0010:J\u001d\u0010D\u001a\u00020'2\u0006\u0010C\u001a\u00020#2\u0006\u0010=\u001a\u00020#¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020'2\u0006\u0010F\u001a\u00020%¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020'¢\u0006\u0004\bI\u0010:J\u001d\u0010K\u001a\u00020'2\u0006\u0010<\u001a\u00020#2\u0006\u0010J\u001a\u00020#¢\u0006\u0004\bK\u0010EJ\u001b\u0010M\u001a\u00020'2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020L0\u001b¢\u0006\u0004\bM\u0010NJ\u001d\u0010Q\u001a\u00020'2\u0006\u0010O\u001a\u0002022\u0006\u0010P\u001a\u000202¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020'¢\u0006\u0004\bS\u0010:J\u0015\u0010T\u001a\u00020'2\u0006\u0010J\u001a\u00020#¢\u0006\u0004\bT\u00108J\r\u0010U\u001a\u00020'¢\u0006\u0004\bU\u0010:J\u0015\u0010W\u001a\u00020'2\u0006\u0010V\u001a\u00020#¢\u0006\u0004\bW\u00108J\r\u0010X\u001a\u00020'¢\u0006\u0004\bX\u0010:J)\u0010[\u001a\u00020'2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020#0\u001b¢\u0006\u0004\b[\u0010\\J\r\u0010]\u001a\u00020'¢\u0006\u0004\b]\u0010:J\u0017\u0010_\u001a\u00020'2\b\u0010^\u001a\u0004\u0018\u00010%¢\u0006\u0004\b_\u0010`J\r\u0010a\u001a\u00020'¢\u0006\u0004\ba\u0010:J\r\u0010b\u001a\u00020'¢\u0006\u0004\bb\u0010:J\r\u0010c\u001a\u00020'¢\u0006\u0004\bc\u0010:J\u0015\u0010f\u001a\u00020'2\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020'¢\u0006\u0004\bh\u0010:J+\u0010i\u001a\u00020'2\u0006\u0010.\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\bi\u0010jJ\u0015\u0010m\u001a\u00020'2\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bm\u0010nJ\u0015\u0010o\u001a\u00020'2\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bo\u0010nJ\r\u0010p\u001a\u00020'¢\u0006\u0004\bp\u0010:J\u0017\u0010s\u001a\u00020'2\b\u0010r\u001a\u0004\u0018\u00010q¢\u0006\u0004\bs\u0010tJ\r\u0010u\u001a\u00020'¢\u0006\u0004\bu\u0010:JE\u0010x\u001a\u00020'2\u0006\u0010.\u001a\u00020#2\u0006\u0010v\u001a\u00020#2\u0006\u0010w\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u0010&\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u00010#¢\u0006\u0004\bx\u0010yJ\u0017\u0010{\u001a\u00020'2\b\u0010z\u001a\u0004\u0018\u000102¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020'¢\u0006\u0004\b}\u0010:R\u001c\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001e\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001e\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001e\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001e\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001e\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001e\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u009a\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R \u0010¤\u0001\u001a\u00030\u009f\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R,\u0010¬\u0001\u001a\u0005\u0018\u00010¥\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R*\u0010.\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R+\u0010³\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010®\u0001\u001a\u0006\b\u0092\u0001\u0010°\u0001\"\u0006\b \u0001\u0010²\u0001¨\u0006´\u0001"}, d2 = {"Lw8/O3;", "Lx8/b;", "Ly8/b;", "LR7/l;", "fastPassLogic", "Lg8/k;", "premierAccessLogic", "Lp8/C;", "ticketLogic", "LQ7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Lh8/h;", "priorityPassLogic", "La8/f;", "mobileOrderLogic", "Lb8/e;", "myPlanLogic", "LK7/a;", "creditLogic", "LG7/d;", "applicationLogic", "<init>", "(LR7/l;Lg8/k;Lp8/C;LQ7/f;Lq8/a;Lh8/h;La8/f;Lb8/e;LK7/a;LG7/d;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTickets", "Lg8/n;", "x", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;)Ljava/util/List;", "LL7/N;", "parkType", "", "encryptTicketNoList", "", "childNum", "Lv8/b;", "g0", "(LL7/N;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;I)Lv8/b;", "Lg8/d;", "facility", "p0", "(Lg8/d;)Lv8/b;", "facilityCode", "tickets", "c0", "(Ljava/lang/String;Ljava/util/List;)Lv8/b;", "Ljava/util/Date;", "targetAvailableHour", "requestId", "i0", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/String;)Lv8/b;", "J", "(Ljava/lang/String;)Lv8/b;", "Z", "()Lv8/b;", "a0", "offerId", "httpAccept", "httpAgent", "emailAddress", "b0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lv8/b;", "S", "httpUserAgent", "u0", "(Ljava/lang/String;Ljava/lang/String;)Lv8/b;", "destinationId", "j0", "(I)Lv8/b;", "U", "checkoutRequestId", "e0", "Lp8/a;", "n0", "(Ljava/util/List;)Lv8/b;", "startAt", "endAt", "K", "(Ljava/util/Date;Ljava/util/Date;)Lv8/b;", "P", "m0", "O", "errorMessage", "l0", "N", "ticketList", "conflictTicketNoList", "L", "(Ljava/util/List;Ljava/util/List;)Lv8/b;", "W", "additionalSeatNum", "t0", "(Ljava/lang/Integer;)Lv8/b;", "X", "V", "k0", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "offerOption", "q0", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;)Lv8/b;", "R", "d0", "(Ljava/lang/String;Ljava/util/List;I)Lv8/b;", "LL7/d0;", "premierAccessAvailablePerformance", "s0", "(LL7/d0;)Lv8/b;", "v0", "T", "LL7/b0;", "selectedAreaItem", "o0", "(LL7/b0;)Lv8/b;", "M", "showNumber", "locationId", "f0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)Lv8/b;", "showStartDateTime", "r0", "(Ljava/util/Date;)Lv8/b;", "Q", "b", "LR7/l;", "A", "()LR7/l;", "c", "Lg8/k;", "v", "()Lg8/k;", "d", "Lp8/C;", "o", "()Lp8/C;", "e", "LQ7/f;", "D", "()LQ7/f;", "f", "Lq8/a;", "i", "()Lq8/a;", "g", "Lh8/h;", "F", "()Lh8/h;", "h", "La8/f;", "u", "()La8/f;", "Lb8/e;", "j", "LK7/a;", "k", "LG7/d;", "LL8/d;", "l", "LL8/d;", "z", "()LL8/d;", "serviceType", "LL7/l;", "m", "LL7/l;", "a6", "()LL7/l;", "E", "(LL7/l;)V", "facilityCategory", "n", "Ljava/lang/String;", "a4", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "mobileOrderId", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O3 implements b, p322y8.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final R7.l fastPassLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p205p8.C ticketLogic;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final a ticketAndHistoryLogic;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final h priorityPassLogic;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p009a8.f mobileOrderLogic;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final e myPlanLogic;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final K7.a creditLogic;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final d applicationLogic;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final L8.d serviceType;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private EnumC1451l facilityCategory;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String facilityCode;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String mobileOrderId;

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$saveAuthenticationErrorMessage$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class A extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58458j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f58459k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        A(String str, Ca.e<? super A> eVar) {
            super(1, eVar);
            this.f58459k = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new A(this.f58459k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((A) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58458j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.AuthenticationErrorMessaged(this.f58459k);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$saveCheckoutRequestId$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class B extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58460j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f58461k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        B(String str, Ca.e<? super B> eVar) {
            super(1, eVar);
            this.f58461k = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new B(this.f58461k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((B) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58460j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.CheckoutRequested(this.f58461k);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$saveSelectedTickets$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58462j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ List<InterfaceC4805a> f58463k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C(List<? extends InterfaceC4805a> list, Ca.e<? super C> eVar) {
            super(1, eVar);
            this.f58463k = list;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C(this.f58463k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58462j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            g gVar = g.f51057a;
            List<InterfaceC4805a> list = this.f58463k;
            ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC4805a) it.next()).getTicket().Fn());
            }
            gVar.c1(arrayList);
            return W.p.f61573a;
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$selectAreaItemPrice$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class D extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58464j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ PremierAccessArea f58465k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        D(PremierAccessArea premierAccessArea, Ca.e<? super D> eVar) {
            super(1, eVar);
            this.f58465k = premierAccessArea;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new D(this.f58465k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((D) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58464j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.AreaItemSelected(this.f58465k);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$selectFacility$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class E extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58466j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ p088g8.d f58467k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        E(p088g8.d dVar, Ca.e<? super E> eVar) {
            super(1, eVar);
            this.f58467k = dVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new E(this.f58467k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((E) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58466j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.FacilitySelected(this.f58467k);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$selectOfferOption$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class F extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58468j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ PremierAccessOfferOption f58469k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        F(PremierAccessOfferOption premierAccessOfferOption, Ca.e<? super F> eVar) {
            super(1, eVar);
            this.f58469k = premierAccessOfferOption;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new F(this.f58469k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((F) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58468j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.OfferOptionSelected(this.f58469k);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$selectPerformanceTime$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class G extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58470j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Date f58471k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        G(Date date, Ca.e<? super G> eVar) {
            super(1, eVar);
            this.f58471k = date;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new G(this.f58471k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((G) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58470j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.PerformanceTimeSelected(this.f58471k);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$selectPremierAccessAvailablePerformance$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class H extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58472j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ PremierAccessAvailablePerformance f58473k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        H(PremierAccessAvailablePerformance premierAccessAvailablePerformance, Ca.e<? super H> eVar) {
            super(1, eVar);
            this.f58473k = premierAccessAvailablePerformance;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new H(this.f58473k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((H) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58472j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.PremierAccessAvailablePerformanceSelected(this.f58473k);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$setAdditionalSeat$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class I extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58474j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Integer f58475k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        I(Integer num, Ca.e<? super I> eVar) {
            super(1, eVar);
            this.f58475k = num;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new I(this.f58475k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((I) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58474j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.AdditionalSeatSet(this.f58475k);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$updateHttpUserAgentAndAccept$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class J extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58476j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f58477k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58478l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        J(String str, String str2, Ca.e<? super J> eVar) {
            super(1, eVar);
            this.f58477k = str;
            this.f58478l = str2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new J(this.f58477k, this.f58478l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((J) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58476j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.PremierAccessHttpUserAgentAndAcceptUpdated(this.f58477k, this.f58478l);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$updatePremierAccessAvailablePerformance$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class K extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58479j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ PremierAccessAvailablePerformance f58480k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        K(PremierAccessAvailablePerformance premierAccessAvailablePerformance, Ca.e<? super K> eVar) {
            super(1, eVar);
            this.f58480k = premierAccessAvailablePerformance;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new K(this.f58480k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((K) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58479j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.PremierAccessAvailablePerformanceSelected(this.f58480k);
        }
    }

    /* JADX INFO: renamed from: w8.O3$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$cancelPremierAccessOffer$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5464a extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58481j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f58482k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ O3 f58483l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5464a(String str, O3 o10, Ca.e<? super C5464a> eVar) {
            super(1, eVar);
            this.f58482k = str;
            this.f58483l = o10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5464a(this.f58482k, this.f58483l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5464a) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58481j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            if (this.f58482k.length() > 0) {
                this.f58483l.getPremierAccessLogic().e(this.f58482k);
            }
            return W.H.f61553a;
        }
    }

    /* JADX INFO: renamed from: w8.O3$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$checkConflict$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5465b extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58484j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Date f58485k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Date f58486l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ O3 f58487m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5465b(Date date, Date date2, O3 o10, Ca.e<? super C5465b> eVar) {
            super(1, eVar);
            this.f58485k = date;
            this.f58486l = date2;
            this.f58487m = o10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5465b(this.f58485k, this.f58486l, this.f58487m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5465b) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58484j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.ConflictChecked(this.f58487m.myPlanLogic.e(C5737p.c(this.f58485k, this.f58486l)));
        }
    }

    /* JADX INFO: renamed from: w8.O3$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$checkConflictTicket$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5466c extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58488j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ List<PremierAccessTicket> f58489k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ List<String> f58490l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5466c(List<PremierAccessTicket> list, List<String> list2, Ca.e<? super C5466c> eVar) {
            super(1, eVar);
            this.f58489k = list;
            this.f58490l = list2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5466c(this.f58489k, this.f58490l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5466c) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58488j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            List<PremierAccessTicket> list = this.f58489k;
            List<String> list2 = this.f58490l;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                TicketInfoV7 ticketInfoV7Hn = ((PremierAccessTicket) obj2).getTicket().Hn();
                if (C4423q.Z(list2, ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null)) {
                    arrayList.add(obj2);
                }
            }
            return new W.ConflictTicketListGot(arrayList);
        }
    }

    /* JADX INFO: renamed from: w8.O3$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearAreaItemPrice$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5467d extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58491j;

        C5467d(Ca.e<? super C5467d> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5467d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5467d) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58491j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.C5787e.f61562a;
        }
    }

    /* JADX INFO: renamed from: w8.O3$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearAuthenticationErrorMessage$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5468e extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58492j;

        C5468e(Ca.e<? super C5468e> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5468e(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5468e) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58492j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.C5789g.f61564a;
        }
    }

    /* JADX INFO: renamed from: w8.O3$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearCheckoutRequestId$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5469f extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58493j;

        C5469f(Ca.e<? super C5469f> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5469f(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5469f) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58493j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.C5791i.f61566a;
        }
    }

    /* JADX INFO: renamed from: w8.O3$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearConflict$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5470g extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58494j;

        C5470g(Ca.e<? super C5470g> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5470g(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5470g) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58494j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.l.f61569a;
        }
    }

    /* JADX INFO: renamed from: w8.O3$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearEntertainmentContentOfferSelection$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5471h extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58495j;

        C5471h(Ca.e<? super C5471h> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5471h(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5471h) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58495j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.n.f61571a;
        }
    }

    /* JADX INFO: renamed from: w8.O3$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearOfferOption$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5472i extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58496j;

        C5472i(Ca.e<? super C5472i> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5472i(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5472i) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58496j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.q.f61574a;
        }
    }

    /* JADX INFO: renamed from: w8.O3$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearPremierAccessAuthorized$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5473j extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58497j;

        C5473j(Ca.e<? super C5473j> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5473j(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5473j) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58497j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.t.f61577a;
        }
    }

    /* JADX INFO: renamed from: w8.O3$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearPremierAccessAvailablePerformance$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C5474k extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58498j;

        C5474k(Ca.e<? super C5474k> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new C5474k(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C5474k) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58498j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.w.f61582a;
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearScreenTimeOutDestinationId$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class l extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58499j;

        l(Ca.e<? super l> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new l(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((l) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58499j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.J.f61556a;
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$decreaseAdditionalSeat$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class m extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58500j;

        m(Ca.e<? super m> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new m(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((m) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58500j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.C5783a.f61558a;
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$getPremierAccessMaster$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class n extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58501j;

        n(Ca.e<? super n> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return O3.this.new n(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((n) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f58501j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9I = O3.this.applicationLogic.i();
            return new W.PremierAccessMasterGot(applicationGeneralMasterResponseV9I != null ? applicationGeneralMasterResponseV9I.Kn() : null);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$increaseAdditionalSeat$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class o extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58503j;

        o(Ca.e<? super o> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new o(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((o) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58503j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.C5784b.f61559a;
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestCreditCard$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class p extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58504j;

        p(Ca.e<? super p> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return O3.this.new p(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((p) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58504j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.PremierAccessCreditCardRequested(O3.this.creditLogic.f());
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestCreditCardEmail$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class q extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58506j;

        q(Ca.e<? super q> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return O3.this.new q(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((q) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58506j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.PremierAccessCreditCardEmailRequested(O3.this.creditLogic.e(EnumC1431b.GET_CREDITCARD_EMAIL_BY_DPA));
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessAuthorized$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class r extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58508j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f58509k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58510l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f58511m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f58512n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ O3 f58513o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(String str, String str2, String str3, String str4, O3 o10, Ca.e<? super r> eVar) {
            super(1, eVar);
            this.f58509k = str;
            this.f58510l = str2;
            this.f58511m = str3;
            this.f58512n = str4;
            this.f58513o = o10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new r(this.f58509k, this.f58510l, this.f58511m, this.f58512n, this.f58513o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((r) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException, IOException {
            Da.b.f();
            if (this.f58508j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            PremierAccessAuthorizeResponseV4 premierAccessAuthorizeResponseV4K = this.f58513o.getPremierAccessLogic().k(new PremierAccessAuthorizeRequestV5(this.f58509k, new PremierAccessCardParamV2(this.f58510l, this.f58511m, this.f58512n)));
            if (!premierAccessAuthorizeResponseV4K.getActive3dSecure()) {
                this.f58513o.getPremierAccessLogic().t(premierAccessAuthorizeResponseV4K);
            }
            return new W.PremierAccessAuthorizedRequest(premierAccessAuthorizeResponseV4K);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessAvailableHoursAndOffer$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class s extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58514j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58516l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ List<PremierAccessTicket> f58517m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(String str, List<PremierAccessTicket> list, Ca.e<? super s> eVar) {
            super(1, eVar);
            this.f58516l = str;
            this.f58517m = list;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return O3.this.new s(this.f58516l, this.f58517m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((s) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException {
            Da.b.f();
            if (this.f58514j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            k premierAccessLogic = O3.this.getPremierAccessLogic();
            String str = this.f58516l;
            List<PremierAccessTicket> list = this.f58517m;
            ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PremierAccessTicket) it.next()).getTicket());
            }
            PremierAccessAvailableHoursAndOfferResponseV2 zVarL = premierAccessLogic.l(str, arrayList);
            return new W.PremierAccessAvailableHoursAndOfferRequested(null, zVarL.a(), zVarL.getOffer());
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessAvailablePerformance$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class t extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58518j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58520l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ List<PremierAccessTicket> f58521m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f58522n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(String str, List<PremierAccessTicket> list, int i10, Ca.e<? super t> eVar) {
            super(1, eVar);
            this.f58520l = str;
            this.f58521m = list;
            this.f58522n = i10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return O3.this.new t(this.f58520l, this.f58521m, this.f58522n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((t) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58518j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            k premierAccessLogic = O3.this.getPremierAccessLogic();
            String str = this.f58520l;
            List<PremierAccessTicket> list = this.f58521m;
            ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PremierAccessTicket) it.next()).getTicket());
            }
            return new W.PremierAccessAvailablePerformanceRequested(premierAccessLogic.m(str, arrayList, this.f58522n));
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessCheckoutAuthorized$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class u extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58523j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f58524k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58525l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ O3 f58526m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(String str, String str2, O3 o10, Ca.e<? super u> eVar) {
            super(1, eVar);
            this.f58524k = str;
            this.f58525l = str2;
            this.f58526m = o10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new u(this.f58524k, this.f58525l, this.f58526m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((u) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException, IOException {
            Da.b.f();
            if (this.f58523j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            PremierAccessCheckoutAuthorizeResponseV3 bN = this.f58526m.getPremierAccessLogic().n(new PremierAccessCheckoutAuthorizeRequest(this.f58524k, this.f58525l));
            this.f58526m.getPremierAccessLogic().v(bN);
            return new W.PremierAccessCheckoutAuthorizedRequest(bN);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessEntertainmentOffer$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class v extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58527j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58529l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f58530m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f58531n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ List<PremierAccessTicket> f58532o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f58533p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f58534q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(String str, String str2, String str3, List<PremierAccessTicket> list, int i10, String str4, Ca.e<? super v> eVar) {
            super(1, eVar);
            this.f58529l = str;
            this.f58530m = str2;
            this.f58531n = str3;
            this.f58532o = list;
            this.f58533p = i10;
            this.f58534q = str4;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return O3.this.new v(this.f58529l, this.f58530m, this.f58531n, this.f58532o, this.f58533p, this.f58534q, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((v) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58527j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            k premierAccessLogic = O3.this.getPremierAccessLogic();
            String str = this.f58529l;
            String str2 = this.f58530m;
            String str3 = this.f58531n;
            List<PremierAccessTicket> list = this.f58532o;
            ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PremierAccessTicket) it.next()).getTicket());
            }
            return new W.PremierAccessEntertainmentOfferResponseGot(premierAccessLogic.o(str, str2, str3, arrayList, this.f58533p, this.f58534q));
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessFacilities$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class w extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58535j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b f58536k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ O3 f58537l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ N f58538m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ List<String> f58539n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f58540o;

        /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58541a;

            static {
                int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44174h.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f58541a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, O3 o10, N n10, List<String> list, int i10, Ca.e<? super w> eVar) {
            super(1, eVar);
            this.f58536k = bVar;
            this.f58537l = o10;
            this.f58538m = n10;
            this.f58539n = list;
            this.f58540o = i10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new w(this.f58536k, this.f58537l, this.f58538m, this.f58539n, this.f58540o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((w) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            List listK;
            Object aVar;
            Da.b.f();
            if (this.f58535j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = this.f58536k;
            if (bVar != null) {
                O3 o10 = this.f58537l;
                List<PremierAccessFacilityV2> listA = o10.getPremierAccessLogic().p(this.f58538m, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(bVar).name(), new PremierAccessAvailableFacilityRequestV2(this.f58539n, this.f58540o)).a();
                listK = new ArrayList();
                for (PremierAccessFacilityV2 premierAccessFacilityV2 : listA) {
                    AttractionV2 attractionV2K = o10.getFacilityLogic().k(premierAccessFacilityV2.getFacilityCode());
                    Object obj2 = null;
                    if (attractionV2K != null) {
                        int i10 = bVar == null ? -1 : a.f58541a[bVar.ordinal()];
                        if (i10 == 1) {
                            boolean available = premierAccessFacilityV2.getAvailable();
                            PremierAccessProduct product = premierAccessFacilityV2.getProduct();
                            int perItemPrice = product != null ? product.getPerItemPrice() : 0;
                            PremierAccessProduct product2 = premierAccessFacilityV2.getProduct();
                            aVar = new PremierAccessAttraction(attractionV2K, available, perItemPrice, product2 != null ? product2.getTotalPrice() : 0, premierAccessFacilityV2.getCaution(), premierAccessFacilityV2.c(), 0, 64, null);
                        } else if (i10 == 2) {
                            boolean available2 = premierAccessFacilityV2.getAvailable();
                            PremierAccessProduct product3 = premierAccessFacilityV2.getProduct();
                            int perItemPrice2 = product3 != null ? product3.getPerItemPrice() : 0;
                            PremierAccessProduct product4 = premierAccessFacilityV2.getProduct();
                            aVar = new PremierAccessGreeting(attractionV2K, perItemPrice2, product4 != null ? product4.getTotalPrice() : 0, available2, premierAccessFacilityV2.getCaution(), premierAccessFacilityV2.c(), 0, 64, null);
                        } else if (i10 == 3) {
                            boolean available3 = premierAccessFacilityV2.getAvailable();
                            PremierAccessProduct product5 = premierAccessFacilityV2.getProduct();
                            int perItemPrice3 = product5 != null ? product5.getPerItemPrice() : 0;
                            PremierAccessProduct product6 = premierAccessFacilityV2.getProduct();
                            aVar = new PremierAccessEntertainment(attractionV2K, available3, perItemPrice3, product6 != null ? product6.getTotalPrice() : 0, premierAccessFacilityV2.getCaution(), premierAccessFacilityV2.c(), 0, 64, null);
                        }
                        obj2 = aVar;
                    }
                    if (obj2 != null) {
                        listK.add(obj2);
                    }
                }
            } else {
                listK = C4423q.k();
            }
            return new W.PremierAccessFacilityRequested(listK);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessOffer$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class x extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58542j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58544l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ List<PremierAccessTicket> f58545m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Date f58546n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ String f58547o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(String str, List<PremierAccessTicket> list, Date date, String str2, Ca.e<? super x> eVar) {
            super(1, eVar);
            this.f58544l = str;
            this.f58545m = list;
            this.f58546n = date;
            this.f58547o = str2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return O3.this.new x(this.f58544l, this.f58545m, this.f58546n, this.f58547o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((x) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException {
            Da.b.f();
            if (this.f58542j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            k premierAccessLogic = O3.this.getPremierAccessLogic();
            String str = this.f58544l;
            List<PremierAccessTicket> list = this.f58545m;
            ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PremierAccessTicket) it.next()).getTicket());
            }
            return new W.PremierAccessOfferRequested(this.f58546n, premierAccessLogic.s(str, arrayList, this.f58546n, this.f58547o));
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestScreenTimeOut$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class y extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58548j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f58549k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(int i10, Ca.e<? super y> eVar) {
            super(1, eVar);
            this.f58549k = i10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new y(this.f58549k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((y) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58548j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return new W.PremierAccessScreenTimeOutRequested(this.f58549k);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$resetAdditionalSeat$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class z extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58550j;

        z(Ca.e<? super z> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return new z(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((z) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58550j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            return W.C5785c.f61560a;
        }
    }

    @p139k7.a
    public O3(R7.l fastPassLogic, k premierAccessLogic, p205p8.C ticketLogic, f facilityLogic, a ticketAndHistoryLogic, h priorityPassLogic, p009a8.f mobileOrderLogic, e myPlanLogic, K7.a creditLogic, d applicationLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(premierAccessLogic, "premierAccessLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C4448t.f(priorityPassLogic, "priorityPassLogic");
        C4448t.f(mobileOrderLogic, "mobileOrderLogic");
        C4448t.f(myPlanLogic, "myPlanLogic");
        C4448t.f(creditLogic, "creditLogic");
        C4448t.f(applicationLogic, "applicationLogic");
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.ticketLogic = ticketLogic;
        this.facilityLogic = facilityLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
        this.priorityPassLogic = priorityPassLogic;
        this.mobileOrderLogic = mobileOrderLogic;
        this.myPlanLogic = myPlanLogic;
        this.creditLogic = creditLogic;
        this.applicationLogic = applicationLogic;
        this.serviceType = L8.d.PREMIER_ACCESS;
    }

    public static /* synthetic */ ActionCreate h0(O3 o10, N n10, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, List list, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return o10.g0(n10, bVar, list, i10);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: A, reason: from getter */
    public R7.l getFastPassLogic() {
        return this.fastPassLogic;
    }

    @Override // p309x8.b
    public ActionCreate B() {
        return b.C0570b.c(this);
    }

    @Override // p309x8.b
    public ActionCreate C(InterfaceC4805a interfaceC4805a) {
        return b.C0570b.r(this, interfaceC4805a);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: D, reason: from getter */
    public f getFacilityLogic() {
        return this.facilityLogic;
    }

    @Override // p309x8.b
    public void E(EnumC1451l enumC1451l) {
        this.facilityCategory = enumC1451l;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: F, reason: from getter */
    public h getPriorityPassLogic() {
        return this.priorityPassLogic;
    }

    public final ActionCreate J(String requestId) {
        C4448t.f(requestId, "requestId");
        return new ActionCreate(new C5464a(requestId, this, null));
    }

    public final ActionCreate K(Date startAt, Date endAt) {
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        return new ActionCreate(new C5465b(startAt, endAt, this, null));
    }

    public final ActionCreate L(List<PremierAccessTicket> ticketList, List<String> conflictTicketNoList) {
        C4448t.f(ticketList, "ticketList");
        C4448t.f(conflictTicketNoList, "conflictTicketNoList");
        return new ActionCreate(new C5466c(ticketList, conflictTicketNoList, null));
    }

    public final ActionCreate M() {
        return new ActionCreate(new C5467d(null));
    }

    public final ActionCreate N() {
        return new ActionCreate(new C5468e(null));
    }

    public final ActionCreate O() {
        return new ActionCreate(new C5469f(null));
    }

    public final ActionCreate P() {
        return new ActionCreate(new C5470g(null));
    }

    public final ActionCreate Q() {
        return new ActionCreate(new C5471h(null));
    }

    public final ActionCreate R() {
        return new ActionCreate(new C5472i(null));
    }

    public final ActionCreate S() {
        return new ActionCreate(new C5473j(null));
    }

    public final ActionCreate T() {
        return new ActionCreate(new C5474k(null));
    }

    public final ActionCreate U() {
        return new ActionCreate(new l(null));
    }

    public final ActionCreate V() {
        return new ActionCreate(new m(null));
    }

    public final ActionCreate W() {
        return new ActionCreate(new n(null));
    }

    public final ActionCreate X() {
        return new ActionCreate(new o(null));
    }

    public ActionCreate Y(String str, N n10, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return b.C0570b.k(this, str, n10, bVar);
    }

    public final ActionCreate Z() {
        return new ActionCreate(new p(null));
    }

    @Override // p309x8.b
    public void a(String str) {
        this.facilityCode = str;
    }

    public final ActionCreate a0() {
        return new ActionCreate(new q(null));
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
        return b.C0570b.j(this);
    }

    public final ActionCreate b0(String offerId, String httpAccept, String httpAgent, String emailAddress) {
        C4448t.f(offerId, "offerId");
        C4448t.f(httpAccept, "httpAccept");
        C4448t.f(httpAgent, "httpAgent");
        C4448t.f(emailAddress, "emailAddress");
        return new ActionCreate(new r(offerId, httpAccept, httpAgent, emailAddress, this, null));
    }

    @Override // p309x8.b
    public ActionCreate c(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, String str, String str2) {
        return b.C0570b.g(this, bVar, str, str2);
    }

    public final ActionCreate c0(String facilityCode, List<PremierAccessTicket> tickets) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(tickets, "tickets");
        return new ActionCreate(new s(facilityCode, tickets, null));
    }

    @Override // p309x8.b
    public ActionCreate d(String str, String str2, String str3) {
        return b.C0570b.e(this, str, str2, str3);
    }

    public final ActionCreate d0(String facilityCode, List<PremierAccessTicket> tickets, int childNum) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(tickets, "tickets");
        return new ActionCreate(new t(facilityCode, tickets, childNum, null));
    }

    @Override // p322y8.b
    public ActionCreate e() {
        return y8.b.a.a(this);
    }

    public final ActionCreate e0(String offerId, String checkoutRequestId) {
        C4448t.f(offerId, "offerId");
        C4448t.f(checkoutRequestId, "checkoutRequestId");
        return new ActionCreate(new u(offerId, checkoutRequestId, this, null));
    }

    @Override // p309x8.b
    public ActionCreate f(String str) {
        return b.C0570b.q(this, str);
    }

    public final ActionCreate f0(String facilityCode, String showNumber, String locationId, List<PremierAccessTicket> tickets, int childNum, String requestId) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(showNumber, "showNumber");
        C4448t.f(locationId, "locationId");
        C4448t.f(tickets, "tickets");
        return new ActionCreate(new v(facilityCode, showNumber, locationId, tickets, childNum, requestId, null));
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getMobileOrderId() {
        return this.mobileOrderId;
    }

    public final ActionCreate g0(N parkType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<String> encryptTicketNoList, int childNum) {
        C4448t.f(parkType, "parkType");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        return new ActionCreate(new w(type, this, parkType, encryptTicketNoList, childNum, null));
    }

    @Override // p309x8.b
    public ActionCreate h() {
        return b.C0570b.f(this);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: i, reason: from getter */
    public a getTicketAndHistoryLogic() {
        return this.ticketAndHistoryLogic;
    }

    public final ActionCreate i0(String facilityCode, List<PremierAccessTicket> tickets, Date targetAvailableHour, String requestId) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(tickets, "tickets");
        C4448t.f(targetAvailableHour, "targetAvailableHour");
        return new ActionCreate(new x(facilityCode, tickets, targetAvailableHour, requestId, null));
    }

    @Override // p309x8.b
    public ActionCreate j() {
        return b.C0570b.b(this);
    }

    public final ActionCreate j0(int destinationId) {
        return new ActionCreate(new y(destinationId, null));
    }

    @Override // p309x8.b
    public ActionCreate k() {
        return b.C0570b.d(this);
    }

    public final ActionCreate k0() {
        return new ActionCreate(new z(null));
    }

    @Override // p309x8.b
    public void l(String str) {
        this.mobileOrderId = str;
    }

    public final ActionCreate l0(String errorMessage) {
        C4448t.f(errorMessage, "errorMessage");
        return new ActionCreate(new A(errorMessage, null));
    }

    @Override // p322y8.b
    public ActionCreate m(ContentTimeAvailableEntry contentTimeAvailableEntry) {
        return y8.b.a.d(this, contentTimeAvailableEntry);
    }

    public final ActionCreate m0(String checkoutRequestId) {
        C4448t.f(checkoutRequestId, "checkoutRequestId");
        return new ActionCreate(new B(checkoutRequestId, null));
    }

    @Override // p309x8.b
    public ActionCreate n() {
        return b.C0570b.n(this);
    }

    public final ActionCreate n0(List<? extends InterfaceC4805a> tickets) {
        C4448t.f(tickets, "tickets");
        return new ActionCreate(new C(tickets, null));
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: o, reason: from getter */
    public p205p8.C getTicketLogic() {
        return this.ticketLogic;
    }

    public final ActionCreate o0(PremierAccessArea selectedAreaItem) {
        return new ActionCreate(new D(selectedAreaItem, null));
    }

    @Override // p309x8.b
    public ActionCreate p() {
        return b.C0570b.o(this);
    }

    public final ActionCreate p0(p088g8.d facility) {
        C4448t.f(facility, "facility");
        return new ActionCreate(new E(facility, null));
    }

    @Override // p309x8.b
    public ActionCreate q(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return b.C0570b.m(this, bVar);
    }

    public final ActionCreate q0(PremierAccessOfferOption offerOption) {
        C4448t.f(offerOption, "offerOption");
        return new ActionCreate(new F(offerOption, null));
    }

    @Override // p309x8.b
    public ActionCreate r() {
        return b.C0570b.i(this);
    }

    public final ActionCreate r0(Date showStartDateTime) {
        return new ActionCreate(new G(showStartDateTime, null));
    }

    @Override // p322y8.b
    public ActionCreate s() {
        return y8.b.a.b(this);
    }

    public final ActionCreate s0(PremierAccessAvailablePerformance premierAccessAvailablePerformance) {
        C4448t.f(premierAccessAvailablePerformance, "premierAccessAvailablePerformance");
        return new ActionCreate(new H(premierAccessAvailablePerformance, null));
    }

    @Override // p309x8.b
    public ActionCreate t(N n10) {
        return b.C0570b.p(this, n10);
    }

    public final ActionCreate t0(Integer additionalSeatNum) {
        return new ActionCreate(new I(additionalSeatNum, null));
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: u, reason: from getter */
    public p009a8.f getMobileOrderLogic() {
        return this.mobileOrderLogic;
    }

    public final ActionCreate u0(String httpUserAgent, String httpAccept) {
        C4448t.f(httpUserAgent, "httpUserAgent");
        C4448t.f(httpAccept, "httpAccept");
        return new ActionCreate(new J(httpUserAgent, httpAccept, null));
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: v, reason: from getter */
    public k getPremierAccessLogic() {
        return this.premierAccessLogic;
    }

    public final ActionCreate v0(PremierAccessAvailablePerformance premierAccessAvailablePerformance) {
        C4448t.f(premierAccessAvailablePerformance, "premierAccessAvailablePerformance");
        return new ActionCreate(new K(premierAccessAvailablePerformance, null));
    }

    @Override // p322y8.b
    public ActionCreate w(ContentTimeRangeEntry contentTimeRangeEntry) {
        return y8.b.a.c(this, contentTimeRangeEntry);
    }

    @Override // p309x8.b
    public List<PremierAccessTicket> x(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<? extends TicketGroupTicketV3> ticketGroupTickets) {
        List<PremierAccessTicket> listI;
        C4448t.f(ticketGroupTickets, "ticketGroupTickets");
        return (type == null || (listI = getPremierAccessLogic().i(ticketGroupTickets, type)) == null) ? C4423q.k() : listI;
    }

    @Override // p309x8.b
    public ActionCreate y() {
        return b.C0570b.a(this);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: z, reason: from getter */
    public L8.d getServiceType() {
        return this.serviceType;
    }
}
