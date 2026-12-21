package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$integer;
import jp.tokyodisneyresort.portalapp.R$styleable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OlcHorizontalMenuRecyclerView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/OlcHorizontalMenuRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "h1", "Z", "hasPercentWidthItem", "Landroid/graphics/drawable/Drawable;", "i1", "Landroid/graphics/drawable/Drawable;", "dividerDrawable", "Ljp/tokyodisneyresort/portalapp/ui/main/my/C3;", "value", "getButtonAdapter", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/C3;", "setButtonAdapter", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/C3;)V", "buttonAdapter", "j1", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OlcHorizontalMenuRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: h1, reason: collision with root package name and from kotlin metadata */
    private final boolean hasPercentWidthItem;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final Drawable dividerDrawable;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlcHorizontalMenuRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    public final C3 getButtonAdapter() {
        RecyclerView.h adapter = getAdapter();
        C4448t.d(adapter, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.OlcHorizontalMenuRecyclerAdapter");
        return (C3) adapter;
    }

    public final void setButtonAdapter(C3 value) {
        C4448t.f(value, "value");
        setAdapter(value);
        final int integer = getResources().getInteger(R$integer.threshold_item_count_button_width_equally);
        if (value.getGlobalSize() <= integer) {
            RecyclerView.p layoutManager = getLayoutManager();
            C4448t.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.K2(1);
            gridLayoutManager.m3(value.getGlobalSize() > 0 ? value.getGlobalSize() : 1);
            setLayoutManager(gridLayoutManager);
        } else if (this.hasPercentWidthItem) {
            final Context context = getContext();
            setLayoutManager(new LinearLayoutManager(context) { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.OlcHorizontalMenuRecyclerView$buttonAdapter$1
                @Override // androidx.recyclerview.widget.RecyclerView.p
                public boolean x(RecyclerView.q lp) {
                    if (lp != null) {
                        float fV0 = v0();
                        float f10 = this.f44875I.getResources().getDisplayMetrics().density;
                        int i10 = integer;
                        ((ViewGroup.MarginLayoutParams) lp).width = (int) (((fV0 - (f10 * i10)) - 1) / i10);
                    }
                    return true;
                }
            });
        } else {
            setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        o(new C4323t(this.dividerDrawable, 0));
    }

    public /* synthetic */ OlcHorizontalMenuRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcHorizontalMenuRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.OlcHorizontalMenuRecyclerView);
        C4448t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.hasPercentWidthItem = typedArrayObtainStyledAttributes.getBoolean(R$styleable.OlcHorizontalMenuRecyclerView_has_percent_width_item, false);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.OlcHorizontalMenuRecyclerView_divider_line);
        this.dividerDrawable = drawable == null ? p001a0.f.f(getResources(), R$drawable.divider_vertical, null) : drawable;
        typedArrayObtainStyledAttributes.recycle();
        setNestedScrollingEnabled(false);
    }
}
