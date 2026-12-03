package B8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.i;

/* JADX INFO: compiled from: ActionsError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BQ\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00126\u0010\t\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u00060\u0005\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R1\u0010\t\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"LB8/a;", "T", "", "", "error", "", "Lkotlin/Function0;", "Lp7/a;", "Lw8/i;", "actions", "", "errorTag", "<init>", "(Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)V", "a", "Ljava/lang/Throwable;", "b", "()Ljava/lang/Throwable;", "[LKa/a;", "()[LKa/a;", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Throwable error;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Ka.a<p7.a<T, i>>[] actions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String errorTag;

    public a(Throwable error, Ka.a<? extends p7.a<T, i>>[] actions, String errorTag) {
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        this.error = error;
        this.actions = actions;
        this.errorTag = errorTag;
    }

    public final Ka.a<p7.a<T, i>>[] a() {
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

    public /* synthetic */ a(Throwable th, Ka.a[] aVarArr, String str, int i, C1338k c1338k) {
        this(th, aVarArr, (i & 4) != 0 ? "" : str);
    }
}
