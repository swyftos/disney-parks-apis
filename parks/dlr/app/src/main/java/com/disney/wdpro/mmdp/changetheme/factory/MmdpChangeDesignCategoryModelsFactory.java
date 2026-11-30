package com.disney.wdpro.mmdp.changetheme.factory;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.mmdp.changetheme.di.MmdpChangeDesignModule;
import com.disney.wdpro.mmdp.changetheme.di.MmdpOverrideIsActive;
import com.disney.wdpro.mmdp.changetheme.model.ThemeCardModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassThemeCategory;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/factory/MmdpChangeDesignCategoryModelsFactory;", "", "Landroid/graphics/drawable/Drawable;", "placeholderDrawable", "", "overrideIsActiveFlag", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "coroutineDispatchers", "<init>", "(Landroid/graphics/drawable/Drawable;ZLcom/disney/wdpro/ma/coroutines/MADispatchers;)V", "", "themeName", "isSelected", "", "currentDesignIndex", "totalDesigns", "designContentDescriptionHandler", "(Ljava/lang/String;ZII)Ljava/lang/String;", "", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassThemeCategory;", "themeCategoryList", "initialDesignId", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "", "selectedDesignUpdateTask", "Lcom/disney/wdpro/commons/adapter/g;", "transformPassDesignCategories$mmdp_lib_release", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transformPassDesignCategories", "Landroid/graphics/drawable/Drawable;", "Z", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpChangeDesignCategoryModelsFactory {

    @NotNull
    private final MADispatchers coroutineDispatchers;
    private final boolean overrideIsActiveFlag;

    @NotNull
    private final Drawable placeholderDrawable;

    @Inject
    public MmdpChangeDesignCategoryModelsFactory(@Named(MmdpChangeDesignModule.PASS_DESIGN_PLACEHOLDER_DRAWABLE) @NotNull Drawable drawable, @MmdpOverrideIsActive boolean z, @NotNull MADispatchers mADispatchers) {
        Intrinsics.checkNotNullParameter(drawable, "placeholderDrawable");
        Intrinsics.checkNotNullParameter(mADispatchers, "coroutineDispatchers");
        this.placeholderDrawable = drawable;
        this.overrideIsActiveFlag = z;
        this.coroutineDispatchers = mADispatchers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String designContentDescriptionHandler(String themeName, boolean isSelected, int currentDesignIndex, int totalDesigns) {
        if (isSelected) {
            return themeName + " , Checked, " + currentDesignIndex + " of " + totalDesigns;
        }
        return themeName + " , Unchecked, " + currentDesignIndex + " of " + totalDesigns;
    }

    @Nullable
    public final Object transformPassDesignCategories$mmdp_lib_release(@NotNull List<MmdpPassThemeCategory> list, @Nullable String str, @NotNull Function1<? super ThemeCardModel, Unit> function1, @NotNull Continuation<? super List<? extends g>> continuation) {
        return i.g(this.coroutineDispatchers.getDefaultDispatcher(), new MmdpChangeDesignCategoryModelsFactory$transformPassDesignCategories$2(list, this, str, function1, null), continuation);
    }
}
