package D5;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: com.google.firebase:firebase-analytics-ktx@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LD5/a;", "", "<init>", "()V", "", "key", "value", "Lza/G;", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "bundle", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;", "java.com.google.android.libraries.firebase.firebase_analytics_ktx_granule"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a {
    private final Bundle a = new Bundle();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Bundle getA() {
        return this.a;
    }

    public final void b(String key, String value) {
        t.f(key, "key");
        t.f(value, "value");
        this.a.putString(key, value);
    }
}
