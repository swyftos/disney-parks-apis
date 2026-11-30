package com.disney.wdpro.httpclient;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {
    private static final ExecutorService EXECUTOR = Executors.newFixedThreadPool(4);

    public abstract <T> e0<T> a(c0<T> c0Var, h hVar, j jVar, List<d0> list, List<f0> list2) throws IOException;
}
