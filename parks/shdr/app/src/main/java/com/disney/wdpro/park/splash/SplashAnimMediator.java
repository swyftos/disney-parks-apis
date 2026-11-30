package com.disney.wdpro.park.splash;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.analytics.ParkLibAnalyticsConstants;
import com.disney.wdpro.park.model.PropertiesEvents;
import com.disney.wdpro.park.model.SplashAnimationEntry;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class SplashAnimMediator {
    private static final int DASHBOARD_ANIMATION_TIME = 800;
    private static final int SECOND_MILLISECOND_MULTIPLE = 1000;
    private static final String SPLASH_ANIMATION_VIDEO_SHARED_PREFERENCE_KEY = "SPLASH_ANIMATION_VIDEO_SHARED_PREFERENCE_KEY";
    private AnalyticsHelper analyticsHelper;
    private AnimatedImageView animatedImageView;
    private Context context;
    private boolean skip;
    private TextView skipTextView;
    private SplashAnimMediatorListener splashAnimMediatorListener;
    private SplashAnimationHelper splashAnimationHelper;
    private TextView splashSubTitleView;
    private FrameLayout tabs;

    public static class Builder {
        private FinderActivity activity;
        private AnalyticsHelper analyticsHelper;
        private SplashAnimMediatorListener splashAnimMediatorListener;
        private SplashAnimationHelper splashAnimationHelper;

        public Builder(FinderActivity finderActivity) {
            this.activity = finderActivity;
        }

        public SplashAnimMediator build() {
            Preconditions.checkNotNull(this.activity, "SplashActivity can not be null");
            Preconditions.checkNotNull(this.splashAnimationHelper, "SplashAnimationHelper can not be null");
            return new SplashAnimMediator(this);
        }

        public Builder withAnalyticsHelper(AnalyticsHelper analyticsHelper) {
            this.analyticsHelper = analyticsHelper;
            return this;
        }

        public Builder withSplashAnimMediatorListener(SplashAnimMediatorListener splashAnimMediatorListener) {
            this.splashAnimMediatorListener = splashAnimMediatorListener;
            return this;
        }

        public Builder withSplashAnimationHelper(SplashAnimationHelper splashAnimationHelper) {
            this.splashAnimationHelper = splashAnimationHelper;
            return this;
        }
    }

    public interface SplashAnimMediatorListener {
        void onAnimationEnd(boolean z);
    }

    public static /* synthetic */ void $r8$lambda$45QM7GjXUTHOuYTTWAaV6mb5VGg(SplashAnimMediator splashAnimMediator) {
        splashAnimMediator.tabs.setVisibility(0);
        splashAnimMediator.skipTextView.setVisibility(8);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(splashAnimMediator.animatedImageView, (Property<AnimatedImageView, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: $r8$lambda$o6WZ8FGl4zTktQk-UW4TR_92i9E, reason: not valid java name */
    public static /* synthetic */ void m2614$r8$lambda$o6WZ8FGl4zTktQkUW4TR_92i9E(SplashAnimMediator splashAnimMediator, View view) {
        splashAnimMediator.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        splashAnimMediator.skip = true;
        splashAnimMediator.tabs.setVisibility(0);
        splashAnimMediator.animatedImageView.setVisibility(8);
        splashAnimMediator.skipTextView.setVisibility(8);
        SplashAnimMediatorListener splashAnimMediatorListener = splashAnimMediator.splashAnimMediatorListener;
        if (splashAnimMediatorListener != null) {
            splashAnimMediatorListener.onAnimationEnd(true);
        }
        splashAnimMediator.analyticsHelper.trackEvent("cta_click", Maps.immutableEntry("screen_type", ParkLibAnalyticsConstants.LAUNCH), Maps.immutableEntry("page_name", ParkLibAnalyticsConstants.PAGE_NAME_LAUNCH), Maps.immutableEntry("cta_name", ParkLibAnalyticsConstants.SKIP));
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private SplashAnimMediator(Builder builder) {
        this.skip = false;
        this.splashAnimMediatorListener = builder.splashAnimMediatorListener;
        this.animatedImageView = (AnimatedImageView) builder.activity.findViewById(R.id.splash_animated_image_view);
        this.splashSubTitleView = (TextView) builder.activity.findViewById(R.id.splash_subtitle_view);
        this.tabs = (FrameLayout) builder.activity.findViewById(R.id.tabs);
        this.skipTextView = (TextView) builder.activity.findViewById(R.id.txt_skip);
        this.splashAnimationHelper = builder.splashAnimationHelper;
        this.context = builder.activity;
        this.analyticsHelper = builder.analyticsHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delaySplashAnimateViewShowStatus(long j) {
        new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.park.splash.SplashAnimMediator$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SplashAnimMediator.$r8$lambda$45QM7GjXUTHOuYTTWAaV6mb5VGg(this.f$0);
            }
        }, j - 500);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delaySplashSubtitleViewShowStatus(SplashAnimationConfig splashAnimationConfig) {
        new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.park.splash.SplashAnimMediator.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SplashAnimMediator.this.splashSubTitleView.setVisibility(8);
                SplashAnimMediator.this.skipTextView.setVisibility(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, (long) (splashAnimationConfig.getTotalDuration() * ((splashAnimationConfig.getFadeOutDuration() * 1.0f) / 1000.0f)));
    }

    private PropertiesEvents getEventNow(SplashAnimationEntry splashAnimationEntry) {
        List<PropertiesEvents> events = splashAnimationEntry.getSplashAnimationEntryProperties().getEvents();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PropertiesEvents propertiesEvents = null;
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getAnimationDates() != null && jCurrentTimeMillis >= events.get(i).getAnimationDates().getStartStamp() && jCurrentTimeMillis <= events.get(i).getAnimationDates().getEndStamp()) {
                if (propertiesEvents == null) {
                    propertiesEvents = events.get(i);
                } else if (propertiesEvents.getAnimationDates().getEndStamp() - propertiesEvents.getAnimationDates().getStartStamp() >= events.get(i).getAnimationDates().getEndStamp() - events.get(i).getAnimationDates().getStartStamp()) {
                    propertiesEvents = events.get(i);
                }
            }
        }
        return propertiesEvents;
    }

    private SplashAnimationConfig parseSplashAnimationConfig() {
        SplashAnimationEntry splashAnimationEntry;
        PropertiesEvents eventNow;
        String string = SharedPreferenceUtility.getString(this.context, SPLASH_ANIMATION_VIDEO_SHARED_PREFERENCE_KEY, null);
        String videoLocalAddress = "android.resource://" + this.context.getPackageName() + "/" + R.raw.fireworks_animation;
        int integer = this.context.getResources().getInteger(R.integer.distinctly_splash_total_duration);
        int integer2 = this.context.getResources().getInteger(R.integer.distinctly_splash_fade_in_duration);
        int integer3 = this.context.getResources().getInteger(R.integer.distinctly_splash_fade_out_duration);
        if (string != null && (splashAnimationEntry = (SplashAnimationEntry) new Gson().fromJson(string, SplashAnimationEntry.class)) != null && (eventNow = getEventNow(splashAnimationEntry)) != null) {
            if (eventNow.getVideoLocalAddress() != null) {
                videoLocalAddress = eventNow.getVideoLocalAddress();
            }
            if (eventNow.getTotalDuration() != 0) {
                integer = eventNow.getTotalDuration() * 1000;
            }
            if (eventNow.getFadeInDuration() != TangramUtils.DEFAULT_ZERO_MARGIN) {
                integer2 = (int) (eventNow.getFadeInDuration() * 1000.0d);
            }
            if (eventNow.getFadeOutDuration() != TangramUtils.DEFAULT_ZERO_MARGIN) {
                integer3 = (int) (eventNow.getFadeOutDuration() * 1000.0d);
            }
        }
        return new SplashAnimationConfig.Builder().withTotalDuration(integer).withFadeInDuration(integer2).withFadeOutDuration(integer3).withVideoFile(videoLocalAddress).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playAppAnimation(final SplashAnimationConfig splashAnimationConfig) {
        this.animatedImageView.setAnimationVideo(splashAnimationConfig.getAnimationFile(), new AnimatedImageView.Options().centerCrop().setDuration(splashAnimationConfig.getDuration()).withListener(new AnimatedImageView.AnimatedImageViewListener() { // from class: com.disney.wdpro.park.splash.SplashAnimMediator.2
            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public void onAnimationEnded() {
                SplashAnimMediator.this.skip = false;
                if (SplashAnimMediator.this.splashAnimMediatorListener == null || SplashAnimMediator.this.skip) {
                    return;
                }
                SplashAnimMediator.this.splashAnimMediatorListener.onAnimationEnd(false);
            }

            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public void onAnimationStarted(long j) {
                SplashAnimMediator.this.tabs.setVisibility(8);
                SplashAnimMediator.this.splashSubTitleView.setVisibility(0);
                SplashAnimMediator.this.delaySplashSubtitleViewShowStatus(splashAnimationConfig);
                SplashAnimMediator.this.delaySplashAnimateViewShowStatus(j);
            }

            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public boolean onBeforeStartAnimation(long j) {
                return true;
            }

            @Override // com.disney.wdpro.support.views.AnimatedImageView.AnimatedImageViewListener
            public void onException() {
                super.onException();
            }
        }));
    }

    private void startSplashDefaultAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.animatedImageView, (Property<AnimatedImageView, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.park.splash.SplashAnimMediator.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (SplashAnimMediator.this.splashAnimMediatorListener != null) {
                    SplashAnimMediator.this.splashAnimMediatorListener.onAnimationEnd(false);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        objectAnimatorOfFloat.start();
    }

    private void startSplashDistinctlyAnimation(final SplashAnimationConfig splashAnimationConfig) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.animatedImageView, (Property<AnimatedImageView, Float>) View.ALPHA, 0.0f, 1.0f);
        this.animatedImageView.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(splashAnimationConfig.getFadeInDuration());
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.park.splash.SplashAnimMediator.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SplashAnimMediator.this.playAppAnimation(splashAnimationConfig);
            }
        });
        animatorSet.start();
        this.skipTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.splash.SplashAnimMediator$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SplashAnimMediator.m2614$r8$lambda$o6WZ8FGl4zTktQkUW4TR_92i9E(this.f$0, view);
            }
        });
    }

    public void startSplashAnimation() {
        SplashAnimMediatorListener splashAnimMediatorListener;
        SplashAnimationConfig splashAnimationConfig = parseSplashAnimationConfig();
        if (splashAnimationConfig == null && (splashAnimMediatorListener = this.splashAnimMediatorListener) != null) {
            splashAnimMediatorListener.onAnimationEnd(false);
        } else if (splashAnimationConfig != null) {
            startSplashDistinctlyAnimation(splashAnimationConfig);
        } else {
            startSplashDefaultAnimation();
        }
    }
}
