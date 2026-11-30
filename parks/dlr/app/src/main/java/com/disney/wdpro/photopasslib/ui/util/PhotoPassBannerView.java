package com.disney.wdpro.photopasslib.ui.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00012B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0011J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\rJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0011J\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010(R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010-R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010.R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/google/android/material/snackbar/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setBannerBackgroundColor", "()V", "", "tag", "setTag", "(Ljava/lang/String;)V", "title", "setTitle", "message", "setMessage", "", "withRetry", "(Z)V", "isCancelable", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerView$PhotoPassBannerType;", "bannerType", "setBannerType", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerView$PhotoPassBannerType;)V", "hideEmptyViews", "contentDescription", "setContentDescription", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "bannerListener", "setBannerListener", "(Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "delay", "duration", "animateContentIn", "(II)V", "animateContentOut", "Lp70/c;", "binding", "Lp70/c;", "Ljava/lang/String;", "Z", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerView$PhotoPassBannerType;", "errorBannerListener", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "PhotoPassBannerType", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassBannerView extends ConstraintLayout implements com.google.android.material.snackbar.a {
    public static final int $stable = 8;

    @NotNull
    private PhotoPassBannerType bannerType;

    @NotNull
    private p70.c binding;

    @Nullable
    private ErrorBannerFragment.d errorBannerListener;
    private boolean isCancelable;

    @NotNull
    private String tag;
    private boolean withRetry;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerView$PhotoPassBannerType;", "", "<init>", "(Ljava/lang/String;I)V", "GREEN", "ACTIVE_BLUE", "LEGACY", "DARK_BLUE", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PhotoPassBannerType {
        GREEN,
        ACTIVE_BLUE,
        LEGACY,
        DARK_BLUE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<PhotoPassBannerType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoPassBannerType.values().length];
            try {
                iArr[PhotoPassBannerType.GREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPassBannerType.ACTIVE_BLUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPassBannerType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPassBannerType.DARK_BLUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoPassBannerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(PhotoPassBannerView photoPassBannerView, View view) {
        ErrorBannerFragment.d dVar = photoPassBannerView.errorBannerListener;
        if (dVar != null) {
            dVar.onErrorBannerDismiss(photoPassBannerView.tag);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(PhotoPassBannerView photoPassBannerView, View view) {
        ErrorBannerFragment.d dVar = photoPassBannerView.errorBannerListener;
        if (dVar != null) {
            dVar.onErrorBannerRetry(photoPassBannerView.tag);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void setBannerBackgroundColor() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.bannerType.ordinal()];
        if (i == 1) {
            this.binding.b().setBackgroundColor(androidx.core.content.a.getColor(getContext(), R.color.banner_green));
            return;
        }
        if (i == 2) {
            this.binding.b().setBackgroundColor(androidx.core.content.a.getColor(getContext(), R.color.banner_active_blue));
        } else if (i == 3) {
            this.binding.b().setBackgroundColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_slate_900));
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.b().setBackgroundColor(androidx.core.content.a.getColor(getContext(), R.color.banner_dark_blue));
        }
    }

    public void animateContentIn(int delay, int duration) {
    }

    public void animateContentOut(int delay, int duration) {
    }

    public final void hideEmptyViews() {
        CharSequence text = this.binding.bannerTitle.getText();
        if (text == null || text.length() == 0) {
            this.binding.bannerTitle.setVisibility(8);
        }
        CharSequence text2 = this.binding.bannerMessage.getText();
        if (text2 == null || text2.length() == 0) {
            this.binding.bannerMessage.setVisibility(8);
        }
        if (!this.withRetry) {
            this.binding.refreshBannerButton.setVisibility(8);
        }
        if (this.isCancelable) {
            return;
        }
        this.binding.dismissBannerButton.setVisibility(8);
    }

    public final void isCancelable(boolean isCancelable) {
        this.isCancelable = isCancelable;
    }

    public final void setBannerListener(@NotNull ErrorBannerFragment.d bannerListener) {
        Intrinsics.checkNotNullParameter(bannerListener, "bannerListener");
        this.errorBannerListener = bannerListener;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setBannerType(@NotNull PhotoPassBannerType bannerType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        this.bannerType = bannerType;
        setBannerBackgroundColor();
    }

    public final void setContentDescription(@NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.binding.b().setContentDescription(contentDescription);
    }

    public final void setMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.binding.bannerMessage.setText(message);
    }

    public final void setTag(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
    }

    public final void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.binding.bannerTitle.setText(title);
    }

    public final void withRetry(boolean withRetry) {
        this.withRetry = withRetry;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoPassBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PhotoPassBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        p70.c cVarC = p70.c.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(cVarC, "inflate(...)");
        this.binding = cVarC;
        this.tag = "";
        this.bannerType = PhotoPassBannerType.DARK_BLUE;
        setContentDescription(((Object) cVarC.bannerTitle.getText()) + ", " + ((Object) this.binding.bannerMessage.getText()));
        this.binding.dismissBannerButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ui.util.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoPassBannerView._init_$lambda$0(this.a, view);
            }
        });
        this.binding.refreshBannerButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ui.util.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoPassBannerView._init_$lambda$1(this.a, view);
            }
        });
    }

    public /* synthetic */ PhotoPassBannerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
