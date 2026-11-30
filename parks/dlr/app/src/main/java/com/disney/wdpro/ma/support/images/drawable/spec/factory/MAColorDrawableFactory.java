package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAColorDrawableFactory;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactory;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAColorDrawableSpec;", "<init>", "()V", "create", "Landroid/graphics/drawable/Drawable;", "drawableSpec", "ma-images_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAColorDrawableFactory implements MADrawableFactory<MAColorDrawableSpec> {
    @Inject
    public MAColorDrawableFactory() {
    }

    @Override // com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory
    @NotNull
    public Drawable create(@NotNull MAColorDrawableSpec drawableSpec) {
        Intrinsics.checkNotNullParameter(drawableSpec, "drawableSpec");
        return new ColorDrawable(drawableSpec.getColor());
    }
}
