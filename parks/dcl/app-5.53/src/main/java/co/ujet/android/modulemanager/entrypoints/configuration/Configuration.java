package co.ujet.android.modulemanager.entrypoints.configuration;

import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import kotlin.Metadata;

/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\u000f\u0010\u000f\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\fH'J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\b\u0010\u0016\u001a\u00020\u0012H&J\b\u0010\u0017\u001a\u00020\u0012H&J\b\u0010\u0018\u001a\u00020\u0012H&J\b\u0010\u0019\u001a\u00020\u0012H&J\b\u0010\u001a\u001a\u00020\u0012H&J\b\u0010\u001b\u001a\u00020\u0012H&J\b\u0010\u001c\u001a\u00020\u0012H&J\b\u0010\u001d\u001a\u00020\u0012H&J\b\u0010\u001e\u001a\u00020\u0012H&¨\u0006 "}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/configuration/Configuration;", "", "getAppIdentifier", "", "getAppVersion", "getAppVersionName", "getCompanyKey", "getCompanyName", "getDefaultLanguage", "getEndpointUrl", "getFallbackPhoneNumber", "getLogLevel", "", "getPstnFallbackSensitivity", "", "getSpinnerDrawableRes", "()Ljava/lang/Integer;", "getStaticFontSizeInPickerView", "", "getUjetStyleId", "getUjetStylesOptions", "Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;", "isAutoMinimizeCallView", "isDarkModeEnabled", "isHideMediaAttachmentInChat", "isIgnoreReadPhoneStatePermission", "isLandscapeOrientationDisabled", "isRemoveAgentIconBorderEnabled", "isShowCsatSkipButton", "isShowSingleChannelEnabled", "isUncaughtExceptionHandlerEnabled", "Companion", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Configuration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String getAppIdentifier();

    String getAppVersion();

    String getAppVersionName();

    String getCompanyKey();

    String getCompanyName();

    String getDefaultLanguage();

    String getEndpointUrl();

    String getFallbackPhoneNumber();

    int getLogLevel();

    double getPstnFallbackSensitivity();

    Integer getSpinnerDrawableRes();

    boolean getStaticFontSizeInPickerView();

    int getUjetStyleId();

    UjetStylesOptions getUjetStylesOptions();

    boolean isAutoMinimizeCallView();

    boolean isDarkModeEnabled();

    boolean isHideMediaAttachmentInChat();

    boolean isIgnoreReadPhoneStatePermission();

    boolean isLandscapeOrientationDisabled();

    boolean isRemoveAgentIconBorderEnabled();

    boolean isShowCsatSkipButton();

    boolean isShowSingleChannelEnabled();

    boolean isUncaughtExceptionHandlerEnabled();

    /* JADX INFO: compiled from: Configuration.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lco/ujet/android/modulemanager/entrypoints/configuration/Configuration$Companion;", "", "()V", "defaultImplementation", "Lco/ujet/android/modulemanager/entrypoints/configuration/Configuration;", "getDefaultImplementation$module_manager_release", "()Lco/ujet/android/modulemanager/entrypoints/configuration/Configuration;", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Configuration defaultImplementation = new Configuration() { // from class: co.ujet.android.modulemanager.entrypoints.configuration.Configuration$Companion$defaultImplementation$1
            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public String getDefaultLanguage() {
                return null;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public String getFallbackPhoneNumber() {
                return null;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public int getLogLevel() {
                return 0;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public double getPstnFallbackSensitivity() {
                return 0.0d;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public Integer getSpinnerDrawableRes() {
                return null;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public boolean getStaticFontSizeInPickerView() {
                return false;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public int getUjetStyleId() {
                return 0;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public UjetStylesOptions getUjetStylesOptions() {
                return null;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public boolean isAutoMinimizeCallView() {
                return false;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public boolean isDarkModeEnabled() {
                return false;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public boolean isHideMediaAttachmentInChat() {
                return false;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public boolean isIgnoreReadPhoneStatePermission() {
                return false;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public boolean isLandscapeOrientationDisabled() {
                return false;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public boolean isRemoveAgentIconBorderEnabled() {
                return false;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public boolean isShowCsatSkipButton() {
                return false;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public boolean isShowSingleChannelEnabled() {
                return false;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public boolean isUncaughtExceptionHandlerEnabled() {
                return false;
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public String getCompanyKey() {
                return "";
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public String getCompanyName() {
                return "";
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public String getEndpointUrl() {
                return "";
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public String getAppVersionName() {
                return "";
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public String getAppVersion() {
                return "";
            }

            @Override // co.ujet.android.modulemanager.entrypoints.configuration.Configuration
            public String getAppIdentifier() {
                return "";
            }
        };

        private Companion() {
        }

        public final Configuration getDefaultImplementation$module_manager_release() {
            return defaultImplementation;
        }
    }
}
