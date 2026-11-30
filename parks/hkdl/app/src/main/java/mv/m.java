package mv;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lmv/m;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "sharedPreferencesFileName", "Landroid/content/SharedPreferences$Editor;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "Landroid/content/SharedPreferences;", "b", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;", "key", "value", "", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class m {
    public static final m INSTANCE = new m();

    private m() {
    }

    private final SharedPreferences.Editor a(Context context, String sharedPreferencesFileName) {
        SharedPreferences.Editor editorEdit = b(context, sharedPreferencesFileName).edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        return editorEdit;
    }

    public final SharedPreferences b(Context context, String sharedPreferencesFileName) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(sharedPreferencesFileName, "sharedPreferencesFileName");
        SharedPreferences sharedPreferences = context.getSharedPreferences(sharedPreferencesFileName, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final void c(Context context, String sharedPreferencesFileName, String key, String value) {
        Intrinsics.checkNotNullParameter(sharedPreferencesFileName, "sharedPreferencesFileName");
        if (context != null) {
            a(context, sharedPreferencesFileName).putString(key, value).apply();
        }
    }
}
