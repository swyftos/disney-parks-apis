package w70;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionItemModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel;
import com.disney.wdpro.support.ftue.b0;
import com.disney.wdpro.support.ftue.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lw70/g;", "Lcom/disney/wdpro/support/ftue/y;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lcom/disney/wdpro/support/ftue/e;", "ftueActionHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/e;Lcom/disney/wdpro/analytics/k;)V", "", "isComplete", "", "R", "(Z)V", "Landroidx/lifecycle/m0;", "Lw70/f;", "K", "()Landroidx/lifecycle/m0;", "", "lobId", "successUrl", "permissionId", "M", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onResume", "()V", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "v", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "P", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "E", "()Ljava/lang/String;", "Q", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;", "L", "()Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;", "N", "(Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;)V", "Landroidx/lifecycle/r0;", "content", "Landroidx/lifecycle/r0;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepByStepSingleViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepByStepSingleViewModel.kt\ncom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n295#2,2:68\n*S KotlinDebug\n*F\n+ 1 StepByStepSingleViewModel.kt\ncom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleViewModel\n*L\n46#1:68,2\n*E\n"})
public final class g extends y {
    public static final int $stable = 8;

    @NotNull
    private final r0<f> content;
    public StepByStepSingleModel doc;
    public FlowModel ftueLob;

    @Nullable
    private String successUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull PermissionsRepository permissionsRepository, @NotNull com.disney.wdpro.support.ftue.e eVar, @NotNull k kVar) {
        super(permissionsRepository, eVar, kVar);
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(eVar, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.content = new r0<>();
    }

    private final void R(boolean isComplete) {
        this.content.setValue(b0.h(L(), isComplete));
    }

    @Override // com.disney.wdpro.support.ftue.y
    @Nullable
    /* JADX INFO: renamed from: E, reason: from getter */
    public String getSuccessUrl() {
        return this.successUrl;
    }

    @NotNull
    public final m0<f> K() {
        return this.content;
    }

    @NotNull
    public final StepByStepSingleModel L() {
        StepByStepSingleModel stepByStepSingleModel = this.doc;
        if (stepByStepSingleModel != null) {
            return stepByStepSingleModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("doc");
        return null;
    }

    public final void M(@NotNull String lobId, @Nullable String successUrl, @Nullable String permissionId) {
        StepByStepSingleModel stepByStep;
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        Q(successUrl);
        SingleModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            P(lob);
            Object obj = null;
            if (lob instanceof SingleModel) {
                StepByStepModel stepByStep2 = lob.getStepByStep();
                stepByStep = stepByStep2 instanceof StepByStepSingleModel ? (StepByStepSingleModel) stepByStep2 : null;
                if (stepByStep == null) {
                    throw new IllegalStateException("Single StepByStep not defined");
                }
            } else {
                if (!(lob instanceof MultiModel)) {
                    throw new IllegalStateException("Unknown document type " + Reflection.getOrCreateKotlinClass(lob.getClass()).getSimpleName());
                }
                List permissions = ((MultiModel) lob).getPermissions();
                Intrinsics.checkNotNullExpressionValue(permissions, "getPermissions(...)");
                for (Object obj2 : permissions) {
                    if (Intrinsics.areEqual(((PermissionItemModel) obj2).getId(), permissionId)) {
                        obj = obj2;
                        break;
                    }
                }
                PermissionItemModel permissionItemModel = (PermissionItemModel) obj;
                if (permissionItemModel == null) {
                    throw new IllegalArgumentException("No match for permissionId=" + permissionId);
                }
                stepByStep = permissionItemModel.getStepByStep();
                if (stepByStep == null) {
                    throw new IllegalStateException("Multi item StepByStep not defined");
                }
            }
            N(stepByStep);
            ActionModel action = L().getAction();
            Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
            R(F(b0.a(action)));
            super.J(L().getStateAnalytics());
        }
    }

    public final void N(@NotNull StepByStepSingleModel stepByStepSingleModel) {
        Intrinsics.checkNotNullParameter(stepByStepSingleModel, "<set-?>");
        this.doc = stepByStepSingleModel;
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
