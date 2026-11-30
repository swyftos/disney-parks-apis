package com.disney.wdpro.httpclient.authentication.model;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.httpclient.h0;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b3\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0004NOPMB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0013\u0010%\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0013\u0010'\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0013\u0010)\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b(\u0010$R\u0011\u0010+\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b*\u0010$R\u0013\u0010-\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b,\u0010$R\u0013\u0010/\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b.\u0010$R\u0013\u00101\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b0\u0010$R\u0013\u00103\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b2\u0010$R\u0013\u00105\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b4\u0010$R\u0013\u00107\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b6\u0010$R\u0013\u00109\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b8\u0010$R\u0013\u0010;\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b:\u0010$R\u0013\u0010=\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b<\u0010$R\u0011\u0010>\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b>\u0010\u0012R\u0011\u0010?\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b?\u0010\u0012R\u0011\u0010@\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b@\u0010\u0012R\u0011\u0010A\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bA\u0010\u0012R\u0011\u0010B\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bB\u0010\u0012R\u0011\u0010C\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bC\u0010\u0012R\u0011\u0010D\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bD\u0010\u0012R\u0011\u0010E\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bE\u0010\u0012R\u0011\u0010F\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bF\u0010\u0012R\u0011\u0010G\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bG\u0010\u0012R\u0011\u0010H\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bH\u0010\u0012R\u0011\u0010I\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bI\u0010\u0012R\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8F¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "Lcom/disney/wdpro/httpclient/h0;", "Ljava/io/Serializable;", "<init>", "()V", "", "code", "", "hasErrorByCode", "(Ljava/lang/String;)Z", "", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError$ErrorEntry;", "filterErrorsByCode", "(Ljava/lang/String;)Ljava/util/List;", "inputName", "hasErrorByInputName", "(Ljava/lang/String;Ljava/lang/String;)Z", "hasWrongCredentials", "()Z", "areMandatoryFieldsMissing", "getErrorByCode", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/ServiceError$ErrorEntry;", "getErrorByInputName", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/ServiceError$ErrorEntry;", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "toUserBaseProfile", "()Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse$InnerData;", "data", "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse$InnerData;", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", ResortConfigurationModel.ERROR_KEY, "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "getError", "()Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "getAccessToken", "()Ljava/lang/String;", "accessToken", "getAccessTokenTTL", "accessTokenTTL", "getRefreshToken", "refreshToken", "getSwid", "swid", "getEmail", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "getTitle", "title", "getFirstName", "firstName", "getMiddleName", "middleName", "getLastName", "lastName", "getSuffix", "suffix", "getAgeBand", "ageBand", "getCharacterVal", "characterVal", "getJwt", "jwt", "isAuthenticated", "isAccountLocked", "isAccountSecurityLocked", "isGatedAgeBand", "isPasswordUpgradeNeeded", "isLegalAcceptanceMissing", "isFirstNameMissing", "isLastNameMissing", "isDOBMissing", "isAddressMissing", "isBillingAddressMissing", "isMarketingOptInPromptNeeded", "getMarketingOptInErrors", "()Ljava/util/List;", "marketingOptInErrors", "Companion", "Token", "InnerProfile", "InnerData", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginResponse.kt\ncom/disney/wdpro/httpclient/authentication/model/LoginResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n774#2:296\n865#2,2:297\n*S KotlinDebug\n*F\n+ 1 LoginResponse.kt\ncom/disney/wdpro/httpclient/authentication/model/LoginResponse\n*L\n179#1:296\n179#1:297,2\n*E\n"})
public final class LoginResponse extends h0 implements Serializable {

    @NotNull
    private static final String ACCOUNT_LOCKED_OUT = "AUTHORIZATION_ACCOUNT_LOCKED_OUT";

    @NotNull
    private static final String ACCOUNT_SECURITY_LOCKED_OUT = "AUTHORIZATION_ACCOUNT_SECURITY_LOCKED_OUT";

    @NotNull
    public static final String ADDRESSES_VALUE = "profile.addresses";

    @NotNull
    private static final String ADULT = "ADULT";

    @NotNull
    private static final String AUTHORIZATION_CREDENTIALS = "AUTHORIZATION_CREDENTIALS";

    @NotNull
    public static final String BILLING_ADDRESS_VALUE = "profile.addresses.type.BILLING";

    @NotNull
    public static final String DATE_OF_BIRTH_VALUE = "profile.dateOfBirth";

