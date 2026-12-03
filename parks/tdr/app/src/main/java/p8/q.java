package p8;

import D7.EditTicketNameFormV3;
import D7.GetTicketInfoRequest;
import D7.OpenTicketOrderRequest;
import D7.OpenTicketSearchRequest;
import D7.RegisterTicketGroupRequestV3;
import D7.TicketInfoForm;
import D7.TicketScanRequest;
import D7.UpdateTicketGroupUseDateRequest;
import G7.GetQPlatformLicenseResponse;
import G7.GetTicketInfoResponseV7;
import G7.OpenTicketOrderResponse;
import G7.OpenTicketSearchResponse;
import G7.TicketScanResponseV3;
import O7.EnumC0699b;
import O7.I0;
import O7.J;
import O7.N;
import O7.RegisterTicketGroupV3;
import R7.WinningEntryRequest;
import io.realm.C1508f0;
import io.realm.EnumC1526i0;
import io.realm.EnumC1610u;
import io.realm.M;
import io.realm.W;
import io.realm.Z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenIfNeedTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.TicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.TicketGroupResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.SeatImage;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.UpdateTicketGroupUseDate;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import ya.O0;
import ya.W0;
import ya.e1;
import za.G;
import za.v;

/* JADX INFO: compiled from: TicketLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 ¬\u00012\u00020\u0001:\u0002\u009e\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J/\u0010+\u001a\u00020\u00122\u001e\u0010*\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020#0'0\fH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020(H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020.2\u0006\u0010-\u001a\u00020(H\u0002¢\u0006\u0004\b1\u00100J\u0017\u00102\u001a\u00020.2\u0006\u0010-\u001a\u00020(H\u0002¢\u0006\u0004\b2\u00100J\u001f\u00105\u001a\u00020.2\u0006\u0010-\u001a\u00020(2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\r\u00108\u001a\u000207¢\u0006\u0004\b8\u00109J\u0015\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b=\u0010>J\u001d\u0010D\u001a\u00020C2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bD\u0010EJ\u0015\u0010H\u001a\u00020\u00122\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\u0015\u0010L\u001a\u00020\u00122\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ\u001d\u0010P\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\u001d\u0010S\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\u0017¢\u0006\u0004\bS\u0010TJ\u0015\u0010U\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\bU\u0010VJ\u0015\u0010W\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\bW\u0010XJ\u0013\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00100\f¢\u0006\u0004\bY\u0010\u000fJ\u0017\u0010[\u001a\u0004\u0018\u00010\u00102\u0006\u0010Z\u001a\u00020\u0015¢\u0006\u0004\b[\u0010\\J!\u0010_\u001a\b\u0012\u0004\u0012\u00020^0\f2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0004\b_\u0010`J\u001f\u0010b\u001a\u0004\u0018\u00010^2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010a\u001a\u00020)¢\u0006\u0004\bb\u0010cJ\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\b\b\u0002\u0010d\u001a\u00020#¢\u0006\u0004\be\u0010fJ\u0013\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00150\f¢\u0006\u0004\bg\u0010\u000fJ\u0013\u0010i\u001a\b\u0012\u0004\u0012\u00020h0\f¢\u0006\u0004\bi\u0010\u000fJ5\u0010l\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010j\u001a\u00020#2\u0006\u0010a\u001a\u00020)2\u0006\u0010k\u001a\u00020#2\u0006\u0010-\u001a\u00020(¢\u0006\u0004\bl\u0010mJ;\u0010o\u001a\u00020#2\u0006\u0010j\u001a\u00020#2\u0006\u0010a\u001a\u00020)2\u0006\u0010k\u001a\u00020#2\u0006\u0010-\u001a\u00020(2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00150\f¢\u0006\u0004\bo\u0010pJ#\u0010r\u001a\u00020\u00122\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\br\u0010sJ!\u0010t\u001a\b\u0012\u0004\u0012\u00020^0\f2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00100\f¢\u0006\u0004\bt\u0010`J\u0015\u0010u\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\bu\u0010XJ\u001b\u0010w\u001a\u00020\u00122\f\u0010v\u001a\b\u0012\u0004\u0012\u00020(0\f¢\u0006\u0004\bw\u0010,J\u0015\u0010x\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\bx\u0010\u001eJ%\u0010{\u001a\u00020\u00122\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\b\b\u0002\u0010z\u001a\u00020#¢\u0006\u0004\b{\u0010sJ\u0013\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0004\b|\u0010\u000fJ\u0015\u0010}\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b}\u0010&J\r\u0010~\u001a\u00020\u0012¢\u0006\u0004\b~\u0010\u007fJ\u001d\u0010\u0080\u0001\u001a\u00020\u00122\f\u0010*\u001a\b\u0012\u0004\u0012\u00020^0\f¢\u0006\u0005\b\u0080\u0001\u0010,J\u000f\u0010\u0081\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0081\u0001\u0010\u007fJ\u0012\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001b¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001d\u0010\u0084\u0001\u001a\u00020\u00122\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0005\b\u0084\u0001\u0010,J\u001d\u0010\u0086\u0001\u001a\u00020#2\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u000103¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0011\u0010\u0089\u0001\u001a\u00030\u0088\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J,\u0010\u008d\u0001\u001a\u00020.2\u0006\u0010-\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u0001032\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J%\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u000e\u0010\u0090\u0001\u001a\t\u0012\u0005\u0012\u00030\u008f\u00010\f¢\u0006\u0005\b\u0091\u0001\u0010`J\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0007\u0010\u0092\u0001\u001a\u00020\u0017¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0017\u0010\u0095\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0005\b\u0095\u0001\u0010XJ#\u0010\u0099\u0001\u001a\u00030\u0098\u00012\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J+\u0010\u009c\u0001\u001a\u00030\u009b\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R\u001b\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0010\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u001b\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u0010\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001¨\u0006\u00ad\u0001"}, d2 = {"Lp8/q;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/TicketService;", "ticketService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;", "ctokenTicketService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;", "ctokenIfNeedTicketService", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService;", "authorizationTicketService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/TicketService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2;", "D", "()Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "Lza/G;", "p", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "Ljava/util/Date;", "targetDate", "", "encryptTicketNo", "e0", "(Ljava/util/Date;Ljava/lang/String;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "getEntryRequestOfferHistoriesResponse", "n0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/TicketGroupResponseV3;", "ticketGroupResponse", "p0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/TicketGroupResponseV3;)V", "", "isLoggedIn", "T", "(Z)V", "Lza/v;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "LO7/I0;", "tickets", "r", "(Ljava/util/List;)V", "ticketInfo", "Lp8/s;", "C0", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)Lp8/s;", "D0", "E0", "LO7/N;", "selectedPark", "B0", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;LO7/N;)Lp8/s;", "LG7/f;", "j0", "()LG7/f;", "LD7/j;", "ticketInfoForm", "LG7/g;", "k0", "(LD7/j;)LG7/g;", "LO7/b;", "scene", "LD7/g0;", "ticketScanRequest", "LG7/L;", "t", "(LO7/b;LD7/g0;)LG7/L;", "LD7/W;", "registerTicketGroupRequestV3", "W", "(LD7/W;)V", "LD7/i0;", "updateTicketGroupUseDateRequest", "y0", "(LD7/i0;)V", "LD7/e;", "editTicketNameForm", "x", "(Ljava/lang/String;LD7/e;)V", "ticketName", "v", "(Ljava/lang/String;Ljava/lang/String;)V", "H", "(Ljava/lang/String;)Ljava/lang/String;", "u", "(Ljava/lang/String;)V", "L", "date", "K", "(Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "encryptTicketNos", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "O", "(Ljava/util/List;)Ljava/util/List;", "ownershipType", "J", "(Ljava/lang/String;LO7/I0;)Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "excludeReading", "M", "(Z)Ljava/util/List;", "Q", "LR7/h;", "R", "preDelete", "isOwner", "U", "(Ljava/util/Date;ZLO7/I0;ZLjp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)Z", "targetDateList", "Y", "(ZLO7/I0;ZLjp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;Ljava/util/List;)Z", "ticketGroups", "t0", "(Ljava/util/List;Z)V", "E", "c0", "ticketInfoList", "r0", "l0", "encryptTicketNoList", "checkRelatedTicket", "Z", "I", "v0", "y", "()V", "z0", "u0", "B", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "x0", "parkType", "S", "(LO7/N;)Z", "Lta/m;", "P", "()Lta/m;", "Lta/f;", "scanType", "A0", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;LO7/N;Lta/f;)Lp8/s;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "ticketReservations", "V", "receiptNo", "z", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "g0", "LO7/J;", "openTicketParkType", "LG7/p;", "i0", "(Ljava/lang/String;LO7/J;)LG7/p;", "LG7/o;", "h0", "(Ljava/lang/String;Ljava/util/Date;LO7/J;)LG7/o;", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/TicketService;", "getTicketService", "()Ljp/tokyodisneyresort/portalapp/domain/apis/TicketService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;", "C", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;", "getCtokenIfNeedTicketService", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService;", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TicketService ticketService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CtokenTicketService ctokenTicketService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CtokenIfNeedTicketService ctokenIfNeedTicketService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AuthorizationTicketService authorizationTicketService;

    /* JADX INFO: compiled from: TicketLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[ta.f.values().length];
            try {
                iArr2[ta.f.e.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ta.f.a.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ta.f.g.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((EntryRequestOfferHistoryTicketInfo) t).eh(), ((EntryRequestOfferHistoryTicketInfo) t2).eh());
        }
    }

    @p042o7.a
    public q(TicketService ticketService, CtokenTicketService ctokenTicketService, CtokenIfNeedTicketService ctokenIfNeedTicketService, AuthorizationTicketService authorizationTicketService) {
        t.f(ticketService, "ticketService");
        t.f(ctokenTicketService, "ctokenTicketService");
        t.f(ctokenIfNeedTicketService, "ctokenIfNeedTicketService");
        t.f(authorizationTicketService, "authorizationTicketService");
        this.ticketService = ticketService;
        this.ctokenTicketService = ctokenTicketService;
        this.ctokenIfNeedTicketService = ctokenIfNeedTicketService;
        this.authorizationTicketService = authorizationTicketService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(M m, String str, kotlin.jvm.internal.N n, M m2) {
        TicketReservationV2 ticketReservationV2 = (TicketReservationV2) m.x1(TicketReservationV2.class).t("receiptNo", str).x();
        if (ticketReservationV2 != null) {
            n.a = m.U0(ticketReservationV2);
        }
    }

    private final s B0(TicketInfoV7 ticketInfo, N selectedPark) {
        if (!e1.E(ticketInfo, selectedPark)) {
            return selectedPark == N.TDL ? s.ERROR_NOT_ENTERED_TDL : s.ERROR_NOT_ENTERED_TDS;
        }
        if (ticketInfo.bn()) {
            return e1.s(ticketInfo) ? s.TO_REGISTER_VALIDATE_DAY : s.TO_REGISTER_CURRENT_DAY;
        }
        return s.ERROR_UNAVAILABLE_ALL_NIGHT_DAY;
    }

    private final s C0(TicketInfoV7 ticketInfo) {
        return t.a(ticketInfo.En(), Boolean.TRUE) ? D0(ticketInfo) : E0(ticketInfo);
    }

    private final List<EntryRequestOfferHistoryV2> D() {
        M mC = z0.a.c();
        try {
            List<EntryRequestOfferHistoryV2> listW0 = mC.W0(mC.x1(EntryRequestOfferHistoryV2.class).z("curtainAt", jp.tokyodisneyresort.portalapp.utils.p.b()).w());
            Ia.b.a(mC, (Throwable) null);
            t.e(listW0, "use(...)");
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

    private final s D0(TicketInfoV7 ticketInfo) {
        Boolean boolEn = ticketInfo.en();
        Boolean bool = Boolean.TRUE;
        if (t.a(boolEn, bool)) {
            return s.TO_REGISTER_VALIDATE_DAY;
        }
        if (t.a(ticketInfo.Dn(), bool)) {
            return s.TO_REGISTER_CURRENT_DAY;
        }
        if (ticketInfo.qn().isEmpty()) {
            return s.TO_DATE_SELECT;
        }
        W<SpecifiedUseDate> wQn = ticketInfo.qn();
        if (wQn == null || !wQn.isEmpty()) {
            Iterator<SpecifiedUseDate> it = wQn.iterator();
            while (it.hasNext()) {
                if (it.next().an().before(jp.tokyodisneyresort.portalapp.utils.p.b())) {
                    return s.TO_DATE_SELECT;
                }
            }
        }
        return s.TO_REGISTER_SPECIFIED_USED_DAY;
    }

    private final s E0(TicketInfoV7 ticketInfo) {
        Boolean boolEn = ticketInfo.en();
        Boolean bool = Boolean.TRUE;
        if (t.a(boolEn, bool)) {
            return s.TO_REGISTER_VALIDATE_DAY;
        }
        if (t.a(ticketInfo.Dn(), bool)) {
            return s.TO_REGISTER_CURRENT_DAY;
        }
        if (ticketInfo.qn().isEmpty()) {
            return s.TO_DATE_SELECT;
        }
        W<SpecifiedUseDate> wQn = ticketInfo.qn();
        if (wQn == null || !wQn.isEmpty()) {
            Iterator<SpecifiedUseDate> it = wQn.iterator();
            while (it.hasNext()) {
                if (it.next().an().before(jp.tokyodisneyresort.portalapp.utils.p.b())) {
                    return s.TO_DATE_SELECT;
                }
            }
        }
        return s.TO_REGISTER_SPECIFIED_USED_DAY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String F(TicketGroupTicketV3 ticketGroupTicketV3) {
        return ticketGroupTicketV3.Zm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G(TicketGroupTicketV3 ticketGroupTicketV3) {
        t.c(ticketGroupTicketV3);
        return e1.t(ticketGroupTicketV3);
    }

    public static /* synthetic */ List N(q qVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return qVar.M(z);
    }

    private final void T(boolean isLoggedIn) {
        q qVar;
        Date dateN;
        ArrayList<RegisterTicketGroupV3> arrayList = new ArrayList();
        List<TicketGroupV3> listL = L();
        ArrayList<TicketGroupTicketV3> arrayList2 = new ArrayList();
        for (TicketGroupV3 ticketGroupV3 : listL) {
            W<TicketGroupTicketV3> wAn = ticketGroupV3.an();
            ArrayList arrayList3 = new ArrayList();
            for (TicketGroupTicketV3 ticketGroupTicketV3 : wAn) {
                TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
                if (ticketInfoV7Bn != null ? e1.z(ticketInfoV7Bn, ticketGroupV3.Zm()) : false) {
                    arrayList3.add(ticketGroupTicketV3);
                }
            }
            kotlin.collections.q.B(arrayList2, arrayList3);
        }
        for (TicketGroupTicketV3 ticketGroupTicketV4 : arrayList2) {
            TicketInfoV7 ticketInfoV7Bn2 = ticketGroupTicketV4.bn();
            if (ticketInfoV7Bn2 == null || (dateN = e1.n(ticketInfoV7Bn2)) == null) {
                qVar = this;
            } else {
                qVar = this;
                qVar.U(dateN, true, ticketGroupTicketV4.an(), ticketGroupTicketV4.getOwner(), ticketInfoV7Bn2);
                arrayList.add(new RegisterTicketGroupV3(ticketInfoV7Bn2.fn(), ticketGroupTicketV4.an().getValue(), true, kotlin.collections.q.e(dateN)));
            }
            this = qVar;
        }
        q qVar2 = this;
        if (!isLoggedIn || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = new ArrayList(kotlin.collections.q.v(arrayList, 10));
        for (RegisterTicketGroupV3 registerTicketGroupV3 : arrayList) {
            W w = new W();
            List<Date> listB = registerTicketGroupV3.b();
            ArrayList arrayList5 = new ArrayList(kotlin.collections.q.v(listB, 10));
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                arrayList5.add(new RealmString(jp.tokyodisneyresort.portalapp.utils.M.a((Date) it.next(), "yyyy-MM-dd")));
            }
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                w.add((RealmString) it2.next());
            }
            arrayList4.add(new UpdateTicketGroupUseDate(registerTicketGroupV3.getEncryptTicketNo(), w));
        }
        qVar2.y0(new UpdateTicketGroupUseDateRequest(arrayList4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X(List list, TicketReservationV2 ticketReservationV2) {
        t.f(ticketReservationV2, "it");
        return (O0.U(ticketReservationV2) || O0.T(ticketReservationV2) || list.contains(ticketReservationV2.bn())) ? false : true;
    }

    public static /* synthetic */ void a0(q qVar, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        qVar.Z(list, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(M m, List list, boolean z, M m2) {
        C1508f0<EntryRequestOfferHistoryV2> c1508f0W = m.x1(EntryRequestOfferHistoryV2.class).B("encryptTicketNos.value", (String[]) list.toArray(new String[0])).w();
        t.e(c1508f0W, "findAll(...)");
        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : c1508f0W) {
            W<RealmString> wCn = entryRequestOfferHistoryV2.cn();
            ArrayList arrayList = new ArrayList(kotlin.collections.q.v(wCn, 10));
            Iterator<RealmString> it = wCn.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().Zm());
            }
            C1508f0 c1508f0W2 = m.x1(TicketGroupTicketV3.class).B("encryptTicketNo", (String[]) arrayList.toArray(new String[0])).w();
            t.e(c1508f0W2, "findAll(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : c1508f0W2) {
                if (!list.contains(((TicketGroupTicketV3) obj).Zm())) {
                    arrayList2.add(obj);
                }
            }
            if (!z || arrayList2.isEmpty()) {
                entryRequestOfferHistoryV2.nn().n();
                entryRequestOfferHistoryV2.tn().n();
                entryRequestOfferHistoryV2.cn().n();
                entryRequestOfferHistoryV2.sn().n();
                entryRequestOfferHistoryV2.Tm();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(M m, String str, M m2) {
        C1508f0<TicketGroupV3> c1508f0W = m.x1(TicketGroupV3.class).w();
        t.e(c1508f0W, "findAll(...)");
        for (TicketGroupV3 ticketGroupV3 : c1508f0W) {
            W<TicketGroupTicketV3> wAn = ticketGroupV3.an();
            ArrayList<TicketGroupTicketV3> arrayList = new ArrayList();
            for (TicketGroupTicketV3 ticketGroupTicketV3 : wAn) {
                if (t.a(ticketGroupTicketV3.Zm(), str)) {
                    arrayList.add(ticketGroupTicketV3);
                }
            }
            for (TicketGroupTicketV3 ticketGroupTicketV4 : arrayList) {
                ticketGroupV3.an().remove(ticketGroupTicketV4);
                ticketGroupTicketV4.Tm();
            }
            if (ticketGroupV3.an().isEmpty()) {
                ticketGroupV3.Tm();
            }
        }
    }

    private final void e0(final Date targetDate, final String encryptTicketNo) {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.l
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.f0(mC, targetDate, encryptTicketNo, m);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(M m, Date date, String str, M m2) {
        TicketGroupTicketV3 next;
        TicketGroupV3 ticketGroupV3 = (TicketGroupV3) m.x1(TicketGroupV3.class).v("date", date).x();
        if (ticketGroupV3 != null) {
            Iterator<TicketGroupTicketV3> it = ticketGroupV3.an().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!t.a(next.Zm(), str));
            TicketGroupTicketV3 ticketGroupTicketV3 = next;
            if (ticketGroupTicketV3 != null) {
                ticketGroupV3.an().remove(ticketGroupTicketV3);
            }
            if (ticketGroupV3.an().isEmpty()) {
                ticketGroupV3.Tm();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, M m, M m2) {
        W<SeatImage> w;
        W<EntryRequestSeatTypeInfo> w2;
        Entertainment entertainment;
        ServiceSpot serviceSpotGn;
        Entertainment entertainmentFn;
        W<EntryRequestSeatTypeInfo> wKn;
        W<SeatImage> wJn;
        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : getEntryRequestOfferHistoriesResponseV2.Zm()) {
            EntryRequestOfferHistoryV2 entryRequestOfferHistoryV3 = (EntryRequestOfferHistoryV2) m.x1(EntryRequestOfferHistoryV2.class).s("showId", Long.valueOf(entryRequestOfferHistoryV2.on())).t("stageId", entryRequestOfferHistoryV2.qn()).t("areaId", entryRequestOfferHistoryV2.an()).t("offerId", entryRequestOfferHistoryV2.gn()).x();
            if (entryRequestOfferHistoryV3 == null) {
                entryRequestOfferHistoryV3 = (EntryRequestOfferHistoryV2) m.g1(EntryRequestOfferHistoryV2.class);
            }
            if (entryRequestOfferHistoryV3 != null) {
                entryRequestOfferHistoryV3.nn().n();
                entryRequestOfferHistoryV3.tn().n();
                entryRequestOfferHistoryV3.cn().n();
                entryRequestOfferHistoryV3.sn().n();
                entryRequestOfferHistoryV3.Jn(entryRequestOfferHistoryV2.on());
                entryRequestOfferHistoryV3.Ln(entryRequestOfferHistoryV2.qn());
                entryRequestOfferHistoryV3.vn(entryRequestOfferHistoryV2.an());
                entryRequestOfferHistoryV3.An(entryRequestOfferHistoryV2.gn());
                entryRequestOfferHistoryV3.Cn(entryRequestOfferHistoryV2.K6());
                entryRequestOfferHistoryV3.Mn(entryRequestOfferHistoryV2.rn());
                entryRequestOfferHistoryV3.En(entryRequestOfferHistoryV2.jn());
                entryRequestOfferHistoryV3.Gn(entryRequestOfferHistoryV2.ln());
                List listA1 = m.a1(entryRequestOfferHistoryV2.nn(), new EnumC1610u[0]);
                t.c(listA1);
                RealmString[] realmStringArr = (RealmString[]) listA1.toArray(new RealmString[0]);
                entryRequestOfferHistoryV3.In(new W<>(Arrays.copyOf(realmStringArr, realmStringArr.length)));
                entryRequestOfferHistoryV3.Bn(entryRequestOfferHistoryV2.hn());
                entryRequestOfferHistoryV3.wn(entryRequestOfferHistoryV2.bn());
                List listA2 = m.a1(entryRequestOfferHistoryV2.tn(), new EnumC1610u[0]);
                t.c(listA2);
                RealmString[] realmStringArr2 = (RealmString[]) listA2.toArray(new RealmString[0]);
                entryRequestOfferHistoryV3.On(new W<>(Arrays.copyOf(realmStringArr2, realmStringArr2.length)));
                List listA3 = m.a1(entryRequestOfferHistoryV2.cn(), new EnumC1610u[0]);
                t.c(listA3);
                RealmString[] realmStringArr3 = (RealmString[]) listA3.toArray(new RealmString[0]);
                entryRequestOfferHistoryV3.xn(new W<>(Arrays.copyOf(realmStringArr3, realmStringArr3.length)));
                entryRequestOfferHistoryV3.zn(entryRequestOfferHistoryV2.fn());
                entryRequestOfferHistoryV3.Hn(entryRequestOfferHistoryV2.mn());
                entryRequestOfferHistoryV3.Fn(entryRequestOfferHistoryV2.kn());
                List listA4 = m.a1(entryRequestOfferHistoryV2.sn(), new EnumC1610u[0]);
                t.c(listA4);
                EntryRequestOfferHistoryTicketInfo[] entryRequestOfferHistoryTicketInfoArr = (EntryRequestOfferHistoryTicketInfo[]) listA4.toArray(new EntryRequestOfferHistoryTicketInfo[0]);
                entryRequestOfferHistoryV3.Nn(new W<>(Arrays.copyOf(entryRequestOfferHistoryTicketInfoArr, entryRequestOfferHistoryTicketInfoArr.length)));
                EntryRequestFacilityMaster entryRequestFacilityMasterEn = entryRequestOfferHistoryV3.en();
                if (entryRequestFacilityMasterEn == null) {
                    EntryRequestFacilityMaster entryRequestFacilityMaster = (EntryRequestFacilityMaster) m.x1(EntryRequestFacilityMaster.class).s("showId", Long.valueOf(entryRequestOfferHistoryV2.on())).x();
                    entryRequestFacilityMasterEn = entryRequestFacilityMaster == null ? (EntryRequestFacilityMaster) m.g1(EntryRequestFacilityMaster.class) : entryRequestFacilityMaster;
                }
                entryRequestOfferHistoryV3.yn(entryRequestFacilityMasterEn);
                EntryRequestFacilityMaster entryRequestFacilityMasterEn2 = entryRequestOfferHistoryV3.en();
                if (entryRequestFacilityMasterEn2 != null) {
                    entryRequestFacilityMasterEn2.jn().n();
                    W<EntryRequestSeatTypeInfo> wKn2 = entryRequestFacilityMasterEn2.kn();
                    Iterator<EntryRequestSeatTypeInfo> it = wKn2.iterator();
                    while (it.hasNext()) {
                        it.next().cn().n();
                    }
                    wKn2.n();
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn3 = entryRequestOfferHistoryV2.en();
                    entryRequestFacilityMasterEn2.yn(entryRequestFacilityMasterEn3 != null ? entryRequestFacilityMasterEn3.ln() : 0L);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn4 = entryRequestOfferHistoryV2.en();
                    ServiceSpot serviceSpot = null;
                    entryRequestFacilityMasterEn2.zn(entryRequestFacilityMasterEn4 != null ? entryRequestFacilityMasterEn4.mn() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn5 = entryRequestOfferHistoryV2.en();
                    entryRequestFacilityMasterEn2.un(entryRequestFacilityMasterEn5 != null ? entryRequestFacilityMasterEn5.hn() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn6 = entryRequestOfferHistoryV2.en();
                    if (entryRequestFacilityMasterEn6 == null || (wJn = entryRequestFacilityMasterEn6.jn()) == null) {
                        w = new W<>();
                    } else {
                        List listA5 = m.a1(wJn, new EnumC1610u[0]);
                        t.e(listA5, "copyToRealm(...)");
                        SeatImage[] seatImageArr = (SeatImage[]) listA5.toArray(new SeatImage[0]);
                        w = new W<>(Arrays.copyOf(seatImageArr, seatImageArr.length));
                    }
                    entryRequestFacilityMasterEn2.wn(w);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn7 = entryRequestOfferHistoryV2.en();
                    entryRequestFacilityMasterEn2.rn(entryRequestFacilityMasterEn7 != null ? entryRequestFacilityMasterEn7.Zm() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn8 = entryRequestOfferHistoryV2.en();
                    entryRequestFacilityMasterEn2.vn(entryRequestFacilityMasterEn8 != null ? entryRequestFacilityMasterEn8.in() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn9 = entryRequestOfferHistoryV2.en();
                    if (entryRequestFacilityMasterEn9 == null || (wKn = entryRequestFacilityMasterEn9.kn()) == null) {
                        w2 = new W<>();
                    } else {
                        List listA6 = m.a1(wKn, new EnumC1610u[0]);
                        t.e(listA6, "copyToRealm(...)");
                        EntryRequestSeatTypeInfo[] entryRequestSeatTypeInfoArr = (EntryRequestSeatTypeInfo[]) listA6.toArray(new EntryRequestSeatTypeInfo[0]);
                        w2 = new W<>(Arrays.copyOf(entryRequestSeatTypeInfoArr, entryRequestSeatTypeInfoArr.length));
                    }
                    entryRequestFacilityMasterEn2.xn(w2);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn10 = entryRequestOfferHistoryV2.en();
                    entryRequestFacilityMasterEn2.qn(entryRequestFacilityMasterEn10 != null ? entryRequestFacilityMasterEn10.c4() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn11 = entryRequestOfferHistoryV2.en();
                    entryRequestFacilityMasterEn2.Cn(entryRequestFacilityMasterEn11 != null ? entryRequestFacilityMasterEn11.pn() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn12 = entryRequestOfferHistoryV2.en();
                    entryRequestFacilityMasterEn2.An(entryRequestFacilityMasterEn12 != null ? entryRequestFacilityMasterEn12.nn() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn13 = entryRequestOfferHistoryV2.en();
                    entryRequestFacilityMasterEn2.Bn(entryRequestFacilityMasterEn13 != null ? entryRequestFacilityMasterEn13.on() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn14 = entryRequestOfferHistoryV2.en();
                    if (entryRequestFacilityMasterEn14 == null || (entertainmentFn = entryRequestFacilityMasterEn14.fn()) == null) {
                        entertainment = null;
                    } else {
                        Entertainment entertainment2 = (Entertainment) m.x1(Entertainment.class).s("id", Long.valueOf(entertainmentFn.getId())).x();
                        if (entertainment2 != null) {
                            EntertainmentConditionV7 entertainmentConditionV7An = entertainment2.an();
                            entertainmentFn.sn(entertainmentConditionV7An != null ? (EntertainmentConditionV7) m.U0(entertainmentConditionV7An) : null);
                        }
                        entertainment = (Entertainment) m.b1(entertainmentFn, new EnumC1610u[0]);
                    }
                    entryRequestFacilityMasterEn2.sn(entertainment);
                    EntryRequestFacilityMaster entryRequestFacilityMasterEn15 = entryRequestOfferHistoryV2.en();
                    if (entryRequestFacilityMasterEn15 != null && (serviceSpotGn = entryRequestFacilityMasterEn15.gn()) != null) {
                        serviceSpot = (ServiceSpot) m.b1(serviceSpotGn, new EnumC1610u[0]);
                    }
                    entryRequestFacilityMasterEn2.tn(serviceSpot);
                }
            }
        }
    }

    private final void n0(final GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponse) {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.n
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.o0(mC, getEntryRequestOfferHistoriesResponse, m);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(M m, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, M m2) {
        Entertainment entertainment;
        C1508f0<EntryRequestOfferHistoryV2> c1508f0W = m.x1(EntryRequestOfferHistoryV2.class).w();
        t.c(c1508f0W);
        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : c1508f0W) {
            entryRequestOfferHistoryV2.nn().n();
            entryRequestOfferHistoryV2.tn().n();
            entryRequestOfferHistoryV2.cn().n();
            entryRequestOfferHistoryV2.sn().n();
            EntryRequestFacilityMaster entryRequestFacilityMasterEn = entryRequestOfferHistoryV2.en();
            if (entryRequestFacilityMasterEn != null) {
                entryRequestFacilityMasterEn.jn().n();
                W<EntryRequestSeatTypeInfo> wKn = entryRequestFacilityMasterEn.kn();
                Iterator<EntryRequestSeatTypeInfo> it = wKn.iterator();
                while (it.hasNext()) {
                    it.next().cn().n();
                }
                wKn.n();
                entryRequestFacilityMasterEn.Tm();
            }
        }
        c1508f0W.a();
        W<EntryRequestOfferHistoryV2> wZm = getEntryRequestOfferHistoriesResponseV2.Zm();
        ArrayList arrayList = new ArrayList();
        Iterator<EntryRequestOfferHistoryV2> it2 = wZm.iterator();
        while (it2.hasNext()) {
            EntryRequestFacilityMaster entryRequestFacilityMasterEn2 = it2.next().en();
            if (entryRequestFacilityMasterEn2 != null) {
                arrayList.add(entryRequestFacilityMasterEn2);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Entertainment entertainmentFn = ((EntryRequestFacilityMaster) it3.next()).fn();
            if (entertainmentFn != null && (entertainment = (Entertainment) m.x1(Entertainment.class).s("id", Long.valueOf(entertainmentFn.getId())).x()) != null) {
                Entertainment entertainment2 = (Entertainment) m.U0(entertainment);
                entertainmentFn.sn(entertainment2.an());
                entertainmentFn.tn(entertainment2.nn());
            }
        }
        m.u1(getEntryRequestOfferHistoriesResponseV2.Zm());
    }

    private final void p(final TicketGroupV3 ticketGroup) {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.h
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.q(mC, ticketGroup, m);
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

    private final void p0(final TicketGroupResponseV3 ticketGroupResponse) {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.i
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.q0(ticketGroupResponse, mC, m);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(M m, TicketGroupV3 ticketGroupV3, M m2) {
        W<TicketGroupTicketV3> wAn;
        TicketGroupV3 ticketGroupV4 = (TicketGroupV3) m.x1(TicketGroupV3.class).v("date", ticketGroupV3.Zm()).x();
        if (ticketGroupV4 == null || (wAn = ticketGroupV4.an()) == null) {
            m.r1(ticketGroupV3);
        } else {
            wAn.addAll(ticketGroupV3.an());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(TicketGroupResponseV3 ticketGroupResponseV3, M m, M m2) {
        Object next;
        W<TicketGroupV3> wZm = ticketGroupResponseV3.Zm();
        m.x1(TicketGroupTicketV3.class).w().a();
        m.x1(TicketGroupV3.class).w().a();
        ArrayList arrayList = new ArrayList();
        for (TicketGroupV3 ticketGroupV3 : wZm) {
            if (!ticketGroupV3.an().isEmpty()) {
                arrayList.add(ticketGroupV3);
            }
        }
        m.s1(arrayList);
        C1508f0 c1508f0W = m.x1(TicketInfoV7.class).w();
        C1508f0<TicketGroupTicketV3> c1508f0W2 = m.x1(TicketGroupTicketV3.class).w();
        t.e(c1508f0W2, "findAll(...)");
        for (TicketGroupTicketV3 ticketGroupTicketV3 : c1508f0W2) {
            t.c(c1508f0W);
            Iterator<E> it = c1508f0W.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!t.a(((TicketInfoV7) next).fn(), ticketGroupTicketV3.Zm()));
            ticketGroupTicketV3.dn((TicketInfoV7) next);
        }
    }

    private final void r(final List<? extends v<? extends TicketInfoV7, ? extends I0, Boolean>> tickets) {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.j
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.s(tickets, mC, m);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(List list, M m, M m2) {
        boolean z;
        ArrayList<v> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean z2 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            v vVar = (v) next;
            Integer numBn = ((TicketInfoV7) vVar.f()).Bn();
            if ((numBn != null ? numBn.intValue() : 1) > 1 && ((Boolean) vVar.h()).booleanValue()) {
                z2 = true;
            }
            if (z2) {
                arrayList.add(next);
            }
        }
        for (v vVar2 : arrayList) {
            for (Date date : e1.o((TicketInfoV7) vVar2.f())) {
                TicketGroupV3 ticketGroupV3 = (TicketGroupV3) m.x1(TicketGroupV3.class).v("date", date).x();
                if (ticketGroupV3 == null) {
                    ticketGroupV3 = (TicketGroupV3) m.g1(TicketGroupV3.class);
                    ticketGroupV3.bn(date);
                }
                W<TicketGroupTicketV3> wAn = ticketGroupV3.an();
                if (wAn != null && wAn.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator<TicketGroupTicketV3> it2 = wAn.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (t.a(it2.next().Zm(), ((TicketInfoV7) vVar2.f()).fn())) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    ticketGroupV3.an().add(new TicketGroupTicketV3(((TicketInfoV7) vVar2.f()).fn(), ((I0) vVar2.g()).getValue(), ((Boolean) vVar2.h()).booleanValue(), null, 8, null));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(List list, M m, M m2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TicketInfoV7 ticketInfoV7 = (TicketInfoV7) it.next();
            TicketInfoV7 ticketInfoV8 = (TicketInfoV7) m.x1(TicketInfoV7.class).t("encryptTicketNo", ticketInfoV7.fn()).x();
            if (ticketInfoV8 == null) {
                ticketInfoV8 = (TicketInfoV7) m.g1(TicketInfoV7.class);
            }
            ticketInfoV8.ho(ticketInfoV7.eh());
            ticketInfoV8.On(ticketInfoV7.fn());
            ticketInfoV8.Kn(ticketInfoV7.bn());
            ticketInfoV8.Gn(ticketInfoV7.Dn());
            ticketInfoV8.Sn(ticketInfoV7.En());
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An = ticketInfoV8.An();
            if (ticketUsedStatusResponseV3An != null) {
                ticketUsedStatusResponseV3An.Tm();
            }
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An2 = ticketInfoV7.An();
            ticketInfoV8.po(ticketUsedStatusResponseV3An2 != null ? (TicketUsedStatusResponseV3) m.Z0(ticketUsedStatusResponseV3An2, new EnumC1610u[0]) : null);
            ticketInfoV8.cn().n();
            List listA1 = m.a1(ticketInfoV7.cn(), new EnumC1610u[0]);
            t.c(listA1);
            AvailablePark[] availableParkArr = (AvailablePark[]) listA1.toArray(new AvailablePark[0]);
            ticketInfoV8.Ln(new W<>(Arrays.copyOf(availableParkArr, availableParkArr.length)));
            ticketInfoV8.qn().n();
            List listA2 = m.a1(ticketInfoV7.qn(), new EnumC1610u[0]);
            t.e(listA2, "copyToRealm(...)");
            SpecifiedUseDate[] specifiedUseDateArr = (SpecifiedUseDate[]) listA2.toArray(new SpecifiedUseDate[0]);
            ticketInfoV8.co(new W<>(Arrays.copyOf(specifiedUseDateArr, specifiedUseDateArr.length)));
            ticketInfoV8.go(ticketInfoV7.oe());
            ticketInfoV8.fo(ticketInfoV7.sn());
            ticketInfoV8.eo(ticketInfoV7.rn());
            ticketInfoV8.Hn(ticketInfoV7.Xj());
            ticketInfoV8.qo(ticketInfoV7.Bn());
            ticketInfoV8.Nn(ticketInfoV7.en());
            ticketInfoV8.Jn(ticketInfoV7.an());
            ticketInfoV8.io(ticketInfoV7.tn());
            ticketInfoV8.Wn(ticketInfoV7.ln());
            ticketInfoV8.ko(ticketInfoV7.vn());
            ticketInfoV8.mo(ticketInfoV7.xn());
            ticketInfoV8.oo(ticketInfoV7.zn());
            ticketInfoV8.no(ticketInfoV7.yn());
            ticketInfoV8.Pn(ticketInfoV7.gn());
            ticketInfoV8.ro(ticketInfoV7.Fn());
            ticketInfoV8.ao(ticketInfoV7.on());
            ticketInfoV8.Zn(ticketInfoV7.nn());
            ticketInfoV8.Mn(ticketInfoV7.dn());
            ticketInfoV8.Tn(ticketInfoV7.Gi());
            ticketInfoV8.Xn(ticketInfoV7.H9());
            ticketInfoV8.Yn(ticketInfoV7.mn());
            ticketInfoV8.Vn(ticketInfoV7.kn());
            ticketInfoV8.In(ticketInfoV7.Zm());
            ticketInfoV8.Un(ticketInfoV7.jn());
            ticketInfoV8.Rn(ticketInfoV7.in());
            ticketInfoV8.Qn(ticketInfoV7.hn());
            C1508f0 c1508f0W = m.x1(TicketGroupTicketV3.class).t("encryptTicketNo", ticketInfoV7.fn()).w();
            t.e(c1508f0W, "findAll(...)");
            Iterator<E> it2 = c1508f0W.iterator();
            while (it2.hasNext()) {
                ((TicketGroupTicketV3) it2.next()).dn(ticketInfoV8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(M m, String str, String str2, M m2) {
        TicketInfoV7 ticketInfoV7 = (TicketInfoV7) m.x1(TicketInfoV7.class).t("encryptTicketNo", str).x();
        if (ticketInfoV7 != null) {
            ticketInfoV7.Tn(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w0(q qVar, List list) throws ServerErrorException {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!ya.p.e(((TicketGroupV3) obj).Zm(), new Date())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            kotlin.collections.q.B(arrayList2, ((TicketGroupV3) it.next()).an());
        }
        qVar.z0(arrayList2);
        return G.a;
    }

    public final s A0(TicketInfoV7 ticketInfo, N selectedPark, ta.f scanType) {
        s sVarB0;
        t.f(ticketInfo, "ticketInfo");
        t.f(scanType, "scanType");
        int i = b.b[scanType.ordinal()];
        if (i == 1) {
            return C0(ticketInfo);
        }
        if (i == 2 || i == 3) {
            return e1.s(ticketInfo) ? s.TO_REGISTER_VALIDATE_DAY : s.TO_REGISTER_CURRENT_DAY;
        }
        if (selectedPark == null || (sVarB0 = B0(ticketInfo, selectedPark)) == null) {
            throw new IllegalArgumentException();
        }
        return sVarB0;
    }

    public final GetEntryRequestOfferHistoriesResponseV2 B() {
        List<TicketGroupV3> listL = L();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listL.iterator();
        while (it.hasNext()) {
            kotlin.collections.q.B(arrayList, ((TicketGroupV3) it.next()).an());
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.q.v(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((TicketGroupTicketV3) it2.next()).Zm());
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            return null;
        }
        return (GetEntryRequestOfferHistoriesResponseV2) this.ctokenTicketService.requestTicketEntryHistories(new TicketInfoForm(arrayList2)).execute().body();
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final CtokenTicketService getCtokenTicketService() {
        return this.ctokenTicketService;
    }

    public final List<TicketGroupTicketV3> E(List<? extends TicketGroupV3> ticketGroups) {
        t.f(ticketGroups, "ticketGroups");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ticketGroups.iterator();
        while (it.hasNext()) {
            kotlin.collections.q.B(arrayList, ((TicketGroupV3) it.next()).an());
        }
        return Ta.m.Q(Ta.m.y(Ta.m.w(kotlin.collections.q.Y(arrayList), new Ka.l() { // from class: p8.o
            public final Object invoke(Object obj) {
                return q.F((TicketGroupTicketV3) obj);
            }
        }), new Ka.l() { // from class: p8.p
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.G((TicketGroupTicketV3) obj));
            }
        }));
    }

    public final String H(String encryptTicketNo) {
        String strGi;
        t.f(encryptTicketNo, "encryptTicketNo");
        M mC = z0.a.c();
        try {
            TicketInfoV7 ticketInfoV7 = (TicketInfoV7) mC.x1(TicketInfoV7.class).t("encryptTicketNo", encryptTicketNo).x();
            if (ticketInfoV7 == null || (strGi = ticketInfoV7.Gi()) == null) {
                strGi = "";
            } else {
                G g = G.a;
            }
            Ia.b.a(mC, (Throwable) null);
            return strGi;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<String> I() {
        M mC = z0.a.c();
        try {
            C1508f0 c1508f0W = mC.x1(TicketGroupV3.class).w();
            t.e(c1508f0W, "findAll(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<E> it = c1508f0W.iterator();
            while (it.hasNext()) {
                kotlin.collections.q.B(arrayList, ((TicketGroupV3) it.next()).an());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) obj;
                t.c(ticketGroupTicketV3);
                if (e1.v(ticketGroupTicketV3)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(kotlin.collections.q.v(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((TicketGroupTicketV3) it2.next()).Zm());
            }
            List<String> listB0 = kotlin.collections.q.b0(arrayList3);
            Ia.b.a(mC, (Throwable) null);
            return listB0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final TicketGroupTicketV3 J(String encryptTicketNo, I0 ownershipType) {
        t.f(encryptTicketNo, "encryptTicketNo");
        t.f(ownershipType, "ownershipType");
        M mC = z0.a.c();
        try {
            TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) mC.x1(TicketGroupTicketV3.class).t("encryptTicketNo", encryptTicketNo).t("ticketOwnershipTypeValue", ownershipType.getValue()).x();
            TicketGroupTicketV3 ticketGroupTicketV4 = ticketGroupTicketV3 != null ? (TicketGroupTicketV3) mC.U0(ticketGroupTicketV3) : null;
            Ia.b.a(mC, (Throwable) null);
            return ticketGroupTicketV4;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final TicketGroupV3 K(Date date) {
        t.f(date, "date");
        kotlin.jvm.internal.N n = new kotlin.jvm.internal.N();
        M mC = z0.a.c();
        try {
            TicketGroupV3 ticketGroupV3 = (TicketGroupV3) mC.x1(TicketGroupV3.class).v("date", date).x();
            if (ticketGroupV3 != null) {
                Z zU0 = mC.U0(ticketGroupV3);
                TicketGroupV3 ticketGroupV4 = (TicketGroupV3) zU0;
                W<TicketGroupTicketV3> wAn = ticketGroupV4.an();
                ArrayList arrayList = new ArrayList();
                for (TicketGroupTicketV3 ticketGroupTicketV3 : wAn) {
                    if (ticketGroupTicketV3.bn() != null) {
                        arrayList.add(ticketGroupTicketV3);
                    }
                }
                TicketGroupTicketV3[] ticketGroupTicketV3Arr = (TicketGroupTicketV3[]) arrayList.toArray(new TicketGroupTicketV3[0]);
                ticketGroupV4.cn(new W<>(Arrays.copyOf(ticketGroupTicketV3Arr, ticketGroupTicketV3Arr.length)));
                if (!e1.i((TicketGroupV3) zU0)) {
                    zU0 = null;
                }
                n.a = zU0;
                G g = G.a;
            }
            Ia.b.a(mC, (Throwable) null);
            return (TicketGroupV3) n.a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<TicketGroupV3> L() {
        kotlin.collections.q.k();
        M mC = z0.a.c();
        try {
            List<TicketGroupV3> listW0 = mC.W0(mC.x1(TicketGroupV3.class).N("date", EnumC1526i0.ASCENDING).w());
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

    public final List<Date> M(boolean excludeReading) {
        Calendar calendar = Calendar.getInstance();
        t.e(calendar, "getInstance(...)");
        Calendar calendarE = ya.e.e(calendar);
        Calendar calendar2 = Calendar.getInstance();
        kotlin.jvm.internal.N n = new kotlin.jvm.internal.N();
        n.a = kotlin.collections.q.k();
        M mC = z0.a.c();
        try {
            C1508f0<TicketGroupV3> c1508f0W = mC.x1(TicketGroupV3.class).w();
            if (c1508f0W != null) {
                ArrayList arrayList = new ArrayList(kotlin.collections.q.v(c1508f0W, 10));
                for (TicketGroupV3 ticketGroupV3A : c1508f0W) {
                    if (excludeReading) {
                        t.c(ticketGroupV3A);
                        ticketGroupV3A = e1.a(ticketGroupV3A);
                    }
                    arrayList.add(ticketGroupV3A);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (e1.i((TicketGroupV3) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(kotlin.collections.q.v(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((TicketGroupV3) it.next()).Zm());
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    calendar2.setTime((Date) obj2);
                    t.e(calendar2, "apply(...)");
                    if (!ya.e.b(calendar2, calendarE)) {
                        arrayList4.add(obj2);
                    }
                }
                n.a = arrayList4;
                G g = G.a;
            }
            Ia.b.a(mC, (Throwable) null);
            return (List) n.a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<TicketGroupTicketV3> O(List<String> encryptTicketNos) {
        t.f(encryptTicketNos, "encryptTicketNos");
        M mC = z0.a.c();
        try {
            List<TicketGroupTicketV3> listW0 = mC.W0(mC.x1(TicketGroupTicketV3.class).B("encryptTicketNo", (String[]) encryptTicketNos.toArray(new String[0])).w());
            Ia.b.a(mC, (Throwable) null);
            t.e(listW0, "use(...)");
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

    public final ta.m P() {
        boolean zS = S(N.TDL);
        boolean zS2 = S(N.TDS);
        if (zS && zS2) {
            return ta.m.e;
        }
        if (zS) {
            return ta.m.c;
        }
        return zS2 ? ta.m.d : ta.m.b;
    }

    public final List<Date> Q() {
        List<EntryRequestOfferHistoryV2> listD = D();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (W0.c((EntryRequestOfferHistoryV2) obj) == R7.g.WIN) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Date dateBn = ((EntryRequestOfferHistoryV2) it.next()).bn();
            if (dateBn != null) {
                arrayList2.add(dateBn);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0159  */
    /* JADX WARN: Multi-variable type inference failed */
    public final List<WinningEntryRequest> R() {
        EntryRequestSeatTypeInfo entryRequestSeatTypeInfo;
        String strZm;
        W<SeatImage> wJn;
        SeatImage next;
        W<EntryRequestSeatTypeInfo> wKn;
        EntryRequestSeatTypeInfo next2;
        List<EntryRequestOfferHistoryV2> listD = D();
        ArrayList<EntryRequestOfferHistoryV2> arrayList = new ArrayList();
        for (Object obj : listD) {
            if (W0.c((EntryRequestOfferHistoryV2) obj) == R7.g.WIN) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : arrayList) {
            Object hVar = null;
            if (entryRequestOfferHistoryV2.dn().isEmpty()) {
                EntryRequestFacilityMaster entryRequestFacilityMasterEn = entryRequestOfferHistoryV2.en();
                EntryRequestFacilityMaster entryRequestFacilityMasterEn2 = entryRequestOfferHistoryV2.en();
                if (entryRequestFacilityMasterEn2 == null || (wKn = entryRequestFacilityMasterEn2.kn()) == null) {
                    entryRequestSeatTypeInfo = null;
                } else {
                    Iterator<EntryRequestSeatTypeInfo> it = wKn.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                    } while (next2.en() != entryRequestOfferHistoryV2.mn());
                    entryRequestSeatTypeInfo = next2;
                }
                long jLn = entryRequestFacilityMasterEn != null ? entryRequestFacilityMasterEn.ln() : 0L;
                String strQn = entryRequestOfferHistoryV2.qn();
                String str = strQn == null ? "" : strQn;
                String strAn = entryRequestOfferHistoryV2.an();
                String str2 = strAn == null ? "" : strAn;
                String strGn = entryRequestOfferHistoryV2.gn();
                String str3 = strGn == null ? "" : strGn;
                Entertainment entertainmentFn = entryRequestFacilityMasterEn != null ? entryRequestFacilityMasterEn.fn() : null;
                String strMn = entryRequestFacilityMasterEn != null ? entryRequestFacilityMasterEn.mn() : null;
                Date dateBn = entryRequestOfferHistoryV2.bn();
                Date dateHn = entryRequestOfferHistoryV2.hn();
                String strNn = entryRequestFacilityMasterEn != null ? entryRequestFacilityMasterEn.nn() : null;
                Integer numKn = entryRequestOfferHistoryV2.kn();
                int iIntValue = numKn != null ? numKn.intValue() : 0;
                Integer numUn = entryRequestOfferHistoryV2.un();
                int iIntValue2 = numUn != null ? numUn.intValue() : 0;
                Integer numZm = entryRequestOfferHistoryV2.Zm();
                int iIntValue3 = numZm != null ? numZm.intValue() : 0;
                String strDn = entryRequestSeatTypeInfo != null ? entryRequestSeatTypeInfo.dn() : null;
                W<RealmString> wNn = entryRequestOfferHistoryV2.nn();
                ArrayList arrayList3 = new ArrayList(kotlin.collections.q.v(wNn, 10));
                Iterator<RealmString> it2 = wNn.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(it2.next().Zm());
                }
                if (entryRequestFacilityMasterEn == null || (wJn = entryRequestFacilityMasterEn.jn()) == null) {
                    strZm = null;
                } else {
                    Iterator<SeatImage> it3 = wJn.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                    } while (!t.a(next.an(), entryRequestOfferHistoryV2.ln()));
                    SeatImage seatImage = next;
                    if (seatImage != null) {
                        strZm = seatImage.Zm();
                    } else {
                        strZm = null;
                    }
                }
                hVar = new WinningEntryRequest(jLn, str, str2, str3, entertainmentFn, strMn, dateBn, dateHn, strNn, iIntValue, iIntValue2, iIntValue3, strDn, arrayList3, strZm, entryRequestFacilityMasterEn != null ? entryRequestFacilityMasterEn.pn() : null, kotlin.collections.q.T0(entryRequestOfferHistoryV2.sn(), new c()), entryRequestOfferHistoryV2.fn(), entryRequestOfferHistoryV2.en());
            }
            if (hVar != null) {
                arrayList2.add(hVar);
            }
        }
        return arrayList2;
    }

    public final boolean S(N parkType) {
        W<TicketGroupTicketV3> wAn;
        W<TicketGroupTicketV3> wAn2;
        W<TicketGroupTicketV3> wAn3;
        Date dateB = jp.tokyodisneyresort.portalapp.utils.p.b();
        int i = parkType == null ? -1 : b.a[parkType.ordinal()];
        if (i == 1) {
            TicketGroupV3 ticketGroupV3K = K(dateB);
            if (ticketGroupV3K != null && (wAn = ticketGroupV3K.an()) != null && !wAn.isEmpty()) {
                Iterator<TicketGroupTicketV3> it = wAn.iterator();
                while (it.hasNext()) {
                    TicketInfoV7 ticketInfoV7Bn = it.next().bn();
                    if (ticketInfoV7Bn != null && e1.F(ticketInfoV7Bn)) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 2) {
            TicketGroupV3 ticketGroupV3K2 = K(dateB);
            if (ticketGroupV3K2 != null && (wAn3 = ticketGroupV3K2.an()) != null && !wAn3.isEmpty()) {
                Iterator<TicketGroupTicketV3> it2 = wAn3.iterator();
                while (it2.hasNext()) {
                    TicketInfoV7 ticketInfoV7Bn2 = it2.next().bn();
                    if (ticketInfoV7Bn2 != null && e1.D(ticketInfoV7Bn2)) {
                        return true;
                    }
                }
            }
            return false;
        }
        TicketGroupV3 ticketGroupV3K3 = K(dateB);
        if (ticketGroupV3K3 != null && (wAn2 = ticketGroupV3K3.an()) != null && !wAn2.isEmpty()) {
            Iterator<TicketGroupTicketV3> it3 = wAn2.iterator();
            while (it3.hasNext()) {
                TicketInfoV7 ticketInfoV7Bn3 = it3.next().bn();
                if (ticketInfoV7Bn3 != null && e1.G(ticketInfoV7Bn3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean U(Date targetDate, boolean preDelete, I0 ownershipType, boolean isOwner, TicketInfoV7 ticketInfo) {
        boolean z;
        W<TicketGroupTicketV3> wAn;
        t.f(targetDate, "targetDate");
        t.f(ownershipType, "ownershipType");
        t.f(ticketInfo, "ticketInfo");
        String strFn = ticketInfo.fn();
        TicketGroupV3 ticketGroupV3K = K(targetDate);
        TicketGroupTicketV3 ticketGroupTicketV3 = null;
        if (ticketGroupV3K != null && (wAn = ticketGroupV3K.an()) != null) {
            for (TicketGroupTicketV3 ticketGroupTicketV4 : wAn) {
                if (t.a(ticketGroupTicketV4.Zm(), strFn)) {
                    ticketGroupTicketV3 = ticketGroupTicketV4;
                    break;
                }
            }
            ticketGroupTicketV3 = ticketGroupTicketV3;
        }
        boolean z2 = true;
        if (preDelete) {
            if (ticketGroupTicketV3 == null || !e1.x(ticketGroupTicketV3)) {
                c0(strFn);
            } else {
                e0(targetDate, strFn);
            }
        }
        if (preDelete || ticketGroupTicketV3 == null) {
            z = isOwner;
            p(new TicketGroupV3(targetDate, new W(new TicketGroupTicketV3(strFn, ownershipType.getValue(), z, null, 8, null))));
        } else {
            z2 = false;
            z = isOwner;
        }
        List<? extends TicketInfoV7> listE = kotlin.collections.q.e(ticketInfo);
        ArrayList arrayList = new ArrayList(kotlin.collections.q.v(listE, 10));
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(new v((TicketInfoV7) it.next(), ownershipType, Boolean.valueOf(z)));
        }
        r(arrayList);
        r0(listE);
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0049  */
    public final List<String> V(List<? extends TicketReservationV2> ticketReservations) {
        List listE;
        t.f(ticketReservations, "ticketReservations");
        final List<String> listI = I();
        ArrayList arrayList = new ArrayList();
        for (TicketReservationV2 ticketReservationV2 : Ta.m.y(kotlin.collections.q.Y(ticketReservations), new Ka.l() { // from class: p8.e
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.X(listI, (TicketReservationV2) obj));
            }
        })) {
            String strBn = ticketReservationV2.bn();
            String value = I0.PURCHASE.getValue();
            Integer numKn = ticketReservationV2.kn();
            if (numKn != null) {
                listE = jp.tokyodisneyresort.portalapp.utils.p.a(ticketReservationV2.in(), numKn.intValue());
                if (listE == null) {
                    listE = kotlin.collections.q.e(ticketReservationV2.in());
                }
            } else {
                listE = kotlin.collections.q.e(ticketReservationV2.in());
            }
            arrayList.add(new RegisterTicketGroupV3(strBn, value, true, listE));
        }
        if (!arrayList.isEmpty()) {
            W(new RegisterTicketGroupRequestV3(arrayList));
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.q.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((RegisterTicketGroupV3) it.next()).getEncryptTicketNo());
        }
        return arrayList2;
    }

    public final void W(RegisterTicketGroupRequestV3 registerTicketGroupRequestV3) {
        t.f(registerTicketGroupRequestV3, "registerTicketGroupRequestV3");
        this.authorizationTicketService.registerTicketGroup(registerTicketGroupRequestV3).execute();
    }

    public final boolean Y(boolean preDelete, I0 ownershipType, boolean isOwner, TicketInfoV7 ticketInfo, List<? extends Date> targetDateList) {
        boolean z;
        W<TicketGroupTicketV3> wAn;
        t.f(ownershipType, "ownershipType");
        t.f(ticketInfo, "ticketInfo");
        t.f(targetDateList, "targetDateList");
        String strFn = ticketInfo.fn();
        if (preDelete) {
            c0(strFn);
        }
        boolean z2 = false;
        for (Date date : targetDateList) {
            TicketGroupV3 ticketGroupV3K = K(date);
            if (ticketGroupV3K != null && (wAn = ticketGroupV3K.an()) != null && !wAn.isEmpty()) {
                Iterator<TicketGroupTicketV3> it = wAn.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = isOwner;
                        p(new TicketGroupV3(date, new W(new TicketGroupTicketV3(strFn, ownershipType.getValue(), z, null, 8, null))));
                        z2 = true;
                        break;
                        break;
                    }
                    if (t.a(it.next().Zm(), strFn)) {
                        z = isOwner;
                        break;
                    }
                }
            } else {
                z = isOwner;
                p(new TicketGroupV3(date, new W(new TicketGroupTicketV3(strFn, ownershipType.getValue(), z, null, 8, null))));
                z2 = true;
                break;
            }
            isOwner = z;
        }
        r0(kotlin.collections.q.e(ticketInfo));
        return z2;
    }

    public final void Z(final List<String> encryptTicketNoList, final boolean checkRelatedTicket) {
        t.f(encryptTicketNoList, "encryptTicketNoList");
        if (encryptTicketNoList.isEmpty()) {
            return;
        }
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.b0(mC, encryptTicketNoList, checkRelatedTicket, m);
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

    public final void c0(final String encryptTicketNo) {
        t.f(encryptTicketNo, "encryptTicketNo");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.m
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.d0(mC, encryptTicketNo, m);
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

    public final void g0(String encryptTicketNo) {
        t.f(encryptTicketNo, "encryptTicketNo");
        this.ctokenTicketService.requestOpenTicketsChangeAbility(encryptTicketNo).execute();
    }

    public final OpenTicketOrderResponse h0(String encryptTicketNo, Date targetDate, J openTicketParkType) throws ServerErrorException {
        t.f(encryptTicketNo, "encryptTicketNo");
        t.f(targetDate, "targetDate");
        t.f(openTicketParkType, "openTicketParkType");
        OpenTicketOrderResponse openTicketOrderResponse = (OpenTicketOrderResponse) this.authorizationTicketService.requestOpenTicketsInventoryOrder(new OpenTicketOrderRequest(encryptTicketNo, targetDate, openTicketParkType.getValue())).execute().body();
        if (openTicketOrderResponse != null) {
            return openTicketOrderResponse;
        }
        throw new ServerErrorException();
    }

    public final OpenTicketSearchResponse i0(String encryptTicketNo, J openTicketParkType) throws ServerErrorException {
        t.f(encryptTicketNo, "encryptTicketNo");
        t.f(openTicketParkType, "openTicketParkType");
        OpenTicketSearchResponse pVar = (OpenTicketSearchResponse) this.ctokenTicketService.requestOpenTicketsInventorySearch(new OpenTicketSearchRequest(encryptTicketNo, openTicketParkType.getValue())).execute().body();
        if (pVar != null) {
            return pVar;
        }
        throw new ServerErrorException();
    }

    public final GetQPlatformLicenseResponse j0() throws ServerErrorException {
        GetQPlatformLicenseResponse getQPlatformLicenseResponse = (GetQPlatformLicenseResponse) this.ticketService.requestQPlatformLicense().execute().body();
        if (getQPlatformLicenseResponse != null) {
            return getQPlatformLicenseResponse;
        }
        throw new ServerErrorException();
    }

    public final GetTicketInfoResponseV7 k0(GetTicketInfoRequest ticketInfoForm) throws ServerErrorException {
        t.f(ticketInfoForm, "ticketInfoForm");
        GetTicketInfoResponseV7 c0172g = (GetTicketInfoResponseV7) this.ctokenIfNeedTicketService.requestTickets(ticketInfoForm).execute().body();
        if (c0172g != null) {
            return c0172g;
        }
        throw new ServerErrorException();
    }

    public final void l0(final GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponse) {
        t.f(getEntryRequestOfferHistoriesResponse, "getEntryRequestOfferHistoriesResponse");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.f
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.m0(getEntryRequestOfferHistoriesResponse, mC, m);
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

    public final void r0(final List<? extends TicketInfoV7> ticketInfoList) {
        t.f(ticketInfoList, "ticketInfoList");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.k
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.s0(ticketInfoList, mC, m);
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

    public final TicketScanResponseV3 t(EnumC0699b scene, TicketScanRequest ticketScanRequest) throws ServerErrorException {
        t.f(scene, "scene");
        t.f(ticketScanRequest, "ticketScanRequest");
        TicketScanResponseV3 l = (TicketScanResponseV3) this.ctokenIfNeedTicketService.decodeQRCode(scene, ticketScanRequest).execute().body();
        if (l != null) {
            return l;
        }
        throw new ServerErrorException();
    }

    public final void t0(List<? extends TicketGroupV3> ticketGroups, boolean isLoggedIn) {
        t.f(ticketGroups, "ticketGroups");
        for (TicketGroupTicketV3 ticketGroupTicketV3 : E(ticketGroups)) {
            if (isLoggedIn) {
                u(ticketGroupTicketV3.Zm());
            }
            c0(ticketGroupTicketV3.Zm());
            a0(this, kotlin.collections.q.e(ticketGroupTicketV3.Zm()), false, 2, null);
        }
    }

    public final void u(String encryptTicketNo) {
        t.f(encryptTicketNo, "encryptTicketNo");
        this.ctokenTicketService.deleteTicketGroup(encryptTicketNo).execute();
    }

    public final void u0() throws ServerErrorException {
        List<TicketGroupV3> listL = L();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listL.iterator();
        while (it.hasNext()) {
            kotlin.collections.q.B(arrayList, ((TicketGroupV3) it.next()).an());
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.q.v(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((TicketGroupTicketV3) it2.next()).Zm());
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            return;
        }
        GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2 = (GetEntryRequestOfferHistoriesResponseV2) this.ctokenTicketService.requestTicketEntryHistories(new TicketInfoForm(arrayList2)).execute().body();
        if (getEntryRequestOfferHistoriesResponseV2 == null) {
            throw new ServerErrorException();
        }
        n0(getEntryRequestOfferHistoriesResponseV2);
    }

    public final void v(final String encryptTicketNo, final String ticketName) {
        t.f(encryptTicketNo, "encryptTicketNo");
        t.f(ticketName, "ticketName");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.c
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.w(mC, encryptTicketNo, ticketName, m);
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

    public final void v0(boolean isLoggedIn) throws ApiException, ServerErrorException {
        final List<TicketGroupV3> listL;
        if (isLoggedIn) {
            TicketGroupResponseV3 ticketGroupResponseV3 = (TicketGroupResponseV3) this.ctokenTicketService.requestTicketGroups().execute().body();
            if (ticketGroupResponseV3 == null) {
                throw new ServerErrorException();
            }
            p0(ticketGroupResponseV3);
            listL = ticketGroupResponseV3.Zm();
        } else {
            listL = L();
        }
        ApiException apiExceptionB = (isLoggedIn ? this : null) != null ? O.b("TicketLogic", new String[]{"error.systemMaintenance.reservation.emergency", "error.systemMaintenance.reservation.planning"}, new Ka.a() { // from class: p8.b
            public final Object invoke() {
                return q.w0(this.a, listL);
            }
        }) : null;
        T(isLoggedIn);
        if (apiExceptionB != null) {
            throw apiExceptionB;
        }
    }

    public final void x(String encryptTicketNo, EditTicketNameFormV3 editTicketNameForm) {
        t.f(encryptTicketNo, "encryptTicketNo");
        t.f(editTicketNameForm, "editTicketNameForm");
        this.ctokenTicketService.editTicketName(encryptTicketNo, editTicketNameForm).execute();
    }

    public final void x0(List<String> encryptTicketNoList) throws ServerErrorException {
        t.f(encryptTicketNoList, "encryptTicketNoList");
        List<String> list = !encryptTicketNoList.isEmpty() ? encryptTicketNoList : null;
        if (list != null) {
            GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2 = (GetEntryRequestOfferHistoriesResponseV2) this.ctokenTicketService.requestTicketEntryHistories(new TicketInfoForm(list)).execute().body();
            if (getEntryRequestOfferHistoriesResponseV2 == null) {
                throw new ServerErrorException();
            }
            if (getEntryRequestOfferHistoriesResponseV2.Zm().isEmpty()) {
                Z(encryptTicketNoList, false);
            } else {
                l0(getEntryRequestOfferHistoriesResponseV2);
            }
        }
    }

    public final void y() throws ServerErrorException {
        TicketGroupResponseV3 ticketGroupResponseV3 = (TicketGroupResponseV3) this.ctokenTicketService.requestTicketGroups().execute().body();
        if (ticketGroupResponseV3 == null) {
            throw new ServerErrorException();
        }
        p0(ticketGroupResponseV3);
    }

    public final void y0(UpdateTicketGroupUseDateRequest updateTicketGroupUseDateRequest) {
        t.f(updateTicketGroupUseDateRequest, "updateTicketGroupUseDateRequest");
        this.ctokenTicketService.updateTicketGroupUseDate(updateTicketGroupUseDateRequest).execute();
    }

    public final TicketReservationV2 z(final String receiptNo) {
        t.f(receiptNo, "receiptNo");
        final kotlin.jvm.internal.N n = new kotlin.jvm.internal.N();
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: p8.g
                @Override // io.realm.M.a
                public final void a(M m) {
                    q.A(mC, receiptNo, n, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            return (TicketReservationV2) n.a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    public final void z0(List<? extends TicketGroupTicketV3> tickets) throws ServerErrorException {
        List<String> listK;
        List<String> listK2;
        Object next;
        Object next2;
        t.f(tickets, "tickets");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : tickets) {
            I0 i0An = ((TicketGroupTicketV3) obj).an();
            Object arrayList = linkedHashMap.get(i0An);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(i0An, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        GetTicketInfoRequest getTicketInfoRequest = new GetTicketInfoRequest(null, null, 3, null);
        List list = (List) linkedHashMap.get(I0.QR_CODE_READING);
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(kotlin.collections.q.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((TicketGroupTicketV3) it.next()).Zm());
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 == null || (listK = kotlin.collections.q.b0(arrayList2)) == null) {
                listK = kotlin.collections.q.k();
            }
        } else {
            listK = kotlin.collections.q.k();
        }
        getTicketInfoRequest.b(listK);
        List list2 = (List) linkedHashMap.get(I0.PURCHASE);
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(kotlin.collections.q.v(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((TicketGroupTicketV3) it2.next()).Zm());
            }
            if (arrayList3.isEmpty()) {
                arrayList3 = null;
            }
            if (arrayList3 == null || (listK2 = kotlin.collections.q.b0(arrayList3)) == null) {
                listK2 = kotlin.collections.q.k();
            }
        } else {
            listK2 = kotlin.collections.q.k();
        }
        getTicketInfoRequest.a(listK2);
        GetTicketInfoResponseV7 c0172gK0 = k0(getTicketInfoRequest);
        List<TicketInfoV7> listB = c0172gK0.b();
        ArrayList arrayList4 = new ArrayList(kotlin.collections.q.v(listB, 10));
        Iterator<T> it3 = listB.iterator();
        while (true) {
            boolean owner = true;
            if (!it3.hasNext()) {
                break;
            }
            TicketInfoV7 ticketInfoV7 = (TicketInfoV7) it3.next();
            I0 i0 = I0.QR_CODE_READING;
            Iterator<T> it4 = tickets.iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
            } while (!t.a(((TicketGroupTicketV3) next2).Zm(), ticketInfoV7.fn()));
            TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) next2;
            if (ticketGroupTicketV3 != null) {
                owner = ticketGroupTicketV3.getOwner();
            }
            arrayList4.add(new v(ticketInfoV7, i0, Boolean.valueOf(owner)));
        }
        List<TicketInfoV7> listA = c0172gK0.a();
        ArrayList arrayList5 = new ArrayList(kotlin.collections.q.v(listA, 10));
        for (TicketInfoV7 ticketInfoV8 : listA) {
            I0 i1 = I0.PURCHASE;
            Iterator<T> it5 = tickets.iterator();
            do {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
            } while (!t.a(((TicketGroupTicketV3) next).Zm(), ticketInfoV8.fn()));
            TicketGroupTicketV3 ticketGroupTicketV4 = (TicketGroupTicketV3) next;
            arrayList5.add(new v(ticketInfoV8, i1, Boolean.valueOf(ticketGroupTicketV4 != null ? ticketGroupTicketV4.getOwner() : true)));
        }
        r(kotlin.collections.q.J0(arrayList4, arrayList5));
        r0(c0172gK0.b());
        r0(c0172gK0.a());
    }
}
