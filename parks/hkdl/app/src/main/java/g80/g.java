package g80;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lg80/g;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;)V", "Landroidx/lifecycle/m0;", "Lg80/d;", "E", "()Landroidx/lifecycle/m0;", "", "action", "lobId", "successUrl", "permissionId", "", "ignoreOptionals", "", "F", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "Landroidx/lifecycle/r0;", "startLob", "Landroidx/lifecycle/r0;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g extends r1 {
    private final PermissionsRepository repository;
    private final r0<DocArg> startLob;

    public g(PermissionsRepository permissionsRepository) {
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        this.repository = permissionsRepository;
        this.startLob = new r0<>();
    }

    public final m0<DocArg> E() {
        return this.startLob;
    }

    public final void F(String action, String lobId, String successUrl, String permissionId, boolean ignoreOptionals) {
        DocArg docArg;
        DocArg docArg2;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        SingleModel lob = this.repository.getLOB(lobId);
        if (lob != null) {
            if (Intrinsics.areEqual(action, "ftue_start_lob")) {
                r0<DocArg> r0Var = this.startLob;
                if (lob instanceof SingleModel) {
                    x xVar = x.FULL_SINGLE;
                    String id = lob.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    docArg2 = new DocArg(xVar, id, successUrl, null, false, 24, null);
                } else {
                    if (lob instanceof HalfModel) {
                        x xVar2 = x.HALF_STACK;
                        String id2 = ((HalfModel) lob).getId();
                        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                        docArg = new DocArg(xVar2, id2, successUrl, null, false, 24, null);
                    } else {
                        if (!(lob instanceof MultiModel)) {
                            throw new IllegalStateException("Unknown repository class " + lob);
                        }
                        x xVar3 = x.FULL_MULTIPLE;
                        String id3 = ((MultiModel) lob).getId();
                        Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                        docArg = new DocArg(xVar3, id3, successUrl, null, ignoreOptionals, 8, null);
                    }
                    docArg2 = docArg;
                }
                r0Var.setValue(docArg2);
            } else {
                if (!Intrinsics.areEqual(action, "ftue_step_by_step")) {
                    throw new IllegalArgumentException("unexpected action: " + action);
                }
                if (lob instanceof HalfModel) {
                    r0<DocArg> r0Var2 = this.startLob;
                    x xVar4 = x.STEP_BY_STEP_HALF;
                    String id4 = ((HalfModel) lob).getId();
                    Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                    r0Var2.setValue(new DocArg(xVar4, id4, successUrl, permissionId, false, 16, null));
                } else {
                    r0<DocArg> r0Var3 = this.startLob;
                    x xVar5 = x.STEP_BY_STEP_SINGLE;
                    String id5 = lob.getId();
                    Intrinsics.checkNotNullExpressionValue(id5, "getId(...)");
                    r0Var3.setValue(new DocArg(xVar5, id5, successUrl, permissionId, false, 16, null));
                }
            }
        }
        if (lob != null) {
            return;
        }
        throw new IllegalArgumentException("LOB not found: " + lobId);
    }
}
