package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.profile_ui.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListItemCta.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0013J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\n2\b\b\u0001\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0013J\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\r¢\u0006\u0004\b!\u0010\u0010R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/go/disney/disneycruise/common/view/ListItemCta;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "init", "(Landroid/util/AttributeSet;I)V", "", "icon", "setIcon", "(Ljava/lang/String;)V", "iconAppearance", "setIconAppearance", "(I)V", "title", "setTitle", "titleAppearance", "setTitleAppearance", "", "visible", "setNotificationIconVisibility", "(Z)V", "removeTopAndBottomMargins", "()V", "marginStart", "setMarginBetweenIconAndTitle", "theme", "applyTheme", "Landroid/widget/TextView;", "iconTextView", "Landroid/widget/TextView;", "titleTextView", "Landroid/view/View;", "notificationIconView", "Landroid/view/View;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ListItemCta extends RelativeLayout {
    private TextView iconTextView;
    private View notificationIconView;
    private TextView titleTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemCta(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        init(attributeSet, 0);
    }

    private final void init(AttributeSet attrs, int defStyle) {
        LayoutInflater.from(getContext()).inflate(R$layout.view_common_list_item_cta, (ViewGroup) this, true);
        this.iconTextView = (TextView) findViewById(R$id.iconTextView);
        this.titleTextView = (TextView) findViewById(R$id.titleTextView);
        this.notificationIconView = findViewById(R$id.notificationIconView);
    }

    public final void setIcon(String icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        TextView textView = this.iconTextView;
        if (textView != null) {
            textView.setText(icon);
        }
    }

    public final void setIconAppearance(int iconAppearance) {
        TextView textView = this.iconTextView;
        if (textView != null) {
            textView.setTextAppearance(iconAppearance);
        }
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.titleTextView;
        if (textView != null) {
            textView.setText(title);
        }
    }

    public final void setTitleAppearance(int titleAppearance) {
        TextView textView = this.titleTextView;
        if (textView != null) {
            textView.setTextAppearance(titleAppearance);
        }
    }

    public final void setNotificationIconVisibility(boolean visible) {
        if (visible) {
            View view = this.notificationIconView;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.notificationIconView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public final void removeTopAndBottomMargins() {
        TextView textView = this.titleTextView;
        ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.zero_dimension);
        marginLayoutParams.bottomMargin = getContext().getResources().getDimensionPixelSize(R.dimen.zero_dimension);
        TextView textView2 = this.titleTextView;
        if (textView2 != null) {
            textView2.setLayoutParams(marginLayoutParams);
        }
    }

    public final void setMarginBetweenIconAndTitle(int marginStart) {
        TextView textView = this.titleTextView;
        ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(getContext().getResources().getDimensionPixelSize(marginStart));
        TextView textView2 = this.titleTextView;
        if (textView2 != null) {
            textView2.setLayoutParams(marginLayoutParams);
        }
    }

    public final void applyTheme(String theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        if (theme.length() <= 0 || !Intrinsics.areEqual(theme, "white")) {
            return;
        }
        TextView textView = this.iconTextView;
        if (textView != null) {
            textView.setTextColor(-1);
        }
        TextView textView2 = this.titleTextView;
        if (textView2 != null) {
            textView2.setTextColor(-1);
        }
    }
}
