package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.Glide;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template203;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template452;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BiteSizeRoundedCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\u001a\u0010%\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010#\u001a\u0004\u0018\u00010$R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R(\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u0014@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/common/view/BiteSizeRoundedCardView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "headerImagerUrl", "getHeaderImagerUrl", "()Lcom/go/disney/disneycruise/common/model/sdui/Media;", "setHeaderImagerUrl", "(Lcom/go/disney/disneycruise/common/model/sdui/Media;)V", "sideImageUrl", "getSideImageUrl", "setSideImageUrl", "", "titleText", "getTitleText", "()Ljava/lang/String;", "setTitleText", "(Ljava/lang/String;)V", "header_image_view", "Lcom/airbnb/lottie/LottieAnimationView;", "title_text_view", "Landroid/widget/TextView;", "bscPrimaryButton", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "bscSecondaryButton", "render", "", "template452", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template452;", "setCtaClickListener", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nBiteSizeRoundedCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BiteSizeRoundedCardView.kt\ncom/go/disney/disneycruise/common/view/BiteSizeRoundedCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public final class BiteSizeRoundedCardView extends CardView {
    private final RoundedButton bscPrimaryButton;
    private final RoundedButton bscSecondaryButton;
    private Media headerImagerUrl;
    private final LottieAnimationView header_image_view;
    private Media sideImageUrl;
    private String titleText;
    private final TextView title_text_view;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiteSizeRoundedCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BiteSizeRoundedCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public BiteSizeRoundedCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_magic_band_bite_size_rounded_card, (ViewGroup) this, true);
        this.header_image_view = findViewById(R$id.header_image_view);
        this.title_text_view = (TextView) findViewById(R$id.title_text_view);
        this.bscPrimaryButton = (RoundedButton) findViewById(R$id.bscPrimaryButton);
        this.bscSecondaryButton = (RoundedButton) findViewById(R$id.bscSecondaryButton);
    }

    public final Media getHeaderImagerUrl() {
        return this.headerImagerUrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setHeaderImagerUrl(Media media) {
        this.headerImagerUrl = media;
        if (media == null || media.getMediaPath() == null) {
            return;
        }
        if (Intrinsics.areEqual(media.getMediaType(), "lottie")) {
            this.header_image_view.setAnimationFromUrl(media.getMediaPath());
            this.header_image_view.setRepeatCount(-1);
            this.header_image_view.playAnimation();
            return;
        }
        Intrinsics.checkNotNull(Glide.with(getContext()).load(media.getMediaPath()).into(this.header_image_view));
    }

    public final Media getSideImageUrl() {
        return this.sideImageUrl;
    }

    public final void setSideImageUrl(Media media) {
        this.sideImageUrl = media;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final void setTitleText(String str) {
        int i;
        this.titleText = str;
        TextView textView = this.title_text_view;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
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
    public final void render(Template452 template452) throws NoWhenBranchMatchedException {
        int i;
        Intrinsics.checkNotNullParameter(template452, "template452");
        setHeaderImagerUrl(template452.getMedia());
        this.sideImageUrl = template452.getMedia();
        setTitleText(template452.getTitle());
        AppCompatButton appCompatButton = this.bscPrimaryButton;
        Template203 primaryCta = template452.getPrimaryCta();
        int i2 = 8;
        if (primaryCta != null) {
            this.bscPrimaryButton.render(GenericSectionsMapperUtilsKt.getRoundedButtonModel(primaryCta));
            i = 0;
        } else {
            i = 8;
        }
        appCompatButton.setVisibility(i);
        AppCompatButton appCompatButton2 = this.bscSecondaryButton;
        Template203 secondaryCta = template452.getSecondaryCta();
        if (secondaryCta != null) {
            this.bscSecondaryButton.render(GenericSectionsMapperUtilsKt.getRoundedButtonModel(secondaryCta));
            i2 = 0;
        }
        appCompatButton2.setVisibility(i2);
        String accessibilityTitle = template452.getAccessibilityTitle();
        if (accessibilityTitle != null) {
            this.title_text_view.setContentDescription(accessibilityTitle);
        }
    }

    public final void setCtaClickListener(final DelegateClickEventListener delegateClickEventListener, final Template452 template452) {
        this.bscPrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.BiteSizeRoundedCardView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BiteSizeRoundedCardView.setCtaClickListener$lambda$5(template452, delegateClickEventListener, view);
            }
        });
        this.bscSecondaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.BiteSizeRoundedCardView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BiteSizeRoundedCardView.setCtaClickListener$lambda$6(template452, delegateClickEventListener, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCtaClickListener$lambda$5(Template452 template452, DelegateClickEventListener delegateClickEventListener, View view) {
        String value;
        Template415 analytics;
        Template415 analytics2;
        Template415 analytics3;
        Template203 primaryCta;
        String type = null;
        Template414 action = (template452 == null || (primaryCta = template452.getPrimaryCta()) == null) ? null : primaryCta.getAction();
        if (delegateClickEventListener != null) {
            ActionEvent.ActionType type2 = ActionEvent.ActionType.INSTANCE.getType(action != null ? action.getType() : null);
            if (action == null || (value = action.getValue()) == null) {
                value = "";
            }
            String str = value;
            String value2 = (action == null || (analytics3 = action.getAnalytics()) == null) ? null : analytics3.getValue();
            Map<String, String> data = (action == null || (analytics2 = action.getAnalytics()) == null) ? null : analytics2.getData();
            if (action != null && (analytics = action.getAnalytics()) != null) {
                type = analytics.getType();
            }
            delegateClickEventListener.onClickEvent(1123, new ActionEvent(type2, str, type, value2, data, null, 32, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCtaClickListener$lambda$6(Template452 template452, DelegateClickEventListener delegateClickEventListener, View view) {
        String value;
        Template415 analytics;
        Template415 analytics2;
        Template415 analytics3;
        Template203 secondaryCta;
        String type = null;
        Template414 action = (template452 == null || (secondaryCta = template452.getSecondaryCta()) == null) ? null : secondaryCta.getAction();
        if (delegateClickEventListener != null) {
            ActionEvent.ActionType type2 = ActionEvent.ActionType.INSTANCE.getType(action != null ? action.getType() : null);
            if (action == null || (value = action.getValue()) == null) {
                value = "";
            }
            String str = value;
            String value2 = (action == null || (analytics3 = action.getAnalytics()) == null) ? null : analytics3.getValue();
            Map<String, String> data = (action == null || (analytics2 = action.getAnalytics()) == null) ? null : analytics2.getData();
            if (action != null && (analytics = action.getAnalytics()) != null) {
                type = analytics.getType();
            }
            delegateClickEventListener.onClickEvent(1124, new ActionEvent(type2, str, type, value2, data, null, 32, null));
        }
    }
}
