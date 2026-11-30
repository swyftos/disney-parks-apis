package com.disney.wdpro.dinecheckin.checkin;

import androidx.fragment.app.r;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/CheckInActionsActivityImpl;", "Lcom/disney/wdpro/dinecheckin/checkin/CheckInActionsActivity;", "Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity;", "activity", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity;)V", "", "message", CheckInServiceConstantsKt.PROPERTY_TITLE, "tag", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "", "withRetry", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/c$c;ZLcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "Ljava/lang/ref/WeakReference;", "Landroidx/fragment/app/r;", "weakFragmentActivity", "Ljava/lang/ref/WeakReference;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInActionsActivityImpl implements CheckInActionsActivity {

    @NotNull
    public static final String TAG_ERROR_BANNER = "DineErrorBanner";

    @NotNull
    private final WeakReference<r> weakFragmentActivity;
    public static final int $stable = 8;

    @Inject
    public CheckInActionsActivityImpl(@NotNull CheckInActivity checkInActivity) {
        Intrinsics.checkNotNullParameter(checkInActivity, "activity");
        this.weakFragmentActivity = new WeakReference<>(checkInActivity);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.CheckInActionsActivity
    public void showErrorBanner(@NotNull String message, @Nullable String title, @Nullable String tag, @NotNull com.disney.wdpro.support.dialog.c.c hierarchy, boolean withRetry, @Nullable ErrorBannerFragment.d errorBannerListener) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hierarchy, "hierarchy");
        if (tag == null) {
            tag = TAG_ERROR_BANNER;
        }
        r rVar = this.weakFragmentActivity.get();
        if (rVar == null) {
            return;
        }
        com.disney.wdpro.support.dialog.c.b bVarX = new com.disney.wdpro.support.dialog.c.b(message, tag, rVar).g().w(com.disney.wdpro.support.dialog.c.a.ERROR).x(hierarchy);
        if (title != null && title.length() != 0) {
            bVarX.C(title);
        }
        if (withRetry) {
            bVarX.B();
        }
        if (errorBannerListener != null) {
            bVarX.c(errorBannerListener);
        }
        bVarX.y();
    }
}
