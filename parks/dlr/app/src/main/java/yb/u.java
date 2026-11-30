package yb;

import android.view.View;
import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\r\"\u0004\b\u000b\u0010\u000e¨\u0006\u000f"}, d2 = {"Lyb/u;", "Lyb/d;", "Landroid/view/View;", "view", "Lkotlinx/coroutines/w0;", "Lyb/k;", "job", "<init>", "(Landroid/view/View;Lkotlinx/coroutines/w0;)V", "a", "Landroid/view/View;", "b", "Lkotlinx/coroutines/w0;", "()Lkotlinx/coroutines/w0;", "(Lkotlinx/coroutines/w0;)V", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class u implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final View view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private volatile w0<? extends k> job;

    public u(@NotNull View view, @NotNull w0<? extends k> w0Var) {
        this.view = view;
        this.job = w0Var;
    }

    @Override // yb.d
    @NotNull
    public w0<k> a() {
        return this.job;
    }

    public void b(@NotNull w0<? extends k> w0Var) {
        this.job = w0Var;
    }
}
