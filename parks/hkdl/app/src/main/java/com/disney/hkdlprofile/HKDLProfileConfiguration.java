package com.disney.hkdlprofile;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.Vendomatic;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 $2\u00020\u0001:\u0002$%B\u0011\b\u0014\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0010\u001a\u00020\r8VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000e\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u00020\r8F¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0015\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "", "hkdlprofileConfigurationBuilder", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration$Builder;", "<init>", "(Lcom/disney/hkdlprofile/HKDLProfileConfiguration$Builder;)V", "vendomatic", "Lcom/disney/wdpro/commons/config/Vendomatic;", "getVendomatic", "()Lcom/disney/wdpro/commons/config/Vendomatic;", "setVendomatic", "(Lcom/disney/wdpro/commons/config/Vendomatic;)V", "isMarketingHideInIncrementalReg", "", "()Z", "isResetPinAvailable", "isInternationalPhoneNumbersEnabled", "setInternationalPhoneNumbersEnabled", "(Z)V", "isNewDisneyVisaLogoEnabled", "isPaymentMethodPhoneEnabled", "isScreenRecordingEnabled", "hkdllprofileNavEntriesBuilderProvider", "Lcom/disney/hkdlprofile/HKDLProfileNavEntriesBuilderProvider;", "getHkdllprofileNavEntriesBuilderProvider", "()Lcom/disney/hkdlprofile/HKDLProfileNavEntriesBuilderProvider;", "resetPinNavEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getResetPinNavEntry", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "setResetPinNavEntry", "(Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "hkdllProfileServiceProvider", "Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "getHkdllProfileServiceProvider", "()Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "Companion", "Builder", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class HKDLProfileConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DEFAULT_ENVIRONMENT = "stage";
    public static final boolean DEFAULT_HIDE_MARKETING_INCREMENTAL_REG = false;
    public static final boolean DEFAULT_INTERNATIONAL_PHONE_NUMBERS_ENABLED = true;
    public static final int DEFAULT_LOG_LEVEL = 2;
    public static final boolean DEFAULT_NEW_DISNEY_VISA_LOGO_ENABLED = false;
    public static final boolean DEFAULT_PAYMENT_METHOD_PHONE_ENABLED = true;
    public static final boolean DEFAULT_PROXY_ENABLED = false;
    public static final String DEFAULT_PROXY_IP = "";
    public static final String DEFAULT_PROXY_PORT = "";
    public static final boolean DEFAULT_RESET_PIN_AVAILABLE = false;
    public static final boolean DEFAULT_SCREEN_RECORDING_ENABLED = false;
    public static final boolean DEFAULT_SECURITY_QUESTIONS_SUPPORTED = true;
    public static final int DEFAULT_SERVICE_TIMEOUT = 30;
    public static final int DEFAULT_VERSION = 0;
    public static final int THIRTY_SECONDS = 30;
    private final HKDLProfileServiceProvider hkdllProfileServiceProvider;
    private final HKDLProfileNavEntriesBuilderProvider hkdllprofileNavEntriesBuilderProvider;
    private boolean isInternationalPhoneNumbersEnabled;
    private final boolean isMarketingHideInIncrementalReg;
    private final boolean isNewDisneyVisaLogoEnabled;
    private final boolean isPaymentMethodPhoneEnabled;
    private final boolean isResetPinAvailable;
    private final boolean isScreenRecordingEnabled;
    private IntentNavigationEntry resetPinNavEntry;
    private Vendomatic vendomatic;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010(\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010)\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\tJ\u000e\u0010*\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\tJ\u000e\u0010,\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\tJ\u000e\u0010-\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\tJ\u000e\u0010.\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\tJ\u000e\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u001eJ\u000e\u00101\u001a\u00020\u00002\u0006\u00100\u001a\u00020\"J\b\u00102\u001a\u000203H\u0016R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u001e\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u001e\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u001e\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u001e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0004\u001a\u00020\u001e@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010#\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\"@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00064"}, d2 = {"Lcom/disney/hkdlprofile/HKDLProfileConfiguration$Builder;", "", "<init>", "()V", "value", "Lcom/disney/wdpro/commons/config/Vendomatic;", "vendomatic", "getVendomatic", "()Lcom/disney/wdpro/commons/config/Vendomatic;", "", "securityQuestionsSupported", "getSecurityQuestionsSupported$annotations", "getSecurityQuestionsSupported", "()Z", "hideMarketingIncrementalReg", "getHideMarketingIncrementalReg", "resetPinAvailable", "getResetPinAvailable", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "resetPinNavEntry", "getResetPinNavEntry", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "internationalPhoneNumbersEnabled", "getInternationalPhoneNumbersEnabled", "newDisneyVisaLogoEnabled", "getNewDisneyVisaLogoEnabled", "paymentMethodPhoneEnabled", "getPaymentMethodPhoneEnabled", "screenRecordingEnabled", "getScreenRecordingEnabled", "Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "hkdllProfileServiceProvider", "getHkdllProfileServiceProvider", "()Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "Lcom/disney/hkdlprofile/HKDLProfileNavEntriesBuilderProvider;", "hkdlprofileNavEntriesBuilderProvider", "getHkdlprofileNavEntriesBuilderProvider", "()Lcom/disney/hkdlprofile/HKDLProfileNavEntriesBuilderProvider;", "withVendomaticConfiguration", "withSecurityQuestions", "withNoMarketingIncrementalReg", "withResetPinAvailable", "withResetPin", "withInternationalPhoneNumbersEnabled", "withNewDisneyVisaLogoEnabled", "withPaymentMethodPhoneEnabled", "withScreenRecordingEnabled", "withHKDLProfileServiceProvider", "provider", "withHKDLProfileNavEntriesBuilderProvider", "build", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHKDLProfileConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLProfileConfiguration.kt\ncom/disney/hkdlprofile/HKDLProfileConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1#2:203\n*E\n"})
    public static class Builder {
        private boolean hideMarketingIncrementalReg;
        private HKDLProfileServiceProvider hkdllProfileServiceProvider;
        private HKDLProfileNavEntriesBuilderProvider hkdlprofileNavEntriesBuilderProvider;
        private boolean newDisneyVisaLogoEnabled;
        private boolean resetPinAvailable;
        private IntentNavigationEntry resetPinNavEntry;
        private boolean screenRecordingEnabled;
        private Vendomatic vendomatic;
        private boolean securityQuestionsSupported = true;
        private boolean internationalPhoneNumbersEnabled = true;
        private boolean paymentMethodPhoneEnabled = true;

        @Deprecated(message = "will be removed")
        public static /* synthetic */ void getSecurityQuestionsSupported$annotations() {
        }

        public HKDLProfileConfiguration build() {
            return new HKDLProfileConfiguration(this);
        }

        public final boolean getHideMarketingIncrementalReg() {
            return this.hideMarketingIncrementalReg;
        }

        public final HKDLProfileServiceProvider getHkdllProfileServiceProvider() {
            HKDLProfileServiceProvider hKDLProfileServiceProvider = this.hkdllProfileServiceProvider;
            if (hKDLProfileServiceProvider != null) {
                return hKDLProfileServiceProvider;
            }
            Intrinsics.throwUninitializedPropertyAccessException("hkdllProfileServiceProvider");
            return null;
        }

        public final HKDLProfileNavEntriesBuilderProvider getHkdlprofileNavEntriesBuilderProvider() {
            HKDLProfileNavEntriesBuilderProvider hKDLProfileNavEntriesBuilderProvider = this.hkdlprofileNavEntriesBuilderProvider;
            if (hKDLProfileNavEntriesBuilderProvider != null) {
                return hKDLProfileNavEntriesBuilderProvider;
            }
            Intrinsics.throwUninitializedPropertyAccessException("hkdlprofileNavEntriesBuilderProvider");
            return null;
        }

        public final boolean getInternationalPhoneNumbersEnabled() {
            return this.internationalPhoneNumbersEnabled;
        }

        public final boolean getNewDisneyVisaLogoEnabled() {
            return this.newDisneyVisaLogoEnabled;
        }

        public final boolean getPaymentMethodPhoneEnabled() {
            return this.paymentMethodPhoneEnabled;
        }

        public final boolean getResetPinAvailable() {
            return this.resetPinAvailable;
        }

        public final IntentNavigationEntry getResetPinNavEntry() {
            return this.resetPinNavEntry;
        }

        public final boolean getScreenRecordingEnabled() {
            return this.screenRecordingEnabled;
        }

        public final boolean getSecurityQuestionsSupported() {
            return this.securityQuestionsSupported;
        }

        public final Vendomatic getVendomatic() {
            return this.vendomatic;
        }

        public final Builder withHKDLProfileNavEntriesBuilderProvider(HKDLProfileNavEntriesBuilderProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.hkdlprofileNavEntriesBuilderProvider = provider;
            return this;
        }

        public final Builder withHKDLProfileServiceProvider(HKDLProfileServiceProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.hkdllProfileServiceProvider = provider;
            return this;
        }

        public final Builder withInternationalPhoneNumbersEnabled(boolean internationalPhoneNumbersEnabled) {
            this.internationalPhoneNumbersEnabled = internationalPhoneNumbersEnabled;
            return this;
        }

        public final Builder withNewDisneyVisaLogoEnabled(boolean newDisneyVisaLogoEnabled) {
            this.newDisneyVisaLogoEnabled = newDisneyVisaLogoEnabled;
            return this;
        }

        public final Builder withNoMarketingIncrementalReg(boolean hideMarketingIncrementalReg) {
            this.hideMarketingIncrementalReg = hideMarketingIncrementalReg;
            return this;
        }

        public final Builder withPaymentMethodPhoneEnabled(boolean paymentMethodPhoneEnabled) {
            this.paymentMethodPhoneEnabled = paymentMethodPhoneEnabled;
            return this;
        }

        public final Builder withResetPin(IntentNavigationEntry resetPinNavEntry) {
            Intrinsics.checkNotNullParameter(resetPinNavEntry, "resetPinNavEntry");
            this.resetPinNavEntry = resetPinNavEntry;
            return this;
        }

        public final Builder withResetPinAvailable(boolean resetPinAvailable) {
            this.resetPinAvailable = resetPinAvailable;
            return this;
        }

        public final Builder withScreenRecordingEnabled(boolean screenRecordingEnabled) {
            this.screenRecordingEnabled = screenRecordingEnabled;
            return this;
        }

        public final Builder withSecurityQuestions(boolean securityQuestionsSupported) {
            this.securityQuestionsSupported = securityQuestionsSupported;
            return this;
        }

        public final Builder withVendomaticConfiguration(Vendomatic vendomatic) {
            Intrinsics.checkNotNullParameter(vendomatic, "vendomatic");
            this.vendomatic = vendomatic;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u00020\n8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0003R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlprofile/HKDLProfileConfiguration$Companion;", "", "<init>", "()V", "THIRTY_SECONDS", "", "DEFAULT_LOG_LEVEL", "DEFAULT_SERVICE_TIMEOUT", "DEFAULT_VERSION", "DEFAULT_PROXY_ENABLED", "", "DEFAULT_PROXY_IP", "", "DEFAULT_PROXY_PORT", "DEFAULT_ENVIRONMENT", "DEFAULT_SECURITY_QUESTIONS_SUPPORTED", "getDEFAULT_SECURITY_QUESTIONS_SUPPORTED$annotations", "DEFAULT_HIDE_MARKETING_INCREMENTAL_REG", "DEFAULT_RESET_PIN_AVAILABLE", "DEFAULT_INTERNATIONAL_PHONE_NUMBERS_ENABLED", "DEFAULT_NEW_DISNEY_VISA_LOGO_ENABLED", "DEFAULT_PAYMENT_METHOD_PHONE_ENABLED", "DEFAULT_SCREEN_RECORDING_ENABLED", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Deprecated(message = "willbe removed")
        public static /* synthetic */ void getDEFAULT_SECURITY_QUESTIONS_SUPPORTED$annotations() {
        }

        private Companion() {
        }
    }

    protected HKDLProfileConfiguration(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "hkdlprofileConfigurationBuilder");
        this.isInternationalPhoneNumbersEnabled = true;
        this.vendomatic = builder.getVendomatic();
        this.isMarketingHideInIncrementalReg = builder.getHideMarketingIncrementalReg();
        this.isResetPinAvailable = builder.getResetPinAvailable();
        setInternationalPhoneNumbersEnabled(builder.getInternationalPhoneNumbersEnabled());
        this.isNewDisneyVisaLogoEnabled = builder.getNewDisneyVisaLogoEnabled();
        this.isPaymentMethodPhoneEnabled = builder.getPaymentMethodPhoneEnabled();
        this.isScreenRecordingEnabled = builder.getScreenRecordingEnabled();
        this.hkdllprofileNavEntriesBuilderProvider = builder.getHkdlprofileNavEntriesBuilderProvider();
        this.resetPinNavEntry = builder.getResetPinNavEntry();
        this.hkdllProfileServiceProvider = builder.getHkdllProfileServiceProvider();
    }

    public final HKDLProfileServiceProvider getHkdllProfileServiceProvider() {
        return this.hkdllProfileServiceProvider;
    }

    public final HKDLProfileNavEntriesBuilderProvider getHkdllprofileNavEntriesBuilderProvider() {
        return this.hkdllprofileNavEntriesBuilderProvider;
    }

    public final IntentNavigationEntry getResetPinNavEntry() {
        return this.resetPinNavEntry;
    }

    public final Vendomatic getVendomatic() {
        return this.vendomatic;
    }

    public boolean isInternationalPhoneNumbersEnabled() {
        Vendomatic vendomatic = this.vendomatic;
        return vendomatic != null ? vendomatic.isInternationalPhoneNumberEnabled() : this.isInternationalPhoneNumbersEnabled;
    }

    /* JADX INFO: renamed from: isMarketingHideInIncrementalReg, reason: from getter */
    public final boolean getIsMarketingHideInIncrementalReg() {
        return this.isMarketingHideInIncrementalReg;
    }

    public final boolean isNewDisneyVisaLogoEnabled() {
        Vendomatic vendomatic = this.vendomatic;
        return vendomatic != null ? vendomatic.isDisneyVisaComplianceArtUpdateEnabled() : this.isNewDisneyVisaLogoEnabled;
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

    public void setInternationalPhoneNumbersEnabled(boolean z) {
        this.isInternationalPhoneNumbersEnabled = z;
    }

    public final void setResetPinNavEntry(IntentNavigationEntry intentNavigationEntry) {
        this.resetPinNavEntry = intentNavigationEntry;
    }

    public final void setVendomatic(Vendomatic vendomatic) {
        this.vendomatic = vendomatic;
    }
}
