package p157lb;

import p104hb.b;
import p130jb.a;
import p130jb.f;
import p130jb.l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.q;
import p337za.w;

/* JADX INFO: renamed from: lb.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B#\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ+\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\n\u001a\u00028\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u000b\u001a\u00028\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Llb/x0;", "K", "V", "Llb/Z;", "Lza/q;", "Lhb/b;", "keySerializer", "valueSerializer", "<init>", "(Lhb/b;Lhb/b;)V", "key", "value", "k", "(Ljava/lang/Object;Ljava/lang/Object;)Lza/q;", "Ljb/f;", "c", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "i", "(Lza/q;)Ljava/lang/Object;", "j", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4501x0<K, V> extends Z<K, V, q<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4501x0(final b<K> keySerializer, final b<V> valueSerializer) {
        super(keySerializer, valueSerializer, null);
        C4448t.f(keySerializer, "keySerializer");
        C4448t.f(valueSerializer, "valueSerializer");
        this.descriptor = l.c("kotlin.Pair", new f[0], new Ka.l() { // from class: lb.w0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C4501x0.h(keySerializer, valueSerializer, (a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h(b bVar, b bVar2, a buildClassSerialDescriptor) {
        C4448t.f(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        a.b(buildClassSerialDescriptor, "first", bVar.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "second", bVar2.getDescriptor(), null, false, 12, null);
        return G.f62060a;
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public f getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.Z
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public K b(q<? extends K, ? extends V> qVar) {
        C4448t.f(qVar, "<this>");
        return qVar.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.Z
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public V d(q<? extends K, ? extends V> qVar) {
        C4448t.f(qVar, "<this>");
        return qVar.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.Z
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public q<K, V> f(K key, V value) {
        return w.a(key, value);
    }
}
