package p144kotlin.jvm.internal;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class P {
    private static final String KOTLIN_JVM_FUNCTIONS = "kotlin.jvm.functions.";

    public d createKotlinClass(Class cls) {
        return new C4438i(cls);
    }

    public d getOrCreateKotlinClass(Class cls) {
        return new C4438i(cls);
    }

    public f getOrCreateKotlinPackage(Class cls, String str) {
        return new D(cls, str);
    }

    public q mutableCollectionType(q qVar) {
        Y y10 = (Y) qVar;
        return new Y(qVar.getClassifier(), qVar.getArguments(), y10.getPlatformTypeUpperBound(), y10.getFlags() | 2);
    }

    public q nothingType(q qVar) {
        Y y10 = (Y) qVar;
        return new Y(qVar.getClassifier(), qVar.getArguments(), y10.getPlatformTypeUpperBound(), y10.getFlags() | 4);
    }

    public q platformType(q qVar, q qVar2) {
        return new Y(qVar.getClassifier(), qVar.getArguments(), qVar2, ((Y) qVar).getFlags());
    }

    public String renderLambdaToString(AbstractC4450v abstractC4450v) {
        return renderLambdaToString((InterfaceC4444o) abstractC4450v);
    }

    public void setUpperBounds(r rVar, List<q> list) {
        ((W) rVar).a(list);
    }

    public q typeOf(e eVar, List<s> list, boolean z10) {
        return new Y(eVar, list, z10);
    }

    public r typeParameter(Object obj, String str, t tVar, boolean z10) {
        return new W(obj, str, tVar, z10);
    }

    public d createKotlinClass(Class cls, String str) {
        return new C4438i(cls);
    }

    public d getOrCreateKotlinClass(Class cls, String str) {
        return new C4438i(cls);
    }

    public String renderLambdaToString(InterfaceC4444o interfaceC4444o) {
        String string = interfaceC4444o.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith(KOTLIN_JVM_FUNCTIONS) ? string.substring(21) : string;
    }

    public g function(C4445p c4445p) {
        return c4445p;
    }

    public i mutableProperty0(AbstractC4453y abstractC4453y) {
        return abstractC4453y;
    }

    public j mutableProperty1(z zVar) {
        return zVar;
    }

    public k mutableProperty2(B b10) {
        return b10;
    }

    public n property0(E e10) {
        return e10;
    }

    public o property1(G g10) {
        return g10;
    }

    public p property2(I i10) {
        return i10;
    }
}
