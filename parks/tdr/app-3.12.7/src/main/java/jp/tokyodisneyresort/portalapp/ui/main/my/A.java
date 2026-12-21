package jp.tokyodisneyresort.portalapp.ui.main.my;

import K8.AbstractC0970a;
import android.view.ViewGroup;
import android.widget.ImageView;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.NewBadgeView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5091v7;

/* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/A;", "LK8/a;", "Lt7/v7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$f;", "item", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/y$f;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A extends AbstractC0970a<AbstractC5091v7> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(ViewGroup parent) {
        super(parent, R$layout.list_item_my_online_photo);
        C4448t.f(parent, "parent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G i(AbstractC4348y.MyPhotoItem myPhotoItem, AbstractC5091v7 bind) {
        C4448t.f(bind, "$this$bind");
        NewBadgeView newBadge = bind.f54243E;
        C4448t.e(newBadge, "newBadge");
        newBadge.setVisibility(myPhotoItem.getShowNewBadge() ? 0 : 8);
        String imageUrl = myPhotoItem.getImageUrl();
        if (Ua.s.i0(imageUrl)) {
            bind.f54241C.setImageResource(R$drawable.card_online_photo);
        } else {
            ImageView myPhotoImage = bind.f54241C;
            C4448t.e(myPhotoImage, "myPhotoImage");
            p311xa.K.i(myPhotoImage, imageUrl, R$drawable.card_online_photo, null, null, false, 28, null);
        }
        return p337za.G.f62060a;
    }

    public final void h(final AbstractC4348y.MyPhotoItem item) {
        C4448t.f(item, "item");
        e(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.i(item, (AbstractC5091v7) obj);
            }
        });
    }
}
