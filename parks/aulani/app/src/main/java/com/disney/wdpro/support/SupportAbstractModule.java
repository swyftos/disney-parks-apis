package com.disney.wdpro.support;

import com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment;
import com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment;
import com.disney.wdpro.support.ftue.half_stack.HalfStackFragment;
import com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfFragment;
import com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleFragment;
import com.disney.wdpro.support.linking.CameraScanFragment;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: compiled from: SupportAbstractModule.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H'J\b\u0010\u0005\u001a\u00020\u0006H'J\b\u0010\u0007\u001a\u00020\bH'J\b\u0010\t\u001a\u00020\nH'J\b\u0010\u000b\u001a\u00020\fH'J\b\u0010\r\u001a\u00020\u000eH'¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/SupportAbstractModule;", "", "()V", "contributeCameraScanFragment", "Lcom/disney/wdpro/support/linking/CameraScanFragment;", "contributeFullStackMultiFragment", "Lcom/disney/wdpro/support/ftue/full_stack/multi/FullStackMultiFragment;", "contributeFullStackSingleFragment", "Lcom/disney/wdpro/support/ftue/full_stack/single/FullStackSingleFragment;", "contributeHalfStackFragment", "Lcom/disney/wdpro/support/ftue/half_stack/HalfStackFragment;", "contributeStepByStepHalfFragment", "Lcom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfFragment;", "contributeStepByStepSingleFragment", "Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleFragment;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Module
public abstract class SupportAbstractModule {
    @ContributesAndroidInjector
    public abstract CameraScanFragment contributeCameraScanFragment();

    @ContributesAndroidInjector
    public abstract FullStackMultiFragment contributeFullStackMultiFragment();

    @ContributesAndroidInjector
    public abstract FullStackSingleFragment contributeFullStackSingleFragment();

    @ContributesAndroidInjector
    public abstract HalfStackFragment contributeHalfStackFragment();

    @ContributesAndroidInjector
    public abstract StepByStepHalfFragment contributeStepByStepHalfFragment();

    @ContributesAndroidInjector
    public abstract StepByStepSingleFragment contributeStepByStepSingleFragment();
}
