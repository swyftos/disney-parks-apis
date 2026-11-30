package com.disney.wdpro.support.views;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001,B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\fJ/\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010$R\"\u0010%\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010$\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010\fR\u0016\u0010(\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006-"}, d2 = {"Lcom/disney/wdpro/support/views/BottomBarImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "c", "()V", "", "badged", "g", "(Z)V", "f", "()Z", "", "extraSpace", "", "onCreateDrawableState", "(I)[I", "setBadged", "index", "Lcom/disney/wdpro/support/bottombar/k;", "item", "itemCount", "", "badgeString", "d", "(ILcom/disney/wdpro/support/bottombar/k;ILjava/lang/String;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Z", "suppressBadgeIfSelected", "getSuppressBadgeIfSelected", "setSuppressBadgeIfSelected", "accessibilityText", "Ljava/lang/String;", "accessibilityTextBadged", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BottomBarImageView extends AppCompatImageView {
    private static final int DEFAULT_VALUE_STATE = 1;
    private String accessibilityText;
    private String accessibilityTextBadged;
    private boolean badged;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    private boolean suppressBadgeIfSelected;
    public static final int $stable = 8;

    @NotNull
    private static final int[] STATE_BADGED = {h70.b.state_badged};

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BottomBarImageView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(h70.d.bottom_item_padding);
        setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
        c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c() {
        Context context = getContext();
        if ((context != null ? context.getApplicationContext() : null) instanceof h70.p) {
            Context context2 = getContext();
            Object applicationContext = context2 != null ? context2.getApplicationContext() : null;
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.support.SupportComponentProvider");
            ((h70.p) applicationContext).q().f(this);
        }
    }

    public static /* synthetic */ void e(BottomBarImageView bottomBarImageView, int i, com.disney.wdpro.support.bottombar.k kVar, int i2, String str, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str = "";
        }
        bottomBarImageView.d(i, kVar, i2, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean f() {
        return (isSelected() && !this.suppressBadgeIfSelected) || !isSelected();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g(boolean badged) {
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

    /* JADX WARN: Code duplicated, block: B:19:0x0171 A[PHI: r1
  0x0171: PHI (r1v14 java.lang.String) = (r1v13 java.lang.String), (r1v15 java.lang.String) binds: [B:21:0x0175, B:17:0x016b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(int index, @NotNull com.disney.wdpro.support.bottombar.k item, int itemCount, @NotNull String badgeString) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(badgeString, "badgeString");
        String string = getContext().getString(h70.l.accessibility_bottombar_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String strC = getGlueTextUtil().c(string);
        com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
        String string2 = getContext().getString(item.getTxt());
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strC2 = glueTextUtil.c(string2);
        com.disney.wdpro.commons.utils.l glueTextUtil2 = getGlueTextUtil();
        String string3 = getContext().getString(h70.l.cb_accessibility_tab_suffix);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String strC3 = glueTextUtil2.c(string3);
        int i = index + 1;
        Integer numValueOf = Integer.valueOf(i);
        com.disney.wdpro.commons.utils.l glueTextUtil3 = getGlueTextUtil();
        String string4 = getContext().getString(h70.l.cb_accessibility_of_suffix);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String str2 = String.format(strC, Arrays.copyOf(new Object[]{strC2, strC3, numValueOf, glueTextUtil3.c(string4), Integer.valueOf(itemCount)}, 5));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        this.accessibilityText = str2;
        String str3 = null;
        if (item.getAccessibilityHint() != -1) {
            String str4 = this.accessibilityText;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityText");
                str4 = null;
            }
            this.accessibilityText = str4 + SpecialEventCommerceConstants.COMMA_SPACE_SEPARATOR + getContext().getString(item.getAccessibilityHint());
        }
        String string5 = getContext().getString(h70.l.accessibility_bottombar_format_badged);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String strC4 = getGlueTextUtil().c(string5);
        com.disney.wdpro.commons.utils.l glueTextUtil4 = getGlueTextUtil();
        String string6 = getContext().getString(item.getTxt());
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        String strC5 = glueTextUtil4.c(string6);
        com.disney.wdpro.commons.utils.l glueTextUtil5 = getGlueTextUtil();
        String string7 = getContext().getString(h70.l.cb_accessibility_tab_suffix);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String strC6 = glueTextUtil5.c(string7);
        Integer numValueOf2 = Integer.valueOf(i);
        com.disney.wdpro.commons.utils.l glueTextUtil6 = getGlueTextUtil();
        String string8 = getContext().getString(h70.l.cb_accessibility_of_suffix);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        String str5 = String.format(strC4, Arrays.copyOf(new Object[]{strC5, badgeString, strC6, numValueOf2, glueTextUtil6.c(string8), Integer.valueOf(itemCount)}, 6));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        this.accessibilityTextBadged = str5;
        if (item.getAccessibilityHint() != -1) {
            String str6 = this.accessibilityTextBadged;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityTextBadged");
                str6 = null;
            }
            this.accessibilityTextBadged = str6 + SpecialEventCommerceConstants.COMMA_SPACE_SEPARATOR + getContext().getString(item.getAccessibilityHint());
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

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final boolean getSuppressBadgeIfSelected() {
        return this.suppressBadgeIfSelected;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public int[] onCreateDrawableState(int extraSpace) {
        if (!this.badged || !f()) {
            int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(extraSpace);
            Intrinsics.checkNotNull(iArrOnCreateDrawableState);
            return iArrOnCreateDrawableState;
        }
        int[] iArrOnCreateDrawableState2 = super/*android.view.View*/.onCreateDrawableState(extraSpace + 1);
        View.mergeDrawableStates(iArrOnCreateDrawableState2, STATE_BADGED);
        Intrinsics.checkNotNull(iArrOnCreateDrawableState2);
        return iArrOnCreateDrawableState2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setBadged(boolean badged) {
        this.badged = badged;
        refreshDrawableState();
        g(badged);
    }

    public final void setGlueTextUtil(@NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.glueTextUtil = lVar;
    }

    public final void setSuppressBadgeIfSelected(boolean z) {
        this.suppressBadgeIfSelected = z;
    }
}
