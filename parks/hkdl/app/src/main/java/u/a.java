package u;

import android.os.Bundle;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f21995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f21996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f21997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f21998d;

    /* JADX INFO: renamed from: u.a$a, reason: collision with other inner class name */
    public static final class C0283a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f21999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f22000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f22001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f22002d;

        public a a() {
            return new a(this.f21999a, this.f22000b, this.f22001c, this.f22002d);
        }
    }

    a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f21995a = num;
        this.f21996b = num2;
        this.f21997c = num3;
        this.f21998d = num4;
    }

    Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f21995a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f21996b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f21997c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f21998d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
