package apptentive.com.android.feedback.survey.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.xdata.FormField;

/* JADX INFO: compiled from: MultiChoiceQuestion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003()*Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0013J\u0016\u0010\u001e\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\fH\u0002J\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010!H\u0096\u0002J\b\u0010\"\u001a\u00020\u0010H\u0016J\u0010\u0010#\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0002H\u0014J\u0010\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0019H\u0002J\u0010\u0010&\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0002H\u0014J\u0010\u0010'\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0002H\u0014R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\f8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u0006+"}, d2 = {"Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion;", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$Answer;", "id", "", "title", "validationError", FormField.Required.ELEMENT, "", "requiredText", "instructionsText", "answerChoiceConfigs", "", "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$AnswerChoiceConfiguration;", "allowMultipleAnswers", "minSelections", "", "maxSelections", "answer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;ZIILapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$Answer;)V", "getAllowMultipleAnswers", "()Z", "getAnswerChoiceConfigs", "()Ljava/util/List;", "choices", "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$Answer$Choice;", "getChoices", "getMaxSelections", "()I", "getMinSelections", "allChoicesAreValid", "equals", "other", "", "hashCode", "isAnswered", "isChoiceValid", "choice", "isValidAnswer", "validateOptionalQuestion", "Answer", "AnswerChoiceConfiguration", "ChoiceType", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MultiChoiceQuestion extends SurveyQuestion<Answer> {
    private final boolean allowMultipleAnswers;
    private final List<AnswerChoiceConfiguration> answerChoiceConfigs;
    private final int maxSelections;
    private final int minSelections;

    public /* synthetic */ MultiChoiceQuestion(String str, String str2, String str3, boolean z, String str4, String str5, List list, boolean z2, int i, int i2, Answer answer, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, str4, (i3 & 32) != 0 ? null : str5, list, z2, i, i2, (i3 & 1024) != 0 ? null : answer);
    }

    public final List<AnswerChoiceConfiguration> getAnswerChoiceConfigs() {
        return this.answerChoiceConfigs;
    }

    public final boolean getAllowMultipleAnswers() {
        return this.allowMultipleAnswers;
    }

    public final int getMinSelections() {
        return this.minSelections;
    }

    public final int getMaxSelections() {
        return this.maxSelections;
    }

    public MultiChoiceQuestion(String id, String title, String validationError, boolean z, String str, String str2, List<AnswerChoiceConfiguration> answerChoiceConfigs, boolean z2, int i, int i2, Answer answer) {
        Answer answer2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(validationError, "validationError");
        Intrinsics.checkNotNullParameter(answerChoiceConfigs, "answerChoiceConfigs");
        if (answer == null) {
            List<AnswerChoiceConfiguration> list = answerChoiceConfigs;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Answer.Choice(((AnswerChoiceConfiguration) it.next()).getId(), false, null, 6, null));
            }
            answer2 = new Answer(arrayList);
        } else {
            answer2 = answer;
        }
        super(id, title, z, str, str2, validationError, answer2);
        this.answerChoiceConfigs = answerChoiceConfigs;
        this.allowMultipleAnswers = z2;
        this.minSelections = i;
        this.maxSelections = i2;
    }

    public final List<Answer.Choice> getChoices() {
        return getAnswer().getChoices();
    }

    /* JADX INFO: compiled from: MultiChoiceQuestion.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$ChoiceType;", "", "(Ljava/lang/String;I)V", "select_option", "select_other", "Companion", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ChoiceType {
        select_option,
        select_other;


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MultiChoiceQuestion.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$ChoiceType$Companion;", "", "()V", "tryParse", "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$ChoiceType;", "value", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ChoiceType tryParse(String value) {
                if (value != null) {
                    return ChoiceType.valueOf(value);
                }
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: MultiChoiceQuestion.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$AnswerChoiceConfiguration;", "", "type", "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$ChoiceType;", "id", "", "title", "hint", "(Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$ChoiceType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHint", "()Ljava/lang/String;", "getId", "getTitle", "getType", "()Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$ChoiceType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AnswerChoiceConfiguration {
        private final String hint;
        private final String id;
        private final String title;
        private final ChoiceType type;

        public static /* synthetic */ AnswerChoiceConfiguration copy$default(AnswerChoiceConfiguration answerChoiceConfiguration, ChoiceType choiceType, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                choiceType = answerChoiceConfiguration.type;
            }
            if ((i & 2) != 0) {
                str = answerChoiceConfiguration.id;
            }
            if ((i & 4) != 0) {
                str2 = answerChoiceConfiguration.title;
            }
            if ((i & 8) != 0) {
                str3 = answerChoiceConfiguration.hint;
            }
            return answerChoiceConfiguration.copy(choiceType, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChoiceType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getHint() {
            return this.hint;
        }

        public final AnswerChoiceConfiguration copy(ChoiceType type, String id, String title, String hint) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            return new AnswerChoiceConfiguration(type, id, title, hint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnswerChoiceConfiguration)) {
                return false;
            }
            AnswerChoiceConfiguration answerChoiceConfiguration = (AnswerChoiceConfiguration) other;
            return this.type == answerChoiceConfiguration.type && Intrinsics.areEqual(this.id, answerChoiceConfiguration.id) && Intrinsics.areEqual(this.title, answerChoiceConfiguration.title) && Intrinsics.areEqual(this.hint, answerChoiceConfiguration.hint);
        }

        public int hashCode() {
            ChoiceType choiceType = this.type;
            int iHashCode = (((((choiceType == null ? 0 : choiceType.hashCode()) * 31) + this.id.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str = this.hint;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "AnswerChoiceConfiguration(type=" + this.type + ", id=" + this.id + ", title=" + this.title + ", hint=" + this.hint + ')';
        }

        public AnswerChoiceConfiguration(ChoiceType choiceType, String id, String title, String str) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            this.type = choiceType;
            this.id = id;
            this.title = title;
            this.hint = str;
        }

        public /* synthetic */ AnswerChoiceConfiguration(ChoiceType choiceType, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(choiceType, str, str2, (i & 8) != 0 ? null : str3);
        }

        public final ChoiceType getType() {
            return this.type;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getHint() {
            return this.hint;
        }
    }

    /* JADX INFO: compiled from: MultiChoiceQuestion.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$Answer;", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "choices", "", "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$Answer$Choice;", "(Ljava/util/List;)V", "getChoices", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Choice", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Answer implements SurveyQuestionAnswer {
        private final List<Choice> choices;

        /* JADX WARN: Multi-variable type inference failed */
        public Answer() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Answer copy$default(Answer answer, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = answer.choices;
            }
            return answer.copy(list);
        }

        public final List<Choice> component1() {
            return this.choices;
        }

        public final Answer copy(List<Choice> choices) {
            Intrinsics.checkNotNullParameter(choices, "choices");
            return new Answer(choices);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Answer) && Intrinsics.areEqual(this.choices, ((Answer) other).choices);
        }

        public int hashCode() {
            return this.choices.hashCode();
        }

        public String toString() {
            return "Answer(choices=" + this.choices + ')';
        }

        /* JADX INFO: compiled from: MultiChoiceQuestion.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$Answer$Choice;", "", "id", "", "checked", "", "value", "(Ljava/lang/String;ZLjava/lang/String;)V", "getChecked", "()Z", "getId", "()Ljava/lang/String;", "getValue", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class Choice {
            private final boolean checked;
            private final String id;
            private final String value;

            public static /* synthetic */ Choice copy$default(Choice choice, String str, boolean z, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = choice.id;
                }
                if ((i & 2) != 0) {
                    z = choice.checked;
                }
                if ((i & 4) != 0) {
                    str2 = choice.value;
                }
                return choice.copy(str, z, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getChecked() {
                return this.checked;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            public final Choice copy(String id, boolean checked, String value) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new Choice(id, checked, value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Choice)) {
                    return false;
                }
                Choice choice = (Choice) other;
                return Intrinsics.areEqual(this.id, choice.id) && this.checked == choice.checked && Intrinsics.areEqual(this.value, choice.value);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1, types: [int] */
            /* JADX WARN: Type inference failed for: r1v2 */
            /* JADX WARN: Type inference failed for: r1v3 */
            public int hashCode() {
                int iHashCode = this.id.hashCode() * 31;
                boolean z = this.checked;
                ?? r1 = z;
                if (z) {
                    r1 = 1;
                }
                int i = (iHashCode + r1) * 31;
                String str = this.value;
                return i + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Choice(id=" + this.id + ", checked=" + this.checked + ", value=" + this.value + ')';
            }

            public Choice(String id, boolean z, String str) {
                Intrinsics.checkNotNullParameter(id, "id");
                this.id = id;
                this.checked = z;
                this.value = str;
            }

            public /* synthetic */ Choice(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str2);
            }

            public final boolean getChecked() {
                return this.checked;
            }

            public final String getId() {
                return this.id;
            }

            public final String getValue() {
                return this.value;
            }
        }

        public Answer(List<Choice> choices) {
            Intrinsics.checkNotNullParameter(choices, "choices");
            this.choices = choices;
        }

        public /* synthetic */ Answer(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final List<Choice> getChoices() {
            return this.choices;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public boolean isValidAnswer(Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        MultiChoiceQuestion$isValidAnswer$isChecked$1 multiChoiceQuestion$isValidAnswer$isChecked$1 = new Function1<Answer.Choice, Integer>() { // from class: apptentive.com.android.feedback.survey.model.MultiChoiceQuestion$isValidAnswer$isChecked$1
            @Override // kotlin.jvm.functions.Function1
            public final Integer invoke(MultiChoiceQuestion.Answer.Choice choice) {
                Intrinsics.checkNotNullParameter(choice, "choice");
                return Integer.valueOf(choice.getChecked() ? 1 : 0);
            }
        };
        Iterator<T> it = answer.getChoices().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += multiChoiceQuestion$isValidAnswer$isChecked$1.invoke(it.next()).intValue();
        }
        return iIntValue <= this.maxSelections && this.minSelections <= iIntValue && allChoicesAreValid(answer.getChoices());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public boolean validateOptionalQuestion(Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        if (!getHasAnswer()) {
            return true;
        }
        MultiChoiceQuestion$validateOptionalQuestion$isChecked$1 multiChoiceQuestion$validateOptionalQuestion$isChecked$1 = new Function1<Answer.Choice, Integer>() { // from class: apptentive.com.android.feedback.survey.model.MultiChoiceQuestion$validateOptionalQuestion$isChecked$1
            @Override // kotlin.jvm.functions.Function1
            public final Integer invoke(MultiChoiceQuestion.Answer.Choice choice) {
                Intrinsics.checkNotNullParameter(choice, "choice");
                return Integer.valueOf(choice.getChecked() ? 1 : 0);
            }
        };
        Iterator<T> it = answer.getChoices().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += multiChoiceQuestion$validateOptionalQuestion$isChecked$1.invoke(it.next()).intValue();
        }
        return iIntValue <= this.maxSelections && this.minSelections <= iIntValue && allChoicesAreValid(answer.getChoices());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public boolean isAnswered(Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        MultiChoiceQuestion$isAnswered$isChecked$1 multiChoiceQuestion$isAnswered$isChecked$1 = new Function1<Answer.Choice, Integer>() { // from class: apptentive.com.android.feedback.survey.model.MultiChoiceQuestion$isAnswered$isChecked$1
            @Override // kotlin.jvm.functions.Function1
            public final Integer invoke(MultiChoiceQuestion.Answer.Choice choice) {
                Intrinsics.checkNotNullParameter(choice, "choice");
                return Integer.valueOf(choice.getChecked() ? 1 : 0);
            }
        };
        Iterator<T> it = answer.getChoices().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += multiChoiceQuestion$isAnswered$isChecked$1.invoke(it.next()).intValue();
        }
        return iIntValue > 0;
    }

    private final boolean allChoicesAreValid(List<Answer.Choice> choices) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : choices) {
            if (((Answer.Choice) obj).getChecked()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!isChoiceValid((Answer.Choice) it.next())) {
                return false;
            }
        }
        return true;
    }

    private final boolean isChoiceValid(Answer.Choice choice) {
        Object next;
        String value;
        Iterator<T> it = this.answerChoiceConfigs.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((AnswerChoiceConfiguration) next).getId(), choice.getId()));
        AnswerChoiceConfiguration answerChoiceConfiguration = (AnswerChoiceConfiguration) next;
        if (answerChoiceConfiguration == null) {
            throw new IllegalArgumentException("Unknown choice id: " + choice.getId());
        }
        if (answerChoiceConfiguration.getType() != ChoiceType.select_option) {
            return (answerChoiceConfiguration.getType() != ChoiceType.select_other || (value = choice.getValue()) == null || StringsKt.isBlank(value)) ? false : true;
        }
        return true;
    }

    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiChoiceQuestion) || !super.equals(other)) {
            return false;
        }
        MultiChoiceQuestion multiChoiceQuestion = (MultiChoiceQuestion) other;
        return Intrinsics.areEqual(this.answerChoiceConfigs, multiChoiceQuestion.answerChoiceConfigs) && this.allowMultipleAnswers == multiChoiceQuestion.allowMultipleAnswers && this.minSelections == multiChoiceQuestion.minSelections && this.maxSelections == multiChoiceQuestion.maxSelections && Intrinsics.areEqual(getInstructionsText(), multiChoiceQuestion.getInstructionsText());
    }

    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + this.answerChoiceConfigs.hashCode()) * 31) + Boolean.hashCode(this.allowMultipleAnswers)) * 31) + this.minSelections) * 31) + this.maxSelections) * 31;
        String instructionsText = getInstructionsText();
        return iHashCode + (instructionsText != null ? instructionsText.hashCode() : 0);
    }
}
