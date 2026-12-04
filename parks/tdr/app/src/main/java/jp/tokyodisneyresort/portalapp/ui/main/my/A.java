package jp.tokyodisneyresort.portalapp.ui.main.my;

import L8.AbstractC0360a;
import android.view.ViewGroup;
import android.widget.ImageView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.NewBadgeView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import x7.x7;

/* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/A;", "LL8/a;", "Lx7/x7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$f;", "item", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/y$f;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class A extends AbstractC0360a<x7> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(ViewGroup parent) {
        super(parent, R.layout.list_item_my_online_photo);
        C1346t.f(parent, "parent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G i(AbstractC1257y.MyPhotoItem myPhotoItem, x7 bind) {
        C1346t.f(bind, "$this$bind");
        NewBadgeView newBadge = bind.E;
        C1346t.e(newBadge, "newBadge");
        newBadge.setVisibility(myPhotoItem.getShowNewBadge() ? 0 : 8);
        String imageUrl = myPhotoItem.getImageUrl();
        if (Ua.s.i0(imageUrl)) {
            bind.C.setImageResource(R.drawable.card_online_photo);
        } else {
            ImageView myPhotoImage = bind.C;
            C1346t.e(myPhotoImage, "myPhotoImage");
            U7.J.i(myPhotoImage, imageUrl, R.drawable.card_online_photo, null, null, false, 28, null);
        }
        return p079za.G.a;
    }

    public final void h(final AbstractC1257y.MyPhotoItem item) {
        C1346t.f(item, "item");
        e(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.i(item, (x7) obj);
            }
        });
    }
}
