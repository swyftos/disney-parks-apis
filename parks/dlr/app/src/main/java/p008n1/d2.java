package p008n1;

import androidx.collection.a1;
import androidx.collection.q0;
import androidx.collection.t0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1.b;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003J\u001f\u0010\r\u001a\u0004\u0018\u00010\u00062\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u000f2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0019\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\u0004\u0012\u00020\u00060\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R(\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001b"}, d2 = {"Ln1/d2;", "", "<init>", "()V", "Ln1/u1;", "content", "Ln1/e2;", "nestedContent", "", "b", "(Ln1/u1;Ln1/e2;)V", "c", "key", "e", "(Ln1/u1;)Ln1/e2;", "", "d", "(Ln1/u1;)Z", "Ln1/x1;", "reference", "f", "(Ln1/x1;)V", "Lp1/b;", "a", "Landroidx/collection/t0;", "contentMap", "containerMap", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/NestedContentMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MultiValueMap.kt\nandroidx/compose/runtime/collection/MultiValueMap\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,1903:1\n1#2:1904\n118#3,4:1905\n123#3,4:1915\n287#4,6:1909\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/NestedContentMap\n*L\n1892#1:1905,4\n1892#1:1915,4\n1892#1:1909,6\n*E\n"})
final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<Object, Object> contentMap = b.e(null, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<Object, Object> containerMap = b.e(null, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(x1 x1Var, e2 e2Var) {
        return Intrinsics.areEqual(e2Var.getContainer(), x1Var);
    }

    public final void b(@NotNull u1<Object> content, @NotNull e2 nestedContent) {
        b.a(this.contentMap, content, nestedContent);
        b.a(this.containerMap, nestedContent.getContainer(), content);
    }

    public final void c() {
        b.c(this.contentMap);
        b.c(this.containerMap);
    }

    public final boolean d(@NotNull u1<Object> key) {
        return b.f(this.contentMap, key);
    }

    @Nullable
    public final e2 e(@NotNull u1<Object> key) {
        e2 e2Var = (e2) b.m(this.contentMap, key);
        if (b.j(this.contentMap)) {
            b.c(this.containerMap);
        }
        return e2Var;
    }

    public final void f(@NotNull final x1 reference) {
        Object objE = this.containerMap.e(reference);
        if (objE != null) {
            if (!(objE instanceof q0)) {
                Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                b.n(this.contentMap, (u1) objE, new Function1() { // from class: n1.c2
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(d2.g(reference, (e2) obj));
                    }
                });
                return;
            }
            a1 a1Var = (a1) objE;
            Object[] objArr = a1Var.content;
            int i6 = a1Var._size;
            for (int i7 = 0; i7 < i6; i7++) {
                Object obj = objArr[i7];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                b.n(this.contentMap, (u1) obj, new Function1() { // from class: n1.c2
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(d2.g(reference, (e2) obj2));
                    }
                });
            }
        }
    }
}
