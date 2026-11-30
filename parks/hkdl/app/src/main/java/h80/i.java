package h80;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionItemModel;
import g80.b0;
import g80.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u001eR\"\u0010!\u001a\u00020 8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00140/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lh80/i;", "Lg80/y;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lg80/e;", "ftueActionHelper", "Lqm/j;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lg80/e;Lqm/j;)V", "", "isComplete", "areRequiredCompleted", "", "h0", "(ZZ)V", "a0", "()Z", "b0", "Landroidx/lifecycle/m0;", "Lh80/h;", "c0", "()Landroidx/lifecycle/m0;", "", "lobId", "successUrl", "ignoreOptionals", "e0", "(Ljava/lang/String;Ljava/lang/String;Z)V", "d0", "()V", "V", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "J", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "f0", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "S", "()Ljava/lang/String;", "g0", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "Landroidx/lifecycle/r0;", "multiContent", "Landroidx/lifecycle/r0;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiViewModel.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1869#2,2:101\n1869#2,2:103\n1869#2,2:105\n*S KotlinDebug\n*F\n+ 1 MultiViewModel.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel\n*L\n57#1:101,2\n69#1:103,2\n81#1:105,2\n*E\n"})
public final class i extends y {
    private MultiModel doc;
    public FlowModel ftueLob;
    private final r0<MultiPermissionModel> multiContent;
    private String successUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(PermissionsRepository permissionsRepository, g80.e eVar, j jVar) {
        super(permissionsRepository, eVar, jVar);
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(eVar, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        this.multiContent = new r0<>();
    }

    private final boolean a0() {
        MultiModel multiModel = this.doc;
        if (multiModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            multiModel = null;
        }
        List permissions = multiModel.getPermissions();
        Intrinsics.checkNotNullExpressionValue(permissions, "getPermissions(...)");
        Iterator it = permissions.iterator();
        while (it.hasNext()) {
            ActionModel action = ((PermissionItemModel) it.next()).getAction();
            Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
            if (!T(b0.a(action))) {
                return false;
            }
        }
        return true;
    }

    private final boolean b0() {
        MultiModel multiModel = this.doc;
        if (multiModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            multiModel = null;
        }
        List<PermissionItemModel> permissions = multiModel.getPermissions();
        Intrinsics.checkNotNullExpressionValue(permissions, "getPermissions(...)");
        for (PermissionItemModel permissionItemModel : permissions) {
            if (permissionItemModel.getRequired()) {
                ActionModel action = permissionItemModel.getAction();
                Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
                if (!T(b0.a(action))) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void h0(boolean isComplete, boolean areRequiredCompleted) {
        ArrayList arrayList = new ArrayList();
        MultiModel multiModel = this.doc;
        MultiModel multiModel2 = null;
        if (multiModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            multiModel = null;
        }
        List<PermissionItemModel> permissions = multiModel.getPermissions();
        Intrinsics.checkNotNullExpressionValue(permissions, "getPermissions(...)");
        for (PermissionItemModel permissionItemModel : permissions) {
            Intrinsics.checkNotNull(permissionItemModel);
            ActionModel action = permissionItemModel.getAction();
            Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
            arrayList.add(b0.b(permissionItemModel, T(b0.a(action))));
        }
        r0<MultiPermissionModel> r0Var = this.multiContent;
        MultiModel multiModel3 = this.doc;
        if (multiModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
        } else {
            multiModel2 = multiModel3;
        }
        r0Var.setValue(b0.c(multiModel2, arrayList, isComplete, areRequiredCompleted));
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
        h0(a0(), b0());
    }

    public final m0<MultiPermissionModel> c0() {
        return this.multiContent;
    }

    public final void d0() {
        if (b0()) {
            super.W();
        }
        super.G();
    }

    public final void e0(String lobId, String successUrl, boolean ignoreOptionals) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        g0(successUrl);
        MultiModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            f0(lob);
            this.doc = lob;
            boolean zB0 = b0();
            if ((ignoreOptionals && zB0) || (!ignoreOptionals && a0())) {
                super.W();
                super.H();
                return;
            }
            h0(false, zB0);
            MultiModel multiModel = this.doc;
            if (multiModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("doc");
                multiModel = null;
            }
            super.Z(multiModel.getStateAnalytics());
        }
    }

    public void f0(FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    public void g0(String str) {
        this.successUrl = str;
    }
}
