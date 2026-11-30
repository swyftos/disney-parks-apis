package com.disney.wdpro.support.activities;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: StackComponent.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0004H&J\b\u0010\u000b\u001a\u00020\u0004H&J\b\u0010\f\u001a\u00020\u0004H&J\b\u0010\r\u001a\u00020\u0004H&J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u0012\u0010\u0014\u001a\u00020\u00042\b\b\u0001\u0010\u0015\u001a\u00020\u0016H&J\u001c\u0010\u0017\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0010H&J\b\u0010\u001a\u001a\u00020\u0004H&J\b\u0010\u001b\u001a\u00020\u0004H&J\u0012\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u001eH&¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/activities/StackComponent;", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelConfiguration;", "Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;", "addToolbarRightView", "", "view", "Landroid/view/View;", "disableAutoDismissNavigation", "getToolbar", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "hideDismissNavigation", "hideHeader", "hideHeaderNoAnimation", "hideToolbarBackground", "setContentDescription", "contentDescription", "", "setNavigationDrawable", "d", "Landroid/graphics/drawable/Drawable;", "setNavigationIcon", "icon", "", "setTitleAndContentDescription", "title", "setToolbarTitle", "showDismissNavigation", "showHeader", "showHeaderNoAnimation", "focusTitleForAccessibility", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface StackComponent extends ConfirmPanelConfiguration, FragmentManager.OnBackStackChangedListener {
    void addToolbarRightView(View view);

    void disableAutoDismissNavigation();

    SnowballHeader getToolbar();

    void hideDismissNavigation();

    void hideHeader();

    void hideHeaderNoAnimation();

    void hideToolbarBackground();

    void setContentDescription(CharSequence contentDescription);

    void setNavigationDrawable(Drawable d);

    void setNavigationIcon(int icon);

    void setTitleAndContentDescription(CharSequence title, CharSequence contentDescription);

    void setToolbarTitle(CharSequence title);

    void showDismissNavigation();

    void showHeader();

    void showHeaderNoAnimation(boolean focusTitleForAccessibility);

    /* JADX INFO: compiled from: StackComponent.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void showHeaderNoAnimation$default(StackComponent stackComponent, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showHeaderNoAnimation");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            stackComponent.showHeaderNoAnimation(z);
        }
    }
}
