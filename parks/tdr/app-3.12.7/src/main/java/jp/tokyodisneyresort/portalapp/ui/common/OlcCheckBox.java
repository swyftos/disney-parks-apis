package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5719g;
import p337za.G;
import p337za.k;

/* JADX INFO: compiled from: OlcCheckBox.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR*\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\"R*\u0010$\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\"R.\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010/\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0011\"\u0004\b.\u0010\"R$\u00101\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0011\"\u0004\b0\u0010\"¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View$OnClickListener;", "listener", "Lza/G;", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "performClick", "()Z", "Landroid/widget/CheckBox;", "a", "Lza/k;", "getCheckBox", "()Landroid/widget/CheckBox;", "checkBox", "Landroid/widget/ImageView;", "b", "getUnavailableCheckImage", "()Landroid/widget/ImageView;", "unavailableCheckImage", "value", "c", "Z", "isError", "setError", "(Z)V", "d", "isShowUnavailableCheck", "setShowUnavailableCheck", "Lkotlin/Function1;", "e", "LKa/l;", "getOnCheckedChanged", "()LKa/l;", "setOnCheckedChanged", "(LKa/l;)V", "onCheckedChanged", "setChecked", "isChecked", "setAvailable", "isAvailable", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OlcCheckBox extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k checkBox;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k unavailableCheckImage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isError;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isShowUnavailableCheck;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private l<? super Boolean, G> onCheckedChanged;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlcCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(OlcCheckBox olcCheckBox, CompoundButton compoundButton, boolean z10) {
        C4448t.f(compoundButton, "<unused var>");
        olcCheckBox.onCheckedChanged.invoke(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f(boolean z10) {
        return G.f62060a;
    }

    private final CheckBox getCheckBox() {
        return (CheckBox) this.checkBox.getValue();
    }

    private final ImageView getUnavailableCheckImage() {
        return (ImageView) this.unavailableCheckImage.getValue();
    }

    public final boolean d() {
        return getCheckBox().isEnabled();
    }

    public final boolean e() {
        return getCheckBox().isChecked();
    }

    public final l<Boolean, G> getOnCheckedChanged() {
        return this.onCheckedChanged;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return getCheckBox().performClick();
    }

    public final void setAvailable(boolean z10) {
        getCheckBox().setEnabled(z10);
        if (this.isShowUnavailableCheck) {
            getCheckBox().setVisibility(!z10 ? 4 : 0);
            getUnavailableCheckImage().setVisibility(z10 ? 8 : 0);
        }
    }

    public final void setChecked(boolean z10) {
        getCheckBox().setChecked(z10);
    }

    public final void setError(boolean z10) {
        if (this.isError == z10) {
            return;
        }
        this.isError = z10;
        C5719g.a(getCheckBox(), z10 ? R$color.selector_checkbox_error : R$color.selector_checkbox_normal);
    }

    public final void setOnCheckedChanged(l<? super Boolean, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onCheckedChanged = lVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener listener) {
        getCheckBox().setOnClickListener(listener);
    }

    public final void setShowUnavailableCheck(boolean z10) {
        this.isShowUnavailableCheck = z10;
        if (d()) {
            return;
        }
        getCheckBox().setVisibility(z10 ? 4 : 0);
        getUnavailableCheckImage().setVisibility(z10 ? 0 : 8);
    }

    public /* synthetic */ OlcCheckBox(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcCheckBox(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.checkBox = C4382l.e(this, R$id.inner_check_box);
        this.unavailableCheckImage = C4382l.e(this, R$id.unavailable_check);
        this.isShowUnavailableCheck = true;
        this.onCheckedChanged = new l() { // from class: K8.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcCheckBox.f(((Boolean) obj).booleanValue());
            }
        };
        View.inflate(context, R$layout.custom_olc_check_box, this);
        C5719g.a(getCheckBox(), R$color.selector_checkbox_normal);
        getCheckBox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: K8.L
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                OlcCheckBox.c(this.f4926a, compoundButton, z10);
            }
        });
    }
}
