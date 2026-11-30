package com.disney.wdpro.sag.tutorial;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseActivity;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.databinding.ScanAndGoTutorialActivityBinding;
import com.disney.wdpro.sag.tutorial.adapter.ScanAndGoTutorialAdapter;
import com.disney.wdpro.sag.tutorial.model.TutorialAccessibility;
import com.disney.wdpro.sag.tutorial.model.TutorialLaunchSource;
import com.disney.wdpro.sag.tutorial.model.TutorialStep;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR(\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020/028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialActivity;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseActivity;", "<init>", "()V", "", "initObservers", "Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel$TutorialEvents;", "event", "handleTutorialEvents", "(Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel$TutorialEvents;)V", "initViews", "", "position", "setViewsContent", "(I)V", "setFakeViewsContent", "setAccessibilityDescription", "initOnClickListeners", "dismissTutorial", "jumpTo", "nextStep", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/sag/databinding/ScanAndGoTutorialActivityBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/ScanAndGoTutorialActivityBinding;", "Lcom/disney/wdpro/sag/tutorial/adapter/ScanAndGoTutorialAdapter;", "adapter", "Lcom/disney/wdpro/sag/tutorial/adapter/ScanAndGoTutorialAdapter;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialViewModel;", "viewModel", "currentStepPosition", "I", "totalSteps", "Lcom/disney/wdpro/sag/tutorial/model/TutorialStep;", "currentStep", "Lcom/disney/wdpro/sag/tutorial/model/TutorialStep;", "", "steps", "Ljava/util/List;", "Lcom/disney/wdpro/sag/tutorial/model/TutorialLaunchSource;", "launchSource", "Lcom/disney/wdpro/sag/tutorial/model/TutorialLaunchSource;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoTutorialActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoTutorialActivity.kt\ncom/disney/wdpro/sag/tutorial/ScanAndGoTutorialActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
public final class ScanAndGoTutorialActivity extends ScanAndGoBaseActivity {

    @NotNull
    private static final String EXTRA_LAUNCH_SOURCE = "extra_tutorial_launch_source";
    private ScanAndGoTutorialAdapter adapter;
    private ScanAndGoTutorialActivityBinding binding;

    @Nullable
    private TutorialStep currentStep;
    private int currentStepPosition;
    private TutorialLaunchSource launchSource;
    private int totalSteps;

    @Inject
    public k<ScanAndGoTutorialViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.tutorial.a
        public final Object invoke() {
            return ScanAndGoTutorialActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private List<TutorialStep> steps = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialActivity$Companion;", "", "<init>", "()V", "EXTRA_LAUNCH_SOURCE", "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "launchSource", "Lcom/disney/wdpro/sag/tutorial/model/TutorialLaunchSource;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ IntentNavigationEntry createNavigationEntry$default(Companion companion, Context context, TutorialLaunchSource tutorialLaunchSource, int i, Object obj) {
            if ((i & 2) != 0) {
                tutorialLaunchSource = TutorialLaunchSource.BAG;
            }
            return companion.createNavigationEntry(context, tutorialLaunchSource);
        }

        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @NotNull TutorialLaunchSource launchSource) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(launchSource, "launchSource");
            Intent intent = new Intent(context, (Class<?>) ScanAndGoTutorialActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.putExtra(ScanAndGoTutorialActivity.EXTRA_LAUNCH_SOURCE, launchSource.name());
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).withAnimations(new com.disney.wdpro.support.anim.e()).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissTutorial() {
        ScanAndGoTutorialViewModel viewModel = getViewModel();
        TutorialStep tutorialStep = this.currentStep;
        String dismissButtonText = tutorialStep != null ? tutorialStep.getDismissButtonText() : null;
        TutorialStep tutorialStep2 = this.currentStep;
        viewModel.trackActionDismiss(dismissButtonText, tutorialStep2 != null ? tutorialStep2.getAnalytics() : null);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScanAndGoTutorialViewModel getViewModel() {
        return (ScanAndGoTutorialViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleTutorialEvents(ScanAndGoTutorialViewModel.TutorialEvents event) throws NoWhenBranchMatchedException {
        if (!(event instanceof ScanAndGoTutorialViewModel.TutorialEvents.LoadStep)) {
            throw new NoWhenBranchMatchedException();
        }
        List<TutorialStep> models = ((ScanAndGoTutorialViewModel.TutorialEvents.LoadStep) event).getModels();
        this.steps = models;
        this.totalSteps = models.size();
        initViews();
    }

    private final void initObservers() {
        getViewModel().getTutorialEventsLiveData().removeObservers(this);
        getViewModel().getTutorialEventsLiveData().observe(this, new ScanAndGoTutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.sag.tutorial.b
            public final Object invoke(Object obj) {
                return ScanAndGoTutorialActivity.initObservers$lambda$0(this.a, (ScanAndGoTutorialViewModel.TutorialEvents) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initObservers$lambda$0(ScanAndGoTutorialActivity scanAndGoTutorialActivity, ScanAndGoTutorialViewModel.TutorialEvents tutorialEvents) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(tutorialEvents);
        scanAndGoTutorialActivity.handleTutorialEvents(tutorialEvents);
        return Unit.INSTANCE;
    }

    private final void initOnClickListeners() {
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding = this.binding;
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding2 = null;
        if (scanAndGoTutorialActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialActivityBinding = null;
        }
        scanAndGoTutorialActivityBinding.sagTutorialNextStep.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.tutorial.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScanAndGoTutorialActivity.initOnClickListeners$lambda$0(this.a, view);
            }
        });
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding3 = this.binding;
        if (scanAndGoTutorialActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            scanAndGoTutorialActivityBinding2 = scanAndGoTutorialActivityBinding3;
        }
        scanAndGoTutorialActivityBinding2.sagTutorialDismiss.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.tutorial.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.dismissTutorial();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOnClickListeners$lambda$0(ScanAndGoTutorialActivity scanAndGoTutorialActivity, View view) {
        scanAndGoTutorialActivity.nextStep(scanAndGoTutorialActivity.currentStepPosition + 1);
    }

    private final void initViews() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        this.adapter = new ScanAndGoTutorialAdapter(supportFragmentManager, getLifecycle(), this.steps);
        if (this.currentStep == null) {
            this.currentStep = this.steps.get(0);
            setFakeViewsContent();
        }
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding = this.binding;
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding2 = null;
        if (scanAndGoTutorialActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialActivityBinding = null;
        }
        ViewPager2 viewPager2 = scanAndGoTutorialActivityBinding.sagTutorialViewPager;
        RecyclerView.h hVar = this.adapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            hVar = null;
        }
        viewPager2.setAdapter(hVar);
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding3 = this.binding;
        if (scanAndGoTutorialActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            scanAndGoTutorialActivityBinding2 = scanAndGoTutorialActivityBinding3;
        }
        scanAndGoTutorialActivityBinding2.sagTutorialViewPager.j(new ViewPager2.i() { // from class: com.disney.wdpro.sag.tutorial.ScanAndGoTutorialActivity.initViews.1
            public void onPageSelected(int position) {
                ScanAndGoTutorialActivity.this.currentStepPosition = position;
                ScanAndGoTutorialActivity scanAndGoTutorialActivity = ScanAndGoTutorialActivity.this;
                scanAndGoTutorialActivity.currentStep = (TutorialStep) scanAndGoTutorialActivity.steps.get(position);
                ScanAndGoTutorialActivity.this.setViewsContent(position);
                ScanAndGoTutorialViewModel viewModel = ScanAndGoTutorialActivity.this.getViewModel();
                TutorialStep tutorialStep = ScanAndGoTutorialActivity.this.currentStep;
                viewModel.trackState(tutorialStep != null ? tutorialStep.getAnalytics() : null);
                super.onPageSelected(position);
            }
        });
    }

    private final void nextStep(int jumpTo) {
        ScanAndGoTutorialViewModel viewModel = getViewModel();
        TutorialStep tutorialStep = this.currentStep;
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding = null;
        viewModel.trackActionNext(tutorialStep != null ? tutorialStep.getAnalytics() : null);
        if (jumpTo == this.totalSteps) {
            finish();
            return;
        }
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding2 = this.binding;
        if (scanAndGoTutorialActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            scanAndGoTutorialActivityBinding = scanAndGoTutorialActivityBinding2;
        }
        scanAndGoTutorialActivityBinding.sagTutorialViewPager.m(jumpTo, true);
    }

    private final void setAccessibilityDescription() {
        TutorialStep tutorialStep = this.currentStep;
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding = null;
        TutorialAccessibility accessibility = tutorialStep != null ? tutorialStep.getAccessibility() : null;
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding2 = this.binding;
        if (scanAndGoTutorialActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialActivityBinding2 = null;
        }
        scanAndGoTutorialActivityBinding2.sagTutorialNextStep.setContentDescription(accessibility != null ? accessibility.getNextButton() : null);
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding3 = this.binding;
        if (scanAndGoTutorialActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialActivityBinding3 = null;
        }
        scanAndGoTutorialActivityBinding3.sagTutorialDismiss.setContentDescription(accessibility != null ? accessibility.getDismissButton() : null);
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding4 = this.binding;
        if (scanAndGoTutorialActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            scanAndGoTutorialActivityBinding = scanAndGoTutorialActivityBinding4;
        }
        TextView textView = scanAndGoTutorialActivityBinding.sagTutorialDismiss;
        Intrinsics.checkNotNullExpressionValue(textView, "sagTutorialDismiss");
        ViewExtKt.e(textView);
    }

    private final void setFakeViewsContent() {
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding = this.binding;
        if (scanAndGoTutorialActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialActivityBinding = null;
        }
        TextView textView = scanAndGoTutorialActivityBinding.sagTutorialCopyFake;
        Intrinsics.checkNotNullExpressionValue(textView, "sagTutorialCopyFake");
        TutorialStep tutorialStep = this.currentStep;
        ViewExtensionsKt.textWithFormat(textView, tutorialStep != null ? tutorialStep.getText() : null);
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding2 = this.binding;
        if (scanAndGoTutorialActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialActivityBinding2 = null;
        }
        TextView textView2 = scanAndGoTutorialActivityBinding2.sagTutorialStepFake;
        TutorialStep tutorialStep2 = this.currentStep;
        textView2.setText(tutorialStep2 != null ? tutorialStep2.getStepNumberText() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setViewsContent(int position) {
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding = this.binding;
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding2 = null;
        if (scanAndGoTutorialActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialActivityBinding = null;
        }
        Button button = scanAndGoTutorialActivityBinding.sagTutorialNextStep;
        TutorialStep tutorialStep = this.currentStep;
        button.setText(tutorialStep != null ? tutorialStep.getNextButtonText() : null);
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding3 = this.binding;
        if (scanAndGoTutorialActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialActivityBinding3 = null;
        }
        TextView textView = scanAndGoTutorialActivityBinding3.sagTutorialDismiss;
        TutorialStep tutorialStep2 = this.currentStep;
        textView.setText(tutorialStep2 != null ? tutorialStep2.getDismissButtonText() : null);
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBinding4 = this.binding;
        if (scanAndGoTutorialActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            scanAndGoTutorialActivityBinding2 = scanAndGoTutorialActivityBinding4;
        }
        scanAndGoTutorialActivityBinding2.sagTutorialDotIndicator.setActiveDot(position);
        setFakeViewsContent();
        setAccessibilityDescription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoTutorialViewModel viewModel_delegate$lambda$0(ScanAndGoTutorialActivity scanAndGoTutorialActivity) {
        return (ScanAndGoTutorialViewModel) v1.f(scanAndGoTutorialActivity, scanAndGoTutorialActivity.getViewModelFactory()).a(ScanAndGoTutorialViewModel.class);
    }

    @NotNull
    public final k<ScanAndGoTutorialViewModel> getViewModelFactory() {
        k<ScanAndGoTutorialViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Object obj;
        TutorialLaunchSource tutorialLaunchSource;
        super.onCreate(savedInstanceState);
        ScanAndGoTutorialActivityBinding scanAndGoTutorialActivityBindingInflate = ScanAndGoTutorialActivityBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(scanAndGoTutorialActivityBindingInflate, "inflate(...)");
        this.binding = scanAndGoTutorialActivityBindingInflate;
        TutorialLaunchSource tutorialLaunchSource2 = null;
        if (scanAndGoTutorialActivityBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialActivityBindingInflate = null;
        }
        setContentView(scanAndGoTutorialActivityBindingInflate.getRoot());
        String stringExtra = getIntent().getStringExtra(EXTRA_LAUNCH_SOURCE);
        if (stringExtra != null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(TutorialLaunchSource.valueOf(stringExtra));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            tutorialLaunchSource = (TutorialLaunchSource) obj;
            if (tutorialLaunchSource == null) {
                tutorialLaunchSource = TutorialLaunchSource.BAG;
            }
        } else {
            tutorialLaunchSource = TutorialLaunchSource.BAG;
        }
        this.launchSource = tutorialLaunchSource;
        getLifecycle().a(getViewModel());
        initOnClickListeners();
        hideActionBarHeaderNoAnimation();
        initObservers();
        ScanAndGoTutorialViewModel viewModel = getViewModel();
        TutorialLaunchSource tutorialLaunchSource3 = this.launchSource;
        if (tutorialLaunchSource3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchSource");
        } else {
            tutorialLaunchSource2 = tutorialLaunchSource3;
        }
        viewModel.getTutorialSteps(tutorialLaunchSource2);
    }

    public final void setViewModelFactory(@NotNull k<ScanAndGoTutorialViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
