package com.mrousavy.camera.core.extensions;

import android.util.Size;
import androidx.camera.core.resolutionselector.ResolutionFilter;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001a\u0012\u0010\u0007\u001a\u00020\b*\u00020\b2\u0006\u0010\t\u001a\u00020\u0003¨\u0006\n"}, d2 = {"sizeDifference", "", "left", "Landroid/util/Size;", "right", "aspectRatioDifference", "", "forSize", "Landroidx/camera/core/resolutionselector/ResolutionSelector$Builder;", TCEventPropertiesNames.TCP_SIZE, "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ResolutionSelector_forSizeKt {
    private static final int sizeDifference(Size size, Size size2) {
        return Math.abs((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
    }

    private static final float aspectRatioDifference(Size size, Size size2) {
        return Math.abs(Size_aspectRatioKt.getAspectRatio(size) - Size_aspectRatioKt.getAspectRatio(size2));
    }

    @NotNull
    public static final ResolutionSelector.Builder forSize(@NotNull ResolutionSelector.Builder builder, @NotNull final Size size) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(size, TCEventPropertiesNames.TCP_SIZE);
        ResolutionSelector.Builder resolutionFilter = builder.setResolutionFilter(new ResolutionFilter() { // from class: com.mrousavy.camera.core.extensions.ResolutionSelector_forSizeKt$$ExternalSyntheticLambda0
            public final List filter(List list, int i) {
                return ResolutionSelector_forSizeKt.forSize$lambda$2(size, list, i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(resolutionFilter, "setResolutionFilter(...)");
        return resolutionFilter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List forSize$lambda$2(final Size size, List list, int i) {
        Intrinsics.checkNotNullParameter(list, "supportedSizes");
        return CollectionsKt.sortedWith(list, ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.mrousavy.camera.core.extensions.ResolutionSelector_forSizeKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ResolutionSelector_forSizeKt.forSize$lambda$2$lambda$0(size, (Size) obj);
            }
        }, new Function1() { // from class: com.mrousavy.camera.core.extensions.ResolutionSelector_forSizeKt$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return ResolutionSelector_forSizeKt.forSize$lambda$2$lambda$1(size, (Size) obj);
            }
        }}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable forSize$lambda$2$lambda$0(Size size, Size size2) {
        Intrinsics.checkNotNull(size2);
        return Float.valueOf(aspectRatioDifference(size2, size));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable forSize$lambda$2$lambda$1(Size size, Size size2) {
        Intrinsics.checkNotNull(size2);
        return Integer.valueOf(sizeDifference(size2, size));
    }
}
