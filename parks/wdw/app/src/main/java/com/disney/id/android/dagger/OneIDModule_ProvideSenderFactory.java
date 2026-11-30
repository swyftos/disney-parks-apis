package com.disney.id.android.dagger;

import com.disney.id.android.tracker.Sender;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class OneIDModule_ProvideSenderFactory implements e<Sender> {
    private final OneIDModule module;

    public OneIDModule_ProvideSenderFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideSenderFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideSenderFactory(oneIDModule);
    }

    public static Sender provideSender(OneIDModule oneIDModule) {
        return (Sender) i.e(oneIDModule.provideSender());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Sender m57get() {
        return provideSender(this.module);
    }
}
