package com.disney.wdpro.support.ftue;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FtueActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/ftue/DocArg;", "getLob", "()Landroidx/lifecycle/LiveData;", "", "action", "lobId", "successUrl", "permissionId", "", "ignoreOptionals", "", "onInit", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "Landroidx/lifecycle/MutableLiveData;", "startLob", "Landroidx/lifecycle/MutableLiveData;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FtueActivityViewModel extends ViewModel {
    private final PermissionsRepository repository;
    private final MutableLiveData<DocArg> startLob;

    public final LiveData<DocArg> getLob() {
        return this.startLob;
    }

    public final void onInit(String action, String lobId, String successUrl, String permissionId, boolean ignoreOptionals) {
        DocArg docArg;
        DocArg docArg2;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        FlowModel lob = this.repository.getLOB(lobId);
        if (lob != null) {
            if (Intrinsics.areEqual(action, "ftue_start_lob")) {
                MutableLiveData<DocArg> mutableLiveData = this.startLob;
                if (lob instanceof SingleModel) {
                    FtueType ftueType = FtueType.FULL_SINGLE;
                    String id = ((SingleModel) lob).getId();
                    Intrinsics.checkNotNullExpressionValue(id, "lob.id");
                    docArg2 = new DocArg(ftueType, id, successUrl, null, false, 24, null);
                } else {
                    if (lob instanceof HalfModel) {
                        FtueType ftueType2 = FtueType.HALF_STACK;
                        String id2 = ((HalfModel) lob).getId();
                        Intrinsics.checkNotNullExpressionValue(id2, "lob.id");
                        docArg = new DocArg(ftueType2, id2, successUrl, null, false, 24, null);
                    } else {
                        if (!(lob instanceof MultiModel)) {
                            throw new IllegalStateException("Unknown repository class " + lob);
                        }
                        FtueType ftueType3 = FtueType.FULL_MULTIPLE;
                        String id3 = ((MultiModel) lob).getId();
                        Intrinsics.checkNotNullExpressionValue(id3, "lob.id");
                        docArg = new DocArg(ftueType3, id3, successUrl, null, ignoreOptionals, 8, null);
                    }
                    docArg2 = docArg;
                }
                mutableLiveData.setValue(docArg2);
            } else if (Intrinsics.areEqual(action, "ftue_step_by_step")) {
                if (lob instanceof HalfModel) {
                    MutableLiveData<DocArg> mutableLiveData2 = this.startLob;
                    FtueType ftueType4 = FtueType.STEP_BY_STEP_HALF;
                    String id4 = ((HalfModel) lob).getId();
                    Intrinsics.checkNotNullExpressionValue(id4, "lob.id");
                    mutableLiveData2.setValue(new DocArg(ftueType4, id4, successUrl, permissionId, false, 16, null));
                } else {
                    MutableLiveData<DocArg> mutableLiveData3 = this.startLob;
                    FtueType ftueType5 = FtueType.STEP_BY_STEP_SINGLE;
                    String id5 = lob.getId();
                    Intrinsics.checkNotNullExpressionValue(id5, "lob.id");
                    mutableLiveData3.setValue(new DocArg(ftueType5, id5, successUrl, permissionId, false, 16, null));
                }
            } else {
                throw new IllegalArgumentException("unexpected action: " + action);
            }
        }
        if (lob != null) {
            return;
        }
        throw new IllegalArgumentException("LOB not found: " + lobId);
    }
}
