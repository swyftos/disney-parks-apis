package com.snap.camerakit.internal;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a06 extends o10 {
    public final /* synthetic */ Method a;
    public final /* synthetic */ Object b;

    public a06(Method method, Object obj) {
        this.a = method;
        this.b = obj;
    }

    @Override // com.snap.camerakit.internal.o10
    public final Object b(Class cls) {
        o10.a(cls);
        return this.a.invoke(this.b, cls);
    }
}
