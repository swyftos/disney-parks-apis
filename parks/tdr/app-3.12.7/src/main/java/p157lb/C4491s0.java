package p157lb;

import p104hb.b;
import p130jb.f;
import p143kb.e;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: lb.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NullableSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Llb/s0;", "", "T", "Lhb/b;", "serializer", "<init>", "(Lhb/b;)V", "Lkb/f;", "encoder", "value", "Lza/G;", "serialize", "(Lkb/f;Ljava/lang/Object;)V", "Lkb/e;", "decoder", "deserialize", "(Lkb/e;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lhb/b;", "Ljb/f;", "b", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4491s0<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b<T> serializer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f descriptor;

    public C4491s0(b<T> serializer) {
        C4448t.f(serializer, "serializer");
        this.serializer = serializer;
        this.descriptor = new Q0(serializer.getDescriptor());
    }

    @Override // p104hb.a
    public T deserialize(e decoder) {
        C4448t.f(decoder, "decoder");
        return decoder.G() ? (T) decoder.r(this.serializer) : (T) decoder.o();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && C4491s0.class == other.getClass() && C4448t.a(this.serializer, ((C4491s0) other).serializer);
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public f getDescriptor() {
        return this.descriptor;
    }

    public int hashCode() {
        return this.serializer.hashCode();
    }

    @Override // p104hb.j
    public void serialize(p143kb.f encoder, T value) {
        C4448t.f(encoder, "encoder");
        if (value == null) {
            encoder.v();
        } else {
            encoder.C();
            encoder.z(this.serializer, value);
        }
    }
}
