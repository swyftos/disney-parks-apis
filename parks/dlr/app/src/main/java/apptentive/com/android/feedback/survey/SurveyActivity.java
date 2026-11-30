package apptentive.com.android.feedback.survey;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.activity.o0;
import androidx.activity.t0;
import androidx.activity.u0;
import androidx.lifecycle.e0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import apptentive.com.android.feedback.survey.view.SurveyQuestionContainerView;
import apptentive.com.android.feedback.survey.view.SurveyQuestionViewHolderFactory;
import apptentive.com.android.feedback.survey.view.SurveySegmentedProgressBar;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import apptentive.com.android.feedback.survey.viewmodel.RangeQuestionListItem;
import apptentive.com.android.feedback.survey.viewmodel.SingleLineQuestionListItem;
import apptentive.com.android.feedback.survey.viewmodel.SurveyCancelConfirmationDisplay;
import apptentive.com.android.feedback.survey.viewmodel.SurveyFooterListItem;
import apptentive.com.android.feedback.survey.viewmodel.SurveyHeaderListItem;
import apptentive.com.android.feedback.survey.viewmodel.SurveyIntroductionPageItem;
import apptentive.com.android.feedback.survey.viewmodel.SurveyListItem;
import apptentive.com.android.feedback.survey.viewmodel.SurveyListItemKt;
import apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem;
import apptentive.com.android.feedback.survey.viewmodel.SurveySuccessPageItem;
import apptentive.com.android.feedback.survey.viewmodel.SurveyViewModel;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.ui.e;
import apptentive.com.android.ui.f;
import apptentive.com.android.ui.g;
import apptentive.com.android.ui.j;
import apptentive.com.android.ui.k;
import apptentive.com.android.ui.l;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.textview.MaterialTextView;
import fb.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lapptentive/com/android/feedback/survey/SurveyActivity;", "Lapptentive/com/android/feedback/survey/BaseSurveyActivity;", "<init>", "()V", "", "setupListSurvey", "setupPagedSurvey", "setupNextButton", "setupProgressBar", "Lapptentive/com/android/ui/l;", "createListAdapter", "()Lapptentive/com/android/ui/l;", "Lapptentive/com/android/ui/f;", "createPagedAdapter", "()Lapptentive/com/android/ui/f;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroid/view/MotionEvent;", TextModalViewModel.CODE_POINT_EVENT, "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroidx/appcompat/app/c;", "confirmationDialog", "Landroidx/appcompat/app/c;", "Landroid/view/View;", "root", "Landroid/view/View;", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyActivity extends BaseSurveyActivity {

    @Nullable
    private androidx.appcompat.app.c confirmationDialog;
    private View root;

    private final l createListAdapter() {
        l lVar = new l();
        SurveyListItemKt.register(lVar, SurveyListItem.Type.Header, new k(R.layout.apptentive_survey_header, new Function1<View, g<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$1
            @NotNull
            public final g<?> invoke(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                return new SurveyHeaderListItem.ViewHolder(view);
            }
        }));
        SurveyListItemKt.register(lVar, SurveyListItem.Type.SingleLineQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_singleline, false, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$2
            {
                super(1);
            }

            @NotNull
            public final SurveyQuestionListItem.ViewHolder<?> invoke(@NotNull SurveyQuestionContainerView surveyQuestionContainerView) {
                Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "it");
                final SurveyActivity surveyActivity = this.this$0;
                return new SingleLineQuestionListItem.ViewHolder(surveyQuestionContainerView, false, new Function2<String, String, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$2.1
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (String) obj2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@NotNull String str, @NotNull String str2) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        Intrinsics.checkNotNullParameter(str2, "text");
                        surveyActivity.getViewModel().updateAnswer(str, str2);
                    }
                }, 2, null);
            }
        }));
        SurveyListItemKt.register(lVar, SurveyListItem.Type.RangeQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_range, false, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$3
            {
                super(1);
            }

            @NotNull
            public final SurveyQuestionListItem.ViewHolder<?> invoke(@NotNull SurveyQuestionContainerView surveyQuestionContainerView) {
                Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "it");
                final SurveyActivity surveyActivity = this.this$0;
                return new RangeQuestionListItem.ViewHolder(surveyQuestionContainerView, new Function2<String, Integer, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$3.1
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@NotNull String str, int i) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        surveyActivity.getViewModel().updateAnswer(str, i);
                    }
                });
            }
        }));
        SurveyListItemKt.register(lVar, SurveyListItem.Type.MultiChoiceQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_multichoice, false, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$4
            {
                super(1);
            }

            @NotNull
            public final SurveyQuestionListItem.ViewHolder<?> invoke(@NotNull SurveyQuestionContainerView surveyQuestionContainerView) {
                Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "it");
                final SurveyActivity surveyActivity = this.this$0;
                return new MultiChoiceQuestionListItem.ViewHolder(surveyQuestionContainerView, new Function4<String, String, Boolean, String, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$4.1
                    {
                        super(4);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        invoke((String) obj, (String) obj2, ((Boolean) obj3).booleanValue(), (String) obj4);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@NotNull String str, @NotNull String str2, boolean z, @Nullable String str3) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        Intrinsics.checkNotNullParameter(str2, "choiceId");
                        surveyActivity.getViewModel().updateAnswer(str, str2, z, str3);
                    }
                });
            }
        }));
        SurveyListItemKt.register(lVar, SurveyListItem.Type.Footer, new k(R.layout.apptentive_survey_footer, new Function1<View, g<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$5
            {
                super(1);
            }

            @NotNull
            public final g<?> invoke(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                final SurveyActivity surveyActivity = this.this$0;
                return new SurveyFooterListItem.ViewHolder(view, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$5.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m160invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m160invoke() {
                        surveyActivity.getViewModel().submitListSurvey();
                    }
                });
            }
        }));
        return lVar;
    }

    private final f createPagedAdapter() {
        f fVar = new f();
        SurveyListItemKt.register(fVar, SurveyListItem.Type.Introduction, new k(R.layout.apptentive_survey_introduction, new Function1<View, g<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$1
            @NotNull
            public final g<?> invoke(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                return new SurveyIntroductionPageItem.ViewHolder(view);
            }
        }));
        SurveyListItemKt.register(fVar, SurveyListItem.Type.SingleLineQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_singleline, true, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$2
            {
                super(1);
            }

            @NotNull
            public final SurveyQuestionListItem.ViewHolder<?> invoke(@NotNull SurveyQuestionContainerView surveyQuestionContainerView) {
                Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "it");
                final SurveyActivity surveyActivity = this.this$0;
                return new SingleLineQuestionListItem.ViewHolder(surveyQuestionContainerView, true, new Function2<String, String, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$2.1
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (String) obj2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@NotNull String str, @NotNull String str2) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        Intrinsics.checkNotNullParameter(str2, "text");
                        surveyActivity.getViewModel().updateAnswer(str, str2);
                    }
                });
            }
        }));
        SurveyListItemKt.register(fVar, SurveyListItem.Type.RangeQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_range, true, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$3
            {
                super(1);
            }

            @NotNull
            public final SurveyQuestionListItem.ViewHolder<?> invoke(@NotNull SurveyQuestionContainerView surveyQuestionContainerView) {
                Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "it");
                final SurveyActivity surveyActivity = this.this$0;
                return new RangeQuestionListItem.ViewHolder(surveyQuestionContainerView, new Function2<String, Integer, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$3.1
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@NotNull String str, int i) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        surveyActivity.getViewModel().updateAnswer(str, i);
                    }
                });
            }
        }));
        SurveyListItemKt.register(fVar, SurveyListItem.Type.MultiChoiceQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_multichoice, true, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$4
            {
                super(1);
            }

            @NotNull
            public final SurveyQuestionListItem.ViewHolder<?> invoke(@NotNull SurveyQuestionContainerView surveyQuestionContainerView) {
                Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "it");
                final SurveyActivity surveyActivity = this.this$0;
                return new MultiChoiceQuestionListItem.ViewHolder(surveyQuestionContainerView, new Function4<String, String, Boolean, String, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$4.1
                    {
                        super(4);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        invoke((String) obj, (String) obj2, ((Boolean) obj3).booleanValue(), (String) obj4);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@NotNull String str, @NotNull String str2, boolean z, @Nullable String str3) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        Intrinsics.checkNotNullParameter(str2, "choiceId");
                        surveyActivity.getViewModel().updateAnswer(str, str2, z, str3);
                    }
                });
            }
        }));
        SurveyListItemKt.register(fVar, SurveyListItem.Type.Success, new k(R.layout.apptentive_survey_success_page, new Function1<View, g<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$5
            @NotNull
            public final g<?> invoke(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                return new SurveySuccessPageItem.ViewHolder(view);
            }
        }));
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(SurveyActivity surveyActivity, View view) {
        Intrinsics.checkNotNullParameter(surveyActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        j.a(view);
        SurveyViewModel.exit$default(surveyActivity.getViewModel(), true, false, 2, null);
    }

    private final void setupListSurvey() {
        final l lVarCreateListAdapter = createListAdapter();
        final RecyclerView recyclerViewFindViewById = findViewById(R.id.apptentive_list_survey_recycler_view);
        recyclerViewFindViewById.setAdapter(lVarCreateListAdapter);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "listRecyclerView");
        recyclerViewFindViewById.setVisibility(0);
        getViewModel().getListItems().observe(this, new SurveyActivity$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends SurveyListItem>, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupListSurvey.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends SurveyListItem>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<? extends SurveyListItem> list) {
                lVarCreateListAdapter.submitList(list);
            }
        }));
        getViewModel().getFirstInvalidQuestionIndex().observe(this, new SurveyActivity$sam$androidx_lifecycle_Observer$0(new Function1<Integer, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupListSurvey.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(final Integer num) {
                if (num != null && num.intValue() == -1) {
                    return;
                }
                LinearLayoutManager layoutManager = recyclerViewFindViewById.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                final LinearLayoutManager linearLayoutManager = layoutManager;
                int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                Intrinsics.checkNotNullExpressionValue(num, "firstErrorPosition");
                int iIntValue = num.intValue();
                if (iFindFirstCompletelyVisibleItemPosition > iIntValue || iIntValue > iFindLastCompletelyVisibleItemPosition) {
                    recyclerViewFindViewById.addOnScrollListener(new RecyclerView.v() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupListSurvey.2.1
                        public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
                            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                            if (newState == 0) {
                                LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                                Integer num2 = num;
                                Intrinsics.checkNotNullExpressionValue(num2, "firstErrorPosition");
                                View viewFindViewByPosition = linearLayoutManager2.findViewByPosition(num2.intValue());
                                if (viewFindViewByPosition != null) {
                                    viewFindViewByPosition.sendAccessibilityEvent(8);
                                }
                                recyclerView.removeOnScrollListener(this);
                            }
                        }
                    });
                    recyclerViewFindViewById.smoothScrollToPosition(num.intValue());
                } else {
                    View viewFindViewByPosition = linearLayoutManager.findViewByPosition(num.intValue());
                    if (viewFindViewByPosition != null) {
                        viewFindViewByPosition.sendAccessibilityEvent(8);
                    }
                }
            }
        }));
    }

    private final void setupNextButton() {
        final MaterialButton materialButtonFindViewById = findViewById(R.id.apptentive_next_button);
        getViewModel().getAdvanceButtonText().observe(this, new SurveyActivity$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupNextButton.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                materialButtonFindViewById.setText(str);
            }
        }));
        materialButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.survey.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SurveyActivity.setupNextButton$lambda$2(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setupNextButton$lambda$2(SurveyActivity surveyActivity, View view) {
        Intrinsics.checkNotNullParameter(surveyActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        j.a(view);
        View currentFocus = surveyActivity.getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        surveyActivity.getViewModel().advancePage();
    }

    private final void setupPagedSurvey() {
        final ViewPager2 viewPager2FindViewById = findViewById(R.id.apptentive_survey_view_pager);
        final f fVarCreatePagedAdapter = createPagedAdapter();
        viewPager2FindViewById.setPageTransformer(new ViewPager2.k() { // from class: apptentive.com.android.feedback.survey.c
            public final void transformPage(View view, float f) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
            }
        });
        viewPager2FindViewById.setUserInputEnabled(false);
        viewPager2FindViewById.setAdapter(fVarCreatePagedAdapter);
        viewPager2FindViewById.j(new ViewPager2.i() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupPagedSurvey.2
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                if (state == 0) {
                    ViewPager2 viewPager2 = viewPager2FindViewById;
                    RecyclerView childAt = viewPager2.getChildAt(viewPager2.getChildCount() - 1);
                    RecyclerView recyclerView = childAt instanceof RecyclerView ? childAt : null;
                    if (recyclerView != null) {
                        recyclerView.performAccessibilityAction(64, null);
                    }
                    if (recyclerView != null) {
                        recyclerView.sendAccessibilityEvent(4);
                    }
                    if (recyclerView != null) {
                        recyclerView.requestFocus();
                    }
                }
            }
        });
        getViewModel().getCurrentPage().observe(this, new SurveyActivity$sam$androidx_lifecycle_Observer$0(new Function1<SurveyListItem, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupPagedSurvey.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SurveyListItem) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(SurveyListItem surveyListItem) {
                f fVar = fVarCreatePagedAdapter;
                Intrinsics.checkNotNullExpressionValue(surveyListItem, "page");
                fVar.I(surveyListItem, this.getCurrentFocus() instanceof EditText);
                viewPager2FindViewById.m(fVarCreatePagedAdapter.getItemCount() - 1, true);
            }
        }));
        setupNextButton();
        setupProgressBar();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.apptentive_paged_survey_layout);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "pagedLayout");
        linearLayout.setVisibility(0);
    }

    private final void setupProgressBar() {
        int pageCount = getViewModel().getPageCount();
        if (2 > pageCount || pageCount >= 11) {
            final LinearProgressIndicator linearProgressIndicatorFindViewById = findViewById(R.id.apptentive_progress_bar_linear);
            Intrinsics.checkNotNullExpressionValue(linearProgressIndicatorFindViewById, "linearProgressBar");
            linearProgressIndicatorFindViewById.setVisibility(0);
            getViewModel().getProgressBarNumber().observe(this, new SurveyActivity$sam$androidx_lifecycle_Observer$0(new Function1<Integer, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupProgressBar.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Integer) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Integer num) {
                    if (num != null) {
                        linearProgressIndicatorFindViewById.q(((num.intValue() + 1) * 100) / this.getViewModel().getPageCount(), true);
                    } else {
                        linearProgressIndicatorFindViewById.setVisibility(4);
                    }
                }
            }));
            return;
        }
        final SurveySegmentedProgressBar surveySegmentedProgressBar = (SurveySegmentedProgressBar) findViewById(R.id.apptentive_progress_bar_segmented);
        Intrinsics.checkNotNullExpressionValue(surveySegmentedProgressBar, "segmentedProgressBar");
        surveySegmentedProgressBar.setVisibility(0);
        surveySegmentedProgressBar.setSegmentCount(getViewModel().getPageCount());
        getViewModel().getProgressBarNumber().observe(this, new SurveyActivity$sam$androidx_lifecycle_Observer$0(new Function1<Integer, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupProgressBar.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable Integer num) {
                if (num != null) {
                    surveySegmentedProgressBar.updateProgress(num.intValue());
                } else {
                    surveySegmentedProgressBar.setVisibility(4);
                }
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (!getViewModel().getIsPaged() && event.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) event.getRawX(), (int) event.getRawY())) {
                    editText.clearFocus();
                    j.a(currentFocus);
                }
            }
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.lifecycle.e0, apptentive.com.android.feedback.survey.SurveyActivity, apptentive.com.android.ui.b] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.app.Activity, androidx.activity.s, androidx.appcompat.app.d, androidx.lifecycle.e0, apptentive.com.android.feedback.survey.BaseSurveyActivity, apptentive.com.android.feedback.survey.SurveyActivity] */
    @Override // apptentive.com.android.feedback.survey.BaseSurveyActivity, apptentive.com.android.ui.h, apptentive.com.android.ui.b
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ?? r3;
        Exception exc;
        ?? r4;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.apptentive_activity_survey);
        try {
            setTitle(getViewModel().getTitle());
            androidx.appcompat.app.a supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                try {
                    supportActionBar.k();
                } catch (Exception e) {
                    exc = e;
                    r4 = this;
                    d.d(fb.g.a.B(), "Error launching survey activity " + exc);
                    r4.finish();
                }
            }
            MaterialToolbar materialToolbarFindViewById = findViewById(R.id.apptentive_top_app_bar);
            View viewFindViewById = findViewById(R.id.apptentive_survey_root);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<View>(R.id.apptentive_survey_root)");
            this.root = viewFindViewById;
            materialToolbarFindViewById.setNavigationOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.survey.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SurveyActivity.onCreate$lambda$0(this.a, view);
                }
            });
            findViewById(R.id.apptentive_survey_title).setText(getViewModel().getTitle());
            if (getViewModel().getIsPaged()) {
                setupPagedSurvey();
            } else {
                setupListSurvey();
            }
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.apptentive_bottom_app_bar);
            Spanned termsAndConditions = getViewModel().getTermsAndConditions();
            linearLayout.setImportantForAccessibility((termsAndConditions == null || termsAndConditions.length() == 0) ? 4 : 1);
            MaterialTextView materialTextViewFindViewById = findViewById(R.id.apptentive_terms_and_conditions);
            materialTextViewFindViewById.setMovementMethod(LinkMovementMethod.getInstance());
            materialTextViewFindViewById.setText(getViewModel().getTermsAndConditions());
            getViewModel().getExitStream().observe((e0) this, new SurveyActivity$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.onCreate.2
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Boolean) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Boolean bool) {
                    SurveyActivity.this.finish();
                }
            }));
            getViewModel().getShowConfirmation().observe((e0) this, new SurveyActivity$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.onCreate.3
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Boolean) obj);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, apptentive.com.android.feedback.survey.SurveyActivity] */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final void invoke(Boolean bool) {
                    Intrinsics.checkNotNullExpressionValue(bool, "it");
                    if (bool.booleanValue()) {
                        SurveyCancelConfirmationDisplay surveyCancelConfirmationDisplay = SurveyActivity.this.getViewModel().getSurveyCancelConfirmationDisplay();
                        final ?? r1 = SurveyActivity.this;
                        e eVar = new e();
                        String title = surveyCancelConfirmationDisplay.getTitle();
                        if (title == null) {
                            title = r1.getString(R.string.confirmation_dialog_title);
                            Intrinsics.checkNotNullExpressionValue(title, "getString(R.string.confirmation_dialog_title)");
                        }
                        String str = title;
                        String message = surveyCancelConfirmationDisplay.getMessage();
                        if (message == null) {
                            message = r1.getString(R.string.confirmation_dialog_message);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(R.string.confirmation_dialog_message)");
                        }
                        String str2 = message;
                        String positiveButtonMessage = surveyCancelConfirmationDisplay.getPositiveButtonMessage();
                        if (positiveButtonMessage == null) {
                            positiveButtonMessage = r1.getString(R.string.apptentive_cancel);
                            Intrinsics.checkNotNullExpressionValue(positiveButtonMessage, "getString(R.string.apptentive_cancel)");
                        }
                        e.DialogButton dialogButton = new e.DialogButton(positiveButtonMessage, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$onCreate$3$1$1
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m161invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m161invoke() {
                                r1.getViewModel().onBackToSurveyFromConfirmationDialog();
                            }
                        });
                        String negativeButtonMessage = surveyCancelConfirmationDisplay.getNegativeButtonMessage();
                        if (negativeButtonMessage == null) {
                            negativeButtonMessage = r1.getString(R.string.apptentive_close);
                            Intrinsics.checkNotNullExpressionValue(negativeButtonMessage, "getString(R.string.apptentive_close)");
                        }
                        ((SurveyActivity) r1).confirmationDialog = eVar.T(r1, str, str2, dialogButton, new e.DialogButton(negativeButtonMessage, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$onCreate$3$1$2
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m162invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m162invoke() {
                                SurveyViewModel.exit$default(r1.getViewModel(), false, false, 2, null);
                            }
                        }));
                        androidx.appcompat.app.c cVar = ((SurveyActivity) r1).confirmationDialog;
                        if (cVar != null) {
                            cVar.show();
                        }
                    }
                }
            }));
            t0 onBackPressedDispatcher = getOnBackPressedDispatcher();
            Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "onBackPressedDispatcher");
            r3 = this;
            try {
                u0.b(onBackPressedDispatcher, (e0) r3, false, new Function1<o0, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.onCreate.4
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((o0) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@NotNull o0 o0Var) {
                        Intrinsics.checkNotNullParameter(o0Var, "$this$addCallback");
                        SurveyViewModel.exit$default(SurveyActivity.this.getViewModel(), true, false, 2, null);
                    }
                }, 2, (Object) null);
                View view = r3.root;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("root");
                    view = null;
                }
                r3.applyWindowInsets(view);
            } catch (Exception e2) {
                e = e2;
                exc = e;
                r4 = r3;
                d.d(fb.g.a.B(), "Error launching survey activity " + exc);
                r4.finish();
            }
        } catch (Exception e3) {
            e = e3;
            r3 = this;
        }
    }

    protected void onDestroy() {
        androidx.appcompat.app.c cVar;
        androidx.appcompat.app.c cVar2 = this.confirmationDialog;
        if (cVar2 != null && cVar2.isShowing() && (cVar = this.confirmationDialog) != null) {
            cVar.dismiss();
        }
        super.onDestroy();
    }
}
