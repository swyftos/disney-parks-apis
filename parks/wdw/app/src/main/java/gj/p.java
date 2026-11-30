package gj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0014"}, d2 = {"Lgj/p;", "T", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lgj/j;", "instanceCreator", "a", "(Lgj/j;)Ljava/lang/Object;", "item", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Ljava/lang/Object;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "Lgj/r;", "Lgj/r;", "recyclerIn", "recyclerOut", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final r<T> recyclerIn = new r<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final r<T> recyclerOut = new r<>();

    public final synchronized T a(j<T> instanceCreator) {
        T tA;
        try {
            Intrinsics.checkNotNullParameter(instanceCreator, "instanceCreator");
            q<T> qVarA = this.recyclerOut.a();
            tA = qVarA.a();
            if (tA == null) {
                tA = instanceCreator.create();
                qVarA.c(tA);
            }
            this.recyclerIn.b(qVarA);
        } catch (Throwable th2) {
            throw th2;
        }
        return tA;
    }

    public final synchronized void b(T item) {
        q<T> qVarA = this.recyclerIn.a();
        qVarA.c(item);
        this.recyclerOut.b(qVarA);
    }

    @NotNull
    public String toString() {
        return "Recycler{in=" + this.recyclerIn + ", out=" + this.recyclerOut + '}';
    }
}
