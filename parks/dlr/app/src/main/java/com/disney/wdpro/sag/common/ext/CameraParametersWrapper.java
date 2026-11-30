package com.disney.wdpro.sag.common.ext;

import android.hardware.Camera;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0018\u00010\u0003R\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0018\u00010\u0003R\u00020\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0018\u00010\u0003R\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0018\u00010\u0003R\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/common/ext/CameraParametersWrapper;", "", ServicesConstants.PARAMETERS, "Landroid/hardware/Camera$Parameters;", "Landroid/hardware/Camera;", "throwable", "", "<init>", "(Landroid/hardware/Camera$Parameters;Ljava/lang/Throwable;)V", "getParameters", "()Landroid/hardware/Camera$Parameters;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CameraParametersWrapper {
    public static final int $stable = 8;

    @Nullable
    private final Camera.Parameters parameters;

    @Nullable
    private final Throwable throwable;

    /* JADX WARN: Multi-variable type inference failed */
    public CameraParametersWrapper() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CameraParametersWrapper copy$default(CameraParametersWrapper cameraParametersWrapper, Camera.Parameters parameters, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            parameters = cameraParametersWrapper.parameters;
        }
        if ((i & 2) != 0) {
            th = cameraParametersWrapper.throwable;
        }
        return cameraParametersWrapper.copy(parameters, th);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Camera.Parameters getParameters() {
        return this.parameters;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public final CameraParametersWrapper copy(@Nullable Camera.Parameters parameters, @Nullable Throwable throwable) {
        return new CameraParametersWrapper(parameters, throwable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraParametersWrapper)) {
            return false;
        }
        CameraParametersWrapper cameraParametersWrapper = (CameraParametersWrapper) other;
        return Intrinsics.areEqual(this.parameters, cameraParametersWrapper.parameters) && Intrinsics.areEqual(this.throwable, cameraParametersWrapper.throwable);
    }

    @Nullable
    public final Camera.Parameters getParameters() {
        return this.parameters;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public int hashCode() {
        Camera.Parameters parameters = this.parameters;
        int iHashCode = (parameters == null ? 0 : parameters.hashCode()) * 31;
        Throwable th = this.throwable;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CameraParametersWrapper(parameters=" + this.parameters + ", throwable=" + this.throwable + ")";
    }

    public CameraParametersWrapper(@Nullable Camera.Parameters parameters, @Nullable Throwable th) {
        this.parameters = parameters;
        this.throwable = th;
    }

    public /* synthetic */ CameraParametersWrapper(Camera.Parameters parameters, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : parameters, (i & 2) != 0 ? null : th);
    }
}
