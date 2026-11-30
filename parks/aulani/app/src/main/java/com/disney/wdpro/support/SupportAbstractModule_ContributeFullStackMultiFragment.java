package com.disney.wdpro.support;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Module(subcomponents = {FullStackMultiFragmentSubcomponent.class})
public abstract class SupportAbstractModule_ContributeFullStackMultiFragment {

    @Subcomponent
    public interface FullStackMultiFragmentSubcomponent extends AndroidInjector<FullStackMultiFragment> {

        public static abstract class Builder extends AndroidInjector.Builder<FullStackMultiFragment> {
        }
    }

    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<? extends Fragment> bindAndroidInjectorFactory(FullStackMultiFragmentSubcomponent.Builder builder);

    private SupportAbstractModule_ContributeFullStackMultiFragment() {
    }
}
