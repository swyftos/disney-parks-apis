package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.model.PoiLocationConfig;
import com.disney.hkdlcore.utilities.LocalFileUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/LocalPoiLocationConfigDataSource;", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getPoiLocationConfigJsonFromFileStorage", "Lcom/disney/hkdlcore/data/model/PoiLocationConfig;", "url", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class LocalPoiLocationConfigDataSource {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public LocalPoiLocationConfigDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final PoiLocationConfig getPoiLocationConfigJsonFromFileStorage(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String file = LocalFileUtils.INSTANCE.readFile(this.context, url);
        if (file == null || StringsKt.isBlank(file)) {
            throw new IllegalArgumentException("Empty JSON");
        }
        Type type = new TypeToken<PoiLocationConfig>() { // from class: com.disney.hkdlcore.data.datasource.LocalPoiLocationConfigDataSource$getPoiLocationConfigJsonFromFileStorage$type$1
        }.getType();
        Gson gsonCreate = new GsonBuilder().create();
        Object objFromJson = gsonCreate == null ? gsonCreate.fromJson(file, type) : GsonInstrumentation.fromJson(gsonCreate, file, type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (PoiLocationConfig) objFromJson;
    }
}
