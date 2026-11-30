package com.disney.wdpro.sag.tutorial.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u;
import androidx.viewpager2.adapter.a;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.tutorial.ScanAndGoTutorialStepFragment;
import com.disney.wdpro.sag.tutorial.model.TutorialStep;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/adapter/ScanAndGoTutorialAdapter;", "Landroidx/viewpager2/adapter/a;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/lifecycle/u;", "lifeCycle", "", "Lcom/disney/wdpro/sag/tutorial/model/TutorialStep;", "steps", "<init>", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/u;Ljava/util/List;)V", "", "getItemCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "Ljava/util/List;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoTutorialAdapter extends a {
    public static final int $stable = 8;

    @NotNull
    private final List<TutorialStep> steps;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanAndGoTutorialAdapter(@NotNull FragmentManager fragmentManager, @NotNull u uVar, @NotNull List<TutorialStep> list) {
        super(fragmentManager, uVar);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(uVar, "lifeCycle");
        Intrinsics.checkNotNullParameter(list, "steps");
        this.steps = list;
    }

    @NotNull
    public Fragment createFragment(int position) {
        TutorialStep tutorialStep = this.steps.get(position);
        tutorialStep.setCurrentStep(position);
        return ScanAndGoTutorialStepFragment.INSTANCE.createFragmentNavigationEntry(tutorialStep);
    }

    public int getItemCount() {
        return this.steps.size();
    }
}
