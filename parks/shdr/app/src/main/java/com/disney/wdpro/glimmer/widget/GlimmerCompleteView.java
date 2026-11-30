package com.disney.wdpro.glimmer.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.glimmer.databinding.ViewCompleteControllerBinding;
import com.disney.wdpro.media_player_lib.controller.base.ControlWrapper;
import com.disney.wdpro.media_player_lib.controller.base.IControlComponent;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u0000H\u0016J\u001a\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\bH\u0016J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\bH\u0016J\u0018\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0016H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/glimmer/widget/GlimmerCompleteView;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/media_player_lib/controller/base/IControlComponent;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/glimmer/databinding/ViewCompleteControllerBinding;", "mControlWrapper", "Lcom/disney/wdpro/media_player_lib/controller/base/ControlWrapper;", "initListeners", "", "attach", "controlWrapper", "getView", "onVisibilityChanged", "isVisible", "", MapBundleKey.MapObjKey.OBJ_ANIMATION, "Landroid/view/animation/Animation;", "onPlayStateChanged", "playState", "onPlayerStateChanged", "playerState", "setProgress", "duration", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onLockStateChanged", "isLocked", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GlimmerCompleteView extends FrameLayout implements IControlComponent {
    private ControlWrapper mControlWrapper;
    private final ViewCompleteControllerBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlimmerCompleteView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setVisibility(8);
        this.viewBinding = ViewCompleteControllerBinding.inflate(LayoutInflater.from(context), this, true);
        initListeners();
    }

    public /* synthetic */ GlimmerCompleteView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void initListeners() {
        this.viewBinding.replayImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerCompleteView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerCompleteView.initListeners$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0(GlimmerCompleteView glimmerCompleteView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ControlWrapper controlWrapper = glimmerCompleteView.mControlWrapper;
        if (controlWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mControlWrapper");
            controlWrapper = null;
        }
        controlWrapper.replay(true);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void attach(ControlWrapper controlWrapper) {
        Intrinsics.checkNotNullParameter(controlWrapper, "controlWrapper");
        this.mControlWrapper = controlWrapper;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public GlimmerCompleteView getView() {
        return this;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onLockStateChanged(boolean isLocked) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayStateChanged(int playState) {
        setVisibility(playState == 5 ? 0 : 8);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onPlayerStateChanged(int playerState) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void onVisibilityChanged(boolean isVisible, Animation anim) {
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IControlComponent
    public void setProgress(int duration, int position) {
    }
}
