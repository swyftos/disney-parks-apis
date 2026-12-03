package p035lb;

import kotlinx.serialization.SerializationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.f;
import p031kb.c;
import p031kb.d;
import p031kb.e;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B%\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00028\u00022\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001H$¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00028\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0018\u0010\t\u001a\u00028\u0000*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0018\u0010\n\u001a\u00028\u0001*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001c\u0082\u0001\u0002\u001e\u001f¨\u0006 "}, d2 = {"Llb/Z;", "K", "V", "R", "Lhb/b;", "keySerializer", "valueSerializer", "<init>", "(Lhb/b;Lhb/b;)V", "key", "value", "f", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lkb/f;", "encoder", "Lza/G;", "serialize", "(Lkb/f;Ljava/lang/Object;)V", "Lkb/e;", "decoder", "deserialize", "(Lkb/e;)Ljava/lang/Object;", "a", "Lhb/b;", "c", "()Lhb/b;", "b", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "d", "Llb/j0;", "Llb/x0;", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class Z<K, V, R> implements b<R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final b<K> keySerializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final b<V> valueSerializer;

    public /* synthetic */ Z(b bVar, b bVar2, C1338k c1338k) {
        this(bVar, bVar2);
    }

    protected abstract K b(R r);

    protected final b<K> c() {
        return this.keySerializer;
    }

    protected abstract V d(R r);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p022hb.a
    public R deserialize(e decoder) {
        R r;
        C1346t.f(decoder, "decoder");
        f descriptor = getDescriptor();
        c cVarA = decoder.a(descriptor);
        if (cVarA.q()) {
            r = (R) f(c.t(cVarA, getDescriptor(), 0, c(), null, 8, null), c.t(cVarA, getDescriptor(), 1, e(), null, 8, null));
        } else {
            Object objT = c1.a;
            Object objT2 = c1.a;
            while (true) {
                int iU = cVarA.u(getDescriptor());
                if (iU == -1) {
                    if (objT == c1.a) {
                        throw new SerializationException("Element 'key' is missing");
                    }
                    if (objT2 == c1.a) {
                        throw new SerializationException("Element 'value' is missing");
                    }
                    r = (R) f(objT, objT2);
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
        return r;
    }

    protected final b<V> e() {
        return this.valueSerializer;
    }

    protected abstract R f(K key, V value);

    @Override // p022hb.j
    public void serialize(p031kb.f encoder, R value) {
        C1346t.f(encoder, "encoder");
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
