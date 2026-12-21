package apptentive.com.android.feedback.survey.viewmodel;

import apptentive.com.android.feedback.survey.model.MultiChoiceQuestion;
import apptentive.com.android.feedback.survey.model.RangeQuestion;
import apptentive.com.android.feedback.survey.model.SingleLineQuestion;
import apptentive.com.android.feedback.survey.model.SurveyQuestion;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SurveyQuestionListItemFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002J\u001c\u0010\u0007\u001a\u00020\b2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0002J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0002J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0002¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/DefaultSurveyQuestionListItemFactory;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItemFactory;", "()V", "createInstructionText", "", "question", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "createListItem", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;", "showInvalid", "", "createMultiChoiceQuestionListItem", "Lapptentive/com/android/feedback/survey/viewmodel/MultiChoiceQuestionListItem;", "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion;", "instructions", "validationError", "createRangeQuestionListItem", "Lapptentive/com/android/feedback/survey/viewmodel/RangeQuestionListItem;", "Lapptentive/com/android/feedback/survey/model/RangeQuestion;", "createSingleLineQuestionListItem", "Lapptentive/com/android/feedback/survey/viewmodel/SingleLineQuestionListItem;", "Lapptentive/com/android/feedback/survey/model/SingleLineQuestion;", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultSurveyQuestionListItemFactory implements SurveyQuestionListItemFactory {
    @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItemFactory
    public SurveyQuestionListItem createListItem(SurveyQuestion<?> question, boolean showInvalid) {
        String validationError;
        Intrinsics.checkNotNullParameter(question, "question");
        String strCreateInstructionText = createInstructionText(question);
        if (showInvalid && question.getIsRequired() && !question.getHasValidAnswer()) {
            validationError = question.getValidationError();
        } else {
            validationError = (!showInvalid || question.getCanSubmitOptionalQuestion()) ? null : question.getValidationError();
        }
        if (question instanceof SingleLineQuestion) {
            return createSingleLineQuestionListItem((SingleLineQuestion) question, strCreateInstructionText, validationError);
        }
        if (question instanceof RangeQuestion) {
            return createRangeQuestionListItem((RangeQuestion) question, strCreateInstructionText, validationError);
        }
        if (question instanceof MultiChoiceQuestion) {
            return createMultiChoiceQuestionListItem((MultiChoiceQuestion) question, strCreateInstructionText, validationError);
        }
        throw new IllegalArgumentException("Unsupported type: " + question.getClass());
    }

    private final RangeQuestionListItem createRangeQuestionListItem(RangeQuestion question, String instructions, String validationError) {
        return new RangeQuestionListItem(question.getId(), question.getTitle(), question.getMin(), question.getMax(), instructions, validationError, question.getMinLabel(), question.getMaxLabel(), question.getSelectedValue());
    }

    private final SingleLineQuestionListItem createSingleLineQuestionListItem(SingleLineQuestion question, String instructions, String validationError) {
        return new SingleLineQuestionListItem(question.getId(), question.getTitle(), instructions, validationError, question.getAnswerString(), question.getFreeformHint(), question.getMultiline());
    }

    private final MultiChoiceQuestionListItem createMultiChoiceQuestionListItem(MultiChoiceQuestion question, String instructions, String validationError) {
        String id = question.getId();
        String title = question.getTitle();
        List<MultiChoiceQuestion.Answer.Choice> choices = question.getAnswer().getChoices();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(choices, 10));
        int i = 0;
        for (Object obj : choices) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MultiChoiceQuestion.Answer.Choice choice = (MultiChoiceQuestion.Answer.Choice) obj;
            MultiChoiceQuestion.AnswerChoiceConfiguration answerChoiceConfiguration = question.getAnswerChoiceConfigs().get(i);
            MultiChoiceQuestion.ChoiceType type = answerChoiceConfiguration.getType();
            if (type == null) {
                type = MultiChoiceQuestion.ChoiceType.select_option;
            }
            arrayList.add(new MultiChoiceQuestionListItem.Answer(type, answerChoiceConfiguration.getId(), answerChoiceConfiguration.getTitle(), choice.getChecked(), choice.getValue(), answerChoiceConfiguration.getHint()));
            i = i2;
        }
        return new MultiChoiceQuestionListItem(id, title, arrayList, question.getAllowMultipleAnswers(), instructions, validationError);
    }

    private final String createInstructionText(SurveyQuestion<?> question) {
        String requiredText;
        boolean z = (!question.getIsRequired() || (requiredText = question.getRequiredText()) == null || StringsKt.isBlank(requiredText)) ? false : true;
        String instructionsText = question.getInstructionsText();
        boolean z2 = instructionsText == null || StringsKt.isBlank(instructionsText);
        if (!z || z2) {
            if (z) {
                return question.getRequiredText();
            }
            if (z2) {
                return null;
            }
            return question.getInstructionsText();
        }
        return question.getRequiredText() + ". " + question.getInstructionsText();
    }
}
