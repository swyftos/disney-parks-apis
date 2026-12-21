package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.a;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$styleable;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4365c0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.N;
import p337za.G;

/* JADX INFO: compiled from: OlcToolbar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001b\u0010\u0012J\u001b\u0010\u001e\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "Landroidx/appcompat/widget/Toolbar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "", "getTitle", "()Ljava/lang/CharSequence;", "titleText", "setTitle", "(Ljava/lang/CharSequence;)V", "color", "setTitleTextColorNonOverride", "(I)V", "Landroid/graphics/drawable/Drawable;", "icon", "setNavigationIcon", "(Landroid/graphics/drawable/Drawable;)V", "text", "setNavigationText", "Lkotlin/Function0;", "onClick", "setNavigationTextClicks", "(LKa/a;)V", "Landroid/widget/TextView;", "q0", "Landroid/widget/TextView;", "title", "r0", "navigationText", "", "s0", "Z", "applySystemTopInsets", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OlcToolbar extends Toolbar {

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    private TextView title;

    /* JADX INFO: renamed from: r0, reason: collision with root package name and from kotlin metadata */
    private TextView navigationText;

    /* JADX INFO: renamed from: s0, reason: collision with root package name and from kotlin metadata */
    private final boolean applySystemTopInsets;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlcToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getTitle() {
        CharSequence text;
        TextView textView = this.title;
        return (textView == null || (text = textView.getText()) == null) ? "" : text;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.applySystemTopInsets) {
            N.k(this, false, 1, null);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable icon) {
        TextView textView = this.navigationText;
        if (textView != null) {
            removeView(textView);
            this.navigationText = null;
        }
        super.setNavigationIcon(icon);
    }

    public final void setNavigationText(CharSequence text) {
        setNavigationIcon((Drawable) null);
        TextView textView = this.navigationText;
        if (textView == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.layout_toolbar_navigation_text, (ViewGroup) this, false);
            C4448t.d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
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
        C4448t.f(onClick, "onClick");
        TextView textView = this.navigationText;
        if (textView != null) {
            textView.setOnClickListener(new ViewOnClickListenerC4365c0(textView, onClick));
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence titleText) {
        TextView textView = this.title;
        if (textView == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.layout_toolbar_title, (ViewGroup) this, false);
            C4448t.d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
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

    public /* synthetic */ OlcToolbar(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R.attr.toolbarStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcToolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        setContentInsetStartWithNavigation(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.OlcToolbar, i10, 0);
        C4448t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.applySystemTopInsets = typedArrayObtainStyledAttributes.getBoolean(R$styleable.OlcToolbar_apply_system_top_insets, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
