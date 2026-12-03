package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.l;
import U7.C1923g;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;

/* JADX INFO: compiled from: OlcCheckBox.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR*\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\"R*\u0010$\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\"R.\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010/\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0011\"\u0004\b.\u0010\"R$\u00101\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0011\"\u0004\b0\u0010\"¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View$OnClickListener;", "listener", "Lza/G;", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "performClick", "()Z", "Landroid/widget/CheckBox;", "a", "Lza/k;", "getCheckBox", "()Landroid/widget/CheckBox;", "checkBox", "Landroid/widget/ImageView;", "b", "getUnavailableCheckImage", "()Landroid/widget/ImageView;", "unavailableCheckImage", "value", "c", "Z", "isError", "setError", "(Z)V", "d", "isShowUnavailableCheck", "setShowUnavailableCheck", "Lkotlin/Function1;", "e", "LKa/l;", "getOnCheckedChanged", "()LKa/l;", "setOnCheckedChanged", "(LKa/l;)V", "onCheckedChanged", "setChecked", "isChecked", "setAvailable", "isAvailable", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OlcCheckBox extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k checkBox;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k unavailableCheckImage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isError;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isShowUnavailableCheck;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private l<? super Boolean, G> onCheckedChanged;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlcCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(OlcCheckBox olcCheckBox, CompoundButton compoundButton, boolean z) {
        C1346t.f(compoundButton, "<unused var>");
        olcCheckBox.onCheckedChanged.invoke(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f(boolean z) {
        return G.a;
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

    public final void setAvailable(boolean z) {
        getCheckBox().setEnabled(z);
        if (this.isShowUnavailableCheck) {
            getCheckBox().setVisibility(!z ? 4 : 0);
            getUnavailableCheckImage().setVisibility(z ? 8 : 0);
        }
    }

    public final void setChecked(boolean z) {
        getCheckBox().setChecked(z);
    }

    public final void setError(boolean z) {
        if (this.isError == z) {
            return;
        }
        this.isError = z;
        C1923g.a(getCheckBox(), z ? R.color.selector_checkbox_error : R.color.selector_checkbox_normal);
    }

    public final void setOnCheckedChanged(l<? super Boolean, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onCheckedChanged = lVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener listener) {
        getCheckBox().setOnClickListener(listener);
    }

    public final void setShowUnavailableCheck(boolean z) {
        this.isShowUnavailableCheck = z;
        if (d()) {
            return;
        }
        getCheckBox().setVisibility(z ? 4 : 0);
        getUnavailableCheckImage().setVisibility(z ? 0 : 8);
    }

    public /* synthetic */ OlcCheckBox(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.checkBox = C1287j.e(this, R.id.inner_check_box);
        this.unavailableCheckImage = C1287j.e(this, R.id.unavailable_check);
        this.isShowUnavailableCheck = true;
        this.onCheckedChanged = new l() { // from class: L8.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcCheckBox.f(((Boolean) obj).booleanValue());
            }
        };
        View.inflate(context, R.layout.custom_olc_check_box, this);
        C1923g.a(getCheckBox(), R.color.selector_checkbox_normal);
        getCheckBox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: L8.K
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                OlcCheckBox.c(this.a, compoundButton, z);
            }
        });
    }
}
