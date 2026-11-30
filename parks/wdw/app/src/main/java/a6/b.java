package a6;

import androidx.view.x1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.h0;
import n1.i4;
import n1.m;
import n1.w;
import n1.w2;
import n1.x2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"La6/b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroidx/lifecycle/x1;", "viewModelStoreOwner", "Ln1/x2;", "d", "(Landroidx/lifecycle/x1;)Ln1/x2;", "Ln1/w2;", "b", "Ln1/w2;", "LocalViewModelStoreOwner", "c", "(Ln1/m;I)Landroidx/lifecycle/x1;", "current", "lifecycle-viewmodel-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalViewModelStoreOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalViewModelStoreOwner.kt\nandroidx/lifecycle/viewmodel/compose/LocalViewModelStoreOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,50:1\n75#2:51\n*S KotlinDebug\n*F\n+ 1 LocalViewModelStoreOwner.kt\nandroidx/lifecycle/viewmodel/compose/LocalViewModelStoreOwner\n*L\n36#1:51\n*E\n"})
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final w2<x1> LocalViewModelStoreOwner = h0.h((i4) null, new Function0() { // from class: a6.a
        public final Object invoke() {
            return b.b();
        }
    }, 1, (Object) null);
    public static final int c = 0;

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x1 b() {
        return null;
    }

    @JvmName(name = "getCurrent")
    @Nullable
    public final x1 c(@Nullable m mVar, int i) {
        if (w.P()) {
            w.Y(-584162872, i, -1, "androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner.<get-current> (LocalViewModelStoreOwner.kt:35)");
        }
        x1 x1VarA = (x1) mVar.l(LocalViewModelStoreOwner);
        if (x1VarA == null) {
            mVar.s(1260197608);
            x1VarA = c.a(mVar, 0);
        } else {
            mVar.s(1260196492);
        }
        mVar.q();
        if (w.P()) {
            w.X();
        }
        return x1VarA;
    }

    @NotNull
    public final x2<x1> d(@NotNull x1 viewModelStoreOwner) {
        return LocalViewModelStoreOwner.d(viewModelStoreOwner);
    }
}
