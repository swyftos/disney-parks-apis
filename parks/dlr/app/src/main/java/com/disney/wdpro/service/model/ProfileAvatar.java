package com.disney.wdpro.service.model;

import com.disney.wdpro.service.business.APIConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B\t\b\u0010¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileAvatar;", "Ljava/io/Serializable;", "<init>", "()V", "avatar", "Lcom/disney/wdpro/service/model/Avatar;", "(Lcom/disney/wdpro/service/model/Avatar;)V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", APIConstants.JsonKeys.NAME, "getName", "setName", "media", "Lcom/disney/wdpro/service/model/ProfileAvatar$AvatarMediaInfo;", "getMedia", "()Lcom/disney/wdpro/service/model/ProfileAvatar$AvatarMediaInfo;", "setMedia", "(Lcom/disney/wdpro/service/model/ProfileAvatar$AvatarMediaInfo;)V", "AvatarMediaInfo", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileAvatar implements Serializable {

    @NotNull
    public static final String DEFAULT_AVATAR_GRAY_ID = "16818308";

    @NotNull
    public static final String DEFAULT_AVATAR_ID = "15655408";

    @Nullable
    private String id;

    @Nullable
    private AvatarMediaInfo media;

    @Nullable
    private String name;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileAvatar$AvatarMediaInfo;", "Ljava/io/Serializable;", "<init>", "()V", "avatarMobileSquare", "", "getAvatarMobileSquare", "()Ljava/lang/String;", "setAvatarMobileSquare", "(Ljava/lang/String;)V", "characterTransparent", "getCharacterTransparent", "setCharacterTransparent", "characterBannerMobile", "getCharacterBannerMobile", "setCharacterBannerMobile", "characterExtraSmall", "getCharacterExtraSmall", "setCharacterExtraSmall", "characterCircle", "getCharacterCircle", "setCharacterCircle", "avatarPopCircle", "getAvatarPopCircle", "setAvatarPopCircle", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AvatarMediaInfo implements Serializable {

        @Nullable
        private String avatarMobileSquare;

        @Nullable
        private String avatarPopCircle;

        @Nullable
        private String characterBannerMobile;

        @Nullable
        private String characterCircle;

        @Nullable
        private String characterExtraSmall;

        @Nullable
        private String characterTransparent;

        @Nullable
        public final String getAvatarMobileSquare() {
            return this.avatarMobileSquare;
        }

        @Nullable
        public final String getAvatarPopCircle() {
            return this.avatarPopCircle;
        }

        @Nullable
        public final String getCharacterBannerMobile() {
            return this.characterBannerMobile;
        }

        @Nullable
        public final String getCharacterCircle() {
            return this.characterCircle;
        }

        @Nullable
        public final String getCharacterExtraSmall() {
            return this.characterExtraSmall;
        }

        @Nullable
        public final String getCharacterTransparent() {
            return this.characterTransparent;
        }

        public final void setAvatarMobileSquare(@Nullable String str) {
            this.avatarMobileSquare = str;
        }

        public final void setAvatarPopCircle(@Nullable String str) {
            this.avatarPopCircle = str;
        }

        public final void setCharacterBannerMobile(@Nullable String str) {
            this.characterBannerMobile = str;
        }

        public final void setCharacterCircle(@Nullable String str) {
            this.characterCircle = str;
        }

        public final void setCharacterExtraSmall(@Nullable String str) {
            this.characterExtraSmall = str;
        }

        public final void setCharacterTransparent(@Nullable String str) {
            this.characterTransparent = str;
        }
    }

    public ProfileAvatar() {
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final AvatarMediaInfo getMedia() {
        return this.media;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setMedia(@Nullable AvatarMediaInfo avatarMediaInfo) {
        this.media = avatarMediaInfo;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public ProfileAvatar(@NotNull Avatar avatar) {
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
}
