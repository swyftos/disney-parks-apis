package ji;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.IntRange;
import n1.m;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\u001aG\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\r\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u0003\u001a\u00020\u00012\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a;\u0010\u0014\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u0003\u001a\u00020\u00012\u001a\u0010\b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000b0\u0006\"\u0006\u0012\u0002\b\u00030\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u0019\u001a\u00020\u00182\u0010\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\u00062\u0010\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\u0006H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001c\u001a\u00020\u0018*\u0006\u0012\u0002\b\u00030\u000b2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001aE\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b!\u0010\"\u001a\u0019\u0010#\u001a\u0004\u0018\u00010\u0007*\u0006\u0012\u0002\b\u00030\u000bH\u0001¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"T", ResidentOffersDataFactory.EMPTY_STRING, "className", "methodName", "Ln1/m;", "composer", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "args", "h", "(Ljava/lang/String;Ljava/lang/String;Ln1/m;[Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/lang/Class;", "Ljava/lang/reflect/Method;", "d", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/reflect/Method;", ResidentOffersDataFactory.EMPTY_STRING, "realValueParams", "thisParams", "a", "(II)I", "e", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;", "methodTypes", "actualTypes", ResidentOffersDataFactory.EMPTY_STRING, "b", "([Ljava/lang/Class;[Ljava/lang/Class;)Z", "other", "i", "(Ljava/lang/Class;Ljava/lang/Class;)Z", "instance", "g", "(Ljava/lang/reflect/Method;Ljava/lang/Object;Ln1/m;[Ljava/lang/Object;)Ljava/lang/Object;", "c", "(I)I", "f", "(Ljava/lang/Class;)Ljava/lang/Object;", "compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeReflection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeReflection.kt\ncom/contentsquare/android/compose/analytics/instrumentation/ComposeReflectionKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n150#1:250\n11653#2,9:235\n13579#2:244\n13580#2:246\n11662#2:247\n1282#2,2:258\n11425#2:260\n11536#2,4:261\n1735#2,6:274\n1#3:245\n1#3:257\n37#4,2:248\n37#4,2:255\n37#4,2:272\n1549#5:251\n1620#5,3:252\n1726#5,3:265\n1549#5:268\n1620#5,3:269\n*S KotlinDebug\n*F\n+ 1 ComposeReflection.kt\ncom/contentsquare/android/compose/analytics/instrumentation/ComposeReflectionKt\n*L\n77#1:250\n75#1:235,9\n75#1:244\n75#1:246\n75#1:247\n115#1:258,2\n128#1:260\n128#1:261,4\n162#1:274,6\n75#1:245\n75#1:248,2\n77#1:255,2\n150#1:272,2\n77#1:251\n77#1:252,3\n130#1:265,3\n150#1:268\n150#1:269,3\n*E\n"})
public final class a {
    public static final int a(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        return (int) Math.ceil(((double) (i + i2)) / 10.0d);
    }

    public static final boolean b(Class<?>[] clsArr, Class<?>[] clsArr2) {
        Intrinsics.checkNotNullParameter(clsArr, "methodTypes");
        Intrinsics.checkNotNullParameter(clsArr2, "actualTypes");
        if (clsArr.length == clsArr2.length) {
            ArrayList arrayList = new ArrayList(clsArr.length);
            int length = clsArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                boolean z = true;
                if (i >= length) {
                    break;
                }
                Class<?> cls = clsArr[i];
                int i3 = i2 + 1;
                if (!cls.isAssignableFrom(clsArr2[i2]) && !i(cls, clsArr2[i2])) {
                    z = false;
                }
                arrayList.add(Boolean.valueOf(z));
                i++;
                i2 = i3;
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!((Boolean) it.next()).booleanValue()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final int c(int i) {
        return (int) Math.ceil(((double) i) / 31.0d);
    }

    private static final Method d(Class<?> cls, String str, Object... objArr) throws NoSuchMethodException {
        Method methodE = null;
        try {
            try {
                int iA = a(objArr.length, 0);
                SpreadBuilder spreadBuilder = new SpreadBuilder(3);
                ArrayList arrayList = new ArrayList();
                int length = objArr.length;
                for (int i = 0; i < length; i++) {
                    Object obj = objArr[i];
                    Class<?> cls2 = obj != null ? obj.getClass() : null;
                    if (cls2 != null) {
                        arrayList.add(cls2);
                    }
                }
                spreadBuilder.addSpread(arrayList.toArray(new Class[0]));
                spreadBuilder.add(m.class);
                Class cls3 = Integer.TYPE;
                IntRange intRange = new IntRange(0, iA);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                IntIterator it = intRange.iterator();
                while (it.hasNext()) {
                    it.nextInt();
                    arrayList2.add(cls3);
                }
                spreadBuilder.addSpread(arrayList2.toArray(new Class[0]));
                methodE = e(cls, str, (Class[]) spreadBuilder.toArray(new Class[spreadBuilder.size()]));
            } catch (ReflectiveOperationException unused) {
            }
        } catch (ReflectiveOperationException unused2) {
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "declaredMethods");
            for (Method method : declaredMethods) {
                if (Intrinsics.areEqual(method.getName(), str)) {
                    methodE = method;
                    break;
                }
            }
        }
        if (methodE != null) {
            return methodE;
        }
        throw new NoSuchMethodException(cls.getName() + '.' + str);
    }

    private static final Method e(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        Method method;
        Class[] clsArr2 = (Class[]) Arrays.copyOf(clsArr, clsArr.length);
        Method[] declaredMethods = cls.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "declaredMethods");
        int length = declaredMethods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = declaredMethods[i];
            if (Intrinsics.areEqual(str, method.getName())) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Intrinsics.checkNotNullExpressionValue(parameterTypes, "it.parameterTypes");
                if (b(parameterTypes, clsArr2)) {
                    break;
                }
            }
            i++;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodException(str + " not found");
    }

    @Nullable
    public static final Object f(Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return Double.valueOf(0.0d);
                }
                return null;
            case 104431:
                return !name.equals("int") ? null : 0;
            case 3039496:
                return !name.equals("byte") ? null : (byte) 0;
            case 3052374:
                return !name.equals("char") ? null : '0';
            case 3327612:
                return !name.equals("long") ? null : 0L;
            case 64711720:
                if (name.equals("boolean")) {
                    return Boolean.FALSE;
                }
                return null;
            case 97526364:
                if (name.equals("float")) {
                    return Float.valueOf(0.0f);
                }
                return null;
            case 109413500:
                return !name.equals("short") ? null : (short) 0;
            default:
                return null;
        }
    }

    private static final <T> T g(Method method, Object obj, m mVar, Object... objArr) {
        Object objF;
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "parameterTypes");
        int i = -1;
        int length = parameterTypes.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (Intrinsics.areEqual(parameterTypes[length], m.class)) {
                    i = length;
                    break;
                }
                if (i2 < 0) {
                    break;
                }
                length = i2;
            }
        }
        int i3 = i + 1;
        int iA = a(i, obj != null ? 1 : 0) + i3;
        int length2 = method.getParameterTypes().length;
        if ((length2 != iA ? c(i) : 0) + iA != length2) {
            throw new IllegalStateException("Check failed.");
        }
        Object[] objArr2 = new Object[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            if (i4 < 0 || i4 >= i) {
                if (i4 == i) {
                    objF = mVar;
                } else {
                    if ((i3 > i4 || i4 >= iA) && (iA > i4 || i4 >= length2)) {
                        throw new IllegalStateException("Unexpected index");
                    }
                    objF = 0;
                }
            } else if (i4 < 0 || i4 > ArraysKt.getLastIndex(objArr)) {
                Class<?> cls = method.getParameterTypes()[i4];
                Intrinsics.checkNotNullExpressionValue(cls, "parameterTypes[idx]");
                objF = f(cls);
            } else {
                objF = objArr[i4];
            }
            objArr2[i4] = objF;
        }
        T t = (T) method.invoke(obj, Arrays.copyOf(objArr2, length2));
        if (t == null) {
            return null;
        }
        return t;
    }

    @Nullable
    public static final <T> T h(String str, String str2, m mVar, Object... objArr) throws ClassNotFoundException {
        Intrinsics.checkNotNullParameter(str, "className");
        Intrinsics.checkNotNullParameter(str2, "methodName");
        Intrinsics.checkNotNullParameter(mVar, "composer");
        Intrinsics.checkNotNullParameter(objArr, "args");
        try {
            Class<?> cls = Class.forName(str);
            Intrinsics.checkNotNullExpressionValue(cls, "composableClass");
            Method methodD = d(cls, str2, Arrays.copyOf(objArr, objArr.length));
            methodD.setAccessible(true);
            return Modifier.isStatic(methodD.getModifiers()) ? (T) g(methodD, null, mVar, Arrays.copyOf(objArr, objArr.length)) : (T) g(methodD, cls.getConstructor(null).newInstance(null), mVar, Arrays.copyOf(objArr, objArr.length));
        } catch (ReflectiveOperationException e) {
            throw new ClassNotFoundException("Composable method '" + str + '.' + str2 + "' not found", e);
        }
    }

    private static final boolean i(Class<?> cls, Class<?> cls2) {
        if (!cls.isPrimitive()) {
            return false;
        }
        if (Intrinsics.areEqual(cls, Boolean.TYPE)) {
            return Intrinsics.areEqual(cls2, Boolean.class);
        }
        if (Intrinsics.areEqual(cls, Byte.TYPE)) {
            return Intrinsics.areEqual(cls2, Byte.class);
        }
        if (Intrinsics.areEqual(cls, Short.TYPE)) {
            return Intrinsics.areEqual(cls2, Short.class);
        }
        if (Intrinsics.areEqual(cls, Integer.TYPE)) {
            return Intrinsics.areEqual(cls2, Integer.class);
        }
        if (Intrinsics.areEqual(cls, Long.TYPE)) {
            return Intrinsics.areEqual(cls2, Long.class);
        }
        if (Intrinsics.areEqual(cls, Float.TYPE)) {
            return Intrinsics.areEqual(cls2, Float.class);
        }
        if (Intrinsics.areEqual(cls, Double.TYPE)) {
            return Intrinsics.areEqual(cls2, Double.class);
        }
        if (Intrinsics.areEqual(cls, Character.TYPE)) {
            return Intrinsics.areEqual(cls2, Character.class);
        }
        return false;
    }
}
