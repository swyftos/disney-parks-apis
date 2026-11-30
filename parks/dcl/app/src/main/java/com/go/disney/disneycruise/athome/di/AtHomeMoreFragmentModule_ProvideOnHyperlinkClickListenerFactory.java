package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideOnHyperlinkClickListenerFactory implements Factory<OnHyperlinkClickListener> {
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideOnHyperlinkClickListenerFactory(AtHomeMoreFragmentModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public OnHyperlinkClickListener get() {
        return provideOnHyperlinkClickListener(this.module);
    }

    public static AtHomeMoreFragmentModule_ProvideOnHyperlinkClickListenerFactory create(AtHomeMoreFragmentModule module) {
        return new AtHomeMoreFragmentModule_ProvideOnHyperlinkClickListenerFactory(module);
    }

    public static OnHyperlinkClickListener provideOnHyperlinkClickListener(AtHomeMoreFragmentModule instance) {
        return (OnHyperlinkClickListener) Preconditions.checkNotNullFromProvides(instance.provideOnHyperlinkClickListener());
    }
}
