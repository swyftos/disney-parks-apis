package apptentive.com.android.feedback.survey.viewmodel;

import apptentive.com.android.ui.f;
import apptentive.com.android.ui.l;
import apptentive.com.android.ui.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, d2 = {"Lapptentive/com/android/ui/l;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;", "type", "Lapptentive/com/android/ui/p;", "factory", "", "register", "(Lapptentive/com/android/ui/l;Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;Lapptentive/com/android/ui/p;)V", "Lapptentive/com/android/ui/f;", "(Lapptentive/com/android/ui/f;Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;Lapptentive/com/android/ui/p;)V", "apptentive-survey_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SurveyListItemKt {
    public static final void register(@NotNull l lVar, @NotNull SurveyListItem.Type type, @NotNull p pVar) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(pVar, "factory");
        lVar.L(type.ordinal(), pVar);
    }

    public static final void register(@NotNull f fVar, @NotNull SurveyListItem.Type type, @NotNull p pVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(pVar, "factory");
        fVar.L(type.ordinal(), pVar);
    }
}
