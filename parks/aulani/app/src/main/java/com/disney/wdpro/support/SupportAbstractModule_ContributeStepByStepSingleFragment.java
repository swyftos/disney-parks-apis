package com.disney.wdpro.support;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Module(subcomponents = {StepByStepSingleFragmentSubcomponent.class})
public abstract class SupportAbstractModule_ContributeStepByStepSingleFragment {

    @Subcomponent
    public interface StepByStepSingleFragmentSubcomponent extends AndroidInjector<StepByStepSingleFragment> {

        public static abstract class Builder extends AndroidInjector.Builder<StepByStepSingleFragment> {
        }
    }

    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<? extends Fragment> bindAndroidInjectorFactory(StepByStepSingleFragmentSubcomponent.Builder builder);

    private SupportAbstractModule_ContributeStepByStepSingleFragment() {
    }
}
