package com.disney.wdpro.ma.support.images.drawable.spec.di;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAColorDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAPeptasiaDrawableFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0019\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fJ\u0019\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/di/MADrawableSpecModule;", MMEConstants.EMPTY, "<init>", "()V", "provideColorDrawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactory;", "colorDrawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAColorDrawableFactory;", "provideColorDrawableFactory$ma_images_release", "providePeptasiaDrawableFactory", "peptasiaDrawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAPeptasiaDrawableFactory;", "providePeptasiaDrawableFactory$ma_images_release", "provideBackgroundDrawableSpec", "backgroundDrawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableFactory;", "provideBackgroundDrawableSpec$ma_images_release", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MADrawableSpecModule {
    public final MADrawableFactory<?> provideBackgroundDrawableSpec$ma_images_release(MAGradientDrawableFactory backgroundDrawableFactory) {
        Intrinsics.checkNotNullParameter(backgroundDrawableFactory, "backgroundDrawableFactory");
        return backgroundDrawableFactory;
    }

    public final MADrawableFactory<?> provideColorDrawableFactory$ma_images_release(MAColorDrawableFactory colorDrawableFactory) {
        Intrinsics.checkNotNullParameter(colorDrawableFactory, "colorDrawableFactory");
        return colorDrawableFactory;
    }

    public final MADrawableFactory<?> providePeptasiaDrawableFactory$ma_images_release(MAPeptasiaDrawableFactory peptasiaDrawableFactory) {
        Intrinsics.checkNotNullParameter(peptasiaDrawableFactory, "peptasiaDrawableFactory");
        return peptasiaDrawableFactory;
    }
}
