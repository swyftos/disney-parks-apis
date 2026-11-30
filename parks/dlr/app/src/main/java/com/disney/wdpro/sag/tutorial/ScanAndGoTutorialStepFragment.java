package com.disney.wdpro.sag.tutorial;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import be.b0;
import be.j;
import be.v;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.databinding.ScanAndGoTutorialStepFragmentBinding;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.tutorial.model.TutorialAccessibility;
import com.disney.wdpro.sag.tutorial.model.TutorialStep;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\u0012\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialStepFragment;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "<init>", "()V", "binding", "Lcom/disney/wdpro/sag/databinding/ScanAndGoTutorialStepFragmentBinding;", "fullScreenLoader", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "stepModel", "Lcom/disney/wdpro/sag/tutorial/model/TutorialStep;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "", "loadStep", "setAccessibilityDescription", "model", "Lcom/disney/wdpro/sag/tutorial/model/TutorialAccessibility;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoTutorialStepFragment extends ScanAndGoBaseFragment {

    @NotNull
    private static final String STEP_KEY = "SAG_TUTORIAL_STEP";
    private ScanAndGoTutorialStepFragmentBinding binding;

    @Nullable
    private final FullScreenLoaderDialogFragment fullScreenLoader;

    @Nullable
    private TutorialStep stepModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/ScanAndGoTutorialStepFragment$Companion;", "", "<init>", "()V", "STEP_KEY", "", "createFragmentNavigationEntry", "Landroidx/fragment/app/Fragment;", "stepModel", "Lcom/disney/wdpro/sag/tutorial/model/TutorialStep;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment createFragmentNavigationEntry(@NotNull TutorialStep stepModel) {
            Intrinsics.checkNotNullParameter(stepModel, "stepModel");
            ScanAndGoTutorialStepFragment scanAndGoTutorialStepFragment = new ScanAndGoTutorialStepFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(ScanAndGoTutorialStepFragment.STEP_KEY, stepModel);
            scanAndGoTutorialStepFragment.setArguments(bundle);
            return scanAndGoTutorialStepFragment;
        }

        private Companion() {
        }
    }

    private final void loadStep() {
        TutorialStep tutorialStep = this.stepModel;
        if (tutorialStep != null) {
            ScanAndGoTutorialStepFragmentBinding scanAndGoTutorialStepFragmentBinding = this.binding;
            ScanAndGoTutorialStepFragmentBinding scanAndGoTutorialStepFragmentBinding2 = null;
            if (scanAndGoTutorialStepFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                scanAndGoTutorialStepFragmentBinding = null;
            }
            TextView textView = scanAndGoTutorialStepFragmentBinding.sagTutorialCopy;
            Intrinsics.checkNotNullExpressionValue(textView, "sagTutorialCopy");
            ViewExtensionsKt.textWithFormat(textView, tutorialStep.getText());
            ScanAndGoTutorialStepFragmentBinding scanAndGoTutorialStepFragmentBinding3 = this.binding;
            if (scanAndGoTutorialStepFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                scanAndGoTutorialStepFragmentBinding2 = scanAndGoTutorialStepFragmentBinding3;
            }
            scanAndGoTutorialStepFragmentBinding2.sagTutorialStep.setText(tutorialStep.getStepNumberText());
            int lottieAsset = tutorialStep.getLottieAsset();
            if (lottieAsset != -1) {
                v.F(getContext(), lottieAsset).d(new b0() { // from class: com.disney.wdpro.sag.tutorial.e
                    public final void onResult(Object obj) {
                        ScanAndGoTutorialStepFragment.loadStep$lambda$0$0(this.a, (j) obj);
                    }
                });
            }
            setAccessibilityDescription(tutorialStep.getAccessibility());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadStep$lambda$0$0(ScanAndGoTutorialStepFragment scanAndGoTutorialStepFragment, j jVar) {
        ScanAndGoTutorialStepFragmentBinding scanAndGoTutorialStepFragmentBinding = scanAndGoTutorialStepFragment.binding;
        if (scanAndGoTutorialStepFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialStepFragmentBinding = null;
        }
        scanAndGoTutorialStepFragmentBinding.sagTutorialStepImage.setComposition(jVar);
    }

    private final void setAccessibilityDescription(TutorialAccessibility model) {
        if (model != null) {
            ScanAndGoTutorialStepFragmentBinding scanAndGoTutorialStepFragmentBinding = this.binding;
            ScanAndGoTutorialStepFragmentBinding scanAndGoTutorialStepFragmentBinding2 = null;
            if (scanAndGoTutorialStepFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                scanAndGoTutorialStepFragmentBinding = null;
            }
            scanAndGoTutorialStepFragmentBinding.sagTutorialCopy.setContentDescription(model.getMessage());
            ScanAndGoTutorialStepFragmentBinding scanAndGoTutorialStepFragmentBinding3 = this.binding;
            if (scanAndGoTutorialStepFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                scanAndGoTutorialStepFragmentBinding3 = null;
            }
            scanAndGoTutorialStepFragmentBinding3.sagTutorialStep.setContentDescription(model.getStep());
            ScanAndGoTutorialStepFragmentBinding scanAndGoTutorialStepFragmentBinding4 = this.binding;
            if (scanAndGoTutorialStepFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                scanAndGoTutorialStepFragmentBinding2 = scanAndGoTutorialStepFragmentBinding4;
            }
            scanAndGoTutorialStepFragmentBinding2.sagTutorialStepImage.setContentDescription(model.getLottieAnimation());
        }
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    @Nullable
    public FullScreenLoaderDialogFragment getFullScreenLoader() {
        return this.fullScreenLoader;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        loadStep();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(STEP_KEY)) {
            this.stepModel = (TutorialStep) arguments.getParcelable(STEP_KEY);
        }
        ScanAndGoTutorialStepFragmentBinding scanAndGoTutorialStepFragmentBindingInflate = ScanAndGoTutorialStepFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(scanAndGoTutorialStepFragmentBindingInflate, "inflate(...)");
        this.binding = scanAndGoTutorialStepFragmentBindingInflate;
        if (scanAndGoTutorialStepFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            scanAndGoTutorialStepFragmentBindingInflate = null;
        }
        ConstraintLayout root = scanAndGoTutorialStepFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}
