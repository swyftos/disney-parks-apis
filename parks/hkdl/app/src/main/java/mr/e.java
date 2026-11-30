package mr;

import android.content.Context;
import android.content.res.Resources;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lmr/e;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "isoCode", "Lcom/disney/wdpro/support/input/validation/a;", "a", "(Landroid/content/Context;Ljava/lang/String;)Lcom/disney/wdpro/support/input/validation/a;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final e INSTANCE = new e();

    private e() {
    }

    @JvmStatic
    public static final com.disney.wdpro.support.input.validation.a a(Context context, String isoCode) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Resources resources = context.getResources();
        if (StringsKt.equals("US", isoCode, true) || StringsKt.equals("CA", isoCode, true)) {
            return new c(10, resources.getString(kr.e.profile_phone_invalid_n_digit, 10), vr.b.a(resources.getString(kr.e.profile_accessibility_phone_invalid)), resources.getString(kr.e.regex_us_ca_phone));
        }
        d dVar = new d(5, 15, vr.b.a(resources.getString(kr.e.profile_international_phone_invalid)));
        dVar.setAccessibilityErrorMessage(vr.b.a(resources.getString(kr.e.profile_accessibility_international_phone_invalid)));
        return dVar;
    }
}
