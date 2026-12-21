package X9;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5015n2;
import p311xa.f1;

/* JADX INFO: renamed from: X9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DownloadConfirmationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"LX9/d;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lza/G;", "I", "()V", "", "photoCount", "", "errorMessage", "H", "(ILjava/lang/String;)V", "Lt7/n2;", "y", "Lt7/n2;", "binding", "value", "z", "getSumPrice", "()I", "setSumPrice", "(I)V", "sumPrice", "A", "getDownloadableSizeSamePrice", "setDownloadableSizeSamePrice", "downloadableSizeSamePrice", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2029d extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private int downloadableSizeSamePrice;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5015n2 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int sumPrice;

    public /* synthetic */ C2029d(Context context, AttributeSet attributeSet, int i10, C4440k c4440k) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    private final void I() {
        TextView textNumber = this.binding.f53773y;
        C4448t.e(textNumber, "textNumber");
        f1.d(textNumber, R$color.f37732o2);
        TextView textOrderCount = this.binding.f53774z;
        C4448t.e(textOrderCount, "textOrderCount");
        f1.d(textOrderCount, R$color.f37732o2);
        TextView textProductSum = this.binding.f53768C;
        C4448t.e(textProductSum, "textProductSum");
        textProductSum.setVisibility(8);
        TextView textSum = this.binding.f53770E;
        C4448t.e(textSum, "textSum");
        textSum.setVisibility(8);
        TextView textProductNotice = this.binding.f53767B;
        C4448t.e(textProductNotice, "textProductNotice");
        textProductNotice.setVisibility(8);
    }

    public final void H(int photoCount, String errorMessage) {
        this.binding.f53774z.setText(getContext().getString(R$string.label_product_set_count, Integer.valueOf(photoCount)));
        TextView textErrorMessage = this.binding.f53772x;
        C4448t.e(textErrorMessage, "textErrorMessage");
        f1.j(textErrorMessage, errorMessage);
        TextView textErrorMessage2 = this.binding.f53772x;
        C4448t.e(textErrorMessage2, "textErrorMessage");
        if (textErrorMessage2.getVisibility() == 0) {
            I();
        }
    }

    public final int getDownloadableSizeSamePrice() {
        return this.downloadableSizeSamePrice;
    }

    public final int getSumPrice() {
        return this.sumPrice;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final void setDownloadableSizeSamePrice(int i10) {
        boolean z10;
        this.downloadableSizeSamePrice = i10;
        TextView textView = this.binding.f53767B;
        C4448t.c(textView);
        if (i10 > 0) {
            TextView textErrorMessage = this.binding.f53772x;
            C4448t.e(textErrorMessage, "textErrorMessage");
            if (textErrorMessage.getVisibility() == 8) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        textView.setVisibility(z10 ? 0 : 8);
        textView.setText(textView.getContext().getString(R$string.label_product_sum_notice, Integer.valueOf(i10)));
    }

    public final void setSumPrice(int i10) {
        this.sumPrice = i10;
        this.binding.f53770E.setText(getContext().getString(R$string.unit_yen, Integer.valueOf(i10)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2029d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        this.binding = (AbstractC5015n2) androidx.databinding.f.e(LayoutInflater.from(context), R$layout.custom_order_content_confirmation_download, this, true);
    }
}
