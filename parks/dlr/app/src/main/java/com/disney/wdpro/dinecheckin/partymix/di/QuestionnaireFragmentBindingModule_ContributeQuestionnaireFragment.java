package com.disney.wdpro.dinecheckin.partymix.di;

import com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class QuestionnaireFragmentBindingModule_ContributeQuestionnaireFragment {

    public interface QuestionnaireFragmentSubcomponent extends b<QuestionnaireFragment> {

        public interface Factory extends b.a<QuestionnaireFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private QuestionnaireFragmentBindingModule_ContributeQuestionnaireFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(QuestionnaireFragmentSubcomponent.Factory factory);
}
