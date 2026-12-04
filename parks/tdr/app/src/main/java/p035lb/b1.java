package p035lb;

import kotlinx.serialization.SerializationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.a;
import p028jb.f;
import p028jb.l;
import p031kb.c;
import p031kb.d;
import p031kb.e;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.v;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00050\u0004B1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u001a\u0010!\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Llb/b1;", "A", "B", "C", "Lhb/b;", "Lza/v;", "aSerializer", "bSerializer", "cSerializer", "<init>", "(Lhb/b;Lhb/b;Lhb/b;)V", "Lkb/c;", "composite", "c", "(Lkb/c;)Lza/v;", "d", "Lkb/f;", "encoder", "value", "Lza/G;", "g", "(Lkb/f;Lza/v;)V", "Lkb/e;", "decoder", "f", "(Lkb/e;)Lza/v;", "a", "Lhb/b;", "b", "Ljb/f;", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b1<A, B, C> implements b<v<? extends A, ? extends B, ? extends C>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final b<A> aSerializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final b<B> bSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final b<C> cSerializer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final f descriptor;

    public b1(b<A> aSerializer, b<B> bSerializer, b<C> cSerializer) {
        C1346t.f(aSerializer, "aSerializer");
        C1346t.f(bSerializer, "bSerializer");
        C1346t.f(cSerializer, "cSerializer");
        this.aSerializer = aSerializer;
        this.bSerializer = bSerializer;
        this.cSerializer = cSerializer;
        this.descriptor = l.c("kotlin.Triple", new f[0], new Ka.l() { // from class: lb.a1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b1.e(this.a, (a) obj);
            }
        });
    }

    private final v<A, B, C> c(c composite) {
        Object objT = c.t(composite, getDescriptor(), 0, this.aSerializer, null, 8, null);
        Object objT2 = c.t(composite, getDescriptor(), 1, this.bSerializer, null, 8, null);
        Object objT3 = c.t(composite, getDescriptor(), 2, this.cSerializer, null, 8, null);
        composite.d(getDescriptor());
        return new v<>(objT, objT2, objT3);
    }

    private final v<A, B, C> d(c composite) {
        Object objT = c1.a;
        Object objT2 = c1.a;
        Object objT3 = c1.a;
        while (true) {
            int iU = composite.u(getDescriptor());
            if (iU == -1) {
                composite.d(getDescriptor());
                if (objT == c1.a) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objT2 == c1.a) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objT3 != c1.a) {
                    return new v<>(objT, objT2, objT3);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iU == 0) {
                objT = c.t(composite, getDescriptor(), 0, this.aSerializer, null, 8, null);
            } else if (iU == 1) {
                objT2 = c.t(composite, getDescriptor(), 1, this.bSerializer, null, 8, null);
            } else {
                if (iU != 2) {
                    throw new SerializationException("Unexpected index " + iU);
                }
                objT3 = c.t(composite, getDescriptor(), 2, this.cSerializer, null, 8, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e(b1 b1Var, a buildClassSerialDescriptor) {
        C1346t.f(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        a.b(buildClassSerialDescriptor, "first", b1Var.aSerializer.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "second", b1Var.bSerializer.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "third", b1Var.cSerializer.getDescriptor(), null, false, 12, null);
        return G.a;
    }

    @Override // p022hb.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public v<A, B, C> deserialize(e decoder) {
        C1346t.f(decoder, "decoder");
        c cVarA = decoder.a(getDescriptor());
        return cVarA.q() ? c(cVarA) : d(cVarA);
    }

    @Override // p022hb.j
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void serialize(p031kb.f encoder, v<? extends A, ? extends B, ? extends C> value) {
        C1346t.f(encoder, "encoder");
        C1346t.f(value, "value");
        d dVarA = encoder.a(getDescriptor());
        dVarA.w(getDescriptor(), 0, this.aSerializer, value.f());
        dVarA.w(getDescriptor(), 1, this.bSerializer, value.g());
        dVarA.w(getDescriptor(), 2, this.cSerializer, value.h());
        dVarA.d(getDescriptor());
    }

    @Override // p022hb.b, p022hb.j, p022hb.a
    public f getDescriptor() {
        return this.descriptor;
    }
}
