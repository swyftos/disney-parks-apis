package p144kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import Ka.l;
import Ta.j;
import Ta.m;
import java.util.Iterator;
import java.util.List;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class CompositeAnnotations implements Annotations {
    private final List<Annotations> delegates;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeAnnotations(List<? extends Annotations> delegates) {
        C4448t.f(delegates, "delegates");
        this.delegates = delegates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnnotationDescriptor findAnnotation$lambda$2(FqName fqName, Annotations it) {
        C4448t.f(it, "it");
        return it.mo5findAnnotation(fqName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j iterator$lambda$4(Annotations it) {
        C4448t.f(it, "it");
        return C4423q.Y(it);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: findAnnotation */
    public AnnotationDescriptor mo5findAnnotation(final FqName fqName) {
        C4448t.f(fqName, "fqName");
        return (AnnotationDescriptor) m.C(m.J(C4423q.Y(this.delegates), new l(fqName) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations$$Lambda$0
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

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean hasAnnotation(FqName fqName) {
        C4448t.f(fqName, "fqName");
        Iterator it = C4423q.Y(this.delegates).iterator();
        while (it.hasNext()) {
            if (((Annotations) it.next()).hasAnnotation(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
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
        return m.D(C4423q.Y(this.delegates), new l() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations$$Lambda$1
            @Override // Ka.l
            public Object invoke(Object obj) {
                return CompositeAnnotations.iterator$lambda$4((Annotations) obj);
            }
        }).iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompositeAnnotations(Annotations... delegates) {
        this((List<? extends Annotations>) C4416j.l0(delegates));
        C4448t.f(delegates, "delegates");
    }
}
