package com.disney.hkdlprofile.model;

import com.disney.hkdlprofile.domain.ProfileUseCase;
import com.google.common.base.v;
import com.google.common.collect.i1;
import com.google.common.collect.u;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class Avatar implements Serializable, Comparable<Avatar> {
    public static final String DEFAULT_AVATAR_GRAY_ID = "16818308";
    public static final String DEFAULT_AVATAR_ID = "15655408";
    private static final long serialVersionUID = 1;
    private String id;
    private Map<String, Media> media;
    private String name;

    public enum AvatarMedia {
        AVATAR_MOBILE_SQUARE("avatarMobileSquare"),
        CHARACTER_TRANSPARENT("characterTransparent"),
        CHARACTER_BANNER_MOBILE(ProfileUseCase.CHARACTER_BANNER_MOBILE),
        CHARACTER_EXTRA_SMALL("characterExtraSmall");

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

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Avatar avatar = (Avatar) obj;
        String str = this.id;
        if (str == null) {
            return avatar.id == null;
        }
        return str.equals(avatar.id);
    }

    public String getId() {
        return this.id;
    }

    public String getImageAvatar() {
        return getMediaUrlForKey(AvatarMedia.AVATAR_MOBILE_SQUARE.getKey());
    }

    public String getImageCharacterBanner() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_BANNER_MOBILE.getKey());
    }

    public String getImageOverlay() {
        return getMediaUrlForKey(AvatarMedia.CHARACTER_TRANSPARENT.getKey());
    }

    public Map<String, Media> getMedia() {
        return this.media;
    }

    public String getMediaUrlForKey(String str) {
        Media media;
        Map<String, Media> media2 = getMedia();
        if (media2 == null || (media = media2.get(str)) == null) {
            return null;
        }
        return media.getUrl();
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.id;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public boolean isDefault() {
        return v.b(this.id) || "15655408".equals(this.id) || "16818308".equals(this.id);
    }

    public Avatar(String str, String str2, Map<String, Media> map) {
        this.id = str;
        this.name = str2;
        this.media = map;
    }

    @Override // java.lang.Comparable
    public int compareTo(Avatar avatar) {
        return u.k().g(this.id, avatar.id, i1.d().f()).j();
    }
}
