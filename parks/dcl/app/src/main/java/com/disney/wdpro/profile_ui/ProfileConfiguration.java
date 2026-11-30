package com.disney.wdpro.profile_ui;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.profile_ui.model.ProfileLandingRows;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.wallet.rest.WalletConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 ?2\u00020\u0001:\u0003@A?B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\r8VX\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\r8F¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0013\u0010\u0010R\"\u0010\u0014\u001a\u00020\r8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\r8F¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0019\u001a\u00020\u00188F¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\u001e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010%\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010*\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0017\u00106\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010;\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "profileConfigurationBuilder", "<init>", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;)V", "Lcom/disney/wdpro/commons/config/Vendomatic;", "vendomatic", "Lcom/disney/wdpro/commons/config/Vendomatic;", "getVendomatic", "()Lcom/disney/wdpro/commons/config/Vendomatic;", "setVendomatic", "(Lcom/disney/wdpro/commons/config/Vendomatic;)V", "", "isMarketingHideInIncrementalReg", "Z", "()Z", "isResetPinAvailable", "isInternationalPhoneNumbersEnabled", "isWalledIdEnabled", "isMepForWebEnabled", "setMepForWebEnabled", "(Z)V", "isNewDisneyVisaLogoEnabled", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "qrCodeLinkingConfig", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "getQrCodeLinkingConfig", "()Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "isPaymentMethodPhoneEnabled", "isScreenRecordingEnabled", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "profileBaymaxConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "getProfileBaymaxConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "profileLandingRows", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "getProfileLandingRows", "()Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "profileNavEntriesBuilderProvider", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "getProfileNavEntriesBuilderProvider", "()Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "resetPinNavEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getResetPinNavEntry", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "setResetPinNavEntry", "(Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "walletIdConfig", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "getWalletIdConfig", "()Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "getMepConfig", "()Lcom/disney/wdpro/profile_ui/MEPConfig;", "Companion", "BaymaxType", "Builder", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ProfileConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final BaymaxType DEFAULT_PROFILE_BAYMAX_CONFIGURATION = BaymaxType.BAYMAX_APP;
    private static final ProfileLandingRows DEFAULT_PROFILE_LANDING_ROWS = new ProfileLandingRows().addItemWithoutIcon(R$string.profile_row_memberships_and_magic_keys_header, 3).addItemWithIcon(R$string.profile_row_magicbands_and_more_header, 1).addItemWithIcon(R$string.profile_row_account_settings_header, 0).addItemWithIcon(R$string.profile_row_push_notification_preferences_header, 4).addItemWithIcon(R$string.profile_row_payment_method_header, 2);
    private static final MEPConfig MEP_KEYS_CONFIG;
    private static final MEPConfig MEP_PASSES_CONFIG;
    private final boolean isInternationalPhoneNumbersEnabled;
    private final boolean isMarketingHideInIncrementalReg;
    private boolean isMepForWebEnabled;
    private final boolean isNewDisneyVisaLogoEnabled;
    private final boolean isPaymentMethodPhoneEnabled;
    private final boolean isResetPinAvailable;
    private final boolean isScreenRecordingEnabled;
    private final boolean isWalledIdEnabled;
    private final MEPConfig mepConfig;
    private final BaymaxType profileBaymaxConfiguration;
    private final ProfileLandingRows profileLandingRows;
    private final ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;
    private final QRCodeLinkingConfig qrCodeLinkingConfig;
    private IntentNavigationEntry resetPinNavEntry;
    private Vendomatic vendomatic;
    private final WalletConfig walletIdConfig;

    public final boolean isMepForWebEnabled() {
        Vendomatic vendomatic = this.vendomatic;
        return vendomatic != null ? vendomatic.isMepForWebEnabled() : this.isMepForWebEnabled;
    }

    /* JADX INFO: renamed from: isScreenRecordingEnabled, reason: from getter */
    public final boolean getIsScreenRecordingEnabled() {
        return this.isScreenRecordingEnabled;
    }

    public final BaymaxType getProfileBaymaxConfiguration() {
        return this.profileBaymaxConfiguration;
    }

    public ProfileLandingRows getProfileLandingRows() {
        return this.profileLandingRows;
    }

    public final ProfileNavEntriesBuilderProvider getProfileNavEntriesBuilderProvider() {
        return this.profileNavEntriesBuilderProvider;
    }

    public final WalletConfig getWalletIdConfig() {
        return this.walletIdConfig;
    }

    public final MEPConfig getMepConfig() {
        return this.mepConfig;
    }

    public ProfileConfiguration(Builder profileConfigurationBuilder) {
        Intrinsics.checkNotNullParameter(profileConfigurationBuilder, "profileConfigurationBuilder");
        this.vendomatic = profileConfigurationBuilder.getVendomatic();
        this.isMarketingHideInIncrementalReg = profileConfigurationBuilder.getHideMarketingIncrementalReg();
        this.isResetPinAvailable = profileConfigurationBuilder.getResetPinAvailable();
        this.isInternationalPhoneNumbersEnabled = profileConfigurationBuilder.getInternationalPhoneNumbersEnabled();
        this.isNewDisneyVisaLogoEnabled = profileConfigurationBuilder.getNewDisneyVisaLogoEnabled();
        this.qrCodeLinkingConfig = profileConfigurationBuilder.getQrCodeLinkingConfig();
        this.isPaymentMethodPhoneEnabled = profileConfigurationBuilder.getPaymentMethodPhoneEnabled();
        this.isScreenRecordingEnabled = profileConfigurationBuilder.getScreenRecordingEnabled();
        this.profileBaymaxConfiguration = profileConfigurationBuilder.getProfileBaymaxConfiguration();
        this.profileLandingRows = profileConfigurationBuilder.getProfileLandingRows();
        this.profileNavEntriesBuilderProvider = profileConfigurationBuilder.getProfileNavEntriesBuilderProvider();
        this.resetPinNavEntry = profileConfigurationBuilder.getResetPinNavEntry();
        this.isWalledIdEnabled = profileConfigurationBuilder.getIsWalletIdEnabled();
        this.walletIdConfig = profileConfigurationBuilder.getWalletIdConfig();
        this.mepConfig = profileConfigurationBuilder.getMepConfig();
        this.isMepForWebEnabled = profileConfigurationBuilder.getIsMepForWebEnabled();
    }

    /* JADX INFO: compiled from: ProfileConfiguration.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010!\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0014\u0010\"\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001bR\u0014\u0010#\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u001bR\u0014\u0010$\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u001bR\u0014\u0010%\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u001bR\u0014\u0010&\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0018R\u0014\u0010'\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0018R\u0014\u0010(\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u001bR\u0014\u0010)\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u001bR\u0014\u0010*\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u0014\u0010+\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u001fR\u0014\u0010,\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u001bR\u0014\u0010-\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u001f¨\u0006."}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "DEFAULT_PROFILE_BAYMAX_CONFIGURATION", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "getDEFAULT_PROFILE_BAYMAX_CONFIGURATION", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "getDEFAULT_PROFILE_BAYMAX_CONFIGURATION$annotations", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "DEFAULT_PROFILE_LANDING_ROWS", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "getDEFAULT_PROFILE_LANDING_ROWS", "()Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "getDEFAULT_PROFILE_LANDING_ROWS$annotations", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "MEP_PASSES_CONFIG", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "getMEP_PASSES_CONFIG", "()Lcom/disney/wdpro/profile_ui/MEPConfig;", "getMEP_PASSES_CONFIG$annotations", "", "DEFAULT_ENVIRONMENT", "Ljava/lang/String;", "", "DEFAULT_HIDE_MARKETING_INCREMENTAL_REG", "Z", "DEFAULT_INTERNATIONAL_PHONE_NUMBERS_ENABLED", "", "DEFAULT_LOG_LEVEL", "I", "DEFAULT_NEW_DISNEY_VISA_LOGO_ENABLED", "DEFAULT_PAYMENT_METHOD_PHONE_ENABLED", "DEFAULT_PROFILE_ADULT_QR_CODE_LINKING_ENABLED", "DEFAULT_PROFILE_CHILD_QR_CODE_LINKING_ENABLED", "DEFAULT_PROFILE_MEP_FOR_WEB_ENABLED", "DEFAULT_PROXY_ENABLED", "DEFAULT_PROXY_IP", "DEFAULT_PROXY_PORT", "DEFAULT_RESET_PIN_AVAILABLE", "DEFAULT_SCREEN_RECORDING_ENABLED", "DEFAULT_SERVICE_TIMEOUT", "DEFAULT_VERSION", "DEFAULT_WALLET_UI_ENABLED", "THIRTY_SECONDS", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BaymaxType getDEFAULT_PROFILE_BAYMAX_CONFIGURATION() {
            return ProfileConfiguration.DEFAULT_PROFILE_BAYMAX_CONFIGURATION;
        }

        public final ProfileLandingRows getDEFAULT_PROFILE_LANDING_ROWS() {
            return ProfileConfiguration.DEFAULT_PROFILE_LANDING_ROWS;
        }

        public final MEPConfig getMEP_PASSES_CONFIG() {
            return ProfileConfiguration.MEP_PASSES_CONFIG;
        }
    }

    static {
        int i = R$string.profile_row_memberships_and_passes_header;
        MEP_PASSES_CONFIG = new MEPConfig(i, i, R$string.memberships_passes_loading_message, R$string.memberships_passes_empty_section_desc, R$string.memberships_and_passes_error_banner_message, R$string.profile_accessibility_memberships_and_passes_screen_name);
        int i2 = R$string.profile_row_memberships_and_magic_keys_header;
        MEP_KEYS_CONFIG = new MEPConfig(i2, i2, R$string.memberships_and_magic_keys_loading_message, R$string.memberships_and_magic_keys_empty_section_desc, R$string.memberships_and_magic_keys_error_banner_message, i2);
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'BAYMAX_APP' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: ProfileConfiguration.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "toScreenDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "BAYMAX_APP", "NO_BAYMAX_APP", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class BaymaxType {
        private static final /* synthetic */ BaymaxType[] $VALUES;
        public static final BaymaxType BAYMAX_APP;
        public static final BaymaxType NO_BAYMAX_APP;
        private final int id;

        private static final /* synthetic */ BaymaxType[] $values() {
            return new BaymaxType[]{BAYMAX_APP, NO_BAYMAX_APP};
        }

        public static BaymaxType valueOf(String str) {
            return (BaymaxType) Enum.valueOf(BaymaxType.class, str);
        }

        public static BaymaxType[] values() {
            return (BaymaxType[]) $VALUES.clone();
        }

        private BaymaxType(String str, int i, int i2) {
            super(str, i);
            this.id = i2;
        }

        public int getId() {
            return this.id;
        }

        static {
            ScreenBaymaxDesign.Companion companion = ScreenBaymaxDesign.INSTANCE;
            BAYMAX_APP = new BaymaxType("BAYMAX_APP", 0, companion.getBAYMAX_ID());
            NO_BAYMAX_APP = new BaymaxType("NO_BAYMAX_APP", 1, companion.getNO_BAYMAX_ID());
            $VALUES = $values();
        }

        public final ScreenBaymaxDesign.Type toScreenDesign() {
            return getId() == ScreenBaymaxDesign.INSTANCE.getBAYMAX_ID() ? ScreenBaymaxDesign.Type.BAYMAX_SCREEN : ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN;
        }
    }

    /* JADX INFO: compiled from: ProfileConfiguration.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010#\u0012\u0004\b&\u0010\u0003\u001a\u0004\b$\u0010%R$\u0010\b\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b'\u0010%R$\u0010\n\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b(\u0010%R(\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\u001e\u001a\u0004\u0018\u00010)8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R$\u0010.\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%R$\u00100\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b1\u0010%R$\u00103\u001a\u0002022\u0006\u0010\u001e\u001a\u0002028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R$\u0010\f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b7\u0010%R$\u00108\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u0010#\u001a\u0004\b9\u0010%R$\u0010:\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010>\u001a\u0004\b?\u0010@R$\u0010A\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00168\u0006@BX\u0086.¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR$\u0010F\u001a\u00020E2\u0006\u0010\u001e\u001a\u00020E8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR$\u0010J\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bJ\u0010#\u001a\u0004\bJ\u0010%R$\u0010L\u001a\u00020K2\u0006\u0010\u001e\u001a\u00020K8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR$\u0010P\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bP\u0010#\u001a\u0004\bP\u0010%¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "", "<init>", "()V", "", "securityQuestionsSupported", "withSecurityQuestions", "(Z)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "hideMarketingIncrementalReg", "withNoMarketingIncrementalReg", "resetPinAvailable", "withResetPinAvailable", "paymentMethodPhoneEnabled", "withPaymentMethodPhoneEnabled", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "baymaxType", "withBaymaxConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "profileLandingRows", "withProfileLandingRows", "(Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "provider", "withProfileNavEntriesBuilderProvider", "(Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "build", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "Lcom/disney/wdpro/commons/config/Vendomatic;", "<set-?>", "vendomatic", "Lcom/disney/wdpro/commons/config/Vendomatic;", "getVendomatic", "()Lcom/disney/wdpro/commons/config/Vendomatic;", "Z", "getSecurityQuestionsSupported", "()Z", "getSecurityQuestionsSupported$annotations", "getHideMarketingIncrementalReg", "getResetPinAvailable", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "resetPinNavEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getResetPinNavEntry", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "internationalPhoneNumbersEnabled", "getInternationalPhoneNumbersEnabled", "newDisneyVisaLogoEnabled", "getNewDisneyVisaLogoEnabled", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "qrCodeLinkingConfig", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "getQrCodeLinkingConfig", "()Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "getPaymentMethodPhoneEnabled", "screenRecordingEnabled", "getScreenRecordingEnabled", "profileBaymaxConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "getProfileBaymaxConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "getProfileLandingRows", "()Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "profileNavEntriesBuilderProvider", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "getProfileNavEntriesBuilderProvider", "()Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "walletIdConfig", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "getWalletIdConfig", "()Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "isWalletIdEnabled", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "getMepConfig", "()Lcom/disney/wdpro/profile_ui/MEPConfig;", "isMepForWebEnabled", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProfileConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileConfiguration.kt\ncom/disney/wdpro/profile_ui/ProfileConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,311:1\n1#2:312\n*E\n"})
    public static class Builder {
        private boolean hideMarketingIncrementalReg;
        private boolean isMepForWebEnabled;
        private boolean isWalletIdEnabled;
        private MEPConfig mepConfig;
        private boolean newDisneyVisaLogoEnabled;
        private BaymaxType profileBaymaxConfiguration;
        private ProfileLandingRows profileLandingRows;
        private ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;
        private boolean resetPinAvailable;
        private IntentNavigationEntry resetPinNavEntry;
        private boolean screenRecordingEnabled;
        private Vendomatic vendomatic;
        private WalletConfig walletIdConfig;
        private boolean securityQuestionsSupported = true;
        private boolean internationalPhoneNumbersEnabled = true;
        private QRCodeLinkingConfig qrCodeLinkingConfig = new QRCodeLinkingConfig(false, false);
        private boolean paymentMethodPhoneEnabled = true;

        public Builder() {
            Companion companion = ProfileConfiguration.INSTANCE;
            this.profileBaymaxConfiguration = companion.getDEFAULT_PROFILE_BAYMAX_CONFIGURATION();
            this.profileLandingRows = companion.getDEFAULT_PROFILE_LANDING_ROWS();
            this.walletIdConfig = new WalletConfig();
            this.mepConfig = companion.getMEP_PASSES_CONFIG();
        }

        public final Vendomatic getVendomatic() {
            return this.vendomatic;
        }

        public final boolean getHideMarketingIncrementalReg() {
            return this.hideMarketingIncrementalReg;
        }

        public final boolean getResetPinAvailable() {
            return this.resetPinAvailable;
        }

        public final IntentNavigationEntry getResetPinNavEntry() {
            return this.resetPinNavEntry;
        }

        public final boolean getInternationalPhoneNumbersEnabled() {
            return this.internationalPhoneNumbersEnabled;
        }

        public final boolean getNewDisneyVisaLogoEnabled() {
            return this.newDisneyVisaLogoEnabled;
        }

        public final QRCodeLinkingConfig getQrCodeLinkingConfig() {
            return this.qrCodeLinkingConfig;
        }

        public final boolean getPaymentMethodPhoneEnabled() {
            return this.paymentMethodPhoneEnabled;
        }

        public final boolean getScreenRecordingEnabled() {
            return this.screenRecordingEnabled;
        }

        public final BaymaxType getProfileBaymaxConfiguration() {
            return this.profileBaymaxConfiguration;
        }

        public final ProfileLandingRows getProfileLandingRows() {
            return this.profileLandingRows;
        }

        public final ProfileNavEntriesBuilderProvider getProfileNavEntriesBuilderProvider() {
            ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = this.profileNavEntriesBuilderProvider;
            if (profileNavEntriesBuilderProvider != null) {
                return profileNavEntriesBuilderProvider;
            }
            Intrinsics.throwUninitializedPropertyAccessException("profileNavEntriesBuilderProvider");
            return null;
        }

        public final WalletConfig getWalletIdConfig() {
            return this.walletIdConfig;
        }

        /* JADX INFO: renamed from: isWalletIdEnabled, reason: from getter */
        public final boolean getIsWalletIdEnabled() {
            return this.isWalletIdEnabled;
        }

        public final MEPConfig getMepConfig() {
            return this.mepConfig;
        }

        /* JADX INFO: renamed from: isMepForWebEnabled, reason: from getter */
        public final boolean getIsMepForWebEnabled() {
            return this.isMepForWebEnabled;
        }

        public final Builder withSecurityQuestions(boolean securityQuestionsSupported) {
            this.securityQuestionsSupported = securityQuestionsSupported;
            return this;
        }

        public final Builder withNoMarketingIncrementalReg(boolean hideMarketingIncrementalReg) {
            this.hideMarketingIncrementalReg = hideMarketingIncrementalReg;
            return this;
        }

        public final Builder withResetPinAvailable(boolean resetPinAvailable) {
            this.resetPinAvailable = resetPinAvailable;
            return this;
        }

        public final Builder withPaymentMethodPhoneEnabled(boolean paymentMethodPhoneEnabled) {
            this.paymentMethodPhoneEnabled = paymentMethodPhoneEnabled;
            return this;
        }

        public final Builder withBaymaxConfiguration(BaymaxType baymaxType) {
            Intrinsics.checkNotNullParameter(baymaxType, "baymaxType");
            this.profileBaymaxConfiguration = baymaxType;
            return this;
        }

        public final Builder withProfileLandingRows(ProfileLandingRows profileLandingRows) {
            Intrinsics.checkNotNullParameter(profileLandingRows, "profileLandingRows");
            this.profileLandingRows = profileLandingRows;
            return this;
        }

        public final Builder withProfileNavEntriesBuilderProvider(ProfileNavEntriesBuilderProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.profileNavEntriesBuilderProvider = provider;
            return this;
        }

        public ProfileConfiguration build() {
            return new ProfileConfiguration(this);
        }
    }
}
