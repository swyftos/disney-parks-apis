package com.disney.wdpro.profile_ui.utils;

import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.httpclient.authentication.model.ServiceError;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
import com.disney.wdpro.service.model.Profile;
import com.google.common.base.m;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u0000 22\u00020\u0001:\u00012B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u001cJ!\u0010-\u001a\u00020\t2\u0012\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0/\"\u00020\u001cH\u0002¢\u0006\u0002\u00100J\b\u00101\u001a\u00020\u001cH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R$\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0019\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0 X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R0\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020&0%@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R\u0011\u0010*\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b*\u0010\u0012¨\u00063"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/LoginRequisites;", "Ljava/io/Serializable;", ProfileBaseFragment.PROFILE_ARG, "Lcom/disney/wdpro/service/model/Profile;", "loginResponse", "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "isUserInPark", "", "<init>", "(Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Z)V", "getProfile", "()Lcom/disney/wdpro/service/model/Profile;", "setProfile", "(Lcom/disney/wdpro/service/model/Profile;)V", "value", "isMandatoryFieldsMissing", "()Z", "setMandatoryFieldsMissing", "(Z)V", "isLegalAcceptanceMissing", "setLegalAcceptanceMissing", "isIncRegistrationRequired", "setIncRegistrationRequired", "isPasswordUpgradeNeeded", "setPasswordUpgradeNeeded", "swid", "", "getSwid", "()Ljava/lang/String;", "mandatoryFieldsList", "", "getMandatoryFieldsList", "()Ljava/util/List;", "setMandatoryFieldsList", "(Ljava/util/List;)V", "", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError$ErrorEntry;", "marketingOptInErrors", "getMarketingOptInErrors", "setMarketingOptInErrors", "isMarketingOptInPromptNeeded", "isMissing", "field", "anyMissing", "fields", "", "([Ljava/lang/String;)Z", "toString", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginRequisites.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginRequisites.kt\ncom/disney/wdpro/profile_ui/utils/LoginRequisites\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,132:1\n12970#2,2:133\n*S KotlinDebug\n*F\n+ 1 LoginRequisites.kt\ncom/disney/wdpro/profile_ui/utils/LoginRequisites\n*L\n118#1:133,2\n*E\n"})
public final class LoginRequisites implements Serializable {

    @NotNull
    public static final String ADDRESSES_VALUE = "profile.addresses";

    @NotNull
    public static final String BILLING_ADDRESS_VALUE = "profile.addresses.type.BILLING";

    @NotNull
    public static final String BIRTHDATE_MISSING = "BIRTHDATE_MISSING";

    @NotNull
    public static final String NAME_MISSING_OR_INCOMPLETE = "NAME_MISSING_OR_INCOMPLETE";
    private boolean isIncRegistrationRequired;
    private boolean isLegalAcceptanceMissing;
    private boolean isMandatoryFieldsMissing;
    private boolean isPasswordUpgradeNeeded;

    @NotNull
    private List<String> mandatoryFieldsList;

    @NotNull
    private List<ServiceError.ErrorEntry> marketingOptInErrors;

    @NotNull
    private Profile profile;

    @NotNull
    private final String swid;

