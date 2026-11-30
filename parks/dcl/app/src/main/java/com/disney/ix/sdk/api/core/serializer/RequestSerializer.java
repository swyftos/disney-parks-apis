package com.disney.ix.sdk.api.core.serializer;

import com.disney.ix.sdk.api.core.ApiRequest;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonObject;
import org.jivesoftware.smackx.commands.packet.AdHocCommandData;

/* JADX INFO: compiled from: RequestSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u001d\u0012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0004¢\u0006\u0002\u0010\u0006J\u0014\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/ix/sdk/api/core/serializer/RequestSerializer;", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/core/ApiRequest;", "serializers", "", "", "(Ljava/util/Map;)V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRequestSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestSerializer.kt\ncom/disney/ix/sdk/api/core/serializer/RequestSerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n*L\n1#1,86:1\n475#2,4:87\n*S KotlinDebug\n*F\n+ 1 RequestSerializer.kt\ncom/disney/ix/sdk/api/core/serializer/RequestSerializer\n*L\n72#1:87,4\n*E\n"})
public final class RequestSerializer implements KSerializer<ApiRequest<?>> {
    private final SerialDescriptor descriptor;
    private final Map<String, KSerializer<?>> serializers;

    /* JADX WARN: Multi-variable type inference failed */
    public RequestSerializer(Map<String, ? extends KSerializer<?>> serializers) {
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        this.serializers = serializers;
        this.descriptor = SerialDescriptorsKt.buildClassSerialDescriptor("Request", new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>() { // from class: com.disney.ix.sdk.api.core.serializer.RequestSerializer$descriptor$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
                invoke2(classSerialDescriptorBuilder);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
                Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "requestId", BuiltinSerializersKt.serializer(stringCompanionObject).getDescriptor(), null, false, 12, null);
                ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "eventCommand", BuiltinSerializersKt.getNullable(BuiltinSerializersKt.serializer(stringCompanionObject)).getDescriptor(), null, false, 12, null);
                ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, AdHocCommandData.ELEMENT, BuiltinSerializersKt.serializer(stringCompanionObject).getDescriptor(), null, false, 12, null);
                ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "payload", JsonObject.INSTANCE.serializer().getDescriptor(), null, false, 12, null);
            }
        });
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public ApiRequest<?> deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(getDescriptor());
        String strDecodeStringElement = null;
        String strDecodeStringElement2 = null;
        ApiRequestPayload apiRequestPayload = null;
        String strDecodeStringElement3 = null;
        while (true) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(getDescriptor());
            if (iDecodeElementIndex == -1) {
                compositeDecoderBeginStructure.endStructure(getDescriptor());
                if (strDecodeStringElement2 == null) {
                    throw new IllegalStateException("No requestId");
                }
                if (strDecodeStringElement == null) {
                    throw new IllegalStateException("No command");
                }
                if (apiRequestPayload == null) {
                    throw new IllegalStateException("No payload");
                }
                return new ApiRequest<>(strDecodeStringElement2, strDecodeStringElement3, strDecodeStringElement, apiRequestPayload);
            }
            if (iDecodeElementIndex == 0) {
                strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(getDescriptor(), iDecodeElementIndex);
            } else if (iDecodeElementIndex == 1) {
                strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(getDescriptor(), iDecodeElementIndex);
            } else if (iDecodeElementIndex == 2) {
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(getDescriptor(), iDecodeElementIndex);
            } else if (iDecodeElementIndex != 3) {
                continue;
            } else {
                if (strDecodeStringElement == null) {
                    throw new IllegalStateException("Command hasn't been decoded");
                }
                KSerializer<?> kSerializer = this.serializers.get(strDecodeStringElement);
                if (kSerializer == null) {
                    throw new IllegalStateException("No deserializer provided for " + ((Object) strDecodeStringElement));
                }
                Object objDecodeSerializableValue = decoder.decodeSerializableValue(kSerializer);
                apiRequestPayload = objDecodeSerializableValue instanceof ApiRequestPayload ? (ApiRequestPayload) objDecodeSerializableValue : null;
            }
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, ApiRequest<?> value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
        compositeEncoderBeginStructure.encodeStringElement(getDescriptor(), 0, value.getRequestId());
        if (value.getEventCommand() != null) {
            compositeEncoderBeginStructure.encodeStringElement(getDescriptor(), 1, value.getEventCommand());
        }
        compositeEncoderBeginStructure.encodeStringElement(getDescriptor(), 2, value.getCommand());
        Object obj = this.serializers.get(value.getCommand());
        KSerializer kSerializer = obj instanceof KSerializer ? (KSerializer) obj : null;
        if (kSerializer == null) {
            throw new IllegalStateException("No deserializer provided for " + value + ".command");
        }
        compositeEncoderBeginStructure.encodeSerializableElement(getDescriptor(), 3, kSerializer, value.getPayload());
        compositeEncoderBeginStructure.endStructure(descriptor);
    }
}
