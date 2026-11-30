package com.coroutines.auth.webauthn;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/PublicKeyCredentialForAssertion.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class PublicKeyCredentialForAssertion$$serializer implements GeneratedSerializer<PublicKeyCredentialForAssertion> {

    @NotNull
    public static final PublicKeyCredentialForAssertion$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: п043F043F043F043Fпп, reason: contains not printable characters */
    public static int f604043F043F043F043F = 36;

    /* JADX INFO: renamed from: пп043Fпп043Fп, reason: contains not printable characters */
    public static int f605043F043F = 2;

    /* JADX INFO: renamed from: ппп043Fп043Fп, reason: contains not printable characters */
    public static int f606043F043F = 1;

    /* JADX INFO: renamed from: ппппп043Fп, reason: contains not printable characters */
    public static int f607043F;

    static {
        PublicKeyCredentialForAssertion$$serializer publicKeyCredentialForAssertion$$serializer = new PublicKeyCredentialForAssertion$$serializer();
        INSTANCE = publicKeyCredentialForAssertion$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.PublicKeyCredentialForAssertion", publicKeyCredentialForAssertion$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement(DistributedTracing.NR_ID_ATTRIBUTE, false);
        int iM993043F043F043F = m993043F043F043F();
        if ((iM993043F043F043F * (f606043F043F + iM993043F043F043F)) % f605043F043F != 0) {
            f604043F043F043F043F = m993043F043F043F();
            f607043F = m993043F043F043F();
        }
        pluginGeneratedSerialDescriptor.addElement(AnalyticsAttribute.TYPE_ATTRIBUTE, false);
        int i = f604043F043F043F043F;
        if (((f606043F043F + i) * i) % f605043F043F != m996043F043F043F()) {
            f604043F043F043F043F = m993043F043F043F();
            f607043F = m993043F043F043F();
        }
        pluginGeneratedSerialDescriptor.addElement("conditionalMediationAvailable", true);
        pluginGeneratedSerialDescriptor.addElement("getClientExtensionResults", false);
        pluginGeneratedSerialDescriptor.addElement("response", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PublicKeyCredentialForAssertion$$serializer() {
    }

    /* JADX INFO: renamed from: п043F043Fпп043Fп, reason: contains not printable characters */
    public static int m993043F043F043F() {
        return 6;
    }

    /* JADX INFO: renamed from: п043Fп043Fп043Fп, reason: contains not printable characters */
    public static int m994043F043F043F() {
        return 2;
    }

    /* JADX INFO: renamed from: п043Fппп043Fп, reason: contains not printable characters */
    public static int m995043F043F() {
        return 1;
    }

    /* JADX INFO: renamed from: пп043F043Fп043Fп, reason: contains not printable characters */
    public static int m996043F043F043F() {
        return 0;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = new KSerializer[5];
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        kSerializerArr[0] = stringSerializer;
        kSerializerArr[1] = stringSerializer;
        kSerializerArr[2] = BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE);
        kSerializerArr[3] = BuiltinSerializersKt.getNullable(JsonObjectSerializer.INSTANCE);
        AuthenticatorAssertionResponse$$serializer authenticatorAssertionResponse$$serializer = AuthenticatorAssertionResponse$$serializer.INSTANCE;
        int iM995043F043F = f604043F043F043F043F + m995043F043F();
        int i = f604043F043F043F043F;
        int i2 = f605043F043F;
        int i3 = (iM995043F043F * i) % i2;
        int i4 = f607043F;
        if (i3 != i4) {
            if (((f606043F043F + i) * i) % i2 != i4) {
                f604043F043F043F043F = 35;
                f607043F = 53;
            }
            f604043F043F043F043F = m993043F043F043F();
            f607043F = m993043F043F043F();
        }
        kSerializerArr[4] = authenticatorAssertionResponse$$serializer;
        return kSerializerArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public PublicKeyCredentialForAssertion deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        int i;
        Object objDecodeNullableSerializableElement;
        Object objDecodeNullableSerializableElement2;
        Object objDecodeSerializableElement;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
            int iM993043F043F043F = (m993043F043F043F() + f606043F043F) * m993043F043F043F();
            int i2 = f605043F043F;
            int i3 = iM993043F043F043F % i2;
            int i4 = f604043F043F043F043F;
            if (((f606043F043F + i4) * i4) % i2 != f607043F) {
                f604043F043F043F043F = 20;
                f607043F = 72;
            }
            if (i3 != f607043F) {
                f604043F043F043F043F = m993043F043F043F();
                f607043F = m993043F043F043F();
            }
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, BooleanSerializer.INSTANCE, (Object) null);
            objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, JsonObjectSerializer.INSTANCE, (Object) null);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 4, AuthenticatorAssertionResponse$$serializer.INSTANCE, (Object) null);
            i = 31;
            str = strDecodeStringElement;
            str2 = strDecodeStringElement2;
        } else {
            Object objDecodeNullableSerializableElement3 = null;
            Object objDecodeNullableSerializableElement4 = null;
            Object objDecodeSerializableElement2 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            boolean z = true;
            i = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i |= 1;
                } else if (iDecodeElementIndex == 1) {
                    strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
                    i |= 2;
                } else if (iDecodeElementIndex == 2) {
                    objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, BooleanSerializer.INSTANCE, objDecodeNullableSerializableElement3);
                    i |= 4;
                } else if (iDecodeElementIndex == 3) {
                    objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, JsonObjectSerializer.INSTANCE, objDecodeNullableSerializableElement4);
                    i |= 8;
                } else {
                    if (iDecodeElementIndex != 4) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 4, AuthenticatorAssertionResponse$$serializer.INSTANCE, objDecodeSerializableElement2);
                    i |= 16;
                }
            }
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement3;
            objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement4;
            objDecodeSerializableElement = objDecodeSerializableElement2;
            str = strDecodeStringElement3;
            str2 = strDecodeStringElement4;
        }
        int i5 = i;
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new PublicKeyCredentialForAssertion(i5, str, str2, (Boolean) objDecodeNullableSerializableElement, (JsonObject) objDecodeNullableSerializableElement2, (AuthenticatorAssertionResponse) objDecodeSerializableElement, (SerializationConstructorMarker) null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f604043F043F043F043F;
        if (((f606043F043F + i) * i) % f605043F043F != f607043F) {
            f604043F043F043F043F = m993043F043F043F();
            f607043F = m993043F043F043F();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull PublicKeyCredentialForAssertion value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iM993043F043F043F = m993043F043F043F();
        if ((iM993043F043F043F * (f606043F043F + iM993043F043F043F)) % f605043F043F != 0) {
            f604043F043F043F043F = 24;
            f607043F = 58;
        }
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        PublicKeyCredentialForAssertion.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int iM995043F043F = f604043F043F043F043F + m995043F043F();
        int i = f604043F043F043F043F;
        if ((iM995043F043F * i) % f605043F043F != f607043F) {
            if (((f606043F043F + i) * i) % m994043F043F043F() != f607043F) {
                f604043F043F043F043F = 60;
                f607043F = m993043F043F043F();
            }
            f604043F043F043F043F = 68;
            f607043F = m993043F043F043F();
        }
        return kSerializerArrTypeParametersSerializers;
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m997deserialize(Decoder decoder) {
        int i = f604043F043F043F043F;
        if (((f606043F043F + i) * i) % f605043F043F != f607043F) {
            f604043F043F043F043F = 52;
            f607043F = 83;
        }
        return deserialize(decoder);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f604043F043F043F043F;
        if (((f606043F043F + i) * i) % f605043F043F != f607043F) {
            f604043F043F043F043F = m993043F043F043F();
            f607043F = 22;
        }
        serialize(encoder, (PublicKeyCredentialForAssertion) obj);
        if (((f604043F043F043F043F + m995043F043F()) * f604043F043F043F043F) % f605043F043F != f607043F) {
            f604043F043F043F043F = 19;
            f607043F = m993043F043F043F();
        }
    }
}
