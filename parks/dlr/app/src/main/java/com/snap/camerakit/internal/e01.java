package com.snap.camerakit.internal;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e01 implements to0 {
    public final /* synthetic */ Type a;

    public e01(Type type) {
        this.a = type;
    }

    @Override // com.snap.camerakit.internal.to0
    public final Object a() {
        Type type = this.a;
        if (!(type instanceof ParameterizedType)) {
            throw new rl2("Invalid EnumSet type: " + this.a.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        throw new rl2("Invalid EnumSet type: " + this.a.toString());
    }
}
