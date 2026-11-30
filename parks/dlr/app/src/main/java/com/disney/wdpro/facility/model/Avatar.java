package com.disney.wdpro.facility.model;

import com.google.common.collect.d2;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class Avatar implements Serializable, Comparable<Avatar> {
    public static final String DEFAULT_AVATAR_GRAY_ID = "16818308";
    public static final String DEFAULT_AVATAR_ID = "15655408";
    private static final long serialVersionUID = 1;
    private String id;
    private Map<String, MobileThumbnailUrl> media;
    private String name;

    public enum AvatarMedia {
        AVATAR_MOBILE_SQUARE("avatarMobileSquare"),
        CHARACTER_TRANSPARENT("characterTransparent");

        private String key;

        AvatarMedia(String str) {
            this.key = str;
        }

        public String getKey() {
            return this.key;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.key;
        }
    }

    public Avatar() {
    }

    private String getMediaUrlForKey(String str) {
        MobileThumbnailUrl mobileThumbnailUrl;
        Map<String, MobileThumbnailUrl> media = getMedia();
        if (media == null || (mobileThumbnailUrl = media.get(str)) == null) {
            return null;
        }
        return mobileThumbnailUrl.getUrl();
    }

    public boolean equals(Object obj) {
        String str;
        return (obj instanceof Avatar) && (str = this.name) != null && str.equals(((Avatar) obj).name);
    }

    public String getId() {
        return this.id;
    }

    public String getImageAvatar() {
        return getMediaUrlForKey(AvatarMedia.AVATAR_MOBILE_SQUARE.toString());
    }

    public String getImageOverlay() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_TRANSPARENT.toString());
    }

    public Map<String, MobileThumbnailUrl> getMedia() {
        return this.media;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = str != null ? str.hashCode() : super.hashCode();
        String str2 = this.name;
        return iHashCode * (str2 != null ? str2.hashCode() : super.hashCode());
    }

    public boolean isDefault() {
        return com.google.common.base.y.b(this.id) || DEFAULT_AVATAR_ID.equals(this.id) || DEFAULT_AVATAR_GRAY_ID.equals(this.id);
    }

    public Avatar(String str, String str2, Map<String, MobileThumbnailUrl> map) {
        this.id = str;
        this.name = str2;
        this.media = map;
    }

    @Override // java.lang.Comparable
    public int compareTo(Avatar avatar) {
        return com.google.common.collect.z.k().g(this.name, avatar.name, d2.natural().nullsLast()).j();
    }
}
