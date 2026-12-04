package kotlin;

import android.content.Context;
import androidx.p005lifecycle.InterfaceC0867m;
import androidx.p005lifecycle.M;
import androidx.view.OnBackPressedDispatcher;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: compiled from: NavHostController.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LO1/u;", "LO1/m;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/lifecycle/m;", "owner", "Lza/G;", "j0", "(Landroidx/lifecycle/m;)V", "Landroidx/activity/OnBackPressedDispatcher;", "dispatcher", "k0", "(Landroidx/activity/OnBackPressedDispatcher;)V", "", "enabled", "t", "(Z)V", "Landroidx/lifecycle/M;", "viewModelStore", "l0", "(Landroidx/lifecycle/M;)V", "navigation-runtime_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public class u extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context) {
        super(context);
        t.f(context, "context");
    }

    @Override // kotlin.m
    public final void j0(InterfaceC0867m owner) {
        t.f(owner, "owner");
        super.j0(owner);
    }

    @Override // kotlin.m
    public final void k0(OnBackPressedDispatcher dispatcher) {
        t.f(dispatcher, "dispatcher");
        super.k0(dispatcher);
    }

    @Override // kotlin.m
    public final void l0(M viewModelStore) {
        t.f(viewModelStore, "viewModelStore");
        super.l0(viewModelStore);
    }

    @Override // kotlin.m
    public final void t(boolean enabled) {
        super.t(enabled);
    }
}
