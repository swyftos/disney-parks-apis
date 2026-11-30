package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/CameraPermissionCheckResponse;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "cameraGranted", "", "<init>", "(Ljava/lang/Boolean;)V", "getCameraGranted", "()Ljava/lang/Boolean;", "setCameraGranted", "Ljava/lang/Boolean;", "component1", UIProperty.action_type_copy, "(Ljava/lang/Boolean;)Lcom/disney/wdpro/hybrid_framework/model/response/CameraPermissionCheckResponse;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CameraPermissionCheckResponse extends HybridResponse {
    private Boolean cameraGranted;

    /* JADX WARN: Multi-variable type inference failed */
    public CameraPermissionCheckResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CameraPermissionCheckResponse(Boolean bool) {
        this.cameraGranted = bool;
    }

    public /* synthetic */ CameraPermissionCheckResponse(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool);
    }

    public static /* synthetic */ CameraPermissionCheckResponse copy$default(CameraPermissionCheckResponse cameraPermissionCheckResponse, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = cameraPermissionCheckResponse.cameraGranted;
        }
        return cameraPermissionCheckResponse.copy(bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getCameraGranted() {
        return this.cameraGranted;
    }

    public final CameraPermissionCheckResponse copy(Boolean cameraGranted) {
        return new CameraPermissionCheckResponse(cameraGranted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CameraPermissionCheckResponse) && Intrinsics.areEqual(this.cameraGranted, ((CameraPermissionCheckResponse) other).cameraGranted);
    }

    public final Boolean getCameraGranted() {
        return this.cameraGranted;
    }

    public int hashCode() {
        Boolean bool = this.cameraGranted;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final void setCameraGranted(Boolean bool) {
        this.cameraGranted = bool;
    }

    public String toString() {
        return "CameraPermissionCheckResponse(cameraGranted=" + this.cameraGranted + ")";
    }
}
