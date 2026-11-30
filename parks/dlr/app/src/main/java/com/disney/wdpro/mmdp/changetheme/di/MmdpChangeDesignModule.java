package com.disney.wdpro.mmdp.changetheme.di;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.coroutines.MAKotlinCoroutinesDispatchers;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.changetheme.adapter.ThemeCategoryListDelegate;
import com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeBottomSheet;
import com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeAnalyticsHelper;
import com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeEnrollAnalyticsHelper;
import com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeManageFlowAnalyticsHelper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.di.scope.ViewScope;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0001¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0012\u001a\u00020\u000f2\b\b\u0001\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010 \u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001dH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010$\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b%\u0010#J\u000f\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/di/MmdpChangeDesignModule;", "", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet;", "changeThemeView", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "flowType", "<init>", "(Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet;Lcom/disney/wdpro/mmdp/common/model/FlowType;)V", "", "provideAnalyticsCallerClass$mmdp_lib_release", "()Ljava/lang/String;", "provideAnalyticsCallerClass", "callerClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/mmdp/changetheme/custom/analytics/MmdpChangeThemeAnalyticsHelper;", "provideAnalyticsHelper$mmdp_lib_release", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)Lcom/disney/wdpro/mmdp/changetheme/custom/analytics/MmdpChangeThemeAnalyticsHelper;", "provideAnalyticsHelper", "Landroid/content/Context;", "context", "Landroidx/recyclerview/widget/LinearLayoutManager;", "provideLinearLayout$mmdp_lib_release", "(Landroid/content/Context;)Landroidx/recyclerview/widget/LinearLayoutManager;", "provideLinearLayout", "Landroid/graphics/drawable/Drawable;", "providePassDesignPlaceholderDrawable$mmdp_lib_release", "(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;", "providePassDesignPlaceholderDrawable", "Lcom/disney/wdpro/commons/adapter/c;", "provideDesignCategoryDelegateAdapter$mmdp_lib_release", "()Lcom/disney/wdpro/commons/adapter/c;", "provideDesignCategoryDelegateAdapter", "", "provideElevationWhenNothingUnder$mmdp_lib_release", "(Landroid/content/Context;)F", "provideElevationWhenNothingUnder", "provideElevationWhenChildUnder$mmdp_lib_release", "provideElevationWhenChildUnder", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "provideMADispatchers$mmdp_lib_release", "()Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "provideMADispatchers", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet;", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpChangeDesignModule {

    @NotNull
    public static final String CHANGE_THEME_ANALYTICS_CALLER = "CHANGE_THEME_ANALYTICS_CALLER";

    @NotNull
    public static final String DELEGATE_ADAPTER_MAP = "CHANGE_THEME_DELEGATE_ADAPTER_MAP";

    @NotNull
    public static final String ELEVATION_WHEN_CHILD_UNDER = "ELEVATION_WHEN_CHILD_UNDER";

    @NotNull
    public static final String ELEVATION_WHEN_NOTHING_UNDER = "ELEVATION_WHEN_NOTHING_BELLOW";

    @NotNull
    public static final String PASS_DESIGN_PLACEHOLDER_DRAWABLE = "PASS_DESIGN_PLACEHOLDER_DRAWABLE";

    @NotNull
    private final MmdpChangeThemeBottomSheet changeThemeView;

    @NotNull
    private final FlowType flowType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlowType.values().length];
            try {
                iArr[FlowType.ENROLLMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlowType.MANAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MmdpChangeDesignModule(@NotNull MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet, @NotNull FlowType flowType) {
        Intrinsics.checkNotNullParameter(mmdpChangeThemeBottomSheet, "changeThemeView");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        this.changeThemeView = mmdpChangeThemeBottomSheet;
        this.flowType = flowType;
    }

    @ViewScope
    @Named(CHANGE_THEME_ANALYTICS_CALLER)
    @NotNull
    public final String provideAnalyticsCallerClass$mmdp_lib_release() {
        return Reflection.getOrCreateKotlinClass(this.changeThemeView.getClass()).toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ViewScope
    @NotNull
    public final MmdpChangeThemeAnalyticsHelper provideAnalyticsHelper$mmdp_lib_release(@Named(CHANGE_THEME_ANALYTICS_CALLER) @NotNull String callerClass, @NotNull k analyticsHelper) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(callerClass, "callerClass");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        int i = WhenMappings.$EnumSwitchMapping$0[this.flowType.ordinal()];
        if (i == 1) {
            return new MmdpChangeThemeEnrollAnalyticsHelper(callerClass, analyticsHelper);
        }
        if (i == 2) {
            return new MmdpChangeThemeManageFlowAnalyticsHelper(callerClass, analyticsHelper);
        }
        throw new NoWhenBranchMatchedException();
    }

    @ViewScope
    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDesignCategoryDelegateAdapter$mmdp_lib_release() {
        return new ThemeCategoryListDelegate();
    }

    @ViewScope
    @Named(ELEVATION_WHEN_CHILD_UNDER)
    public final float provideElevationWhenChildUnder$mmdp_lib_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R.dimen.mmdp_change_design_header_elevation_when_item_under);
    }

    @ViewScope
    @Named(ELEVATION_WHEN_NOTHING_UNDER)
    public final float provideElevationWhenNothingUnder$mmdp_lib_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R.dimen.mmdp_change_design_header_elevation_when_nothing_under);
    }

    @ViewScope
    @NotNull
    public final LinearLayoutManager provideLinearLayout$mmdp_lib_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LinearLayoutManager(context);
    }

    @ViewScope
    @NotNull
    public final MADispatchers provideMADispatchers$mmdp_lib_release() {
        return new MAKotlinCoroutinesDispatchers();
    }

    @ViewScope
    @Named(PASS_DESIGN_PLACEHOLDER_DRAWABLE)
    @NotNull
    public final Drawable providePassDesignPlaceholderDrawable$mmdp_lib_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = a.getDrawable(context, R.drawable.placeholder_card);
        if (drawable != null) {
            return drawable;
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
