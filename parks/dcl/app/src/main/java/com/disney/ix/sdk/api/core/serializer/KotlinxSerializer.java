package com.disney.ix.sdk.api.core.serializer;

import com.disney.ix.sdk.api.core.ApiRequest;
import com.disney.ix.sdk.api.core.ApiResponse;
import java.time.ZonedDateTime;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.modules.SerializersModuleBuilder;
import org.jivesoftware.smackx.json.packet.JsonPacketExtension;

/* JADX INFO: compiled from: KotlinxSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B5\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0002\u0010\u0007J/\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u000b0\u000fH\u0016¢\u0006\u0002\u0010\u0010J/\u0010\u0011\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\r\u001a\u0002H\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u000b0\u000fH\u0016¢\u0006\u0002\u0010\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/ix/sdk/api/core/serializer/KotlinxSerializer;", "Lcom/disney/ix/sdk/api/core/serializer/Serializer;", "requestSerializers", "", "", "Lkotlinx/serialization/KSerializer;", "responseSerializers", "(Ljava/util/Map;Ljava/util/Map;)V", JsonPacketExtension.ELEMENT, "Lkotlinx/serialization/json/Json;", "fromJson", "T", "", "data", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "toJson", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String;", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class KotlinxSerializer implements Serializer {
    private final Json json;
    private final Map<String, KSerializer<?>> requestSerializers;
    private final Map<String, KSerializer<?>> responseSerializers;

    /* JADX WARN: Multi-variable type inference failed */
    public KotlinxSerializer(Map<String, ? extends KSerializer<?>> requestSerializers, Map<String, ? extends KSerializer<?>> responseSerializers) {
        Intrinsics.checkNotNullParameter(requestSerializers, "requestSerializers");
        Intrinsics.checkNotNullParameter(responseSerializers, "responseSerializers");
        this.requestSerializers = requestSerializers;
        this.responseSerializers = responseSerializers;
        this.json = JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.disney.ix.sdk.api.core.serializer.KotlinxSerializer$json$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
                invoke2(jsonBuilder);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(JsonBuilder Json) {
                Intrinsics.checkNotNullParameter(Json, "$this$Json");
                Json.setLenient(true);
                Json.setIgnoreUnknownKeys(true);
                KotlinxSerializer kotlinxSerializer = this.this$0;
                SerializersModuleBuilder serializersModuleBuilder = new SerializersModuleBuilder();
                serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(ApiRequest.class), new RequestSerializer(kotlinxSerializer.requestSerializers));
                serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(ApiResponse.class), new ResponseSerializer(kotlinxSerializer.responseSerializers));
                serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(Object.class), new AnySerializer());
                serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(Map.class), new MapSerializer());
                serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(ZonedDateTime.class), ZonedDateTimeIso8601Serializer.INSTANCE);
                Json.setSerializersModule(serializersModuleBuilder.build());
            }
        }, 1, null);
    }

    @Override // com.disney.ix.sdk.api.core.serializer.Serializer
    public <T> String toJson(T data, Class<? extends T> clazz) throws SerializationException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Json json = this.json;
            return json.encodeToString(SerializersKt.serializer(json.getSerializersModule(), clazz), data);
        } catch (kotlinx.serialization.SerializationException e) {
            throw new SerializationException("Unable to serialize data. " + e.getLocalizedMessage());
        }
    }

    @Override // com.disney.ix.sdk.api.core.serializer.Serializer
    public <T> T fromJson(String data, Class<? extends T> clazz) throws MalformedDataException, SerializationException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Json json = this.json;
            T t = (T) json.decodeFromString(SerializersKt.serializer(json.getSerializersModule(), clazz), data);
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.disney.ix.sdk.api.core.serializer.KotlinxSerializer.fromJson");
            return t;
        } catch (IllegalStateException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "No serializer";
            }
            throw new SerializationException(message);
        } catch (kotlinx.serialization.SerializationException e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = "Malformed data";
            }
            throw new MalformedDataException(message2);
        }
    }
}
