package com.disney.wdpro.dlr.di;

import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class u implements tk0.e<FnfEmbedIntentProvider> {

    private static final class a {
        static final u INSTANCE = new u();
    }

    public static u a() {
        return a.INSTANCE;
    }

    public static FnfEmbedIntentProvider c() {
        return (FnfEmbedIntentProvider) tk0.i.e(t.INSTANCE.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FnfEmbedIntentProvider get() {
        return c();
    }
}
