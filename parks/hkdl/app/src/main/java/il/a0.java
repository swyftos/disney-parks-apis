package il;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.extensions.ViewKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lil/a0;", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "applicationContext", "<init>", "(Landroid/content/Context;)V", C4Constants.LogDomain.DEFAULT, "key", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context applicationContext;

    @Inject
    public a0(Context context) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.applicationContext = context;
    }

    public final String a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ViewKt.localize(this.applicationContext, key);
    }
}
