package z70;

import android.content.Context;
import com.disney.wdpro.commons.utils.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, d2 = {"Lz70/a;", "Lz70/b;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/utils/y;", "sharedPreferences", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/y;)V", "", "isEnable", "", "b", "(Z)V", "a", "()Z", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/utils/y;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements b {

    @NotNull
    public static final String MAP_FEATURE_KEY = "MAP_FEATURE_KEY";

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

    @Override // z70.b
    public boolean a() {
        return this.sharedPreferences.a(this.context, MAP_FEATURE_KEY, false);
    }

    @Override // z70.b
    public void b(boolean isEnable) {
        this.sharedPreferences.c(this.context, MAP_FEATURE_KEY, isEnable);
    }
}
