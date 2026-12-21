package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.analytics.NewRelicCrashHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.di.MADrawableSpecModule;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.support.ma_loader.R;
import com.disney.wdpro.ma.ui.views.MASwitchWithLoader;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$color;
import com.go.disney.disneycruise.dcl_magicband_plus.R$drawable;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.DisneyBandPlusMagicBLETracker;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.HawkeyeScaledPageTransformerFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets.HawkeyeAssetsModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.perission.PairingPermissionsPreferences;
import dagger.Module;
import dagger.Provides;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManagementOptionsModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\nJ\b\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\u000eH\u0007J\u001f\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0001¢\u0006\u0002\b\u0015J\u0012\u0010\u0016\u001a\u00020\u00122\b\b\u0001\u0010\u0017\u001a\u00020\u0012H\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012H\u0007J\u0015\u0010\u001b\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\u001cJ\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tH\u0007J\r\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b J\b\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020$2\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010%\u001a\u00020&2\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0007¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/management_options/ManagementOptionsModule;", "", "<init>", "()V", "provideSettingsModalLoadingConfig", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "context", "Landroid/content/Context;", "provideSettingsModalLoadingConfig$dcl_magicband_plus_release", "provideSwitchWithLoaderColors", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "getDefaultPadding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "provideCrashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "sharedPrefs", "Landroid/content/SharedPreferences;", "newRelicCrashHelper", "Lcom/disney/wdpro/analytics/NewRelicCrashHelper;", "provideCrashHelper$dcl_magicband_plus_release", "provideSampleSharedPreferences", "preferences", "providesPairingPermissionSharedPreferences", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/perission/PairingPermissionsPreferences;", "prefs", "provideNewRelicCrashHelper", "provideNewRelicCrashHelper$dcl_magicband_plus_release", "provideSharedPreferences", "providePlaceholderDrawable", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "providePlaceholderDrawable$dcl_magicband_plus_release", "provideHawkeyeScaledPageTransformerFactory", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/HawkeyeScaledPageTransformerFactory;", "provideMAContainerConfigFactory", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "provideResource", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;", "provideDisneyBandPlusMagicBLETracker", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/DisneyBandPlusMagicBLETracker;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module(includes = {MADrawableSpecModule.class, HawkeyeAssetsModule.class})
public final class ManagementOptionsModule {
    @Provides
    public final SharedPreferences provideSampleSharedPreferences(SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        return preferences;
    }

    @Provides
    public final MALoaderLayout.Config provideSettingsModalLoadingConfig$dcl_magicband_plus_release(MAAssetTypeRendererFactory rendererFactory, Context context) {
        Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(context, "context");
        return new MALoaderLayout.Config(new MADimensionToPixelTransformer(), new MALoaderLayout.LoaderType.MALoaderAsset(new MAAssetType.MALottieAsset.MALocalLottieAsset(R.raw.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), rendererFactory, new MASize(new MADimensionSpec.MADimensionInDp(31.0f), new MADimensionSpec.MADimensionInDp(32.0f)), (MALoaderLayout.LoaderGravity) null, (MAPadding) null, (String) null, 56, (DefaultConstructorMarker) null), (MALoaderLayout.Config.DescriptionConfig) null, 4, (DefaultConstructorMarker) null);
    }

    @Provides
    public final MASwitchWithLoader.MASwitchColors provideSwitchWithLoaderColors() {
        return new MASwitchWithLoader.MASwitchColors(new MAColorType.MAResourceColor(R$color.magicband_enable_thumb), new MAColorType.MAResourceColor(R$color.magicband_enable_check_track), new MAColorType.MAResourceColor(R$color.magiband_disable_thumb), new MAColorType.MAResourceColor(R$color.magiband_disable_not_checked_track), new MAColorType.MAResourceColor(R$color.magiband_disable_thumb), new MAColorType.MAResourceColor(R$color.magiband_disable_not_checked_track));
    }

    @Provides
    public final MAPadding getDefaultPadding() {
        return new MAPadding(new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f));
    }

    @Provides
    public final CrashHelper provideCrashHelper$dcl_magicband_plus_release(SharedPreferences sharedPrefs, NewRelicCrashHelper newRelicCrashHelper) {
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(newRelicCrashHelper, "newRelicCrashHelper");
        return sharedPrefs.getBoolean("new_relic_key", false) ? newRelicCrashHelper : new CrashHelper() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionsModule$provideCrashHelper$1
            public void sendBreadcrumb(String crumb) {
                Intrinsics.checkNotNullParameter(crumb, "crumb");
            }

            public void recordHandledException(Exception exception) {
                DLog.e("CRASH HELPER HANDLED EXCEPTION\n", new Object[]{exception});
                if (exception != null) {
                    exception.printStackTrace();
                }
            }

            @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "DLog.e(\"CRASH HELPER HANDLED EXCEPTION\\n\", exception)", imports = {"com.disney.wdpro.dlog.DLog"}))
            public void logHandledException(Throwable exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                DLog.e("CRASH HELPER HANDLED EXCEPTION\n", new Object[]{exception});
            }

            public boolean recordCustomEvent(String eventType, String eventName, Map<String, Object> eventAttributes) {
                DLog.d("Record custom event with eventType " + eventType + " eventName " + eventName + " attributes " + eventAttributes, new Object[0]);
                return false;
            }
        };
    }

    @Provides
    public final PairingPermissionsPreferences providesPairingPermissionSharedPreferences(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        return new PairingPermissionsPreferences(prefs);
    }

    @Provides
    public final NewRelicCrashHelper provideNewRelicCrashHelper$dcl_magicband_plus_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NewRelicCrashHelper(context, "AA207e81d16227092ec5baa69841929a72d7d9f119", "parkAppConfig.appVersionName", "parkAppConfig.appBuildInfo");
    }

    @Provides
    public final SharedPreferences provideSharedPreferences(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("magicBandPlusSettingPreference", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Provides
    public final MADrawable providePlaceholderDrawable$dcl_magicband_plus_release() {
        return new MADrawable.MADrawableRes(R$drawable.no_magic_band_plus);
    }

    @Provides
    public final HawkeyeScaledPageTransformerFactory provideHawkeyeScaledPageTransformerFactory() {
        return new HawkeyeScaledPageTransformerFactory();
    }

    @Provides
    public final MAContainerConfig provideMAContainerConfigFactory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MAContainerConfig(new MADimensionToPixelTransformer(), new MAPadding(new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f)), "", 1, true, new ColorDrawable(-1));
    }

    @Provides
    public final ResourceProvider provideResource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ResourceProvider(context);
    }

    @Provides
    public final DisneyBandPlusMagicBLETracker provideDisneyBandPlusMagicBLETracker(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        return new DisneyBandPlusMagicBLETracker(appMetricsHelper);
    }
}
