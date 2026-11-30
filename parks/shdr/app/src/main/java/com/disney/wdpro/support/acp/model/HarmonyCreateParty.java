package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0017\u0018\u0019B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty;", "Ljava/io/Serializable;", "errorMessage", "Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$ErrorMessage;", "termsAndConditions", "Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$TermsAndConditions;", "<init>", "(Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$ErrorMessage;Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$TermsAndConditions;)V", "getErrorMessage", "()Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$ErrorMessage;", "getTermsAndConditions", "()Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$TermsAndConditions;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "ErrorMessage", "ConfigurableErrorMessage", "TermsAndConditions", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HarmonyCreateParty implements Serializable {
    private final ErrorMessage errorMessage;

    @SerializedName("termsConditions")
    private final TermsAndConditions termsAndConditions;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$ConfigurableErrorMessage;", "Ljava/io/Serializable;", "title", "", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContent", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ConfigurableErrorMessage implements Serializable {
        private final String content;
        private final String title;

        public ConfigurableErrorMessage(String str, String str2) {
            this.title = str;
            this.content = str2;
        }

        public static /* synthetic */ ConfigurableErrorMessage copy$default(ConfigurableErrorMessage configurableErrorMessage, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = configurableErrorMessage.title;
            }
            if ((i & 2) != 0) {
                str2 = configurableErrorMessage.content;
            }
            return configurableErrorMessage.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        public final ConfigurableErrorMessage copy(String title, String content) {
            return new ConfigurableErrorMessage(title, content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfigurableErrorMessage)) {
                return false;
            }
            ConfigurableErrorMessage configurableErrorMessage = (ConfigurableErrorMessage) other;
            return Intrinsics.areEqual(this.title, configurableErrorMessage.title) && Intrinsics.areEqual(this.content, configurableErrorMessage.content);
        }

        public final String getContent() {
            return this.content;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.content;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "ConfigurableErrorMessage(title=" + this.title + ", content=" + this.content + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$ErrorMessage;", "Ljava/io/Serializable;", "alreadyParticipatedErrorMessage", "Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$ConfigurableErrorMessage;", "notEligibleErrorMessage", "notEnteredErrorMessage", "<init>", "(Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$ConfigurableErrorMessage;Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$ConfigurableErrorMessage;Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$ConfigurableErrorMessage;)V", "getAlreadyParticipatedErrorMessage", "()Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$ConfigurableErrorMessage;", "getNotEligibleErrorMessage", "getNotEnteredErrorMessage", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ErrorMessage implements Serializable {

        @SerializedName("alreadyParticipated")
        private final ConfigurableErrorMessage alreadyParticipatedErrorMessage;

        @SerializedName("notEligible")
        private final ConfigurableErrorMessage notEligibleErrorMessage;

        @SerializedName("notEntered")
        private final ConfigurableErrorMessage notEnteredErrorMessage;

        public ErrorMessage(ConfigurableErrorMessage configurableErrorMessage, ConfigurableErrorMessage configurableErrorMessage2, ConfigurableErrorMessage configurableErrorMessage3) {
            this.alreadyParticipatedErrorMessage = configurableErrorMessage;
            this.notEligibleErrorMessage = configurableErrorMessage2;
            this.notEnteredErrorMessage = configurableErrorMessage3;
        }

        public static /* synthetic */ ErrorMessage copy$default(ErrorMessage errorMessage, ConfigurableErrorMessage configurableErrorMessage, ConfigurableErrorMessage configurableErrorMessage2, ConfigurableErrorMessage configurableErrorMessage3, int i, Object obj) {
            if ((i & 1) != 0) {
                configurableErrorMessage = errorMessage.alreadyParticipatedErrorMessage;
            }
            if ((i & 2) != 0) {
                configurableErrorMessage2 = errorMessage.notEligibleErrorMessage;
            }
            if ((i & 4) != 0) {
                configurableErrorMessage3 = errorMessage.notEnteredErrorMessage;
            }
            return errorMessage.copy(configurableErrorMessage, configurableErrorMessage2, configurableErrorMessage3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConfigurableErrorMessage getAlreadyParticipatedErrorMessage() {
            return this.alreadyParticipatedErrorMessage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ConfigurableErrorMessage getNotEligibleErrorMessage() {
            return this.notEligibleErrorMessage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ConfigurableErrorMessage getNotEnteredErrorMessage() {
            return this.notEnteredErrorMessage;
        }

        public final ErrorMessage copy(ConfigurableErrorMessage alreadyParticipatedErrorMessage, ConfigurableErrorMessage notEligibleErrorMessage, ConfigurableErrorMessage notEnteredErrorMessage) {
            return new ErrorMessage(alreadyParticipatedErrorMessage, notEligibleErrorMessage, notEnteredErrorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorMessage)) {
                return false;
            }
            ErrorMessage errorMessage = (ErrorMessage) other;
            return Intrinsics.areEqual(this.alreadyParticipatedErrorMessage, errorMessage.alreadyParticipatedErrorMessage) && Intrinsics.areEqual(this.notEligibleErrorMessage, errorMessage.notEligibleErrorMessage) && Intrinsics.areEqual(this.notEnteredErrorMessage, errorMessage.notEnteredErrorMessage);
        }

        public final ConfigurableErrorMessage getAlreadyParticipatedErrorMessage() {
            return this.alreadyParticipatedErrorMessage;
        }

        public final ConfigurableErrorMessage getNotEligibleErrorMessage() {
            return this.notEligibleErrorMessage;
        }

        public final ConfigurableErrorMessage getNotEnteredErrorMessage() {
            return this.notEnteredErrorMessage;
        }

        public int hashCode() {
            ConfigurableErrorMessage configurableErrorMessage = this.alreadyParticipatedErrorMessage;
            int iHashCode = (configurableErrorMessage == null ? 0 : configurableErrorMessage.hashCode()) * 31;
            ConfigurableErrorMessage configurableErrorMessage2 = this.notEligibleErrorMessage;
            int iHashCode2 = (iHashCode + (configurableErrorMessage2 == null ? 0 : configurableErrorMessage2.hashCode())) * 31;
            ConfigurableErrorMessage configurableErrorMessage3 = this.notEnteredErrorMessage;
            return iHashCode2 + (configurableErrorMessage3 != null ? configurableErrorMessage3.hashCode() : 0);
        }

        public String toString() {
            return "ErrorMessage(alreadyParticipatedErrorMessage=" + this.alreadyParticipatedErrorMessage + ", notEligibleErrorMessage=" + this.notEligibleErrorMessage + ", notEnteredErrorMessage=" + this.notEnteredErrorMessage + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$TermsAndConditions;", "Ljava/io/Serializable;", "body", "", "highlight", "errorNotice", "confirmPageBg", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getHighlight", "getErrorNotice", "getConfirmPageBg", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TermsAndConditions implements Serializable {
        private final String body;
        private final String confirmPageBg;
        private final String errorNotice;
        private final String highlight;

        public TermsAndConditions(String str, String str2, String str3, String str4) {
            this.body = str;
            this.highlight = str2;
            this.errorNotice = str3;
            this.confirmPageBg = str4;
        }

        public static /* synthetic */ TermsAndConditions copy$default(TermsAndConditions termsAndConditions, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = termsAndConditions.body;
            }
            if ((i & 2) != 0) {
                str2 = termsAndConditions.highlight;
            }
            if ((i & 4) != 0) {
                str3 = termsAndConditions.errorNotice;
            }
            if ((i & 8) != 0) {
                str4 = termsAndConditions.confirmPageBg;
            }
            return termsAndConditions.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHighlight() {
            return this.highlight;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getErrorNotice() {
            return this.errorNotice;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getConfirmPageBg() {
            return this.confirmPageBg;
        }

        public final TermsAndConditions copy(String body, String highlight, String errorNotice, String confirmPageBg) {
            return new TermsAndConditions(body, highlight, errorNotice, confirmPageBg);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TermsAndConditions)) {
                return false;
            }
            TermsAndConditions termsAndConditions = (TermsAndConditions) other;
            return Intrinsics.areEqual(this.body, termsAndConditions.body) && Intrinsics.areEqual(this.highlight, termsAndConditions.highlight) && Intrinsics.areEqual(this.errorNotice, termsAndConditions.errorNotice) && Intrinsics.areEqual(this.confirmPageBg, termsAndConditions.confirmPageBg);
        }

        public final String getBody() {
            return this.body;
        }

        public final String getConfirmPageBg() {
            return this.confirmPageBg;
        }

        public final String getErrorNotice() {
            return this.errorNotice;
        }

        public final String getHighlight() {
            return this.highlight;
        }

        public int hashCode() {
            String str = this.body;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.highlight;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.errorNotice;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.confirmPageBg;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "TermsAndConditions(body=" + this.body + ", highlight=" + this.highlight + ", errorNotice=" + this.errorNotice + ", confirmPageBg=" + this.confirmPageBg + ")";
        }
    }

    public HarmonyCreateParty(ErrorMessage errorMessage, TermsAndConditions termsAndConditions) {
        this.errorMessage = errorMessage;
        this.termsAndConditions = termsAndConditions;
    }

    public static /* synthetic */ HarmonyCreateParty copy$default(HarmonyCreateParty harmonyCreateParty, ErrorMessage errorMessage, TermsAndConditions termsAndConditions, int i, Object obj) {
        if ((i & 1) != 0) {
            errorMessage = harmonyCreateParty.errorMessage;
        }
        if ((i & 2) != 0) {
            termsAndConditions = harmonyCreateParty.termsAndConditions;
        }
        return harmonyCreateParty.copy(errorMessage, termsAndConditions);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    public final HarmonyCreateParty copy(ErrorMessage errorMessage, TermsAndConditions termsAndConditions) {
        return new HarmonyCreateParty(errorMessage, termsAndConditions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HarmonyCreateParty)) {
            return false;
        }
        HarmonyCreateParty harmonyCreateParty = (HarmonyCreateParty) other;
        return Intrinsics.areEqual(this.errorMessage, harmonyCreateParty.errorMessage) && Intrinsics.areEqual(this.termsAndConditions, harmonyCreateParty.termsAndConditions);
    }

    public final ErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    public final TermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    public int hashCode() {
        ErrorMessage errorMessage = this.errorMessage;
        int iHashCode = (errorMessage == null ? 0 : errorMessage.hashCode()) * 31;
        TermsAndConditions termsAndConditions = this.termsAndConditions;
        return iHashCode + (termsAndConditions != null ? termsAndConditions.hashCode() : 0);
    }

    public String toString() {
        return "HarmonyCreateParty(errorMessage=" + this.errorMessage + ", termsAndConditions=" + this.termsAndConditions + ")";
    }
}
