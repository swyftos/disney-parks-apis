package com.google.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class x1 {
    private final int a;
    private final Field b;
    private final Field c;

    public x1(int i, Field field, Field field2) {
        this.a = i;
        this.b = field;
        this.c = field2;
    }

    public Field a() {
        return this.b;
    }

    public Field b() {
        return this.c;
    }
}
