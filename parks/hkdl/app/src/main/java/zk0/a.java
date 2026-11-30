package zk0;

import android.view.View;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\rR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0005\u0010\r¨\u0006\u0014"}, d2 = {"Lzk0/a;", "", "<init>", "()V", "Lal0/b;", "a", "Lkotlin/Lazy;", "c", "()Lal0/b;", "rootViewsSpy", "", "Landroid/view/View;", "b", "()Ljava/util/List;", "getRootViews$annotations", "rootViews", "", "Lzk0/e;", "getOnRootViewsChangedListeners$annotations", "onRootViewsChangedListeners", "curtains_release"}, k = 1, mv = {1, 4, 1})
public final class a {
    public static final a b = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private static final Lazy rootViewsSpy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) C0180a.a);

    /* JADX INFO: renamed from: zk0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lal0/b;", "a", "()Lal0/b;"}, k = 3, mv = {1, 4, 1})
    static final class C0180a extends Lambda implements Function0<al0.b> {
        public static final C0180a a = new C0180a();

        C0180a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final al0.b invoke() {
            return al0.b.INSTANCE.a();
        }
    }

    private a() {
    }

    public static final List<e> a() {
        return b.c().c();
    }

    public static final List<View> b() {
        return b.c().b();
    }

    private final al0.b c() {
        return (al0.b) rootViewsSpy.getValue();
    }
}
