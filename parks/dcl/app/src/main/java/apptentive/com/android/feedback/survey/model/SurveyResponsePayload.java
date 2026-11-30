package apptentive.com.android.feedback.survey.model;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.model.payloads.ConversationPayload;
import apptentive.com.android.feedback.payload.PayloadType;
import apptentive.com.android.network.HttpMethod;
import apptentive.com.android.util.UUIDUtils;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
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
import org.jivesoftware.smack.sasl.packet.SaslNonza;

/* JADX INFO: compiled from: SurveyResponsePayload.kt */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0003\u0013\u0014\u0015B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u0003H\u0014J\b\u0010\u0010\u001a\u00020\u0003H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0014R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload;", "Lapptentive/com/android/feedback/model/payloads/ConversationPayload;", "nonce", "", "id", "answers", "", "Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerStateData;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAnswers", "()Ljava/util/Map;", "getId", "()Ljava/lang/String;", "getHttpMethod", "Lapptentive/com/android/network/HttpMethod;", "getHttpPath", "getJsonContainer", "getPayloadType", "Lapptentive/com/android/feedback/payload/PayloadType;", "AnswerData", "AnswerStateData", "Companion", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyResponsePayload extends ConversationPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<String, AnswerStateData> answers;
    private final String id;

    public /* synthetic */ SurveyResponsePayload(String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UUIDUtils.generateUUID() : str, str2, map);
    }

    public final String getId() {
        return this.id;
    }

    public final Map<String, AnswerStateData> getAnswers() {
        return this.answers;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyResponsePayload(String nonce, String id, Map<String, AnswerStateData> answers) {
        super(nonce, null, FolioConstants.AMOUNT_ZERO, 0, 14, null);
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(answers, "answers");
        this.id = id;
        this.answers = answers;
    }

    /* JADX INFO: compiled from: SurveyResponsePayload.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerStateData;", "", "state", "", "value", "", "Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerData;", "(Ljava/lang/String;Ljava/util/List;)V", "getState", "()Ljava/lang/String;", "getValue", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AnswerStateData {
        private final String state;
        private final List<AnswerData> value;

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

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getState() {
            return this.state;
        }

        public final List<AnswerData> component2() {
            return this.value;
        }

        public final AnswerStateData copy(String state, List<AnswerData> value) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new AnswerStateData(state, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnswerStateData)) {
                return false;
            }
            AnswerStateData answerStateData = (AnswerStateData) other;
            return Intrinsics.areEqual(this.state, answerStateData.state) && Intrinsics.areEqual(this.value, answerStateData.value);
        }

        public int hashCode() {
            int iHashCode = this.state.hashCode() * 31;
            List<AnswerData> list = this.value;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "AnswerStateData(state=" + this.state + ", value=" + this.value + ')';
        }

        public AnswerStateData(String state, List<AnswerData> list) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.value = list;
        }

        public /* synthetic */ AnswerStateData(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : list);
        }

        public final String getState() {
            return this.state;
        }

        public final List<AnswerData> getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: SurveyResponsePayload.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerData;", "", "id", "", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "getId", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AnswerData {
        private final String id;
        private final Object value;

        /* JADX WARN: Multi-variable type inference failed */
        public AnswerData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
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

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Object getValue() {
            return this.value;
        }

        public final AnswerData copy(String id, Object value) {
            return new AnswerData(id, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnswerData)) {
                return false;
            }
            AnswerData answerData = (AnswerData) other;
            return Intrinsics.areEqual(this.id, answerData.id) && Intrinsics.areEqual(this.value, answerData.value);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Object obj = this.value;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        public String toString() {
            return "AnswerData(id=" + this.id + ", value=" + this.value + ')';
        }

        public AnswerData(String str, Object obj) {
            this.id = str;
            this.value = obj;
        }

        public /* synthetic */ AnswerData(String str, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : obj);
        }

        public final String getId() {
            return this.id;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected PayloadType getPayloadType() {
        return PayloadType.SurveyResponse;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected String getJsonContainer() {
        return SaslNonza.Response.ELEMENT;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected HttpMethod getHttpMethod() {
        return HttpMethod.POST;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected String getHttpPath() {
        return Constants.INSTANCE.buildHttpPath("surveys/" + this.id + "/responses");
    }

    /* JADX INFO: compiled from: SurveyResponsePayload.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004H\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J&\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0005j\u0002`\u00112\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$Companion;", "", "()V", "buildAnswerStateData", "", "", "Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerStateData;", "answers", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState;", "convertAnswer", "", "Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload$AnswerData;", "answer", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState$Answered;", "fromAnswers", "Lapptentive/com/android/feedback/survey/model/SurveyResponsePayload;", "id", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SurveyResponsePayload fromAnswers(String id, Map<String, ? extends SurveyAnswerState> answers) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(answers, "answers");
            return new SurveyResponsePayload(null, id, buildAnswerStateData(answers), 1, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final List<AnswerData> convertAnswer(SurveyAnswerState.Answered answer) {
            SurveyQuestionAnswer answer2 = answer.getAnswer();
            int i = 1;
            String str = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (answer2 instanceof SingleLineQuestion.Answer) {
                return CollectionsKt.listOf(new AnswerData(str, ((SingleLineQuestion.Answer) answer.getAnswer()).getValue(), i, objArr3 == true ? 1 : 0));
            }
            if (answer2 instanceof RangeQuestion.Answer) {
                return CollectionsKt.listOf(new AnswerData(objArr2 == true ? 1 : 0, ((RangeQuestion.Answer) answer.getAnswer()).getSelectedIndex(), i, objArr == true ? 1 : 0));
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

        /* JADX WARN: Multi-variable type inference failed */
        private final Map<String, AnswerStateData> buildAnswerStateData(Map<String, ? extends SurveyAnswerState> answers) {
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
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    Object[] objArr3 = 0;
                    if (value instanceof SurveyAnswerState.Empty) {
                        answerStateData = new AnswerStateData("empty", list, i, objArr3 == true ? 1 : 0);
                    } else {
                        if (!(value instanceof SurveyAnswerState.Skipped)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        answerStateData = new AnswerStateData("skipped", objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
                    }
                }
                arrayList.add(TuplesKt.to(key, answerStateData));
            }
            return MapsKt.toMap(arrayList);
        }
    }
}
