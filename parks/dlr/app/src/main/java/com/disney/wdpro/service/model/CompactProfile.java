package com.disney.wdpro.service.model;

import com.disney.wdpro.service.utils.Constants;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\"#BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/service/model/CompactProfile;", "Ljava/io/Serializable;", "xid", "", "_avatar", "Lcom/disney/wdpro/service/model/ProfileAvatar;", "favorites", "", "Lcom/disney/wdpro/service/model/CompactProfile$Favorite;", AffiliationSummaryCompactResponseDeserializer.COMPACT_AFFILIATIONS_SUBTYPES_FIELD, "Ljava/util/HashSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationWithSubtypes;", "jwtEntries", "Lcom/disney/wdpro/service/model/CompactProfile$Jwt;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/ProfileAvatar;Ljava/util/List;Ljava/util/HashSet;Ljava/util/List;)V", "getXid", "()Ljava/lang/String;", "getFavorites", "()Ljava/util/List;", "getCompactAffiliationsSubtypes", "()Ljava/util/HashSet;", "getJwtEntries", "avatar", "Lcom/disney/wdpro/service/model/Avatar;", "getAvatar", "()Lcom/disney/wdpro/service/model/Avatar;", "getJwt", "key", "compactAffiliationSummary", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getCompactAffiliationSummary", "()Ljava/util/EnumSet;", "Jwt", "Favorite", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompactProfile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompactProfile.kt\ncom/disney/wdpro/service/model/CompactProfile\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n295#2,2:116\n774#2:118\n865#2,2:119\n1563#2:121\n1634#2,3:122\n*S KotlinDebug\n*F\n+ 1 CompactProfile.kt\ncom/disney/wdpro/service/model/CompactProfile\n*L\n65#1:116,2\n80#1:118\n80#1:119,2\n81#1:121\n81#1:122,3\n*E\n"})
public final class CompactProfile implements Serializable {

    @SerializedName("avatar")
    @Nullable
    private final ProfileAvatar _avatar;

    @Nullable
    private final HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes;

    @Nullable
    private final List<Favorite> favorites;

    @SerializedName("jwt")
    @Nullable
    private final List<Jwt> jwtEntries;

    @Nullable
    private final String xid;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/service/model/CompactProfile$Favorite;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "destinationId", "getDestinationId", "setDestinationId", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Favorite {

        @Nullable
        private String destinationId;

        @Nullable
        private String id;

        @Nullable
        public final String getDestinationId() {
            return this.destinationId;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        public final void setDestinationId(@Nullable String str) {
            this.destinationId = str;
        }

        public final void setId(@Nullable String str) {
            this.id = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/service/model/CompactProfile$Jwt;", "", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", Constants.VALUE, "getValue", "setValue", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Jwt {

        @Nullable
        private String key;

        @Nullable
        private String value;

        @Nullable
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }

        public final void setKey(@Nullable String str) {
            this.key = str;
        }

        public final void setValue(@Nullable String str) {
            this.value = str;
        }
    }

    public CompactProfile(@Nullable String str, @Nullable ProfileAvatar profileAvatar, @Nullable List<Favorite> list, @Nullable HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> hashSet, @Nullable List<Jwt> list2) {
        this.xid = str;
        this._avatar = profileAvatar;
        this.favorites = list;
        this.compactAffiliationsSubtypes = hashSet;
        this.jwtEntries = list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _get_compactAffiliationSummary_$lambda$1$0(Affiliations.Affiliation.AffiliationSubtype affiliationSubtype) {
        return affiliationSubtype == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _get_compactAffiliationSummary_$lambda$1$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Nullable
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

    @NotNull
    public final EnumSet<Affiliations.Affiliation.AffiliationType> getCompactAffiliationSummary() {
        Set setEmptySet;
        HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> hashSet = this.compactAffiliationsSubtypes;
        if (hashSet == null || hashSet.isEmpty()) {
            setEmptySet = SetsKt.emptySet();
        } else {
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
                final Function1 function1 = new Function1() { // from class: com.disney.wdpro.service.model.f
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(CompactProfile._get_compactAffiliationSummary_$lambda$1$0((Affiliations.Affiliation.AffiliationSubtype) obj2));
                    }
                };
                subtypes.removeIf(new Predicate() { // from class: com.disney.wdpro.service.model.g
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return CompactProfile._get_compactAffiliationSummary_$lambda$1$1(function1, obj2);
                    }
                });
                Affiliations.Affiliation.AffiliationType type = affiliationWithSubtypes.getType();
                Intrinsics.checkNotNull(type);
                List<Affiliations.Affiliation.AffiliationSubtype> subtypes2 = affiliationWithSubtypes.getSubtypes();
                Intrinsics.checkNotNull(subtypes2);
                type.setSubtypes(subtypes2);
                setEmptySet.add(affiliationWithSubtypes.getType());
            }
        }
        if (setEmptySet.isEmpty()) {
            EnumSet<Affiliations.Affiliation.AffiliationType> enumSetNoneOf = EnumSet.noneOf(Affiliations.Affiliation.AffiliationType.class);
            Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "noneOf(...)");
            return enumSetNoneOf;
        }
        EnumSet<Affiliations.Affiliation.AffiliationType> enumSetCopyOf = EnumSet.copyOf(setEmptySet);
        Intrinsics.checkNotNullExpressionValue(enumSetCopyOf, "copyOf(...)");
        return enumSetCopyOf;
    }

    @Nullable
    public final HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> getCompactAffiliationsSubtypes() {
        return this.compactAffiliationsSubtypes;
    }

    @Nullable
    public final List<Favorite> getFavorites() {
        return this.favorites;
    }

    @Nullable
    public final String getJwt(@Nullable String key) {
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

    @Nullable
    public final List<Jwt> getJwtEntries() {
        return this.jwtEntries;
    }

    @Nullable
    public final String getXid() {
        return this.xid;
    }
}
