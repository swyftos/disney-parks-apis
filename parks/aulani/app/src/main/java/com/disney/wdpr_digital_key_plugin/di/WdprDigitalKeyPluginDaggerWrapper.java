package com.disney.wdpr_digital_key_plugin.di;

import android.app.Application;
import android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di.AppComponent;
import android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di.AppModule;
import android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di.DaggerAppComponent;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.di.DigitalKeyDaggerWrapper;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WdprDigitalKeyPluginDaggerWrapper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R$\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/di/WdprDigitalKeyPluginDaggerWrapper;", "", "<init>", "()V", "appComponent", "Landroid/src/main/kotlin/com/disney/wdpr_digital_key_plugin/di/AppComponent;", "getAppComponent$annotations", "getAppComponent", "()Landroid/src/main/kotlin/com/disney/wdpr_digital_key_plugin/di/AppComponent;", "setAppComponent", "(Landroid/src/main/kotlin/com/disney/wdpr_digital_key_plugin/di/AppComponent;)V", "getDigitalKeyPluginComponent", "Lcom/disney/wdpr_digital_key_plugin/di/DigitalKeyPluginComponent;", "buildAppComponent", "", "application", "Landroid/app/Application;", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class WdprDigitalKeyPluginDaggerWrapper {
    public static final WdprDigitalKeyPluginDaggerWrapper INSTANCE = new WdprDigitalKeyPluginDaggerWrapper();
    public static AppComponent appComponent;

    @JvmStatic
    public static /* synthetic */ void getAppComponent$annotations() {
    }

    private WdprDigitalKeyPluginDaggerWrapper() {
    }

    public static final AppComponent getAppComponent() {
        AppComponent appComponent2 = appComponent;
        if (appComponent2 != null) {
            return appComponent2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appComponent");
        return null;
    }

    public static final void setAppComponent(AppComponent appComponent2) {
        Intrinsics.checkNotNullParameter(appComponent2, "<set-?>");
        appComponent = appComponent2;
    }

    @JvmStatic
    public static final DigitalKeyPluginComponent getDigitalKeyPluginComponent() {
        return getAppComponent().getDigitalKeyPluginComponent();
    }

    @JvmStatic
    public static final void buildAppComponent(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        AppComponent appComponentBuild = DaggerAppComponent.builder().appModule(new AppModule(application)).build();
        Intrinsics.checkNotNullExpressionValue(appComponentBuild, "build(...)");
        setAppComponent(appComponentBuild);
        DigitalKeyDaggerWrapper.setComponents(getAppComponent().getDigitalKeyComponent(), getAppComponent().getKeyCommonsComponent());
    }
}
