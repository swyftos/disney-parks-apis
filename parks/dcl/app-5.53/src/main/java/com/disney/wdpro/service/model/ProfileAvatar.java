package com.disney.wdpro.service.model;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileAvatar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0007\b\u0010¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileAvatar;", "Ljava/io/Serializable;", "()V", "avatar", "Lcom/disney/wdpro/service/model/Avatar;", "(Lcom/disney/wdpro/service/model/Avatar;)V", FeatureFlag.ID, "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "media", "Lcom/disney/wdpro/service/model/ProfileAvatar$AvatarMediaInfo;", "getMedia", "()Lcom/disney/wdpro/service/model/ProfileAvatar$AvatarMediaInfo;", "setMedia", "(Lcom/disney/wdpro/service/model/ProfileAvatar$AvatarMediaInfo;)V", "name", "getName", "setName", "AvatarMediaInfo", "Companion", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileAvatar implements Serializable {
    public static final String DEFAULT_AVATAR_GRAY_ID = "16818308";
    public static final String DEFAULT_AVATAR_ID = "15655408";
    private String id;
    private AvatarMediaInfo media;
    private String name;

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final AvatarMediaInfo getMedia() {
        return this.media;
    }

    public final void setMedia(AvatarMediaInfo avatarMediaInfo) {
        this.media = avatarMediaInfo;
    }

    public ProfileAvatar() {
    }

    public ProfileAvatar(Avatar avatar) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        this.id = avatar.getId();
        this.name = avatar.getName();
        AvatarMediaInfo avatarMediaInfo = new AvatarMediaInfo();
        avatarMediaInfo.setAvatarMobileSquare(avatar.getImageAvatar());
        avatarMediaInfo.setCharacterTransparent(avatar.getImageOverlay());
        avatarMediaInfo.setCharacterBannerMobile(avatar.getImageCharacterBanner());
        avatarMediaInfo.setCharacterExtraSmall(avatar.getImageCharacterExtraSmall());
        avatarMediaInfo.setCharacterCircle(avatar.getImageCharacterCircle());
        avatarMediaInfo.setAvatarPopCircle(avatar.getImageAvatarPopCircle());
        this.media = avatarMediaInfo;
    }

    /* JADX INFO: compiled from: ProfileAvatar.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileAvatar$AvatarMediaInfo;", "Ljava/io/Serializable;", "()V", "avatarMobileSquare", "", "getAvatarMobileSquare", "()Ljava/lang/String;", "setAvatarMobileSquare", "(Ljava/lang/String;)V", "avatarPopCircle", "getAvatarPopCircle", "setAvatarPopCircle", "characterBannerMobile", "getCharacterBannerMobile", "setCharacterBannerMobile", "characterCircle", "getCharacterCircle", "setCharacterCircle", "characterExtraSmall", "getCharacterExtraSmall", "setCharacterExtraSmall", "characterTransparent", "getCharacterTransparent", "setCharacterTransparent", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class AvatarMediaInfo implements Serializable {
        private String avatarMobileSquare;
        private String avatarPopCircle;
        private String characterBannerMobile;
        private String characterCircle;
        private String characterExtraSmall;
        private String characterTransparent;

        public final String getAvatarMobileSquare() {
            return this.avatarMobileSquare;
        }

        public final void setAvatarMobileSquare(String str) {
            this.avatarMobileSquare = str;
        }

        public final String getCharacterTransparent() {
            return this.characterTransparent;
        }

        public final void setCharacterTransparent(String str) {
            this.characterTransparent = str;
        }

        public final String getCharacterBannerMobile() {
            return this.characterBannerMobile;
        }

        public final void setCharacterBannerMobile(String str) {
            this.characterBannerMobile = str;
        }

        public final String getCharacterExtraSmall() {
            return this.characterExtraSmall;
        }

        public final void setCharacterExtraSmall(String str) {
            this.characterExtraSmall = str;
        }

        public final String getCharacterCircle() {
            return this.characterCircle;
        }

        public final void setCharacterCircle(String str) {
            this.characterCircle = str;
        }

        public final String getAvatarPopCircle() {
            return this.avatarPopCircle;
        }

        public final void setAvatarPopCircle(String str) {
            this.avatarPopCircle = str;
        }
    }
}
