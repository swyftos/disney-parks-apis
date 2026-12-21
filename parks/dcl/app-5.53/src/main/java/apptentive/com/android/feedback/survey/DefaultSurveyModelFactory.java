package apptentive.com.android.feedback.survey;

import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.survey.interaction.DefaultSurveyQuestionSetConverter;
import apptentive.com.android.feedback.survey.interaction.SurveyInteraction;
import apptentive.com.android.feedback.survey.model.RenderAs;
import apptentive.com.android.feedback.survey.model.SurveyModel;
import apptentive.com.android.feedback.survey.model.SurveyQuestionSet;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.util.MissingKeyException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/survey/DefaultSurveyModelFactory;", "Lapptentive/com/android/feedback/survey/SurveyModelFactory;", "engagementContext", "Lapptentive/com/android/feedback/engagement/EngagementContext;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "(Lapptentive/com/android/feedback/engagement/EngagementContext;Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;)V", "getSurveyModel", "Lapptentive/com/android/feedback/survey/model/SurveyModel;", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultSurveyModelFactory implements SurveyModelFactory {
    private final EngagementContext engagementContext;
    private final SurveyInteraction interaction;

    public DefaultSurveyModelFactory(EngagementContext engagementContext, SurveyInteraction surveyInteraction) {
        Intrinsics.checkNotNullParameter(engagementContext, "engagementContext");
        Intrinsics.checkNotNullParameter(surveyInteraction, TextModalViewModel.CODE_POINT_INTERACTION);
        this.engagementContext = engagementContext;
        this.interaction = surveyInteraction;
    }

    @Override // apptentive.com.android.feedback.survey.SurveyModelFactory
    public SurveyModel getSurveyModel() throws MissingKeyException {
        String id = this.interaction.getId();
        List<Map<String, Object>> questionSet = this.interaction.getQuestionSet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(questionSet, 10));
        Iterator<T> it = questionSet.iterator();
        while (it.hasNext()) {
            Map<String, ? extends Object> map = (Map) it.next();
            DefaultSurveyQuestionSetConverter defaultSurveyQuestionSetConverter = new DefaultSurveyQuestionSetConverter();
            defaultSurveyQuestionSetConverter.setPaged(Intrinsics.areEqual(this.interaction.getRenderAs(), "paged"));
            arrayList.add(defaultSurveyQuestionSetConverter.convert(map));
        }
        String name = this.interaction.getName();
        String description = this.interaction.getDescription();
        List<Map<String, Object>> questionSet2 = this.interaction.getQuestionSet();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(questionSet2, 10));
        Iterator<T> it2 = questionSet2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new DefaultSurveyQuestionSetConverter().convert((Map) it2.next()));
        }
        String buttonText = ((SurveyQuestionSet) CollectionsKt.last(arrayList2)).getButtonText();
        String requiredText = this.interaction.getRequiredText();
        if (requiredText == null) {
            requiredText = this.engagementContext.getAppActivity().getString(R.string.apptentive_required);
            Intrinsics.checkNotNullExpressionValue(requiredText, "engagementContext.getApp…ring.apptentive_required)");
        }
        String str = requiredText;
        String validationError = this.interaction.getValidationError();
        boolean showSuccessMessage = this.interaction.getShowSuccessMessage();
        String successMessage = this.interaction.getSuccessMessage();
        String closeConfirmTitle = this.interaction.getCloseConfirmTitle();
        String closeConfirmMessage = this.interaction.getCloseConfirmMessage();
        String closeConfirmCloseText = this.interaction.getCloseConfirmCloseText();
        String closeConfirmBackText = this.interaction.getCloseConfirmBackText();
        SurveyInteraction.TermsAndConditions termsAndConditions = this.interaction.getTermsAndConditions();
        return new SurveyModel(id, arrayList, name, description, this.interaction.getIntroButtonText(), buttonText, str, validationError, showSuccessMessage, successMessage, this.interaction.getSuccessButtonText(), termsAndConditions != null ? termsAndConditions.convertToLink() : null, this.interaction.getDisclaimerText(), Intrinsics.areEqual(this.interaction.getRenderAs(), "paged") ? RenderAs.PAGED : RenderAs.LIST, closeConfirmTitle, closeConfirmMessage, closeConfirmCloseText, closeConfirmBackText);
    }
}
