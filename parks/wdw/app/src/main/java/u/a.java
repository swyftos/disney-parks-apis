package u;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f21248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f21249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f21250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f21251d;

    /* JADX INFO: renamed from: u.a$a, reason: collision with other inner class name */
    public static final class C0269a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f21252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f21253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f21254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f21255d;

        public a a() {
            return new a(this.f21252a, this.f21253b, this.f21254c, this.f21255d);
        }
    }

    a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f21248a = num;
        this.f21249b = num2;
        this.f21250c = num3;
        this.f21251d = num4;
    }

    Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f21248a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f21249b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f21250c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f21251d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
