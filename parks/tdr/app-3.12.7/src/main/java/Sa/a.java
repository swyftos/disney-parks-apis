package Sa;

import Qa.g;
import Qa.h;
import Qa.m;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.KCallableImpl;
import p144kotlin.reflect.jvm.internal.UtilKt;
import p144kotlin.reflect.jvm.internal.calls.Caller;

/* JADX INFO: compiled from: KCallablesJvm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\",\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LQa/c;", "", "value", "a", "(LQa/c;)Z", "setAccessible", "(LQa/c;Z)V", "isAccessible", "kotlin-reflection"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final boolean a(Qa.c<?> cVar) {
        Caller<?> defaultCaller;
        C4448t.f(cVar, "<this>");
        if (cVar instanceof h) {
            m mVar = (m) cVar;
            Field fieldB = c.b(mVar);
            if (fieldB != null ? fieldB.isAccessible() : true) {
                Method methodC = c.c(mVar);
                if (methodC != null ? methodC.isAccessible() : true) {
                    Method methodE = c.e((h) cVar);
                    if (methodE != null ? methodE.isAccessible() : true) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (cVar instanceof m) {
            m mVar2 = (m) cVar;
            Field fieldB2 = c.b(mVar2);
            if (fieldB2 != null ? fieldB2.isAccessible() : true) {
                Method methodC2 = c.c(mVar2);
                if (methodC2 != null ? methodC2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (cVar instanceof m.b) {
            Field fieldB3 = c.b(((m.b) cVar).getProperty());
            if (fieldB3 != null ? fieldB3.isAccessible() : true) {
                Method methodD = c.d((g) cVar);
                if (methodD != null ? methodD.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (cVar instanceof h.a) {
            Field fieldB4 = c.b(((h.a) cVar).getProperty());
            if (fieldB4 != null ? fieldB4.isAccessible() : true) {
                Method methodD2 = c.d((g) cVar);
                if (methodD2 != null ? methodD2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (!(cVar instanceof g)) {
            throw new UnsupportedOperationException("Unknown callable: " + cVar + " (" + cVar.getClass() + ')');
        }
        g gVar = (g) cVar;
        Method methodD3 = c.d(gVar);
        if (methodD3 != null ? methodD3.isAccessible() : true) {
            KCallableImpl<?> kCallableImplAsKCallableImpl = UtilKt.asKCallableImpl(cVar);
            Member memberMo2getMember = (kCallableImplAsKCallableImpl == null || (defaultCaller = kCallableImplAsKCallableImpl.getDefaultCaller()) == null) ? null : defaultCaller.mo2getMember();
            AccessibleObject accessibleObject = memberMo2getMember instanceof AccessibleObject ? (AccessibleObject) memberMo2getMember : null;
            if (accessibleObject != null ? accessibleObject.isAccessible() : true) {
                Constructor constructorA = c.a(gVar);
                if (constructorA != null ? constructorA.isAccessible() : true) {
                    return true;
                }
            }
        }
        return false;
    }
}
