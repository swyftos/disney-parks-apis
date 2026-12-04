package p032kotlin.reflect.jvm.internal;

import Qa.c;
import Qa.d;
import Qa.e;
import Qa.f;
import Qa.g;
import Qa.i;
import Qa.j;
import Qa.k;
import Qa.n;
import Qa.o;
import Qa.p;
import Qa.q;
import Qa.r;
import Qa.s;
import Qa.t;
import Ra.a;
import java.util.Collections;
import java.util.List;
import p032kotlin.jvm.internal.AbstractC1333f;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.AbstractC1351y;
import p032kotlin.jvm.internal.B;
import p032kotlin.jvm.internal.C1343p;
import p032kotlin.jvm.internal.E;
import p032kotlin.jvm.internal.G;
import p032kotlin.jvm.internal.I;
import p032kotlin.jvm.internal.InterfaceC1335h;
import p032kotlin.jvm.internal.InterfaceC1342o;
import p032kotlin.jvm.internal.P;
import p032kotlin.jvm.internal.z;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class ReflectionFactoryImpl extends P {
    public static void clearCaches() {
        CachesKt.clearCaches();
        ModuleByClassLoaderKt.clearModuleByClassLoaderCache();
    }

    private static KDeclarationContainerImpl getOwner(AbstractC1333f abstractC1333f) {
        f owner = abstractC1333f.getOwner();
        return owner instanceof KDeclarationContainerImpl ? (KDeclarationContainerImpl) owner : EmptyContainerForLocal.INSTANCE;
    }

    @Override // p032kotlin.jvm.internal.P
    public d createKotlinClass(Class cls) {
        return new KClassImpl(cls);
    }

    @Override // p032kotlin.jvm.internal.P
    public g function(C1343p c1343p) {
        return new KFunctionImpl(getOwner(c1343p), c1343p.getName(), c1343p.getSignature(), c1343p.getBoundReceiver());
    }

    @Override // p032kotlin.jvm.internal.P
    public d getOrCreateKotlinClass(Class cls) {
        return CachesKt.getOrCreateKotlinClass(cls);
    }

    @Override // p032kotlin.jvm.internal.P
    public f getOrCreateKotlinPackage(Class cls, String str) {
        return CachesKt.getOrCreateKotlinPackage(cls);
    }

    @Override // p032kotlin.jvm.internal.P
    public q mutableCollectionType(q qVar) {
        return TypeOfImplKt.createMutableCollectionKType(qVar);
    }

    @Override // p032kotlin.jvm.internal.P
    public i mutableProperty0(AbstractC1351y abstractC1351y) {
        getOwner(abstractC1351y);
        throw null;
    }

    @Override // p032kotlin.jvm.internal.P
    public j mutableProperty1(z zVar) {
        return new KMutableProperty1Impl(getOwner(zVar), zVar.getName(), zVar.getSignature(), zVar.getBoundReceiver());
    }

    @Override // p032kotlin.jvm.internal.P
    public k mutableProperty2(B b) {
        getOwner(b);
        throw null;
    }

    @Override // p032kotlin.jvm.internal.P
    public q nothingType(q qVar) {
        return TypeOfImplKt.createNothingType(qVar);
    }

    @Override // p032kotlin.jvm.internal.P
    public q platformType(q qVar, q qVar2) {
        return TypeOfImplKt.createPlatformKType(qVar, qVar2);
    }

    @Override // p032kotlin.jvm.internal.P
    public n property0(E e) {
        return new KProperty0Impl(getOwner(e), e.getName(), e.getSignature(), e.getBoundReceiver());
    }

    @Override // p032kotlin.jvm.internal.P
    public o property1(G g) {
        return new KProperty1Impl(getOwner(g), g.getName(), g.getSignature(), g.getBoundReceiver());
    }

    @Override // p032kotlin.jvm.internal.P
    public p property2(I i) {
        getOwner(i);
        throw null;
    }

    @Override // p032kotlin.jvm.internal.P
    public String renderLambdaToString(AbstractC1348v abstractC1348v) {
        return renderLambdaToString((InterfaceC1342o) abstractC1348v);
    }

    @Override // p032kotlin.jvm.internal.P
    public q typeOf(e eVar, List<s> list, boolean z) {
        return eVar instanceof InterfaceC1335h ? CachesKt.getOrCreateKType(((InterfaceC1335h) eVar).getJClass(), list, z) : a.b(eVar, list, z, Collections.EMPTY_LIST);
    }

    @Override // p032kotlin.jvm.internal.P
    public r typeParameter(Object obj, String str, t tVar, boolean z) {
        List<r> typeParameters;
        if (obj instanceof d) {
            typeParameters = ((d) obj).getTypeParameters();
        } else {
            if (!(obj instanceof c)) {
                throw new IllegalArgumentException("Type parameter container must be a class or a callable: " + obj);
            }
            typeParameters = ((c) obj).getTypeParameters();
        }
        for (r rVar : typeParameters) {
            if (rVar.getName().equals(str)) {
                return rVar;
            }
        }
        throw new IllegalArgumentException("Type parameter " + str + " is not found in container: " + obj);
    }

    @Override // p032kotlin.jvm.internal.P
    public d createKotlinClass(Class cls, String str) {
        return new KClassImpl(cls);
    }

    @Override // p032kotlin.jvm.internal.P
    public d getOrCreateKotlinClass(Class cls, String str) {
        return CachesKt.getOrCreateKotlinClass(cls);
    }

    @Override // p032kotlin.jvm.internal.P
    public String renderLambdaToString(InterfaceC1342o interfaceC1342o) {
        KFunctionImpl kFunctionImplAsKFunctionImpl;
        g gVarA = Sa.d.a(interfaceC1342o);
        return (gVarA == null || (kFunctionImplAsKFunctionImpl = UtilKt.asKFunctionImpl(gVarA)) == null) ? super.renderLambdaToString(interfaceC1342o) : ReflectionObjectRenderer.INSTANCE.renderLambda(kFunctionImplAsKFunctionImpl.getDescriptor());
    }

    @Override // p032kotlin.jvm.internal.P
    public void setUpperBounds(r rVar, List<q> list) {
    }
}
