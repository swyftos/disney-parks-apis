package U7;

import L8.Y;
import O1.m;
import android.R;
import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.WindowManager;
import androidx.appcompat.app.c;
import androidx.fragment.app.u;
import androidx.navigation.fragment.NavHostFragment;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ActivityExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0019\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0017\u001a\u00020\u0001*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u0019\u001a\u00020\u0001*\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001a\"(\u0010!\u001a\u00020\u001b*\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 \"\u0015\u0010$\u001a\u00020\b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroid/app/Activity;", "Lza/G;", "h", "(Landroid/app/Activity;)V", "i", "e", "d", "c", "", "duration", "k", "(Landroid/app/Activity;J)V", "Landroidx/fragment/app/u;", "", "res", "LO1/m;", "a", "(Landroidx/fragment/app/u;I)LO1/m;", "Landroidx/appcompat/app/c;", "", "query", "Landroid/content/Intent;", "intent", "j", "(Landroidx/appcompat/app/c;Ljava/lang/String;Landroid/content/Intent;)V", "f", "(Landroidx/appcompat/app/c;)V", "", "value", "getScreenBrightness", "(Landroid/app/Activity;)F", "g", "(Landroid/app/Activity;F)V", "screenBrightness", "b", "(Landroid/app/Activity;)J", "TRANSITION_TIME", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: ya.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class C0217a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[r8.a.values().length];
            try {
                iArr[r8.a.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r8.a.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final m a(u uVar, int i) {
        C1346t.f(uVar, "<this>");
        NavHostFragment navHostFragmentM0 = uVar.getSupportFragmentManager().m0(i);
        C1346t.d(navHostFragmentM0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        return navHostFragmentM0.w();
    }

    public static final long b(Activity activity) {
        C1346t.f(activity, "<this>");
        return activity.getResources().getInteger(R.integer.config_longAnimTime);
    }

    public static final void c(Activity activity) {
        C1346t.f(activity, "<this>");
        int i = jp.tokyodisneyresort.portalapp.R.anim.instant;
        activity.overridePendingTransition(i, i);
    }

    public static final void d(Activity activity) {
        C1346t.f(activity, "<this>");
        activity.overridePendingTransition(jp.tokyodisneyresort.portalapp.R.anim.modal_stop, jp.tokyodisneyresort.portalapp.R.anim.slide_out_down);
    }

    public static final void e(Activity activity) {
        C1346t.f(activity, "<this>");
        activity.overridePendingTransition(jp.tokyodisneyresort.portalapp.R.anim.slide_in_up, jp.tokyodisneyresort.portalapp.R.anim.modal_stop);
    }

    public static final void f(c cVar) {
        C1346t.f(cVar, "<this>");
        if (Build.VERSION.SDK_INT < 34) {
            new Instrumentation().callActivityOnSaveInstanceState(cVar, new Bundle());
        }
    }

    public static final void g(Activity activity, float f) {
        C1346t.f(activity, "<this>");
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.screenBrightness = f;
        activity.getWindow().setAttributes(attributes);
    }

    public static final void h(Activity activity) {
        C1346t.f(activity, "<this>");
        activity.overridePendingTransition(jp.tokyodisneyresort.portalapp.R.anim.slide_in_left, jp.tokyodisneyresort.portalapp.R.anim.slide_out_left);
    }

    public static final void i(Activity activity) {
        C1346t.f(activity, "<this>");
        activity.overridePendingTransition(jp.tokyodisneyresort.portalapp.R.anim.slide_in_right, jp.tokyodisneyresort.portalapp.R.anim.slide_out_right);
    }

    public static final void j(c cVar, String query, Intent intent) {
        String string;
        C1346t.f(cVar, "<this>");
        C1346t.f(query, "query");
        if (C1274c0.a.c()) {
            cVar.startActivity(TpsWebViewActivity.INSTANCE.c(cVar, query));
            return;
        }
        r8.a aVarA = r8.a.b.a(intent != null ? intent.getIntExtra("key_tps_deep_link", -1) : -1);
        int i = aVarA != null ? C0217a.a[aVarA.ordinal()] : -1;
        if (i != 1) {
            string = i != 2 ? null : cVar.getString(jp.tokyodisneyresort.portalapp.R.string.label_web_view_tps_landing_not_supported_language);
        } else {
            string = cVar.getString(jp.tokyodisneyresort.portalapp.R.string.label_web_view_tps_share_not_supported_language);
        }
        if (string != null) {
            Y.INSTANCE.d(string).N(cVar.getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    public static final void k(Activity activity, long j) {
        C1346t.f(activity, "<this>");
        Object systemService = activity.getSystemService("vibrator");
        C1346t.d(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(VibrationEffect.createOneShot(j, -1));
    }
}
