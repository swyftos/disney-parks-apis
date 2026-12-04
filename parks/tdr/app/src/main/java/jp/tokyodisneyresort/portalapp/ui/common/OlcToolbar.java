package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.a;
import U7.M;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC1270a0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: OlcToolbar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001b\u0010\u0012J\u001b\u0010\u001e\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "Landroidx/appcompat/widget/Toolbar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "", "getTitle", "()Ljava/lang/CharSequence;", "titleText", "setTitle", "(Ljava/lang/CharSequence;)V", "color", "setTitleTextColorNonOverride", "(I)V", "Landroid/graphics/drawable/Drawable;", "icon", "setNavigationIcon", "(Landroid/graphics/drawable/Drawable;)V", "text", "setNavigationText", "Lkotlin/Function0;", "onClick", "setNavigationTextClicks", "(LKa/a;)V", "Landroid/widget/TextView;", "q0", "Landroid/widget/TextView;", "title", "r0", "navigationText", "", "s0", "Z", "applySystemTopInsets", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OlcToolbar extends Toolbar {

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    private TextView title;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    private TextView navigationText;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    private final boolean applySystemTopInsets;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlcToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    public CharSequence getTitle() {
        CharSequence text;
        TextView textView = this.title;
        return (textView == null || (text = textView.getText()) == null) ? "" : text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.applySystemTopInsets) {
            M.k(this, false, 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setNavigationIcon(Drawable icon) {
        TextView textView = this.navigationText;
        if (textView != null) {
            removeView(textView);
            this.navigationText = null;
        }
        super.setNavigationIcon(icon);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setNavigationText(CharSequence text) {
        setNavigationIcon(null);
        TextView textView = this.navigationText;
        if (textView == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_toolbar_navigation_text, (ViewGroup) this, false);
            C1346t.d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView2 = (TextView) viewInflate;
            this.navigationText = textView2;
            addView(textView2);
            textView = this.navigationText;
        }
        if (textView != null) {
            textView.setText(text);
        }
    }

    public final void setNavigationTextClicks(a<G> onClick) {
        C1346t.f(onClick, "onClick");
        TextView textView = this.navigationText;
        if (textView != null) {
            textView.setOnClickListener(new ViewOnClickListenerC1270a0(textView, onClick));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitle(CharSequence titleText) {
        TextView textView = this.title;
        if (textView == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_toolbar_title, (ViewGroup) this, false);
            C1346t.d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView2 = (TextView) viewInflate;
            this.title = textView2;
            addView(textView2);
            textView = this.title;
        }
        if (textView != null) {
            textView.setText(titleText);
        }
    }

    public final void setTitleTextColorNonOverride(int color) {
        TextView textView = this.title;
        if (textView != null) {
            textView.setTextColor(color);
        }
    }

    public /* synthetic */ OlcToolbar(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? android.R.attr.toolbarStyle : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        setContentInsetStartWithNavigation(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OlcToolbar, i, 0);
        C1346t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.applySystemTopInsets = typedArrayObtainStyledAttributes.getBoolean(R.styleable.OlcToolbar_apply_system_top_insets, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
