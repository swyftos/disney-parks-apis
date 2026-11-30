package androidx.p000activity;

import androidx.core.app.NotificationCompat;
import b9.b;
import b9.e;
import b9.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0006H'¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u000f\u0010\bJ\u001b\u0010\u0015\u001a\u00020\u00062\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u00062\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0000¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010\u0005R\u001e\u0010'\u001a\f\u0012\b\u0012\u00060\u0010j\u0002`\u00110&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroidx/activity/o0;", "", "", "enabled", "<init>", "(Z)V", "", "remove", "()V", "Landroidx/activity/e;", "backEvent", "handleOnBackStarted", "(Landroidx/activity/e;)V", "handleOnBackProgressed", "handleOnBackPressed", "handleOnBackCancelled", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "addCloseable$activity", "(Ljava/lang/AutoCloseable;)V", "addCloseable", "removeCloseable$activity", "removeCloseable", "Lb9/g;", "info", "Landroidx/activity/o0$a;", "createNavigationEventHandler$activity", "(Lb9/g;)Landroidx/activity/o0$a;", "createNavigationEventHandler", "", "eventHandlers", "Ljava/util/List;", "value", "isEnabled", "Z", "()Z", "setEnabled", "Ljava/util/concurrent/CopyOnWriteArrayList;", "closeables", "Ljava/util/concurrent/CopyOnWriteArrayList;", "a", "activity"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class o0 {
    private boolean isEnabled;

    @NotNull
    private final List<a> eventHandlers = new ArrayList();

    @NotNull
    private final CopyOnWriteArrayList<AutoCloseable> closeables = new CopyOnWriteArrayList<>();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R*\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/activity/o0$a;", "Lb9/e;", "Lb9/g;", "Landroidx/activity/o0;", "onBackPressedCallback", "info", "<init>", "(Landroidx/activity/o0;Lb9/g;)V", "Lb9/b;", NotificationCompat.CATEGORY_EVENT, "", "r", "(Lb9/b;)V", "q", "p", "()V", "o", "h", "Landroidx/activity/o0;", "", "value", "i", "Z", "z", "()Z", "A", "(Z)V", "isLifecycleActive", "activity"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends e<g> {

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final o0 onBackPressedCallback;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private boolean isLifecycleActive;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull o0 o0Var, @NotNull g gVar) {
            super(gVar, o0Var.getIsEnabled());
            Intrinsics.checkNotNullParameter(o0Var, "onBackPressedCallback");
            Intrinsics.checkNotNullParameter(gVar, "info");
            this.onBackPressedCallback = o0Var;
            this.isLifecycleActive = true;
        }

        public final void A(boolean z5) {
            this.isLifecycleActive = z5;
            x(z5 && this.onBackPressedCallback.getIsEnabled());
        }

        protected void o() {
            this.onBackPressedCallback.handleOnBackCancelled();
        }

        protected void p() {
            this.onBackPressedCallback.handleOnBackPressed();
        }

        protected void q(@NotNull b event) {
            Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
            this.onBackPressedCallback.handleOnBackProgressed(new BackEventCompat(event));
        }

        protected void r(@NotNull b event) {
            Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
            this.onBackPressedCallback.handleOnBackStarted(new BackEventCompat(event));
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final boolean getIsLifecycleActive() {
            return this.isLifecycleActive;
        }
    }

    public o0(boolean z5) {
        this.isEnabled = z5;
    }

    public final void addCloseable$activity(@NotNull AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        this.closeables.add(closeable);
    }

    @NotNull
    public final a createNavigationEventHandler$activity(@NotNull g info) {
        Intrinsics.checkNotNullParameter(info, "info");
        a aVar = new a(this, info);
        this.eventHandlers.add(aVar);
        return aVar;
    }

    public void handleOnBackCancelled() {
    }

    public abstract void handleOnBackPressed();

    public void handleOnBackProgressed(@NotNull BackEventCompat backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
    }

    public void handleOnBackStarted(@NotNull BackEventCompat backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final void remove() throws Exception {
        Iterator<AutoCloseable> it = this.closeables.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            l0.a(it.next());
        }
        this.closeables.clear();
        Iterator<a> it2 = this.eventHandlers.iterator();
        while (it2.hasNext()) {
            it2.next().w();
        }
        this.eventHandlers.clear();
    }

    public final void removeCloseable$activity(@NotNull AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        this.closeables.remove(closeable);
    }

    public final void setEnabled(boolean z5) {
        this.isEnabled = z5;
        for (a aVar : this.eventHandlers) {
            aVar.x(aVar.getIsLifecycleActive() && z5);
        }
    }
}
