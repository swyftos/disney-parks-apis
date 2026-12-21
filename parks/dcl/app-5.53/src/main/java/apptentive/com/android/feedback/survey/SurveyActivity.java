package apptentive.com.android.feedback.survey;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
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
import apptentive.com.android.ui.ApptentiveGenericDialog;
import apptentive.com.android.ui.ApptentivePagerAdapter;
import apptentive.com.android.ui.ApptentiveViewHolder;
import apptentive.com.android.ui.HideSoftKeyboardKt;
import apptentive.com.android.ui.LayoutViewHolderFactory;
import apptentive.com.android.ui.ListViewAdapter;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.textview.MaterialTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u000eH\u0014J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/feedback/survey/SurveyActivity;", "Lapptentive/com/android/feedback/survey/BaseSurveyActivity;", "()V", "confirmationDialog", "Landroidx/appcompat/app/AlertDialog;", "createListAdapter", "Lapptentive/com/android/ui/ListViewAdapter;", "createPagedAdapter", "Lapptentive/com/android/ui/ApptentivePagerAdapter;", "dispatchTouchEvent", "", TextModalViewModel.CODE_POINT_EVENT, "Landroid/view/MotionEvent;", "onBackPressed", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "setupListSurvey", "setupNextButton", "setupPagedSurvey", "setupProgressBar", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyActivity extends BaseSurveyActivity {
    private AlertDialog confirmationDialog;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.feedback.survey.BaseSurveyActivity, apptentive.com.android.ui.ApptentiveViewModelActivity, apptentive.com.android.ui.ApptentiveActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.apptentive_activity_survey);
        try {
            setTitle(getViewModel().getTitle());
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.hide();
            }
            findViewById(R.id.apptentive_top_app_bar).setNavigationOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SurveyActivity.onCreate$lambda$0(this.f$0, view);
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
            LiveData<Boolean> exitStream = getViewModel().getExitStream();
            final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.onCreate.2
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
            };
            exitStream.observe(this, new Observer() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda5
                public final void onChanged(Object obj) {
                    SurveyActivity.onCreate$lambda$1(function1, obj);
                }
            });
            LiveData<Boolean> showConfirmation = getViewModel().getShowConfirmation();
            final Function1<Boolean, Unit> function2 = new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.onCreate.3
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
                        ApptentiveGenericDialog apptentiveGenericDialog = new ApptentiveGenericDialog();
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
                        ApptentiveGenericDialog.DialogButton dialogButton = new ApptentiveGenericDialog.DialogButton(positiveButtonMessage, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$onCreate$3$1$1
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m170invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m170invoke() {
                                r1.getViewModel().onBackToSurveyFromConfirmationDialog();
                            }
                        });
                        String negativeButtonMessage = surveyCancelConfirmationDisplay.getNegativeButtonMessage();
                        if (negativeButtonMessage == null) {
                            negativeButtonMessage = r1.getString(R.string.apptentive_close);
                            Intrinsics.checkNotNullExpressionValue(negativeButtonMessage, "getString(R.string.apptentive_close)");
                        }
                        ((SurveyActivity) r1).confirmationDialog = apptentiveGenericDialog.getGenericDialog(r1, str, str2, dialogButton, new ApptentiveGenericDialog.DialogButton(negativeButtonMessage, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$onCreate$3$1$2
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m171invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m171invoke() {
                                SurveyViewModel.exit$default(r1.getViewModel(), false, false, 2, null);
                            }
                        }));
                        AlertDialog alertDialog = ((SurveyActivity) r1).confirmationDialog;
                        if (alertDialog != null) {
                            alertDialog.show();
                        }
                    }
                }
            };
            showConfirmation.observe(this, new Observer() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda6
                public final void onChanged(Object obj) {
                    SurveyActivity.onCreate$lambda$2(function2, obj);
                }
            });
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getSURVEY(), "Error launching survey activity " + e);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(SurveyActivity surveyActivity, View view) {
        Intrinsics.checkNotNullParameter(surveyActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        HideSoftKeyboardKt.hideSoftKeyboard(view);
        SurveyViewModel.exit$default(surveyActivity.getViewModel(), true, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    private final void setupListSurvey() {
        final ListViewAdapter listViewAdapterCreateListAdapter = createListAdapter();
        final RecyclerView recyclerViewFindViewById = findViewById(R.id.apptentive_list_survey_recycler_view);
        recyclerViewFindViewById.setAdapter(listViewAdapterCreateListAdapter);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "listRecyclerView");
        recyclerViewFindViewById.setVisibility(0);
        LiveData<List<SurveyListItem>> listItems = getViewModel().getListItems();
        final Function1<List<? extends SurveyListItem>, Unit> function1 = new Function1<List<? extends SurveyListItem>, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupListSurvey.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends SurveyListItem>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<? extends SurveyListItem> list) {
                listViewAdapterCreateListAdapter.submitList(list);
            }
        };
        listItems.observe(this, new Observer() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda7
            public final void onChanged(Object obj) {
                SurveyActivity.setupListSurvey$lambda$3(function1, obj);
            }
        });
        LiveData<Integer> firstInvalidQuestionIndex = getViewModel().getFirstInvalidQuestionIndex();
        final Function1<Integer, Unit> function2 = new Function1<Integer, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupListSurvey.2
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
                    recyclerViewFindViewById.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupListSurvey.2.1
                        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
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
        };
        firstInvalidQuestionIndex.observe(this, new Observer() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda8
            public final void onChanged(Object obj) {
                SurveyActivity.setupListSurvey$lambda$4(function2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListSurvey$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListSurvey$lambda$4(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    private final void setupPagedSurvey() {
        final ViewPager2 viewPager2FindViewById = findViewById(R.id.apptentive_survey_view_pager);
        final ApptentivePagerAdapter apptentivePagerAdapterCreatePagedAdapter = createPagedAdapter();
        viewPager2FindViewById.setPageTransformer(new ViewPager2.PageTransformer() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda9
            public final void transformPage(View view, float f) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
            }
        });
        viewPager2FindViewById.setUserInputEnabled(false);
        viewPager2FindViewById.setAdapter(apptentivePagerAdapterCreatePagedAdapter);
        viewPager2FindViewById.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupPagedSurvey.2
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
        LiveData<SurveyListItem> currentPage = getViewModel().getCurrentPage();
        final Function1<SurveyListItem, Unit> function1 = new Function1<SurveyListItem, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupPagedSurvey.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SurveyListItem) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(SurveyListItem surveyListItem) {
                ApptentivePagerAdapter apptentivePagerAdapter = apptentivePagerAdapterCreatePagedAdapter;
                Intrinsics.checkNotNullExpressionValue(surveyListItem, "page");
                apptentivePagerAdapter.addOrUpdatePage(surveyListItem, this.getCurrentFocus() instanceof EditText);
                viewPager2FindViewById.setCurrentItem(apptentivePagerAdapterCreatePagedAdapter.getItemCount() - 1, true);
            }
        };
        currentPage.observe(this, new Observer() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda10
            public final void onChanged(Object obj) {
                SurveyActivity.setupPagedSurvey$lambda$6(function1, obj);
            }
        });
        setupNextButton();
        setupProgressBar();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.apptentive_paged_survey_layout);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "pagedLayout");
        linearLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPagedSurvey$lambda$6(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    private final void setupNextButton() {
        final MaterialButton materialButtonFindViewById = findViewById(R.id.apptentive_next_button);
        LiveData<String> advanceButtonText = getViewModel().getAdvanceButtonText();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupNextButton.1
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
        };
        advanceButtonText.observe(this, new Observer() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                SurveyActivity.setupNextButton$lambda$7(function1, obj);
            }
        });
        materialButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SurveyActivity.setupNextButton$lambda$8(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupNextButton$lambda$7(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setupNextButton$lambda$8(SurveyActivity surveyActivity, View view) {
        Intrinsics.checkNotNullParameter(surveyActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        HideSoftKeyboardKt.hideSoftKeyboard(view);
        View currentFocus = surveyActivity.getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        surveyActivity.getViewModel().advancePage();
    }

    private final void setupProgressBar() {
        int pageCount = getViewModel().getPageCount();
        if (2 <= pageCount && pageCount < 11) {
            final SurveySegmentedProgressBar surveySegmentedProgressBar = (SurveySegmentedProgressBar) findViewById(R.id.apptentive_progress_bar_segmented);
            Intrinsics.checkNotNullExpressionValue(surveySegmentedProgressBar, "segmentedProgressBar");
            surveySegmentedProgressBar.setVisibility(0);
            surveySegmentedProgressBar.setSegmentCount(getViewModel().getPageCount());
            LiveData<Integer> progressBarNumber = getViewModel().getProgressBarNumber();
            final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupProgressBar.1
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Integer) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Integer num) {
                    if (num != null) {
                        surveySegmentedProgressBar.updateProgress(num.intValue());
                    } else {
                        surveySegmentedProgressBar.setVisibility(4);
                    }
                }
            };
            progressBarNumber.observe(this, new Observer() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda2
                public final void onChanged(Object obj) {
                    SurveyActivity.setupProgressBar$lambda$9(function1, obj);
                }
            });
            return;
        }
        final LinearProgressIndicator linearProgressIndicatorFindViewById = findViewById(R.id.apptentive_progress_bar_linear);
        Intrinsics.checkNotNullExpressionValue(linearProgressIndicatorFindViewById, "linearProgressBar");
        linearProgressIndicatorFindViewById.setVisibility(0);
        LiveData<Integer> progressBarNumber2 = getViewModel().getProgressBarNumber();
        final Function1<Integer, Unit> function2 = new Function1<Integer, Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity.setupProgressBar.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Integer num) {
                if (num != null) {
                    linearProgressIndicatorFindViewById.setProgressCompat(((num.intValue() + 1) * 100) / this.getViewModel().getPageCount(), true);
                } else {
                    linearProgressIndicatorFindViewById.setVisibility(4);
                }
            }
        };
        progressBarNumber2.observe(this, new Observer() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                SurveyActivity.setupProgressBar$lambda$10(function2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupProgressBar$lambda$9(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupProgressBar$lambda$10(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    public void onBackPressed() {
        SurveyViewModel.exit$default(getViewModel(), true, false, 2, null);
    }

    protected void onDestroy() {
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = this.confirmationDialog;
        if (alertDialog2 != null && alertDialog2.isShowing() && (alertDialog = this.confirmationDialog) != null) {
            alertDialog.dismiss();
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (!getViewModel().getIsPaged() && event.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) event.getRawX(), (int) event.getRawY())) {
                    editText.clearFocus();
                    HideSoftKeyboardKt.hideSoftKeyboard(currentFocus);
                }
            }
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(event);
    }

    private final ListViewAdapter createListAdapter() {
        ListViewAdapter listViewAdapter = new ListViewAdapter();
        SurveyListItemKt.register(listViewAdapter, SurveyListItem.Type.Header, new LayoutViewHolderFactory(R.layout.apptentive_survey_header, new Function1<View, ApptentiveViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$1
            public final ApptentiveViewHolder<?> invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                return new SurveyHeaderListItem.ViewHolder(view);
            }
        }));
        SurveyListItemKt.register(listViewAdapter, SurveyListItem.Type.SingleLineQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_singleline, false, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$2
            {
                super(1);
            }

            public final SurveyQuestionListItem.ViewHolder<?> invoke(SurveyQuestionContainerView surveyQuestionContainerView) {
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

                    public final void invoke(String str, String str2) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        Intrinsics.checkNotNullParameter(str2, MessagingConstants.ContentCard.UIKeys.TEXT);
                        surveyActivity.getViewModel().updateAnswer(str, str2);
                    }
                }, 2, null);
            }
        }));
        SurveyListItemKt.register(listViewAdapter, SurveyListItem.Type.RangeQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_range, false, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$3
            {
                super(1);
            }

            public final SurveyQuestionListItem.ViewHolder<?> invoke(SurveyQuestionContainerView surveyQuestionContainerView) {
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

                    public final void invoke(String str, int i) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        surveyActivity.getViewModel().updateAnswer(str, i);
                    }
                });
            }
        }));
        SurveyListItemKt.register(listViewAdapter, SurveyListItem.Type.MultiChoiceQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_multichoice, false, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$4
            {
                super(1);
            }

            public final SurveyQuestionListItem.ViewHolder<?> invoke(SurveyQuestionContainerView surveyQuestionContainerView) {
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

                    public final void invoke(String str, String str2, boolean z, String str3) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        Intrinsics.checkNotNullParameter(str2, "choiceId");
                        surveyActivity.getViewModel().updateAnswer(str, str2, z, str3);
                    }
                });
            }
        }));
        SurveyListItemKt.register(listViewAdapter, SurveyListItem.Type.Footer, new LayoutViewHolderFactory(R.layout.apptentive_survey_footer, new Function1<View, ApptentiveViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$5
            {
                super(1);
            }

            public final ApptentiveViewHolder<?> invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                final SurveyActivity surveyActivity = this.this$0;
                return new SurveyFooterListItem.ViewHolder(view, new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createListAdapter$1$5.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m169invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m169invoke() {
                        surveyActivity.getViewModel().submitListSurvey();
                    }
                });
            }
        }));
        return listViewAdapter;
    }

    private final ApptentivePagerAdapter createPagedAdapter() {
        ApptentivePagerAdapter apptentivePagerAdapter = new ApptentivePagerAdapter();
        SurveyListItemKt.register(apptentivePagerAdapter, SurveyListItem.Type.Introduction, new LayoutViewHolderFactory(R.layout.apptentive_survey_introduction, new Function1<View, ApptentiveViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$1
            public final ApptentiveViewHolder<?> invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                return new SurveyIntroductionPageItem.ViewHolder(view);
            }
        }));
        SurveyListItemKt.register(apptentivePagerAdapter, SurveyListItem.Type.SingleLineQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_singleline, true, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$2
            {
                super(1);
            }

            public final SurveyQuestionListItem.ViewHolder<?> invoke(SurveyQuestionContainerView surveyQuestionContainerView) {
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

                    public final void invoke(String str, String str2) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        Intrinsics.checkNotNullParameter(str2, MessagingConstants.ContentCard.UIKeys.TEXT);
                        surveyActivity.getViewModel().updateAnswer(str, str2);
                    }
                });
            }
        }));
        SurveyListItemKt.register(apptentivePagerAdapter, SurveyListItem.Type.RangeQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_range, true, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$3
            {
                super(1);
            }

            public final SurveyQuestionListItem.ViewHolder<?> invoke(SurveyQuestionContainerView surveyQuestionContainerView) {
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

                    public final void invoke(String str, int i) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        surveyActivity.getViewModel().updateAnswer(str, i);
                    }
                });
            }
        }));
        SurveyListItemKt.register(apptentivePagerAdapter, SurveyListItem.Type.MultiChoiceQuestion, new SurveyQuestionViewHolderFactory(R.layout.apptentive_survey_question_multichoice, true, new Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$4
            {
                super(1);
            }

            public final SurveyQuestionListItem.ViewHolder<?> invoke(SurveyQuestionContainerView surveyQuestionContainerView) {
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

                    public final void invoke(String str, String str2, boolean z, String str3) {
                        Intrinsics.checkNotNullParameter(str, "questionId");
                        Intrinsics.checkNotNullParameter(str2, "choiceId");
                        surveyActivity.getViewModel().updateAnswer(str, str2, z, str3);
                    }
                });
            }
        }));
        SurveyListItemKt.register(apptentivePagerAdapter, SurveyListItem.Type.Success, new LayoutViewHolderFactory(R.layout.apptentive_survey_success_page, new Function1<View, ApptentiveViewHolder<?>>() { // from class: apptentive.com.android.feedback.survey.SurveyActivity$createPagedAdapter$1$5
            public final ApptentiveViewHolder<?> invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                return new SurveySuccessPageItem.ViewHolder(view);
            }
        }));
        return apptentivePagerAdapter;
    }
}
