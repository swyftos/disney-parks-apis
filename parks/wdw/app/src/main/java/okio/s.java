package okio;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ldc/r;", "", "tag", "", "throwable", "", "a", "(Ldc/r;Ljava/lang/String;Ljava/lang/Throwable;)V", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class s {
    public static final void a(@NotNull r rVar, @NotNull String str, @NotNull Throwable th) {
        r.a aVarA = rVar.a();
        r.a aVar = r.a.Error;
        if (aVarA.compareTo(aVar) <= 0) {
            rVar.b(str, aVar, null, th);
        }
    }
}
