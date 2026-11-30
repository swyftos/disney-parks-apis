package com.disney.wdpro.opp.dine.common;

import android.view.View;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0003H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0003H&¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0003H&¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0003H&¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0003H&¢\u0006\u0004\b\u001a\u0010\u0012J\u0019\u0010\u001b\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0013H&¢\u0006\u0004\b\u001d\u0010\u0016JE\u0010&\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\b\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010$H&¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u0003H&¢\u0006\u0004\b*\u0010\u0012J\u0011\u0010,\u001a\u0004\u0018\u00010+H&¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0013H&¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001eH&¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0003H&¢\u0006\u0004\b3\u0010\u0012J\u000f\u00104\u001a\u00020\u0003H&¢\u0006\u0004\b4\u0010\u0012J\u000f\u00105\u001a\u00020\u0003H&¢\u0006\u0004\b5\u0010\u0012J\u000f\u00106\u001a\u00020\u0013H&¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0003H&¢\u0006\u0004\b8\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00069À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "", "Lkotlin/Function0;", "", "navigationListener", "setNavigationClickListener", "(Lkotlin/jvm/functions/Function0;)V", "", "title", "setHeaderTitle", "(Ljava/lang/CharSequence;)V", "contentDescription", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "Landroid/view/View;", "view", "addHeaderRightView", "(Landroid/view/View;)V", "removeAllHeaderRightViews", "()V", "", "show", "showHideHeader", "(Z)V", "enableHeader", "disableHeader", "enableConfirmPanel", "disableConfirmPanel", "focusCloseButtonInAccessibilityMode", "block", "blockBackPress", "", "message", "tag", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "withRetry", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/c$c;ZLcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "listener", "showBackNavigation", "clearNavigationIcon", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "currentState", "getNowBrickSelected", "(Z)Z", "getArrivalWindowSelected", "()Ljava/lang/String;", "clearArrivalWindowSelection", "pauseVNManagerActivity", "resumeVNManagerActivity", "recommendedArrivalWindowSelected", "()Z", "navigateToCompletionDeeplink", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OppActionsActivity {
    void addHeaderRightView(@NotNull View view);

    void blockBackPress(boolean block);

    void clearArrivalWindowSelection();

    void clearNavigationIcon();

    void disableConfirmPanel();

    void disableHeader();

    void enableConfirmPanel();

    void enableHeader();

    void focusCloseButtonInAccessibilityMode(@Nullable View view);

    @NotNull
    String getArrivalWindowSelected();

    boolean getNowBrickSelected(boolean currentState);

    @Nullable
    SnowballHeader getSnowballHeader();

    void navigateToCompletionDeeplink();

    void pauseVNManagerActivity();

    boolean recommendedArrivalWindowSelected();

    void removeAllHeaderRightViews();

    void resumeVNManagerActivity();

    void setHeaderTitle(@NotNull CharSequence title);

    void setHeaderTitle(@NotNull CharSequence title, @NotNull CharSequence contentDescription);

    void setNavigationClickListener(@NotNull Function0<Unit> navigationListener);

    void showBackNavigation(@NotNull Function0<Unit> listener);

    void showErrorBanner(@NotNull String message, @Nullable String title, @Nullable String tag, @NotNull com.disney.wdpro.support.dialog.c.c hierarchy, boolean withRetry, @Nullable ErrorBannerFragment.d errorBannerListener);

    void showHideHeader(boolean show);
}
