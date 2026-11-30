package com.disney.wdpro.support;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Module(subcomponents = {FullStackSingleFragmentSubcomponent.class})
public abstract class SupportAbstractModule_ContributeFullStackSingleFragment {

    @Subcomponent
    public interface FullStackSingleFragmentSubcomponent extends AndroidInjector<FullStackSingleFragment> {

        public static abstract class Builder extends AndroidInjector.Builder<FullStackSingleFragment> {
        }
    }

    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<? extends Fragment> bindAndroidInjectorFactory(FullStackSingleFragmentSubcomponent.Builder builder);

    private SupportAbstractModule_ContributeFullStackSingleFragment() {
    }
}
