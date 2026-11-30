package u;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f22003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f22004b;

    private static class a {
        static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }
    }

    private static class b {
        static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: u.c$c, reason: collision with other inner class name */
    private static class C0284c {
        static void a(ActivityOptions activityOptions, boolean z6) {
            activityOptions.setShareIdentityEnabled(z6);
        }
    }

    private static class d {
        static void a(ActivityOptions activityOptions, boolean z6) {
            activityOptions.setAllowPassThroughOnTouchOutside(z6);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList<Bundle> f22007c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ActivityOptions f22008d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<Bundle> f22009e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SparseArray<Bundle> f22010f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f22011g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f22014j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ArrayList<Bundle> f22015k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Intent f22005a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u.a.C0283a f22006b = new u.a.C0283a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f22012h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f22013i = true;

        private void b() {
            if (this.f22008d == null) {
                this.f22008d = a.a();
            }
            d.a(this.f22008d, c.a(this.f22005a));
        }

        private void c() {
            String strA = b.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundleExtra = this.f22005a.hasExtra("com.android.browser.headers") ? this.f22005a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", strA);
            this.f22005a.putExtra("com.android.browser.headers", bundleExtra);
        }

        private void f(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f22005a.putExtras(bundle);
        }

        private void g() {
            if (this.f22008d == null) {
                this.f22008d = a.a();
            }
            C0284c.a(this.f22008d, this.f22014j);
        }

        public c a() {
            if (!this.f22005a.hasExtra("android.support.customtabs.extra.SESSION")) {
                f(null, null);
            }
            ArrayList<Bundle> arrayList = this.f22007c;
            if (arrayList != null) {
                this.f22005a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f22009e;
            if (arrayList2 != null) {
                this.f22005a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f22005a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f22013i);
            this.f22005a.putExtras(this.f22006b.a().a());
            Bundle bundle = this.f22011g;
            if (bundle != null) {
                this.f22005a.putExtras(bundle);
            }
            if (this.f22010f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f22010f);
                this.f22005a.putExtras(bundle2);
            }
            this.f22005a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f22012h);
            ArrayList<Bundle> arrayList3 = this.f22015k;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                this.f22005a.putParcelableArrayListExtra("androidx.browser.customtabs.extra.CUSTOM_CONTENT_ACTIONS", this.f22015k);
            }
            int i6 = Build.VERSION.SDK_INT;
            c();
            if (i6 >= 34) {
                g();
            }
            if (i6 >= 36) {
                b();
            }
            ActivityOptions activityOptions = this.f22008d;
            return new c(this.f22005a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        public e d(Context context, int i6, int i7) {
            this.f22005a.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", androidx.core.app.c.b(context, i6, i7).e());
            return this;
        }

        public e e(boolean z6) {
            this.f22013i = z6;
            return this;
        }

        public e h(boolean z6) {
            this.f22005a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z6 ? 1 : 0);
            return this;
        }

        public e i(Context context, int i6, int i7) {
            this.f22008d = ActivityOptions.makeCustomAnimation(context, i6, i7);
            return this;
        }

        public e j(boolean z6) {
            this.f22005a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z6);
            return this;
        }
    }

    c(Intent intent, Bundle bundle) {
        this.f22003a = intent;
        this.f22004b = bundle;
    }

    public static boolean a(Intent intent) {
        return !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false);
    }

    public void b(Context context, Uri uri) {
        this.f22003a.setData(uri);
        androidx.core.content.a.startActivity(context, this.f22003a, this.f22004b);
    }
}
