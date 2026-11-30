package com.go.disney.disneycruise.athome.adapter.delegate;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Html;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.listeners.SecondaryCardListener;
import com.go.disney.disneycruise.athome.data.secondarycard.CardRules;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.model.secondarycard.GenericSecondaryCard;
import com.go.disney.disneycruise.athome.utils.CardUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.views.LoadLottieAnimationView;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SecondaryCardDelegate implements Delegate<ViewHolder, GenericSecondaryCard> {
    private Context context;
    private CustomCardData model;
    private SecondaryCardListener secondaryCardListener;

    public SecondaryCardDelegate(CustomCardData secondaryCardModel, SecondaryCardListener secondaryCardListener) {
        this.model = secondaryCardModel;
        this.secondaryCardListener = secondaryCardListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.secondary_card_row, parent, false);
        this.context = parent.getContext();
        return new ViewHolder(viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(final ViewHolder holder, final GenericSecondaryCard secondaryCard) {
        CardRules cardRules = secondaryCard.getCardRules();
        String string = holder.itemView.getContext().getString(cardRules.getTitleStatus());
        int[] actionStrings = cardRules.getActionStrings();
        if (cardRules.getTitleStatus() != CardRules.NIL) {
            string = ": " + string;
        }
        int i = 0;
        if (cardRules.isClosed() && !cardRules.isSpecialRequestOrService()) {
            holder.openCardLayout.setVisibility(8);
            holder.acknowledgement.setVisibility(0);
            holder.acknowledgement.setAlpha(1.0f);
            int[] iArr = {secondaryCard.getCardRules().getCoveredGuestCount(), secondaryCard.getCardRules().getTotalGuestCount()};
            if (actionStrings != null && actionStrings.length > 0) {
                i = actionStrings[0];
            }
            setOpenAcknowledgementState(cardRules.getTitleStatus(), cardRules.getDescription(), i, iArr, holder, secondaryCard.getTitle());
        } else if (cardRules.isClosed() && cardRules.isSpecialRequestOrService()) {
            holder.openCardLayout.setVisibility(8);
            holder.acknowledgement.setVisibility(0);
            holder.acknowledgement.setAlpha(1.0f);
            setOpenAcknowledgementStateFromService(cardRules, holder);
        } else if (cardRules.isSpecialRequestOrService()) {
            final List<AssemblyButtonModel> actions = cardRules.getActions();
            holder.title.setText(cardRules.getTitle());
            holder.description.setText(cardRules.getDescriptionAsString());
            holder.buttonLayout.setVisibility(actions.size() > 0 ? 0 : 8);
            if (actions.size() > 0) {
                if (actions.size() == 2) {
                    holder.primaryButton.setVisibility(0);
                    holder.primaryButton.setText(actions.get(0).getLabel());
                    holder.secondaryButton.setText(actions.get(1).getLabel());
                } else {
                    holder.primaryButton.setVisibility(8);
                    holder.secondaryButton.setText(actions.get(0).getLabel());
                }
            }
            holder.secondaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (actions.size() == 1) {
                        SecondaryCardDelegate.this.secondaryCardListener.onCardActionYes(secondaryCard.getCardType(), holder.primaryButton.getText().toString(), holder.title.getText().toString());
                        return;
                    }
                    CardUtils.insertSelectedCard(SecondaryCardDelegate.this.context, SecondaryCardDelegate.this.model.getConfirmationNo(), secondaryCard.getCardType());
                    SecondaryCardDelegate secondaryCardDelegate = SecondaryCardDelegate.this;
                    ViewHolder viewHolder = holder;
                    secondaryCardDelegate.negativeButtonClickListener(viewHolder, secondaryCard, viewHolder.secondaryButton.getText().toString());
                }
            });
            setAcknowledgedCardOnAnimEnd(holder, secondaryCard);
            holder.primaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (SecondaryCardDelegate.this.secondaryCardListener != null) {
                        SecondaryCardDelegate.this.secondaryCardListener.onCardActionYes(secondaryCard.getCardType(), holder.primaryButton.getText().toString(), holder.title.getText().toString());
                    }
                }
            });
        } else {
            holder.title.setText(String.format("%s%s", holder.itemView.getContext().getString(secondaryCard.getTitle()), string));
            holder.description.setText(cardRules.getDescription());
            holder.buttonLayout.setVisibility(actionStrings.length > 0 ? 0 : 8);
            if (actionStrings.length > 0) {
                if (actionStrings.length == 2) {
                    holder.primaryButton.setText(actionStrings[0]);
                    holder.secondaryButton.setText(actionStrings[1]);
                    holder.primaryButton.setVisibility(0);
                } else {
                    holder.primaryButton.setVisibility(8);
                    holder.secondaryButton.setText(actionStrings[0]);
                }
            }
            holder.secondaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    holder.secondaryButton.setEnabled(false);
                    holder.primaryButton.setEnabled(false);
                    CardUtils.insertSelectedCard(SecondaryCardDelegate.this.context, SecondaryCardDelegate.this.model.getConfirmationNo(), secondaryCard.getCardType());
                    SecondaryCardDelegate secondaryCardDelegate = SecondaryCardDelegate.this;
                    ViewHolder viewHolder = holder;
                    secondaryCardDelegate.negativeButtonClickListener(viewHolder, secondaryCard, viewHolder.secondaryButton.getText().toString());
                }
            });
            setAcknowledgedCardOnAnimEnd(holder, secondaryCard);
            holder.primaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (SecondaryCardDelegate.this.secondaryCardListener != null) {
                        SecondaryCardDelegate.this.secondaryCardListener.onCardActionYes(secondaryCard.getCardType(), holder.primaryButton.getText().toString(), holder.title.getText().toString());
                    }
                }
            });
        }
        holder.actionAcknowledgement.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SecondaryCardDelegate.this.secondaryCardListener != null) {
                    SecondaryCardDelegate.this.secondaryCardListener.onCardActionYes(secondaryCard.getCardType(), holder.actionAcknowledgement.getText().toString(), holder.titleAcknowledgement.getText().toString());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAcknowledgedAnimation(final ViewHolder holder, GenericSecondaryCard card) {
        holder.acknowledgement.setAlpha(0.5f);
        Integer numValueOf = (Integer) holder.acknowledgement.getTag();
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(Constants.DEFAULT_CARD_HEIGHT);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(holder.secondaryCard.getHeight(), numValueOf.intValue() + (((FrameLayout.LayoutParams) holder.acknowledgement.getLayoutParams()).topMargin * 2));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                holder.secondaryCard.getLayoutParams().height = ((Integer) animation.getAnimatedValue()).intValue();
                holder.secondaryCard.requestLayout();
            }
        });
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(holder.acknowledgement, (Property<RelativeLayout, Float>) View.ALPHA, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat);
        animatorSet.setDuration(350L);
        animatorSet.start();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                holder.titleAcknowledgement.post(new Runnable() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        holder.titleAcknowledgement.sendAccessibilityEvent(8);
                    }
                });
            }
        });
        card.isAcknowledge = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void negativeButtonClickListener(final ViewHolder holder, final GenericSecondaryCard secondaryCard, String actionText) {
        SecondaryCardListener secondaryCardListener = this.secondaryCardListener;
        if (secondaryCardListener != null) {
            secondaryCardListener.onCardAcknowledged(secondaryCard.getCardType(), actionText);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(holder.openCardLayout, (Property<ConstraintLayout, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                holder.acknowledgementLottie = new LoadLottieAnimationView(SecondaryCardDelegate.this.context);
                holder.secondaryCard.addView(holder.acknowledgementLottie);
                holder.acknowledgementLottie.playLottie("Acknowledgement_Android.json", true);
                holder.acknowledgementLottie.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.8.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation2) {
                        AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                        SecondaryCardDelegate.this.showAcknowledgedAnimation(holder, secondaryCard);
                        holder.secondaryCard.clearAnimation();
                        holder.isLottieEnded = false;
                    }
                });
            }
        });
        objectAnimatorOfFloat.start();
    }

    private void setAcknowledgedCardOnAnimEnd(final ViewHolder holder, GenericSecondaryCard secondaryCard) {
        holder.acknowledgement.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate.9
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                holder.acknowledgement.setTag(Integer.valueOf(holder.acknowledgement.getHeight()));
                holder.acknowledgement.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        setAcknowledgeCard(holder, secondaryCard);
        holder.acknowledgement.setAlpha(secondaryCard.isAcknowledge ? 1.0f : 0.0f);
        holder.acknowledgement.setVisibility(0);
    }

    private void setAcknowledgeCard(ViewHolder holder, GenericSecondaryCard secondaryCard) {
        int[] openAcknowledgedData = secondaryCard.getCardRules().getOpenAcknowledgedData();
        int[] iArr = {secondaryCard.getCardRules().getCoveredGuestCount(), secondaryCard.getCardRules().getTotalGuestCount()};
        CardRules cardRules = secondaryCard.getCardRules();
        if (secondaryCard.getCardRules().isSpecialRequestOrService()) {
            setOpenAcknowledgementStateFromService(cardRules, holder);
        } else {
            setOpenAcknowledgementState(openAcknowledgedData[0], openAcknowledgedData[1], openAcknowledgedData[2], iArr, holder, secondaryCard.getTitle());
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private RelativeLayout acknowledgement;
        private LoadLottieAnimationView acknowledgementLottie;
        private TextView actionAcknowledgement;
        private LinearLayout buttonLayout;
        private TextView descAcknowledgement;
        private TextView description;
        private boolean isLottieEnded;
        private ConstraintLayout openCardLayout;
        private Button primaryButton;
        private Button secondaryButton;
        private CardView secondaryCard;
        private TextView title;
        private TextView titleAcknowledgement;

        public ViewHolder(View view) {
            super(view);
            this.isLottieEnded = true;
            this.title = (TextView) this.itemView.findViewById(R.id.tv_title);
            this.description = (TextView) this.itemView.findViewById(R.id.tv_desc);
            this.secondaryButton = (Button) this.itemView.findViewById(R.id.btn_secondary);
            this.primaryButton = (Button) this.itemView.findViewById(R.id.btn_primary);
            this.secondaryCard = (CardView) this.itemView.findViewById(R.id.card_view);
            this.openCardLayout = (ConstraintLayout) this.itemView.findViewById(R.id.content_view);
            this.acknowledgement = (RelativeLayout) this.itemView.findViewById(R.id.secondary_card_acknowledged);
            this.titleAcknowledgement = (TextView) this.itemView.findViewById(R.id.title_acknowledgement);
            this.actionAcknowledgement = (TextView) this.itemView.findViewById(R.id.action_text_secondary);
            this.descAcknowledgement = (TextView) this.itemView.findViewById(R.id.tv_ack_desc);
            this.buttonLayout = (LinearLayout) this.itemView.findViewById(R.id.button_layout);
        }

        public void resumeAnimation() {
            LoadLottieAnimationView loadLottieAnimationView = this.acknowledgementLottie;
            if (loadLottieAnimationView == null || (!(!loadLottieAnimationView.isAnimating()) || !this.isLottieEnded)) {
                return;
            }
            this.acknowledgementLottie.resumeAnimation();
        }
    }

    private void setOpenAcknowledgementState(int cardStatus, int description, int actionString, int[] headCountData, ViewHolder holder, int cardTitle) {
        String str;
        int i = CardRules.NIL;
        if (description != i) {
            String string = holder.itemView.getContext().getString(description, Integer.valueOf(headCountData[0]), Integer.valueOf(headCountData[1]));
            holder.descAcknowledgement.setVisibility(0);
            holder.descAcknowledgement.setText(string);
        } else {
            holder.descAcknowledgement.setVisibility(8);
        }
        if (cardTitle == R.string.vacation_protection_plan) {
            cardTitle = R.string.vpp_title;
        }
        if (cardStatus != i) {
            str = ": " + holder.itemView.getContext().getString(cardStatus);
        } else {
            str = "";
        }
        holder.titleAcknowledgement.setText(Html.fromHtml("<a><font color=\"#253B56\">" + holder.itemView.getContext().getString(cardTitle) + "</font><font color=\"#253B56\"><b>" + str + "</b></font><a>"));
        if (actionString > 0) {
            holder.actionAcknowledgement.setText(actionString);
            holder.actionAcknowledgement.setContentDescription(String.format("%s %s", this.context.getString(actionString), this.context.getString(R.string.btn_double_tap_to_activate)));
        }
    }

    private void setOpenAcknowledgementStateFromService(CardRules cardRules, ViewHolder holder) {
        String str;
        String str2;
        String titleAcknowledge = cardRules.getTitleAcknowledge();
        String[] strArrSplit = titleAcknowledge.split(": ");
        if (strArrSplit.length == 2) {
            str2 = strArrSplit[1];
            str = strArrSplit[0];
        } else {
            str = titleAcknowledge;
            str2 = "";
        }
        String label = cardRules.getActions().size() > 0 ? cardRules.getActions().get(0).getLabel() : "";
        holder.descAcknowledgement.setVisibility(8);
        holder.titleAcknowledgement.setText(Html.fromHtml("<a><font color=\"#253B56\">" + str + "</font><font color=\"#253B56\"><b>: " + str2 + "</b></font><a>"));
        if (label.isEmpty()) {
            return;
        }
        holder.actionAcknowledgement.setText(label);
        holder.actionAcknowledgement.setContentDescription(String.format("%s %s", label, this.context.getString(R.string.btn_double_tap_to_activate)));
    }
}
