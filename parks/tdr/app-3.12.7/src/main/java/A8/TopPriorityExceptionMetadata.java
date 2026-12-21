package A8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A8.c, reason: from toString */
/* JADX INFO: compiled from: TopPriorityExceptionMetadata.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0019"}, d2 = {"LA8/c;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "errorTag", "errorDetail", "<init>", "(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Exception;", "c", "()Ljava/lang/Exception;", "b", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TopPriorityExceptionMetadata {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception exception;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String errorTag;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String errorDetail;

    public TopPriorityExceptionMetadata(Exception exception, String errorTag, String errorDetail) {
        C4448t.f(exception, "exception");
        C4448t.f(errorTag, "errorTag");
        C4448t.f(errorDetail, "errorDetail");
        this.exception = exception;
        this.errorTag = errorTag;
        this.errorDetail = errorDetail;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getErrorDetail() {
        return this.errorDetail;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getErrorTag() {
        return this.errorTag;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TopPriorityExceptionMetadata)) {
            return false;
        }
        TopPriorityExceptionMetadata topPriorityExceptionMetadata = (TopPriorityExceptionMetadata) other;
        return C4448t.a(this.exception, topPriorityExceptionMetadata.exception) && C4448t.a(this.errorTag, topPriorityExceptionMetadata.errorTag) && C4448t.a(this.errorDetail, topPriorityExceptionMetadata.errorDetail);
    }

    public int hashCode() {
        return (((this.exception.hashCode() * 31) + this.errorTag.hashCode()) * 31) + this.errorDetail.hashCode();
    }

    public String toString() {
        return "TopPriorityExceptionMetadata(exception=" + this.exception + ", errorTag=" + this.errorTag + ", errorDetail=" + this.errorDetail + ")";
    }
}
