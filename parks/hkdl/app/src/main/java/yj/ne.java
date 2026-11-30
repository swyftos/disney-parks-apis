package yj;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ne extends r4<RecyclerView> {
    public final b j;
    public int k;
    public int l;

    public static final class a extends Lambda implements Function1<RecyclerView, Unit> {
        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            RecyclerView recyclerView = (RecyclerView) obj;
            Intrinsics.checkNotNullParameter(recyclerView, "$this$forView");
            recyclerView.B1(ne.this.j);
            return Unit.INSTANCE;
        }
    }

    public static final class b extends RecyclerView.v {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.v
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            ne neVar = ne.this;
            neVar.k += i;
            neVar.l += i2;
            neVar.l(new r4.a(neVar));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne(final RecyclerView recyclerView, ej.f fVar) {
        super(recyclerView, fVar);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(fVar, "debouncer");
        this.j = new b();
        recyclerView.post(new Runnable() { // from class: yj.me
            @Override // java.lang.Runnable
            public final void run() {
                ne.n(recyclerView, this);
            }
        });
    }

    public static final void n(RecyclerView recyclerView, ne neVar) {
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        Intrinsics.checkNotNullParameter(neVar, "this$0");
        recyclerView.w(neVar.j);
        neVar.l(new r4.a(neVar));
    }

    @Override // qi.a
    public final void d() {
        l(new a());
    }

    @Override // qi.a
    /* JADX INFO: renamed from: e */
    public final int getViewScrollX() {
        return this.k;
    }

    @Override // qi.a
    public final int f() {
        return this.l;
    }
}
