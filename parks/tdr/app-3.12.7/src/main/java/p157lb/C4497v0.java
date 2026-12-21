package p157lb;

import Ka.a;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlinx.serialization.SerializationException;
import p104hb.b;
import p130jb.f;
import p130jb.n;
import p143kb.c;
import p143kb.e;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.o;

/* JADX INFO: renamed from: lb.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObjectSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Llb/v0;", "", "T", "Lhb/b;", "", "serialName", "objectInstance", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lkb/f;", "encoder", "value", "Lza/G;", "serialize", "(Lkb/f;Ljava/lang/Object;)V", "Lkb/e;", "decoder", "deserialize", "(Lkb/e;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "", "", "b", "Ljava/util/List;", "_annotations", "Ljb/f;", "c", "Lza/k;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4497v0<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final T objectInstance;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends Annotation> _annotations;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k descriptor;

    public C4497v0(final String serialName, T objectInstance) {
        C4448t.f(serialName, "serialName");
        C4448t.f(objectInstance, "objectInstance");
        this.objectInstance = objectInstance;
        this._annotations = C4423q.k();
        this.descriptor = l.b(o.PUBLICATION, new a() { // from class: lb.t0
            @Override // Ka.a
            public final Object invoke() {
                return C4497v0.d(serialName, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f d(String str, final C4497v0 c4497v0) {
        return p130jb.l.d(str, n.d.f37706a, new f[0], new Ka.l() { // from class: lb.u0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C4497v0.e(this.f47646a, (p130jb.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e(C4497v0 c4497v0, p130jb.a buildSerialDescriptor) {
        C4448t.f(buildSerialDescriptor, "$this$buildSerialDescriptor");
        buildSerialDescriptor.h(c4497v0._annotations);
        return G.f62060a;
    }

    @Override // p104hb.a
    public T deserialize(e decoder) {
        int iU;
        C4448t.f(decoder, "decoder");
        f descriptor = getDescriptor();
        c cVarA = decoder.a(descriptor);
        if (cVarA.q() || (iU = cVarA.u(getDescriptor())) == -1) {
            G g10 = G.f62060a;
            cVarA.d(descriptor);
            return this.objectInstance;
        }
        throw new SerializationException("Unexpected index " + iU);
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public f getDescriptor() {
        return (f) this.descriptor.getValue();
    }

    @Override // p104hb.j
    public void serialize(p143kb.f encoder, T value) {
        C4448t.f(encoder, "encoder");
        C4448t.f(value, "value");
        encoder.a(getDescriptor()).d(getDescriptor());
    }
}
