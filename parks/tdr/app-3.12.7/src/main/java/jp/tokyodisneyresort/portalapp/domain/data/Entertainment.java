package jp.tokyodisneyresort.portalapp.domain.data;

import L7.H;
import L7.N;
import M7.a;
import M7.c;
import io.realm.AbstractC3465c0;
import io.realm.L1;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Entertainment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0091\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0003\b\u009f\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BÁ\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\b\b\u0002\u0010!\u001a\u00020\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\b\b\u0002\u0010&\u001a\u00020\u0019\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\r\u0012\b\b\u0002\u0010+\u001a\u00020\u0019\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r\u0012\b\b\u0002\u00100\u001a\u00020\u0019\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\b\b\u0002\u00103\u001a\u00020\u0006\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u000201HÖ\u0001¢\u0006\u0004\b<\u0010=J\u001a\u0010@\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u00010>HÖ\u0003¢\u0006\u0004\b@\u0010AR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010;\"\u0004\bK\u0010LR\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010I\u001a\u0004\bN\u0010;\"\u0004\bO\u0010LR\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010C\u001a\u0004\bQ\u0010E\"\u0004\bR\u0010GR\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bS\u0010I\u001a\u0004\bT\u0010;\"\u0004\bU\u0010LR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bb\u0010I\u001a\u0004\bc\u0010;\"\u0004\bd\u0010LR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\be\u0010I\u001a\u0004\bf\u0010;\"\u0004\bg\u0010LR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bh\u0010]\u001a\u0004\bi\u0010_\"\u0004\bj\u0010aR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bk\u0010]\u001a\u0004\bl\u0010_\"\u0004\bm\u0010aR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bn\u0010I\u001a\u0004\bo\u0010;\"\u0004\bp\u0010LR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bq\u0010I\u001a\u0004\br\u0010;\"\u0004\bs\u0010LR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bt\u0010I\u001a\u0004\bu\u0010;\"\u0004\bv\u0010LR\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b}\u0010]\u001a\u0004\b~\u0010_\"\u0004\b\u007f\u0010aR'\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010I\u001a\u0005\b\u0081\u0001\u0010;\"\u0005\b\u0082\u0001\u0010LR%\u0010\u001e\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010x\u001a\u0005\b\u0084\u0001\u0010z\"\u0005\b\u0085\u0001\u0010|R'\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010I\u001a\u0005\b\u0087\u0001\u0010;\"\u0005\b\u0088\u0001\u0010LR+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010]\u001a\u0005\b\u008a\u0001\u0010_\"\u0005\b\u008b\u0001\u0010aR%\u0010!\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010I\u001a\u0005\b\u008d\u0001\u0010;\"\u0005\b\u008e\u0001\u0010LR*\u0010\"\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R%\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010x\u001a\u0005\b\u0096\u0001\u0010z\"\u0005\b\u0097\u0001\u0010|R%\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010x\u001a\u0005\b\u0099\u0001\u0010z\"\u0005\b\u009a\u0001\u0010|R%\u0010%\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010x\u001a\u0005\b\u009c\u0001\u0010z\"\u0005\b\u009d\u0001\u0010|R%\u0010&\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010x\u001a\u0005\b\u009f\u0001\u0010z\"\u0005\b \u0001\u0010|R*\u0010(\u001a\u0004\u0018\u00010'8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R+\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b§\u0001\u0010]\u001a\u0005\b¨\u0001\u0010_\"\u0005\b©\u0001\u0010aR%\u0010+\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\bª\u0001\u0010x\u001a\u0005\b«\u0001\u0010z\"\u0005\b¬\u0001\u0010|R'\u0010,\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u0010I\u001a\u0005\b®\u0001\u0010;\"\u0005\b¯\u0001\u0010LR'\u0010-\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b°\u0001\u0010I\u001a\u0005\b±\u0001\u0010;\"\u0005\b²\u0001\u0010LR+\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b³\u0001\u0010]\u001a\u0005\b´\u0001\u0010_\"\u0005\bµ\u0001\u0010aR%\u00100\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¶\u0001\u0010x\u001a\u0005\b·\u0001\u0010z\"\u0005\b¸\u0001\u0010|R*\u00102\u001a\u0004\u0018\u0001018\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R%\u00103\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¿\u0001\u0010I\u001a\u0005\bÀ\u0001\u0010;\"\u0005\bÁ\u0001\u0010LR)\u00105\u001a\u0004\u0018\u0001048\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\bC\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R*\u00107\u001a\u0004\u0018\u0001068\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R&\u0010Ð\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\bÍ\u0001\u0010I\u001a\u0005\bÎ\u0001\u0010;\"\u0005\bÏ\u0001\u0010LR(\u0010Õ\u0001\u001a\u0002018V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÑ\u0001\u0010¿\u0001\u001a\u0005\bÒ\u0001\u0010=\"\u0006\bÓ\u0001\u0010Ô\u0001R(\u0010Ù\u0001\u001a\u0002018V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÖ\u0001\u0010¿\u0001\u001a\u0005\b×\u0001\u0010=\"\u0006\bØ\u0001\u0010Ô\u0001R&\u0010Ý\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\bÚ\u0001\u0010I\u001a\u0005\bÛ\u0001\u0010;\"\u0005\bÜ\u0001\u0010LR0\u0010ä\u0001\u001a\u0005\u0018\u00010Þ\u00012\n\u0010ß\u0001\u001a\u0005\u0018\u00010Þ\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R,\u0010ê\u0001\u001a\u00030å\u00012\b\u0010ß\u0001\u001a\u00030å\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0006\bè\u0001\u0010é\u0001R(\u0010ë\u0001\u001a\u0002018V@\u0016X\u0097\u000e¢\u0006\u0017\n\u0006\bë\u0001\u0010¿\u0001\u001a\u0005\bì\u0001\u0010=\"\u0006\bí\u0001\u0010Ô\u0001¨\u0006î\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Lio/realm/c0;", "LM7/a;", "LM7/c;", "", "id", "", "name", "nameKana", "weight", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcements", "sponsor", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "accessibilities", "locationCode", "latitude", "longitude", "", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "souvenirMedal", "note", "filters", "facilityCode", "photoMapFlg", "standbyPass", "premierAccess", "entryRequest", "dummyFacility", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentType;", "entertainmentType", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentEffect;", "effects", "reservation", "onlineReservationTypeValue", "facilityCodeForReservation", "Ljp/tokyodisneyresort/portalapp/domain/data/ViewingLocation;", "viewingLocations", "specialEvent", "", "showRunningTime", "analyticsName", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;", "condition", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentSchedule;", "schedule", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Boolean;ZZZZLjp/tokyodisneyresort/portalapp/domain/data/EntertainmentType;Lio/realm/W;ZLjava/lang/String;Ljava/lang/String;Lio/realm/W;ZLjava/lang/Integer;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentSchedule;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "th", "setNameKana", "d", "U9", "setWeight", "e", "Pn", "setParkTypeValue", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "g", "Lio/realm/W;", "Xg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "h", "Cd", "setSponsor", "i", "Vb", "setOverview", "j", "Ta", "setTags", "k", "ab", "setAccessibilities", "l", "Mn", "setLocationCode", "m", "getLatitude", "setLatitude", "n", "getLongitude", "setLongitude", "o", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "p", "mn", "setImages", "q", "Hh", "setThumbnail", "r", "Un", "setSouvenirMedal", "s", "ua", "setNote", "t", "getFilters", "setFilters", "u", "a4", "setFacilityCode", "v", "Ljava/lang/Boolean;", "Qn", "()Ljava/lang/Boolean;", "setPhotoMapFlg", "(Ljava/lang/Boolean;)V", "w", "Wn", "setStandbyPass", "x", "Rn", "setPremierAccess", "y", "Jn", "setEntryRequest", "z", "sb", "setDummyFacility", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentType;", "In", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentType;", "setEntertainmentType", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentType;)V", "B", "Hn", "setEffects", "C", "Sn", "setReservation", "D", "On", "setOnlineReservationTypeValue", "E", "Kn", "setFacilityCodeForReservation", "F", "Xn", "setViewingLocations", "G", "Vn", "setSpecialEvent", "H", "Ljava/lang/Integer;", "B4", "()Ljava/lang/Integer;", "setShowRunningTime", "(Ljava/lang/Integer;)V", "I", "Fn", "setAnalyticsName", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;", "Gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;", "Yn", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;)V", "K", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentSchedule;", "Tn", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentSchedule;", "Zn", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentSchedule;)V", "L", "pl", "setMapId", "mapId", "M", "Ce", "setIconRes", "(I)V", "iconRes", "N", "wd", "setSelectedIconRes", "selectedIconRes", "O", "getTitle", "setTitle", "title", "LL7/H;", "value", "Nn", "()LL7/H;", "setOnlineReservation", "(LL7/H;)V", "onlineReservation", "LL7/N;", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "invalidIconRes", "Ln", "setInvalidIconRes", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Entertainment extends AbstractC3465c0 implements a, c, L1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("entertainmentType")
    private EntertainmentType entertainmentType;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("effects")
    private W<EntertainmentEffect> effects;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("reservation")
    private boolean reservation;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("onlineReservation")
    private String onlineReservationTypeValue;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("facilityCodeForReservation")
    private String facilityCodeForReservation;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("viewingLocations")
    private W<ViewingLocation> viewingLocations;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("specialEvent")
    private boolean specialEvent;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("showRunningTime")
    private Integer showRunningTime;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private EntertainmentConditionV7 condition;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private EntertainmentSchedule schedule;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("nameKana")
    private String nameKana;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("weight")
    private long weight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("area")
    private Area area;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("announcements")
    private W<Announcement> announcements;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("sponsor")
    private String sponsor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("overview")
    private String overview;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("tags")
    private W<Tag> tags;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("accessibilities")
    private W<Accessibility> accessibilities;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("locationCode")
    private String locationCode;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("latitude")
    private String latitude;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("longitude")
    private String longitude;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("insideMap")
    private boolean insideMap;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("images")
    private W<RealmString> images;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("thumbnail")
    private String thumbnail;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("souvenirMedal")
    private boolean souvenirMedal;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("note")
    private String note;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("filters")
    private W<RealmString> filters;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("photoMapFlg")
    private Boolean photoMapFlg;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("standbyPass")
    private boolean standbyPass;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("premierAccess")
    private boolean premierAccess;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("entryRequest")
    private boolean entryRequest;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("dummyFacility")
    private boolean dummyFacility;

    /* JADX WARN: Multi-variable type inference failed */
    public Entertainment() {
        this(0L, null, null, 0L, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, false, false, false, false, null, null, false, null, null, null, false, null, null, null, null, -1, 31, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void B2(String str) {
        this.onlineReservationTypeValue = str;
    }

    public Integer B4() {
        return getShowRunningTime();
    }

    /* JADX INFO: renamed from: B6, reason: from getter */
    public EntertainmentSchedule getSchedule() {
        return this.schedule;
    }

    @Override // M7.c
    public boolean Ba() {
        return c.a.a(this);
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public W getTags() {
        return this.tags;
    }

    @Override // M7.a
    public String Cd() {
        return getSponsor();
    }

    @Override // M7.c
    /* JADX INFO: renamed from: Ce */
    public int getIconRes() {
        return R$drawable.icon_showparade_01;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public void D0(W w10) {
        this.announcements = w10;
    }

    public String Fn() {
        return getAnalyticsName();
    }

    public EntertainmentConditionV7 Gn() {
        return getCondition();
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public String getOverview() {
        return this.overview;
    }

    @Override // M7.a
    public String Hh() {
        return getThumbnail();
    }

    public W<EntertainmentEffect> Hn() {
        return getEffects();
    }

    public void I0(boolean z10) {
        this.premierAccess = z10;
    }

    /* JADX INFO: renamed from: I1, reason: from getter */
    public EntertainmentConditionV7 getCondition() {
        return this.condition;
    }

    public EntertainmentType In() {
        return getEntertainmentType();
    }

    public void J0(String str) {
        this.overview = str;
    }

    public void J2(String str) {
        this.facilityCodeForReservation = str;
    }

    public boolean Jn() {
        return getEntryRequest();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[RETURN] */
    @Override // M7.a, M7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), Pn())) {
                if (n10 == null) {
                    return N.TDL;
                }
                return n10;
            }
        }
        n10 = null;
        if (n10 == null) {
            return N.TDL;
        }
        return n10;
    }

    public String Kn() {
        return getFacilityCodeForReservation();
    }

    public void L0(W w10) {
        this.accessibilities = w10;
    }

    public void L6(W w10) {
        this.effects = w10;
    }

    public int Ln() {
        return R$drawable.icon_24_show_parade_steel_gray;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void M0(String str) {
        this.locationCode = str;
    }

    public void Md(EntertainmentType entertainmentType) {
        this.entertainmentType = entertainmentType;
    }

    public String Mn() {
        return getLocationCode();
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public W getAccessibilities() {
        return this.accessibilities;
    }

    public void N2(boolean z10) {
        this.reservation = z10;
    }

    /* JADX INFO: renamed from: Ni, reason: from getter */
    public EntertainmentType getEntertainmentType() {
        return this.entertainmentType;
    }

    public H Nn() {
        for (H h10 : H.values()) {
            if (C4448t.a(h10.getValue(), On())) {
                return h10;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public Boolean getPhotoMapFlg() {
        return this.photoMapFlg;
    }

    public String On() {
        return getOnlineReservationTypeValue();
    }

    public void P(Area area) {
        this.area = area;
    }

    public String Pn() {
        return getParkTypeValue();
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    public Boolean Qn() {
        return getPhotoMapFlg();
    }

    public void R(String str) {
        this.nameKana = str;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public W getAnnouncements() {
        return this.announcements;
    }

    /* JADX INFO: renamed from: Re, reason: from getter */
    public boolean getSpecialEvent() {
        return this.specialEvent;
    }

    public boolean Rn() {
        return getPremierAccess();
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void S0(boolean z10) {
        this.standbyPass = z10;
    }

    public boolean Sn() {
        return getReservation();
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public boolean getEntryRequest() {
        return this.entryRequest;
    }

    public void T0(Boolean bool) {
        this.photoMapFlg = bool;
    }

    @Override // M7.a
    public W<Tag> Ta() {
        return getTags();
    }

    public EntertainmentSchedule Tn() {
        return getSchedule();
    }

    public void U(W w10) {
        this.images = w10;
    }

    @Override // M7.a
    public long U9() {
        return getWeight();
    }

    public boolean Un() {
        return getSouvenirMedal();
    }

    @Override // M7.a
    public String Vb() {
        return getOverview();
    }

    public boolean Vn() {
        return getSpecialEvent();
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public String getSponsor() {
        return this.sponsor;
    }

    public boolean Wn() {
        return getStandbyPass();
    }

    public void X(String str) {
        this.sponsor = str;
    }

    /* JADX INFO: renamed from: X4, reason: from getter */
    public Integer getShowRunningTime() {
        return this.showRunningTime;
    }

    @Override // M7.a
    public W<Announcement> Xg() {
        return getAnnouncements();
    }

    public W<ViewingLocation> Xn() {
        return getViewingLocations();
    }

    public void Yn(EntertainmentConditionV7 entertainmentConditionV7) {
        vj(entertainmentConditionV7);
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public W getImages() {
        return this.images;
    }

    public void Zn(EntertainmentSchedule entertainmentSchedule) {
        jk(entertainmentSchedule);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    @Override // M7.a
    public String a4() {
        return getFacilityCode();
    }

    public void a5(Integer num) {
        this.showRunningTime = num;
    }

    @Override // M7.a
    public W<Accessibility> ab() {
        return getAccessibilities();
    }

    @Override // M7.a
    public Area an() {
        return getArea();
    }

    public void b(String str) {
        this.name = str;
    }

    public void b0(boolean z10) {
        this.entryRequest = z10;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: ch, reason: from getter */
    public W getViewingLocations() {
        return this.viewingLocations;
    }

    public void d(long j10) {
        this.id = j10;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public void e0(String str) {
        this.note = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Entertainment)) {
            return false;
        }
        Entertainment entertainment = (Entertainment) other;
        return getId() == entertainment.getId() && C4448t.a(getName(), entertainment.getName()) && C4448t.a(th(), entertainment.th()) && U9() == entertainment.U9() && C4448t.a(Pn(), entertainment.Pn()) && C4448t.a(an(), entertainment.an()) && C4448t.a(Xg(), entertainment.Xg()) && C4448t.a(Cd(), entertainment.Cd()) && C4448t.a(Vb(), entertainment.Vb()) && C4448t.a(Ta(), entertainment.Ta()) && C4448t.a(ab(), entertainment.ab()) && C4448t.a(Mn(), entertainment.Mn()) && C4448t.a(getLatitude(), entertainment.getLatitude()) && C4448t.a(getLongitude(), entertainment.getLongitude()) && getInsideMap() == entertainment.getInsideMap() && C4448t.a(mn(), entertainment.mn()) && C4448t.a(Hh(), entertainment.Hh()) && Un() == entertainment.Un() && C4448t.a(ua(), entertainment.ua()) && C4448t.a(getFilters(), entertainment.getFilters()) && C4448t.a(a4(), entertainment.a4()) && C4448t.a(Qn(), entertainment.Qn()) && Wn() == entertainment.Wn() && Rn() == entertainment.Rn() && Jn() == entertainment.Jn() && sb() == entertainment.sb() && C4448t.a(In(), entertainment.In()) && C4448t.a(Hn(), entertainment.Hn()) && Sn() == entertainment.Sn() && C4448t.a(On(), entertainment.On()) && C4448t.a(Kn(), entertainment.Kn()) && C4448t.a(Xn(), entertainment.Xn()) && Vn() == entertainment.Vn() && C4448t.a(B4(), entertainment.B4()) && C4448t.a(Fn(), entertainment.Fn()) && C4448t.a(Gn(), entertainment.Gn()) && C4448t.a(Tn(), entertainment.Tn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public boolean getPremierAccess() {
        return this.premierAccess;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public String getNote() {
        return this.note;
    }

    @Override // M7.a
    public W<RealmString> getFilters() {
        return getFilters();
    }

    @Override // M7.a
    public long getId() {
        return getId();
    }

    @Override // M7.a, M7.c
    public String getLatitude() {
        return getLatitude();
    }

    @Override // M7.a, M7.c
    public String getLongitude() {
        return getLongitude();
    }

    @Override // M7.a
    public String getName() {
        return getName();
    }

    @Override // M7.c
    public String getTitle() {
        return getName();
    }

    public void gn(W w10) {
        this.viewingLocations = w10;
    }

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + th().hashCode()) * 31) + Long.hashCode(U9())) * 31) + Pn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + Xg().hashCode()) * 31) + (Cd() == null ? 0 : Cd().hashCode())) * 31) + (Vb() == null ? 0 : Vb().hashCode())) * 31) + Ta().hashCode()) * 31) + ab().hashCode()) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() == null ? 0 : getLongitude().hashCode())) * 31) + Boolean.hashCode(getInsideMap())) * 31) + mn().hashCode()) * 31) + (Hh() == null ? 0 : Hh().hashCode())) * 31) + Boolean.hashCode(Un())) * 31) + (ua() == null ? 0 : ua().hashCode())) * 31) + getFilters().hashCode()) * 31) + a4().hashCode()) * 31) + (Qn() == null ? 0 : Qn().hashCode())) * 31) + Boolean.hashCode(Wn())) * 31) + Boolean.hashCode(Rn())) * 31) + Boolean.hashCode(Jn())) * 31) + Boolean.hashCode(sb())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + Hn().hashCode()) * 31) + Boolean.hashCode(Sn())) * 31) + (On() == null ? 0 : On().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + Xn().hashCode()) * 31) + Boolean.hashCode(Vn())) * 31) + (B4() == null ? 0 : B4().hashCode())) * 31) + Fn().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Tn() != null ? Tn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void j(long j10) {
        this.weight = j10;
    }

    public void jk(EntertainmentSchedule entertainmentSchedule) {
        this.schedule = entertainmentSchedule;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    public void m0(W w10) {
        this.filters = w10;
    }

    @Override // M7.a, M7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        return getInsideMap();
    }

    @Override // M7.a
    public W<RealmString> mn() {
        return getImages();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public W getFilters() {
        return this.filters;
    }

    /* JADX INFO: renamed from: n2, reason: from getter */
    public boolean getReservation() {
        return this.reservation;
    }

    public void o(String str) {
        this.longitude = str;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public boolean getStandbyPass() {
        return this.standbyPass;
    }

    public void p(String str) {
        this.latitude = str;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: pl */
    public String getMapId() {
        return getId() + "Entertainment";
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public boolean getSouvenirMedal() {
        return this.souvenirMedal;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    public void r0(boolean z10) {
        this.souvenirMedal = z10;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    @Override // M7.a
    public boolean sb() {
        return getDummyFacility();
    }

    public void t(boolean z10) {
        this.insideMap = z10;
    }

    @Override // M7.a
    public String th() {
        return getNameKana();
    }

    public String toString() {
        return "Entertainment(id=" + getId() + ", name=" + getName() + ", nameKana=" + th() + ", weight=" + U9() + ", parkTypeValue=" + Pn() + ", area=" + an() + ", announcements=" + Xg() + ", sponsor=" + Cd() + ", overview=" + Vb() + ", tags=" + Ta() + ", accessibilities=" + ab() + ", locationCode=" + Mn() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", insideMap=" + getInsideMap() + ", images=" + mn() + ", thumbnail=" + Hh() + ", souvenirMedal=" + Un() + ", note=" + ua() + ", filters=" + getFilters() + ", facilityCode=" + a4() + ", photoMapFlg=" + Qn() + ", standbyPass=" + Wn() + ", premierAccess=" + Rn() + ", entryRequest=" + Jn() + ", dummyFacility=" + sb() + ", entertainmentType=" + In() + ", effects=" + Hn() + ", reservation=" + Sn() + ", onlineReservationTypeValue=" + On() + ", facilityCodeForReservation=" + Kn() + ", viewingLocations=" + Xn() + ", specialEvent=" + Vn() + ", showRunningTime=" + B4() + ", analyticsName=" + Fn() + ", condition=" + Gn() + ", schedule=" + Tn() + ")";
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public String getLocationCode() {
        return this.locationCode;
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public String getOnlineReservationTypeValue() {
        return this.onlineReservationTypeValue;
    }

    @Override // M7.a
    public String ua() {
        return getNote();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    public void vj(EntertainmentConditionV7 entertainmentConditionV7) {
        this.condition = entertainmentConditionV7;
    }

    /* JADX INFO: renamed from: w6, reason: from getter */
    public W getEffects() {
        return this.effects;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        return R$drawable.icon_showparade_02;
    }

    public void x(int i10) {
        this.selectedIconRes = i10;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public boolean getDummyFacility() {
        return this.dummyFacility;
    }

    public void y(int i10) {
        this.iconRes = i10;
    }

    public void y0(boolean z10) {
        this.dummyFacility = z10;
    }

    public void yn(boolean z10) {
        this.specialEvent = z10;
    }

    public void z(String str) {
        this.mapId = str;
    }

    public void z0(W w10) {
        this.tags = w10;
    }

    /* JADX INFO: renamed from: z2, reason: from getter */
    public String getFacilityCodeForReservation() {
        return this.facilityCodeForReservation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Entertainment(long j10, String str, String str2, long j11, String str3, Area area, W w10, String str4, String str5, W w11, W w12, String str6, String str7, String str8, boolean z10, W w13, String str9, boolean z11, String str10, W w14, String str11, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, EntertainmentType entertainmentType, W w15, boolean z16, String str12, String str13, W w16, boolean z17, Integer num, String str14, EntertainmentConditionV7 entertainmentConditionV7, EntertainmentSchedule entertainmentSchedule, int i10, int i11, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) == 0 ? j11 : 0L, (i10 & 16) != 0 ? "TDL" : str3, (i10 & 32) != 0 ? null : area, (i10 & 64) != 0 ? new W() : w10, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? new W() : w11, (i10 & 1024) != 0 ? new W() : w12, (i10 & 2048) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : str8, (i10 & 16384) != 0 ? false : z10, (i10 & 32768) != 0 ? new W() : w13, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? false : z11, (i10 & 262144) != 0 ? null : str10, (i10 & 524288) != 0 ? new W() : w14, (i10 & 1048576) != 0 ? "" : str11, (i10 & 2097152) != 0 ? null : bool, (i10 & 4194304) != 0 ? false : z12, (i10 & 8388608) != 0 ? false : z13, (i10 & 16777216) != 0 ? false : z14, (i10 & 33554432) != 0 ? false : z15, (i10 & 67108864) != 0 ? null : entertainmentType, (i10 & 134217728) != 0 ? new W() : w15, (i10 & 268435456) != 0 ? false : z16, (i10 & 536870912) != 0 ? null : str12, (i10 & 1073741824) != 0 ? null : str13, (i10 & Integer.MIN_VALUE) != 0 ? new W() : w16, (i11 & 1) == 0 ? z17 : false, (i11 & 2) != 0 ? null : num, (i11 & 4) == 0 ? str14 : "", (i11 & 8) != 0 ? null : entertainmentConditionV7, (i11 & 16) != 0 ? null : entertainmentSchedule);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Entertainment(long j10, String name, String nameKana, long j11, String parkTypeValue, Area area, W<Announcement> announcements, String str, String str2, W<Tag> tags, W<Accessibility> accessibilities, String str3, String str4, String str5, boolean z10, W<RealmString> images, String str6, boolean z11, String str7, W<RealmString> filters, String facilityCode, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, EntertainmentType entertainmentType, W<EntertainmentEffect> effects, boolean z16, String str8, String str9, W<ViewingLocation> viewingLocations, boolean z17, Integer num, String analyticsName, EntertainmentConditionV7 entertainmentConditionV7, EntertainmentSchedule entertainmentSchedule) {
        C4448t.f(name, "name");
        C4448t.f(nameKana, "nameKana");
        C4448t.f(parkTypeValue, "parkTypeValue");
        C4448t.f(announcements, "announcements");
        C4448t.f(tags, "tags");
        C4448t.f(accessibilities, "accessibilities");
        C4448t.f(images, "images");
        C4448t.f(filters, "filters");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(effects, "effects");
        C4448t.f(viewingLocations, "viewingLocations");
        C4448t.f(analyticsName, "analyticsName");
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        b(name);
        R(nameKana);
        j(j11);
        l(parkTypeValue);
        P(area);
        D0(announcements);
        X(str);
        J0(str2);
        z0(tags);
        L0(accessibilities);
        M0(str3);
        p(str4);
        o(str5);
        t(z10);
        U(images);
        S(str6);
        r0(z11);
        e0(str7);
        m0(filters);
        g(facilityCode);
        T0(bool);
        S0(z12);
        I0(z13);
        b0(z14);
        y0(z15);
        Md(entertainmentType);
        L6(effects);
        N2(z16);
        B2(str8);
        J2(str9);
        gn(viewingLocations);
        yn(z17);
        a5(num);
        q(analyticsName);
        vj(entertainmentConditionV7);
        jk(entertainmentSchedule);
        z("");
        h("");
    }
}
