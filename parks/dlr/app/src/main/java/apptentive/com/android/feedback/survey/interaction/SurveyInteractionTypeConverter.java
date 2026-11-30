package apptentive.com.android.feedback.survey.interaction;

import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter;
import fb.h;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/SurveyInteractionTypeConverter;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionTypeConverter;", "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "()V", "convert", "data", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "convertTermsAndConditions", "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction$TermsAndConditions;", "", "", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyInteractionTypeConverter implements InteractionTypeConverter<SurveyInteraction> {
    private final SurveyInteraction.TermsAndConditions convertTermsAndConditions(Map<String, ? extends Object> map) {
        return new SurveyInteraction.TermsAndConditions(h.l(map, "label", null, 2, null), h.l(map, "link", null, 2, null));
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter
    @NotNull
    public SurveyInteraction convert(@NotNull InteractionData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, ?> configuration = data.getConfiguration();
        String id2 = data.getId();
        String strL = h.l(configuration, "name", null, 2, null);
        String strL2 = h.l(configuration, "description", null, 2, null);
        String strL3 = h.l(configuration, "required_text", null, 2, null);
        String strL4 = h.l(configuration, "validation_error", null, 2, null);
        boolean zE = h.e(configuration, "show_success_message", false, 2, null);
        String strL5 = h.l(configuration, "success_message", null, 2, null);
        String strL6 = h.l(configuration, "close_confirm_title", null, 2, null);
        String strL7 = h.l(configuration, "close_confirm_message", null, 2, null);
        String strL8 = h.l(configuration, "close_confirm_close_text", null, 2, null);
        String strL9 = h.l(configuration, "close_confirm_back_text", null, 2, null);
        boolean zE2 = h.e(configuration, "required", false, 2, null);
        List<?> listA = h.a(configuration, "question_sets");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        for (Object obj : listA) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>{ apptentive.com.android.feedback.survey.interaction.SurveyInteractionKt.SurveyQuestionSetConfiguration }");
            arrayList.add((Map) obj);
        }
        Map<String, ? extends Object> mapJ = h.j(configuration, "terms_and_conditions", null, 2, null);
        return new SurveyInteraction(id2, strL, strL2, h.c(configuration, "render_as"), h.l(configuration, "intro_button_text", null, 2, null), arrayList, zE2, strL3, strL4, zE, strL5, h.l(configuration, "success_button_text", null, 2, null), strL6, strL7, strL8, strL9, mapJ != null ? convertTermsAndConditions(mapJ) : null, h.l(configuration, "disclaimer_text", null, 2, null));
    }
}
