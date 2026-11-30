package com.disney.wdpro.profile_ui;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.model.ProfileLandingRows;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.wallet.rest.WalletConfig;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 R2\u00020\u0001:\u0003RSTB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\"\u0010\u001d\u001a\u00020\b8V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001b\"\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\u00020\b8F¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b \u0010\u001bR\"\u0010!\u001a\u00020\b8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001a\u001a\u0004\b!\u0010\u001b\"\u0004\b\"\u0010\u001fR\u0017\u0010#\u001a\u00020\b8F¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b#\u0010\u001bR\u0017\u0010%\u001a\u00020$8F¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010)\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010\u001a\u001a\u0004\b)\u0010\u001bR\u0017\u0010*\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010\u001a\u001a\u0004\b*\u0010\u001bR\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0017\u00108\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R$\u0010=\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0017\u0010D\u001a\u00020C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010I\u001a\u00020H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010N\u001a\u00020M8F¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q¨\u0006U"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "profileConfigurationBuilder", "<init>", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;)V", "", "key", "", "isLowerThanAppVersion", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "isMarketingHideInIncrementalReg", "Z", "()Z", "isResetPinAvailable", "isInternationalPhoneNumbersEnabled", "setInternationalPhoneNumbersEnabled", "(Z)V", "isWalledIdEnabled", "isMepForWebEnabled", "setMepForWebEnabled", "isNewDisneyVisaLogoEnabled", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "qrCodeLinkingConfig", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "getQrCodeLinkingConfig", "()Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "isPaymentMethodPhoneEnabled", "isScreenRecordingEnabled", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "profileBaymaxConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "getProfileBaymaxConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "profileLandingRows", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "getProfileLandingRows", "()Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "setProfileLandingRows", "(Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;)V", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "profileNavEntriesBuilderProvider", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "getProfileNavEntriesBuilderProvider", "()Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "resetPinNavEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getResetPinNavEntry", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "setResetPinNavEntry", "(Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "walletIdConfig", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "getWalletIdConfig", "()Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "getMepConfig", "()Lcom/disney/wdpro/profile_ui/MEPConfig;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "identityVersion", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "getIdentityVersion", "()Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "Companion", "BaymaxType", "Builder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ProfileConfiguration {

    @NotNull
    public static final String DEFAULT_ENVIRONMENT = "stage";
    public static final boolean DEFAULT_HIDE_MARKETING_INCREMENTAL_REG = false;
    public static final boolean DEFAULT_INTERNATIONAL_PHONE_NUMBERS_ENABLED = true;
    public static final int DEFAULT_LOG_LEVEL = 2;
    public static final boolean DEFAULT_NEW_DISNEY_VISA_LOGO_ENABLED = false;
    public static final boolean DEFAULT_PAYMENT_METHOD_PHONE_ENABLED = true;
    public static final boolean DEFAULT_PROFILE_ADULT_QR_CODE_LINKING_ENABLED = false;
    public static final boolean DEFAULT_PROFILE_CHILD_QR_CODE_LINKING_ENABLED = false;
    public static final boolean DEFAULT_PROFILE_MEP_FOR_WEB_ENABLED = false;
    public static final boolean DEFAULT_PROXY_ENABLED = false;

    @NotNull
    public static final String DEFAULT_PROXY_IP = "";

    @NotNull
    public static final String DEFAULT_PROXY_PORT = "";
    public static final boolean DEFAULT_RESET_PIN_AVAILABLE = false;
    public static final boolean DEFAULT_SCREEN_RECORDING_ENABLED = false;
    public static final boolean DEFAULT_SECURITY_QUESTIONS_SUPPORTED = true;
    public static final int DEFAULT_SERVICE_TIMEOUT = 30;
    public static final int DEFAULT_VERSION = 0;
    public static final boolean DEFAULT_WALLET_UI_ENABLED = false;

    @NotNull
    private static final MEPConfig MEP_KEYS_CONFIG;

    @NotNull
    private static final MEPConfig MEP_PASSES_CONFIG;
    public static final int THIRTY_SECONDS = 30;

    @Nullable
    private a appVersionUtils;

    @NotNull
    private final IdentityClient.IdentityVersion identityVersion;
    private boolean isInternationalPhoneNumbersEnabled;
    private final boolean isMarketingHideInIncrementalReg;
    private boolean isMepForWebEnabled;
    private final boolean isNewDisneyVisaLogoEnabled;
    private final boolean isPaymentMethodPhoneEnabled;
    private final boolean isResetPinAvailable;
    private final boolean isScreenRecordingEnabled;
    private final boolean isWalledIdEnabled;

    @NotNull
    private final MEPConfig mepConfig;

    @NotNull
    private final BaymaxType profileBaymaxConfiguration;

    @NotNull
    private ProfileLandingRows profileLandingRows;

    @NotNull
    private final ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;

    @NotNull
    private final QRCodeLinkingConfig qrCodeLinkingConfig;

    @Nullable
    private RemoteConfiguration remoteConfiguration;

    @Nullable
    private IntentNavigationEntry resetPinNavEntry;

    @NotNull
    private final WalletConfig walletIdConfig;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final BaymaxType DEFAULT_PROFILE_BAYMAX_CONFIGURATION = BaymaxType.BAYMAX_APP;

    @NotNull
    private static final ProfileLandingRows DEFAULT_PROFILE_LANDING_ROWS = new ProfileLandingRows().addItemWithoutIcon(R.array.profile_row_memberships_and_magic_keys_header, 3).addItemWithIcon(R.array.profile_row_magicbands_and_more_header, 1).addItemWithIcon(R.array.profile_row_account_settings_header, 0).addItemWithIcon(R.array.profile_row_push_notification_preferences_header, 4).addItemWithIcon(R.array.profile_row_payment_method_header, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'BAYMAX_APP' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "BAYMAX_APP", "NO_BAYMAX_APP", "toScreenDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BaymaxType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BaymaxType[] $VALUES;
        public static final BaymaxType BAYMAX_APP;
        public static final BaymaxType NO_BAYMAX_APP;
        private final int id;

        private static final /* synthetic */ BaymaxType[] $values() {
            return new BaymaxType[]{BAYMAX_APP, NO_BAYMAX_APP};
        }

        static {
            ScreenBaymaxDesign.Companion companion = ScreenBaymaxDesign.INSTANCE;
            BAYMAX_APP = new BaymaxType("BAYMAX_APP", 0, companion.getBAYMAX_ID());
            NO_BAYMAX_APP = new BaymaxType("NO_BAYMAX_APP", 1, companion.getNO_BAYMAX_ID());
            BaymaxType[] baymaxTypeArr$values = $values();
            $VALUES = baymaxTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(baymaxTypeArr$values);
        }

        private BaymaxType(String str, int i, int i2) {
            super(str, i);
            this.id = i2;
        }

        @NotNull
        public static EnumEntries<BaymaxType> getEntries() {
            return $ENTRIES;
        }

        public static BaymaxType valueOf(String str) {
            return (BaymaxType) Enum.valueOf(BaymaxType.class, str);
        }

        public static BaymaxType[] values() {
            return (BaymaxType[]) $VALUES.clone();
        }

        public int getId() {
            return this.id;
        }

        @NotNull
        public final ScreenBaymaxDesign.Type toScreenDesign() {
            return getId() == ScreenBaymaxDesign.INSTANCE.getBAYMAX_ID() ? ScreenBaymaxDesign.Type.BAYMAX_SCREEN : ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN;
        }
    }

    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b1\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000fJ\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u000fJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\f¢\u0006\u0004\b!\u0010\u000fJ\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000fJ\u0015\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\f¢\u0006\u0004\b-\u0010\u000fJ\u0015\u0010.\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\f¢\u0006\u0004\b.\u0010\u000fJ\u0015\u00101\u001a\u00020\u00002\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\u00002\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AR(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010B\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0005\u0010C\u001a\u0004\bD\u0010ER(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010B\u001a\u0004\u0018\u00010\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010F\u001a\u0004\bG\u0010HR*\u0010\r\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f8\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010I\u0012\u0004\bL\u0010\u0003\u001a\u0004\bJ\u0010KR$\u0010\u0010\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010I\u001a\u0004\bM\u0010KR$\u0010\u0012\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010I\u001a\u0004\bN\u0010KR(\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010B\u001a\u0004\u0018\u00010\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010O\u001a\u0004\bP\u0010QR$\u0010\u0018\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010I\u001a\u0004\bR\u0010KR$\u0010\u001a\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010I\u001a\u0004\bS\u0010KR$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\u001c8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010T\u001a\u0004\bU\u0010VR$\u0010 \u001a\u00020\f2\u0006\u0010B\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010I\u001a\u0004\bW\u0010KR$\u0010\"\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010I\u001a\u0004\bX\u0010KR$\u0010Y\u001a\u00020$2\u0006\u0010B\u001a\u00020$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R$\u0010)\u001a\u00020(2\u0006\u0010B\u001a\u00020(8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010]\u001a\u0004\b^\u0010_R$\u0010`\u001a\u00020/2\u0006\u0010B\u001a\u00020/8\u0006@BX\u0086.¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR$\u0010d\u001a\u0002032\u0006\u0010B\u001a\u0002038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR$\u0010h\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bh\u0010I\u001a\u0004\bh\u0010KR$\u00108\u001a\u0002072\u0006\u0010B\u001a\u0002078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u0010i\u001a\u0004\bj\u0010kR$\u0010l\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bl\u0010I\u001a\u0004\bl\u0010KR$\u0010<\u001a\u00020;2\u0006\u0010B\u001a\u00020;8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b<\u0010m\u001a\u0004\bn\u0010o¨\u0006p"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "withRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "withAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "", "securityQuestionsSupported", "withSecurityQuestions", "(Z)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "hideMarketingIncrementalReg", "withNoMarketingIncrementalReg", "resetPinAvailable", "withResetPinAvailable", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "resetPinNavEntry", "withResetPin", "(Lcom/disney/wdpro/aligator/IntentNavigationEntry;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "internationalPhoneNumbersEnabled", "withInternationalPhoneNumbersEnabled", "newDisneyVisaLogoEnabled", "withNewDisneyVisaLogoEnabled", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "qrCodeLinkingConfig", "withProfileQRCodeConfig", "(Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "paymentMethodPhoneEnabled", "withPaymentMethodPhoneEnabled", "screenRecordingEnabled", "withScreenRecordingEnabled", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "baymaxType", "withBaymaxConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "profileLandingRows", "withProfileLandingRows", "(Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "isEnabled", "withProfileWalletId", "withProfileMepForWebEnabled", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "provider", "withProfileNavEntriesBuilderProvider", "(Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "walletConfig", "withWalletIdConfig", "(Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "withMepConfig", "(Lcom/disney/wdpro/profile_ui/MEPConfig;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "identityVersion", "withIdentityVersion", "(Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;)Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "build", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "value", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "Z", "getSecurityQuestionsSupported", "()Z", "getSecurityQuestionsSupported$annotations", "getHideMarketingIncrementalReg", "getResetPinAvailable", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getResetPinNavEntry", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getInternationalPhoneNumbersEnabled", "getNewDisneyVisaLogoEnabled", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "getQrCodeLinkingConfig", "()Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "getPaymentMethodPhoneEnabled", "getScreenRecordingEnabled", "profileBaymaxConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "getProfileBaymaxConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "getProfileLandingRows", "()Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "profileNavEntriesBuilderProvider", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "getProfileNavEntriesBuilderProvider", "()Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "walletIdConfig", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "getWalletIdConfig", "()Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "isWalletIdEnabled", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "getMepConfig", "()Lcom/disney/wdpro/profile_ui/MEPConfig;", "isMepForWebEnabled", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "getIdentityVersion", "()Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProfileConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileConfiguration.kt\ncom/disney/wdpro/profile_ui/ProfileConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n1#2:333\n*E\n"})
    public static class Builder {

        @Nullable
        private a appVersionUtils;
        private boolean hideMarketingIncrementalReg;

        @NotNull
        private IdentityClient.IdentityVersion identityVersion;
        private boolean isMepForWebEnabled;
        private boolean isWalletIdEnabled;

        @NotNull
        private MEPConfig mepConfig;
        private boolean newDisneyVisaLogoEnabled;

        @NotNull
        private BaymaxType profileBaymaxConfiguration;

        @NotNull
        private ProfileLandingRows profileLandingRows;
        private ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;

        @Nullable
        private RemoteConfiguration remoteConfiguration;
        private boolean resetPinAvailable;

        @Nullable
        private IntentNavigationEntry resetPinNavEntry;
        private boolean screenRecordingEnabled;

        @NotNull
        private WalletConfig walletIdConfig;
        private boolean securityQuestionsSupported = true;
        private boolean internationalPhoneNumbersEnabled = true;

        @NotNull
        private QRCodeLinkingConfig qrCodeLinkingConfig = new QRCodeLinkingConfig(false, false);
        private boolean paymentMethodPhoneEnabled = true;

        public Builder() {
            Companion companion = ProfileConfiguration.INSTANCE;
            this.profileBaymaxConfiguration = companion.getDEFAULT_PROFILE_BAYMAX_CONFIGURATION();
            this.profileLandingRows = companion.getDEFAULT_PROFILE_LANDING_ROWS();
            this.walletIdConfig = new WalletConfig();
            this.mepConfig = companion.getMEP_PASSES_CONFIG();
            this.identityVersion = IdentityClient.IdentityVersion.DEFAULT;
        }

        @Deprecated(message = "will be removed")
        public static /* synthetic */ void getSecurityQuestionsSupported$annotations() {
        }

        @NotNull
        public ProfileConfiguration build() {
            return new ProfileConfiguration(this);
        }

        @Nullable
        public final a getAppVersionUtils() {
            return this.appVersionUtils;
        }

        public final boolean getHideMarketingIncrementalReg() {
            return this.hideMarketingIncrementalReg;
        }

        @NotNull
        public final IdentityClient.IdentityVersion getIdentityVersion() {
            return this.identityVersion;
        }

        public final boolean getInternationalPhoneNumbersEnabled() {
            return this.internationalPhoneNumbersEnabled;
        }

        @NotNull
        public final MEPConfig getMepConfig() {
            return this.mepConfig;
        }

        public final boolean getNewDisneyVisaLogoEnabled() {
            return this.newDisneyVisaLogoEnabled;
        }

        public final boolean getPaymentMethodPhoneEnabled() {
            return this.paymentMethodPhoneEnabled;
        }

        @NotNull
        public final BaymaxType getProfileBaymaxConfiguration() {
            return this.profileBaymaxConfiguration;
        }

        @NotNull
        public final ProfileLandingRows getProfileLandingRows() {
            return this.profileLandingRows;
        }

        @NotNull
        public final ProfileNavEntriesBuilderProvider getProfileNavEntriesBuilderProvider() {
            ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = this.profileNavEntriesBuilderProvider;
            if (profileNavEntriesBuilderProvider != null) {
                return profileNavEntriesBuilderProvider;
            }
            Intrinsics.throwUninitializedPropertyAccessException("profileNavEntriesBuilderProvider");
            return null;
        }

        @NotNull
        public final QRCodeLinkingConfig getQrCodeLinkingConfig() {
            return this.qrCodeLinkingConfig;
        }

        @Nullable
        public final RemoteConfiguration getRemoteConfiguration() {
            return this.remoteConfiguration;
        }

        public final boolean getResetPinAvailable() {
            return this.resetPinAvailable;
        }

        @Nullable
        public final IntentNavigationEntry getResetPinNavEntry() {
            return this.resetPinNavEntry;
        }

        public final boolean getScreenRecordingEnabled() {
            return this.screenRecordingEnabled;
        }

        public final boolean getSecurityQuestionsSupported() {
            return this.securityQuestionsSupported;
        }

        @NotNull
        public final WalletConfig getWalletIdConfig() {
            return this.walletIdConfig;
        }

        /* JADX INFO: renamed from: isMepForWebEnabled, reason: from getter */
        public final boolean getIsMepForWebEnabled() {
            return this.isMepForWebEnabled;
        }

        /* JADX INFO: renamed from: isWalletIdEnabled, reason: from getter */
        public final boolean getIsWalletIdEnabled() {
            return this.isWalletIdEnabled;
        }

        @NotNull
        public final Builder withAppVersionUtils(@NotNull a appVersionUtils) {
            Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
            this.appVersionUtils = appVersionUtils;
            return this;
        }

        @NotNull
        public final Builder withBaymaxConfiguration(@NotNull BaymaxType baymaxType) {
            Intrinsics.checkNotNullParameter(baymaxType, "baymaxType");
            this.profileBaymaxConfiguration = baymaxType;
            return this;
        }

        @NotNull
        public final Builder withIdentityVersion(@NotNull IdentityClient.IdentityVersion identityVersion) {
            Intrinsics.checkNotNullParameter(identityVersion, "identityVersion");
            this.identityVersion = identityVersion;
            return this;
        }

        @NotNull
        public final Builder withInternationalPhoneNumbersEnabled(boolean internationalPhoneNumbersEnabled) {
            this.internationalPhoneNumbersEnabled = internationalPhoneNumbersEnabled;
            return this;
        }

        @NotNull
        public final Builder withMepConfig(@NotNull MEPConfig mepConfig) {
            Intrinsics.checkNotNullParameter(mepConfig, "mepConfig");
            this.mepConfig = mepConfig;
            return this;
        }

        @NotNull
        public final Builder withNewDisneyVisaLogoEnabled(boolean newDisneyVisaLogoEnabled) {
            this.newDisneyVisaLogoEnabled = newDisneyVisaLogoEnabled;
            return this;
        }

        @NotNull
        public final Builder withNoMarketingIncrementalReg(boolean hideMarketingIncrementalReg) {
            this.hideMarketingIncrementalReg = hideMarketingIncrementalReg;
            return this;
        }

        @NotNull
        public final Builder withPaymentMethodPhoneEnabled(boolean paymentMethodPhoneEnabled) {
            this.paymentMethodPhoneEnabled = paymentMethodPhoneEnabled;
            return this;
        }

        @NotNull
        public final Builder withProfileLandingRows(@NotNull ProfileLandingRows profileLandingRows) {
            Intrinsics.checkNotNullParameter(profileLandingRows, "profileLandingRows");
            this.profileLandingRows = profileLandingRows;
            return this;
        }

        @NotNull
        public final Builder withProfileMepForWebEnabled(boolean isEnabled) {
            this.isMepForWebEnabled = isEnabled;
            return this;
        }

        @NotNull
        public final Builder withProfileNavEntriesBuilderProvider(@NotNull ProfileNavEntriesBuilderProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.profileNavEntriesBuilderProvider = provider;
            return this;
        }

        @NotNull
        public final Builder withProfileQRCodeConfig(@NotNull QRCodeLinkingConfig qrCodeLinkingConfig) {
            Intrinsics.checkNotNullParameter(qrCodeLinkingConfig, "qrCodeLinkingConfig");
            this.qrCodeLinkingConfig = qrCodeLinkingConfig;
            return this;
        }

        @NotNull
        public final Builder withProfileWalletId(boolean isEnabled) {
            this.isWalletIdEnabled = isEnabled;
            return this;
        }

        @NotNull
        public final Builder withRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
            Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
            this.remoteConfiguration = remoteConfiguration;
            return this;
        }

        @NotNull
        public final Builder withResetPin(@NotNull IntentNavigationEntry resetPinNavEntry) {
            Intrinsics.checkNotNullParameter(resetPinNavEntry, "resetPinNavEntry");
            this.resetPinNavEntry = resetPinNavEntry;
            return this;
        }

        @NotNull
        public final Builder withResetPinAvailable(boolean resetPinAvailable) {
            this.resetPinAvailable = resetPinAvailable;
            return this;
        }

        @NotNull
        public final Builder withScreenRecordingEnabled(boolean screenRecordingEnabled) {
            this.screenRecordingEnabled = screenRecordingEnabled;
            return this;
        }

        @NotNull
        public final Builder withSecurityQuestions(boolean securityQuestionsSupported) {
            this.securityQuestionsSupported = securityQuestionsSupported;
            return this;
        }

        @NotNull
        public final Builder withWalletIdConfig(@NotNull WalletConfig walletConfig) {
            Intrinsics.checkNotNullParameter(walletConfig, "walletConfig");
            this.walletIdConfig = walletConfig;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u00020\n8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0003R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u00020!8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b#\u0010$R\u001c\u0010%\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0003\u001a\u0004\b(\u0010)R\u001c\u0010*\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0003\u001a\u0004\b,\u0010)¨\u0006-"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Companion;", "", "<init>", "()V", "THIRTY_SECONDS", "", "DEFAULT_LOG_LEVEL", "DEFAULT_SERVICE_TIMEOUT", "DEFAULT_VERSION", "DEFAULT_PROXY_ENABLED", "", "DEFAULT_PROXY_IP", "", "DEFAULT_PROXY_PORT", "DEFAULT_ENVIRONMENT", "DEFAULT_SECURITY_QUESTIONS_SUPPORTED", "getDEFAULT_SECURITY_QUESTIONS_SUPPORTED$annotations", "DEFAULT_HIDE_MARKETING_INCREMENTAL_REG", "DEFAULT_RESET_PIN_AVAILABLE", "DEFAULT_INTERNATIONAL_PHONE_NUMBERS_ENABLED", "DEFAULT_NEW_DISNEY_VISA_LOGO_ENABLED", "DEFAULT_PAYMENT_METHOD_PHONE_ENABLED", "DEFAULT_SCREEN_RECORDING_ENABLED", "DEFAULT_WALLET_UI_ENABLED", "DEFAULT_PROFILE_CHILD_QR_CODE_LINKING_ENABLED", "DEFAULT_PROFILE_ADULT_QR_CODE_LINKING_ENABLED", "DEFAULT_PROFILE_MEP_FOR_WEB_ENABLED", "DEFAULT_PROFILE_BAYMAX_CONFIGURATION", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "getDEFAULT_PROFILE_BAYMAX_CONFIGURATION$annotations", "getDEFAULT_PROFILE_BAYMAX_CONFIGURATION", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration$BaymaxType;", "DEFAULT_PROFILE_LANDING_ROWS", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "getDEFAULT_PROFILE_LANDING_ROWS$annotations", "getDEFAULT_PROFILE_LANDING_ROWS", "()Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "MEP_PASSES_CONFIG", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "getMEP_PASSES_CONFIG$annotations", "getMEP_PASSES_CONFIG", "()Lcom/disney/wdpro/profile_ui/MEPConfig;", "MEP_KEYS_CONFIG", "getMEP_KEYS_CONFIG$annotations", "getMEP_KEYS_CONFIG", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_PROFILE_BAYMAX_CONFIGURATION$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_PROFILE_LANDING_ROWS$annotations() {
        }

        @Deprecated(message = "willbe removed")
        public static /* synthetic */ void getDEFAULT_SECURITY_QUESTIONS_SUPPORTED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMEP_KEYS_CONFIG$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMEP_PASSES_CONFIG$annotations() {
        }

        @NotNull
        public final BaymaxType getDEFAULT_PROFILE_BAYMAX_CONFIGURATION() {
            return ProfileConfiguration.DEFAULT_PROFILE_BAYMAX_CONFIGURATION;
        }

        @NotNull
        public final ProfileLandingRows getDEFAULT_PROFILE_LANDING_ROWS() {
            return ProfileConfiguration.DEFAULT_PROFILE_LANDING_ROWS;
        }

        @NotNull
        public final MEPConfig getMEP_KEYS_CONFIG() {
            return ProfileConfiguration.MEP_KEYS_CONFIG;
        }

        @NotNull
        public final MEPConfig getMEP_PASSES_CONFIG() {
            return ProfileConfiguration.MEP_PASSES_CONFIG;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IdentityClient.IdentityVersion.values().length];
            try {
                iArr[IdentityClient.IdentityVersion.V4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdentityClient.IdentityVersion.V5.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        int i = R.array.profile_row_memberships_and_passes_header;
        MEP_PASSES_CONFIG = new MEPConfig(i, i, R.array.memberships_passes_loading_message, R.array.memberships_passes_empty_section_desc, R.array.memberships_and_passes_error_banner_message, R.array.profile_accessibility_memberships_and_passes_screen_name);
        int i2 = R.array.profile_row_memberships_and_magic_keys_header;
        MEP_KEYS_CONFIG = new MEPConfig(i2, i2, R.array.memberships_and_magic_keys_loading_message, R.array.memberships_and_magic_keys_empty_section_desc, R.array.memberships_and_magic_keys_error_banner_message, i2);
    }

    public ProfileConfiguration(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "profileConfigurationBuilder");
        this.isInternationalPhoneNumbersEnabled = true;
        this.profileLandingRows = DEFAULT_PROFILE_LANDING_ROWS;
        this.remoteConfiguration = builder.getRemoteConfiguration();
        this.appVersionUtils = builder.getAppVersionUtils();
        this.isMarketingHideInIncrementalReg = builder.getHideMarketingIncrementalReg();
        this.isResetPinAvailable = builder.getResetPinAvailable();
        setInternationalPhoneNumbersEnabled(builder.getInternationalPhoneNumbersEnabled());
        this.isNewDisneyVisaLogoEnabled = builder.getNewDisneyVisaLogoEnabled();
        this.qrCodeLinkingConfig = builder.getQrCodeLinkingConfig();
        this.isPaymentMethodPhoneEnabled = builder.getPaymentMethodPhoneEnabled();
        this.isScreenRecordingEnabled = builder.getScreenRecordingEnabled();
        this.profileBaymaxConfiguration = builder.getProfileBaymaxConfiguration();
        setProfileLandingRows(builder.getProfileLandingRows());
        this.profileNavEntriesBuilderProvider = builder.getProfileNavEntriesBuilderProvider();
        this.resetPinNavEntry = builder.getResetPinNavEntry();
        this.isWalledIdEnabled = builder.getIsWalletIdEnabled();
        this.walletIdConfig = builder.getWalletIdConfig();
        this.mepConfig = builder.getMepConfig();
        this.isMepForWebEnabled = builder.getIsMepForWebEnabled();
        this.identityVersion = builder.getIdentityVersion();
    }

    @NotNull
    public static final BaymaxType getDEFAULT_PROFILE_BAYMAX_CONFIGURATION() {
        return INSTANCE.getDEFAULT_PROFILE_BAYMAX_CONFIGURATION();
    }

    @NotNull
    public static final ProfileLandingRows getDEFAULT_PROFILE_LANDING_ROWS() {
        return INSTANCE.getDEFAULT_PROFILE_LANDING_ROWS();
    }

    @NotNull
    public static final MEPConfig getMEP_KEYS_CONFIG() {
        return INSTANCE.getMEP_KEYS_CONFIG();
    }

    @NotNull
    public static final MEPConfig getMEP_PASSES_CONFIG() {
        return INSTANCE.getMEP_PASSES_CONFIG();
    }

    private final Boolean isLowerThanAppVersion(String key) {
        String asString;
        a aVar;
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration == null || (asString = RemoteConfigurationKt.getAsString(remoteConfiguration, key)) == null || (aVar = this.appVersionUtils) == null) {
            return null;
        }
        return Boolean.valueOf(aVar.b(asString, false));
    }

    @Nullable
    public final a getAppVersionUtils() {
        return this.appVersionUtils;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final IdentityClient.IdentityVersion getIdentityVersion() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[IdentityClient.IdentityVersion.DEFAULT.ordinal()];
        if (i == 1) {
            return (Intrinsics.areEqual(isLowerThanAppVersion("minAppVersionForOneIdVersionFive"), Boolean.TRUE) || this.identityVersion == IdentityClient.IdentityVersion.V5) ? IdentityClient.IdentityVersion.V5 : IdentityClient.IdentityVersion.V4;
        }
        if (i == 2) {
            return (Intrinsics.areEqual(isLowerThanAppVersion("minAppVersionForOneIdVersionFive"), Boolean.FALSE) || this.identityVersion == IdentityClient.IdentityVersion.V4) ? IdentityClient.IdentityVersion.V4 : IdentityClient.IdentityVersion.V5;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final MEPConfig getMepConfig() {
        return this.mepConfig;
    }

    @NotNull
    public final BaymaxType getProfileBaymaxConfiguration() {
        return this.profileBaymaxConfiguration;
    }

    @NotNull
    public ProfileLandingRows getProfileLandingRows() {
        return this.profileLandingRows;
    }

    @NotNull
    public final ProfileNavEntriesBuilderProvider getProfileNavEntriesBuilderProvider() {
        return this.profileNavEntriesBuilderProvider;
    }

    @NotNull
    public final QRCodeLinkingConfig getQrCodeLinkingConfig() {
        Boolean boolIsLowerThanAppVersion = isLowerThanAppVersion("minAppVersionForProfileAdultQRCode");
        boolean zBooleanValue = boolIsLowerThanAppVersion != null ? boolIsLowerThanAppVersion.booleanValue() : this.qrCodeLinkingConfig.isAdultLinkingEnabled();
        Boolean boolIsLowerThanAppVersion2 = isLowerThanAppVersion("minAppVersionForProfileQRCode");
        return new QRCodeLinkingConfig(zBooleanValue, boolIsLowerThanAppVersion2 != null ? boolIsLowerThanAppVersion2.booleanValue() : this.qrCodeLinkingConfig.isChildLinkingEnabled());
    }

    @Nullable
    public final RemoteConfiguration getRemoteConfiguration() {
        return this.remoteConfiguration;
    }

    @Nullable
    public final IntentNavigationEntry getResetPinNavEntry() {
        return this.resetPinNavEntry;
    }

    @NotNull
    public final WalletConfig getWalletIdConfig() {
        return this.walletIdConfig;
    }

    public boolean isInternationalPhoneNumbersEnabled() {
        Boolean asBoolean;
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        return (remoteConfiguration == null || (asBoolean = RemoteConfigurationKt.getAsBoolean(remoteConfiguration, "enableInternationalPhoneNumberSupport")) == null) ? this.isInternationalPhoneNumbersEnabled : asBoolean.booleanValue();
    }

    /* JADX INFO: renamed from: isMarketingHideInIncrementalReg, reason: from getter */
    public final boolean getIsMarketingHideInIncrementalReg() {
        return this.isMarketingHideInIncrementalReg;
    }

    public final boolean isMepForWebEnabled() {
        Boolean boolIsLowerThanAppVersion = isLowerThanAppVersion("minAppVersionForMEPWeb");
        return boolIsLowerThanAppVersion != null ? boolIsLowerThanAppVersion.booleanValue() : this.isMepForWebEnabled;
    }

    public final boolean isNewDisneyVisaLogoEnabled() {
        Boolean boolIsLowerThanAppVersion = isLowerThanAppVersion("minAppVersionForDisneyVisaComplianceArtUpdate");
        return boolIsLowerThanAppVersion != null ? boolIsLowerThanAppVersion.booleanValue() : this.isNewDisneyVisaLogoEnabled;
    }

    /* JADX INFO: renamed from: isPaymentMethodPhoneEnabled, reason: from getter */
    public final boolean getIsPaymentMethodPhoneEnabled() {
        return this.isPaymentMethodPhoneEnabled;
    }

    /* JADX INFO: renamed from: isResetPinAvailable, reason: from getter */
    public final boolean getIsResetPinAvailable() {
        return this.isResetPinAvailable;
    }

    /* JADX INFO: renamed from: isScreenRecordingEnabled, reason: from getter */
    public final boolean getIsScreenRecordingEnabled() {
        return this.isScreenRecordingEnabled;
    }

    public final boolean isWalledIdEnabled() {
        Boolean boolIsLowerThanAppVersion = isLowerThanAppVersion("minAppVersionForProfileWalletUI");
        return boolIsLowerThanAppVersion != null ? boolIsLowerThanAppVersion.booleanValue() : this.isWalledIdEnabled;
    }

    public final void setAppVersionUtils(@Nullable a aVar) {
        this.appVersionUtils = aVar;
    }

    public void setInternationalPhoneNumbersEnabled(boolean z) {
        this.isInternationalPhoneNumbersEnabled = z;
    }

    public final void setMepForWebEnabled(boolean z) {
        this.isMepForWebEnabled = z;
    }

    public void setProfileLandingRows(@NotNull ProfileLandingRows profileLandingRows) {
        Intrinsics.checkNotNullParameter(profileLandingRows, "<set-?>");
        this.profileLandingRows = profileLandingRows;
    }

    public final void setRemoteConfiguration(@Nullable RemoteConfiguration remoteConfiguration) {
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setResetPinNavEntry(@Nullable IntentNavigationEntry intentNavigationEntry) {
        this.resetPinNavEntry = intentNavigationEntry;
    }
}
