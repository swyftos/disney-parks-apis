package p80;

import android.content.Context;
import bp.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, d2 = {"Lp80/a;", "Lp80/b;", "Landroid/content/Context;", "context", "Lbp/y;", "sharedPreferences", "<init>", "(Landroid/content/Context;Lbp/y;)V", "", "isEnable", "", "a", "(Z)V", "b", "()Z", "Landroid/content/Context;", "Lbp/y;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements b {
    private final Context context;
    private final y sharedPreferences;
    public static final int $stable = 8;

    public a(Context context, y yVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(yVar, "sharedPreferences");
        this.context = context;
        this.sharedPreferences = yVar;
    }

    @Override // p80.b
    public void a(boolean isEnable) {
        this.sharedPreferences.c(this.context, "_OneTrustFeatureToggle_", isEnable);
    }

    @Override // p80.b
    public boolean b() {
        return this.sharedPreferences.a(this.context, "_OneTrustFeatureToggle_", false);
    }
}
