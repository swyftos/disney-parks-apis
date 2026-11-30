package apptentive.com.android.core;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lapptentive/com/android/core/k;", "Lapptentive/com/android/core/v;", "<init>", "()V", "", "Lapptentive/com/android/core/TimeInterval;", "a", "()D", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class k implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final k f7987a = new k();

    private k() {
    }

    @Override // apptentive.com.android.core.v
    public double a() {
        return w.g(System.currentTimeMillis());
    }
}
