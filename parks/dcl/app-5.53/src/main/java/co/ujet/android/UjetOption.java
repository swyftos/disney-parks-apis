package co.ujet.android;

import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 <2\u00020\u0001:\u0002;<B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0015\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\u0011\u0010\u001f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\bR\u0011\u0010!\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\bR\u0011\u0010#\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\bR\u0011\u0010%\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\bR\u0011\u0010&\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\bR\u0011\u0010'\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\bR\u0011\u0010(\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\bR\u0011\u0010)\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010+\u001a\u00020,¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010/\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\bR\u0015\u00101\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0011\u00105\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\bR\u0013\u00107\u001a\u0004\u0018\u000108¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:¨\u0006="}, d2 = {"Lco/ujet/android/UjetOption;", "", "builder", "Lco/ujet/android/UjetOption$Builder;", "(Lco/ujet/android/UjetOption$Builder;)V", "autoMinimizeCallView", "", "getAutoMinimizeCallView", "()Z", "blockChatTerminationByEndUser", "getBlockChatTerminationByEndUser", "cobrowseLicenseKey", "", "getCobrowseLicenseKey", "()Ljava/lang/String;", "cobrowseURL", "getCobrowseURL", "customChatHeaderTitle", "getCustomChatHeaderTitle", "defaultLanguage", "getDefaultLanguage", "disableLandscapeOrientation", "getDisableLandscapeOrientation", "fallbackPhoneNumber", "getFallbackPhoneNumber", "hideDownloadChatTranscript", "", "getHideDownloadChatTranscript", "()I", "hideMediaAttachmentInChat", "getHideMediaAttachmentInChat", "hideStartNewConversation", "getHideStartNewConversation", "hideStatusBar", "getHideStatusBar", "ignoreReadPhoneStatePermission", "getIgnoreReadPhoneStatePermission", "isDarkModeEnabled", "isRemoveAgentIconBorderEnabled", "isShowSingleChannelEnabled", "isUncaughtExceptionHandlerEnabled", "logLevel", "getLogLevel", "pstnFallbackSensitivity", "", "getPstnFallbackSensitivity", "()D", "showCsatSkipButton", "getShowCsatSkipButton", "spinnerDrawableRes", "getSpinnerDrawableRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "staticFontSizeInPickerView", "getStaticFontSizeInPickerView", "ujetStylesOptions", "Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;", "getUjetStylesOptions", "()Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;", "Builder", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UjetOption {
    public static final double DEFAULT_FALLBACK_SENSITIVITY = 0.85d;
    private final boolean autoMinimizeCallView;
    private final boolean blockChatTerminationByEndUser;
    private final String cobrowseLicenseKey;
    private final String cobrowseURL;
    private final String customChatHeaderTitle;
    private final String defaultLanguage;
    private final boolean disableLandscapeOrientation;
    private final String fallbackPhoneNumber;
    private final int hideDownloadChatTranscript;
    private final boolean hideMediaAttachmentInChat;
    private final boolean hideStartNewConversation;
    private final boolean hideStatusBar;
    private final boolean ignoreReadPhoneStatePermission;
    private final boolean isDarkModeEnabled;
    private final boolean isRemoveAgentIconBorderEnabled;
    private final boolean isShowSingleChannelEnabled;
    private final boolean isUncaughtExceptionHandlerEnabled;
    private final int logLevel;
    private final double pstnFallbackSensitivity;
    private final boolean showCsatSkipButton;
    private final Integer spinnerDrawableRes;
    private final boolean staticFontSizeInPickerView;
    private final UjetStylesOptions ujetStylesOptions;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010Z\u001a\u00020[J\u000e\u0010\\\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010]\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010^\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010_\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\rJ\u0010\u0010`\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\rJ\u000e\u0010a\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0004J\u0010\u0010b\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\rJ\u000e\u0010c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\rJ\u000e\u0010d\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"J\u000e\u0010e\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0004J\u000e\u0010f\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0004J\u000e\u0010g\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u0004J\u000e\u0010h\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0004J\u000e\u0010i\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0004J\u0017\u0010j\u001a\u00020\u00002\n\b\u0001\u0010H\u001a\u0004\u0018\u00010\"¢\u0006\u0002\u0010kJ\u000e\u0010l\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\"J\u000e\u0010m\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@J\u000e\u0010n\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u0004J\u000e\u0010o\u001a\u00020\u00002\u0006\u0010E\u001a\u00020\u0004J\u000e\u0010p\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u0004J\u000e\u0010q\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\u0004J\u000e\u0010r\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020RJ\u000e\u0010s\u001a\u00020\u00002\u0006\u0010W\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001a\u0010!\u001a\u00020\"X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001a\u0010*\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001a\u0010-\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR\u001a\u00100\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR\u001a\u00103\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0006\"\u0004\b5\u0010\bR\u001a\u00106\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0006\"\u0004\b8\u0010\bR\u001a\u00109\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0006\"\u0004\b;\u0010\bR\u001a\u0010<\u001a\u00020\"X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010$\"\u0004\b>\u0010&R\u001a\u0010?\u001a\u00020@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010E\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0006\"\u0004\bG\u0010\bR\"\u0010H\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010M\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010N\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0006\"\u0004\bP\u0010\bR\u001c\u0010Q\u001a\u0004\u0018\u00010RX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001a\u0010W\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0006\"\u0004\bY\u0010\b¨\u0006t"}, d2 = {"Lco/ujet/android/UjetOption$Builder;", "", "()V", "autoMinimizeCallView", "", "getAutoMinimizeCallView$ujet_basicRelease", "()Z", "setAutoMinimizeCallView$ujet_basicRelease", "(Z)V", "blockChatTerminationByEndUser", "getBlockChatTerminationByEndUser$ujet_basicRelease", "setBlockChatTerminationByEndUser$ujet_basicRelease", "cobrowseLicenseKey", "", "getCobrowseLicenseKey$ujet_basicRelease", "()Ljava/lang/String;", "setCobrowseLicenseKey$ujet_basicRelease", "(Ljava/lang/String;)V", "cobrowseURL", "getCobrowseURL$ujet_basicRelease", "setCobrowseURL$ujet_basicRelease", "customChatHeaderTitle", "getCustomChatHeaderTitle$ujet_basicRelease", "setCustomChatHeaderTitle$ujet_basicRelease", "defaultLanguage", "getDefaultLanguage$ujet_basicRelease", "setDefaultLanguage$ujet_basicRelease", "disableLandscapeOrientation", "getDisableLandscapeOrientation$ujet_basicRelease", "setDisableLandscapeOrientation$ujet_basicRelease", "fallbackPhoneNumber", "getFallbackPhoneNumber$ujet_basicRelease", "setFallbackPhoneNumber$ujet_basicRelease", "hideDownloadChatTranscript", "", "getHideDownloadChatTranscript$ujet_basicRelease", "()I", "setHideDownloadChatTranscript$ujet_basicRelease", "(I)V", "hideMediaAttachmentInChat", "getHideMediaAttachmentInChat$ujet_basicRelease", "setHideMediaAttachmentInChat$ujet_basicRelease", "hideStartNewConversation", "getHideStartNewConversation$ujet_basicRelease", "setHideStartNewConversation$ujet_basicRelease", "hideStatusBar", "getHideStatusBar$ujet_basicRelease", "setHideStatusBar$ujet_basicRelease", "ignoreReadPhoneStatePermission", "getIgnoreReadPhoneStatePermission$ujet_basicRelease", "setIgnoreReadPhoneStatePermission$ujet_basicRelease", "isDarkModeEnabled", "isDarkModeEnabled$ujet_basicRelease", "setDarkModeEnabled$ujet_basicRelease", "isRemoveAgentIconBorderEnabled", "isRemoveAgentIconBorderEnabled$ujet_basicRelease", "setRemoveAgentIconBorderEnabled$ujet_basicRelease", "isShowSingleChannelEnabled", "isShowSingleChannelEnabled$ujet_basicRelease", "setShowSingleChannelEnabled$ujet_basicRelease", "logLevel", "getLogLevel$ujet_basicRelease", "setLogLevel$ujet_basicRelease", "networkSensitivity", "", "getNetworkSensitivity$ujet_basicRelease", "()D", "setNetworkSensitivity$ujet_basicRelease", "(D)V", "showCsatSkipButton", "getShowCsatSkipButton$ujet_basicRelease", "setShowCsatSkipButton$ujet_basicRelease", "spinnerDrawableRes", "getSpinnerDrawableRes$ujet_basicRelease", "()Ljava/lang/Integer;", "setSpinnerDrawableRes$ujet_basicRelease", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "staticFontSizeInPickerView", "getStaticFontSizeInPickerView$ujet_basicRelease", "setStaticFontSizeInPickerView$ujet_basicRelease", "ujetStylesOptions", "Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;", "getUjetStylesOptions$ujet_basicRelease", "()Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;", "setUjetStylesOptions$ujet_basicRelease", "(Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;)V", "uncaughtExceptionHandlerEnabled", "getUncaughtExceptionHandlerEnabled$ujet_basicRelease", "setUncaughtExceptionHandlerEnabled$ujet_basicRelease", "build", "Lco/ujet/android/UjetOption;", "setAutoMinimizeCallView", "setBlockChatTerminationByEndUser", "setCobrowseLicenseKey", "setCobrowseURL", "setCustomChatHeaderTitle", "setDarkModeEnabled", "setDefaultLanguage", "setFallbackPhoneNumber", "setHideDownloadChatTranscript", "setHideMediaAttachmentInChat", "setHideStartNewConversation", "setHideStatusBar", "setIgnoreReadPhoneStatePermission", "setLandscapeOrientationDisabled", "setLoadingSpinnerDrawableRes", "(Ljava/lang/Integer;)Lco/ujet/android/UjetOption$Builder;", "setLogLevel", "setNetworkSensitivity", "setShowAgentIconBorderEnabled", "setShowCsatSkipButton", "setShowSingleChannelEnabled", "setStaticFontSizeInPickerView", "setUjetStylesOptions", "setUncaughtExceptionHandlerEnabled", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        private boolean autoMinimizeCallView;
        private boolean blockChatTerminationByEndUser;
        private String cobrowseLicenseKey;
        private String cobrowseURL;
        private String customChatHeaderTitle;
        private String defaultLanguage;
        private boolean disableLandscapeOrientation;
        private String fallbackPhoneNumber;
        private int hideDownloadChatTranscript;
        private boolean hideMediaAttachmentInChat;
        private boolean hideStartNewConversation;
        private boolean hideStatusBar;
        private boolean ignoreReadPhoneStatePermission;
        private boolean isDarkModeEnabled;
        private boolean isRemoveAgentIconBorderEnabled;
        private boolean isShowSingleChannelEnabled;
        private double networkSensitivity;
        private boolean showCsatSkipButton;
        private Integer spinnerDrawableRes;
        private boolean staticFontSizeInPickerView;
        private UjetStylesOptions ujetStylesOptions;
        private int logLevel = 5;
        private boolean uncaughtExceptionHandlerEnabled = true;

        public final UjetOption build() {
            return new UjetOption(this, null);
        }

        /* JADX INFO: renamed from: getAutoMinimizeCallView$ujet_basicRelease, reason: from getter */
        public final boolean getAutoMinimizeCallView() {
            return this.autoMinimizeCallView;
        }

        /* JADX INFO: renamed from: getBlockChatTerminationByEndUser$ujet_basicRelease, reason: from getter */
        public final boolean getBlockChatTerminationByEndUser() {
            return this.blockChatTerminationByEndUser;
        }

        /* JADX INFO: renamed from: getCobrowseLicenseKey$ujet_basicRelease, reason: from getter */
        public final String getCobrowseLicenseKey() {
            return this.cobrowseLicenseKey;
        }

        /* JADX INFO: renamed from: getCobrowseURL$ujet_basicRelease, reason: from getter */
        public final String getCobrowseURL() {
            return this.cobrowseURL;
        }

        /* JADX INFO: renamed from: getCustomChatHeaderTitle$ujet_basicRelease, reason: from getter */
        public final String getCustomChatHeaderTitle() {
            return this.customChatHeaderTitle;
        }

        /* JADX INFO: renamed from: getDefaultLanguage$ujet_basicRelease, reason: from getter */
        public final String getDefaultLanguage() {
            return this.defaultLanguage;
        }

        /* JADX INFO: renamed from: getDisableLandscapeOrientation$ujet_basicRelease, reason: from getter */
        public final boolean getDisableLandscapeOrientation() {
            return this.disableLandscapeOrientation;
        }

        /* JADX INFO: renamed from: getFallbackPhoneNumber$ujet_basicRelease, reason: from getter */
        public final String getFallbackPhoneNumber() {
            return this.fallbackPhoneNumber;
        }

        /* JADX INFO: renamed from: getHideDownloadChatTranscript$ujet_basicRelease, reason: from getter */
        public final int getHideDownloadChatTranscript() {
            return this.hideDownloadChatTranscript;
        }

        /* JADX INFO: renamed from: getHideMediaAttachmentInChat$ujet_basicRelease, reason: from getter */
        public final boolean getHideMediaAttachmentInChat() {
            return this.hideMediaAttachmentInChat;
        }

        /* JADX INFO: renamed from: getHideStartNewConversation$ujet_basicRelease, reason: from getter */
        public final boolean getHideStartNewConversation() {
            return this.hideStartNewConversation;
        }

        /* JADX INFO: renamed from: getHideStatusBar$ujet_basicRelease, reason: from getter */
        public final boolean getHideStatusBar() {
            return this.hideStatusBar;
        }

        /* JADX INFO: renamed from: getIgnoreReadPhoneStatePermission$ujet_basicRelease, reason: from getter */
        public final boolean getIgnoreReadPhoneStatePermission() {
            return this.ignoreReadPhoneStatePermission;
        }

        /* JADX INFO: renamed from: getLogLevel$ujet_basicRelease, reason: from getter */
        public final int getLogLevel() {
            return this.logLevel;
        }

        /* JADX INFO: renamed from: getNetworkSensitivity$ujet_basicRelease, reason: from getter */
        public final double getNetworkSensitivity() {
            return this.networkSensitivity;
        }

        /* JADX INFO: renamed from: getShowCsatSkipButton$ujet_basicRelease, reason: from getter */
        public final boolean getShowCsatSkipButton() {
            return this.showCsatSkipButton;
        }

        /* JADX INFO: renamed from: getSpinnerDrawableRes$ujet_basicRelease, reason: from getter */
        public final Integer getSpinnerDrawableRes() {
            return this.spinnerDrawableRes;
        }

        /* JADX INFO: renamed from: getStaticFontSizeInPickerView$ujet_basicRelease, reason: from getter */
        public final boolean getStaticFontSizeInPickerView() {
            return this.staticFontSizeInPickerView;
        }

        /* JADX INFO: renamed from: getUjetStylesOptions$ujet_basicRelease, reason: from getter */
        public final UjetStylesOptions getUjetStylesOptions() {
            return this.ujetStylesOptions;
        }

        /* JADX INFO: renamed from: getUncaughtExceptionHandlerEnabled$ujet_basicRelease, reason: from getter */
        public final boolean getUncaughtExceptionHandlerEnabled() {
            return this.uncaughtExceptionHandlerEnabled;
        }

        /* JADX INFO: renamed from: isDarkModeEnabled$ujet_basicRelease, reason: from getter */
        public final boolean getIsDarkModeEnabled() {
            return this.isDarkModeEnabled;
        }

        /* JADX INFO: renamed from: isRemoveAgentIconBorderEnabled$ujet_basicRelease, reason: from getter */
        public final boolean getIsRemoveAgentIconBorderEnabled() {
            return this.isRemoveAgentIconBorderEnabled;
        }

        /* JADX INFO: renamed from: isShowSingleChannelEnabled$ujet_basicRelease, reason: from getter */
        public final boolean getIsShowSingleChannelEnabled() {
            return this.isShowSingleChannelEnabled;
        }

        public final Builder setAutoMinimizeCallView(boolean autoMinimizeCallView) {
            this.autoMinimizeCallView = autoMinimizeCallView;
            return this;
        }

        public final void setAutoMinimizeCallView$ujet_basicRelease(boolean z) {
            this.autoMinimizeCallView = z;
        }

        public final Builder setBlockChatTerminationByEndUser(boolean blockChatTerminationByEndUser) {
            this.blockChatTerminationByEndUser = blockChatTerminationByEndUser;
            return this;
        }

        public final void setBlockChatTerminationByEndUser$ujet_basicRelease(boolean z) {
            this.blockChatTerminationByEndUser = z;
        }

        public final Builder setCobrowseLicenseKey(String cobrowseLicenseKey) {
            Intrinsics.checkNotNullParameter(cobrowseLicenseKey, "cobrowseLicenseKey");
            this.cobrowseLicenseKey = cobrowseLicenseKey;
            return this;
        }

        public final void setCobrowseLicenseKey$ujet_basicRelease(String str) {
            this.cobrowseLicenseKey = str;
        }

        public final Builder setCobrowseURL(String cobrowseURL) {
            Intrinsics.checkNotNullParameter(cobrowseURL, "cobrowseURL");
            this.cobrowseURL = cobrowseURL;
            return this;
        }

        public final void setCobrowseURL$ujet_basicRelease(String str) {
            this.cobrowseURL = str;
        }

        public final Builder setCustomChatHeaderTitle(String customChatHeaderTitle) {
            this.customChatHeaderTitle = customChatHeaderTitle;
            return this;
        }

        public final void setCustomChatHeaderTitle$ujet_basicRelease(String str) {
            this.customChatHeaderTitle = str;
        }

        public final Builder setDarkModeEnabled(boolean isDarkModeEnabled) {
            this.isDarkModeEnabled = isDarkModeEnabled;
            return this;
        }

        public final void setDarkModeEnabled$ujet_basicRelease(boolean z) {
            this.isDarkModeEnabled = z;
        }

        public final Builder setDefaultLanguage(String defaultLanguage) {
            this.defaultLanguage = defaultLanguage;
            return this;
        }

        public final void setDefaultLanguage$ujet_basicRelease(String str) {
            this.defaultLanguage = str;
        }

        public final void setDisableLandscapeOrientation$ujet_basicRelease(boolean z) {
            this.disableLandscapeOrientation = z;
        }

        public final Builder setFallbackPhoneNumber(String fallbackPhoneNumber) {
            Intrinsics.checkNotNullParameter(fallbackPhoneNumber, "fallbackPhoneNumber");
            this.fallbackPhoneNumber = fallbackPhoneNumber;
            return this;
        }

        public final void setFallbackPhoneNumber$ujet_basicRelease(String str) {
            this.fallbackPhoneNumber = str;
        }

        public final Builder setHideDownloadChatTranscript(int hideDownloadChatTranscript) {
            this.hideDownloadChatTranscript = hideDownloadChatTranscript;
            return this;
        }

        public final void setHideDownloadChatTranscript$ujet_basicRelease(int i) {
            this.hideDownloadChatTranscript = i;
        }

        public final Builder setHideMediaAttachmentInChat(boolean hideMediaAttachmentInChat) {
            this.hideMediaAttachmentInChat = hideMediaAttachmentInChat;
            return this;
        }

        public final void setHideMediaAttachmentInChat$ujet_basicRelease(boolean z) {
            this.hideMediaAttachmentInChat = z;
        }

        public final Builder setHideStartNewConversation(boolean hideStartNewConversation) {
            this.hideStartNewConversation = hideStartNewConversation;
            return this;
        }

        public final void setHideStartNewConversation$ujet_basicRelease(boolean z) {
            this.hideStartNewConversation = z;
        }

        public final Builder setHideStatusBar(boolean hideStatusBar) {
            this.hideStatusBar = hideStatusBar;
            return this;
        }

        public final void setHideStatusBar$ujet_basicRelease(boolean z) {
            this.hideStatusBar = z;
        }

        public final Builder setIgnoreReadPhoneStatePermission(boolean ignoreReadPhoneStatePermission) {
            this.ignoreReadPhoneStatePermission = ignoreReadPhoneStatePermission;
            return this;
        }

        public final void setIgnoreReadPhoneStatePermission$ujet_basicRelease(boolean z) {
            this.ignoreReadPhoneStatePermission = z;
        }

        public final Builder setLandscapeOrientationDisabled(boolean disableLandscapeOrientation) {
            this.disableLandscapeOrientation = disableLandscapeOrientation;
            return this;
        }

        public final Builder setLoadingSpinnerDrawableRes(Integer spinnerDrawableRes) {
            this.spinnerDrawableRes = spinnerDrawableRes;
            return this;
        }

        public final Builder setLogLevel(int logLevel) {
            if (2 > logLevel || logLevel > 7) {
                this.logLevel = 6;
                return this;
            }
            this.logLevel = logLevel;
            return this;
        }

        public final void setLogLevel$ujet_basicRelease(int i) {
            this.logLevel = i;
        }

        public final Builder setNetworkSensitivity(double networkSensitivity) {
            this.networkSensitivity = networkSensitivity < 0.0d ? 0.85d : RangesKt.coerceAtMost(networkSensitivity, 1.0d);
            return this;
        }

        public final void setNetworkSensitivity$ujet_basicRelease(double d) {
            this.networkSensitivity = d;
        }

        public final void setRemoveAgentIconBorderEnabled$ujet_basicRelease(boolean z) {
            this.isRemoveAgentIconBorderEnabled = z;
        }

        public final Builder setShowAgentIconBorderEnabled(boolean isRemoveAgentIconBorderEnabled) {
            this.isRemoveAgentIconBorderEnabled = isRemoveAgentIconBorderEnabled;
            return this;
        }

        public final Builder setShowCsatSkipButton(boolean showCsatSkipButton) {
            this.showCsatSkipButton = showCsatSkipButton;
            return this;
        }

        public final void setShowCsatSkipButton$ujet_basicRelease(boolean z) {
            this.showCsatSkipButton = z;
        }

        public final Builder setShowSingleChannelEnabled(boolean isShowSingleChannelEnabled) {
            this.isShowSingleChannelEnabled = isShowSingleChannelEnabled;
            return this;
        }

        public final void setShowSingleChannelEnabled$ujet_basicRelease(boolean z) {
            this.isShowSingleChannelEnabled = z;
        }

        public final void setSpinnerDrawableRes$ujet_basicRelease(Integer num) {
            this.spinnerDrawableRes = num;
        }

        public final Builder setStaticFontSizeInPickerView(boolean staticFontSizeInPickerView) {
            this.staticFontSizeInPickerView = staticFontSizeInPickerView;
            return this;
        }

        public final void setStaticFontSizeInPickerView$ujet_basicRelease(boolean z) {
            this.staticFontSizeInPickerView = z;
        }

        public final Builder setUjetStylesOptions(UjetStylesOptions ujetStylesOptions) {
            Intrinsics.checkNotNullParameter(ujetStylesOptions, "ujetStylesOptions");
            this.ujetStylesOptions = ujetStylesOptions;
            return this;
        }

        public final void setUjetStylesOptions$ujet_basicRelease(UjetStylesOptions ujetStylesOptions) {
            this.ujetStylesOptions = ujetStylesOptions;
        }

        public final Builder setUncaughtExceptionHandlerEnabled(boolean uncaughtExceptionHandlerEnabled) {
            this.uncaughtExceptionHandlerEnabled = uncaughtExceptionHandlerEnabled;
            return this;
        }

        public final void setUncaughtExceptionHandlerEnabled$ujet_basicRelease(boolean z) {
            this.uncaughtExceptionHandlerEnabled = z;
        }
    }

    private UjetOption(Builder builder) {
        this.logLevel = builder.getLogLevel();
        this.defaultLanguage = builder.getDefaultLanguage();
        this.fallbackPhoneNumber = builder.getFallbackPhoneNumber();
        this.isUncaughtExceptionHandlerEnabled = builder.getUncaughtExceptionHandlerEnabled();
        this.pstnFallbackSensitivity = builder.getNetworkSensitivity();
        this.isDarkModeEnabled = builder.getIsDarkModeEnabled();
        this.isShowSingleChannelEnabled = builder.getIsShowSingleChannelEnabled();
        this.autoMinimizeCallView = builder.getAutoMinimizeCallView();
        this.isRemoveAgentIconBorderEnabled = builder.getIsRemoveAgentIconBorderEnabled();
        this.staticFontSizeInPickerView = builder.getStaticFontSizeInPickerView();
        this.hideMediaAttachmentInChat = builder.getHideMediaAttachmentInChat();
        this.showCsatSkipButton = builder.getShowCsatSkipButton();
        this.ignoreReadPhoneStatePermission = builder.getIgnoreReadPhoneStatePermission();
        this.cobrowseLicenseKey = builder.getCobrowseLicenseKey();
        this.cobrowseURL = builder.getCobrowseURL();
        this.ujetStylesOptions = builder.getUjetStylesOptions();
        this.customChatHeaderTitle = builder.getCustomChatHeaderTitle();
        this.blockChatTerminationByEndUser = builder.getBlockChatTerminationByEndUser();
        this.hideStatusBar = builder.getHideStatusBar();
        this.hideStartNewConversation = builder.getHideStartNewConversation();
        this.hideDownloadChatTranscript = builder.getHideDownloadChatTranscript();
        this.spinnerDrawableRes = builder.getSpinnerDrawableRes();
        this.disableLandscapeOrientation = builder.getDisableLandscapeOrientation();
    }

    public final boolean getAutoMinimizeCallView() {
        return this.autoMinimizeCallView;
    }

    public final boolean getBlockChatTerminationByEndUser() {
        return this.blockChatTerminationByEndUser;
    }

    public final String getCobrowseLicenseKey() {
        return this.cobrowseLicenseKey;
    }

    public final String getCobrowseURL() {
        return this.cobrowseURL;
    }

    public final String getCustomChatHeaderTitle() {
        return this.customChatHeaderTitle;
    }

    public final String getDefaultLanguage() {
        return this.defaultLanguage;
    }

    public final boolean getDisableLandscapeOrientation() {
        return this.disableLandscapeOrientation;
    }

    public final String getFallbackPhoneNumber() {
        return this.fallbackPhoneNumber;
    }

    public final int getHideDownloadChatTranscript() {
        return this.hideDownloadChatTranscript;
    }

    public final boolean getHideMediaAttachmentInChat() {
        return this.hideMediaAttachmentInChat;
    }

    public final boolean getHideStartNewConversation() {
        return this.hideStartNewConversation;
    }

    public final boolean getHideStatusBar() {
        return this.hideStatusBar;
    }

    public final boolean getIgnoreReadPhoneStatePermission() {
        return this.ignoreReadPhoneStatePermission;
    }

    public final int getLogLevel() {
        return this.logLevel;
    }

    public final double getPstnFallbackSensitivity() {
        return this.pstnFallbackSensitivity;
    }

    public final boolean getShowCsatSkipButton() {
        return this.showCsatSkipButton;
    }

    public final Integer getSpinnerDrawableRes() {
        return this.spinnerDrawableRes;
    }

    public final boolean getStaticFontSizeInPickerView() {
        return this.staticFontSizeInPickerView;
    }

    public final UjetStylesOptions getUjetStylesOptions() {
        return this.ujetStylesOptions;
    }

    /* JADX INFO: renamed from: isDarkModeEnabled, reason: from getter */
    public final boolean getIsDarkModeEnabled() {
        return this.isDarkModeEnabled;
    }

    /* JADX INFO: renamed from: isRemoveAgentIconBorderEnabled, reason: from getter */
    public final boolean getIsRemoveAgentIconBorderEnabled() {
        return this.isRemoveAgentIconBorderEnabled;
    }

    /* JADX INFO: renamed from: isShowSingleChannelEnabled, reason: from getter */
    public final boolean getIsShowSingleChannelEnabled() {
        return this.isShowSingleChannelEnabled;
    }

    /* JADX INFO: renamed from: isUncaughtExceptionHandlerEnabled, reason: from getter */
    public final boolean getIsUncaughtExceptionHandlerEnabled() {
        return this.isUncaughtExceptionHandlerEnabled;
    }

    public /* synthetic */ UjetOption(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }
}
