package p157lb;

import Ka.a;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p104hb.b;
import p130jb.f;
import p130jb.m;
import p130jb.n;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.k;
import p337za.l;
import p337za.o;

/* JADX INFO: compiled from: PluginGeneratedSerialDescriptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010(R\u001a\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010.\u001a\u0004\b/\u0010&R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0003018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00102R\"\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001a\u0018\u000104018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00105R\u001e\u00108\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010:R\"\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010<R%\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030>018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR!\u0010G\u001a\b\u0012\u0004\u0012\u00020\u0001018@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\bE\u0010FR\u001b\u0010J\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010@\u001a\u0004\bI\u0010&R\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00030R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010S¨\u0006U"}, d2 = {"Llb/H0;", "Ljb/f;", "Llb/n;", "", "serialName", "Llb/M;", "generatedSerializer", "", "elementsCount", "<init>", "(Ljava/lang/String;Llb/M;I)V", "", "q", "()Ljava/util/Map;", "name", "", "isOptional", "Lza/G;", "o", "(Ljava/lang/String;Z)V", "index", "g", "(I)Ljb/f;", "i", "(I)Z", "", "", "f", "(I)Ljava/util/List;", "e", "(I)Ljava/lang/String;", "c", "(Ljava/lang/String;)I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "h", "b", "Llb/M;", "I", "d", "added", "", "[Ljava/lang/String;", "names", "", "[Ljava/util/List;", "propertiesAnnotations", "Ljava/util/List;", "classAnnotations", "", "[Z", "elementsOptionality", "Ljava/util/Map;", "indices", "Lhb/b;", "j", "Lza/k;", "s", "()[Lhb/b;", "childSerializers", "k", "t", "()[Ljb/f;", "typeParameterDescriptors", "l", "u", "_hashCode", "Ljb/m;", "getKind", "()Ljb/m;", "kind", "getAnnotations", "()Ljava/util/List;", "annotations", "", "()Ljava/util/Set;", "serialNames", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class H0 implements f, InterfaceC4481n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String serialName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final M<?> generatedSerializer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int elementsCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int added;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String[] names;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<Annotation>[] propertiesAnnotations;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<Annotation> classAnnotations;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean[] elementsOptionality;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Map<String, Integer> indices;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final k childSerializers;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final k typeParameterDescriptors;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final k _hashCode;

    public H0(String serialName, M<?> m10, int i10) {
        C4448t.f(serialName, "serialName");
        this.serialName = serialName;
        this.generatedSerializer = m10;
        this.elementsCount = i10;
        this.added = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.names = strArr;
        int i12 = this.elementsCount;
        this.propertiesAnnotations = new List[i12];
        this.elementsOptionality = new boolean[i12];
        this.indices = M.h();
        o oVar = o.PUBLICATION;
        this.childSerializers = l.b(oVar, new a() { // from class: lb.E0
            @Override // Ka.a
            public final Object invoke() {
                return H0.r(this.f47493a);
            }
        });
        this.typeParameterDescriptors = l.b(oVar, new a() { // from class: lb.F0
            @Override // Ka.a
            public final Object invoke() {
                return H0.w(this.f47497a);
            }
        });
        this._hashCode = l.b(oVar, new a() { // from class: lb.G0
            @Override // Ka.a
            public final Object invoke() {
                return Integer.valueOf(H0.n(this.f47500a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(H0 h10) {
        return I0.a(h10, h10.t());
    }

    public static /* synthetic */ void p(H0 h10, String str, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        h10.o(str, z10);
    }

    private final Map<String, Integer> q() {
        HashMap map = new HashMap();
        int length = this.names.length;
        for (int i10 = 0; i10 < length; i10++) {
            map.put(this.names[i10], Integer.valueOf(i10));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b[] r(H0 h10) {
        b<?>[] bVarArrChildSerializers;
        M<?> m10 = h10.generatedSerializer;
        return (m10 == null || (bVarArrChildSerializers = m10.childSerializers()) == null) ? J0.f47520a : bVarArrChildSerializers;
    }

    private final b<?>[] s() {
        return (b[]) this.childSerializers.getValue();
    }

    private final int u() {
        return ((Number) this._hashCode.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence v(H0 h10, int i10) {
        return h10.e(i10) + ": " + h10.g(i10).getSerialName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f[] w(H0 h10) {
        ArrayList arrayList;
        b<?>[] bVarArrA;
        M<?> m10 = h10.generatedSerializer;
        if (m10 == null || (bVarArrA = m10.a()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(bVarArrA.length);
            for (b<?> bVar : bVarArrA) {
                arrayList.add(bVar.getDescriptor());
            }
        }
        return B0.b(arrayList);
    }

    @Override // p157lb.InterfaceC4481n
    public Set<String> a() {
        return this.indices.keySet();
    }

    @Override // p130jb.f
    public int c(String name) {
        C4448t.f(name, "name");
        Integer num = this.indices.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p130jb.f
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getElementsCount() {
        return this.elementsCount;
    }

    @Override // p130jb.f
    public String e(int index) {
        return this.names[index];
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof H0)) {
            return false;
        }
        f fVar = (f) other;
        if (!C4448t.a(getSerialName(), fVar.getSerialName()) || !Arrays.equals(t(), ((H0) other).t()) || getElementsCount() != fVar.getElementsCount()) {
            return false;
        }
        int elementsCount = getElementsCount();
        for (int i10 = 0; i10 < elementsCount; i10++) {
            if (!C4448t.a(g(i10).getSerialName(), fVar.g(i10).getSerialName()) || !C4448t.a(g(i10).getKind(), fVar.g(i10).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // p130jb.f
    public List<Annotation> f(int index) {
        List<Annotation> list = this.propertiesAnnotations[index];
        return list == null ? C4423q.k() : list;
    }

    @Override // p130jb.f
    public f g(int index) {
        return s()[index].getDescriptor();
    }

    @Override // p130jb.f
    public List<Annotation> getAnnotations() {
        List<Annotation> list = this.classAnnotations;
        return list == null ? C4423q.k() : list;
    }

    @Override // p130jb.f
    public m getKind() {
        return n.a.f37703a;
    }

    @Override // p130jb.f
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getSerialName() {
        return this.serialName;
    }

    public int hashCode() {
        return u();
    }

    @Override // p130jb.f
    public boolean i(int index) {
        return this.elementsOptionality[index];
    }

    public final void o(String name, boolean isOptional) {
        C4448t.f(name, "name");
        String[] strArr = this.names;
        int i10 = this.added + 1;
        this.added = i10;
        strArr[i10] = name;
        this.elementsOptionality[i10] = isOptional;
        this.propertiesAnnotations[i10] = null;
        if (i10 == this.elementsCount - 1) {
            this.indices = q();
        }
    }

    public final f[] t() {
        return (f[]) this.typeParameterDescriptors.getValue();
    }

    public String toString() {
        return C4423q.v0(Pa.f.k(0, this.elementsCount), ", ", getSerialName() + '(', ")", 0, null, new Ka.l() { // from class: lb.D0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H0.v(this.f47486a, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    public /* synthetic */ H0(String str, M m10, int i10, int i11, C4440k c4440k) {
        this(str, (i11 & 2) != 0 ? null : m10, i10);
    }
}
