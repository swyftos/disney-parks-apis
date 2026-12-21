package T9;

import K8.AbstractC0970a;
import Ka.l;
import android.content.Context;
import android.view.ViewGroup;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.J7;
import p337za.G;

/* JADX INFO: compiled from: DownloadHeaderViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"LT9/b;", "LK8/a;", "Lt7/J7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "LT9/c;", "photoListGroup", "", "isShowSelect", "isAllSelect", "Lza/G;", "h", "(LT9/c;ZZ)V", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "b", "Landroid/content/Context;", "context", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends AbstractC0970a<J7> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ViewGroup parent) {
        super(parent, R$layout.list_item_photo_list_header);
        C4448t.f(parent, "parent");
        this.context = parent.getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i(b bVar, DownloadPhotoListGroup downloadPhotoListGroup, boolean z10, boolean z11, J7 bind) {
        C4448t.f(bind, "$this$bind");
        String string = bVar.context.getString(R$string.format_photo_list_order_date);
        C4448t.e(string, "getString(...)");
        Date downloadOrderDate = downloadPhotoListGroup.getDownloadOrderDate();
        String strA = null;
        bind.G(downloadOrderDate != null ? O.a(downloadOrderDate, string) : null);
        Date downloadExpirationDate = downloadPhotoListGroup.getDownloadExpirationDate();
        if (downloadExpirationDate != null) {
            String string2 = bVar.context.getString(R$string.label_photo_list_download_expiration_notice);
            C4448t.e(string2, "getString(...)");
            strA = O.a(downloadExpirationDate, string2);
        }
        bind.E(strA);
        bind.F(Boolean.valueOf(z10));
        bind.D(Boolean.valueOf(z11));
        return G.f62060a;
    }

    public final void h(final DownloadPhotoListGroup photoListGroup, final boolean isShowSelect, final boolean isAllSelect) {
        C4448t.f(photoListGroup, "photoListGroup");
        e(new l() { // from class: T9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.i(this.f11347a, photoListGroup, isShowSelect, isAllSelect, (J7) obj);
            }
        });
    }
}
