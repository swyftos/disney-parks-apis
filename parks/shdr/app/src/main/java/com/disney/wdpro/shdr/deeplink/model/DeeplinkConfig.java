package com.disney.wdpro.shdr.deeplink.model;

import android.app.Activity;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DeeplinkConfig<T extends Activity> {
    private DeepLinkIntentProvider deepLinkIntentProvider;
    private Class<T> entryPointActivity;

    public static class Builder<T extends Activity> {
        private List<DeepLinkEntry> deepLinkEntryList = Lists.newArrayList();
        private DeepLinkIntentProvider deepLinkIntentProvider;
        private Class<T> entryPointActivity;

        public DeeplinkConfig build() {
            return new DeeplinkConfig(this);
        }

        public Builder deepLinkIntentProvider(DeepLinkIntentProvider deepLinkIntentProvider) {
            this.deepLinkIntentProvider = deepLinkIntentProvider;
            return this;
        }

        @Deprecated
        public Builder defaultActivity(Class<T> cls) {
            return entryPointActivity(cls);
        }

        public Builder entryPointActivity(Class<T> cls) {
            this.entryPointActivity = cls;
            return this;
        }
    }

    private DeeplinkConfig(Builder builder) {
        Preconditions.checkNotNull(builder.entryPointActivity, "DeeplinkConfig: You must provide an entryPointActivity");
        this.deepLinkIntentProvider = builder.deepLinkIntentProvider;
        this.entryPointActivity = builder.entryPointActivity;
    }

    public DeepLinkIntentProvider getDeepLinkIntentProvider() {
        return this.deepLinkIntentProvider;
    }

    public Class<T> getEntryPointActivity() {
        return this.entryPointActivity;
    }
}
