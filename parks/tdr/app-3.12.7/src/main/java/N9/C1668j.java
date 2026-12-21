package N9;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import io.realm.W;
import java.util.Comparator;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;
import jp.tokyodisneyresort.portalapp.domain.data.SuspensionAnnotaion;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.F1;

/* JADX INFO: renamed from: N9.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FacilitySuspensionDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"LN9/j;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;", "suspension", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;)V", "Lza/G;", "setSuspensionInfo", "(Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;)V", "Lt7/F1;", "a", "Lt7/F1;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1668j extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final F1 binding;

    /* JADX INFO: renamed from: N9.j$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((SuspensionAnnotaion) t10).U9()), Long.valueOf(((SuspensionAnnotaion) t11).U9()));
        }
    }

    public /* synthetic */ C1668j(Context context, AttributeSet attributeSet, int i10, C4440k c4440k) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence b(SuspensionAnnotaion suspensionAnnotaion) {
        return suspensionAnnotaion.Fn();
    }

    private final void setSuspensionInfo(Suspension suspension) {
        this.binding.f52074x.setText(suspension.getName());
        W<SuspensionAnnotaion> wFn = suspension.Fn();
        if (wFn.isEmpty()) {
            wFn = null;
        }
        if (wFn != null) {
            TextView textView = this.binding.f52073w;
            C4448t.c(textView);
            textView.setVisibility(0);
            textView.setText(C4423q.v0(C4423q.T0(wFn, new a()), "\n", null, null, 0, null, new Ka.l() { // from class: N9.i
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C1668j.b((SuspensionAnnotaion) obj);
                }
            }, 30, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1668j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        F1 f1D = F1.D(LayoutInflater.from(context), this, true);
        C4448t.e(f1D, "inflate(...)");
        this.binding = f1D;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1668j(Context context, Suspension suspension) {
        this(context, null, 2, 0 == true ? 1 : 0);
        C4448t.f(context, "context");
        C4448t.f(suspension, "suspension");
        setSuspensionInfo(suspension);
    }
}
