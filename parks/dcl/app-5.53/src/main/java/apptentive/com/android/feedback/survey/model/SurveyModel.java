package apptentive.com.android.feedback.survey.model;

import android.text.Spanned;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.core.ResettableDelegate;
import apptentive.com.android.feedback.engagement.EngagementContextFactory;
import apptentive.com.android.feedback.model.InvocationData;
import apptentive.com.android.feedback.survey.interaction.DefaultSurveyQuestionConverter;
import apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt;
import apptentive.com.android.util.StringUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SurveyModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B³\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010N\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0\u0005J\u0006\u0010O\u001a\u000206J\b\u0010P\u001a\u0004\u0018\u00010\u0003J#\u0010Q\u001a\u0002HR\"\f\b\u0000\u0010R*\u0006\u0012\u0002\b\u00030%2\u0006\u0010S\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010TJ\b\u0010U\u001a\u00020VH\u0007J\b\u0010W\u001a\u00020VH\u0002J\b\u0010X\u001a\u00020VH\u0002J\b\u0010Y\u001a\u00020VH\u0002J\b\u0010Z\u001a\u00020VH\u0002J'\u0010[\u001a\u00020V\"\b\b\u0000\u0010R*\u00020\\2\u0006\u0010S\u001a\u00020\u00032\u0006\u0010]\u001a\u0002HRH\u0007¢\u0006\u0002\u0010^R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\u00020\u0003X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010#R\u001b\u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0\u00058F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0014\u0010+\u001a\u00020\u0003X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR+\u0010/\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b0\u0010\u001c\"\u0004\b1\u0010#R\u001a\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020605X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00107\u001a\u000208¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010'R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u001cR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u000e\u0010C\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001c\"\u0004\bG\u0010#R\u0014\u0010H\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u001c¨\u0006_"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyModel;", "", "interactionId", "", "questionSet", "", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionSet;", "name", "surveyIntroduction", "introButtonText", "submitText", "requiredText", "validationError", "showSuccessMessage", "", "successMessage", "successButtonText", "termsAndConditionsLinkText", "Landroid/text/Spanned;", "disclaimerText", "renderAs", "Lapptentive/com/android/feedback/survey/model/RenderAs;", "closeConfirmTitle", "closeConfirmMessage", "closeConfirmCloseText", "closeConfirmBackText", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Landroid/text/Spanned;Ljava/lang/String;Lapptentive/com/android/feedback/survey/model/RenderAs;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCloseConfirmBackText", "()Ljava/lang/String;", "getCloseConfirmCloseText", "getCloseConfirmMessage", "getCloseConfirmTitle", "currentPageID", "getCurrentPageID$apptentive_survey_release", "setCurrentPageID$apptentive_survey_release", "(Ljava/lang/String;)V", "currentQuestions", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "getCurrentQuestions", "()Ljava/util/List;", "getDisclaimerText", "getInteractionId", "getIntroButtonText", "introPageID", "getIntroPageID$apptentive_survey_release", "getName", "<set-?>", "nextQuestionSetId", "getNextQuestionSetId", "setNextQuestionSetId", "nextQuestionSetId$delegate", "Lapptentive/com/android/core/ResettableDelegate;", "pages", "", "Lapptentive/com/android/feedback/survey/model/SurveyPageData;", "questionListSubject", "Lapptentive/com/android/feedback/survey/model/QuestionListSubject;", "getQuestionListSubject", "()Lapptentive/com/android/feedback/survey/model/QuestionListSubject;", "getQuestionSet", "getRenderAs", "()Lapptentive/com/android/feedback/survey/model/RenderAs;", "getRequiredText", "getShowSuccessMessage", "()Z", "setShowSuccessMessage", "(Z)V", "singlePageID", "getSubmitText", "getSuccessButtonText", "getSuccessMessage", "setSuccessMessage", "successPageID", "getSuccessPageID", "getSurveyIntroduction", "getTermsAndConditionsLinkText", "()Landroid/text/Spanned;", "getValidationError", "getAllQuestionsInTheSurvey", "getCurrentPage", "getNextQuestionSet", "getQuestion", "T", "questionId", "(Ljava/lang/String;)Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "goToNextPage", "", "setIntroPage", "setListSurveyPage", "setQuestionsPage", "setSuccessPage", "updateAnswer", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "answer", "(Ljava/lang/String;Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;)V", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyModel {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(SurveyModel.class, "nextQuestionSetId", "getNextQuestionSetId()Ljava/lang/String;", 0))};
    private final String closeConfirmBackText;
    private final String closeConfirmCloseText;
    private final String closeConfirmMessage;
    private final String closeConfirmTitle;
    public String currentPageID;
    private final String disclaimerText;
    private final String interactionId;
    private final String introButtonText;
    private final String introPageID;
    private final String name;

    /* JADX INFO: renamed from: nextQuestionSetId$delegate, reason: from kotlin metadata */
    private final ResettableDelegate nextQuestionSetId;
    private final Map<String, SurveyPageData> pages;
    private final QuestionListSubject questionListSubject;
    private final List<SurveyQuestionSet> questionSet;
    private final RenderAs renderAs;
    private final String requiredText;
    private boolean showSuccessMessage;
    private final String singlePageID;
    private final String submitText;
    private final String successButtonText;
    private String successMessage;
    private final String successPageID;
    private final String surveyIntroduction;
    private final Spanned termsAndConditionsLinkText;
    private final String validationError;

    /* JADX INFO: compiled from: SurveyModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RenderAs.values().length];
            try {
                iArr[RenderAs.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RenderAs.PAGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SurveyModel(String str, List<SurveyQuestionSet> list, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, String str9, Spanned spanned, String str10, RenderAs renderAs, String str11, String str12, String str13, String str14) {
        Intrinsics.checkNotNullParameter(str, "interactionId");
        Intrinsics.checkNotNullParameter(list, "questionSet");
        Intrinsics.checkNotNullParameter(str5, "submitText");
        Intrinsics.checkNotNullParameter(str6, "requiredText");
        Intrinsics.checkNotNullParameter(renderAs, "renderAs");
        this.interactionId = str;
        this.questionSet = list;
        this.name = str2;
        this.surveyIntroduction = str3;
        this.introButtonText = str4;
        this.submitText = str5;
        this.requiredText = str6;
        this.validationError = str7;
        this.showSuccessMessage = z;
        this.successMessage = str8;
        this.successButtonText = str9;
        this.termsAndConditionsLinkText = spanned;
        this.disclaimerText = str10;
        this.renderAs = renderAs;
        this.closeConfirmTitle = str11;
        this.closeConfirmMessage = str12;
        this.closeConfirmCloseText = str13;
        this.closeConfirmBackText = str14;
        this.pages = new LinkedHashMap();
        this.singlePageID = "single";
        this.introPageID = "intro";
        this.successPageID = "success";
        int i = WhenMappings.$EnumSwitchMapping$0[renderAs.ordinal()];
        if (i == 1) {
            setListSurveyPage();
        } else if (i == 2) {
            setIntroPage();
            setSuccessPage();
            setQuestionsPage();
        }
        this.questionListSubject = new QuestionListSubject(getCurrentPage().getQuestions());
        this.nextQuestionSetId = new ResettableDelegate(SurveyViewModelUtilsKt.UNSET_QUESTION_SET, new Function0<String>() { // from class: apptentive.com.android.feedback.survey.model.SurveyModel$nextQuestionSetId$2
            {
                super(0);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public final String invoke() throws MissingProviderException {
                String nextQuestionSet = this.this$0.getNextQuestionSet();
                return (nextQuestionSet == null || nextQuestionSet.length() == 0) ? SurveyViewModelUtilsKt.END_OF_QUESTION_SET : nextQuestionSet;
            }
        });
    }

    public final String getInteractionId() {
        return this.interactionId;
    }

    public final List<SurveyQuestionSet> getQuestionSet() {
        return this.questionSet;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSurveyIntroduction() {
        return this.surveyIntroduction;
    }

    public final String getIntroButtonText() {
        return this.introButtonText;
    }

    public final String getSubmitText() {
        return this.submitText;
    }

    public final String getRequiredText() {
        return this.requiredText;
    }

    public final String getValidationError() {
        return this.validationError;
    }

    public final boolean getShowSuccessMessage() {
        return this.showSuccessMessage;
    }

    public final void setShowSuccessMessage(boolean z) {
        this.showSuccessMessage = z;
    }

    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public final void setSuccessMessage(String str) {
        this.successMessage = str;
    }

    public final String getSuccessButtonText() {
        return this.successButtonText;
    }

    public final Spanned getTermsAndConditionsLinkText() {
        return this.termsAndConditionsLinkText;
    }

    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    public final RenderAs getRenderAs() {
        return this.renderAs;
    }

    public final String getCloseConfirmTitle() {
        return this.closeConfirmTitle;
    }

    public final String getCloseConfirmMessage() {
        return this.closeConfirmMessage;
    }

    public final String getCloseConfirmCloseText() {
        return this.closeConfirmCloseText;
    }

    public final String getCloseConfirmBackText() {
        return this.closeConfirmBackText;
    }

    public final String getCurrentPageID$apptentive_survey_release() {
        String str = this.currentPageID;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentPageID");
        return null;
    }

    public final void setCurrentPageID$apptentive_survey_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentPageID = str;
    }

    /* JADX INFO: renamed from: getIntroPageID$apptentive_survey_release, reason: from getter */
    public final String getIntroPageID() {
        return this.introPageID;
    }

    public final String getSuccessPageID() {
        return this.successPageID;
    }

    public final QuestionListSubject getQuestionListSubject() {
        return this.questionListSubject;
    }

    public final List<SurveyQuestion<?>> getCurrentQuestions() {
        return (List) this.questionListSubject.getValue();
    }

    public final String getNextQuestionSetId() {
        return (String) this.nextQuestionSetId.getValue(this, $$delegatedProperties[0]);
    }

    public final void setNextQuestionSetId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextQuestionSetId.setValue(this, $$delegatedProperties[0], str);
    }

    public final SurveyPageData getCurrentPage() {
        SurveyPageData surveyPageData = this.pages.get(getCurrentPageID$apptentive_survey_release());
        if (surveyPageData != null) {
            return surveyPageData;
        }
        throw new IllegalStateException("Current page cannot be null");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final String getNextQuestionSet() throws MissingProviderException {
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(EngagementContextFactory.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
        }
        String nextQuestionSet = ((EngagementContextFactory) obj).engagementContext().getNextQuestionSet(getCurrentPage().getInvocations());
        if (nextQuestionSet != null && nextQuestionSet.length() != 0) {
            return nextQuestionSet;
        }
        Map<String, SurveyPageData> map = this.pages;
        if (!map.containsKey(this.successPageID) || Intrinsics.areEqual(getCurrentPageID$apptentive_survey_release(), this.successPageID)) {
            map = null;
        }
        if (map != null) {
            return this.successPageID;
        }
        return null;
    }

    public final void goToNextPage() {
        setCurrentPageID$apptentive_survey_release(getNextQuestionSetId());
        setNextQuestionSetId(SurveyViewModelUtilsKt.UNSET_QUESTION_SET);
        SurveyPageData surveyPageData = this.pages.get(getCurrentPageID$apptentive_survey_release());
        if (surveyPageData != null) {
            this.questionListSubject.setValue(surveyPageData.getQuestions());
            this.questionListSubject.updateCachedList(surveyPageData.getQuestions());
        }
    }

    public final <T extends SurveyQuestionAnswer> void updateAnswer(String questionId, T answer) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(answer, "answer");
        this.questionListSubject.updateAnswer(questionId, answer);
    }

    public final <T extends SurveyQuestion<?>> T getQuestion(String questionId) {
        Object next;
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Iterator<T> it = getCurrentQuestions().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SurveyQuestion) next).getId(), questionId));
        T t = (T) next;
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("Question not found: " + questionId);
    }

    public final List<SurveyQuestion<?>> getAllQuestionsInTheSurvey() {
        List<SurveyQuestionSet> list = this.questionSet;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<Map<String, Object>> questions = ((SurveyQuestionSet) it.next()).getQuestions();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(questions, 10));
            Iterator<T> it2 = questions.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new DefaultSurveyQuestionConverter().convert((Map) it2.next(), this.requiredText));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }

    private final void setListSurveyPage() {
        this.pages.put(this.singlePageID, new SurveyPageData(this.singlePageID, this.surveyIntroduction, this.disclaimerText, this.showSuccessMessage ? this.successMessage : null, getAllQuestionsInTheSurvey(), SurveyPageData.PageIndicatorStatus.HIDE.toInt(), this.submitText, CollectionsKt.emptyList()));
        setCurrentPageID$apptentive_survey_release(this.singlePageID);
    }

    private final void setIntroPage() {
        SurveyQuestionSet surveyQuestionSet = (SurveyQuestionSet) CollectionsKt.firstOrNull(this.questionSet);
        String id = surveyQuestionSet != null ? surveyQuestionSet.getId() : null;
        if (id == null) {
            id = "";
        }
        if (StringUtilsKt.isNotNullOrEmpty(this.surveyIntroduction) || StringUtilsKt.isNotNullOrEmpty(this.disclaimerText)) {
            this.pages.put(this.introPageID, new SurveyPageData(this.introPageID, this.surveyIntroduction, this.disclaimerText, null, CollectionsKt.emptyList(), SurveyPageData.PageIndicatorStatus.SHOW_NO_PROGRESS.toInt(), this.introButtonText, CollectionsKt.listOf(new InvocationData(id, MapsKt.emptyMap()))));
            setCurrentPageID$apptentive_survey_release(this.introPageID);
        } else {
            setCurrentPageID$apptentive_survey_release(id);
        }
    }

    private final void setSuccessPage() {
        String str = this.successMessage;
        String str2 = this.successButtonText;
        if (!this.showSuccessMessage || str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return;
        }
        this.pages.put(this.successPageID, new SurveyPageData(this.successPageID, null, this.disclaimerText, str, CollectionsKt.emptyList(), SurveyPageData.PageIndicatorStatus.HIDE.toInt(), str2, CollectionsKt.emptyList()));
    }

    private final void setQuestionsPage() {
        int i = 0;
        for (Object obj : this.questionSet) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SurveyQuestionSet surveyQuestionSet = (SurveyQuestionSet) obj;
            List<Map<String, Object>> questions = surveyQuestionSet.getQuestions();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(questions, 10));
            Iterator<T> it = questions.iterator();
            while (it.hasNext()) {
                arrayList.add(new DefaultSurveyQuestionConverter().convert((Map) it.next(), this.requiredText));
            }
            SurveyPageData surveyPageData = new SurveyPageData(surveyQuestionSet.getId(), null, null, null, arrayList, Integer.valueOf(i), surveyQuestionSet.getButtonText(), surveyQuestionSet.getInvokes());
            this.pages.put(surveyPageData.getId(), surveyPageData);
            i = i2;
        }
    }
}
