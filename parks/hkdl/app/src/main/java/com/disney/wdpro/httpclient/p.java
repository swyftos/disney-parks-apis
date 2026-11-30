package com.disney.wdpro.httpclient;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class p {
    private static final ExecutorService EXECUTOR = Executors.newFixedThreadPool(4);

    public abstract <T> f0<T> a(d0<T> d0Var, h hVar, j jVar, List<e0> list, List<g0> list2) throws IOException;
}
