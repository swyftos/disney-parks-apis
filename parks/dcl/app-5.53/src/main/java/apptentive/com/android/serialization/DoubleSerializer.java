package apptentive.com.android.serialization;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: extensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016¨\u0006\r"}, d2 = {"Lapptentive/com/android/serialization/DoubleSerializer;", "Lapptentive/com/android/serialization/TypeSerializer;", "", "()V", "decode", "decoder", "Lapptentive/com/android/serialization/Decoder;", "(Lapptentive/com/android/serialization/Decoder;)Ljava/lang/Double;", "encode", "", "encoder", "Lapptentive/com/android/serialization/Encoder;", "value", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DoubleSerializer implements TypeSerializer<Double> {
    public static final DoubleSerializer INSTANCE = new DoubleSerializer();

    private DoubleSerializer() {
    }

    @Override // apptentive.com.android.serialization.TypeEncoder
    public /* bridge */ /* synthetic */ void encode(Encoder encoder, Object obj) {
        encode(encoder, ((Number) obj).doubleValue());
    }

    public void encode(Encoder encoder, double value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.encodeDouble(value);
    }

    @Override // apptentive.com.android.serialization.TypeDecoder
    public Double decode(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Double.valueOf(decoder.decodeDouble());
    }
}
