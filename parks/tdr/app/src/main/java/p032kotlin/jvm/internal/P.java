package p032kotlin.jvm.internal;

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
import java.util.List;

/* JADX INFO: compiled from: ReflectionFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class P {
    private static final String KOTLIN_JVM_FUNCTIONS = "kotlin.jvm.functions.";

    public d createKotlinClass(Class cls) {
        return new C1336i(cls);
    }

    public d getOrCreateKotlinClass(Class cls) {
        return new C1336i(cls);
    }

    public f getOrCreateKotlinPackage(Class cls, String str) {
        return new D(cls, str);
    }

    public q mutableCollectionType(q qVar) {
        Y y = (Y) qVar;
        return new Y(qVar.getClassifier(), qVar.getArguments(), y.getPlatformTypeUpperBound(), y.getFlags() | 2);
    }

    public q nothingType(q qVar) {
        Y y = (Y) qVar;
        return new Y(qVar.getClassifier(), qVar.getArguments(), y.getPlatformTypeUpperBound(), y.getFlags() | 4);
    }

    public q platformType(q qVar, q qVar2) {
        return new Y(qVar.getClassifier(), qVar.getArguments(), qVar2, ((Y) qVar).getFlags());
    }

    public String renderLambdaToString(AbstractC1348v abstractC1348v) {
        return renderLambdaToString((InterfaceC1342o) abstractC1348v);
    }

    public void setUpperBounds(r rVar, List<q> list) {
        ((W) rVar).a(list);
    }

    public q typeOf(e eVar, List<s> list, boolean z) {
        return new Y(eVar, list, z);
    }

    public r typeParameter(Object obj, String str, t tVar, boolean z) {
        return new W(obj, str, tVar, z);
    }

    public d createKotlinClass(Class cls, String str) {
        return new C1336i(cls);
    }

    public d getOrCreateKotlinClass(Class cls, String str) {
        return new C1336i(cls);
    }

    public String renderLambdaToString(InterfaceC1342o interfaceC1342o) {
        String string = interfaceC1342o.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith(KOTLIN_JVM_FUNCTIONS) ? string.substring(21) : string;
    }

    public g function(C1343p c1343p) {
        return c1343p;
    }

    public i mutableProperty0(AbstractC1351y abstractC1351y) {
        return abstractC1351y;
    }

    public j mutableProperty1(z zVar) {
        return zVar;
    }

    public k mutableProperty2(B b) {
        return b;
    }

    public n property0(E e) {
        return e;
    }

    public o property1(G g) {
        return g;
    }

    public p property2(I i) {
        return i;
    }
}
