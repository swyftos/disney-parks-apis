package com.disney.hkdlprofile.model;

import com.disney.hkdlprofile.domain.ProfileUseCase;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlprofile/model/HKDLAvatar;", "Ljava/io/Serializable;", ProfileUseCase.CHARACTER_CIRCLE, "", ProfileUseCase.CHARACTER_BANNER_MOBILE, ProfileUseCase.CHARACTER_SMALL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCharacterCircle", "()Ljava/lang/String;", "getCharacterBannerMobile", "getCharacterSmall", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HKDLAvatar implements Serializable {
    private final String characterBannerMobile;
    private final String characterCircle;
    private final String characterSmall;

    public HKDLAvatar() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ HKDLAvatar copy$default(HKDLAvatar hKDLAvatar, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hKDLAvatar.characterCircle;
        }
        if ((i & 2) != 0) {
            str2 = hKDLAvatar.characterBannerMobile;
        }
        if ((i & 4) != 0) {
            str3 = hKDLAvatar.characterSmall;
        }
        return hKDLAvatar.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCharacterCircle() {
        return this.characterCircle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCharacterBannerMobile() {
        return this.characterBannerMobile;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCharacterSmall() {
        return this.characterSmall;
    }

    public final HKDLAvatar copy(String characterCircle, String characterBannerMobile, String characterSmall) {
        Intrinsics.checkNotNullParameter(characterCircle, ProfileUseCase.CHARACTER_CIRCLE);
        Intrinsics.checkNotNullParameter(characterBannerMobile, ProfileUseCase.CHARACTER_BANNER_MOBILE);
        Intrinsics.checkNotNullParameter(characterSmall, ProfileUseCase.CHARACTER_SMALL);
        return new HKDLAvatar(characterCircle, characterBannerMobile, characterSmall);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HKDLAvatar)) {
            return false;
        }
        HKDLAvatar hKDLAvatar = (HKDLAvatar) other;
        return Intrinsics.areEqual(this.characterCircle, hKDLAvatar.characterCircle) && Intrinsics.areEqual(this.characterBannerMobile, hKDLAvatar.characterBannerMobile) && Intrinsics.areEqual(this.characterSmall, hKDLAvatar.characterSmall);
    }

    public final String getCharacterBannerMobile() {
        return this.characterBannerMobile;
    }

    public final String getCharacterCircle() {
        return this.characterCircle;
    }

    public final String getCharacterSmall() {
        return this.characterSmall;
    }

    public int hashCode() {
        return (((this.characterCircle.hashCode() * 31) + this.characterBannerMobile.hashCode()) * 31) + this.characterSmall.hashCode();
    }

    public String toString() {
        return "HKDLAvatar(characterCircle=" + this.characterCircle + ", characterBannerMobile=" + this.characterBannerMobile + ", characterSmall=" + this.characterSmall + ")";
    }

    public HKDLAvatar(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, ProfileUseCase.CHARACTER_CIRCLE);
        Intrinsics.checkNotNullParameter(str2, ProfileUseCase.CHARACTER_BANNER_MOBILE);
        Intrinsics.checkNotNullParameter(str3, ProfileUseCase.CHARACTER_SMALL);
        this.characterCircle = str;
        this.characterBannerMobile = str2;
        this.characterSmall = str3;
    }

    public /* synthetic */ HKDLAvatar(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }
}
