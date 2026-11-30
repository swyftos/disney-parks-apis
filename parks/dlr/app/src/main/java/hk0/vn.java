package hk0;

import io.jsonwebtoken.JwtParser;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vn {
    public final c a;
    public final List b;

    public vn(c feature, List breadcrumbs, Set labels) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(breadcrumbs, "breadcrumbs");
        Intrinsics.checkNotNullParameter(labels, "labels");
        this.a = feature;
        this.b = breadcrumbs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vn)) {
            return false;
        }
        vn vnVar = (vn) obj;
        if (!Intrinsics.areEqual(this.a, vnVar.a) || this.b.size() != vnVar.b.size()) {
            return false;
        }
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(this.b.get(i), vnVar.b.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        return this.a.a + JwtParser.SEPARATOR_CHAR + CollectionsKt.joinToString$default(this.b, ".", null, null, 0, null, null, 62, null);
    }
}
