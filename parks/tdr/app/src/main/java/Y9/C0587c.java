package Y9;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.X;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.n2;

/* JADX INFO: renamed from: Y9.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CdConfirmationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR6\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R6\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R*\u0010!\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010%\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R*\u0010-\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u00101\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R*\u00105\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010*\"\u0004\b4\u0010,R*\u0010=\u001a\u0002062\u0006\u0010\u000e\u001a\u0002068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010?\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001c\u001a\u0004\b?\u0010\u001e\"\u0004\b@\u0010 ¨\u0006A"}, d2 = {"LY9/c;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lx7/n2;", "y", "Lx7/n2;", "binding", "Lkotlin/Function0;", "Lza/G;", "value", "z", "LKa/a;", "getOnClickMinus", "()LKa/a;", "setOnClickMinus", "(LKa/a;)V", "onClickMinus", "A", "getOnClickPlus", "setOnClickPlus", "onClickPlus", "", "B", "Z", "getMinusIsEnabled", "()Z", "setMinusIsEnabled", "(Z)V", "minusIsEnabled", "C", "getPlusIsEnabled", "setPlusIsEnabled", "plusIsEnabled", "", "D", "I", "getProductSetCount", "()I", "setProductSetCount", "(I)V", "productSetCount", "E", "getSumPrice", "setSumPrice", "sumPrice", "F", "getSamePriceRemainingCount", "setSamePriceRemainingCount", "samePriceRemainingCount", "", "G", "Ljava/lang/String;", "getCdImage", "()Ljava/lang/String;", "setCdImage", "(Ljava/lang/String;)V", "cdImage", "H", "isProductNoticeDisplayed", "setProductNoticeDisplayed", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0587c extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickPlus;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean minusIsEnabled;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean plusIsEnabled;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private int productSetCount;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private int sumPrice;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private int samePriceRemainingCount;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private String cdImage;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean isProductNoticeDisplayed;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final n2 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickMinus;

    public /* synthetic */ C0587c(Context context, AttributeSet attributeSet, int i, C1338k c1338k) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G I() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G J() {
        return p079za.G.a;
    }

    public final String getCdImage() {
        return this.cdImage;
    }

    public final boolean getMinusIsEnabled() {
        return this.minusIsEnabled;
    }

    public final Ka.a<p079za.G> getOnClickMinus() {
        return this.onClickMinus;
    }

    public final Ka.a<p079za.G> getOnClickPlus() {
        return this.onClickPlus;
    }

    public final boolean getPlusIsEnabled() {
        return this.plusIsEnabled;
    }

    public final int getProductSetCount() {
        return this.productSetCount;
    }

    public final int getSamePriceRemainingCount() {
        return this.samePriceRemainingCount;
    }

    public final int getSumPrice() {
        return this.sumPrice;
    }

    public final void setCdImage(String value) {
        C1346t.f(value, "value");
        if (Ua.s.i0(value)) {
            return;
        }
        this.cdImage = value;
        ImageView cdImage = this.binding.x;
        C1346t.e(cdImage, "cdImage");
        U7.J.i(cdImage, value, R.drawable.img_cd_small_noimage, null, null, false, 28, null);
    }

    public final void setMinusIsEnabled(boolean z) {
        this.minusIsEnabled = z;
        this.binding.B.setEnabled(z);
    }

    public final void setOnClickMinus(Ka.a<p079za.G> value) {
        C1346t.f(value, "value");
        this.onClickMinus = value;
        ImageView minusToggleImage = this.binding.B;
        C1346t.e(minusToggleImage, "minusToggleImage");
        minusToggleImage.setOnClickListener(new X(value));
    }

    public final void setOnClickPlus(Ka.a<p079za.G> value) {
        C1346t.f(value, "value");
        this.onClickPlus = value;
        ImageView plusToggleImage = this.binding.D;
        C1346t.e(plusToggleImage, "plusToggleImage");
        plusToggleImage.setOnClickListener(new X(value));
    }

    public final void setPlusIsEnabled(boolean z) {
        this.plusIsEnabled = z;
        this.binding.D.setEnabled(z);
    }

    public final void setProductNoticeDisplayed(boolean z) {
        this.isProductNoticeDisplayed = z;
        TextView textProductNotice = this.binding.G;
        C1346t.e(textProductNotice, "textProductNotice");
        textProductNotice.setVisibility(z && this.samePriceRemainingCount > 0 ? 0 : 8);
    }

    public final void setProductSetCount(int i) {
        this.productSetCount = i;
        this.binding.C.setText(String.valueOf(i));
    }

    public final void setSamePriceRemainingCount(int i) {
        this.samePriceRemainingCount = i;
        TextView textView = this.binding.G;
        C1346t.c(textView);
        textView.setVisibility(i > 0 && this.isProductNoticeDisplayed ? 0 : 8);
        textView.setText(textView.getContext().getString(R.string.label_product_sum_notice, Integer.valueOf(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSumPrice(int i) {
        this.sumPrice = i;
        this.binding.A.setText(getContext().getString(R.string.unit_yen, Integer.valueOf(i)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0587c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        this.onClickMinus = new Ka.a() { // from class: Y9.a
            @Override // Ka.a
            public final Object invoke() {
                return C0587c.I();
            }
        };
        this.onClickPlus = new Ka.a() { // from class: Y9.b
            @Override // Ka.a
            public final Object invoke() {
                return C0587c.J();
            }
        };
        this.minusIsEnabled = true;
        this.plusIsEnabled = true;
        this.cdImage = "";
        this.isProductNoticeDisplayed = true;
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_order_content_confirmation_cd, this, true);
    }
}
