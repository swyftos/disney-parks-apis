package com.disney.wdpro.ma.support.images.drawable.spec.di;

import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAColorDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAPeptasiaDrawableFactory;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MADrawableSpecModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\b\u0007J\u0019\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000bJ\u0019\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/di/MADrawableSpecModule;", "", "()V", "provideBackgroundDrawableSpec", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactory;", "backgroundDrawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableFactory;", "provideBackgroundDrawableSpec$ma_images_release", "provideColorDrawableFactory", "colorDrawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAColorDrawableFactory;", "provideColorDrawableFactory$ma_images_release", "providePeptasiaDrawableFactory", "peptasiaDrawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAPeptasiaDrawableFactory;", "providePeptasiaDrawableFactory$ma_images_release", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Module
public final class MADrawableSpecModule {
    @Provides
    public final MADrawableFactory<?> provideBackgroundDrawableSpec$ma_images_release(MAGradientDrawableFactory backgroundDrawableFactory) {
        Intrinsics.checkNotNullParameter(backgroundDrawableFactory, "backgroundDrawableFactory");
        return backgroundDrawableFactory;
    }

    @Provides
    public final MADrawableFactory<?> provideColorDrawableFactory$ma_images_release(MAColorDrawableFactory colorDrawableFactory) {
        Intrinsics.checkNotNullParameter(colorDrawableFactory, "colorDrawableFactory");
        return colorDrawableFactory;
    }

    @Provides
    public final MADrawableFactory<?> providePeptasiaDrawableFactory$ma_images_release(MAPeptasiaDrawableFactory peptasiaDrawableFactory) {
        Intrinsics.checkNotNullParameter(peptasiaDrawableFactory, "peptasiaDrawableFactory");
        return peptasiaDrawableFactory;
    }
}
