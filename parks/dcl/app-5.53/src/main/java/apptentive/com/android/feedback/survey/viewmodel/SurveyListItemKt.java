package apptentive.com.android.feedback.survey.viewmodel;

import apptentive.com.android.ui.ApptentivePagerAdapter;
import apptentive.com.android.ui.ListViewAdapter;
import apptentive.com.android.ui.ViewHolderFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¨\u0006\b"}, d2 = {"register", "", "Lapptentive/com/android/ui/ApptentivePagerAdapter;", "type", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;", "factory", "Lapptentive/com/android/ui/ViewHolderFactory;", "Lapptentive/com/android/ui/ListViewAdapter;", "apptentive-survey_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SurveyListItemKt {
    public static final void register(ListViewAdapter listViewAdapter, SurveyListItem.Type type, ViewHolderFactory viewHolderFactory) {
        Intrinsics.checkNotNullParameter(listViewAdapter, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewHolderFactory, "factory");
        listViewAdapter.register(type.ordinal(), viewHolderFactory);
    }

    public static final void register(ApptentivePagerAdapter apptentivePagerAdapter, SurveyListItem.Type type, ViewHolderFactory viewHolderFactory) {
        Intrinsics.checkNotNullParameter(apptentivePagerAdapter, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewHolderFactory, "factory");
        apptentivePagerAdapter.register(type.ordinal(), viewHolderFactory);
    }
}
