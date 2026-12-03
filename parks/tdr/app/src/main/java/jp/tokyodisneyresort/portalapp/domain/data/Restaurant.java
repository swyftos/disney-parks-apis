package jp.tokyodisneyresort.portalapp.domain.data;

import O7.H;
import O7.N;
import O7.q0;
import P7.c;
import io.realm.AbstractC1490c0;
import io.realm.G3;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: Restaurant.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0091\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0003\b\u009e\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BË\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\b\b\u0002\u0010!\u001a\u00020\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\b\b\u0002\u0010&\u001a\u00020\u0019\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010+\u001a\u00020\u0019\u0012\b\b\u0002\u0010,\u001a\u00020\u0019\u0012\b\b\u0002\u0010-\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u0002020\r\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u00105\u001a\u00020\u0006\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b:\u0010;J\u0010\u0010=\u001a\u00020<HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010A\u001a\u00020\u00192\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bA\u0010BR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010;\"\u0004\bL\u0010MR\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010J\u001a\u0004\bO\u0010;\"\u0004\bP\u0010MR\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010D\u001a\u0004\bR\u0010F\"\u0004\bS\u0010HR\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010J\u001a\u0004\bU\u0010;\"\u0004\bV\u0010MR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010J\u001a\u0004\bd\u0010;\"\u0004\be\u0010MR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010J\u001a\u0004\bg\u0010;\"\u0004\bh\u0010MR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010^\u001a\u0004\bj\u0010`\"\u0004\bk\u0010bR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010^\u001a\u0004\bm\u0010`\"\u0004\bn\u0010bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010J\u001a\u0004\bp\u0010;\"\u0004\bq\u0010MR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010J\u001a\u0004\bs\u0010;\"\u0004\bt\u0010MR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010J\u001a\u0004\bv\u0010;\"\u0004\bw\u0010MR\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R)\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b~\u0010^\u001a\u0004\b\u007f\u0010`\"\u0005\b\u0080\u0001\u0010bR'\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010J\u001a\u0005\b\u0082\u0001\u0010;\"\u0005\b\u0083\u0001\u0010MR%\u0010\u001e\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010y\u001a\u0005\b\u0085\u0001\u0010{\"\u0005\b\u0086\u0001\u0010}R'\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010J\u001a\u0005\b\u0088\u0001\u0010;\"\u0005\b\u0089\u0001\u0010MR+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010^\u001a\u0005\b\u008b\u0001\u0010`\"\u0005\b\u008c\u0001\u0010bR%\u0010!\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010J\u001a\u0005\b\u008e\u0001\u0010;\"\u0005\b\u008f\u0001\u0010MR*\u0010\"\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R%\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010y\u001a\u0005\b\u0097\u0001\u0010{\"\u0005\b\u0098\u0001\u0010}R%\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010y\u001a\u0005\b\u009a\u0001\u0010{\"\u0005\b\u009b\u0001\u0010}R%\u0010%\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010y\u001a\u0005\b\u009d\u0001\u0010{\"\u0005\b\u009e\u0001\u0010}R%\u0010&\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010y\u001a\u0005\b \u0001\u0010{\"\u0005\b¡\u0001\u0010}R*\u0010(\u001a\u0004\u0018\u00010'8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R'\u0010)\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010J\u001a\u0005\b©\u0001\u0010;\"\u0005\bª\u0001\u0010MR'\u0010*\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010J\u001a\u0005\b¬\u0001\u0010;\"\u0005\b\u00ad\u0001\u0010MR%\u0010+\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010y\u001a\u0005\b¯\u0001\u0010{\"\u0005\b°\u0001\u0010}R%\u0010,\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010y\u001a\u0005\b²\u0001\u0010{\"\u0005\b³\u0001\u0010}R%\u0010-\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b´\u0001\u0010y\u001a\u0005\bµ\u0001\u0010{\"\u0005\b¶\u0001\u0010}R+\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b·\u0001\u0010^\u001a\u0005\b¸\u0001\u0010`\"\u0005\b¹\u0001\u0010bR*\u00101\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R+\u00103\u001a\b\u0012\u0004\u0012\u0002020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\bÀ\u0001\u0010^\u001a\u0005\bÁ\u0001\u0010`\"\u0005\bÂ\u0001\u0010bR&\u00104\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0014\n\u0004\bD\u0010J\u001a\u0005\bÃ\u0001\u0010;\"\u0005\bÄ\u0001\u0010MR%\u00105\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\bÅ\u0001\u0010J\u001a\u0005\bÆ\u0001\u0010;\"\u0005\bÇ\u0001\u0010MR*\u00107\u001a\u0004\u0018\u0001068\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R&\u0010Ñ\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\bÎ\u0001\u0010J\u001a\u0005\bÏ\u0001\u0010;\"\u0005\bÐ\u0001\u0010MR(\u0010Ö\u0001\u001a\u00020<8V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÒ\u0001\u0010À\u0001\u001a\u0005\bÓ\u0001\u0010>\"\u0006\bÔ\u0001\u0010Õ\u0001R'\u0010Ù\u0001\u001a\u00020<8V@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b×\u0001\u0010À\u0001\u001a\u0004\b\u0005\u0010>\"\u0006\bØ\u0001\u0010Õ\u0001R&\u0010Ý\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\bÚ\u0001\u0010J\u001a\u0005\bÛ\u0001\u0010;\"\u0005\bÜ\u0001\u0010MR0\u0010ä\u0001\u001a\u0005\u0018\u00010Þ\u00012\n\u0010ß\u0001\u001a\u0005\u0018\u00010Þ\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R,\u0010ê\u0001\u001a\u00030å\u00012\b\u0010ß\u0001\u001a\u00030å\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0006\bè\u0001\u0010é\u0001R(\u0010ë\u0001\u001a\u00020<8V@\u0016X\u0097\u000e¢\u0006\u0017\n\u0006\bë\u0001\u0010À\u0001\u001a\u0005\bì\u0001\u0010>\"\u0006\bí\u0001\u0010Õ\u0001¨\u0006î\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "Lio/realm/c0;", "LP7/a;", "LP7/c;", "", "id", "", "name", "nameKana", "weight", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcements", "sponsor", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "accessibilities", "locationCode", "latitude", "longitude", "", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "souvenirMedal", "note", "filters", "facilityCode", "photoMapFlg", "standbyPass", "premierAccess", "entryRequest", "dummyFacility", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantType;", "type", "onlineReservationTypeValue", "facilityCodeForReservation", "prioritySeating", "reservation", "mobileOrder", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantCategory;", "categories", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "parkOutArea", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantPrice;", "prices", "menuUrl", "analyticsName", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "condition", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Boolean;ZZZZLjp/tokyodisneyresort/portalapp/domain/data/RestaurantType;Ljava/lang/String;Ljava/lang/String;ZZZLio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Zg", "setNameKana", "d", "N9", "setWeight", "e", "ln", "setParkTypeValue", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "wm", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "g", "Lio/realm/W;", "Eg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "h", "od", "setSponsor", "i", "Kb", "setOverview", "j", "Ja", "setTags", "k", "Qa", "setAccessibilities", "l", "fn", "setLocationCode", "m", "getLatitude", "setLatitude", "n", "getLongitude", "setLongitude", "o", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "p", "Hm", "setImages", "q", "mh", "setThumbnail", "r", "rn", "setSouvenirMedal", "s", "na", "setNote", "t", "getFilters", "setFilters", "u", "a4", "setFacilityCode", "v", "Ljava/lang/Boolean;", "mn", "()Ljava/lang/Boolean;", "setPhotoMapFlg", "(Ljava/lang/Boolean;)V", "w", "sn", "setStandbyPass", "x", "nn", "setPremierAccess", "y", "cn", "setEntryRequest", "z", "ib", "setDummyFacility", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantType;", "tn", "()Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantType;", "setType", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantType;)V", "B", "jn", "setOnlineReservationTypeValue", "C", "dn", "setFacilityCodeForReservation", "D", "pn", "setPrioritySeating", "E", "qn", "setReservation", "F", "hn", "setMobileOrder", "G", "an", "setCategories", "H", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "kn", "()Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "setParkOutArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;)V", "I", "on", "setPrices", "gn", "setMenuUrl", "K", "Zm", "setAnalyticsName", "L", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "bn", "()Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "un", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;)V", "M", "Ok", "setMapId", "mapId", "N", "ne", "setIconRes", "(I)V", "iconRes", "O", "setSelectedIconRes", "selectedIconRes", "P", "getTitle", "setTitle", "title", "LO7/H;", "value", "in", "()LO7/H;", "setOnlineReservation", "(LO7/H;)V", "onlineReservation", "LO7/N;", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "invalidIconRes", "en", "setInvalidIconRes", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Restaurant extends AbstractC1490c0 implements P7.a, c, G3 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @p050r6.c("type")
    private RestaurantType type;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @p050r6.c("onlineReservation")
    private String onlineReservationTypeValue;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @p050r6.c("facilityCodeForReservation")
    private String facilityCodeForReservation;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @p050r6.c("prioritySeating")
    private boolean prioritySeating;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @p050r6.c("reservation")
    private boolean reservation;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @p050r6.c("mobileOrder")
    private boolean mobileOrder;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @p050r6.c("categories")
    private W<RestaurantCategory> categories;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @p050r6.c("parkOutArea")
    private ParkOutArea parkOutArea;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @p050r6.c("prices")
    private W<RestaurantPrice> prices;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @p050r6.c("menuUrl")
    private String menuUrl;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @p050r6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private RestaurantConditionV5 condition;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @p050r6.c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @p050r6.c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @p050r6.c("nameKana")
    private String nameKana;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @p050r6.c("weight")
    private long weight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @p050r6.c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @p050r6.c("area")
    private Area area;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @p050r6.c("announcements")
    private W<Announcement> announcements;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @p050r6.c("sponsor")
    private String sponsor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @p050r6.c("overview")
    private String overview;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @p050r6.c("tags")
    private W<Tag> tags;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @p050r6.c("accessibilities")
    private W<Accessibility> accessibilities;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @p050r6.c("locationCode")
    private String locationCode;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @p050r6.c("latitude")
    private String latitude;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @p050r6.c("longitude")
    private String longitude;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @p050r6.c("insideMap")
    private boolean insideMap;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @p050r6.c("images")
    private W<RealmString> images;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @p050r6.c("thumbnail")
    private String thumbnail;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @p050r6.c("souvenirMedal")
    private boolean souvenirMedal;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @p050r6.c("note")
    private String note;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @p050r6.c("filters")
    private W<RealmString> filters;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @p050r6.c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @p050r6.c("photoMapFlg")
    private Boolean photoMapFlg;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @p050r6.c("standbyPass")
    private boolean standbyPass;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @p050r6.c("premierAccess")
    private boolean premierAccess;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @p050r6.c("entryRequest")
    private boolean entryRequest;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @p050r6.c("dummyFacility")
    private boolean dummyFacility;

    /* JADX INFO: compiled from: Restaurant.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[q0.values().length];
            try {
                iArr[q0.POPCORN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q0.WAGGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Restaurant() {
        this(0L, null, null, 0L, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, false, false, false, false, null, null, null, false, false, false, null, null, null, null, null, null, -1, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void B2(String str) {
        this.onlineReservationTypeValue = str;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public W getTags() {
        return this.tags;
    }

    public void Ca(RestaurantType restaurantType) {
        this.type = restaurantType;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public void D0(W w) {
        this.announcements = w;
    }

    @Override // P7.a
    public W<Announcement> Eg() {
        return getAnnouncements();
    }

    public void Fa(String str) {
        this.menuUrl = str;
    }

    /* JADX INFO: renamed from: G1, reason: from getter */
    public RestaurantConditionV5 getCondition() {
        return this.condition;
    }

    public void Gl(boolean z) {
        this.prioritySeating = z;
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public String getOverview() {
        return this.overview;
    }

    @Override // P7.a
    public W<RealmString> Hm() {
        return getImages();
    }

    public void I0(boolean z) {
        this.premierAccess = z;
    }

    public void J0(String str) {
        this.overview = str;
    }

    public void J1(W w) {
        this.categories = w;
    }

    public void J2(String str) {
        this.facilityCodeForReservation = str;
    }

    @Override // P7.a
    public W<Tag> Ja() {
        return getTags();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[RETURN] */
    @Override // P7.a, P7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        for (N n : N.values()) {
            if (t.a(n.getValue(), ln())) {
                if (n == null) {
                    return N.TDL;
                }
                return n;
            }
        }
        n = null;
        if (n == null) {
            return N.TDL;
        }
        return n;
    }

    @Override // P7.a
    public String Kb() {
        return getOverview();
    }

    public void L0(W w) {
        this.accessibilities = w;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void M0(String str) {
        this.locationCode = str;
    }

    public void M5(W w) {
        this.prices = w;
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public W getAccessibilities() {
        return this.accessibilities;
    }

    public void N2(boolean z) {
        this.reservation = z;
    }

    @Override // P7.a
    public long N9() {
        return getWeight();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public Boolean getPhotoMapFlg() {
        return this.photoMapFlg;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: Ok */
    public String getMapId() {
        return getId() + "Restaurant";
    }

    public void P(Area area) {
        this.area = area;
    }

    /* JADX INFO: renamed from: Pc, reason: from getter */
    public String getMenuUrl() {
        return this.menuUrl;
    }

    public void Pj(boolean z) {
        this.mobileOrder = z;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    @Override // P7.a
    public W<Accessibility> Qa() {
        return getAccessibilities();
    }

    public void R(String str) {
        this.nameKana = str;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public W getAnnouncements() {
        return this.announcements;
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void S0(boolean z) {
        this.standbyPass = z;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public boolean getEntryRequest() {
        return this.entryRequest;
    }

    public void T0(Boolean bool) {
        this.photoMapFlg = bool;
    }

    public void U(W w) {
        this.images = w;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public String getSponsor() {
        return this.sponsor;
    }

    public void X(String str) {
        this.sponsor = str;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public W getImages() {
        return this.images;
    }

    @Override // P7.a
    public String Zg() {
        return getNameKana();
    }

    public String Zm() {
        return getAnalyticsName();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    @Override // P7.a
    public String a4() {
        return getFacilityCode();
    }

    public W<RestaurantCategory> an() {
        return getCategories();
    }

    public void b(String str) {
        this.name = str;
    }

    public void b0(boolean z) {
        this.entryRequest = z;
    }

    public RestaurantConditionV5 bn() {
        return getCondition();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public boolean cn() {
        return getEntryRequest();
    }

    public void d(long j) {
        this.id = j;
    }

    /* JADX INFO: renamed from: dg, reason: from getter */
    public boolean getMobileOrder() {
        return this.mobileOrder;
    }

    public String dn() {
        return getFacilityCodeForReservation();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public void e0(String str) {
        this.note = str;
    }

    public int en() {
        RestaurantType restaurantTypeTn = tn();
        q0 q0VarBn = restaurantTypeTn != null ? restaurantTypeTn.bn() : null;
        int i = q0VarBn == null ? -1 : a.a[q0VarBn.ordinal()];
        if (i != 1) {
            return i != 2 ? R$drawable.icon_24_restaurant_steel_gray : R$drawable.icon_24_wagon_steel_gray;
        }
        return R$drawable.icon_24_popcorn_steel_gray;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Restaurant)) {
            return false;
        }
        Restaurant restaurant = (Restaurant) other;
        return getId() == restaurant.getId() && t.a(getName(), restaurant.getName()) && t.a(Zg(), restaurant.Zg()) && N9() == restaurant.N9() && t.a(ln(), restaurant.ln()) && t.a(wm(), restaurant.wm()) && t.a(Eg(), restaurant.Eg()) && t.a(od(), restaurant.od()) && t.a(Kb(), restaurant.Kb()) && t.a(Ja(), restaurant.Ja()) && t.a(Qa(), restaurant.Qa()) && t.a(fn(), restaurant.fn()) && t.a(getLatitude(), restaurant.getLatitude()) && t.a(getLongitude(), restaurant.getLongitude()) && getInsideMap() == restaurant.getInsideMap() && t.a(Hm(), restaurant.Hm()) && t.a(mh(), restaurant.mh()) && rn() == restaurant.rn() && t.a(na(), restaurant.na()) && t.a(getFilters(), restaurant.getFilters()) && t.a(a4(), restaurant.a4()) && t.a(mn(), restaurant.mn()) && sn() == restaurant.sn() && nn() == restaurant.nn() && cn() == restaurant.cn() && ib() == restaurant.ib() && t.a(tn(), restaurant.tn()) && t.a(jn(), restaurant.jn()) && t.a(dn(), restaurant.dn()) && pn() == restaurant.pn() && qn() == restaurant.qn() && hn() == restaurant.hn() && t.a(an(), restaurant.an()) && t.a(kn(), restaurant.kn()) && t.a(on(), restaurant.on()) && t.a(gn(), restaurant.gn()) && t.a(Zm(), restaurant.Zm()) && t.a(bn(), restaurant.bn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public boolean getPremierAccess() {
        return this.premierAccess;
    }

    public String fn() {
        return getLocationCode();
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public String getNote() {
        return this.note;
    }

    @Override // P7.a
    public W<RealmString> getFilters() {
        return getFilters();
    }

    @Override // P7.a
    public long getId() {
        return getId();
    }

    @Override // P7.a, P7.c
    public String getLatitude() {
        return getLatitude();
    }

    @Override // P7.a, P7.c
    public String getLongitude() {
        return getLongitude();
    }

    @Override // P7.a
    public String getName() {
        return getName();
    }

    @Override // P7.c
    public String getTitle() {
        return getName();
    }

    public String gn() {
        return getMenuUrl();
    }

    public void h(long j) {
        this.weight = j;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + Zg().hashCode()) * 31) + Long.hashCode(N9())) * 31) + ln().hashCode()) * 31) + (wm() == null ? 0 : wm().hashCode())) * 31) + Eg().hashCode()) * 31) + (od() == null ? 0 : od().hashCode())) * 31) + (Kb() == null ? 0 : Kb().hashCode())) * 31) + Ja().hashCode()) * 31) + Qa().hashCode()) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() == null ? 0 : getLongitude().hashCode())) * 31) + Boolean.hashCode(getInsideMap())) * 31) + Hm().hashCode()) * 31) + (mh() == null ? 0 : mh().hashCode())) * 31) + Boolean.hashCode(rn())) * 31) + (na() == null ? 0 : na().hashCode())) * 31) + getFilters().hashCode()) * 31) + a4().hashCode()) * 31) + (mn() == null ? 0 : mn().hashCode())) * 31) + Boolean.hashCode(sn())) * 31) + Boolean.hashCode(nn())) * 31) + Boolean.hashCode(cn())) * 31) + Boolean.hashCode(ib())) * 31) + (tn() == null ? 0 : tn().hashCode())) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + Boolean.hashCode(pn())) * 31) + Boolean.hashCode(qn())) * 31) + Boolean.hashCode(hn())) * 31) + an().hashCode()) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + on().hashCode()) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + Zm().hashCode()) * 31) + (bn() != null ? bn().hashCode() : 0);
    }

    public boolean hn() {
        return getMobileOrder();
    }

    public void i(String str) {
        this.title = str;
    }

    @Override // P7.a
    public boolean ib() {
        return getDummyFacility();
    }

    @Override // P7.c
    public int id() {
        RestaurantType restaurantTypeTn = tn();
        q0 q0VarBn = restaurantTypeTn != null ? restaurantTypeTn.bn() : null;
        int i = q0VarBn == null ? -1 : a.a[q0VarBn.ordinal()];
        if (i != 1) {
            return i != 2 ? R$drawable.icon_eating_03 : R$drawable.icon_wagon_02;
        }
        return R$drawable.icon_popcorn_02;
    }

    public H in() {
        for (H h : H.values()) {
            if (t.a(h.getValue(), jn())) {
                return h;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public String jn() {
        return getOnlineReservationTypeValue();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    /* JADX INFO: renamed from: k3, reason: from getter */
    public W getPrices() {
        return this.prices;
    }

    public ParkOutArea kn() {
        return getParkOutArea();
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public String ln() {
        return getParkTypeValue();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    public void m0(W w) {
        this.filters = w;
    }

    /* JADX INFO: renamed from: m3, reason: from getter */
    public RestaurantType getType() {
        return this.type;
    }

    @Override // P7.a, P7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        return getInsideMap();
    }

    @Override // P7.a
    public String mh() {
        return getThumbnail();
    }

    /* JADX INFO: renamed from: mi, reason: from getter */
    public boolean getPrioritySeating() {
        return this.prioritySeating;
    }

    public Boolean mn() {
        return getPhotoMapFlg();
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

    @Override // P7.a
    public String na() {
        return getNote();
    }

    @Override // P7.c
    public int ne() {
        RestaurantType restaurantTypeTn = tn();
        q0 q0VarBn = restaurantTypeTn != null ? restaurantTypeTn.bn() : null;
        int i = q0VarBn == null ? -1 : a.a[q0VarBn.ordinal()];
        if (i != 1) {
            return i != 2 ? R$drawable.icon_eating_01 : R$drawable.icon_wagon_01;
        }
        return R$drawable.icon_popcorn_01;
    }

    public boolean nn() {
        return getPremierAccess();
    }

    public void o(String str) {
        this.longitude = str;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public boolean getStandbyPass() {
        return this.standbyPass;
    }

    @Override // P7.a
    public String od() {
        return getSponsor();
    }

    public W<RestaurantPrice> on() {
        return getPrices();
    }

    public void p(String str) {
        this.latitude = str;
    }

    public boolean pn() {
        return getPrioritySeating();
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public boolean getSouvenirMedal() {
        return this.souvenirMedal;
    }

    public void q3(ParkOutArea parkOutArea) {
        this.parkOutArea = parkOutArea;
    }

    public boolean qn() {
        return getReservation();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    public void r0(boolean z) {
        this.souvenirMedal = z;
    }

    public boolean rn() {
        return getSouvenirMedal();
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    public void s9(RestaurantConditionV5 restaurantConditionV5) {
        this.condition = restaurantConditionV5;
    }

    public boolean sn() {
        return getStandbyPass();
    }

    public void t(boolean z) {
        this.insideMap = z;
    }

    @Override // P7.c
    public boolean ta() {
        return c.a.a(this);
    }

    public RestaurantType tn() {
        return getType();
    }

    public String toString() {
        return "Restaurant(id=" + getId() + ", name=" + getName() + ", nameKana=" + Zg() + ", weight=" + N9() + ", parkTypeValue=" + ln() + ", area=" + wm() + ", announcements=" + Eg() + ", sponsor=" + od() + ", overview=" + Kb() + ", tags=" + Ja() + ", accessibilities=" + Qa() + ", locationCode=" + fn() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", insideMap=" + getInsideMap() + ", images=" + Hm() + ", thumbnail=" + mh() + ", souvenirMedal=" + rn() + ", note=" + na() + ", filters=" + getFilters() + ", facilityCode=" + a4() + ", photoMapFlg=" + mn() + ", standbyPass=" + sn() + ", premierAccess=" + nn() + ", entryRequest=" + cn() + ", dummyFacility=" + ib() + ", type=" + tn() + ", onlineReservationTypeValue=" + jn() + ", facilityCodeForReservation=" + dn() + ", prioritySeating=" + pn() + ", reservation=" + qn() + ", mobileOrder=" + hn() + ", categories=" + an() + ", parkOutArea=" + kn() + ", prices=" + on() + ", menuUrl=" + gn() + ", analyticsName=" + Zm() + ", condition=" + bn() + ")";
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public String getLocationCode() {
        return this.locationCode;
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public String getOnlineReservationTypeValue() {
        return this.onlineReservationTypeValue;
    }

    public void un(RestaurantConditionV5 restaurantConditionV5) {
        s9(restaurantConditionV5);
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    @Override // P7.a
    public Area wm() {
        return getArea();
    }

    public void x(int i) {
        this.selectedIconRes = i;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public boolean getDummyFacility() {
        return this.dummyFacility;
    }

    /* JADX INFO: renamed from: x3, reason: from getter */
    public ParkOutArea getParkOutArea() {
        return this.parkOutArea;
    }

    public void y(int i) {
        this.iconRes = i;
    }

    public void y0(boolean z) {
        this.dummyFacility = z;
    }

    /* JADX INFO: renamed from: y1, reason: from getter */
    public W getCategories() {
        return this.categories;
    }

    public void z(String str) {
        this.mapId = str;
    }

    public void z0(W w) {
        this.tags = w;
    }

    /* JADX INFO: renamed from: z2, reason: from getter */
    public String getFacilityCodeForReservation() {
        return this.facilityCodeForReservation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Restaurant(long j, String str, String str2, long j2, String str3, Area area, W w, String str4, String str5, W w2, W w3, String str6, String str7, String str8, boolean z, W w8, String str9, boolean z2, String str10, W w9, String str11, Boolean bool, boolean z3, boolean z8, boolean z9, boolean z10, RestaurantType restaurantType, String str12, String str13, boolean z11, boolean z12, boolean z13, W w10, ParkOutArea parkOutArea, W w11, String str14, String str15, RestaurantConditionV5 restaurantConditionV5, int i, int i2, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) == 0 ? j2 : 0L, (i & 16) != 0 ? "TDL" : str3, (i & 32) != 0 ? null : area, (i & 64) != 0 ? new W() : w, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? new W() : w2, (i & 1024) != 0 ? new W() : w3, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? null : str8, (i & 16384) != 0 ? false : z, (i & 32768) != 0 ? new W() : w8, (i & 65536) != 0 ? null : str9, (i & 131072) != 0 ? false : z2, (i & 262144) != 0 ? null : str10, (i & 524288) != 0 ? new W() : w9, (i & 1048576) != 0 ? "" : str11, (i & 2097152) != 0 ? null : bool, (i & 4194304) != 0 ? false : z3, (i & 8388608) != 0 ? false : z8, (i & 16777216) != 0 ? false : z9, (i & 33554432) != 0 ? false : z10, (i & 67108864) != 0 ? null : restaurantType, (i & 134217728) != 0 ? null : str12, (i & 268435456) != 0 ? null : str13, (i & 536870912) != 0 ? false : z11, (i & 1073741824) != 0 ? false : z12, (i & Integer.MIN_VALUE) == 0 ? z13 : false, (i2 & 1) != 0 ? new W() : w10, (i2 & 2) != 0 ? null : parkOutArea, (i2 & 4) != 0 ? new W() : w11, (i2 & 8) != 0 ? null : str14, (i2 & 16) == 0 ? str15 : "", (i2 & 32) != 0 ? null : restaurantConditionV5);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Restaurant(long j, String str, String str2, long j2, String str3, Area area, W<Announcement> w, String str4, String str5, W<Tag> w2, W<Accessibility> w3, String str6, String str7, String str8, boolean z, W<RealmString> w8, String str9, boolean z2, String str10, W<RealmString> w9, String str11, Boolean bool, boolean z3, boolean z8, boolean z9, boolean z10, RestaurantType restaurantType, String str12, String str13, boolean z11, boolean z12, boolean z13, W<RestaurantCategory> w10, ParkOutArea parkOutArea, W<RestaurantPrice> w11, String str14, String str15, RestaurantConditionV5 restaurantConditionV5) {
        t.f(str, "name");
        t.f(str2, "nameKana");
        t.f(str3, "parkTypeValue");
        t.f(w, "announcements");
        t.f(w2, "tags");
        t.f(w3, "accessibilities");
        t.f(w8, "images");
        t.f(w9, "filters");
        t.f(str11, "facilityCode");
        t.f(w10, "categories");
        t.f(w11, "prices");
        t.f(str15, "analyticsName");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        b(str);
        R(str2);
        h(j2);
        l(str3);
        P(area);
        D0(w);
        X(str4);
        J0(str5);
        z0(w2);
        L0(w3);
        M0(str6);
        p(str7);
        o(str8);
        t(z);
        U(w8);
        S(str9);
        r0(z2);
        e0(str10);
        m0(w9);
        g(str11);
        T0(bool);
        S0(z3);
        I0(z8);
        b0(z9);
        y0(z10);
        Ca(restaurantType);
        B2(str12);
        J2(str13);
        Gl(z11);
        N2(z12);
        Pj(z13);
        J1(w10);
        q3(parkOutArea);
        M5(w11);
        Fa(str14);
        q(str15);
        s9(restaurantConditionV5);
        z("");
        i("");
    }
}
