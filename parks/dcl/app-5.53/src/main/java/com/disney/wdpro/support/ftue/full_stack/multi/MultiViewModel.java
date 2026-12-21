package com.disney.wdpro.support.ftue.full_stack.multi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionItemModel;
import com.disney.wdpro.support.ftue.FtueViewModel;
import com.disney.wdpro.support.ftue.MapDtoToModelKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MultiViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\"\u0010\u0019\u001a\u00020\u00188\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel;", "Lcom/disney/wdpro/support/ftue/FtueViewModel;", "", "isComplete", "areRequiredCompleted", "", "updateContent", "(ZZ)V", "checkCompleted", "()Z", "checkRequiredCompleted", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiPermissionModel;", "getContent", "()Landroidx/lifecycle/LiveData;", "", "lobId", "successUrl", "ignoreOptionals", "onLob", "(Ljava/lang/String;Ljava/lang/String;Z)V", "onActionClicked", "()V", "onResume", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "getFtueLob", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "setFtueLob", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "getSuccessUrl", "()Ljava/lang/String;", "setSuccessUrl", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "Landroidx/lifecycle/MutableLiveData;", "multiContent", "Landroidx/lifecycle/MutableLiveData;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMultiViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiViewModel.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1855#2,2:101\n1855#2,2:103\n1855#2,2:105\n*S KotlinDebug\n*F\n+ 1 MultiViewModel.kt\ncom/disney/wdpro/support/ftue/full_stack/multi/MultiViewModel\n*L\n57#1:101,2\n69#1:103,2\n81#1:105,2\n*E\n"})
public final class MultiViewModel extends FtueViewModel {
    private MultiModel doc;
    public FlowModel ftueLob;
    private final MutableLiveData<MultiPermissionModel> multiContent;
    private String successUrl;

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public FlowModel getFtueLob() {
        FlowModel flowModel = this.ftueLob;
        if (flowModel != null) {
            return flowModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueLob");
        return null;
    }

    public void setFtueLob(FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public String getSuccessUrl() {
        return this.successUrl;
    }

    public void setSuccessUrl(String str) {
        this.successUrl = str;
    }

    public final LiveData<MultiPermissionModel> getContent() {
        return this.multiContent;
    }

    public final void onLob(String lobId, String successUrl, boolean ignoreOptionals) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        setSuccessUrl(successUrl);
        FlowModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            setFtueLob(lob);
            this.doc = (MultiModel) lob;
            boolean zCheckRequiredCompleted = checkRequiredCompleted();
            if ((ignoreOptionals && zCheckRequiredCompleted) || (!ignoreOptionals && checkCompleted())) {
                DLog.w("FTUE_DEBUG: Multi flow finishing for " + lobId + " because required permissions are GRANTED", new Object[0]);
                super.onSuccess();
                super.finish();
                return;
            }
            updateContent(false, zCheckRequiredCompleted);
            MultiModel multiModel = this.doc;
            if (multiModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("doc");
                multiModel = null;
            }
            super.trackState(multiModel.getStateAnalytics());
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
        List<PermissionItemModel> permissions = multiModel.getPermissions();
        Intrinsics.checkNotNullExpressionValue(permissions, "doc.permissions");
        Iterator<T> it = permissions.iterator();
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
