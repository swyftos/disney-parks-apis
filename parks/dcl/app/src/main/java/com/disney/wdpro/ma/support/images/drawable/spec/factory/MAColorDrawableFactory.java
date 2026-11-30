package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAColorDrawableFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0007¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAColorDrawableFactory;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactory;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAColorDrawableSpec;", "()V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Landroid/graphics/drawable/Drawable;", "drawableSpec", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAColorDrawableFactory implements MADrawableFactory<MAColorDrawableSpec> {
    @Inject
    public MAColorDrawableFactory() {
    }

    @Override // com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory
    public Drawable create(MAColorDrawableSpec drawableSpec) {
        Intrinsics.checkNotNullParameter(drawableSpec, "drawableSpec");
        return new ColorDrawable(drawableSpec.getColor());
    }
}
