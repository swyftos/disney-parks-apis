package B8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;

/* JADX INFO: compiled from: CoroutineActionsError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LB8/b;", "", "", "error", "", "Lw8/b;", "actions", "", "errorTag", "<init>", "(Ljava/lang/Throwable;[Lw8/b;Ljava/lang/String;)V", "a", "Ljava/lang/Throwable;", "b", "()Ljava/lang/Throwable;", "[Lw8/b;", "()[Lw8/b;", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Throwable error;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ActionCreate[] actions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String errorTag;

    public b(Throwable error, ActionCreate[] actions, String errorTag) {
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        this.error = error;
        this.actions = actions;
        this.errorTag = errorTag;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionCreate[] getActions() {
        return this.actions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getErrorTag() {
        return this.errorTag;
    }

    public /* synthetic */ b(Throwable th, ActionCreate[] actionCreateArr, String str, int i, C1338k c1338k) {
        this(th, actionCreateArr, (i & 4) != 0 ? "" : str);
    }
}
