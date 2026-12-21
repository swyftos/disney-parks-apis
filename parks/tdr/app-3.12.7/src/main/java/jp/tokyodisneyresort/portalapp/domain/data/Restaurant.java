package jp.tokyodisneyresort.portalapp.domain.data;

import L7.H;
import L7.N;
import L7.q0;
import M7.c;
import io.realm.AbstractC3465c0;
import io.realm.K3;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Restaurant.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0091\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0003\b\u009f\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BË\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\b\b\u0002\u0010!\u001a\u00020\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\b\b\u0002\u0010&\u001a\u00020\u0019\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010+\u001a\u00020\u0019\u0012\b\b\u0002\u0010,\u001a\u00020\u0019\u0012\b\b\u0002\u0010-\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u0002020\r\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u00105\u001a\u00020\u0006\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b:\u0010;J\u0010\u0010=\u001a\u00020<HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010A\u001a\u00020\u00192\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bA\u0010BR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010;\"\u0004\bL\u0010MR\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010J\u001a\u0004\bO\u0010;\"\u0004\bP\u0010MR\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010D\u001a\u0004\bR\u0010F\"\u0004\bS\u0010HR\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010J\u001a\u0004\bU\u0010;\"\u0004\bV\u0010MR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010J\u001a\u0004\bd\u0010;\"\u0004\be\u0010MR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010J\u001a\u0004\bg\u0010;\"\u0004\bh\u0010MR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010^\u001a\u0004\bj\u0010`\"\u0004\bk\u0010bR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010^\u001a\u0004\bm\u0010`\"\u0004\bn\u0010bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010J\u001a\u0004\bp\u0010;\"\u0004\bq\u0010MR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010J\u001a\u0004\bs\u0010;\"\u0004\bt\u0010MR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010J\u001a\u0004\bv\u0010;\"\u0004\bw\u0010MR\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R)\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b~\u0010^\u001a\u0004\b\u007f\u0010`\"\u0005\b\u0080\u0001\u0010bR'\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010J\u001a\u0005\b\u0082\u0001\u0010;\"\u0005\b\u0083\u0001\u0010MR%\u0010\u001e\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010y\u001a\u0005\b\u0085\u0001\u0010{\"\u0005\b\u0086\u0001\u0010}R'\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010J\u001a\u0005\b\u0088\u0001\u0010;\"\u0005\b\u0089\u0001\u0010MR+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010^\u001a\u0005\b\u008b\u0001\u0010`\"\u0005\b\u008c\u0001\u0010bR%\u0010!\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010J\u001a\u0005\b\u008e\u0001\u0010;\"\u0005\b\u008f\u0001\u0010MR*\u0010\"\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R%\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010y\u001a\u0005\b\u0097\u0001\u0010{\"\u0005\b\u0098\u0001\u0010}R%\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010y\u001a\u0005\b\u009a\u0001\u0010{\"\u0005\b\u009b\u0001\u0010}R%\u0010%\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010y\u001a\u0005\b\u009d\u0001\u0010{\"\u0005\b\u009e\u0001\u0010}R%\u0010&\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010y\u001a\u0005\b \u0001\u0010{\"\u0005\b¡\u0001\u0010}R*\u0010(\u001a\u0004\u0018\u00010'8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R'\u0010)\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010J\u001a\u0005\b©\u0001\u0010;\"\u0005\bª\u0001\u0010MR'\u0010*\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010J\u001a\u0005\b¬\u0001\u0010;\"\u0005\b\u00ad\u0001\u0010MR%\u0010+\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010y\u001a\u0005\b¯\u0001\u0010{\"\u0005\b°\u0001\u0010}R%\u0010,\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010y\u001a\u0005\b²\u0001\u0010{\"\u0005\b³\u0001\u0010}R%\u0010-\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b´\u0001\u0010y\u001a\u0005\bµ\u0001\u0010{\"\u0005\b¶\u0001\u0010}R+\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b·\u0001\u0010^\u001a\u0005\b¸\u0001\u0010`\"\u0005\b¹\u0001\u0010bR*\u00101\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R+\u00103\u001a\b\u0012\u0004\u0012\u0002020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\bÀ\u0001\u0010^\u001a\u0005\bÁ\u0001\u0010`\"\u0005\bÂ\u0001\u0010bR&\u00104\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0014\n\u0004\bD\u0010J\u001a\u0005\bÃ\u0001\u0010;\"\u0005\bÄ\u0001\u0010MR%\u00105\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\bÅ\u0001\u0010J\u001a\u0005\bÆ\u0001\u0010;\"\u0005\bÇ\u0001\u0010MR*\u00107\u001a\u0004\u0018\u0001068\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R&\u0010Ñ\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\bÎ\u0001\u0010J\u001a\u0005\bÏ\u0001\u0010;\"\u0005\bÐ\u0001\u0010MR(\u0010Ö\u0001\u001a\u00020<8V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÒ\u0001\u0010À\u0001\u001a\u0005\bÓ\u0001\u0010>\"\u0006\bÔ\u0001\u0010Õ\u0001R(\u0010Ú\u0001\u001a\u00020<8V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b×\u0001\u0010À\u0001\u001a\u0005\bØ\u0001\u0010>\"\u0006\bÙ\u0001\u0010Õ\u0001R&\u0010Þ\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\bÛ\u0001\u0010J\u001a\u0005\bÜ\u0001\u0010;\"\u0005\bÝ\u0001\u0010MR0\u0010å\u0001\u001a\u0005\u0018\u00010ß\u00012\n\u0010à\u0001\u001a\u0005\u0018\u00010ß\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R,\u0010ë\u0001\u001a\u00030æ\u00012\b\u0010à\u0001\u001a\u00030æ\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bç\u0001\u0010è\u0001\"\u0006\bé\u0001\u0010ê\u0001R(\u0010ì\u0001\u001a\u00020<8V@\u0016X\u0097\u000e¢\u0006\u0017\n\u0006\bì\u0001\u0010À\u0001\u001a\u0005\bí\u0001\u0010>\"\u0006\bî\u0001\u0010Õ\u0001¨\u0006ï\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "Lio/realm/c0;", "LM7/a;", "LM7/c;", "", "id", "", "name", "nameKana", "weight", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcements", "sponsor", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "accessibilities", "locationCode", "latitude", "longitude", "", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "souvenirMedal", "note", "filters", "facilityCode", "photoMapFlg", "standbyPass", "premierAccess", "entryRequest", "dummyFacility", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantType;", "type", "onlineReservationTypeValue", "facilityCodeForReservation", "prioritySeating", "reservation", "mobileOrder", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantCategory;", "categories", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "parkOutArea", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantPrice;", "prices", "menuUrl", "analyticsName", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "condition", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Boolean;ZZZZLjp/tokyodisneyresort/portalapp/domain/data/RestaurantType;Ljava/lang/String;Ljava/lang/String;ZZZLio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "th", "setNameKana", "d", "U9", "setWeight", "e", "Rn", "setParkTypeValue", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "g", "Lio/realm/W;", "Xg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "h", "Cd", "setSponsor", "i", "Vb", "setOverview", "j", "Ta", "setTags", "k", "ab", "setAccessibilities", "l", "Ln", "setLocationCode", "m", "getLatitude", "setLatitude", "n", "getLongitude", "setLongitude", "o", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "p", "mn", "setImages", "q", "Hh", "setThumbnail", "r", "Xn", "setSouvenirMedal", "s", "ua", "setNote", "t", "getFilters", "setFilters", "u", "a4", "setFacilityCode", "v", "Ljava/lang/Boolean;", "Sn", "()Ljava/lang/Boolean;", "setPhotoMapFlg", "(Ljava/lang/Boolean;)V", "w", "Yn", "setStandbyPass", "x", "Tn", "setPremierAccess", "y", "In", "setEntryRequest", "z", "sb", "setDummyFacility", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantType;", "Zn", "()Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantType;", "setType", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantType;)V", "B", "Pn", "setOnlineReservationTypeValue", "C", "Jn", "setFacilityCodeForReservation", "D", "Vn", "setPrioritySeating", "E", "Wn", "setReservation", "F", "Nn", "setMobileOrder", "G", "Gn", "setCategories", "H", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "Qn", "()Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "setParkOutArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;)V", "I", "Un", "setPrices", "Mn", "setMenuUrl", "K", "Fn", "setAnalyticsName", "L", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "Hn", "()Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "ao", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;)V", "M", "pl", "setMapId", "mapId", "N", "Ce", "setIconRes", "(I)V", "iconRes", "O", "wd", "setSelectedIconRes", "selectedIconRes", "P", "getTitle", "setTitle", "title", "LL7/H;", "value", "On", "()LL7/H;", "setOnlineReservation", "(LL7/H;)V", "onlineReservation", "LL7/N;", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "invalidIconRes", "Kn", "setInvalidIconRes", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Restaurant extends AbstractC3465c0 implements M7.a, c, K3 {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("type")
    private RestaurantType type;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("onlineReservation")
    private String onlineReservationTypeValue;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("facilityCodeForReservation")
    private String facilityCodeForReservation;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("prioritySeating")
    private boolean prioritySeating;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("reservation")
    private boolean reservation;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("mobileOrder")
    private boolean mobileOrder;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("categories")
    private W<RestaurantCategory> categories;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("parkOutArea")
    private ParkOutArea parkOutArea;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("prices")
    private W<RestaurantPrice> prices;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("menuUrl")
    private String menuUrl;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private RestaurantConditionV5 condition;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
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

    /* JADX INFO: compiled from: Restaurant.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39562a;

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
            f39562a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Restaurant() {
        this(0L, null, null, 0L, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, false, false, false, false, null, null, null, false, false, false, null, null, null, null, null, null, -1, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void B2(String str) {
        this.onlineReservationTypeValue = str;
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
        RestaurantType restaurantTypeZn = Zn();
        q0 q0VarHn = restaurantTypeZn != null ? restaurantTypeZn.Hn() : null;
        int i10 = q0VarHn == null ? -1 : a.f39562a[q0VarHn.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? R$drawable.icon_eating_01 : R$drawable.icon_wagon_01;
        }
        return R$drawable.icon_popcorn_01;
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

    public W<RestaurantCategory> Gn() {
        return getCategories();
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public String getOverview() {
        return this.overview;
    }

    @Override // M7.a
    public String Hh() {
        return getThumbnail();
    }

    public RestaurantConditionV5 Hn() {
        return getCondition();
    }

    public void I0(boolean z10) {
        this.premierAccess = z10;
    }

    /* JADX INFO: renamed from: I1, reason: from getter */
    public RestaurantConditionV5 getCondition() {
        return this.condition;
    }

    public boolean In() {
        return getEntryRequest();
    }

    public void J0(String str) {
        this.overview = str;
    }

    public void J2(String str) {
        this.facilityCodeForReservation = str;
    }

    /* JADX INFO: renamed from: Ji, reason: from getter */
    public boolean getPrioritySeating() {
        return this.prioritySeating;
    }

    public String Jn() {
        return getFacilityCodeForReservation();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[RETURN] */
    @Override // M7.a, M7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), Rn())) {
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

    public int Kn() {
        RestaurantType restaurantTypeZn = Zn();
        q0 q0VarHn = restaurantTypeZn != null ? restaurantTypeZn.Hn() : null;
        int i10 = q0VarHn == null ? -1 : a.f39562a[q0VarHn.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? R$drawable.icon_24_restaurant_steel_gray : R$drawable.icon_24_wagon_steel_gray;
        }
        return R$drawable.icon_24_popcorn_steel_gray;
    }

    public void L0(W w10) {
        this.accessibilities = w10;
    }

    public void L1(W w10) {
        this.categories = w10;
    }

    public void La(RestaurantType restaurantType) {
        this.type = restaurantType;
    }

    public String Ln() {
        return getLocationCode();
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void M0(String str) {
        this.locationCode = str;
    }

    public void M5(W w10) {
        this.prices = w10;
    }

    public String Mn() {
        return getMenuUrl();
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public W getAccessibilities() {
        return this.accessibilities;
    }

    public void N2(boolean z10) {
        this.reservation = z10;
    }

    public boolean Nn() {
        return getMobileOrder();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public Boolean getPhotoMapFlg() {
        return this.photoMapFlg;
    }

    public void Oa(String str) {
        this.menuUrl = str;
    }

    public H On() {
        for (H h10 : H.values()) {
            if (C4448t.a(h10.getValue(), Pn())) {
                return h10;
            }
        }
        return null;
    }

    public void P(Area area) {
        this.area = area;
    }

    public String Pn() {
        return getOnlineReservationTypeValue();
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    public ParkOutArea Qn() {
        return getParkOutArea();
    }

    public void R(String str) {
        this.nameKana = str;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public W getAnnouncements() {
        return this.announcements;
    }

    public String Rn() {
        return getParkTypeValue();
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void S0(boolean z10) {
        this.standbyPass = z10;
    }

    public Boolean Sn() {
        return getPhotoMapFlg();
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

    public boolean Tn() {
        return getPremierAccess();
    }

    public void U(W w10) {
        this.images = w10;
    }

    @Override // M7.a
    public long U9() {
        return getWeight();
    }

    public W<RestaurantPrice> Un() {
        return getPrices();
    }

    @Override // M7.a
    public String Vb() {
        return getOverview();
    }

    public boolean Vn() {
        return getPrioritySeating();
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public String getSponsor() {
        return this.sponsor;
    }

    public boolean Wn() {
        return getReservation();
    }

    public void X(String str) {
        this.sponsor = str;
    }

    @Override // M7.a
    public W<Announcement> Xg() {
        return getAnnouncements();
    }

    public boolean Xn() {
        return getSouvenirMedal();
    }

    public boolean Yn() {
        return getStandbyPass();
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public W getImages() {
        return this.images;
    }

    public RestaurantType Zn() {
        return getType();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    @Override // M7.a
    public String a4() {
        return getFacilityCode();
    }

    @Override // M7.a
    public W<Accessibility> ab() {
        return getAccessibilities();
    }

    @Override // M7.a
    public Area an() {
        return getArea();
    }

    public void ao(RestaurantConditionV5 restaurantConditionV5) {
        w9(restaurantConditionV5);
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

    /* JADX INFO: renamed from: cd, reason: from getter */
    public String getMenuUrl() {
        return this.menuUrl;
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
        if (!(other instanceof Restaurant)) {
            return false;
        }
        Restaurant restaurant = (Restaurant) other;
        return getId() == restaurant.getId() && C4448t.a(getName(), restaurant.getName()) && C4448t.a(th(), restaurant.th()) && U9() == restaurant.U9() && C4448t.a(Rn(), restaurant.Rn()) && C4448t.a(an(), restaurant.an()) && C4448t.a(Xg(), restaurant.Xg()) && C4448t.a(Cd(), restaurant.Cd()) && C4448t.a(Vb(), restaurant.Vb()) && C4448t.a(Ta(), restaurant.Ta()) && C4448t.a(ab(), restaurant.ab()) && C4448t.a(Ln(), restaurant.Ln()) && C4448t.a(getLatitude(), restaurant.getLatitude()) && C4448t.a(getLongitude(), restaurant.getLongitude()) && getInsideMap() == restaurant.getInsideMap() && C4448t.a(mn(), restaurant.mn()) && C4448t.a(Hh(), restaurant.Hh()) && Xn() == restaurant.Xn() && C4448t.a(ua(), restaurant.ua()) && C4448t.a(getFilters(), restaurant.getFilters()) && C4448t.a(a4(), restaurant.a4()) && C4448t.a(Sn(), restaurant.Sn()) && Yn() == restaurant.Yn() && Tn() == restaurant.Tn() && In() == restaurant.In() && sb() == restaurant.sb() && C4448t.a(Zn(), restaurant.Zn()) && C4448t.a(Pn(), restaurant.Pn()) && C4448t.a(Jn(), restaurant.Jn()) && Vn() == restaurant.Vn() && Wn() == restaurant.Wn() && Nn() == restaurant.Nn() && C4448t.a(Gn(), restaurant.Gn()) && C4448t.a(Qn(), restaurant.Qn()) && C4448t.a(Un(), restaurant.Un()) && C4448t.a(Mn(), restaurant.Mn()) && C4448t.a(Fn(), restaurant.Fn()) && C4448t.a(Hn(), restaurant.Hn());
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

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + th().hashCode()) * 31) + Long.hashCode(U9())) * 31) + Rn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + Xg().hashCode()) * 31) + (Cd() == null ? 0 : Cd().hashCode())) * 31) + (Vb() == null ? 0 : Vb().hashCode())) * 31) + Ta().hashCode()) * 31) + ab().hashCode()) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() == null ? 0 : getLongitude().hashCode())) * 31) + Boolean.hashCode(getInsideMap())) * 31) + mn().hashCode()) * 31) + (Hh() == null ? 0 : Hh().hashCode())) * 31) + Boolean.hashCode(Xn())) * 31) + (ua() == null ? 0 : ua().hashCode())) * 31) + getFilters().hashCode()) * 31) + a4().hashCode()) * 31) + (Sn() == null ? 0 : Sn().hashCode())) * 31) + Boolean.hashCode(Yn())) * 31) + Boolean.hashCode(Tn())) * 31) + Boolean.hashCode(In())) * 31) + Boolean.hashCode(sb())) * 31) + (Zn() == null ? 0 : Zn().hashCode())) * 31) + (Pn() == null ? 0 : Pn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + Boolean.hashCode(Vn())) * 31) + Boolean.hashCode(Wn())) * 31) + Boolean.hashCode(Nn())) * 31) + Gn().hashCode()) * 31) + (Qn() == null ? 0 : Qn().hashCode())) * 31) + Un().hashCode()) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + Fn().hashCode()) * 31) + (Hn() != null ? Hn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void j(long j10) {
        this.weight = j10;
    }

    public void jm(boolean z10) {
        this.prioritySeating = z10;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    /* JADX INFO: renamed from: k3, reason: from getter */
    public W getPrices() {
        return this.prices;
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

    /* JADX INFO: renamed from: m3, reason: from getter */
    public RestaurantType getType() {
        return this.type;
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

    public void pk(boolean z10) {
        this.mobileOrder = z10;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: pl */
    public String getMapId() {
        return getId() + "Restaurant";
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
        return "Restaurant(id=" + getId() + ", name=" + getName() + ", nameKana=" + th() + ", weight=" + U9() + ", parkTypeValue=" + Rn() + ", area=" + an() + ", announcements=" + Xg() + ", sponsor=" + Cd() + ", overview=" + Vb() + ", tags=" + Ta() + ", accessibilities=" + ab() + ", locationCode=" + Ln() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", insideMap=" + getInsideMap() + ", images=" + mn() + ", thumbnail=" + Hh() + ", souvenirMedal=" + Xn() + ", note=" + ua() + ", filters=" + getFilters() + ", facilityCode=" + a4() + ", photoMapFlg=" + Sn() + ", standbyPass=" + Yn() + ", premierAccess=" + Tn() + ", entryRequest=" + In() + ", dummyFacility=" + sb() + ", type=" + Zn() + ", onlineReservationTypeValue=" + Pn() + ", facilityCodeForReservation=" + Jn() + ", prioritySeating=" + Vn() + ", reservation=" + Wn() + ", mobileOrder=" + Nn() + ", categories=" + Gn() + ", parkOutArea=" + Qn() + ", prices=" + Un() + ", menuUrl=" + Mn() + ", analyticsName=" + Fn() + ", condition=" + Hn() + ")";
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

    /* JADX INFO: renamed from: vg, reason: from getter */
    public boolean getMobileOrder() {
        return this.mobileOrder;
    }

    public void w9(RestaurantConditionV5 restaurantConditionV5) {
        this.condition = restaurantConditionV5;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        RestaurantType restaurantTypeZn = Zn();
        q0 q0VarHn = restaurantTypeZn != null ? restaurantTypeZn.Hn() : null;
        int i10 = q0VarHn == null ? -1 : a.f39562a[q0VarHn.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? R$drawable.icon_eating_03 : R$drawable.icon_wagon_02;
        }
        return R$drawable.icon_popcorn_02;
    }

    public void x(int i10) {
        this.selectedIconRes = i10;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public boolean getDummyFacility() {
        return this.dummyFacility;
    }

    /* JADX INFO: renamed from: x3, reason: from getter */
    public ParkOutArea getParkOutArea() {
        return this.parkOutArea;
    }

    public void y(int i10) {
        this.iconRes = i10;
    }

    public void y0(boolean z10) {
        this.dummyFacility = z10;
    }

    public void z(String str) {
        this.mapId = str;
    }

    public void z0(W w10) {
        this.tags = w10;
    }

    /* JADX INFO: renamed from: z1, reason: from getter */
    public W getCategories() {
        return this.categories;
    }

    /* JADX INFO: renamed from: z2, reason: from getter */
    public String getFacilityCodeForReservation() {
        return this.facilityCodeForReservation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Restaurant(long j10, String str, String str2, long j11, String str3, Area area, W w10, String str4, String str5, W w11, W w12, String str6, String str7, String str8, boolean z10, W w13, String str9, boolean z11, String str10, W w14, String str11, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, RestaurantType restaurantType, String str12, String str13, boolean z16, boolean z17, boolean z18, W w15, ParkOutArea parkOutArea, W w16, String str14, String str15, RestaurantConditionV5 restaurantConditionV5, int i10, int i11, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) == 0 ? j11 : 0L, (i10 & 16) != 0 ? "TDL" : str3, (i10 & 32) != 0 ? null : area, (i10 & 64) != 0 ? new W() : w10, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? new W() : w11, (i10 & 1024) != 0 ? new W() : w12, (i10 & 2048) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : str8, (i10 & 16384) != 0 ? false : z10, (i10 & 32768) != 0 ? new W() : w13, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? false : z11, (i10 & 262144) != 0 ? null : str10, (i10 & 524288) != 0 ? new W() : w14, (i10 & 1048576) != 0 ? "" : str11, (i10 & 2097152) != 0 ? null : bool, (i10 & 4194304) != 0 ? false : z12, (i10 & 8388608) != 0 ? false : z13, (i10 & 16777216) != 0 ? false : z14, (i10 & 33554432) != 0 ? false : z15, (i10 & 67108864) != 0 ? null : restaurantType, (i10 & 134217728) != 0 ? null : str12, (i10 & 268435456) != 0 ? null : str13, (i10 & 536870912) != 0 ? false : z16, (i10 & 1073741824) != 0 ? false : z17, (i10 & Integer.MIN_VALUE) == 0 ? z18 : false, (i11 & 1) != 0 ? new W() : w15, (i11 & 2) != 0 ? null : parkOutArea, (i11 & 4) != 0 ? new W() : w16, (i11 & 8) != 0 ? null : str14, (i11 & 16) == 0 ? str15 : "", (i11 & 32) != 0 ? null : restaurantConditionV5);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Restaurant(long j10, String name, String nameKana, long j11, String parkTypeValue, Area area, W<Announcement> announcements, String str, String str2, W<Tag> tags, W<Accessibility> accessibilities, String str3, String str4, String str5, boolean z10, W<RealmString> images, String str6, boolean z11, String str7, W<RealmString> filters, String facilityCode, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, RestaurantType restaurantType, String str8, String str9, boolean z16, boolean z17, boolean z18, W<RestaurantCategory> categories, ParkOutArea parkOutArea, W<RestaurantPrice> prices, String str10, String analyticsName, RestaurantConditionV5 restaurantConditionV5) {
        C4448t.f(name, "name");
        C4448t.f(nameKana, "nameKana");
        C4448t.f(parkTypeValue, "parkTypeValue");
        C4448t.f(announcements, "announcements");
        C4448t.f(tags, "tags");
        C4448t.f(accessibilities, "accessibilities");
        C4448t.f(images, "images");
        C4448t.f(filters, "filters");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(categories, "categories");
        C4448t.f(prices, "prices");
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
        La(restaurantType);
        B2(str8);
        J2(str9);
        jm(z16);
        N2(z17);
        pk(z18);
        L1(categories);
        q3(parkOutArea);
        M5(prices);
        Oa(str10);
        q(analyticsName);
        w9(restaurantConditionV5);
        z("");
        h("");
    }
}
