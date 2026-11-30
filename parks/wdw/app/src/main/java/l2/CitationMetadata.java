package l2;

import kotlin.Metadata;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: sk0.e, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lsk0/e;", "", "", "number", MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR, "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CitationMetadata {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int number;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int offset;

    public CitationMetadata(int i, int i2) {
        this.number = i;
        this.offset = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CitationMetadata)) {
            return false;
        }
        CitationMetadata citationMetadata = (CitationMetadata) other;
        return this.number == citationMetadata.number && this.offset == citationMetadata.offset;
    }

    public int hashCode() {
        return (Integer.hashCode(this.number) * 31) + Integer.hashCode(this.offset);
    }

    @NotNull
    public String toString() {
        return "CitationMetadata(number=" + this.number + ", offset=" + this.offset + ")";
    }
}
