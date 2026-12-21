package p205p8;

import A7.EditTicketNameFormV3;
import A7.GetTicketInfoRequest;
import A7.OpenTicketOrderRequest;
import A7.OpenTicketSearchRequest;
import A7.RegisterTicketGroupRequestV3;
import A7.TicketInfoForm;
import A7.TicketScanRequest;
import A7.UpdateTicketGroupUseDateRequest;
import Ba.a;
import D7.GetQPlatformLicenseResponse;
import D7.GetTicketInfoResponseV7;
import D7.OpenTicketOrderResponse;
import D7.OpenTicketSearchResponse;
import D7.TicketScanResponseV3;
import Ka.l;
import L7.EnumC1431b;
import L7.I0;
import L7.J;
import L7.N;
import L7.RegisterTicketGroupV3;
import O7.WinningEntryRequest;
import O7.g;
import Ta.m;
import io.realm.C3483f0;
import io.realm.EnumC3501i0;
import io.realm.EnumC3590u;
import io.realm.W;
import io.realm.Z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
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
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.Q;
import jp.tokyodisneyresort.portalapp.utils.r;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5715e;
import p311xa.C5737p;
import p311xa.Q0;
import p311xa.Y0;
import p311xa.g1;
import p337za.G;
import p337za.v;

/* JADX INFO: compiled from: TicketLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u009c\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 Å\u00012\u00020\u0001:\u0002·\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\u00020%2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\fH\u0002¢\u0006\u0004\b&\u0010'J%\u0010*\u001a\u00020\u00122\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\f2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J%\u0010/\u001a\u00020\u00122\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0012\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100J/\u00105\u001a\u00020\u00122\u001e\u0010$\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204010\fH\u0002¢\u0006\u0004\b5\u00106J+\u0010;\u001a\u00020\u00122\f\u00108\u001a\b\u0012\u0004\u0012\u0002070\f2\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\fH\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u000202H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020>2\u0006\u0010=\u001a\u000202H\u0002¢\u0006\u0004\bA\u0010@J\u0017\u0010B\u001a\u00020>2\u0006\u0010=\u001a\u000202H\u0002¢\u0006\u0004\bB\u0010@J\u001f\u0010E\u001a\u00020>2\u0006\u0010=\u001a\u0002022\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\r\u0010H\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020(2\u0006\u0010J\u001a\u00020%¢\u0006\u0004\bK\u0010LJ\u001d\u0010R\u001a\u00020Q2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bR\u0010SJ\u0015\u0010V\u001a\u00020\u00122\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010WJ\u0015\u0010Y\u001a\u00020\u00122\u0006\u0010X\u001a\u00020-¢\u0006\u0004\bY\u0010ZJ\u001d\u0010]\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020[¢\u0006\u0004\b]\u0010^J\u001d\u0010`\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010_\u001a\u00020\u0017¢\u0006\u0004\b`\u0010aJ\u0015\u0010b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\bb\u0010cJ\u0015\u0010d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\bd\u0010eJ\u0013\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00100\f¢\u0006\u0004\bf\u0010\u000fJ\u0017\u0010h\u001a\u0004\u0018\u00010\u00102\u0006\u0010g\u001a\u00020\u0015¢\u0006\u0004\bh\u0010iJ!\u0010k\u001a\b\u0012\u0004\u0012\u00020#0\f2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0004\bk\u0010lJ\u001f\u0010n\u001a\u0004\u0018\u00010#2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010m\u001a\u000203¢\u0006\u0004\bn\u0010oJ\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\b\b\u0002\u0010p\u001a\u000204¢\u0006\u0004\bq\u0010rJ\u0013\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00150\f¢\u0006\u0004\bs\u0010\u000fJ\u0013\u0010u\u001a\b\u0012\u0004\u0012\u00020t0\f¢\u0006\u0004\bu\u0010\u000fJ5\u0010x\u001a\u0002042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010v\u001a\u0002042\u0006\u0010m\u001a\u0002032\u0006\u0010w\u001a\u0002042\u0006\u0010=\u001a\u000202¢\u0006\u0004\bx\u0010yJ;\u0010{\u001a\u0002042\u0006\u0010v\u001a\u0002042\u0006\u0010m\u001a\u0002032\u0006\u0010w\u001a\u0002042\u0006\u0010=\u001a\u0002022\f\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00150\f¢\u0006\u0004\b{\u0010|J$\u0010\u007f\u001a\u00020\u00122\f\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\u0006\u0010~\u001a\u000204¢\u0006\u0005\b\u007f\u0010\u0080\u0001J#\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020#0\f2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00100\f¢\u0006\u0005\b\u0081\u0001\u0010lJ\u0017\u0010\u0082\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0005\b\u0082\u0001\u0010eJ\u001e\u0010\u0084\u0001\u001a\u00020\u00122\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u0002020\f¢\u0006\u0005\b\u0084\u0001\u00106J\u0017\u0010\u0085\u0001\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0005\b\u0085\u0001\u0010\u001eJ*\u0010\u0088\u0001\u001a\u00020\u00122\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\t\b\u0002\u0010\u0087\u0001\u001a\u000204¢\u0006\u0006\b\u0088\u0001\u0010\u0080\u0001J\u0015\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0005\b\u0089\u0001\u0010\u000fJ\u0018\u0010\u008a\u0001\u001a\u00020\u00122\u0006\u0010~\u001a\u000204¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J1\u0010\u0091\u0001\u001a\u00030\u0090\u00012\u0010\b\u0002\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170\u008c\u00012\f\b\u0002\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0011\u0010\u0093\u0001\u001a\u00030\u008e\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0010\u0010\u0095\u0001\u001a\u00020\u0012¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001d\u0010\u0097\u0001\u001a\u00020\u00122\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\f¢\u0006\u0005\b\u0097\u0001\u00106J&\u0010\u0099\u0001\u001a\u00020\u00122\r\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u0002090\f2\u0006\u0010)\u001a\u00020(¢\u0006\u0005\b\u0099\u0001\u0010+J&\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170\u008c\u00012\r\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u0002090\f¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0012\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u001b¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0012\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u001b¢\u0006\u0006\b\u009e\u0001\u0010\u009d\u0001J\u001e\u0010\u009f\u0001\u001a\u00020\u00122\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0005\b\u009f\u0001\u00106J\u001d\u0010¡\u0001\u001a\u0002042\u000b\b\u0002\u0010 \u0001\u001a\u0004\u0018\u00010C¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0011\u0010¤\u0001\u001a\u00030£\u0001¢\u0006\u0006\b¤\u0001\u0010¥\u0001J,\u0010¨\u0001\u001a\u00020>2\u0006\u0010=\u001a\u0002022\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010§\u0001\u001a\u00030¦\u0001¢\u0006\u0006\b¨\u0001\u0010©\u0001J#\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\f¢\u0006\u0005\bª\u0001\u0010lJ\u001b\u0010¬\u0001\u001a\u0004\u0018\u0001092\u0007\u0010«\u0001\u001a\u00020\u0017¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0017\u0010®\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0005\b®\u0001\u0010eJ#\u0010²\u0001\u001a\u00030±\u00012\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010°\u0001\u001a\u00030¯\u0001¢\u0006\u0006\b²\u0001\u0010³\u0001J+\u0010µ\u0001\u001a\u00030´\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010°\u0001\u001a\u00030¯\u0001¢\u0006\u0006\bµ\u0001\u0010¶\u0001R\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R\u001b\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0010\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001R\u001b\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u0010\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001¨\u0006Æ\u0001"}, d2 = {"Lp8/C;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/TicketService;", "ticketService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;", "ctokenTicketService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;", "ctokenIfNeedTicketService", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService;", "authorizationTicketService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/TicketService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2;", "K", "()Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "Lza/G;", "u", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "Ljava/util/Date;", "targetDate", "", "encryptTicketNo", "k0", "(Ljava/util/Date;Ljava/lang/String;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "getEntryRequestOfferHistoriesResponse", "v0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/TicketGroupResponseV3;", "ticketGroupResponse", "x0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/TicketGroupResponseV3;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "LA7/j;", "y", "(Ljava/util/List;)LA7/j;", "LD7/g;", "response", "A0", "(Ljava/util/List;LD7/g;)V", "Lkotlin/Function1;", "LA7/i0;", "updateTicketGroupUseDate", "a0", "(LKa/l;)V", "Lza/v;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "LL7/I0;", "", "w", "(Ljava/util/List;)V", "LL7/p0;", "registerTicketGroups", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "ticketReservations", "r0", "(Ljava/util/List;Ljava/util/List;)V", "ticketInfo", "Lp8/F;", "T0", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)Lp8/F;", "U0", "V0", "LL7/N;", "selectedPark", "S0", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;LL7/N;)Lp8/F;", "LD7/f;", "p0", "()LD7/f;", "ticketInfoForm", "q0", "(LA7/j;)LD7/g;", "LL7/b;", "scene", "LA7/g0;", "ticketScanRequest", "LD7/L;", "z", "(LL7/b;LA7/g0;)LD7/L;", "LA7/W;", "registerTicketGroupRequestV3", "d0", "(LA7/W;)V", "updateTicketGroupUseDateRequest", "O0", "(LA7/i0;)V", "LA7/e;", "editTicketNameForm", "D", "(Ljava/lang/String;LA7/e;)V", "ticketName", "B", "(Ljava/lang/String;Ljava/lang/String;)V", "O", "(Ljava/lang/String;)Ljava/lang/String;", "A", "(Ljava/lang/String;)V", "S", "date", "R", "(Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "encryptTicketNos", "V", "(Ljava/util/List;)Ljava/util/List;", "ownershipType", "Q", "(Ljava/lang/String;LL7/I0;)Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "excludeReading", "T", "(Z)Ljava/util/List;", "X", "LO7/h;", "Y", "preDelete", "isOwner", "b0", "(Ljava/util/Date;ZLL7/I0;ZLjp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)Z", "targetDateList", "e0", "(ZLL7/I0;ZLjp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;Ljava/util/List;)Z", "ticketGroups", "isLoggedIn", "C0", "(Ljava/util/List;Z)V", "L", "i0", "ticketInfoList", "z0", "t0", "encryptTicketNoList", "checkRelatedTicket", "f0", "P", "E0", "(Z)V", "", "excludedTicketEncryptNos", "Lp8/b;", "initialFetchResult", "Lp8/e;", "G0", "(Ljava/util/Set;Lp8/b;)Lp8/e;", "F", "()Lp8/b;", "E", "()V", "P0", "reservations", "s0", "L0", "(Ljava/util/List;)Ljava/util/Set;", "D0", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "I", "N0", "parkType", "Z", "(LL7/N;)Z", "Lsa/m;", "W", "()Lsa/m;", "Lsa/f;", "scanType", "R0", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;LL7/N;Lsa/f;)Lp8/F;", "c0", "receiptNo", "G", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "m0", "LL7/J;", "openTicketParkType", "LD7/p;", "o0", "(Ljava/lang/String;LL7/J;)LD7/p;", "LD7/o;", "n0", "(Ljava/lang/String;Ljava/util/Date;LL7/J;)LD7/o;", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/TicketService;", "getTicketService", "()Ljp/tokyodisneyresort/portalapp/domain/apis/TicketService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;", "J", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;", "getCtokenIfNeedTicketService", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService;", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TicketService ticketService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CtokenTicketService ctokenTicketService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final CtokenIfNeedTicketService ctokenIfNeedTicketService;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AuthorizationTicketService authorizationTicketService;

    /* JADX INFO: renamed from: p8.C$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TicketLogic.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lp8/C$a;", "", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "ticketReservations", "", "", "registeredCodes", "LL7/p0;", "e", "(Ljava/util/List;Ljava/util/Collection;)Ljava/util/List;", "registerTicketGroups", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "f", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "TAG", "Ljava/lang/String;", "UPDATE_TICKET_GROUP_USE_DATE_FORMAT", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean c(Collection collection, TicketReservationV2 it) {
            C4448t.f(it, "it");
            return (Q0.U(it) || Q0.T(it) || collection.contains(it.Hn())) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:6:0x0023  */
        public static final RegisterTicketGroupV3 d(TicketReservationV2 ticketReservation) {
            List<Date> listE;
            C4448t.f(ticketReservation, "ticketReservation");
            String strHn = ticketReservation.Hn();
            String value = I0.PURCHASE.getValue();
            Integer numQn = ticketReservation.Qn();
            if (numQn != null) {
                listE = r.a(ticketReservation.On(), numQn.intValue());
                if (listE == null) {
                    listE = C4423q.e(ticketReservation.On());
                }
            } else {
                listE = C4423q.e(ticketReservation.On());
            }
            return new RegisterTicketGroupV3(strHn, value, true, listE);
        }

        public final List<RegisterTicketGroupV3> e(List<? extends TicketReservationV2> ticketReservations, final Collection<String> registeredCodes) {
            C4448t.f(ticketReservations, "ticketReservations");
            C4448t.f(registeredCodes, "registeredCodes");
            return m.Q(m.I(m.y(C4423q.Y(ticketReservations), new l() { // from class: p8.A
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C.Companion.c(registeredCodes, (TicketReservationV2) obj));
                }
            }), new l() { // from class: p8.B
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C.Companion.d((TicketReservationV2) obj);
                }
            }));
        }

        public final List<TicketGroupV3> f(List<RegisterTicketGroupV3> registerTicketGroups, List<? extends TicketReservationV2> ticketReservations) {
            C4448t.f(registerTicketGroups, "registerTicketGroups");
            C4448t.f(ticketReservations, "ticketReservations");
            LinkedHashMap linkedHashMap = new LinkedHashMap(Pa.f.c(M.d(C4423q.v(ticketReservations, 10)), 16));
            for (Object obj : ticketReservations) {
                linkedHashMap.put(((TicketReservationV2) obj).Hn(), obj);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : registerTicketGroups) {
                if (hashSet.add(((RegisterTicketGroupV3) obj2).getEncryptTicketNo())) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RegisterTicketGroupV3 registerTicketGroupV3 = (RegisterTicketGroupV3) it.next();
                TicketReservationV2 ticketReservationV2 = (TicketReservationV2) linkedHashMap.get(registerTicketGroupV3.getEncryptTicketNo());
                boolean owner = ticketReservationV2 != null ? ticketReservationV2.getOwner() : false;
                List<Date> listB = registerTicketGroupV3.b();
                if (!owner) {
                    listB = C4423q.W0(listB, 1);
                }
                for (Date date : C4423q.b0(listB)) {
                    Object arrayList2 = linkedHashMap2.get(date);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap2.put(date, arrayList2);
                    }
                    ((Collection) arrayList2).add(new TicketGroupTicketV3(registerTicketGroupV3.getEncryptTicketNo(), registerTicketGroupV3.getTicketOwnershipTypeValue(), owner, null, 8, null));
                }
            }
            ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                Date date2 = (Date) entry.getKey();
                TicketGroupTicketV3[] ticketGroupTicketV3Arr = (TicketGroupTicketV3[]) ((List) entry.getValue()).toArray(new TicketGroupTicketV3[0]);
                arrayList3.add(new TicketGroupV3(date2, new W(Arrays.copyOf(ticketGroupTicketV3Arr, ticketGroupTicketV3Arr.length))));
            }
            return arrayList3;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TicketLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f50072b;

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
            f50071a = iArr;
            int[] iArr2 = new int[p246sa.f.values().length];
            try {
                iArr2[p246sa.f.TICKET_LINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[p246sa.f.TPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[p246sa.f.MOBILE_ORDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f50072b = iArr2;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return a.d(((EntryRequestOfferHistoryTicketInfo) t10).zh(), ((EntryRequestOfferHistoryTicketInfo) t11).zh());
        }
    }

    /* JADX INFO: compiled from: TicketLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class d extends C4446q implements l<UpdateTicketGroupUseDateRequest, G> {
        d(Object obj) {
            super(1, obj, C.class, "updateTicketGroupUseDate", "updateTicketGroupUseDate(Ljp/tokyodisneyresort/portalapp/domain/apis/form/UpdateTicketGroupUseDateRequest;)V", 0);
        }

        public final void a(UpdateTicketGroupUseDateRequest p10) throws IOException {
            C4448t.f(p10, "p0");
            ((C) this.receiver).O0(p10);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(UpdateTicketGroupUseDateRequest i0Var) throws IOException {
            a(i0Var);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: TicketLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class e extends C4446q implements Ka.a<TicketGroupFetchResult> {
        e(Object obj) {
            super(0, obj, C.class, "fetchTicketGroupsCollectingErrors", "fetchTicketGroupsCollectingErrors()Ljp/tokyodisneyresort/portalapp/domain/ticket/TicketGroupFetchResult;", 0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TicketGroupFetchResult invoke() {
            return ((C) this.receiver).F();
        }
    }

    /* JADX INFO: compiled from: TicketLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class f extends C4446q implements l<UpdateTicketGroupUseDateRequest, G> {
        f(Object obj) {
            super(1, obj, C.class, "updateTicketGroupUseDate", "updateTicketGroupUseDate(Ljp/tokyodisneyresort/portalapp/domain/apis/form/UpdateTicketGroupUseDateRequest;)V", 0);
        }

        public final void a(UpdateTicketGroupUseDateRequest p10) throws IOException {
            C4448t.f(p10, "p0");
            ((C) this.receiver).O0(p10);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(UpdateTicketGroupUseDateRequest i0Var) throws IOException {
            a(i0Var);
            return G.f62060a;
        }
    }

    @p139k7.a
    public C(TicketService ticketService, CtokenTicketService ctokenTicketService, CtokenIfNeedTicketService ctokenIfNeedTicketService, AuthorizationTicketService authorizationTicketService) {
        C4448t.f(ticketService, "ticketService");
        C4448t.f(ctokenTicketService, "ctokenTicketService");
        C4448t.f(ctokenIfNeedTicketService, "ctokenIfNeedTicketService");
        C4448t.f(authorizationTicketService, "authorizationTicketService");
        this.ticketService = ticketService;
        this.ctokenTicketService = ctokenTicketService;
        this.ctokenIfNeedTicketService = ctokenIfNeedTicketService;
        this.authorizationTicketService = authorizationTicketService;
    }

    private final void A0(List<? extends TicketGroupTicketV3> tickets, GetTicketInfoResponseV7 response) throws IOException {
        Object next;
        List<TicketInfoV7> listB = response.b();
        ArrayList arrayList = new ArrayList(C4423q.v(listB, 10));
        Iterator<T> it = listB.iterator();
        while (true) {
            boolean owner = true;
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            TicketInfoV7 ticketInfoV7 = (TicketInfoV7) it.next();
            I0 i10 = I0.QR_CODE_READING;
            for (Object obj2 : tickets) {
                if (C4448t.a(((TicketGroupTicketV3) obj2).Fn(), ticketInfoV7.Ln())) {
                    obj = obj2;
                    break;
                }
            }
            TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) obj;
            if (ticketGroupTicketV3 != null) {
                owner = ticketGroupTicketV3.getOwner();
            }
            arrayList.add(new v(ticketInfoV7, i10, Boolean.valueOf(owner)));
        }
        List<TicketInfoV7> listA = response.a();
        ArrayList arrayList2 = new ArrayList(C4423q.v(listA, 10));
        for (TicketInfoV7 ticketInfoV8 : listA) {
            I0 i11 = I0.PURCHASE;
            Iterator<T> it2 = tickets.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!C4448t.a(((TicketGroupTicketV3) next).Fn(), ticketInfoV8.Ln()));
            TicketGroupTicketV3 ticketGroupTicketV4 = (TicketGroupTicketV3) next;
            arrayList2.add(new v(ticketInfoV8, i11, Boolean.valueOf(ticketGroupTicketV4 != null ? ticketGroupTicketV4.getOwner() : true)));
        }
        w(C4423q.J0(arrayList, arrayList2));
        z0(response.b());
        z0(response.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(List list, io.realm.M m10, io.realm.M m11) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TicketInfoV7 ticketInfoV7 = (TicketInfoV7) it.next();
            TicketInfoV7 ticketInfoV8 = (TicketInfoV7) m10.x1(TicketInfoV7.class).t("encryptTicketNo", ticketInfoV7.Ln()).x();
            if (ticketInfoV8 == null) {
                ticketInfoV8 = (TicketInfoV7) m10.g1(TicketInfoV7.class);
            }
            ticketInfoV8.No(ticketInfoV7.zh());
            ticketInfoV8.vo(ticketInfoV7.Ln());
            ticketInfoV8.ro(ticketInfoV7.Hn());
            ticketInfoV8.no(ticketInfoV7.ko());
            ticketInfoV8.zo(ticketInfoV7.lo());
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3Ho = ticketInfoV8.ho();
            if (ticketUsedStatusResponseV3Ho != null) {
                ticketUsedStatusResponseV3Ho.zn();
            }
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3Ho2 = ticketInfoV7.ho();
            ticketInfoV8.Vo(ticketUsedStatusResponseV3Ho2 != null ? (TicketUsedStatusResponseV3) m10.Z0(ticketUsedStatusResponseV3Ho2, new EnumC3590u[0]) : null);
            ticketInfoV8.In().n();
            List listA1 = m10.a1(ticketInfoV7.In(), new EnumC3590u[0]);
            C4448t.c(listA1);
            AvailablePark[] availableParkArr = (AvailablePark[]) listA1.toArray(new AvailablePark[0]);
            ticketInfoV8.so(new W<>(Arrays.copyOf(availableParkArr, availableParkArr.length)));
            ticketInfoV8.Wn().n();
            List listA2 = m10.a1(ticketInfoV7.Wn(), new EnumC3590u[0]);
            C4448t.e(listA2, "copyToRealm(...)");
            SpecifiedUseDate[] specifiedUseDateArr = (SpecifiedUseDate[]) listA2.toArray(new SpecifiedUseDate[0]);
            ticketInfoV8.Jo(new W<>(Arrays.copyOf(specifiedUseDateArr, specifiedUseDateArr.length)));
            ticketInfoV8.Mo(ticketInfoV7.De());
            ticketInfoV8.Lo(ticketInfoV7.Yn());
            ticketInfoV8.Ko(ticketInfoV7.Xn());
            ticketInfoV8.oo(ticketInfoV7.xk());
            ticketInfoV8.Wo(ticketInfoV7.io());
            ticketInfoV8.uo(ticketInfoV7.Kn());
            ticketInfoV8.qo(ticketInfoV7.Gn());
            ticketInfoV8.Oo(ticketInfoV7.Zn());
            ticketInfoV8.Do(ticketInfoV7.Rn());
            ticketInfoV8.Qo(ticketInfoV7.bo());
            ticketInfoV8.So(ticketInfoV7.eo());
            ticketInfoV8.Uo(ticketInfoV7.go());
            ticketInfoV8.To(ticketInfoV7.fo());
            ticketInfoV8.wo(ticketInfoV7.Mn());
            ticketInfoV8.Xo(ticketInfoV7.mo());
            ticketInfoV8.Ho(ticketInfoV7.Un());
            ticketInfoV8.Go(ticketInfoV7.Tn());
            ticketInfoV8.to(ticketInfoV7.Jn());
            ticketInfoV8.Ao(ticketInfoV7.ej());
            ticketInfoV8.Eo(ticketInfoV7.O9());
            ticketInfoV8.Fo(ticketInfoV7.Sn());
            ticketInfoV8.Co(ticketInfoV7.Qn());
            ticketInfoV8.po(ticketInfoV7.Fn());
            ticketInfoV8.Bo(ticketInfoV7.Pn());
            ticketInfoV8.yo(ticketInfoV7.On());
            ticketInfoV8.xo(ticketInfoV7.Nn());
            C3483f0 c3483f0W = m10.x1(TicketGroupTicketV3.class).t("encryptTicketNo", ticketInfoV7.Ln()).w();
            C4448t.e(c3483f0W, "findAll(...)");
            Iterator<E> it2 = c3483f0W.iterator();
            while (it2.hasNext()) {
                ((TicketGroupTicketV3) it2.next()).Jn(ticketInfoV8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(io.realm.M m10, String str, String str2, io.realm.M m11) {
        TicketInfoV7 ticketInfoV7 = (TicketInfoV7) m10.x1(TicketInfoV7.class).t("encryptTicketNo", str).x();
        if (ticketInfoV7 != null) {
            ticketInfoV7.Ao(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(C c10, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!C5737p.e(((TicketGroupV3) obj).Fn(), new Date())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C4423q.B(arrayList2, ((TicketGroupV3) it.next()).Gn());
        }
        c10.P0(arrayList2);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, io.realm.Z] */
    public static final void H(io.realm.M m10, String str, p144kotlin.jvm.internal.N n10, io.realm.M m11) {
        TicketReservationV2 ticketReservationV2 = (TicketReservationV2) m10.x1(TicketReservationV2.class).t("receiptNo", str).x();
        if (ticketReservationV2 != null) {
            n10.f47257a = m10.N0(ticketReservationV2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Exception H0(final C c10, final List tickets) {
        C4448t.f(tickets, "tickets");
        return Q.e("TicketLogic", new Ka.a() { // from class: p8.o
            @Override // Ka.a
            public final Object invoke() {
                return C.I0(this.f50119a, tickets);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(C c10, List list) {
        c10.P0(list);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Exception J0(final C c10) {
        return Q.e("TicketLogic", new Ka.a() { // from class: p8.q
            @Override // Ka.a
            public final Object invoke() {
                return C.K0(this.f50124a);
            }
        });
    }

    private final List<EntryRequestOfferHistoryV2> K() throws IOException {
        io.realm.M mC = B0.f46809a.c();
        try {
            List<EntryRequestOfferHistoryV2> listW0 = mC.W0(mC.x1(EntryRequestOfferHistoryV2.class).z("curtainAt", r.b()).w());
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(C c10) throws IOException {
        c10.a0(new f(c10));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String M(TicketGroupTicketV3 ticketGroupTicketV3) {
        return ticketGroupTicketV3.Fn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set M0(C c10, List list, List remainingTickets) throws ServerErrorException, IOException {
        C4448t.f(remainingTickets, "remainingTickets");
        GetTicketInfoResponseV7 c0778gQ0 = c10.q0(c10.y(remainingTickets));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TicketReservationV2 ticketReservationV2 = (TicketReservationV2) obj;
            ArrayList arrayList2 = new ArrayList(C4423q.v(remainingTickets, 10));
            Iterator it = remainingTickets.iterator();
            while (it.hasNext()) {
                arrayList2.add(((TicketGroupTicketV3) it.next()).Fn());
            }
            if (arrayList2.contains(ticketReservationV2.Hn())) {
                arrayList.add(obj);
            }
        }
        c10.s0(arrayList, c0778gQ0);
        List listJ0 = C4423q.J0(c0778gQ0.b(), c0778gQ0.a());
        ArrayList arrayList3 = new ArrayList(C4423q.v(listJ0, 10));
        Iterator it2 = listJ0.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((TicketInfoV7) it2.next()).Ln());
        }
        return C4423q.g1(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N(TicketGroupTicketV3 ticketGroupTicketV3) {
        C4448t.c(ticketGroupTicketV3);
        return g1.t(ticketGroupTicketV3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set Q0(C c10, List remainingTickets) throws ServerErrorException, IOException {
        C4448t.f(remainingTickets, "remainingTickets");
        GetTicketInfoResponseV7 c0778gQ0 = c10.q0(c10.y(remainingTickets));
        c10.A0(remainingTickets, c0778gQ0);
        List listJ0 = C4423q.J0(c0778gQ0.b(), c0778gQ0.a());
        ArrayList arrayList = new ArrayList(C4423q.v(listJ0, 10));
        Iterator it = listJ0.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketInfoV7) it.next()).Ln());
        }
        return C4423q.g1(arrayList);
    }

    private final F S0(TicketInfoV7 ticketInfo, N selectedPark) {
        if (!g1.E(ticketInfo, selectedPark)) {
            return selectedPark == N.TDL ? F.ERROR_NOT_ENTERED_TDL : F.ERROR_NOT_ENTERED_TDS;
        }
        if (ticketInfo.Hn()) {
            return g1.s(ticketInfo) ? F.TO_REGISTER_VALIDATE_DAY : F.TO_REGISTER_CURRENT_DAY;
        }
        return F.ERROR_UNAVAILABLE_ALL_NIGHT_DAY;
    }

    private final F T0(TicketInfoV7 ticketInfo) {
        return C4448t.a(ticketInfo.lo(), Boolean.TRUE) ? U0(ticketInfo) : V0(ticketInfo);
    }

    public static /* synthetic */ List U(C c10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c10.T(z10);
    }

    private final F U0(TicketInfoV7 ticketInfo) {
        Boolean boolKn = ticketInfo.Kn();
        Boolean bool = Boolean.TRUE;
        if (C4448t.a(boolKn, bool)) {
            return F.TO_REGISTER_VALIDATE_DAY;
        }
        if (C4448t.a(ticketInfo.ko(), bool)) {
            return F.TO_REGISTER_CURRENT_DAY;
        }
        if (ticketInfo.Wn().isEmpty()) {
            return F.TO_DATE_SELECT;
        }
        W<SpecifiedUseDate> wWn = ticketInfo.Wn();
        if (wWn == null || !wWn.isEmpty()) {
            Iterator<SpecifiedUseDate> it = wWn.iterator();
            while (it.hasNext()) {
                if (it.next().Gn().before(r.b())) {
                    return F.TO_DATE_SELECT;
                }
            }
        }
        return F.TO_REGISTER_SPECIFIED_USED_DAY;
    }

    private final F V0(TicketInfoV7 ticketInfo) {
        Boolean boolKn = ticketInfo.Kn();
        Boolean bool = Boolean.TRUE;
        if (C4448t.a(boolKn, bool)) {
            return F.TO_REGISTER_VALIDATE_DAY;
        }
        if (C4448t.a(ticketInfo.ko(), bool)) {
            return F.TO_REGISTER_CURRENT_DAY;
        }
        if (ticketInfo.Wn().isEmpty()) {
            return F.TO_DATE_SELECT;
        }
        W<SpecifiedUseDate> wWn = ticketInfo.Wn();
        if (wWn == null || !wWn.isEmpty()) {
            Iterator<SpecifiedUseDate> it = wWn.iterator();
            while (it.hasNext()) {
                if (it.next().Gn().before(r.b())) {
                    return F.TO_DATE_SELECT;
                }
            }
        }
        return F.TO_REGISTER_SPECIFIED_USED_DAY;
    }

    private final void a0(l<? super UpdateTicketGroupUseDateRequest, G> updateTicketGroupUseDate) throws IOException {
        C c10;
        Date dateN;
        ArrayList<RegisterTicketGroupV3> arrayList = new ArrayList();
        List<TicketGroupV3> listS = S();
        ArrayList<TicketGroupTicketV3> arrayList2 = new ArrayList();
        for (TicketGroupV3 ticketGroupV3 : listS) {
            W<TicketGroupTicketV3> wGn = ticketGroupV3.Gn();
            ArrayList arrayList3 = new ArrayList();
            for (TicketGroupTicketV3 ticketGroupTicketV3 : wGn) {
                TicketInfoV7 ticketInfoV7Hn = ticketGroupTicketV3.Hn();
                if (ticketInfoV7Hn != null ? g1.z(ticketInfoV7Hn, ticketGroupV3.Fn()) : false) {
                    arrayList3.add(ticketGroupTicketV3);
                }
            }
            C4423q.B(arrayList2, arrayList3);
        }
        for (TicketGroupTicketV3 ticketGroupTicketV4 : arrayList2) {
            TicketInfoV7 ticketInfoV7Hn2 = ticketGroupTicketV4.Hn();
            if (ticketInfoV7Hn2 == null || (dateN = g1.n(ticketInfoV7Hn2)) == null) {
                c10 = this;
            } else {
                c10 = this;
                c10.b0(dateN, true, ticketGroupTicketV4.Gn(), ticketGroupTicketV4.getOwner(), ticketInfoV7Hn2);
                arrayList.add(new RegisterTicketGroupV3(ticketInfoV7Hn2.Ln(), ticketGroupTicketV4.Gn().getValue(), true, C4423q.e(dateN)));
            }
            this = c10;
        }
        if (updateTicketGroupUseDate == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = new ArrayList(C4423q.v(arrayList, 10));
        for (RegisterTicketGroupV3 registerTicketGroupV3 : arrayList) {
            W w10 = new W();
            List<Date> listB = registerTicketGroupV3.b();
            ArrayList arrayList5 = new ArrayList(C4423q.v(listB, 10));
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                arrayList5.add(new RealmString(O.a((Date) it.next(), "yyyy-MM-dd")));
            }
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                w10.add((RealmString) it2.next());
            }
            arrayList4.add(new UpdateTicketGroupUseDate(registerTicketGroupV3.getEncryptTicketNo(), w10));
        }
        updateTicketGroupUseDate.invoke(new UpdateTicketGroupUseDateRequest(arrayList4));
    }

    public static /* synthetic */ void g0(C c10, List list, boolean z10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        c10.f0(list, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(io.realm.M m10, List list, boolean z10, io.realm.M m11) {
        C3483f0<EntryRequestOfferHistoryV2> c3483f0W = m10.x1(EntryRequestOfferHistoryV2.class).B("encryptTicketNos.value", (String[]) list.toArray(new String[0])).w();
        C4448t.e(c3483f0W, "findAll(...)");
        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : c3483f0W) {
            W<RealmString> wIn = entryRequestOfferHistoryV2.In();
            ArrayList arrayList = new ArrayList(C4423q.v(wIn, 10));
            Iterator<RealmString> it = wIn.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().Fn());
            }
            C3483f0 c3483f0W2 = m10.x1(TicketGroupTicketV3.class).B("encryptTicketNo", (String[]) arrayList.toArray(new String[0])).w();
            C4448t.e(c3483f0W2, "findAll(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : c3483f0W2) {
                if (!list.contains(((TicketGroupTicketV3) obj).Fn())) {
                    arrayList2.add(obj);
                }
            }
            if (!z10 || arrayList2.isEmpty()) {
                entryRequestOfferHistoryV2.Tn().n();
                entryRequestOfferHistoryV2.Zn().n();
                entryRequestOfferHistoryV2.In().n();
                entryRequestOfferHistoryV2.Yn().n();
                entryRequestOfferHistoryV2.zn();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(io.realm.M m10, String str, io.realm.M m11) {
        C3483f0<TicketGroupV3> c3483f0W = m10.x1(TicketGroupV3.class).w();
        C4448t.e(c3483f0W, "findAll(...)");
        for (TicketGroupV3 ticketGroupV3 : c3483f0W) {
            W<TicketGroupTicketV3> wGn = ticketGroupV3.Gn();
            ArrayList<TicketGroupTicketV3> arrayList = new ArrayList();
            for (TicketGroupTicketV3 ticketGroupTicketV3 : wGn) {
                if (C4448t.a(ticketGroupTicketV3.Fn(), str)) {
                    arrayList.add(ticketGroupTicketV3);
                }
            }
            for (TicketGroupTicketV3 ticketGroupTicketV4 : arrayList) {
                ticketGroupV3.Gn().remove(ticketGroupTicketV4);
                ticketGroupTicketV4.zn();
            }
            if (ticketGroupV3.Gn().isEmpty()) {
                ticketGroupV3.zn();
            }
        }
    }

    private final void k0(final Date targetDate, final String encryptTicketNo) throws IOException {
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.j
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.l0(mC, targetDate, encryptTicketNo, m10);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(io.realm.M m10, Date date, String str, io.realm.M m11) {
        TicketGroupTicketV3 next;
        TicketGroupV3 ticketGroupV3 = (TicketGroupV3) m10.x1(TicketGroupV3.class).v("date", date).x();
        if (ticketGroupV3 != null) {
            Iterator<TicketGroupTicketV3> it = ticketGroupV3.Gn().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(next.Fn(), str));
            TicketGroupTicketV3 ticketGroupTicketV3 = next;
            if (ticketGroupTicketV3 != null) {
                ticketGroupV3.Gn().remove(ticketGroupTicketV3);
            }
            if (ticketGroupV3.Gn().isEmpty()) {
                ticketGroupV3.zn();
            }
        }
    }

    private final void r0(List<RegisterTicketGroupV3> registerTicketGroups, List<? extends TicketReservationV2> ticketReservations) throws IOException {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : registerTicketGroups) {
            if (hashSet.add(((RegisterTicketGroupV3) obj).getEncryptTicketNo())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i0(((RegisterTicketGroupV3) it.next()).getEncryptTicketNo());
        }
        Iterator<T> it2 = INSTANCE.f(registerTicketGroups, ticketReservations).iterator();
        while (it2.hasNext()) {
            u((TicketGroupV3) it2.next());
        }
    }

    private final void u(final TicketGroupV3 ticketGroup) throws IOException {
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.g
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.v(mC, ticketGroup, m10);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, io.realm.M m10, io.realm.M m11) {
        W<SeatImage> w10;
        W<EntryRequestSeatTypeInfo> w11;
        Entertainment entertainment;
        ServiceSpot serviceSpotMn;
        Entertainment entertainmentLn;
        W<EntryRequestSeatTypeInfo> wQn;
        W<SeatImage> wPn;
        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : getEntryRequestOfferHistoriesResponseV2.Fn()) {
            EntryRequestOfferHistoryV2 entryRequestOfferHistoryV3 = (EntryRequestOfferHistoryV2) m10.x1(EntryRequestOfferHistoryV2.class).s("showId", Long.valueOf(entryRequestOfferHistoryV2.Un())).t("stageId", entryRequestOfferHistoryV2.Wn()).t("areaId", entryRequestOfferHistoryV2.Gn()).t("offerId", entryRequestOfferHistoryV2.Mn()).x();
            if (entryRequestOfferHistoryV3 == null) {
                entryRequestOfferHistoryV3 = (EntryRequestOfferHistoryV2) m10.g1(EntryRequestOfferHistoryV2.class);
            }
            if (entryRequestOfferHistoryV3 != null) {
                entryRequestOfferHistoryV3.Tn().n();
                entryRequestOfferHistoryV3.Zn().n();
                entryRequestOfferHistoryV3.In().n();
                entryRequestOfferHistoryV3.Yn().n();
                entryRequestOfferHistoryV3.qo(entryRequestOfferHistoryV2.Un());
                entryRequestOfferHistoryV3.so(entryRequestOfferHistoryV2.Wn());
                entryRequestOfferHistoryV3.bo(entryRequestOfferHistoryV2.Gn());
                entryRequestOfferHistoryV3.ho(entryRequestOfferHistoryV2.Mn());
                entryRequestOfferHistoryV3.jo(entryRequestOfferHistoryV2.K6());
                entryRequestOfferHistoryV3.to(entryRequestOfferHistoryV2.Xn());
                entryRequestOfferHistoryV3.lo(entryRequestOfferHistoryV2.Pn());
                entryRequestOfferHistoryV3.no(entryRequestOfferHistoryV2.Rn());
                List listA1 = m10.a1(entryRequestOfferHistoryV2.Tn(), new EnumC3590u[0]);
                C4448t.c(listA1);
                RealmString[] realmStringArr = (RealmString[]) listA1.toArray(new RealmString[0]);
                entryRequestOfferHistoryV3.po(new W<>(Arrays.copyOf(realmStringArr, realmStringArr.length)));
                entryRequestOfferHistoryV3.io(entryRequestOfferHistoryV2.Nn());
                entryRequestOfferHistoryV3.co(entryRequestOfferHistoryV2.Hn());
                List listA2 = m10.a1(entryRequestOfferHistoryV2.Zn(), new EnumC3590u[0]);
                C4448t.c(listA2);
                RealmString[] realmStringArr2 = (RealmString[]) listA2.toArray(new RealmString[0]);
                entryRequestOfferHistoryV3.vo(new W<>(Arrays.copyOf(realmStringArr2, realmStringArr2.length)));
                List listA3 = m10.a1(entryRequestOfferHistoryV2.In(), new EnumC3590u[0]);
                C4448t.c(listA3);
                RealmString[] realmStringArr3 = (RealmString[]) listA3.toArray(new RealmString[0]);
                entryRequestOfferHistoryV3.eo(new W<>(Arrays.copyOf(realmStringArr3, realmStringArr3.length)));
                entryRequestOfferHistoryV3.go(entryRequestOfferHistoryV2.Ln());
                entryRequestOfferHistoryV3.oo(entryRequestOfferHistoryV2.Sn());
                entryRequestOfferHistoryV3.mo(entryRequestOfferHistoryV2.Qn());
                List listA4 = m10.a1(entryRequestOfferHistoryV2.Yn(), new EnumC3590u[0]);
                C4448t.c(listA4);
                EntryRequestOfferHistoryTicketInfo[] entryRequestOfferHistoryTicketInfoArr = (EntryRequestOfferHistoryTicketInfo[]) listA4.toArray(new EntryRequestOfferHistoryTicketInfo[0]);
                entryRequestOfferHistoryV3.uo(new W<>(Arrays.copyOf(entryRequestOfferHistoryTicketInfoArr, entryRequestOfferHistoryTicketInfoArr.length)));
                EntryRequestFacilityMaster entryRequestFacilityMasterKn = entryRequestOfferHistoryV3.Kn();
                if (entryRequestFacilityMasterKn == null) {
                    EntryRequestFacilityMaster entryRequestFacilityMaster = (EntryRequestFacilityMaster) m10.x1(EntryRequestFacilityMaster.class).s("showId", Long.valueOf(entryRequestOfferHistoryV2.Un())).x();
                    entryRequestFacilityMasterKn = entryRequestFacilityMaster == null ? (EntryRequestFacilityMaster) m10.g1(EntryRequestFacilityMaster.class) : entryRequestFacilityMaster;
                }
                entryRequestOfferHistoryV3.fo(entryRequestFacilityMasterKn);
                EntryRequestFacilityMaster entryRequestFacilityMasterKn2 = entryRequestOfferHistoryV3.Kn();
                if (entryRequestFacilityMasterKn2 != null) {
                    entryRequestFacilityMasterKn2.Pn().n();
                    W<EntryRequestSeatTypeInfo> wQn2 = entryRequestFacilityMasterKn2.Qn();
                    Iterator<EntryRequestSeatTypeInfo> it = wQn2.iterator();
                    while (it.hasNext()) {
                        it.next().In().n();
                    }
                    wQn2.n();
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn3 = entryRequestOfferHistoryV2.Kn();
                    entryRequestFacilityMasterKn2.fo(entryRequestFacilityMasterKn3 != null ? entryRequestFacilityMasterKn3.Rn() : 0L);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn4 = entryRequestOfferHistoryV2.Kn();
                    ServiceSpot serviceSpot = null;
                    entryRequestFacilityMasterKn2.go(entryRequestFacilityMasterKn4 != null ? entryRequestFacilityMasterKn4.Sn() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn5 = entryRequestOfferHistoryV2.Kn();
                    entryRequestFacilityMasterKn2.ao(entryRequestFacilityMasterKn5 != null ? entryRequestFacilityMasterKn5.Nn() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn6 = entryRequestOfferHistoryV2.Kn();
                    if (entryRequestFacilityMasterKn6 == null || (wPn = entryRequestFacilityMasterKn6.Pn()) == null) {
                        w10 = new W<>();
                    } else {
                        List listA5 = m10.a1(wPn, new EnumC3590u[0]);
                        C4448t.e(listA5, "copyToRealm(...)");
                        SeatImage[] seatImageArr = (SeatImage[]) listA5.toArray(new SeatImage[0]);
                        w10 = new W<>(Arrays.copyOf(seatImageArr, seatImageArr.length));
                    }
                    entryRequestFacilityMasterKn2.co(w10);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn7 = entryRequestOfferHistoryV2.Kn();
                    entryRequestFacilityMasterKn2.Xn(entryRequestFacilityMasterKn7 != null ? entryRequestFacilityMasterKn7.Fn() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn8 = entryRequestOfferHistoryV2.Kn();
                    entryRequestFacilityMasterKn2.bo(entryRequestFacilityMasterKn8 != null ? entryRequestFacilityMasterKn8.On() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn9 = entryRequestOfferHistoryV2.Kn();
                    if (entryRequestFacilityMasterKn9 == null || (wQn = entryRequestFacilityMasterKn9.Qn()) == null) {
                        w11 = new W<>();
                    } else {
                        List listA6 = m10.a1(wQn, new EnumC3590u[0]);
                        C4448t.e(listA6, "copyToRealm(...)");
                        EntryRequestSeatTypeInfo[] entryRequestSeatTypeInfoArr = (EntryRequestSeatTypeInfo[]) listA6.toArray(new EntryRequestSeatTypeInfo[0]);
                        w11 = new W<>(Arrays.copyOf(entryRequestSeatTypeInfoArr, entryRequestSeatTypeInfoArr.length));
                    }
                    entryRequestFacilityMasterKn2.eo(w11);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn10 = entryRequestOfferHistoryV2.Kn();
                    entryRequestFacilityMasterKn2.Wn(entryRequestFacilityMasterKn10 != null ? entryRequestFacilityMasterKn10.c4() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn11 = entryRequestOfferHistoryV2.Kn();
                    entryRequestFacilityMasterKn2.jo(entryRequestFacilityMasterKn11 != null ? entryRequestFacilityMasterKn11.Vn() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn12 = entryRequestOfferHistoryV2.Kn();
                    entryRequestFacilityMasterKn2.ho(entryRequestFacilityMasterKn12 != null ? entryRequestFacilityMasterKn12.Tn() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn13 = entryRequestOfferHistoryV2.Kn();
                    entryRequestFacilityMasterKn2.io(entryRequestFacilityMasterKn13 != null ? entryRequestFacilityMasterKn13.Un() : null);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn14 = entryRequestOfferHistoryV2.Kn();
                    if (entryRequestFacilityMasterKn14 == null || (entertainmentLn = entryRequestFacilityMasterKn14.Ln()) == null) {
                        entertainment = null;
                    } else {
                        Entertainment entertainment2 = (Entertainment) m10.x1(Entertainment.class).s("id", Long.valueOf(entertainmentLn.getId())).x();
                        if (entertainment2 != null) {
                            EntertainmentConditionV7 entertainmentConditionV7Gn = entertainment2.Gn();
                            entertainmentLn.Yn(entertainmentConditionV7Gn != null ? (EntertainmentConditionV7) m10.N0(entertainmentConditionV7Gn) : null);
                        }
                        entertainment = (Entertainment) m10.b1(entertainmentLn, new EnumC3590u[0]);
                    }
                    entryRequestFacilityMasterKn2.Yn(entertainment);
                    EntryRequestFacilityMaster entryRequestFacilityMasterKn15 = entryRequestOfferHistoryV2.Kn();
                    if (entryRequestFacilityMasterKn15 != null && (serviceSpotMn = entryRequestFacilityMasterKn15.Mn()) != null) {
                        serviceSpot = (ServiceSpot) m10.b1(serviceSpotMn, new EnumC3590u[0]);
                    }
                    entryRequestFacilityMasterKn2.Zn(serviceSpot);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(io.realm.M m10, TicketGroupV3 ticketGroupV3, io.realm.M m11) {
        W<TicketGroupTicketV3> wGn;
        TicketGroupV3 ticketGroupV4 = (TicketGroupV3) m10.x1(TicketGroupV3.class).v("date", ticketGroupV3.Fn()).x();
        if (ticketGroupV4 == null || (wGn = ticketGroupV4.Gn()) == null) {
            m10.r1(ticketGroupV3);
        } else {
            wGn.addAll(ticketGroupV3.Gn());
        }
    }

    private final void v0(final GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponse) throws IOException {
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.h
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.w0(mC, getEntryRequestOfferHistoriesResponse, m10);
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

    private final void w(final List<? extends v<? extends TicketInfoV7, ? extends I0, Boolean>> tickets) throws IOException {
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.z
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.x(tickets, mC, m10);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(io.realm.M m10, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, io.realm.M m11) {
        Entertainment entertainment;
        C3483f0<EntryRequestOfferHistoryV2> c3483f0W = m10.x1(EntryRequestOfferHistoryV2.class).w();
        C4448t.c(c3483f0W);
        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : c3483f0W) {
            entryRequestOfferHistoryV2.Tn().n();
            entryRequestOfferHistoryV2.Zn().n();
            entryRequestOfferHistoryV2.In().n();
            entryRequestOfferHistoryV2.Yn().n();
            EntryRequestFacilityMaster entryRequestFacilityMasterKn = entryRequestOfferHistoryV2.Kn();
            if (entryRequestFacilityMasterKn != null) {
                entryRequestFacilityMasterKn.Pn().n();
                W<EntryRequestSeatTypeInfo> wQn = entryRequestFacilityMasterKn.Qn();
                Iterator<EntryRequestSeatTypeInfo> it = wQn.iterator();
                while (it.hasNext()) {
                    it.next().In().n();
                }
                wQn.n();
                entryRequestFacilityMasterKn.zn();
            }
        }
        c3483f0W.a();
        W<EntryRequestOfferHistoryV2> wFn = getEntryRequestOfferHistoriesResponseV2.Fn();
        ArrayList arrayList = new ArrayList();
        Iterator<EntryRequestOfferHistoryV2> it2 = wFn.iterator();
        while (it2.hasNext()) {
            EntryRequestFacilityMaster entryRequestFacilityMasterKn2 = it2.next().Kn();
            if (entryRequestFacilityMasterKn2 != null) {
                arrayList.add(entryRequestFacilityMasterKn2);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Entertainment entertainmentLn = ((EntryRequestFacilityMaster) it3.next()).Ln();
            if (entertainmentLn != null && (entertainment = (Entertainment) m10.x1(Entertainment.class).s("id", Long.valueOf(entertainmentLn.getId())).x()) != null) {
                Entertainment entertainment2 = (Entertainment) m10.N0(entertainment);
                entertainmentLn.Yn(entertainment2.Gn());
                entertainmentLn.Zn(entertainment2.Tn());
            }
        }
        m10.u1(getEntryRequestOfferHistoriesResponseV2.Fn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(List list, io.realm.M m10, io.realm.M m11) {
        boolean z10;
        ArrayList<v> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean z11 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            v vVar = (v) next;
            Integer numIo = ((TicketInfoV7) vVar.f()).io();
            if ((numIo != null ? numIo.intValue() : 1) > 1 && ((Boolean) vVar.h()).booleanValue()) {
                z11 = true;
            }
            if (z11) {
                arrayList.add(next);
            }
        }
        for (v vVar2 : arrayList) {
            for (Date date : g1.o((TicketInfoV7) vVar2.f())) {
                TicketGroupV3 ticketGroupV3 = (TicketGroupV3) m10.x1(TicketGroupV3.class).v("date", date).x();
                if (ticketGroupV3 == null) {
                    ticketGroupV3 = (TicketGroupV3) m10.g1(TicketGroupV3.class);
                    ticketGroupV3.Hn(date);
                }
                W<TicketGroupTicketV3> wGn = ticketGroupV3.Gn();
                if (wGn != null && wGn.isEmpty()) {
                    z10 = false;
                    break;
                }
                Iterator<TicketGroupTicketV3> it2 = wGn.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (C4448t.a(it2.next().Fn(), ((TicketInfoV7) vVar2.f()).Ln())) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (!z10) {
                    ticketGroupV3.Gn().add(new TicketGroupTicketV3(((TicketInfoV7) vVar2.f()).Ln(), ((I0) vVar2.g()).getValue(), ((Boolean) vVar2.h()).booleanValue(), null, 8, null));
                }
            }
        }
    }

    private final void x0(final TicketGroupResponseV3 ticketGroupResponse) throws IOException {
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.r
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.y0(ticketGroupResponse, mC, m10);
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

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0098  */
    private final GetTicketInfoRequest y(List<? extends TicketGroupTicketV3> tickets) {
        List listK;
        List listK2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : tickets) {
            I0 i0Gn = ((TicketGroupTicketV3) obj).Gn();
            Object arrayList = linkedHashMap.get(i0Gn);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(i0Gn, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        List list = (List) linkedHashMap.get(I0.QR_CODE_READING);
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(C4423q.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((TicketGroupTicketV3) it.next()).Fn());
            }
            listK = C4423q.b0(arrayList2);
            if (listK == null) {
                listK = C4423q.k();
            }
        } else {
            listK = C4423q.k();
        }
        List list2 = (List) linkedHashMap.get(I0.PURCHASE);
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(C4423q.v(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((TicketGroupTicketV3) it2.next()).Fn());
            }
            listK2 = C4423q.b0(arrayList3);
            if (listK2 == null) {
                listK2 = C4423q.k();
            }
        } else {
            listK2 = C4423q.k();
        }
        return new GetTicketInfoRequest(listK2, listK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(TicketGroupResponseV3 ticketGroupResponseV3, io.realm.M m10, io.realm.M m11) {
        Object next;
        W<TicketGroupV3> wFn = ticketGroupResponseV3.Fn();
        m10.x1(TicketGroupTicketV3.class).w().a();
        m10.x1(TicketGroupV3.class).w().a();
        ArrayList arrayList = new ArrayList();
        for (TicketGroupV3 ticketGroupV3 : wFn) {
            if (!ticketGroupV3.Gn().isEmpty()) {
                arrayList.add(ticketGroupV3);
            }
        }
        m10.s1(arrayList);
        C3483f0 c3483f0W = m10.x1(TicketInfoV7.class).w();
        C3483f0<TicketGroupTicketV3> c3483f0W2 = m10.x1(TicketGroupTicketV3.class).w();
        C4448t.e(c3483f0W2, "findAll(...)");
        for (TicketGroupTicketV3 ticketGroupTicketV3 : c3483f0W2) {
            C4448t.c(c3483f0W);
            Iterator<E> it = c3483f0W.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((TicketInfoV7) next).Ln(), ticketGroupTicketV3.Fn()));
            ticketGroupTicketV3.Jn((TicketInfoV7) next);
        }
    }

    public final void A(String encryptTicketNo) throws IOException {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        this.ctokenTicketService.deleteTicketGroup(encryptTicketNo).execute();
    }

    public final void B(final String encryptTicketNo, final String ticketName) throws IOException {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(ticketName, "ticketName");
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.u
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.C(mC, encryptTicketNo, ticketName, m10);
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

    public final void C0(List<? extends TicketGroupV3> ticketGroups, boolean isLoggedIn) throws IOException {
        C4448t.f(ticketGroups, "ticketGroups");
        for (TicketGroupTicketV3 ticketGroupTicketV3 : L(ticketGroups)) {
            if (isLoggedIn) {
                A(ticketGroupTicketV3.Fn());
            }
            i0(ticketGroupTicketV3.Fn());
            g0(this, C4423q.e(ticketGroupTicketV3.Fn()), false, 2, null);
        }
    }

    public final void D(String encryptTicketNo, EditTicketNameFormV3 editTicketNameForm) throws IOException {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(editTicketNameForm, "editTicketNameForm");
        this.ctokenTicketService.editTicketName(encryptTicketNo, editTicketNameForm).execute();
    }

    public final GetEntryRequestOfferHistoriesResponseV2 D0() throws ServerErrorException, IOException {
        List<TicketGroupV3> listS = S();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listS.iterator();
        while (it.hasNext()) {
            C4423q.B(arrayList, ((TicketGroupV3) it.next()).Gn());
        }
        ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((TicketGroupTicketV3) it2.next()).Fn());
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            return null;
        }
        GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2Body = this.ctokenTicketService.requestTicketEntryHistories(new TicketInfoForm(arrayList2)).execute().body();
        if (getEntryRequestOfferHistoriesResponseV2Body == null) {
            throw new ServerErrorException(null, null, 3, null);
        }
        v0(getEntryRequestOfferHistoriesResponseV2Body);
        return getEntryRequestOfferHistoriesResponseV2Body;
    }

    public final void E() throws ServerErrorException, IOException {
        TicketGroupResponseV3 ticketGroupResponseV3Body = this.ctokenTicketService.requestTicketGroups().execute().body();
        if (ticketGroupResponseV3Body == null) {
            throw new ServerErrorException(null, null, 3, null);
        }
        x0(ticketGroupResponseV3Body);
    }

    public final void E0(boolean isLoggedIn) throws ApiException, ServerErrorException, IOException {
        final List<TicketGroupV3> listS;
        if (isLoggedIn) {
            TicketGroupResponseV3 ticketGroupResponseV3Body = this.ctokenTicketService.requestTicketGroups().execute().body();
            if (ticketGroupResponseV3Body == null) {
                throw new ServerErrorException(null, null, 3, null);
            }
            x0(ticketGroupResponseV3Body);
            listS = ticketGroupResponseV3Body.Fn();
        } else {
            listS = S();
        }
        ApiException apiExceptionD = (isLoggedIn ? this : null) != null ? Q.d("TicketLogic", new String[]{"error.systemMaintenance.reservation.emergency", "error.systemMaintenance.reservation.planning"}, new Ka.a() { // from class: p8.w
            @Override // Ka.a
            public final Object invoke() {
                return C.F0(this.f50133a, listS);
            }
        }) : null;
        a0(isLoggedIn ? new d(this) : null);
        if (apiExceptionD != null) {
            throw apiExceptionD;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TicketGroupFetchResult F() {
        List<TicketGroupV3> listK;
        try {
            TicketGroupResponseV3 ticketGroupResponseV3Body = this.ctokenTicketService.requestTicketGroups().execute().body();
            TicketGroupUpdateError ticketGroupUpdateError = null;
            Object[] objArr = 0;
            if (ticketGroupResponseV3Body == null) {
                throw new ServerErrorException(null, null, 3, null);
            }
            x0(ticketGroupResponseV3Body);
            return new TicketGroupFetchResult(ticketGroupResponseV3Body.Fn(), ticketGroupUpdateError, 2, objArr == true ? 1 : 0);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            try {
                listK = S();
            } catch (CancellationException e12) {
                throw e12;
            } catch (Exception unused) {
                listK = C4423q.k();
            }
            return new TicketGroupFetchResult(listK, new TicketGroupUpdateError(EnumC4810f.FETCH_TICKET_GROUPS, e11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TicketReservationV2 G(final String receiptNo) throws IOException {
        C4448t.f(receiptNo, "receiptNo");
        final p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.p
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.H(mC, receiptNo, n10, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
            return (TicketReservationV2) n10.f47257a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final TicketGroupUpdateResult G0(Set<String> excludedTicketEncryptNos, TicketGroupFetchResult initialFetchResult) {
        C4448t.f(excludedTicketEncryptNos, "excludedTicketEncryptNos");
        return new C4808d(new e(this), new l() { // from class: p8.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C.H0(this.f50116a, (List) obj);
            }
        }, new Ka.a() { // from class: p8.m
            @Override // Ka.a
            public final Object invoke() {
                return C.J0(this.f50117a);
            }
        }, null, 8, null).a(excludedTicketEncryptNos, initialFetchResult);
    }

    public final GetEntryRequestOfferHistoriesResponseV2 I() throws IOException {
        List<TicketGroupV3> listS = S();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listS.iterator();
        while (it.hasNext()) {
            C4423q.B(arrayList, ((TicketGroupV3) it.next()).Gn());
        }
        ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((TicketGroupTicketV3) it2.next()).Fn());
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            return null;
        }
        return this.ctokenTicketService.requestTicketEntryHistories(new TicketInfoForm(arrayList2)).execute().body();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final CtokenTicketService getCtokenTicketService() {
        return this.ctokenTicketService;
    }

    public final List<TicketGroupTicketV3> L(List<? extends TicketGroupV3> ticketGroups) {
        C4448t.f(ticketGroups, "ticketGroups");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ticketGroups.iterator();
        while (it.hasNext()) {
            C4423q.B(arrayList, ((TicketGroupV3) it.next()).Gn());
        }
        return m.Q(m.y(m.w(C4423q.Y(arrayList), new l() { // from class: p8.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C.M((TicketGroupTicketV3) obj);
            }
        }), new l() { // from class: p8.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C.N((TicketGroupTicketV3) obj));
            }
        }));
    }

    public final Set<String> L0(final List<? extends TicketReservationV2> reservations) {
        C4448t.f(reservations, "reservations");
        ArrayList arrayList = new ArrayList(C4423q.v(reservations, 10));
        for (TicketReservationV2 ticketReservationV2 : reservations) {
            arrayList.add(new TicketGroupTicketV3(ticketReservationV2.Hn(), I0.PURCHASE.getValue(), ticketReservationV2.getOwner(), null, 8, null));
        }
        return D.a(arrayList, new l() { // from class: p8.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C.M0(this.f50109a, reservations, (List) obj);
            }
        });
    }

    public final void N0(List<String> encryptTicketNoList) throws ServerErrorException, IOException {
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        List<String> list = !encryptTicketNoList.isEmpty() ? encryptTicketNoList : null;
        if (list != null) {
            GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2Body = this.ctokenTicketService.requestTicketEntryHistories(new TicketInfoForm(list)).execute().body();
            if (getEntryRequestOfferHistoriesResponseV2Body == null) {
                throw new ServerErrorException(null, null, 3, null);
            }
            if (getEntryRequestOfferHistoriesResponseV2Body.Fn().isEmpty()) {
                f0(encryptTicketNoList, false);
            } else {
                t0(getEntryRequestOfferHistoriesResponseV2Body);
            }
        }
    }

    public final String O(String encryptTicketNo) throws IOException {
        String strEj;
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        io.realm.M mC = B0.f46809a.c();
        try {
            TicketInfoV7 ticketInfoV7 = (TicketInfoV7) mC.x1(TicketInfoV7.class).t("encryptTicketNo", encryptTicketNo).x();
            if (ticketInfoV7 == null || (strEj = ticketInfoV7.ej()) == null) {
                strEj = "";
            } else {
                G g10 = G.f62060a;
            }
            Ia.b.a(mC, null);
            return strEj;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void O0(UpdateTicketGroupUseDateRequest updateTicketGroupUseDateRequest) throws IOException {
        C4448t.f(updateTicketGroupUseDateRequest, "updateTicketGroupUseDateRequest");
        this.ctokenTicketService.updateTicketGroupUseDate(updateTicketGroupUseDateRequest).execute();
    }

    public final List<String> P() throws IOException {
        io.realm.M mC = B0.f46809a.c();
        try {
            C3483f0 c3483f0W = mC.x1(TicketGroupV3.class).w();
            C4448t.e(c3483f0W, "findAll(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<E> it = c3483f0W.iterator();
            while (it.hasNext()) {
                C4423q.B(arrayList, ((TicketGroupV3) it.next()).Gn());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) obj;
                C4448t.c(ticketGroupTicketV3);
                if (g1.v(ticketGroupTicketV3)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(C4423q.v(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((TicketGroupTicketV3) it2.next()).Fn());
            }
            List<String> listB0 = C4423q.b0(arrayList3);
            Ia.b.a(mC, null);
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

    public final void P0(List<? extends TicketGroupTicketV3> tickets) {
        C4448t.f(tickets, "tickets");
        D.a(tickets, new l() { // from class: p8.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C.Q0(this.f50118a, (List) obj);
            }
        });
    }

    public final TicketGroupTicketV3 Q(String encryptTicketNo, I0 ownershipType) throws IOException {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(ownershipType, "ownershipType");
        io.realm.M mC = B0.f46809a.c();
        try {
            TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) mC.x1(TicketGroupTicketV3.class).t("encryptTicketNo", encryptTicketNo).t("ticketOwnershipTypeValue", ownershipType.getValue()).x();
            TicketGroupTicketV3 ticketGroupTicketV4 = ticketGroupTicketV3 != null ? (TicketGroupTicketV3) mC.N0(ticketGroupTicketV3) : null;
            Ia.b.a(mC, null);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final TicketGroupV3 R(Date date) throws IOException {
        C4448t.f(date, "date");
        p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
        io.realm.M mC = B0.f46809a.c();
        try {
            TicketGroupV3 ticketGroupV3 = (TicketGroupV3) mC.x1(TicketGroupV3.class).v("date", date).x();
            if (ticketGroupV3 != null) {
                Z zN0 = mC.N0(ticketGroupV3);
                TicketGroupV3 ticketGroupV4 = (TicketGroupV3) zN0;
                W<TicketGroupTicketV3> wGn = ticketGroupV4.Gn();
                ArrayList arrayList = new ArrayList();
                for (TicketGroupTicketV3 ticketGroupTicketV3 : wGn) {
                    if (ticketGroupTicketV3.Hn() != null) {
                        arrayList.add(ticketGroupTicketV3);
                    }
                }
                TicketGroupTicketV3[] ticketGroupTicketV3Arr = (TicketGroupTicketV3[]) arrayList.toArray(new TicketGroupTicketV3[0]);
                ticketGroupV4.In(new W<>(Arrays.copyOf(ticketGroupTicketV3Arr, ticketGroupTicketV3Arr.length)));
                n10.f47257a = g1.i((TicketGroupV3) zN0) ? zN0 : 0;
                G g10 = G.f62060a;
            }
            Ia.b.a(mC, null);
            return (TicketGroupV3) n10.f47257a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final F R0(TicketInfoV7 ticketInfo, N selectedPark, p246sa.f scanType) {
        F fS0;
        C4448t.f(ticketInfo, "ticketInfo");
        C4448t.f(scanType, "scanType");
        int i10 = b.f50072b[scanType.ordinal()];
        if (i10 == 1) {
            return T0(ticketInfo);
        }
        if (i10 == 2 || i10 == 3) {
            return g1.s(ticketInfo) ? F.TO_REGISTER_VALIDATE_DAY : F.TO_REGISTER_CURRENT_DAY;
        }
        if (selectedPark == null || (fS0 = S0(ticketInfo, selectedPark)) == null) {
            throw new IllegalArgumentException();
        }
        return fS0;
    }

    public final List<TicketGroupV3> S() throws IOException {
        C4423q.k();
        io.realm.M mC = B0.f46809a.c();
        try {
            List<TicketGroupV3> listW0 = mC.W0(mC.x1(TicketGroupV3.class).N("date", EnumC3501i0.ASCENDING).w());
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

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [T, java.util.ArrayList, java.util.Collection] */
    public final List<Date> T(boolean excludeReading) throws IOException {
        Calendar calendar = Calendar.getInstance();
        C4448t.e(calendar, "getInstance(...)");
        Calendar calendarE = C5715e.e(calendar);
        Calendar calendar2 = Calendar.getInstance();
        p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
        n10.f47257a = C4423q.k();
        io.realm.M mC = B0.f46809a.c();
        try {
            C3483f0<TicketGroupV3> c3483f0W = mC.x1(TicketGroupV3.class).w();
            if (c3483f0W != null) {
                ArrayList arrayList = new ArrayList(C4423q.v(c3483f0W, 10));
                for (TicketGroupV3 ticketGroupV3A : c3483f0W) {
                    if (excludeReading) {
                        C4448t.c(ticketGroupV3A);
                        ticketGroupV3A = g1.a(ticketGroupV3A);
                    }
                    arrayList.add(ticketGroupV3A);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (g1.i((TicketGroupV3) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(C4423q.v(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((TicketGroupV3) it.next()).Fn());
                }
                ?? arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    calendar2.setTime((Date) obj2);
                    C4448t.e(calendar2, "apply(...)");
                    if (!C5715e.b(calendar2, calendarE)) {
                        arrayList4.add(obj2);
                    }
                }
                n10.f47257a = arrayList4;
                G g10 = G.f62060a;
            }
            Ia.b.a(mC, null);
            return (List) n10.f47257a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<TicketGroupTicketV3> V(List<String> encryptTicketNos) throws IOException {
        C4448t.f(encryptTicketNos, "encryptTicketNos");
        io.realm.M mC = B0.f46809a.c();
        try {
            List<TicketGroupTicketV3> listW0 = mC.W0(mC.x1(TicketGroupTicketV3.class).B("encryptTicketNo", (String[]) encryptTicketNos.toArray(new String[0])).w());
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

    public final p246sa.m W() throws IOException {
        boolean Z10 = Z(N.TDL);
        boolean Z11 = Z(N.TDS);
        if (Z10 && Z11) {
            return p246sa.m.TDL_TDS;
        }
        if (Z10) {
            return p246sa.m.TDL_ONLY;
        }
        return Z11 ? p246sa.m.TDS_ONLY : p246sa.m.NONE;
    }

    public final List<Date> X() throws IOException {
        List<EntryRequestOfferHistoryV2> listK = K();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (Y0.c((EntryRequestOfferHistoryV2) obj) == g.WIN) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Date dateHn = ((EntryRequestOfferHistoryV2) it.next()).Hn();
            if (dateHn != null) {
                arrayList2.add(dateHn);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0159  */
    /* JADX WARN: Multi-variable type inference failed */
    public final List<WinningEntryRequest> Y() throws IOException {
        EntryRequestSeatTypeInfo entryRequestSeatTypeInfo;
        String strFn;
        W<SeatImage> wPn;
        SeatImage next;
        W<EntryRequestSeatTypeInfo> wQn;
        EntryRequestSeatTypeInfo next2;
        List<EntryRequestOfferHistoryV2> listK = K();
        ArrayList<EntryRequestOfferHistoryV2> arrayList = new ArrayList();
        for (Object obj : listK) {
            if (Y0.c((EntryRequestOfferHistoryV2) obj) == g.WIN) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : arrayList) {
            Object winningEntryRequest = null;
            if (entryRequestOfferHistoryV2.Jn().isEmpty()) {
                EntryRequestFacilityMaster entryRequestFacilityMasterKn = entryRequestOfferHistoryV2.Kn();
                EntryRequestFacilityMaster entryRequestFacilityMasterKn2 = entryRequestOfferHistoryV2.Kn();
                if (entryRequestFacilityMasterKn2 == null || (wQn = entryRequestFacilityMasterKn2.Qn()) == null) {
                    entryRequestSeatTypeInfo = null;
                } else {
                    Iterator<EntryRequestSeatTypeInfo> it = wQn.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                    } while (next2.Kn() != entryRequestOfferHistoryV2.Sn());
                    entryRequestSeatTypeInfo = next2;
                }
                long jRn = entryRequestFacilityMasterKn != null ? entryRequestFacilityMasterKn.Rn() : 0L;
                String strWn = entryRequestOfferHistoryV2.Wn();
                String str = strWn == null ? "" : strWn;
                String strGn = entryRequestOfferHistoryV2.Gn();
                String str2 = strGn == null ? "" : strGn;
                String strMn = entryRequestOfferHistoryV2.Mn();
                String str3 = strMn == null ? "" : strMn;
                Entertainment entertainmentLn = entryRequestFacilityMasterKn != null ? entryRequestFacilityMasterKn.Ln() : null;
                String strSn = entryRequestFacilityMasterKn != null ? entryRequestFacilityMasterKn.Sn() : null;
                Date dateHn = entryRequestOfferHistoryV2.Hn();
                Date dateNn = entryRequestOfferHistoryV2.Nn();
                String strTn = entryRequestFacilityMasterKn != null ? entryRequestFacilityMasterKn.Tn() : null;
                Integer numQn = entryRequestOfferHistoryV2.Qn();
                int iIntValue = numQn != null ? numQn.intValue() : 0;
                Integer numAo = entryRequestOfferHistoryV2.ao();
                int iIntValue2 = numAo != null ? numAo.intValue() : 0;
                Integer numFn = entryRequestOfferHistoryV2.Fn();
                int iIntValue3 = numFn != null ? numFn.intValue() : 0;
                String strJn = entryRequestSeatTypeInfo != null ? entryRequestSeatTypeInfo.Jn() : null;
                W<RealmString> wTn = entryRequestOfferHistoryV2.Tn();
                ArrayList arrayList3 = new ArrayList(C4423q.v(wTn, 10));
                Iterator<RealmString> it2 = wTn.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(it2.next().Fn());
                }
                if (entryRequestFacilityMasterKn == null || (wPn = entryRequestFacilityMasterKn.Pn()) == null) {
                    strFn = null;
                } else {
                    Iterator<SeatImage> it3 = wPn.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                    } while (!C4448t.a(next.Gn(), entryRequestOfferHistoryV2.Rn()));
                    SeatImage seatImage = next;
                    if (seatImage != null) {
                        strFn = seatImage.Fn();
                    } else {
                        strFn = null;
                    }
                }
                winningEntryRequest = new WinningEntryRequest(jRn, str, str2, str3, entertainmentLn, strSn, dateHn, dateNn, strTn, iIntValue, iIntValue2, iIntValue3, strJn, arrayList3, strFn, entryRequestFacilityMasterKn != null ? entryRequestFacilityMasterKn.Vn() : null, C4423q.T0(entryRequestOfferHistoryV2.Yn(), new c()), entryRequestOfferHistoryV2.Ln(), entryRequestOfferHistoryV2.Kn());
            }
            if (winningEntryRequest != null) {
                arrayList2.add(winningEntryRequest);
            }
        }
        return arrayList2;
    }

    public final boolean Z(N parkType) throws IOException {
        W<TicketGroupTicketV3> wGn;
        W<TicketGroupTicketV3> wGn2;
        W<TicketGroupTicketV3> wGn3;
        Date dateB = r.b();
        int i10 = parkType == null ? -1 : b.f50071a[parkType.ordinal()];
        if (i10 == 1) {
            TicketGroupV3 ticketGroupV3R = R(dateB);
            if (ticketGroupV3R != null && (wGn = ticketGroupV3R.Gn()) != null && !wGn.isEmpty()) {
                Iterator<TicketGroupTicketV3> it = wGn.iterator();
                while (it.hasNext()) {
                    TicketInfoV7 ticketInfoV7Hn = it.next().Hn();
                    if (ticketInfoV7Hn != null && g1.F(ticketInfoV7Hn)) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (i10 != 2) {
            TicketGroupV3 ticketGroupV3R2 = R(dateB);
            if (ticketGroupV3R2 != null && (wGn3 = ticketGroupV3R2.Gn()) != null && !wGn3.isEmpty()) {
                Iterator<TicketGroupTicketV3> it2 = wGn3.iterator();
                while (it2.hasNext()) {
                    TicketInfoV7 ticketInfoV7Hn2 = it2.next().Hn();
                    if (ticketInfoV7Hn2 != null && g1.D(ticketInfoV7Hn2)) {
                        return true;
                    }
                }
            }
            return false;
        }
        TicketGroupV3 ticketGroupV3R3 = R(dateB);
        if (ticketGroupV3R3 != null && (wGn2 = ticketGroupV3R3.Gn()) != null && !wGn2.isEmpty()) {
            Iterator<TicketGroupTicketV3> it3 = wGn2.iterator();
            while (it3.hasNext()) {
                TicketInfoV7 ticketInfoV7Hn3 = it3.next().Hn();
                if (ticketInfoV7Hn3 != null && g1.G(ticketInfoV7Hn3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b0(Date targetDate, boolean preDelete, I0 ownershipType, boolean isOwner, TicketInfoV7 ticketInfo) throws IOException {
        boolean z10;
        W<TicketGroupTicketV3> wGn;
        C4448t.f(targetDate, "targetDate");
        C4448t.f(ownershipType, "ownershipType");
        C4448t.f(ticketInfo, "ticketInfo");
        String strLn = ticketInfo.Ln();
        TicketGroupV3 ticketGroupV3R = R(targetDate);
        TicketGroupTicketV3 ticketGroupTicketV3 = null;
        if (ticketGroupV3R != null && (wGn = ticketGroupV3R.Gn()) != null) {
            for (TicketGroupTicketV3 ticketGroupTicketV4 : wGn) {
                if (C4448t.a(ticketGroupTicketV4.Fn(), strLn)) {
                    ticketGroupTicketV3 = ticketGroupTicketV4;
                    break;
                }
            }
            ticketGroupTicketV3 = ticketGroupTicketV3;
        }
        boolean z11 = true;
        if (preDelete) {
            if (ticketGroupTicketV3 == null || !g1.x(ticketGroupTicketV3)) {
                i0(strLn);
            } else {
                k0(targetDate, strLn);
            }
        }
        if (preDelete || ticketGroupTicketV3 == null) {
            z10 = isOwner;
            u(new TicketGroupV3(targetDate, new W(new TicketGroupTicketV3(strLn, ownershipType.getValue(), z10, null, 8, null))));
        } else {
            z11 = false;
            z10 = isOwner;
        }
        List<? extends TicketInfoV7> listE = C4423q.e(ticketInfo);
        ArrayList arrayList = new ArrayList(C4423q.v(listE, 10));
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(new v((TicketInfoV7) it.next(), ownershipType, Boolean.valueOf(z10)));
        }
        w(arrayList);
        z0(listE);
        return z11;
    }

    public final List<String> c0(List<? extends TicketReservationV2> ticketReservations) throws IOException {
        C4448t.f(ticketReservations, "ticketReservations");
        List<RegisterTicketGroupV3> listE = INSTANCE.e(ticketReservations, P());
        if (!listE.isEmpty()) {
            d0(new RegisterTicketGroupRequestV3(listE));
            r0(listE, ticketReservations);
        }
        ArrayList arrayList = new ArrayList(C4423q.v(listE, 10));
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(((RegisterTicketGroupV3) it.next()).getEncryptTicketNo());
        }
        return arrayList;
    }

    public final void d0(RegisterTicketGroupRequestV3 registerTicketGroupRequestV3) throws IOException {
        C4448t.f(registerTicketGroupRequestV3, "registerTicketGroupRequestV3");
        this.authorizationTicketService.registerTicketGroup(registerTicketGroupRequestV3).execute();
    }

    public final boolean e0(boolean preDelete, I0 ownershipType, boolean isOwner, TicketInfoV7 ticketInfo, List<? extends Date> targetDateList) throws IOException {
        boolean z10;
        W<TicketGroupTicketV3> wGn;
        C4448t.f(ownershipType, "ownershipType");
        C4448t.f(ticketInfo, "ticketInfo");
        C4448t.f(targetDateList, "targetDateList");
        String strLn = ticketInfo.Ln();
        if (preDelete) {
            i0(strLn);
        }
        boolean z11 = false;
        for (Date date : targetDateList) {
            TicketGroupV3 ticketGroupV3R = R(date);
            if (ticketGroupV3R != null && (wGn = ticketGroupV3R.Gn()) != null && !wGn.isEmpty()) {
                Iterator<TicketGroupTicketV3> it = wGn.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = isOwner;
                        u(new TicketGroupV3(date, new W(new TicketGroupTicketV3(strLn, ownershipType.getValue(), z10, null, 8, null))));
                        z11 = true;
                        break;
                        break;
                    }
                    if (C4448t.a(it.next().Fn(), strLn)) {
                        z10 = isOwner;
                        break;
                    }
                }
            } else {
                z10 = isOwner;
                u(new TicketGroupV3(date, new W(new TicketGroupTicketV3(strLn, ownershipType.getValue(), z10, null, 8, null))));
                z11 = true;
                break;
            }
            isOwner = z10;
        }
        z0(C4423q.e(ticketInfo));
        return z11;
    }

    public final void f0(final List<String> encryptTicketNoList, final boolean checkRelatedTicket) throws IOException {
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        if (encryptTicketNoList.isEmpty()) {
            return;
        }
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.v
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.h0(mC, encryptTicketNoList, checkRelatedTicket, m10);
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

    public final void i0(final String encryptTicketNo) throws IOException {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.y
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.j0(mC, encryptTicketNo, m10);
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

    public final void m0(String encryptTicketNo) throws IOException {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        this.ctokenTicketService.requestOpenTicketsChangeAbility(encryptTicketNo).execute();
    }

    public final OpenTicketOrderResponse n0(String encryptTicketNo, Date targetDate, J openTicketParkType) throws ServerErrorException {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(targetDate, "targetDate");
        C4448t.f(openTicketParkType, "openTicketParkType");
        OpenTicketOrderResponse openTicketOrderResponseBody = this.authorizationTicketService.requestOpenTicketsInventoryOrder(new OpenTicketOrderRequest(encryptTicketNo, targetDate, openTicketParkType.getValue())).execute().body();
        if (openTicketOrderResponseBody != null) {
            return openTicketOrderResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final OpenTicketSearchResponse o0(String encryptTicketNo, J openTicketParkType) throws ServerErrorException {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(openTicketParkType, "openTicketParkType");
        OpenTicketSearchResponse pVarBody = this.ctokenTicketService.requestOpenTicketsInventorySearch(new OpenTicketSearchRequest(encryptTicketNo, openTicketParkType.getValue())).execute().body();
        if (pVarBody != null) {
            return pVarBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final GetQPlatformLicenseResponse p0() throws ServerErrorException {
        GetQPlatformLicenseResponse getQPlatformLicenseResponseBody = this.ticketService.requestQPlatformLicense().execute().body();
        if (getQPlatformLicenseResponseBody != null) {
            return getQPlatformLicenseResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final GetTicketInfoResponseV7 q0(GetTicketInfoRequest ticketInfoForm) throws ServerErrorException {
        C4448t.f(ticketInfoForm, "ticketInfoForm");
        GetTicketInfoResponseV7 c0778gBody = this.ctokenIfNeedTicketService.requestTickets(ticketInfoForm).execute().body();
        if (c0778gBody != null) {
            return c0778gBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void s0(List<? extends TicketReservationV2> reservations, GetTicketInfoResponseV7 response) throws IOException {
        Object next;
        C4448t.f(reservations, "reservations");
        C4448t.f(response, "response");
        for (TicketInfoV7 ticketInfoV7 : response.a()) {
            Iterator<T> it = reservations.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((TicketReservationV2) next).Hn(), ticketInfoV7.Ln()));
            TicketReservationV2 ticketReservationV2 = (TicketReservationV2) next;
            Date dateGo = ticketInfoV7.go();
            if (dateGo == null) {
                dateGo = new Date(0L);
            }
            Date date = dateGo;
            boolean owner = true;
            boolean z10 = !g1.r(ticketInfoV7);
            I0 i10 = I0.PURCHASE;
            if (ticketReservationV2 != null) {
                owner = ticketReservationV2.getOwner();
            }
            C c10 = this;
            c10.b0(date, z10, i10, owner, ticketInfoV7);
            this = c10;
        }
        this.z0(response.b());
    }

    public final void t0(final GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponse) throws IOException {
        C4448t.f(getEntryRequestOfferHistoriesResponse, "getEntryRequestOfferHistoriesResponse");
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.k
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.u0(getEntryRequestOfferHistoriesResponse, mC, m10);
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

    public final TicketScanResponseV3 z(EnumC1431b scene, TicketScanRequest ticketScanRequest) throws ServerErrorException {
        C4448t.f(scene, "scene");
        C4448t.f(ticketScanRequest, "ticketScanRequest");
        TicketScanResponseV3 ticketScanResponseV3Body = this.ctokenIfNeedTicketService.decodeQRCode(scene, ticketScanRequest).execute().body();
        if (ticketScanResponseV3Body != null) {
            return ticketScanResponseV3Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void z0(final List<? extends TicketInfoV7> ticketInfoList) throws IOException {
        C4448t.f(ticketInfoList, "ticketInfoList");
        final io.realm.M mC = B0.f46809a.c();
        try {
            mC.k1(new io.realm.M.a() { // from class: p8.x
                @Override // io.realm.M.a
                public final void a(io.realm.M m10) {
                    C.B0(ticketInfoList, mC, m10);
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
}
