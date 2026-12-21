package apptentive.com.android.serialization;

import java.io.DataOutput;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BinaryEncoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/serialization/BinaryEncoder;", "Lapptentive/com/android/serialization/Encoder;", "output", "Ljava/io/DataOutput;", "(Ljava/io/DataOutput;)V", "encodeBoolean", "", "value", "", "encodeByte", "", "encodeChar", "", "encodeDouble", "", "encodeFloat", "", "encodeInt", "", "encodeLong", "", "encodeShort", "", "encodeString", "", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BinaryEncoder implements Encoder {
    private final DataOutput output;

    public BinaryEncoder(DataOutput dataOutput) {
        Intrinsics.checkNotNullParameter(dataOutput, "output");
        this.output = dataOutput;
    }

    @Override // apptentive.com.android.serialization.Encoder
    public void encodeBoolean(boolean value) throws IOException {
        this.output.writeByte(value ? 1 : 0);
    }

    @Override // apptentive.com.android.serialization.Encoder
    public void encodeByte(byte value) throws IOException {
        this.output.writeByte(value);
    }

    @Override // apptentive.com.android.serialization.Encoder
    public void encodeShort(short value) throws IOException {
        this.output.writeShort(value);
    }

    @Override // apptentive.com.android.serialization.Encoder
    public void encodeInt(int value) throws IOException {
        this.output.writeInt(value);
    }

    @Override // apptentive.com.android.serialization.Encoder
    public void encodeLong(long value) throws IOException {
        this.output.writeLong(value);
    }

    @Override // apptentive.com.android.serialization.Encoder
    public void encodeFloat(float value) throws IOException {
        this.output.writeFloat(value);
    }

    @Override // apptentive.com.android.serialization.Encoder
    public void encodeDouble(double value) throws IOException {
        this.output.writeDouble(value);
    }

    @Override // apptentive.com.android.serialization.Encoder
    public void encodeChar(char value) throws IOException {
        this.output.writeChar(value);
    }

    @Override // apptentive.com.android.serialization.Encoder
    public void encodeString(String value) throws IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        this.output.writeUTF(value);
    }
}
