package X9;

import Ka.l;
import L8.AbstractC0360a;
import android.content.Context;
import android.view.ViewGroup;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.P7;

/* JADX INFO: compiled from: PurchaseSubHeaderViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"LX9/f;", "LL8/a;", "Lx7/P7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "LX9/c;", "photoListGroup", "", "isShowSelect", "isAllSelect", "Lza/G;", "h", "(LX9/c;ZZ)V", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "b", "Landroid/content/Context;", "context", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class f extends AbstractC0360a<P7> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ViewGroup parent) {
        super(parent, R.layout.list_item_photo_list_sub_header);
        C1346t.f(parent, "parent");
        this.context = parent.getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i(PurchasePhotoListGroup purchasePhotoListGroup, f fVar, boolean z, boolean z2, P7 bind) {
        C1346t.f(bind, "$this$bind");
        String photoSpot = purchasePhotoListGroup.getPhotoSpot();
        if (photoSpot == null) {
            photoSpot = fVar.context.getString(R.string.label_photo_list_spot_name);
            C1346t.e(photoSpot, "getString(...)");
        }
        bind.E(photoSpot);
        bind.w.J(purchasePhotoListGroup.getPhotoSpotImage(), purchasePhotoListGroup.getPhotoSpotType(), purchasePhotoListGroup.getPhotoSpot() != null ? R.drawable.icon_disney_photo_02 : 0);
        bind.F(Boolean.valueOf(z));
        bind.D(Boolean.valueOf(z2));
        return G.a;
    }

    public final void h(final PurchasePhotoListGroup photoListGroup, final boolean isShowSelect, final boolean isAllSelect) {
        C1346t.f(photoListGroup, "photoListGroup");
        e(new l() { // from class: X9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return f.i(photoListGroup, this, isShowSelect, isAllSelect, (P7) obj);
            }
        });
    }
}
