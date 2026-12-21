package apptentive.com.android.feedback.survey.model;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiChoiceQuestion.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a0\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0000¨\u0006\b"}, d2 = {"update", "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$Answer;", "choiceId", "", "isChecked", "", "allowMultipleAnswers", MessagingConstants.ContentCard.UIKeys.TEXT, "apptentive-survey_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MultiChoiceQuestionKt {
    public static /* synthetic */ MultiChoiceQuestion.Answer update$default(MultiChoiceQuestion.Answer answer, String str, boolean z, boolean z2, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        return update(answer, str, z, z2, str2);
    }

    public static final MultiChoiceQuestion.Answer update(MultiChoiceQuestion.Answer answer, String str, boolean z, boolean z2, String str2) {
        boolean z3;
        String str3;
        boolean z4;
        Intrinsics.checkNotNullParameter(answer, "<this>");
        Intrinsics.checkNotNullParameter(str, "choiceId");
        List<MultiChoiceQuestion.Answer.Choice> choices = answer.getChoices();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(choices, 10));
        for (MultiChoiceQuestion.Answer.Choice choiceCopy$default : choices) {
            if (Intrinsics.areEqual(choiceCopy$default.getId(), str)) {
                if (str2 != null) {
                    z4 = z;
                    String str4 = str2;
                    choiceCopy$default = MultiChoiceQuestion.Answer.Choice.copy$default(choiceCopy$default, null, z4, str4, 1, null);
                    str3 = str4;
                } else {
                    z4 = z;
                    str3 = str2;
                    choiceCopy$default = MultiChoiceQuestion.Answer.Choice.copy$default(choiceCopy$default, null, z4, null, 5, null);
                }
                z3 = z4;
            } else {
                String str5 = str2;
                z3 = z;
                str3 = str5;
                if (z3 && !z2 && choiceCopy$default.getChecked()) {
                    choiceCopy$default = MultiChoiceQuestion.Answer.Choice.copy$default(choiceCopy$default, null, false, null, 5, null);
                }
            }
            arrayList.add(choiceCopy$default);
            boolean z5 = z3;
            str2 = str3;
            z = z5;
        }
        return new MultiChoiceQuestion.Answer(arrayList);
    }
}
