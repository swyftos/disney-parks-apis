package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleNumberOfDaysItem;
import com.disney.wdpro.ticketcommerce.util.DescriptionUtil;
import com.disney.wdpro.ticketcommerce.util.animations.AnimationUtils;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class NumberOfDaysTitleDelegateAdapter implements com.disney.wdpro.commons.adapter.c<NumberOfDaysTitleViewHolder, HeaderTitleNumberOfDaysItem>, com.disney.wdpro.commons.adapter.a<NumberOfDaysTitleViewHolder, HeaderTitleNumberOfDaysItem> {
    private static final long FADE_IN_DURATION = 500;
    private static final float FROM_ALPHA = 0.0f;
    private static final float TO_ALPHA = 1.0f;
    private DescriptionSpannableListener accessibilityClickableSpanListener;
    private DescriptionSpannableListener clickableSpanListener;
    private String headerTitle;
    private NumberOfDaysDescriptionListener numberOfDaysDescriptionListener;

    public interface NumberOfDaysDescriptionListener {
        void onClickNumberOfDaysDescription(GeneralDynamicDescription generalDynamicDescription);

        void onSelectNumberOfDaysAnimationEnd(int i);
    }

    public static class NumberOfDaysTitleViewHolder extends RecyclerView.g0 {
        private TextView description;
        private TextView title;

        NumberOfDaysTitleViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_number_of_days_title_and_description, viewGroup, false));
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_title);
            this.description = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_description);
        }
    }

    public NumberOfDaysTitleDelegateAdapter(NumberOfDaysDescriptionListener numberOfDaysDescriptionListener, String str) {
        this.numberOfDaysDescriptionListener = numberOfDaysDescriptionListener;
        this.headerTitle = str;
    }

    private void addAnimation(final NumberOfDaysTitleViewHolder numberOfDaysTitleViewHolder) {
        Animation fadeInAnimation = AnimationUtils.getFadeInAnimation(FROM_ALPHA, 1.0f, FADE_IN_DURATION);
        fadeInAnimation.setAnimationListener(new com.disney.wdpro.support.anim.a() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysTitleDelegateAdapter.3
            public void onAnimationEnd(Animation animation) {
                super.onAnimationEnd(animation);
                int adapterPosition = numberOfDaysTitleViewHolder.getAdapterPosition();
                if (NumberOfDaysTitleDelegateAdapter.this.numberOfDaysDescriptionListener == null || adapterPosition == -1) {
                    return;
                }
                NumberOfDaysTitleDelegateAdapter.this.numberOfDaysDescriptionListener.onSelectNumberOfDaysAnimationEnd(adapterPosition);
            }
        });
        numberOfDaysTitleViewHolder.title.setAnimation(fadeInAnimation);
        numberOfDaysTitleViewHolder.description.setAnimation(fadeInAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupAccessibilityDescription$0(View view) {
        this.numberOfDaysDescriptionListener.onClickNumberOfDaysDescription(this.clickableSpanListener.getGeneralDynamicDescription());
    }

    private void setupAccessibilityDescription(NumberOfDaysTitleViewHolder numberOfDaysTitleViewHolder, HeaderTitleNumberOfDaysItem headerTitleNumberOfDaysItem) {
        Context context = ((RecyclerView.g0) numberOfDaysTitleViewHolder).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.l(DescriptionUtil.createSpannableString(headerTitleNumberOfDaysItem.getNumOfDaysDescription(), this.clickableSpanListener));
        dVar.m(context.getString(R.string.ticket_configure_spannable_link_accessibility));
        numberOfDaysTitleViewHolder.description.setContentDescription(dVar.toString());
        if (!com.disney.wdpro.support.util.b.u(context).x() || headerTitleNumberOfDaysItem.getNumOfDaysDescription().getEndLinkPosition() <= 0) {
            return;
        }
        numberOfDaysTitleViewHolder.description.setClickable(true);
        numberOfDaysTitleViewHolder.description.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setupAccessibilityDescription$0(view);
            }
        });
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(NumberOfDaysTitleViewHolder numberOfDaysTitleViewHolder, HeaderTitleNumberOfDaysItem headerTitleNumberOfDaysItem) {
        if (headerTitleNumberOfDaysItem.getNumOfDaysDescription() == null || y.b(headerTitleNumberOfDaysItem.getNumOfDaysDescription().getDescription())) {
            return;
        }
        setupAccessibilityDescription(numberOfDaysTitleViewHolder, headerTitleNumberOfDaysItem);
    }

    public NumberOfDaysTitleViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        this.clickableSpanListener = new DescriptionSpannableListener(viewGroup.getContext()) { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysTitleDelegateAdapter.1
            @Override // com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener
            protected void onClickDescriptionLink() {
                NumberOfDaysTitleDelegateAdapter.this.numberOfDaysDescriptionListener.onClickNumberOfDaysDescription(NumberOfDaysTitleDelegateAdapter.this.clickableSpanListener.getGeneralDynamicDescription());
            }
        };
        this.accessibilityClickableSpanListener = new DescriptionSpannableListener(viewGroup.getContext()) { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysTitleDelegateAdapter.2
            @Override // com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener
            protected void onClickDescriptionLink() {
            }
        };
        return new NumberOfDaysTitleViewHolder(viewGroup);
    }

    public void onBindViewHolder(NumberOfDaysTitleViewHolder numberOfDaysTitleViewHolder, HeaderTitleNumberOfDaysItem headerTitleNumberOfDaysItem) {
        com.disney.wdpro.support.util.b bVarU = com.disney.wdpro.support.util.b.u(((RecyclerView.g0) numberOfDaysTitleViewHolder).itemView.getContext());
        boolean z = (headerTitleNumberOfDaysItem.getNumOfDaysDescription() == null || y.b(headerTitleNumberOfDaysItem.getNumOfDaysDescription().getDescription())) ? false : true;
        numberOfDaysTitleViewHolder.description.setVisibility(z ? 0 : 8);
        numberOfDaysTitleViewHolder.title.setText(this.headerTitle);
        if (z) {
            numberOfDaysTitleViewHolder.description.setText(DescriptionUtil.createSpannableString(headerTitleNumberOfDaysItem.getNumOfDaysDescription(), bVarU.x() ? this.accessibilityClickableSpanListener : this.clickableSpanListener));
            numberOfDaysTitleViewHolder.description.setText(DescriptionUtil.createSpannableString(headerTitleNumberOfDaysItem.getNumOfDaysDescription(), this.clickableSpanListener));
            numberOfDaysTitleViewHolder.description.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (headerTitleNumberOfDaysItem.isAnimationShown()) {
            return;
        }
        addAnimation(numberOfDaysTitleViewHolder);
    }
}
