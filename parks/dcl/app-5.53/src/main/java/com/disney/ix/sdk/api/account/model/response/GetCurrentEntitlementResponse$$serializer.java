package com.disney.ix.sdk.api.account.model.response;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import java.time.ZonedDateTime;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GetCurrentEntitlementResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/disney/ix/sdk/api/account/model/response/GetCurrentEntitlementResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/disney/ix/sdk/api/account/model/response/GetCurrentEntitlementResponse;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class GetCurrentEntitlementResponse$$serializer implements GeneratedSerializer<GetCurrentEntitlementResponse> {
    public static final GetCurrentEntitlementResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        GetCurrentEntitlementResponse$$serializer getCurrentEntitlementResponse$$serializer = new GetCurrentEntitlementResponse$$serializer();
        INSTANCE = getCurrentEntitlementResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.disney.ix.sdk.api.account.model.response.GetCurrentEntitlementResponse", getCurrentEntitlementResponse$$serializer, 3);
        pluginGeneratedSerialDescriptor.addElement(FeatureFlag.ID, false);
        pluginGeneratedSerialDescriptor.addElement("startDate", false);
        pluginGeneratedSerialDescriptor.addElement("endDate", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private GetCurrentEntitlementResponse$$serializer() {
    }

    public KSerializer<?>[] childSerializers() {
        KSerializer[] kSerializerArr = GetCurrentEntitlementResponse.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(kSerializerArr[1]), BuiltinSerializersKt.getNullable(kSerializerArr[2])};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public GetCurrentEntitlementResponse m1020deserialize(Decoder decoder) throws UnknownFieldException {
        int i;
        String str;
        ZonedDateTime zonedDateTime;
        ZonedDateTime zonedDateTime2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        DeserializationStrategy[] deserializationStrategyArr = GetCurrentEntitlementResponse.$childSerializers;
        String strDecodeStringElement = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            ZonedDateTime zonedDateTime3 = (ZonedDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, deserializationStrategyArr[1], (Object) null);
            zonedDateTime2 = (ZonedDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, deserializationStrategyArr[2], (Object) null);
            str = strDecodeStringElement2;
            i = 7;
            zonedDateTime = zonedDateTime3;
        } else {
            boolean z = true;
            int i2 = 0;
            ZonedDateTime zonedDateTime4 = null;
            ZonedDateTime zonedDateTime5 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    zonedDateTime4 = (ZonedDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, deserializationStrategyArr[1], zonedDateTime4);
                    i2 |= 2;
                } else {
                    if (iDecodeElementIndex != 2) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    zonedDateTime5 = (ZonedDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, deserializationStrategyArr[2], zonedDateTime5);
                    i2 |= 4;
                }
            }
            i = i2;
            str = strDecodeStringElement;
            zonedDateTime = zonedDateTime4;
            zonedDateTime2 = zonedDateTime5;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new GetCurrentEntitlementResponse(i, str, zonedDateTime, zonedDateTime2, null);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder encoder, GetCurrentEntitlementResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        GetCurrentEntitlementResponse.write$Self$ix_container_sdk_release(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
