package v70;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepModel;
import com.disney.wdpro.support.ftue.b0;
import com.disney.wdpro.support.ftue.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lv70/h;", "Lcom/disney/wdpro/support/ftue/y;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lcom/disney/wdpro/support/ftue/e;", "ftueActionHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/e;Lcom/disney/wdpro/analytics/k;)V", "", "isComplete", "", "R", "(Z)V", "Landroidx/lifecycle/m0;", "Lv70/g;", "K", "()Landroidx/lifecycle/m0;", "", "lobId", "successUrl", "M", "(Ljava/lang/String;Ljava/lang/String;)V", "onResume", "()V", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "v", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "P", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "E", "()Ljava/lang/String;", "Q", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "L", "()Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "N", "(Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;)V", "Landroidx/lifecycle/r0;", "content", "Landroidx/lifecycle/r0;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h extends y {
    public static final int $stable = 8;

    @NotNull
    private final r0<StepByStepHalfModel> content;
    public StepByStepHalfModel doc;
    public FlowModel ftueLob;

    @Nullable
    private String successUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull PermissionsRepository permissionsRepository, @NotNull com.disney.wdpro.support.ftue.e eVar, @NotNull k kVar) {
        super(permissionsRepository, eVar, kVar);
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(eVar, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.content = new r0<>();
    }

    private final void R(boolean isComplete) {
        this.content.setValue(b0.g(L(), isComplete));
    }

    @Override // com.disney.wdpro.support.ftue.y
    @Nullable
    /* JADX INFO: renamed from: E, reason: from getter */
    public String getSuccessUrl() {
        return this.successUrl;
    }

    @NotNull
    public final m0<StepByStepHalfModel> K() {
        return this.content;
    }

    @NotNull
    public final StepByStepHalfModel L() {
        StepByStepHalfModel stepByStepHalfModel = this.doc;
        if (stepByStepHalfModel != null) {
            return stepByStepHalfModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("doc");
        return null;
    }

    public final void M(@NotNull String lobId, @Nullable String successUrl) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        Q(successUrl);
        HalfModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            P(lob);
            if (!(lob instanceof HalfModel)) {
                throw new IllegalStateException("Unknown document type " + Reflection.getOrCreateKotlinClass(lob.getClass()).getSimpleName());
            }
            StepByStepModel stepByStep = lob.getStepByStep();
            StepByStepHalfModel stepByStepHalfModel = stepByStep instanceof StepByStepHalfModel ? (StepByStepHalfModel) stepByStep : null;
            if (stepByStepHalfModel == null) {
                throw new IllegalStateException("Must define Step by Step");
            }
            N(stepByStepHalfModel);
            ActionModel action = L().getAction();
            Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
            R(F(b0.a(action)));
            super.J(L().getStateAnalytics());
        }
    }

    public final void N(@NotNull StepByStepHalfModel stepByStepHalfModel) {
        Intrinsics.checkNotNullParameter(stepByStepHalfModel, "<set-?>");
        this.doc = stepByStepHalfModel;
    }

    public void P(@NotNull FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    public void Q(@Nullable String str) {
        this.successUrl = str;
    }

    @Override // com.disney.wdpro.support.ftue.y
    public void onResume() {
        ActionModel action = L().getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        R(F(b0.a(action)));
    }

    @Override // com.disney.wdpro.support.ftue.y
    @NotNull
    public FlowModel v() {
        FlowModel flowModel = this.ftueLob;
        if (flowModel != null) {
            return flowModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueLob");
        return null;
    }
}
