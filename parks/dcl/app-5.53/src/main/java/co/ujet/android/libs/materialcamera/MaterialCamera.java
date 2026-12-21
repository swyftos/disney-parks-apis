package co.ujet.android.libs.materialcamera;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.R;
import androidx.fragment.app.Fragment;
import co.ujet.android.libs.materialcamera.util.CameraUtil;
import co.ujet.android.ui.util.DesignUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MaterialCamera {
    public final Context a;
    public final Fragment b;
    public String e;
    public final int f;
    public boolean m;
    public boolean c = true;
    public boolean d = false;
    public boolean g = true;
    public boolean h = true;
    public boolean i = false;
    public boolean j = false;
    public boolean k = false;
    public boolean l = true;
    public boolean n = false;
    public int o = -1;
    public int p = -1;
    public float q = -1.0f;
    public long r = -1;
    public int s = -1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface QualityProfile {
    }

    public MaterialCamera(Fragment fragment) {
        this.a = fragment.getContext();
        this.b = fragment;
        this.f = DesignUtil.resolveColor(fragment.getActivity(), R.attr.colorPrimary);
    }

    public final Intent a() {
        Intent intentPutExtra = new Intent(this.a, (Class<?>) (CameraUtil.a(this.a, this.m) ? CaptureActivity2.class : CaptureActivity.class)).putExtra("length_limit", -1L).putExtra("allow_retry", this.c).putExtra("auto_submit", this.d).putExtra("save_dir", this.e).putExtra("primary_color", this.f).putExtra("show_portrait_warning", this.g).putExtra("allow_change_camera", this.h).putExtra("default_to_front_facing", this.i).putExtra("countdown_immediately", false).putExtra("retry_exits", this.j).putExtra("restart_timer_on_retry", this.k).putExtra("continue_timer_in_playback", this.l).putExtra("still_shot", this.m).putExtra("auto_record", -1L).putExtra("audio_disabled", this.n);
        int i = this.o;
        if (i > 0) {
            intentPutExtra.putExtra("video_frame_rate", i);
        }
        int i2 = this.p;
        if (i2 > 0) {
            intentPutExtra.putExtra("video_preferred_height", i2);
        }
        float f = this.q;
        if (f > 0.0f) {
            intentPutExtra.putExtra("video_preferred_aspect", f);
        }
        long j = this.r;
        if (j > -1) {
            intentPutExtra.putExtra("max_allowed_file_size", j);
        }
        int i3 = this.s;
        if (i3 > -1) {
            intentPutExtra.putExtra("quality_profile", i3);
        }
        return intentPutExtra;
    }

    public final void a(int i) {
        Fragment fragment = this.b;
        if (fragment != null) {
            fragment.startActivityForResult(a(), i);
        } else {
            a();
            throw null;
        }
    }
}
