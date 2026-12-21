package com.disney.wdpro.service.model;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CompactProfile.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0002!\"BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0003R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/service/model/CompactProfile;", "Ljava/io/Serializable;", "xid", "", "_avatar", "Lcom/disney/wdpro/service/model/ProfileAvatar;", "favorites", "", "Lcom/disney/wdpro/service/model/CompactProfile$Favorite;", AffiliationSummaryCompactResponseDeserializer.COMPACT_AFFILIATIONS_SUBTYPES_FIELD, "Ljava/util/HashSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationWithSubtypes;", "jwtEntries", "Lcom/disney/wdpro/service/model/CompactProfile$Jwt;", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/ProfileAvatar;Ljava/util/List;Ljava/util/HashSet;Ljava/util/List;)V", "avatar", "Lcom/disney/wdpro/service/model/Avatar;", "getAvatar", "()Lcom/disney/wdpro/service/model/Avatar;", "compactAffiliationSummary", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getCompactAffiliationSummary", "()Ljava/util/EnumSet;", "getCompactAffiliationsSubtypes", "()Ljava/util/HashSet;", "getFavorites", "()Ljava/util/List;", "getJwtEntries", "getXid", "()Ljava/lang/String;", "getJwt", "key", "Favorite", "Jwt", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCompactProfile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompactProfile.kt\ncom/disney/wdpro/service/model/CompactProfile\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n288#2,2:116\n766#2:118\n857#2,2:119\n1549#2:121\n1620#2,3:122\n*S KotlinDebug\n*F\n+ 1 CompactProfile.kt\ncom/disney/wdpro/service/model/CompactProfile\n*L\n65#1:116,2\n80#1:118\n80#1:119,2\n81#1:121\n81#1:122,3\n*E\n"})
public final class CompactProfile implements Serializable {

    @SerializedName("avatar")
    private final ProfileAvatar _avatar;
    private final HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes;
    private final List<Favorite> favorites;

    @SerializedName("jwt")
    private final List<Jwt> jwtEntries;
    private final String xid;

    public CompactProfile(String str, ProfileAvatar profileAvatar, List<Favorite> list, HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> hashSet, List<Jwt> list2) {
        this.xid = str;
        this._avatar = profileAvatar;
        this.favorites = list;
        this.compactAffiliationsSubtypes = hashSet;
        this.jwtEntries = list2;
    }

    public final String getXid() {
        return this.xid;
    }

    public final List<Favorite> getFavorites() {
        return this.favorites;
    }

    public final HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> getCompactAffiliationsSubtypes() {
        return this.compactAffiliationsSubtypes;
    }

    public final List<Jwt> getJwtEntries() {
        return this.jwtEntries;
    }

