package Sa;

import Qa.g;
import Qa.h;
import Qa.m;
import Qa.q;
import Qa.x;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.KCallableImpl;
import p032kotlin.reflect.jvm.internal.KPropertyImpl;
import p032kotlin.reflect.jvm.internal.KTypeImpl;
import p032kotlin.reflect.jvm.internal.UtilKt;
import p032kotlin.reflect.jvm.internal.calls.Caller;

/* JADX INFO: compiled from: ReflectJvmMapping.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001b\u0010\b\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\f\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"/\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012\"\u0004\b\u0000\u0010\u0011*\b\u0012\u0004\u0012\u00028\u00000\r8F¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\"\u0015\u0010\u001c\u001a\u00020\u0019*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LQa/m;", "Ljava/lang/reflect/Field;", "b", "(LQa/m;)Ljava/lang/reflect/Field;", "javaField", "Ljava/lang/reflect/Method;", "c", "(LQa/m;)Ljava/lang/reflect/Method;", "javaGetter", "LQa/h;", "e", "(LQa/h;)Ljava/lang/reflect/Method;", "javaSetter", "LQa/g;", "d", "(LQa/g;)Ljava/lang/reflect/Method;", "javaMethod", "T", "Ljava/lang/reflect/Constructor;", "a", "(LQa/g;)Ljava/lang/reflect/Constructor;", "getJavaConstructor$annotations", "(LQa/g;)V", "javaConstructor", "LQa/q;", "Ljava/lang/reflect/Type;", "f", "(LQa/q;)Ljava/lang/reflect/Type;", "javaType", "kotlin-reflection"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c {
    public static final <T> Constructor<T> a(g<? extends T> gVar) {
        Caller<?> caller;
        C1346t.f(gVar, "<this>");
        KCallableImpl<?> kCallableImplAsKCallableImpl = UtilKt.asKCallableImpl(gVar);
        Member memberMo1getMember = (kCallableImplAsKCallableImpl == null || (caller = kCallableImplAsKCallableImpl.getCaller()) == null) ? null : caller.mo1getMember();
        if (memberMo1getMember instanceof Constructor) {
            return (Constructor) memberMo1getMember;
        }
        return null;
    }

    public static final Field b(m<?> mVar) {
        C1346t.f(mVar, "<this>");
        KPropertyImpl<?> kPropertyImplAsKPropertyImpl = UtilKt.asKPropertyImpl(mVar);
        if (kPropertyImplAsKPropertyImpl != null) {
            return kPropertyImplAsKPropertyImpl.getJavaField();
        }
        return null;
    }

    public static final Method c(m<?> mVar) {
        C1346t.f(mVar, "<this>");
        return d(mVar.getGetter());
    }

    public static final Method d(g<?> gVar) {
        Caller<?> caller;
        C1346t.f(gVar, "<this>");
        KCallableImpl<?> kCallableImplAsKCallableImpl = UtilKt.asKCallableImpl(gVar);
        Member memberMo1getMember = (kCallableImplAsKCallableImpl == null || (caller = kCallableImplAsKCallableImpl.getCaller()) == null) ? null : caller.mo1getMember();
        if (memberMo1getMember instanceof Method) {
            return (Method) memberMo1getMember;
        }
        return null;
    }

    public static final Method e(h<?> hVar) {
        C1346t.f(hVar, "<this>");
        return d(hVar.getSetter());
    }

    public static final Type f(q qVar) {
        C1346t.f(qVar, "<this>");
        Type javaType = ((KTypeImpl) qVar).getJavaType();
        return javaType == null ? x.f(qVar) : javaType;
    }
}
