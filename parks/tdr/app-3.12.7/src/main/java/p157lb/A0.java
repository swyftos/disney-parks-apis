package p157lb;

import Ja.a;
import Qa.d;
import Ua.s;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import p104hb.b;
import p104hb.c;
import p104hb.f;
import p104hb.i;
import p144kotlin.KotlinNothingValueException;
import p144kotlin.Metadata;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4433d;
import p144kotlin.jvm.internal.C4434e;
import p144kotlin.jvm.internal.C4436g;
import p144kotlin.jvm.internal.C4441l;
import p144kotlin.jvm.internal.C4442m;
import p144kotlin.jvm.internal.C4447s;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.C4451w;
import p144kotlin.jvm.internal.O;
import p144kotlin.jvm.internal.S;
import p144kotlin.jvm.internal.U;
import p337za.A;
import p337za.B;
import p337za.C;
import p337za.E;
import p337za.F;
import p337za.G;
import p337za.x;
import p337za.y;
import p337za.z;

/* JADX INFO: compiled from: Platform.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aM\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\t*\u0004\u0018\u00018\u0000*\u0012\u0012\u0004\u0012\u00028\u00010\nj\b\u0012\u0004\u0012\u00028\u0001`\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aO\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u0013\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aO\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00162\"\u0010\u0013\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aO\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00162\"\u0010\u0013\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0018\u001a%\u0010\u001a\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001c\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001e\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001aQ\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u00162\"\u0010\u0013\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b \u0010\u0018\u001aM\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010!\u001a\u00020\u00002\"\u0010\u0013\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b\"\u0010#\u001a!\u0010&\u001a\u0004\u0018\u00010\u0000*\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a)\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b(\u0010)\u001a+\u0010*\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b*\u0010)\u001a\u001d\u0010,\u001a\u00020\u00032\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0000¢\u0006\u0004\b,\u0010\u0005\u001a#\u0010.\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060-H\u0000¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"", "T", "LQa/d;", "", "l", "(LQa/d;)Z", "Lhb/b;", "b", "(LQa/d;)Lhb/b;", "E", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "eClass", "", "q", "(Ljava/util/ArrayList;LQa/d;)[Ljava/lang/Object;", "", "p", "(LQa/d;)Ljava/lang/Void;", "args", "c", "(LQa/d;[Lhb/b;)Lhb/b;", "Ljava/lang/Class;", "d", "(Ljava/lang/Class;[Lhb/b;)Lhb/b;", "f", "g", "(Ljava/lang/Class;)Ljava/lang/Object;", "m", "(Ljava/lang/Class;)Z", "n", "jClass", "k", "companion", "j", "(Ljava/lang/Object;[Lhb/b;)Lhb/b;", "", "companionName", "a", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "e", "(Ljava/lang/Class;)Lhb/b;", "h", "rootClass", "o", "", "i", "()Ljava/util/Map;", "kotlinx-serialization-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class A0 {
    private static final Object a(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <T> b<T> b(d<T> dVar) {
        C4448t.f(dVar, "<this>");
        return c(dVar, new b[0]);
    }

    public static final <T> b<T> c(d<T> dVar, b<Object>... args) {
        C4448t.f(dVar, "<this>");
        C4448t.f(args, "args");
        return d(a.b(dVar), (b[]) Arrays.copyOf(args, args.length));
    }

    public static final <T> b<T> d(Class<T> cls, b<Object>... args) throws IllegalAccessException, InvocationTargetException {
        C4448t.f(cls, "<this>");
        C4448t.f(args, "args");
        if (cls.isEnum() && m(cls)) {
            return e(cls);
        }
        b<T> bVarK = k(cls, (b[]) Arrays.copyOf(args, args.length));
        if (bVarK != null) {
            return bVarK;
        }
        b<T> bVarH = h(cls);
        if (bVarH != null) {
            return bVarH;
        }
        b<T> bVarF = f(cls, (b[]) Arrays.copyOf(args, args.length));
        if (bVarF != null) {
            return bVarF;
        }
        if (n(cls)) {
            return new f(a.e(cls));
        }
        return null;
    }

    private static final <T> b<T> e(Class<T> cls) {
        T[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        C4448t.e(canonicalName, "getCanonicalName(...)");
        C4448t.d(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new I(canonicalName, (Enum[]) enumConstants);
    }

    private static final <T> b<T> f(Class<T> cls, b<Object>... bVarArr) {
        Field field;
        b<T> bVarJ;
        Object objG = g(cls);
        if (objG != null && (bVarJ = j(objG, (b[]) Arrays.copyOf(bVarArr, bVarArr.length))) != null) {
            return bVarJ;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            C4448t.e(declaredClasses, "getDeclaredClasses(...)");
            int length = declaredClasses.length;
            int i10 = 0;
            Class<?> cls2 = null;
            boolean z10 = false;
            while (true) {
                if (i10 >= length) {
                    if (z10) {
                        break;
                    }
                } else {
                    Class<?> cls3 = declaredClasses[i10];
                    if (C4448t.a(cls3.getSimpleName(), "$serializer")) {
                        if (!z10) {
                            z10 = true;
                            cls2 = cls3;
                        }
                    }
                    i10++;
                }
                cls2 = null;
                break;
            }
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof b) {
                return (b) obj;
            }
        } catch (NoSuchFieldException unused) {
        }
        return null;
    }

    private static final <T> Object g(Class<T> cls) {
        Class<?> cls2;
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        C4448t.e(declaredClasses, "getDeclaredClasses(...)");
        int length = declaredClasses.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                cls2 = null;
                break;
            }
            cls2 = declaredClasses[i10];
            if (cls2.getAnnotation(InterfaceC4482n0.class) != null) {
                break;
            }
            i10++;
        }
        if (cls2 == null) {
            return null;
        }
        String simpleName = cls2.getSimpleName();
        C4448t.e(simpleName, "getSimpleName(...)");
        return a(cls, simpleName);
    }

    private static final <T> b<T> h(Class<T> cls) throws IllegalAccessException, InvocationTargetException {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null && !s.N(canonicalName, "java.", false, 2, null) && !s.N(canonicalName, "kotlin.", false, 2, null)) {
            Field[] declaredFields = cls.getDeclaredFields();
            C4448t.e(declaredFields, "getDeclaredFields(...)");
            int length = declaredFields.length;
            Field field = null;
            int i10 = 0;
            boolean z10 = false;
            while (true) {
                if (i10 >= length) {
                    if (!z10) {
                        break;
                    }
                    break;
                }
                Field field2 = declaredFields[i10];
                if (C4448t.a(field2.getName(), "INSTANCE") && C4448t.a(field2.getType(), cls) && Modifier.isStatic(field2.getModifiers())) {
                    if (!z10) {
                        z10 = true;
                        field = field2;
                    }
                }
                i10++;
                field = null;
                break;
            }
            if (field == null) {
                return null;
            }
            Object obj = field.get(null);
            Method[] methods = cls.getMethods();
            C4448t.e(methods, "getMethods(...)");
            int length2 = methods.length;
            Method method = null;
            int i11 = 0;
            boolean z11 = false;
            while (true) {
                if (i11 >= length2) {
                    if (!z11) {
                        break;
                    }
                    break;
                }
                Method method2 = methods[i11];
                if (C4448t.a(method2.getName(), "serializer")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    C4448t.e(parameterTypes, "getParameterTypes(...)");
                    if (parameterTypes.length == 0 && C4448t.a(method2.getReturnType(), b.class)) {
                        if (!z11) {
                            z11 = true;
                            method = method2;
                        }
                    }
                }
                i11++;
                method = null;
                break;
            }
            if (method == null) {
                return null;
            }
            Object objInvoke = method.invoke(obj, new Object[0]);
            if (objInvoke instanceof b) {
                return (b) objInvoke;
            }
        }
        return null;
    }

    public static final Map<d<?>, b<?>> i() {
        Map mapC = M.c();
        mapC.put(O.b(String.class), p117ib.a.E(U.f47262a));
        mapC.put(O.b(Character.TYPE), p117ib.a.y(C4436g.f47282a));
        mapC.put(O.b(char[].class), p117ib.a.d());
        mapC.put(O.b(Double.TYPE), p117ib.a.z(C4441l.f47291a));
        mapC.put(O.b(double[].class), p117ib.a.e());
        mapC.put(O.b(Float.TYPE), p117ib.a.A(C4442m.f47292a));
        mapC.put(O.b(float[].class), p117ib.a.f());
        mapC.put(O.b(Long.TYPE), p117ib.a.C(C4451w.f47294a));
        mapC.put(O.b(long[].class), p117ib.a.i());
        mapC.put(O.b(B.class), p117ib.a.H(B.INSTANCE));
        mapC.put(O.b(Integer.TYPE), p117ib.a.B(C4447s.f47293a));
        mapC.put(O.b(int[].class), p117ib.a.g());
        mapC.put(O.b(z.class), p117ib.a.G(z.INSTANCE));
        mapC.put(O.b(Short.TYPE), p117ib.a.D(S.f47260a));
        mapC.put(O.b(short[].class), p117ib.a.n());
        mapC.put(O.b(E.class), p117ib.a.I(E.INSTANCE));
        mapC.put(O.b(Byte.TYPE), p117ib.a.x(C4434e.f47280a));
        mapC.put(O.b(byte[].class), p117ib.a.c());
        mapC.put(O.b(x.class), p117ib.a.F(x.INSTANCE));
        mapC.put(O.b(Boolean.TYPE), p117ib.a.w(C4433d.f47279a));
        mapC.put(O.b(boolean[].class), p117ib.a.b());
        mapC.put(O.b(G.class), p117ib.a.J(G.f62060a));
        mapC.put(O.b(Void.class), p117ib.a.l());
        try {
            mapC.put(O.b(Va.a.class), p117ib.a.u(Va.a.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapC.put(O.b(C.class), p117ib.a.r());
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapC.put(O.b(A.class), p117ib.a.q());
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapC.put(O.b(F.class), p117ib.a.s());
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapC.put(O.b(y.class), p117ib.a.p());
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            mapC.put(O.b(Wa.b.class), p117ib.a.v(Wa.b.INSTANCE));
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        return M.b(mapC);
    }

    private static final <T> b<T> j(Object obj, b<Object>... bVarArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (bVarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = bVarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i10 = 0; i10 < length; i10++) {
                    clsArr2[i10] = b.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(bVarArr, bVarArr.length));
            if (objInvoke instanceof b) {
                return (b) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                throw e10;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e10.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    private static final <T> b<T> k(Class<?> cls, b<Object>... bVarArr) {
        Object objA = a(cls, "Companion");
        if (objA == null) {
            return null;
        }
        return j(objA, (b[]) Arrays.copyOf(bVarArr, bVarArr.length));
    }

    public static final <T> boolean l(d<T> dVar) {
        C4448t.f(dVar, "<this>");
        return a.b(dVar).isInterface();
    }

    private static final <T> boolean m(Class<T> cls) {
        return cls.getAnnotation(i.class) == null && cls.getAnnotation(c.class) == null;
    }

    private static final <T> boolean n(Class<T> cls) {
        if (cls.getAnnotation(c.class) != null) {
            return true;
        }
        i iVar = (i) cls.getAnnotation(i.class);
        return iVar != null && C4448t.a(O.b(iVar.with()), O.b(f.class));
    }

    public static final boolean o(d<Object> rootClass) {
        C4448t.f(rootClass, "rootClass");
        return a.b(rootClass).isArray();
    }

    public static final Void p(d<?> dVar) {
        C4448t.f(dVar, "<this>");
        B0.f(dVar);
        throw new KotlinNothingValueException();
    }

    public static final <T, E extends T> E[] q(ArrayList<E> arrayList, d<T> eClass) {
        C4448t.f(arrayList, "<this>");
        C4448t.f(eClass, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) a.b(eClass), arrayList.size());
        C4448t.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        E[] eArr = (E[]) arrayList.toArray((Object[]) objNewInstance);
        C4448t.e(eArr, "toArray(...)");
        return eArr;
    }
}
