package k3;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u0012\u0004\u0012\u00020\t0\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "Lk3/k;", "Lk3/w0;", "typefaceRequest", "Lk3/h;", "asyncTypefaceCache", "Lk3/k0;", "platformFontLoader", "Lkotlin/Function1;", "", "createDefaultTypeface", "Lkotlin/Pair;", "b", "(Ljava/util/List;Lk3/w0;Lk3/h;Lk3/k0;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapterKt\n+ 2 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n+ 3 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n434#2:445\n435#2,7:447\n434#2:455\n435#2,7:457\n35#3:446\n35#3:456\n1#4:454\n1#4:464\n1#4:465\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapterKt\n*L\n196#1:445\n196#1:447,7\n213#1:455\n213#1:457,7\n196#1:446\n213#1:456\n196#1:454\n213#1:465\n*E\n"})
public final class v {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Pair<List<k>, Object> b(List<? extends k> list, TypefaceRequest typefaceRequest, h hVar, k0 k0Var, Function1<? super TypefaceRequest, ? extends Object> function1) {
        Object objInvoke;
        Object objInvoke2;
        Object obj;
        Object result;
        int size = list.size();
        List listMutableListOf = null;
        for (int i6 = 0; i6 < size; i6++) {
            k kVar = list.get(i6);
            int loadingStrategy = kVar.getLoadingStrategy();
            w.Companion companion = w.INSTANCE;
            if (w.e(loadingStrategy, companion.b())) {
                synchronized (hVar.cacheLock) {
                    try {
                        h.Key key = new h.Key(kVar, k0Var.getCacheKey());
                        h.a aVar = (h.a) hVar.resultCache.get(key);
                        if (aVar == null) {
                            aVar = (h.a) hVar.permanentCache.e(key);
                        }
                        if (aVar != null) {
                            objInvoke2 = aVar.getResult();
                        } else {
                            Unit unit = Unit.INSTANCE;
                            try {
                                objInvoke = k0Var.c(kVar);
                            } catch (Exception unused) {
                                objInvoke = function1.invoke(typefaceRequest);
                            }
                            Object obj2 = objInvoke;
                            h.f(hVar, kVar, k0Var, obj2, false, 8, null);
                            objInvoke2 = obj2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objInvoke2 == null) {
                    objInvoke2 = function1.invoke(typefaceRequest);
                }
                return TuplesKt.to(listMutableListOf, a0.a(typefaceRequest.getFontSynthesis(), objInvoke2, kVar, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
            }
            if (w.e(loadingStrategy, companion.c())) {
                synchronized (hVar.cacheLock) {
                    try {
                        h.Key key2 = new h.Key(kVar, k0Var.getCacheKey());
                        h.a aVar2 = (h.a) hVar.resultCache.get(key2);
                        if (aVar2 == null) {
                            aVar2 = (h.a) hVar.permanentCache.e(key2);
                        }
                        if (aVar2 != null) {
                            result = aVar2.getResult();
                        } else {
                            Unit unit2 = Unit.INSTANCE;
                            try {
                                Result.Companion companion2 = Result.Companion;
                                obj = Result.constructor-impl(k0Var.c(kVar));
                            } catch (Throwable th2) {
                                Result.Companion companion3 = Result.Companion;
                                obj = Result.constructor-impl(ResultKt.createFailure(th2));
                            }
                            Object obj3 = Result.isFailure-impl(obj) ? null : obj;
                            h.f(hVar, kVar, k0Var, obj3, false, 8, null);
                            result = obj3;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (result != null) {
                    return TuplesKt.to(listMutableListOf, a0.a(typefaceRequest.getFontSynthesis(), result, kVar, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
                }
            } else {
                if (!w.e(loadingStrategy, companion.a())) {
                    throw new IllegalStateException("Unknown font type " + kVar);
                }
                h.a aVarD = hVar.d(kVar, k0Var);
                if (aVarD != null) {
                    if (!h.a.e(aVarD.getResult()) && aVarD.getResult() != null) {
                        return TuplesKt.to(listMutableListOf, a0.a(typefaceRequest.getFontSynthesis(), aVarD.getResult(), kVar, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
                    }
                } else if (listMutableListOf == null) {
                    listMutableListOf = CollectionsKt.mutableListOf(new k[]{kVar});
                } else {
                    listMutableListOf.add(kVar);
                }
            }
        }
        return TuplesKt.to(listMutableListOf, function1.invoke(typefaceRequest));
    }
}
