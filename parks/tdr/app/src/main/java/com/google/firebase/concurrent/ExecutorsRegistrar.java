package com.google.firebase.concurrent;

import F5.A;
import F5.t;
import android.annotation.SuppressLint;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {
    static final t<ScheduledExecutorService> a = new t<>(new p008d6.b() { // from class: G5.a
        @Override // p008d6.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.k("Firebase Background", 10, ExecutorsRegistrar.i())));
        }
    });
    static final t<ScheduledExecutorService> b = new t<>(new p008d6.b() { // from class: G5.b
        @Override // p008d6.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.k("Firebase Lite", 0, ExecutorsRegistrar.l())));
        }
    });
    static final t<ScheduledExecutorService> c = new t<>(new p008d6.b() { // from class: G5.c
        @Override // p008d6.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newCachedThreadPool(ExecutorsRegistrar.j("Firebase Blocking", 11)));
        }
    });
    static final t<ScheduledExecutorService> d = new t<>(new p008d6.b() { // from class: G5.d
        @Override // p008d6.b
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
    public List<F5.c<?>> getComponents() {
        return Arrays.asList(F5.c.d(A.a(E5.a.class, ScheduledExecutorService.class), A.a(E5.a.class, ExecutorService.class), A.a(E5.a.class, Executor.class)).f(new F5.g() { // from class: G5.e
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return ExecutorsRegistrar.a.get();
            }
        }).d(), F5.c.d(A.a(E5.b.class, ScheduledExecutorService.class), A.a(E5.b.class, ExecutorService.class), A.a(E5.b.class, Executor.class)).f(new F5.g() { // from class: G5.f
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return ExecutorsRegistrar.c.get();
            }
        }).d(), F5.c.d(A.a(E5.c.class, ScheduledExecutorService.class), A.a(E5.c.class, ExecutorService.class), A.a(E5.c.class, Executor.class)).f(new F5.g() { // from class: G5.g
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return ExecutorsRegistrar.b.get();
            }
        }).d(), F5.c.c(A.a(E5.d.class, Executor.class)).f(new F5.g() { // from class: G5.h
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return k.INSTANCE;
            }
        }).d());
    }
}
