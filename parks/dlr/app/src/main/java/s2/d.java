package s2;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.j;
import z2.k2;
import z2.l2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ls2/a;", "connection", "Ls2/b;", "dispatcher", "Lz2/j;", "c", "(Ls2/a;Ls2/b;)Lz2/j;", "Lz2/k2;", "T", "b", "(Lz2/k2;)Lz2/k2;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/k2;", "T", "it", "", "a", "(Lz2/k2;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<T> f21713l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Ref.ObjectRef<T> objectRef) {
            super(1);
            this.f21713l = objectRef;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Boolean; */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(k2 k2Var) {
            boolean z5;
            if (k2Var.getNode().getIsAttached()) {
                this.f21713l.element = k2Var;
                z5 = false;
            } else {
                z5 = true;
            }
            return Boolean.valueOf(z5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends k2> T b(T t5) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        l2.d(t5, new a(objectRef));
        return (T) objectRef.element;
    }

    @NotNull
    public static final j c(@NotNull s2.a aVar, @Nullable b bVar) {
        return new c(aVar, bVar);
    }
}
