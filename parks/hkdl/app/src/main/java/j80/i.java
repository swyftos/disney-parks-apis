package j80;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionModel;
import g80.b0;
import g80.y;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lj80/i;", "Lg80/y;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lg80/e;", "ftueActionHelper", "Lqm/j;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lg80/e;Lqm/j;)V", "", "isComplete", "", "e0", "(Z)V", "Landroidx/lifecycle/m0;", "Lj80/h;", "a0", "()Landroidx/lifecycle/m0;", "", "lobId", "successUrl", "b0", "(Ljava/lang/String;Ljava/lang/String;)V", "V", "()V", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "J", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "c0", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "S", "()Ljava/lang/String;", "d0", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;", "Landroidx/lifecycle/r0;", "halfStackContent", "Landroidx/lifecycle/r0;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i extends y {
    private HalfModel doc;
    public FlowModel ftueLob;
    private final r0<HalfStackModel> halfStackContent;
    private String successUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public i(PermissionsRepository permissionsRepository, g80.e eVar, j jVar) {
        super(permissionsRepository, eVar, jVar);
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(eVar, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        this.halfStackContent = new r0<>();
    }

    private final void e0(boolean isComplete) {
        r0<HalfStackModel> r0Var = this.halfStackContent;
        HalfModel halfModel = this.doc;
        if (halfModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            halfModel = null;
        }
        r0Var.setValue(b0.e(halfModel, isComplete));
    }

    @Override // g80.y
    public FlowModel J() {
        FlowModel flowModel = this.ftueLob;
        if (flowModel != null) {
            return flowModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueLob");
        return null;
    }

    @Override // g80.y
    /* JADX INFO: renamed from: S, reason: from getter */
    public String getSuccessUrl() {
        return this.successUrl;
    }

    @Override // g80.y
    public void V() {
        PermissionModel permissionModel = this.doc;
        if (permissionModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            permissionModel = null;
        }
        ActionModel action = permissionModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        e0(T(b0.a(action)));
    }

    public final m0<HalfStackModel> a0() {
        return this.halfStackContent;
    }

    public final void b0(String lobId, String successUrl) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        d0(successUrl);
        HalfModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            c0(lob);
            HalfModel halfModel = lob;
            this.doc = halfModel;
            ActionModel action = halfModel.getAction();
            Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
            if (T(b0.a(action))) {
                W();
                super.H();
                return;
            }
            e0(false);
            PermissionModel permissionModel = this.doc;
            if (permissionModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("doc");
                permissionModel = null;
            }
            super.Z(permissionModel.getStateAnalytics());
        }
    }

    public void c0(FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    public void d0(String str) {
        this.successUrl = str;
    }
}
