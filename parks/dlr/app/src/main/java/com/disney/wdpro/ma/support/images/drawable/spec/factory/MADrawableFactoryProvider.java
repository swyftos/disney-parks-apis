package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.images.drawable.spec.MADrawableSpecMissingBindingException;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\u0010\u0007\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR*\u0010\u0010\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "Ljava/lang/Class;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactory;", "map", "<init>", "(Lcom/disney/wdpro/analytics/o;Ljava/util/Map;)V", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "drawableSpec", "Landroid/graphics/drawable/Drawable;", "create", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;)Landroid/graphics/drawable/Drawable;", "Lcom/disney/wdpro/analytics/o;", "drawableFactoriesMap", "Ljava/util/Map;", "ma-images_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADrawableFactoryProvider {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final Map<Class<?>, MADrawableFactory<MADrawableSpec>> drawableFactoriesMap;

    @Inject
    public MADrawableFactoryProvider(@NotNull o oVar, @NotNull Map<Class<?>, MADrawableFactory<?>> map) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        this.crashHelper = oVar;
        this.drawableFactoriesMap = TypeIntrinsics.asMutableMap(map);
    }

    @Nullable
    public final Drawable create(@NotNull MADrawableSpec drawableSpec) {
        Intrinsics.checkNotNullParameter(drawableSpec, "drawableSpec");
        MADrawableFactory<MADrawableSpec> mADrawableFactory = this.drawableFactoriesMap.get(drawableSpec.getClass());
        if (mADrawableFactory == null) {
            this.crashHelper.recordHandledException(new MADrawableSpecMissingBindingException("Missing binding: " + drawableSpec.getClass().getName()));
        }
        if (mADrawableFactory != null) {
            return mADrawableFactory.create(drawableSpec);
        }
        return null;
    }
}
