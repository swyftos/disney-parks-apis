package u;

import android.os.Bundle;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f21943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f21944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f21945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f21946d;

    /* JADX INFO: renamed from: u.a$a, reason: collision with other inner class name */
    public static final class C0269a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f21947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f21948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f21949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f21950d;

        public a a() {
            return new a(this.f21947a, this.f21948b, this.f21949c, this.f21950d);
        }
    }

    a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f21943a = num;
        this.f21944b = num2;
        this.f21945c = num3;
        this.f21946d = num4;
    }

    Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f21943a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f21944b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f21945c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f21946d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
