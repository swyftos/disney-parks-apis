package com.disney.ix.sdk.api.core.serializer;

import com.disney.ix.sdk.api.core.ApiResponse;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import com.disney.ix.sdk.api.core.exception.IxExceptionResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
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

/* JADX INFO: compiled from: ResponseSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001B\u001d\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0016R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/ix/sdk/api/core/serializer/ResponseSerializer;", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/core/ApiResponse;", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "serializers", "", "", "(Ljava/util/Map;)V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResponseSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResponseSerializer.kt\ncom/disney/ix/sdk/api/core/serializer/ResponseSerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n*L\n1#1,97:1\n475#2,4:98\n*S KotlinDebug\n*F\n+ 1 ResponseSerializer.kt\ncom/disney/ix/sdk/api/core/serializer/ResponseSerializer\n*L\n81#1:98,4\n*E\n"})
public final class ResponseSerializer implements KSerializer<ApiResponse<? extends ApiResponsePayload>> {
    private final SerialDescriptor descriptor;
    private final Map<String, KSerializer<?>> serializers;

    /* JADX WARN: Multi-variable type inference failed */
    public ResponseSerializer(Map<String, ? extends KSerializer<?>> serializers) {
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        this.serializers = serializers;
        this.descriptor = SerialDescriptorsKt.buildClassSerialDescriptor("Response", new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>() { // from class: com.disney.ix.sdk.api.core.serializer.ResponseSerializer$descriptor$1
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
                ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, AdHocCommandData.ELEMENT, BuiltinSerializersKt.serializer(stringCompanionObject).getDescriptor(), null, false, 12, null);
                ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "success", BuiltinSerializersKt.serializer(BooleanCompanionObject.INSTANCE).getDescriptor(), null, false, 12, null);
                ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "data", BuiltinSerializersKt.getNullable(JsonObject.INSTANCE.serializer()).getDescriptor(), null, false, 12, null);
            }
        });
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public ApiResponse<ApiResponsePayload> deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(getDescriptor());
        String strDecodeStringElement = null;
        String strDecodeStringElement2 = null;
        Boolean boolValueOf = null;
        ApiResponsePayload apiResponsePayload = null;
        while (true) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(getDescriptor());
            if (iDecodeElementIndex == -1) {
                compositeDecoderBeginStructure.endStructure(getDescriptor());
                if (strDecodeStringElement2 == null) {
                    throw new IllegalStateException("No requestId value found");
                }
                if (strDecodeStringElement == null) {
                    throw new IllegalStateException("No command value found");
                }
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    if (zBooleanValue) {
                        return new ApiResponse.Success(strDecodeStringElement2, strDecodeStringElement, apiResponsePayload);
                    }
                    if (zBooleanValue) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new ApiResponse.Fail(strDecodeStringElement2, strDecodeStringElement, new IxExceptionResponse(0, "todo", (String) null, 5, (DefaultConstructorMarker) null));
                }
                throw new IllegalStateException("No success value found");
            }
            if (iDecodeElementIndex == 0) {
                strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(getDescriptor(), iDecodeElementIndex);
            } else if (iDecodeElementIndex == 1) {
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(getDescriptor(), iDecodeElementIndex);
            } else if (iDecodeElementIndex == 2) {
                boolValueOf = Boolean.valueOf(compositeDecoderBeginStructure.decodeBooleanElement(getDescriptor(), iDecodeElementIndex));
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
                try {
                    apiResponsePayload = (ApiResponsePayload) decoder.decodeSerializableValue(kSerializer);
                } catch (Exception unused) {
                    throw new IllegalStateException("Unable to convert payload into ApiResponsePayload. Make sure your data class is right");
                }
            }
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, ApiResponse<? extends ApiResponsePayload> value) {
        Object obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
        compositeEncoderBeginStructure.encodeStringElement(getDescriptor(), 0, value.getRequestId());
        compositeEncoderBeginStructure.encodeBooleanElement(getDescriptor(), 2, value.getSuccess());
        if (value.isSuccess()) {
            Object obj2 = this.serializers.get(value.getCommand());
            obj = obj2 instanceof KSerializer ? (KSerializer) obj2 : null;
            if (obj == null) {
                throw new IllegalStateException("No deserializer provided for " + value + ".command");
            }
            compositeEncoderBeginStructure.encodeNullableSerializableElement(getDescriptor(), 3, obj, value.getData());
        } else {
            Object data = value.getData();
            obj = data instanceof IxExceptionResponse ? (IxExceptionResponse) data : null;
            if (obj == null) {
                throw new IllegalStateException("No error data provided");
            }
            compositeEncoderBeginStructure.encodeSerializableElement(getDescriptor(), 3, IxExceptionResponse.INSTANCE.serializer(), obj);
        }
        compositeEncoderBeginStructure.endStructure(descriptor);
    }
}
