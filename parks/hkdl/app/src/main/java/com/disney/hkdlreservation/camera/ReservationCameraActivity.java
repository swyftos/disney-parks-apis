package com.disney.hkdlreservation.camera;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.activity.y0;
import androidx.fragment.app.Fragment;
import bp.k;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/hkdlreservation/camera/ReservationCameraActivity;", "Lcom/disney/hkdlreservation/camera/BaseCameraActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCameraPermissionGranted", "Companion", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReservationCameraActivity extends BaseCameraActivity {
    private static final int CAMERA_ACTIVITY_RESULT_CODE_OK = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = com.disney.wdpro.support.activities.d.$stable;
    private static final int CAMERA_ACTIVITY_CODE = 999;
    private static final String CAMERA_ACTIVITY_RESULT = "CODE_RESULT";

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/disney/hkdlreservation/camera/ReservationCameraActivity$Companion;", "", "<init>", "()V", "CAMERA_ACTIVITY_CODE", "", "getCAMERA_ACTIVITY_CODE", "()I", "CAMERA_ACTIVITY_RESULT_CODE_OK", "getCAMERA_ACTIVITY_RESULT_CODE_OK", "CAMERA_ACTIVITY_RESULT", "", "getCAMERA_ACTIVITY_RESULT", "()Ljava/lang/String;", "createIntent", "Landroid/content/Intent;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            return new Intent(context, (Class<?>) ReservationCameraActivity.class);
        }

        public final int getCAMERA_ACTIVITY_CODE() {
            return ReservationCameraActivity.CAMERA_ACTIVITY_CODE;
        }

        public final String getCAMERA_ACTIVITY_RESULT() {
            return ReservationCameraActivity.CAMERA_ACTIVITY_RESULT;
        }

        public final int getCAMERA_ACTIVITY_RESULT_CODE_OK() {
            return ReservationCameraActivity.CAMERA_ACTIVITY_RESULT_CODE_OK;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlreservation.camera.BaseCameraActivity
    public void onCameraPermissionGranted() {
        List listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        Fragment fragment = (Fragment) CollectionsKt.firstOrNull(listE0);
        if (fragment == null || !(fragment instanceof ReservationCameraScanFragment)) {
            this.navigator.v(ReservationCameraScanFragment.INSTANCE.newInstance()).m().navigate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlreservation.camera.BaseCameraActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        hideBottomNavigationBar();
        EdgeToEdge.d(this, (y0) null, (y0) null, 3, (Object) null);
        k.e(this, false, 1, null);
    }
}
