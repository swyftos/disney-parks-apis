package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import com.disney.wdpro.ma.orion.payments.pam.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/CustomNestedScrollView;", "Landroidx/core/widget/NestedScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Landroidx/lifecycle/m0;", "", "isScrollEnabledLiveData", "", "setScrollEnabledLiveData", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/m0;)V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "performClick", "()Z", "_isScrollEnabled", "Z", "value", "isScrollEnabled", "setScrollEnabled", "(Z)V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CustomNestedScrollView extends NestedScrollView {
    public static final int $stable = 8;
    private boolean _isScrollEnabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomNestedScrollView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setScrollEnabledLiveData$lambda$0(CustomNestedScrollView customNestedScrollView, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        customNestedScrollView._isScrollEnabled = bool.booleanValue();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: isScrollEnabled, reason: from getter */
    public final boolean get_isScrollEnabled() {
        return this._isScrollEnabled;
    }

    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (get_isScrollEnabled()) {
            return super.onInterceptTouchEvent(ev);
        }
        return false;
    }

    public boolean onTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (get_isScrollEnabled()) {
            return super.onTouchEvent(ev);
        }
        if (ev.getAction() == 1) {
            return performClick();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean performClick() {
        return super/*android.view.View*/.performClick();
    }

    public final void setScrollEnabled(boolean z) {
        this._isScrollEnabled = z;
    }

    public final void setScrollEnabledLiveData(@NotNull e0 lifecycleOwner, @NotNull m0<Boolean> isScrollEnabledLiveData) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(isScrollEnabledLiveData, "isScrollEnabledLiveData");
        isScrollEnabledLiveData.observe(lifecycleOwner, new CustomNestedScrollView$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.a
            public final Object invoke(Object obj) {
                return CustomNestedScrollView.setScrollEnabledLiveData$lambda$0(this.a, (Boolean) obj);
            }
        }));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomNestedScrollView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomNestedScrollView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CustomNestedScrollView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this._isScrollEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CustomNestedScrollView_isScrollable, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ CustomNestedScrollView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
