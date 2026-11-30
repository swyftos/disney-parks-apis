package com.disney.wdpro.sag.scanner.decoder;

import android.graphics.Bitmap;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.zxing.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\f\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/sag/scanner/decoder/PlanarYUVLuminanceSource;", "Lcom/google/zxing/j;", "", "yuvData", "", "dataWidth", "dataHeight", "left", "top", "width", "height", "", "reverseHorizontal", "<init>", "([BIIIIIIZ)V", "", "(II)V", "y", "row", "getRow", "(I[B)[B", "getMatrix", "()[B", "isCropSupported", "()Z", "Landroid/graphics/Bitmap;", "renderCroppedGreyscaleBitmap", "()Landroid/graphics/Bitmap;", "[B", "I", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlanarYUVLuminanceSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlanarYUVLuminanceSource.kt\ncom/disney/wdpro/sag/scanner/decoder/PlanarYUVLuminanceSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class PlanarYUVLuminanceSource extends j {
    public static final int $stable = 8;
    private final int dataHeight;
    private final int dataWidth;
    private final int left;
    private final int top;

    @NotNull
    private final byte[] yuvData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlanarYUVLuminanceSource(@NotNull byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        Intrinsics.checkNotNullParameter(bArr, "yuvData");
        this.yuvData = bArr;
        this.dataWidth = i;
        this.dataHeight = i2;
        this.left = i3;
        this.top = i4;
        if (i3 + i5 <= i) {
            int i7 = i4 + i6;
        }
        if (z) {
            reverseHorizontal(i5, i6);
        }
    }

    private final void reverseHorizontal(int width, int height) {
        byte[] bArr = this.yuvData;
        int i = (this.top * this.dataWidth) + this.left;
        int i2 = 0;
        while (i2 < height) {
            int i3 = (width / 2) + i;
            int i4 = (i + width) - 1;
            int i5 = i;
            while (i5 < i3) {
                byte b = bArr[i5];
                bArr[i5] = bArr[i4];
                bArr[i4] = b;
                i5++;
                i4--;
            }
            i2++;
            i += this.dataWidth;
        }
    }

    @NotNull
    public byte[] getMatrix() {
        if (getWidth() == this.dataWidth && getHeight() == this.dataHeight) {
            return this.yuvData;
        }
        int width = getWidth() * getHeight();
        byte[] bArr = new byte[width];
        int i = (this.top * this.dataWidth) + this.left;
        if (getWidth() == this.dataWidth) {
            System.arraycopy(this.yuvData, i, bArr, 0, width);
            return bArr;
        }
        byte[] bArr2 = this.yuvData;
        int height = getHeight();
        for (int i2 = 0; i2 < height; i2++) {
            System.arraycopy(bArr2, i, bArr, getWidth() * i2, getWidth());
            i += this.dataWidth;
        }
        return bArr;
    }

    @NotNull
    public byte[] getRow(int y, @NotNull byte[] row) {
        Intrinsics.checkNotNullParameter(row, "row");
        if (y < 0 || y >= getHeight()) {
            throw new IllegalArgumentException(("Requested row is outside the image: " + y).toString());
        }
        int width = getWidth();
        if (row.length < width) {
            row = new byte[width];
        }
        System.arraycopy(this.yuvData, ((y + this.top) * this.dataWidth) + this.left, row, 0, width);
        return row;
    }

    public boolean isCropSupported() {
        return true;
    }

    @NotNull
    public final Bitmap renderCroppedGreyscaleBitmap() {
        int[] iArr = new int[getWidth() * getHeight()];
        byte[] bArr = this.yuvData;
        int i = (this.top * this.dataWidth) + this.left;
        int height = getHeight();
        for (int i2 = 0; i2 < height; i2++) {
            int width = getWidth() * i2;
            int width2 = getWidth();
            for (int i3 = 0; i3 < width2; i3++) {
                iArr[width + i3] = (bArr[i + i3] * 65793) | (-16777216);
            }
            i += this.dataWidth;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setPixels(iArr, 0, getWidth(), 0, 0, getWidth(), getHeight());
        return bitmapCreateBitmap;
    }
}
