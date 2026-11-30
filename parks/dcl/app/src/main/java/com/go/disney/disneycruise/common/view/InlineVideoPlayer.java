package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.common.adapter.InlineVideoPlayerRM;
import com.go.disney.disneycruise.common.adapter.InlineVideoPlayerWithPaddingRM;
import com.inmobile.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InlineVideoPlayer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000eJ\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/common/view/InlineVideoPlayer;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "render", "", MMEConstants.ML_MODEL, "Lcom/go/disney/disneycruise/common/adapter/InlineVideoPlayerRM;", "Lcom/go/disney/disneycruise/common/adapter/InlineVideoPlayerWithPaddingRM;", "setPreviewImage", "path", "", "setAccessibilityDescription", "accessibilityDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInlineVideoPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineVideoPlayer.kt\ncom/go/disney/disneycruise/common/view/InlineVideoPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
public final class InlineVideoPlayer extends ConstraintLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public InlineVideoPlayer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ InlineVideoPlayer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public InlineVideoPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_inline_video_player, (ViewGroup) this, true);
    }

    public final void render(InlineVideoPlayerRM model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setPreviewImage(model.getMediaPath());
        String accessibilityDescription = model.getAccessibilityDescription();
        if (accessibilityDescription != null) {
            setAccessibilityDescription(accessibilityDescription);
        }
    }

    public final void render(InlineVideoPlayerWithPaddingRM model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String accessibilityDescription = model.getAccessibilityDescription();
        if (accessibilityDescription != null) {
            setAccessibilityDescription(accessibilityDescription);
        }
    }

    private final void setPreviewImage(String path) {
        Glide.with(getContext()).load(path).into((ImageView) findViewById(R$id.cardVideo));
    }

    private final void setAccessibilityDescription(String accessibilityDescription) {
        ((ImageView) findViewById(R$id.cardVideo)).setContentDescription(getContext().getString(R$string.accessibility_description_button, accessibilityDescription));
    }
}
