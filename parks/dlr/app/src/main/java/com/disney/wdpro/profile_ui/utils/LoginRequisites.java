package com.disney.wdpro.profile_ui.utils;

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

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 72\u00020\u0001:\u00017B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\b2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010!\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R*\u0010#\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\"\u0010%\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001d\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u0017\u0010'\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0015R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0*8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R6\u00103\u001a\b\u0012\u0004\u0012\u000202012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u000202018\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010,\u001a\u0004\b4\u0010.\"\u0004\b5\u00100R\u0011\u00106\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b6\u0010\u001e¨\u00068"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/LoginRequisites;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/service/model/Profile;", ProfileBaseFragment.PROFILE_ARG, "Lcom/disney/wdpro/httpclient/authentication/model/e;", "loginResponse", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "", "isUserInPark", "<init>", "(Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/httpclient/authentication/model/e;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Z)V", "", "", "fields", "anyMissing", "([Ljava/lang/String;)Z", "field", "isMissing", "(Ljava/lang/String;)Z", "toString", "()Ljava/lang/String;", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "()Lcom/disney/wdpro/service/model/Profile;", "setProfile", "(Lcom/disney/wdpro/service/model/Profile;)V", "value", "isMandatoryFieldsMissing", "Z", "()Z", "setMandatoryFieldsMissing", "(Z)V", "isLegalAcceptanceMissing", "setLegalAcceptanceMissing", "isIncRegistrationRequired", "setIncRegistrationRequired", "isPasswordUpgradeNeeded", "setPasswordUpgradeNeeded", "swid", "Ljava/lang/String;", "getSwid", "", "mandatoryFieldsList", "Ljava/util/List;", "getMandatoryFieldsList", "()Ljava/util/List;", "setMandatoryFieldsList", "(Ljava/util/List;)V", "", "Lcom/disney/wdpro/httpclient/authentication/model/f$b;", "marketingOptInErrors", "getMarketingOptInErrors", "setMarketingOptInErrors", "isMarketingOptInPromptNeeded", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    private List<com.disney.wdpro.httpclient.authentication.model.f.b> marketingOptInErrors;

    @NotNull
    private Profile profile;

    @NotNull
    private final String swid;

    public LoginRequisites(@NotNull Profile profile, @NotNull com.disney.wdpro.httpclient.authentication.model.e eVar, @NotNull ProfileConfiguration profileConfiguration, boolean z) {
        Intrinsics.checkNotNullParameter(profile, ProfileBaseFragment.PROFILE_ARG);
        Intrinsics.checkNotNullParameter(eVar, "loginResponse");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        this.profile = profile;
        this.swid = eVar.i();
        this.mandatoryFieldsList = new ArrayList();
        this.marketingOptInErrors = CollectionsKt.emptyList();
        boolean z2 = true;
        if (eVar.d() != null) {
            this.isPasswordUpgradeNeeded = !z && eVar.w();
            this.isLegalAcceptanceMissing = eVar.v();
            this.marketingOptInErrors = eVar.g();
            if (eVar.s() || eVar.t()) {
                this.mandatoryFieldsList.add(NAME_MISSING_OR_INCOMPLETE);
            }
            if (eVar.r()) {
                this.mandatoryFieldsList.add(BIRTHDATE_MISSING);
            }
            if (eVar.o()) {
                this.mandatoryFieldsList.add(ADDRESSES_VALUE);
            }
            if (eVar.q()) {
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
    public final List<com.disney.wdpro.httpclient.authentication.model.f.b> getMarketingOptInErrors() {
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

    protected final void setMarketingOptInErrors(@NotNull List<com.disney.wdpro.httpclient.authentication.model.f.b> list) {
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
