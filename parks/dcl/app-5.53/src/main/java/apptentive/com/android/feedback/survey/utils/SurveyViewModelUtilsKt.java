package apptentive.com.android.feedback.survey.utils;

import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.EngagementContextFactory;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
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
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.serialization.json.JsonConverter;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import apptentive.com.android.util.MissingKeyException;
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

/* JADX INFO: compiled from: SurveyViewModelUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000\u001a\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a$\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f2\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fH\u0000\u001a.\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0013H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"END_OF_QUESTION_SET", "", "EVENT_CANCEL", "EVENT_CANCEL_PARTIAL", "EVENT_CLOSE", "EVENT_CONTINUE_PARTIAL", "EVENT_SUBMIT", "UNSET_QUESTION_SET", "createSurveyViewModel", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyViewModel;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "surveyModel", "Lapptentive/com/android/feedback/survey/model/SurveyModel;", "getValidAnsweredQuestions", "", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "shownQuestions", "mapAnswersToResponses", "", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "answers", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState;", "apptentive-survey_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SurveyViewModelUtilsKt {
    public static final String END_OF_QUESTION_SET = "end_question_set";
    private static final String EVENT_CANCEL = "cancel";
    private static final String EVENT_CANCEL_PARTIAL = "cancel_partial";
    private static final String EVENT_CLOSE = "close";
    private static final String EVENT_CONTINUE_PARTIAL = "continue_partial";
    private static final String EVENT_SUBMIT = "submit";
    public static final String UNSET_QUESTION_SET = "unset";

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public static /* synthetic */ SurveyViewModel createSurveyViewModel$default(EngagementContext engagementContext, int i, Object obj) throws MissingProviderException, MissingKeyException {
        if ((i & 1) != 0) {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(EngagementContextFactory.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj2 = provider.get();
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
            }
            engagementContext = ((EngagementContextFactory) obj2).engagementContext();
        }
        return createSurveyViewModel(engagementContext);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public static final SurveyViewModel createSurveyViewModel(EngagementContext engagementContext) throws Exception {
        Intrinsics.checkNotNullParameter(engagementContext, "context");
        try {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(SurveyModelFactory.class);
            if (provider != null) {
                Object obj = provider.get();
                if (obj != null) {
                    return createSurveyViewModel(((SurveyModelFactory) obj).getSurveyModel(), engagementContext);
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.survey.SurveyModelFactory");
            }
            throw new MissingProviderException("Provider is not registered: " + SurveyModelFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (MissingKeyException e) {
            throw new MissingKeyException("Survey interaction is missing required keys " + e);
        } catch (Exception unused) {
            Log.w(LogTags.INSTANCE.getINTERACTIONS(), "Error creating ViewModel. Attempting backup.");
            try {
                Provider provider2 = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
                if (provider2 == null) {
                    throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                }
                Object obj2 = provider2.get();
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
                }
                Object objFromJson = JsonConverter.INSTANCE.fromJson(((AndroidSharedPrefDataStore) obj2).getString("APPTENTIVE", "interaction_backup", ""), SurveyInteraction.class);
                if (objFromJson != null) {
                    return createSurveyViewModel(new DefaultSurveyModelFactory(engagementContext, (SurveyInteraction) objFromJson).getSurveyModel(), engagementContext);
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.survey.interaction.SurveyInteraction");
            } catch (Exception e2) {
                Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Error creating ViewModel. Backup failed.", e2);
                throw e2;
            }
        }
    }

    private static final SurveyViewModel createSurveyViewModel(final SurveyModel surveyModel, final EngagementContext engagementContext) {
        return new SurveyViewModel(surveyModel, engagementContext.getExecutors(), new Function1<Map<String, ? extends SurveyAnswerState>, Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws MissingProviderException {
                invoke((Map<String, ? extends SurveyAnswerState>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public final void invoke(Map<String, ? extends SurveyAnswerState> map) throws MissingProviderException {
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

            public final void invoke(Map<String, ? extends SurveyAnswerState> map) {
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

            public final void invoke(Map<String, ? extends SurveyAnswerState> map) {
                Intrinsics.checkNotNullParameter(map, "answers");
                engagementContext.engageToRecordCurrentAnswer(SurveyViewModelUtilsKt.mapAnswersToResponses(map), true);
            }
        }, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m177invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m177invoke() {
                EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal("cancel", InteractionType.INSTANCE.getSurvey()), surveyModel.getInteractionId(), null, null, null, null, 60, null);
            }
        }, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m178invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m178invoke() {
                EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(SurveyViewModelUtilsKt.EVENT_CANCEL_PARTIAL, InteractionType.INSTANCE.getSurvey()), surveyModel.getInteractionId(), null, null, null, null, 60, null);
            }
        }, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m179invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m179invoke() {
                EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(SurveyViewModelUtilsKt.EVENT_CLOSE, InteractionType.INSTANCE.getSurvey()), surveyModel.getInteractionId(), null, null, null, null, 60, null);
            }
        }, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt.createSurveyViewModel.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m180invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m180invoke() {
                EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(SurveyViewModelUtilsKt.EVENT_CONTINUE_PARTIAL, InteractionType.INSTANCE.getSurvey()), surveyModel.getInteractionId(), null, null, null, null, 60, null);
            }
        });
    }

    public static final List<SurveyQuestion<?>> getValidAnsweredQuestions(List<? extends SurveyQuestion<?>> list) {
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

    public static final Map<String, Set<InteractionResponse>> mapAnswersToResponses(Map<String, ? extends SurveyAnswerState> map) {
        Set setEmptySet;
        InteractionResponse otherResponse;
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
                    if (choice.getChecked()) {
                        otherResponse = choice.getValue() != null ? new InteractionResponse.OtherResponse(choice.getId(), choice.getValue()) : new InteractionResponse.IdResponse(choice.getId());
                    } else {
                        otherResponse = null;
                    }
                    if (otherResponse != null) {
                        arrayList2.add(otherResponse);
                    }
                }
                setEmptySet = CollectionsKt.toSet(arrayList2);
            } else if (answer instanceof SingleLineQuestion.Answer) {
                SingleLineQuestion.Answer answer2 = (SingleLineQuestion.Answer) answer;
                if (answer2.getValue().length() > 0) {
                    setEmptySet = SetsKt.setOf(new InteractionResponse.StringResponse(answer2.getValue()));
                } else {
                    setEmptySet = SetsKt.emptySet();
                }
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
}
