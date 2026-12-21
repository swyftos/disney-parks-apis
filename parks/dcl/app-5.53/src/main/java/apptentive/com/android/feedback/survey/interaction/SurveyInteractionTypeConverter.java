package apptentive.com.android.feedback.survey.interaction;

import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter;
import apptentive.com.android.util.MapExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyInteractionTypeConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/SurveyInteractionTypeConverter;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionTypeConverter;", "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "()V", "convert", "data", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "convertTermsAndConditions", "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction$TermsAndConditions;", "", "", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyInteractionTypeConverter implements InteractionTypeConverter<SurveyInteraction> {
    @Override // apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter
    public SurveyInteraction convert(InteractionData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, ?> configuration = data.getConfiguration();
        String id = data.getId();
        String strOptString$default = MapExtensionsKt.optString$default(configuration, "name", null, 2, null);
        String strOptString$default2 = MapExtensionsKt.optString$default(configuration, "description", null, 2, null);
        String strOptString$default3 = MapExtensionsKt.optString$default(configuration, "required_text", null, 2, null);
        String strOptString$default4 = MapExtensionsKt.optString$default(configuration, "validation_error", null, 2, null);
        boolean zOptBoolean$default = MapExtensionsKt.optBoolean$default(configuration, "show_success_message", false, 2, null);
        String strOptString$default5 = MapExtensionsKt.optString$default(configuration, "success_message", null, 2, null);
        String strOptString$default6 = MapExtensionsKt.optString$default(configuration, "close_confirm_title", null, 2, null);
        String strOptString$default7 = MapExtensionsKt.optString$default(configuration, "close_confirm_message", null, 2, null);
        String strOptString$default8 = MapExtensionsKt.optString$default(configuration, "close_confirm_close_text", null, 2, null);
        String strOptString$default9 = MapExtensionsKt.optString$default(configuration, "close_confirm_back_text", null, 2, null);
        boolean zOptBoolean$default2 = MapExtensionsKt.optBoolean$default(configuration, "required", false, 2, null);
        List<?> list = MapExtensionsKt.getList(configuration, "question_sets");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>{ apptentive.com.android.feedback.survey.interaction.SurveyInteractionKt.SurveyQuestionSetConfiguration }");
            arrayList.add((Map) obj);
        }
        Map<String, ? extends Object> mapOptMap$default = MapExtensionsKt.optMap$default(configuration, "terms_and_conditions", null, 2, null);
        return new SurveyInteraction(id, strOptString$default, strOptString$default2, MapExtensionsKt.getString(configuration, "render_as"), MapExtensionsKt.optString$default(configuration, "intro_button_text", null, 2, null), arrayList, zOptBoolean$default2, strOptString$default3, strOptString$default4, zOptBoolean$default, strOptString$default5, MapExtensionsKt.optString$default(configuration, "success_button_text", null, 2, null), strOptString$default6, strOptString$default7, strOptString$default8, strOptString$default9, mapOptMap$default != null ? convertTermsAndConditions(mapOptMap$default) : null, MapExtensionsKt.optString$default(configuration, "disclaimer_text", null, 2, null));
    }

    private final SurveyInteraction.TermsAndConditions convertTermsAndConditions(Map<String, ? extends Object> map) {
        return new SurveyInteraction.TermsAndConditions(MapExtensionsKt.optString$default(map, PushTemplateConstants.ActionButtons.LABEL, null, 2, null), MapExtensionsKt.optString$default(map, "link", null, 2, null));
    }
}
