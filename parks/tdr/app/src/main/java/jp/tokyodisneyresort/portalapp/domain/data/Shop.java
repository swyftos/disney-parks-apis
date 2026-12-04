package jp.tokyodisneyresort.portalapp.domain.data;

import O7.H;
import O7.N;
import P7.a;
import P7.c;
import io.realm.AbstractC1490c0;
import io.realm.T3;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: Shop.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0003\b\u008f\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u009f\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\b\b\u0002\u0010!\u001a\u00020\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\b\b\u0002\u0010&\u001a\u00020\u0019\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010)\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\r\u0012\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\r\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\b\b\u0002\u00100\u001a\u00020\u0006\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00108\u001a\u000207HÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010<\u001a\u00020\u00192\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b<\u0010=R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u00106\"\u0004\bG\u0010HR\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bI\u0010E\u001a\u0004\bJ\u00106\"\u0004\bK\u0010HR\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010?\u001a\u0004\bM\u0010A\"\u0004\bN\u0010CR\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bO\u0010E\u001a\u0004\bP\u00106\"\u0004\bQ\u0010HR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b^\u0010E\u001a\u0004\b_\u00106\"\u0004\b`\u0010HR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\ba\u0010E\u001a\u0004\bb\u00106\"\u0004\bc\u0010HR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bd\u0010Y\u001a\u0004\be\u0010[\"\u0004\bf\u0010]R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bg\u0010Y\u001a\u0004\bh\u0010[\"\u0004\bi\u0010]R$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bj\u0010E\u001a\u0004\bk\u00106\"\u0004\bl\u0010HR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bm\u0010E\u001a\u0004\bn\u00106\"\u0004\bo\u0010HR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bp\u0010E\u001a\u0004\bq\u00106\"\u0004\br\u0010HR\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\by\u0010Y\u001a\u0004\bz\u0010[\"\u0004\b{\u0010]R$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b|\u0010E\u001a\u0004\b}\u00106\"\u0004\b~\u0010HR$\u0010\u001e\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010t\u001a\u0005\b\u0080\u0001\u0010v\"\u0005\b\u0081\u0001\u0010xR'\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010E\u001a\u0005\b\u0083\u0001\u00106\"\u0005\b\u0084\u0001\u0010HR+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010Y\u001a\u0005\b\u0086\u0001\u0010[\"\u0005\b\u0087\u0001\u0010]R%\u0010!\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010E\u001a\u0005\b\u0089\u0001\u00106\"\u0005\b\u008a\u0001\u0010HR*\u0010\"\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R%\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010t\u001a\u0005\b\u0092\u0001\u0010v\"\u0005\b\u0093\u0001\u0010xR%\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010t\u001a\u0005\b\u0095\u0001\u0010v\"\u0005\b\u0096\u0001\u0010xR%\u0010%\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010t\u001a\u0005\b\u0098\u0001\u0010v\"\u0005\b\u0099\u0001\u0010xR%\u0010&\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010t\u001a\u0005\b\u009b\u0001\u0010v\"\u0005\b\u009c\u0001\u0010xR'\u0010'\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010E\u001a\u0005\b\u009e\u0001\u00106\"\u0005\b\u009f\u0001\u0010HR'\u0010(\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b \u0001\u0010E\u001a\u0005\b¡\u0001\u00106\"\u0005\b¢\u0001\u0010HR%\u0010)\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b£\u0001\u0010t\u001a\u0005\b¤\u0001\u0010v\"\u0005\b¥\u0001\u0010xR+\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010Y\u001a\u0005\b§\u0001\u0010[\"\u0005\b¨\u0001\u0010]R+\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010Y\u001a\u0005\bª\u0001\u0010[\"\u0005\b«\u0001\u0010]R*\u0010/\u001a\u0004\u0018\u00010.8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R%\u00100\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b²\u0001\u0010E\u001a\u0005\b³\u0001\u00106\"\u0005\b´\u0001\u0010HR*\u00102\u001a\u0004\u0018\u0001018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R&\u0010¾\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b»\u0001\u0010E\u001a\u0005\b¼\u0001\u00106\"\u0005\b½\u0001\u0010HR'\u0010Â\u0001\u001a\u0002078V@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b?\u0010»\u0001\u001a\u0005\b¿\u0001\u00109\"\u0006\bÀ\u0001\u0010Á\u0001R'\u0010Å\u0001\u001a\u0002078V@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bÃ\u0001\u0010»\u0001\u001a\u0004\b\u0005\u00109\"\u0006\bÄ\u0001\u0010Á\u0001R&\u0010É\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\bÆ\u0001\u0010E\u001a\u0005\bÇ\u0001\u00106\"\u0005\bÈ\u0001\u0010HR0\u0010Ð\u0001\u001a\u0005\u0018\u00010Ê\u00012\n\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R,\u0010Ö\u0001\u001a\u00030Ñ\u00012\b\u0010Ë\u0001\u001a\u00030Ñ\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R(\u0010×\u0001\u001a\u0002078V@\u0016X\u0097\u000e¢\u0006\u0017\n\u0006\b×\u0001\u0010»\u0001\u001a\u0005\bØ\u0001\u00109\"\u0006\bÙ\u0001\u0010Á\u0001¨\u0006Ú\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "Lio/realm/c0;", "LP7/a;", "LP7/c;", "", "id", "", "name", "nameKana", "weight", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcements", "sponsor", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "accessibilities", "locationCode", "latitude", "longitude", "", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "souvenirMedal", "note", "filters", "facilityCode", "photoMapFlg", "standbyPass", "premierAccess", "entryRequest", "dummyFacility", "onlineReservationTypeValue", "facilityCodeForReservation", "reservation", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopCategory;", "categories", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopProduct;", "products", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "parkOutArea", "analyticsName", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;", "condition", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Boolean;ZZZZLjava/lang/String;Ljava/lang/String;ZLio/realm/W;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Zg", "setNameKana", "d", "N9", "setWeight", "e", "jn", "setParkTypeValue", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "wm", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "g", "Lio/realm/W;", "Eg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "h", "od", "setSponsor", "i", "Kb", "setOverview", "j", "Ja", "setTags", "k", "Qa", "setAccessibilities", "l", "fn", "setLocationCode", "m", "getLatitude", "setLatitude", "n", "getLongitude", "setLongitude", "o", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "p", "Hm", "setImages", "q", "mh", "setThumbnail", "r", "on", "setSouvenirMedal", "s", "na", "setNote", "t", "getFilters", "setFilters", "u", "a4", "setFacilityCode", "v", "Ljava/lang/Boolean;", "kn", "()Ljava/lang/Boolean;", "setPhotoMapFlg", "(Ljava/lang/Boolean;)V", "w", "pn", "setStandbyPass", "x", "ln", "setPremierAccess", "y", "cn", "setEntryRequest", "z", "ib", "setDummyFacility", "A", "hn", "setOnlineReservationTypeValue", "B", "dn", "setFacilityCodeForReservation", "C", "nn", "setReservation", "D", "an", "setCategories", "E", "mn", "setProducts", "F", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "in", "()Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;", "setParkOutArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkOutArea;)V", "G", "Zm", "setAnalyticsName", "H", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;", "bn", "()Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;", "qn", "(Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;)V", "I", "Ok", "setMapId", "mapId", "ne", "setIconRes", "(I)V", "iconRes", "K", "setSelectedIconRes", "selectedIconRes", "L", "getTitle", "setTitle", "title", "LO7/H;", "value", "gn", "()LO7/H;", "setOnlineReservation", "(LO7/H;)V", "onlineReservation", "LO7/N;", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "invalidIconRes", "en", "setInvalidIconRes", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Shop extends AbstractC1490c0 implements a, c, T3 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @p050r6.c("onlineReservation")
    private String onlineReservationTypeValue;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @p050r6.c("facilityCodeForReservation")
    private String facilityCodeForReservation;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @p050r6.c("reservation")
    private boolean reservation;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @p050r6.c("categories")
    private W<ShopCategory> categories;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @p050r6.c("products")
    private W<ShopProduct> products;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @p050r6.c("parkOutArea")
    private ParkOutArea parkOutArea;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @p050r6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ShopConditionV5 condition;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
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

    /* JADX WARN: Multi-variable type inference failed */
    public Shop() {
        this(0L, null, null, 0L, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, false, false, false, false, null, null, false, null, null, null, null, null, -1, 3, null);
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

    /* JADX INFO: renamed from: G1, reason: from getter */
    public ShopConditionV5 getCondition() {
        return this.condition;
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
            if (t.a(n.getValue(), jn())) {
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
        return getId() + "Shop";
    }

    public void P(Area area) {
        this.area = area;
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

    public void Tb(ShopConditionV5 shopConditionV5) {
        this.condition = shopConditionV5;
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

    public W<ShopCategory> an() {
        return getCategories();
    }

    public void b(String str) {
        this.name = str;
    }

    public void b0(boolean z) {
        this.entryRequest = z;
    }

    public ShopConditionV5 bn() {
        return getCondition();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void c6(W w) {
        this.products = w;
    }

    public boolean cn() {
        return getEntryRequest();
    }

    public void d(long j) {
        this.id = j;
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
        return R$drawable.icon_24_shopping_steel_gray;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Shop)) {
            return false;
        }
        Shop shop = (Shop) other;
        return getId() == shop.getId() && t.a(getName(), shop.getName()) && t.a(Zg(), shop.Zg()) && N9() == shop.N9() && t.a(jn(), shop.jn()) && t.a(wm(), shop.wm()) && t.a(Eg(), shop.Eg()) && t.a(od(), shop.od()) && t.a(Kb(), shop.Kb()) && t.a(Ja(), shop.Ja()) && t.a(Qa(), shop.Qa()) && t.a(fn(), shop.fn()) && t.a(getLatitude(), shop.getLatitude()) && t.a(getLongitude(), shop.getLongitude()) && getInsideMap() == shop.getInsideMap() && t.a(Hm(), shop.Hm()) && t.a(mh(), shop.mh()) && on() == shop.on() && t.a(na(), shop.na()) && t.a(getFilters(), shop.getFilters()) && t.a(a4(), shop.a4()) && t.a(kn(), shop.kn()) && pn() == shop.pn() && ln() == shop.ln() && cn() == shop.cn() && ib() == shop.ib() && t.a(hn(), shop.hn()) && t.a(dn(), shop.dn()) && nn() == shop.nn() && t.a(an(), shop.an()) && t.a(mn(), shop.mn()) && t.a(in(), shop.in()) && t.a(Zm(), shop.Zm()) && t.a(bn(), shop.bn());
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

    public H gn() {
        for (H h : H.values()) {
            if (t.a(h.getValue(), hn())) {
                return h;
            }
        }
        return null;
    }

    public void h(long j) {
        this.weight = j;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + Zg().hashCode()) * 31) + Long.hashCode(N9())) * 31) + jn().hashCode()) * 31) + (wm() == null ? 0 : wm().hashCode())) * 31) + Eg().hashCode()) * 31) + (od() == null ? 0 : od().hashCode())) * 31) + (Kb() == null ? 0 : Kb().hashCode())) * 31) + Ja().hashCode()) * 31) + Qa().hashCode()) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() == null ? 0 : getLongitude().hashCode())) * 31) + Boolean.hashCode(getInsideMap())) * 31) + Hm().hashCode()) * 31) + (mh() == null ? 0 : mh().hashCode())) * 31) + Boolean.hashCode(on())) * 31) + (na() == null ? 0 : na().hashCode())) * 31) + getFilters().hashCode()) * 31) + a4().hashCode()) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + Boolean.hashCode(pn())) * 31) + Boolean.hashCode(ln())) * 31) + Boolean.hashCode(cn())) * 31) + Boolean.hashCode(ib())) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + Boolean.hashCode(nn())) * 31) + an().hashCode()) * 31) + mn().hashCode()) * 31) + (in() == null ? 0 : in().hashCode())) * 31) + Zm().hashCode()) * 31) + (bn() != null ? bn().hashCode() : 0);
    }

    public String hn() {
        return getOnlineReservationTypeValue();
    }

    public void i(String str) {
        this.title = str;
    }

    @Override // P7.a
    public boolean ib() {
        return getDummyFacility();
    }

    @Override // P7.c
    /* JADX INFO: renamed from: id */
    public int getSelectedIconRes() {
        return R$drawable.icon_shopping_04;
    }

    public ParkOutArea in() {
        return getParkOutArea();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public String jn() {
        return getParkTypeValue();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public Boolean kn() {
        return getPhotoMapFlg();
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public boolean ln() {
        return getPremierAccess();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    public void m0(W w) {
        this.filters = w;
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

    public W<ShopProduct> mn() {
        return getProducts();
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
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        return R$drawable.icon_shopping_01;
    }

    public boolean nn() {
        return getReservation();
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

    public boolean on() {
        return getSouvenirMedal();
    }

    public void p(String str) {
        this.latitude = str;
    }

    public boolean pn() {
        return getStandbyPass();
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

    public void qn(ShopConditionV5 shopConditionV5) {
        Tb(shopConditionV5);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    public void r0(boolean z) {
        this.souvenirMedal = z;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    public void t(boolean z) {
        this.insideMap = z;
    }

    @Override // P7.c
    public boolean ta() {
        return c.a.a(this);
    }

    public String toString() {
        return "Shop(id=" + getId() + ", name=" + getName() + ", nameKana=" + Zg() + ", weight=" + N9() + ", parkTypeValue=" + jn() + ", area=" + wm() + ", announcements=" + Eg() + ", sponsor=" + od() + ", overview=" + Kb() + ", tags=" + Ja() + ", accessibilities=" + Qa() + ", locationCode=" + fn() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", insideMap=" + getInsideMap() + ", images=" + Hm() + ", thumbnail=" + mh() + ", souvenirMedal=" + on() + ", note=" + na() + ", filters=" + getFilters() + ", facilityCode=" + a4() + ", photoMapFlg=" + kn() + ", standbyPass=" + pn() + ", premierAccess=" + ln() + ", entryRequest=" + cn() + ", dummyFacility=" + ib() + ", onlineReservationTypeValue=" + hn() + ", facilityCodeForReservation=" + dn() + ", reservation=" + nn() + ", categories=" + an() + ", products=" + mn() + ", parkOutArea=" + in() + ", analyticsName=" + Zm() + ", condition=" + bn() + ")";
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public String getLocationCode() {
        return this.locationCode;
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public String getOnlineReservationTypeValue() {
        return this.onlineReservationTypeValue;
    }

    /* JADX INFO: renamed from: u6, reason: from getter */
    public W getProducts() {
        return this.products;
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
    public /* synthetic */ Shop(long j, String str, String str2, long j2, String str3, Area area, W w, String str4, String str5, W w2, W w3, String str6, String str7, String str8, boolean z, W w8, String str9, boolean z2, String str10, W w9, String str11, Boolean bool, boolean z3, boolean z8, boolean z9, boolean z10, String str12, String str13, boolean z11, W w10, W w11, ParkOutArea parkOutArea, String str14, ShopConditionV5 shopConditionV5, int i, int i2, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) == 0 ? j2 : 0L, (i & 16) != 0 ? "TDL" : str3, (i & 32) != 0 ? null : area, (i & 64) != 0 ? new W() : w, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? new W() : w2, (i & 1024) != 0 ? new W() : w3, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? null : str8, (i & 16384) != 0 ? false : z, (i & 32768) != 0 ? new W() : w8, (i & 65536) != 0 ? null : str9, (i & 131072) != 0 ? false : z2, (i & 262144) != 0 ? null : str10, (i & 524288) != 0 ? new W() : w9, (i & 1048576) != 0 ? "" : str11, (i & 2097152) != 0 ? null : bool, (i & 4194304) != 0 ? false : z3, (i & 8388608) != 0 ? false : z8, (i & 16777216) != 0 ? false : z9, (i & 33554432) != 0 ? false : z10, (i & 67108864) != 0 ? null : str12, (i & 134217728) != 0 ? null : str13, (i & 268435456) == 0 ? z11 : false, (i & 536870912) != 0 ? new W() : w10, (i & 1073741824) != 0 ? new W() : w11, (i & Integer.MIN_VALUE) != 0 ? null : parkOutArea, (i2 & 1) == 0 ? str14 : "", (i2 & 2) != 0 ? null : shopConditionV5);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Shop(long j, String str, String str2, long j2, String str3, Area area, W<Announcement> w, String str4, String str5, W<Tag> w2, W<Accessibility> w3, String str6, String str7, String str8, boolean z, W<RealmString> w8, String str9, boolean z2, String str10, W<RealmString> w9, String str11, Boolean bool, boolean z3, boolean z8, boolean z9, boolean z10, String str12, String str13, boolean z11, W<ShopCategory> w10, W<ShopProduct> w11, ParkOutArea parkOutArea, String str14, ShopConditionV5 shopConditionV5) {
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
        t.f(w11, "products");
        t.f(str14, "analyticsName");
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
        B2(str12);
        J2(str13);
        N2(z11);
        J1(w10);
        c6(w11);
        q3(parkOutArea);
        q(str14);
        Tb(shopConditionV5);
        z("");
        i("");
    }
}
