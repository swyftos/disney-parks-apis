package a90;

import android.content.Context;
import com.disney.wdpro.commons.utils.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, d2 = {"La90/a;", "La90/b;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/utils/y;", "sharedPreferences", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/y;)V", "", "isEnable", "", "a", "(Z)V", "b", "()Z", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/utils/y;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements b {

    @NotNull
    private static final String ONE_TRUST_FEATURE_FLAG = "_OneTrustFeatureToggle_";

    @NotNull
    private final Context context;

    @NotNull
    private final y sharedPreferences;
    public static final int $stable = 8;

    public a(@NotNull Context context, @NotNull y yVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(yVar, "sharedPreferences");
        this.context = context;
        this.sharedPreferences = yVar;
    }

    @Override // a90.b
    public void a(boolean isEnable) {
        this.sharedPreferences.c(this.context, ONE_TRUST_FEATURE_FLAG, isEnable);
    }

    @Override // a90.b
    public boolean b() {
        return this.sharedPreferences.a(this.context, ONE_TRUST_FEATURE_FLAG, false);
    }
}
