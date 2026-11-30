package p1;

import androidx.collection.a1;
import androidx.collection.q0;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aK\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007H\u0000¢\u0006\u0004\b\f\u0010\r\u001aE\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "Landroidx/collection/a1;", "Landroidx/collection/q0;", "e", "(Landroidx/collection/a1;)Landroidx/collection/q0;", "", "K", "Lkotlin/Function1;", "selector", "d", "(Landroidx/collection/a1;Lkotlin/jvm/functions/Function1;)Landroidx/collection/a1;", "", "a", "(Landroidx/collection/a1;Lkotlin/jvm/functions/Function1;)Z", "", "c", "(Landroidx/collection/q0;Lkotlin/jvm/functions/Function1;)V", "b", "(Landroidx/collection/q0;)Ljava/lang/Object;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\nandroidx/compose/runtime/collection/ExtensionsKt\n+ 2 ObjectList.kt\nandroidx/collection/ObjectList\n+ 3 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n36#1:80\n37#1:87\n287#2,4:73\n292#2:79\n287#2,6:81\n287#2,4:88\n292#2:94\n287#2,6:95\n287#2,4:101\n292#2:107\n919#3,2:77\n919#3,2:92\n919#3,2:105\n1#4:108\n1010#5,2:109\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\nandroidx/compose/runtime/collection/ExtensionsKt\n*L\n29#1:80\n29#1:87\n24#1:73,4\n24#1:79\n29#1:81,6\n31#1:88,4\n31#1:94\n36#1:95,6\n42#1:101,4\n42#1:107\n24#1:77,2\n31#1:92,2\n42#1:105,2\n64#1:109,2\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: p1.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class C0253a<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f21056a;

        public C0253a(Function1 function1) {
            this.f21056a = function1;
        }

        @Override // java.util.Comparator
        public final int compare(T t5, T t6) {
            Function1 function1 = this.f21056a;
            return ComparisonsKt.compareValues((Comparable) function1.invoke(t5), (Comparable) function1.invoke(t6));
        }
    }

    public static final <T, K extends Comparable<? super K>> boolean a(@NotNull a1<T> a1Var, @NotNull Function1<? super T, ? extends K> function1) {
        if (a1Var.get_size() <= 1) {
            return true;
        }
        Comparable comparable = (Comparable) function1.invoke(a1Var.d(0));
        if (comparable == null) {
            return false;
        }
        int i6 = a1Var.get_size();
        int i7 = 1;
        while (i7 < i6) {
            Comparable comparable2 = (Comparable) function1.invoke(a1Var.d(i7));
            if (comparable2 == null || comparable.compareTo(comparable2) > 0) {
                return false;
            }
            i7++;
            comparable = comparable2;
        }
        return true;
    }

    public static final <T> T b(@NotNull q0<T> q0Var) {
        if (q0Var.g()) {
            throw new NoSuchElementException("List is empty.");
        }
        int i6 = q0Var.get_size() - 1;
        T tD = q0Var.d(i6);
        q0Var.B(i6);
        return tD;
    }

    public static final <T, K extends Comparable<? super K>> void c(@NotNull q0<T> q0Var, @NotNull Function1<? super T, ? extends K> function1) {
        List<T> listT = q0Var.t();
        if (listT.size() > 1) {
            CollectionsKt.sortWith(listT, new C0253a(function1));
        }
    }

    @NotNull
    public static final <T, K extends Comparable<? super K>> a1<T> d(@NotNull a1<T> a1Var, @NotNull Function1<? super T, ? extends K> function1) {
        if (a(a1Var, function1)) {
            return a1Var;
        }
        q0 q0VarE = e(a1Var);
        c(q0VarE, function1);
        return q0VarE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> q0<T> e(@NotNull a1<T> a1Var) {
        q0<T> q0Var = (q0<T>) new q0(a1Var.get_size());
        Object[] objArr = a1Var.content;
        int i6 = a1Var._size;
        for (int i7 = 0; i7 < i6; i7++) {
            q0Var.n(objArr[i7]);
        }
        return q0Var;
    }
}
