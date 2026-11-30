package com.disney.wdpro.support.views.gravity_rotation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/views/gravity_rotation/RotationHandler;", "", "handRotateChanged", "", "orientationValues", "", "uuid", "", "getUuid", "()J", "onUnBind", "onBind", "rotationManager", "Lcom/disney/wdpro/support/views/gravity_rotation/GravityRotationManager;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RotationHandler {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onBind(RotationHandler rotationHandler, GravityRotationManager rotationManager) {
            Intrinsics.checkNotNullParameter(rotationManager, "rotationManager");
            RotationHandler.super.onBind(rotationManager);
        }

        @Deprecated
        public static void onUnBind(RotationHandler rotationHandler) {
            RotationHandler.super.onUnBind();
        }
    }

    long getUuid();

    void handRotateChanged(float[] orientationValues);

    default void onBind(GravityRotationManager rotationManager) {
        Intrinsics.checkNotNullParameter(rotationManager, "rotationManager");
    }

    default void onUnBind() {
    }
}
