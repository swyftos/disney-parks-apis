package apptentive.com.android.feedback.survey.interaction;

import android.text.Spanned;
import androidx.core.text.HtmlCompat;
import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SurveyInteraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u00015BÇ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u001e\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nj\u0002`\f0\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001bJ\u0013\u00100\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u00020\u0003H\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR)\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nj\u0002`\f0\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001d¨\u00066"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "id", "", "name", "description", "renderAs", "introButtonText", "questionSet", "", "", "", "Lapptentive/com/android/feedback/survey/interaction/SurveyQuestionSetConfiguration;", "isRequired", "", "requiredText", "validationError", "showSuccessMessage", "successMessage", "successButtonText", "closeConfirmTitle", "closeConfirmMessage", "closeConfirmCloseText", "closeConfirmBackText", "termsAndConditions", "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction$TermsAndConditions;", "disclaimerText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction$TermsAndConditions;Ljava/lang/String;)V", "getCloseConfirmBackText", "()Ljava/lang/String;", "getCloseConfirmCloseText", "getCloseConfirmMessage", "getCloseConfirmTitle", "getDescription", "getDisclaimerText", "getIntroButtonText", "()Z", "getName", "getQuestionSet", "()Ljava/util/List;", "getRenderAs", "getRequiredText", "getShowSuccessMessage", "getSuccessButtonText", "getSuccessMessage", "getTermsAndConditions", "()Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction$TermsAndConditions;", "getValidationError", "equals", "other", "hashCode", "", "toString", "TermsAndConditions", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyInteraction extends Interaction {
    private final String closeConfirmBackText;
    private final String closeConfirmCloseText;
    private final String closeConfirmMessage;
    private final String closeConfirmTitle;
    private final String description;
    private final String disclaimerText;
    private final String introButtonText;
    private final boolean isRequired;
    private final String name;

    /* JADX INFO: renamed from: questionSet, reason: from kotlin metadata and from toString */
    private final List<Map<String, Object>> questions;
    private final String renderAs;
    private final String requiredText;
    private final boolean showSuccessMessage;
    private final String successButtonText;
    private final String successMessage;
    private final TermsAndConditions termsAndConditions;
    private final String validationError;

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getRenderAs() {
        return this.renderAs;
    }

    public final String getIntroButtonText() {
        return this.introButtonText;
    }

    public final List<Map<String, Object>> getQuestionSet() {
        return this.questions;
    }

    /* JADX INFO: renamed from: isRequired, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    public final String getRequiredText() {
        return this.requiredText;
    }

    public final String getValidationError() {
        return this.validationError;
    }

    public final boolean getShowSuccessMessage() {
        return this.showSuccessMessage;
    }

    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public final String getSuccessButtonText() {
        return this.successButtonText;
    }

    public final String getCloseConfirmTitle() {
        return this.closeConfirmTitle;
    }

    public final String getCloseConfirmMessage() {
        return this.closeConfirmMessage;
    }

    public final String getCloseConfirmCloseText() {
        return this.closeConfirmCloseText;
    }

    public final String getCloseConfirmBackText() {
        return this.closeConfirmBackText;
    }

    public final TermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SurveyInteraction(String str, String str2, String str3, String str4, String str5, List<? extends Map<String, ? extends Object>> list, boolean z, String str6, String str7, boolean z2, String str8, String str9, String str10, String str11, String str12, String str13, TermsAndConditions termsAndConditions, String str14) {
        super(str, InteractionType.INSTANCE.getSurvey());
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str4, "renderAs");
        Intrinsics.checkNotNullParameter(list, "questionSet");
        this.name = str2;
        this.description = str3;
        this.renderAs = str4;
        this.introButtonText = str5;
        this.questions = list;
        this.isRequired = z;
        this.requiredText = str6;
        this.validationError = str7;
        this.showSuccessMessage = z2;
        this.successMessage = str8;
        this.successButtonText = str9;
        this.closeConfirmTitle = str10;
        this.closeConfirmMessage = str11;
        this.closeConfirmCloseText = str12;
        this.closeConfirmBackText = str13;
        this.termsAndConditions = termsAndConditions;
        this.disclaimerText = str14;
    }

    /* JADX INFO: compiled from: SurveyInteraction.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0006\u0010\u000b\u001a\u00020\fJ!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction$TermsAndConditions;", "", PushTemplateConstants.ActionButtons.LABEL, "", "link", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getLink", "component1", "component2", "convertToLink", "Landroid/text/Spanned;", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class TermsAndConditions {
        private final String label;
        private final String link;

        public static /* synthetic */ TermsAndConditions copy$default(TermsAndConditions termsAndConditions, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = termsAndConditions.label;
            }
            if ((i & 2) != 0) {
                str2 = termsAndConditions.link;
            }
            return termsAndConditions.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        public final TermsAndConditions copy(String label, String link) {
            return new TermsAndConditions(label, link);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TermsAndConditions)) {
                return false;
            }
            TermsAndConditions termsAndConditions = (TermsAndConditions) other;
            return Intrinsics.areEqual(this.label, termsAndConditions.label) && Intrinsics.areEqual(this.link, termsAndConditions.link);
        }

        public int hashCode() {
            String str = this.label;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.link;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "TermsAndConditions(label=" + this.label + ", link=" + this.link + ')';
        }

        public TermsAndConditions(String str, String str2) {
            this.label = str;
            this.link = str2;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getLink() {
            return this.link;
        }

        public final Spanned convertToLink() {
            String str = this.link;
            if (str == null) {
                str = null;
            } else if (!StringsKt.startsWith(str, "https://", true) && !StringsKt.startsWith(str, "http://", true)) {
                str = "https://" + str;
            }
            Spanned spannedFromHtml = HtmlCompat.fromHtml("<a href=" + str + '>' + this.label + "</a>", 63);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(linkText, HtmlC…t.FROM_HTML_MODE_COMPACT)");
            return spannedFromHtml;
        }
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.Interaction
    public String toString() {
        return SurveyInteraction.class.getSimpleName() + "(id=" + getId() + ", name=\"" + this.name + "\", description=\"" + this.description + "\", requiredText=\"" + this.requiredText + "\", validationError=\"" + this.validationError + "\", showSuccessMessage=" + this.showSuccessMessage + ", successMessage=\"" + this.successMessage + "\", closeConfirmTitle=\"" + this.closeConfirmTitle + "\", closeConfirmMessage=\"" + this.closeConfirmMessage + "\", closeConfirmCloseText=\"" + this.closeConfirmCloseText + "\", closeConfirmBackText=\"" + this.closeConfirmBackText + "\", isRequired=" + this.isRequired + ", questions=" + this.questions + ", termsAndConditions=" + this.termsAndConditions + ", disclaimerText=" + this.disclaimerText + ')';
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyInteraction)) {
            return false;
        }
        SurveyInteraction surveyInteraction = (SurveyInteraction) other;
        return Intrinsics.areEqual(this.name, surveyInteraction.name) && Intrinsics.areEqual(this.description, surveyInteraction.description) && Intrinsics.areEqual(this.requiredText, surveyInteraction.requiredText) && Intrinsics.areEqual(this.validationError, surveyInteraction.validationError) && this.showSuccessMessage == surveyInteraction.showSuccessMessage && Intrinsics.areEqual(this.successMessage, surveyInteraction.successMessage) && Intrinsics.areEqual(this.closeConfirmTitle, surveyInteraction.closeConfirmTitle) && Intrinsics.areEqual(this.closeConfirmMessage, surveyInteraction.closeConfirmMessage) && Intrinsics.areEqual(this.closeConfirmBackText, surveyInteraction.closeConfirmBackText) && this.isRequired == surveyInteraction.isRequired && Intrinsics.areEqual(this.questions, surveyInteraction.questions) && Intrinsics.areEqual(this.termsAndConditions, surveyInteraction.termsAndConditions) && Intrinsics.areEqual(this.renderAs, surveyInteraction.renderAs) && Intrinsics.areEqual(this.successButtonText, surveyInteraction.successButtonText) && Intrinsics.areEqual(this.introButtonText, surveyInteraction.introButtonText) && Intrinsics.areEqual(this.disclaimerText, surveyInteraction.disclaimerText);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.requiredText;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.validationError;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.showSuccessMessage)) * 31;
        String str5 = this.successMessage;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.closeConfirmTitle;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.closeConfirmMessage;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.closeConfirmCloseText;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.closeConfirmBackText;
        int iHashCode9 = (((((iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31) + Boolean.hashCode(this.isRequired)) * 31) + this.questions.hashCode()) * 31;
        TermsAndConditions termsAndConditions = this.termsAndConditions;
        int iHashCode10 = (iHashCode9 + (termsAndConditions != null ? termsAndConditions.hashCode() : 0)) * 31;
        String str10 = this.disclaimerText;
        return iHashCode10 + (str10 != null ? str10.hashCode() : 0);
    }
}
