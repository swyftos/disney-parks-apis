package com.disney.wdpro.support;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Module(subcomponents = {StepByStepHalfFragmentSubcomponent.class})
public abstract class SupportAbstractModule_ContributeStepByStepHalfFragment {

    @Subcomponent
    public interface StepByStepHalfFragmentSubcomponent extends AndroidInjector<StepByStepHalfFragment> {

        public static abstract class Builder extends AndroidInjector.Builder<StepByStepHalfFragment> {
        }
    }

    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<? extends Fragment> bindAndroidInjectorFactory(StepByStepHalfFragmentSubcomponent.Builder builder);

    private SupportAbstractModule_ContributeStepByStepHalfFragment() {
    }
}
