package com.disney.wdpro.mstemplate.manager.crop;

import com.meicam.sdk.NvsPointD;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/NvCropperOperator;", "", "<init>", "()V", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NvCropperOperator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/NvCropperOperator$Companion;", "", "<init>", "()V", "assetSizeInBox", "Lcom/meicam/sdk/NvsPointD;", "boxSize", "assetAspectRatio", "", "rawCropperRegion", "Lcom/disney/wdpro/mstemplate/manager/crop/CropperResult;", "assetSize", "cropperRatio", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NvsPointD assetSizeInBox(NvsPointD boxSize, double assetAspectRatio) {
            Intrinsics.checkNotNullParameter(boxSize, "boxSize");
            double d = boxSize.x;
            double d2 = boxSize.y;
            return d / d2 > assetAspectRatio ? new NvsPointD(assetAspectRatio * d2, d2) : new NvsPointD(d, d / assetAspectRatio);
        }

        public final CropperResult rawCropperRegion(NvsPointD assetSize, double cropperRatio) {
            Intrinsics.checkNotNullParameter(assetSize, "assetSize");
            NvsPointD nvsPointDAssetSizeInBox = assetSizeInBox(assetSize, cropperRatio);
            double d = nvsPointDAssetSizeInBox.x / assetSize.x;
            double d2 = nvsPointDAssetSizeInBox.y / assetSize.y;
            double d3 = -d;
            NvsPointD nvsPointD = new NvsPointD(d3, d2);
            NvsPointD nvsPointD2 = new NvsPointD(d, d2);
            double d4 = -d2;
            return new CropperResult(nvsPointD, new NvsPointD(d3, d4), new NvsPointD(d, d4), nvsPointD2);
        }
    }
}
