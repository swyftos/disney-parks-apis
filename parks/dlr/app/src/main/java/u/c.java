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
import androidx.core.app.ActivityOptionsCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f21951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f21952b;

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
    private static class C0270c {
        static void a(ActivityOptions activityOptions, boolean z5) {
            activityOptions.setShareIdentityEnabled(z5);
        }
    }

    private static class d {
        static void a(ActivityOptions activityOptions, boolean z5) {
            activityOptions.setAllowPassThroughOnTouchOutside(z5);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList<Bundle> f21955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ActivityOptions f21956d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<Bundle> f21957e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SparseArray<Bundle> f21958f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f21959g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f21962j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ArrayList<Bundle> f21963k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Intent f21953a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u.a.C0269a f21954b = new u.a.C0269a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f21960h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f21961i = true;

        private void b() {
            if (this.f21956d == null) {
                this.f21956d = a.a();
            }
            d.a(this.f21956d, c.a(this.f21953a));
        }

        private void c() {
            String strA = b.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundleExtra = this.f21953a.hasExtra("com.android.browser.headers") ? this.f21953a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", strA);
            this.f21953a.putExtra("com.android.browser.headers", bundleExtra);
        }

        private void f(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f21953a.putExtras(bundle);
        }

        private void g() {
            if (this.f21956d == null) {
                this.f21956d = a.a();
            }
            C0270c.a(this.f21956d, this.f21962j);
        }

        public c a() {
            if (!this.f21953a.hasExtra("android.support.customtabs.extra.SESSION")) {
                f(null, null);
            }
            ArrayList<Bundle> arrayList = this.f21955c;
            if (arrayList != null) {
                this.f21953a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f21957e;
            if (arrayList2 != null) {
                this.f21953a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f21953a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f21961i);
            this.f21953a.putExtras(this.f21954b.a().a());
            Bundle bundle = this.f21959g;
            if (bundle != null) {
                this.f21953a.putExtras(bundle);
            }
            if (this.f21958f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f21958f);
                this.f21953a.putExtras(bundle2);
            }
            this.f21953a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f21960h);
            ArrayList<Bundle> arrayList3 = this.f21963k;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                this.f21953a.putParcelableArrayListExtra("androidx.browser.customtabs.extra.CUSTOM_CONTENT_ACTIONS", this.f21963k);
            }
            int i6 = Build.VERSION.SDK_INT;
            c();
            if (i6 >= 34) {
                g();
            }
            if (i6 >= 36) {
                b();
            }
            ActivityOptions activityOptions = this.f21956d;
            return new c(this.f21953a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        public e d(Context context, int i6, int i7) {
            this.f21953a.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", ActivityOptionsCompat.makeCustomAnimation(context, i6, i7).toBundle());
            return this;
        }

        public e e(boolean z5) {
            this.f21961i = z5;
            return this;
        }

        public e h(boolean z5) {
            this.f21953a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z5 ? 1 : 0);
            return this;
        }

        public e i(Context context, int i6, int i7) {
            this.f21956d = ActivityOptions.makeCustomAnimation(context, i6, i7);
            return this;
        }

        public e j(boolean z5) {
            this.f21953a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z5);
            return this;
        }
    }

    c(Intent intent, Bundle bundle) {
        this.f21951a = intent;
        this.f21952b = bundle;
    }

    public static boolean a(Intent intent) {
        return !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false);
    }

    public void b(Context context, Uri uri) {
        this.f21951a.setData(uri);
        androidx.core.content.a.startActivity(context, this.f21951a, this.f21952b);
    }
}
