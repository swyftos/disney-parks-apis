package p032kotlin.reflect.jvm.internal;

import Ka.l;
import Qa.d;
import Qa.f;
import Qa.q;
import Qa.s;
import Ra.a;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.w;

/* JADX INFO: compiled from: caches.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a=\u0010\u0013\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a=\u0010\u0015\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014\"*\u0010\u0018\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u0017*\u0004\u0018\u00010\u00000\u00000\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019\"\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019\"<\u0010!\u001a*\u0012&\u0012$\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u00100\u001fj\u0002` \u0012\u0004\u0012\u00020\u00120\u001e0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0019*0\b\u0002\u0010\"\"\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u00100\u001f2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u00100\u001f¨\u0006#"}, d2 = {"", "T", "Ljava/lang/Class;", "jClass", "Lkotlin/reflect/jvm/internal/KClassImpl;", "getOrCreateKotlinClass", "(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/KClassImpl;", "LQa/f;", "getOrCreateKotlinPackage", "(Ljava/lang/Class;)LQa/f;", "Lza/G;", "clearCaches", "()V", "", "LQa/s;", "arguments", "", "isMarkedNullable", "LQa/q;", "getOrCreateKType", "(Ljava/lang/Class;Ljava/util/List;Z)LQa/q;", "getOrCreateKTypeWithTypeArguments", "Lkotlin/reflect/jvm/internal/CacheByClass;", "kotlin.jvm.PlatformType", "K_CLASS_CACHE", "Lkotlin/reflect/jvm/internal/CacheByClass;", "Lkotlin/reflect/jvm/internal/KPackageImpl;", "K_PACKAGE_CACHE", "CACHE_FOR_BASE_CLASSIFIERS", "CACHE_FOR_NULLABLE_BASE_CLASSIFIERS", "Ljava/util/concurrent/ConcurrentHashMap;", "Lza/q;", "Lkotlin/reflect/jvm/internal/Key;", "CACHE_FOR_GENERIC_CLASSIFIERS", "Key", "kotlin-reflection"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class CachesKt {
    private static final CacheByClass<KClassImpl<? extends Object>> K_CLASS_CACHE = CacheByClassKt.createCache(new l() { // from class: kotlin.reflect.jvm.internal.CachesKt$$Lambda$0
        @Override // Ka.l
        public Object invoke(Object obj) {
            return CachesKt.K_CLASS_CACHE$lambda$0((Class) obj);
        }
    });
    private static final CacheByClass<KPackageImpl> K_PACKAGE_CACHE = CacheByClassKt.createCache(new l() { // from class: kotlin.reflect.jvm.internal.CachesKt$$Lambda$1
        @Override // Ka.l
        public Object invoke(Object obj) {
            return CachesKt.K_PACKAGE_CACHE$lambda$1((Class) obj);
        }
    });
    private static final CacheByClass<q> CACHE_FOR_BASE_CLASSIFIERS = CacheByClassKt.createCache(new l() { // from class: kotlin.reflect.jvm.internal.CachesKt$$Lambda$2
        @Override // Ka.l
        public Object invoke(Object obj) {
            return CachesKt.CACHE_FOR_BASE_CLASSIFIERS$lambda$2((Class) obj);
        }
    });
    private static final CacheByClass<q> CACHE_FOR_NULLABLE_BASE_CLASSIFIERS = CacheByClassKt.createCache(new l() { // from class: kotlin.reflect.jvm.internal.CachesKt$$Lambda$3
        @Override // Ka.l
        public Object invoke(Object obj) {
            return CachesKt.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS$lambda$3((Class) obj);
        }
    });
    private static final CacheByClass<ConcurrentHashMap<p079za.q<List<s>, Boolean>, q>> CACHE_FOR_GENERIC_CLASSIFIERS = CacheByClassKt.createCache(new l() { // from class: kotlin.reflect.jvm.internal.CachesKt$$Lambda$4
        @Override // Ka.l
        public Object invoke(Object obj) {
            return CachesKt.CACHE_FOR_GENERIC_CLASSIFIERS$lambda$4((Class) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final q CACHE_FOR_BASE_CLASSIFIERS$lambda$2(Class it) {
        C1346t.f(it, "it");
        return a.b(getOrCreateKotlinClass(it), C1321q.k(), false, C1321q.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap CACHE_FOR_GENERIC_CLASSIFIERS$lambda$4(Class it) {
        C1346t.f(it, "it");
        return new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q CACHE_FOR_NULLABLE_BASE_CLASSIFIERS$lambda$3(Class it) {
        C1346t.f(it, "it");
        return a.b(getOrCreateKotlinClass(it), C1321q.k(), true, C1321q.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KClassImpl K_CLASS_CACHE$lambda$0(Class it) {
        C1346t.f(it, "it");
        return new KClassImpl(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KPackageImpl K_PACKAGE_CACHE$lambda$1(Class it) {
        C1346t.f(it, "it");
        return new KPackageImpl(it);
    }

    public static final void clearCaches() {
        K_CLASS_CACHE.clear();
        K_PACKAGE_CACHE.clear();
        CACHE_FOR_BASE_CLASSIFIERS.clear();
        CACHE_FOR_NULLABLE_BASE_CLASSIFIERS.clear();
        CACHE_FOR_GENERIC_CLASSIFIERS.clear();
    }

    public static final <T> q getOrCreateKType(Class<T> jClass, List<s> arguments, boolean z) {
        C1346t.f(jClass, "jClass");
        C1346t.f(arguments, "arguments");
        if (arguments.isEmpty()) {
            return z ? CACHE_FOR_NULLABLE_BASE_CLASSIFIERS.get(jClass) : CACHE_FOR_BASE_CLASSIFIERS.get(jClass);
        }
        return getOrCreateKTypeWithTypeArguments(jClass, arguments, z);
    }

    private static final <T> q getOrCreateKTypeWithTypeArguments(Class<T> cls, List<s> list, boolean z) {
        ConcurrentHashMap<p079za.q<List<s>, Boolean>, q> concurrentHashMap = CACHE_FOR_GENERIC_CLASSIFIERS.get(cls);
        p079za.q<List<s>, Boolean> qVarA = w.a(list, Boolean.valueOf(z));
        q qVar = concurrentHashMap.get(qVarA);
        if (qVar == null) {
            q qVarB = a.b(getOrCreateKotlinClass(cls), list, z, C1321q.k());
            q qVarPutIfAbsent = concurrentHashMap.putIfAbsent(qVarA, qVarB);
            qVar = qVarPutIfAbsent == null ? qVarB : qVarPutIfAbsent;
        }
        C1346t.e(qVar, "getOrPut(...)");
        return qVar;
    }

    public static final <T> KClassImpl<T> getOrCreateKotlinClass(Class<T> jClass) {
        C1346t.f(jClass, "jClass");
        d dVar = K_CLASS_CACHE.get(jClass);
        C1346t.d(dVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (KClassImpl) dVar;
    }

    public static final <T> f getOrCreateKotlinPackage(Class<T> jClass) {
        C1346t.f(jClass, "jClass");
        return K_PACKAGE_CACHE.get(jClass);
    }
}
