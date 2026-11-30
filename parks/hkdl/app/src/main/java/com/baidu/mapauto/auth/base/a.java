package com.baidu.mapauto.auth.base;

import com.baidu.mapauto.auth.AuthCore;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class a<T> implements c<T> {
    public int a;
    public AuthCore.AuthParam b;
    public T c;

    public a(int i, AuthCore.AuthParam authParam, T t) {
        this.a = i;
        this.b = authParam;
        this.c = t;
    }
}
