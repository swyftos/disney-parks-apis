package com.disney.wdpro.support;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.support.linking.CameraScanFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Module(subcomponents = {CameraScanFragmentSubcomponent.class})
public abstract class SupportAbstractModule_ContributeCameraScanFragment {

    @Subcomponent
    public interface CameraScanFragmentSubcomponent extends AndroidInjector<CameraScanFragment> {

        public static abstract class Builder extends AndroidInjector.Builder<CameraScanFragment> {
        }
    }

    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<? extends Fragment> bindAndroidInjectorFactory(CameraScanFragmentSubcomponent.Builder builder);

    private SupportAbstractModule_ContributeCameraScanFragment() {
    }
}
