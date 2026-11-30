package co;

import com.disney.wdpro.support.dashboard.Text;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: co.s, reason: from toString */
/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\tJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lco/s;", "Lco/k;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/support/dashboard/Text;", "name", "<init>", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/Text;", "d", "()Lcom/disney/wdpro/support/dashboard/Text;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SectionHeaderListItem extends k implements Serializable {

    @Nullable
    private final Text name;

    /* JADX WARN: Illegal instructions before constructor call */
    public SectionHeaderListItem() {
        Text text = null;
        this(text, 1, text);
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Text getName() {
        return this.name;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SectionHeaderListItem) && Intrinsics.areEqual(this.name, ((SectionHeaderListItem) other).name);
    }

    public int getViewType() {
        return 3;
    }

    public int hashCode() {
        Text text = this.name;
        if (text == null) {
            return 0;
        }
        return text.hashCode();
    }

    @NotNull
    public String toString() {
        return "SectionHeaderListItem(name=" + this.name + ")";
    }

    public SectionHeaderListItem(@Nullable Text text) {
        super(null);
        this.name = text;
    }

    public /* synthetic */ SectionHeaderListItem(Text text, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : text);
    }
}
