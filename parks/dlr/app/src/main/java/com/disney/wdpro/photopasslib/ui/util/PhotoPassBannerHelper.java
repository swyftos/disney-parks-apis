package com.disney.wdpro.photopasslib.ui.util;

import android.content.Context;
import androidx.fragment.app.r;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0005¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "message", "Landroidx/fragment/app/r;", "activity", "title", "", "showErrorBanner", "(Ljava/lang/String;Landroidx/fragment/app/r;Ljava/lang/String;)V", "errorMessage", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "", "retry", "showErrorBannerListener", "(Ljava/lang/String;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;Landroidx/fragment/app/r;Z)V", "dismissCurrentBanner", "()V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassBannerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassBannerHelper.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
public final class PhotoPassBannerHelper {
    public static final int $stable = 8;

    @NotNull
    private Context context;

    @Inject
    public PhotoPassBannerHelper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public static /* synthetic */ void showErrorBanner$default(PhotoPassBannerHelper photoPassBannerHelper, String str, r rVar, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        photoPassBannerHelper.showErrorBanner(str, rVar, str2);
    }

    public static /* synthetic */ void showErrorBannerListener$default(PhotoPassBannerHelper photoPassBannerHelper, String str, ErrorBannerFragment.d dVar, r rVar, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        photoPassBannerHelper.showErrorBannerListener(str, dVar, rVar, z);
    }

    public final void dismissCurrentBanner() {
        com.disney.wdpro.support.dialog.c.e();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final void setContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    @JvmOverloads
    public final void showErrorBanner(@NotNull String str, @NotNull r rVar) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(rVar, "activity");
        showErrorBanner$default(this, str, rVar, null, 4, null);
    }

    public final void showErrorBannerListener(@NotNull String errorMessage, @NotNull ErrorBannerFragment.d errorBannerListener, @NotNull r activity, boolean retry) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorBannerListener, "errorBannerListener");
        Intrinsics.checkNotNullParameter(activity, "activity");
        com.disney.wdpro.support.dialog.c.b bVarC = com.disney.wdpro.support.dialog.c.g(errorMessage, activity).g().c(errorBannerListener);
        if (retry) {
            bVarC.B();
        }
        bVarC.y();
    }

    @JvmOverloads
    public final void showErrorBanner(@NotNull String message, @NotNull r activity, @NotNull String title) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        com.disney.wdpro.support.dialog.c.b bVarG = com.disney.wdpro.support.dialog.c.g(message, activity).g();
        if (title.length() != 0) {
            bVarG.C(title);
        }
        bVarG.y();
    }
}
