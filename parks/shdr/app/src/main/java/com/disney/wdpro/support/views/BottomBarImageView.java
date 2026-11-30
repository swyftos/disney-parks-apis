package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.bottombar.BottomTabBarItem;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\nH\u0016J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\nJ\u0010\u0010 \u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u0010!\u001a\u00020\rH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/views/BottomBarImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "badged", "", "suppressBadgeIfSelected", "getSuppressBadgeIfSelected", "()Z", "setSuppressBadgeIfSelected", "(Z)V", "accessibilityText", "", "accessibilityTextBadged", "onCreateDrawableState", "", "extraSpace", "setBadged", "", "setContentDescription", MapBundleKey.MapObjKey.OBJ_SL_INDEX, MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "itemCount", "updateContentDescription", "showBadge", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BottomBarImageView extends AppCompatImageView {
    private static final int DEFAULT_VALUE_STATE = 1;
    private String accessibilityText;
    private String accessibilityTextBadged;
    private boolean badged;
    private boolean suppressBadgeIfSelected;
    private static final int[] STATE_BADGED = {R.attr.state_badged};

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.bottom_item_padding);
        setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.bottom_item_padding);
        setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarImageView(Context context, AttributeSet attrs, int i) {
        super(context, attrs, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.bottom_item_padding);
        setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
    }

    private final boolean showBadge() {
        return (isSelected() && !this.suppressBadgeIfSelected) || !isSelected();
    }

    private final void updateContentDescription(boolean badged) {
        String str = null;
        if (badged) {
            String str2 = this.accessibilityTextBadged;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityTextBadged");
            } else {
                str = str2;
            }
            setContentDescription(str);
            return;
        }
        String str3 = this.accessibilityText;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityText");
        } else {
            str = str3;
        }
        setContentDescription(str);
    }

    public final boolean getSuppressBadgeIfSelected() {
        return this.suppressBadgeIfSelected;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int extraSpace) {
        if (!this.badged || !showBadge()) {
            int[] iArrOnCreateDrawableState = super.onCreateDrawableState(extraSpace);
            Intrinsics.checkNotNull(iArrOnCreateDrawableState);
            return iArrOnCreateDrawableState;
        }
        int[] iArrOnCreateDrawableState2 = super.onCreateDrawableState(extraSpace + 1);
        View.mergeDrawableStates(iArrOnCreateDrawableState2, STATE_BADGED);
        Intrinsics.checkNotNull(iArrOnCreateDrawableState2);
        return iArrOnCreateDrawableState2;
    }

    public final void setBadged(boolean badged) {
        this.badged = badged;
        refreshDrawableState();
        updateContentDescription(badged);
    }

    public final void setContentDescription(int index, BottomTabBarItem item, int itemCount) {
        Intrinsics.checkNotNullParameter(item, "item");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getContext().getString(R.string.accessibility_bottombar_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i = index + 1;
        String str = String.format(string, Arrays.copyOf(new Object[]{getContext().getString(item.getTxt()), getContext().getString(R.string.accessibility_tab_suffix), Integer.valueOf(i), getContext().getString(R.string.accessibility_of_suffix), Integer.valueOf(itemCount)}, 5));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.accessibilityText = str;
        String str2 = null;
        if (item.getAccessibilityHint() != -1) {
            String str3 = this.accessibilityText;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityText");
                str3 = null;
            }
            this.accessibilityText = str3 + ", " + getContext().getString(item.getAccessibilityHint());
        }
        String string2 = getContext().getString(R.string.accessibility_bottombar_format_badged);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str4 = String.format(string2, Arrays.copyOf(new Object[]{getContext().getString(item.getTxt()), getContext().getString(R.string.accessibility_bottombar_badged), getContext().getString(R.string.accessibility_tab_suffix), Integer.valueOf(i), getContext().getString(R.string.accessibility_of_suffix), Integer.valueOf(itemCount)}, 6));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        this.accessibilityTextBadged = str4;
        if (item.getAccessibilityHint() != -1) {
            String str5 = this.accessibilityTextBadged;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityTextBadged");
                str5 = null;
            }
            this.accessibilityTextBadged = str5 + ", " + getContext().getString(item.getAccessibilityHint());
        }
        String str6 = this.accessibilityText;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityText");
        } else {
            str2 = str6;
        }
        setContentDescription(str2);
    }

    public final void setSuppressBadgeIfSelected(boolean z) {
        this.suppressBadgeIfSelected = z;
    }
}
