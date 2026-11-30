package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import hc0.d0;
import hc0.w;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {
    static final w<ScheduledExecutorService> a = new w<>(new sc0.b() { // from class: ic0.a
        @Override // sc0.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.k("Firebase Background", 10, ExecutorsRegistrar.i())));
        }
    });
    static final w<ScheduledExecutorService> b = new w<>(new sc0.b() { // from class: ic0.b
        @Override // sc0.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.k("Firebase Lite", 0, ExecutorsRegistrar.l())));
        }
    });
    static final w<ScheduledExecutorService> c = new w<>(new sc0.b() { // from class: ic0.c
        @Override // sc0.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newCachedThreadPool(ExecutorsRegistrar.j("Firebase Blocking", 11)));
        }
    });
    static final w<ScheduledExecutorService> d = new w<>(new sc0.b() { // from class: ic0.d
        @Override // sc0.b
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.j("Firebase Scheduler", 0));
        }
    });

    private static StrictMode.ThreadPolicy i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        builderDetectNetwork.detectUnbufferedIo();
        return builderDetectNetwork.penaltyLog().build();
    }

    private static ThreadFactory j(String str, int i) {
        return new b(str, i, null);
    }

    private static ThreadFactory k(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new b(str, i, threadPolicy);
    }

    private static StrictMode.ThreadPolicy l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ScheduledExecutorService m(ExecutorService executorService) {
        return new o(executorService, d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<hc0.c<?>> getComponents() {
        return Arrays.asList(hc0.c.d(d0.a(gc0.a.class, ScheduledExecutorService.class), d0.a(gc0.a.class, ExecutorService.class), d0.a(gc0.a.class, Executor.class)).e(new hc0.g() { // from class: ic0.e
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return ExecutorsRegistrar.a.get();
            }
        }).d(), hc0.c.d(d0.a(gc0.b.class, ScheduledExecutorService.class), d0.a(gc0.b.class, ExecutorService.class), d0.a(gc0.b.class, Executor.class)).e(new hc0.g() { // from class: ic0.f
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return ExecutorsRegistrar.c.get();
            }
        }).d(), hc0.c.d(d0.a(gc0.c.class, ScheduledExecutorService.class), d0.a(gc0.c.class, ExecutorService.class), d0.a(gc0.c.class, Executor.class)).e(new hc0.g() { // from class: ic0.g
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return ExecutorsRegistrar.b.get();
            }
        }).d(), hc0.c.c(d0.a(gc0.d.class, Executor.class)).e(new hc0.g() { // from class: ic0.h
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return k.INSTANCE;
            }
        }).d());
    }
}
