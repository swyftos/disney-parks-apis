package p143kb;

import kotlinx.serialization.SerializationException;
import p130jb.f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;

/* JADX INFO: compiled from: AbstractDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010-J5\u00102\u001a\u00028\u0000\"\n\b\u0000\u0010.*\u0004\u0018\u00010\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\n\b\u0002\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00022\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b7\u00108J\u001d\u0010:\u001a\u00020\b2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\u00122\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\u00152\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b@\u0010AJ\u001d\u0010B\u001a\u00020\u00182\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bB\u0010CJ\u001d\u0010D\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bF\u0010GJ\u001d\u0010H\u001a\u00020!2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bH\u0010IJ\u001d\u0010J\u001a\u00020$2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015H\u0016¢\u0006\u0004\bL\u0010MJ=\u0010N\u001a\u00028\u0000\"\u0004\b\u0000\u0010.2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\bN\u0010OJC\u0010P\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010.*\u00020\u00052\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u00152\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bP\u0010O¨\u0006Q"}, d2 = {"Lkb/a;", "Lkb/e;", "Lkb/c;", "<init>", "()V", "", "K", "()Ljava/lang/Object;", "", "G", "()Z", "", "o", "()Ljava/lang/Void;", "B", "", "H", "()B", "", "v", "()S", "", "m", "()I", "", "p", "()J", "", "w", "()F", "", "y", "()D", "", "C", "()C", "", "E", "()Ljava/lang/String;", "Ljb/f;", "enumDescriptor", "f", "(Ljb/f;)I", "descriptor", "A", "(Ljb/f;)Lkb/e;", "T", "Lhb/a;", "deserializer", "previousValue", "J", "(Lhb/a;Ljava/lang/Object;)Ljava/lang/Object;", "a", "(Ljb/f;)Lkb/c;", "Lza/G;", "d", "(Ljb/f;)V", "index", "k", "(Ljb/f;I)Z", "e", "(Ljb/f;I)B", "F", "(Ljb/f;I)S", "I", "(Ljb/f;I)I", "i", "(Ljb/f;I)J", "n", "(Ljb/f;I)F", "z", "(Ljb/f;I)D", "j", "(Ljb/f;I)C", "x", "(Ljb/f;I)Ljava/lang/String;", "g", "(Ljb/f;I)Lkb/e;", "D", "(Ljb/f;ILhb/a;Ljava/lang/Object;)Ljava/lang/Object;", "s", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a implements e, c {
    @Override // p143kb.e
    public e A(f descriptor) {
        C4448t.f(descriptor, "descriptor");
        return this;
    }

    @Override // p143kb.e
    public boolean B() {
        Object objK = K();
        C4448t.d(objK, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objK).booleanValue();
    }

    @Override // p143kb.e
    public char C() {
        Object objK = K();
        C4448t.d(objK, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objK).charValue();
    }

    @Override // p143kb.c
    public <T> T D(f descriptor, int index, p104hb.a<? extends T> deserializer, T previousValue) {
        C4448t.f(descriptor, "descriptor");
        C4448t.f(deserializer, "deserializer");
        return (T) J(deserializer, previousValue);
    }

    @Override // p143kb.e
    public String E() {
        Object objK = K();
        C4448t.d(objK, "null cannot be cast to non-null type kotlin.String");
        return (String) objK;
    }

    @Override // p143kb.c
    public final short F(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return v();
    }

    @Override // p143kb.e
    public boolean G() {
        return true;
    }

    @Override // p143kb.e
    public abstract byte H();

    @Override // p143kb.c
    public final int I(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return m();
    }

    public <T> T J(p104hb.a<? extends T> deserializer, T previousValue) {
        C4448t.f(deserializer, "deserializer");
        return (T) r(deserializer);
    }

    public Object K() {
        throw new SerializationException(O.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // p143kb.e
    public c a(f descriptor) {
        C4448t.f(descriptor, "descriptor");
        return this;
    }

    @Override // p143kb.c
    public void d(f descriptor) {
        C4448t.f(descriptor, "descriptor");
    }

    @Override // p143kb.c
    public final byte e(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return H();
    }

    @Override // p143kb.e
    public int f(f enumDescriptor) {
        C4448t.f(enumDescriptor, "enumDescriptor");
        Object objK = K();
        C4448t.d(objK, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objK).intValue();
    }

    @Override // p143kb.c
    public e g(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return A(descriptor.g(index));
    }

    @Override // p143kb.c
    public final long i(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return p();
    }

    @Override // p143kb.c
    public final char j(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return C();
    }

    @Override // p143kb.c
    public final boolean k(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return B();
    }

    @Override // p143kb.e
    public abstract int m();

    @Override // p143kb.c
    public final float n(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return w();
    }

    @Override // p143kb.e
    public Void o() {
        return null;
    }

    @Override // p143kb.e
    public abstract long p();

    @Override // p143kb.c
    public final <T> T s(f descriptor, int index, p104hb.a<? extends T> deserializer, T previousValue) {
        C4448t.f(descriptor, "descriptor");
        C4448t.f(deserializer, "deserializer");
        return (deserializer.getDescriptor().b() || G()) ? (T) J(deserializer, previousValue) : (T) o();
    }

    @Override // p143kb.e
    public abstract short v();

    @Override // p143kb.e
    public float w() {
        Object objK = K();
        C4448t.d(objK, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objK).floatValue();
    }

    @Override // p143kb.c
    public final String x(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return E();
    }

    @Override // p143kb.e
    public double y() {
        Object objK = K();
        C4448t.d(objK, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objK).doubleValue();
    }

    @Override // p143kb.c
    public final double z(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return y();
    }
}
