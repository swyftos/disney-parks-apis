package f00;

import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bR(\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R(\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lf00/a;", "Lf00/i;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "b", "(Landroid/app/Activity;)V", "a", "", "savedScreenBrightness", "F", "getSavedScreenBrightness$opp_dine_ui_release", "()F", "setSavedScreenBrightness$opp_dine_ui_release", "(F)V", "getSavedScreenBrightness$opp_dine_ui_release$annotations", "", "secureFlagApplied", "Z", "getSecureFlagApplied$opp_dine_ui_release", "()Z", "setSecureFlagApplied$opp_dine_ui_release", "(Z)V", "getSecureFlagApplied$opp_dine_ui_release$annotations", "Companion", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a implements i {
    private float savedScreenBrightness = -1.0f;
    private boolean secureFlagApplied;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final a instance = new a();

    /* JADX INFO: renamed from: f00.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lf00/a$a;", "", "<init>", "()V", "Lf00/a;", "instance", "Lf00/a;", "a", "()Lf00/a;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a() {
            return a.instance;
        }

        private Companion() {
        }
    }

    @Override // f00.i
    public void a(Activity activity) {
        Window window;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!this.secureFlagApplied || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.screenBrightness = this.savedScreenBrightness;
        window.setAttributes(attributes);
        this.savedScreenBrightness = -1.0f;
        window.clearFlags(8192);
        this.secureFlagApplied = false;
    }

    @Override // f00.i
    public void b(Activity activity) {
        Window window;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.secureFlagApplied || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        this.savedScreenBrightness = attributes.screenBrightness;
        attributes.screenBrightness = 1.0f;
        window.setAttributes(attributes);
        window.addFlags(8192);
        this.secureFlagApplied = true;
    }
}
