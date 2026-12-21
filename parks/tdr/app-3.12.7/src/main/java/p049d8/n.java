package p049d8;

import A7.OnlineCheckinFormV4;
import A7.OnlineCheckinGroupAssignRequest;
import A7.OnlineCheckinUnlockFormV3;
import A7.RecordClientGeneralLogRequest;
import Ba.a;
import D7.OnlineCheckinDeviceResponse;
import D7.OnlineCheckinKeyResponseV4;
import D7.OnlineCheckinKeyStatusResponseV4;
import D7.OnlineCheckinResponseV4;
import L7.EnumC1439f;
import L7.EnumC1461v;
import L7.G;
import L7.OnlineCheckinDevice;
import L7.OnlineCheckinHotelStay;
import L7.OnlineCheckinKeyData;
import L7.OnlineCheckinKeyStatus;
import Ua.C1878d;
import android.content.Context;
import android.util.Base64;
import io.realm.C3483f0;
import io.realm.M;
import io.realm.W;
import io.realm.Z;
import java.io.IOException;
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
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.C4391u;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.Q;
import jp.tokyodisneyresort.portalapp.utils.r;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;
import p270u8.l;
import p270u8.m;
import p296w8.CheckInDevice;
import p296w8.NoticeSmartKeyData;
import p311xa.C5715e;
import p311xa.C5737p;
import p311xa.a1;

