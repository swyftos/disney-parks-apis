package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class A6 extends Lambda implements Function0<String> {
    public final /* synthetic */ B6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A6(B6 b6) {
        super(0);
        this.a = b6;
    }

    public final Object invoke() {
        JsonConfig.StaticResourceManager staticResourceManager;
        JsonConfig.ProjectConfiguration projectConfig = this.a.b.getProjectConfig();
        String endpoint = (projectConfig == null || (staticResourceManager = projectConfig.getStaticResourceManager()) == null) ? null : staticResourceManager.getEndpoint();
        return endpoint == null ? "" : endpoint;
    }
}
