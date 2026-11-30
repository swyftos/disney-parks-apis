package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MAGradientDrawableFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableFactory;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactory;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Landroid/graphics/drawable/Drawable;", "drawableSpec", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAGradientDrawableFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAGradientDrawableFactory.kt\ncom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,156:1\n1549#2:157\n1620#2,3:158\n*S KotlinDebug\n*F\n+ 1 MAGradientDrawableFactory.kt\ncom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableFactory\n*L\n48#1:157\n48#1:158,3\n*E\n"})
public final class MAGradientDrawableFactory implements MADrawableFactory<MAGradientDrawableSpec> {
    private final Context context;

    @Inject
    public MAGradientDrawableFactory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory
    public Drawable create(MAGradientDrawableSpec drawableSpec) {
        Intrinsics.checkNotNullParameter(drawableSpec, "drawableSpec");
        List<MAColorType> colors = drawableSpec.getColors();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(colors, 10));
        Iterator<T> it = colors.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Number) ResultKt.successOr(((MAColorType) it.next()).toColorInt(this.context), -1)).intValue()));
        }
        int[] intArray = CollectionsKt.toIntArray(arrayList);
        MAGradientDrawableSpec.GradientType type = drawableSpec.getType();
        GradientDrawable.Orientation orientation = drawableSpec.getOrientation();
        List<Float> positions = drawableSpec.getPositions();
        return new MAGradientDrawable(type, orientation, intArray, positions != null ? CollectionsKt.toFloatArray(positions) : null);
    }
}
