package co.ujet.android.configurator;

import androidx.annotation.Keep;
import co.ujet.android.common.log.LoggerImpl;
import co.ujet.android.modulemanager.Configurable;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0016¨\u0006\t"}, d2 = {"Lco/ujet/android/configurator/UjetConfigurator;", "Lco/ujet/android/modulemanager/Configurable;", "()V", "configure", "", "configurationsMap", "", "", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UjetConfigurator implements Configurable {
    @Override // co.ujet.android.modulemanager.Configurable
    public void configure(Map<String, ? extends Object> configurationsMap) {
        Intrinsics.checkNotNullParameter(configurationsMap, "configurationsMap");
        EntryPointFactory entryPointFactory = EntryPointFactory.INSTANCE;
        entryPointFactory.registerEntryPoint(Configuration.class, new Configuration() { // from class: co.ujet.android.configurator.UjetConfigurator.configure.1
            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final String getAppIdentifier() {
                return co.ujet.android.internal.Configuration.Companion.a().t;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final String getAppVersion() {
                return co.ujet.android.internal.Configuration.Companion.a().i;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final String getAppVersionName() {
                return co.ujet.android.internal.Configuration.Companion.a().h;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final String getCompanyKey() {
                return co.ujet.android.internal.Configuration.Companion.a().a;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final String getCompanyName() {
                return co.ujet.android.internal.Configuration.Companion.a().b;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final String getDefaultLanguage() {
                return co.ujet.android.internal.Configuration.Companion.a().f;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final String getEndpointUrl() {
                return co.ujet.android.internal.Configuration.Companion.a().c;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final String getFallbackPhoneNumber() {
                return co.ujet.android.internal.Configuration.Companion.a().d;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final int getLogLevel() {
                return co.ujet.android.internal.Configuration.Companion.a().e;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final double getPstnFallbackSensitivity() {
                return co.ujet.android.internal.Configuration.Companion.a().k;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final Integer getSpinnerDrawableRes() {
                return co.ujet.android.internal.Configuration.Companion.a().A;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final boolean getStaticFontSizeInPickerView() {
                return co.ujet.android.internal.Configuration.Companion.a().p;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final int getUjetStyleId() {
                return co.ujet.android.internal.Configuration.Companion.a().g;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final UjetStylesOptions getUjetStylesOptions() {
                return co.ujet.android.internal.Configuration.Companion.a().v;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final boolean isAutoMinimizeCallView() {
                return co.ujet.android.internal.Configuration.Companion.a().n;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final boolean isDarkModeEnabled() {
                return co.ujet.android.internal.Configuration.Companion.a().l;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final boolean isHideMediaAttachmentInChat() {
                return co.ujet.android.internal.Configuration.Companion.a().q;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final boolean isIgnoreReadPhoneStatePermission() {
                return co.ujet.android.internal.Configuration.Companion.a().s;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final boolean isLandscapeOrientationDisabled() {
                return co.ujet.android.internal.Configuration.Companion.a().B;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final boolean isRemoveAgentIconBorderEnabled() {
                return co.ujet.android.internal.Configuration.Companion.a().o;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final boolean isShowCsatSkipButton() {
                return co.ujet.android.internal.Configuration.Companion.a().r;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final boolean isShowSingleChannelEnabled() {
                return co.ujet.android.internal.Configuration.Companion.a().m;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public final boolean isUncaughtExceptionHandlerEnabled() {
                return co.ujet.android.internal.Configuration.Companion.a().j;
            }
        });
        entryPointFactory.registerEntryPoint(Logger.class, LoggerImpl.a);
    }

    @Override // co.ujet.android.modulemanager.Configurable
    public boolean isEnabled() {
        return Configurable.DefaultImpls.isEnabled(this);
    }
}
