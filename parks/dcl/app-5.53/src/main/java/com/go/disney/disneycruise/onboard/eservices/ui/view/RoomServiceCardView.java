package com.go.disney.disneycruise.onboard.eservices.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.onboard.eservices.R;
import com.go.disney.disneycruise.onboard.eservices.ui.vo.RoomServiceCardItem;
import com.go.disney.disneycruise.widget.IconRightLink;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceCardView extends CardView implements View.OnClickListener {
    private final Button callToAction;
    private final ConstraintLayout containerClickeable;
    private OnInteractionListener listener;
    private final LottieAnimationView lottieAnimation;
    private final IconRightLink orderHistoryAction;
    private final TextView text;

    public interface OnInteractionListener {
        void onOrderHistoryClicked();

        void onRoomServiceCardClicked();
    }

    public RoomServiceCardView(Context context) {
        this(context, null);
    }

    public RoomServiceCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoomServiceCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R.layout.view_room_service_card, this);
        this.lottieAnimation = findViewById(R.id.lottie_animation_cove_cafe_card);
        this.text = (TextView) findViewById(R.id.text);
        Button button = (Button) findViewById(R.id.call_to_action);
        this.callToAction = button;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.containerClickeable);
        this.containerClickeable = constraintLayoutFindViewById;
        IconRightLink iconRightLink = (IconRightLink) findViewById(R.id.ordenHistory);
        this.orderHistoryAction = iconRightLink;
        button.setOnClickListener(this);
        constraintLayoutFindViewById.setOnClickListener(this);
        iconRightLink.setOnClickListener(this);
        setElevation(0.0f);
        setRadius(getResources().getDimension(R$dimen.card_corner_radius));
        setPreventCornerOverlap(false);
    }

    public LottieAnimationView getLottieView() {
        return this.lottieAnimation;
    }

    public void setRoomServiceCardItem(RoomServiceCardItem roomServiceCardItem) {
        this.text.setText(roomServiceCardItem.getText());
        this.callToAction.setText(roomServiceCardItem.getCallToAction());
    }

    public void startCoveCafeCardAnimation() {
        this.lottieAnimation.playAnimation();
    }

    public void setOnInteractionListener(OnInteractionListener onInteractionListener) {
        this.listener = onInteractionListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.listener != null) {
            if (view.getId() == R.id.call_to_action || view.getId() == R.id.containerClickeable) {
                this.listener.onRoomServiceCardClicked();
            } else if (view.getId() == R.id.ordenHistory) {
                this.listener.onOrderHistoryClicked();
            }
        }
    }
}
