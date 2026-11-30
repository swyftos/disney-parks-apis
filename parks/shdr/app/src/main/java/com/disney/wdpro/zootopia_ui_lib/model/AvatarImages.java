package com.disney.wdpro.zootopia_ui_lib.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/AvatarImages;", "Ljava/io/Serializable;", "imgAvatar", "", "imgBust", "imgBody", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImgAvatar", "()Ljava/lang/String;", "setImgAvatar", "(Ljava/lang/String;)V", "getImgBust", "setImgBust", "getImgBody", "setImgBody", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AvatarImages implements Serializable {
    private String imgAvatar;
    private String imgBody;
    private String imgBust;

    public AvatarImages() {
        this(null, null, null, 7, null);
    }

    public AvatarImages(String str, String str2, String str3) {
        this.imgAvatar = str;
        this.imgBust = str2;
        this.imgBody = str3;
    }

    public /* synthetic */ AvatarImages(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ AvatarImages copy$default(AvatarImages avatarImages, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = avatarImages.imgAvatar;
        }
        if ((i & 2) != 0) {
            str2 = avatarImages.imgBust;
        }
        if ((i & 4) != 0) {
            str3 = avatarImages.imgBody;
        }
        return avatarImages.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImgAvatar() {
        return this.imgAvatar;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImgBust() {
        return this.imgBust;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImgBody() {
        return this.imgBody;
    }

    public final AvatarImages copy(String imgAvatar, String imgBust, String imgBody) {
        return new AvatarImages(imgAvatar, imgBust, imgBody);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvatarImages)) {
            return false;
        }
        AvatarImages avatarImages = (AvatarImages) other;
        return Intrinsics.areEqual(this.imgAvatar, avatarImages.imgAvatar) && Intrinsics.areEqual(this.imgBust, avatarImages.imgBust) && Intrinsics.areEqual(this.imgBody, avatarImages.imgBody);
    }

    public final String getImgAvatar() {
        return this.imgAvatar;
    }

    public final String getImgBody() {
        return this.imgBody;
    }

    public final String getImgBust() {
        return this.imgBust;
    }

    public int hashCode() {
        String str = this.imgAvatar;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imgBust;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imgBody;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setImgAvatar(String str) {
        this.imgAvatar = str;
    }

    public final void setImgBody(String str) {
        this.imgBody = str;
    }

    public final void setImgBust(String str) {
        this.imgBust = str;
    }

    public String toString() {
        return "AvatarImages(imgAvatar=" + this.imgAvatar + ", imgBust=" + this.imgBust + ", imgBody=" + this.imgBody + ")";
    }
}
