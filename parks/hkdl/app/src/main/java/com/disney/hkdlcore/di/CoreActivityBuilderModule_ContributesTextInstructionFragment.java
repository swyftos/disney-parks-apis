package com.disney.hkdlcore.di;

import cl0.b;
import com.disney.hkdlcore.views.textInstruction.TextInstructionFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CoreActivityBuilderModule_ContributesTextInstructionFragment {

    public interface TextInstructionFragmentSubcomponent extends b<TextInstructionFragment> {

        public interface Factory extends b.a<TextInstructionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CoreActivityBuilderModule_ContributesTextInstructionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TextInstructionFragmentSubcomponent.Factory factory);
}