    @NotNull
    public static final String FIRST_NAME_VALUE = "profile.firstName";

    @NotNull
    private static final String GUEST_GATED_AGEBAND = "GUEST_GATED_AGEBAND";

    @NotNull
    private static final String INPUT_PASSWORD_MISSING_CHARS_CODE = "INVALID_VALUE_PASSWORD_MISSING_EXPECTED_CHARS";

    @NotNull
    private static final String INVALID_VALUE_PASSWORD_SIZE = "INVALID_VALUE_PASSWORD_SIZE";

    @NotNull
    private static final String INVALID_VALUE_PASSWORD_TOO_COMMON = "INVALID_VALUE_PASSWORD_TOO_COMMON";

    @NotNull
    public static final String LAST_NAME_VALUE = "profile.lastName";

    @NotNull
    private static final String LEGAL_CODE = "PPU_LEGAL";

    @NotNull
    private static final String MISSING_VALUE = "MISSING_VALUE";

    @NotNull
    private static final String PPU_MARKETING_ERROR = "PPU_MARKETING";

    @NotNull
    private static final String PPU_SECURITY_ERROR = "PPU_SECURITY";
    private static final long serialVersionUID = 1;

    @Nullable
    private final InnerData data;

    @Nullable
    private final ServiceError error;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000bR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u0013\u0010 \u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0013\u0010\"\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b#\u0010\u000b¨\u0006%"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse$InnerData;", "Ljava/io/Serializable;", "<init>", "()V", CreditCardViewModel.SESSION_TOKEN, "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse$Token;", "profile", "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse$InnerProfile;", "jwt", "", "getJwt", "()Ljava/lang/String;", "accessToken", "getAccessToken", "refreshToken", "getRefreshToken", "tTL", "getTTL", "swid", "getSwid", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "getEmail", "title", "getTitle", "firstName", "getFirstName", "middleName", "getMiddleName", "lastName", "getLastName", "suffix", "getSuffix", "ageBand", "getAgeBand", "characterVal", "getCharacterVal", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InnerData implements Serializable {
        private static final long serialVersionUID = 1;

        @Nullable
        private final String jwt;

        @Nullable
        private final InnerProfile profile;

        @Nullable
        private final Token token;

        @Nullable
        public final String getAccessToken() {
            Token token = this.token;
            if (token != null) {
                return token.getAccessToken();
            }
            return null;
        }

        @Nullable
        public final String getAgeBand() {
            InnerProfile innerProfile = this.profile;
            if (innerProfile != null) {
                return innerProfile.getAgeBand();
            }
            return null;
        }

        @Nullable
        public final String getCharacterVal() {
            InnerProfile innerProfile = this.profile;
            if (innerProfile != null) {
                return innerProfile.getCharacterVal();
            }
            return null;
        }

        @Nullable
        public final String getEmail() {
            InnerProfile innerProfile = this.profile;
            if (innerProfile != null) {
                return innerProfile.getEmail();
            }
            return null;
        }

        @Nullable
        public final String getFirstName() {
            InnerProfile innerProfile = this.profile;
            if (innerProfile != null) {
                return innerProfile.getFirstName();
            }
            return null;
        }

        @Nullable
        public final String getJwt() {
            return this.jwt;
        }

        @Nullable
        public final String getLastName() {
            InnerProfile innerProfile = this.profile;
            if (innerProfile != null) {
                return innerProfile.getLastName();
            }
            return null;
        }

        @Nullable
        public final String getMiddleName() {
            InnerProfile innerProfile = this.profile;
            if (innerProfile != null) {
                return innerProfile.getMiddleName();
            }
            return null;
        }

        @Nullable
        public final String getRefreshToken() {
            Token token = this.token;
            if (token != null) {
                return token.getRefreshToken();
            }
            return null;
        }

        @Nullable
        public final String getSuffix() {
            InnerProfile innerProfile = this.profile;
            if (innerProfile != null) {
                return innerProfile.getSuffix();
            }
            return null;
        }

        @Nullable
        public final String getSwid() {
            InnerProfile innerProfile = this.profile;
            if (innerProfile != null) {
                return innerProfile.getSwid();
            }
            return null;
        }

        @Nullable
        public final String getTTL() {
            Token token = this.token;
            if (token != null) {
                return token.getTtl();
            }
            return null;
        }

