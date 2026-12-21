package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideOnHyperlinkClickListenerFactory implements Factory<OnHyperlinkClickListener> {
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideOnHyperlinkClickListenerFactory(AtHomeMoreFragmentModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnHyperlinkClickListener m292get() {
        return provideOnHyperlinkClickListener(this.module);
    }

    public static AtHomeMoreFragmentModule_ProvideOnHyperlinkClickListenerFactory create(AtHomeMoreFragmentModule module) {
        return new AtHomeMoreFragmentModule_ProvideOnHyperlinkClickListenerFactory(module);
    }

    public static OnHyperlinkClickListener provideOnHyperlinkClickListener(AtHomeMoreFragmentModule instance) {
        return (OnHyperlinkClickListener) Preconditions.checkNotNullFromProvides(instance.provideOnHyperlinkClickListener());
    }
}
