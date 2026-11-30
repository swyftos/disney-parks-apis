package db;

import java.io.DataInput;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Ldb/b;", "Ldb/d;", "Ljava/io/DataInput;", "input", "<init>", "(Ljava/io/DataInput;)V", "", "decodeBoolean", "()Z", "", "decodeByte", "()B", "", "decodeShort", "()S", "", "decodeInt", "()I", "", "decodeLong", "()J", "", "decodeFloat", "()F", "", "decodeDouble", "()D", "", "decodeChar", "()C", "", "decodeString", "()Ljava/lang/String;", "a", "Ljava/io/DataInput;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final DataInput input;

    public b(@NotNull DataInput dataInput) {
        Intrinsics.checkNotNullParameter(dataInput, "input");
        this.input = dataInput;
    }

    @Override // db.d
    public boolean decodeBoolean() {
        return this.input.readByte() != 0;
    }

    @Override // db.d
    public byte decodeByte() {
        return this.input.readByte();
    }

    @Override // db.d
    public char decodeChar() {
        return this.input.readChar();
    }

    @Override // db.d
    public double decodeDouble() {
        return this.input.readDouble();
    }

    @Override // db.d
    public float decodeFloat() {
        return this.input.readFloat();
    }

    @Override // db.d
    public int decodeInt() {
        return this.input.readInt();
    }

    @Override // db.d
    public long decodeLong() {
        return this.input.readLong();
    }

    @Override // db.d
    public short decodeShort() {
        return this.input.readShort();
    }

    @Override // db.d
    @NotNull
    public String decodeString() throws IOException {
        String utf = this.input.readUTF();
        Intrinsics.checkNotNullExpressionValue(utf, "input.readUTF()");
        return utf;
    }
}
