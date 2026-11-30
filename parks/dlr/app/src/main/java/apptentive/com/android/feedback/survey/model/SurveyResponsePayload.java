package apptentive.com.android.feedback.survey.model;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.model.payloads.ConversationPayload;
import apptentive.com.android.feedback.payload.PayloadType;
import fb.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0003\u0019\u001a\u0018B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload;", "Lapptentive/com/android/feedback/model/payloads/ConversationPayload;", "", "nonce", "id", "", "Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerStateData;", "answers", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lapptentive/com/android/feedback/payload/PayloadType;", "getPayloadType", "()Lapptentive/com/android/feedback/payload/PayloadType;", "getJsonContainer", "()Ljava/lang/String;", "Lbb/n;", "getHttpMethod", "()Lbb/n;", "getHttpPath", "Ljava/lang/String;", "getId", "Ljava/util/Map;", "getAnswers", "()Ljava/util/Map;", "Companion", "AnswerData", "AnswerStateData", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyResponsePayload extends ConversationPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Map<String, AnswerStateData> answers;

    @NotNull
    private final String id;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerData;", "", "id", "", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "getId", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AnswerData {

        @Nullable
        private final String id;

        @Nullable
        private final Object value;

        /* JADX WARN: Illegal instructions before constructor call */
        public AnswerData() {
            String str = null;
            this(str, str, 3, str);
        }

        public static /* synthetic */ AnswerData copy$default(AnswerData answerData, String str, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = answerData.id;
            }
            if ((i & 2) != 0) {
                obj = answerData.value;
            }
            return answerData.copy(str, obj);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Object getValue() {
            return this.value;
        }

        @NotNull
        public final AnswerData copy(@Nullable String id2, @Nullable Object value) {
            return new AnswerData(id2, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnswerData)) {
                return false;
            }
            AnswerData answerData = (AnswerData) other;
            return Intrinsics.areEqual(this.id, answerData.id) && Intrinsics.areEqual(this.value, answerData.value);
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final Object getValue() {
            return this.value;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Object obj = this.value;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AnswerData(id=" + this.id + ", value=" + this.value + ')';
        }

        public AnswerData(@Nullable String str, @Nullable Object obj) {
            this.id = str;
            this.value = obj;
        }

        public /* synthetic */ AnswerData(String str, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : obj);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004H\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J&\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0005j\u0002`\u00112\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$Companion;", "", "()V", "buildAnswerStateData", "", "", "Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerStateData;", "answers", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState;", "convertAnswer", "", "Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerData;", "answer", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState$Answered;", "fromAnswers", "Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload;", "id", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final Map<String, AnswerStateData> buildAnswerStateData(Map<String, ? extends SurveyAnswerState> answers) throws NoWhenBranchMatchedException {
            AnswerStateData answerStateData;
            ArrayList arrayList = new ArrayList(answers.size());
            for (Map.Entry<String, ? extends SurveyAnswerState> entry : answers.entrySet()) {
                String key = entry.getKey();
                SurveyAnswerState value = entry.getValue();
                if (value instanceof SurveyAnswerState.Answered) {
                    answerStateData = new AnswerStateData("answered", SurveyResponsePayload.INSTANCE.convertAnswer((SurveyAnswerState.Answered) value));
                } else {
                    int i = 2;
                    List list = null;
                    if (value instanceof SurveyAnswerState.Empty) {
                        answerStateData = new AnswerStateData("empty", list, i, list);
                    } else {
                        if (!(value instanceof SurveyAnswerState.Skipped)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        answerStateData = new AnswerStateData("skipped", list, i, list);
                    }
                }
                arrayList.add(TuplesKt.to(key, answerStateData));
            }
            return MapsKt.toMap(arrayList);
        }

        private final List<AnswerData> convertAnswer(SurveyAnswerState.Answered answer) {
            SurveyQuestionAnswer answer2 = answer.getAnswer();
            int i = 1;
            String str = null;
            if (answer2 instanceof SingleLineQuestion.Answer) {
                return CollectionsKt.listOf(new AnswerData(str, ((SingleLineQuestion.Answer) answer.getAnswer()).getValue(), i, str));
            }
            if (answer2 instanceof RangeQuestion.Answer) {
                return CollectionsKt.listOf(new AnswerData(str, ((RangeQuestion.Answer) answer.getAnswer()).getSelectedIndex(), i, str));
            }
            if (!(answer2 instanceof MultiChoiceQuestion.Answer)) {
                throw new IllegalArgumentException("Unexpected type: " + SurveyAnswerState.Answered.class);
            }
            List<MultiChoiceQuestion.Answer.Choice> choices = ((MultiChoiceQuestion.Answer) answer.getAnswer()).getChoices();
            ArrayList arrayList = new ArrayList();
            for (MultiChoiceQuestion.Answer.Choice choice : choices) {
                AnswerData answerData = choice.getChecked() ? new AnswerData(choice.getId(), choice.getValue()) : null;
                if (answerData != null) {
                    arrayList.add(answerData);
                }
            }
            return arrayList;
        }

        @NotNull
        public final SurveyResponsePayload fromAnswers(@NotNull String id2, @NotNull Map<String, ? extends SurveyAnswerState> answers) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(answers, "answers");
            return new SurveyResponsePayload(null, id2, buildAnswerStateData(answers), 1, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ SurveyResponsePayload(String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? n.a() : str, str2, map);
    }

    @NotNull
    public final Map<String, AnswerStateData> getAnswers() {
        return this.answers;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected bb.n getHttpMethod() {
        return bb.n.POST;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected String getHttpPath() {
        return Constants.INSTANCE.buildHttpPath("surveys/" + this.id + "/responses");
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected String getJsonContainer() {
        return "response";
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected PayloadType getPayloadType() {
        return PayloadType.SurveyResponse;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerStateData;", "", "state", "", "value", "", "Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerData;", "(Ljava/lang/String;Ljava/util/List;)V", "getState", "()Ljava/lang/String;", "getValue", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AnswerStateData {

        @NotNull
        private final String state;

        @Nullable
        private final List<AnswerData> value;

        public AnswerStateData(@NotNull String str, @Nullable List<AnswerData> list) {
            Intrinsics.checkNotNullParameter(str, "state");
            this.state = str;
            this.value = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AnswerStateData copy$default(AnswerStateData answerStateData, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = answerStateData.state;
            }
            if ((i & 2) != 0) {
                list = answerStateData.value;
            }
            return answerStateData.copy(str, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getState() {
            return this.state;
        }

        @Nullable
        public final List<AnswerData> component2() {
            return this.value;
        }

        @NotNull
        public final AnswerStateData copy(@NotNull String state, @Nullable List<AnswerData> value) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new AnswerStateData(state, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnswerStateData)) {
                return false;
            }
            AnswerStateData answerStateData = (AnswerStateData) other;
            return Intrinsics.areEqual(this.state, answerStateData.state) && Intrinsics.areEqual(this.value, answerStateData.value);
        }

        @NotNull
        public final String getState() {
            return this.state;
        }

        @Nullable
        public final List<AnswerData> getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.state.hashCode() * 31;
            List<AnswerData> list = this.value;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "AnswerStateData(state=" + this.state + ", value=" + this.value + ')';
        }

        public /* synthetic */ AnswerStateData(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : list);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyResponsePayload(@NotNull String str, @NotNull String str2, @NotNull Map<String, AnswerStateData> map) {
        super(str, null, 0.0d, 0, 14, null);
        Intrinsics.checkNotNullParameter(str, "nonce");
        Intrinsics.checkNotNullParameter(str2, "id");
        Intrinsics.checkNotNullParameter(map, "answers");
        this.id = str2;
        this.answers = map;
    }
}
