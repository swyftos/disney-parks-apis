package com.disney.wdpro.smed_ui.ui.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import androidx.media3.exoplayer.Renderer;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.ui.activities.LuckyDrawAnimActivity;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyLuckyDrawAnimation;
import com.disney.wdpro.support.acp.model.HarmonyResource;
import com.disney.wdpro.support.util.FileDownloadUtils;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.google.common.base.Preconditions;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class LuckyDrawAnimMediator {
    private static final int FADE_IN_ANIMATION_TIME = 800;
    private static final int FADE_OUT_ANIMATION_TIME_DELAY = 1500;
    private static final int LUCKY_DRAW_LOADING_DURATION = 10000;
    private static final int LUCKY_DRAW_RESULT_DURATION = 2000;
    private static final int SECOND_MILLISECOND_MULTIPLE = 1000;
    private static final String TAG = "LuckyDrawAnimMediator";
    private ACPUtils acpUtils;
    private AnimatedImageView animatedImageView;
    private Context context;
    private HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation;
    private LuckyDrawAnimMediatorListener luckyDrawAnimMediatorListener;

    public enum AnimType {
        LOADING,
        DONE
    }

    public static class Builder {
        private ACPUtils acpUtils;
        private LuckyDrawAnimMediatorListener luckyDrawAnimMediatorListener;
        private WeakReference<LuckyDrawAnimActivity> weakReference;

        public Builder(LuckyDrawAnimActivity luckyDrawAnimActivity) {
            this.weakReference = new WeakReference<>(luckyDrawAnimActivity);
        }

        public LuckyDrawAnimMediator build() {
            Preconditions.checkNotNull(this.weakReference, "luckyDrawAnimActivity can not be null");
            Preconditions.checkNotNull(this.acpUtils, "acpUtils can not be null");
            return new LuckyDrawAnimMediator(this);
        }

        public Builder withACPUtils(ACPUtils aCPUtils) {
            this.acpUtils = aCPUtils;
            return this;
        }

        public Builder withLuckyDrawAnimMediatorListener(LuckyDrawAnimMediatorListener luckyDrawAnimMediatorListener) {
            this.luckyDrawAnimMediatorListener = luckyDrawAnimMediatorListener;
            return this;
        }
    }

    public interface LuckyDrawAnimMediatorListener {
        void onAnimationError();

        void onLoadingAnimationStart();

        void onResultAnimationEnd();
    }

    private LuckyDrawAnimMediator(Builder builder) {
        this.animatedImageView = (AnimatedImageView) ((LuckyDrawAnimActivity) builder.weakReference.get()).findViewById(R.id.lucky_draw_animated_image_view);
        this.luckyDrawAnimMediatorListener = builder.luckyDrawAnimMediatorListener;
        this.acpUtils = builder.acpUtils;
        this.context = (Context) builder.weakReference.get();
    }

    private HarmonyLuckyDrawAnimation parseHarmonyLuckyDrawAnimation(HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation) {
        long loadingAnimationDuration = Renderer.DEFAULT_DURATION_TO_PROGRESS_US;
        if (harmonyLuckyDrawAnimation == null) {
            HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation2 = new HarmonyLuckyDrawAnimation();
            harmonyLuckyDrawAnimation2.setLoadingAnimationLocalInDisk(null);
            harmonyLuckyDrawAnimation2.setResultAnimationLocalInDisk(null);
            harmonyLuckyDrawAnimation2.setLoadingAnimationLocalInRaw(Integer.valueOf(R.raw.loading_animation_wip));
            harmonyLuckyDrawAnimation2.setResultAnimationLocalInRaw(Integer.valueOf(R.raw.result_animation_wip));
            harmonyLuckyDrawAnimation2.setLoadingAnimationDuration(Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
            harmonyLuckyDrawAnimation2.setResultAnimationDuration(2000L);
            return harmonyLuckyDrawAnimation2;
        }
        HarmonyResource.ResourceModel harmonyResFromDisk = this.acpUtils.getHarmonyResFromDisk(HarmonyResource.KeyType.LOADING_ANIMATION.getKeyName());
        if (harmonyResFromDisk == null || TextUtils.isEmpty(harmonyResFromDisk.getLocalPath()) || !FileDownloadUtils.isLocalFileExist(harmonyResFromDisk.getLocalPath())) {
            harmonyLuckyDrawAnimation.setLoadingAnimationLocalInDisk(null);
        } else {
            harmonyLuckyDrawAnimation.setLoadingAnimationLocalInDisk(harmonyResFromDisk.getLocalPath());
        }
        HarmonyResource.ResourceModel harmonyResFromDisk2 = this.acpUtils.getHarmonyResFromDisk(HarmonyResource.KeyType.RESULT_ANIMATION.getKeyName());
        if (harmonyResFromDisk2 == null || TextUtils.isEmpty(harmonyResFromDisk2.getLocalPath()) || !FileDownloadUtils.isLocalFileExist(harmonyResFromDisk2.getLocalPath())) {
            harmonyLuckyDrawAnimation.setResultAnimationLocalInDisk(null);
        } else {
            harmonyLuckyDrawAnimation.setResultAnimationLocalInDisk(harmonyResFromDisk2.getLocalPath());
        }
        if (harmonyLuckyDrawAnimation.getLoadingAnimationDuration() != 0) {
            loadingAnimationDuration = harmonyLuckyDrawAnimation.getLoadingAnimationDuration() * 1000;
        }
        long resultAnimationDuration = harmonyLuckyDrawAnimation.getResultAnimationDuration() != 0 ? harmonyLuckyDrawAnimation.getResultAnimationDuration() * 1000 : 2000L;
        harmonyLuckyDrawAnimation.setLoadingAnimationDuration(loadingAnimationDuration);
        harmonyLuckyDrawAnimation.setResultAnimationDuration(resultAnimationDuration);
        harmonyLuckyDrawAnimation.setLoadingAnimationLocalInRaw(Integer.valueOf(R.raw.loading_animation_wip));
        harmonyLuckyDrawAnimation.setResultAnimationLocalInRaw(Integer.valueOf(R.raw.result_animation_wip));
        return harmonyLuckyDrawAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoadingAnimation(HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation) {
        AnimatedImageView.AnimatedImageViewListener animatedImageViewListener = new AnimatedImageView.AnimatedImageViewListener() { // from class: com.disney.wdpro.smed_ui.ui.anim.LuckyDrawAnimMediator.2
            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public void onAnimationStarted(long j) {
                String unused = LuckyDrawAnimMediator.TAG;
                super.onAnimationStarted(j);
                LuckyDrawAnimMediator.this.luckyDrawAnimMediatorListener.onLoadingAnimationStart();
            }

            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public boolean onBeforeStartAnimation(long j) {
                String unused = LuckyDrawAnimMediator.TAG;
                return true;
            }

            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public void onException() {
                String unused = LuckyDrawAnimMediator.TAG;
                super.onException();
                LuckyDrawAnimMediator.this.luckyDrawAnimMediatorListener.onAnimationError();
            }
        };
        if (harmonyLuckyDrawAnimation.getLoadingAnimationLocalInDisk() == null) {
            this.animatedImageView.setAnimationVideo(harmonyLuckyDrawAnimation.getLoadingAnimationLocalInRaw().intValue(), new AnimatedImageView.Options().centerCrop().withListener(animatedImageViewListener).withLooping(true));
        } else {
            this.animatedImageView.setAnimationVideo(harmonyLuckyDrawAnimation.getLoadingAnimationLocalInDisk(), new AnimatedImageView.Options().centerCrop().withListener(animatedImageViewListener).withLooping(true));
        }
    }

    private void startLoadingAnimationFadeIn() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.animatedImageView, (Property<AnimatedImageView, Float>) View.ALPHA, 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(800L);
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.smed_ui.ui.anim.LuckyDrawAnimMediator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                LuckyDrawAnimMediator luckyDrawAnimMediator = LuckyDrawAnimMediator.this;
                luckyDrawAnimMediator.startLoadingAnimation(luckyDrawAnimMediator.harmonyLuckyDrawAnimation);
            }
        });
        animatorSet.start();
    }

    private void startResultAnimation(HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation) {
        AnimatedImageView.AnimatedImageViewListener animatedImageViewListener = new AnimatedImageView.AnimatedImageViewListener() { // from class: com.disney.wdpro.smed_ui.ui.anim.LuckyDrawAnimMediator.3
            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public void onAnimationEnded() {
                String unused = LuckyDrawAnimMediator.TAG;
                super.onAnimationEnded();
                LuckyDrawAnimMediator.this.animatedImageView.setVisibility(0);
            }

            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public void onAnimationStarted(long j) {
                super.onAnimationStarted(j);
                String unused = LuckyDrawAnimMediator.TAG;
                LuckyDrawAnimMediator.this.animatedImageView.postDelayed(new Runnable() { // from class: com.disney.wdpro.smed_ui.ui.anim.LuckyDrawAnimMediator.3.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        LuckyDrawAnimMediator.this.luckyDrawAnimMediatorListener.onResultAnimationEnd();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 1500L);
            }

            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public boolean onBeforeStartAnimation(long j) {
                return true;
            }

            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public void onException() {
                String unused = LuckyDrawAnimMediator.TAG;
                super.onException();
                LuckyDrawAnimMediator.this.luckyDrawAnimMediatorListener.onAnimationError();
            }
        };
        if (harmonyLuckyDrawAnimation.getLoadingAnimationLocalInDisk() == null) {
            this.animatedImageView.setAnimationVideo(harmonyLuckyDrawAnimation.getResultAnimationLocalInRaw().intValue(), new AnimatedImageView.Options().centerCrop().withListener(animatedImageViewListener));
        } else {
            this.animatedImageView.setAnimationVideo(harmonyLuckyDrawAnimation.getResultAnimationLocalInDisk(), new AnimatedImageView.Options().centerCrop().withListener(animatedImageViewListener));
        }
    }

    public HarmonyLuckyDrawAnimation getHarmonyLuckyDrawAnimation() {
        HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation = parseHarmonyLuckyDrawAnimation(this.acpUtils.getHarmonyLuckyDrawAnimation());
        this.harmonyLuckyDrawAnimation = harmonyLuckyDrawAnimation;
        return harmonyLuckyDrawAnimation;
    }

    public void startLuckyDrawAnimation(AnimType animType) {
        HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation = this.harmonyLuckyDrawAnimation;
        if (harmonyLuckyDrawAnimation == null) {
            LuckyDrawAnimMediatorListener luckyDrawAnimMediatorListener = this.luckyDrawAnimMediatorListener;
            if (luckyDrawAnimMediatorListener != null) {
                luckyDrawAnimMediatorListener.onAnimationError();
                return;
            }
            return;
        }
        if (animType == AnimType.LOADING) {
            startLoadingAnimationFadeIn();
        } else if (animType == AnimType.DONE) {
            startResultAnimation(harmonyLuckyDrawAnimation);
        }
    }
}
