package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/G3;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$k;", "item", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/y$k;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/OnlineCheckInCardListView;", "a", "Lza/k;", "f", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/OnlineCheckInCardListView;", "onlineCheckInCardView", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class G3 extends RecyclerView.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p337za.k onlineCheckInCardView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G3(View view) {
        super(view);
        C4448t.f(view, "view");
        this.onlineCheckInCardView = C4382l.f(this, R$id.smart_card_view);
    }

    private final OnlineCheckInCardListView f() {
        return (OnlineCheckInCardListView) this.onlineCheckInCardView.getValue();
    }

    public final void e(AbstractC4348y.SmartCheckInItem item) {
        C4448t.f(item, "item");
        f().setVisibility(!item.d().isEmpty() ? 0 : 8);
        f().a(item.d(), item.getSelectedDate());
    }
}
