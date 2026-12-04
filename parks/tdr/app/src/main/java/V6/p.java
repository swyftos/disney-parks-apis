package V6;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: VerboseLogger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0005R\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0011"}, d2 = {"LV6/p;", "", "", "tag", "<init>", "(Ljava/lang/String;)V", "message", "Lza/G;", "b", "", "a", "Z", "()Z", "setEnabled", "(Z)V", "isEnabled", "Ljava/lang/String;", "fastadapter"}, k = 1, mv = {1, 4, 2})
public final class p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean isEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String tag;

    public p(String str) {
        t.f(str, "tag");
        this.tag = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final void b(String message) {
        t.f(message, "message");
        if (this.isEnabled) {
            Log.v(this.tag, message);
        }
    }
}
