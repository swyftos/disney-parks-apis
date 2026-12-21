package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class GlideExperiments {
    private final Map<Class<?>, Object> experiments;

    GlideExperiments(Builder builder) {
        this.experiments = Collections.unmodifiableMap(new HashMap(builder.experiments));
    }

    public boolean isEnabled(Class<Object> cls) {
        return this.experiments.containsKey(cls);
    }

    static final class Builder {
        private final Map<Class<?>, Object> experiments = new HashMap();

        Builder() {
        }

        GlideExperiments build() {
            return new GlideExperiments(this);
        }
    }
}
