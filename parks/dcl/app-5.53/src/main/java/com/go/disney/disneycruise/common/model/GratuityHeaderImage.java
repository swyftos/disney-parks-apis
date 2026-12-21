package com.go.disney.disneycruise.common.model;

import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GratuityHeaderImageViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bq\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0005\u0012\b\b\u0003\u0010\t\u001a\u00020\u0005\u0012\b\b\u0003\u0010\n\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010!R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001e\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010!R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010!R\"\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001e\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010!R\"\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010!R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001a\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010\u001dR$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u001a\u0004\b.\u0010\u0013\"\u0004\b/\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00100\u001a\u0004\b\u000f\u00101¨\u00062"}, d2 = {"Lcom/go/disney/disneycruise/common/model/GratuityHeaderImage;", "Lcom/go/disney/disneycruise/common/model/GratuityHeaderImageViewState;", "Ljava/io/Serializable;", "", "imageUrl", "", "imageCornerRadius", "startMargin", "endMargin", "topMargin", "bottomMargin", "imageElevation", "imageRatio", "contentDescription", "", "isAccessibilityFocused", "<init>", "(Ljava/lang/String;IIIIIILjava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImageUrl", "setImageUrl", "(Ljava/lang/String;)V", "I", "getImageCornerRadius", "setImageCornerRadius", "(I)V", "getStartMargin", "setStartMargin", "getEndMargin", "setEndMargin", "getTopMargin", "setTopMargin", "getBottomMargin", "setBottomMargin", "getImageElevation", "setImageElevation", "getImageRatio", "setImageRatio", "getContentDescription", "setContentDescription", "Z", "()Z", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GratuityHeaderImage extends GratuityHeaderImageViewState implements Serializable {
    private int bottomMargin;
    private String contentDescription;
    private int endMargin;
    private int imageCornerRadius;
    private int imageElevation;
    private String imageRatio;
    private String imageUrl;
    private final boolean isAccessibilityFocused;
    private int startMargin;
    private int topMargin;

    public GratuityHeaderImage() {
        this(null, 0, 0, 0, 0, 0, 0, null, null, false, 1023, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GratuityHeaderImage)) {
            return false;
        }
        GratuityHeaderImage gratuityHeaderImage = (GratuityHeaderImage) other;
        return Intrinsics.areEqual(this.imageUrl, gratuityHeaderImage.imageUrl) && this.imageCornerRadius == gratuityHeaderImage.imageCornerRadius && this.startMargin == gratuityHeaderImage.startMargin && this.endMargin == gratuityHeaderImage.endMargin && this.topMargin == gratuityHeaderImage.topMargin && this.bottomMargin == gratuityHeaderImage.bottomMargin && this.imageElevation == gratuityHeaderImage.imageElevation && Intrinsics.areEqual(this.imageRatio, gratuityHeaderImage.imageRatio) && Intrinsics.areEqual(this.contentDescription, gratuityHeaderImage.contentDescription) && this.isAccessibilityFocused == gratuityHeaderImage.isAccessibilityFocused;
    }

    public int hashCode() {
        String str = this.imageUrl;
        int iHashCode = (((((((((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.imageCornerRadius)) * 31) + Integer.hashCode(this.startMargin)) * 31) + Integer.hashCode(this.endMargin)) * 31) + Integer.hashCode(this.topMargin)) * 31) + Integer.hashCode(this.bottomMargin)) * 31) + Integer.hashCode(this.imageElevation)) * 31;
        String str2 = this.imageRatio;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentDescription;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.isAccessibilityFocused);
    }

    public String toString() {
        return "GratuityHeaderImage(imageUrl=" + this.imageUrl + ", imageCornerRadius=" + this.imageCornerRadius + ", startMargin=" + this.startMargin + ", endMargin=" + this.endMargin + ", topMargin=" + this.topMargin + ", bottomMargin=" + this.bottomMargin + ", imageElevation=" + this.imageElevation + ", imageRatio=" + this.imageRatio + ", contentDescription=" + this.contentDescription + ", isAccessibilityFocused=" + this.isAccessibilityFocused + ')';
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getImageCornerRadius() {
        return this.imageCornerRadius;
    }

    public /* synthetic */ GratuityHeaderImage(String str, int i, int i2, int i3, int i4, int i5, int i6, String str2, String str3, boolean z, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? R$dimen.gratuity_half_stack_header_image_corner_radius : i, (i7 & 4) != 0 ? R.dimen.zero_dimen : i2, (i7 & 8) != 0 ? R.dimen.zero_dimen : i3, (i7 & 16) != 0 ? R.dimen.zero_dimen : i4, (i7 & 32) != 0 ? R.dimen.zero_dimen : i5, (i7 & 64) != 0 ? R$dimen.gratuity_half_stack_header_image_elevation : i6, (i7 & 128) != 0 ? null : str2, (i7 & 256) != 0 ? null : str3, (i7 & 512) != 0 ? false : z);
    }

    public final int getStartMargin() {
        return this.startMargin;
    }

    public final int getEndMargin() {
        return this.endMargin;
    }

    public final int getTopMargin() {
        return this.topMargin;
    }

    public final int getBottomMargin() {
        return this.bottomMargin;
    }

    public final int getImageElevation() {
        return this.imageElevation;
    }

    public final String getImageRatio() {
        return this.imageRatio;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* JADX INFO: renamed from: isAccessibilityFocused, reason: from getter */
    public final boolean getIsAccessibilityFocused() {
        return this.isAccessibilityFocused;
    }

    public GratuityHeaderImage(String str, int i, int i2, int i3, int i4, int i5, int i6, String str2, String str3, boolean z) {
        super(null);
        this.imageUrl = str;
        this.imageCornerRadius = i;
        this.startMargin = i2;
        this.endMargin = i3;
        this.topMargin = i4;
        this.bottomMargin = i5;
        this.imageElevation = i6;
        this.imageRatio = str2;
        this.contentDescription = str3;
        this.isAccessibilityFocused = z;
    }
}
