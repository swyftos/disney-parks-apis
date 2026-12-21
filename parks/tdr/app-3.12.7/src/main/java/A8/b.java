package A8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;

/* JADX INFO: compiled from: CoroutineActionsError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"LA8/b;", "", "", "error", "", "Lv8/b;", "actions", "", "errorTag", "errorDetail", "<init>", "(Ljava/lang/Throwable;[Lv8/b;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/Throwable;", "b", "()Ljava/lang/Throwable;", "[Lv8/b;", "()[Lv8/b;", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "d", "getErrorDetail", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Throwable error;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ActionCreate[] actions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String errorTag;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String errorDetail;

    public b(Throwable error, ActionCreate[] actions, String errorTag, String errorDetail) {
        C4448t.f(error, "error");
        C4448t.f(actions, "actions");
        C4448t.f(errorTag, "errorTag");
        C4448t.f(errorDetail, "errorDetail");
        this.error = error;
        this.actions = actions;
        this.errorTag = errorTag;
        this.errorDetail = errorDetail;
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

    public /* synthetic */ b(Throwable th, ActionCreate[] actionCreateArr, String str, String str2, int i10, C4440k c4440k) {
        this(th, actionCreateArr, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? "" : str2);
    }
}
