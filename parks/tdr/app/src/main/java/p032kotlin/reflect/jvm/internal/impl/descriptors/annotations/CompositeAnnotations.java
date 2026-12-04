package p032kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import Ka.l;
import Ta.j;
import Ta.m;
import java.util.Iterator;
import java.util.List;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class CompositeAnnotations implements Annotations {
    private final List<Annotations> delegates;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeAnnotations(List<? extends Annotations> delegates) {
        C1346t.f(delegates, "delegates");
        this.delegates = delegates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnnotationDescriptor findAnnotation$lambda$2(FqName fqName, Annotations it) {
        C1346t.f(it, "it");
        return it.mo4findAnnotation(fqName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j iterator$lambda$4(Annotations it) {
        C1346t.f(it, "it");
        return C1321q.Y(it);
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: findAnnotation */
    public AnnotationDescriptor mo4findAnnotation(final FqName fqName) {
        C1346t.f(fqName, "fqName");
        return (AnnotationDescriptor) m.C(m.J(C1321q.Y(this.delegates), new l(fqName) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations$$Lambda$0
            private final FqName arg$0;

            {
                this.arg$0 = fqName;
            }

            @Override // Ka.l
            public Object invoke(Object obj) {
                return CompositeAnnotations.findAnnotation$lambda$2(this.arg$0, (Annotations) obj);
            }
        }));
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean hasAnnotation(FqName fqName) {
        C1346t.f(fqName, "fqName");
        Iterator it = C1321q.Y(this.delegates).iterator();
        while (it.hasNext()) {
            if (((Annotations) it.next()).hasAnnotation(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        List<Annotations> list = this.delegates;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((Annotations) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return m.D(C1321q.Y(this.delegates), new l() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations$$Lambda$1
            @Override // Ka.l
            public Object invoke(Object obj) {
                return CompositeAnnotations.iterator$lambda$4((Annotations) obj);
            }
        }).iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompositeAnnotations(Annotations... delegates) {
        this((List<? extends Annotations>) C1314j.l0(delegates));
        C1346t.f(delegates, "delegates");
    }
}
