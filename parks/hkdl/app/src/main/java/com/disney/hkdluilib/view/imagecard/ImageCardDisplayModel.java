package com.disney.hkdluilib.view.imagecard;

import android.graphics.drawable.Drawable;
import com.disney.hkdluilib.R;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/hkdluilib/view/imagecard/ImageCardDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "contentDescriptionValue", "drawable", "Landroid/graphics/drawable/Drawable;", "url", "imageWidth", "", "imageHeight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;II)V", "getId", "()Ljava/lang/String;", "getContentDescriptionValue", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "getUrl", "getImageWidth", "()I", "getImageHeight", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImageCardDisplayModel {
    public static final int $stable = 8;
    private final String contentDescriptionValue;
    private final Drawable drawable;
    private final String id;
    private final int imageHeight;
    private final int imageWidth;
    private final String url;

    public ImageCardDisplayModel() {
        this(null, null, null, null, 0, 0, 63, null);
    }

    public static /* synthetic */ ImageCardDisplayModel copy$default(ImageCardDisplayModel imageCardDisplayModel, String str, String str2, Drawable drawable, String str3, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = imageCardDisplayModel.id;
        }
        if ((i3 & 2) != 0) {
            str2 = imageCardDisplayModel.contentDescriptionValue;
        }
        if ((i3 & 4) != 0) {
            drawable = imageCardDisplayModel.drawable;
        }
        if ((i3 & 8) != 0) {
            str3 = imageCardDisplayModel.url;
        }
        if ((i3 & 16) != 0) {
            i = imageCardDisplayModel.imageWidth;
        }
        if ((i3 & 32) != 0) {
            i2 = imageCardDisplayModel.imageHeight;
        }
        int i4 = i;
        int i5 = i2;
        return imageCardDisplayModel.copy(str, str2, drawable, str3, i4, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Drawable getDrawable() {
        return this.drawable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getImageWidth() {
        return this.imageWidth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getImageHeight() {
        return this.imageHeight;
    }

    public final ImageCardDisplayModel copy(String id, String contentDescriptionValue, Drawable drawable, String url, int imageWidth, int imageHeight) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        return new ImageCardDisplayModel(id, contentDescriptionValue, drawable, url, imageWidth, imageHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageCardDisplayModel)) {
            return false;
        }
        ImageCardDisplayModel imageCardDisplayModel = (ImageCardDisplayModel) other;
        return Intrinsics.areEqual(this.id, imageCardDisplayModel.id) && Intrinsics.areEqual(this.contentDescriptionValue, imageCardDisplayModel.contentDescriptionValue) && Intrinsics.areEqual(this.drawable, imageCardDisplayModel.drawable) && Intrinsics.areEqual(this.url, imageCardDisplayModel.url) && this.imageWidth == imageCardDisplayModel.imageWidth && this.imageHeight == imageCardDisplayModel.imageHeight;
    }

    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    public final Drawable getDrawable() {
        return this.drawable;
    }

    public final String getId() {
        return this.id;
    }

    public final int getImageHeight() {
        return this.imageHeight;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.contentDescriptionValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Drawable drawable = this.drawable;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str2 = this.url;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.imageWidth)) * 31) + Integer.hashCode(this.imageHeight);
    }

    public String toString() {
        return "ImageCardDisplayModel(id=" + this.id + ", contentDescriptionValue=" + this.contentDescriptionValue + ", drawable=" + this.drawable + ", url=" + this.url + ", imageWidth=" + this.imageWidth + ", imageHeight=" + this.imageHeight + ")";
    }

    public ImageCardDisplayModel(String str, String str2, Drawable drawable, String str3, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        this.id = str;
        this.contentDescriptionValue = str2;
        this.drawable = drawable;
        this.url = str3;
        this.imageWidth = i;
        this.imageHeight = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ImageCardDisplayModel(String str, String str2, Drawable drawable, String str3, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : drawable, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? R.dimen.image_card_default_size : i, (i3 & 32) != 0 ? R.dimen.image_card_default_size : i2);
    }
}
