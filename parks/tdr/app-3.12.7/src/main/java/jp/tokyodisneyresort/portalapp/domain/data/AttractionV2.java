package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import M7.a;
import M7.c;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3618z1;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: AttractionV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0003\b\u0096\u0001\n\u0002\u0018\u0002\n\u0002\b\n\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B©\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r\u0012\b\b\u0002\u0010!\u001a\u00020\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019\u0012\b\b\u0002\u0010$\u001a\u00020\u0019\u0012\b\b\u0002\u0010%\u001a\u00020\u0019\u0012\b\b\u0002\u0010&\u001a\u00020\u0019\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\r\u0012\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\r\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\b\b\u0002\u00100\u001a\u00020\u0006\u0012\b\b\u0002\u00101\u001a\u00020\u0019\u0012\b\b\u0002\u00102\u001a\u00020\u0019\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020.HÖ\u0001¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020\u00192\b\u0010<\u001a\u0004\u0018\u00010;HÖ\u0003¢\u0006\u0004\b=\u0010>R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u00108\"\u0004\bH\u0010IR\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bJ\u0010F\u001a\u0004\bK\u00108\"\u0004\bL\u0010IR\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010@\u001a\u0004\bN\u0010B\"\u0004\bO\u0010DR\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010F\u001a\u0004\bQ\u00108\"\u0004\bR\u0010IR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b_\u0010F\u001a\u0004\b`\u00108\"\u0004\ba\u0010IR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bb\u0010F\u001a\u0004\bc\u00108\"\u0004\bd\u0010IR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\be\u0010Z\u001a\u0004\bf\u0010\\\"\u0004\bg\u0010^R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bh\u0010Z\u001a\u0004\bi\u0010\\\"\u0004\bj\u0010^R$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bk\u0010F\u001a\u0004\bl\u00108\"\u0004\bm\u0010IR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bn\u0010F\u001a\u0004\bo\u00108\"\u0004\bp\u0010IR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bq\u0010F\u001a\u0004\br\u00108\"\u0004\bs\u0010IR\"\u0010\u001a\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bz\u0010Z\u001a\u0004\b{\u0010\\\"\u0004\b|\u0010^R$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b}\u0010F\u001a\u0004\b~\u00108\"\u0004\b\u007f\u0010IR%\u0010\u001e\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010u\u001a\u0005\b\u0081\u0001\u0010w\"\u0005\b\u0082\u0001\u0010yR'\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010F\u001a\u0005\b\u0084\u0001\u00108\"\u0005\b\u0085\u0001\u0010IR+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010Z\u001a\u0005\b\u0087\u0001\u0010\\\"\u0005\b\u0088\u0001\u0010^R%\u0010!\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010F\u001a\u0005\b\u008a\u0001\u00108\"\u0005\b\u008b\u0001\u0010IR*\u0010\"\u001a\u0004\u0018\u00010\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R%\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010u\u001a\u0005\b\u0093\u0001\u0010w\"\u0005\b\u0094\u0001\u0010yR%\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010u\u001a\u0005\b\u0096\u0001\u0010w\"\u0005\b\u0097\u0001\u0010yR%\u0010%\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010u\u001a\u0005\b\u0099\u0001\u0010w\"\u0005\b\u009a\u0001\u0010yR%\u0010&\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010u\u001a\u0005\b\u009c\u0001\u0010w\"\u0005\b\u009d\u0001\u0010yR*\u0010(\u001a\u0004\u0018\u00010'8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R+\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¤\u0001\u0010Z\u001a\u0005\b¥\u0001\u0010\\\"\u0005\b¦\u0001\u0010^R+\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b§\u0001\u0010Z\u001a\u0005\b¨\u0001\u0010\\\"\u0005\b©\u0001\u0010^R'\u0010-\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\bª\u0001\u0010F\u001a\u0005\b«\u0001\u00108\"\u0005\b¬\u0001\u0010IR*\u0010/\u001a\u0004\u0018\u00010.8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R%\u00100\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b³\u0001\u0010F\u001a\u0005\b´\u0001\u00108\"\u0005\bµ\u0001\u0010IR%\u00101\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¶\u0001\u0010u\u001a\u0005\b·\u0001\u0010w\"\u0005\b¸\u0001\u0010yR%\u00102\u001a\u00020\u00198\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¹\u0001\u0010u\u001a\u0005\bº\u0001\u0010w\"\u0005\b»\u0001\u0010yR*\u00104\u001a\u0004\u0018\u0001038\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R%\u0010Ä\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b@\u0010F\u001a\u0005\bÂ\u0001\u00108\"\u0005\bÃ\u0001\u0010IR(\u0010É\u0001\u001a\u00020.8V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÅ\u0001\u0010¼\u0001\u001a\u0005\bÆ\u0001\u0010:\"\u0006\bÇ\u0001\u0010È\u0001R(\u0010Í\u0001\u001a\u00020.8V@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÊ\u0001\u0010¼\u0001\u001a\u0005\bË\u0001\u0010:\"\u0006\bÌ\u0001\u0010È\u0001R&\u0010Ñ\u0001\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\bÎ\u0001\u0010F\u001a\u0005\bÏ\u0001\u00108\"\u0005\bÐ\u0001\u0010IR,\u0010Ø\u0001\u001a\u00030Ò\u00012\b\u0010Ó\u0001\u001a\u00030Ò\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R(\u0010Ù\u0001\u001a\u00020.8V@\u0016X\u0097\u000e¢\u0006\u0017\n\u0006\bÙ\u0001\u0010¼\u0001\u001a\u0005\bÚ\u0001\u0010:\"\u0006\bÛ\u0001\u0010È\u0001¨\u0006Ü\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "Lio/realm/c0;", "LM7/a;", "LM7/c;", "", "id", "", "name", "nameKana", "weight", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcements", "sponsor", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "accessibilities", "locationCode", "latitude", "longitude", "", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "souvenirMedal", "note", "filters", "facilityCode", "photoMapFlg", "standbyPass", "premierAccess", "entryRequest", "dummyFacility", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionType;", "attractionType", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "restrictions", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "effects", "showPlaceName", "", "showRunningTime", "analyticsName", "priorityPass", "autoRidePhotoLink", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "condition", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/Boolean;ZZZZLjp/tokyodisneyresort/portalapp/domain/data/AttractionType;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZLjp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "th", "setNameKana", "d", "U9", "setWeight", "e", "Nn", "setParkTypeValue", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "g", "Lio/realm/W;", "Xg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "h", "Cd", "setSponsor", "i", "Vb", "setOverview", "j", "Ta", "setTags", "k", "ab", "setAccessibilities", "l", "Mn", "setLocationCode", "m", "getLatitude", "setLatitude", "n", "getLongitude", "setLongitude", "o", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "p", "mn", "setImages", "q", "Hh", "setThumbnail", "r", "Sn", "setSouvenirMedal", "s", "ua", "setNote", "t", "getFilters", "setFilters", "u", "a4", "setFacilityCode", "v", "Ljava/lang/Boolean;", "On", "()Ljava/lang/Boolean;", "setPhotoMapFlg", "(Ljava/lang/Boolean;)V", "w", "Tn", "setStandbyPass", "x", "Pn", "setPremierAccess", "y", "Kn", "setEntryRequest", "z", "sb", "setDummyFacility", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionType;", "Gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionType;", "setAttractionType", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionType;)V", "B", "Rn", "setRestrictions", "C", "Jn", "setEffects", "D", "E4", "setShowPlaceName", "E", "Ljava/lang/Integer;", "B4", "()Ljava/lang/Integer;", "setShowRunningTime", "(Ljava/lang/Integer;)V", "F", "Fn", "setAnalyticsName", "G", "Qn", "setPriorityPass", "H", "Hn", "setAutoRidePhotoLink", "I", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "In", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "Un", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;)V", "pl", "setMapId", "mapId", "K", "Ce", "setIconRes", "(I)V", "iconRes", "L", "wd", "setSelectedIconRes", "selectedIconRes", "M", "getTitle", "setTitle", "title", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "invalidIconRes", "Ln", "setInvalidIconRes", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class AttractionV2 extends AbstractC3465c0 implements a, c, InterfaceC3618z1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("attractionType")
    private AttractionType attractionType;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("restrictions")
    private W<Restriction> restrictions;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("effects")
    private W<AttractionEffect> effects;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("showPlaceName")
    private String showPlaceName;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("showRunningTime")
    private Integer showRunningTime;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("priorityPass")
    private boolean priorityPass;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("autoRidePhotoLink")
    private boolean autoRidePhotoLink;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private AttractionConditionV7 condition;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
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
    public AttractionV2() {
        this(0L, null, null, 0L, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, false, false, false, false, null, null, null, null, null, null, false, false, null, -1, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public Integer B4() {
        return getShowRunningTime();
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
        return R$drawable.icon_attraction_01;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public void D0(W w10) {
        this.announcements = w10;
    }

    public String E4() {
        return getShowPlaceName();
    }

    public String Fn() {
        return getAnalyticsName();
    }

    public AttractionType Gn() {
        return getAttractionType();
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public String getOverview() {
        return this.overview;
    }

    @Override // M7.a
    public String Hh() {
        return getThumbnail();
    }

    public boolean Hn() {
        return getAutoRidePhotoLink();
    }

    public void I0(boolean z10) {
        this.premierAccess = z10;
    }

    /* JADX INFO: renamed from: I1, reason: from getter */
    public AttractionConditionV7 getCondition() {
        return this.condition;
    }

    /* JADX INFO: renamed from: I8, reason: from getter */
    public String getShowPlaceName() {
        return this.showPlaceName;
    }

    public AttractionConditionV7 In() {
        return getCondition();
    }

    public void J0(String str) {
        this.overview = str;
    }

    public W<AttractionEffect> Jn() {
        return getEffects();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[RETURN] */
    @Override // M7.a, M7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), Nn())) {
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

    /* JADX INFO: renamed from: Ka, reason: from getter */
    public AttractionType getAttractionType() {
        return this.attractionType;
    }

    public boolean Kn() {
        return getEntryRequest();
    }

    public void L0(W w10) {
        this.accessibilities = w10;
    }

    public void L6(W w10) {
        this.effects = w10;
    }

    public int Ln() {
        return R$drawable.icon_24_attraction_steel_gray;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void M0(String str) {
        this.locationCode = str;
    }

    public String Mn() {
        return getLocationCode();
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public W getAccessibilities() {
        return this.accessibilities;
    }

    public String Nn() {
        return getParkTypeValue();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public Boolean getPhotoMapFlg() {
        return this.photoMapFlg;
    }

    public void Oh(boolean z10) {
        this.autoRidePhotoLink = z10;
    }

    public Boolean On() {
        return getPhotoMapFlg();
    }

    public void P(Area area) {
        this.area = area;
    }

    public boolean Pn() {
        return getPremierAccess();
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    public boolean Qn() {
        return getPriorityPass();
    }

    public void R(String str) {
        this.nameKana = str;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public W getAnnouncements() {
        return this.announcements;
    }

    public W<Restriction> Rn() {
        return getRestrictions();
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void S0(boolean z10) {
        this.standbyPass = z10;
    }

    public boolean Sn() {
        return getSouvenirMedal();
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
        return getStandbyPass();
    }

    public void U(W w10) {
        this.images = w10;
    }

    @Override // M7.a
    public long U9() {
        return getWeight();
    }

    public void Un(AttractionConditionV7 attractionConditionV7) {
        fj(attractionConditionV7);
    }

    @Override // M7.a
    public String Vb() {
        return getOverview();
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public String getSponsor() {
        return this.sponsor;
    }

    public void X(String str) {
        this.sponsor = str;
    }

    /* JADX INFO: renamed from: X4, reason: from getter */
    public Integer getShowRunningTime() {
        return this.showRunningTime;
    }

    public void X7(boolean z10) {
        this.priorityPass = z10;
    }

    @Override // M7.a
    public W<Announcement> Xg() {
        return getAnnouncements();
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public W getImages() {
        return this.images;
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
        if (!(other instanceof AttractionV2)) {
            return false;
        }
        AttractionV2 attractionV2 = (AttractionV2) other;
        return getId() == attractionV2.getId() && C4448t.a(getName(), attractionV2.getName()) && C4448t.a(th(), attractionV2.th()) && U9() == attractionV2.U9() && C4448t.a(Nn(), attractionV2.Nn()) && C4448t.a(an(), attractionV2.an()) && C4448t.a(Xg(), attractionV2.Xg()) && C4448t.a(Cd(), attractionV2.Cd()) && C4448t.a(Vb(), attractionV2.Vb()) && C4448t.a(Ta(), attractionV2.Ta()) && C4448t.a(ab(), attractionV2.ab()) && C4448t.a(Mn(), attractionV2.Mn()) && C4448t.a(getLatitude(), attractionV2.getLatitude()) && C4448t.a(getLongitude(), attractionV2.getLongitude()) && getInsideMap() == attractionV2.getInsideMap() && C4448t.a(mn(), attractionV2.mn()) && C4448t.a(Hh(), attractionV2.Hh()) && Sn() == attractionV2.Sn() && C4448t.a(ua(), attractionV2.ua()) && C4448t.a(getFilters(), attractionV2.getFilters()) && C4448t.a(a4(), attractionV2.a4()) && C4448t.a(On(), attractionV2.On()) && Tn() == attractionV2.Tn() && Pn() == attractionV2.Pn() && Kn() == attractionV2.Kn() && sb() == attractionV2.sb() && C4448t.a(Gn(), attractionV2.Gn()) && C4448t.a(Rn(), attractionV2.Rn()) && C4448t.a(Jn(), attractionV2.Jn()) && C4448t.a(E4(), attractionV2.E4()) && C4448t.a(B4(), attractionV2.B4()) && C4448t.a(Fn(), attractionV2.Fn()) && Qn() == attractionV2.Qn() && Hn() == attractionV2.Hn() && C4448t.a(In(), attractionV2.In());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public boolean getPremierAccess() {
        return this.premierAccess;
    }

    public void f8(W w10) {
        this.restrictions = w10;
    }

    public void fj(AttractionConditionV7 attractionConditionV7) {
        this.condition = attractionConditionV7;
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
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + th().hashCode()) * 31) + Long.hashCode(U9())) * 31) + Nn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + Xg().hashCode()) * 31) + (Cd() == null ? 0 : Cd().hashCode())) * 31) + (Vb() == null ? 0 : Vb().hashCode())) * 31) + Ta().hashCode()) * 31) + ab().hashCode()) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() == null ? 0 : getLongitude().hashCode())) * 31) + Boolean.hashCode(getInsideMap())) * 31) + mn().hashCode()) * 31) + (Hh() == null ? 0 : Hh().hashCode())) * 31) + Boolean.hashCode(Sn())) * 31) + (ua() == null ? 0 : ua().hashCode())) * 31) + getFilters().hashCode()) * 31) + a4().hashCode()) * 31) + (On() == null ? 0 : On().hashCode())) * 31) + Boolean.hashCode(Tn())) * 31) + Boolean.hashCode(Pn())) * 31) + Boolean.hashCode(Kn())) * 31) + Boolean.hashCode(sb())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + Rn().hashCode()) * 31) + Jn().hashCode()) * 31) + (E4() == null ? 0 : E4().hashCode())) * 31) + (B4() == null ? 0 : B4().hashCode())) * 31) + Fn().hashCode()) * 31) + Boolean.hashCode(Qn())) * 31) + Boolean.hashCode(Hn())) * 31) + (In() != null ? In().hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void j(long j10) {
        this.weight = j10;
    }

    /* JADX INFO: renamed from: ji, reason: from getter */
    public boolean getAutoRidePhotoLink() {
        return this.autoRidePhotoLink;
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
        return a4();
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public boolean getSouvenirMedal() {
        return this.souvenirMedal;
    }

    public void qa(AttractionType attractionType) {
        this.attractionType = attractionType;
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

    /* JADX INFO: renamed from: s4, reason: from getter */
    public boolean getPriorityPass() {
        return this.priorityPass;
    }

    @Override // M7.a
    public boolean sb() {
        return getDummyFacility();
    }

    public void sh(String str) {
        this.showPlaceName = str;
    }

    public void t(boolean z10) {
        this.insideMap = z10;
    }

    @Override // M7.a
    public String th() {
        return getNameKana();
    }

    public String toString() {
        return "AttractionV2(id=" + getId() + ", name=" + getName() + ", nameKana=" + th() + ", weight=" + U9() + ", parkTypeValue=" + Nn() + ", area=" + an() + ", announcements=" + Xg() + ", sponsor=" + Cd() + ", overview=" + Vb() + ", tags=" + Ta() + ", accessibilities=" + ab() + ", locationCode=" + Mn() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", insideMap=" + getInsideMap() + ", images=" + mn() + ", thumbnail=" + Hh() + ", souvenirMedal=" + Sn() + ", note=" + ua() + ", filters=" + getFilters() + ", facilityCode=" + a4() + ", photoMapFlg=" + On() + ", standbyPass=" + Tn() + ", premierAccess=" + Pn() + ", entryRequest=" + Kn() + ", dummyFacility=" + sb() + ", attractionType=" + Gn() + ", restrictions=" + Rn() + ", effects=" + Jn() + ", showPlaceName=" + E4() + ", showRunningTime=" + B4() + ", analyticsName=" + Fn() + ", priorityPass=" + Qn() + ", autoRidePhotoLink=" + Hn() + ", condition=" + In() + ")";
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public String getLocationCode() {
        return this.locationCode;
    }

    @Override // M7.a
    public String ua() {
        return getNote();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: w6, reason: from getter */
    public W getEffects() {
        return this.effects;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        return R$drawable.icon_attraction_02;
    }

    public void x(int i10) {
        this.selectedIconRes = i10;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public boolean getDummyFacility() {
        return this.dummyFacility;
    }

    /* JADX INFO: renamed from: xn, reason: from getter */
    public W getRestrictions() {
        return this.restrictions;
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

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AttractionV2(long j10, String str, String str2, long j11, String str3, Area area, W w10, String str4, String str5, W w11, W w12, String str6, String str7, String str8, boolean z10, W w13, String str9, boolean z11, String str10, W w14, String str11, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, AttractionType attractionType, W w15, W w16, String str12, Integer num, String str13, boolean z16, boolean z17, AttractionConditionV7 attractionConditionV7, int i10, int i11, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) == 0 ? j11 : 0L, (i10 & 16) != 0 ? "TDL" : str3, (i10 & 32) != 0 ? null : area, (i10 & 64) != 0 ? new W() : w10, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? new W() : w11, (i10 & 1024) != 0 ? new W() : w12, (i10 & 2048) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : str8, (i10 & 16384) != 0 ? false : z10, (i10 & 32768) != 0 ? new W() : w13, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? false : z11, (i10 & 262144) != 0 ? null : str10, (i10 & 524288) != 0 ? new W() : w14, (i10 & 1048576) != 0 ? "" : str11, (i10 & 2097152) != 0 ? null : bool, (i10 & 4194304) != 0 ? false : z12, (i10 & 8388608) != 0 ? false : z13, (i10 & 16777216) != 0 ? false : z14, (i10 & 33554432) != 0 ? false : z15, (i10 & 67108864) != 0 ? null : attractionType, (i10 & 134217728) != 0 ? new W() : w15, (i10 & 268435456) != 0 ? new W() : w16, (i10 & 536870912) != 0 ? null : str12, (i10 & 1073741824) != 0 ? null : num, (i10 & Integer.MIN_VALUE) == 0 ? str13 : "", (i11 & 1) != 0 ? false : z16, (i11 & 2) == 0 ? z17 : false, (i11 & 4) != 0 ? null : attractionConditionV7);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AttractionV2(long j10, String name, String nameKana, long j11, String parkTypeValue, Area area, W<Announcement> announcements, String str, String str2, W<Tag> tags, W<Accessibility> accessibilities, String str3, String str4, String str5, boolean z10, W<RealmString> images, String str6, boolean z11, String str7, W<RealmString> filters, String facilityCode, Boolean bool, boolean z12, boolean z13, boolean z14, boolean z15, AttractionType attractionType, W<Restriction> restrictions, W<AttractionEffect> effects, String str8, Integer num, String analyticsName, boolean z16, boolean z17, AttractionConditionV7 attractionConditionV7) {
        C4448t.f(name, "name");
        C4448t.f(nameKana, "nameKana");
        C4448t.f(parkTypeValue, "parkTypeValue");
        C4448t.f(announcements, "announcements");
        C4448t.f(tags, "tags");
        C4448t.f(accessibilities, "accessibilities");
        C4448t.f(images, "images");
        C4448t.f(filters, "filters");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(restrictions, "restrictions");
        C4448t.f(effects, "effects");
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
        qa(attractionType);
        f8(restrictions);
        L6(effects);
        sh(str8);
        a5(num);
        q(analyticsName);
        X7(z16);
        Oh(z17);
        fj(attractionConditionV7);
        z("");
        h("");
    }
}
