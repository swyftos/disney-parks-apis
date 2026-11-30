package apptentive.com.android.feedback.survey.interaction;

import android.text.Spanned;
import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v4.b;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u00015BÇ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u001e\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nj\u0002`\f0\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001bJ\u0013\u00100\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u00020\u0003H\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR)\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nj\u0002`\f0\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001d¨\u00066"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "id", "", "name", "description", "renderAs", "introButtonText", "questionSet", "", "", "", "Lapptentive/com/android/feedback/survey/interaction/SurveyQuestionSetConfiguration;", "isRequired", "", "requiredText", "validationError", "showSuccessMessage", "successMessage", "successButtonText", "closeConfirmTitle", "closeConfirmMessage", "closeConfirmCloseText", "closeConfirmBackText", "termsAndConditions", "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction$TermsAndConditions;", "disclaimerText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction$TermsAndConditions;Ljava/lang/String;)V", "getCloseConfirmBackText", "()Ljava/lang/String;", "getCloseConfirmCloseText", "getCloseConfirmMessage", "getCloseConfirmTitle", "getDescription", "getDisclaimerText", "getIntroButtonText", "()Z", "getName", "getQuestionSet", "()Ljava/util/List;", "getRenderAs", "getRequiredText", "getShowSuccessMessage", "getSuccessButtonText", "getSuccessMessage", "getTermsAndConditions", "()Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction$TermsAndConditions;", "getValidationError", "equals", "other", "hashCode", "", "toString", "TermsAndConditions", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyInteraction extends Interaction {

    @Nullable
    private final String closeConfirmBackText;

    @Nullable
    private final String closeConfirmCloseText;

    @Nullable
    private final String closeConfirmMessage;

    @Nullable
    private final String closeConfirmTitle;

    @Nullable
    private final String description;

    @Nullable
    private final String disclaimerText;

    @Nullable
    private final String introButtonText;
    private final boolean isRequired;

    @Nullable
    private final String name;

    /* JADX INFO: renamed from: questionSet, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<Map<String, Object>> questions;

    @NotNull
    private final String renderAs;

    @Nullable
    private final String requiredText;
    private final boolean showSuccessMessage;

    @Nullable
    private final String successButtonText;

    @Nullable
    private final String successMessage;

    @Nullable
    private final TermsAndConditions termsAndConditions;

    @Nullable
    private final String validationError;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0006\u0010\u000b\u001a\u00020\fJ!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction$TermsAndConditions;", "", "label", "", "link", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getLink", "component1", "component2", "convertToLink", "Landroid/text/Spanned;", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class TermsAndConditions {

        @Nullable
        private final String label;

        @Nullable
        private final String link;

        public TermsAndConditions(@Nullable String str, @Nullable String str2) {
            this.label = str;
            this.link = str2;
        }

        public static /* synthetic */ TermsAndConditions copy$default(TermsAndConditions termsAndConditions, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = termsAndConditions.label;
            }
            if ((i & 2) != 0) {
                str2 = termsAndConditions.link;
            }
            return termsAndConditions.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        @NotNull
        public final Spanned convertToLink() {
            String str = this.link;
            if (str == null) {
                str = null;
            } else if (!StringsKt.startsWith(str, "https://", true) && !StringsKt.startsWith(str, "http://", true)) {
                str = "https://" + str;
            }
            Spanned spannedA = b.a("<a href=" + str + '>' + this.label + "</a>", 63);
            Intrinsics.checkNotNullExpressionValue(spannedA, "fromHtml(linkText, HtmlC…t.FROM_HTML_MODE_COMPACT)");
            return spannedA;
        }

        @NotNull
        public final TermsAndConditions copy(@Nullable String label, @Nullable String link) {
            return new TermsAndConditions(label, link);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TermsAndConditions)) {
                return false;
            }
            TermsAndConditions termsAndConditions = (TermsAndConditions) other;
            return Intrinsics.areEqual(this.label, termsAndConditions.label) && Intrinsics.areEqual(this.link, termsAndConditions.link);
        }

        @Nullable
        public final String getLabel() {
            return this.label;
        }

        @Nullable
        public final String getLink() {
            return this.link;
        }

        public int hashCode() {
            String str = this.label;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.link;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TermsAndConditions(label=" + this.label + ", link=" + this.link + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SurveyInteraction(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @Nullable String str5, @NotNull List<? extends Map<String, ? extends Object>> list, boolean z, @Nullable String str6, @Nullable String str7, boolean z2, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable TermsAndConditions termsAndConditions, @Nullable String str14) {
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

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyInteraction)) {
            return false;
        }
        SurveyInteraction surveyInteraction = (SurveyInteraction) other;
        return Intrinsics.areEqual(this.name, surveyInteraction.name) && Intrinsics.areEqual(this.description, surveyInteraction.description) && Intrinsics.areEqual(this.requiredText, surveyInteraction.requiredText) && Intrinsics.areEqual(this.validationError, surveyInteraction.validationError) && this.showSuccessMessage == surveyInteraction.showSuccessMessage && Intrinsics.areEqual(this.successMessage, surveyInteraction.successMessage) && Intrinsics.areEqual(this.closeConfirmTitle, surveyInteraction.closeConfirmTitle) && Intrinsics.areEqual(this.closeConfirmMessage, surveyInteraction.closeConfirmMessage) && Intrinsics.areEqual(this.closeConfirmBackText, surveyInteraction.closeConfirmBackText) && this.isRequired == surveyInteraction.isRequired && Intrinsics.areEqual(this.questions, surveyInteraction.questions) && Intrinsics.areEqual(this.termsAndConditions, surveyInteraction.termsAndConditions) && Intrinsics.areEqual(this.renderAs, surveyInteraction.renderAs) && Intrinsics.areEqual(this.successButtonText, surveyInteraction.successButtonText) && Intrinsics.areEqual(this.introButtonText, surveyInteraction.introButtonText) && Intrinsics.areEqual(this.disclaimerText, surveyInteraction.disclaimerText);
    }

    @Nullable
    public final String getCloseConfirmBackText() {
        return this.closeConfirmBackText;
    }

    @Nullable
    public final String getCloseConfirmCloseText() {
        return this.closeConfirmCloseText;
    }

    @Nullable
    public final String getCloseConfirmMessage() {
        return this.closeConfirmMessage;
    }

    @Nullable
    public final String getCloseConfirmTitle() {
        return this.closeConfirmTitle;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    @Nullable
    public final String getIntroButtonText() {
        return this.introButtonText;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<Map<String, Object>> getQuestionSet() {
        return this.questions;
    }

    @NotNull
    public final String getRenderAs() {
        return this.renderAs;
    }

    @Nullable
    public final String getRequiredText() {
        return this.requiredText;
    }

    public final boolean getShowSuccessMessage() {
        return this.showSuccessMessage;
    }

    @Nullable
    public final String getSuccessButtonText() {
        return this.successButtonText;
    }

    @Nullable
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    @Nullable
    public final TermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @Nullable
    public final String getValidationError() {
        return this.validationError;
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

    /* JADX INFO: renamed from: isRequired, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.Interaction
    @NotNull
    public String toString() {
        return SurveyInteraction.class.getSimpleName() + "(id=" + getId() + ", name=\"" + this.name + "\", description=\"" + this.description + "\", requiredText=\"" + this.requiredText + "\", validationError=\"" + this.validationError + "\", showSuccessMessage=" + this.showSuccessMessage + ", successMessage=\"" + this.successMessage + "\", closeConfirmTitle=\"" + this.closeConfirmTitle + "\", closeConfirmMessage=\"" + this.closeConfirmMessage + "\", closeConfirmCloseText=\"" + this.closeConfirmCloseText + "\", closeConfirmBackText=\"" + this.closeConfirmBackText + "\", isRequired=" + this.isRequired + ", questions=" + this.questions + ", termsAndConditions=" + this.termsAndConditions + ", disclaimerText=" + this.disclaimerText + ')';
    }
}
