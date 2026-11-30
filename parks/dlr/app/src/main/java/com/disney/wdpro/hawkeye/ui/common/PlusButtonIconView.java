package com.disney.wdpro.hawkeye.ui.common;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0011B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/common/PlusButtonIconView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/hawkeye/ui/common/PlusButtonIconView$a;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "", "setUpView", "(Lcom/disney/wdpro/hawkeye/ui/common/PlusButtonIconView$a;)V", "areaIncrease", "I", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlusButtonIconView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlusButtonIconView.kt\ncom/disney/wdpro/hawkeye/ui/common/PlusButtonIconView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class PlusButtonIconView extends AppCompatImageView {
    public static final int $stable = 8;
    private final int areaIncrease;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.common.PlusButtonIconView$a, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/common/PlusButtonIconView$a;", "", "Lr70/a;", "icon", "", "textAccessibility", "Landroid/view/View$OnClickListener;", "onClickListener", "<init>", "(Lr70/a;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lr70/a;", "a", "()Lr70/a;", "Ljava/lang/String;", "c", "Landroid/view/View$OnClickListener;", "b", "()Landroid/view/View$OnClickListener;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {
        public static final int $stable = 8;

        @NotNull
        private final r70.a icon;

        @Nullable
        private final View.OnClickListener onClickListener;

        @Nullable
        private final String textAccessibility;

        public Config(@NotNull r70.a aVar, @Nullable String str, @Nullable View.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(aVar, "icon");
            this.icon = aVar;
            this.textAccessibility = str;
            this.onClickListener = onClickListener;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final r70.a getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final View.OnClickListener getOnClickListener() {
            return this.onClickListener;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.icon, config.icon) && Intrinsics.areEqual(this.textAccessibility, config.textAccessibility) && Intrinsics.areEqual(this.onClickListener, config.onClickListener);
        }

        public int hashCode() {
            int iHashCode = this.icon.hashCode() * 31;
            String str = this.textAccessibility;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            View.OnClickListener onClickListener = this.onClickListener;
            return iHashCode2 + (onClickListener != null ? onClickListener.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Config(icon=" + this.icon + ", textAccessibility=" + this.textAccessibility + ", onClickListener=" + this.onClickListener + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PlusButtonIconView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.areaIncrease = MathKt.roundToInt(getContext().getResources().getDimension(gu.i.hawkeye_magic_bands_add_icon_hit_area_increase));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setUpView(@NotNull Config config) {
        Intrinsics.checkNotNullParameter(config, EnchantingExtrasConstants.CONFIG_DETAIL_FLOW);
        config.getIcon().setColorFilter(new PorterDuffColorFilter(androidx.core.content.a.getColor(getContext(), gu.h.primary_button_default_bkg), PorterDuff.Mode.SRC_IN));
        setImageDrawable(config.getIcon());
        String textAccessibility = config.getTextAccessibility();
        if (textAccessibility == null || textAccessibility.length() <= 0) {
            textAccessibility = null;
        }
        setContentDescription(textAccessibility);
        setPadding(getPaddingLeft(), this.areaIncrease, getPaddingRight(), this.areaIncrease);
        View.OnClickListener onClickListener = config.getOnClickListener();
        if (onClickListener != null) {
            setOnClickListener(onClickListener);
        }
    }

    public /* synthetic */ PlusButtonIconView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