    public final Avatar getAvatar() {
        ProfileAvatar profileAvatar = this._avatar;
        if (profileAvatar == null) {
            return null;
        }
        String key = Avatar.AvatarMedia.CHARACTER_TRANSPARENT.getKey();
        ProfileAvatar.AvatarMediaInfo media = profileAvatar.getMedia();
        Intrinsics.checkNotNull(media);
        Pair pair = TuplesKt.to(key, new Media(media.getCharacterTransparent()));
        String key2 = Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.getKey();
        ProfileAvatar.AvatarMediaInfo media2 = profileAvatar.getMedia();
        Intrinsics.checkNotNull(media2);
        Pair pair2 = TuplesKt.to(key2, new Media(media2.getAvatarMobileSquare()));
        String key3 = Avatar.AvatarMedia.CHARACTER_BANNER_MOBILE.getKey();
        ProfileAvatar.AvatarMediaInfo media3 = profileAvatar.getMedia();
        Intrinsics.checkNotNull(media3);
        Pair pair3 = TuplesKt.to(key3, new Media(media3.getCharacterBannerMobile()));
        String key4 = Avatar.AvatarMedia.CHARACTER_EXTRA_SMALL.getKey();
        ProfileAvatar.AvatarMediaInfo media4 = profileAvatar.getMedia();
        Intrinsics.checkNotNull(media4);
        Pair pair4 = TuplesKt.to(key4, new Media(media4.getCharacterExtraSmall()));
        String key5 = Avatar.AvatarMedia.CHARACTER_CIRCLE.getKey();
        ProfileAvatar.AvatarMediaInfo media5 = profileAvatar.getMedia();
        Intrinsics.checkNotNull(media5);
        Pair pair5 = TuplesKt.to(key5, new Media(media5.getCharacterCircle()));
        String key6 = Avatar.AvatarMedia.AVATAR_POP_CIRCLE.getKey();
        ProfileAvatar.AvatarMediaInfo media6 = profileAvatar.getMedia();
        Intrinsics.checkNotNull(media6);
        return new Avatar(profileAvatar.getId(), profileAvatar.getName(), MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, TuplesKt.to(key6, new Media(media6.getAvatarPopCircle()))}));
    }

    public final String getJwt(String key) {
        Object next;
        List<Jwt> list = this.jwtEntries;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(key != null ? StringsKt.equals(key, ((Jwt) next).getKey(), true) : false));
            Jwt jwt = (Jwt) next;
            if (jwt != null) {
                return jwt.getValue();
            }
        }
        return null;
    }

    public final EnumSet<Affiliations.Affiliation.AffiliationType> getCompactAffiliationSummary() {
        Set setEmptySet;
        HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> hashSet = this.compactAffiliationsSubtypes;
        if (hashSet != null && !hashSet.isEmpty()) {
            List listFilterNotNull = CollectionsKt.filterNotNull(this.compactAffiliationsSubtypes);
            ArrayList<Affiliations.Affiliation.AffiliationWithSubtypes> arrayList = new ArrayList();
            for (Object obj : listFilterNotNull) {
                if (((Affiliations.Affiliation.AffiliationWithSubtypes) obj).getType() != null) {
                    arrayList.add(obj);
                }
            }
            setEmptySet = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (Affiliations.Affiliation.AffiliationWithSubtypes affiliationWithSubtypes : arrayList) {
                List<Affiliations.Affiliation.AffiliationSubtype> subtypes = affiliationWithSubtypes.getSubtypes();
                Intrinsics.checkNotNull(subtypes);
                final CompactProfile$compactAffiliationSummary$affiliationTypes$2$1 compactProfile$compactAffiliationSummary$affiliationTypes$2$1 = new Function1<Affiliations.Affiliation.AffiliationSubtype, Boolean>() { // from class: com.disney.wdpro.service.model.CompactProfile$compactAffiliationSummary$affiliationTypes$2$1
                    public final Boolean invoke(Affiliations.Affiliation.AffiliationSubtype affiliationSubtype) {
                        return Boolean.valueOf(affiliationSubtype == null);
                    }
                };
                subtypes.removeIf(new Predicate() { // from class: com.disney.wdpro.service.model.CompactProfile$$ExternalSyntheticLambda0
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return CompactProfile._get_compactAffiliationSummary_$lambda$4$lambda$3(compactProfile$compactAffiliationSummary$affiliationTypes$2$1, obj2);
                    }
                });
                Affiliations.Affiliation.AffiliationType type = affiliationWithSubtypes.getType();
                Intrinsics.checkNotNull(type);
                List<Affiliations.Affiliation.AffiliationSubtype> subtypes2 = affiliationWithSubtypes.getSubtypes();
                Intrinsics.checkNotNull(subtypes2);
                type.setSubtypes(subtypes2);
                setEmptySet.add(affiliationWithSubtypes.getType());
            }
        } else {
            setEmptySet = SetsKt.emptySet();
        }
        if (setEmptySet.isEmpty()) {
            EnumSet<Affiliations.Affiliation.AffiliationType> enumSetNoneOf = EnumSet.noneOf(Affiliations.Affiliation.AffiliationType.class);
            Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "noneOf(AffiliationType::class.java)");
            return enumSetNoneOf;
        }
        EnumSet<Affiliations.Affiliation.AffiliationType> enumSetCopyOf = EnumSet.copyOf(setEmptySet);
        Intrinsics.checkNotNullExpressionValue(enumSetCopyOf, "copyOf(affiliationTypes)");
        return enumSetCopyOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _get_compactAffiliationSummary_$lambda$4$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: compiled from: CompactProfile.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/CompactProfile$Jwt;", "", "()V", "key", "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "value", "getValue", "setValue", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Jwt {
        private String key;
        private String value;

        public final String getKey() {
            return this.key;
        }

        public final void setKey(String str) {
            this.key = str;
        }

        public final String getValue() {
            return this.value;
        }

        public final void setValue(String str) {
            this.value = str;
        }
    }

    /* JADX INFO: compiled from: CompactProfile.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/CompactProfile$Favorite;", "", "()V", "destinationId", "", "getDestinationId", "()Ljava/lang/String;", "setDestinationId", "(Ljava/lang/String;)V", FeatureFlag.ID, "getId", "setId", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Favorite {
        private String destinationId;
        private String id;

        public final String getId() {
            return this.id;
        }

        public final void setId(String str) {
            this.id = str;
        }

        public final String getDestinationId() {
            return this.destinationId;
        }

        public final void setDestinationId(String str) {
            this.destinationId = str;
        }
    }
}
