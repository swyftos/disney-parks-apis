package bj0;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: bj0.c, reason: from toString */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\f¨\u0006\u0016"}, d2 = {"Lbj0/c;", "", "Landroid/net/Uri;", "uri", "", "pageNumber", "<init>", "(Landroid/net/Uri;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "I", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PdfPageReference {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final Uri uri;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int pageNumber;

    public PdfPageReference(@NotNull Uri uri, int i) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.pageNumber = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getPageNumber() {
        return this.pageNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PdfPageReference)) {
            return false;
        }
        PdfPageReference pdfPageReference = (PdfPageReference) other;
        return Intrinsics.areEqual(this.uri, pdfPageReference.uri) && this.pageNumber == pdfPageReference.pageNumber;
    }

    public int hashCode() {
        return (this.uri.hashCode() * 31) + Integer.hashCode(this.pageNumber);
    }

    @NotNull
    public String toString() {
        return "PdfPageReference(uri=" + this.uri + ", pageNumber=" + this.pageNumber + ")";
    }
}
