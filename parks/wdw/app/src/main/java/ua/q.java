package ua;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Lua/q;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "workSpecId", "Landroidx/work/f;", "progress", "<init>", "(Ljava/lang/String;Landroidx/work/f;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Landroidx/work/f;", "()Landroidx/work/f;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String workSpecId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.p000work.f progress;

    public q(@NotNull String str, @NotNull androidx.p000work.f fVar) {
        Intrinsics.checkNotNullParameter(str, "workSpecId");
        Intrinsics.checkNotNullParameter(fVar, "progress");
        this.workSpecId = str;
        this.progress = fVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final androidx.p000work.f getProgress() {
        return this.progress;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getWorkSpecId() {
        return this.workSpecId;
    }
}
