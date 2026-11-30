package androidx.view;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/e;", "Landroidx/lifecycle/b0;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/lifecycle/r;", "generatedAdapters", "<init>", "([Landroidx/lifecycle/r;)V", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", "event", ResidentOffersDataFactory.EMPTY_STRING, "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "a", "[Landroidx/lifecycle/r;", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements b0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final r[] generatedAdapters;

    public e(@NotNull r[] rVarArr) {
        Intrinsics.checkNotNullParameter(rVarArr, "generatedAdapters");
        this.generatedAdapters = rVarArr;
    }

    @Override // androidx.view.b0
    public void onStateChanged(@NotNull e0 source, @NotNull u.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        q0 q0Var = new q0();
        for (r rVar : this.generatedAdapters) {
            rVar.callMethods(source, event, false, q0Var);
        }
        for (r rVar2 : this.generatedAdapters) {
            rVar2.callMethods(source, event, true, q0Var);
        }
    }
}
