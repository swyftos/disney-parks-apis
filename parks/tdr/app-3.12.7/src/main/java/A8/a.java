package A8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.j;

/* JADX INFO: compiled from: ActionsError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B[\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00126\u0010\t\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u00060\u0005\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R1\u0010\t\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"LA8/a;", "T", "", "", "error", "", "Lkotlin/Function0;", "Ll7/a;", "Lv8/j;", "actions", "", "errorTag", "errorDetail", "<init>", "(Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/Throwable;", "b", "()Ljava/lang/Throwable;", "[LKa/a;", "()[LKa/a;", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "d", "getErrorDetail", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Throwable error;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<p153l7.a<T, j>>[] actions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String errorTag;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String errorDetail;

    /* JADX WARN: Multi-variable type inference failed */
    public a(Throwable error, Ka.a<? extends p153l7.a<T, j>>[] actions, String errorTag, String errorDetail) {
        C4448t.f(error, "error");
        C4448t.f(actions, "actions");
        C4448t.f(errorTag, "errorTag");
        C4448t.f(errorDetail, "errorDetail");
        this.error = error;
        this.actions = actions;
        this.errorTag = errorTag;
        this.errorDetail = errorDetail;
    }

    public final Ka.a<p153l7.a<T, j>>[] a() {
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

    public /* synthetic */ a(Throwable th, Ka.a[] aVarArr, String str, String str2, int i10, C4440k c4440k) {
        this(th, aVarArr, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? "" : str2);
    }
}
