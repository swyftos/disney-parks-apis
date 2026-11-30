package db;

import java.io.DataOutput;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Ldb/c;", "Ldb/f;", "Ljava/io/DataOutput;", "output", "<init>", "(Ljava/io/DataOutput;)V", "", "value", "", "encodeBoolean", "(Z)V", "", "encodeByte", "(B)V", "", "encodeShort", "(S)V", "", "encodeInt", "(I)V", "", "encodeLong", "(J)V", "", "encodeFloat", "(F)V", "", "encodeDouble", "(D)V", "", "encodeChar", "(C)V", "", "encodeString", "(Ljava/lang/String;)V", "a", "Ljava/io/DataOutput;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final DataOutput output;

    public c(@NotNull DataOutput dataOutput) {
        Intrinsics.checkNotNullParameter(dataOutput, "output");
        this.output = dataOutput;
    }

    @Override // db.f
    public void encodeBoolean(boolean value) throws IOException {
        this.output.writeByte(value ? 1 : 0);
    }

    @Override // db.f
    public void encodeByte(byte value) throws IOException {
        this.output.writeByte(value);
    }

    @Override // db.f
    public void encodeChar(char value) throws IOException {
        this.output.writeChar(value);
    }

    @Override // db.f
    public void encodeDouble(double value) throws IOException {
        this.output.writeDouble(value);
    }

    @Override // db.f
    public void encodeFloat(float value) throws IOException {
        this.output.writeFloat(value);
    }

    @Override // db.f
    public void encodeInt(int value) throws IOException {
        this.output.writeInt(value);
    }

    @Override // db.f
    public void encodeLong(long value) throws IOException {
        this.output.writeLong(value);
    }

    @Override // db.f
    public void encodeShort(short value) throws IOException {
        this.output.writeShort(value);
    }

    @Override // db.f
    public void encodeString(@NotNull String value) throws IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        this.output.writeUTF(value);
    }
}
