package yb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lyb/o;", "Lyb/d;", "Lkotlinx/coroutines/w0;", "Lyb/k;", "job", "<init>", "(Lkotlinx/coroutines/w0;)V", "a", "Lkotlinx/coroutines/w0;", "()Lkotlinx/coroutines/w0;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class o implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final w0<k> job;

    /* JADX WARN: Multi-variable type inference failed */
    public o(@NotNull w0<? extends k> w0Var) {
        this.job = w0Var;
    }

    @Override // yb.d
    @NotNull
    public w0<k> a() {
        return this.job;
    }
}
