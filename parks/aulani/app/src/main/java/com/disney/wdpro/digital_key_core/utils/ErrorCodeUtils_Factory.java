package com.disney.wdpro.digital_key_core.utils;

import com.disney.wdpro.digital_key_core.mobilekeys.ReaderPayloadHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class ErrorCodeUtils_Factory implements Factory<ErrorCodeUtils> {
    private final Provider<ReaderPayloadHelper> readerPayloadHelperProvider;

    public ErrorCodeUtils_Factory(Provider<ReaderPayloadHelper> provider) {
        this.readerPayloadHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ErrorCodeUtils m493get() {
        return provideInstance(this.readerPayloadHelperProvider);
    }

    public static ErrorCodeUtils provideInstance(Provider<ReaderPayloadHelper> provider) {
        return new ErrorCodeUtils((ReaderPayloadHelper) provider.get());
    }

    public static ErrorCodeUtils_Factory create(Provider<ReaderPayloadHelper> provider) {
        return new ErrorCodeUtils_Factory(provider);
    }

    public static ErrorCodeUtils newErrorCodeUtils(ReaderPayloadHelper readerPayloadHelper) {
        return new ErrorCodeUtils(readerPayloadHelper);
    }
}
