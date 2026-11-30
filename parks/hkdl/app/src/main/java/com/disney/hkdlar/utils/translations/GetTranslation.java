package com.disney.hkdlar.utils.translations;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.net.URL;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/hkdlar/utils/translations/GetTranslation;", "Ljava/util/concurrent/Callable;", "Lcom/disney/hkdlar/utils/translations/HKDLARTranslations;", "baseURL", C4Constants.LogDomain.DEFAULT, "gson", "Lcom/google/gson/Gson;", "<init>", "(Ljava/lang/String;Lcom/google/gson/Gson;)V", "call", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class GetTranslation implements Callable<HKDLARTranslations> {
    private final String baseURL;
    private final Gson gson;

    public GetTranslation(String str, Gson gson) {
        Intrinsics.checkNotNullParameter(str, "baseURL");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.baseURL = str;
        this.gson = gson;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public HKDLARTranslations call() {
        String str = new String(TextStreamsKt.readBytes(new URL(this.baseURL + "/native_translations.json")), Charsets.UTF_8);
        Gson gson = this.gson;
        Object objFromJson = gson == null ? gson.fromJson(str, HKDLARTranslations.class) : GsonInstrumentation.fromJson(gson, str, HKDLARTranslations.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (HKDLARTranslations) objFromJson;
    }
}
