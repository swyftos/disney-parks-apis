package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.RoundedButtonRM;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.MusterDrillCardModel;
import com.go.disney.disneycruise.common.model.MusterDrillCardViewState;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.util.IconUtils;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MusterDrillCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001EB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010?\u001a\u00020@2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010A\u001a\u00020\u0007H\u0002J\u000e\u0010B\u001a\u00020@2\u0006\u0010C\u001a\u00020DR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR(\u0010\u001f\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR(\u0010\"\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR$\u0010%\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010*\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010\u001bR(\u0010-\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00103\"\u0004\b8\u00105R(\u0010:\u001a\u0004\u0018\u0001092\b\u0010\u0015\u001a\u0004\u0018\u000109@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006F"}, d2 = {"Lcom/go/disney/disneycruise/common/view/MusterDrillCardView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "tvCardTitle", "Landroid/widget/TextView;", "tvCardStationCode", "tvCardStatus", "tvCardIconStatus", "btnCard", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "imgCard", "Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "layoutStatusContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "value", "", "cardTitle", "getCardTitle", "()Ljava/lang/String;", "setCardTitle", "(Ljava/lang/String;)V", "statusText", "getStatusText", "setStatusText", "assemblyStationCode", "getAssemblyStationCode", "setAssemblyStationCode", "statusIcon", "getStatusIcon", "setStatusIcon", "statusIconColor", "getStatusIconColor", "()I", "setStatusIconColor", "(I)V", "buttonText", "getButtonText", "setButtonText", "imagePath", "getImagePath", "setImagePath", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "setAction", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "buttonAction", "getButtonAction", "setButtonAction", "Lcom/go/disney/disneycruise/common/view/MusterDrillCardView$MusterDrillListener;", "musterDrillListener", "getMusterDrillListener", "()Lcom/go/disney/disneycruise/common/view/MusterDrillCardView$MusterDrillListener;", "setMusterDrillListener", "(Lcom/go/disney/disneycruise/common/view/MusterDrillCardView$MusterDrillListener;)V", "init", "", "defStyle", "render", "musterDrillCardViewState", "Lcom/go/disney/disneycruise/common/model/MusterDrillCardViewState;", "MusterDrillListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nMusterDrillCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterDrillCardView.kt\ncom/go/disney/disneycruise/common/view/MusterDrillCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
public final class MusterDrillCardView extends CardView {
    private ActionEvent action;
    private String assemblyStationCode;
    private final RoundedButton btnCard;
    private ActionEvent buttonAction;
    private String buttonText;
    private String cardTitle;
    private String imagePath;
    private final CommonLottieView imgCard;
    private final ConstraintLayout layoutStatusContainer;
    private MusterDrillListener musterDrillListener;
    private String statusIcon;
    private int statusIconColor;
    private String statusText;
    private final TextView tvCardIconStatus;
    private final TextView tvCardStationCode;
    private final TextView tvCardStatus;
    private final TextView tvCardTitle;

    /* JADX INFO: compiled from: MusterDrillCardView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/view/MusterDrillCardView$MusterDrillListener;", "", "onCardClicked", "", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "onRoundedButtonClicked", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface MusterDrillListener {
        void onCardClicked(ActionEvent action);

        void onRoundedButtonClicked(ActionEvent action);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MusterDrillCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MusterDrillCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MusterDrillCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(attributeSet, i);
        this.tvCardTitle = (TextView) findViewById(R$id.tvCardTitle);
        this.tvCardStationCode = (TextView) findViewById(R$id.tvCardStationCode);
        this.tvCardStatus = (TextView) findViewById(R$id.tvCardStatus);
        this.tvCardIconStatus = (TextView) findViewById(R$id.tvCardIconStatus);
        this.btnCard = (RoundedButton) findViewById(R$id.btnCard);
        this.imgCard = (CommonLottieView) findViewById(R$id.imgCard);
        this.layoutStatusContainer = findViewById(R$id.layoutStatusContainer);
    }

    public final String getCardTitle() {
        return this.cardTitle;
    }

    public final void setCardTitle(String str) {
        this.cardTitle = str;
        this.tvCardTitle.setText(str);
    }

    public final String getStatusText() {
        return this.statusText;
    }

    public final void setStatusText(String str) {
        this.statusText = str;
        this.tvCardStatus.setText(str);
    }

    public final String getAssemblyStationCode() {
        return this.assemblyStationCode;
    }

    public final void setAssemblyStationCode(String str) {
        this.assemblyStationCode = str;
        if (str == null || str.length() == 0) {
            this.tvCardStationCode.setVisibility(8);
        } else {
            this.tvCardStationCode.setVisibility(0);
            this.tvCardStationCode.setText(this.assemblyStationCode);
        }
    }

    public final String getStatusIcon() {
        return this.statusIcon;
    }

    public final void setStatusIcon(String str) {
        this.statusIcon = str;
        this.tvCardIconStatus.setText(Html.fromHtml(IconUtils.INSTANCE.hexToLong("0x" + this.statusIcon)));
    }

    public final int getStatusIconColor() {
        return this.statusIconColor;
    }

    public final void setStatusIconColor(int i) {
        this.statusIconColor = i;
        this.tvCardIconStatus.setTextColor(i);
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
        AppCompatButton appCompatButton = this.btnCard;
        if (appCompatButton != null) {
            appCompatButton.setText(str);
        }
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final void setImagePath(String str) {
        this.imagePath = str;
        this.imgCard.setImageUrl(str);
    }

    public final ActionEvent getAction() {
        return this.action;
    }

    public final void setAction(ActionEvent actionEvent) {
        this.action = actionEvent;
    }

    public final ActionEvent getButtonAction() {
        return this.buttonAction;
    }

    public final void setButtonAction(ActionEvent actionEvent) {
        this.buttonAction = actionEvent;
    }

    public final MusterDrillListener getMusterDrillListener() {
        return this.musterDrillListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setMusterDrillListener(MusterDrillListener musterDrillListener) {
        this.musterDrillListener = musterDrillListener;
        AppCompatButton appCompatButton = this.btnCard;
        if (appCompatButton != null) {
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.MusterDrillCardView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MusterDrillCardView._set_musterDrillListener_$lambda$0(this.f$0, view);
                }
            });
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.MusterDrillCardView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MusterDrillCardView._set_musterDrillListener_$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_musterDrillListener_$lambda$0(MusterDrillCardView musterDrillCardView, View view) {
        MusterDrillListener musterDrillListener = musterDrillCardView.musterDrillListener;
        if (musterDrillListener != null) {
            musterDrillListener.onRoundedButtonClicked(musterDrillCardView.buttonAction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_musterDrillListener_$lambda$1(MusterDrillCardView musterDrillCardView, View view) {
        MusterDrillListener musterDrillListener = musterDrillCardView.musterDrillListener;
        if (musterDrillListener != null) {
            musterDrillListener.onCardClicked(musterDrillCardView.action);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void init(AttributeSet attrs, int defStyle) {
        View.inflate(getContext(), R$layout.view_muster_drill_card, this);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.MusterDrillCardView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setCardTitle(typedArrayObtainStyledAttributes.getString(R$styleable.MusterDrillCardView_cardTitle));
        setStatusText(typedArrayObtainStyledAttributes.getString(R$styleable.MusterDrillCardView_statusText));
        setAssemblyStationCode(typedArrayObtainStyledAttributes.getString(R$styleable.MusterDrillCardView_assemblyStationCode));
        setStatusIcon(typedArrayObtainStyledAttributes.getString(R$styleable.MusterDrillCardView_statusIcon));
        setButtonText(typedArrayObtainStyledAttributes.getString(R$styleable.MusterDrillCardView_buttonText));
        setStatusIconColor(typedArrayObtainStyledAttributes.getColor(R$styleable.MusterDrillCardView_statusIconColor, 0));
        setImagePath(typedArrayObtainStyledAttributes.getString(R$styleable.MusterDrillCardView_imagePath));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void render(MusterDrillCardViewState musterDrillCardViewState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(musterDrillCardViewState, "musterDrillCardViewState");
        if (!(musterDrillCardViewState instanceof MusterDrillCardModel)) {
            throw new NoWhenBranchMatchedException();
        }
        MusterDrillCardModel musterDrillCardModel = (MusterDrillCardModel) musterDrillCardViewState;
        setCardTitle(musterDrillCardModel.getTitle());
        setStatusText(musterDrillCardModel.getStatusText());
        setAssemblyStationCode(musterDrillCardModel.getAssemblyStationCode());
        setStatusIcon(musterDrillCardModel.getStatusIcon());
        try {
            setStatusIconColor(Color.parseColor(((MusterDrillCardModel) musterDrillCardViewState).getStatusIconColor()));
        } catch (Exception e) {
            setStatusIconColor(-7829368);
            e.printStackTrace();
        }
        this.action = musterDrillCardModel.getAction();
        this.layoutStatusContainer.setContentDescription(musterDrillCardModel.getAccessibilityTitle() + ' ' + musterDrillCardModel.getAccessibilityStatusText());
        RoundedButtonRM roundedButton = musterDrillCardModel.getRoundedButton();
        if (roundedButton != null) {
            RoundedButtonViewState roundedButtonViewState = roundedButton.getRoundedButtonViewState();
            Intrinsics.checkNotNull(roundedButtonViewState, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.RoundedButtonModel");
            RoundedButtonModel roundedButtonModel = (RoundedButtonModel) roundedButtonViewState;
            Object actionData = roundedButtonModel.getActionData();
            if (actionData != null) {
                Intrinsics.checkNotNull(actionData, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
                this.buttonAction = (ActionEvent) actionData;
            }
            this.btnCard.render(roundedButtonModel);
        }
        RecyclerViewType media = musterDrillCardModel.getMedia();
        if (media != null) {
            this.imgCard.render(media);
        }
    }
}
