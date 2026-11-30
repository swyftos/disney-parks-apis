package com.snap.camerakit.internal;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k6 extends o10 {
    public final /* synthetic */ Method a;

    public k6(Method method) {
        this.a = method;
    }

    @Override // com.snap.camerakit.internal.o10
    public final Object b(Class cls) {
        o10.a(cls);
        return this.a.invoke(null, cls, Object.class);
    }
}
