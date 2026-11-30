package com.disney.wdpro.facility.model;

import com.google.common.base.Strings;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Avatar implements Serializable, Comparable<Avatar> {
    public static final String DEFAULT_AVATAR_GRAY_ID = "16818308";
    public static final String DEFAULT_AVATAR_ID = "15655408";
    private static final long serialVersionUID = 1;
    private String id;
    private Map<String, MobileThumbnailUrl> media;
    private String name;

    public Avatar() {
    }

    public Avatar(String str, String str2, Map<String, MobileThumbnailUrl> map) {
        this.id = str;
        this.name = str2;
        this.media = map;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Map<String, MobileThumbnailUrl> getMedia() {
        return this.media;
    }

    public String getImageAvatar() {
        return getMediaUrlForKey(AvatarMedia.AVATAR_MOBILE_SQUARE.toString());
    }

    public String getImageOverlay() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_TRANSPARENT.toString());
    }

    private String getMediaUrlForKey(String str) {
        MobileThumbnailUrl mobileThumbnailUrl;
        Map<String, MobileThumbnailUrl> media = getMedia();
        if (media == null || (mobileThumbnailUrl = media.get(str)) == null) {
            return null;
        }
        return mobileThumbnailUrl.getUrl();
    }

    public boolean isDefault() {
        return Strings.isNullOrEmpty(this.id) || DEFAULT_AVATAR_ID.equals(this.id) || DEFAULT_AVATAR_GRAY_ID.equals(this.id);
    }

    public enum AvatarMedia {
        AVATAR_MOBILE_SQUARE("avatarMobileSquare"),
        CHARACTER_TRANSPARENT("characterTransparent");

        private String key;

        AvatarMedia(String str) {
            this.key = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.key;
        }

        public String getKey() {
            return this.key;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Avatar avatar) {
        return ComparisonChain.start().compare(this.name, avatar.name, Ordering.natural().nullsLast()).result();
    }

    public boolean equals(Object obj) {
        String str;
        return (obj instanceof Avatar) && (str = this.name) != null && str.equals(((Avatar) obj).name);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = str != null ? str.hashCode() : super.hashCode();
        String str2 = this.name;
        return iHashCode * (str2 != null ? str2.hashCode() : super.hashCode());
    }
}
