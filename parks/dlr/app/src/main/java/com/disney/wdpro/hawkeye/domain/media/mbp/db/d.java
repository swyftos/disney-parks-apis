package com.disney.wdpro.hawkeye.domain.media.mbp.db;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/d;", StringUtils.EMPTY, "Lcom/google/gson/Gson;", "gson", "<init>", "(Lcom/google/gson/Gson;)V", StringUtils.EMPTY, StringUtils.EMPTY, "tokens", "a", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/google/gson/Gson;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class d {

    @NotNull
    private final Gson gson;

    public d(@NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.gson = gson;
    }

    @NotNull
    public final String a(@NotNull List<String> tokens) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Gson gson = this.gson;
        String json = gson == null ? gson.toJson(tokens) : GsonInstrumentation.toJson(gson, tokens);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
