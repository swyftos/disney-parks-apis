package apptentive.com.android.serialization;

import kotlin.Metadata;

/* JADX INFO: compiled from: TypeEncoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lapptentive/com/android/serialization/TypeEncoder;", "T", "", "encode", "", "encoder", "Lapptentive/com/android/serialization/Encoder;", "value", "(Lapptentive/com/android/serialization/Encoder;Ljava/lang/Object;)V", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface TypeEncoder<T> {
    void encode(Encoder encoder, T value);
}
