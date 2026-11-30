package apptentive.com.android.feedback.survey.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.disco.packet.DiscoverItems;

/* JADX INFO: compiled from: MultiChoiceQuestion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a0\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0000¨\u0006\b"}, d2 = {DiscoverItems.Item.UPDATE_ACTION, "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$Answer;", "choiceId", "", "isChecked", "", "allowMultipleAnswers", "text", "apptentive-survey_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MultiChoiceQuestionKt {
    public static /* synthetic */ MultiChoiceQuestion.Answer update$default(MultiChoiceQuestion.Answer answer, String str, boolean z, boolean z2, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        return update(answer, str, z, z2, str2);
    }

    public static final MultiChoiceQuestion.Answer update(MultiChoiceQuestion.Answer answer, String choiceId, boolean z, boolean z2, String str) {
        boolean z3;
        String str2;
        boolean z4;
        Intrinsics.checkNotNullParameter(answer, "<this>");
        Intrinsics.checkNotNullParameter(choiceId, "choiceId");
        List<MultiChoiceQuestion.Answer.Choice> choices = answer.getChoices();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(choices, 10));
        for (MultiChoiceQuestion.Answer.Choice choiceCopy$default : choices) {
            if (Intrinsics.areEqual(choiceCopy$default.getId(), choiceId)) {
                if (str != null) {
                    z4 = z;
                    String str3 = str;
                    choiceCopy$default = MultiChoiceQuestion.Answer.Choice.copy$default(choiceCopy$default, null, z4, str3, 1, null);
                    str2 = str3;
                } else {
                    z4 = z;
                    str2 = str;
                    choiceCopy$default = MultiChoiceQuestion.Answer.Choice.copy$default(choiceCopy$default, null, z4, null, 5, null);
                }
                z3 = z4;
            } else {
                String str4 = str;
                z3 = z;
                str2 = str4;
                if (z3 && !z2 && choiceCopy$default.getChecked()) {
                    choiceCopy$default = MultiChoiceQuestion.Answer.Choice.copy$default(choiceCopy$default, null, false, null, 5, null);
                }
            }
            arrayList.add(choiceCopy$default);
            boolean z5 = z3;
            str = str2;
            z = z5;
        }
        return new MultiChoiceQuestion.Answer(arrayList);
    }
}
