package p035lb;

import java.util.Iterator;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.e;
import p028jb.f;
import p031kb.c;
import p031kb.d;
import p032kotlin.Metadata;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: lb.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0014\b\u0003\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006B%\b\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0001\u0002*+¨\u0006,"}, d2 = {"Llb/l0;", "Key", "Value", "Collection", "", "Builder", "Llb/a;", "", "Lhb/b;", "keySerializer", "valueSerializer", "<init>", "(Lhb/b;Lhb/b;)V", "Lkb/c;", "decoder", "builder", "", "startIndex", "size", "Lza/G;", "p", "(Lkb/c;Ljava/util/Map;II)V", "index", "", "checkIndex", "q", "(Lkb/c;ILjava/util/Map;Z)V", "Lkb/f;", "encoder", "value", "serialize", "(Lkb/f;Ljava/lang/Object;)V", "a", "Lhb/b;", "n", "()Lhb/b;", "b", "o", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "Llb/O;", "Llb/b0;", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC1386l0<Key, Value, Collection, Builder extends Map<Key, Value>> extends AbstractC1363a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final b<Key> keySerializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final b<Value> valueSerializer;

    public /* synthetic */ AbstractC1386l0(b bVar, b bVar2, C1338k c1338k) {
        this(bVar, bVar2);
    }

    @Override // p022hb.b, p022hb.j, p022hb.a
    public abstract f getDescriptor();

    public final b<Key> n() {
        return this.keySerializer;
    }

    public final b<Value> o() {
        return this.valueSerializer;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void h(c decoder, Builder builder, int startIndex, int size) {
        C1346t.f(decoder, "decoder");
        C1346t.f(builder, "builder");
        if (size < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        Pa.c cVarJ = Pa.f.j(Pa.f.k(0, size * 2), 2);
        int first = cVarJ.getFirst();
        int last = cVarJ.getLast();
        int step = cVarJ.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            i(decoder, startIndex + first, builder, false);
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void i(c decoder, int index, Builder builder, boolean checkIndex) {
        int iU;
        C1346t.f(decoder, "decoder");
        C1346t.f(builder, "builder");
        Object objT = c.t(decoder, getDescriptor(), index, this.keySerializer, null, 8, null);
        if (checkIndex) {
            iU = decoder.u(getDescriptor());
            if (iU != index + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + index + ", returned index for value: " + iU).toString());
            }
        } else {
            iU = index + 1;
        }
        int i = iU;
        builder.put(objT, (!builder.containsKey(objT) || (this.valueSerializer.getDescriptor().getKind() instanceof e)) ? c.t(decoder, getDescriptor(), i, this.valueSerializer, null, 8, null) : decoder.D(getDescriptor(), i, this.valueSerializer, M.i(builder, objT)));
    }

    @Override // p022hb.j
    public void serialize(p031kb.f encoder, Collection value) {
        C1346t.f(encoder, "encoder");
        int iF = f(value);
        f descriptor = getDescriptor();
        d dVarF = encoder.f(descriptor, iF);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itE = e(value);
        int i = 0;
        while (itE.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itE.next();
            Key key = next.getKey();
            Value value2 = next.getValue();
            int i2 = i + 1;
            dVarF.w(getDescriptor(), i, n(), key);
            i += 2;
            dVarF.w(getDescriptor(), i2, o(), value2);
        }
        dVarF.d(descriptor);
    }

    private AbstractC1386l0(b<Key> bVar, b<Value> bVar2) {
        super(null);
        this.keySerializer = bVar;
        this.valueSerializer = bVar2;
    }
}
