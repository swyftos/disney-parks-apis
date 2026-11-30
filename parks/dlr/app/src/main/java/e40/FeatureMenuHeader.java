package e40;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: e40.a, reason: from toString */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\tJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0015"}, d2 = {"Le40/a;", "Lcom/disney/wdpro/commons/adapter/g;", "", "title", "contentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FeatureMenuHeader implements com.disney.wdpro.commons.adapter.g {
    public static final int $stable = 0;

    @NotNull
    private final String contentDescription;

    @NotNull
    private final String title;

    public FeatureMenuHeader(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "contentDescription");
        this.title = str;
        this.contentDescription = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureMenuHeader)) {
            return false;
        }
        FeatureMenuHeader featureMenuHeader = (FeatureMenuHeader) other;
        return Intrinsics.areEqual(this.title, featureMenuHeader.title) && Intrinsics.areEqual(this.contentDescription, featureMenuHeader.contentDescription);
    }

    public int getViewType() {
        return 1002;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.contentDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "FeatureMenuHeader(title=" + this.title + ", contentDescription=" + this.contentDescription + ")";
    }
}
