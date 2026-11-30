package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\n\b\u0000\u0010\u0001 \u0000*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactory;", "S", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "", "create", "Landroid/graphics/drawable/Drawable;", "drawableSpec", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;)Landroid/graphics/drawable/Drawable;", "ma-images_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MADrawableFactory<S extends MADrawableSpec> {
    @NotNull
    Drawable create(@NotNull S drawableSpec);
}
