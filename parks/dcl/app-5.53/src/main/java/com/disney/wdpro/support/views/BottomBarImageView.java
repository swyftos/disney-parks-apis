package com.disney.wdpro.support.views;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.utils.GlueTextUtil;
import com.disney.wdpro.support.R$attr;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.SupportComponentProvider;
import com.disney.wdpro.support.bottombar.BottomTabBarItem;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: BottomBarImageView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 +2\u00020\u0001:\u0001+B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\fJ/\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010$R\"\u0010%\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010$\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010\fR\u0016\u0010(\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006,"}, d2 = {"Lcom/disney/wdpro/support/views/BottomBarImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "init", "()V", "", "badged", "updateContentDescription", "(Z)V", "showBadge", "()Z", "", "extraSpace", "", "onCreateDrawableState", "(I)[I", "setBadged", "index", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "item", "itemCount", "", "badgeString", "setContentDescription", "(ILcom/disney/wdpro/support/bottombar/BottomTabBarItem;ILjava/lang/String;)V", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/GlueTextUtil;)V", "Z", "suppressBadgeIfSelected", "getSuppressBadgeIfSelected", "setSuppressBadgeIfSelected", "accessibilityText", "Ljava/lang/String;", "accessibilityTextBadged", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BottomBarImageView extends AppCompatImageView {
    private static final int[] STATE_BADGED = {R$attr.state_badged};
    private String accessibilityText;
    private String accessibilityTextBadged;
    private boolean badged;

    @Inject
    public GlueTextUtil glueTextUtil;
    private boolean suppressBadgeIfSelected;

    public final GlueTextUtil getGlueTextUtil() {
        GlueTextUtil glueTextUtil = this.glueTextUtil;
        if (glueTextUtil != null) {
            return glueTextUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final void setGlueTextUtil(GlueTextUtil glueTextUtil) {
        Intrinsics.checkNotNullParameter(glueTextUtil, "<set-?>");
        this.glueTextUtil = glueTextUtil;
    }

    public final boolean getSuppressBadgeIfSelected() {
        return this.suppressBadgeIfSelected;
    }

    public final void setSuppressBadgeIfSelected(boolean z) {
        this.suppressBadgeIfSelected = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BottomBarImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.bottom_item_padding);
        setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
        init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void init() {
        Context context = getContext();
        if ((context != null ? context.getApplicationContext() : null) instanceof SupportComponentProvider) {
            Context context2 = getContext();
            Object applicationContext = context2 != null ? context2.getApplicationContext() : null;
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.support.SupportComponentProvider");
            ((SupportComponentProvider) applicationContext).getSupportComponent();
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] onCreateDrawableState(int extraSpace) {
        if (this.badged && showBadge()) {
            int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(extraSpace + 1);
            View.mergeDrawableStates(iArrOnCreateDrawableState, STATE_BADGED);
            Intrinsics.checkNotNullExpressionValue(iArrOnCreateDrawableState, "{\n            val drawab…  drawableState\n        }");
            return iArrOnCreateDrawableState;
        }
        int[] iArrOnCreateDrawableState2 = super/*android.view.View*/.onCreateDrawableState(extraSpace);
        Intrinsics.checkNotNullExpressionValue(iArrOnCreateDrawableState2, "{\n            super.onCr…ate(extraSpace)\n        }");
        return iArrOnCreateDrawableState2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setBadged(boolean badged) {
        this.badged = badged;
        refreshDrawableState();
        updateContentDescription(badged);
    }

    public static /* synthetic */ void setContentDescription$default(BottomBarImageView bottomBarImageView, int i, BottomTabBarItem bottomTabBarItem, int i2, String str, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str = "";
        }
        bottomBarImageView.setContentDescription(i, bottomTabBarItem, i2, str);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x014c A[PHI: r13
  0x014c: PHI (r13v9 java.lang.String) = (r13v8 java.lang.String), (r13v10 java.lang.String) binds: [B:21:0x0150, B:17:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setContentDescription(int index, BottomTabBarItem item, int itemCount, String badgeString) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(badgeString, "badgeString");
        String string = getContext().getString(R$string.accessibility_bottombar_format);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…ibility_bottombar_format)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = getGlueTextUtil().getString(string);
        GlueTextUtil glueTextUtil = getGlueTextUtil();
        String string3 = getContext().getString(item.getTxt());
        Intrinsics.checkNotNullExpressionValue(string3, "context.getString(item.textResource())");
        int i = index + 1;
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{glueTextUtil.getString(string3), getContext().getString(R$string.accessibility_tab_suffix), Integer.valueOf(i), getContext().getString(R$string.accessibility_of_suffix), Integer.valueOf(itemCount)}, 5));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        this.accessibilityText = str2;
        String str3 = null;
        if (item.getAccessibilityHint() != -1) {
            String str4 = this.accessibilityText;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityText");
                str4 = null;
            }
            this.accessibilityText = str4 + ", " + getContext().getString(item.getAccessibilityHint());
        }
        String string4 = getContext().getString(R$string.accessibility_bottombar_format_badged);
        Intrinsics.checkNotNullExpressionValue(string4, "context.getString(R.stri…_bottombar_format_badged)");
        String string5 = getGlueTextUtil().getString(string4);
        GlueTextUtil glueTextUtil2 = getGlueTextUtil();
        String string6 = getContext().getString(item.getTxt());
        Intrinsics.checkNotNullExpressionValue(string6, "context.getString(item.textResource())");
        String string7 = glueTextUtil2.getString(string6);
        GlueTextUtil glueTextUtil3 = getGlueTextUtil();
        String string8 = getContext().getString(R$string.accessibility_tab_suffix);
        Intrinsics.checkNotNullExpressionValue(string8, "context.getString(R.stri…accessibility_tab_suffix)");
        String str5 = String.format(string5, Arrays.copyOf(new Object[]{string7, badgeString, glueTextUtil3.getString(string8), Integer.valueOf(i), getContext().getString(R$string.accessibility_of_suffix), Integer.valueOf(itemCount)}, 6));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        this.accessibilityTextBadged = str5;
        if (item.getAccessibilityHint() != -1) {
            String str6 = this.accessibilityTextBadged;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityTextBadged");
                str6 = null;
            }
            this.accessibilityTextBadged = str6 + ", " + getContext().getString(item.getAccessibilityHint());
        }
        if (badgeString.length() == 0) {
            str = this.accessibilityText;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityText");
            } else {
                str3 = str;
            }
        } else {
            str = this.accessibilityTextBadged;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityTextBadged");
            } else {
                str3 = str;
            }
        }
        setContentDescription(str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean showBadge() {
        return (isSelected() && !this.suppressBadgeIfSelected) || !isSelected();
    }
}
