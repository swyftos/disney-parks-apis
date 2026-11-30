package e;

import androidx.core.app.NotificationCompat;
import androidx.p000activity.BackEventCompat;
import androidx.p000activity.o0;
import b9.e;
import b9.g;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000f\u0010\u001bR$\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Le/a;", "", "Lb9/g;", "info", "<init>", "(Lb9/g;)V", "Landroidx/activity/e;", NotificationCompat.CATEGORY_EVENT, "", "g", "(Landroidx/activity/e;)V", "f", "e", "()V", "d", "a", "Lb9/g;", "getInfo", "()Lb9/g;", "Landroidx/activity/o0;", "b", "Landroidx/activity/o0;", "()Landroidx/activity/o0;", "onBackPressedCallback", "Lb9/e;", "c", "Lb9/e;", "()Lb9/e;", "navigationEventHandler", "", "value", "()Z", "h", "(Z)V", "isBackEnabled", "activity-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g info;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final o0 onBackPressedCallback = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e<g> navigationEventHandler;

    /* JADX INFO: renamed from: e.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"e/a$a", "Lb9/e;", "Lb9/g;", "Lb9/b;", NotificationCompat.CATEGORY_EVENT, "", "r", "(Lb9/b;)V", "q", "p", "()V", "o", "activity-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0144a extends e<g> {
        C0144a(g gVar) {
            super(gVar, false);
        }

        protected void o() {
            a.this.d();
        }

        protected void p() {
            a.this.e();
        }

        protected void q(b9.b event) {
            a.this.f(new BackEventCompat(event));
        }

        protected void r(b9.b event) {
            a.this.g(new BackEventCompat(event));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"e/a$b", "Landroidx/activity/o0;", "Landroidx/activity/e;", "backEvent", "", "handleOnBackStarted", "(Landroidx/activity/e;)V", "handleOnBackProgressed", "handleOnBackPressed", "()V", "handleOnBackCancelled", "activity-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends o0 {
        b() {
            super(false);
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackCancelled() {
            a.this.d();
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackPressed() {
            a.this.e();
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackProgressed(BackEventCompat backEvent) {
            a.this.f(backEvent);
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackStarted(BackEventCompat backEvent) {
            a.this.g(backEvent);
        }
    }

    public a(@NotNull g gVar) {
        this.info = gVar;
        this.navigationEventHandler = new C0144a(gVar);
    }

    @NotNull
    public final e<g> a() {
        return this.navigationEventHandler;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final o0 getOnBackPressedCallback() {
        return this.onBackPressedCallback;
    }

    public boolean c() {
        return this.onBackPressedCallback.getIsEnabled() && this.navigationEventHandler.m();
    }

    public void d() {
    }

    public abstract void e();

    public void f(@NotNull BackEventCompat event) {
    }

    public void g(@NotNull BackEventCompat event) {
    }

    public void h(boolean z5) {
        this.onBackPressedCallback.setEnabled(z5);
        this.navigationEventHandler.x(z5);
    }
}
