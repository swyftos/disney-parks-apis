package com.disney.wdpro.support.activities;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0006H&J\u0012\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0006H&J\b\u0010\u0011\u001a\u00020\u0006H&J\u0012\u0010\u0012\u001a\u00020\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u0014H&J\u0012\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\b\u0010\u0018\u001a\u00020\u0006H&J\b\u0010\u0019\u001a\u00020\u0006H&J\b\u0010\u001a\u001a\u00020\u0006H&J\u001c\u0010\u001b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\bH&J\b\u0010\u001e\u001a\u00020\u0006H&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/activities/StackComponent;", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelConfiguration;", "Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;", "getToolbar", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "setToolbarTitle", "", "title", "", "addToolbarRightView", "view", "Landroid/view/View;", "showHeader", "showHeaderNoAnimation", "focusTitleForAccessibility", "", "hideHeader", "hideHeaderNoAnimation", "setNavigationIcon", "icon", "", "setNavigationDrawable", "d", "Landroid/graphics/drawable/Drawable;", "showDismissNavigation", "hideDismissNavigation", "hideToolbarBackground", "setTitleAndContentDescription", "contentDescription", "setContentDescription", "disableAutoDismissNavigation", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StackComponent extends ConfirmPanelConfiguration, FragmentManager.OnBackStackChangedListener {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void showHeaderNoAnimation$default(StackComponent stackComponent, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showHeaderNoAnimation");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        stackComponent.showHeaderNoAnimation(z);
    }

    void addToolbarRightView(View view);

    void disableAutoDismissNavigation();

    SnowballHeader getToolbar();

    void hideDismissNavigation();

    void hideHeader();

    void hideHeaderNoAnimation();

    void hideToolbarBackground();

    @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
    /* synthetic */ void onBackStackChanged();

    void setContentDescription(CharSequence contentDescription);

    void setNavigationDrawable(Drawable d);

    void setNavigationIcon(int icon);

    void setTitleAndContentDescription(CharSequence title, CharSequence contentDescription);

    void setToolbarTitle(CharSequence title);

    void showDismissNavigation();

    void showHeader();

    void showHeaderNoAnimation(boolean focusTitleForAccessibility);
}
