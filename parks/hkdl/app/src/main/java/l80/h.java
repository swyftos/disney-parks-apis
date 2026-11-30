package l80;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepModel;
import g80.b0;
import g80.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Ll80/h;", "Lg80/y;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lg80/e;", "ftueActionHelper", "Lqm/j;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lg80/e;Lqm/j;)V", "", "isComplete", "", "g0", "(Z)V", "Landroidx/lifecycle/m0;", "Ll80/g;", "a0", "()Landroidx/lifecycle/m0;", "", "lobId", "successUrl", "c0", "(Ljava/lang/String;Ljava/lang/String;)V", "V", "()V", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "J", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "e0", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "S", "()Ljava/lang/String;", "f0", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "b0", "()Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "d0", "(Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;)V", "Landroidx/lifecycle/r0;", "content", "Landroidx/lifecycle/r0;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h extends y {
    private final r0<StepByStepHalfModel> content;
    public StepByStepHalfModel doc;
    public FlowModel ftueLob;
    private String successUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(PermissionsRepository permissionsRepository, g80.e eVar, j jVar) {
        super(permissionsRepository, eVar, jVar);
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(eVar, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        this.content = new r0<>();
    }

    private final void g0(boolean isComplete) {
        this.content.setValue(b0.g(b0(), isComplete));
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
        ActionModel action = b0().getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        g0(T(b0.a(action)));
    }

    public final m0<StepByStepHalfModel> a0() {
        return this.content;
    }

    public final StepByStepHalfModel b0() {
        StepByStepHalfModel stepByStepHalfModel = this.doc;
        if (stepByStepHalfModel != null) {
            return stepByStepHalfModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("doc");
        return null;
    }

    public final void c0(String lobId, String successUrl) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        f0(successUrl);
        HalfModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            e0(lob);
            if (!(lob instanceof HalfModel)) {
                throw new IllegalStateException("Unknown document type " + Reflection.getOrCreateKotlinClass(lob.getClass()).getSimpleName());
            }
            StepByStepModel stepByStep = lob.getStepByStep();
            StepByStepHalfModel stepByStepHalfModel = stepByStep instanceof StepByStepHalfModel ? (StepByStepHalfModel) stepByStep : null;
            if (stepByStepHalfModel == null) {
                throw new IllegalStateException("Must define Step by Step");
            }
            d0(stepByStepHalfModel);
            ActionModel action = b0().getAction();
            Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
            g0(T(b0.a(action)));
            super.Z(b0().getStateAnalytics());
        }
    }

    public final void d0(StepByStepHalfModel stepByStepHalfModel) {
        Intrinsics.checkNotNullParameter(stepByStepHalfModel, "<set-?>");
        this.doc = stepByStepHalfModel;
    }

    public void e0(FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    public void f0(String str) {
        this.successUrl = str;
    }
}
