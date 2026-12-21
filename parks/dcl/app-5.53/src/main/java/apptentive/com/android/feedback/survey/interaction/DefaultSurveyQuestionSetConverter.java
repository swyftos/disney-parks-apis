package apptentive.com.android.feedback.survey.interaction;

import apptentive.com.android.feedback.model.InvocationData;
import apptentive.com.android.feedback.survey.model.SurveyQuestionSet;
import apptentive.com.android.util.MapExtensionsKt;
import apptentive.com.android.util.MissingKeyException;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyQuestionSetConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bj\u0002`\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\u00102\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/DefaultSurveyQuestionSetConverter;", "Lapptentive/com/android/feedback/survey/interaction/SurveyQuestionSetConverter;", "()V", "isPaged", "", "()Z", "setPaged", "(Z)V", "convert", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionSet;", "configuration", "", "", "", "Lapptentive/com/android/feedback/survey/interaction/SurveyQuestionSetConfiguration;", "convertInvocation", "Lapptentive/com/android/feedback/model/InvocationData;", ConfigurationDownloader.CONFIG_CACHE_NAME, "getInvokeBehavior", "value", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultSurveyQuestionSetConverter implements SurveyQuestionSetConverter {
    private boolean isPaged;

    /* JADX INFO: renamed from: isPaged, reason: from getter */
    public final boolean getIsPaged() {
        return this.isPaged;
    }

    public final void setPaged(boolean z) {
        this.isPaged = z;
    }

    @Override // apptentive.com.android.feedback.survey.interaction.SurveyQuestionSetConverter
    public SurveyQuestionSet convert(Map<String, ? extends Object> configuration) throws MissingKeyException {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        String string = MapExtensionsKt.getString(configuration, "id");
        List<?> list = MapExtensionsKt.getList(configuration, "invokes");
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any?>>");
        List<?> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(convertInvocation((Map) it.next()));
        }
        List<?> list3 = MapExtensionsKt.getList(configuration, "questions");
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (Object obj : list3) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>{ apptentive.com.android.feedback.survey.interaction.SurveyInteractionKt.SurveyQuestionConfiguration }");
            arrayList2.add((Map) obj);
        }
        String strOptString$default = MapExtensionsKt.optString$default(configuration, "button_text", null, 2, null);
        if (strOptString$default == null) {
            strOptString$default = this.isPaged ? "Next" : "Submit";
        }
        String strOptString$default2 = MapExtensionsKt.optString$default(configuration, "behavior", null, 2, null);
        if (strOptString$default2 == null) {
            strOptString$default2 = "end";
        }
        return new SurveyQuestionSet(string, arrayList, arrayList2, strOptString$default, getInvokeBehavior(strOptString$default2));
    }

    private final boolean getInvokeBehavior(String value) {
        return Intrinsics.areEqual(value, "continue");
    }

    private final InvocationData convertInvocation(Map<String, ? extends Object> config) {
        Object obj = config.get("next_question_set_id");
        if (obj == null) {
            obj = "";
        }
        String strValueOf = String.valueOf(obj);
        Map<String, ?> map = MapExtensionsKt.getMap(config, "criteria");
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        return new InvocationData(strValueOf, map);
    }
}
