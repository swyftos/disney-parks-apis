package com.disney.wdpro.photopasslib.ui.util;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.extentions.ViewKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001,B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\fJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\fJ\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u0017J\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u0017J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u001f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\u001f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b$\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00000'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBanner;", "Lcom/google/android/material/snackbar/BaseTransientBottomBar;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Landroid/view/ViewGroup;", "parentView", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerView;", "content", "<init>", "(Landroid/view/ViewGroup;Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerView;)V", "", "tag", "setTag", "(Ljava/lang/String;)Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBanner;", "title", "setTitle", "message", "setMessage", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerView$PhotoPassBannerType;", "bannerType", "setBannerType", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerView$PhotoPassBannerType;)Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBanner;", "", "autoDismissable", "(Z)Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBanner;", "contentDescription", "setContentDescription", "bannerListener", "setBannerListener", "(Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBanner;", "withRetry", "isCancelable", "", "show", "()V", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerView;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$r;", "baseTransientCallback", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$r;", "getBaseTransientCallback", "()Lcom/google/android/material/snackbar/BaseTransientBottomBar$r;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassBanner extends BaseTransientBottomBar<PhotoPassBanner> implements ErrorBannerFragment.d {

    @Nullable
    private static PhotoPassBanner currentBanner;

    @Nullable
    private ErrorBannerFragment.d bannerListener;

    @NotNull
    private final BaseTransientBottomBar.r<PhotoPassBanner> baseTransientCallback;

    @NotNull
    private final PhotoPassBannerView content;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBanner$Companion;", "", "<init>", "()V", "currentBanner", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBanner;", "make", "view", "Landroid/view/View;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PhotoPassBanner make(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ViewGroup viewGroupFindSuitableParent = ViewKt.findSuitableParent(view);
            if (viewGroupFindSuitableParent == null) {
                throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
            }
            Object objInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.photopass_banner_view, viewGroupFindSuitableParent, false);
            Intrinsics.checkNotNull(objInflate, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerView");
            return new PhotoPassBanner(viewGroupFindSuitableParent, (PhotoPassBannerView) objInflate, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ PhotoPassBanner(ViewGroup viewGroup, PhotoPassBannerView photoPassBannerView, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, photoPassBannerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets _init_$lambda$0(View view, WindowInsets windowInsets) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsets, "insets");
        return windowInsets;
    }

    @NotNull
    public final PhotoPassBanner autoDismissable(boolean autoDismissable) {
        if (!autoDismissable) {
            setDuration(-2);
        }
        return this;
    }

    @NotNull
    public final BaseTransientBottomBar.r<PhotoPassBanner> getBaseTransientCallback() {
        return this.baseTransientCallback;
    }

    @NotNull
    public final PhotoPassBanner isCancelable(boolean isCancelable) {
        this.content.isCancelable(isCancelable);
        return this;
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        ErrorBannerFragment.d dVar = this.bannerListener;
        if (dVar != null) {
            dVar.onErrorBannerDismiss(tag);
        }
        dismiss();
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        ErrorBannerFragment.d dVar = this.bannerListener;
        if (dVar != null) {
            dVar.onErrorBannerRetry(tag);
        }
        dismiss();
    }

    @NotNull
    public final PhotoPassBanner setBannerListener(@NotNull ErrorBannerFragment.d bannerListener) {
        Intrinsics.checkNotNullParameter(bannerListener, "bannerListener");
        this.bannerListener = bannerListener;
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final PhotoPassBanner setBannerType(@NotNull PhotoPassBannerView.PhotoPassBannerType bannerType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        this.content.setBannerType(bannerType);
        return this;
    }

    @NotNull
    public final PhotoPassBanner setContentDescription(@NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.content.setContentDescription(contentDescription);
        return this;
    }

    @NotNull
    public final PhotoPassBanner setMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.content.setMessage(message);
        return this;
    }

    @NotNull
    public final PhotoPassBanner setTag(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.content.setTag(tag);
        return this;
    }

    @NotNull
    public final PhotoPassBanner setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.content.setMessage(title);
        return this;
    }

    public void show() {
        if (currentBanner == null) {
            this.content.hideEmptyViews();
            currentBanner = this;
            super.show();
        }
    }

    @NotNull
    public final PhotoPassBanner withRetry(boolean withRetry) {
        this.content.withRetry(withRetry);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private PhotoPassBanner(ViewGroup viewGroup, PhotoPassBannerView photoPassBannerView) {
        super(viewGroup, photoPassBannerView, photoPassBannerView);
        this.content = photoPassBannerView;
        this.baseTransientCallback = new BaseTransientBottomBar.r<PhotoPassBanner>() { // from class: com.disney.wdpro.photopasslib.ui.util.PhotoPassBanner$baseTransientCallback$1
            public void onDismissed(PhotoPassBanner transientBottomBar, int event) {
                Intrinsics.checkNotNullParameter(transientBottomBar, "transientBottomBar");
                super.onDismissed(transientBottomBar, event);
                PhotoPassBanner.currentBanner = null;
            }
        };
        BaseTransientBottomBar.SnackbarBaseLayout snackbarBaseLayout = ((BaseTransientBottomBar) this).view;
        snackbarBaseLayout.setBackgroundColor(androidx.core.content.a.getColor(snackbarBaseLayout.getContext(), R.color.transparent));
        ((BaseTransientBottomBar) this).view.setPadding(0, 0, 0, 0);
        ((BaseTransientBottomBar) this).view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.disney.wdpro.photopasslib.ui.util.a
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return PhotoPassBanner._init_$lambda$0(view, windowInsets);
            }
        });
        photoPassBannerView.setBannerListener(this);
    }
}
