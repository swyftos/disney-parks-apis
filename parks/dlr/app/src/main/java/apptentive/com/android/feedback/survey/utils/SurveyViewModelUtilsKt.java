package apptentive.com.android.feedback.survey.utils;

import apptentive.com.android.core.l;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.survey.DefaultSurveyModelFactory;
import apptentive.com.android.feedback.survey.SurveyModelFactory;
import apptentive.com.android.feedback.survey.interaction.SurveyInteraction;
import apptentive.com.android.feedback.survey.model.MultiChoiceQuestion;
import apptentive.com.android.feedback.survey.model.RangeQuestion;
import apptentive.com.android.feedback.survey.model.SingleLineQuestion;
import apptentive.com.android.feedback.survey.model.SurveyAnswerState;
import apptentive.com.android.feedback.survey.model.SurveyModel;
import apptentive.com.android.feedback.survey.model.SurveyQuestion;
import apptentive.com.android.feedback.survey.model.SurveyQuestionAnswer;
import apptentive.com.android.feedback.survey.model.SurveyResponsePayload;
import apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel;
import eb.a;
import fb.d;
import fb.g;
import fb.i;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000\u001a\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a$\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f2\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fH\u0000\u001a.\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0013H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"END_OF_QUESTION_SET", "", "EVENT_CANCEL", "EVENT_CANCEL_PARTIAL", "EVENT_CLOSE", "EVENT_CONTINUE_PARTIAL", "EVENT_SUBMIT", "UNSET_QUESTION_SET", "createSurveyViewModel", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyViewModel;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "surveyModel", "Lapptentive/com/android/feedback/survey/model/SurveyModel;", "getValidAnsweredQuestions", "", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "shownQuestions", "mapAnswersToResponses", "", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "answers", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState;", "apptentive-survey_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SurveyViewModelUtilsKt {

    @NotNull
    public static final String END_OF_QUESTION_SET = "end_question_set";

    @NotNull
    private static final String EVENT_CANCEL = "cancel";

    @NotNull
    private static final String EVENT_CANCEL_PARTIAL = "cancel_partial";

    @NotNull
    private static final String EVENT_CLOSE = "close";

    @NotNull
    private static final String EVENT_CONTINUE_PARTIAL = "continue_partial";

    @NotNull
    private static final String EVENT_SUBMIT = "submit";

    @NotNull
    public static final String UNSET_QUESTION_SET = "unset";

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public static final SurveyViewModel createSurveyViewModel(@NotNull EngagementContext engagementContext) throws Exception {
        Intrinsics.checkNotNullParameter(engagementContext, "context");
        try {
            s sVar = (s) l.a.b().get(SurveyModelFactory.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return createSurveyViewModel(((SurveyModelFactory) obj).getSurveyModel(), engagementContext);
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.survey.SurveyModelFactory");
            }
            throw new p("Provider is not registered: " + SurveyModelFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (i e) {
            throw new i("Survey interaction is missing required keys " + e);
        } catch (Exception unused) {
            d.n(g.a.m(), "Error creating ViewModel. Attempting backup.");
            try {
                Object objA = a.a.a(ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().e("APPTENTIVE", "interaction_backup", ""), SurveyInteraction.class);
                if (objA != null) {
                    return createSurveyViewModel(new DefaultSurveyModelFactory(engagementContext, (SurveyInteraction) objA).getSurveyModel(), engagementContext);
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.survey.interaction.SurveyInteraction");
            } catch (Exception e2) {
                d.e(g.a.m(), "Error creating ViewModel. Backup failed.", e2);
                throw e2;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public static /* synthetic */ SurveyViewModel createSurveyViewModel$default(EngagementContext engagementContext, int i, Object obj) throws p, i {
        if ((i & 1) != 0) {
            engagementContext = ApptentiveKitSDKState.INSTANCE.getEngagementContext();
        }
        return createSurveyViewModel(engagementContext);
    }

    @NotNull
    public static final List<SurveyQuestion<?>> getValidAnsweredQuestions(@NotNull List<? extends SurveyQuestion<?>> list) {
        Intrinsics.checkNotNullParameter(list, "shownQuestions");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            SurveyQuestion surveyQuestion = (SurveyQuestion) obj;
            if (surveyQuestion.getHasValidAnswer() && surveyQuestion.getHasAnswer()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final Map<String, Set<InteractionResponse>> mapAnswersToResponses(@NotNull Map<String, ? extends SurveyAnswerState> map) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(map, "answers");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends SurveyAnswerState> entry : map.entrySet()) {
            if (entry.getValue() instanceof SurveyAnswerState.Answered) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type apptentive.com.android.feedback.survey.model.SurveyAnswerState.Answered");
            SurveyQuestionAnswer answer = ((SurveyAnswerState.Answered) value).getAnswer();
            if (answer instanceof MultiChoiceQuestion.Answer) {
                List<MultiChoiceQuestion.Answer.Choice> choices = ((MultiChoiceQuestion.Answer) answer).getChoices();
                ArrayList arrayList2 = new ArrayList();
                for (MultiChoiceQuestion.Answer.Choice choice : choices) {
                    InteractionResponse otherResponse = choice.getChecked() ? choice.getValue() != null ? new InteractionResponse.OtherResponse(choice.getId(), choice.getValue()) : new InteractionResponse.IdResponse(choice.getId()) : null;
                    if (otherResponse != null) {
                        arrayList2.add(otherResponse);
                    }
                }
                setEmptySet = CollectionsKt.toSet(arrayList2);
            } else if (answer instanceof SingleLineQuestion.Answer) {
                SingleLineQuestion.Answer answer2 = (SingleLineQuestion.Answer) answer;
                setEmptySet = answer2.getValue().length() > 0 ? SetsKt.setOf(new InteractionResponse.StringResponse(answer2.getValue())) : SetsKt.emptySet();
            } else if (answer instanceof RangeQuestion.Answer) {
                Integer selectedIndex = ((RangeQuestion.Answer) answer).getSelectedIndex();
                if (selectedIndex == null || (setEmptySet = SetsKt.setOf(new InteractionResponse.LongResponse(selectedIndex.intValue()))) == null) {
                    setEmptySet = SetsKt.emptySet();
                }
            } else {
                setEmptySet = SetsKt.emptySet();
            }
            arrayList.add(TuplesKt.to(key, setEmptySet));
        }
        return MapsKt.toMap(arrayList);
    }

    private static final SurveyViewModel createSurveyViewModel(final SurveyModel surveyModel, final EngagementContext engagementContext) {
        return new SurveyViewModel(surveyModel, engagementContext.getExecutors(), new Function1<Map<String, ? extends SurveyAnswerState>, Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p {
                invoke((Map<String, ? extends SurveyAnswerState>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public final void invoke(@NotNull Map<String, ? extends SurveyAnswerState> map) throws p {
                Intrinsics.checkNotNullParameter(map, "answers");
                engagementContext.enqueuePayload(SurveyResponsePayload.INSTANCE.fromAnswers(surveyModel.getInteractionId(), map));
                EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(SurveyViewModelUtilsKt.EVENT_SUBMIT, InteractionType.INSTANCE.getSurvey()), surveyModel.getInteractionId(), null, null, null, SurveyViewModelUtilsKt.mapAnswersToResponses(map), 28, null);
            }
        }, new Function1<Map<String, ? extends SurveyAnswerState>, Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.2
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends SurveyAnswerState>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull Map<String, ? extends SurveyAnswerState> map) {
                Intrinsics.checkNotNullParameter(map, "answers");
                EngagementContext.engageToRecordCurrentAnswer$default(engagementContext, SurveyViewModelUtilsKt.mapAnswersToResponses(map), false, 2, null);
            }
        }, new Function1<Map<String, ? extends SurveyAnswerState>, Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.3
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends SurveyAnswerState>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull Map<String, ? extends SurveyAnswerState> map) {
                Intrinsics.checkNotNullParameter(map, "answers");
                engagementContext.engageToRecordCurrentAnswer(SurveyViewModelUtilsKt.mapAnswersToResponses(map), true);
            }
        }, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m167invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m167invoke() {
                EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal("cancel", InteractionType.INSTANCE.getSurvey()), surveyModel.getInteractionId(), null, null, null, null, 60, null);
            }
        }, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m168invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168invoke() {
                EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(SurveyViewModelUtilsKt.EVENT_CANCEL_PARTIAL, InteractionType.INSTANCE.getSurvey()), surveyModel.getInteractionId(), null, null, null, null, 60, null);
            }
        }, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m169invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m169invoke() {
                EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(SurveyViewModelUtilsKt.EVENT_CLOSE, InteractionType.INSTANCE.getSurvey()), surveyModel.getInteractionId(), null, null, null, null, 60, null);
            }
        }, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m170invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m170invoke() {
                EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(SurveyViewModelUtilsKt.EVENT_CONTINUE_PARTIAL, InteractionType.INSTANCE.getSurvey()), surveyModel.getInteractionId(), null, null, null, null, 60, null);
            }
        });
    }
}
