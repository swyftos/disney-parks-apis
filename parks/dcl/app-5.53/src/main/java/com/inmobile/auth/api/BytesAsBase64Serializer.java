package com.inmobile.auth.api;

import android.util.Base64;
import com.twilio.voice.EventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/inmobile/auth/api/BytesAsBase64Serializer;", "Lkotlinx/serialization/KSerializer;", "", "()V", "b64Flags", "", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BytesAsBase64Serializer implements KSerializer<byte[]> {
    public static final BytesAsBase64Serializer INSTANCE = new BytesAsBase64Serializer();
    private static final int b64Flags = 11;
    private static final SerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѻ047B047B047Bѻ047B047B, reason: contains not printable characters */
    public static int f511047B047B047B047B047B = 0;

    /* JADX INFO: renamed from: ѻ047Bѻѻ047B047B047B, reason: contains not printable characters */
    public static int f512047B047B047B047B = 2;

    /* JADX INFO: renamed from: ѻѻ047B047Bѻ047B047B, reason: contains not printable characters */
    public static int f513047B047B047B047B = 35;

    /* JADX INFO: renamed from: ѻѻ047Bѻ047B047B047B, reason: contains not printable characters */
    public static int f514047B047B047B047B = 1;

    static {
        PrimitiveKind.STRING string = PrimitiveKind.STRING.INSTANCE;
        int i = f513047B047B047B047B;
        if (((m613047B047B047B047B047B() + f514047B047B047B047B) * m613047B047B047B047B047B()) % m615047B047B047B047B() != f511047B047B047B047B047B) {
            f513047B047B047B047B = 42;
            f511047B047B047B047B047B = 22;
        }
        if (((i + f514047B047B047B047B) * f513047B047B047B047B) % f512047B047B047B047B != m614047B047B047B047B047B()) {
            f513047B047B047B047B = m613047B047B047B047B047B();
            f511047B047B047B047B047B = m613047B047B047B047B047B();
        }
        descriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor("Bytes", string);
    }

    private BytesAsBase64Serializer() {
    }

    /* JADX INFO: renamed from: ѻ047B047Bѻ047B047B047B, reason: contains not printable characters */
    public static int m613047B047B047B047B047B() {
        return 83;
    }

    /* JADX INFO: renamed from: ѻ047Bѻ047B047B047B047B, reason: contains not printable characters */
    public static int m614047B047B047B047B047B() {
        return 0;
    }

    /* JADX INFO: renamed from: ѻѻѻ047B047B047B047B, reason: contains not printable characters */
    public static int m615047B047B047B047B() {
        return 2;
    }

    /* JADX INFO: renamed from: ѻѻѻѻ047B047B047B, reason: contains not printable characters */
    public static int m616047B047B047B() {
        return 1;
    }

    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int i = f513047B047B047B047B;
        if ((i * (f514047B047B047B047B + i)) % f512047B047B047B047B != 0) {
            f513047B047B047B047B = 59;
            f511047B047B047B047B047B = m613047B047B047B047B047B();
        }
        return m617deserialize(decoder);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public byte[] m617deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        byte[] bArrDecode = Base64.decode(decoder.decodeString(), 8);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(decoder.decodeString(), Base64.URL_SAFE)");
        return bArrDecode;
    }

    public SerialDescriptor getDescriptor() {
        SerialDescriptor serialDescriptor = descriptor;
        int iM616047B047B047B = (f513047B047B047B047B + m616047B047B047B()) * f513047B047B047B047B;
        int i = f512047B047B047B047B;
        if (iM616047B047B047B % i != f511047B047B047B047B047B) {
            f513047B047B047B047B = 8;
            f511047B047B047B047B047B = 5;
            if ((8 * (f514047B047B047B047B + 8)) % i != 0) {
                f513047B047B047B047B = m613047B047B047B047B047B();
                f511047B047B047B047B047B = m613047B047B047B047B047B();
            }
        }
        return serialDescriptor;
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        byte[] bArr = (byte[]) obj;
        int i = f513047B047B047B047B;
        if (((f514047B047B047B047B + i) * i) % f512047B047B047B047B != f511047B047B047B047B047B) {
            f513047B047B047B047B = 35;
            f511047B047B047B047B047B = m613047B047B047B047B047B();
            int i2 = f513047B047B047B047B;
            if ((i2 * (f514047B047B047B047B + i2)) % f512047B047B047B047B != 0) {
                f513047B047B047B047B = m613047B047B047B047B047B();
                f511047B047B047B047B047B = m613047B047B047B047B047B();
            }
        }
        serialize(encoder, bArr);
    }

    public void serialize(Encoder encoder, byte[] value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        String strEncodeToString = Base64.encodeToString(value, 11);
        int i = f513047B047B047B047B;
        if (((f514047B047B047B047B + i) * i) % f512047B047B047B047B != f511047B047B047B047B047B) {
            f513047B047B047B047B = 8;
            f511047B047B047B047B047B = m613047B047B047B047B047B();
        }
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodedValue");
        encoder.encodeString(strEncodeToString);
    }
}
