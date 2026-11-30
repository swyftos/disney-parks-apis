package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0017\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/ActivationStrings;", "", ResortConfigurationModel.ACCEPTANCE_HEADER_KEY, "", ResortConfigurationModel.ACCEPTANCE_MESSAGE_KEY, ResortConfigurationModel.ACCEPTANCE_MESSAGE_HYPER_LINK_KEY, ResortConfigurationModel.NON_DTR_ELIGIBLE_KEY, ResortConfigurationModel.NON_DTR_ELIGIBLE_ACCESSIBILITY_KEY, ResortConfigurationModel.OPT_IN_AGREE_BUTTON_KEY, ResortConfigurationModel.OPT_IN_DISAGREE_BUTTON_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAcceptanceHeader", "()Ljava/lang/String;", "getAcceptanceMessage", "getAcceptanceMessageHyperlink", "getNonDtrEligible", "getNonDtrEligibleAccessibilityLabel", "getOptInAgreeButton", "getOptInDisagreeButton", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ActivationStrings {

    @Nullable
    private final String acceptanceHeader;

    @Nullable
    private final String acceptanceMessage;

    @Nullable
    private final String acceptanceMessageHyperlink;

    @Nullable
    private final String nonDtrEligible;

    @Nullable
    private final String nonDtrEligibleAccessibilityLabel;

    @Nullable
    private final String optInAgreeButton;

    @Nullable
    private final String optInDisagreeButton;

    public ActivationStrings(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.acceptanceHeader = str;
        this.acceptanceMessage = str2;
        this.acceptanceMessageHyperlink = str3;
        this.nonDtrEligible = str4;
        this.nonDtrEligibleAccessibilityLabel = str5;
        this.optInAgreeButton = str6;
        this.optInDisagreeButton = str7;
    }

    @Nullable
    public String getAcceptanceHeader() {
        return this.acceptanceHeader;
    }

    @Nullable
    public String getAcceptanceMessage() {
        return this.acceptanceMessage;
    }

    @Nullable
    public String getAcceptanceMessageHyperlink() {
        return this.acceptanceMessageHyperlink;
    }

    @Nullable
    public String getNonDtrEligible() {
        return this.nonDtrEligible;
    }

    @Nullable
    public String getNonDtrEligibleAccessibilityLabel() {
        return this.nonDtrEligibleAccessibilityLabel;
    }

    @Nullable
    public String getOptInAgreeButton() {
        return this.optInAgreeButton;
    }

    @Nullable
    public String getOptInDisagreeButton() {
        return this.optInDisagreeButton;
    }
}
