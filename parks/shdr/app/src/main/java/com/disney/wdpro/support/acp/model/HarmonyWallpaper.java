package com.disney.wdpro.support.acp.model;

import androidx.core.app.NotificationCompat;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyWallpaper;", "Ljava/io/Serializable;", "<init>", "()V", UIProperty.backgroundImage, "", "getBackgroundImage", "()Ljava/lang/String;", "setBackgroundImage", "(Ljava/lang/String;)V", "backgroundColor", "getBackgroundColor", NotificationCompat.CATEGORY_REMINDER, "getReminder", "reminderJumpContent", "getReminderJumpContent", "setReminderJumpContent", "reminderJumpLink", "getReminderJumpLink", "setReminderJumpLink", "jumpableReminder", "getJumpableReminder", "setJumpableReminder", "wallpaperThumbImage", "Lcom/disney/wdpro/support/acp/model/HarmonyWallpaper$ThumbImage;", "getWallpaperThumbImage", "()Lcom/disney/wdpro/support/acp/model/HarmonyWallpaper$ThumbImage;", "ThumbImage", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyWallpaper implements Serializable {

    @SerializedName("thumbImage")
    private final ThumbImage wallpaperThumbImage;
    private String backgroundImage = "";
    private final String backgroundColor = "";
    private final String reminder = "";
    private String reminderJumpContent = "";
    private String reminderJumpLink = "";
    private String jumpableReminder = "";

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyWallpaper$ThumbImage;", "Ljava/io/Serializable;", "imageUrl", "", "<init>", "(Ljava/lang/String;)V", "getImageUrl", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ThumbImage implements Serializable {

        @SerializedName("androidPlatform")
        private final String imageUrl;

        public ThumbImage(String str) {
            this.imageUrl = str;
        }

        public static /* synthetic */ ThumbImage copy$default(ThumbImage thumbImage, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = thumbImage.imageUrl;
            }
            return thumbImage.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final ThumbImage copy(String imageUrl) {
            return new ThumbImage(imageUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThumbImage) && Intrinsics.areEqual(this.imageUrl, ((ThumbImage) other).imageUrl);
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public int hashCode() {
            String str = this.imageUrl;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ThumbImage(imageUrl=" + this.imageUrl + ")";
        }
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getJumpableReminder() {
        return this.jumpableReminder;
    }

    public final String getReminder() {
        return this.reminder;
    }

    public final String getReminderJumpContent() {
        return this.reminderJumpContent;
    }

    public final String getReminderJumpLink() {
        return this.reminderJumpLink;
    }

    public final ThumbImage getWallpaperThumbImage() {
        return this.wallpaperThumbImage;
    }

    public final void setBackgroundImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backgroundImage = str;
    }

    public final void setJumpableReminder(String str) {
        this.jumpableReminder = str;
    }

    public final void setReminderJumpContent(String str) {
        this.reminderJumpContent = str;
    }

    public final void setReminderJumpLink(String str) {
        this.reminderJumpLink = str;
    }
}
