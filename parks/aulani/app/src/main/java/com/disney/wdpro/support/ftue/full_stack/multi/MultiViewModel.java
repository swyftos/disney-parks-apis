package com.disney.wdpro.support.ftue.full_stack.multi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionItemModel;
import com.disney.wdpro.support.ftue.FtueActionHelper;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.ftue.FtueViewModel;
import com.disney.wdpro.support.ftue.MapDtoToModelKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiViewModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u001eJ\u0006\u0010\u001f\u001a\u00020 J\"\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010#\u001a\u00020\u001bJ\b\u0010$\u001a\u00020 H\u0016J\u0018\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel;", "Lcom/disney/wdpro/support/ftue/FtueViewModel;", "repository", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "ftueActionHelper", "Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/FtueActionHelper;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "getFtueLob", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "setFtueLob", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "multiContent", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiPermissionModel;", "successUrl", "", "getSuccessUrl", "()Ljava/lang/String;", "setSuccessUrl", "(Ljava/lang/String;)V", "checkCompleted", "", "checkRequiredCompleted", "getContent", "Landroidx/lifecycle/LiveData;", "onActionClicked", "", "onLob", "lobId", FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, "onResume", "updateContent", "isComplete", "areRequiredCompleted", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MultiViewModel extends FtueViewModel {
    private MultiModel doc;
    public FlowModel ftueLob;
    private final MutableLiveData<MultiPermissionModel> multiContent;
    private String successUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiViewModel(PermissionsRepository permissionsRepository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        super(permissionsRepository, ftueActionHelper, analyticsHelper);
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.multiContent = new MutableLiveData<>();
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public FlowModel getFtueLob() {
        FlowModel flowModel = this.ftueLob;
        if (flowModel != null) {
            return flowModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueLob");
        return null;
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public void setFtueLob(FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public String getSuccessUrl() {
        return this.successUrl;
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public void setSuccessUrl(String str) {
        this.successUrl = str;
    }

    public final LiveData<MultiPermissionModel> getContent() {
        return this.multiContent;
    }

    public static /* synthetic */ void onLob$default(MultiViewModel multiViewModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        multiViewModel.onLob(str, str2, z);
    }

    public final void onLob(String lobId, String successUrl, boolean ignoreOptionals) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        setSuccessUrl(successUrl);
        MultiModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            setFtueLob(lob);
            this.doc = lob;
            boolean zCheckRequiredCompleted = checkRequiredCompleted();
            if ((ignoreOptionals && zCheckRequiredCompleted) || (!ignoreOptionals && checkCompleted())) {
                DLog.w("FTUE_DEBUG: Multi flow finishing for " + lobId + " because required permissions are GRANTED", new Object[0]);
                super.onSuccess();
                super.finish();
            } else {
                updateContent(false, zCheckRequiredCompleted);
                MultiModel multiModel = this.doc;
                if (multiModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("doc");
                    multiModel = null;
                }
                super.trackState(multiModel.getStateAnalytics());
            }
        }
    }

    private final void updateContent(boolean isComplete, boolean areRequiredCompleted) {
        ArrayList arrayList = new ArrayList();
        MultiModel multiModel = this.doc;
        MultiModel multiModel2 = null;
        if (multiModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            multiModel = null;
        }
        List<PermissionItemModel> permissions = multiModel.getPermissions();
        Intrinsics.checkNotNullExpressionValue(permissions, "doc.permissions");
        for (PermissionItemModel permissionItemModel : permissions) {
            Intrinsics.checkNotNullExpressionValue(permissionItemModel, "dto");
            ActionModel action = permissionItemModel.getAction();
            Intrinsics.checkNotNullExpressionValue(action, "dto.action");
            arrayList.add(MapDtoToModelKt.mapDtoToModel(permissionItemModel, isGranted(MapDtoToModelKt.mapDtoToModel(action))));
        }
        MutableLiveData<MultiPermissionModel> mutableLiveData = this.multiContent;
        MultiModel multiModel3 = this.doc;
        if (multiModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
        } else {
            multiModel2 = multiModel3;
        }
        mutableLiveData.setValue(MapDtoToModelKt.mapDtoToModel(multiModel2, arrayList, isComplete, areRequiredCompleted));
    }

    private final boolean checkCompleted() {
        MultiModel multiModel = this.doc;
        if (multiModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            multiModel = null;
        }
        List permissions = multiModel.getPermissions();
        Intrinsics.checkNotNullExpressionValue(permissions, "doc.permissions");
        Iterator it = permissions.iterator();
        while (it.hasNext()) {
            ActionModel action = ((PermissionItemModel) it.next()).getAction();
            Intrinsics.checkNotNullExpressionValue(action, "it.action");
            if (!isGranted(MapDtoToModelKt.mapDtoToModel(action))) {
                return false;
            }
        }
        return true;
    }

    private final boolean checkRequiredCompleted() {
        MultiModel multiModel = this.doc;
        if (multiModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            multiModel = null;
        }
        List<PermissionItemModel> permissions = multiModel.getPermissions();
        Intrinsics.checkNotNullExpressionValue(permissions, "doc.permissions");
        for (PermissionItemModel permissionItemModel : permissions) {
            if (permissionItemModel.getRequired()) {
                ActionModel action = permissionItemModel.getAction();
                Intrinsics.checkNotNullExpressionValue(action, "it.action");
                if (!isGranted(MapDtoToModelKt.mapDtoToModel(action))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void onActionClicked() {
        if (checkRequiredCompleted()) {
            super.onSuccess();
        }
        super.dismiss();
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public void onResume() {
        updateContent(checkCompleted(), checkRequiredCompleted());
    }
}
