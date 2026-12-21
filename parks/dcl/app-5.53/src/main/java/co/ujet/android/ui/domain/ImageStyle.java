package co.ujet.android.ui.domain;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"Lco/ujet/android/ui/domain/ImageStyle;", "", "height", "", "(Ljava/lang/Integer;)V", "getHeight", "()Ljava/lang/Integer;", "setHeight", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lco/ujet/android/ui/domain/ImageStyle;", "equals", "", "other", "hashCode", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ImageStyle {

    @SerializedName("height")
    private Integer height;

    /* JADX WARN: Illegal instructions before constructor call */
    public ImageStyle() {
        Integer num = null;
        this(num, 1, num);
    }

    public static /* synthetic */ ImageStyle copy$default(ImageStyle imageStyle, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = imageStyle.height;
        }
        return imageStyle.copy(num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    public final ImageStyle copy(Integer height) {
        return new ImageStyle(height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ImageStyle) && Intrinsics.areEqual(this.height, ((ImageStyle) other).height);
    }

    public int hashCode() {
        Integer num = this.height;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        return "ImageStyle(height=" + this.height + ")";
    }

    public ImageStyle(Integer num) {
        this.height = num;
    }

    public /* synthetic */ ImageStyle(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }
}
