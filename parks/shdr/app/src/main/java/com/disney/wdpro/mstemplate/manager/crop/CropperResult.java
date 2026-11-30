package com.disney.wdpro.mstemplate.manager.crop;

import com.meicam.sdk.NvsPointD;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/CropperResult;", "", "leftTop", "Lcom/meicam/sdk/NvsPointD;", "leftBottom", "rightBottom", "rightTop", "<init>", "(Lcom/meicam/sdk/NvsPointD;Lcom/meicam/sdk/NvsPointD;Lcom/meicam/sdk/NvsPointD;Lcom/meicam/sdk/NvsPointD;)V", "getLeftTop", "()Lcom/meicam/sdk/NvsPointD;", "getLeftBottom", "getRightBottom", "getRightTop", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CropperResult {
    private final NvsPointD leftBottom;
    private final NvsPointD leftTop;
    private final NvsPointD rightBottom;
    private final NvsPointD rightTop;

    public CropperResult(NvsPointD leftTop, NvsPointD leftBottom, NvsPointD rightBottom, NvsPointD rightTop) {
        Intrinsics.checkNotNullParameter(leftTop, "leftTop");
        Intrinsics.checkNotNullParameter(leftBottom, "leftBottom");
        Intrinsics.checkNotNullParameter(rightBottom, "rightBottom");
        Intrinsics.checkNotNullParameter(rightTop, "rightTop");
        this.leftTop = leftTop;
        this.leftBottom = leftBottom;
        this.rightBottom = rightBottom;
        this.rightTop = rightTop;
    }

    public final NvsPointD getLeftBottom() {
        return this.leftBottom;
    }

    public final NvsPointD getLeftTop() {
        return this.leftTop;
    }

    public final NvsPointD getRightBottom() {
        return this.rightBottom;
    }

    public final NvsPointD getRightTop() {
        return this.rightTop;
    }
}
