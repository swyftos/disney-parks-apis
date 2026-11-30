package com.disney.wdpro.mmdp.changetheme.factory;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpChangeDesignCategoryModelsFactory_Factory implements e<MmdpChangeDesignCategoryModelsFactory> {
    private final j<MADispatchers> coroutineDispatchersProvider;
    private final j<Boolean> overrideIsActiveFlagProvider;
    private final j<Drawable> placeholderDrawableProvider;

    private MmdpChangeDesignCategoryModelsFactory_Factory(j<Drawable> jVar, j<Boolean> jVar2, j<MADispatchers> jVar3) {
        this.placeholderDrawableProvider = jVar;
        this.overrideIsActiveFlagProvider = jVar2;
        this.coroutineDispatchersProvider = jVar3;
    }

    public static MmdpChangeDesignCategoryModelsFactory_Factory create(j<Drawable> jVar, j<Boolean> jVar2, j<MADispatchers> jVar3) {
        return new MmdpChangeDesignCategoryModelsFactory_Factory(jVar, jVar2, jVar3);
    }

    public static MmdpChangeDesignCategoryModelsFactory newInstance(Drawable drawable, boolean z, MADispatchers mADispatchers) {
        return new MmdpChangeDesignCategoryModelsFactory(drawable, z, mADispatchers);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpChangeDesignCategoryModelsFactory m34get() {
        return newInstance((Drawable) this.placeholderDrawableProvider.get(), ((Boolean) this.overrideIsActiveFlagProvider.get()).booleanValue(), (MADispatchers) this.coroutineDispatchersProvider.get());
    }
}