    public LoginRequisites(@NotNull Profile profile, @NotNull LoginResponse loginResponse, @NotNull ProfileConfiguration profileConfiguration, boolean z) {
        Intrinsics.checkNotNullParameter(profile, ProfileBaseFragment.PROFILE_ARG);
        Intrinsics.checkNotNullParameter(loginResponse, "loginResponse");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        this.profile = profile;
        this.swid = loginResponse.getSwid();
        this.mandatoryFieldsList = new ArrayList();
        this.marketingOptInErrors = CollectionsKt.emptyList();
        boolean z2 = true;
        if (loginResponse.getError() != null) {
            this.isPasswordUpgradeNeeded = !z && loginResponse.isPasswordUpgradeNeeded();
            this.isLegalAcceptanceMissing = loginResponse.isLegalAcceptanceMissing();
            this.marketingOptInErrors = loginResponse.getMarketingOptInErrors();
            if (loginResponse.isFirstNameMissing() || loginResponse.isLastNameMissing()) {
                this.mandatoryFieldsList.add(NAME_MISSING_OR_INCOMPLETE);
            }
            if (loginResponse.isDOBMissing()) {
                this.mandatoryFieldsList.add(BIRTHDATE_MISSING);
            }
            if (loginResponse.isAddressMissing()) {
                this.mandatoryFieldsList.add(ADDRESSES_VALUE);
            }
            if (loginResponse.isBillingAddressMissing()) {
                this.mandatoryFieldsList.add(BILLING_ADDRESS_VALUE);
            }
        } else {
            this.isPasswordUpgradeNeeded = false;
            this.isLegalAcceptanceMissing = false;
        }
        boolean zAnyMissing = anyMissing(NAME_MISSING_OR_INCOMPLETE, BIRTHDATE_MISSING, BILLING_ADDRESS_VALUE);
        this.isMandatoryFieldsMissing = zAnyMissing;
        if (!zAnyMissing && !this.isLegalAcceptanceMissing && !this.isPasswordUpgradeNeeded && !isMarketingOptInPromptNeeded()) {
            z2 = false;
        }
        this.isIncRegistrationRequired = z2;
    }

    private final boolean anyMissing(String... fields) {
        for (String str : fields) {
            if (isMissing(str)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    protected final List<String> getMandatoryFieldsList() {
        return this.mandatoryFieldsList;
    }

    @NotNull
    public final List<ServiceError.ErrorEntry> getMarketingOptInErrors() {
        return this.marketingOptInErrors;
    }

    @NotNull
    public final Profile getProfile() {
        return this.profile;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: isIncRegistrationRequired, reason: from getter */
    public final boolean getIsIncRegistrationRequired() {
        return this.isIncRegistrationRequired;
    }

    /* JADX INFO: renamed from: isLegalAcceptanceMissing, reason: from getter */
    public final boolean getIsLegalAcceptanceMissing() {
        return this.isLegalAcceptanceMissing;
    }

    /* JADX INFO: renamed from: isMandatoryFieldsMissing, reason: from getter */
    public final boolean getIsMandatoryFieldsMissing() {
        return this.isMandatoryFieldsMissing;
    }

    public final boolean isMarketingOptInPromptNeeded() {
        return this.marketingOptInErrors.size() > 0;
    }

    public final boolean isMissing(@NotNull String field) {
        Intrinsics.checkNotNullParameter(field, "field");
        return this.mandatoryFieldsList.contains(field);
    }

    /* JADX INFO: renamed from: isPasswordUpgradeNeeded, reason: from getter */
    public final boolean getIsPasswordUpgradeNeeded() {
        return this.isPasswordUpgradeNeeded;
    }

    protected final void setIncRegistrationRequired(boolean z) {
        this.isIncRegistrationRequired = z;
    }

    protected final void setLegalAcceptanceMissing(boolean z) {
        this.isLegalAcceptanceMissing = z;
    }

    protected final void setMandatoryFieldsList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mandatoryFieldsList = list;
    }

    protected final void setMandatoryFieldsMissing(boolean z) {
        this.isMandatoryFieldsMissing = z;
    }

    protected final void setMarketingOptInErrors(@NotNull List<ServiceError.ErrorEntry> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.marketingOptInErrors = list;
    }

    public final void setPasswordUpgradeNeeded(boolean z) {
        this.isPasswordUpgradeNeeded = z;
    }

    public final void setProfile(@NotNull Profile profile) {
        Intrinsics.checkNotNullParameter(profile, "<set-?>");
        this.profile = profile;
    }

    @NotNull
    public String toString() {
        String string = m.c(this).e("mandatoryFieldsMissing", this.isMandatoryFieldsMissing).e("legalAcceptanceMissing", this.isLegalAcceptanceMissing).e("incRegistrationRequired", this.isIncRegistrationRequired).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
