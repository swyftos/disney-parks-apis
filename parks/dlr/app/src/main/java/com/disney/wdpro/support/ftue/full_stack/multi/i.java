package com.disney.wdpro.support.ftue.full_stack.multi;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionItemModel;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.ftue.b0;
import com.disney.wdpro.support.ftue.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u001eR\"\u0010!\u001a\u00020 8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00140/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/i;", "Lcom/disney/wdpro/support/ftue/y;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lcom/disney/wdpro/support/ftue/e;", "ftueActionHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/e;Lcom/disney/wdpro/analytics/k;)V", "", "isComplete", "areRequiredCompleted", "", "S", "(ZZ)V", "K", "()Z", "L", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/h;", "M", "()Landroidx/lifecycle/m0;", "", "lobId", "successUrl", FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, "P", "(Ljava/lang/String;Ljava/lang/String;Z)V", "N", "()V", "onResume", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "v", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "Q", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "E", "()Ljava/lang/String;", "R", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "Landroidx/lifecycle/r0;", "multiContent", "Landroidx/lifecycle/r0;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiViewModel.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1869#2,2:101\n1869#2,2:103\n1869#2,2:105\n*S KotlinDebug\n*F\n+ 1 MultiViewModel.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel\n*L\n57#1:101,2\n69#1:103,2\n81#1:105,2\n*E\n"})
public final class i extends y {
    public static final int $stable = 8;
    private MultiModel doc;
    public FlowModel ftueLob;

    @NotNull
    private final r0<MultiPermissionModel> multiContent;

    @Nullable
    private String successUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull PermissionsRepository permissionsRepository, @NotNull com.disney.wdpro.support.ftue.e eVar, @NotNull k kVar) {
        super(permissionsRepository, eVar, kVar);
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(eVar, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.multiContent = new r0<>();
    }

    private final boolean K() {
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
            if (!F(b0.a(action))) {
                return false;
            }
        }
        return true;
    }

    private final boolean L() {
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
                if (!F(b0.a(action))) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void S(boolean isComplete, boolean areRequiredCompleted) {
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
            arrayList.add(b0.b(permissionItemModel, F(b0.a(action))));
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

    @Override // com.disney.wdpro.support.ftue.y
    @Nullable
    /* JADX INFO: renamed from: E, reason: from getter */
    public String getSuccessUrl() {
        return this.successUrl;
    }

    @NotNull
    public final m0<MultiPermissionModel> M() {
        return this.multiContent;
    }

    public final void N() {
        if (L()) {
            super.onSuccess();
        }
        super.dismiss();
    }

    public final void P(@NotNull String lobId, @Nullable String successUrl, boolean ignoreOptionals) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        R(successUrl);
        MultiModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            Q(lob);
            this.doc = lob;
            boolean zL = L();
            if ((ignoreOptionals && zL) || (!ignoreOptionals && K())) {
                super.onSuccess();
                super.t();
                return;
            }
            S(false, zL);
            MultiModel multiModel = this.doc;
            if (multiModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("doc");
                multiModel = null;
            }
            super.J(multiModel.getStateAnalytics());
        }
    }

    public void Q(@NotNull FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    public void R(@Nullable String str) {
        this.successUrl = str;
    }

    @Override // com.disney.wdpro.support.ftue.y
    public void onResume() {
        S(K(), L());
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
