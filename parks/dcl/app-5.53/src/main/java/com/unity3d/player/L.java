package com.unity3d.player;

import com.newrelic.agent.android.api.v1.Defaults;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class L implements InvocationHandler {
    private Runnable a;
    private UnityPlayer b;
    private long c;
    final /* synthetic */ long d;
    final /* synthetic */ Class[] e;

    L(UnityPlayer unityPlayer, long j, Class[] clsArr) {
        this.d = j;
        this.e = clsArr;
        long j2 = ReflectionHelper.b;
        this.a = new O(j2, j);
        this.b = unityPlayer;
        this.c = j2;
    }

    private static Object a(Object obj, Method method, Object[] objArr, N n) {
        try {
            if (objArr == null) {
                try {
                    objArr = new Object[0];
                } catch (NoClassDefFoundError unused) {
                    AbstractC0270z.Log(6, String.format("Java interface default methods are only supported since Android Oreo", new Object[0]));
                    ReflectionHelper.nativeProxyLogJNIInvokeException(n.a);
                    n.a = 0L;
                    return null;
                }
            }
            Class<?> declaringClass = method.getDeclaringClass();
            Constructor declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            Object objInvokeWithArguments = ((MethodHandles.Lookup) declaredConstructor.newInstance(declaringClass, 2)).in(declaringClass).unreflectSpecial(method, declaringClass).bindTo(obj).invokeWithArguments(objArr);
            long j = n.a;
            if (j != 0) {
                ReflectionHelper.nativeProxyJNIFreeGCHandle(j);
            }
            return objInvokeWithArguments;
        } catch (Throwable th) {
            long j2 = n.a;
            if (j2 != 0) {
                ReflectionHelper.nativeProxyJNIFreeGCHandle(j2);
            }
            throw th;
        }
    }

    protected void finalize() throws Throwable {
        if (ReflectionHelper.LOG) {
            AbstractC0270z.Log(3, String.format("ReflectionHelper.Proxy.finalize(%d, %s)", Long.valueOf(this.d), Arrays.asList(this.e)));
        }
        this.b.queueGLThreadEvent(this.a);
        super.finalize();
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        if (ReflectionHelper.LOG) {
            AbstractC0270z.Log(3, String.format("ReflectionHelper.Proxy.invoke(%d, %s, %s, %s)", Long.valueOf(this.d), Arrays.asList(this.e), method.getName(), objArr == null ? "<null>" : Arrays.asList(objArr)));
        }
        if (!ReflectionHelper.beginProxyCall(this.c)) {
            AbstractC0270z.Log(6, "Scripting proxy object was destroyed, because Unity player was unloaded.");
            return null;
        }
        try {
            Object objNativeProxyInvoke = ReflectionHelper.nativeProxyInvoke(this.d, method.getName(), objArr);
            if (!(objNativeProxyInvoke instanceof N)) {
                return objNativeProxyInvoke;
            }
            N n = (N) objNativeProxyInvoke;
            if (n.b && (method.getModifiers() & Defaults.RESPONSE_BODY_LIMIT) == 0) {
                return a(obj, method, objArr, n);
            }
            ReflectionHelper.nativeProxyLogJNIInvokeException(n.a);
            return null;
        } finally {
            ReflectionHelper.endProxyCall();
        }
    }
}
