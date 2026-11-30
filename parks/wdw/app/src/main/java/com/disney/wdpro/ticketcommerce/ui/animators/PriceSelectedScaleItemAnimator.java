package com.disney.wdpro.ticketcommerce.ui.animators;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.util.AnimationUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes28.dex */
public class PriceSelectedScaleItemAnimator extends g {
    private static final float FINAL_SCALE_SIZE = 1.2f;
    private static final float MAX_SCALE_SIZE = 1.4f;
    private static final int SCALE_DOWN_DURATION = 200;
    private static final int SCALE_UP_DURATION = 100;
    private static final float STARTING_SCALE_SIZE = 1.0f;
    private final int borderStartColor;
    private final int darkBlueColor;
    private WeakReference<RecyclerView> recyclerViewWeakReference;
    private final int whiteColor;

    private static class ViewAnimationUpdate implements ValueAnimator.AnimatorUpdateListener {
        private RecyclerView recyclerView;

        public ViewAnimationUpdate(RecyclerView recyclerView) {
            this.recyclerView = recyclerView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.invalidate();
            }
        }
    }

    public PriceSelectedScaleItemAnimator(Context context) {
        this.darkBlueColor = a.getColor(context, R.color.dark_blue);
        this.whiteColor = a.getColor(context, R.color.white);
        this.borderStartColor = a.getColor(context, R.color.text_light_gray);
    }

    private Animator createBackgroundAnimator(final View view) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(this.whiteColor, this.darkBlueColor);
        valueAnimator.setEvaluator(new ArgbEvaluator());
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.ticketcommerce.ui.animators.PriceSelectedScaleItemAnimator.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                view.setBackgroundColor(((Integer) valueAnimator2.getAnimatedValue()).intValue());
            }
        });
        return valueAnimator;
    }

    private Animator createBorderAnimator(final View view) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(this.borderStartColor, this.darkBlueColor);
        valueAnimator.setEvaluator(new ArgbEvaluator());
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.ticketcommerce.ui.animators.PriceSelectedScaleItemAnimator.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                view.setTag(R.id.tag_calendar_selected_cell_border_color, valueAnimator2.getAnimatedValue());
            }
        });
        return valueAnimator;
    }

    private void createScaleAnimator(final RecyclerView.g0 g0Var, RecyclerView recyclerView) {
        final View view = g0Var.itemView;
        ViewAnimationUpdate viewAnimationUpdate = new ViewAnimationUpdate(recyclerView);
        AnimatorSet animatorSetScaleUpAnimator = scaleUpAnimator(view, viewAnimationUpdate);
        AnimatorSet animatorSetScaleDownAnimator = scaleDownAnimator(view, viewAnimationUpdate);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ticketcommerce.ui.animators.PriceSelectedScaleItemAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                PriceSelectedScaleItemAnimator.this.dispatchChangeFinished(g0Var, false);
                view.setTag(R.id.tag_calendar_selected_cell_border_color, null);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                PriceSelectedScaleItemAnimator.this.dispatchChangeStarting(g0Var, false);
                View view2 = view;
                view2.setTag(R.id.tag_calendar_selected_cell_border_color, Integer.valueOf(a.getColor(view2.getContext(), R.color.text_light_gray)));
            }
        });
        animatorSet.playSequentially(animatorSetScaleUpAnimator, animatorSetScaleDownAnimator);
        view.setTag(R.id.tag_calendar_selected_cell_animation, animatorSet);
        animatorSet.start();
    }

    private Animator createTextColorAnimator(final TextView textView) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(textView.getCurrentTextColor(), this.whiteColor);
        valueAnimator.setEvaluator(new ArgbEvaluator());
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.ticketcommerce.ui.animators.PriceSelectedScaleItemAnimator.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                textView.setTextColor(((Integer) valueAnimator2.getAnimatedValue()).intValue());
            }
        });
        return valueAnimator;
    }

    private AnimatorSet scaleDownAnimator(final View view, ViewAnimationUpdate viewAnimationUpdate) {
        TextView textView = (TextView) view.findViewById(R.id.month_cell_text_view);
        TextView textView2 = (TextView) view.findViewById(R.id.month_cell_price_text_view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, MAX_SCALE_SIZE, FINAL_SCALE_SIZE);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, MAX_SCALE_SIZE, FINAL_SCALE_SIZE);
        objectAnimatorOfFloat.addUpdateListener(viewAnimationUpdate);
        Animator animatorCreateTextColorAnimator = createTextColorAnimator(textView);
        Animator animatorCreateTextColorAnimator2 = createTextColorAnimator(textView2);
        Animator animatorCreateBackgroundAnimator = createBackgroundAnimator(view);
        Animator animatorCreateBorderAnimator = createBorderAnimator(view);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, animatorCreateBackgroundAnimator, animatorCreateBorderAnimator, animatorCreateTextColorAnimator, animatorCreateTextColorAnimator2);
        animatorSet.setDuration(200L);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ticketcommerce.ui.animators.PriceSelectedScaleItemAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                View view2 = view;
                view2.setBackgroundColor(a.getColor(view2.getContext(), R.color.white));
            }
        });
        return animatorSet;
    }

    private AnimatorSet scaleUpAnimator(View view, ViewAnimationUpdate viewAnimationUpdate) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f, MAX_SCALE_SIZE);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, MAX_SCALE_SIZE);
        objectAnimatorOfFloat.addUpdateListener(viewAnimationUpdate);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(100L);
        return animatorSet;
    }

    public boolean animateChange(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, RecyclerView.n.c cVar, RecyclerView.n.c cVar2) {
        if (g0Var2.itemView.isSelected() && AnimationUtils.isAnimationEnabled(g0Var2.itemView)) {
            createScaleAnimator(g0Var2, this.recyclerViewWeakReference.get());
            return false;
        }
        if (!(g0Var2.itemView.getTag(R.id.tag_calendar_selected_cell_animation) instanceof Animator)) {
            return false;
        }
        Animator animator = (Animator) g0Var2.itemView.getTag(R.id.tag_calendar_selected_cell_animation);
        animator.removeAllListeners();
        animator.cancel();
        g0Var2.itemView.setTag(null);
        return false;
    }

    public boolean canReuseUpdatedViewHolder(RecyclerView.g0 g0Var) {
        return true;
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerViewWeakReference = new WeakReference<>(recyclerView);
    }
}
