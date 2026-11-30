package com.coroutines.uba;

import android.util.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/inmobile/uba/Payload;", "Lcom/inmobile/uba/SerializeToJson;", "()V", "serializeToJsonWriter", "", "writer", "Landroid/util/JsonWriter;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Payload {
    public abstract void serializeToJsonWriter(@NotNull JsonWriter writer) throws IOException;
}
