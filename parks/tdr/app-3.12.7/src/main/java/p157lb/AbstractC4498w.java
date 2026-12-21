package p157lb;

import java.util.Iterator;
import p104hb.b;
import p130jb.f;
import p143kb.c;
import p143kb.d;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: lb.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004B\u0017\b\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f*\u00028\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H$¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u00022\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00028\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\u0082\u0001\u0003%&'¨\u0006("}, d2 = {"Llb/w;", "Element", "Collection", "Builder", "Llb/a;", "Lhb/b;", "elementSerializer", "<init>", "(Lhb/b;)V", "", "index", "element", "Lza/G;", "o", "(Ljava/lang/Object;ILjava/lang/Object;)V", "Lkb/f;", "encoder", "value", "serialize", "(Lkb/f;Ljava/lang/Object;)V", "Lkb/c;", "decoder", "builder", "startIndex", "size", "h", "(Lkb/c;Ljava/lang/Object;II)V", "", "checkIndex", "i", "(Lkb/c;ILjava/lang/Object;Z)V", "a", "Lhb/b;", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "Llb/x;", "Llb/M0;", "Llb/P0;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC4498w<Element, Collection, Builder> extends AbstractC4455a<Element, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b<Element> elementSerializer;

    public /* synthetic */ AbstractC4498w(b bVar, C4440k c4440k) {
        this(bVar);
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public abstract f getDescriptor();

    @Override // p157lb.AbstractC4455a
    protected final void h(c decoder, Builder builder, int startIndex, int size) {
        C4448t.f(decoder, "decoder");
        if (size < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i10 = 0; i10 < size; i10++) {
            i(decoder, startIndex + i10, builder, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p157lb.AbstractC4455a
    protected void i(c decoder, int index, Builder builder, boolean checkIndex) {
        C4448t.f(decoder, "decoder");
        o(builder, index, c.t(decoder, getDescriptor(), index, this.elementSerializer, null, 8, null));
    }

    protected abstract void o(Builder builder, int i10, Element element);

    @Override // p104hb.j
    public void serialize(p143kb.f encoder, Collection value) {
        C4448t.f(encoder, "encoder");
        int iF = f(value);
        f descriptor = getDescriptor();
        d dVarF = encoder.f(descriptor, iF);
        Iterator<Element> itE = e(value);
        for (int i10 = 0; i10 < iF; i10++) {
            dVarF.w(getDescriptor(), i10, this.elementSerializer, itE.next());
        }
        dVarF.d(descriptor);
    }

    private AbstractC4498w(b<Element> bVar) {
        super(null);
        this.elementSerializer = bVar;
    }
}
