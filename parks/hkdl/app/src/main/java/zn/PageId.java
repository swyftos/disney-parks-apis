package zn;

import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zn.e, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lzn/e;", "", "Lzn/d;", "lead", "", UXProxyConstants.FlowControl.TYPE_KEY, "<init>", "(Lzn/d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lzn/d;", "getLead", "()Lzn/d;", "Ljava/lang/String;", "getType", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PageId {
    private final Lead lead;
    private final String type;

    public PageId(Lead lead, String str) {
        Intrinsics.checkNotNullParameter(lead, "lead");
        Intrinsics.checkNotNullParameter(str, UXProxyConstants.FlowControl.TYPE_KEY);
        this.lead = lead;
        this.type = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageId)) {
            return false;
        }
        PageId pageId = (PageId) other;
        return Intrinsics.areEqual(this.lead, pageId.lead) && Intrinsics.areEqual(this.type, pageId.type);
    }

    public int hashCode() {
        return (this.lead.hashCode() * 31) + this.type.hashCode();
    }

    public String toString() {
        return "PageId(lead=" + this.lead + ", type=" + this.type + ")";
    }

    public /* synthetic */ PageId(Lead lead, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(lead, (i & 2) != 0 ? "lead" : str);
    }
}
