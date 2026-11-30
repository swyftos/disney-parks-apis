package com.google.firebase.concurrent;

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
import oc0.d0;
import oc0.w;

/* JADX INFO: loaded from: classes35.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {
    static final w<ScheduledExecutorService> a = new w<>(new zc0.b() { // from class: pc0.a
        @Override // zc0.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.k("Firebase Background", 10, ExecutorsRegistrar.i())));
        }
    });
    static final w<ScheduledExecutorService> b = new w<>(new zc0.b() { // from class: pc0.b
        @Override // zc0.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.k("Firebase Lite", 0, ExecutorsRegistrar.l())));
        }
    });
    static final w<ScheduledExecutorService> c = new w<>(new zc0.b() { // from class: pc0.c
        @Override // zc0.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newCachedThreadPool(ExecutorsRegistrar.j("Firebase Blocking", 11)));
        }
    });
    static final w<ScheduledExecutorService> d = new w<>(new zc0.b() { // from class: pc0.d
        @Override // zc0.b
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
    public List<oc0.c<?>> getComponents() {
        return Arrays.asList(oc0.c.f(d0.a(nc0.a.class, ScheduledExecutorService.class), d0.a(nc0.a.class, ExecutorService.class), d0.a(nc0.a.class, Executor.class)).e(new oc0.g() { // from class: pc0.e
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
                return ExecutorsRegistrar.a.get();
            }
        }).d(), oc0.c.f(d0.a(nc0.b.class, ScheduledExecutorService.class), d0.a(nc0.b.class, ExecutorService.class), d0.a(nc0.b.class, Executor.class)).e(new oc0.g() { // from class: pc0.f
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
                return ExecutorsRegistrar.c.get();
            }
        }).d(), oc0.c.f(d0.a(nc0.c.class, ScheduledExecutorService.class), d0.a(nc0.c.class, ExecutorService.class), d0.a(nc0.c.class, Executor.class)).e(new oc0.g() { // from class: pc0.g
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
                return ExecutorsRegistrar.b.get();
            }
        }).d(), oc0.c.e(d0.a(nc0.d.class, Executor.class)).e(new oc0.g() { // from class: pc0.h
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
                return k.INSTANCE;
            }
        }).d());
    }
}
