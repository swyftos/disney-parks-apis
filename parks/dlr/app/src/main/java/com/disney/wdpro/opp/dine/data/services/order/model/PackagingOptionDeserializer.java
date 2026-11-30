package com.disney.wdpro.opp.dine.data.services.order.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/PackagingOptionDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/PackagingOption;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PackagingOptionDeserializer implements JsonDeserializer<PackagingOption> {
    public static final int $stable = 0;

    @NotNull
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public PackagingOption m1010deserialize(@Nullable JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) {
        String asString;
        String asString2;
        JsonElement jsonElement;
        String asString3;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject asJsonObject = json != null ? json.getAsJsonObject() : null;
        String str = "";
        if (asJsonObject == null || (jsonElement3 = asJsonObject.get("name")) == null || (asString = jsonElement3.getAsString()) == null) {
            asString = "";
        }
        if (asJsonObject == null || (jsonElement2 = asJsonObject.get("display_name")) == null || (asString2 = jsonElement2.getAsString()) == null) {
            asString2 = "";
        }
        if (asJsonObject != null && (jsonElement = asJsonObject.get("copy")) != null && (asString3 = jsonElement.getAsString()) != null) {
            str = asString3;
        }
        return new PackagingOption(asString, asString2, str);
    }
}