        @Nullable
        public final String getTitle() {
            InnerProfile innerProfile = this.profile;
            if (innerProfile != null) {
                return innerProfile.getTitle();
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\t¨\u0006#"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse$InnerProfile;", "Ljava/io/Serializable;", "<init>", "()V", "swid", "", "getSwid", "()Ljava/lang/String;", "setSwid", "(Ljava/lang/String;)V", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "getEmail", "setEmail", "title", "getTitle", "setTitle", "firstName", "getFirstName", "setFirstName", "middleName", "getMiddleName", "setMiddleName", "lastName", "getLastName", "setLastName", "suffix", "getSuffix", "setSuffix", "ageBand", "getAgeBand", "setAgeBand", "characterVal", "getCharacterVal", "setCharacterVal", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InnerProfile implements Serializable {
        private static final long serialVersionUID = 1;

        @Nullable
        private String ageBand;

        @Nullable
        private String characterVal;

        @Nullable
        private String email;

        @Nullable
        private String firstName;

        @Nullable
        private String lastName;

        @Nullable
        private String middleName;

        @Nullable
        private String suffix;

        @Nullable
        private String swid;

        @Nullable
        private String title;

        @Nullable
        public final String getAgeBand() {
            return this.ageBand;
        }

        @Nullable
        public final String getCharacterVal() {
            return this.characterVal;
        }

        @Nullable
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        public final String getFirstName() {
            return this.firstName;
        }

        @Nullable
        public final String getLastName() {
            return this.lastName;
        }

        @Nullable
        public final String getMiddleName() {
            return this.middleName;
        }

        @Nullable
        public final String getSuffix() {
            return this.suffix;
        }

        @Nullable
        public final String getSwid() {
            return this.swid;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public final void setAgeBand(@Nullable String str) {
            this.ageBand = str;
        }

        public final void setCharacterVal(@Nullable String str) {
            this.characterVal = str;
        }

        public final void setEmail(@Nullable String str) {
            this.email = str;
        }

        public final void setFirstName(@Nullable String str) {
            this.firstName = str;
        }

        public final void setLastName(@Nullable String str) {
            this.lastName = str;
        }

        public final void setMiddleName(@Nullable String str) {
            this.middleName = str;
        }

        public final void setSuffix(@Nullable String str) {
            this.suffix = str;
        }

        public final void setSwid(@Nullable String str) {
            this.swid = str;
        }

        public final void setTitle(@Nullable String str) {
            this.title = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse$Token;", "Ljava/io/Serializable;", "<init>", "()V", "accessToken", "", "getAccessToken", "()Ljava/lang/String;", "setAccessToken", "(Ljava/lang/String;)V", "refreshToken", "getRefreshToken", "setRefreshToken", "ttl", "getTtl", "setTtl", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Token implements Serializable {
        private static final long serialVersionUID = 1;

        @SerializedName(alternate = {"accessToken"}, value = "access_token")
        @Nullable
        private String accessToken;

        @SerializedName(alternate = {"refreshToken"}, value = "refresh_token")
        @Nullable
        private String refreshToken;

        @Nullable
        private String ttl;

        @Nullable
        public final String getAccessToken() {
            return this.accessToken;
        }

        @Nullable
        public final String getRefreshToken() {
            return this.refreshToken;
        }

        @Nullable
        public final String getTtl() {
            return this.ttl;
        }

        public final void setAccessToken(@Nullable String str) {
            this.accessToken = str;
        }

        public final void setRefreshToken(@Nullable String str) {
            this.refreshToken = str;
        }

        public final void setTtl(@Nullable String str) {
            this.ttl = str;
        }
    }

    private final List<ServiceError.ErrorEntry> filterErrorsByCode(String code) {
        List<ServiceError.ErrorEntry> errors;
        ServiceError serviceError = this.error;
        if (serviceError == null || (errors = serviceError.getErrors()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : errors) {
            if (Intrinsics.areEqual(((ServiceError.ErrorEntry) obj).getCode(), code)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final boolean hasErrorByCode(String code) {
        return getErrorByCode(code) != null;
    }

    private final boolean hasErrorByInputName(String code, String inputName) {
        return getErrorByInputName(code, inputName) != null;
    }

    public final boolean areMandatoryFieldsMissing() {
        return isFirstNameMissing() || isLastNameMissing() || isDOBMissing() || isLegalAcceptanceMissing() || isPasswordUpgradeNeeded() || isBillingAddressMissing() || isMarketingOptInPromptNeeded();
    }

    @Nullable
    public final String getAccessToken() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getAccessToken();
        }
        return null;
    }

    @Nullable
    public final String getAccessTokenTTL() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getTTL();
        }
        return null;
    }

    @Nullable
    public final String getAgeBand() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getAgeBand();
        }
        return null;
    }

    @Nullable
    public final String getCharacterVal() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getCharacterVal();
        }
        return null;
    }

    @Nullable
    public final String getEmail() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getEmail();
        }
        return null;
    }

    @Nullable
    public final ServiceError getError() {
        return this.error;
    }

    @Nullable
    public final ServiceError.ErrorEntry getErrorByCode(@NotNull String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        ServiceError serviceError = this.error;
        if (serviceError != null) {
            return serviceError.getErrorByCode(code);
        }
        return null;
    }

    @Nullable
    public final ServiceError.ErrorEntry getErrorByInputName(@NotNull String code, @NotNull String inputName) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        ServiceError serviceError = this.error;
        if (serviceError != null) {
            return serviceError.getErrorByInputName(code, inputName);
        }
        return null;
    }

    @Nullable
    public final String getFirstName() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getFirstName();
        }
        return null;
    }

    @Nullable
    public final String getJwt() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getJwt();
        }
        return null;
    }

    @Nullable
    public final String getLastName() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getLastName();
        }
        return null;
    }

    @NotNull
    public final List<ServiceError.ErrorEntry> getMarketingOptInErrors() {
        return filterErrorsByCode(PPU_MARKETING_ERROR);
    }

    @Nullable
    public final String getMiddleName() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getMiddleName();
        }
        return null;
    }

    @Nullable
    public final String getRefreshToken() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getRefreshToken();
        }
        return null;
    }

    @Nullable
    public final String getSuffix() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getSuffix();
        }
        return null;
    }

    @NotNull
    public final String getSwid() {
        String swid;
        InnerData innerData = this.data;
        return (innerData == null || (swid = innerData.getSwid()) == null) ? "" : swid;
    }

    @Nullable
    public final String getTitle() {
        InnerData innerData = this.data;
        if (innerData != null) {
            return innerData.getTitle();
        }
        return null;
    }

    public final boolean hasWrongCredentials() {
        return hasErrorByCode(AUTHORIZATION_CREDENTIALS);
    }

    public final boolean isAccountLocked() {
        return hasErrorByCode(ACCOUNT_LOCKED_OUT);
    }

    public final boolean isAccountSecurityLocked() {
        return hasErrorByCode(ACCOUNT_SECURITY_LOCKED_OUT);
    }

    public final boolean isAddressMissing() {
        return hasErrorByInputName(MISSING_VALUE, ADDRESSES_VALUE);
    }

    public final boolean isAuthenticated() {
        return (getAccessToken() == null || getRefreshToken() == null || getSwid() == null) ? false : true;
    }

    public final boolean isBillingAddressMissing() {
        return hasErrorByInputName(MISSING_VALUE, BILLING_ADDRESS_VALUE);
    }

    public final boolean isDOBMissing() {
        return hasErrorByInputName(MISSING_VALUE, DATE_OF_BIRTH_VALUE);
    }

    public final boolean isFirstNameMissing() {
        return hasErrorByInputName(MISSING_VALUE, FIRST_NAME_VALUE);
    }

    public final boolean isGatedAgeBand() {
        return hasErrorByCode(GUEST_GATED_AGEBAND);
    }

    public final boolean isLastNameMissing() {
        return hasErrorByInputName(MISSING_VALUE, LAST_NAME_VALUE);
    }

    public final boolean isLegalAcceptanceMissing() {
        return hasErrorByCode(LEGAL_CODE);
    }

    public final boolean isMarketingOptInPromptNeeded() {
        return hasErrorByCode(PPU_MARKETING_ERROR);
    }

    public final boolean isPasswordUpgradeNeeded() {
        return hasErrorByCode(PPU_SECURITY_ERROR) || hasErrorByCode(INPUT_PASSWORD_MISSING_CHARS_CODE) || hasErrorByCode(INVALID_VALUE_PASSWORD_TOO_COMMON) || hasErrorByCode(INVALID_VALUE_PASSWORD_SIZE);
    }

    @NotNull
    public final UserBaseProfile toUserBaseProfile() {
        return new UserBaseProfile.Builder().swid(getSwid()).title(getTitle()).firstName(getFirstName()).middleName(getMiddleName()).lastName(getLastName()).suffix(getSuffix()).adult(Intrinsics.areEqual(ADULT, getAgeBand())).characterVal(getCharacterVal()).build();
    }
}
