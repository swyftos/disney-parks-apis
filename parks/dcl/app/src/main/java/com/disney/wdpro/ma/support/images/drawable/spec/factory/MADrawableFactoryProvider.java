package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.graphics.drawable.Drawable;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.ma.support.images.drawable.spec.MADrawableSpecMissingBindingException;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: MADrawableFactoryProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "", "Ljava/lang/Class;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactory;", "(Lcom/disney/wdpro/analytics/CrashHelper;Ljava/util/Map;)V", "drawableFactoriesMap", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Landroid/graphics/drawable/Drawable;", "drawableSpec", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MADrawableFactoryProvider {
    private final CrashHelper crashHelper;
    private final Map<Class<?>, MADrawableFactory<MADrawableSpec>> drawableFactoriesMap;

    @Inject
    public MADrawableFactoryProvider(CrashHelper crashHelper, Map<Class<?>, MADrawableFactory<?>> map) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        this.crashHelper = crashHelper;
        this.drawableFactoriesMap = TypeIntrinsics.asMutableMap(map);
    }

    public final Drawable create(MADrawableSpec drawableSpec) {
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
