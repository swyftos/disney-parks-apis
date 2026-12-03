package p035lb;

import java.util.ArrayList;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.f;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: lb.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012*\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00050\u0002B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\f*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u00020\u0014*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u0010\u0013\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0018\u001a\u00020\u0014*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Llb/f;", "E", "Llb/x;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Lhb/b;", "element", "<init>", "(Lhb/b;)V", "r", "()Ljava/util/ArrayList;", "", "s", "(Ljava/util/ArrayList;)I", "w", "(Ljava/util/ArrayList;)Ljava/util/List;", "v", "(Ljava/util/List;)Ljava/util/ArrayList;", "size", "Lza/G;", "t", "(Ljava/util/ArrayList;I)V", "index", "u", "(Ljava/util/ArrayList;ILjava/lang/Object;)V", "Ljb/f;", "b", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1373f<E> extends AbstractC1408x<E, List<? extends E>, ArrayList<E>> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final f descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1373f(b<E> element) {
        super(element);
        C1346t.f(element, "element");
        this.descriptor = new C1371e(element.getDescriptor());
    }

    @Override // p035lb.AbstractC1406w, p022hb.b, p022hb.j, p022hb.a
    public f getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ArrayList<E> b() {
        return new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public int c(ArrayList<E> arrayList) {
        C1346t.f(arrayList, "<this>");
        return arrayList.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void d(ArrayList<E> arrayList, int i) {
        C1346t.f(arrayList, "<this>");
        arrayList.ensureCapacity(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1406w
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void o(ArrayList<E> arrayList, int i, E e) {
        C1346t.f(arrayList, "<this>");
        arrayList.add(i, e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public ArrayList<E> l(List<? extends E> list) {
        C1346t.f(list, "<this>");
        ArrayList<E> arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList<>(list) : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public List<E> m(ArrayList<E> arrayList) {
        C1346t.f(arrayList, "<this>");
        return arrayList;
    }
}
