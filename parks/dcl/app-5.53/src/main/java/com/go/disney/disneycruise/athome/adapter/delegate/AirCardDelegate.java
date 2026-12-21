package com.go.disney.disneycruise.athome.adapter.delegate;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.listeners.SecondaryCardListener;
import com.go.disney.disneycruise.athome.data.secondarycard.CardRules;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.model.secondarycard.GenericSecondaryCard;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.CardUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.views.LoadLottieAnimationView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class AirCardDelegate implements Delegate<ViewHolder, GenericSecondaryCard> {

    @Inject
    AtHomeAnalytics atHomeAnalytics;
    private Context context;
    private SecondaryCardListener listener;
    private CustomCardData model;

    public AirCardDelegate(CustomCardData secondaryCardModel, SecondaryCardListener listener) {
        this.model = secondaryCardModel;
        this.listener = listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.secondary_card_row, parent, false);
        Context context = parent.getContext();
        this.context = context;
        ((AtHomeComponentProvider) context.getApplicationContext()).getAtHomeComponent().inject(this);
        return new ViewHolder(viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(final ViewHolder holder, final GenericSecondaryCard secondaryCard) {
        CardRules cardRules = secondaryCard.getCardRules();
        if (cardRules != null) {
            String string = ((RecyclerView.ViewHolder) holder).itemView.getContext().getString(cardRules.getTitleStatus());
            int[] actionStrings = cardRules.getActionStrings();
            if (cardRules.getTitleStatus() != CardRules.NIL) {
                string = ": " + string;
            }
            if (cardRules.isClosed()) {
                holder.openCardLayout.setVisibility(8);
                holder.acknowledgement.setVisibility(0);
                holder.acknowledgement.setAlpha(1.0f);
                holder.titleAcknowledgement.setText(Html.fromHtml("<a><font color=\"#253B56\">" + ((RecyclerView.ViewHolder) holder).itemView.getContext().getString(secondaryCard.getTitle()) + "</font><font color=\"#253B56\"><b>" + string + "</b></font><a>"));
                if (actionStrings.length > 0) {
                    holder.actionAcknowledgement.setText(actionStrings[0]);
                    holder.actionAcknowledgement.setContentDescription(String.format("%s %s", this.context.getString(actionStrings[0]), this.context.getString(R.string.btn_double_tap_to_activate)));
                }
            } else {
                holder.title.setText(String.format("%s%s", ((RecyclerView.ViewHolder) holder).itemView.getContext().getString(secondaryCard.getTitle()), string));
                if (cardRules.isSpecialRequestOrService()) {
                    holder.description.setText(cardRules.getDescriptionAsString());
                } else {
                    holder.description.setText(cardRules.getDescription());
                }
                holder.secondaryButton.setVisibility(actionStrings.length > 0 ? 0 : 8);
                if (actionStrings.length > 0) {
                    holder.primaryButton.setText(actionStrings[0]);
                    holder.primaryButton.setContentDescription(String.format("%s %s", holder.primaryButton.getContext().getString(actionStrings[0]), holder.primaryButton.getContext().getString(R.string.btn_double_tap_to_activate)));
                    holder.secondaryButton.setText(actionStrings[1]);
                }
                holder.primaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        AirCardDelegate.this.listener.onCardActionYes(secondaryCard.getCardType(), holder.primaryButton.getText().toString(), holder.titleAcknowledgement.getText().toString());
                    }
                });
                holder.secondaryButton.setOnClickListener(new AnonymousClass2(holder, secondaryCard));
                setTextForAcknowledgementCard(holder, secondaryCard, cardRules.getOpenAcknowledgedData());
            }
        }
        holder.actionAcknowledgement.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AirCardDelegate.this.listener.onCardActionYes(secondaryCard.getCardType(), holder.actionAcknowledgement.getText().toString(), holder.titleAcknowledgement.getText().toString());
            }
        });
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ ViewHolder val$holder;
        final /* synthetic */ GenericSecondaryCard val$secondaryCard;

        AnonymousClass2(final ViewHolder val$holder, final GenericSecondaryCard val$secondaryCard) {
            this.val$holder = val$holder;
            this.val$secondaryCard = val$secondaryCard;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AirCardDelegate.this.listener != null) {
                AirCardDelegate.this.listener.onCardAcknowledged(17, this.val$holder.secondaryButton.getText().toString());
            }
            this.val$holder.secondaryButton.setEnabled(false);
            CardUtils.insertSelectedCard(AirCardDelegate.this.context, AirCardDelegate.this.model.getConfirmationNo(), this.val$secondaryCard.getCardType());
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.val$holder.openCardLayout, "alpha", 0.0f);
            objectAnimatorOfFloat.setDuration(350L);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate.2.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    AnonymousClass2.this.val$holder.acknowledgementLottie = new LoadLottieAnimationView(AirCardDelegate.this.context);
                    AnonymousClass2.this.val$holder.airCard.addView(AnonymousClass2.this.val$holder.acknowledgementLottie);
                    AnonymousClass2.this.val$holder.acknowledgementLottie.playLottie("Acknowledgement_Android.json", true);
                    AnonymousClass2.this.val$holder.acknowledgementLottie.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate.2.1.1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animation2) {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            AirCardDelegate.this.showAcknowledgedState(anonymousClass2.val$holder, anonymousClass2.val$secondaryCard);
                            AnonymousClass2.this.val$holder.airCard.clearAnimation();
                            AnonymousClass2.this.val$holder.isLottieEnded = false;
                        }
                    });
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAcknowledgedState(final ViewHolder holder, GenericSecondaryCard secondaryCard) {
        holder.acknowledgement.setAlpha(0.5f);
        Integer numValueOf = (Integer) holder.acknowledgement.getTag();
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(Constants.DEFAULT_CARD_HEIGHT);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(holder.airCard.getHeight(), numValueOf.intValue() + (((FrameLayout.LayoutParams) holder.acknowledgement.getLayoutParams()).topMargin * 2));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                holder.airCard.getLayoutParams().height = ((Integer) animation.getAnimatedValue()).intValue();
                holder.airCard.requestLayout();
            }
        });
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(holder.acknowledgement, "alpha", 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat);
        animatorSet.setDuration(350L);
        animatorSet.start();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                holder.titleAcknowledgement.post(new Runnable() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        holder.titleAcknowledgement.sendAccessibilityEvent(8);
                    }
                });
            }
        });
        secondaryCard.isAcknowledge = true;
    }

    private void setTextForAcknowledgementCard(final ViewHolder holder, GenericSecondaryCard airCard, int[] acknowledgedStrings) {
        holder.acknowledgement.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate.6
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                holder.acknowledgement.setTag(Integer.valueOf(holder.acknowledgement.getHeight()));
                holder.acknowledgement.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        String str = ": " + this.context.getString(acknowledgedStrings[0]);
        holder.titleAcknowledgement.setText(Html.fromHtml("<a><font color=\"#253B56\">" + ((RecyclerView.ViewHolder) holder).itemView.getContext().getString(airCard.getTitle()) + "</font><font color=\"#253B56\"><b>" + str + "</b></font><a>"));
        holder.actionAcknowledgement.setText(acknowledgedStrings[1]);
        holder.acknowledgement.setAlpha(airCard.isAcknowledge ? 1.0f : 0.0f);
        holder.acknowledgement.setVisibility(0);
        holder.actionAcknowledgement.setContentDescription(String.format("%s %s", this.context.getString(acknowledgedStrings[1]), this.context.getString(R.string.btn_double_tap_to_activate)));
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private RelativeLayout acknowledgement;
        private LoadLottieAnimationView acknowledgementLottie;
        private TextView actionAcknowledgement;
        private CardView airCard;
        private TextView description;
        private boolean isLottieEnded;
        private ConstraintLayout openCardLayout;
        private Button primaryButton;
        private Button secondaryButton;
        private TextView title;
        private TextView titleAcknowledgement;

        public ViewHolder(View itemView) {
            super(itemView);
            this.isLottieEnded = true;
            this.title = (TextView) itemView.findViewById(R.id.tv_title);
            this.description = (TextView) itemView.findViewById(R.id.tv_desc);
            this.secondaryButton = (Button) itemView.findViewById(R.id.btn_secondary);
            this.primaryButton = (Button) itemView.findViewById(R.id.btn_primary);
            this.openCardLayout = itemView.findViewById(R.id.content_view);
            this.acknowledgement = (RelativeLayout) itemView.findViewById(R.id.secondary_card_acknowledged);
            this.titleAcknowledgement = (TextView) itemView.findViewById(R.id.title_acknowledgement);
            this.actionAcknowledgement = (TextView) itemView.findViewById(R.id.action_text_secondary);
            this.airCard = itemView.findViewById(R.id.card_view);
        }

        public void resumeAnimation() {
            LoadLottieAnimationView loadLottieAnimationView = this.acknowledgementLottie;
            if (loadLottieAnimationView == null || loadLottieAnimationView.isAnimating() || !this.isLottieEnded) {
                return;
            }
            this.acknowledgementLottie.resumeAnimation();
        }
    }
}
