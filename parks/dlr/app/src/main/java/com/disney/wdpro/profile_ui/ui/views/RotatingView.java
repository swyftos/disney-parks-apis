package com.disney.wdpro.profile_ui.ui.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 '2\u00020\u0001:\u0001'B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J \u0010%\u001a\u00020#2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0015H\u0002R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!¨\u0006("}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/RotatingView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "startDegree", "getStartDegree", "()I", "setStartDegree", "(I)V", "endDegree", "getEndDegree", "setEndDegree", "defaultContentDescription", "", "getDefaultContentDescription", "()Ljava/lang/String;", "setDefaultContentDescription", "(Ljava/lang/String;)V", "rotatedContentDescription", "getRotatedContentDescription", "setRotatedContentDescription", "isRotated", "", "()Z", "setRotated", "(Z)V", "makeRotation", "", "makeReverseRotation", "doRotation", "contentDescription", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RotatingView extends AppCompatImageView {
    private static final int END_DEGREE = 45;

    @NotNull
    private String defaultContentDescription;
    private int endDegree;
    private boolean isRotated;

    @NotNull
    private String rotatedContentDescription;
    private int startDegree;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotatingView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.endDegree = 45;
        this.defaultContentDescription = "Open";
        this.rotatedContentDescription = "Close";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void doRotation(int startDegree, int endDegree, String contentDescription) {
        setContentDescription(contentDescription);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<RotatingView, Float>) ImageView.ROTATION, startDegree, endDegree);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
    }

    @NotNull
    public final String getDefaultContentDescription() {
        return this.defaultContentDescription;
    }

    public final int getEndDegree() {
        return this.endDegree;
    }

    @NotNull
    public final String getRotatedContentDescription() {
        return this.rotatedContentDescription;
    }

    public final int getStartDegree() {
        return this.startDegree;
    }

    /* JADX INFO: renamed from: isRotated, reason: from getter */
    public final boolean getIsRotated() {
        return this.isRotated;
    }

    public final void makeReverseRotation() {
        if (this.isRotated) {
            this.isRotated = false;
            doRotation(this.endDegree, this.startDegree, this.defaultContentDescription);
        }
    }

    public final void makeRotation() {
        if (this.isRotated) {
            return;
        }
        this.isRotated = true;
        doRotation(this.startDegree, this.endDegree, this.rotatedContentDescription);
    }

    public final void setDefaultContentDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.defaultContentDescription = str;
    }

    public final void setEndDegree(int i) {
        this.endDegree = i;
    }

    public final void setRotated(boolean z) {
        this.isRotated = z;
    }

    public final void setRotatedContentDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rotatedContentDescription = str;
    }

    public final void setStartDegree(int i) {
        this.startDegree = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotatingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.endDegree = 45;
        this.defaultContentDescription = "Open";
        this.rotatedContentDescription = "Close";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotatingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.endDegree = 45;
        this.defaultContentDescription = "Open";
        this.rotatedContentDescription = "Close";
    }
}
