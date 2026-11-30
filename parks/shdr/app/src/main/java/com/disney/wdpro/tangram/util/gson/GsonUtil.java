package com.disney.wdpro.tangram.util.gson;

import com.google.gson.GsonBuilder;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/tangram/util/gson/GsonUtil;", "", "<init>", "()V", "gsonBuilder", "Lcom/google/gson/GsonBuilder;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GsonUtil {
    public static final GsonUtil INSTANCE = new GsonUtil();
    public static final GsonBuilder gsonBuilder;

    static {
        GsonBuilder gsonBuilderRegisterTypeAdapter = new GsonBuilder().excludeFieldsWithModifiers(8, 128, 64).addSerializationExclusionStrategy(new IgnoreAnnotationExclusionStrategy()).addDeserializationExclusionStrategy(new IgnoreAnnotationExclusionStrategy()).registerTypeAdapter(LocalDateTime.class, new TimeFormatterTypeAdapter()).registerTypeAdapter(String.class, new StringFormatterTypeAdapter());
        Intrinsics.checkNotNullExpressionValue(gsonBuilderRegisterTypeAdapter, "registerTypeAdapter(...)");
        gsonBuilder = gsonBuilderRegisterTypeAdapter;
    }

    private GsonUtil() {
    }
}
