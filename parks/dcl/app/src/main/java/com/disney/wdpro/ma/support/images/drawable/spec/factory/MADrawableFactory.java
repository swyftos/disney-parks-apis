package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.graphics.drawable.Drawable;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;

/* JADX INFO: compiled from: MADrawableFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\n\b\u0000\u0010\u0001 \u0000*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactory;", "S", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Landroid/graphics/drawable/Drawable;", "drawableSpec", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;)Landroid/graphics/drawable/Drawable;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MADrawableFactory<S extends MADrawableSpec> {
    Drawable create(S drawableSpec);
}
