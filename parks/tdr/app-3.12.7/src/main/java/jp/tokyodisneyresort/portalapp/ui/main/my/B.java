package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$plurals;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/B;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$g;", "item", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/y$g;)V", "Landroid/widget/TextView;", "a", "Lza/k;", "f", "()Landroid/widget/TextView;", "planCount", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "b", "Landroid/content/Context;", "context", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B extends RecyclerView.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p337za.k planCount;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(View view) {
        super(view);
        C4448t.f(view, "view");
        this.planCount = C4382l.f(this, R$id.text_plan_count);
        this.context = view.getContext();
    }

    private final TextView f() {
        return (TextView) this.planCount.getValue();
    }

    public final void e(AbstractC4348y.g item) {
        C4448t.f(item, "item");
        int planCount = item.getPlanCount();
        String quantityString = this.context.getResources().getQuantityString(R$plurals.label_my_tab_plan_count, planCount, Integer.valueOf(planCount));
        C4448t.e(quantityString, "getQuantityString(...)");
        f().setText(quantityString);
    }
}
