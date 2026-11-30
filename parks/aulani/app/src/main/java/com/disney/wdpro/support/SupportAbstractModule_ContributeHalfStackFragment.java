package com.disney.wdpro.support;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.support.ftue.half_stack.HalfStackFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Module(subcomponents = {HalfStackFragmentSubcomponent.class})
public abstract class SupportAbstractModule_ContributeHalfStackFragment {

    @Subcomponent
    public interface HalfStackFragmentSubcomponent extends AndroidInjector<HalfStackFragment> {

        public static abstract class Builder extends AndroidInjector.Builder<HalfStackFragment> {
        }
    }

    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<? extends Fragment> bindAndroidInjectorFactory(HalfStackFragmentSubcomponent.Builder builder);

    private SupportAbstractModule_ContributeHalfStackFragment() {
    }
}
