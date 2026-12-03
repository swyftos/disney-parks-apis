package p035lb;

import java.util.Iterator;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.f;
import p031kb.c;
import p031kb.d;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: lb.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004B\u0017\b\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f*\u00028\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H$¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u00022\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00028\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\u0082\u0001\u0003%&'¨\u0006("}, d2 = {"Llb/w;", "Element", "Collection", "Builder", "Llb/a;", "Lhb/b;", "elementSerializer", "<init>", "(Lhb/b;)V", "", "index", "element", "Lza/G;", "o", "(Ljava/lang/Object;ILjava/lang/Object;)V", "Lkb/f;", "encoder", "value", "serialize", "(Lkb/f;Ljava/lang/Object;)V", "Lkb/c;", "decoder", "builder", "startIndex", "size", "h", "(Lkb/c;Ljava/lang/Object;II)V", "", "checkIndex", "i", "(Lkb/c;ILjava/lang/Object;Z)V", "a", "Lhb/b;", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "Llb/x;", "Llb/M0;", "Llb/P0;", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC1406w<Element, Collection, Builder> extends AbstractC1363a<Element, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final b<Element> elementSerializer;

    public /* synthetic */ AbstractC1406w(b bVar, C1338k c1338k) {
        this(bVar);
    }

    @Override // p022hb.b, p022hb.j, p022hb.a
    public abstract f getDescriptor();

    @Override // p035lb.AbstractC1363a
    protected final void h(c decoder, Builder builder, int startIndex, int size) {
        C1346t.f(decoder, "decoder");
        if (size < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i = 0; i < size; i++) {
            i(decoder, startIndex + i, builder, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p035lb.AbstractC1363a
    protected void i(c decoder, int index, Builder builder, boolean checkIndex) {
        C1346t.f(decoder, "decoder");
        o(builder, index, c.t(decoder, getDescriptor(), index, this.elementSerializer, null, 8, null));
    }

    protected abstract void o(Builder builder, int i, Element element);

    @Override // p022hb.j
    public void serialize(p031kb.f encoder, Collection value) {
        C1346t.f(encoder, "encoder");
        int iF = f(value);
        f descriptor = getDescriptor();
        d dVarF = encoder.f(descriptor, iF);
        Iterator<Element> itE = e(value);
        for (int i = 0; i < iF; i++) {
            dVarF.w(getDescriptor(), i, this.elementSerializer, itE.next());
        }
        dVarF.d(descriptor);
    }

    private AbstractC1406w(b<Element> bVar) {
        super(null);
        this.elementSerializer = bVar;
    }
}
