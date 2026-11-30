package g2;

import android.view.KeyEvent;
import androidx.collection.q0;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v2.RotaryScrollEvent;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b`\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH&¢\u0006\u0004\b\u0017\u0010\u0011J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001cH&¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\u00020\u00062\u0006\u0010#\u001a\u00020&2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001cH&¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000bH&¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020,H&¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000fH&¢\u0006\u0004\b/\u0010\u0011R\u0014\u00103\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000205048&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u001e\u0010@\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010+R\u001c\u0010E\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010Dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006FÀ\u0006\u0001"}, d2 = {"Lg2/l;", "Lg2/i;", "Landroidx/compose/ui/focus/d;", "focusDirection", "Lh2/g;", "previouslyFocusedRect", "", "a", "(Landroidx/compose/ui/focus/d;Lh2/g;)Z", "focusedRect", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusTargetNode;", "onFound", "l", "(ILh2/g;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "", "u", "()V", "force", "refreshFocusEvents", "clearOwnerFocus", "j", "(ZZZI)Z", "b", "t", "()Lh2/g;", "Lr2/b;", "keyEvent", "Lkotlin/Function0;", "onFocusedItem", "r", "(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z", "c", "(Landroid/view/KeyEvent;)Z", "Lv2/b;", NotificationCompat.CATEGORY_EVENT, "p", "(Lv2/b;Lkotlin/jvm/functions/Function0;)Z", "Lq2/c;", "h", "(Lq2/c;Lkotlin/jvm/functions/Function0;)Z", "node", "q", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Lg2/e;", "g", "(Lg2/e;)V", "e", "Landroidx/compose/ui/e;", "f", "()Landroidx/compose/ui/e;", "modifier", "Landroidx/collection/q0;", "Lg2/h;", "v", "()Landroidx/collection/q0;", "listeners", "Lg2/q;", "s", "()Lg2/q;", "rootState", "d", "()Landroidx/compose/ui/focus/FocusTargetNode;", "m", "activeFocusTargetNode", "i", "()Z", "setFocusCaptured", "(Z)V", "isFocusCaptured", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface l extends i {

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f11565l = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m60invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean n(l lVar, KeyEvent keyEvent, Function0 function0, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w");
        }
        if ((i6 & 2) != 0) {
            function0 = a.f11565l;
        }
        return lVar.r(keyEvent, function0);
    }

    boolean a(@Nullable androidx.compose.ui.focus.d focusDirection, @Nullable h2.g previouslyFocusedRect);

    void b();

    boolean c(@NotNull KeyEvent keyEvent);

    @Nullable
    FocusTargetNode d();

    void e();

    @NotNull
    androidx.compose.ui.e f();

    void g(@NotNull e node);

    boolean h(@NotNull q2.c event, @NotNull Function0<Boolean> onFocusedItem);

    boolean i();

    boolean j(boolean force, boolean refreshFocusEvents, boolean clearOwnerFocus, int focusDirection);

    @Nullable
    Boolean l(int focusDirection, @Nullable h2.g focusedRect, @NotNull Function1<? super FocusTargetNode, Boolean> onFound);

    void m(@Nullable FocusTargetNode focusTargetNode);

    boolean p(@NotNull RotaryScrollEvent event, @NotNull Function0<Boolean> onFocusedItem);

    void q(@NotNull FocusTargetNode node);

    boolean r(@NotNull KeyEvent keyEvent, @NotNull Function0<Boolean> onFocusedItem);

    @NotNull
    q s();

    @Nullable
    h2.g t();

    void u();

    @NotNull
    q0<h> v();
}
