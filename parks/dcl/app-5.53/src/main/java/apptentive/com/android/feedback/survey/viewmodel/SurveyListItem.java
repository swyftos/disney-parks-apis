package apptentive.com.android.feedback.survey.viewmodel;

import apptentive.com.android.ui.ListViewItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0001\u0007B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "Lapptentive/com/android/ui/ListViewItem;", "id", "", "type", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;", "(Ljava/lang/String;Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;)V", "Type", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SurveyListItem extends ListViewItem {

    /* JADX INFO: compiled from: SurveyListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;", "", "(Ljava/lang/String;I)V", "Header", "Introduction", "Footer", "Success", "SingleLineQuestion", "RangeQuestion", "MultiChoiceQuestion", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Type {
        Header,
        Introduction,
        Footer,
        Success,
        SingleLineQuestion,
        RangeQuestion,
        MultiChoiceQuestion
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyListItem(String str, Type type) {
        super(str, type.ordinal());
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
