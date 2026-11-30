package com.disney.wdpro.my_plans_ui.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class PtrMyPlansHeader extends FrameLayout implements e80.c {
    private static final String PULL_TO_REFRESH_FORMAT = "MMM d, yyyy 'at' h:mm a";
    private Date lastUpdate;
    private TextView messageTextView;
    private MyPlansRepository myPlansRepository;
    private SimpleDateFormat ptrDateFormat;
    private ProgressWheel ptrLoader;

    public PtrMyPlansHeader(Context context) {
        super(context);
        this.ptrDateFormat = new SimpleDateFormat(PULL_TO_REFRESH_FORMAT, Locale.US);
        initView();
    }

    private void initView() {
        View viewInflate = View.inflate(getContext(), R.layout.pull_to_refresh_my_plans_header, null);
        this.messageTextView = (TextView) viewInflate.findViewById(R.id.textview_ptr_message);
        this.ptrLoader = viewInflate.findViewById(R.id.my_plans_loader);
        addView(viewInflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendAnnouncementEvent(String str) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(getClass().getName());
            accessibilityEventObtain.setPackageName(getContext().getPackageName());
            accessibilityEventObtain.getText().add(str);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    private void startRefreshAnimation(boolean z) {
        ObjectAnimator objectAnimatorG = com.disney.wdpro.support.util.d.g(this.messageTextView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.my_plans_ui.ui.view.PtrMyPlansHeader.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PtrMyPlansHeader.this.messageTextView.setText(R.string.my_plans_ptr_header_prepare_message);
                if (PtrMyPlansHeader.this.myPlansRepository != null) {
                    PtrMyPlansHeader ptrMyPlansHeader = PtrMyPlansHeader.this;
                    ptrMyPlansHeader.sendAnnouncementEvent(ptrMyPlansHeader.myPlansRepository.getString(PtrMyPlansHeader.this.getContext().getString(R.string.accessibility_my_plans_refreshing)));
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                PtrMyPlansHeader.this.messageTextView.setText("");
                PtrMyPlansHeader.this.ptrLoader.setVisibility(4);
            }
        });
        ObjectAnimator objectAnimatorG2 = com.disney.wdpro.support.util.d.g(this.ptrLoader, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.my_plans_ui.ui.view.PtrMyPlansHeader.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PtrMyPlansHeader.this.ptrLoader.setVisibility(0);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            animatorSet.playSequentially(objectAnimatorG, objectAnimatorG2);
        } else {
            animatorSet.playTogether(objectAnimatorG, objectAnimatorG2);
        }
        animatorSet.setStartDelay(getResources().getInteger(android.R.integer.config_shortAnimTime));
        animatorSet.start();
    }

    public void clearLastUpdate() {
        this.lastUpdate = null;
    }

    public void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, com.disney.wdpro.support.widget.pull_to_refresh.indicator.a aVar) {
    }

    public void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer) {
        startRefreshAnimation(false);
    }

    public void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer) {
        Date date = new Date();
        this.lastUpdate = date;
        final String str = this.ptrDateFormat.format(date);
        ObjectAnimator objectAnimatorH = com.disney.wdpro.support.util.d.h(this.ptrLoader, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.my_plans_ui.ui.view.PtrMyPlansHeader.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PtrMyPlansHeader.this.ptrLoader.setVisibility(4);
            }
        });
        ObjectAnimator objectAnimatorH2 = com.disney.wdpro.support.util.d.h(this.messageTextView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.my_plans_ui.ui.view.PtrMyPlansHeader.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PtrMyPlansHeader.this.messageTextView.setText("");
                PtrMyPlansHeader.this.ptrLoader.setVisibility(8);
            }
        });
        objectAnimatorH2.setStartDelay(getResources().getInteger(android.R.integer.config_shortAnimTime));
        ObjectAnimator objectAnimatorG = com.disney.wdpro.support.util.d.g(this.messageTextView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.my_plans_ui.ui.view.PtrMyPlansHeader.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (PtrMyPlansHeader.this.myPlansRepository != null) {
                    PtrMyPlansHeader.this.messageTextView.setText(PtrMyPlansHeader.this.myPlansRepository.getStringFormatted(PtrMyPlansHeader.this.getResources().getString(R.string.my_plans_ptr_header_last_update), new Object[]{str}));
                }
                PtrMyPlansHeader ptrMyPlansHeader = PtrMyPlansHeader.this;
                ptrMyPlansHeader.sendAnnouncementEvent(ptrMyPlansHeader.messageTextView.getText().toString());
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorH, objectAnimatorH2, objectAnimatorG);
        animatorSet.start();
    }

    public void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer) {
        this.ptrLoader.setVisibility(4);
        Date date = this.lastUpdate;
        if (date == null) {
            startRefreshAnimation(true);
            return;
        }
        final String str = this.ptrDateFormat.format(date);
        ObjectAnimator objectAnimatorG = com.disney.wdpro.support.util.d.g(this.messageTextView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.my_plans_ui.ui.view.PtrMyPlansHeader.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (PtrMyPlansHeader.this.myPlansRepository != null) {
                    PtrMyPlansHeader.this.messageTextView.setText(PtrMyPlansHeader.this.myPlansRepository.getStringFormatted(PtrMyPlansHeader.this.getResources().getString(R.string.my_plans_ptr_header_last_update), new Object[]{str}));
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                PtrMyPlansHeader.this.messageTextView.setText("");
                PtrMyPlansHeader.this.ptrLoader.setVisibility(8);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorG);
        animatorSet.start();
    }

    public void onUIReset(PtrBaseContainer ptrBaseContainer) {
    }

    public PtrMyPlansHeader(Context context, MyPlansRepository myPlansRepository) {
        super(context);
        this.ptrDateFormat = new SimpleDateFormat(PULL_TO_REFRESH_FORMAT, Locale.US);
        this.myPlansRepository = myPlansRepository;
        initView();
    }

    public PtrMyPlansHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ptrDateFormat = new SimpleDateFormat(PULL_TO_REFRESH_FORMAT, Locale.US);
        initView();
    }

    public PtrMyPlansHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ptrDateFormat = new SimpleDateFormat(PULL_TO_REFRESH_FORMAT, Locale.US);
        initView();
    }
}
