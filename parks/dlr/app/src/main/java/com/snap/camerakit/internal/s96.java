package com.snap.camerakit.internal;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s96 extends o10 {
    public final /* synthetic */ Method a;
    public final /* synthetic */ int b;

    public s96(Method method, int i) {
        this.a = method;
        this.b = i;
    }

    @Override // com.snap.camerakit.internal.o10
    public final Object b(Class cls) {
        o10.a(cls);
        return this.a.invoke(null, cls, Integer.valueOf(this.b));
    }
}
