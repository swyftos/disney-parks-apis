package com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.secondarycard.CardRules;
import com.go.disney.disneycruise.athome.model.secondarycard.DashboardSecondaryCard;
import com.go.disney.disneycruise.athome.model.secondarycard.GenericSecondaryCard;
import com.go.disney.disneycruise.athome.model.secondarycard.GetStartedCard;
import com.go.disney.disneycruise.athome.model.secondarycard.SecondaryAirCard;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.TextItemModel;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.squareup.picasso.Picasso;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CardFactory {

    public interface CardActionListener {
        String getCardPositionContent();

        void onPrimaryButtonAction(String confirmationNo, int cardType, String actionText);

        void onSecondaryButtonAction(String confirmationNo, int cardType, boolean showLottie, String actionText);
    }

    private CardFactory() {
    }

    private static View getSecondaryCardView(View view, final Card card, final CardActionListener listener) {
        View viewFindViewById;
        final CardRules cardRules = card.getCardRules();
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_desc);
        TextView textView3 = (TextView) view.findViewById(R.id.txt_card_position);
        boolean z = card instanceof SecondaryAirCard;
        if (z) {
            viewFindViewById = view.findViewById(R.id.txt_action);
        } else {
            viewFindViewById = view.findViewById(R.id.btn_primary);
        }
        final Button button = (Button) view.findViewById(R.id.btn_secondary);
        String string = view.getContext().getString(cardRules.getTitleStatus());
        int[] actionStrings = cardRules.getActionStrings();
        if (cardRules.getTitleStatus() != CardRules.NIL) {
            string = ": " + string;
        }
        if (cardRules.isSpecialRequestOrService()) {
            textView2.setText(cardRules.getDescriptionAsString());
            textView.setText(cardRules.getTitle());
            setActionStringsSpecialRequest((TextView) viewFindViewById, button, cardRules.getActions());
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CardFactory.m228$r8$lambda$jnfEkBkXnhVEa3WOwrTgZMPd5I(cardRules, listener, card, button, view2);
                }
            });
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CardFactory.CardActionListener cardActionListener = listener;
                    Card card2 = card;
                    cardActionListener.onPrimaryButtonAction(card2.getCardRules().getConfirmationNo(), card2.getCardType(), ((TextView) view2).getText().toString());
                }
            });
        } else {
            textView2.setText(cardRules.getDescription());
            textView.setText(String.format("%s%s", view.getContext().getString(card.getTitle()), string));
            setActionStrings((TextView) viewFindViewById, button, actionStrings);
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CardFactory.CardActionListener cardActionListener = listener;
                    Card card2 = card;
                    cardActionListener.onPrimaryButtonAction(card2.getCardRules().getConfirmationNo(), card2.getCardType(), ((TextView) view2).getText().toString());
                }
            });
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CardFactory.$r8$lambda$8I6dAGOyrZEftZk57wqjwUK4TLc(listener, cardRules, card, button, view2);
                }
            });
        }
        textView3.setText(listener.getCardPositionContent());
        if (!z) {
            view.findViewById(R.id.button_layout).setVisibility(actionStrings.length > 0 ? 0 : 8);
        }
        return view;
    }

    /* JADX INFO: renamed from: $r8$lambda$jnfEkBkXnhVEa-3WOwrTgZMPd5I, reason: not valid java name */
    public static /* synthetic */ void m228$r8$lambda$jnfEkBkXnhVEa3WOwrTgZMPd5I(CardRules cardRules, CardActionListener cardActionListener, Card card, Button button, View view) {
        if (cardRules.getActions().size() == 1) {
            cardActionListener.onPrimaryButtonAction(card.getCardRules().getConfirmationNo(), card.getCardType(), button.getText().toString());
        } else {
            cardActionListener.onSecondaryButtonAction(cardRules.getConfirmationNo(), card.getCardType(), true, button.getText().toString());
        }
    }

    public static /* synthetic */ void $r8$lambda$8I6dAGOyrZEftZk57wqjwUK4TLc(CardActionListener cardActionListener, CardRules cardRules, Card card, Button button, View view) {
        view.setEnabled(false);
        cardActionListener.onSecondaryButtonAction(cardRules.getConfirmationNo(), card.getCardType(), true, button.getText().toString());
    }

    private static void setActionStrings(TextView primaryAction, Button secondaryAction, int[] actionStrings) {
        if (actionStrings.length > 0) {
            if (actionStrings.length == 2) {
                primaryAction.setText(actionStrings[0]);
                secondaryAction.setText(actionStrings[1]);
            } else {
                primaryAction.setVisibility(8);
                secondaryAction.setText(actionStrings[0]);
            }
        }
    }

    private static void setActionStringsSpecialRequest(TextView primaryAction, Button secondaryAction, List<AssemblyButtonModel> actionStrings) {
        if (actionStrings.size() > 0) {
            if (actionStrings.size() == 2) {
                primaryAction.setText(actionStrings.get(0).getLabel());
                secondaryAction.setText(actionStrings.get(1).getLabel());
            } else {
                primaryAction.setVisibility(8);
                secondaryAction.setText(actionStrings.get(0).getLabel());
            }
        }
    }

    private static View getGetStartedCardView(View view, final Card e, final CardActionListener listener) {
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_desc);
        ImageView imageView = (ImageView) view.findViewById(R.id.image_view);
        final Button button = (Button) view.findViewById(R.id.btn_primary);
        final GetStartedCard getStartedCard = (GetStartedCard) e;
        textView.setText(getStartedCard.getTitle());
        textView2.setText(getStartedCard.getDescription());
        button.setText(getStartedCard.getPrimaryActionText());
        Picasso.get().load(R.drawable.ic_get_started).into(imageView);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                listener.onSecondaryButtonAction(getStartedCard.getCardRules().getConfirmationNo(), e.getCardType(), false, button.getText().toString());
            }
        });
        return view;
    }

    private static View getDashboardSecondaryCardView(View view, Card card, final CardActionListener listener) {
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_desc);
        TextView textView3 = (TextView) view.findViewById(R.id.txt_card_position);
        final Button button = (Button) view.findViewById(R.id.btn_primary);
        final Button button2 = (Button) view.findViewById(R.id.btn_secondary);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.button_layout);
        final DashboardSecondaryCard dashboardSecondaryCard = (DashboardSecondaryCard) card;
        final CardRules cardRules = dashboardSecondaryCard.getCardRules();
        if (cardRules.getDashboardCardDetails() != null) {
            textView.setText(cardRules.getDashboardCardDetails().getContent().getTitle());
            textView.setContentDescription(cardRules.getDashboardCardDetails().getContentAccessibility().getTitle());
            if (dashboardSecondaryCard.getCardRules().getDashboardCardDetails().getContent().getDescriptions() != null && dashboardSecondaryCard.getCardRules().getDashboardCardDetails().getContentAccessibility().getDescriptions() != null) {
                textView2.setText((CharSequence) dashboardSecondaryCard.getCardRules().getDashboardCardDetails().getContent().getDescriptions().stream().map(new Function() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory$$ExternalSyntheticLambda0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((TextItemModel) obj).getText();
                    }
                }).collect(Collectors.joining("\n".concat("\n"))));
                textView2.setContentDescription((CharSequence) cardRules.getDashboardCardDetails().getContentAccessibility().getDescriptions().stream().map(new Function() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory$$ExternalSyntheticLambda0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((TextItemModel) obj).getText();
                    }
                }).collect(Collectors.joining("\n".concat("\n"))));
            }
            Map<String, AssemblyButtonModel> buttons = cardRules.getDashboardCardDetails().getButtons();
            if (buttons != null && !buttons.isEmpty()) {
                if (buttons.containsKey("keep")) {
                    button2.setText(buttons.get("keep").getLabel());
                } else if (buttons.containsKey("next")) {
                    button2.setText(buttons.get("next").getLabel());
                } else if (buttons.containsKey("notNow")) {
                    button2.setText(buttons.get("notNow").getLabel());
                }
                button2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        CardFactory.$r8$lambda$naag4OcdGmB14fOyMeMvwLBaWgc(listener, cardRules, dashboardSecondaryCard, button2, view2);
                    }
                });
                if (buttons.containsKey("change") && cardRules.isDineModifiable()) {
                    button.setText(buttons.get("change").getLabel());
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            listener.onPrimaryButtonAction(cardRules.getConfirmationNo(), dashboardSecondaryCard.getCardType(), button.getText().toString());
                        }
                    });
                } else if (buttons.containsKey(ProductAction.ACTION_ADD)) {
                    button.setText(buttons.get(ProductAction.ACTION_ADD).getLabel());
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory$$ExternalSyntheticLambda3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            listener.onPrimaryButtonAction(cardRules.getConfirmationNo(), dashboardSecondaryCard.getCardType(), button.getText().toString());
                        }
                    });
                } else {
                    button.setVisibility(8);
                }
            } else {
                linearLayout.setVisibility(8);
            }
        } else {
            textView.setText(cardRules.getTitleStatus());
            textView2.setText(view.getContext().getString(cardRules.getDescription()));
        }
        textView3.setText(listener.getCardPositionContent());
        return view;
    }

    public static /* synthetic */ void $r8$lambda$naag4OcdGmB14fOyMeMvwLBaWgc(CardActionListener cardActionListener, CardRules cardRules, DashboardSecondaryCard dashboardSecondaryCard, Button button, View view) {
        view.setEnabled(false);
        cardActionListener.onSecondaryButtonAction(cardRules.getConfirmationNo(), dashboardSecondaryCard.getCardType(), true, button.getText().toString());
    }

    static View createView(View view, Card card, CardActionListener listener) {
        if (card instanceof GetStartedCard) {
            return getGetStartedCardView(view, card, listener);
        }
        if (card instanceof DashboardSecondaryCard) {
            return getDashboardSecondaryCardView(view, card, listener);
        }
        if ((card instanceof GenericSecondaryCard) || (card instanceof SecondaryAirCard)) {
            return getSecondaryCardView(view, card, listener);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Stacked card type %d, view design not implemented", Integer.valueOf(card.getCardType())));
    }
}
