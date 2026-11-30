package com.disney.wdpro.fnb.commons.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.disney.wdpro.fnb.commons.j;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zp.f;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR*\u0010#\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010)\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00104\u001a\u00020/2\u0006\u0010\u0012\u001a\u00020/8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/disney/wdpro/fnb/commons/views/DisneyVisaDiscountDisclaimerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", StringUtils.EMPTY, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", StringUtils.EMPTY, "b", "()V", "a", "Lzp/f;", "binding", "Lzp/f;", StringUtils.EMPTY, "value", "requiredTextSize", "F", "getRequiredTextSize", "()F", "setRequiredTextSize", "(F)V", "requiredIconHeight", "I", "getRequiredIconHeight", "()I", "setRequiredIconHeight", "(I)V", "requiredIconWidth", "getRequiredIconWidth", "setRequiredIconWidth", StringUtils.EMPTY, "divider", "Z", "getDivider", "()Z", "setDivider", "(Z)V", "iconDisclaimer", "Ljava/lang/Integer;", "getIconDisclaimer", "()Ljava/lang/Integer;", "setIconDisclaimer", "(Ljava/lang/Integer;)V", StringUtils.EMPTY, "getTextDisclaimer", "()Ljava/lang/String;", "setTextDisclaimer", "(Ljava/lang/String;)V", "textDisclaimer", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyVisaDiscountDisclaimerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyVisaDiscountDisclaimerView.kt\ncom/disney/wdpro/fnb/commons/views/DisneyVisaDiscountDisclaimerView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,88:1\n1#2:89\n257#3,2:90\n*S KotlinDebug\n*F\n+ 1 DisneyVisaDiscountDisclaimerView.kt\ncom/disney/wdpro/fnb/commons/views/DisneyVisaDiscountDisclaimerView\n*L\n61#1:90,2\n*E\n"})
public final class DisneyVisaDiscountDisclaimerView extends FrameLayout {
    public static final int $stable = 8;

    @NotNull
    private final f binding;
    private boolean divider;

    @Nullable
    private Integer iconDisclaimer;
    private int requiredIconHeight;
    private int requiredIconWidth;
    private float requiredTextSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DisneyVisaDiscountDisclaimerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        ViewExtKt.i(this.binding.containerView);
    }

    public final void b() {
        ViewExtKt.j(this.binding.containerView);
    }

    public final boolean getDivider() {
        return this.divider;
    }

    @Nullable
    public final Integer getIconDisclaimer() {
        return this.iconDisclaimer;
    }

    public final int getRequiredIconHeight() {
        return this.requiredIconHeight;
    }

    public final int getRequiredIconWidth() {
        return this.requiredIconWidth;
    }

    public final float getRequiredTextSize() {
        return this.requiredTextSize;
    }

    @NotNull
    public final String getTextDisclaimer() {
        return this.binding.disclaimerTextView.getText().toString();
    }

    public final void setDivider(boolean z) {
        View view = this.binding.bannerDivider;
        Intrinsics.checkNotNullExpressionValue(view, "bannerDivider");
        view.setVisibility(z ? 0 : 8);
        this.divider = z;
    }

    public final void setIconDisclaimer(@Nullable Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                return;
            } else {
                this.binding.disclaimerImageView.setImageResource(iIntValue);
            }
        }
        this.iconDisclaimer = num;
    }

    public final void setRequiredIconHeight(int i) {
        if (i == 0) {
            return;
        }
        ViewExtKt.m(this.binding.disclaimerImageView, i);
        this.requiredIconHeight = i;
    }

    public final void setRequiredIconWidth(int i) {
        if (i == 0) {
            return;
        }
        this.binding.disclaimerImageView.getLayoutParams().width = i;
        this.requiredIconWidth = i;
    }

    public final void setRequiredTextSize(float f) {
        if (f == 0.0f) {
            return;
        }
        this.binding.disclaimerTextView.setTextSize(f);
        this.requiredTextSize = f;
    }

    public final void setTextDisclaimer(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.binding.disclaimerTextView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DisneyVisaDiscountDisclaimerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        f fVarC = f.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(fVarC, "inflate(...)");
        this.binding = fVarC;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, j.VisaDiscountDisclaimerView, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(j.VisaDiscountDisclaimerView_text_disclaimer);
            if (string != null) {
                setTextDisclaimer(string);
            }
            setIconDisclaimer(Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(j.VisaDiscountDisclaimerView_icon_disclaimer, 0)));
            setDivider(typedArrayObtainStyledAttributes.getBoolean(j.VisaDiscountDisclaimerView_with_divider, false));
            setRequiredIconHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(j.VisaDiscountDisclaimerView_icon_disclaimer_height, 0));
            setRequiredIconWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(j.VisaDiscountDisclaimerView_icon_disclaimer_width, 0));
            setRequiredTextSize(typedArrayObtainStyledAttributes.getFloat(j.VisaDiscountDisclaimerView_text_disclaimer_size, 0.0f));
            typedArrayObtainStyledAttributes.recycle();
            this.iconDisclaimer = 0;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ DisneyVisaDiscountDisclaimerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
