package com.disney.wdpro.service.model;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.collect.d2;
import com.google.common.collect.z;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 +2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0002*+B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B3\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u0003\u0010\u000bJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020\u0006J\u0011\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0000H\u0096\u0002J\u0013\u0010&\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010(H\u0096\u0002J\b\u0010)\u001a\u00020$H\u0016R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR:\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000eR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000eR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000eR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b \u0010\"¨\u0006,"}, d2 = {"Lcom/disney/wdpro/service/model/Avatar;", "Ljava/io/Serializable;", "", "<init>", "()V", "id", "", APIConstants.JsonKeys.NAME, "media", "", "Lcom/disney/wdpro/service/model/Media;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", Constants.VALUE, "getId", "()Ljava/lang/String;", "getName", "getMedia", "()Ljava/util/Map;", "imageAvatar", "getImageAvatar", "imageOverlay", "getImageOverlay", "imageCharacterBanner", "getImageCharacterBanner", "imageCharacterExtraSmall", "getImageCharacterExtraSmall", "imageAvatarPopCircle", "getImageAvatarPopCircle", "imageCharacterCircle", "getImageCharacterCircle", "getMediaUrlForKey", "key", "isDefault", "", "()Z", "compareTo", "", "that", "equals", "obj", "", "hashCode", "AvatarMedia", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Avatar implements Serializable, Comparable<Avatar> {

    @NotNull
    public static final String DEFAULT_AVATAR_GRAY_ID = "16818308";

    @NotNull
    public static final String DEFAULT_AVATAR_ID = "15655408";

    @Nullable
    private String id;

    @Nullable
    private Map<String, Media> media;

    @Nullable
    private String name;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/service/model/Avatar$AvatarMedia;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "AVATAR_MOBILE_SQUARE", "CHARACTER_TRANSPARENT", "CHARACTER_BANNER_MOBILE", "CHARACTER_EXTRA_SMALL", "CHARACTER_CIRCLE", "AVATAR_POP_CIRCLE", "toString", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AvatarMedia {
        AVATAR_MOBILE_SQUARE("avatarMobileSquare"),
        CHARACTER_TRANSPARENT("characterTransparent"),
        CHARACTER_BANNER_MOBILE("characterBannerMobile"),
        CHARACTER_EXTRA_SMALL("characterExtraSmall"),
        CHARACTER_CIRCLE("characterCircle"),
        AVATAR_POP_CIRCLE("avatarPopCircle");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String key;

        AvatarMedia(String str) {
            this.key = str;
        }

        @NotNull
        public static EnumEntries<AvatarMedia> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.key;
        }
    }

    public Avatar() {
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(Avatar.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.id, ((Avatar) obj).id);
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImageAvatar() {
        return getMediaUrlForKey(AvatarMedia.AVATAR_MOBILE_SQUARE.getKey());
    }

    @Nullable
    public final String getImageAvatarPopCircle() {
        return getMediaUrlForKey(AvatarMedia.AVATAR_POP_CIRCLE.getKey());
    }

    @Nullable
    public final String getImageCharacterBanner() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_BANNER_MOBILE.getKey());
    }

    @Nullable
    public final String getImageCharacterCircle() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_CIRCLE.getKey());
    }

    @Nullable
    public final String getImageCharacterExtraSmall() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_EXTRA_SMALL.getKey());
    }

    @Nullable
    public final String getImageOverlay() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_TRANSPARENT.getKey());
    }

    @Nullable
    public final Map<String, Media> getMedia() {
        return this.media;
    }

    @Nullable
    public final String getMediaUrlForKey(@NotNull String key) {
        Media media;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Media> map = this.media;
        if (map == null || (media = map.get(key)) == null) {
            return null;
        }
        return media.getUrl();
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.id;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean isDefault() {
        String str = this.id;
        return str == null || str.length() == 0 || Intrinsics.areEqual("15655408", this.id) || Intrinsics.areEqual("16818308", this.id);
    }

    public Avatar(@Nullable String str, @Nullable String str2, @Nullable Map<String, Media> map) {
        this.id = str;
        this.name = str2;
        this.media = map;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Avatar that) {
        Intrinsics.checkNotNullParameter(that, "that");
        return z.k().g(this.id, that.id, d2.natural().nullsLast()).j();
    }
}
