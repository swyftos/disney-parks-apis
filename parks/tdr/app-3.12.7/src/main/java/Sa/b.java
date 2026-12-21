package Sa;

import Qa.e;
import Qa.q;
import Qa.r;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p144kotlin.reflect.jvm.internal.KTypeImpl;
import p144kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;

/* JADX INFO: compiled from: KTypesJvm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\"\"\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LQa/q;", "LQa/d;", "b", "(LQa/q;)LQa/d;", "getJvmErasure$annotations", "(LQa/q;)V", "jvmErasure", "LQa/e;", "a", "(LQa/e;)LQa/d;", "kotlin-reflection"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final Qa.d<?> a(e eVar) {
        Object obj;
        Qa.d<?> dVarB;
        C4448t.f(eVar, "<this>");
        if (eVar instanceof Qa.d) {
            return (Qa.d) eVar;
        }
        if (!(eVar instanceof r)) {
            throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + eVar);
        }
        List<q> upperBounds = ((r) eVar).getUpperBounds();
        Iterator<T> it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            q qVar = (q) next;
            C4448t.d(qVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            ClassifierDescriptor classifierDescriptorMo10getDeclarationDescriptor = ((KTypeImpl) qVar).getType().getConstructor().mo10getDeclarationDescriptor();
            ClassDescriptor classDescriptor = classifierDescriptorMo10getDeclarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo10getDeclarationDescriptor : null;
            if (classDescriptor != null && classDescriptor.getKind() != ClassKind.INTERFACE && classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        q qVar2 = (q) obj;
        if (qVar2 == null) {
            qVar2 = (q) C4423q.n0(upperBounds);
        }
        return (qVar2 == null || (dVarB = b(qVar2)) == null) ? O.b(Object.class) : dVarB;
    }

    public static final Qa.d<?> b(q qVar) {
        Qa.d<?> dVarA;
        C4448t.f(qVar, "<this>");
        e classifier = qVar.getClassifier();
        if (classifier != null && (dVarA = a(classifier)) != null) {
            return dVarA;
        }
        throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + qVar);
    }
}
