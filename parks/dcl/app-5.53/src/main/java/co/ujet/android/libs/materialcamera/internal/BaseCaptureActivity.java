package co.ujet.android.libs.materialcamera.internal;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import co.ujet.android.R;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.TimeLimitReachedException;
import co.ujet.android.libs.materialcamera.util.CameraUtil;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class BaseCaptureActivity extends UjetBaseActivity implements BaseCaptureInterface {
    public boolean i;
    public Object m;
    public Object n;
    public List p;
    public int g = 0;
    public int h = 0;
    public long j = -1;
    public long k = -1;
    public long l = -1;
    public boolean o = false;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CameraPosition {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FlashMode {
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void C1() {
        int i = 1;
        if (this.g == 1) {
            if (this.n == null) {
                return;
            } else {
                i = 2;
            }
        } else if (this.m == null) {
            return;
        }
        this.g = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int D0() {
        return getIntent().getIntExtra("icon_stop", R.drawable.ujet_mcam_action_stop);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int E0() {
        return getIntent().getIntExtra("icon_flash_on", R.drawable.ujet_mcam_action_flash);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final boolean F0() {
        return getIntent().getBooleanExtra("countdown_immediately", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int G1() {
        return getIntent().getIntExtra("icon_flash_auto", R.drawable.ujet_mcam_action_flash_auto);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int K() {
        return getIntent().getIntExtra("icon_play", R.drawable.ujet_evp_action_play);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final Object M() {
        return this.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final boolean M0() {
        return !getIntent().getBooleanExtra("allow_change_camera", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final boolean O() {
        return !getIntent().getBooleanExtra("still_shot", false) || this.p == null;
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final long P0() {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int P1() {
        return getIntent().getIntExtra("icon_pause", R.drawable.ujet_evp_action_pause);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final boolean Q() {
        return this.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int Q0() {
        return getIntent().getIntExtra("label_confirm", R.string.ujet_common_ok);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final float Q1() {
        return getIntent().getFloatExtra("video_preferred_aspect", 1.3333334f);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void S0() {
        List list = this.p;
        if (list != null) {
            this.h = ((Integer) list.get((list.indexOf(Integer.valueOf(this.h)) + 1) % this.p.size())).intValue();
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final long T1() {
        return this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final boolean U0() {
        return getIntent().getBooleanExtra("continue_timer_in_playback", false);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final long V1() {
        return this.j;
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final Object X() {
        return this.g == 1 ? this.m : this.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final boolean Z0() {
        return getIntent().getBooleanExtra("audio_disabled", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void a(Uri uri, boolean z) {
        if ((getIntent().getBooleanExtra("auto_submit", false) && (z || !getIntent().getBooleanExtra("allow_retry", true) || !q1())) || uri == null) {
            if (uri != null) {
                b(uri);
                return;
            } else {
                setResult(0, new Intent().putExtra("mcam_error", new TimeLimitReachedException()));
                finish();
                return;
            }
        }
        if (!q1() || !getIntent().getBooleanExtra("continue_timer_in_playback", false)) {
            a(-1L);
        }
        boolean booleanExtra = getIntent().getBooleanExtra("allow_retry", true);
        int intExtra = getIntent().getIntExtra("primary_color", 0);
        PlaybackVideoFragment playbackVideoFragment = new PlaybackVideoFragment();
        playbackVideoFragment.setRetainInstance(true);
        Bundle bundle = new Bundle();
        bundle.putParcelable("output_uri", uri);
        bundle.putBoolean("allow_retry", booleanExtra);
        bundle.putInt("primary_color", intExtra);
        playbackVideoFragment.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(R.id.container, playbackVideoFragment).commit();
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void b(Object obj) {
        this.m = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void c(Uri uri) {
        if (uri != null) {
            new File(uri.getPath()).delete();
        }
        if (!getIntent().getBooleanExtra("auto_submit", false) || getIntent().getBooleanExtra("restart_timer_on_retry", false)) {
            a(-1L);
        }
        if (getIntent().getBooleanExtra("retry_exits", false)) {
            setResult(-1, new Intent().putExtra("mcam_status", 2));
            finish();
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.container;
        Fragment fragmentK2 = k2();
        fragmentK2.setArguments(getIntent().getExtras());
        fragmentTransactionBeginTransaction.replace(i, fragmentK2).commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int d0() {
        return getIntent().getIntExtra("quality_profile", 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int d1() {
        return getIntent().getIntExtra("icon_front_camera", R.drawable.ujet_mcam_camera_front);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int d2() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int f0() {
        return getIntent().getIntExtra("icon_still_shot", R.drawable.ujet_mcam_action_stillshot);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int g(int i) {
        return getIntent().getIntExtra("video_frame_rate", i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void g2() {
        if (WebViewUtil.b(getApplicationContext())) {
            Logger.f("Web view is disabled", new Object[0]);
            WebViewUtil.a(getApplicationContext());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int h0() {
        return getIntent().getIntExtra("icon_record", R.drawable.ujet_mcam_action_capture);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final boolean h1() {
        return getIntent().getBooleanExtra("auto_submit", false);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final Object i1() {
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int j(int i) {
        return getIntent().getIntExtra("audio_encoding_bit_rate", i);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void k(int i) {
        this.g = i;
    }

    public abstract Fragment k2();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int l(int i) {
        return getIntent().getIntExtra("video_bit_rate", i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final boolean l0() {
        return getIntent().getBooleanExtra("still_shot", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int m0() {
        return getIntent().getIntExtra("icon_rear_camera", R.drawable.ujet_mcam_camera_rear);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (i == 69) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            int i3 = R.id.container;
            Fragment fragmentK2 = k2();
            fragmentK2.setArguments(getIntent().getExtras());
            fragmentTransactionBeginTransaction.replace(i3, fragmentK2).commit();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBackPressed() {
        CameraUriInterface cameraUriInterfaceFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.container);
        if (cameraUriInterfaceFindFragmentById != null) {
            if ((cameraUriInterfaceFindFragmentById instanceof PlaybackVideoFragment) && getIntent().getBooleanExtra("allow_retry", true)) {
                c(cameraUriInterfaceFindFragmentById.a());
                return;
            } else if (cameraUriInterfaceFindFragmentById instanceof BaseCameraFragment) {
                ((BaseCameraFragment) cameraUriInterfaceFindFragmentById).b();
            } else if ((cameraUriInterfaceFindFragmentById instanceof BaseGalleryFragment) && getIntent().getBooleanExtra("allow_retry", true)) {
                c(cameraUriInterfaceFindFragmentById.a());
                return;
            }
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onCreate(Bundle bundle) {
        Object objValueOf;
        String[] strArr;
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        super.onCreate(bundle);
        ActivityHelper.b(this);
        if (!getPackageManager().hasSystemFeature("android.hardware.camera") && !getPackageManager().hasSystemFeature("android.hardware.camera.front")) {
            Toast.makeText((Context) this, R.string.ujet_mcam_video_capture_unsupported, 1).show();
            finish();
            return;
        }
        setContentView(R.layout.ujet_mcam_activity_videocapture);
        int intExtra = getIntent().getIntExtra("primary_color", 0);
        boolean zA = CameraUtil.a(intExtra);
        Window window = getWindow();
        float[] fArr = new float[3];
        Color.colorToHSV(intExtra, fArr);
        fArr[2] = fArr[2] * 0.8f;
        window.setStatusBarColor(Color.HSVToColor(fArr));
        if (!zA) {
            intExtra = -16777216;
        }
        window.setNavigationBarColor(intExtra);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
        if (bundle == null) {
            boolean z = ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0;
            boolean z2 = ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") == 0;
            boolean z3 = (getIntent().getBooleanExtra("still_shot", false) || getIntent().getBooleanExtra("audio_disabled", false)) ? false : true;
            if (z) {
                strArr = (!z3 || z2) ? null : new String[]{"android.permission.RECORD_AUDIO"};
            } else {
                strArr = (!z3 || z2) ? new String[]{"android.permission.CAMERA"} : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
            }
            if (strArr != null) {
                ActivityCompat.requestPermissions(this, strArr, 69);
                this.i = true;
            } else {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                int i = R.id.container;
                Fragment fragmentK2 = k2();
                fragmentK2.setArguments(getIntent().getExtras());
                fragmentTransactionBeginTransaction.replace(i, fragmentK2).commit();
            }
            this.l = getIntent().getLongExtra("length_limit", -1L);
        } else {
            this.g = bundle.getInt("camera_position", -1);
            this.i = bundle.getBoolean("requesting_permission", false);
            this.j = bundle.getLong("recording_start", -1L);
            this.k = bundle.getLong("recording_end", -1L);
            this.l = bundle.getLong("length_limit", -1L);
            if (bundle.containsKey("front_camera_id_str")) {
                this.m = bundle.getString("front_camera_id_str");
                objValueOf = bundle.getString("back_camera_id_str");
            } else {
                this.m = Integer.valueOf(bundle.getInt("front_camera_id_int"));
                objValueOf = Integer.valueOf(bundle.getInt("back_camera_id_int"));
            }
            this.n = objValueOf;
            this.h = bundle.getInt("flash_mode");
        }
        getWindow().addFlags(4195456);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        this.i = false;
        if (iArr[0] == -1) {
            Toast.makeText((Context) this, R.string.ujet_mic_permission_title, 1).show();
            finish();
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i2 = R.id.container;
        Fragment fragmentK2 = k2();
        fragmentK2.setArguments(getIntent().getExtras());
        fragmentTransactionBeginTransaction.replace(i2, fragmentK2).commit();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(bundle);
        bundle.putInt("camera_position", this.g);
        bundle.putBoolean("requesting_permission", this.i);
        bundle.putLong("recording_start", this.j);
        bundle.putLong("recording_end", this.k);
        bundle.putLong("length_limit", this.l);
        Object obj = this.m;
        if (obj instanceof String) {
            bundle.putString("front_camera_id_str", (String) obj);
            bundle.putString("back_camera_id_str", (String) this.n);
        } else {
            if (obj != null) {
                bundle.putInt("front_camera_id_int", ((Integer) obj).intValue());
            }
            Object obj2 = this.n;
            if (obj2 != null) {
                bundle.putInt("back_camera_id_int", ((Integer) obj2).intValue());
            }
        }
        bundle.putInt("flash_mode", this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final long p0() {
        return getIntent().getLongExtra("auto_record", -1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int q0() {
        return getIntent().getIntExtra("icon_flash_off", R.drawable.ujet_mcam_action_flash_off);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final boolean q1() {
        return this.l > -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final long r1() {
        return getIntent().getLongExtra("max_allowed_file_size", -1L);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void u(boolean z) {
        this.o = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int v0() {
        return getIntent().getIntExtra("video_preferred_height", 720);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int x0() {
        return getIntent().getIntExtra("label_retry", R.string.ujet_screenshot_preview_retake);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final int y0() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void b(Uri uri) {
        if (uri != null) {
            setResult(-1, getIntent().putExtra("mcam_status", 1).setDataAndType(uri, getIntent().getBooleanExtra("still_shot", false) ? "image/jpeg" : "video/mp4"));
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void a(Uri uri) {
        if (getIntent().getBooleanExtra("auto_submit", false)) {
            b(uri);
            return;
        }
        boolean booleanExtra = getIntent().getBooleanExtra("allow_retry", true);
        int intExtra = getIntent().getIntExtra("primary_color", 0);
        StillshotPreviewFragment stillshotPreviewFragment = new StillshotPreviewFragment();
        stillshotPreviewFragment.setRetainInstance(true);
        Bundle bundle = new Bundle();
        bundle.putParcelable("output_uri", uri);
        bundle.putBoolean("allow_retry", booleanExtra);
        bundle.putInt("primary_color", intExtra);
        stillshotPreviewFragment.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(R.id.container, stillshotPreviewFragment).commit();
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void a(Object obj) {
        this.n = obj;
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void a(ArrayList arrayList) {
        this.p = arrayList;
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCaptureInterface
    public final void a(long j) {
        this.j = j;
        long j2 = -1;
        if (j > -1 && q1()) {
            j2 = this.l + this.j;
        }
        this.k = j2;
    }
}
