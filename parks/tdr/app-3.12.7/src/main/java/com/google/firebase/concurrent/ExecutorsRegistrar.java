package com.google.firebase.concurrent;

import C5.A;
import C5.t;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final t<ScheduledExecutorService> f31764a = new t<>(new p007a6.b() { // from class: D5.a
        @Override // p007a6.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.k("Firebase Background", 10, ExecutorsRegistrar.i())));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final t<ScheduledExecutorService> f31765b = new t<>(new p007a6.b() { // from class: D5.b
        @Override // p007a6.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.k("Firebase Lite", 0, ExecutorsRegistrar.l())));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final t<ScheduledExecutorService> f31766c = new t<>(new p007a6.b() { // from class: D5.c
        @Override // p007a6.b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newCachedThreadPool(ExecutorsRegistrar.j("Firebase Blocking", 11)));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final t<ScheduledExecutorService> f31767d = new t<>(new p007a6.b() { // from class: D5.d
        @Override // p007a6.b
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

    private static ThreadFactory j(String str, int i10) {
        return new b(str, i10, null);
    }

    private static ThreadFactory k(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        return new b(str, i10, threadPolicy);
    }

    private static StrictMode.ThreadPolicy l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ScheduledExecutorService m(ExecutorService executorService) {
        return new o(executorService, f31767d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C5.c<?>> getComponents() {
        return Arrays.asList(C5.c.d(A.a(B5.a.class, ScheduledExecutorService.class), A.a(B5.a.class, ExecutorService.class), A.a(B5.a.class, Executor.class)).f(new C5.g() { // from class: D5.e
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return ExecutorsRegistrar.f31764a.get();
            }
        }).d(), C5.c.d(A.a(B5.b.class, ScheduledExecutorService.class), A.a(B5.b.class, ExecutorService.class), A.a(B5.b.class, Executor.class)).f(new C5.g() { // from class: D5.f
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return ExecutorsRegistrar.f31766c.get();
            }
        }).d(), C5.c.d(A.a(B5.c.class, ScheduledExecutorService.class), A.a(B5.c.class, ExecutorService.class), A.a(B5.c.class, Executor.class)).f(new C5.g() { // from class: D5.g
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return ExecutorsRegistrar.f31765b.get();
            }
        }).d(), C5.c.c(A.a(B5.d.class, Executor.class)).f(new C5.g() { // from class: D5.h
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return k.INSTANCE;
            }
        }).d());
    }
}
