package com.disney.wdpro.ma.support.images.views.scaling;

import android.graphics.drawable.Drawable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001:\u0001\u000bJ(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalImageSizeScalingStrategy;", MMEConstants.EMPTY, "calculateSize", MMEConstants.EMPTY, "drawable", "Landroid/graphics/drawable/Drawable;", "measureWidth", MMEConstants.EMPTY, "measureHeight", "resultingSize", "Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalImageSizeScalingStrategy$MASize;", "MASize", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public interface MAProportionalImageSizeScalingStrategy {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalImageSizeScalingStrategy$MASize;", MMEConstants.EMPTY, "height", MMEConstants.EMPTY, "width", "<init>", "(II)V", "getHeight", "()I", "setHeight", "(I)V", "getWidth", "setWidth", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", "toString", MMEConstants.EMPTY, "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MASize {
        private int height;
        private int width;

        /* JADX WARN: Illegal instructions before constructor call */
        public MASize() {
            int i = 0;
            this(i, i, 3, null);
        }

        public static /* synthetic */ MASize copy$default(MASize mASize, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = mASize.height;
            }
            if ((i3 & 2) != 0) {
                i2 = mASize.width;
            }
            return mASize.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        public final MASize copy(int height, int width) {
            return new MASize(height, width);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MASize)) {
                return false;
            }
            MASize mASize = (MASize) other;
            return this.height == mASize.height && this.width == mASize.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            return (Integer.hashCode(this.height) * 31) + Integer.hashCode(this.width);
        }

        public final void setHeight(int i) {
            this.height = i;
        }

        public final void setWidth(int i) {
            this.width = i;
        }

        public String toString() {
            return "MASize(height=" + this.height + ", width=" + this.width + ")";
        }

        public MASize(int i, int i2) {
            this.height = i;
            this.width = i2;
        }

        public /* synthetic */ MASize(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
        }
    }

    void calculateSize(Drawable drawable, int measureWidth, int measureHeight, MASize resultingSize);
}
