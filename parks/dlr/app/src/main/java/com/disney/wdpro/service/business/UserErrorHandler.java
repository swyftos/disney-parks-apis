package com.disney.wdpro.service.business;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bf\u0018\u0000 \u00072\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/service/business/UserErrorHandler;", "", "CredentialsException", "UserAlreadyExistException", "InvalidValueFilthyException", "InvalidAddressException", "IncrementalRegistrationKidException", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UserErrorHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String INPUT_BILLING_ADDRESS_ERROR = "profile.addresses.type.BILLING";

    @NotNull
    public static final String INPUT_LEGAL_ERROR_DLR = "DLR-NGE-TOU";

    @NotNull
    public static final String INPUT_LEGAL_ERROR_WDW = "WDW-NGE-TOU";

    @NotNull
    public static final String INPUT_MARKETING_FAMILY_SITES_ERROR = "WDIGFamilySites";

    @NotNull
    public static final String INPUT_PROFILE_ERROR = "profile.email";

    @NotNull
    public static final String INPUT_PROFILE_LAST_NAME = "profile.lastName";

    @NotNull
    public static final String INPUT_SHIPPING_ADDRESS_ERROR = "profile.addresses.type.SHIPPING";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/business/UserErrorHandler$Companion;", "", "<init>", "()V", "INPUT_BILLING_ADDRESS_ERROR", "", "INPUT_SHIPPING_ADDRESS_ERROR", "INPUT_PROFILE_ERROR", "INPUT_PROFILE_LAST_NAME", "INPUT_MARKETING_FAMILY_SITES_ERROR", "INPUT_LEGAL_ERROR_DLR", "INPUT_LEGAL_ERROR_WDW", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String INPUT_BILLING_ADDRESS_ERROR = "profile.addresses.type.BILLING";

        @NotNull
        public static final String INPUT_LEGAL_ERROR_DLR = "DLR-NGE-TOU";

        @NotNull
        public static final String INPUT_LEGAL_ERROR_WDW = "WDW-NGE-TOU";

        @NotNull
        public static final String INPUT_MARKETING_FAMILY_SITES_ERROR = "WDIGFamilySites";

        @NotNull
        public static final String INPUT_PROFILE_ERROR = "profile.email";

        @NotNull
        public static final String INPUT_PROFILE_LAST_NAME = "profile.lastName";

        @NotNull
        public static final String INPUT_SHIPPING_ADDRESS_ERROR = "profile.addresses.type.SHIPPING";

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/service/business/UserErrorHandler$CredentialsException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class CredentialsException extends Exception {
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u000b2\u00060\u0001j\u0002`\u0002:\u0001\u000bB\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/business/UserErrorHandler$IncrementalRegistrationKidException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "inputNames", "", "", "<init>", "(Ljava/util/List;)V", "isIncrementalRegistrationUpdateKidError", "", "()Z", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class IncrementalRegistrationKidException extends Exception {
        private static final long serialVersionUID = 1;

        @NotNull
        private final List<String> inputNames;

        public IncrementalRegistrationKidException(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "inputNames");
            this.inputNames = list;
        }

        public final boolean isIncrementalRegistrationUpdateKidError() {
            if (this.inputNames.contains("profile.addresses.type.BILLING") && this.inputNames.contains("profile.email") && this.inputNames.contains("profile.lastName") && this.inputNames.contains("WDIGFamilySites")) {
                return this.inputNames.contains("DLR-NGE-TOU") || this.inputNames.contains("WDW-NGE-TOU");
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \f2\u00060\u0001j\u0002`\u0002:\u0001\fB\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u000b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\n¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/service/business/UserErrorHandler$InvalidAddressException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "inputNames", "", "", "<init>", "(Ljava/util/List;)V", "isBillingAddressError", "", "()Z", "isShippingAddressError", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidAddressException extends Exception {
        private static final long serialVersionUID = 1;

        @NotNull
        private final List<String> inputNames;

        public InvalidAddressException(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "inputNames");
            this.inputNames = list;
        }

        public final boolean isBillingAddressError() {
            return this.inputNames.contains("profile.addresses.type.BILLING");
        }

        public final boolean isShippingAddressError() {
            return this.inputNames.contains("profile.addresses.type.SHIPPING");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/service/business/UserErrorHandler$InvalidValueFilthyException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidValueFilthyException extends Exception {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/service/business/UserErrorHandler$UserAlreadyExistException;", "Lcom/disney/wdpro/service/business/UserErrorHandler$CredentialsException;", "<init>", "()V", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UserAlreadyExistException extends CredentialsException {
    }
}
