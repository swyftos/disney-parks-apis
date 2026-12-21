package T6;

import R6.l;
import R6.n;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.F;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: BaseItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010 \u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010%\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$R\"\u0010'\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010-\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010&\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\"\u0010.\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010&\u001a\u0004\b.\u0010(\"\u0004\b/\u0010*¨\u00060"}, d2 = {"LT6/b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "VH", "LR6/l;", "<init>", "()V", "holder", "", "", "payloads", "Lza/G;", "h", "(Landroidx/recyclerview/widget/RecyclerView$F;Ljava/util/List;)V", "c", "(Landroidx/recyclerview/widget/RecyclerView$F;)V", "b", "e", "", "f", "(Landroidx/recyclerview/widget/RecyclerView$F;)Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "a", "J", "()J", "g", "(J)V", "identifier", "LR6/n;", "LR6/n;", "d", "()LR6/n;", "factory", "Z", "isEnabled", "()Z", "setEnabled", "(Z)V", "j", "setSelected", "isSelected", "isSelectable", "setSelectable", "fastadapter"}, k = 1, mv = {1, 4, 2})
public abstract class b<VH extends RecyclerView.F> implements l<VH> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n<VH> factory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isSelected;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long identifier = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isEnabled = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectable = true;

    @Override // R6.k
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getIdentifier() {
        return this.identifier;
    }

    @Override // R6.l
    public void b(VH holder) {
        C4448t.f(holder, "holder");
    }

    @Override // R6.l
    public void c(VH holder) {
        C4448t.f(holder, "holder");
    }

    @Override // R6.l
    public n<VH> d() {
        return this.factory;
    }

    @Override // R6.l
    public void e(VH holder) {
        C4448t.f(holder, "holder");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && C4448t.a(getClass(), other.getClass())) {
            if (!(other instanceof b)) {
                other = null;
            }
            b bVar = (b) other;
            long identifier = getIdentifier();
            if (bVar != null && identifier == bVar.getIdentifier()) {
                return true;
            }
        }
        return false;
    }

    @Override // R6.l
    public boolean f(VH holder) {
        C4448t.f(holder, "holder");
        return false;
    }

    @Override // R6.k
    public void g(long j10) {
        this.identifier = j10;
    }

    @Override // R6.l
    public void h(VH holder, List<? extends Object> payloads) {
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        View view = holder.itemView;
        C4448t.e(view, "holder.itemView");
        view.setSelected(getIsSelected());
    }

    public int hashCode() {
        return Long.valueOf(getIdentifier()).hashCode();
    }

    @Override // R6.l
    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public boolean getIsSelected() {
        return this.isSelected;
    }
}
