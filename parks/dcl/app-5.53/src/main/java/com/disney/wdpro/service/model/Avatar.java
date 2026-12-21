package com.disney.wdpro.service.model;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Avatar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 *2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0002)*B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B1\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u0011\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0000H\u0096\u0002J\u0013\u0010#\u001a\u00020\u001b2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\u0010\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020\u0005J\b\u0010(\u001a\u00020!H\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\rR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR:\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\r¨\u0006+"}, d2 = {"Lcom/disney/wdpro/service/model/Avatar;", "Ljava/io/Serializable;", "", "()V", FeatureFlag.ID, "", "name", "media", "", "Lcom/disney/wdpro/service/model/Media;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "<set-?>", "getId", "()Ljava/lang/String;", "imageAvatar", "getImageAvatar", "imageAvatarPopCircle", "getImageAvatarPopCircle", "imageCharacterBanner", "getImageCharacterBanner", "imageCharacterCircle", "getImageCharacterCircle", "imageCharacterExtraSmall", "getImageCharacterExtraSmall", "imageOverlay", "getImageOverlay", "isDefault", "", "()Z", "getMedia", "()Ljava/util/Map;", "getName", "compareTo", "", "that", "equals", "obj", "", "getMediaUrlForKey", "key", "hashCode", "AvatarMedia", "Companion", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Avatar implements Serializable, Comparable<Avatar> {
    public static final String DEFAULT_AVATAR_GRAY_ID = "16818308";
    public static final String DEFAULT_AVATAR_ID = "15655408";
    private String id;
    private Map<String, Media> media;
    private String name;

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, Media> getMedia() {
        return this.media;
    }

    public Avatar() {
    }

    public Avatar(String str, String str2, Map<String, Media> map) {
        this.id = str;
        this.name = str2;
        this.media = map;
    }

    public final String getImageAvatar() {
        return getMediaUrlForKey(AvatarMedia.AVATAR_MOBILE_SQUARE.getKey());
    }

    public final String getImageOverlay() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_TRANSPARENT.getKey());
    }

    public final String getImageCharacterBanner() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_BANNER_MOBILE.getKey());
    }

    public final String getImageCharacterExtraSmall() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_EXTRA_SMALL.getKey());
    }

    public final String getImageAvatarPopCircle() {
        return getMediaUrlForKey(AvatarMedia.AVATAR_POP_CIRCLE.getKey());
    }

    public final String getImageCharacterCircle() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_CIRCLE.getKey());
    }

    public final String getMediaUrlForKey(String key) {
        Media media;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Media> map = this.media;
        if (map == null || (media = map.get(key)) == null) {
            return null;
        }
        return media.getUrl();
    }

    /* JADX INFO: compiled from: Avatar.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/service/model/Avatar$AvatarMedia;", "", "key", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "toString", "AVATAR_MOBILE_SQUARE", "CHARACTER_TRANSPARENT", "CHARACTER_BANNER_MOBILE", "CHARACTER_EXTRA_SMALL", "CHARACTER_CIRCLE", "AVATAR_POP_CIRCLE", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum AvatarMedia {
        AVATAR_MOBILE_SQUARE("avatarMobileSquare"),
        CHARACTER_TRANSPARENT("characterTransparent"),
        CHARACTER_BANNER_MOBILE("characterBannerMobile"),
        CHARACTER_EXTRA_SMALL("characterExtraSmall"),
        CHARACTER_CIRCLE("characterCircle"),
        AVATAR_POP_CIRCLE("avatarPopCircle");

        private final String key;

        AvatarMedia(String str) {
            this.key = str;
        }

        public final String getKey() {
            return this.key;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.key;
        }
    }

    public final boolean isDefault() {
        String str = this.id;
        return str == null || str.length() == 0 || Intrinsics.areEqual("15655408", this.id) || Intrinsics.areEqual("16818308", this.id);
    }

    @Override // java.lang.Comparable
    public int compareTo(Avatar that) {
        Intrinsics.checkNotNullParameter(that, "that");
        return ComparisonChain.start().compare(this.id, that.id, Ordering.natural().nullsLast()).result();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(Avatar.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.id, ((Avatar) obj).id);
    }

    public int hashCode() {
        String str = this.id;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
