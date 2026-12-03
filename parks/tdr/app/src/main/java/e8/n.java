package e8;

import D7.OnlineCheckinFormV4;
import D7.OnlineCheckinGroupAssignRequest;
import D7.OnlineCheckinUnlockFormV3;
import D7.RecordClientGeneralLogRequest;
import G7.OnlineCheckinDeviceResponse;
import G7.OnlineCheckinKeyResponseV4;
import G7.OnlineCheckinKeyStatusResponseV4;
import G7.OnlineCheckinResponseV4;
import O7.EnumC0707f;
import O7.EnumC0729v;
import O7.G;
import O7.OnlineCheckinDevice;
import O7.OnlineCheckinHotelStay;
import O7.OnlineCheckinKeyData;
import O7.OnlineCheckinKeyStatus;
import android.content.Context;
import android.util.Base64;
import io.realm.C1508f0;
import io.realm.M;
import io.realm.W;
import io.realm.Z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.R$array;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import jp.tokyodisneyresort.portalapp.domain.apis.ETagOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.LastModifiedOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.OnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupRegistrationResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.LocationType;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import jp.tokyodisneyresort.portalapp.exceptions.SmartKeySaveException;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.s;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.t;
import x8.V2;
import ya.Y0;

/* JADX INFO: compiled from: OnlineCheckInLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 ¦\u00012\u00020\u0001:\u0002§\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ)\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010+\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J'\u00105\u001a\u00020.2\u0006\u00103\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00104\u001a\u00020!H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00108\u001a\b\u0012\u0004\u0012\u0002070\u0010¢\u0006\u0004\b8\u00109J\u0015\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b=\u0010>J\u001d\u0010B\u001a\u00020\u00182\u0006\u0010?\u001a\u00020.2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u001d\u0010E\u001a\u00020D2\u0006\u00103\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0004\bH\u0010IJ\u0017\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u0004\u0018\u00010\u00112\b\u0010O\u001a\u0004\u0018\u00010.¢\u0006\u0004\bP\u0010QJ'\u0010S\u001a\u0004\u0018\u00010\u00112\u0006\u00103\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020!¢\u0006\u0004\bS\u0010TJ\u001f\u0010V\u001a\u0004\u0018\u00010\u00112\u0006\u00103\u001a\u00020.2\u0006\u0010U\u001a\u00020.¢\u0006\u0004\bV\u0010WJ\u0013\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\bX\u00109J\u0015\u0010Y\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\bY\u0010ZJ\u001d\u0010\\\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010[\u001a\u00020G¢\u0006\u0004\b\\\u0010]J\u001d\u0010_\u001a\u00020\u00182\u0006\u0010O\u001a\u00020.2\u0006\u0010^\u001a\u00020<¢\u0006\u0004\b_\u0010`J%\u0010c\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u00112\u0006\u0010b\u001a\u00020D¢\u0006\u0004\bc\u0010dJ\u0013\u0010e\u001a\b\u0012\u0004\u0012\u00020!0\u0010¢\u0006\u0004\be\u00109J)\u0010i\u001a\u00020h2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\bi\u0010jJ'\u0010n\u001a\b\u0012\u0004\u0012\u00020m0\u00102\b\u0010O\u001a\u0004\u0018\u00010.2\b\u0010l\u001a\u0004\u0018\u00010k¢\u0006\u0004\bn\u0010oJ\u0015\u0010q\u001a\u00020m2\u0006\u0010O\u001a\u00020p¢\u0006\u0004\bq\u0010rJ\u0015\u0010t\u001a\u00020s2\u0006\u0010O\u001a\u00020p¢\u0006\u0004\bt\u0010uJ'\u0010z\u001a\u00020y2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010w\u001a\u00020v2\b\u0010x\u001a\u0004\u0018\u00010.¢\u0006\u0004\bz\u0010{J\u0015\u0010|\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b|\u0010ZJ\u0016\u0010\u007f\u001a\u00020~2\u0006\u0010}\u001a\u00020.¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001d\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00012\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001a\u0010\u0087\u0001\u001a\u00020\u00182\b\u0010\u0086\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001b\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0083\u00012\u0006\u0010}\u001a\u00020.¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0010\u0010\u008b\u0001\u001a\u00020\u0018¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001a\u0010\u008f\u0001\u001a\u00020\u00182\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J&\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00182\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010.2\u0007\u0010\u0092\u0001\u001a\u00020p¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001a\u0010\u0095\u0001\u001a\u00020\u00182\b\u0010O\u001a\u0004\u0018\u00010.¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0097\u0001\u001a\u00020\u00182\u0007\u0010\u0091\u0001\u001a\u00020.¢\u0006\u0006\b\u0097\u0001\u0010\u0096\u0001J$\u0010\u0098\u0001\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u00010.2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0019\u0010\u009b\u0001\u001a\u00020\u00182\u0007\u0010\u009a\u0001\u001a\u00020.¢\u0006\u0006\b\u009b\u0001\u0010\u0096\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001¨\u0006¨\u0001"}, d2 = {"Le8/n;", "Le8/p;", "Ljp/tokyodisneyresort/portalapp/domain/apis/OnlineCheckInService;", "onlineCheckInService", "Ljp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService;", "lastModifiedOnlineCheckInService", "Ljp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService;", "eTagOnlineCheckInService", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService;", "authOnlineCheckInService", "Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "clientAnalyticsService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/OnlineCheckInService;Ljp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService;Ljp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService;Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService;Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;)V", "LO7/v;", "hotelCode", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "F", "(LO7/v;)Ljava/util/List;", "Landroid/content/Context;", "context", "LO7/F;", "onlineCheckInOwnerKeyStatusList", "Lza/G;", "n0", "(Landroid/content/Context;Ljava/util/List;)V", "onlineCheckInNotOwnerKeyStatusList", "l0", "localSmartKeyData", "onlineCheckInKeyStatus", "w", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;LO7/F;)V", "Ljava/util/Date;", "startDate", "endDate", "C", "(Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;", "LO7/E;", "onlineCheckInKeyData", "", "f0", "(Landroid/content/Context;LO7/E;)J", "keyId", "x", "(Landroid/content/Context;J)V", "", "responsePosData", "", "J", "(Ljava/lang/String;)[B", "receiptNo", "date", "t", "(Ljava/lang/String;LO7/v;Ljava/util/Date;)Ljava/lang/String;", "LO7/B;", "Y", "()Ljava/util/List;", "LD7/q;", "onlineCheckInFormV4", "LG7/n;", "P", "(LD7/q;)LG7/n;", "checkedInId", "Lx8/q;", "checkInDevice", "Q", "(Ljava/lang/String;Lx8/q;)V", "LG7/l;", "b0", "(Ljava/lang/String;LO7/v;)LG7/l;", "LG7/m;", "e0", "()LG7/m;", "LD7/s;", "onlineCheckInUnlockFormV3", "Ljava/lang/Void;", "R", "(LD7/s;)Ljava/lang/Void;", "id", "K", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "useDate", "L", "(Ljava/lang/String;LO7/v;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "hotelCodeValue", "N", "(Ljava/lang/String;Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "M", "A", "(Landroid/content/Context;)V", "onlineCheckInKeyStatusResponseV4", "k0", "(Landroid/content/Context;LG7/m;)V", "onlineCheckInResponseV4", "s0", "(Ljava/lang/String;LG7/n;)V", "smartKey", "onlineCheckInKeyResponseV4", "r0", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;LG7/l;)V", "O", "oldSmartKeyDataList", "updateSmartKeyDataList", "Lx8/V2;", "H", "(Ljava/util/List;Ljava/util/List;)Lx8/V2;", "Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "locationType", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "E", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;)Ljava/util/List;", "", "D", "(I)Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "G", "(I)Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "Lu8/c;", "smartKeyMovieType", "folder", "", "o", "(Landroid/content/Context;Lu8/c;Ljava/lang/String;)Z", "W", "reservationNumber", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/OnlineCheckinGroupResponse;", "c0", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/OnlineCheckinGroupResponse;", "LD7/r;", "onlineCheckInGroupAssignRequest", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "d0", "(LD7/r;)Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "g0", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "I", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "y", "()V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "reservationHistoriesResponse", "i0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;)V", "smartKeyId", "noticeId", "U", "(Ljava/lang/String;I)Lza/G;", "S", "(Ljava/lang/String;)V", "p0", "u", "(Ljava/lang/String;LO7/v;)V", "textLog", "Z", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/OnlineCheckInService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService;", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService;", "e", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService;", "f", "Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "g", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n implements p {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final OnlineCheckInService onlineCheckInService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LastModifiedOnlineCheckInService lastModifiedOnlineCheckInService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ETagOnlineCheckInService eTagOnlineCheckInService;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AuthorizationOnlineCheckInService authOnlineCheckInService;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ClientAnalyticsService clientAnalyticsService;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Integer.valueOf(((OnlineCheckinGuide) t).en()), Integer.valueOf(((OnlineCheckinGuide) t2).en()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((HotelReservationV2) t).pn(), ((HotelReservationV2) t2).pn());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((NehopsHotelReservation) t).ln(), ((NehopsHotelReservation) t2).ln());
        }
    }

    /* JADX INFO: renamed from: e8.n$e, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInLogic.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"e8/n$e", "", "", "reservationNumber", "", "LO7/D;", "hotelStays", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OnlineCheckInMergedHotelStays {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String reservationNumber;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final List<OnlineCheckinHotelStay> hotelStays;

        public OnlineCheckInMergedHotelStays(String str, List<OnlineCheckinHotelStay> list) {
            t.f(str, "reservationNumber");
            t.f(list, "hotelStays");
            this.reservationNumber = str;
            this.hotelStays = list;
        }

        public final List<OnlineCheckinHotelStay> a() {
            return this.hotelStays;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getReservationNumber() {
            return this.reservationNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnlineCheckInMergedHotelStays)) {
                return false;
            }
            OnlineCheckInMergedHotelStays onlineCheckInMergedHotelStays = (OnlineCheckInMergedHotelStays) other;
            return t.a(this.reservationNumber, onlineCheckInMergedHotelStays.reservationNumber) && t.a(this.hotelStays, onlineCheckInMergedHotelStays.hotelStays);
        }

        public int hashCode() {
            return (this.reservationNumber.hashCode() * 31) + this.hotelStays.hashCode();
        }

        public String toString() {
            return "OnlineCheckInMergedHotelStays(reservationNumber=" + this.reservationNumber + ", hotelStays=" + this.hotelStays + ")";
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((OnlineCheckinHotelStay) t).getStayDate(), ((OnlineCheckinHotelStay) t2).getStayDate());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((OnlineCheckinHotelStay) t).getStayDate(), ((OnlineCheckinHotelStay) t2).getStayDate());
        }
    }

    @p042o7.a
    public n(OnlineCheckInService onlineCheckInService, LastModifiedOnlineCheckInService lastModifiedOnlineCheckInService, ETagOnlineCheckInService eTagOnlineCheckInService, AuthorizationOnlineCheckInService authorizationOnlineCheckInService, ClientAnalyticsService clientAnalyticsService) {
        t.f(onlineCheckInService, "onlineCheckInService");
        t.f(lastModifiedOnlineCheckInService, "lastModifiedOnlineCheckInService");
        t.f(eTagOnlineCheckInService, "eTagOnlineCheckInService");
        t.f(authorizationOnlineCheckInService, "authOnlineCheckInService");
        t.f(clientAnalyticsService, "clientAnalyticsService");
        this.onlineCheckInService = onlineCheckInService;
        this.lastModifiedOnlineCheckInService = lastModifiedOnlineCheckInService;
        this.eTagOnlineCheckInService = eTagOnlineCheckInService;
        this.authOnlineCheckInService = authorizationOnlineCheckInService;
        this.clientAnalyticsService = clientAnalyticsService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(M m, Context context, M m2) {
        C1508f0<SmartKeyRealmObject> c1508f0W = m.x1(SmartKeyRealmObject.class).q("owner", Boolean.FALSE).w();
        t.c(c1508f0W);
        for (SmartKeyRealmObject smartKeyRealmObject : c1508f0W) {
            if (smartKeyRealmObject.on() == G.DONE) {
                t.c(smartKeyRealmObject);
                if (!Y0.h(smartKeyRealmObject, context)) {
                }
            }
            SmartKeyRealmObject smartKeyRealmObject2 = (SmartKeyRealmObject) m.x1(SmartKeyRealmObject.class).t("id", smartKeyRealmObject.getId()).x();
            if (smartKeyRealmObject2 != null) {
                smartKeyRealmObject2.Tm();
            }
        }
    }

    private final List<Date> C(Date startDate, Date endDate) {
        return jp.tokyodisneyresort.portalapp.utils.p.a(startDate, ya.p.i(startDate, endDate) + 1);
    }

    private final List<SmartKeyRealmObject> F(EnumC0729v hotelCode) {
        List<SmartKeyRealmObject> listK = q.k();
        M mC = z0.a.c();
        try {
            C1508f0 c1508f0W = mC.x1(SmartKeyRealmObject.class).t("hotelCodeValue", hotelCode.getValue()).b().t("keyStateValue", G.PRECHECKIN_ENABLE.getValue()).M().t("keyStateValue", G.SYSTEM_CHECKIN.getValue()).l().w();
            if (c1508f0W != null) {
                listK = mC.W0(c1508f0W);
                za.G g2 = za.G.a;
            }
            Ia.b.a(mC, (Throwable) null);
            return listK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    private final byte[] J(String responsePosData) {
        byte[] bytes = responsePosData.getBytes(Ua.d.f);
        t.e(bytes, "getBytes(...)");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bytes, 0, 48);
        t.e(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(M m, SmartKeyRealmObject smartKeyRealmObject, M m2) {
        m.t1(smartKeyRealmObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(M m, SmartKeyRealmObject smartKeyRealmObject, M m2) {
        m.t1(smartKeyRealmObject);
    }

    private static final void X(Context context, String str) {
        String str2 = str + ".mp4";
        if (u8.b.INSTANCE.f(context, str2)) {
            s.e(s.b(context, str2), s.b(context, str + "_" + EnumC0729v.DAH.getValue() + ".mp4"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final za.G a0(n nVar, String str) {
        nVar.clientAnalyticsService.requestClientGeneralLogs(new RecordClientGeneralLogRequest("OnlineCheckIn", str)).execute().body();
        return za.G.a;
    }

    private final long f0(Context context, OnlineCheckinKeyData onlineCheckInKeyData) {
        byte[] bArrDecode = Base64.decode(onlineCheckInKeyData.getKey(), 0);
        t.c(bArrDecode);
        if (bArrDecode.length != 144) {
            Z("Key Download MiwaLockDB Error : Decode Key Size");
            return -1L;
        }
        byte[] bArrL = kotlin.collections.j.l(bArrDecode, 0, 28);
        byte[] bArrL2 = kotlin.collections.j.l(bArrDecode, 48, 96);
        byte[] bArrL3 = kotlin.collections.j.l(bArrDecode, 96, 144);
        p004b7.c cVar = new p004b7.c(context);
        try {
            p004b7.b bVar = new p004b7.b(bArrL, bArrL2, bArrL3);
            bVar.t(onlineCheckInKeyData.getHotelCodeValue());
            bVar.v(onlineCheckInKeyData.getRoomNumber1());
            bVar.w(q.e(Long.valueOf(onlineCheckInKeyData.getRoomNumber2())));
            bVar.r(onlineCheckInKeyData.getKeyValidStartDatetime());
            bVar.s(onlineCheckInKeyData.getKeyValidEndDatetime());
            String pos = onlineCheckInKeyData.getPos();
            if (pos != null) {
                bVar.u(J(pos));
            }
            return bVar.o(cVar.getWritableDatabase());
        } catch (Exception e) {
            Z("Key Download MiwaLockDB Error : " + e + " Insert Key");
            return -1L;
        } finally {
            cVar.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(M m, OnlineCheckinGroup onlineCheckinGroup, M m2) {
        m.t1(onlineCheckinGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(ReservationHistoriesResponseV2 reservationHistoriesResponseV2, M m, n nVar, M m2) {
        SmartKeyRealmObject smartKeyRealmObjectP;
        n nVar2;
        M m3;
        W<HotelReservationV2> wCn = reservationHistoriesResponseV2.cn();
        ArrayList arrayList = new ArrayList();
        for (HotelReservationV2 hotelReservationV2 : wCn) {
            HotelReservationV2 hotelReservationV3 = hotelReservationV2;
            if (hotelReservationV3.getOwner() && hotelReservationV3.nn()) {
                arrayList.add(hotelReservationV2);
            }
        }
        for (HotelReservationV2 hotelReservationV4 : q.T0(arrayList, new c())) {
            EnumC0729v enumC0729vFn = hotelReservationV4.fn();
            if (enumC0729vFn == null) {
                m3 = m;
                nVar2 = nVar;
            } else {
                M m4 = m;
                n nVar3 = nVar;
                SmartKeyRealmObject smartKeyRealmObjectP2 = nVar3.p(nVar.t(hotelReservationV4.getReceiptNo(), enumC0729vFn, hotelReservationV4.pn()), hotelReservationV4.getReceiptNo(), enumC0729vFn, null, hotelReservationV4.pn(), true, m4);
                nVar2 = nVar3;
                m3 = m4;
                if (smartKeyRealmObjectP2 != null) {
                    m3.t1(smartKeyRealmObjectP2);
                }
            }
            nVar = nVar2;
            m = m3;
        }
        M m9 = m;
        n nVar4 = nVar;
        W<NehopsHotelReservation> wDn = reservationHistoriesResponseV2.dn();
        ArrayList arrayList2 = new ArrayList();
        for (NehopsHotelReservation nehopsHotelReservation : wDn) {
            NehopsHotelReservation nehopsHotelReservation2 = nehopsHotelReservation;
            if (nehopsHotelReservation2.getOwner() && nehopsHotelReservation2.jn()) {
                arrayList2.add(nehopsHotelReservation);
            }
        }
        for (NehopsHotelReservation nehopsHotelReservation3 : q.T0(arrayList2, new d())) {
            EnumC0729v enumC0729vCn = nehopsHotelReservation3.cn();
            if (enumC0729vCn != null && (smartKeyRealmObjectP = nVar4.p(nVar4.t(nehopsHotelReservation3.hn(), enumC0729vCn, nehopsHotelReservation3.ln()), nehopsHotelReservation3.hn(), enumC0729vCn, null, nehopsHotelReservation3.ln(), true, m9)) != null) {
                m9.t1(smartKeyRealmObjectP);
            }
        }
        m9.x1(SmartKeyRealmObject.class).q("owner", Boolean.TRUE).t("keyStateValue", G.NONE.getValue()).I("checkInDatetime", ya.p.j(new Date())).w().a();
    }

    private final void l0(final Context context, final List<OnlineCheckinKeyStatus> onlineCheckInNotOwnerKeyStatusList) {
        final ArrayList arrayList = new ArrayList();
        Iterator<T> it = onlineCheckInNotOwnerKeyStatusList.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                final M mC = z0.a.c();
                try {
                    mC.k1(new M.a() { // from class: e8.k
                        @Override // io.realm.M.a
                        public final void a(M m) {
                            n.m0(arrayList, onlineCheckInNotOwnerKeyStatusList, mC, this, context, m);
                        }
                    });
                    za.G g2 = za.G.a;
                    Ia.b.a(mC, (Throwable) null);
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Ia.b.a(mC, th);
                        throw th2;
                    }
                }
            }
            OnlineCheckinKeyStatus onlineCheckinKeyStatus = (OnlineCheckinKeyStatus) it.next();
            for (Object obj2 : arrayList) {
                if (t.a(((OnlineCheckInMergedHotelStays) obj2).getReservationNumber(), onlineCheckinKeyStatus.getReservationNumber())) {
                    obj = obj2;
                    break;
                }
            }
            OnlineCheckInMergedHotelStays onlineCheckInMergedHotelStays = (OnlineCheckInMergedHotelStays) obj;
            if (onlineCheckInMergedHotelStays != null) {
                List listJ0 = q.J0(onlineCheckInMergedHotelStays.a(), onlineCheckinKeyStatus.j());
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listJ0) {
                    if (hashSet.add(((OnlineCheckinHotelStay) obj3).getStayDate())) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList.remove(onlineCheckInMergedHotelStays);
                arrayList.add(new OnlineCheckInMergedHotelStays(onlineCheckinKeyStatus.getReservationNumber(), q.T0(arrayList2, new f())));
            } else {
                arrayList.add(new OnlineCheckInMergedHotelStays(onlineCheckinKeyStatus.getReservationNumber(), q.T0(onlineCheckinKeyStatus.j(), new g())));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(List list, List list2, M m, n nVar, Context context, M m2) {
        Date checkInDate;
        M m3;
        n nVar2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OnlineCheckInMergedHotelStays onlineCheckInMergedHotelStays = (OnlineCheckInMergedHotelStays) it.next();
            for (OnlineCheckinHotelStay onlineCheckinHotelStay : onlineCheckInMergedHotelStays.a()) {
                EnumC0729v enumC0729vB = onlineCheckinHotelStay.b();
                if (enumC0729vB == null) {
                    m3 = m;
                    nVar2 = nVar;
                } else {
                    m3 = m;
                    nVar2 = nVar;
                    SmartKeyRealmObject smartKeyRealmObjectP = nVar2.p(nVar.t(onlineCheckInMergedHotelStays.getReservationNumber(), enumC0729vB, onlineCheckinHotelStay.getStayDate()), onlineCheckInMergedHotelStays.getReservationNumber(), enumC0729vB, onlineCheckinHotelStay.a(), onlineCheckinHotelStay.getStayDate(), false, m3);
                    if (smartKeyRealmObjectP != null) {
                        m3.t1(smartKeyRealmObjectP);
                    }
                }
                nVar = nVar2;
                m = m3;
            }
        }
        M m4 = m;
        n nVar3 = nVar;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            OnlineCheckinKeyStatus onlineCheckinKeyStatus = (OnlineCheckinKeyStatus) it2.next();
            String reservationNumber = onlineCheckinKeyStatus.getReservationNumber();
            EnumC0729v enumC0729vH = onlineCheckinKeyStatus.h();
            if (enumC0729vH != null && (checkInDate = onlineCheckinKeyStatus.getCheckInDate()) != null) {
                String strT = nVar3.t(reservationNumber, enumC0729vH, checkInDate);
                SmartKeyRealmObject smartKeyRealmObjectK = nVar3.K(strT);
                nVar3.w(context, smartKeyRealmObjectK, onlineCheckinKeyStatus);
                m4.t1(nVar3.r(strT, smartKeyRealmObjectK, onlineCheckinKeyStatus));
            }
        }
        m4.x1(SmartKeyRealmObject.class).q("owner", Boolean.FALSE).t("keyStateValue", G.NONE.getValue()).I("checkInDatetime", ya.p.j(new Date())).w().a();
    }

    private final void n0(Context context, List<OnlineCheckinKeyStatus> onlineCheckInOwnerKeyStatusList) {
        for (OnlineCheckinKeyStatus onlineCheckinKeyStatus : onlineCheckInOwnerKeyStatusList) {
            if (onlineCheckinKeyStatus.o() != G.NONE) {
                String reservationNumber = onlineCheckinKeyStatus.getReservationNumber();
                EnumC0729v enumC0729vH = onlineCheckinKeyStatus.h();
                if (enumC0729vH == null) {
                    enumC0729vH = EnumC0729v.DAH;
                }
                Date checkInDate = onlineCheckinKeyStatus.getCheckInDate();
                if (checkInDate == null) {
                    checkInDate = new Date();
                }
                String strT = t(reservationNumber, enumC0729vH, checkInDate);
                SmartKeyRealmObject smartKeyRealmObjectK = K(strT);
                w(context, smartKeyRealmObjectK, onlineCheckinKeyStatus);
                final SmartKeyRealmObject smartKeyRealmObjectR = r(strT, smartKeyRealmObjectK, onlineCheckinKeyStatus);
                final M mC = z0.a.c();
                try {
                    mC.k1(new M.a() { // from class: e8.f
                        @Override // io.realm.M.a
                        public final void a(M m) {
                            n.o0(mC, smartKeyRealmObjectR, m);
                        }
                    });
                    za.G g2 = za.G.a;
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
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(M m, SmartKeyRealmObject smartKeyRealmObject, M m2) {
        m.t1(smartKeyRealmObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(M m, SmartKeyRealmObject smartKeyRealmObject, M m2) {
        m.t1(smartKeyRealmObject);
    }

    private final String t(String receiptNo, EnumC0729v hotelCode, Date date) {
        return receiptNo + hotelCode.getValue() + jp.tokyodisneyresort.portalapp.utils.M.a(date, "yyyy-MM-dd");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(M m, SmartKeyRealmObject smartKeyRealmObject, M m2) {
        m.t1(smartKeyRealmObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(M m, SmartKeyRealmObject smartKeyRealmObject, M m2) {
        m.t1(smartKeyRealmObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(M m, String str, M m2) {
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) m.x1(LastModifiedRealmObject.class).t("url", str).x();
        if (lastModifiedRealmObject != null) {
            lastModifiedRealmObject.Tm();
        }
    }

    private final void w(Context context, SmartKeyRealmObject localSmartKeyData, OnlineCheckinKeyStatus onlineCheckInKeyStatus) {
        Long lNn = localSmartKeyData != null ? localSmartKeyData.nn() : null;
        if (lNn == null || t.a(localSmartKeyData.en(), onlineCheckInKeyStatus.getDownloadableNoticeDateTime())) {
            return;
        }
        x(context, lNn.longValue());
        localSmartKeyData.Jn(null);
    }

    private final void x(Context context, long keyId) {
        p004b7.c cVar = new p004b7.c(context);
        try {
            p004b7.b bVarF = p004b7.b.f(cVar.getReadableDatabase(), keyId);
            if (bVarF != null) {
                bVarF.b(cVar.getReadableDatabase());
            }
        } finally {
            cVar.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(M m, M m2) {
        m.x1(SmartKeyRealmObject.class).q("owner", Boolean.TRUE).b().t("keyStateValue", G.NONE.getValue()).M().t("keyStateValue", G.INVALID.getValue()).l().w().a();
    }

    public final void A(final Context context) {
        t.f(context, "context");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: e8.b
                @Override // io.realm.M.a
                public final void a(M m) {
                    n.B(mC, context, m);
                }
            });
            za.G g2 = za.G.a;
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

    public final OnlineCheckinGuide D(int id) {
        M mC = z0.a.c();
        try {
            OnlineCheckinGuide onlineCheckinGuide = (OnlineCheckinGuide) mC.x1(OnlineCheckinGuide.class).r("id", Integer.valueOf(id)).x();
            if (onlineCheckinGuide == null) {
                throw new DataNotFoundException();
            }
            Z zU0 = mC.U0(onlineCheckinGuide);
            t.e(zU0, "copyFromRealm(...)");
            OnlineCheckinGuide onlineCheckinGuide2 = (OnlineCheckinGuide) zU0;
            Ia.b.a(mC, (Throwable) null);
            return onlineCheckinGuide2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<OnlineCheckinGuide> E(String id, LocationType locationType) {
        if (id == null) {
            return q.k();
        }
        N n = new N();
        n.a = q.k();
        M mC = z0.a.c();
        try {
            SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) mC.x1(SmartKeyRealmObject.class).t("id", id).x();
            if (smartKeyRealmObject != null) {
                List listW0 = mC.W0(smartKeyRealmObject.gn());
                if (locationType != null) {
                    t.c(listW0);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listW0) {
                        if (((OnlineCheckinGuide) obj).bn() == locationType) {
                            arrayList.add(obj);
                        }
                    }
                    listW0 = arrayList;
                }
                t.e(listW0, "let(...)");
                n.a = q.T0(listW0, new b());
                za.G g2 = za.G.a;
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

    public final OnlineCheckInNoticeInfo G(int id) {
        M mC = z0.a.c();
        try {
            OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = (OnlineCheckInNoticeInfo) mC.x1(OnlineCheckInNoticeInfo.class).r("id", Integer.valueOf(id)).x();
            if (onlineCheckInNoticeInfo == null) {
                throw new DataNotFoundException();
            }
            Z zU0 = mC.U0(onlineCheckInNoticeInfo);
            t.e(zU0, "copyFromRealm(...)");
            OnlineCheckInNoticeInfo onlineCheckInNoticeInfo2 = (OnlineCheckInNoticeInfo) zU0;
            Ia.b.a(mC, (Throwable) null);
            return onlineCheckInNoticeInfo2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final V2 H(List<? extends SmartKeyRealmObject> oldSmartKeyDataList, List<? extends SmartKeyRealmObject> updateSmartKeyDataList) {
        Object next;
        G gOn;
        t.f(oldSmartKeyDataList, "oldSmartKeyDataList");
        t.f(updateSmartKeyDataList, "updateSmartKeyDataList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<SmartKeyRealmObject> arrayList3 = new ArrayList();
        for (Object obj : oldSmartKeyDataList) {
            G gOn2 = ((SmartKeyRealmObject) obj).on();
            if (gOn2 != null && Y0.C(gOn2)) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList(q.v(arrayList3, 10));
        for (SmartKeyRealmObject smartKeyRealmObject : arrayList3) {
            for (SmartKeyRealmObject smartKeyRealmObject2 : updateSmartKeyDataList) {
                if (t.a(smartKeyRealmObject.getId(), smartKeyRealmObject2.getId()) && (gOn = smartKeyRealmObject2.on()) != null && !Y0.C(gOn)) {
                    arrayList.add(smartKeyRealmObject2);
                }
            }
            arrayList4.add(za.G.a);
        }
        Set setU0 = q.U0(updateSmartKeyDataList, oldSmartKeyDataList);
        ArrayList<SmartKeyRealmObject> arrayList5 = new ArrayList();
        for (Object obj2 : setU0) {
            if (((SmartKeyRealmObject) obj2).on() == G.PRECHECKIN_ENABLE) {
                arrayList5.add(obj2);
            }
        }
        for (SmartKeyRealmObject smartKeyRealmObject3 : arrayList5) {
            Iterator<T> it = oldSmartKeyDataList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                SmartKeyRealmObject smartKeyRealmObject4 = (SmartKeyRealmObject) next;
                if (t.a(smartKeyRealmObject4.getId(), smartKeyRealmObject3.getId()) && smartKeyRealmObject4.on() == G.PRECHECKIN_ENABLE) {
                    break;
                }
            }
            if (((SmartKeyRealmObject) next) == null) {
                arrayList2.add(smartKeyRealmObject3);
            }
        }
        return new V2(arrayList, arrayList2);
    }

    public final OnlineCheckinGroup I(String reservationNumber) {
        t.f(reservationNumber, "reservationNumber");
        M mC = z0.a.c();
        try {
            OnlineCheckinGroup onlineCheckinGroup = (OnlineCheckinGroup) mC.x1(OnlineCheckinGroup.class).t("reservationNumber", reservationNumber).x();
            OnlineCheckinGroup onlineCheckinGroup2 = onlineCheckinGroup != null ? (OnlineCheckinGroup) mC.U0(onlineCheckinGroup) : null;
            Ia.b.a(mC, (Throwable) null);
            return onlineCheckinGroup2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final SmartKeyRealmObject K(String id) {
        if (id == null) {
            return null;
        }
        M mC = z0.a.c();
        try {
            SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) mC.x1(SmartKeyRealmObject.class).t("id", id).x();
            SmartKeyRealmObject smartKeyRealmObject2 = smartKeyRealmObject != null ? (SmartKeyRealmObject) mC.U0(smartKeyRealmObject) : null;
            Ia.b.a(mC, (Throwable) null);
            return smartKeyRealmObject2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    public final SmartKeyRealmObject L(String receiptNo, EnumC0729v hotelCode, Date useDate) {
        SmartKeyRealmObject smartKeyRealmObject;
        Object next;
        t.f(receiptNo, "receiptNo");
        t.f(hotelCode, "hotelCode");
        t.f(useDate, "useDate");
        M mC = z0.a.c();
        try {
            C1508f0 c1508f0W = mC.x1(SmartKeyRealmObject.class).t("receiptNo", receiptNo).t("hotelCodeValue", hotelCode.getValue()).w();
            if (c1508f0W != null) {
                Iterator<E> it = c1508f0W.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    SmartKeyRealmObject smartKeyRealmObject2 = (SmartKeyRealmObject) next;
                    String strA = jp.tokyodisneyresort.portalapp.utils.M.a(smartKeyRealmObject2.cn(), "yyyy-MM-dd");
                    String strA2 = jp.tokyodisneyresort.portalapp.utils.M.a(smartKeyRealmObject2.dn(), "yyyy-MM-dd");
                    String strA3 = jp.tokyodisneyresort.portalapp.utils.M.a(useDate, "yyyy-MM-dd");
                    if (strA3.compareTo(strA) >= 0 && strA3.compareTo(strA2) <= 0) {
                        break;
                    }
                }
                SmartKeyRealmObject smartKeyRealmObject3 = (SmartKeyRealmObject) next;
                if (smartKeyRealmObject3 != null) {
                    smartKeyRealmObject = (SmartKeyRealmObject) mC.U0(smartKeyRealmObject3);
                } else {
                    smartKeyRealmObject = null;
                }
            } else {
                smartKeyRealmObject = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return smartKeyRealmObject;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<SmartKeyRealmObject> M() {
        List<SmartKeyRealmObject> listK = q.k();
        M mC = z0.a.c();
        try {
            C1508f0 c1508f0W = mC.x1(SmartKeyRealmObject.class).w();
            if (c1508f0W != null) {
                listK = mC.W0(c1508f0W);
                za.G g2 = za.G.a;
            }
            Ia.b.a(mC, (Throwable) null);
            return listK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final SmartKeyRealmObject N(String receiptNo, String hotelCodeValue) {
        Object next;
        t.f(receiptNo, "receiptNo");
        t.f(hotelCodeValue, "hotelCodeValue");
        M mC = z0.a.c();
        try {
            C1508f0 c1508f0W = mC.x1(SmartKeyRealmObject.class).t("receiptNo", receiptNo).t("hotelCodeValue", hotelCodeValue).w();
            t.c(c1508f0W);
            ArrayList arrayList = new ArrayList();
            for (Object obj : c1508f0W) {
                SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) obj;
                if (smartKeyRealmObject.on() != G.NONE && smartKeyRealmObject.on() != G.INVALID) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date dateCn = ((SmartKeyRealmObject) next).cn();
                    do {
                        Object next2 = it.next();
                        Date dateCn2 = ((SmartKeyRealmObject) next2).cn();
                        if (dateCn.compareTo(dateCn2) > 0) {
                            next = next2;
                            dateCn = dateCn2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            SmartKeyRealmObject smartKeyRealmObject2 = (SmartKeyRealmObject) next;
            SmartKeyRealmObject smartKeyRealmObject3 = smartKeyRealmObject2 != null ? (SmartKeyRealmObject) mC.U0(smartKeyRealmObject2) : null;
            Ia.b.a(mC, (Throwable) null);
            return smartKeyRealmObject3;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Date> O() {
        ArrayList arrayList = new ArrayList();
        List<SmartKeyRealmObject> listM = M();
        ArrayList<SmartKeyRealmObject> arrayList2 = new ArrayList();
        for (Object obj : listM) {
            if (Y0.B((SmartKeyRealmObject) obj)) {
                arrayList2.add(obj);
            }
        }
        for (SmartKeyRealmObject smartKeyRealmObject : arrayList2) {
            Date dateRn = smartKeyRealmObject.rn();
            Date dateQn = smartKeyRealmObject.qn();
            if (dateRn != null && dateQn != null) {
                arrayList.addAll(C(dateRn, dateQn));
            }
        }
        ArrayList<SmartKeyRealmObject> arrayList3 = new ArrayList();
        for (Object obj2 : listM) {
            if (Y0.A((SmartKeyRealmObject) obj2)) {
                arrayList3.add(obj2);
            }
        }
        for (SmartKeyRealmObject smartKeyRealmObject2 : arrayList3) {
            arrayList.addAll(C(smartKeyRealmObject2.cn(), smartKeyRealmObject2.dn()));
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            calendar2.setTime((Date) obj3);
            t.e(calendar2, "apply(...)");
            t.c(calendar);
            if (ya.e.b(calendar2, calendar)) {
                arrayList4.add(obj3);
            }
        }
        arrayList.removeAll(arrayList4);
        return arrayList;
    }

    public final OnlineCheckinResponseV4 P(OnlineCheckinFormV4 onlineCheckInFormV4) throws ServerErrorException {
        t.f(onlineCheckInFormV4, "onlineCheckInFormV4");
        OnlineCheckinResponseV4 c0179n = (OnlineCheckinResponseV4) this.authOnlineCheckInService.postSmartCheckIn(onlineCheckInFormV4).execute().body();
        if (c0179n != null) {
            return c0179n;
        }
        throw new ServerErrorException();
    }

    public final void Q(String checkedInId, x8.q checkInDevice) throws ServerErrorException {
        t.f(checkedInId, "checkedInId");
        t.f(checkInDevice, "checkInDevice");
        OnlineCheckinFormV4 onlineCheckinFormV4 = new OnlineCheckinFormV4(null, checkInDevice.d(), 0, 0, checkInDevice.a().getValue(), 13, null);
        List<SmartKeyRealmObject> listF = F(checkInDevice.a());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (!t.a(((SmartKeyRealmObject) obj).getId(), checkedInId)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            onlineCheckinFormV4.a(((SmartKeyRealmObject) it.next()).L9());
            P(onlineCheckinFormV4);
        }
    }

    public final Void R(OnlineCheckinUnlockFormV3 onlineCheckInUnlockFormV3) {
        t.f(onlineCheckInUnlockFormV3, "onlineCheckInUnlockFormV3");
        return (Void) this.onlineCheckInService.postUnLockLog(onlineCheckInUnlockFormV3).execute().body();
    }

    public final void S(String id) {
        OnlineCheckInNoticeInfo next;
        final SmartKeyRealmObject smartKeyRealmObjectK = K(id);
        if (smartKeyRealmObjectK == null) {
            return;
        }
        Iterator<OnlineCheckInNoticeInfo> it = smartKeyRealmObjectK.sn().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.cn());
        if (next != null) {
            W<OnlineCheckInNoticeInfo> wSn = smartKeyRealmObjectK.sn();
            ArrayList arrayList = new ArrayList();
            for (OnlineCheckInNoticeInfo onlineCheckInNoticeInfo : wSn) {
                if (!onlineCheckInNoticeInfo.cn()) {
                    arrayList.add(onlineCheckInNoticeInfo);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((OnlineCheckInNoticeInfo) it2.next()).dn(true);
            }
            final M mC = z0.a.c();
            try {
                mC.k1(new M.a() { // from class: e8.h
                    @Override // io.realm.M.a
                    public final void a(M m) {
                        n.T(mC, smartKeyRealmObjectK, m);
                    }
                });
                za.G g2 = za.G.a;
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
    }

    public final za.G U(String smartKeyId, int noticeId) {
        OnlineCheckInNoticeInfo next;
        final SmartKeyRealmObject smartKeyRealmObjectK = K(smartKeyId);
        if (smartKeyRealmObjectK == null) {
            return null;
        }
        Iterator<OnlineCheckInNoticeInfo> it = smartKeyRealmObjectK.sn().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.Zm() != noticeId);
        OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = next;
        if (onlineCheckInNoticeInfo != null && !onlineCheckInNoticeInfo.cn()) {
            onlineCheckInNoticeInfo.dn(true);
            final M mC = z0.a.c();
            try {
                mC.k1(new M.a() { // from class: e8.e
                    @Override // io.realm.M.a
                    public final void a(M m) {
                        n.V(mC, smartKeyRealmObjectK, m);
                    }
                });
                za.G g2 = za.G.a;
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
        return za.G.a;
    }

    public final void W(Context context) {
        t.f(context, "context");
        String[] stringArray = context.getResources().getStringArray(R$array.online_check_in_old_video_file_names);
        t.e(stringArray, "getStringArray(...)");
        for (String str : stringArray) {
            t.c(str);
            X(context, str);
        }
        String[] stringArray2 = context.getResources().getStringArray(R$array.online_check_in_old_vip_video_file_names);
        t.e(stringArray2, "getStringArray(...)");
        for (String str2 : stringArray2) {
            t.c(str2);
            X(context, str2);
        }
    }

    public final List<OnlineCheckinDevice> Y() throws ServerErrorException {
        OnlineCheckinDeviceResponse onlineCheckinDeviceResponse = (OnlineCheckinDeviceResponse) this.onlineCheckInService.requestSmartCheckInDevices().execute().body();
        if (onlineCheckinDeviceResponse != null) {
            return onlineCheckinDeviceResponse.a();
        }
        throw new ServerErrorException();
    }

    public final void Z(final String textLog) {
        t.f(textLog, "textLog");
        O.c("ClientGeneralLogs", new Ka.a() { // from class: e8.i
            public final Object invoke() {
                return n.a0(this.a, textLog);
            }
        });
    }

    @Override // e8.p
    public SmartKeyRealmObject a(String str, String str2, EnumC0729v enumC0729v, EnumC0707f enumC0707f, Date date, boolean z) {
        return p.b.e(this, str, str2, enumC0729v, enumC0707f, date, z);
    }

    public final OnlineCheckinKeyResponseV4 b0(String receiptNo, EnumC0729v hotelCode) throws ServerErrorException {
        t.f(receiptNo, "receiptNo");
        t.f(hotelCode, "hotelCode");
        OnlineCheckinKeyResponseV4 c0177l = (OnlineCheckinKeyResponseV4) this.lastModifiedOnlineCheckInService.requestDownloadKey(receiptNo, hotelCode.getValue()).execute().body();
        if (c0177l != null) {
            return c0177l;
        }
        throw new ServerErrorException();
    }

    public final OnlineCheckinGroupResponse c0(String reservationNumber) throws ServerErrorException {
        t.f(reservationNumber, "reservationNumber");
        OnlineCheckinGroupResponse onlineCheckinGroupResponse = (OnlineCheckinGroupResponse) this.authOnlineCheckInService.requestOnlineCheckInGroupMembers(reservationNumber).execute().body();
        if (onlineCheckinGroupResponse != null) {
            return onlineCheckinGroupResponse;
        }
        throw new ServerErrorException();
    }

    public final OnlineCheckinGroup d0(OnlineCheckinGroupAssignRequest onlineCheckInGroupAssignRequest) throws ServerErrorException {
        t.f(onlineCheckInGroupAssignRequest, "onlineCheckInGroupAssignRequest");
        OnlineCheckinGroupRegistrationResponse onlineCheckinGroupRegistrationResponse = (OnlineCheckinGroupRegistrationResponse) this.authOnlineCheckInService.requestOnlineCheckInGroupMembersUpdate(onlineCheckInGroupAssignRequest).execute().body();
        if (onlineCheckinGroupRegistrationResponse == null) {
            throw new ServerErrorException();
        }
        OnlineCheckinGroup onlineCheckinGroupZm = onlineCheckinGroupRegistrationResponse.Zm();
        if (onlineCheckinGroupZm != null) {
            g0(onlineCheckinGroupZm);
        }
        return onlineCheckinGroupZm;
    }

    public final OnlineCheckinKeyStatusResponseV4 e0() {
        return (OnlineCheckinKeyStatusResponseV4) this.eTagOnlineCheckInService.requestOnlineCheckInKeyStatuses().execute().body();
    }

    public final void g0(final OnlineCheckinGroup onlineCheckInGroup) {
        t.f(onlineCheckInGroup, "onlineCheckInGroup");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: e8.m
                @Override // io.realm.M.a
                public final void a(M m) {
                    n.h0(mC, onlineCheckInGroup, m);
                }
            });
            za.G g2 = za.G.a;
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

    public final void i0(final ReservationHistoriesResponseV2 reservationHistoriesResponse) {
        t.f(reservationHistoriesResponse, "reservationHistoriesResponse");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: e8.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    n.j0(reservationHistoriesResponse, mC, this, m);
                }
            });
            za.G g2 = za.G.a;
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

    public final void k0(Context context, OnlineCheckinKeyStatusResponseV4 onlineCheckInKeyStatusResponseV4) {
        t.f(context, "context");
        t.f(onlineCheckInKeyStatusResponseV4, "onlineCheckInKeyStatusResponseV4");
        List<OnlineCheckinKeyStatus> listA = onlineCheckInKeyStatusResponseV4.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            OnlineCheckinKeyStatus onlineCheckinKeyStatus = (OnlineCheckinKeyStatus) obj;
            if (onlineCheckinKeyStatus.getOwner() && onlineCheckinKeyStatus.h() != null) {
                arrayList.add(obj);
            }
        }
        n0(context, arrayList);
        List<OnlineCheckinKeyStatus> listA2 = onlineCheckInKeyStatusResponseV4.a();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listA2) {
            if (!((OnlineCheckinKeyStatus) obj2).getOwner()) {
                arrayList2.add(obj2);
            }
        }
        l0(context, arrayList2);
    }

    public final boolean o(Context context, u8.c smartKeyMovieType, String folder) {
        t.f(context, "context");
        t.f(smartKeyMovieType, "smartKeyMovieType");
        if (folder == null) {
            return true;
        }
        String strB = smartKeyMovieType.b(folder);
        u8.b.Companion aVar = u8.b.INSTANCE;
        return (aVar.f(context, strB) && aVar.g(context, strB)) ? false : true;
    }

    public SmartKeyRealmObject p(String str, String str2, EnumC0729v enumC0729v, EnumC0707f enumC0707f, Date date, boolean z, M m) {
        return p.b.a(this, str, str2, enumC0729v, enumC0707f, date, z, m);
    }

    public final void p0(String smartKeyId) {
        t.f(smartKeyId, "smartKeyId");
        final SmartKeyRealmObject smartKeyRealmObjectK = K(smartKeyId);
        if (smartKeyRealmObjectK != null) {
            if (smartKeyRealmObjectK.wn()) {
                smartKeyRealmObjectK = null;
            }
            if (smartKeyRealmObjectK != null) {
                smartKeyRealmObjectK.Tn(true);
                final M mC = z0.a.c();
                try {
                    mC.k1(new M.a() { // from class: e8.j
                        @Override // io.realm.M.a
                        public final void a(M m) {
                            n.q0(mC, smartKeyRealmObjectK, m);
                        }
                    });
                    za.G g2 = za.G.a;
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
        }
    }

    public void q(SmartKeyRealmObject smartKeyRealmObject, long j, OnlineCheckinKeyResponseV4 c0177l) {
        p.b.b(this, smartKeyRealmObject, j, c0177l);
    }

    public SmartKeyRealmObject r(String str, SmartKeyRealmObject smartKeyRealmObject, OnlineCheckinKeyStatus onlineCheckinKeyStatus) {
        return p.b.c(this, str, smartKeyRealmObject, onlineCheckinKeyStatus);
    }

    public final void r0(Context context, final SmartKeyRealmObject smartKey, OnlineCheckinKeyResponseV4 onlineCheckInKeyResponseV4) throws SmartKeySaveException {
        t.f(context, "context");
        t.f(smartKey, "smartKey");
        t.f(onlineCheckInKeyResponseV4, "onlineCheckInKeyResponseV4");
        long jF0 = f0(context, onlineCheckInKeyResponseV4.getKeyData());
        if (jF0 == -1) {
            Z("Key Download MiwaLockDB Error : Fail Insert");
            throw new SmartKeySaveException();
        }
        try {
            q(smartKey, jF0, onlineCheckInKeyResponseV4);
            final M mC = z0.a.c();
            try {
                mC.k1(new M.a() { // from class: e8.g
                    @Override // io.realm.M.a
                    public final void a(M m) {
                        n.u0(mC, smartKey, m);
                    }
                });
                za.G g2 = za.G.a;
                Ia.b.a(mC, (Throwable) null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(mC, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Z("Key Download ApplicationDB Error : " + e + " Insert or Update");
        }
    }

    public void s(SmartKeyRealmObject smartKeyRealmObject, OnlineCheckinResponseV4 c0179n) {
        p.b.d(this, smartKeyRealmObject, c0179n);
    }

    public final void s0(String id, OnlineCheckinResponseV4 onlineCheckInResponseV4) {
        t.f(id, "id");
        t.f(onlineCheckInResponseV4, "onlineCheckInResponseV4");
        final SmartKeyRealmObject smartKeyRealmObjectK = K(id);
        if (smartKeyRealmObjectK == null) {
            return;
        }
        s(smartKeyRealmObjectK, onlineCheckInResponseV4);
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: e8.l
                @Override // io.realm.M.a
                public final void a(M m) {
                    n.t0(mC, smartKeyRealmObjectK, m);
                }
            });
            za.G g2 = za.G.a;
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

    public final void u(String receiptNo, EnumC0729v hotelCode) {
        if (receiptNo == null || hotelCode == null) {
            return;
        }
        final String str = "https://api-portal.tokyodisneyresort.jp/rest/v6/onlinecheckin/key/" + receiptNo + "/" + hotelCode.getValue();
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: e8.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    n.v(mC, str, m);
                }
            });
            za.G g2 = za.G.a;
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

    public final void y() {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: e8.c
                @Override // io.realm.M.a
                public final void a(M m) {
                    n.z(mC, m);
                }
            });
            za.G g2 = za.G.a;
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
}
