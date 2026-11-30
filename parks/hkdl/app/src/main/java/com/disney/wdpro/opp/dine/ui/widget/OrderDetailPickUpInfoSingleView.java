package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import iy.k;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx.l;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R.\u0010#\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001f¨\u0006&"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailPickUpInfoSingleView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "", "setTextToWhite", "(I)V", "Liy/k;", "binding", "Liy/k;", "", "value", "headerSize", "F", "getHeaderSize", "()F", "setHeaderSize", "(F)V", "", "headerText", "Ljava/lang/String;", "getHeaderText", "()Ljava/lang/String;", "setHeaderText", "(Ljava/lang/String;)V", "contentSize", "getContentSize", "setContentSize", "contentText", "getContentText", "setContentText", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderDetailPickUpInfoSingleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderDetailPickUpInfoSingleView.kt\ncom/disney/wdpro/opp/dine/ui/widget/OrderDetailPickUpInfoSingleView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
public final class OrderDetailPickUpInfoSingleView extends ConstraintLayout {
    private final k binding;
    private float contentSize;
    private String contentText;
    private float headerSize;
    private String headerText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrderDetailPickUpInfoSingleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getContentSize() {
        return this.contentSize;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final float getHeaderSize() {
        return this.headerSize;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final void setContentSize(float f) {
        this.binding.oppDinePickUpDetailContent.setTextSize(f);
        this.contentSize = f;
    }

    public final void setContentText(String str) {
        if (str != null && str.length() != 0) {
            this.binding.oppDinePickUpDetailContent.setText(str);
        }
        this.contentText = str;
    }

    public final void setHeaderSize(float f) {
        this.binding.oppDinePickUpDetailTitle.setTextSize(f);
        this.headerSize = f;
    }

    public final void setHeaderText(String str) {
        if (str != null && str.length() != 0) {
            this.binding.oppDinePickUpDetailTitle.setText(str);
        }
        this.headerText = str;
    }

    public final void setTextToWhite(int color) {
        this.binding.oppDinePickUpDetailTitle.setTextColor(color);
        this.binding.oppDinePickUpDetailContent.setTextColor(color);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OrderDetailPickUpInfoSingleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        k kVarC = k.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(kVarC, "inflate(...)");
        this.binding = kVarC;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, l.OrderDetailPickUpInfoSingleAttrs, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(l.OrderDetailPickUpInfoSingleAttrs_headerText);
            if (string != null) {
                setHeaderText(string);
            }
            String string2 = typedArrayObtainStyledAttributes.getString(l.OrderDetailPickUpInfoSingleAttrs_contentText);
            if (string2 != null) {
                setContentText(string2);
            }
            setContentSize(typedArrayObtainStyledAttributes.getFloat(l.OrderDetailPickUpInfoSingleAttrs_contentSize, 16.0f));
            setHeaderSize(typedArrayObtainStyledAttributes.getFloat(l.OrderDetailPickUpInfoSingleAttrs_headerSize, 16.0f));
            typedArrayObtainStyledAttributes.recycle();
            this.headerText = "";
            this.contentText = "";
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ OrderDetailPickUpInfoSingleView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
