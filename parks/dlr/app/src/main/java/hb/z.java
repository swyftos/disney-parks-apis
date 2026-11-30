package hb;

import apptentive.com.android.feedback.Apptentive;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ldc/r;", "logger", "Lkotlinx/coroutines/p0;", "c", "(Ldc/r;)Lkotlinx/coroutines/p0;", "Lhb/h$a;", "Lhb/w$a;", "options", "f", "(Lhb/h$a;Lhb/w$a;)Lhb/h$a;", "e", "(Lhb/h$a;)Lhb/h$a;", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nRealImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealImageLoader.kt\ncoil3/RealImageLoaderKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,309:1\n47#2,4:310\n149#3:314\n149#3:315\n157#3:316\n157#3:317\n165#3:318\n165#3:319\n165#3:320\n1068#4:321\n1068#4:330\n57#5,8:322\n57#5,8:331\n*S KotlinDebug\n*F\n+ 1 RealImageLoader.kt\ncoil3/RealImageLoaderKt\n*L\n233#1:310,4\n295#1:314\n296#1:315\n298#1:316\n299#1:317\n301#1:318\n302#1:319\n303#1:320\n261#1:321\n271#1:330\n262#1:322,8\n272#1:331,8\n*E\n"})
public final class z {

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"hb/z$a", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 RealImageLoader.kt\ncoil3/RealImageLoaderKt\n*L\n1#1,49:1\n233#2:50\n*E\n"})
    public static final class a extends AbstractCoroutineContextElement implements m0 {
        final /* synthetic */ okio.r f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m0.b bVar, okio.r rVar) {
            super(bVar);
            this.f = rVar;
        }

        public void handleException(CoroutineContext context, Throwable exception) {
            okio.r rVar = this.f;
            if (rVar != null) {
                okio.s.a(rVar, "RealImageLoader", exception);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 RealImageLoader.kt\ncoil3/RealImageLoaderKt\n*L\n1#1,328:1\n261#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((okio.i) t2).a()), Integer.valueOf(((okio.i) t).a()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 RealImageLoader.kt\ncoil3/RealImageLoaderKt\n*L\n1#1,328:1\n271#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((okio.f) t2).a()), Integer.valueOf(((okio.f) t).a()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p0 c(okio.r rVar) {
        return q0.a(b3.b((f2) null, 1, (Object) null).plus(new a(m0.e0, rVar)));
    }

    @NotNull
    public static final h.a e(@NotNull h.a aVar) {
        return aVar.k(new sb.f(), Reflection.getOrCreateKotlinClass(String.class)).k(new sb.d(), Reflection.getOrCreateKotlinClass(okio.g0.class)).j(new rb.b(), Reflection.getOrCreateKotlinClass(h0.class)).j(new rb.d(), Reflection.getOrCreateKotlinClass(h0.class)).h(new nb.k.a(), Reflection.getOrCreateKotlinClass(h0.class)).h(new nb.c.a(), Reflection.getOrCreateKotlinClass(byte[].class)).h(new nb.g.b(), Reflection.getOrCreateKotlinClass(h0.class));
    }

    @NotNull
    public static final h.a f(@NotNull h.a aVar, @NotNull w.Options options) {
        if (t.a(options)) {
            aVar.o(new Function0() { // from class: hb.x
                public final Object invoke() {
                    return z.g();
                }
            });
            aVar.n(new Function0() { // from class: hb.y
                public final Object invoke() {
                    return z.h();
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g() {
        KClass kClassType;
        List listSortedWith = CollectionsKt.sortedWith(okio.z.a.f(), new b());
        ArrayList arrayList = new ArrayList();
        int size = listSortedWith.size();
        for (int i = 0; i < size; i++) {
            okio.i iVar = (okio.i) listSortedWith.get(i);
            Intrinsics.checkNotNull(iVar, "null cannot be cast to non-null type coil3.util.FetcherServiceLoaderTarget<kotlin.Any>");
            nb.j.a aVarB = iVar.b();
            Pair pair = null;
            if (aVarB != null && (kClassType = iVar.type()) != null) {
                pair = TuplesKt.to(aVarB, kClassType);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h() {
        List listSortedWith = CollectionsKt.sortedWith(okio.z.a.e(), new c());
        ArrayList arrayList = new ArrayList();
        int size = listSortedWith.size();
        for (int i = 0; i < size; i++) {
            lb.i.a aVarB = ((okio.f) listSortedWith.get(i)).b();
            if (aVarB != null) {
                arrayList.add(aVarB);
            }
        }
        return arrayList;
    }
}
