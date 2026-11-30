package apptentive.com.android.feedback.survey.viewmodel;

import ab.g;
import android.text.Spanned;
import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import apptentive.com.android.core.h;
import apptentive.com.android.core.n;
import apptentive.com.android.feedback.notifications.NotificationUtils;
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
import fb.m;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001BË\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\"\u0010\f\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0004\u0012\u00020\n0\u0006j\u0002`\u000b\u0012\"\u0010\u000e\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0004\u0012\u00020\n0\u0006j\u0002`\r\u0012\"\u0010\u0010\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0004\u0012\u00020\n0\u0006j\u0002`\u000f\u0012\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u0012\u0012\u0010\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u0014\u0012\u0010\u0010\u0017\u001a\f\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u0016\u0012\u0010\u0010\u0019\u001a\f\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010 J\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010 J\u000f\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010 J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010 J\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010 J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010 J\u001d\u0010(\u001a\u00020\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0002¢\u0006\u0004\b(\u0010)J#\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020.0,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b1\u00100J\u001d\u00104\u001a\u00020\n2\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\b¢\u0006\u0004\b4\u00105J\u001d\u00104\u001a\u00020\n2\u0006\u00102\u001a\u00020\b2\u0006\u00107\u001a\u000206¢\u0006\u0004\b4\u00108J/\u00104\u001a\u00020\n2\u0006\u00102\u001a\u00020\b2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u001c2\b\u0010;\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b4\u0010<J\r\u0010=\u001a\u00020\n¢\u0006\u0004\b=\u0010 J\r\u0010>\u001a\u00020\n¢\u0006\u0004\b>\u0010 J\r\u0010?\u001a\u00020\n¢\u0006\u0004\b?\u0010 J!\u0010B\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u001c2\b\b\u0002\u0010A\u001a\u00020\u001cH\u0007¢\u0006\u0004\bB\u0010CJ\u000f\u0010F\u001a\u000206H\u0000¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010HR0\u0010\f\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0004\u0012\u00020\n0\u0006j\u0002`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010IR0\u0010\u000e\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0004\u0012\u00020\n0\u0006j\u0002`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010IR0\u0010\u0010\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0004\u0012\u00020\n0\u0006j\u0002`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010IR\u001e\u0010\u0013\u001a\f\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010JR\u001e\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010JR\u001e\u0010\u0017\u001a\f\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010JR\u001e\u0010\u0019\u001a\f\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010JR$\u0010L\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030K0-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010O\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030K0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u0002060Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u0002060,8\u0006¢\u0006\f\n\u0004\bT\u0010M\u001a\u0004\bU\u0010VR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR#\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0,8\u0006¢\u0006\f\n\u0004\b[\u0010M\u001a\u0004\b\\\u0010VR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020.0,8\u0006¢\u0006\f\n\u0004\b]\u0010M\u001a\u0004\b^\u0010VR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010SR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020\b0,8\u0006¢\u0006\f\n\u0004\b`\u0010M\u001a\u0004\ba\u0010VR\u001c\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010SR\u001f\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060,8\u0006¢\u0006\f\n\u0004\bc\u0010M\u001a\u0004\bd\u0010VR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020\u001c0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010SR\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001c0,8\u0006¢\u0006\f\n\u0004\bf\u0010M\u001a\u0004\bg\u0010VR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u001c0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010SR\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001c0,8\u0006¢\u0006\f\n\u0004\b@\u0010M\u001a\u0004\bi\u0010VR\u0016\u0010j\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010l\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010kR\u0016\u0010m\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010kR\u0019\u0010o\u001a\u0004\u0018\u00010n8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u0019\u0010s\u001a\u0004\u0018\u00010n8\u0006¢\u0006\f\n\u0004\bs\u0010p\u001a\u0004\bt\u0010rR\u0017\u0010u\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bu\u0010k\u001a\u0004\bu\u0010\"R\u0017\u0010v\u001a\u0002068\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010ER\u0017\u0010z\u001a\u00020y8\u0006¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u0014\u0010\u007f\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\"R\u0016\u0010\u0081\u0001\u001a\u00020\u001c8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\"¨\u0006\u0082\u0001"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyViewModel;", "Landroidx/lifecycle/r1;", "Lapptentive/com/android/feedback/survey/model/SurveyModel;", "model", "Lab/g;", "executors", "Lkotlin/Function1;", "", "", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState;", "", "Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitCallback;", "onSubmit", "Lapptentive/com/android/feedback/survey/viewmodel/RecordCurrentAnswerCallback;", "recordCurrentAnswer", "Lapptentive/com/android/feedback/survey/viewmodel/ResetCurrentAnswerCallback;", "resetCurrentAnswer", "Lkotlin/Function0;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyCancelCallback;", "onCancel", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyCancelPartialCallback;", "onCancelPartial", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyCloseCallback;", "onClose", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyContinuePartialCallback;", "onBackToSurvey", "<init>", "(Lapptentive/com/android/feedback/survey/model/SurveyModel;Lab/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "updated", "updateQuestionAnsweredFlag", "(Z)V", "()V", "isLastQuestionInSurvey", "()Z", "showSuccessPage", "updatePageErrors", "showSuccessMessage", "submitSurvey", "callback", "updateModel", "(Lkotlin/jvm/functions/Function0;)V", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItemFactory;", "questionListItemFactory", "Landroidx/lifecycle/m0;", "", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "createQuestionListLiveData", "(Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItemFactory;)Landroidx/lifecycle/m0;", "createPageItemLiveData", "questionId", "value", "updateAnswer", "(Ljava/lang/String;Ljava/lang/String;)V", "", "selectedIndex", "(Ljava/lang/String;I)V", "choiceId", "selected", "text", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "submitListSurvey", "advancePage", "onBackToSurveyFromConfirmationDialog", "showConfirmation", "successfulSubmit", "exit", "(ZZ)V", "getFirstInvalidRequiredQuestionIndex$apptentive_survey_release", "()I", "getFirstInvalidRequiredQuestionIndex", "Lapptentive/com/android/feedback/survey/model/SurveyModel;", "Lab/g;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "questionsStream", "Landroidx/lifecycle/m0;", "", "shownQuestions", "Ljava/util/List;", "Lapptentive/com/android/core/n;", "firstInvalidQuestionIndexEvent", "Lapptentive/com/android/core/n;", "firstInvalidQuestionIndex", "getFirstInvalidQuestionIndex", "()Landroidx/lifecycle/m0;", "Landroidx/lifecycle/r0;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;", "surveySubmitMessageState", "Landroidx/lifecycle/r0;", "listItems", "getListItems", "currentPage", "getCurrentPage", "advanceButtonTextEvent", "advanceButtonText", "getAdvanceButtonText", "progressBarNumberEvent", "progressBarNumber", "getProgressBarNumber", "exitEvent", "exitStream", "getExitStream", "showConfirmationEvent", "getShowConfirmation", "submitAttempted", "Z", "anyQuestionWasAnswered", "surveySubmitted", "Landroid/text/Spanned;", NotificationUtils.TITLE_DEFAULT, "Landroid/text/Spanned;", "getTitle", "()Landroid/text/Spanned;", "termsAndConditions", "getTermsAndConditions", "isPaged", "pageCount", "I", "getPageCount", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyCancelConfirmationDisplay;", "surveyCancelConfirmationDisplay", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyCancelConfirmationDisplay;", "getSurveyCancelConfirmationDisplay", "()Lapptentive/com/android/feedback/survey/viewmodel/SurveyCancelConfirmationDisplay;", "getHasAnyAnswer", "hasAnyAnswer", "getAllRequiredAnswersAreValid$apptentive_survey_release", "allRequiredAnswersAreValid", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyViewModel extends r1 {

    @NotNull
    private final m0<String> advanceButtonText;

    @NotNull
    private final n<String> advanceButtonTextEvent;
    private boolean anyQuestionWasAnswered;

    @NotNull
    private final m0<SurveyListItem> currentPage;

    @NotNull
    private final g executors;

    @NotNull
    private final n<Boolean> exitEvent;

    @NotNull
    private final m0<Boolean> exitStream;

    @NotNull
    private final m0<Integer> firstInvalidQuestionIndex;

    @NotNull
    private final n<Integer> firstInvalidQuestionIndexEvent;
    private final boolean isPaged;

    @NotNull
    private final m0<List<SurveyListItem>> listItems;

    @NotNull
    private final SurveyModel model;

    @NotNull
    private final Function0<Unit> onBackToSurvey;

    @NotNull
    private final Function0<Unit> onCancel;

    @NotNull
    private final Function0<Unit> onCancelPartial;

    @NotNull
    private final Function0<Unit> onClose;

    @NotNull
    private final Function1<Map<String, ? extends SurveyAnswerState>, Unit> onSubmit;
    private final int pageCount;

    @NotNull
    private final m0<Integer> progressBarNumber;

    @NotNull
    private final n<Integer> progressBarNumberEvent;

    @NotNull
    private final m0<List<SurveyQuestion<?>>> questionsStream;

    @NotNull
    private final Function1<Map<String, ? extends SurveyAnswerState>, Unit> recordCurrentAnswer;

    @NotNull
    private final Function1<Map<String, ? extends SurveyAnswerState>, Unit> resetCurrentAnswer;

    @NotNull
    private final m0<Boolean> showConfirmation;

    @NotNull
    private final n<Boolean> showConfirmationEvent;

    @NotNull
    private final List<SurveyQuestion<?>> shownQuestions;
    private boolean submitAttempted;

    @NotNull
    private final SurveyCancelConfirmationDisplay surveyCancelConfirmationDisplay;

    @NotNull
    private final r0<SurveySubmitMessageState> surveySubmitMessageState;
    private boolean surveySubmitted;

    @Nullable
    private final Spanned termsAndConditions;

    @Nullable
    private final Spanned title;

    /* JADX WARN: Multi-variable type inference failed */
    public SurveyViewModel(@NotNull SurveyModel surveyModel, @NotNull g gVar, @NotNull Function1<? super Map<String, ? extends SurveyAnswerState>, Unit> function1, @NotNull Function1<? super Map<String, ? extends SurveyAnswerState>, Unit> function2, @NotNull Function1<? super Map<String, ? extends SurveyAnswerState>, Unit> function3, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function4, @NotNull Function0<Unit> function5, @NotNull Function0<Unit> function6) {
        Intrinsics.checkNotNullParameter(surveyModel, "model");
        Intrinsics.checkNotNullParameter(gVar, "executors");
        Intrinsics.checkNotNullParameter(function1, "onSubmit");
        Intrinsics.checkNotNullParameter(function2, "recordCurrentAnswer");
        Intrinsics.checkNotNullParameter(function3, "resetCurrentAnswer");
        Intrinsics.checkNotNullParameter(function0, "onCancel");
        Intrinsics.checkNotNullParameter(function4, "onCancelPartial");
        Intrinsics.checkNotNullParameter(function5, "onClose");
        Intrinsics.checkNotNullParameter(function6, "onBackToSurvey");
        this.model = surveyModel;
        this.executors = gVar;
        this.onSubmit = function1;
        this.recordCurrentAnswer = function2;
        this.resetCurrentAnswer = function3;
        this.onCancel = function0;
        this.onCancelPartial = function4;
        this.onClose = function5;
        this.onBackToSurvey = function6;
        this.questionsStream = h.a(surveyModel.getQuestionListSubject());
        this.shownQuestions = new ArrayList();
        n<Integer> nVar = new n<>();
        this.firstInvalidQuestionIndexEvent = nVar;
        this.firstInvalidQuestionIndex = nVar;
        this.surveySubmitMessageState = new r0<>();
        this.listItems = createQuestionListLiveData(new DefaultSurveyQuestionListItemFactory());
        this.currentPage = createPageItemLiveData(new DefaultSurveyQuestionListItemFactory());
        n<String> nVar2 = new n<>();
        this.advanceButtonTextEvent = nVar2;
        this.advanceButtonText = nVar2;
        n<Integer> nVar3 = new n<>();
        this.progressBarNumberEvent = nVar3;
        this.progressBarNumber = nVar3;
        n<Boolean> nVar4 = new n<>();
        this.exitEvent = nVar4;
        this.exitStream = nVar4;
        n<Boolean> nVar5 = new n<>();
        this.showConfirmationEvent = nVar5;
        this.showConfirmation = nVar5;
        this.title = HtmlWrapper.INSTANCE.linkifiedHTMLString(surveyModel.getName());
        this.termsAndConditions = surveyModel.getTermsAndConditionsLinkText();
        this.isPaged = surveyModel.getRenderAs() == RenderAs.PAGED;
        this.pageCount = surveyModel.getQuestionSet().size();
        this.surveyCancelConfirmationDisplay = new SurveyCancelConfirmationDisplay(surveyModel.getCloseConfirmTitle(), surveyModel.getCloseConfirmMessage(), surveyModel.getCloseConfirmBackText(), surveyModel.getCloseConfirmCloseText());
    }

    private final m0<SurveyListItem> createPageItemLiveData(final SurveyQuestionListItemFactory questionListItemFactory) {
        final p0 p0Var = new p0();
        p0Var.addSource(this.questionsStream, new SurveyViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends SurveyQuestion<?>>, Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$createPageItemLiveData$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends SurveyQuestion<?>>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<? extends SurveyQuestion<?>> list) {
                p0Var.setValue(SurveyViewModel.createPageItemLiveData$createPageItem(this, questionListItemFactory, list, null));
            }
        }));
        p0Var.addSource(this.surveySubmitMessageState, new SurveyViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1<SurveySubmitMessageState, Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$createPageItemLiveData$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SurveySubmitMessageState) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(SurveySubmitMessageState surveySubmitMessageState) {
                p0<SurveyListItem> p0Var2 = p0Var;
                SurveyViewModel surveyViewModel = this;
                p0Var2.setValue(SurveyViewModel.createPageItemLiveData$createPageItem(surveyViewModel, questionListItemFactory, (List) surveyViewModel.questionsStream.getValue(), surveySubmitMessageState));
            }
        }));
        return p0Var;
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
        n<String> nVar = surveyViewModel.advanceButtonTextEvent;
        String advanceActionLabel = currentPage.getAdvanceActionLabel();
        if (advanceActionLabel == null) {
            advanceActionLabel = "";
        }
        nVar.setValue(advanceActionLabel);
        surveyViewModel.progressBarNumberEvent.setValue(currentPage.getPageIndicatorValue());
        if (m.b(currentPage.getSuccessText())) {
            String successText = currentPage.getSuccessText();
            String disclaimerText = currentPage.getDisclaimerText();
            return new SurveySuccessPageItem(successText, disclaimerText != null ? disclaimerText : "");
        }
        if (!m.b(currentPage.getIntroductionText()) && !m.b(currentPage.getDisclaimerText())) {
            if (fb.c.b(currentPage.getQuestions())) {
                return (SurveyListItem) CollectionsKt.first(arrayList);
            }
            throw new IllegalStateException("Survey page is not valid");
        }
        String introductionText = currentPage.getIntroductionText();
        if (introductionText == null) {
            introductionText = "";
        }
        String disclaimerText2 = currentPage.getDisclaimerText();
        return new SurveyIntroductionPageItem(introductionText, disclaimerText2 != null ? disclaimerText2 : "");
    }

    private final m0<List<SurveyListItem>> createQuestionListLiveData(final SurveyQuestionListItemFactory questionListItemFactory) {
        final p0 p0Var = new p0();
        p0Var.addSource(this.questionsStream, new SurveyViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends SurveyQuestion<?>>, Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$createQuestionListLiveData$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends SurveyQuestion<?>>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<? extends SurveyQuestion<?>> list) {
                p0Var.setValue(SurveyViewModel.createQuestionListLiveData$createListItems(questionListItemFactory, this.this$0, list, (!this.this$0.submitAttempted || this.this$0.model.getValidationError() == null || this.this$0.getAllRequiredAnswersAreValid$apptentive_survey_release()) ? null : new SurveySubmitMessageState(this.this$0.model.getValidationError(), false)));
            }
        }));
        p0Var.addSource(this.surveySubmitMessageState, new SurveyViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1<SurveySubmitMessageState, Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel$createQuestionListLiveData$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SurveySubmitMessageState) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(SurveySubmitMessageState surveySubmitMessageState) {
                p0<List<SurveyListItem>> p0Var2 = p0Var;
                SurveyQuestionListItemFactory surveyQuestionListItemFactory = questionListItemFactory;
                SurveyViewModel surveyViewModel = this;
                p0Var2.setValue(SurveyViewModel.createQuestionListLiveData$createListItems(surveyQuestionListItemFactory, surveyViewModel, (List) surveyViewModel.questionsStream.getValue(), surveySubmitMessageState));
            }
        }));
        return p0Var;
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

    public static /* synthetic */ void exit$default(SurveyViewModel surveyViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        surveyViewModel.exit(z, z2);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isLastQuestionInSurvey() {
        return Intrinsics.areEqual(this.model.getNextQuestionSetId(), SurveyViewModelUtilsKt.END_OF_QUESTION_SET) || Intrinsics.areEqual(this.model.getNextQuestionSetId(), this.model.getSuccessPageID());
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
    public final void showSuccessMessage() {
        String successText = this.model.getCurrentPage().getSuccessText();
        if (successText != null) {
            this.surveySubmitMessageState.postValue(new SurveySubmitMessageState(successText, true));
        }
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

    private final void updateModel(Function0<Unit> callback) {
        this.executors.b().a(callback);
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
    public final void updateQuestionAnsweredFlag(final boolean updated) {
        this.executors.a().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.updateQuestionAnsweredFlag.1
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
                SurveyViewModel surveyViewModel = SurveyViewModel.this;
                surveyViewModel.anyQuestionWasAnswered = surveyViewModel.anyQuestionWasAnswered || updated;
            }
        });
    }

    public final void advancePage() {
        updateModel(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.advancePage.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m171invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m171invoke() {
                if (!SurveyViewModel.this.getAllRequiredAnswersAreValid$apptentive_survey_release()) {
                    SurveyViewModel.this.updatePageErrors();
                    return;
                }
                SurveyViewModel.this.recordCurrentAnswer();
                if (Intrinsics.areEqual(SurveyViewModel.this.model.getCurrentPageID$apptentive_survey_release(), SurveyViewModel.this.model.getSuccessPageID())) {
                    SurveyViewModel.this.exit(false, true);
                } else if (SurveyViewModel.this.isLastQuestionInSurvey()) {
                    SurveyViewModel.this.submitSurvey();
                    SurveyViewModel.this.showSuccessPage();
                } else {
                    SurveyViewModel.this.shownQuestions.addAll(SurveyViewModel.this.model.getCurrentQuestions());
                    SurveyViewModel.this.model.goToNextPage();
                }
            }
        });
    }

    public final void exit(boolean showConfirmation, final boolean successfulSubmit) {
        final boolean z = this.currentPage.getValue() instanceof SurveySuccessPageItem;
        if (!showConfirmation || z) {
            this.exitEvent.postValue(Boolean.TRUE);
            this.executors.b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.exit.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m173invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m173invoke() {
                    if (successfulSubmit || z) {
                        this.onClose.invoke();
                    } else {
                        this.resetCurrentAnswer();
                        this.onCancelPartial.invoke();
                    }
                }
            });
        } else if (this.submitAttempted || this.anyQuestionWasAnswered) {
            this.showConfirmationEvent.postValue(Boolean.TRUE);
        } else {
            this.exitEvent.postValue(Boolean.TRUE);
            this.executors.b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.exit.1
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m172invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m172invoke() {
                    SurveyViewModel.this.onCancel.invoke();
                }
            });
        }
    }

    @NotNull
    public final m0<String> getAdvanceButtonText() {
        return this.advanceButtonText;
    }

    public final boolean getAllRequiredAnswersAreValid$apptentive_survey_release() {
        return getFirstInvalidRequiredQuestionIndex$apptentive_survey_release() == -1;
    }

    @NotNull
    public final m0<SurveyListItem> getCurrentPage() {
        return this.currentPage;
    }

    @NotNull
    public final m0<Boolean> getExitStream() {
        return this.exitStream;
    }

    @NotNull
    public final m0<Integer> getFirstInvalidQuestionIndex() {
        return this.firstInvalidQuestionIndex;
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

    @NotNull
    public final m0<List<SurveyListItem>> getListItems() {
        return this.listItems;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    @NotNull
    public final m0<Integer> getProgressBarNumber() {
        return this.progressBarNumber;
    }

    @NotNull
    public final m0<Boolean> getShowConfirmation() {
        return this.showConfirmation;
    }

    @NotNull
    public final SurveyCancelConfirmationDisplay getSurveyCancelConfirmationDisplay() {
        return this.surveyCancelConfirmationDisplay;
    }

    @Nullable
    public final Spanned getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @Nullable
    public final Spanned getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isPaged, reason: from getter */
    public final boolean getIsPaged() {
        return this.isPaged;
    }

    public final void onBackToSurveyFromConfirmationDialog() {
        this.executors.b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.onBackToSurveyFromConfirmationDialog.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m174invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m174invoke() {
                SurveyViewModel.this.onBackToSurvey.invoke();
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
                m175invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m175invoke() {
                if (!SurveyViewModel.this.getAllRequiredAnswersAreValid$apptentive_survey_release()) {
                    SurveyViewModel.this.updatePageErrors();
                    return;
                }
                SurveyViewModel.this.submitSurvey();
                SurveyViewModel.this.showSuccessMessage();
                SurveyViewModel.this.exit(false, true);
            }
        });
    }

    public final void updateAnswer(@NotNull final String questionId, @NotNull final String value) {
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
                m176invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m176invoke() {
                SurveyViewModel.this.model.updateAnswer(questionId, new SingleLineQuestion.Answer(value));
                SurveyViewModel surveyViewModel = SurveyViewModel.this;
                surveyViewModel.updateQuestionAnsweredFlag(surveyViewModel.getHasAnyAnswer());
            }
        });
    }

    public final void updateAnswer(@NotNull final String questionId, final int selectedIndex) {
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
                m177invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m177invoke() {
                SurveyViewModel.this.model.updateAnswer(questionId, new RangeQuestion.Answer(Integer.valueOf(selectedIndex)));
                SurveyViewModel surveyViewModel = SurveyViewModel.this;
                surveyViewModel.updateQuestionAnsweredFlag(surveyViewModel.getHasAnyAnswer());
            }
        });
    }

    public final void updateAnswer(@NotNull final String questionId, @NotNull final String choiceId, final boolean selected, @Nullable final String text) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(choiceId, "choiceId");
        updateModel(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel.updateAnswer.3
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
}
