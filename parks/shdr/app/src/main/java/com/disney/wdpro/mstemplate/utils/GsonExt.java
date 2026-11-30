package com.disney.wdpro.mstemplate.utils;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\fJ/\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0013R$\u0010\u0015\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mstemplate/utils/GsonExt;", "", "<init>", "()V", "object", "", "toJson", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/google/gson/Gson;", "createGson", "()Lcom/google/gson/Gson;", "gson", "(Lcom/google/gson/Gson;Ljava/lang/Object;)Ljava/lang/String;", "T", BodyData.TYPE_JSON, "Ljava/lang/Class;", "type", "fromJson", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "(Lcom/google/gson/Gson;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "", "GSONS", "Ljava/util/Map;", "getGson", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GsonExt {
    public static final GsonExt INSTANCE = new GsonExt();
    private static final Map<String, Gson> GSONS = new ConcurrentHashMap();

    private GsonExt() {
    }

    private final Gson createGson() {
        Gson gsonCreate = new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        return gsonCreate;
    }

    public static final String toJson(Object object) {
        GsonExt gsonExt = INSTANCE;
        return gsonExt.toJson(gsonExt.getGson(), object);
    }

    public final Object fromJson(Gson gson, String json, Class type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        return gson.fromJson(json, type);
    }

    public final Object fromJson(String json, Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return fromJson(getGson(), json, type);
    }

    public final Gson getGson() {
        Map<String, Gson> map = GSONS;
        Gson gson = map.get("delegateGson");
        if (gson != null) {
            return gson;
        }
        Gson gson2 = map.get("defaultGson");
        if (gson2 != null) {
            return gson2;
        }
        Gson gsonCreateGson = createGson();
        map.put("defaultGson", gsonCreateGson);
        return gsonCreateGson;
    }

    public final String toJson(Gson gson, Object object) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        return gson.toJson(object);
    }
}
