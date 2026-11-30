package com.disney.wdpro.eservices_ui.key.ui.states;

import android.animation.AnimatorListenerAdapter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/ui/states/ColorableView;", "", "setGradientColors", "", "innerColor", "", "outerColor", "prevInnerColor", "prevOuterColor", "newInnerColor", "newOuterColor", "animationDuration", "", "listener", "Landroid/animation/AnimatorListenerAdapter;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ColorableView {
    void setGradientColors(int innerColor, int outerColor);

    void setGradientColors(int prevInnerColor, int prevOuterColor, int newInnerColor, int newOuterColor, long animationDuration);

    void setGradientColors(int prevInnerColor, int prevOuterColor, int newInnerColor, int newOuterColor, long animationDuration, @NotNull AnimatorListenerAdapter listener);
}
