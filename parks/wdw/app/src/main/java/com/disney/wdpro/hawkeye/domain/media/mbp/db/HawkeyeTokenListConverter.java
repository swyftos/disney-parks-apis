package com.disney.wdpro.hawkeye.domain.media.mbp.db;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/HawkeyeTokenListConverter;", "", "Lcom/google/gson/Gson;", "gson", "<init>", "(Lcom/google/gson/Gson;)V", "", "", "tokens", "b", "(Ljava/util/List;)Ljava/lang/String;", "tokenJson", "a", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/google/gson/Gson;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class HawkeyeTokenListConverter {

    @NotNull
    private final Gson gson;

    public HawkeyeTokenListConverter(@NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.gson = gson;
    }

    @NotNull
    public final List<String> a(@NotNull String tokenJson) {
        Intrinsics.checkNotNullParameter(tokenJson, "tokenJson");
        Type type = new TypeToken<List<? extends String>>() { // from class: com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeTokenListConverter$fromJsonToTokenList$listType$1
        }.getType();
        Gson gson = this.gson;
        Object objFromJson = gson == null ? gson.fromJson(tokenJson, type) : GsonInstrumentation.fromJson(gson, tokenJson, type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (List) objFromJson;
    }

    @NotNull
    public final String b(@NotNull List<String> tokens) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Gson gson = this.gson;
        String json = gson == null ? gson.toJson(tokens) : GsonInstrumentation.toJson(gson, tokens);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
