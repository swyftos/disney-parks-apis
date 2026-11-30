package yb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Lyb/b;", "Lyb/q;", "Lkotlinx/coroutines/f2;", "job", "e", "(Lkotlinx/coroutines/f2;)Lkotlinx/coroutines/f2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlinx/coroutines/f2;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@JvmInline
public final class b implements q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final f2 job;

    private /* synthetic */ b(f2 f2Var) {
        this.job = f2Var;
    }

    public static final /* synthetic */ b d(f2 f2Var) {
        return new b(f2Var);
    }

    @NotNull
    public static f2 e(@NotNull f2 f2Var) {
        return f2Var;
    }

    public static boolean f(f2 f2Var, Object obj) {
        return (obj instanceof b) && Intrinsics.areEqual(f2Var, ((b) obj).getJob());
    }

    public static int g(f2 f2Var) {
        return f2Var.hashCode();
    }

    public static String h(f2 f2Var) {
        return "BaseRequestDelegate(job=" + f2Var + ')';
    }

    public boolean equals(Object other) {
        return f(this.job, other);
    }

    public int hashCode() {
        return g(this.job);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final /* synthetic */ f2 getJob() {
        return this.job;
    }

    public String toString() {
        return h(this.job);
    }
}
