package apptentive.com.android.serialization;

import java.io.DataInput;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BinaryDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/serialization/BinaryDecoder;", "Lapptentive/com/android/serialization/Decoder;", "input", "Ljava/io/DataInput;", "(Ljava/io/DataInput;)V", "decodeBoolean", "", "decodeByte", "", "decodeChar", "", "decodeDouble", "", "decodeFloat", "", "decodeInt", "", "decodeLong", "", "decodeShort", "", "decodeString", "", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BinaryDecoder implements Decoder {
    private final DataInput input;

    public BinaryDecoder(DataInput dataInput) {
        Intrinsics.checkNotNullParameter(dataInput, "input");
        this.input = dataInput;
    }

    @Override // apptentive.com.android.serialization.Decoder
    public boolean decodeBoolean() {
        return this.input.readByte() != 0;
    }

    @Override // apptentive.com.android.serialization.Decoder
    public byte decodeByte() {
        return this.input.readByte();
    }

    @Override // apptentive.com.android.serialization.Decoder
    public short decodeShort() {
        return this.input.readShort();
    }

    @Override // apptentive.com.android.serialization.Decoder
    public int decodeInt() {
        return this.input.readInt();
    }

    @Override // apptentive.com.android.serialization.Decoder
    public long decodeLong() {
        return this.input.readLong();
    }

    @Override // apptentive.com.android.serialization.Decoder
    public float decodeFloat() {
        return this.input.readFloat();
    }

    @Override // apptentive.com.android.serialization.Decoder
    public double decodeDouble() {
        return this.input.readDouble();
    }

    @Override // apptentive.com.android.serialization.Decoder
    public char decodeChar() {
        return this.input.readChar();
    }

    @Override // apptentive.com.android.serialization.Decoder
    public String decodeString() throws IOException {
        String utf = this.input.readUTF();
        Intrinsics.checkNotNullExpressionValue(utf, "input.readUTF()");
        return utf;
    }
}
