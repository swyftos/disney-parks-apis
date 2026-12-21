package com.segment.analytics.kotlin.core.utilities;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.modules.SerializersModuleBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"JsonAnySerializer", "Lkotlinx/serialization/json/Json;", "getJsonAnySerializer", "()Lkotlinx/serialization/json/Json;", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AnySerializerKt {
    private static final Json JsonAnySerializer = JsonKt.Json$default((Json) null, new Function1() { // from class: com.segment.analytics.kotlin.core.utilities.AnySerializerKt$JsonAnySerializer$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JsonBuilder) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JsonBuilder jsonBuilder) {
            Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
            SerializersModuleBuilder serializersModuleBuilder = new SerializersModuleBuilder();
            serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(Object.class), new Function1() { // from class: com.segment.analytics.kotlin.core.utilities.AnySerializerKt$JsonAnySerializer$1$1$1
                public final KSerializer invoke(List list) {
                    Intrinsics.checkNotNullParameter(list, "it");
                    return AnySerializer.INSTANCE;
                }
            });
            jsonBuilder.setSerializersModule(serializersModuleBuilder.build());
        }
    }, 1, (Object) null);

    @NotNull
    public static final Json getJsonAnySerializer() {
        return JsonAnySerializer;
    }
}
