package p157lb;

import kotlinx.serialization.SerializationException;
import p104hb.b;
import p130jb.f;
import p143kb.c;
import p143kb.d;
import p143kb.e;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B%\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00028\u00022\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001H$¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00028\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0018\u0010\t\u001a\u00028\u0000*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0018\u0010\n\u001a\u00028\u0001*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001c\u0082\u0001\u0002\u001e\u001f¨\u0006 "}, d2 = {"Llb/Z;", "K", "V", "R", "Lhb/b;", "keySerializer", "valueSerializer", "<init>", "(Lhb/b;Lhb/b;)V", "key", "value", "f", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lkb/f;", "encoder", "Lza/G;", "serialize", "(Lkb/f;Ljava/lang/Object;)V", "Lkb/e;", "decoder", "deserialize", "(Lkb/e;)Ljava/lang/Object;", "a", "Lhb/b;", "c", "()Lhb/b;", "b", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "d", "Llb/j0;", "Llb/x0;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Z<K, V, R> implements b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b<K> keySerializer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b<V> valueSerializer;

    public /* synthetic */ Z(b bVar, b bVar2, C4440k c4440k) {
        this(bVar, bVar2);
    }

    protected abstract K b(R r10);

    protected final b<K> c() {
        return this.keySerializer;
    }

    protected abstract V d(R r10);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p104hb.a
    public R deserialize(e decoder) {
        R r10;
        C4448t.f(decoder, "decoder");
        f descriptor = getDescriptor();
        c cVarA = decoder.a(descriptor);
        if (cVarA.q()) {
            r10 = (R) f(c.t(cVarA, getDescriptor(), 0, c(), null, 8, null), c.t(cVarA, getDescriptor(), 1, e(), null, 8, null));
        } else {
            Object objT = c1.f47567a;
            Object objT2 = c1.f47567a;
            while (true) {
                int iU = cVarA.u(getDescriptor());
                if (iU == -1) {
                    if (objT == c1.f47567a) {
                        throw new SerializationException("Element 'key' is missing");
                    }
                    if (objT2 == c1.f47567a) {
                        throw new SerializationException("Element 'value' is missing");
                    }
                    r10 = (R) f(objT, objT2);
                    break;
                }
                if (iU == 0) {
                    objT = c.t(cVarA, getDescriptor(), 0, c(), null, 8, null);
                } else {
                    if (iU != 1) {
                        throw new SerializationException("Invalid index: " + iU);
                    }
                    objT2 = c.t(cVarA, getDescriptor(), 1, e(), null, 8, null);
                }
            }
        }
        cVarA.d(descriptor);
        return r10;
    }

    protected final b<V> e() {
        return this.valueSerializer;
    }

    protected abstract R f(K key, V value);

    @Override // p104hb.j
    public void serialize(p143kb.f encoder, R value) {
        C4448t.f(encoder, "encoder");
        d dVarA = encoder.a(getDescriptor());
        dVarA.w(getDescriptor(), 0, this.keySerializer, b(value));
        dVarA.w(getDescriptor(), 1, this.valueSerializer, d(value));
        dVarA.d(getDescriptor());
    }

    private Z(b<K> bVar, b<V> bVar2) {
        this.keySerializer = bVar;
        this.valueSerializer = bVar2;
    }
}
