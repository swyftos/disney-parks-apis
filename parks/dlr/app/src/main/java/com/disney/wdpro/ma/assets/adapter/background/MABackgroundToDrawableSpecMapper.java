package com.disney.wdpro.ma.assets.adapter.background;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAColorDrawableSpec;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableSpec;
import com.google.ar.core.ImageMetadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\u000f\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/background/MABackgroundToDrawableSpecMapper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "map", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "backgroundDocument", "Lcom/disney/wdpro/ma/assets/adapter/background/MABackgroundDocument;", "defaultMonoBackgroundColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getMonoColorSpec", "colorString", "", "getGradientSpec", "backgroundColors", "", "getFallbackColorSpec", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nMABackgroundToDrawableSpecMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MABackgroundToDrawableSpecMapper.kt\ncom/disney/wdpro/ma/assets/adapter/background/MABackgroundToDrawableSpecMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1563#2:74\n1634#2,3:75\n1563#2:79\n1634#2,3:80\n1#3:78\n*S KotlinDebug\n*F\n+ 1 MABackgroundToDrawableSpecMapper.kt\ncom/disney/wdpro/ma/assets/adapter/background/MABackgroundToDrawableSpecMapper\n*L\n61#1:74\n61#1:75,3\n64#1:79\n64#1:80,3\n*E\n"})
public final class MABackgroundToDrawableSpecMapper {

    @NotNull
    private final Context context;

    @Inject
    public MABackgroundToDrawableSpecMapper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final MADrawableSpec getFallbackColorSpec(MAColorType defaultMonoBackgroundColor) {
        return new MAColorDrawableSpec(((Number) ResultKt.successOr(defaultMonoBackgroundColor.toColorInt(this.context), -1)).intValue());
    }

    private final MADrawableSpec getGradientSpec(List<String> backgroundColors, MABackgroundDocument backgroundDocument) {
        List<String> locations;
        List<String> list = backgroundColors;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new MAColorType.MAHexColor((String) it.next()));
        }
        ArrayList arrayList2 = null;
        if (backgroundDocument != null && (locations = backgroundDocument.getLocations()) != null) {
            if (locations.size() != arrayList.size()) {
                locations = null;
            }
            if (locations != null) {
                List<String> list2 = locations;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Float.valueOf(Float.parseFloat((String) it2.next())));
                }
            }
        }
        return new MAGradientDrawableSpec((MAGradientDrawableSpec.GradientType) null, (GradientDrawable.Orientation) null, arrayList, arrayList2, 3, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final MADrawableSpec getMonoColorSpec(String colorString, MAColorType defaultMonoBackgroundColor) throws NoWhenBranchMatchedException {
        Result.Success colorInt = new MAColorType.MAHexColor(colorString).toColorInt(this.context);
        if (colorInt instanceof Result.Success) {
            return new MAColorDrawableSpec(((Number) colorInt.getData()).intValue());
        }
        if (colorInt instanceof Result.Failure) {
            return getFallbackColorSpec(defaultMonoBackgroundColor);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ MADrawableSpec map$default(MABackgroundToDrawableSpecMapper mABackgroundToDrawableSpecMapper, MABackgroundDocument mABackgroundDocument, MAColorType mAColorType, int i, Object obj) {
        if ((i & 2) != 0) {
            mAColorType = new MAColorType.MAIntColor(-1);
        }
        return mABackgroundToDrawableSpecMapper.map(mABackgroundDocument, mAColorType);
    }

    @NotNull
    public final MADrawableSpec map(@Nullable MABackgroundDocument backgroundDocument, @NotNull MAColorType defaultMonoBackgroundColor) {
        Intrinsics.checkNotNullParameter(defaultMonoBackgroundColor, "defaultMonoBackgroundColor");
        List<String> colors = backgroundDocument != null ? backgroundDocument.getColors() : null;
        List<String> list = colors;
        if (list == null || list.isEmpty()) {
            return getFallbackColorSpec(defaultMonoBackgroundColor);
        }
        if (colors.size() > 1) {
            return getGradientSpec(colors, backgroundDocument);
        }
        return colors.size() == 1 ? getMonoColorSpec((String) CollectionsKt.first(colors), defaultMonoBackgroundColor) : getFallbackColorSpec(defaultMonoBackgroundColor);
    }
}
