package apptentive.com.android.feedback.survey.viewmodel;

import android.text.Spanned;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import apptentive.com.android.concurrent.Executors;
import apptentive.com.android.core.AsLiveDataKt;
import apptentive.com.android.core.LiveEvent;
import apptentive.com.android.feedback.survey.model.MultiChoiceQuestion;
import apptentive.com.android.feedback.survey.model.MultiChoiceQuestionKt;
import apptentive.com.android.feedback.survey.model.RangeQuestion;
import apptentive.com.android.feedback.survey.model.RenderAs;
import apptentive.com.android.feedback.survey.model.SingleLineQuestion;
import apptentive.com.android.feedback.survey.model.SurveyAnswerState;
import apptentive.com.android.feedback.survey.model.SurveyModel;
import apptentive.com.android.feedback.survey.model.SurveyPageData;
import apptentive.com.android.feedback.survey.model.SurveyQuestion;
import apptentive.com.android.feedback.survey.utils.SurveyViewModelUtilsKt;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.util.ListExtensionsKt;
import apptentive.com.android.util.StringUtilsKt;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SurveyViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001BÉ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\"\u0010\u0006\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\u000b0\u0007j\u0002`\f\u0012\"\u0010\r\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\u000b0\u0007j\u0002`\u000e\u0012\"\u0010\u000f\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\u000b0\u0007j\u0002`\u0010\u0012\u0010\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0012j\u0002`\u0013\u0012\u0010\u0010\u0014\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0012j\u0002`\u0015\u0012\u0010\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0012j\u0002`\u0017\u0012\u0010\u0010\u0018\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0012j\u0002`\u0019¢\u0006\u0002\u0010\u001aJ\u0006\u0010R\u001a\u00020\u000bJ\u0016\u0010S\u001a\b\u0012\u0004\u0012\u00020'0\u001c2\u0006\u0010T\u001a\u00020UH\u0002J\u001c\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'040\u001c2\u0006\u0010T\u001a\u00020UH\u0002J\u001a\u0010W\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\"2\b\b\u0002\u0010X\u001a\u00020\"H\u0007J\r\u0010Y\u001a\u00020-H\u0000¢\u0006\u0002\bZJ\b\u0010[\u001a\u00020\"H\u0002J\u0006\u0010\\\u001a\u00020\u000bJ\b\u0010\r\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u000bH\u0002J\b\u0010]\u001a\u00020\u000bH\u0002J\b\u0010^\u001a\u00020\u000bH\u0002J\u0006\u0010_\u001a\u00020\u000bJ\b\u0010`\u001a\u00020\u000bH\u0002J\u0016\u0010a\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020\t2\u0006\u0010c\u001a\u00020-J\u0016\u0010a\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020\t2\u0006\u0010d\u001a\u00020\tJ(\u0010a\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020\t2\u0006\u0010e\u001a\u00020\t2\u0006\u0010f\u001a\u00020\"2\b\u0010g\u001a\u0004\u0018\u00010\tJ\u0016\u0010h\u001a\u00020\u000b2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012H\u0002J\b\u0010j\u001a\u00020\u000bH\u0002J\u0010\u0010k\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020\"H\u0002R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001c¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0\u001c¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u001c¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020-0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010$R\u0011\u00102\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u001d\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'040\u001c¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0018\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0012j\u0002`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0012j\u0002`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0014\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0012j\u0002`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0012j\u0002`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\u000b0\u0007j\u0002`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00106\u001a\u00020-¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0019\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\u001c¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u001eR\u0016\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010<\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030=040\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\u000b0\u0007j\u0002`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\u000b0\u0007j\u0002`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\"0\u001c¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u001eR\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020\"0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010A\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030=0BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010D\u001a\u00020E¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0014\u0010H\u001a\b\u0012\u0004\u0012\u00020J0IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010L\u001a\u0004\u0018\u00010M¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0013\u0010P\u001a\u0004\u0018\u00010M¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010O¨\u0006m"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyViewModel;", "Landroidx/lifecycle/ViewModel;", "model", "Lapptentive/com/android/feedback/survey/model/SurveyModel;", "executors", "Lapptentive/com/android/concurrent/Executors;", "onSubmit", "Lkotlin/Function1;", "", "", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState;", "", "Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitCallback;", "recordCurrentAnswer", "Lapptentive/com/android/feedback/survey/viewmodel/RecordCurrentAnswerCallback;", "resetCurrentAnswer", "Lapptentive/com/android/feedback/survey/viewmodel/ResetCurrentAnswerCallback;", "onCancel", "Lkotlin/Function0;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyCancelCallback;", "onCancelPartial", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyCancelPartialCallback;", "onClose", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyCloseCallback;", "onBackToSurvey", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyContinuePartialCallback;", "(Lapptentive/com/android/feedback/survey/model/SurveyModel;Lapptentive/com/android/concurrent/Executors;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "advanceButtonText", "Landroidx/lifecycle/LiveData;", "getAdvanceButtonText", "()Landroidx/lifecycle/LiveData;", "advanceButtonTextEvent", "Lapptentive/com/android/core/LiveEvent;", "allRequiredAnswersAreValid", "", "getAllRequiredAnswersAreValid$apptentive_survey_release", "()Z", "anyQuestionWasAnswered", "currentPage", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "getCurrentPage", "exitEvent", "exitStream", "getExitStream", "firstInvalidQuestionIndex", "", "getFirstInvalidQuestionIndex", "firstInvalidQuestionIndexEvent", "hasAnyAnswer", "getHasAnyAnswer", "isPaged", "listItems", "", "getListItems", "pageCount", "getPageCount", "()I", "progressBarNumber", "getProgressBarNumber", "progressBarNumberEvent", "questionsStream", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "showConfirmation", "getShowConfirmation", "showConfirmationEvent", "shownQuestions", "", "submitAttempted", "surveyCancelConfirmationDisplay", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyCancelConfirmationDisplay;", "getSurveyCancelConfirmationDisplay", "()Lapptentive/com/android/feedback/survey/viewmodel/SurveyCancelConfirmationDisplay;", "surveySubmitMessageState", "Landroidx/lifecycle/MutableLiveData;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;", "surveySubmitted", "termsAndConditions", "Landroid/text/Spanned;", "getTermsAndConditions", "()Landroid/text/Spanned;", "title", "getTitle", "advancePage", "createPageItemLiveData", "questionListItemFactory", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItemFactory;", "createQuestionListLiveData", "exit", "successfulSubmit", "getFirstInvalidRequiredQuestionIndex", "getFirstInvalidRequiredQuestionIndex$apptentive_survey_release", "isLastQuestionInSurvey", "onBackToSurveyFromConfirmationDialog", "showSuccessMessage", "showSuccessPage", "submitListSurvey", "submitSurvey", "updateAnswer", "questionId", "selectedIndex", "value", "choiceId", "selected", MessagingConstants.ContentCard.UIKeys.TEXT, "updateModel", "callback", "updatePageErrors", "updateQuestionAnsweredFlag", "updated", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyViewModel extends ViewModel {
    private final LiveData<String> advanceButtonText;
    private final LiveEvent<String> advanceButtonTextEvent;
    private boolean anyQuestionWasAnswered;
    private final LiveData<SurveyListItem> currentPage;
    private final Executors executors;
    private final LiveEvent<Boolean> exitEvent;
    private final LiveData<Boolean> exitStream;
    private final LiveData<Integer> firstInvalidQuestionIndex;
    private final LiveEvent<Integer> firstInvalidQuestionIndexEvent;
    private final boolean isPaged;
    private final LiveData<List<SurveyListItem>> listItems;
    private final SurveyModel model;
    private final Function0<Unit> onBackToSurvey;
    private final Function0<Unit> onCancel;
    private final Function0<Unit> onCancelPartial;
    private final Function0<Unit> onClose;
    private final Function1<Map<String, ? extends SurveyAnswerState>, Unit> onSubmit;
    private final int pageCount;
    private final LiveData<Integer> progressBarNumber;
    private final LiveEvent<Integer> progressBarNumberEvent;
    private final LiveData<List<SurveyQuestion<?>>> questionsStream;
    private final Function1<Map<String, ? extends SurveyAnswerState>, Unit> recordCurrentAnswer;
    private final Function1<Map<String, ? extends SurveyAnswerState>, Unit> resetCurrentAnswer;
    private final LiveData<Boolean> showConfirmation;
    private final LiveEvent<Boolean> showConfirmationEvent;
    private final List<SurveyQuestion<?>> shownQuestions;
    private boolean submitAttempted;
    private final SurveyCancelConfirmationDisplay surveyCancelConfirmationDisplay;
    private final MutableLiveData<SurveySubmitMessageState> surveySubmitMessageState;
    private boolean surveySubmitted;
    private final Spanned termsAndConditions;
    private final Spanned title;

    /* JADX WARN: Multi-variable type inference failed */
    public SurveyViewModel(SurveyModel surveyModel, Executors executors, Function1<? super Map<String, ? extends SurveyAnswerState>, Unit> function1, Function1<? super Map<String, ? extends SurveyAnswerState>, Unit> function2, Function1<? super Map<String, ? extends SurveyAnswerState>, Unit> function3, Function0<Unit> function0, Function0<Unit> function4, Function0<Unit> function5, Function0<Unit> function6) {
        Intrinsics.checkNotNullParameter(surveyModel, "model");
        Intrinsics.checkNotNullParameter(executors, "executors");
        Intrinsics.checkNotNullParameter(function1, "onSubmit");
        Intrinsics.checkNotNullParameter(function2, "recordCurrentAnswer");
        Intrinsics.checkNotNullParameter(function3, "resetCurrentAnswer");
        Intrinsics.checkNotNullParameter(function0, "onCancel");
        Intrinsics.checkNotNullParameter(function4, "onCancelPartial");
        Intrinsics.checkNotNullParameter(function5, "onClose");
        Intrinsics.checkNotNullParameter(function6, "onBackToSurvey");
        this.model = surveyModel;
        this.executors = executors;
        this.onSubmit = function1;
        this.recordCurrentAnswer = function2;
        this.resetCurrentAnswer = function3;
        this.onCancel = function0;
        this.onCancelPartial = function4;
        this.onClose = function5;
        this.onBackToSurvey = function6;
        this.questionsStream = AsLiveDataKt.asLiveData(surveyModel.getQuestionListSubject());
        this.shownQuestions = new ArrayList();
        LiveEvent<Integer> liveEvent = new LiveEvent<>();
        this.firstInvalidQuestionIndexEvent = liveEvent;
        this.firstInvalidQuestionIndex = liveEvent;
        this.surveySubmitMessageState = new MutableLiveData<>();
        this.listItems = createQuestionListLiveData(new DefaultSurveyQuestionListItemFactory());
        this.currentPage = createPageItemLiveData(new DefaultSurveyQuestionListItemFactory());
        LiveEvent<String> liveEvent2 = new LiveEvent<>();
        this.advanceButtonTextEvent = liveEvent2;
        this.advanceButtonText = liveEvent2;
        LiveEvent<Integer> liveEvent3 = new LiveEvent<>();
        this.progressBarNumberEvent = liveEvent3;
        this.progressBarNumber = liveEvent3;
        LiveEvent<Boolean> liveEvent4 = new LiveEvent<>();
        this.exitEvent = liveEvent4;
        this.exitStream = liveEvent4;
        LiveEvent<Boolean> liveEvent5 = new LiveEvent<>();
        this.showConfirmationEvent = liveEvent5;
        this.showConfirmation = liveEvent5;
        this.title = HtmlWrapper.INSTANCE.linkifiedHTMLString(surveyModel.getName());
        this.termsAndConditions = surveyModel.getTermsAndConditionsLinkText();
        this.isPaged = surveyModel.getRenderAs() == RenderAs.PAGED;
        this.pageCount = surveyModel.getQuestionSet().size();
        this.surveyCancelConfirmationDisplay = new SurveyCancelConfirmationDisplay(surveyModel.getCloseConfirmTitle(), surveyModel.getCloseConfirmMessage(), surveyModel.getCloseConfirmBackText(), surveyModel.getCloseConfirmCloseText());
    }

    public final LiveData<Integer> getFirstInvalidQuestionIndex() {
        return this.firstInvalidQuestionIndex;
    }

    public final boolean getAllRequiredAnswersAreValid$apptentive_survey_release() {
        return getFirstInvalidRequiredQuestionIndex$apptentive_survey_release() == -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getHasAnyAnswer() {
        List<SurveyQuestion<?>> currentQuestions = this.model.getCurrentQuestions();
        if ((currentQuestions instanceof Collection) && currentQuestions.isEmpty()) {
            return false;
        }
        Iterator<T> it = currentQuestions.iterator();
        while (it.hasNext()) {
            if (((SurveyQuestion) it.next()).getHasAnswer()) {
                return true;
            }
        }
        return false;
    }

    public final LiveData<List<SurveyListItem>> getListItems() {
        return this.listItems;
    }

    public final LiveData<SurveyListItem> getCurrentPage() {
        return this.currentPage;
    }

    public final LiveData<String> getAdvanceButtonText() {
        return this.advanceButtonText;
    }

    public final LiveData<Integer> getProgressBarNumber() {
        return this.progressBarNumber;
    }

    public final LiveData<Boolean> getExitStream() {
        return this.exitStream;
    }

    public final LiveData<Boolean> getShowConfirmation() {
        return this.showConfirmation;
    }

    public final Spanned getTitle() {
        return this.title;
    }

    public final Spanned getTermsAndConditions() {
        return this.termsAndConditions;
    }

    /* JADX INFO: renamed from: isPaged, reason: from getter */
    public final boolean getIsPaged() {
        return this.isPaged;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    public final SurveyCancelConfirmationDisplay getSurveyCancelConfirmationDisplay() {
        return this.surveyCancelConfirmationDisplay;
    }

    public final void updateAnswer(final String questionId, final String value) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(value, "value");
        SurveyQuestion question = this.model.getQuestion(questionId);
        Intrinsics.checkNotNull(question, "null cannot be cast to non-null type apptentive.com.android.feedback.survey.model.SingleLineQuestion");
        if (Intrinsics.areEqual(((SingleLineQuestion) question).getAnswer(), new SingleLineQuestion.Answer(value))) {
            return;
        }
        updateModel(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.updateAnswer.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m189invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m189invoke() {
                SurveyViewModel.this.model.updateAnswer(questionId, new SingleLineQuestion.Answer(value));
                SurveyViewModel surveyViewModel = SurveyViewModel.this;
                surveyViewModel.updateQuestionAnsweredFlag(surveyViewModel.getHasAnyAnswer());
            }
        });
    }

    public final void updateAnswer(final String questionId, final int selectedIndex) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        SurveyQuestion question = this.model.getQuestion(questionId);
        Intrinsics.checkNotNull(question, "null cannot be cast to non-null type apptentive.com.android.feedback.survey.model.RangeQuestion");
        if (Intrinsics.areEqual(((RangeQuestion) question).getAnswer(), new RangeQuestion.Answer(Integer.valueOf(selectedIndex)))) {
            return;
        }
        updateModel(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.updateAnswer.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m190invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m190invoke() {
                SurveyViewModel.this.model.updateAnswer(questionId, new RangeQuestion.Answer(Integer.valueOf(selectedIndex)));
                SurveyViewModel surveyViewModel = SurveyViewModel.this;
                surveyViewModel.updateQuestionAnsweredFlag(surveyViewModel.getHasAnyAnswer());
            }
        });
    }

    public final void updateAnswer(final String questionId, final String choiceId, final boolean selected, final String text) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(choiceId, "choiceId");
        updateModel(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.updateAnswer.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m191invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m191invoke() {
                MultiChoiceQuestion multiChoiceQuestion = (MultiChoiceQuestion) SurveyViewModel.this.model.getQuestion(questionId);
                MultiChoiceQuestion.Answer answer = multiChoiceQuestion.getAnswer();
                MultiChoiceQuestion.Answer answerUpdate = MultiChoiceQuestionKt.update(answer, choiceId, selected, multiChoiceQuestion.getAllowMultipleAnswers(), text);
                if (Intrinsics.areEqual(answer, answerUpdate)) {
                    return;
                }
                SurveyViewModel.this.model.updateAnswer(questionId, answerUpdate);
                SurveyViewModel surveyViewModel = SurveyViewModel.this;
                surveyViewModel.updateQuestionAnsweredFlag(surveyViewModel.getHasAnyAnswer());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateQuestionAnsweredFlag(final boolean updated) {
        this.executors.getMain().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.updateQuestionAnsweredFlag.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m192invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m192invoke() {
                SurveyViewModel surveyViewModel = SurveyViewModel.this;
                surveyViewModel.anyQuestionWasAnswered = surveyViewModel.anyQuestionWasAnswered || updated;
            }
        });
    }

    public final void submitListSurvey() {
        this.submitAttempted = true;
        updateModel(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.submitListSurvey.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m188invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m188invoke() {
                if (SurveyViewModel.this.getAllRequiredAnswersAreValid$apptentive_survey_release()) {
                    SurveyViewModel.this.submitSurvey();
                    SurveyViewModel.this.showSuccessMessage();
                    SurveyViewModel.this.exit(false, true);
                    return;
                }
                SurveyViewModel.this.updatePageErrors();
            }
        });
    }

    public final void advancePage() {
        updateModel(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.advancePage.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m184invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m184invoke() {
                if (SurveyViewModel.this.getAllRequiredAnswersAreValid$apptentive_survey_release()) {
                    SurveyViewModel.this.recordCurrentAnswer();
                    if (!Intrinsics.areEqual(SurveyViewModel.this.model.getCurrentPageID$apptentive_survey_release(), SurveyViewModel.this.model.getSuccessPageID())) {
                        if (SurveyViewModel.this.isLastQuestionInSurvey()) {
                            SurveyViewModel.this.submitSurvey();
                            SurveyViewModel.this.showSuccessPage();
                            return;
                        } else {
                            SurveyViewModel.this.shownQuestions.addAll(SurveyViewModel.this.model.getCurrentQuestions());
                            SurveyViewModel.this.model.goToNextPage();
                            return;
                        }
                    }
                    SurveyViewModel.this.exit(false, true);
                    return;
                }
                SurveyViewModel.this.updatePageErrors();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordCurrentAnswer() {
        Function1<Map<String, ? extends SurveyAnswerState>, Unit> function1 = this.recordCurrentAnswer;
        List<SurveyQuestion<?>> currentQuestions = this.model.getCurrentQuestions();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(currentQuestions, 10)), 16));
        Iterator<T> it = currentQuestions.iterator();
        while (it.hasNext()) {
            SurveyQuestion surveyQuestion = (SurveyQuestion) it.next();
            Pair pair = TuplesKt.to(surveyQuestion.getId(), new SurveyAnswerState.Answered(surveyQuestion.getAnswer()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        function1.invoke(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetCurrentAnswer() {
        Function1<Map<String, ? extends SurveyAnswerState>, Unit> function1 = this.resetCurrentAnswer;
        List<SurveyQuestion<?>> allQuestionsInTheSurvey = this.model.getAllQuestionsInTheSurvey();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(allQuestionsInTheSurvey, 10)), 16));
        Iterator<T> it = allQuestionsInTheSurvey.iterator();
        while (it.hasNext()) {
            SurveyQuestion surveyQuestion = (SurveyQuestion) it.next();
            Pair pair = TuplesKt.to(surveyQuestion.getId(), new SurveyAnswerState.Answered(surveyQuestion.getAnswer()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        function1.invoke(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isLastQuestionInSurvey() {
        return Intrinsics.areEqual(this.model.getNextQuestionSetId(), SurveyViewModelUtilsKt.END_OF_QUESTION_SET) || Intrinsics.areEqual(this.model.getNextQuestionSetId(), this.model.getSuccessPageID());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSuccessPage() {
        if (Intrinsics.areEqual(this.model.getNextQuestionSetId(), this.model.getSuccessPageID())) {
            this.model.goToNextPage();
        } else {
            exit(false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePageErrors() {
        String validationError = this.model.getValidationError();
        if (validationError != null) {
            this.surveySubmitMessageState.postValue(new SurveySubmitMessageState(validationError, false));
        }
        int firstInvalidRequiredQuestionIndex$apptentive_survey_release = getFirstInvalidRequiredQuestionIndex$apptentive_survey_release();
        if (this.model.getSurveyIntroduction() != null && this.model.getRenderAs() == RenderAs.LIST) {
            firstInvalidRequiredQuestionIndex$apptentive_survey_release++;
        }
        this.firstInvalidQuestionIndexEvent.postValue(Integer.valueOf(firstInvalidRequiredQuestionIndex$apptentive_survey_release));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSuccessMessage() {
        String successText = this.model.getCurrentPage().getSuccessText();
        if (successText != null) {
            this.surveySubmitMessageState.postValue(new SurveySubmitMessageState(successText, true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void submitSurvey() {
        if (this.surveySubmitted) {
            return;
        }
        this.shownQuestions.addAll(this.model.getCurrentQuestions());
        List<SurveyQuestion<?>> validAnsweredQuestions = SurveyViewModelUtilsKt.getValidAnsweredQuestions(this.shownQuestions);
        Set setMinus = SetsKt.minus(CollectionsKt.toSet(this.shownQuestions), CollectionsKt.toSet(validAnsweredQuestions));
        List<SurveyQuestion<?>> allQuestionsInTheSurvey = this.model.getAllQuestionsInTheSurvey();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allQuestionsInTheSurvey) {
            SurveyQuestion surveyQuestion = (SurveyQuestion) obj;
            List<SurveyQuestion<?>> list = this.shownQuestions;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!Intrinsics.areEqual(surveyQuestion.getId(), ((SurveyQuestion) it.next()).getId()));
            }
            arrayList.add(obj);
        }
        Function1<Map<String, ? extends SurveyAnswerState>, Unit> function1 = this.onSubmit;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(validAnsweredQuestions, 10)), 16));
        Iterator<T> it2 = validAnsweredQuestions.iterator();
        while (it2.hasNext()) {
            SurveyQuestion surveyQuestion2 = (SurveyQuestion) it2.next();
            Pair pair = TuplesKt.to(surveyQuestion2.getId(), new SurveyAnswerState.Answered(surveyQuestion2.getAnswer()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Set set = setMinus;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
        Iterator it3 = set.iterator();
        while (it3.hasNext()) {
            Pair pair2 = TuplesKt.to(((SurveyQuestion) it3.next()).getId(), SurveyAnswerState.Empty.INSTANCE);
            linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
        }
        Map mapPlus = MapsKt.plus(linkedHashMap, linkedHashMap2);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Pair pair3 = TuplesKt.to(((SurveyQuestion) it4.next()).getId(), SurveyAnswerState.Skipped.INSTANCE);
            linkedHashMap3.put(pair3.getFirst(), pair3.getSecond());
        }
        function1.invoke(MapsKt.plus(mapPlus, linkedHashMap3));
        this.surveySubmitted = true;
    }

    public final void onBackToSurveyFromConfirmationDialog() {
        this.executors.getState().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.onBackToSurveyFromConfirmationDialog.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m187invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m187invoke() {
                SurveyViewModel.this.onBackToSurvey.invoke();
            }
        });
    }

    public static /* synthetic */ void exit$default(SurveyViewModel surveyViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        surveyViewModel.exit(z, z2);
    }

    public final void exit(boolean showConfirmation, final boolean successfulSubmit) {
        final boolean z = this.currentPage.getValue() instanceof SurveySuccessPageItem;
        if (showConfirmation && !z) {
            if (this.submitAttempted || this.anyQuestionWasAnswered) {
                this.showConfirmationEvent.postValue(Boolean.TRUE);
                return;
            } else {
                this.exitEvent.postValue(Boolean.TRUE);
                this.executors.getState().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.exit.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m185invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m185invoke() {
                        SurveyViewModel.this.onCancel.invoke();
                    }
                });
                return;
            }
        }
        this.exitEvent.postValue(Boolean.TRUE);
        this.executors.getState().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.exit.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m186invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m186invoke() {
                if (successfulSubmit || z) {
                    this.onClose.invoke();
                } else {
                    this.resetCurrentAnswer();
                    this.onCancelPartial.invoke();
                }
            }
        });
    }

    private final void updateModel(Function0<Unit> callback) {
        this.executors.getState().execute(callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SurveyListItem> createQuestionListLiveData$createListItems(SurveyQuestionListItemFactory surveyQuestionListItemFactory, SurveyViewModel surveyViewModel, List<? extends SurveyQuestion<?>> list, SurveySubmitMessageState surveySubmitMessageState) {
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        boolean z = (surveySubmitMessageState == null || surveySubmitMessageState.isValid()) ? false : true;
        List<? extends SurveyQuestion<?>> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(surveyQuestionListItemFactory.createListItem((SurveyQuestion) it.next(), z));
        }
        ArrayList arrayList2 = new ArrayList();
        SurveyPageData currentPage = surveyViewModel.model.getCurrentPage();
        String introductionText = currentPage.getIntroductionText();
        if (introductionText != null && introductionText.length() > 0) {
            arrayList2.add(new SurveyHeaderListItem(currentPage.getIntroductionText()));
        }
        arrayList2.addAll(arrayList);
        arrayList2.add(new SurveyFooterListItem(currentPage.getAdvanceActionLabel(), currentPage.getDisclaimerText(), surveySubmitMessageState));
        return arrayList2;
    }

    private final LiveData<List<SurveyListItem>> createQuestionListLiveData(final SurveyQuestionListItemFactory questionListItemFactory) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<List<SurveyQuestion<?>>> liveData = this.questionsStream;
        final Function1<List<? extends SurveyQuestion<?>>, Unit> function1 = new Function1<List<? extends SurveyQuestion<?>>, Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$createQuestionListLiveData$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends SurveyQuestion<?>>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<? extends SurveyQuestion<?>> list) {
                mediatorLiveData.setValue(SurveyViewModel.createQuestionListLiveData$createListItems(questionListItemFactory, this.this$0, list, (!this.this$0.submitAttempted || this.this$0.model.getValidationError() == null || this.this$0.getAllRequiredAnswersAreValid$apptentive_survey_release()) ? null : new SurveySubmitMessageState(this.this$0.model.getValidationError(), false)));
            }
        };
        mediatorLiveData.addSource(liveData, new Observer() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                SurveyViewModel.createQuestionListLiveData$lambda$15$lambda$13(function1, obj);
            }
        });
        MutableLiveData<SurveySubmitMessageState> mutableLiveData = this.surveySubmitMessageState;
        final Function1<SurveySubmitMessageState, Unit> function2 = new Function1<SurveySubmitMessageState, Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$createQuestionListLiveData$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SurveySubmitMessageState) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(SurveySubmitMessageState surveySubmitMessageState) {
                MediatorLiveData<List<SurveyListItem>> mediatorLiveData2 = mediatorLiveData;
                SurveyQuestionListItemFactory surveyQuestionListItemFactory = questionListItemFactory;
                SurveyViewModel surveyViewModel = this;
                mediatorLiveData2.setValue(SurveyViewModel.createQuestionListLiveData$createListItems(surveyQuestionListItemFactory, surveyViewModel, (List) surveyViewModel.questionsStream.getValue(), surveySubmitMessageState));
            }
        };
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                SurveyViewModel.createQuestionListLiveData$lambda$15$lambda$14(function2, obj);
            }
        });
        return mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createQuestionListLiveData$lambda$15$lambda$13(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createQuestionListLiveData$lambda$15$lambda$14(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurveyListItem createPageItemLiveData$createPageItem(SurveyViewModel surveyViewModel, SurveyQuestionListItemFactory surveyQuestionListItemFactory, List<? extends SurveyQuestion<?>> list, SurveySubmitMessageState surveySubmitMessageState) {
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        boolean z = (surveySubmitMessageState == null || surveySubmitMessageState.isValid()) ? false : true;
        List<? extends SurveyQuestion<?>> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(surveyQuestionListItemFactory.createListItem((SurveyQuestion) it.next(), z));
        }
        SurveyPageData currentPage = surveyViewModel.model.getCurrentPage();
        LiveEvent<String> liveEvent = surveyViewModel.advanceButtonTextEvent;
        String advanceActionLabel = currentPage.getAdvanceActionLabel();
        if (advanceActionLabel == null) {
            advanceActionLabel = "";
        }
        liveEvent.setValue(advanceActionLabel);
        surveyViewModel.progressBarNumberEvent.setValue(currentPage.getPageIndicatorValue());
        if (StringUtilsKt.isNotNullOrEmpty(currentPage.getSuccessText())) {
            String successText = currentPage.getSuccessText();
            String disclaimerText = currentPage.getDisclaimerText();
            return new SurveySuccessPageItem(successText, disclaimerText != null ? disclaimerText : "");
        }
        if (StringUtilsKt.isNotNullOrEmpty(currentPage.getIntroductionText()) || StringUtilsKt.isNotNullOrEmpty(currentPage.getDisclaimerText())) {
            String introductionText = currentPage.getIntroductionText();
            if (introductionText == null) {
                introductionText = "";
            }
            String disclaimerText2 = currentPage.getDisclaimerText();
            return new SurveyIntroductionPageItem(introductionText, disclaimerText2 != null ? disclaimerText2 : "");
        }
        if (ListExtensionsKt.isNotNullOrEmpty(currentPage.getQuestions())) {
            return (SurveyListItem) CollectionsKt.first(arrayList);
        }
        throw new IllegalStateException("Survey page is not valid");
    }

    private final LiveData<SurveyListItem> createPageItemLiveData(final SurveyQuestionListItemFactory questionListItemFactory) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<List<SurveyQuestion<?>>> liveData = this.questionsStream;
        final Function1<List<? extends SurveyQuestion<?>>, Unit> function1 = new Function1<List<? extends SurveyQuestion<?>>, Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$createPageItemLiveData$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends SurveyQuestion<?>>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<? extends SurveyQuestion<?>> list) {
                mediatorLiveData.setValue(SurveyViewModel.createPageItemLiveData$createPageItem(this, questionListItemFactory, list, null));
            }
        };
        mediatorLiveData.addSource(liveData, new Observer() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                SurveyViewModel.createPageItemLiveData$lambda$19$lambda$17(function1, obj);
            }
        });
        MutableLiveData<SurveySubmitMessageState> mutableLiveData = this.surveySubmitMessageState;
        final Function1<SurveySubmitMessageState, Unit> function2 = new Function1<SurveySubmitMessageState, Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$createPageItemLiveData$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SurveySubmitMessageState) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(SurveySubmitMessageState surveySubmitMessageState) {
                MediatorLiveData<SurveyListItem> mediatorLiveData2 = mediatorLiveData;
                SurveyViewModel surveyViewModel = this;
                mediatorLiveData2.setValue(SurveyViewModel.createPageItemLiveData$createPageItem(surveyViewModel, questionListItemFactory, (List) surveyViewModel.questionsStream.getValue(), surveySubmitMessageState));
            }
        };
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                SurveyViewModel.createPageItemLiveData$lambda$19$lambda$18(function2, obj);
            }
        });
        return mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createPageItemLiveData$lambda$19$lambda$17(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createPageItemLiveData$lambda$19$lambda$18(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    public final int getFirstInvalidRequiredQuestionIndex$apptentive_survey_release() {
        int i = 0;
        for (SurveyQuestion<?> surveyQuestion : this.model.getCurrentQuestions()) {
            if ((surveyQuestion.getIsRequired() && !surveyQuestion.getHasValidAnswer()) || !surveyQuestion.getCanSubmitOptionalQuestion()) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
