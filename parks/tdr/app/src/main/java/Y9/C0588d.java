package Y9;

import U7.d1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.p2;

/* JADX INFO: renamed from: Y9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DownloadConfirmationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010 \u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001b¨\u0006!"}, d2 = {"LY9/d;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lza/G;", "H", "()V", "", "photoCount", "", "errorMessage", "G", "(ILjava/lang/String;)V", "Lx7/p2;", "y", "Lx7/p2;", "binding", "value", "z", "I", "getSumPrice", "()I", "setSumPrice", "(I)V", "sumPrice", "A", "getDownloadableSizeSamePrice", "setDownloadableSizeSamePrice", "downloadableSizeSamePrice", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0588d extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int downloadableSizeSamePrice;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final p2 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private int sumPrice;

    public /* synthetic */ C0588d(Context context, AttributeSet attributeSet, int i, C1338k c1338k) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void H() {
        TextView textNumber = this.binding.y;
        C1346t.e(textNumber, "textNumber");
        d1.d(textNumber, R.color.o2);
        TextView textOrderCount = this.binding.z;
        C1346t.e(textOrderCount, "textOrderCount");
        d1.d(textOrderCount, R.color.o2);
        TextView textProductSum = this.binding.C;
        C1346t.e(textProductSum, "textProductSum");
        textProductSum.setVisibility(8);
        TextView textSum = this.binding.E;
        C1346t.e(textSum, "textSum");
        textSum.setVisibility(8);
        TextView textProductNotice = this.binding.B;
        C1346t.e(textProductNotice, "textProductNotice");
        textProductNotice.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G(int photoCount, String errorMessage) {
        this.binding.z.setText(getContext().getString(R.string.label_product_set_count, Integer.valueOf(photoCount)));
        TextView textErrorMessage = this.binding.x;
        C1346t.e(textErrorMessage, "textErrorMessage");
        d1.j(textErrorMessage, errorMessage);
        TextView textErrorMessage2 = this.binding.x;
        C1346t.e(textErrorMessage2, "textErrorMessage");
        if (textErrorMessage2.getVisibility() == 0) {
            H();
        }
    }

    public final int getDownloadableSizeSamePrice() {
        return this.downloadableSizeSamePrice;
    }

    public final int getSumPrice() {
        return this.sumPrice;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final void setDownloadableSizeSamePrice(int i) {
        boolean z;
        this.downloadableSizeSamePrice = i;
        TextView textView = this.binding.B;
        C1346t.c(textView);
        if (i > 0) {
            TextView textErrorMessage = this.binding.x;
            C1346t.e(textErrorMessage, "textErrorMessage");
            if (textErrorMessage.getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        textView.setVisibility(z ? 0 : 8);
        textView.setText(textView.getContext().getString(R.string.label_product_sum_notice, Integer.valueOf(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSumPrice(int i) {
        this.sumPrice = i;
        this.binding.E.setText(getContext().getString(R.string.unit_yen, Integer.valueOf(i)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0588d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_order_content_confirmation_download, this, true);
    }
}
