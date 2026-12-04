package U7;

import D7.FastPassUpdateReasonRequest;
import D7.SbpAttractionCancelEntitlementRequest;
import D7.SbpAttractionFacilityRequest;
import D7.SbpAttractionOfferRequestV2;
import D7.SbpAttractionSelectionTimeRequest;
import D7.StandbyPassAvailableFacilityRequest;
import D7.StandbyPassCancelEntitlementRequest;
import D7.StandbyPassOfferRequest;
import D7.StandbyPassSelectionTimeRequest;
import G7.SbpAttractionFacilityResponseV2;
import G7.StandbyPassHourlyAndSlotsAvailabilityResponse;
import O7.C0;
import O7.EnumC0719l;
import O7.N;
import O7.SbpAttractionCancelEntitlement;
import io.realm.C1508f0;
import io.realm.M;
import io.realm.RealmQuery;
import io.realm.W;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenFastPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassAttractionService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.StandbyPassAttractionService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassUpdateReasonResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionBookOfferResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassAvailableFacilityResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassBookResponseV3;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCancelEntitlement;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import retrofit2.Response;
import za.G;

/* JADX INFO: compiled from: FastPassLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u000e¢\u0006\u0004\b(\u0010\"J\u001d\u0010*\u001a\u0004\u0018\u00010 2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u0004\u0018\u00010'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0004\b,\u0010-J\u001b\u00100\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u000e¢\u0006\u0004\b0\u00101J)\u00105\u001a\b\u0012\u0004\u0012\u0002040\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u00103\u001a\u000202¢\u0006\u0004\b5\u00106J)\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u000e2\f\u00108\u001a\b\u0012\u0004\u0012\u0002070\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b:\u0010;J!\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u000e2\f\u00108\u001a\b\u0012\u0004\u0012\u00020<0\u000e¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b@\u0010AJ\u0013\u0010B\u001a\b\u0012\u0004\u0012\u00020'0\u000e¢\u0006\u0004\bB\u0010\"J\u0013\u0010C\u001a\b\u0012\u0004\u0012\u00020#0\u000e¢\u0006\u0004\bC\u0010\"J+\u0010H\u001a\u00020G2\u0006\u0010E\u001a\u00020D2\u0006\u0010\r\u001a\u00020\f2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0004\bH\u0010IJ/\u0010N\u001a\u00020M2\u0006\u0010J\u001a\u00020\u00142\u0006\u0010L\u001a\u00020K2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bN\u0010OJE\u0010T\u001a\u00020S2\u0006\u0010J\u001a\u00020\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010P\u001a\u00020#2\u0006\u0010Q\u001a\u00020#2\b\u0010R\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bT\u0010UJ9\u0010Y\u001a&\u0012\f\u0012\n X*\u0004\u0018\u00010W0W X*\u0012\u0012\f\u0012\n X*\u0004\u0018\u00010W0W\u0018\u00010V0V2\u0006\u0010R\u001a\u00020\u0014¢\u0006\u0004\bY\u0010ZJ\u001d\u0010\\\u001a\u0004\u0018\u00010[2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\\\u0010]J\u001d\u0010^\u001a\u0004\u0018\u00010[2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0004\b^\u0010]J\u001b\u0010`\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020_0\u000e¢\u0006\u0004\b`\u00101J\u001b\u0010a\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020_0\u000e¢\u0006\u0004\ba\u00101J%\u0010c\u001a\u0004\u0018\u00010b2\u0006\u0010E\u001a\u00020D2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0004\bc\u0010dJ=\u0010g\u001a\u0004\u0018\u00010f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010R\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u00142\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u0010J\u001a\u00020\u0014¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\bj\u0010kJ\u0017\u0010l\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010i¢\u0006\u0004\bl\u0010mJ9\u0010n\u001a&\u0012\f\u0012\n X*\u0004\u0018\u00010W0W X*\u0012\u0012\f\u0012\n X*\u0004\u0018\u00010W0W\u0018\u00010V0V2\u0006\u0010R\u001a\u00020\u0014¢\u0006\u0004\bn\u0010ZJ\u001b\u0010p\u001a\u00020\u001d2\f\u0010o\u001a\b\u0012\u0004\u0012\u0002070\u000e¢\u0006\u0004\bp\u00101J\u001d\u0010s\u001a\u0004\u0018\u00010r2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0004\bs\u0010tJ+\u0010w\u001a\u00020\u001d2\u000e\u0010v\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010u2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0004\bw\u0010xR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0081\u0001"}, d2 = {"LU7/l;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService;", "ctokenFastPassService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService;", "ctokenStandbyPassService", "Ljp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService;", "standbyPassAttractionService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService;", "ctokenStandbyPassAttractionService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService;Ljp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService;)V", "LO7/l;", "facilityCategory", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassSelectionTimeResponse;", "J", "(LO7/l;Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassSelectionTimeResponse;", "", "offerId", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3;", "H", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "z", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "response", "Lza/G;", "O", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "y", "()Ljava/util/List;", "Ljava/util/Date;", "targetDate", "r", "(Ljava/util/Date;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "o", "entitlementIds", "s", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "p", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassSelectionTime;", "selectionTimeList", "S", "(Ljava/util/List;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "LU7/r;", "x", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "entitlements", "LU7/p;", "t", "(Ljava/util/List;LO7/l;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "LU7/n;", "q", "(Ljava/util/List;)Ljava/util/List;", "K", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3;)V", "w", "v", "LO7/N;", "parkType", "encryptTicketNoList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassAvailableFacilityResponse;", "F", "(LO7/N;LO7/l;Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassAvailableFacilityResponse;", "facilityCode", "", "partySize", "LG7/K;", "G", "(Ljava/lang/String;ILjava/util/Date;LO7/l;)LG7/K;", "targetStartDate", "targetEndDate", "requestId", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse;", "I", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;LO7/l;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse;", "Lretrofit2/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "l", "(Ljava/lang/String;)Lretrofit2/Response;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionSelectionTimeResponse;", "D", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionSelectionTimeResponse;", "E", "Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "Q", "V", "LG7/J;", "B", "(LO7/N;Ljava/util/List;)LG7/J;", "targetDateTime", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse;", "C", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionBookOfferResponse;", "A", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionBookOfferResponse;", "M", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionBookOfferResponse;)V", "i", "cancelEntitlementList", "j", "entitlementIdList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassUpdateReasonResponse;", "U", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassUpdateReasonResponse;", "Lio/realm/W;", "fastPassNonStandardList", "m", "(Lio/realm/W;Ljava/util/List;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService;", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CtokenFastPassService ctokenFastPassService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CtokenStandbyPassService ctokenStandbyPassService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StandbyPassAttractionService standbyPassAttractionService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CtokenStandbyPassAttractionService ctokenStandbyPassAttractionService;

    /* JADX INFO: compiled from: FastPassLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[C0.values().length];
            try {
                iArr2[C0.SBP_ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[C0.SBP_SHOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C0.SBP_RESTAURANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    @p042o7.a
    public l(CtokenFastPassService ctokenFastPassService, CtokenStandbyPassService ctokenStandbyPassService, StandbyPassAttractionService standbyPassAttractionService, CtokenStandbyPassAttractionService ctokenStandbyPassAttractionService) {
        kotlin.jvm.internal.t.f(ctokenFastPassService, "ctokenFastPassService");
        kotlin.jvm.internal.t.f(ctokenStandbyPassService, "ctokenStandbyPassService");
        kotlin.jvm.internal.t.f(standbyPassAttractionService, "standbyPassAttractionService");
        kotlin.jvm.internal.t.f(ctokenStandbyPassAttractionService, "ctokenStandbyPassAttractionService");
        this.ctokenFastPassService = ctokenFastPassService;
        this.ctokenStandbyPassService = ctokenStandbyPassService;
        this.standbyPassAttractionService = standbyPassAttractionService;
        this.ctokenStandbyPassAttractionService = ctokenStandbyPassAttractionService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(StandbyPassBookResponseV3 standbyPassBookResponseV3, M m) {
        m.r1(standbyPassBookResponseV3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(SbpAttractionBookOfferResponse sbpAttractionBookOfferResponse, M m) {
        m.r1(sbpAttractionBookOfferResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(M m, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, M m2) {
        C1508f0 c1508f0W = m.x1(FastPassStandardV2.class).w();
        kotlin.jvm.internal.t.c(c1508f0W);
        Iterator<E> it = c1508f0W.iterator();
        while (it.hasNext()) {
            ((FastPassStandardV2) it.next()).bn().n();
        }
        c1508f0W.a();
        C1508f0<FastPassNonStandardV3> c1508f0W2 = m.x1(FastPassNonStandardV3.class).w();
        kotlin.jvm.internal.t.c(c1508f0W2);
        for (FastPassNonStandardV3 fastPassNonStandardV3 : c1508f0W2) {
            fastPassNonStandardV3.cn().n();
            fastPassNonStandardV3.Zm().n();
            Iterator<FastPassNonStandardAvailableFacility> it2 = fastPassNonStandardV3.an().iterator();
            while (it2.hasNext()) {
                it2.next().Hm().n();
            }
            fastPassNonStandardV3.an().n();
        }
        c1508f0W2.a();
        C1508f0<PremierAccessContentV3> c1508f0W3 = m.x1(PremierAccessContentV3.class).w();
        kotlin.jvm.internal.t.c(c1508f0W3);
        for (PremierAccessContentV3 premierAccessContentV3 : c1508f0W3) {
            premierAccessContentV3.cn().n();
            PremierAccessAvailableFacility premierAccessAvailableFacilityAn = premierAccessContentV3.an();
            if (premierAccessAvailableFacilityAn != null) {
                premierAccessAvailableFacilityAn.Tm();
            }
        }
        c1508f0W3.a();
        m.x1(PremierAccessSelectionTime.class).w().a();
        m.x1(PriorityPassSelectionTime.class).w().a();
        m.x1(SbpAttractionSelectionTime.class).w().a();
        m.x1(FastPassEntitlementResponseV6.class).w().a();
        m.r1(fastPassEntitlementResponseV6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(List list, M m) {
        m.x1(SbpAttractionSelectionTime.class).w().a();
        m.u1(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(List list, M m) {
        m.x1(StandbyPassSelectionTime.class).w().a();
        m.s1(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(List list, M m, M m2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) it.next();
            SbpAttractionSelectionTime sbpAttractionSelectionTime2 = (SbpAttractionSelectionTime) m.x1(SbpAttractionSelectionTime.class).t("ticketNo", sbpAttractionSelectionTime.eh()).x();
            if (sbpAttractionSelectionTime2 == null) {
                sbpAttractionSelectionTime2 = (SbpAttractionSelectionTime) m.g1(SbpAttractionSelectionTime.class);
            }
            sbpAttractionSelectionTime2.en(sbpAttractionSelectionTime.Zm());
            sbpAttractionSelectionTime2.gn(sbpAttractionSelectionTime.bn());
            sbpAttractionSelectionTime2.in(sbpAttractionSelectionTime.eh());
            sbpAttractionSelectionTime2.dn(sbpAttractionSelectionTime.z9());
            sbpAttractionSelectionTime2.fn(sbpAttractionSelectionTime.cn());
            sbpAttractionSelectionTime2.hn(sbpAttractionSelectionTime.cn());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(FastPassStandardV2 fastPassStandardV2, List list, M m) {
        Collection collectionK;
        W<FastPassStandardEntitlementV2> wBn;
        W<FastPassStandardEntitlementV2> wBn2;
        if (fastPassStandardV2 != null && (wBn2 = fastPassStandardV2.bn()) != null && wBn2.size() == list.size()) {
            fastPassStandardV2.Tm();
            return;
        }
        if (fastPassStandardV2 == null || (wBn = fastPassStandardV2.bn()) == null) {
            collectionK = kotlin.collections.q.k();
        } else {
            collectionK = new ArrayList();
            for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : wBn) {
                if (list.contains(fastPassStandardEntitlementV2)) {
                    collectionK.add(fastPassStandardEntitlementV2);
                }
            }
        }
        Iterator it = collectionK.iterator();
        while (it.hasNext()) {
            ((FastPassStandardEntitlementV2) it.next()).Tm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(FastPassNonStandardV3 fastPassNonStandardV3, W w, M m) {
        if (fastPassNonStandardV3 != null) {
            fastPassNonStandardV3.cn().n();
            fastPassNonStandardV3.Zm().n();
            Iterator<FastPassNonStandardAvailableFacility> it = fastPassNonStandardV3.an().iterator();
            while (it.hasNext()) {
                it.next().Hm().n();
            }
            fastPassNonStandardV3.an().n();
            fastPassNonStandardV3.Tm();
        }
        if (w != null) {
            Iterator<E> it2 = w.iterator();
            while (it2.hasNext()) {
                m.r1((FastPassNonStandardV3) it2.next());
            }
        }
    }

    private static final SbpAttractionSelectionTime u(M m, String str, Date date) {
        SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) m.x1(SbpAttractionSelectionTime.class).t("ticketNo", str).z("nextSelectionTime", date).x();
        if (sbpAttractionSelectionTime != null) {
            return (SbpAttractionSelectionTime) m.U0(sbpAttractionSelectionTime);
        }
        return null;
    }

    public final SbpAttractionBookOfferResponse A(String offerId) {
        kotlin.jvm.internal.t.f(offerId, "offerId");
        return (SbpAttractionBookOfferResponse) this.ctokenStandbyPassAttractionService.requestStandbyPassAttractionBookOffer(offerId).execute().body();
    }

    public final SbpAttractionFacilityResponseV2 B(N parkType, List<String> encryptTicketNoList) {
        kotlin.jvm.internal.t.f(parkType, "parkType");
        kotlin.jvm.internal.t.f(encryptTicketNoList, "encryptTicketNoList");
        return (SbpAttractionFacilityResponseV2) this.ctokenStandbyPassAttractionService.requestStandbyPassAttractionFacilities(parkType, new SbpAttractionFacilityRequest(encryptTicketNoList)).execute().body();
    }

    public final SbpAttractionOffersResponse C(String offerId, String requestId, String targetDateTime, List<String> encryptTicketNoList, String facilityCode) {
        kotlin.jvm.internal.t.f(offerId, "offerId");
        kotlin.jvm.internal.t.f(requestId, "requestId");
        kotlin.jvm.internal.t.f(targetDateTime, "targetDateTime");
        kotlin.jvm.internal.t.f(encryptTicketNoList, "encryptTicketNoList");
        kotlin.jvm.internal.t.f(facilityCode, "facilityCode");
        return (SbpAttractionOffersResponse) this.ctokenStandbyPassAttractionService.requestStandbyPassAttractionOffer(new SbpAttractionOfferRequestV2(offerId, requestId, targetDateTime, encryptTicketNoList, facilityCode)).execute().body();
    }

    public final SbpAttractionSelectionTimeResponse D(List<? extends TicketGroupTicketV3> tickets) {
        kotlin.jvm.internal.t.f(tickets, "tickets");
        if ((!tickets.isEmpty() ? tickets : null) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
        }
        return E(arrayList);
    }

    public final SbpAttractionSelectionTimeResponse E(List<String> encryptTicketNoList) {
        kotlin.jvm.internal.t.f(encryptTicketNoList, "encryptTicketNoList");
        if (encryptTicketNoList.isEmpty()) {
            encryptTicketNoList = null;
        }
        if (encryptTicketNoList != null) {
            return (SbpAttractionSelectionTimeResponse) this.standbyPassAttractionService.requestStandbyPassAttractionSelection(new SbpAttractionSelectionTimeRequest(encryptTicketNoList)).execute().body();
        }
        return null;
    }

    public final StandbyPassAvailableFacilityResponse F(N parkType, EnumC0719l facilityCategory, List<String> encryptTicketNoList) throws ServerErrorException {
        kotlin.jvm.internal.t.f(parkType, "parkType");
        kotlin.jvm.internal.t.f(facilityCategory, "facilityCategory");
        kotlin.jvm.internal.t.f(encryptTicketNoList, "encryptTicketNoList");
        StandbyPassAvailableFacilityResponse standbyPassAvailableFacilityResponse = (StandbyPassAvailableFacilityResponse) this.ctokenStandbyPassService.requestStandbyPassFacilities(parkType, facilityCategory, new StandbyPassAvailableFacilityRequest(encryptTicketNoList)).execute().body();
        if (standbyPassAvailableFacilityResponse != null) {
            return standbyPassAvailableFacilityResponse;
        }
        throw new ServerErrorException();
    }

    public final StandbyPassHourlyAndSlotsAvailabilityResponse G(String facilityCode, int partySize, Date targetDate, EnumC0719l facilityCategory) throws ServerErrorException {
        kotlin.jvm.internal.t.f(facilityCode, "facilityCode");
        kotlin.jvm.internal.t.f(facilityCategory, "facilityCategory");
        StandbyPassHourlyAndSlotsAvailabilityResponse k = (StandbyPassHourlyAndSlotsAvailabilityResponse) this.ctokenStandbyPassService.requestStandbyPassAvailableTimeAndOffer(facilityCode, partySize, targetDate, facilityCategory).execute().body();
        if (k != null) {
            return k;
        }
        throw new ServerErrorException();
    }

    public final StandbyPassBookResponseV3 H(String offerId) throws ServerErrorException {
        kotlin.jvm.internal.t.f(offerId, "offerId");
        StandbyPassBookResponseV3 standbyPassBookResponseV3 = (StandbyPassBookResponseV3) this.ctokenStandbyPassService.requestFastPassBookOffer(offerId).execute().body();
        if (standbyPassBookResponseV3 != null) {
            return standbyPassBookResponseV3;
        }
        throw new ServerErrorException();
    }

    public final StandbyPassOfferResponse I(String facilityCode, List<? extends TicketGroupTicketV3> tickets, Date targetStartDate, Date targetEndDate, String requestId, EnumC0719l facilityCategory) throws ServerErrorException {
        kotlin.jvm.internal.t.f(facilityCode, "facilityCode");
        kotlin.jvm.internal.t.f(tickets, "tickets");
        kotlin.jvm.internal.t.f(targetStartDate, "targetStartDate");
        kotlin.jvm.internal.t.f(targetEndDate, "targetEndDate");
        kotlin.jvm.internal.t.f(facilityCategory, "facilityCategory");
        ArrayList arrayList = new ArrayList(kotlin.collections.q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
        }
        StandbyPassOfferResponse standbyPassOfferResponse = (StandbyPassOfferResponse) this.ctokenStandbyPassService.requestStandbyPassOffer(facilityCategory, new StandbyPassOfferRequest(facilityCode, arrayList, targetStartDate, targetEndDate)).execute().body();
        if (standbyPassOfferResponse != null) {
            return standbyPassOfferResponse;
        }
        throw new ServerErrorException();
    }

    public final StandbyPassSelectionTimeResponse J(EnumC0719l facilityCategory, List<? extends TicketGroupTicketV3> tickets) {
        kotlin.jvm.internal.t.f(tickets, "tickets");
        if (facilityCategory == null || tickets.isEmpty()) {
            return null;
        }
        CtokenStandbyPassService ctokenStandbyPassService = this.ctokenStandbyPassService;
        ArrayList arrayList = new ArrayList(kotlin.collections.q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
        }
        return (StandbyPassSelectionTimeResponse) ctokenStandbyPassService.requestStandbyPassSelection(facilityCategory, new StandbyPassSelectionTimeRequest(arrayList)).execute().body();
    }

    public final void K(final StandbyPassBookResponseV3 response) {
        kotlin.jvm.internal.t.f(response, "response");
        M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: U7.h
                @Override // io.realm.M.a
                public final void a(M m) {
                    l.L(response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void M(final SbpAttractionBookOfferResponse response) {
        if (response == null) {
            return;
        }
        M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: U7.g
                @Override // io.realm.M.a
                public final void a(M m) {
                    l.N(response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void O(final FastPassEntitlementResponseV6 response) {
        kotlin.jvm.internal.t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: U7.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    l.P(mC, response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            X8.a.a.b(new Y8.l(response));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void Q(final List<? extends SbpAttractionSelectionTime> selectionTimeList) {
        kotlin.jvm.internal.t.f(selectionTimeList, "selectionTimeList");
        M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: U7.j
                @Override // io.realm.M.a
                public final void a(M m) {
                    l.R(selectionTimeList, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void S(final List<? extends StandbyPassSelectionTime> selectionTimeList) {
        kotlin.jvm.internal.t.f(selectionTimeList, "selectionTimeList");
        M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: U7.k
                @Override // io.realm.M.a
                public final void a(M m) {
                    l.T(selectionTimeList, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final FastPassUpdateReasonResponse U(List<String> entitlementIdList) throws ServerErrorException {
        kotlin.jvm.internal.t.f(entitlementIdList, "entitlementIdList");
        FastPassUpdateReasonResponse fastPassUpdateReasonResponse = (FastPassUpdateReasonResponse) this.ctokenFastPassService.updateReason(new FastPassUpdateReasonRequest(entitlementIdList)).execute().body();
        if (fastPassUpdateReasonResponse != null) {
            return fastPassUpdateReasonResponse;
        }
        throw new ServerErrorException();
    }

    public final void V(final List<? extends SbpAttractionSelectionTime> selectionTimeList) {
        kotlin.jvm.internal.t.f(selectionTimeList, "selectionTimeList");
        if (selectionTimeList.isEmpty()) {
            return;
        }
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: U7.e
                @Override // io.realm.M.a
                public final void a(M m) {
                    l.W(selectionTimeList, mC, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Response<Void> i(String requestId) {
        kotlin.jvm.internal.t.f(requestId, "requestId");
        return this.ctokenStandbyPassAttractionService.cancelStandbyPassAttractionOffer(requestId).execute();
    }

    public final void j(final List<? extends FastPassStandardEntitlementV2> cancelEntitlementList) {
        kotlin.jvm.internal.t.f(cancelEntitlementList, "cancelEntitlementList");
        M mC = z0.a.c();
        try {
            RealmQuery realmQueryX1 = mC.x1(FastPassStandardV2.class);
            ArrayList arrayList = new ArrayList(kotlin.collections.q.v(cancelEntitlementList, 10));
            Iterator<T> it = cancelEntitlementList.iterator();
            while (it.hasNext()) {
                arrayList.add(((FastPassStandardEntitlementV2) it.next()).getEntitlementId());
            }
            final FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) realmQueryX1.B("entitlements.entitlementId", (String[]) arrayList.toArray(new String[0])).x();
            C0 c0En = fastPassStandardV2 != null ? fastPassStandardV2.en() : null;
            int i = c0En == null ? -1 : a.b[c0En.ordinal()];
            if (i == 1) {
                ArrayList arrayList2 = new ArrayList(kotlin.collections.q.v(cancelEntitlementList, 10));
                for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : cancelEntitlementList) {
                    arrayList2.add(new SbpAttractionCancelEntitlement(fastPassStandardEntitlementV2.getTicketNo(), fastPassStandardEntitlementV2.getEntitlementId()));
                }
                this.ctokenStandbyPassAttractionService.cancelStandbyPassAttractionEntitlements(new SbpAttractionCancelEntitlementRequest(arrayList2)).execute();
            } else if (i == 2 || i == 3) {
                ArrayList arrayList3 = new ArrayList(kotlin.collections.q.v(cancelEntitlementList, 10));
                for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV3 : cancelEntitlementList) {
                    arrayList3.add(new StandbyPassCancelEntitlement(fastPassStandardEntitlementV3.getTicketNo(), fastPassStandardEntitlementV3.getEntitlementId()));
                }
                this.ctokenStandbyPassService.cancelEntitlements(new StandbyPassCancelEntitlementRequest(arrayList3)).execute();
            } else {
                G g = G.a;
            }
            mC.k1(new M.a() { // from class: U7.f
                @Override // io.realm.M.a
                public final void a(M m) {
                    l.k(fastPassStandardV2, cancelEntitlementList, m);
                }
            });
            G g2 = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Response<Void> l(String requestId) {
        kotlin.jvm.internal.t.f(requestId, "requestId");
        return this.ctokenStandbyPassService.cancelStandbyPassOffer(requestId).execute();
    }

    public final void m(final W<FastPassNonStandardV3> fastPassNonStandardList, List<String> entitlementIdList) {
        kotlin.jvm.internal.t.f(entitlementIdList, "entitlementIdList");
        M mC = z0.a.c();
        try {
            final FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) mC.x1(FastPassNonStandardV3.class).B("entitlements.entitlementId", (String[]) entitlementIdList.toArray(new String[0])).x();
            mC.k1(new M.a() { // from class: U7.i
                @Override // io.realm.M.a
                public final void a(M m) {
                    l.n(fastPassNonStandardV3, fastPassNonStandardList, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<FastPassNonStandardV3> o() {
        kotlin.collections.q.k();
        M mC = z0.a.c();
        try {
            List<FastPassNonStandardV3> listW0 = mC.W0(mC.x1(FastPassNonStandardV3.class).w());
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final FastPassNonStandardV3 p(List<String> entitlementIds) {
        kotlin.jvm.internal.t.f(entitlementIds, "entitlementIds");
        M mC = z0.a.c();
        try {
            FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) mC.x1(FastPassNonStandardV3.class).B("entitlements.entitlementId", (String[]) entitlementIds.toArray(new String[0])).x();
            FastPassNonStandardV3 fastPassNonStandardV4 = fastPassNonStandardV3 != null ? (FastPassNonStandardV3) mC.U0(fastPassNonStandardV3) : null;
            Ia.b.a(mC, (Throwable) null);
            return fastPassNonStandardV4;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<FastPassNonStandardEntitlementInfo> q(List<? extends FastPassNonStandardEntitlementV3> entitlements) {
        Date dateZ9;
        kotlin.jvm.internal.t.f(entitlements, "entitlements");
        if (entitlements.isEmpty()) {
            return kotlin.collections.q.k();
        }
        ArrayList arrayList = new ArrayList();
        Date date = new Date();
        M mC = z0.a.c();
        try {
            Iterator<T> it = entitlements.iterator();
            while (true) {
                Date dateZ10 = null;
                if (!it.hasNext()) {
                    G g = G.a;
                    Ia.b.a(mC, (Throwable) null);
                    return arrayList;
                }
                FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) it.next();
                SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) mC.x1(SbpAttractionSelectionTime.class).t("ticketNo", fastPassNonStandardEntitlementV3.getTicketNo()).z("nextSelectionTime", new Date()).x();
                FastPassNonStandardEntitlementInfo.Companion aVar = FastPassNonStandardEntitlementInfo.INSTANCE;
                if (sbpAttractionSelectionTime != null && (dateZ9 = sbpAttractionSelectionTime.z9()) != null && dateZ9.after(date)) {
                    dateZ10 = sbpAttractionSelectionTime.z9();
                }
                arrayList.add(aVar.a(fastPassNonStandardEntitlementV3, false, dateZ10));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<FastPassStandardV2> r(Date targetDate) {
        kotlin.jvm.internal.t.f(targetDate, "targetDate");
        M mC = z0.a.c();
        try {
            List<FastPassStandardV2> listW0 = mC.W0(mC.x1(FastPassStandardV2.class).I("startDateTime", ya.p.k(targetDate)).z("endDateTime", ya.p.j(targetDate)).w());
            Ia.b.a(mC, (Throwable) null);
            kotlin.jvm.internal.t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final FastPassStandardV2 s(List<String> entitlementIds) {
        kotlin.jvm.internal.t.f(entitlementIds, "entitlementIds");
        M mC = z0.a.c();
        try {
            FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) mC.x1(FastPassStandardV2.class).B("entitlements.entitlementId", (String[]) entitlementIds.toArray(new String[0])).x();
            FastPassStandardV2 fastPassStandardV3 = fastPassStandardV2 != null ? (FastPassStandardV2) mC.U0(fastPassStandardV2) : null;
            Ia.b.a(mC, (Throwable) null);
            return fastPassStandardV3;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<FastPassStandardEntitlementInfo> t(List<? extends FastPassStandardEntitlementV2> entitlements, EnumC0719l facilityCategory) {
        Date dateZ9;
        kotlin.jvm.internal.t.f(entitlements, "entitlements");
        kotlin.jvm.internal.t.f(facilityCategory, "facilityCategory");
        if (entitlements.isEmpty()) {
            return kotlin.collections.q.k();
        }
        ArrayList arrayList = new ArrayList();
        Date date = new Date();
        M mC = z0.a.c();
        try {
            Iterator<T> it = entitlements.iterator();
            while (true) {
                Date dateZ10 = null;
                if (!it.hasNext()) {
                    G g = G.a;
                    Ia.b.a(mC, (Throwable) null);
                    return arrayList;
                }
                FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) it.next();
                SbpAttractionSelectionTime sbpAttractionSelectionTimeU = facilityCategory != EnumC0719l.ATTRACTION ? null : u(mC, fastPassStandardEntitlementV2.getTicketNo(), date);
                FastPassStandardEntitlementInfo.Companion aVar = FastPassStandardEntitlementInfo.INSTANCE;
                boolean zZm = fastPassStandardEntitlementV2.Zm();
                if (sbpAttractionSelectionTimeU != null && (dateZ9 = sbpAttractionSelectionTimeU.z9()) != null && dateZ9.after(date)) {
                    dateZ10 = sbpAttractionSelectionTimeU.z9();
                }
                arrayList.add(aVar.a(fastPassStandardEntitlementV2, zZm, dateZ10));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Date> v() {
        Date dateB = jp.tokyodisneyresort.portalapp.utils.p.b();
        ArrayList arrayList = new ArrayList();
        M mC = z0.a.c();
        try {
            List<FastPassStandardV2> listW0 = mC.W0(mC.x1(FastPassStandardV2.class).z("endDateTime", jp.tokyodisneyresort.portalapp.utils.p.b()).w());
            Ia.b.a(mC, (Throwable) null);
            kotlin.jvm.internal.t.e(listW0, "use(...)");
            ArrayList arrayList2 = new ArrayList();
            for (FastPassStandardV2 fastPassStandardV2 : listW0) {
                kotlin.collections.q.B(arrayList2, ya.p.h(fastPassStandardV2.O8(), fastPassStandardV2.ge()));
            }
            kotlin.collections.q.B(arrayList, arrayList2);
            M mC2 = z0.a.c();
            try {
                List<PremierAccessContentV3> listW1 = mC2.W0(mC2.x1(PremierAccessContentV3.class).z("endDateTime", jp.tokyodisneyresort.portalapp.utils.p.b()).w());
                Ia.b.a(mC2, (Throwable) null);
                kotlin.jvm.internal.t.e(listW1, "use(...)");
                ArrayList arrayList3 = new ArrayList();
                for (PremierAccessContentV3 premierAccessContentV3 : listW1) {
                    kotlin.collections.q.B(arrayList3, ya.p.h(premierAccessContentV3.O8(), premierAccessContentV3.ge()));
                }
                kotlin.collections.q.B(arrayList, arrayList3);
                List<FastPassNonStandardV3> listW = w();
                ArrayList arrayList4 = new ArrayList();
                for (FastPassNonStandardV3 fastPassNonStandardV3 : listW) {
                    kotlin.collections.q.B(arrayList4, ya.p.h(fastPassNonStandardV3.O8(), fastPassNonStandardV3.ge()));
                }
                kotlin.collections.q.B(arrayList, arrayList4);
                List listB0 = kotlin.collections.q.b0(arrayList);
                ArrayList arrayList5 = new ArrayList();
                for (Object obj : listB0) {
                    if (((Date) obj).compareTo(dateB) >= 0) {
                        arrayList5.add(obj);
                    }
                }
                return arrayList5;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(mC2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Ia.b.a(mC, th3);
                throw th4;
            }
        }
    }

    public final List<FastPassNonStandardV3> w() {
        kotlin.collections.q.k();
        M mC = z0.a.c();
        try {
            List<FastPassNonStandardV3> listW0 = mC.W0(mC.x1(FastPassNonStandardV3.class).B("fastPassNonStandardTypeValue", new String[]{"DAS", "RDS", "LRT", "RECOVERY_FASTPASS", "RECOVERY_PRIORITY_PASS", "RECOVERY_STANDBY_PASS", "ENTRY_REQUEST"}).w());
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime] */
    /* JADX WARN: Type inference failed for: r6v0, types: [jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime] */
    public final List<FastPassTicket> x(List<? extends TicketGroupTicketV3> tickets, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type) {
        kotlin.jvm.internal.t.f(tickets, "tickets");
        kotlin.jvm.internal.t.f(type, "type");
        if (tickets.isEmpty()) {
            return kotlin.collections.q.k();
        }
        ArrayList arrayList = new ArrayList();
        M mC = z0.a.c();
        try {
            Iterator it = tickets.iterator();
            while (true) {
                if (!it.hasNext()) {
                    G g = G.a;
                    Ia.b.a(mC, (Throwable) null);
                    return arrayList;
                }
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) it.next();
                int i = a.a[type.ordinal()];
                if (i == 1) {
                    RealmQuery realmQueryX1 = mC.x1(SbpAttractionSelectionTime.class);
                    TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
                    SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) realmQueryX1.t("ticketNo", ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null).x();
                    arrayList.add(new FastPassTicket(ticketGroupTicketV3, sbpAttractionSelectionTime != null ? (SbpAttractionSelectionTime) mC.U0(sbpAttractionSelectionTime) : null, null, 4, null));
                } else if (i == 2 || i == 3) {
                    RealmQuery realmQueryX2 = mC.x1(StandbyPassSelectionTime.class);
                    TicketInfoV7 ticketInfoV7Bn2 = ticketGroupTicketV3.bn();
                    StandbyPassSelectionTime standbyPassSelectionTime = (StandbyPassSelectionTime) realmQueryX2.t("ticketNo", ticketInfoV7Bn2 != null ? ticketInfoV7Bn2.eh() : null).x();
                    arrayList.add(new FastPassTicket(ticketGroupTicketV3, null, standbyPassSelectionTime != null ? (StandbyPassSelectionTime) mC.U0(standbyPassSelectionTime) : null, 2, null));
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<FastPassStandardV2> y() {
        return r(new Date());
    }

    public final FastPassEntitlementResponseV6 z() throws ServerErrorException {
        FastPassEntitlementResponseV6 fastPassEntitlementResponseV6 = (FastPassEntitlementResponseV6) this.ctokenFastPassService.requestEntitlements().execute().body();
        if (fastPassEntitlementResponseV6 != null) {
            return fastPassEntitlementResponseV6;
        }
        throw new ServerErrorException();
    }
}
