package com.disney.wdpro.family_and_friends_ui.ui.fragment.base;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.r;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.ui.views.DLRProgressBar;
import com.disney.wdpro.support.accessibility.a;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.disney.wdpro.support.widget.q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u000f\u0010\u0003J/\u0010\u0016\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0016\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0004¢\u0006\u0004\b\u0016\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u0004\u0018\u00010\u00128TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0016\u00100\u001a\u0004\u0018\u00010\u00128TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b/\u0010-¨\u00061"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onPause", "showProgress", "hideProgress", "", "messageResId", "", "tag", "Lkotlin/Function0;", "onErrorBannerRetry", "showErrorBanner", "(ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "(ILjava/lang/String;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "Lcom/disney/wdpro/support/accessibility/a;", "accessibilityListener", "Lcom/disney/wdpro/support/accessibility/a;", "getAccessibilityListener", "()Lcom/disney/wdpro/support/accessibility/a;", "setAccessibilityListener", "(Lcom/disney/wdpro/support/accessibility/a;)V", "Lcom/disney/wdpro/support/widget/q;", "snowballHeaderActionsListener", "Lcom/disney/wdpro/support/widget/q;", "getSnowballHeaderActionsListener", "()Lcom/disney/wdpro/support/widget/q;", "setSnowballHeaderActionsListener", "(Lcom/disney/wdpro/support/widget/q;)V", "Lcom/disney/wdpro/profile_ui/ui/views/DLRProgressBar;", "progressBar", "Lcom/disney/wdpro/profile_ui/ui/views/DLRProgressBar;", "getHeaderTitle", "()Ljava/lang/String;", "headerTitle", "getHeaderContentDescription", "headerContentDescription", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FriendBaseFragment extends f {
    protected a accessibilityListener;
    private DLRProgressBar progressBar;
    protected q snowballHeaderActionsListener;

    @NotNull
    protected final a getAccessibilityListener() {
        a aVar = this.accessibilityListener;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityListener");
        return null;
    }

    @Nullable
    protected String getHeaderContentDescription() {
        return null;
    }

    @Nullable
    protected String getHeaderTitle() {
        return null;
    }

    @NotNull
    protected final q getSnowballHeaderActionsListener() {
        q qVar = this.snowballHeaderActionsListener;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeaderActionsListener");
        return null;
    }

    protected final void hideProgress() {
        Dialog dialog = this.progressBar;
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            dialog = null;
        }
        dialog.dismiss();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        if (!(getActivity() instanceof q)) {
            throw new ClassCastException("Activity must implement SnowballHeaderActionsListener interface");
        }
        r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.support.widget.SnowballHeaderActionsListener");
        setSnowballHeaderActionsListener((q) activity);
        if (!(getActivity() instanceof a)) {
            throw new ClassCastException("Activity must implement AccessibilityListener interface");
        }
        r activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.support.accessibility.AccessibilityListener");
        setAccessibilityListener((a) activity2);
    }

    public void onPause() {
        super.onPause();
        Dialog dialog = this.progressBar;
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            dialog = null;
        }
        dialog.dismiss();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        String headerTitle = getHeaderTitle();
        if (headerTitle != null) {
            getSnowballHeaderActionsListener().setScreenTitle(headerTitle);
        }
        String headerContentDescription = getHeaderContentDescription();
        if (headerContentDescription != null) {
            getAccessibilityListener().setScreenTitleContentDescription(headerContentDescription);
        }
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        this.progressBar = new DLRProgressBar(rVarRequireActivity);
    }

    protected final void setAccessibilityListener(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.accessibilityListener = aVar;
    }

    protected final void setSnowballHeaderActionsListener(@NotNull q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "<set-?>");
        this.snowballHeaderActionsListener = qVar;
    }

    protected final void showErrorBanner(int messageResId, @NotNull String tag, @NotNull final Function0<Unit> onErrorBannerRetry) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onErrorBannerRetry, "onErrorBannerRetry");
        showErrorBanner(messageResId, tag, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment.showErrorBanner.1
            public void onErrorBannerDismiss(String tag2) {
                Intrinsics.checkNotNullParameter(tag2, "tag");
            }

            public void onErrorBannerRetry(String tag2) {
                Intrinsics.checkNotNullParameter(tag2, "tag");
                onErrorBannerRetry.invoke();
            }
        });
    }

    protected final void showProgress() {
        ProgressDialog progressDialog = this.progressBar;
        Dialog dialog = null;
        if (progressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressDialog = null;
        }
        progressDialog.setIndeterminate(true);
        Dialog dialog2 = this.progressBar;
        if (dialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            dialog = dialog2;
        }
        dialog.show();
    }

    protected final void showErrorBanner(int messageResId, @NotNull String tag, @NotNull ErrorBannerFragment.d errorBannerListener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(errorBannerListener, "errorBannerListener");
        c.i(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), messageResId, new String[0]), tag, getActivity()).B().c(errorBannerListener).g().y();
    }
}