/* JADX INFO: compiled from: OnlineCheckInLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 §\u00012\u00020\u0001:\u0002¨\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ)\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010+\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J'\u00105\u001a\u00020.2\u0006\u00103\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00104\u001a\u00020!H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00108\u001a\b\u0012\u0004\u0012\u0002070\u0010¢\u0006\u0004\b8\u00109J\u0015\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b=\u0010>J\u001d\u0010B\u001a\u00020\u00182\u0006\u0010?\u001a\u00020.2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u001d\u0010E\u001a\u00020D2\u0006\u00103\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\bJ\u0010KJ\u0017\u0010O\u001a\u0004\u0018\u00010N2\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bO\u0010PJ\u0019\u0010R\u001a\u0004\u0018\u00010\u00112\b\u0010Q\u001a\u0004\u0018\u00010.¢\u0006\u0004\bR\u0010SJ'\u0010U\u001a\u0004\u0018\u00010\u00112\u0006\u00103\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020!¢\u0006\u0004\bU\u0010VJ\u001f\u0010X\u001a\u0004\u0018\u00010\u00112\u0006\u00103\u001a\u00020.2\u0006\u0010W\u001a\u00020.¢\u0006\u0004\bX\u0010YJ\u0013\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\bZ\u00109J\u0015\u0010[\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b[\u0010KJ\u001d\u0010]\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020G¢\u0006\u0004\b]\u0010^J\u001d\u0010`\u001a\u00020\u00182\u0006\u0010Q\u001a\u00020.2\u0006\u0010_\u001a\u00020<¢\u0006\u0004\b`\u0010aJ%\u0010d\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010b\u001a\u00020\u00112\u0006\u0010c\u001a\u00020D¢\u0006\u0004\bd\u0010eJ\u0013\u0010f\u001a\b\u0012\u0004\u0012\u00020!0\u0010¢\u0006\u0004\bf\u00109J)\u0010j\u001a\u00020i2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\bj\u0010kJ'\u0010o\u001a\b\u0012\u0004\u0012\u00020n0\u00102\b\u0010Q\u001a\u0004\u0018\u00010.2\b\u0010m\u001a\u0004\u0018\u00010l¢\u0006\u0004\bo\u0010pJ\u0015\u0010r\u001a\u00020n2\u0006\u0010Q\u001a\u00020q¢\u0006\u0004\br\u0010sJ\u0015\u0010u\u001a\u00020t2\u0006\u0010Q\u001a\u00020q¢\u0006\u0004\bu\u0010vJ'\u0010{\u001a\u00020z2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010x\u001a\u00020w2\b\u0010y\u001a\u0004\u0018\u00010.¢\u0006\u0004\b{\u0010|J\u0015\u0010}\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b}\u0010KJ\u0018\u0010\u0080\u0001\u001a\u00020\u007f2\u0006\u0010~\u001a\u00020.¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001d\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001a\u0010\u0088\u0001\u001a\u00020\u00182\b\u0010\u0087\u0001\u001a\u00030\u0084\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001b\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0084\u00012\u0006\u0010~\u001a\u00020.¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0010\u0010\u008c\u0001\u001a\u00020\u0018¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001a\u0010\u0090\u0001\u001a\u00020\u00182\b\u0010\u008f\u0001\u001a\u00030\u008e\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J&\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00182\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010.2\u0007\u0010\u0093\u0001\u001a\u00020q¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001a\u0010\u0096\u0001\u001a\u00020\u00182\b\u0010Q\u001a\u0004\u0018\u00010.¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0019\u0010\u0098\u0001\u001a\u00020\u00182\u0007\u0010\u0092\u0001\u001a\u00020.¢\u0006\u0006\b\u0098\u0001\u0010\u0097\u0001J$\u0010\u0099\u0001\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u00010.2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0019\u0010\u009c\u0001\u001a\u00020\u00182\u0007\u0010\u009b\u0001\u001a\u00020.¢\u0006\u0006\b\u009c\u0001\u0010\u0097\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001¨\u0006©\u0001"}, d2 = {"Ld8/n;", "Ld8/p;", "Ljp/tokyodisneyresort/portalapp/domain/apis/OnlineCheckInService;", "onlineCheckInService", "Ljp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService;", "lastModifiedOnlineCheckInService", "Ljp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService;", "eTagOnlineCheckInService", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService;", "authOnlineCheckInService", "Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "clientAnalyticsService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/OnlineCheckInService;Ljp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService;Ljp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService;Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService;Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;)V", "LL7/v;", "hotelCode", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "F", "(LL7/v;)Ljava/util/List;", "Landroid/content/Context;", "context", "LL7/F;", "onlineCheckInOwnerKeyStatusList", "Lza/G;", "n0", "(Landroid/content/Context;Ljava/util/List;)V", "onlineCheckInNotOwnerKeyStatusList", "l0", "localSmartKeyData", "onlineCheckInKeyStatus", "w", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;LL7/F;)V", "Ljava/util/Date;", "startDate", "endDate", "C", "(Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;", "LL7/E;", "onlineCheckInKeyData", "", "f0", "(Landroid/content/Context;LL7/E;)J", "keyId", "x", "(Landroid/content/Context;J)V", "", "responsePosData", "", "J", "(Ljava/lang/String;)[B", "receiptNo", "date", "t", "(Ljava/lang/String;LL7/v;Ljava/util/Date;)Ljava/lang/String;", "LL7/B;", "Y", "()Ljava/util/List;", "LA7/q;", "onlineCheckInFormV4", "LD7/n;", "P", "(LA7/q;)LD7/n;", "checkedInId", "Lw8/q;", "checkInDevice", "Q", "(Ljava/lang/String;Lw8/q;)V", "LD7/l;", "b0", "(Ljava/lang/String;LL7/v;)LD7/l;", "LD7/m;", "e0", "()LD7/m;", "p0", "(Landroid/content/Context;)V", "LA7/s;", "onlineCheckInUnlockFormV3", "Ljava/lang/Void;", "R", "(LA7/s;)Ljava/lang/Void;", "id", "K", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "useDate", "L", "(Ljava/lang/String;LL7/v;Ljava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "hotelCodeValue", "N", "(Ljava/lang/String;Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "M", "A", "onlineCheckInKeyStatusResponseV4", "k0", "(Landroid/content/Context;LD7/m;)V", "onlineCheckInResponseV4", "t0", "(Ljava/lang/String;LD7/n;)V", "smartKey", "onlineCheckInKeyResponseV4", "s0", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;LD7/l;)V", "O", "oldSmartKeyDataList", "updateSmartKeyDataList", "Lw8/v3;", "H", "(Ljava/util/List;Ljava/util/List;)Lw8/v3;", "Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "locationType", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "E", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;)Ljava/util/List;", "", "D", "(I)Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "G", "(I)Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "Lu8/m;", "smartKeyMovieType", "folder", "", "o", "(Landroid/content/Context;Lu8/m;Ljava/lang/String;)Z", "W", "reservationNumber", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/OnlineCheckinGroupResponse;", "c0", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/OnlineCheckinGroupResponse;", "LA7/r;", "onlineCheckInGroupAssignRequest", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "d0", "(LA7/r;)Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "g0", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "I", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "y", "()V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "reservationHistoriesResponse", "i0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;)V", "smartKeyId", "noticeId", "U", "(Ljava/lang/String;I)Lza/G;", "S", "(Ljava/lang/String;)V", "q0", "u", "(Ljava/lang/String;LL7/v;)V", "textLog", "Z", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/OnlineCheckInService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService;", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService;", "e", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService;", "f", "Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "g", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final OnlineCheckInService onlineCheckInService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LastModifiedOnlineCheckInService lastModifiedOnlineCheckInService;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ETagOnlineCheckInService eTagOnlineCheckInService;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AuthorizationOnlineCheckInService authOnlineCheckInService;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ClientAnalyticsService clientAnalyticsService;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return a.d(Integer.valueOf(((OnlineCheckinGuide) t10).Kn()), Integer.valueOf(((OnlineCheckinGuide) t11).Kn()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return a.d(((HotelReservationV2) t10).Vn(), ((HotelReservationV2) t11).Vn());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return a.d(((NehopsHotelReservation) t10).Rn(), ((NehopsHotelReservation) t11).Rn());
        }
    }

    /* JADX INFO: renamed from: d8.n$e, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInLogic.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"d8/n$e", "", "", "reservationNumber", "", "LL7/D;", "hotelStays", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OnlineCheckInMergedHotelStays {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String reservationNumber;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<OnlineCheckinHotelStay> hotelStays;

        public OnlineCheckInMergedHotelStays(String reservationNumber, List<OnlineCheckinHotelStay> hotelStays) {
            C4448t.f(reservationNumber, "reservationNumber");
            C4448t.f(hotelStays, "hotelStays");
            this.reservationNumber = reservationNumber;
            this.hotelStays = hotelStays;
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
            return C4448t.a(this.reservationNumber, onlineCheckInMergedHotelStays.reservationNumber) && C4448t.a(this.hotelStays, onlineCheckInMergedHotelStays.hotelStays);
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
        public final int compare(T t10, T t11) {
            return a.d(((OnlineCheckinHotelStay) t10).getStayDate(), ((OnlineCheckinHotelStay) t11).getStayDate());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return a.d(((OnlineCheckinHotelStay) t10).getStayDate(), ((OnlineCheckinHotelStay) t11).getStayDate());
        }
    }

    @p139k7.a
    public n(OnlineCheckInService onlineCheckInService, LastModifiedOnlineCheckInService lastModifiedOnlineCheckInService, ETagOnlineCheckInService eTagOnlineCheckInService, AuthorizationOnlineCheckInService authOnlineCheckInService, ClientAnalyticsService clientAnalyticsService) {
        C4448t.f(onlineCheckInService, "onlineCheckInService");
        C4448t.f(lastModifiedOnlineCheckInService, "lastModifiedOnlineCheckInService");
        C4448t.f(eTagOnlineCheckInService, "eTagOnlineCheckInService");
        C4448t.f(authOnlineCheckInService, "authOnlineCheckInService");
        C4448t.f(clientAnalyticsService, "clientAnalyticsService");
        this.onlineCheckInService = onlineCheckInService;
        this.lastModifiedOnlineCheckInService = lastModifiedOnlineCheckInService;
        this.eTagOnlineCheckInService = eTagOnlineCheckInService;
        this.authOnlineCheckInService = authOnlineCheckInService;
        this.clientAnalyticsService = clientAnalyticsService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(M m10, Context context, M m11) {
        C3483f0<SmartKeyRealmObject> c3483f0W = m10.x1(SmartKeyRealmObject.class).q("owner", Boolean.FALSE).w();
        C4448t.c(c3483f0W);
        for (SmartKeyRealmObject smartKeyRealmObject : c3483f0W) {
            if (smartKeyRealmObject.Un() == G.DONE) {
                C4448t.c(smartKeyRealmObject);
                if (!a1.h(smartKeyRealmObject, context)) {
                }
            }
            SmartKeyRealmObject smartKeyRealmObject2 = (SmartKeyRealmObject) m10.x1(SmartKeyRealmObject.class).t("id", smartKeyRealmObject.getId()).x();
            if (smartKeyRealmObject2 != null) {
                smartKeyRealmObject2.zn();
            }
        }
    }

    private final List<Date> C(Date startDate, Date endDate) {
        return r.a(startDate, C5737p.i(startDate, endDate) + 1);
    }

    private final List<SmartKeyRealmObject> F(EnumC1461v hotelCode) throws IOException {
        List<SmartKeyRealmObject> listK = C4423q.k();
        M mC = B0.f46809a.c();
        try {
            C3483f0 c3483f0W = mC.x1(SmartKeyRealmObject.class).t("hotelCodeValue", hotelCode.getValue()).b().t("keyStateValue", G.PRECHECKIN_ENABLE.getValue()).M().t("keyStateValue", G.SYSTEM_CHECKIN.getValue()).l().w();
            if (c3483f0W != null) {
                listK = mC.W0(c3483f0W);
                p337za.G g10 = p337za.G.f62060a;
            }
            Ia.b.a(mC, null);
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
        byte[] bytes = responsePosData.getBytes(C1878d.US_ASCII);
        C4448t.e(bytes, "getBytes(...)");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bytes, 0, 48);
        C4448t.e(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(M m10, SmartKeyRealmObject smartKeyRealmObject, M m11) {
        m10.t1(smartKeyRealmObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(M m10, SmartKeyRealmObject smartKeyRealmObject, M m11) {
        m10.t1(smartKeyRealmObject);
    }

    private static final void X(Context context, String str) {
        String str2 = str + ".mp4";
        if (l.INSTANCE.e(context, str2)) {
            C4391u.f(C4391u.c(context, str2), C4391u.c(context, str + "_" + EnumC1461v.DAH.getValue() + ".mp4"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G a0(n nVar, String str) {
        nVar.clientAnalyticsService.requestClientGeneralLogs(new RecordClientGeneralLogRequest("OnlineCheckIn", str)).execute().body();
        return p337za.G.f62060a;
    }

    private final long f0(Context context, OnlineCheckinKeyData onlineCheckInKeyData) {
        byte[] bArrDecode = Base64.decode(onlineCheckInKeyData.getKey(), 0);
        C4448t.c(bArrDecode);
        if (bArrDecode.length != 144) {
            Z("Key Download MiwaLockDB Error : Decode Key Size");
            return -1L;
        }
        byte[] bArrL = C4416j.l(bArrDecode, 0, 28);
        byte[] bArrL2 = C4416j.l(bArrDecode, 48, 96);
        byte[] bArrL3 = C4416j.l(bArrDecode, 96, 144);
        X6.c cVar = new X6.c(context);
        try {
            X6.b bVar = new X6.b(bArrL, bArrL2, bArrL3);
            bVar.t(onlineCheckInKeyData.getHotelCodeValue());
            bVar.v(onlineCheckInKeyData.getRoomNumber1());
            bVar.w(C4423q.e(Long.valueOf(onlineCheckInKeyData.getRoomNumber2())));
            bVar.r(onlineCheckInKeyData.getKeyValidStartDatetime());
            bVar.s(onlineCheckInKeyData.getKeyValidEndDatetime());
            String pos = onlineCheckInKeyData.getPos();
            if (pos != null) {
                bVar.u(J(pos));
            }
            return bVar.o(cVar.getWritableDatabase());
        } catch (Exception e10) {
            Z("Key Download MiwaLockDB Error : " + e10 + " Insert Key");
            return -1L;
        } finally {
            cVar.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(M m10, OnlineCheckinGroup onlineCheckinGroup, M m11) {
        m10.t1(onlineCheckinGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(ReservationHistoriesResponseV2 reservationHistoriesResponseV2, M m10, n nVar, M m11) {
        SmartKeyRealmObject smartKeyRealmObjectP;
        n nVar2;
        M m12;
        W<HotelReservationV2> wIn = reservationHistoriesResponseV2.In();
        ArrayList arrayList = new ArrayList();
        for (HotelReservationV2 hotelReservationV2 : wIn) {
            HotelReservationV2 hotelReservationV3 = hotelReservationV2;
            if (hotelReservationV3.getOwner() && hotelReservationV3.Tn()) {
                arrayList.add(hotelReservationV2);
            }
        }
        for (HotelReservationV2 hotelReservationV4 : C4423q.T0(arrayList, new c())) {
            EnumC1461v enumC1461vLn = hotelReservationV4.Ln();
            if (enumC1461vLn == null) {
                m12 = m10;
                nVar2 = nVar;
            } else {
                M m13 = m10;
                n nVar3 = nVar;
                SmartKeyRealmObject smartKeyRealmObjectP2 = nVar3.p(nVar.t(hotelReservationV4.getReceiptNo(), enumC1461vLn, hotelReservationV4.Vn()), hotelReservationV4.getReceiptNo(), enumC1461vLn, null, hotelReservationV4.Vn(), true, m13);
                nVar2 = nVar3;
                m12 = m13;
                if (smartKeyRealmObjectP2 != null) {
                    m12.t1(smartKeyRealmObjectP2);
                }
            }
            nVar = nVar2;
            m10 = m12;
        }
        M m14 = m10;
        n nVar4 = nVar;
        W<NehopsHotelReservation> wJn = reservationHistoriesResponseV2.Jn();
        ArrayList arrayList2 = new ArrayList();
        for (NehopsHotelReservation nehopsHotelReservation : wJn) {
            NehopsHotelReservation nehopsHotelReservation2 = nehopsHotelReservation;
            if (nehopsHotelReservation2.getOwner() && nehopsHotelReservation2.Pn()) {
                arrayList2.add(nehopsHotelReservation);
            }
        }
        for (NehopsHotelReservation nehopsHotelReservation3 : C4423q.T0(arrayList2, new d())) {
            EnumC1461v enumC1461vIn = nehopsHotelReservation3.In();
            if (enumC1461vIn != null && (smartKeyRealmObjectP = nVar4.p(nVar4.t(nehopsHotelReservation3.Nn(), enumC1461vIn, nehopsHotelReservation3.Rn()), nehopsHotelReservation3.Nn(), enumC1461vIn, null, nehopsHotelReservation3.Rn(), true, m14)) != null) {
                m14.t1(smartKeyRealmObjectP);
            }
        }
        m14.x1(SmartKeyRealmObject.class).q("owner", Boolean.TRUE).t("keyStateValue", G.NONE.getValue()).I("checkInDatetime", C5737p.j(new Date())).w().a();
    }

    private final void l0(final Context context, final List<OnlineCheckinKeyStatus> onlineCheckInNotOwnerKeyStatusList) throws IOException {
        final ArrayList arrayList = new ArrayList();
        Iterator<T> it = onlineCheckInNotOwnerKeyStatusList.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                final M mC = B0.f46809a.c();
                try {
                    mC.k1(new M.a() { // from class: d8.k
                        @Override // io.realm.M.a
                        public final void a(M m10) throws IOException {
                            n.m0(arrayList, onlineCheckInNotOwnerKeyStatusList, mC, this, context, m10);
                        }
                    });
                    p337za.G g10 = p337za.G.f62060a;
                    Ia.b.a(mC, null);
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
                if (C4448t.a(((OnlineCheckInMergedHotelStays) obj2).getReservationNumber(), onlineCheckinKeyStatus.getReservationNumber())) {
                    obj = obj2;
                    break;
                }
            }
            OnlineCheckInMergedHotelStays onlineCheckInMergedHotelStays = (OnlineCheckInMergedHotelStays) obj;
            if (onlineCheckInMergedHotelStays != null) {
                List listJ0 = C4423q.J0(onlineCheckInMergedHotelStays.a(), onlineCheckinKeyStatus.j());
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listJ0) {
                    if (hashSet.add(((OnlineCheckinHotelStay) obj3).getStayDate())) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList.remove(onlineCheckInMergedHotelStays);
                arrayList.add(new OnlineCheckInMergedHotelStays(onlineCheckinKeyStatus.getReservationNumber(), C4423q.T0(arrayList2, new f())));
            } else {
                arrayList.add(new OnlineCheckInMergedHotelStays(onlineCheckinKeyStatus.getReservationNumber(), C4423q.T0(onlineCheckinKeyStatus.j(), new g())));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(List list, List list2, M m10, n nVar, Context context, M m11) throws IOException {
        Date checkInDate;
        M m12;
        n nVar2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OnlineCheckInMergedHotelStays onlineCheckInMergedHotelStays = (OnlineCheckInMergedHotelStays) it.next();
            for (OnlineCheckinHotelStay onlineCheckinHotelStay : onlineCheckInMergedHotelStays.a()) {
                EnumC1461v enumC1461vB = onlineCheckinHotelStay.b();
                if (enumC1461vB == null) {
                    m12 = m10;
                    nVar2 = nVar;
                } else {
                    m12 = m10;
                    nVar2 = nVar;
                    SmartKeyRealmObject smartKeyRealmObjectP = nVar2.p(nVar.t(onlineCheckInMergedHotelStays.getReservationNumber(), enumC1461vB, onlineCheckinHotelStay.getStayDate()), onlineCheckInMergedHotelStays.getReservationNumber(), enumC1461vB, onlineCheckinHotelStay.a(), onlineCheckinHotelStay.getStayDate(), false, m12);
                    if (smartKeyRealmObjectP != null) {
                        m12.t1(smartKeyRealmObjectP);
                    }
                }
                nVar = nVar2;
                m10 = m12;
            }
        }
        M m13 = m10;
        n nVar3 = nVar;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            OnlineCheckinKeyStatus onlineCheckinKeyStatus = (OnlineCheckinKeyStatus) it2.next();
            String reservationNumber = onlineCheckinKeyStatus.getReservationNumber();
            EnumC1461v enumC1461vH = onlineCheckinKeyStatus.h();
            if (enumC1461vH != null && (checkInDate = onlineCheckinKeyStatus.getCheckInDate()) != null) {
                String strT = nVar3.t(reservationNumber, enumC1461vH, checkInDate);
                SmartKeyRealmObject smartKeyRealmObjectK = nVar3.K(strT);
                nVar3.w(context, smartKeyRealmObjectK, onlineCheckinKeyStatus);
                m13.t1(nVar3.r(strT, smartKeyRealmObjectK, onlineCheckinKeyStatus));
            }
        }
        m13.x1(SmartKeyRealmObject.class).q("owner", Boolean.FALSE).t("keyStateValue", G.NONE.getValue()).I("checkInDatetime", C5737p.j(new Date())).w().a();
    }

    private final void n0(Context context, List<OnlineCheckinKeyStatus> onlineCheckInOwnerKeyStatusList) throws IOException {
        for (OnlineCheckinKeyStatus onlineCheckinKeyStatus : onlineCheckInOwnerKeyStatusList) {
            if (onlineCheckinKeyStatus.o() != G.NONE) {
                String reservationNumber = onlineCheckinKeyStatus.getReservationNumber();
                EnumC1461v enumC1461vH = onlineCheckinKeyStatus.h();
                if (enumC1461vH == null) {
                    enumC1461vH = EnumC1461v.DAH;
                }
                Date checkInDate = onlineCheckinKeyStatus.getCheckInDate();
                if (checkInDate == null) {
                    checkInDate = new Date();
                }
                String strT = t(reservationNumber, enumC1461vH, checkInDate);
                SmartKeyRealmObject smartKeyRealmObjectK = K(strT);
                w(context, smartKeyRealmObjectK, onlineCheckinKeyStatus);
                final SmartKeyRealmObject smartKeyRealmObjectR = r(strT, smartKeyRealmObjectK, onlineCheckinKeyStatus);
                final M mC = B0.f46809a.c();
                try {
                    mC.k1(new M.a() { // from class: d8.f
                        @Override // io.realm.M.a
                        public final void a(M m10) {
                            n.o0(mC, smartKeyRealmObjectR, m10);
                        }
                    });
                    p337za.G g10 = p337za.G.f62060a;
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(M m10, SmartKeyRealmObject smartKeyRealmObject, M m11) {
        m10.t1(smartKeyRealmObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(M m10, SmartKeyRealmObject smartKeyRealmObject, M m11) {
        m10.t1(smartKeyRealmObject);
    }

    private final String t(String receiptNo, EnumC1461v hotelCode, Date date) {
        return receiptNo + hotelCode.getValue() + O.a(date, "yyyy-MM-dd");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(M m10, SmartKeyRealmObject smartKeyRealmObject, M m11) {
        m10.t1(smartKeyRealmObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(M m10, String str, M m11) {
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) m10.x1(LastModifiedRealmObject.class).t("url", str).x();
        if (lastModifiedRealmObject != null) {
            lastModifiedRealmObject.zn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(M m10, SmartKeyRealmObject smartKeyRealmObject, M m11) {
        m10.t1(smartKeyRealmObject);
    }

    private final void w(Context context, SmartKeyRealmObject localSmartKeyData, OnlineCheckinKeyStatus onlineCheckInKeyStatus) {
        Long lTn = localSmartKeyData != null ? localSmartKeyData.Tn() : null;
        if (lTn == null || C4448t.a(localSmartKeyData.Kn(), onlineCheckInKeyStatus.getDownloadableNoticeDateTime())) {
            return;
        }
        x(context, lTn.longValue());
        localSmartKeyData.qo(null);
    }

    private final void x(Context context, long keyId) {
        X6.c cVar = new X6.c(context);
        try {
            X6.b bVarF = X6.b.f(cVar.getReadableDatabase(), keyId);
            if (bVarF != null) {
                bVarF.b(cVar.getReadableDatabase());
            }
        } finally {
            cVar.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(M m10, M m11) {
        m10.x1(SmartKeyRealmObject.class).q("owner", Boolean.TRUE).b().t("keyStateValue", G.NONE.getValue()).M().t("keyStateValue", G.INVALID.getValue()).l().w().a();
    }

    public final void A(final Context context) throws IOException {
        C4448t.f(context, "context");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: d8.b
                @Override // io.realm.M.a
                public final void a(M m10) {
                    n.B(mC, context, m10);
                }
            });
            p337za.G g10 = p337za.G.f62060a;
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

    public final OnlineCheckinGuide D(int id) throws IOException {
        M mC = B0.f46809a.c();
        try {
            OnlineCheckinGuide onlineCheckinGuide = (OnlineCheckinGuide) mC.x1(OnlineCheckinGuide.class).r("id", Integer.valueOf(id)).x();
            if (onlineCheckinGuide == null) {
                throw new DataNotFoundException();
            }
            Z zN0 = mC.N0(onlineCheckinGuide);
            C4448t.e(zN0, "copyFromRealm(...)");
            OnlineCheckinGuide onlineCheckinGuide2 = (OnlineCheckinGuide) zN0;
            Ia.b.a(mC, null);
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

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v11, types: [T, java.util.List] */
    public final List<OnlineCheckinGuide> E(String id, LocationType locationType) throws IOException {
        if (id == null) {
            return C4423q.k();
        }
        N n10 = new N();
        n10.f47257a = C4423q.k();
        M mC = B0.f46809a.c();
        try {
            SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) mC.x1(SmartKeyRealmObject.class).t("id", id).x();
            if (smartKeyRealmObject != null) {
                List listW0 = mC.W0(smartKeyRealmObject.Mn());
                if (locationType != null) {
                    C4448t.c(listW0);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listW0) {
                        if (((OnlineCheckinGuide) obj).Hn() == locationType) {
                            arrayList.add(obj);
                        }
                    }
                    listW0 = arrayList;
                }
                C4448t.e(listW0, "let(...)");
                n10.f47257a = C4423q.T0(listW0, new b());
                p337za.G g10 = p337za.G.f62060a;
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

    public final OnlineCheckInNoticeInfo G(int id) throws IOException {
        M mC = B0.f46809a.c();
        try {
            OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = (OnlineCheckInNoticeInfo) mC.x1(OnlineCheckInNoticeInfo.class).r("id", Integer.valueOf(id)).x();
            if (onlineCheckInNoticeInfo == null) {
                throw new DataNotFoundException();
            }
            Z zN0 = mC.N0(onlineCheckInNoticeInfo);
            C4448t.e(zN0, "copyFromRealm(...)");
            OnlineCheckInNoticeInfo onlineCheckInNoticeInfo2 = (OnlineCheckInNoticeInfo) zN0;
            Ia.b.a(mC, null);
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

    public final NoticeSmartKeyData H(List<? extends SmartKeyRealmObject> oldSmartKeyDataList, List<? extends SmartKeyRealmObject> updateSmartKeyDataList) {
        Object next;
        G gUn;
        C4448t.f(oldSmartKeyDataList, "oldSmartKeyDataList");
        C4448t.f(updateSmartKeyDataList, "updateSmartKeyDataList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<SmartKeyRealmObject> arrayList3 = new ArrayList();
        for (Object obj : oldSmartKeyDataList) {
            G gUn2 = ((SmartKeyRealmObject) obj).Un();
            if (gUn2 != null && a1.C(gUn2)) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList(C4423q.v(arrayList3, 10));
        for (SmartKeyRealmObject smartKeyRealmObject : arrayList3) {
            for (SmartKeyRealmObject smartKeyRealmObject2 : updateSmartKeyDataList) {
                if (C4448t.a(smartKeyRealmObject.getId(), smartKeyRealmObject2.getId()) && (gUn = smartKeyRealmObject2.Un()) != null && !a1.C(gUn)) {
                    arrayList.add(smartKeyRealmObject2);
                }
            }
            arrayList4.add(p337za.G.f62060a);
        }
        Set setU0 = C4423q.U0(updateSmartKeyDataList, oldSmartKeyDataList);
        ArrayList<SmartKeyRealmObject> arrayList5 = new ArrayList();
        for (Object obj2 : setU0) {
            if (((SmartKeyRealmObject) obj2).Un() == G.PRECHECKIN_ENABLE) {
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
                if (C4448t.a(smartKeyRealmObject4.getId(), smartKeyRealmObject3.getId()) && smartKeyRealmObject4.Un() == G.PRECHECKIN_ENABLE) {
                    break;
                }
            }
            if (((SmartKeyRealmObject) next) == null) {
                arrayList2.add(smartKeyRealmObject3);
            }
        }
        return new NoticeSmartKeyData(arrayList, arrayList2);
    }

    public final OnlineCheckinGroup I(String reservationNumber) throws IOException {
        C4448t.f(reservationNumber, "reservationNumber");
        M mC = B0.f46809a.c();
        try {
            OnlineCheckinGroup onlineCheckinGroup = (OnlineCheckinGroup) mC.x1(OnlineCheckinGroup.class).t("reservationNumber", reservationNumber).x();
            OnlineCheckinGroup onlineCheckinGroup2 = onlineCheckinGroup != null ? (OnlineCheckinGroup) mC.N0(onlineCheckinGroup) : null;
            Ia.b.a(mC, null);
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

    public final SmartKeyRealmObject K(String id) throws IOException {
        if (id == null) {
            return null;
        }
        M mC = B0.f46809a.c();
        try {
            SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) mC.x1(SmartKeyRealmObject.class).t("id", id).x();
            SmartKeyRealmObject smartKeyRealmObject2 = smartKeyRealmObject != null ? (SmartKeyRealmObject) mC.N0(smartKeyRealmObject) : null;
            Ia.b.a(mC, null);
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
    public final SmartKeyRealmObject L(String receiptNo, EnumC1461v hotelCode, Date useDate) throws IOException {
        SmartKeyRealmObject smartKeyRealmObject;
        Object next;
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(hotelCode, "hotelCode");
        C4448t.f(useDate, "useDate");
        M mC = B0.f46809a.c();
        try {
            C3483f0 c3483f0W = mC.x1(SmartKeyRealmObject.class).t("receiptNo", receiptNo).t("hotelCodeValue", hotelCode.getValue()).w();
            if (c3483f0W != null) {
                Iterator<E> it = c3483f0W.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    SmartKeyRealmObject smartKeyRealmObject2 = (SmartKeyRealmObject) next;
                    String strA = O.a(smartKeyRealmObject2.In(), "yyyy-MM-dd");
                    String strA2 = O.a(smartKeyRealmObject2.Jn(), "yyyy-MM-dd");
                    String strA3 = O.a(useDate, "yyyy-MM-dd");
                    if (strA3.compareTo(strA) >= 0 && strA3.compareTo(strA2) <= 0) {
                        break;
                    }
                }
                SmartKeyRealmObject smartKeyRealmObject3 = (SmartKeyRealmObject) next;
                if (smartKeyRealmObject3 != null) {
                    smartKeyRealmObject = (SmartKeyRealmObject) mC.N0(smartKeyRealmObject3);
                } else {
                    smartKeyRealmObject = null;
                }
            } else {
                smartKeyRealmObject = null;
            }
            Ia.b.a(mC, null);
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

    public final List<SmartKeyRealmObject> M() throws IOException {
        List<SmartKeyRealmObject> listK = C4423q.k();
        M mC = B0.f46809a.c();
        try {
            C3483f0 c3483f0W = mC.x1(SmartKeyRealmObject.class).w();
            if (c3483f0W != null) {
                listK = mC.W0(c3483f0W);
                p337za.G g10 = p337za.G.f62060a;
            }
            Ia.b.a(mC, null);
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

    public final SmartKeyRealmObject N(String receiptNo, String hotelCodeValue) throws IOException {
        Object next;
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(hotelCodeValue, "hotelCodeValue");
        M mC = B0.f46809a.c();
        try {
            C3483f0 c3483f0W = mC.x1(SmartKeyRealmObject.class).t("receiptNo", receiptNo).t("hotelCodeValue", hotelCodeValue).w();
            C4448t.c(c3483f0W);
            ArrayList arrayList = new ArrayList();
            for (Object obj : c3483f0W) {
                SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) obj;
                if (smartKeyRealmObject.Un() != G.NONE && smartKeyRealmObject.Un() != G.INVALID) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date dateIn = ((SmartKeyRealmObject) next).In();
                    do {
                        Object next2 = it.next();
                        Date dateIn2 = ((SmartKeyRealmObject) next2).In();
                        if (dateIn.compareTo(dateIn2) > 0) {
                            next = next2;
                            dateIn = dateIn2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            SmartKeyRealmObject smartKeyRealmObject2 = (SmartKeyRealmObject) next;
            SmartKeyRealmObject smartKeyRealmObject3 = smartKeyRealmObject2 != null ? (SmartKeyRealmObject) mC.N0(smartKeyRealmObject2) : null;
            Ia.b.a(mC, null);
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

    public final List<Date> O() throws IOException {
        ArrayList arrayList = new ArrayList();
        List<SmartKeyRealmObject> listM = M();
        ArrayList<SmartKeyRealmObject> arrayList2 = new ArrayList();
        for (Object obj : listM) {
            if (a1.B((SmartKeyRealmObject) obj)) {
                arrayList2.add(obj);
            }
        }
        for (SmartKeyRealmObject smartKeyRealmObject : arrayList2) {
            Date dateXn = smartKeyRealmObject.Xn();
            Date dateWn = smartKeyRealmObject.Wn();
            if (dateXn != null && dateWn != null) {
                arrayList.addAll(C(dateXn, dateWn));
            }
        }
        ArrayList<SmartKeyRealmObject> arrayList3 = new ArrayList();
        for (Object obj2 : listM) {
            if (a1.A((SmartKeyRealmObject) obj2)) {
                arrayList3.add(obj2);
            }
        }
        for (SmartKeyRealmObject smartKeyRealmObject2 : arrayList3) {
            arrayList.addAll(C(smartKeyRealmObject2.In(), smartKeyRealmObject2.Jn()));
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            calendar2.setTime((Date) obj3);
            C4448t.e(calendar2, "apply(...)");
            C4448t.c(calendar);
            if (C5715e.b(calendar2, calendar)) {
                arrayList4.add(obj3);
            }
        }
        arrayList.removeAll(arrayList4);
        return arrayList;
    }

    public final OnlineCheckinResponseV4 P(OnlineCheckinFormV4 onlineCheckInFormV4) throws ServerErrorException {
        C4448t.f(onlineCheckInFormV4, "onlineCheckInFormV4");
        OnlineCheckinResponseV4 c0785nBody = this.authOnlineCheckInService.postSmartCheckIn(onlineCheckInFormV4).execute().body();
        if (c0785nBody != null) {
            return c0785nBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void Q(String checkedInId, CheckInDevice checkInDevice) throws ServerErrorException, IOException {
        C4448t.f(checkedInId, "checkedInId");
        C4448t.f(checkInDevice, "checkInDevice");
        OnlineCheckinFormV4 onlineCheckinFormV4 = new OnlineCheckinFormV4(null, checkInDevice.getUuid(), 0, 0, checkInDevice.getHotelCode().getValue(), 13, null);
        List<SmartKeyRealmObject> listF = F(checkInDevice.getHotelCode());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (!C4448t.a(((SmartKeyRealmObject) obj).getId(), checkedInId)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            onlineCheckinFormV4.a(((SmartKeyRealmObject) it.next()).S9());
            P(onlineCheckinFormV4);
        }
    }

    public final Void R(OnlineCheckinUnlockFormV3 onlineCheckInUnlockFormV3) {
        C4448t.f(onlineCheckInUnlockFormV3, "onlineCheckInUnlockFormV3");
        return this.onlineCheckInService.postUnLockLog(onlineCheckInUnlockFormV3).execute().body();
    }

    public final void S(String id) throws IOException {
        OnlineCheckInNoticeInfo next;
        final SmartKeyRealmObject smartKeyRealmObjectK = K(id);
        if (smartKeyRealmObjectK == null) {
            return;
        }
        Iterator<OnlineCheckInNoticeInfo> it = smartKeyRealmObjectK.Yn().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.In());
        if (next != null) {
            W<OnlineCheckInNoticeInfo> wYn = smartKeyRealmObjectK.Yn();
            ArrayList arrayList = new ArrayList();
            for (OnlineCheckInNoticeInfo onlineCheckInNoticeInfo : wYn) {
                if (!onlineCheckInNoticeInfo.In()) {
                    arrayList.add(onlineCheckInNoticeInfo);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((OnlineCheckInNoticeInfo) it2.next()).Jn(true);
            }
            final M mC = B0.f46809a.c();
            try {
                mC.k1(new M.a() { // from class: d8.h
                    @Override // io.realm.M.a
                    public final void a(M m10) {
                        n.T(mC, smartKeyRealmObjectK, m10);
                    }
                });
                p337za.G g10 = p337za.G.f62060a;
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

    public final p337za.G U(String smartKeyId, int noticeId) throws IOException {
        OnlineCheckInNoticeInfo next;
        final SmartKeyRealmObject smartKeyRealmObjectK = K(smartKeyId);
        if (smartKeyRealmObjectK == null) {
            return null;
        }
        Iterator<OnlineCheckInNoticeInfo> it = smartKeyRealmObjectK.Yn().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.Fn() != noticeId);
        OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = next;
        if (onlineCheckInNoticeInfo != null && !onlineCheckInNoticeInfo.In()) {
            onlineCheckInNoticeInfo.Jn(true);
            final M mC = B0.f46809a.c();
            try {
                mC.k1(new M.a() { // from class: d8.e
                    @Override // io.realm.M.a
                    public final void a(M m10) {
                        n.V(mC, smartKeyRealmObjectK, m10);
                    }
                });
                p337za.G g10 = p337za.G.f62060a;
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
        return p337za.G.f62060a;
    }

    public final void W(Context context) {
        C4448t.f(context, "context");
        String[] stringArray = context.getResources().getStringArray(R$array.online_check_in_old_video_file_names);
        C4448t.e(stringArray, "getStringArray(...)");
        for (String str : stringArray) {
            C4448t.c(str);
            X(context, str);
        }
        String[] stringArray2 = context.getResources().getStringArray(R$array.online_check_in_old_vip_video_file_names);
        C4448t.e(stringArray2, "getStringArray(...)");
        for (String str2 : stringArray2) {
            C4448t.c(str2);
            X(context, str2);
        }
    }

    public final List<OnlineCheckinDevice> Y() throws ServerErrorException {
        OnlineCheckinDeviceResponse onlineCheckinDeviceResponseBody = this.onlineCheckInService.requestSmartCheckInDevices().execute().body();
        if (onlineCheckinDeviceResponseBody != null) {
            return onlineCheckinDeviceResponseBody.a();
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void Z(final String textLog) {
        C4448t.f(textLog, "textLog");
        Q.e("ClientGeneralLogs", new Ka.a() { // from class: d8.i
            @Override // Ka.a
            public final Object invoke() {
                return n.a0(this.f32836a, textLog);
            }
        });
    }

    @Override // p049d8.p
    public SmartKeyRealmObject a(String str, String str2, EnumC1461v enumC1461v, EnumC1439f enumC1439f, Date date, boolean z10) {
        return p.b.e(this, str, str2, enumC1461v, enumC1439f, date, z10);
    }

    public final OnlineCheckinKeyResponseV4 b0(String receiptNo, EnumC1461v hotelCode) throws ServerErrorException {
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(hotelCode, "hotelCode");
        OnlineCheckinKeyResponseV4 onlineCheckinKeyResponseV4Body = this.lastModifiedOnlineCheckInService.requestDownloadKey(receiptNo, hotelCode.getValue()).execute().body();
        if (onlineCheckinKeyResponseV4Body != null) {
            return onlineCheckinKeyResponseV4Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final OnlineCheckinGroupResponse c0(String reservationNumber) throws ServerErrorException {
        C4448t.f(reservationNumber, "reservationNumber");
        OnlineCheckinGroupResponse onlineCheckinGroupResponseBody = this.authOnlineCheckInService.requestOnlineCheckInGroupMembers(reservationNumber).execute().body();
        if (onlineCheckinGroupResponseBody != null) {
            return onlineCheckinGroupResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final OnlineCheckinGroup d0(OnlineCheckinGroupAssignRequest onlineCheckInGroupAssignRequest) throws ServerErrorException, IOException {
        C4448t.f(onlineCheckInGroupAssignRequest, "onlineCheckInGroupAssignRequest");
        OnlineCheckinGroupRegistrationResponse onlineCheckinGroupRegistrationResponseBody = this.authOnlineCheckInService.requestOnlineCheckInGroupMembersUpdate(onlineCheckInGroupAssignRequest).execute().body();
        if (onlineCheckinGroupRegistrationResponseBody == null) {
            throw new ServerErrorException(null, null, 3, null);
        }
        OnlineCheckinGroup onlineCheckinGroupFn = onlineCheckinGroupRegistrationResponseBody.Fn();
        if (onlineCheckinGroupFn != null) {
            g0(onlineCheckinGroupFn);
        }
        return onlineCheckinGroupFn;
    }

    public final OnlineCheckinKeyStatusResponseV4 e0() {
        return this.eTagOnlineCheckInService.requestOnlineCheckInKeyStatuses().execute().body();
    }

    public final void g0(final OnlineCheckinGroup onlineCheckInGroup) throws IOException {
        C4448t.f(onlineCheckInGroup, "onlineCheckInGroup");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: d8.m
                @Override // io.realm.M.a
                public final void a(M m10) {
                    n.h0(mC, onlineCheckInGroup, m10);
                }
            });
            p337za.G g10 = p337za.G.f62060a;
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

    public final void i0(final ReservationHistoriesResponseV2 reservationHistoriesResponse) throws IOException {
        C4448t.f(reservationHistoriesResponse, "reservationHistoriesResponse");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: d8.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    n.j0(reservationHistoriesResponse, mC, this, m10);
                }
            });
            p337za.G g10 = p337za.G.f62060a;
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

    public final void k0(Context context, OnlineCheckinKeyStatusResponseV4 onlineCheckInKeyStatusResponseV4) throws IOException {
        C4448t.f(context, "context");
        C4448t.f(onlineCheckInKeyStatusResponseV4, "onlineCheckInKeyStatusResponseV4");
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

    public final boolean o(Context context, m smartKeyMovieType, String folder) {
        C4448t.f(context, "context");
        C4448t.f(smartKeyMovieType, "smartKeyMovieType");
        if (folder == null) {
            return true;
        }
        String strB = smartKeyMovieType.b(folder);
        l.Companion aVar = l.INSTANCE;
        return (aVar.e(context, strB) && aVar.f(context, strB)) ? false : true;
    }

    public SmartKeyRealmObject p(String str, String str2, EnumC1461v enumC1461v, EnumC1439f enumC1439f, Date date, boolean z10, M m10) {
        return p.b.a(this, str, str2, enumC1461v, enumC1439f, date, z10, m10);
    }

    public final void p0(Context context) throws IOException {
        C4448t.f(context, "context");
        OnlineCheckinKeyStatusResponseV4 onlineCheckinKeyStatusResponseV4E0 = e0();
        if (onlineCheckinKeyStatusResponseV4E0 != null) {
            A(context);
            k0(context, onlineCheckinKeyStatusResponseV4E0);
        }
    }

    public void q(SmartKeyRealmObject smartKeyRealmObject, long j10, OnlineCheckinKeyResponseV4 onlineCheckinKeyResponseV4) {
        p.b.b(this, smartKeyRealmObject, j10, onlineCheckinKeyResponseV4);
    }

    public final void q0(String smartKeyId) throws IOException {
        C4448t.f(smartKeyId, "smartKeyId");
        final SmartKeyRealmObject smartKeyRealmObjectK = K(smartKeyId);
        if (smartKeyRealmObjectK != null) {
            if (smartKeyRealmObjectK.co()) {
                smartKeyRealmObjectK = null;
            }
            if (smartKeyRealmObjectK != null) {
                smartKeyRealmObjectK.Ao(true);
                final M mC = B0.f46809a.c();
                try {
                    mC.k1(new M.a() { // from class: d8.j
                        @Override // io.realm.M.a
                        public final void a(M m10) {
                            n.r0(mC, smartKeyRealmObjectK, m10);
                        }
                    });
                    p337za.G g10 = p337za.G.f62060a;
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
    }

    public SmartKeyRealmObject r(String str, SmartKeyRealmObject smartKeyRealmObject, OnlineCheckinKeyStatus onlineCheckinKeyStatus) {
        return p.b.c(this, str, smartKeyRealmObject, onlineCheckinKeyStatus);
    }

    public void s(SmartKeyRealmObject smartKeyRealmObject, OnlineCheckinResponseV4 c0785n) {
        p.b.d(this, smartKeyRealmObject, c0785n);
    }

    public final void s0(Context context, final SmartKeyRealmObject smartKey, OnlineCheckinKeyResponseV4 onlineCheckInKeyResponseV4) throws SmartKeySaveException {
        C4448t.f(context, "context");
        C4448t.f(smartKey, "smartKey");
        C4448t.f(onlineCheckInKeyResponseV4, "onlineCheckInKeyResponseV4");
        long jF0 = f0(context, onlineCheckInKeyResponseV4.getKeyData());
        if (jF0 == -1) {
            Z("Key Download MiwaLockDB Error : Fail Insert");
            throw new SmartKeySaveException();
        }
        try {
            q(smartKey, jF0, onlineCheckInKeyResponseV4);
            final M mC = B0.f46809a.c();
            try {
                mC.k1(new M.a() { // from class: d8.g
                    @Override // io.realm.M.a
                    public final void a(M m10) {
                        n.v0(mC, smartKey, m10);
                    }
                });
                p337za.G g10 = p337za.G.f62060a;
                Ia.b.a(mC, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(mC, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            Z("Key Download ApplicationDB Error : " + e10 + " Insert or Update");
        }
    }

    public final void t0(String id, OnlineCheckinResponseV4 onlineCheckInResponseV4) throws IOException {
        C4448t.f(id, "id");
        C4448t.f(onlineCheckInResponseV4, "onlineCheckInResponseV4");
        final SmartKeyRealmObject smartKeyRealmObjectK = K(id);
        if (smartKeyRealmObjectK == null) {
            return;
        }
        s(smartKeyRealmObjectK, onlineCheckInResponseV4);
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: d8.l
                @Override // io.realm.M.a
                public final void a(M m10) {
                    n.u0(mC, smartKeyRealmObjectK, m10);
                }
            });
            p337za.G g10 = p337za.G.f62060a;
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

    public final void u(String receiptNo, EnumC1461v hotelCode) throws IOException {
        if (receiptNo == null || hotelCode == null) {
            return;
        }
        final String str = "https://api-portal.tokyodisneyresort.jp/rest/v6/onlinecheckin/key/" + receiptNo + "/" + hotelCode.getValue();
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: d8.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    n.v(mC, str, m10);
                }
            });
            p337za.G g10 = p337za.G.f62060a;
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

    public final void y() throws IOException {
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: d8.c
                @Override // io.realm.M.a
                public final void a(M m10) {
                    n.z(mC, m10);
                }
            });
            p337za.G g10 = p337za.G.f62060a;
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
