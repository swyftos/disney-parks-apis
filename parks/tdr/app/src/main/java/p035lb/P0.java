package p035lb;

import Qa.d;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.f;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1330c;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0003*\u0004\u0018\u00018\u00002*\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00070\u0004B#\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u000e*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u00020\u001d*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00072\u0006\u0010\u001c\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010\"\u001a\u00020\u001d*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00072\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\"\u0010#R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Llb/P0;", "", "ElementKlass", "Element", "Llb/w;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "LQa/d;", "kClass", "Lhb/b;", "eSerializer", "<init>", "(LQa/d;Lhb/b;)V", "", "t", "([Ljava/lang/Object;)I", "", "s", "([Ljava/lang/Object;)Ljava/util/Iterator;", "p", "()Ljava/util/ArrayList;", "q", "(Ljava/util/ArrayList;)I", "w", "(Ljava/util/ArrayList;)[Ljava/lang/Object;", "v", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "size", "Lza/G;", "r", "(Ljava/util/ArrayList;I)V", "index", "element", "u", "(Ljava/util/ArrayList;ILjava/lang/Object;)V", "b", "LQa/d;", "Ljb/f;", "c", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class P0<ElementKlass, Element extends ElementKlass> extends AbstractC1406w<Element, Element[], ArrayList<Element>> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final d<ElementKlass> kClass;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final f descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(d<ElementKlass> kClass, b<Element> eSerializer) {
        super(eSerializer, null);
        C1346t.f(kClass, "kClass");
        C1346t.f(eSerializer, "eSerializer");
        this.kClass = kClass;
        this.descriptor = new C1369d(eSerializer.getDescriptor());
    }

    @Override // p035lb.AbstractC1406w, p022hb.b, p022hb.j, p022hb.a
    public f getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ArrayList<Element> b() {
        return new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public int c(ArrayList<Element> arrayList) {
        C1346t.f(arrayList, "<this>");
        return arrayList.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void d(ArrayList<Element> arrayList, int i) {
        C1346t.f(arrayList, "<this>");
        arrayList.ensureCapacity(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Iterator<Element> e(Element[] elementArr) {
        C1346t.f(elementArr, "<this>");
        return C1330c.a(elementArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public int f(Element[] elementArr) {
        C1346t.f(elementArr, "<this>");
        return elementArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1406w
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void o(ArrayList<Element> arrayList, int i, Element element) {
        C1346t.f(arrayList, "<this>");
        arrayList.add(i, element);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public ArrayList<Element> l(Element[] elementArr) {
        C1346t.f(elementArr, "<this>");
        return new ArrayList<>(C1314j.d(elementArr));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Element[] m(ArrayList<Element> arrayList) {
        C1346t.f(arrayList, "<this>");
        return (Element[]) A0.q(arrayList, this.kClass);
    }
}
