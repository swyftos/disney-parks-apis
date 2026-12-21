package com.disney.ix.sdk.api.config.model.response;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: GetConfigResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/disney/ix/sdk/api/config/model/response/GetConfigResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/disney/ix/sdk/api/config/model/response/GetConfigResponse;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class GetConfigResponse$$serializer implements GeneratedSerializer<GetConfigResponse> {
    public static final GetConfigResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        GetConfigResponse$$serializer getConfigResponse$$serializer = new GetConfigResponse$$serializer();
        INSTANCE = getConfigResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.disney.ix.sdk.api.config.model.response.GetConfigResponse", getConfigResponse$$serializer, 2);
        pluginGeneratedSerialDescriptor.addElement("systemConfig", false);
        pluginGeneratedSerialDescriptor.addElement("gameConfig", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private GetConfigResponse$$serializer() {
    }

    public KSerializer<?>[] childSerializers() {
        return new KSerializer[]{SystemConfigResponse$$serializer.INSTANCE, GetConfigResponse.$childSerializers[1]};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public GetConfigResponse m1068deserialize(Decoder decoder) throws UnknownFieldException {
        GameConfigResponse gameConfigResponse;
        SystemConfigResponse systemConfigResponse;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        DeserializationStrategy[] deserializationStrategyArr = GetConfigResponse.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            systemConfigResponse = (SystemConfigResponse) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, SystemConfigResponse$$serializer.INSTANCE, (Object) null);
            gameConfigResponse = (GameConfigResponse) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, deserializationStrategyArr[1], (Object) null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            GameConfigResponse gameConfigResponse2 = null;
            SystemConfigResponse systemConfigResponse2 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    systemConfigResponse2 = (SystemConfigResponse) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, SystemConfigResponse$$serializer.INSTANCE, systemConfigResponse2);
                    i2 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    gameConfigResponse2 = (GameConfigResponse) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, deserializationStrategyArr[1], gameConfigResponse2);
                    i2 |= 2;
                }
            }
            gameConfigResponse = gameConfigResponse2;
            systemConfigResponse = systemConfigResponse2;
            i = i2;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new GetConfigResponse(i, systemConfigResponse, gameConfigResponse, null);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder encoder, GetConfigResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        GetConfigResponse.write$Self$ix_container_sdk_release(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
