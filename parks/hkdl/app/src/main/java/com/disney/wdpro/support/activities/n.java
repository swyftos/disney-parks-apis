package com.disney.wdpro.support.activities;

import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH&¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\bH&¢\u0006\u0004\b\u0012\u0010\fJ\u0019\u0010\u0015\u001a\u00020\b2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH&¢\u0006\u0004\b\u0017\u0010\fJ#\u0010\u0019\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/activities/n;", "Lm70/a;", "Landroidx/fragment/app/FragmentManager$o;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getToolbar", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "", "title", "", "H", "(Ljava/lang/CharSequence;)V", "showHeader", "()V", "", "focusTitleForAccessibility", "showHeaderNoAnimation", "(Z)V", "hideHeader", "hideHeaderNoAnimation", "", "icon", "setNavigationIcon", "(I)V", "showDismissNavigation", "contentDescription", "setTitleAndContentDescription", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface n extends m70.a, FragmentManager.o {
    static /* synthetic */ void Q0(n nVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showHeaderNoAnimation");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        nVar.showHeaderNoAnimation(z);
    }

    void H(CharSequence title);

    SnowballHeader getToolbar();

    void hideHeader();

    void hideHeaderNoAnimation();

    void setNavigationIcon(int icon);

    void setTitleAndContentDescription(CharSequence title, CharSequence contentDescription);

    void showDismissNavigation();

    void showHeader();

    void showHeaderNoAnimation(boolean focusTitleForAccessibility);
}
