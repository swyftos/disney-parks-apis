package com.snap.camerakit.internal;

import java.lang.reflect.Field;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xd3 implements PrivilegedAction {
    public final /* synthetic */ Field a;

    public xd3(Field field) {
        this.a = field;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        this.a.setAccessible(true);
        return null;
    }
}
