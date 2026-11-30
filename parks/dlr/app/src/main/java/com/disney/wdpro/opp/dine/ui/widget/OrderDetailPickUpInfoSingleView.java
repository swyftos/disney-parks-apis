package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.animations.OrderDetailAnimationConstantsKt;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.databinding.OppDineOrderDetailPickUpDetailSingleBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0007J\u000e\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R(\u0010\u001c\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailPickUpInfoSingleView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", OppStringUtils.EMPTY_STRING, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineOrderDetailPickUpDetailSingleBinding;", "value", OppStringUtils.EMPTY_STRING, "headerSize", "getHeaderSize", "()F", "setHeaderSize", "(F)V", OppStringUtils.EMPTY_STRING, "headerText", "getHeaderText", "()Ljava/lang/String;", "setHeaderText", "(Ljava/lang/String;)V", "contentSize", "getContentSize", "setContentSize", "contentText", "getContentText", "setContentText", "fadeTextToWhite", OppStringUtils.EMPTY_STRING, "color", "setTextToWhite", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderDetailPickUpInfoSingleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderDetailPickUpInfoSingleView.kt\ncom/disney/wdpro/opp/dine/ui/widget/OrderDetailPickUpInfoSingleView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
public final class OrderDetailPickUpInfoSingleView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private final OppDineOrderDetailPickUpDetailSingleBinding binding;
    private float contentSize;

    @Nullable
    private String contentText;
    private float headerSize;

    @Nullable
    private String headerText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrderDetailPickUpInfoSingleView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void fadeTextToWhite(int color) {
        TextView textView = this.binding.oppDinePickUpDetailTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "oppDinePickUpDetailTitle");
        OrderDetailAnimationConstantsKt.readyForPickupTransitionFade(textView, (String) null, Integer.valueOf(color));
        TextView textView2 = this.binding.oppDinePickUpDetailTitle;
        Intrinsics.checkNotNullExpressionValue(textView2, "oppDinePickUpDetailTitle");
        OrderDetailAnimationConstantsKt.readyForPickupTransitionFade(textView2, (String) null, Integer.valueOf(color));
    }

    public final float getContentSize() {
        return this.contentSize;
    }

    @Nullable
    public final String getContentText() {
        return this.contentText;
    }

    public final float getHeaderSize() {
        return this.headerSize;
    }

    @Nullable
    public final String getHeaderText() {
        return this.headerText;
    }

    public final void setContentSize(float f) {
        this.binding.oppDinePickUpDetailContent.setTextSize(f);
        this.contentSize = f;
    }

    public final void setContentText(@Nullable String str) {
        if (str != null && str.length() != 0) {
            this.binding.oppDinePickUpDetailContent.setText(str);
        }
        this.contentText = str;
    }

    public final void setHeaderSize(float f) {
        this.binding.oppDinePickUpDetailTitle.setTextSize(f);
        this.headerSize = f;
    }

    public final void setHeaderText(@Nullable String str) {
        if (str != null && str.length() != 0) {
            this.binding.oppDinePickUpDetailTitle.setText(str);
        }
        this.headerText = str;
    }

    public final void setTextToWhite(int color) {
        this.binding.oppDinePickUpDetailTitle.setTextColor(color);
        this.binding.oppDinePickUpDetailContent.setTextColor(color);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrderDetailPickUpInfoSingleView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OrderDetailPickUpInfoSingleView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OppDineOrderDetailPickUpDetailSingleBinding oppDineOrderDetailPickUpDetailSingleBindingInflate = OppDineOrderDetailPickUpDetailSingleBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(oppDineOrderDetailPickUpDetailSingleBindingInflate, "inflate(...)");
        this.binding = oppDineOrderDetailPickUpDetailSingleBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.OrderDetailPickUpInfoSingleAttrs, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.OrderDetailPickUpInfoSingleAttrs_headerText);
            if (string != null) {
                setHeaderText(string);
            }
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.OrderDetailPickUpInfoSingleAttrs_contentText);
            if (string2 != null) {
                setContentText(string2);
            }
            setContentSize(typedArrayObtainStyledAttributes.getFloat(R.styleable.OrderDetailPickUpInfoSingleAttrs_contentSize, 16.0f));
            setHeaderSize(typedArrayObtainStyledAttributes.getFloat(R.styleable.OrderDetailPickUpInfoSingleAttrs_headerSize, 16.0f));
            typedArrayObtainStyledAttributes.recycle();
            this.headerText = OppStringUtils.EMPTY_STRING;
            this.contentText = OppStringUtils.EMPTY_STRING;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ OrderDetailPickUpInfoSingleView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
