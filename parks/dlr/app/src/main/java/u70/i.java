package u70;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionModel;
import com.disney.wdpro.support.ftue.b0;
import com.disney.wdpro.support.ftue.y;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lu70/i;", "Lcom/disney/wdpro/support/ftue/y;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lcom/disney/wdpro/support/ftue/e;", "ftueActionHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/e;Lcom/disney/wdpro/analytics/k;)V", "", "isComplete", "", "P", "(Z)V", "Landroidx/lifecycle/m0;", "Lu70/h;", "K", "()Landroidx/lifecycle/m0;", "", "lobId", "successUrl", "L", "(Ljava/lang/String;Ljava/lang/String;)V", "onResume", "()V", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "v", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "M", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "E", "()Ljava/lang/String;", "N", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;", "Landroidx/lifecycle/r0;", "halfStackContent", "Landroidx/lifecycle/r0;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i extends y {
    public static final int $stable = 8;
    private HalfModel doc;
    public FlowModel ftueLob;

    @NotNull
    private final r0<HalfStackModel> halfStackContent;

    @Nullable
    private String successUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public i(@NotNull PermissionsRepository permissionsRepository, @NotNull com.disney.wdpro.support.ftue.e eVar, @NotNull k kVar) {
        super(permissionsRepository, eVar, kVar);
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(eVar, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.halfStackContent = new r0<>();
    }

    private final void P(boolean isComplete) {
        r0<HalfStackModel> r0Var = this.halfStackContent;
        HalfModel halfModel = this.doc;
        if (halfModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            halfModel = null;
        }
        r0Var.setValue(b0.f(halfModel, isComplete));
    }

    @Override // com.disney.wdpro.support.ftue.y
    @Nullable
    /* JADX INFO: renamed from: E, reason: from getter */
    public String getSuccessUrl() {
        return this.successUrl;
    }

    @NotNull
    public final m0<HalfStackModel> K() {
        return this.halfStackContent;
    }

    public final void L(@NotNull String lobId, @Nullable String successUrl) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        N(successUrl);
        HalfModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            M(lob);
            HalfModel halfModel = lob;
            this.doc = halfModel;
            ActionModel action = halfModel.getAction();
            Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
            if (F(b0.a(action))) {
                onSuccess();
                super.t();
                return;
            }
            P(false);
            PermissionModel permissionModel = this.doc;
            if (permissionModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("doc");
                permissionModel = null;
            }
            super.J(permissionModel.getStateAnalytics());
        }
    }

    public void M(@NotNull FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    public void N(@Nullable String str) {
        this.successUrl = str;
    }

    @Override // com.disney.wdpro.support.ftue.y
    public void onResume() {
        PermissionModel permissionModel = this.doc;
        if (permissionModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            permissionModel = null;
        }
        ActionModel action = permissionModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        P(F(b0.a(action)));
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
