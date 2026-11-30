package dr;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s0;
import androidx.lifecycle.s1;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ws.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0002J\u0015\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\tJ\u001d\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\tJ\r\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\tJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\tR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010)\u001a\u0010\u0012\f\u0012\n (*\u0004\u0018\u00010\n0\n0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R*\u0010.\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b3\u0010\t\u001a\u0004\b0\u00101\"\u0004\b2\u0010\rR\u001a\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010\u001aR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R(\u0010?\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b?\u0010<\u0012\u0004\bD\u0010\t\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006E"}, d2 = {"Ldr/g;", "Landroidx/lifecycle/r1;", "", "Landroidx/lifecycle/m0;", "Lfr/b;", "F", "()Landroidx/lifecycle/m0;", "", "onCleared", "()V", "Lws/i;", "event", "G", "(Lws/i;)V", "", "isLocationPermissionGranted", "", "partySize", "K", "(ZLjava/lang/Integer;)V", "E", "", "errorTitle", "errorMessage", "L", "(Ljava/lang/String;Ljava/lang/String;)V", "I", "J", "H", "Lpp/c;", "walkUpAnalyticsHelper", "Lpp/c;", "Laq/a;", "stateLiveData", "Laq/a;", "getStateLiveData$dinecheckin_release", "()Laq/a;", "Landroidx/lifecycle/r0;", "fetchWaitTimesRequest", "Landroidx/lifecycle/r0;", "kotlin.jvm.PlatformType", "fetchWaitTimesLiveData", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/s0;", "waitTimesObserver", "Landroidx/lifecycle/s0;", "waitTimesEvent", "Lws/i;", "getWaitTimesEvent", "()Lws/i;", "setWaitTimesEvent", "getWaitTimesEvent$annotations", "Lkotlin/Lazy;", "Lfr/b$a;", "errorBannerState", "Lkotlin/Lazy;", "", "affiliations", "Ljava/util/List;", "numAvailableFacilities", "Z", "selectedPartySize", "Ljava/lang/Integer;", "waitTimesSnapshotLocked", "getWaitTimesSnapshotLocked", "()Z", "setWaitTimesSnapshotLocked", "(Z)V", "getWaitTimesSnapshotLocked$annotations", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpListFragmentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListFragmentViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragmentViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,475:1\n1#2:476\n1563#3:477\n1634#3,3:478\n1056#3:481\n1056#3:482\n1056#3:483\n1869#3,2:484\n1869#3,2:486\n*S KotlinDebug\n*F\n+ 1 WalkUpListFragmentViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragmentViewModel\n*L\n245#1:477\n245#1:478,3\n273#1:481\n274#1:482\n275#1:483\n323#1:484,2\n367#1:486,2\n*E\n"})
public final class g extends r1 {
    private List<String> affiliations;
    private final Lazy<fr.b.a> errorBannerState;
    private final m0<i> fetchWaitTimesLiveData;
    private final r0<Integer> fetchWaitTimesRequest;
    private boolean isLocationPermissionGranted;
    private int numAvailableFacilities;
    private Integer selectedPartySize;
    private final aq.a<fr.b> stateLiveData;
    private i waitTimesEvent;
    private final s0<i> waitTimesObserver;
    private boolean waitTimesSnapshotLocked;
    private final pp.c walkUpAnalyticsHelper;

    public final void E() {
        this.numAvailableFacilities = 0;
        s1.a(this);
        throw null;
    }

    public final m0<fr.b> F() {
        return this.stateLiveData;
    }

    public final void G(i event) {
        if (this.waitTimesSnapshotLocked) {
            return;
        }
        if (event == null || !event.m()) {
            if (event != null) {
                this.stateLiveData.setValue((fr.b) this.errorBannerState.getValue());
            }
        } else {
            this.waitTimesEvent = event;
            this.waitTimesSnapshotLocked = true;
            E();
        }
    }

    public final void H() {
        new kq.a.c(null, null, null, 7, null);
        throw null;
    }

    public final void I() {
        new kq.a.C0094a(null, null, null, 7, null);
        throw null;
    }

    public final void J() {
        new kq.a.b(null, null, null, 7, null);
        throw null;
    }

    public final void K(boolean isLocationPermissionGranted, Integer partySize) {
        this.waitTimesSnapshotLocked = false;
        this.selectedPartySize = partySize;
        this.isLocationPermissionGranted = isLocationPermissionGranted;
        this.stateLiveData.setValue(fr.b.c.INSTANCE);
        r0<Integer> r0Var = this.fetchWaitTimesRequest;
        Integer num = (Integer) r0Var.getValue();
        r0Var.setValue(Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        i iVar = (i) this.fetchWaitTimesLiveData.getValue();
        if (iVar != null) {
            G(iVar);
        }
    }

    public final void L(String errorTitle, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.walkUpAnalyticsHelper.a(errorTitle, errorMessage, this.affiliations);
    }

    public void onCleared() {
        this.fetchWaitTimesLiveData.removeObserver(this.waitTimesObserver);
        super.onCleared();
    }
}
