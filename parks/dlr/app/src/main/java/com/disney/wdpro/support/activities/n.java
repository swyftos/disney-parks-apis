package com.disney.wdpro.support.activities;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH&¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\bH&¢\u0006\u0004\b\u0016\u0010\u0010J\u0019\u0010\u0019\u001a\u00020\b2\b\b\u0001\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH&¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\bH&¢\u0006\u0004\b \u0010\u0010J\u000f\u0010!\u001a\u00020\bH&¢\u0006\u0004\b!\u0010\u0010J#\u0010#\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b#\u0010$¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/activities/n;", "Lj70/a;", "Landroidx/fragment/app/FragmentManager$o;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getToolbar", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "", CBSpecialEventsConstants.TITLE, "", "c", "(Ljava/lang/CharSequence;)V", "Landroid/view/View;", "view", "l", "(Landroid/view/View;)V", "showHeader", "()V", "", "focusTitleForAccessibility", "showHeaderNoAnimation", "(Z)V", "hideHeader", "hideHeaderNoAnimation", "", CBSpecialEventsConstants.ICON, "setNavigationIcon", "(I)V", "Landroid/graphics/drawable/Drawable;", "d", "setNavigationDrawable", "(Landroid/graphics/drawable/Drawable;)V", "showDismissNavigation", "hideDismissNavigation", "hideToolbarBackground", "contentDescription", "setTitleAndContentDescription", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface n extends j70.a, FragmentManager.o {
    static /* synthetic */ void o(n nVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showHeaderNoAnimation");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        nVar.showHeaderNoAnimation(z);
    }

    void c(@NotNull CharSequence title);

    @NotNull
    SnowballHeader getToolbar();

    void hideDismissNavigation();

    void hideHeader();

    void hideHeaderNoAnimation();

    void hideToolbarBackground();

    void l(@NotNull View view);

    void setNavigationDrawable(@Nullable Drawable d);

    void setNavigationIcon(int icon);

    void setTitleAndContentDescription(@Nullable CharSequence title, @Nullable CharSequence contentDescription);

    void showDismissNavigation();

    void showHeader();

    void showHeaderNoAnimation(boolean focusTitleForAccessibility);
}
