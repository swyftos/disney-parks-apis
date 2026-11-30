package com.snap.camerakit.internal;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e30 implements InvocationHandler {
    public final ArrayList a;
    public boolean b;
    public String c;

    public e30(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        vc0.j(obj, "proxy");
        vc0.j(method, "method");
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (vc0.f(name, "supports") && vc0.f(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (vc0.f(name, "unsupported") && vc0.f(Void.TYPE, returnType)) {
            this.b = true;
            return null;
        }
        if (vc0.f(name, "protocols") && objArr.length == 0) {
            return this.a;
        }
        if ((vc0.f(name, "selectProtocol") || vc0.f(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                vc0.g(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj2;
                int size = list.size();
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        Object obj3 = list.get(i);
                        vc0.g(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj3;
                        if (this.a.contains(str)) {
                            this.c = str;
                            return str;
                        }
                        if (i != size) {
                            i++;
                        }
                    }
                }
                String str2 = (String) this.a.get(0);
                this.c = str2;
                return str2;
            }
        }
        if ((!vc0.f(name, "protocolSelected") && !vc0.f(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj4 = objArr[0];
        vc0.g(obj4, "null cannot be cast to non-null type kotlin.String");
        this.c = (String) obj4;
        return null;
    }
}
