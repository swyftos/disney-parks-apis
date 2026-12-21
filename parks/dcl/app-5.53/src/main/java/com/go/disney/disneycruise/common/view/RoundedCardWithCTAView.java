package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.CommonImageViewRM;
import com.go.disney.disneycruise.common.adapter.RoundedButtonRM;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template203;
import com.go.disney.disneycruise.common.model.sdui.templates.Template451;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RoundedCardWithCTAView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001=B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u00107\u001a\u0002082\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u00109\u001a\u00020\u0007H\u0002J\u000e\u0010:\u001a\u0002082\u0006\u0010;\u001a\u00020<R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R(\u0010\u001c\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R(\u0010\u001f\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R(\u0010\"\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R\u001c\u0010.\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R(\u00102\u001a\u0004\u0018\u0001012\b\u0010\u0012\u001a\u0004\u0018\u000101@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006>"}, d2 = {"Lcom/go/disney/disneycruise/common/view/RoundedCardWithCTAView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "btnPrimary", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "btnSecondary", "imgCard", "Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "tvCardTitle", "Landroid/widget/TextView;", "tvCardSubtitle", "value", "", "cardTitle", "getCardTitle", "()Ljava/lang/String;", "setCardTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "primaryButtonText", "getPrimaryButtonText", "setPrimaryButtonText", "secondaryButtonText", "getSecondaryButtonText", "setSecondaryButtonText", OnBoardMetricsAnalyticsConstants.MEDIA_PATH, "getMediaPath", "setMediaPath", "cardAction", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getCardAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "setCardAction", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "secondaryCTAAction", "getSecondaryCTAAction", "setSecondaryCTAAction", "primaryCTAAction", "getPrimaryCTAAction", "setPrimaryCTAAction", "Lcom/go/disney/disneycruise/common/view/RoundedCardWithCTAView$RoundedCardWithCTAListener;", "roundedCardWithCTAListener", "getRoundedCardWithCTAListener", "()Lcom/go/disney/disneycruise/common/view/RoundedCardWithCTAView$RoundedCardWithCTAListener;", "setRoundedCardWithCTAListener", "(Lcom/go/disney/disneycruise/common/view/RoundedCardWithCTAView$RoundedCardWithCTAListener;)V", "init", "", "defStyle", "render", "item", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template451;", "RoundedCardWithCTAListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nRoundedCardWithCTAView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundedCardWithCTAView.kt\ncom/go/disney/disneycruise/common/view/RoundedCardWithCTAView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class RoundedCardWithCTAView extends CardView {
    private RoundedButton btnPrimary;
    private RoundedButton btnSecondary;
    private ActionEvent cardAction;
    private String cardTitle;
    private CommonLottieView imgCard;
    private String mediaPath;
    private String primaryButtonText;
    private ActionEvent primaryCTAAction;
    private RoundedCardWithCTAListener roundedCardWithCTAListener;
    private String secondaryButtonText;
    private ActionEvent secondaryCTAAction;
    private String subtitle;
    private TextView tvCardSubtitle;
    private TextView tvCardTitle;

    /* JADX INFO: compiled from: RoundedCardWithCTAView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/view/RoundedCardWithCTAView$RoundedCardWithCTAListener;", "", "onCardClicked", "", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "onSecondaryButtonClicked", "onPrimaryButtonClicked", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface RoundedCardWithCTAListener {
        void onCardClicked(ActionEvent action);

        void onPrimaryButtonClicked(ActionEvent action);

        void onSecondaryButtonClicked(ActionEvent action);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedCardWithCTAView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RoundedCardWithCTAView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedCardWithCTAView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(attributeSet, i);
    }

    public final String getCardTitle() {
        return this.cardTitle;
    }

    public final void setCardTitle(String str) {
        this.cardTitle = str;
        TextView textView = this.tvCardTitle;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
        TextView textView = this.tvCardSubtitle;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setPrimaryButtonText(String str) {
        int i;
        this.primaryButtonText = str;
        AppCompatButton appCompatButton = this.btnPrimary;
        if (appCompatButton != null) {
            if (str != null) {
                if (appCompatButton != null) {
                    appCompatButton.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            appCompatButton.setVisibility(i);
        }
    }

    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final void setSecondaryButtonText(String str) {
        this.secondaryButtonText = str;
        AppCompatButton appCompatButton = this.btnSecondary;
        if (appCompatButton != null) {
            appCompatButton.setText(str);
        }
    }

    public final String getMediaPath() {
        return this.mediaPath;
    }

    public final void setMediaPath(String str) {
        this.mediaPath = str;
        CommonLottieView commonLottieView = this.imgCard;
        if (commonLottieView != null) {
            commonLottieView.setImageUrl(str);
        }
    }

    public final ActionEvent getCardAction() {
        return this.cardAction;
    }

    public final void setCardAction(ActionEvent actionEvent) {
        this.cardAction = actionEvent;
    }

    public final ActionEvent getSecondaryCTAAction() {
        return this.secondaryCTAAction;
    }

    public final void setSecondaryCTAAction(ActionEvent actionEvent) {
        this.secondaryCTAAction = actionEvent;
    }

    public final ActionEvent getPrimaryCTAAction() {
        return this.primaryCTAAction;
    }

    public final void setPrimaryCTAAction(ActionEvent actionEvent) {
        this.primaryCTAAction = actionEvent;
    }

    public final RoundedCardWithCTAListener getRoundedCardWithCTAListener() {
        return this.roundedCardWithCTAListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setRoundedCardWithCTAListener(RoundedCardWithCTAListener roundedCardWithCTAListener) {
        this.roundedCardWithCTAListener = roundedCardWithCTAListener;
        AppCompatButton appCompatButton = this.btnSecondary;
        if (appCompatButton != null) {
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.RoundedCardWithCTAView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RoundedCardWithCTAView._set_roundedCardWithCTAListener_$lambda$1(this.f$0, view);
                }
            });
        }
        AppCompatButton appCompatButton2 = this.btnPrimary;
        if (appCompatButton2 != null) {
            appCompatButton2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.RoundedCardWithCTAView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RoundedCardWithCTAView._set_roundedCardWithCTAListener_$lambda$2(this.f$0, view);
                }
            });
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.RoundedCardWithCTAView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RoundedCardWithCTAView._set_roundedCardWithCTAListener_$lambda$3(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_roundedCardWithCTAListener_$lambda$1(RoundedCardWithCTAView roundedCardWithCTAView, View view) {
        RoundedCardWithCTAListener roundedCardWithCTAListener = roundedCardWithCTAView.roundedCardWithCTAListener;
        if (roundedCardWithCTAListener != null) {
            roundedCardWithCTAListener.onSecondaryButtonClicked(roundedCardWithCTAView.secondaryCTAAction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_roundedCardWithCTAListener_$lambda$2(RoundedCardWithCTAView roundedCardWithCTAView, View view) {
        RoundedCardWithCTAListener roundedCardWithCTAListener = roundedCardWithCTAView.roundedCardWithCTAListener;
        if (roundedCardWithCTAListener != null) {
            roundedCardWithCTAListener.onPrimaryButtonClicked(roundedCardWithCTAView.primaryCTAAction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_roundedCardWithCTAListener_$lambda$3(RoundedCardWithCTAView roundedCardWithCTAView, View view) {
        RoundedCardWithCTAListener roundedCardWithCTAListener = roundedCardWithCTAView.roundedCardWithCTAListener;
        if (roundedCardWithCTAListener != null) {
            roundedCardWithCTAListener.onCardClicked(roundedCardWithCTAView.cardAction);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void init(AttributeSet attrs, int defStyle) {
        View.inflate(getContext(), R$layout.view_rounded_card_with_cta, this);
        this.btnPrimary = (RoundedButton) findViewById(R$id.btnPrimary);
        this.btnSecondary = (RoundedButton) findViewById(R$id.btnSecondary);
        this.imgCard = (CommonLottieView) findViewById(R$id.imgCard);
        this.tvCardTitle = (TextView) findViewById(R$id.tvCardTitle);
        this.tvCardSubtitle = (TextView) findViewById(R$id.tvCardSubtitle);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.RoundedCardWithCTAView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setCardTitle(typedArrayObtainStyledAttributes.getString(R$styleable.RoundedCardWithCTAView_titleRoundedCard));
        setSubtitle(typedArrayObtainStyledAttributes.getString(R$styleable.RoundedCardWithCTAView_subtitleRoundedCard));
        setPrimaryButtonText(typedArrayObtainStyledAttributes.getString(R$styleable.RoundedCardWithCTAView_primaryButtonTextRoundedCard));
        setSecondaryButtonText(typedArrayObtainStyledAttributes.getString(R$styleable.RoundedCardWithCTAView_secondaryButtonTextRoundedCard));
        setMediaPath(typedArrayObtainStyledAttributes.getString(R$styleable.RoundedCardWithCTAView_imagePathRoundedCard));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void render(Template451 item) throws NoWhenBranchMatchedException {
        CommonLottieView commonLottieView;
        RoundedButton roundedButton;
        Object actionData;
        Intrinsics.checkNotNullParameter(item, "item");
        setCardTitle(item.getTitle());
        setSubtitle(item.getBodyText());
        Template203 primaryCta = item.getPrimaryCta();
        setPrimaryButtonText(primaryCta != null ? primaryCta.getLabel() : null);
        Template203 secondaryCta = item.getSecondaryCta();
        setSecondaryButtonText(secondaryCta != null ? secondaryCta.getLabel() : null);
        this.cardAction = GenericSectionsMapperUtilsKt.buildActionEvent(item.getAction());
        TextView textView = this.tvCardTitle;
        if (textView != null) {
            textView.setContentDescription(getContext().getString(R$string.accessibility_label_comma_separate_heading, item.getAccessibilityTitle()));
        }
        TextView textView2 = this.tvCardSubtitle;
        if (textView2 != null) {
            textView2.setContentDescription(item.getAccessibilityBodyText());
        }
        Template203 secondaryCta2 = item.getSecondaryCta();
        RoundedButtonRM rm = secondaryCta2 != null ? GenericSectionsMapperUtilsKt.toRM(secondaryCta2) : null;
        RoundedButtonViewState roundedButtonViewState = rm != null ? rm.getRoundedButtonViewState() : null;
        Intrinsics.checkNotNull(roundedButtonViewState, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.RoundedButtonModel");
        RoundedButtonModel roundedButtonModel = (RoundedButtonModel) roundedButtonViewState;
        Object actionData2 = roundedButtonModel.getActionData();
        if (actionData2 != null) {
            Intrinsics.checkNotNull(actionData2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
            this.secondaryCTAAction = (ActionEvent) actionData2;
        }
        RoundedButton roundedButton2 = this.btnSecondary;
        if (roundedButton2 != null) {
            roundedButton2.render(roundedButtonModel);
        }
        Template203 primaryCta2 = item.getPrimaryCta();
        RoundedButtonRM rm2 = primaryCta2 != null ? GenericSectionsMapperUtilsKt.toRM(primaryCta2) : null;
        RoundedButtonModel roundedButtonModel2 = (RoundedButtonModel) (rm2 != null ? rm2.getRoundedButtonViewState() : null);
        if (roundedButtonModel2 != null && (actionData = roundedButtonModel2.getActionData()) != null) {
            Intrinsics.checkNotNull(actionData, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
            this.primaryCTAAction = (ActionEvent) actionData;
        }
        if (roundedButtonModel2 != null && (roundedButton = this.btnPrimary) != null) {
            roundedButton.render(roundedButtonModel2);
        }
        Media media = item.getMedia();
        RecyclerViewType rm3 = media != null ? GenericSectionsMapperUtilsKt.toRM(media) : null;
        if (rm3 instanceof CommonImageViewRM) {
            ((CommonImageViewRM) rm3).setHeight(-2);
        }
        if (rm3 == null || (commonLottieView = this.imgCard) == null) {
            return;
        }
        commonLottieView.render(rm3);
    }
}
