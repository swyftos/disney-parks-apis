package R7;

import A7.FastPassUpdateReasonRequest;
import A7.SbpAttractionCancelEntitlementRequest;
import A7.SbpAttractionFacilityRequest;
import A7.SbpAttractionOfferRequestV2;
import A7.SbpAttractionSelectionTimeRequest;
import A7.StandbyPassAvailableFacilityRequest;
import A7.StandbyPassCancelEntitlementRequest;
import A7.StandbyPassOfferRequest;
import A7.StandbyPassSelectionTimeRequest;
import D7.SbpAttractionFacilityResponseV2;
import D7.StandbyPassHourlyAndSlotsAvailabilityResponse;
import L7.C0;
import L7.EnumC1451l;
import L7.EnumC1456p;
import L7.N;
import L7.SbpAttractionCancelEntitlement;
import io.realm.C3483f0;
import io.realm.M;
import io.realm.RealmQuery;
import io.realm.W;
import java.io.IOException;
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
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5737p;
import p337za.G;
import retrofit2.Response;

/* JADX INFO: compiled from: FastPassLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0014¢\u0006\u0004\b'\u0010(J\u001b\u0010*\u001a\b\u0012\u0004\u0012\u00020&0\u00142\u0006\u0010)\u001a\u00020\u000e¢\u0006\u0004\b*\u0010+J\u0013\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\u0004\b,\u0010(J\u001d\u0010.\u001a\u0004\u0018\u00010&2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\u0004\u0018\u00010\f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014¢\u0006\u0004\b0\u00101J\u001b\u00104\u001a\u00020#2\f\u00103\u001a\b\u0012\u0004\u0012\u0002020\u0014¢\u0006\u0004\b4\u00105J)\u00109\u001a\b\u0012\u0004\u0012\u0002080\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u00107\u001a\u000206¢\u0006\u0004\b9\u0010:J)\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00142\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b>\u0010?J!\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u00142\f\u0010<\u001a\b\u0012\u0004\u0012\u00020@0\u0014¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u001c¢\u0006\u0004\bD\u0010EJ\u0013\u0010F\u001a\b\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\u0004\bF\u0010(J\u0013\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014¢\u0006\u0004\bG\u0010(J+\u0010L\u001a\u00020K2\u0006\u0010I\u001a\u00020H2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014¢\u0006\u0004\bL\u0010MJ/\u0010R\u001a\u00020Q2\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010P\u001a\u00020O2\b\u0010)\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bR\u0010SJE\u0010X\u001a\u00020W2\u0006\u0010N\u001a\u00020\u001a2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u000e2\b\u0010V\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bX\u0010YJ9\u0010]\u001a&\u0012\f\u0012\n \\*\u0004\u0018\u00010[0[ \\*\u0012\u0012\f\u0012\n \\*\u0004\u0018\u00010[0[\u0018\u00010Z0Z2\u0006\u0010V\u001a\u00020\u001a¢\u0006\u0004\b]\u0010^J\u001d\u0010`\u001a\u0004\u0018\u00010_2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b`\u0010aJ\u001d\u0010b\u001a\u0004\u0018\u00010_2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014¢\u0006\u0004\bb\u0010aJ\u001b\u0010d\u001a\u00020#2\f\u00103\u001a\b\u0012\u0004\u0012\u00020c0\u0014¢\u0006\u0004\bd\u00105J\u001b\u0010e\u001a\u00020#2\f\u00103\u001a\b\u0012\u0004\u0012\u00020c0\u0014¢\u0006\u0004\be\u00105J%\u0010g\u001a\u0004\u0018\u00010f2\u0006\u0010I\u001a\u00020H2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014¢\u0006\u0004\bg\u0010hJ=\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020\u001a2\u0006\u0010i\u001a\u00020\u001a2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\u0006\u0010N\u001a\u00020\u001a¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u0004\u0018\u00010m2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010m¢\u0006\u0004\bp\u0010qJ9\u0010r\u001a&\u0012\f\u0012\n \\*\u0004\u0018\u00010[0[ \\*\u0012\u0012\f\u0012\n \\*\u0004\u0018\u00010[0[\u0018\u00010Z0Z2\u0006\u0010V\u001a\u00020\u001a¢\u0006\u0004\br\u0010^J\u001b\u0010t\u001a\u00020#2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020;0\u0014¢\u0006\u0004\bt\u00105J\u001d\u0010w\u001a\u0004\u0018\u00010v2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014¢\u0006\u0004\bw\u0010xJ+\u0010{\u001a\u00020#2\u000e\u0010z\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010y2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014¢\u0006\u0004\b{\u0010|R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0085\u0001"}, d2 = {"LR7/l;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService;", "ctokenFastPassService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService;", "ctokenStandbyPassService", "Ljp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService;", "standbyPassAttractionService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService;", "ctokenStandbyPassAttractionService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService;Ljp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "fastPassNonStandard", "Ljava/util/Date;", "today", "w", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;Ljava/util/Date;)Ljava/util/Date;", "LL7/l;", "facilityCategory", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassSelectionTimeResponse;", "K", "(LL7/l;Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassSelectionTimeResponse;", "", "offerId", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3;", "I", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "A", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "response", "Lza/G;", "P", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "z", "()Ljava/util/List;", "targetDate", "r", "(Ljava/util/Date;)Ljava/util/List;", "o", "entitlementIds", "s", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "p", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassSelectionTime;", "selectionTimeList", "T", "(Ljava/util/List;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "LR7/r;", "y", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "entitlements", "LR7/p;", "t", "(Ljava/util/List;LL7/l;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "LR7/n;", "q", "(Ljava/util/List;)Ljava/util/List;", "L", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3;)V", "x", "v", "LL7/N;", "parkType", "encryptTicketNoList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassAvailableFacilityResponse;", "G", "(LL7/N;LL7/l;Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassAvailableFacilityResponse;", "facilityCode", "", "partySize", "LD7/K;", "H", "(Ljava/lang/String;ILjava/util/Date;LL7/l;)LD7/K;", "targetStartDate", "targetEndDate", "requestId", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse;", "J", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;LL7/l;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse;", "Lretrofit2/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "l", "(Ljava/lang/String;)Lretrofit2/Response;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionSelectionTimeResponse;", "E", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionSelectionTimeResponse;", "F", "Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "R", "W", "LD7/J;", "C", "(LL7/N;Ljava/util/List;)LD7/J;", "targetDateTime", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse;", "D", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionBookOfferResponse;", "B", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionBookOfferResponse;", "N", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionBookOfferResponse;)V", "i", "cancelEntitlementList", "j", "entitlementIdList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassUpdateReasonResponse;", "V", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassUpdateReasonResponse;", "Lio/realm/W;", "fastPassNonStandardList", "m", "(Lio/realm/W;Ljava/util/List;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService;", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CtokenFastPassService ctokenFastPassService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CtokenStandbyPassService ctokenStandbyPassService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final StandbyPassAttractionService standbyPassAttractionService;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final CtokenStandbyPassAttractionService ctokenStandbyPassAttractionService;

    /* JADX INFO: compiled from: FastPassLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f10583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f10584c;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44176j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44175i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10582a = iArr;
            int[] iArr2 = new int[EnumC1456p.values().length];
            try {
                iArr2[EnumC1456p.FUTURE_FASTPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC1456p.FUTURE_PREMIER_ACCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC1456p.FUTURE_PREMIER_ACCESS_AND_REFUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC1456p.REFUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC1456p.REFUND_ENTERTAINMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC1456p.REFUND_DECIDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            f10583b = iArr2;
            int[] iArr3 = new int[C0.values().length];
            try {
                iArr3[C0.SBP_ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[C0.SBP_SHOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[C0.SBP_RESTAURANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            f10584c = iArr3;
        }
    }

    @p139k7.a
    public l(CtokenFastPassService ctokenFastPassService, CtokenStandbyPassService ctokenStandbyPassService, StandbyPassAttractionService standbyPassAttractionService, CtokenStandbyPassAttractionService ctokenStandbyPassAttractionService) {
        C4448t.f(ctokenFastPassService, "ctokenFastPassService");
        C4448t.f(ctokenStandbyPassService, "ctokenStandbyPassService");
        C4448t.f(standbyPassAttractionService, "standbyPassAttractionService");
        C4448t.f(ctokenStandbyPassAttractionService, "ctokenStandbyPassAttractionService");
        this.ctokenFastPassService = ctokenFastPassService;
        this.ctokenStandbyPassService = ctokenStandbyPassService;
        this.standbyPassAttractionService = standbyPassAttractionService;
        this.ctokenStandbyPassAttractionService = ctokenStandbyPassAttractionService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(StandbyPassBookResponseV3 standbyPassBookResponseV3, M m10) {
        m10.r1(standbyPassBookResponseV3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(SbpAttractionBookOfferResponse sbpAttractionBookOfferResponse, M m10) {
        m10.r1(sbpAttractionBookOfferResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(M m10, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, M m11) {
        C3483f0 c3483f0W = m10.x1(FastPassStandardV2.class).w();
        C4448t.c(c3483f0W);
        Iterator<E> it = c3483f0W.iterator();
        while (it.hasNext()) {
            ((FastPassStandardV2) it.next()).Hn().n();
        }
        c3483f0W.a();
        C3483f0<FastPassNonStandardV3> c3483f0W2 = m10.x1(FastPassNonStandardV3.class).w();
        C4448t.c(c3483f0W2);
        for (FastPassNonStandardV3 fastPassNonStandardV3 : c3483f0W2) {
            fastPassNonStandardV3.In().n();
            fastPassNonStandardV3.Fn().n();
            Iterator<FastPassNonStandardAvailableFacility> it2 = fastPassNonStandardV3.Gn().iterator();
            while (it2.hasNext()) {
                it2.next().mn().n();
            }
            fastPassNonStandardV3.Gn().n();
        }
        c3483f0W2.a();
        C3483f0<PremierAccessContentV3> c3483f0W3 = m10.x1(PremierAccessContentV3.class).w();
        C4448t.c(c3483f0W3);
        for (PremierAccessContentV3 premierAccessContentV3 : c3483f0W3) {
            premierAccessContentV3.In().n();
            PremierAccessAvailableFacility premierAccessAvailableFacilityGn = premierAccessContentV3.Gn();
            if (premierAccessAvailableFacilityGn != null) {
                premierAccessAvailableFacilityGn.zn();
            }
        }
        c3483f0W3.a();
        m10.x1(PremierAccessSelectionTime.class).w().a();
        m10.x1(PriorityPassSelectionTime.class).w().a();
        m10.x1(SbpAttractionSelectionTime.class).w().a();
        m10.x1(FastPassEntitlementResponseV6.class).w().a();
        m10.r1(fastPassEntitlementResponseV6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(List list, M m10) {
        m10.x1(SbpAttractionSelectionTime.class).w().a();
        m10.u1(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(List list, M m10) {
        m10.x1(StandbyPassSelectionTime.class).w().a();
        m10.s1(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(List list, M m10, M m11) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) it.next();
            SbpAttractionSelectionTime sbpAttractionSelectionTime2 = (SbpAttractionSelectionTime) m10.x1(SbpAttractionSelectionTime.class).t("ticketNo", sbpAttractionSelectionTime.zh()).x();
            if (sbpAttractionSelectionTime2 == null) {
                sbpAttractionSelectionTime2 = (SbpAttractionSelectionTime) m10.g1(SbpAttractionSelectionTime.class);
            }
            sbpAttractionSelectionTime2.Kn(sbpAttractionSelectionTime.Fn());
            sbpAttractionSelectionTime2.Mn(sbpAttractionSelectionTime.Hn());
            sbpAttractionSelectionTime2.On(sbpAttractionSelectionTime.zh());
            sbpAttractionSelectionTime2.Jn(sbpAttractionSelectionTime.G9());
            sbpAttractionSelectionTime2.Ln(sbpAttractionSelectionTime.In());
            sbpAttractionSelectionTime2.Nn(sbpAttractionSelectionTime.In());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(FastPassStandardV2 fastPassStandardV2, List list, M m10) {
        Collection collectionK;
        W<FastPassStandardEntitlementV2> wHn;
        W<FastPassStandardEntitlementV2> wHn2;
        if (fastPassStandardV2 != null && (wHn2 = fastPassStandardV2.Hn()) != null && wHn2.size() == list.size()) {
            fastPassStandardV2.zn();
            return;
        }
        if (fastPassStandardV2 == null || (wHn = fastPassStandardV2.Hn()) == null) {
            collectionK = C4423q.k();
        } else {
            collectionK = new ArrayList();
            for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : wHn) {
                if (list.contains(fastPassStandardEntitlementV2)) {
                    collectionK.add(fastPassStandardEntitlementV2);
                }
            }
        }
        Iterator it = collectionK.iterator();
        while (it.hasNext()) {
            ((FastPassStandardEntitlementV2) it.next()).zn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(FastPassNonStandardV3 fastPassNonStandardV3, W w10, M m10) {
        if (fastPassNonStandardV3 != null) {
            fastPassNonStandardV3.In().n();
            fastPassNonStandardV3.Fn().n();
            Iterator<FastPassNonStandardAvailableFacility> it = fastPassNonStandardV3.Gn().iterator();
            while (it.hasNext()) {
                it.next().mn().n();
            }
            fastPassNonStandardV3.Gn().n();
            fastPassNonStandardV3.zn();
        }
        if (w10 != null) {
            Iterator<E> it2 = w10.iterator();
            while (it2.hasNext()) {
                m10.r1((FastPassNonStandardV3) it2.next());
            }
        }
    }

    private static final SbpAttractionSelectionTime u(M m10, String str, Date date) {
        SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) m10.x1(SbpAttractionSelectionTime.class).t("ticketNo", str).z("nextSelectionTime", date).x();
        if (sbpAttractionSelectionTime != null) {
            return (SbpAttractionSelectionTime) m10.N0(sbpAttractionSelectionTime);
        }
        return null;
    }

    private final Date w(FastPassNonStandardV3 fastPassNonStandard, Date today) {
        EnumC1456p enumC1456pOn = fastPassNonStandard.On();
        switch (enumC1456pOn == null ? -1 : a.f10583b[enumC1456pOn.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if (fastPassNonStandard.ue().after(today) || C5737p.l(fastPassNonStandard.ue(), today)) {
                    return today;
                }
                return null;
            default:
                return C5737p.j(fastPassNonStandard.S8());
        }
    }

    public final FastPassEntitlementResponseV6 A() throws ServerErrorException {
        FastPassEntitlementResponseV6 fastPassEntitlementResponseV6Body = this.ctokenFastPassService.requestEntitlements().execute().body();
        if (fastPassEntitlementResponseV6Body != null) {
            return fastPassEntitlementResponseV6Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final SbpAttractionBookOfferResponse B(String offerId) {
        C4448t.f(offerId, "offerId");
        return this.ctokenStandbyPassAttractionService.requestStandbyPassAttractionBookOffer(offerId).execute().body();
    }

    public final SbpAttractionFacilityResponseV2 C(N parkType, List<String> encryptTicketNoList) {
        C4448t.f(parkType, "parkType");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        return this.ctokenStandbyPassAttractionService.requestStandbyPassAttractionFacilities(parkType, new SbpAttractionFacilityRequest(encryptTicketNoList)).execute().body();
    }

    public final SbpAttractionOffersResponse D(String offerId, String requestId, String targetDateTime, List<String> encryptTicketNoList, String facilityCode) {
        C4448t.f(offerId, "offerId");
        C4448t.f(requestId, "requestId");
        C4448t.f(targetDateTime, "targetDateTime");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        C4448t.f(facilityCode, "facilityCode");
        return this.ctokenStandbyPassAttractionService.requestStandbyPassAttractionOffer(new SbpAttractionOfferRequestV2(offerId, requestId, targetDateTime, encryptTicketNoList, facilityCode)).execute().body();
    }

    public final SbpAttractionSelectionTimeResponse E(List<? extends TicketGroupTicketV3> tickets) {
        C4448t.f(tickets, "tickets");
        if ((!tickets.isEmpty() ? tickets : null) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Fn());
        }
        return F(arrayList);
    }

    public final SbpAttractionSelectionTimeResponse F(List<String> encryptTicketNoList) {
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        if (encryptTicketNoList.isEmpty()) {
            encryptTicketNoList = null;
        }
        if (encryptTicketNoList != null) {
            return this.standbyPassAttractionService.requestStandbyPassAttractionSelection(new SbpAttractionSelectionTimeRequest(encryptTicketNoList)).execute().body();
        }
        return null;
    }

    public final StandbyPassAvailableFacilityResponse G(N parkType, EnumC1451l facilityCategory, List<String> encryptTicketNoList) throws ServerErrorException {
        C4448t.f(parkType, "parkType");
        C4448t.f(facilityCategory, "facilityCategory");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        StandbyPassAvailableFacilityResponse standbyPassAvailableFacilityResponseBody = this.ctokenStandbyPassService.requestStandbyPassFacilities(parkType, facilityCategory, new StandbyPassAvailableFacilityRequest(encryptTicketNoList)).execute().body();
        if (standbyPassAvailableFacilityResponseBody != null) {
            return standbyPassAvailableFacilityResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final StandbyPassHourlyAndSlotsAvailabilityResponse H(String facilityCode, int partySize, Date targetDate, EnumC1451l facilityCategory) throws ServerErrorException {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(facilityCategory, "facilityCategory");
        StandbyPassHourlyAndSlotsAvailabilityResponse kBody = this.ctokenStandbyPassService.requestStandbyPassAvailableTimeAndOffer(facilityCode, partySize, targetDate, facilityCategory).execute().body();
        if (kBody != null) {
            return kBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final StandbyPassBookResponseV3 I(String offerId) throws ServerErrorException {
        C4448t.f(offerId, "offerId");
        StandbyPassBookResponseV3 standbyPassBookResponseV3Body = this.ctokenStandbyPassService.requestFastPassBookOffer(offerId).execute().body();
        if (standbyPassBookResponseV3Body != null) {
            return standbyPassBookResponseV3Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final StandbyPassOfferResponse J(String facilityCode, List<? extends TicketGroupTicketV3> tickets, Date targetStartDate, Date targetEndDate, String requestId, EnumC1451l facilityCategory) throws ServerErrorException {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(tickets, "tickets");
        C4448t.f(targetStartDate, "targetStartDate");
        C4448t.f(targetEndDate, "targetEndDate");
        C4448t.f(facilityCategory, "facilityCategory");
        ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Fn());
        }
        StandbyPassOfferResponse standbyPassOfferResponseBody = this.ctokenStandbyPassService.requestStandbyPassOffer(facilityCategory, new StandbyPassOfferRequest(facilityCode, arrayList, targetStartDate, targetEndDate)).execute().body();
        if (standbyPassOfferResponseBody != null) {
            return standbyPassOfferResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final StandbyPassSelectionTimeResponse K(EnumC1451l facilityCategory, List<? extends TicketGroupTicketV3> tickets) {
        C4448t.f(tickets, "tickets");
        if (facilityCategory == null || tickets.isEmpty()) {
            return null;
        }
        CtokenStandbyPassService ctokenStandbyPassService = this.ctokenStandbyPassService;
        ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Fn());
        }
        return ctokenStandbyPassService.requestStandbyPassSelection(facilityCategory, new StandbyPassSelectionTimeRequest(arrayList)).execute().body();
    }

    public final void L(final StandbyPassBookResponseV3 response) throws IOException {
        C4448t.f(response, "response");
        M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: R7.h
                @Override // io.realm.M.a
                public final void a(M m10) {
                    l.M(response, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void N(final SbpAttractionBookOfferResponse response) throws IOException {
        if (response == null) {
            return;
        }
        M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: R7.g
                @Override // io.realm.M.a
                public final void a(M m10) {
                    l.O(response, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void P(final FastPassEntitlementResponseV6 response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: R7.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    l.Q(mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
            W8.a.f12775a.b(new X8.l(response));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void R(final List<? extends SbpAttractionSelectionTime> selectionTimeList) throws IOException {
        C4448t.f(selectionTimeList, "selectionTimeList");
        M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: R7.j
                @Override // io.realm.M.a
                public final void a(M m10) {
                    l.S(selectionTimeList, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void T(final List<? extends StandbyPassSelectionTime> selectionTimeList) throws IOException {
        C4448t.f(selectionTimeList, "selectionTimeList");
        M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: R7.k
                @Override // io.realm.M.a
                public final void a(M m10) {
                    l.U(selectionTimeList, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final FastPassUpdateReasonResponse V(List<String> entitlementIdList) throws ServerErrorException {
        C4448t.f(entitlementIdList, "entitlementIdList");
        FastPassUpdateReasonResponse fastPassUpdateReasonResponseBody = this.ctokenFastPassService.updateReason(new FastPassUpdateReasonRequest(entitlementIdList)).execute().body();
        if (fastPassUpdateReasonResponseBody != null) {
            return fastPassUpdateReasonResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void W(final List<? extends SbpAttractionSelectionTime> selectionTimeList) throws IOException {
        C4448t.f(selectionTimeList, "selectionTimeList");
        if (selectionTimeList.isEmpty()) {
            return;
        }
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: R7.e
                @Override // io.realm.M.a
                public final void a(M m10) {
                    l.X(selectionTimeList, mC, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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
        C4448t.f(requestId, "requestId");
        return this.ctokenStandbyPassAttractionService.cancelStandbyPassAttractionOffer(requestId).execute();
    }

    public final void j(final List<? extends FastPassStandardEntitlementV2> cancelEntitlementList) throws IOException {
        C4448t.f(cancelEntitlementList, "cancelEntitlementList");
        M mC = B0.f46809a.c();
        try {
            RealmQuery realmQueryX1 = mC.x1(FastPassStandardV2.class);
            ArrayList arrayList = new ArrayList(C4423q.v(cancelEntitlementList, 10));
            Iterator<T> it = cancelEntitlementList.iterator();
            while (it.hasNext()) {
                arrayList.add(((FastPassStandardEntitlementV2) it.next()).getEntitlementId());
            }
            final FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) realmQueryX1.B("entitlements.entitlementId", (String[]) arrayList.toArray(new String[0])).x();
            C0 c0Kn = fastPassStandardV2 != null ? fastPassStandardV2.Kn() : null;
            int i10 = c0Kn == null ? -1 : a.f10584c[c0Kn.ordinal()];
            if (i10 == 1) {
                ArrayList arrayList2 = new ArrayList(C4423q.v(cancelEntitlementList, 10));
                for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : cancelEntitlementList) {
                    arrayList2.add(new SbpAttractionCancelEntitlement(fastPassStandardEntitlementV2.getTicketNo(), fastPassStandardEntitlementV2.getEntitlementId()));
                }
                this.ctokenStandbyPassAttractionService.cancelStandbyPassAttractionEntitlements(new SbpAttractionCancelEntitlementRequest(arrayList2)).execute();
            } else if (i10 == 2 || i10 == 3) {
                ArrayList arrayList3 = new ArrayList(C4423q.v(cancelEntitlementList, 10));
                for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV3 : cancelEntitlementList) {
                    arrayList3.add(new StandbyPassCancelEntitlement(fastPassStandardEntitlementV3.getTicketNo(), fastPassStandardEntitlementV3.getEntitlementId()));
                }
                this.ctokenStandbyPassService.cancelEntitlements(new StandbyPassCancelEntitlementRequest(arrayList3)).execute();
            } else {
                G g10 = G.f62060a;
            }
            mC.k1(new M.a() { // from class: R7.f
                @Override // io.realm.M.a
                public final void a(M m10) {
                    l.k(fastPassStandardV2, cancelEntitlementList, m10);
                }
            });
            G g11 = G.f62060a;
            Ia.b.a(mC, null);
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
        C4448t.f(requestId, "requestId");
        return this.ctokenStandbyPassService.cancelStandbyPassOffer(requestId).execute();
    }

    public final void m(final W<FastPassNonStandardV3> fastPassNonStandardList, List<String> entitlementIdList) throws IOException {
        C4448t.f(entitlementIdList, "entitlementIdList");
        M mC = B0.f46809a.c();
        try {
            final FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) mC.x1(FastPassNonStandardV3.class).B("entitlements.entitlementId", (String[]) entitlementIdList.toArray(new String[0])).x();
            mC.k1(new M.a() { // from class: R7.i
                @Override // io.realm.M.a
                public final void a(M m10) {
                    l.n(fastPassNonStandardV3, fastPassNonStandardList, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<FastPassNonStandardV3> o() throws IOException {
        C4423q.k();
        M mC = B0.f46809a.c();
        try {
            List<FastPassNonStandardV3> listW0 = mC.W0(mC.x1(FastPassNonStandardV3.class).w());
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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

    public final FastPassNonStandardV3 p(List<String> entitlementIds) throws IOException {
        C4448t.f(entitlementIds, "entitlementIds");
        M mC = B0.f46809a.c();
        try {
            FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) mC.x1(FastPassNonStandardV3.class).B("entitlements.entitlementId", (String[]) entitlementIds.toArray(new String[0])).x();
            FastPassNonStandardV3 fastPassNonStandardV4 = fastPassNonStandardV3 != null ? (FastPassNonStandardV3) mC.N0(fastPassNonStandardV3) : null;
            Ia.b.a(mC, null);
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

    public final List<FastPassNonStandardEntitlementInfo> q(List<? extends FastPassNonStandardEntitlementV3> entitlements) throws IOException {
        Date dateG9;
        C4448t.f(entitlements, "entitlements");
        if (entitlements.isEmpty()) {
            return C4423q.k();
        }
        ArrayList arrayList = new ArrayList();
        Date date = new Date();
        M mC = B0.f46809a.c();
        try {
            Iterator<T> it = entitlements.iterator();
            while (true) {
                Date dateG10 = null;
                if (!it.hasNext()) {
                    G g10 = G.f62060a;
                    Ia.b.a(mC, null);
                    return arrayList;
                }
                FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) it.next();
                SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) mC.x1(SbpAttractionSelectionTime.class).t("ticketNo", fastPassNonStandardEntitlementV3.getTicketNo()).z("nextSelectionTime", new Date()).x();
                FastPassNonStandardEntitlementInfo.Companion aVar = FastPassNonStandardEntitlementInfo.INSTANCE;
                if (sbpAttractionSelectionTime != null && (dateG9 = sbpAttractionSelectionTime.G9()) != null && dateG9.after(date)) {
                    dateG10 = sbpAttractionSelectionTime.G9();
                }
                arrayList.add(aVar.a(fastPassNonStandardEntitlementV3, false, dateG10));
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

    public final List<FastPassStandardV2> r(Date targetDate) throws IOException {
        C4448t.f(targetDate, "targetDate");
        M mC = B0.f46809a.c();
        try {
            List<FastPassStandardV2> listW0 = mC.W0(mC.x1(FastPassStandardV2.class).I("startDateTime", C5737p.k(targetDate)).z("endDateTime", C5737p.j(targetDate)).w());
            Ia.b.a(mC, null);
            C4448t.e(listW0, "use(...)");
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

    public final FastPassStandardV2 s(List<String> entitlementIds) throws IOException {
        C4448t.f(entitlementIds, "entitlementIds");
        M mC = B0.f46809a.c();
        try {
            FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) mC.x1(FastPassStandardV2.class).B("entitlements.entitlementId", (String[]) entitlementIds.toArray(new String[0])).x();
            FastPassStandardV2 fastPassStandardV3 = fastPassStandardV2 != null ? (FastPassStandardV2) mC.N0(fastPassStandardV2) : null;
            Ia.b.a(mC, null);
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

    public final List<FastPassStandardEntitlementInfo> t(List<? extends FastPassStandardEntitlementV2> entitlements, EnumC1451l facilityCategory) throws IOException {
        Date dateG9;
        C4448t.f(entitlements, "entitlements");
        C4448t.f(facilityCategory, "facilityCategory");
        if (entitlements.isEmpty()) {
            return C4423q.k();
        }
        ArrayList arrayList = new ArrayList();
        Date date = new Date();
        M mC = B0.f46809a.c();
        try {
            Iterator<T> it = entitlements.iterator();
            while (true) {
                Date dateG10 = null;
                if (!it.hasNext()) {
                    G g10 = G.f62060a;
                    Ia.b.a(mC, null);
                    return arrayList;
                }
                FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) it.next();
                SbpAttractionSelectionTime sbpAttractionSelectionTimeU = facilityCategory != EnumC1451l.ATTRACTION ? null : u(mC, fastPassStandardEntitlementV2.getTicketNo(), date);
                FastPassStandardEntitlementInfo.Companion aVar = FastPassStandardEntitlementInfo.INSTANCE;
                boolean zFn = fastPassStandardEntitlementV2.Fn();
                if (sbpAttractionSelectionTimeU != null && (dateG9 = sbpAttractionSelectionTimeU.G9()) != null && dateG9.after(date)) {
                    dateG10 = sbpAttractionSelectionTimeU.G9();
                }
                arrayList.add(aVar.a(fastPassStandardEntitlementV2, zFn, dateG10));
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

    public final List<Date> v() throws IOException {
        Date dateB = jp.tokyodisneyresort.portalapp.utils.r.b();
        ArrayList arrayList = new ArrayList();
        M mC = B0.f46809a.c();
        try {
            List<FastPassStandardV2> listW0 = mC.W0(mC.x1(FastPassStandardV2.class).z("endDateTime", jp.tokyodisneyresort.portalapp.utils.r.b()).w());
            Ia.b.a(mC, null);
            C4448t.e(listW0, "use(...)");
            ArrayList arrayList2 = new ArrayList();
            for (FastPassStandardV2 fastPassStandardV2 : listW0) {
                C4423q.B(arrayList2, C5737p.h(fastPassStandardV2.S8(), fastPassStandardV2.ue()));
            }
            C4423q.B(arrayList, arrayList2);
            M mC2 = B0.f46809a.c();
            try {
                List<PremierAccessContentV3> listW1 = mC2.W0(mC2.x1(PremierAccessContentV3.class).z("endDateTime", jp.tokyodisneyresort.portalapp.utils.r.b()).w());
                Ia.b.a(mC2, null);
                C4448t.e(listW1, "use(...)");
                ArrayList arrayList3 = new ArrayList();
                for (PremierAccessContentV3 premierAccessContentV3 : listW1) {
                    C4423q.B(arrayList3, C5737p.h(premierAccessContentV3.S8(), premierAccessContentV3.ue()));
                }
                C4423q.B(arrayList, arrayList3);
                List<FastPassNonStandardV3> listO = o();
                ArrayList arrayList4 = new ArrayList();
                Iterator<T> it = listO.iterator();
                while (it.hasNext()) {
                    Date dateW = w((FastPassNonStandardV3) it.next(), dateB);
                    if (dateW != null) {
                        arrayList4.add(dateW);
                    }
                }
                C4423q.B(arrayList, arrayList4);
                List listB0 = C4423q.b0(arrayList);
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

    public final List<FastPassNonStandardV3> x() throws IOException {
        C4423q.k();
        M mC = B0.f46809a.c();
        try {
            List<FastPassNonStandardV3> listW0 = mC.W0(mC.x1(FastPassNonStandardV3.class).B("fastPassNonStandardTypeValue", new String[]{"DAS", "RDS", "LRT", "RECOVERY_FASTPASS", "RECOVERY_PRIORITY_PASS", "RECOVERY_STANDBY_PASS", "ENTRY_REQUEST"}).w());
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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
    public final List<FastPassTicket> y(List<? extends TicketGroupTicketV3> tickets, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type) throws IOException {
        C4448t.f(tickets, "tickets");
        C4448t.f(type, "type");
        if (tickets.isEmpty()) {
            return C4423q.k();
        }
        ArrayList arrayList = new ArrayList();
        M mC = B0.f46809a.c();
        try {
            Iterator it = tickets.iterator();
            while (true) {
                if (!it.hasNext()) {
                    G g10 = G.f62060a;
                    Ia.b.a(mC, null);
                    return arrayList;
                }
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) it.next();
                int i10 = a.f10582a[type.ordinal()];
                if (i10 == 1) {
                    RealmQuery realmQueryX1 = mC.x1(SbpAttractionSelectionTime.class);
                    TicketInfoV7 ticketInfoV7Hn = ticketGroupTicketV3.Hn();
                    SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) realmQueryX1.t("ticketNo", ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null).x();
                    arrayList.add(new FastPassTicket(ticketGroupTicketV3, sbpAttractionSelectionTime != null ? (SbpAttractionSelectionTime) mC.N0(sbpAttractionSelectionTime) : null, null, 4, null));
                } else if (i10 == 2 || i10 == 3) {
                    RealmQuery realmQueryX2 = mC.x1(StandbyPassSelectionTime.class);
                    TicketInfoV7 ticketInfoV7Hn2 = ticketGroupTicketV3.Hn();
                    StandbyPassSelectionTime standbyPassSelectionTime = (StandbyPassSelectionTime) realmQueryX2.t("ticketNo", ticketInfoV7Hn2 != null ? ticketInfoV7Hn2.zh() : null).x();
                    arrayList.add(new FastPassTicket(ticketGroupTicketV3, null, standbyPassSelectionTime != null ? (StandbyPassSelectionTime) mC.N0(standbyPassSelectionTime) : null, 2, null));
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

    public final List<FastPassStandardV2> z() {
        return r(new Date());
    }
}
