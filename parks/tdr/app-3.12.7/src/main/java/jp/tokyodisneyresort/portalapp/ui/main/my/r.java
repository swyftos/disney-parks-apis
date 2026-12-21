package jp.tokyodisneyresort.portalapp.ui.main.my;

import K8.AbstractC0970a;
import android.view.ViewGroup;
import jp.tokyodisneyresort.portalapp.R$layout;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.X6;

/* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/r;", "LK8/a;", "Lt7/X6;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$e;", "item", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/y$e;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r extends AbstractC0970a<X6> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ViewGroup parent) {
        super(parent, R$layout.list_item_experience_share);
        C4448t.f(parent, "parent");
    }

    public final void g(AbstractC4348y.ExperienceShareGroupItem item) {
        C4448t.f(item, "item");
        f().f53045w.J(item.getUserAvatarUrl(), item.getGroup());
    }
}
