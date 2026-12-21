package com.twilio.twilsock.client;

import com.twilio.util.AccountDescriptor;
import com.twilio.util.AccountDescriptor$$serializer;
import com.twilio.voice.EventKeys;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

/* JADX INFO: compiled from: TwilsockProtocol.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/twilio/twilsock/client/ServerReplyHeaders.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/twilio/twilsock/client/ServerReplyHeaders;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class ServerReplyHeaders$$serializer implements GeneratedSerializer<ServerReplyHeaders> {
    public static final ServerReplyHeaders$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        ServerReplyHeaders$$serializer serverReplyHeaders$$serializer = new ServerReplyHeaders$$serializer();
        INSTANCE = serverReplyHeaders$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.twilio.twilsock.client.ServerReplyHeaders", serverReplyHeaders$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("status", false);
        pluginGeneratedSerialDescriptor.addElement("http_status", true);
        pluginGeneratedSerialDescriptor.addElement("continuation_token", true);
        pluginGeneratedSerialDescriptor.addElement("http_headers", true);
        pluginGeneratedSerialDescriptor.addElement("account_descriptor", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private ServerReplyHeaders$$serializer() {
    }

    public KSerializer<?>[] childSerializers() {
        KSerializer<?> nullable = BuiltinSerializersKt.getNullable(AccountDescriptor$$serializer.INSTANCE);
        Status$$serializer status$$serializer = Status$$serializer.INSTANCE;
        return new KSerializer[]{status$$serializer, status$$serializer, StringSerializer.INSTANCE, JsonObjectSerializer.INSTANCE, nullable};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public ServerReplyHeaders m2297deserialize(Decoder decoder) throws UnknownFieldException {
        int i;
        Status status;
        Status status2;
        String str;
        JsonObject jsonObject;
        AccountDescriptor accountDescriptor;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Status status3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Status$$serializer status$$serializer = Status$$serializer.INSTANCE;
            Status status4 = (Status) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, status$$serializer, (Object) null);
            Status status5 = (Status) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, status$$serializer, (Object) null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 2);
            status2 = status5;
            jsonObject = (JsonObject) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 3, JsonObjectSerializer.INSTANCE, (Object) null);
            accountDescriptor = (AccountDescriptor) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, AccountDescriptor$$serializer.INSTANCE, (Object) null);
            str = strDecodeStringElement;
            i = 31;
            status = status4;
        } else {
            boolean z = true;
            int i2 = 0;
            Status status6 = null;
            String strDecodeStringElement2 = null;
            JsonObject jsonObject2 = null;
            AccountDescriptor accountDescriptor2 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    status3 = (Status) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, Status$$serializer.INSTANCE, status3);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    status6 = (Status) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, Status$$serializer.INSTANCE, status6);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 2);
                    i2 |= 4;
                } else if (iDecodeElementIndex == 3) {
                    jsonObject2 = (JsonObject) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 3, JsonObjectSerializer.INSTANCE, jsonObject2);
                    i2 |= 8;
                } else {
                    if (iDecodeElementIndex != 4) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    accountDescriptor2 = (AccountDescriptor) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, AccountDescriptor$$serializer.INSTANCE, accountDescriptor2);
                    i2 |= 16;
                }
            }
            i = i2;
            status = status3;
            status2 = status6;
            str = strDecodeStringElement2;
            jsonObject = jsonObject2;
            accountDescriptor = accountDescriptor2;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new ServerReplyHeaders(i, status, status2, str, jsonObject, accountDescriptor, (SerializationConstructorMarker) null);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder encoder, ServerReplyHeaders value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        ServerReplyHeaders.write$Self$twilsock_release(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
