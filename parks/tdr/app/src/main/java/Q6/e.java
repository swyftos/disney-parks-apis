package Q6;

import Ka.p;
import S6.Library;
import V6.l;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import za.G;

/* JADX INFO: compiled from: LibsConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0011\b\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R:\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R0\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b\u0019\u00101\"\u0004\b2\u00103R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b\b\u00107\"\u0004\b8\u00109¨\u0006:"}, d2 = {"LQ6/e;", "", "<init>", "()V", "Lkotlin/Function2;", "LS6/a;", "LQ6/d;", "LV6/l;", "b", "LKa/p;", "c", "()LKa/p;", "setLibsItemInterceptor", "(LKa/p;)V", "libsItemInterceptor", "Landroidx/recyclerview/widget/RecyclerView$m;", "Landroidx/recyclerview/widget/RecyclerView$m;", "a", "()Landroidx/recyclerview/widget/RecyclerView$m;", "setItemAnimator", "(Landroidx/recyclerview/widget/RecyclerView$m;)V", "itemAnimator", "Lkotlin/Function1;", "Landroid/widget/TextView;", "Lza/G;", "d", "LKa/l;", "f", "()LKa/l;", "setPostTextAction", "(LKa/l;)V", "postTextAction", "LQ6/e$a;", "listener", "LQ6/e$a;", "e", "()LQ6/e$a;", "setListener", "(LQ6/e$a;)V", "LQ6/e$c;", "uiListener", "LQ6/e$c;", "g", "()LQ6/e$c;", "setUiListener", "(LQ6/e$c;)V", "LQ6/e$b;", "libsRecyclerViewListener", "LQ6/e$b;", "()LQ6/e$b;", "setLibsRecyclerViewListener", "(LQ6/e$b;)V", "LQ6/a;", "libTaskCallback", "LQ6/a;", "()LQ6/a;", "setLibTaskCallback", "(LQ6/a;)V", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class e {
    public static final e a = new e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static p<? super Library, ? super d, ? extends l<?>> libsItemInterceptor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static RecyclerView.m itemAnimator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static Ka.l<? super TextView, G> postTextAction;

    /* JADX INFO: compiled from: LibsConfiguration.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LQ6/e$a;", "", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface a {
    }

    /* JADX INFO: compiled from: LibsConfiguration.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LQ6/e$b;", "", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface b {
    }

    /* JADX INFO: compiled from: LibsConfiguration.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LQ6/e$c;", "", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface c {
    }

    private e() {
    }

    public final RecyclerView.m a() {
        return itemAnimator;
    }

    public final Q6.a b() {
        return null;
    }

    public final p<Library, d, l<?>> c() {
        return libsItemInterceptor;
    }

    public final b d() {
        return null;
    }

    public final a e() {
        return null;
    }

    public final Ka.l<TextView, G> f() {
        return postTextAction;
    }

    public final c g() {
        return null;
    }
}
