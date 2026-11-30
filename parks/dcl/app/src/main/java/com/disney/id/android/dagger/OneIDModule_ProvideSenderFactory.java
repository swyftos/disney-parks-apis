package com.disney.id.android.dagger;

import com.disney.id.android.tracker.Sender;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class OneIDModule_ProvideSenderFactory implements Factory<Sender> {
    public static Sender provideSender(OneIDModule oneIDModule) {
        return (Sender) Preconditions.checkNotNullFromProvides(oneIDModule.provideSender());
    }
}
