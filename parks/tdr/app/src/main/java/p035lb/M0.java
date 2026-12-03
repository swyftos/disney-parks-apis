package p035lb;

import java.util.Iterator;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.f;
import p031kb.d;
import p031kb.e;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p035lb.K0;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u000e\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B\u0017\b\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\n*\u00028\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00028\u0001*\u00028\u0002H\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00028\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013*\u00028\u0001H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u0010*\u00028\u00022\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00028\u0002H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00028\u0001H$¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\nH$¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020#2\u0006\u0010$\u001a\u00028\u0001¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00028\u00012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*R\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Llb/M0;", "Element", "Array", "Llb/K0;", "Builder", "Llb/w;", "Lhb/b;", "primitiveSerializer", "<init>", "(Lhb/b;)V", "", "q", "(Llb/K0;)I", "u", "(Llb/K0;)Ljava/lang/Object;", "size", "Lza/G;", "r", "(Llb/K0;I)V", "", "e", "(Ljava/lang/Object;)Ljava/util/Iterator;", "index", "element", "t", "(Llb/K0;ILjava/lang/Object;)V", "p", "()Llb/K0;", "s", "()Ljava/lang/Object;", "Lkb/d;", "encoder", "content", "v", "(Lkb/d;Ljava/lang/Object;I)V", "Lkb/f;", "value", "serialize", "(Lkb/f;Ljava/lang/Object;)V", "Lkb/e;", "decoder", "deserialize", "(Lkb/e;)Ljava/lang/Object;", "Ljb/f;", "b", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class M0<Element, Array, Builder extends K0<Array>> extends AbstractC1406w<Element, Array, Builder> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final f descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(b<Element> primitiveSerializer) {
        super(primitiveSerializer, null);
        C1346t.f(primitiveSerializer, "primitiveSerializer");
        this.descriptor = new L0(primitiveSerializer.getDescriptor());
    }

    @Override // p035lb.AbstractC1363a, p022hb.a
    public final Array deserialize(e decoder) {
        C1346t.f(decoder, "decoder");
        return g(decoder, null);
    }

    @Override // p035lb.AbstractC1363a
    protected final Iterator<Element> e(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // p035lb.AbstractC1406w, p022hb.b, p022hb.j, p022hb.a
    public final f getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final Builder b() {
        return l(s());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final int c(Builder builder) {
        C1346t.f(builder, "<this>");
        return builder.getPosition();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final void d(Builder builder, int i) {
        C1346t.f(builder, "<this>");
        builder.b(i);
    }

    protected abstract Array s();

    @Override // p035lb.AbstractC1406w, p022hb.j
    public final void serialize(p031kb.f encoder, Array value) {
        C1346t.f(encoder, "encoder");
        int iF = f(value);
        f fVar = this.descriptor;
        d dVarF = encoder.f(fVar, iF);
        v(dVarF, value, iF);
        dVarF.d(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1406w
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void o(Builder builder, int i, Element element) {
        C1346t.f(builder, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final Array m(Builder builder) {
        C1346t.f(builder, "<this>");
        return (Array) builder.a();
    }

    protected abstract void v(d encoder, Array content, int size);
}
