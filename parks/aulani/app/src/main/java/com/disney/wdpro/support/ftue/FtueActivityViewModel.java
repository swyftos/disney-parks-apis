package com.disney.wdpro.support.ftue;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import com.disney.wdpro.support.util.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FtueActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ4\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;)V", "startLob", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/support/ftue/DocArg;", "getLob", "Landroidx/lifecycle/LiveData;", "onInit", "", AnalyticsConstants.ACTION, "", "lobId", "successUrl", "permissionId", FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FtueActivityViewModel extends ViewModel {
    private final PermissionsRepository repository;
    private final MutableLiveData<DocArg> startLob;

    public FtueActivityViewModel(PermissionsRepository permissionsRepository) {
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        this.repository = permissionsRepository;
        this.startLob = new MutableLiveData<>();
    }

    public final LiveData<DocArg> getLob() {
        return this.startLob;
    }

    public static /* synthetic */ void onInit$default(FtueActivityViewModel ftueActivityViewModel, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = true;
        }
        ftueActivityViewModel.onInit(str, str2, str3, str4, z);
    }

    public final void onInit(String action, String lobId, String successUrl, String permissionId, boolean ignoreOptionals) {
        DocArg docArg;
        DocArg docArg2;
        Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        SingleModel lob = this.repository.getLOB(lobId);
        if (lob != null) {
            if (Intrinsics.areEqual(action, FtueActivity.ACTION_START_LOB)) {
                MutableLiveData<DocArg> mutableLiveData = this.startLob;
                if (lob instanceof SingleModel) {
                    FtueType ftueType = FtueType.FULL_SINGLE;
                    String id = lob.getId();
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
            } else if (Intrinsics.areEqual(action, FtueActivity.ACTION_START_STEP_BY_STEP)) {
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
        if (lob == null) {
            throw new IllegalArgumentException("LOB not found: " + lobId);
        }
    }
}
