package p070x8;

import A8.W;
import J7.c;
import M8.d;
import O7.N;
import O7.b0;
import O7.d0;
import O7.e0;
import O7.f0;
import O7.i0;
import Q8.ContentTimeAvailableEntry;
import Q8.ContentTimeRangeEntry;
import T7.f;
import U7.C1940p;
import c8.e;
import h8.k;
import i8.h;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p074y8.b;
import q8.a;

/* JADX INFO: renamed from: x8.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BY\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J7\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020'2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J#\u00100\u001a\u00020'2\u0006\u0010.\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b¢\u0006\u0004\b0\u00101J5\u00105\u001a\u00020'2\u0006\u0010.\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010#¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020'2\u0006\u00104\u001a\u00020#¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020'¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020'¢\u0006\u0004\b;\u0010:J-\u0010@\u001a\u00020'2\u0006\u0010<\u001a\u00020#2\u0006\u0010=\u001a\u00020#2\u0006\u0010>\u001a\u00020#2\u0006\u0010?\u001a\u00020#¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020'¢\u0006\u0004\bB\u0010:J\u001d\u0010D\u001a\u00020'2\u0006\u0010C\u001a\u00020#2\u0006\u0010=\u001a\u00020#¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020'2\u0006\u0010F\u001a\u00020%¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020'¢\u0006\u0004\bI\u0010:J\u001d\u0010K\u001a\u00020'2\u0006\u0010<\u001a\u00020#2\u0006\u0010J\u001a\u00020#¢\u0006\u0004\bK\u0010EJ\u001b\u0010M\u001a\u00020'2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020L0\u001b¢\u0006\u0004\bM\u0010NJ\u001d\u0010Q\u001a\u00020'2\u0006\u0010O\u001a\u0002022\u0006\u0010P\u001a\u000202¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020'¢\u0006\u0004\bS\u0010:J\u0015\u0010T\u001a\u00020'2\u0006\u0010J\u001a\u00020#¢\u0006\u0004\bT\u00108J\r\u0010U\u001a\u00020'¢\u0006\u0004\bU\u0010:J\u0015\u0010W\u001a\u00020'2\u0006\u0010V\u001a\u00020#¢\u0006\u0004\bW\u00108J\r\u0010X\u001a\u00020'¢\u0006\u0004\bX\u0010:J)\u0010[\u001a\u00020'2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020#0\u001b¢\u0006\u0004\b[\u0010\\J\r\u0010]\u001a\u00020'¢\u0006\u0004\b]\u0010:J\u0017\u0010_\u001a\u00020'2\b\u0010^\u001a\u0004\u0018\u00010%¢\u0006\u0004\b_\u0010`J\r\u0010a\u001a\u00020'¢\u0006\u0004\ba\u0010:J\r\u0010b\u001a\u00020'¢\u0006\u0004\bb\u0010:J\r\u0010c\u001a\u00020'¢\u0006\u0004\bc\u0010:J\u0015\u0010f\u001a\u00020'2\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020'¢\u0006\u0004\bh\u0010:J+\u0010i\u001a\u00020'2\u0006\u0010.\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\bi\u0010jJ\u0015\u0010m\u001a\u00020'2\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bm\u0010nJ\u0015\u0010o\u001a\u00020'2\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bo\u0010nJ\r\u0010p\u001a\u00020'¢\u0006\u0004\bp\u0010:J\u0017\u0010s\u001a\u00020'2\b\u0010r\u001a\u0004\u0018\u00010q¢\u0006\u0004\bs\u0010tJ\r\u0010u\u001a\u00020'¢\u0006\u0004\bu\u0010:JE\u0010x\u001a\u00020'2\u0006\u0010.\u001a\u00020#2\u0006\u0010v\u001a\u00020#2\u0006\u0010w\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u0010&\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u00010#¢\u0006\u0004\bx\u0010yJ\u0017\u0010{\u001a\u00020'2\b\u0010z\u001a\u0004\u0018\u000102¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020'¢\u0006\u0004\b}\u0010:R\u001c\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001e\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001e\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001e\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001e\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001e\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001e\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u009c\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R \u0010¤\u0001\u001a\u00030\u009f\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R,\u0010¬\u0001\u001a\u0005\u0018\u00010¥\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R*\u0010.\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R+\u0010³\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010®\u0001\u001a\u0006\b\u0096\u0001\u0010°\u0001\"\u0006\b¦\u0001\u0010²\u0001¨\u0006´\u0001"}, d2 = {"Lx8/o3;", "Ly8/b;", "Lz8/b;", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "Lp8/q;", "ticketLogic", "LT7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Li8/h;", "priorityPassLogic", "Lb8/f;", "mobileOrderLogic", "Lc8/e;", "myPlanLogic", "LN7/a;", "creditLogic", "LJ7/c;", "applicationLogic", "<init>", "(LU7/l;Lh8/k;Lp8/q;LT7/f;Lq8/a;Li8/h;Lb8/f;Lc8/e;LN7/a;LJ7/c;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTickets", "Lh8/n;", "y", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;)Ljava/util/List;", "LO7/N;", "parkType", "", "encryptTicketNoList", "", "childNum", "Lw8/b;", "h0", "(LO7/N;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;I)Lw8/b;", "Lh8/d;", "facility", "q0", "(Lh8/d;)Lw8/b;", "facilityCode", "tickets", "d0", "(Ljava/lang/String;Ljava/util/List;)Lw8/b;", "Ljava/util/Date;", "targetAvailableHour", "requestId", "j0", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/String;)Lw8/b;", "K", "(Ljava/lang/String;)Lw8/b;", "a0", "()Lw8/b;", "b0", "offerId", "httpAccept", "httpAgent", "emailAddress", "c0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "T", "httpUserAgent", "v0", "(Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "destinationId", "k0", "(I)Lw8/b;", "V", "checkoutRequestId", "f0", "Lp8/a;", "o0", "(Ljava/util/List;)Lw8/b;", "startAt", "endAt", "L", "(Ljava/util/Date;Ljava/util/Date;)Lw8/b;", "Q", "n0", "P", "errorMessage", "m0", "O", "ticketList", "conflictTicketNoList", "M", "(Ljava/util/List;Ljava/util/List;)Lw8/b;", "X", "additionalSeatNum", "u0", "(Ljava/lang/Integer;)Lw8/b;", "Y", "W", "l0", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "offerOption", "r0", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;)Lw8/b;", "S", "e0", "(Ljava/lang/String;Ljava/util/List;I)Lw8/b;", "LO7/d0;", "premierAccessAvailablePerformance", "t0", "(LO7/d0;)Lw8/b;", "w0", "U", "LO7/b0;", "selectedAreaItem", "p0", "(LO7/b0;)Lw8/b;", "N", "showNumber", "locationId", "g0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)Lw8/b;", "showStartDateTime", "s0", "(Ljava/util/Date;)Lw8/b;", "R", "b", "LU7/l;", "B", "()LU7/l;", "c", "Lh8/k;", "x", "()Lh8/k;", "d", "Lp8/q;", "o", "()Lp8/q;", "e", "LT7/f;", "E", "()LT7/f;", "f", "Lq8/a;", "j", "()Lq8/a;", "g", "Li8/h;", "G", "()Li8/h;", "h", "Lb8/f;", "w", "()Lb8/f;", "i", "Lc8/e;", "LN7/a;", "k", "LJ7/c;", "LM8/d;", "l", "LM8/d;", "A", "()LM8/d;", "serviceType", "LO7/l;", "m", "LO7/l;", "a6", "()LO7/l;", "F", "(LO7/l;)V", "facilityCategory", "n", "Ljava/lang/String;", "a4", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "mobileOrderId", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1802o3 implements b, p077z8.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final U7.l fastPassLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p8.q ticketLogic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final a ticketAndHistoryLogic;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final h priorityPassLogic;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final b8.f mobileOrderLogic;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final e myPlanLogic;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final N7.a creditLogic;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final c applicationLogic;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final d serviceType;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private O7.l facilityCategory;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private String facilityCode;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private String mobileOrderId;

    /* JADX INFO: renamed from: x8.o3$A */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$saveAuthenticationErrorMessage$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class A extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        A(String str, Ca.e<? super A> eVar) {
            super(1, eVar);
            this.k = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new A(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((A) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.AuthenticationErrorMessaged(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.o3$B */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$saveCheckoutRequestId$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class B extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        B(String str, Ca.e<? super B> eVar) {
            super(1, eVar);
            this.k = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new B(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((B) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.CheckoutRequested(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.o3$C */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$saveSelectedTickets$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<p8.a> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C(List<? extends p8.a> list, Ca.e<? super C> eVar) {
            super(1, eVar);
            this.k = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            v7.f fVar = v7.f.a;
            List<p8.a> list = this.k;
            ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((p8.a) it.next()).g().Zm());
            }
            fVar.c1(arrayList);
            return W.p.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$D */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$selectAreaItemPrice$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class D extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ b0 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        D(b0 b0Var, Ca.e<? super D> eVar) {
            super(1, eVar);
            this.k = b0Var;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new D(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((D) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.AreaItemSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.o3$E */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$selectFacility$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class E extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ h8.d k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        E(h8.d dVar, Ca.e<? super E> eVar) {
            super(1, eVar);
            this.k = dVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new E(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((E) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.FacilitySelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.o3$F */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$selectOfferOption$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class F extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ PremierAccessOfferOption k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        F(PremierAccessOfferOption premierAccessOfferOption, Ca.e<? super F> eVar) {
            super(1, eVar);
            this.k = premierAccessOfferOption;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new F(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((F) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.OfferOptionSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.o3$G */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$selectPerformanceTime$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class G extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ Date k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        G(Date date, Ca.e<? super G> eVar) {
            super(1, eVar);
            this.k = date;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new G(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((G) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.PerformanceTimeSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.o3$H */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$selectPremierAccessAvailablePerformance$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class H extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ d0 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        H(d0 d0Var, Ca.e<? super H> eVar) {
            super(1, eVar);
            this.k = d0Var;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new H(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((H) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.PremierAccessAvailablePerformanceSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.o3$I */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$setAdditionalSeat$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class I extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ Integer k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        I(Integer num, Ca.e<? super I> eVar) {
            super(1, eVar);
            this.k = num;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new I(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((I) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.AdditionalSeatSet(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.o3$J */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$updateHttpUserAgentAndAccept$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class J extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        J(String str, String str2, Ca.e<? super J> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = str2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new J(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((J) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.PremierAccessHttpUserAgentAndAcceptUpdated(this.k, this.l);
        }
    }

    /* JADX INFO: renamed from: x8.o3$K */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$updatePremierAccessAvailablePerformance$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class K extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ d0 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        K(d0 d0Var, Ca.e<? super K> eVar) {
            super(1, eVar);
            this.k = d0Var;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new K(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((K) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.PremierAccessAvailablePerformanceSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.o3$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$cancelPremierAccessOffer$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1803a extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ C1802o3 l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1803a(String str, C1802o3 c1802o3, Ca.e<? super C1803a> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = c1802o3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1803a(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1803a) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            if (this.k.length() > 0) {
                this.l.getPremierAccessLogic().e(this.k);
            }
            return W.H.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$checkConflict$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1804b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ Date k;
        final /* synthetic */ Date l;
        final /* synthetic */ C1802o3 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1804b(Date date, Date date2, C1802o3 c1802o3, Ca.e<? super C1804b> eVar) {
            super(1, eVar);
            this.k = date;
            this.l = date2;
            this.m = c1802o3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1804b(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1804b) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.ConflictChecked(this.m.myPlanLogic.e(C1940p.c(this.k, this.l)));
        }
    }

    /* JADX INFO: renamed from: x8.o3$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$checkConflictTicket$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1805c extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<h8.n> k;
        final /* synthetic */ List<String> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1805c(List<h8.n> list, List<String> list2, Ca.e<? super C1805c> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = list2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1805c(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1805c) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            List<h8.n> list = this.k;
            List<String> list2 = this.l;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                TicketInfoV7 ticketInfoV7Bn = ((h8.n) obj2).g().bn();
                if (C1321q.Z(list2, ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null)) {
                    arrayList.add(obj2);
                }
            }
            return new W.ConflictTicketListGot(arrayList);
        }
    }

    /* JADX INFO: renamed from: x8.o3$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearAreaItemPrice$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1806d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        C1806d(Ca.e<? super C1806d> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1806d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1806d) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.C0259e.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearAuthenticationErrorMessage$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1807e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        C1807e(Ca.e<? super C1807e> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1807e(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1807e) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.C0261g.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearCheckoutRequestId$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1808f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        C1808f(Ca.e<? super C1808f> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1808f(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1808f) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.C0263i.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearConflict$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1809g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        C1809g(Ca.e<? super C1809g> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1809g(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1809g) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.l.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearEntertainmentContentOfferSelection$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1810h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        C1810h(Ca.e<? super C1810h> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1810h(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1810h) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.n.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearOfferOption$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1811i extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        C1811i(Ca.e<? super C1811i> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1811i(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1811i) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.q.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearPremierAccessAuthorized$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1812j extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        C1812j(Ca.e<? super C1812j> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1812j(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1812j) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.t.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearPremierAccessAvailablePerformance$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1813k extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        C1813k(Ca.e<? super C1813k> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new C1813k(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C1813k) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.w.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$l */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$clearScreenTimeOutDestinationId$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class l extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        l(Ca.e<? super l> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new l(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((l) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.J.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$m */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$decreaseAdditionalSeat$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class m extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        m(Ca.e<? super m> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new m(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((m) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.C0255a.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$n */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$getPremierAccessMaster$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class n extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        n(Ca.e<? super n> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return C1802o3.this.new n(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((n) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8C = C1802o3.this.applicationLogic.c();
            return new W.PremierAccessMasterGot(applicationGeneralMasterResponseV8C != null ? applicationGeneralMasterResponseV8C.bn() : null);
        }
    }

    /* JADX INFO: renamed from: x8.o3$o */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$increaseAdditionalSeat$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class o extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        o(Ca.e<? super o> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new o(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((o) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.C0256b.a;
        }
    }

    /* JADX INFO: renamed from: x8.o3$p */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestCreditCard$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class p extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        p(Ca.e<? super p> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return C1802o3.this.new p(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((p) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.PremierAccessCreditCardRequested(C1802o3.this.creditLogic.f());
        }
    }

    /* JADX INFO: renamed from: x8.o3$q */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestCreditCardEmail$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class q extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        q(Ca.e<? super q> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return C1802o3.this.new q(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((q) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.PremierAccessCreditCardEmailRequested(C1802o3.this.creditLogic.e(O7.b.h));
        }
    }

    /* JADX INFO: renamed from: x8.o3$r */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessAuthorized$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class r extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ String l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ C1802o3 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(String str, String str2, String str3, String str4, C1802o3 c1802o3, Ca.e<? super r> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = str2;
            this.m = str3;
            this.n = str4;
            this.o = c1802o3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new r(this.k, this.l, this.m, this.n, this.o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((r) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            G7.y yVarK = this.o.getPremierAccessLogic().k(new D7.F(this.k, new e0(this.l, this.m, this.n)));
            if (!yVarK.a()) {
                this.o.getPremierAccessLogic().t(yVarK);
            }
            return new W.PremierAccessAuthorizedRequest(yVarK);
        }
    }

    /* JADX INFO: renamed from: x8.o3$s */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessAvailableHoursAndOffer$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class s extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ List<h8.n> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(String str, List<h8.n> list, Ca.e<? super s> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return C1802o3.this.new s(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((s) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            k premierAccessLogic = C1802o3.this.getPremierAccessLogic();
            String str = this.l;
            List<h8.n> list = this.m;
            ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h8.n) it.next()).g());
            }
            G7.z zVarL = premierAccessLogic.l(str, arrayList);
            return new W.PremierAccessAvailableHoursAndOfferRequested(null, zVarL.a(), zVarL.b());
        }
    }

    /* JADX INFO: renamed from: x8.o3$t */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessAvailablePerformance$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class t extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ List<h8.n> m;
        final /* synthetic */ int n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(String str, List<h8.n> list, int i, Ca.e<? super t> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = list;
            this.n = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return C1802o3.this.new t(this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((t) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            k premierAccessLogic = C1802o3.this.getPremierAccessLogic();
            String str = this.l;
            List<h8.n> list = this.m;
            ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h8.n) it.next()).g());
            }
            return new W.PremierAccessAvailablePerformanceRequested(premierAccessLogic.m(str, arrayList, this.n));
        }
    }

    /* JADX INFO: renamed from: x8.o3$u */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessCheckoutAuthorized$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class u extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ String l;
        final /* synthetic */ C1802o3 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(String str, String str2, C1802o3 c1802o3, Ca.e<? super u> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = str2;
            this.m = c1802o3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new u(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((u) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            G7.B bN = this.m.getPremierAccessLogic().n(new D7.J(this.k, this.l));
            this.m.getPremierAccessLogic().v(bN);
            return new W.PremierAccessCheckoutAuthorizedRequest(bN);
        }
    }

    /* JADX INFO: renamed from: x8.o3$v */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessEntertainmentOffer$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class v extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ List<h8.n> o;
        final /* synthetic */ int p;
        final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(String str, String str2, String str3, List<h8.n> list, int i, String str4, Ca.e<? super v> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = str2;
            this.n = str3;
            this.o = list;
            this.p = i;
            this.q = str4;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return C1802o3.this.new v(this.l, this.m, this.n, this.o, this.p, this.q, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((v) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            k premierAccessLogic = C1802o3.this.getPremierAccessLogic();
            String str = this.l;
            String str2 = this.m;
            String str3 = this.n;
            List<h8.n> list = this.o;
            ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h8.n) it.next()).g());
            }
            return new W.PremierAccessEntertainmentOfferResponseGot(premierAccessLogic.o(str, str2, str3, arrayList, this.p, this.q));
        }
    }

    /* JADX INFO: renamed from: x8.o3$w */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessFacilities$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class w extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b k;
        final /* synthetic */ C1802o3 l;
        final /* synthetic */ N m;
        final /* synthetic */ List<String> n;
        final /* synthetic */ int o;

        /* JADX INFO: renamed from: x8.o3$w$a */
        /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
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
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.h.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, C1802o3 c1802o3, N n, List<String> list, int i, Ca.e<? super w> eVar) {
            super(1, eVar);
            this.k = bVar;
            this.l = c1802o3;
            this.m = n;
            this.n = list;
            this.o = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new w(this.k, this.l, this.m, this.n, this.o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((w) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listK;
            h8.b aVar;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = this.k;
            if (bVar != null) {
                C1802o3 c1802o3 = this.l;
                List<f0> listA = c1802o3.getPremierAccessLogic().p(this.m, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(bVar).name(), new D7.G(this.n, this.o)).a();
                listK = new ArrayList();
                for (f0 f0Var : listA) {
                    AttractionV2 attractionV2I = c1802o3.getFacilityLogic().i(f0Var.d());
                    h8.b bVar2 = null;
                    if (attractionV2I != null) {
                        int i = bVar == null ? -1 : a.a[bVar.ordinal()];
                        if (i == 1) {
                            boolean zA = f0Var.a();
                            i0 i0VarE = f0Var.e();
                            int iA = i0VarE != null ? i0VarE.a() : 0;
                            i0 i0VarE2 = f0Var.e();
                            aVar = new h8.a(attractionV2I, zA, iA, i0VarE2 != null ? i0VarE2.b() : 0, f0Var.b(), f0Var.c(), 0, 64, (C1338k) null);
                        } else if (i == 2) {
                            boolean zA2 = f0Var.a();
                            i0 i0VarE3 = f0Var.e();
                            int iA2 = i0VarE3 != null ? i0VarE3.a() : 0;
                            i0 i0VarE4 = f0Var.e();
                            aVar = new h8.e(attractionV2I, iA2, i0VarE4 != null ? i0VarE4.b() : 0, zA2, f0Var.b(), f0Var.c(), 0, 64, (C1338k) null);
                        } else if (i == 3) {
                            boolean zA3 = f0Var.a();
                            i0 i0VarE5 = f0Var.e();
                            int iA3 = i0VarE5 != null ? i0VarE5.a() : 0;
                            i0 i0VarE6 = f0Var.e();
                            aVar = new h8.b(attractionV2I, zA3, iA3, i0VarE6 != null ? i0VarE6.b() : 0, f0Var.b(), f0Var.c(), 0, 64, (C1338k) null);
                        }
                        bVar2 = aVar;
                    }
                    if (bVar2 != null) {
                        listK.add(bVar2);
                    }
                }
            } else {
                listK = C1321q.k();
            }
            return new W.PremierAccessFacilityRequested(listK);
        }
    }

    /* JADX INFO: renamed from: x8.o3$x */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestPremierAccessOffer$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class x extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ List<h8.n> m;
        final /* synthetic */ Date n;
        final /* synthetic */ String o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(String str, List<h8.n> list, Date date, String str2, Ca.e<? super x> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = list;
            this.n = date;
            this.o = str2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return C1802o3.this.new x(this.l, this.m, this.n, this.o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((x) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            k premierAccessLogic = C1802o3.this.getPremierAccessLogic();
            String str = this.l;
            List<h8.n> list = this.m;
            ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h8.n) it.next()).g());
            }
            return new W.PremierAccessOfferRequested(this.n, premierAccessLogic.s(str, arrayList, this.n, this.o));
        }
    }

    /* JADX INFO: renamed from: x8.o3$y */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$requestScreenTimeOut$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class y extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(int i, Ca.e<? super y> eVar) {
            super(1, eVar);
            this.k = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new y(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((y) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new W.PremierAccessScreenTimeOutRequested(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.o3$z */
    /* JADX INFO: compiled from: PremierAccessScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PremierAccessScreenActionCreator$resetAdditionalSeat$1", f = "PremierAccessScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class z extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        z(Ca.e<? super z> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<p079za.G> create(Ca.e<?> eVar) {
            return new z(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((z) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return W.C0257c.a;
        }
    }

    @o7.a
    public C1802o3(U7.l fastPassLogic, k premierAccessLogic, p8.q ticketLogic, f facilityLogic, a ticketAndHistoryLogic, h priorityPassLogic, b8.f mobileOrderLogic, e myPlanLogic, N7.a creditLogic, c applicationLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(premierAccessLogic, "premierAccessLogic");
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C1346t.f(priorityPassLogic, "priorityPassLogic");
        C1346t.f(mobileOrderLogic, "mobileOrderLogic");
        C1346t.f(myPlanLogic, "myPlanLogic");
        C1346t.f(creditLogic, "creditLogic");
        C1346t.f(applicationLogic, "applicationLogic");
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
        this.serviceType = d.PREMIER_ACCESS;
    }

    public static /* synthetic */ ActionCreate i0(C1802o3 c1802o3, N n2, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, List list, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return c1802o3.h0(n2, bVar, list, i);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: A, reason: from getter */
    public d getServiceType() {
        return this.serviceType;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: B, reason: from getter */
    public U7.l getFastPassLogic() {
        return this.fastPassLogic;
    }

    @Override // p074y8.b
    public ActionCreate C() {
        return b.C0213b.c(this);
    }

    @Override // p074y8.b
    public ActionCreate D(p8.a aVar) {
        return b.C0213b.s(this, aVar);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: E, reason: from getter */
    public f getFacilityLogic() {
        return this.facilityLogic;
    }

    @Override // p074y8.b
    public void F(O7.l lVar) {
        this.facilityCategory = lVar;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: G, reason: from getter */
    public h getPriorityPassLogic() {
        return this.priorityPassLogic;
    }

    public final ActionCreate K(String requestId) {
        C1346t.f(requestId, "requestId");
        return new ActionCreate(new C1803a(requestId, this, null));
    }

    public final ActionCreate L(Date startAt, Date endAt) {
        C1346t.f(startAt, "startAt");
        C1346t.f(endAt, "endAt");
        return new ActionCreate(new C1804b(startAt, endAt, this, null));
    }

    public final ActionCreate M(List<h8.n> ticketList, List<String> conflictTicketNoList) {
        C1346t.f(ticketList, "ticketList");
        C1346t.f(conflictTicketNoList, "conflictTicketNoList");
        return new ActionCreate(new C1805c(ticketList, conflictTicketNoList, null));
    }

    public final ActionCreate N() {
        return new ActionCreate(new C1806d(null));
    }

    public final ActionCreate O() {
        return new ActionCreate(new C1807e(null));
    }

    public final ActionCreate P() {
        return new ActionCreate(new C1808f(null));
    }

    public final ActionCreate Q() {
        return new ActionCreate(new C1809g(null));
    }

    public final ActionCreate R() {
        return new ActionCreate(new C1810h(null));
    }

    public final ActionCreate S() {
        return new ActionCreate(new C1811i(null));
    }

    public final ActionCreate T() {
        return new ActionCreate(new C1812j(null));
    }

    public final ActionCreate U() {
        return new ActionCreate(new C1813k(null));
    }

    public final ActionCreate V() {
        return new ActionCreate(new l(null));
    }

    public final ActionCreate W() {
        return new ActionCreate(new m(null));
    }

    public final ActionCreate X() {
        return new ActionCreate(new n(null));
    }

    public final ActionCreate Y() {
        return new ActionCreate(new o(null));
    }

    public ActionCreate Z(String str, N n2, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return b.C0213b.l(this, str, n2, bVar);
    }

    @Override // p074y8.b
    public void a(String str) {
        this.facilityCode = str;
    }

    public final ActionCreate a0() {
        return new ActionCreate(new p(null));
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
        return b.C0213b.k(this);
    }

    public final ActionCreate b0() {
        return new ActionCreate(new q(null));
    }

    @Override // p074y8.b
    public ActionCreate c(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, String str, String str2) {
        return b.C0213b.h(this, bVar, str, str2);
    }

    public final ActionCreate c0(String offerId, String httpAccept, String httpAgent, String emailAddress) {
        C1346t.f(offerId, "offerId");
        C1346t.f(httpAccept, "httpAccept");
        C1346t.f(httpAgent, "httpAgent");
        C1346t.f(emailAddress, "emailAddress");
        return new ActionCreate(new r(offerId, httpAccept, httpAgent, emailAddress, this, null));
    }

    @Override // p074y8.b
    public ActionCreate d(String str, String str2, String str3) {
        return b.C0213b.e(this, str, str2, str3);
    }

    public final ActionCreate d0(String facilityCode, List<h8.n> tickets) {
        C1346t.f(facilityCode, "facilityCode");
        C1346t.f(tickets, "tickets");
        return new ActionCreate(new s(facilityCode, tickets, null));
    }

    @Override // p074y8.b
    public ActionCreate e() {
        return b.C0213b.g(this);
    }

    public final ActionCreate e0(String facilityCode, List<h8.n> tickets, int childNum) {
        C1346t.f(facilityCode, "facilityCode");
        C1346t.f(tickets, "tickets");
        return new ActionCreate(new t(facilityCode, tickets, childNum, null));
    }

    @Override // p077z8.b
    public ActionCreate f() {
        return z8.b.a.a(this);
    }

    public final ActionCreate f0(String offerId, String checkoutRequestId) {
        C1346t.f(offerId, "offerId");
        C1346t.f(checkoutRequestId, "checkoutRequestId");
        return new ActionCreate(new u(offerId, checkoutRequestId, this, null));
    }

    @Override // p074y8.b
    public ActionCreate g(String str) {
        return b.C0213b.r(this, str);
    }

    public final ActionCreate g0(String facilityCode, String showNumber, String locationId, List<h8.n> tickets, int childNum, String requestId) {
        C1346t.f(facilityCode, "facilityCode");
        C1346t.f(showNumber, "showNumber");
        C1346t.f(locationId, "locationId");
        C1346t.f(tickets, "tickets");
        return new ActionCreate(new v(facilityCode, showNumber, locationId, tickets, childNum, requestId, null));
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getMobileOrderId() {
        return this.mobileOrderId;
    }

    public final ActionCreate h0(N parkType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<String> encryptTicketNoList, int childNum) {
        C1346t.f(parkType, "parkType");
        C1346t.f(encryptTicketNoList, "encryptTicketNoList");
        return new ActionCreate(new w(type, this, parkType, encryptTicketNoList, childNum, null));
    }

    @Override // p074y8.b
    public ActionCreate i() {
        return b.C0213b.f(this);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: j, reason: from getter */
    public a getTicketAndHistoryLogic() {
        return this.ticketAndHistoryLogic;
    }

    public final ActionCreate j0(String facilityCode, List<h8.n> tickets, Date targetAvailableHour, String requestId) {
        C1346t.f(facilityCode, "facilityCode");
        C1346t.f(tickets, "tickets");
        C1346t.f(targetAvailableHour, "targetAvailableHour");
        return new ActionCreate(new x(facilityCode, tickets, targetAvailableHour, requestId, null));
    }

    @Override // p074y8.b
    public ActionCreate k() {
        return b.C0213b.b(this);
    }

    public final ActionCreate k0(int destinationId) {
        return new ActionCreate(new y(destinationId, null));
    }

    @Override // p074y8.b
    public ActionCreate l() {
        return b.C0213b.d(this);
    }

    public final ActionCreate l0() {
        return new ActionCreate(new z(null));
    }

    @Override // p074y8.b
    public void m(String str) {
        this.mobileOrderId = str;
    }

    public final ActionCreate m0(String errorMessage) {
        C1346t.f(errorMessage, "errorMessage");
        return new ActionCreate(new A(errorMessage, null));
    }

    @Override // p074y8.b
    public ActionCreate n() {
        return b.C0213b.o(this);
    }

    public final ActionCreate n0(String checkoutRequestId) {
        C1346t.f(checkoutRequestId, "checkoutRequestId");
        return new ActionCreate(new B(checkoutRequestId, null));
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: o, reason: from getter */
    public p8.q getTicketLogic() {
        return this.ticketLogic;
    }

    public final ActionCreate o0(List<? extends p8.a> tickets) {
        C1346t.f(tickets, "tickets");
        return new ActionCreate(new C(tickets, null));
    }

    @Override // p077z8.b
    public ActionCreate p(ContentTimeRangeEntry contentTimeRangeEntry) {
        return z8.b.a.c(this, contentTimeRangeEntry);
    }

    public final ActionCreate p0(b0 selectedAreaItem) {
        return new ActionCreate(new D(selectedAreaItem, null));
    }

    @Override // p074y8.b
    public ActionCreate q() {
        return b.C0213b.p(this);
    }

    public final ActionCreate q0(h8.d facility) {
        C1346t.f(facility, "facility");
        return new ActionCreate(new E(facility, null));
    }

    @Override // p074y8.b
    public ActionCreate r(N n2) {
        return b.C0213b.q(this, n2);
    }

    public final ActionCreate r0(PremierAccessOfferOption offerOption) {
        C1346t.f(offerOption, "offerOption");
        return new ActionCreate(new F(offerOption, null));
    }

    @Override // p074y8.b
    public ActionCreate s(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return b.C0213b.n(this, bVar);
    }

    public final ActionCreate s0(Date showStartDateTime) {
        return new ActionCreate(new G(showStartDateTime, null));
    }

    @Override // p074y8.b
    public ActionCreate t() {
        return b.C0213b.j(this);
    }

    public final ActionCreate t0(d0 premierAccessAvailablePerformance) {
        C1346t.f(premierAccessAvailablePerformance, "premierAccessAvailablePerformance");
        return new ActionCreate(new H(premierAccessAvailablePerformance, null));
    }

    @Override // p077z8.b
    public ActionCreate u(ContentTimeAvailableEntry contentTimeAvailableEntry) {
        return z8.b.a.d(this, contentTimeAvailableEntry);
    }

    public final ActionCreate u0(Integer additionalSeatNum) {
        return new ActionCreate(new I(additionalSeatNum, null));
    }

    @Override // p077z8.b
    public ActionCreate v() {
        return z8.b.a.b(this);
    }

    public final ActionCreate v0(String httpUserAgent, String httpAccept) {
        C1346t.f(httpUserAgent, "httpUserAgent");
        C1346t.f(httpAccept, "httpAccept");
        return new ActionCreate(new J(httpUserAgent, httpAccept, null));
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: w, reason: from getter */
    public b8.f getMobileOrderLogic() {
        return this.mobileOrderLogic;
    }

    public final ActionCreate w0(d0 premierAccessAvailablePerformance) {
        C1346t.f(premierAccessAvailablePerformance, "premierAccessAvailablePerformance");
        return new ActionCreate(new K(premierAccessAvailablePerformance, null));
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: x, reason: from getter */
    public k getPremierAccessLogic() {
        return this.premierAccessLogic;
    }

    @Override // p074y8.b
    public List<h8.n> y(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<? extends TicketGroupTicketV3> ticketGroupTickets) {
        List<h8.n> listI;
        C1346t.f(ticketGroupTickets, "ticketGroupTickets");
        return (type == null || (listI = getPremierAccessLogic().i(ticketGroupTickets, type)) == null) ? C1321q.k() : listI;
    }

    @Override // p074y8.b
    public ActionCreate z() {
        return b.C0213b.a(this);
    }
}
