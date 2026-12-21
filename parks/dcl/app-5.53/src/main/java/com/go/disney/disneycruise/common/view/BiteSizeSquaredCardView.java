package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template203;
import com.go.disney.disneycruise.common.model.sdui.templates.Template454;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BiteSizeSquaredCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u001a\u0010'\u001a\u00020$2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010%\u001a\u0004\u0018\u00010&R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R(\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R(\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R(\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/go/disney/disneycruise/common/view/BiteSizeSquaredCardView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "", "headerImagerUrl", "getHeaderImagerUrl", "()Ljava/lang/String;", "setHeaderImagerUrl", "(Ljava/lang/String;)V", "sideImageUrl", "getSideImageUrl", "setSideImageUrl", "titleText", "getTitleText", "setTitleText", "linkText", "getLinkText", "setLinkText", "side_image_view", "Landroidx/appcompat/widget/AppCompatImageView;", "header_image_view", "link_text_view", "Landroid/widget/TextView;", "title_text_view", "bscPrimaryButton", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "bscSecondaryButton", "render", "", "template454", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template454;", "setCtaClickListener", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nBiteSizeSquaredCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BiteSizeSquaredCardView.kt\ncom/go/disney/disneycruise/common/view/BiteSizeSquaredCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
public final class BiteSizeSquaredCardView extends CardView {
    private final RoundedButton bscPrimaryButton;
    private final RoundedButton bscSecondaryButton;
    private String headerImagerUrl;
    private final AppCompatImageView header_image_view;
    private String linkText;
    private final TextView link_text_view;
    private String sideImageUrl;
    private final AppCompatImageView side_image_view;
    private String titleText;
    private final TextView title_text_view;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiteSizeSquaredCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BiteSizeSquaredCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public BiteSizeSquaredCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_magic_band_bite_size_card, (ViewGroup) this, true);
        this.side_image_view = findViewById(R$id.side_image_view);
        this.header_image_view = findViewById(R$id.header_image_view);
        this.link_text_view = (TextView) findViewById(R$id.link_text_view);
        this.title_text_view = (TextView) findViewById(R$id.title_text_view);
        this.bscPrimaryButton = (RoundedButton) findViewById(R$id.bscPrimaryButton);
        this.bscSecondaryButton = (RoundedButton) findViewById(R$id.bscSecondaryButton);
    }

    public final String getHeaderImagerUrl() {
        return this.headerImagerUrl;
    }

    public final void setHeaderImagerUrl(String str) {
        this.headerImagerUrl = str;
        if (str != null) {
            Picasso.get().load(str).into(this.header_image_view);
        }
    }

    public final String getSideImageUrl() {
        return this.sideImageUrl;
    }

    public final void setSideImageUrl(String str) {
        this.sideImageUrl = str;
        if (str != null) {
            Picasso.get().load(str).into(this.side_image_view);
        }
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

    public final String getLinkText() {
        return this.linkText;
    }

    public final void setLinkText(String str) {
        int i;
        this.linkText = str;
        TextView textView = this.link_text_view;
        if (textView != null) {
            if (str != null) {
                SpannableString spannableString = new SpannableString(str);
                i = 0;
                spannableString.setSpan(new UnderlineSpan(), 0, str.length(), 0);
                TextView textView2 = this.link_text_view;
                if (textView2 != null) {
                    textView2.setText(spannableString);
                }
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
    public final void render(Template454 template454) throws NoWhenBranchMatchedException {
        int i;
        Intrinsics.checkNotNullParameter(template454, "template454");
        Media media = template454.getMedia();
        setHeaderImagerUrl(media != null ? media.getMediaPath() : null);
        Media sideImage = template454.getSideImage();
        setSideImageUrl(sideImage != null ? sideImage.getMediaPath() : null);
        setTitleText(template454.getTitle());
        setLinkText(template454.getLinkText());
        AppCompatButton appCompatButton = this.bscPrimaryButton;
        Template203 primaryCta = template454.getPrimaryCta();
        int i2 = 8;
        if (primaryCta != null) {
            this.bscPrimaryButton.render(GenericSectionsMapperUtilsKt.getRoundedButtonModel(primaryCta));
            i = 0;
        } else {
            i = 8;
        }
        appCompatButton.setVisibility(i);
        AppCompatButton appCompatButton2 = this.bscSecondaryButton;
        Template203 secondaryCta = template454.getSecondaryCta();
        if (secondaryCta != null) {
            this.bscSecondaryButton.render(GenericSectionsMapperUtilsKt.getRoundedButtonModel(secondaryCta));
            i2 = 0;
        }
        appCompatButton2.setVisibility(i2);
        String accessibilityTitle = template454.getAccessibilityTitle();
        if (accessibilityTitle != null) {
            this.title_text_view.setContentDescription(accessibilityTitle);
        }
        String accessibilitySubtitle = template454.getAccessibilitySubtitle();
        if (accessibilitySubtitle != null) {
            this.link_text_view.setContentDescription(accessibilitySubtitle);
        }
    }

    public final void setCtaClickListener(final DelegateClickEventListener delegateClickEventListener, final Template454 template454) {
        this.bscPrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.BiteSizeSquaredCardView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BiteSizeSquaredCardView.setCtaClickListener$lambda$8(delegateClickEventListener, template454, view);
            }
        });
        this.bscSecondaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.BiteSizeSquaredCardView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BiteSizeSquaredCardView.setCtaClickListener$lambda$9(delegateClickEventListener, template454, view);
            }
        });
        this.link_text_view.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.BiteSizeSquaredCardView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BiteSizeSquaredCardView.setCtaClickListener$lambda$10(delegateClickEventListener, template454, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCtaClickListener$lambda$8(DelegateClickEventListener delegateClickEventListener, Template454 template454, View view) {
        if (delegateClickEventListener != null) {
            delegateClickEventListener.onClickEvent(1123, template454 != null ? template454.getPrimaryCta() : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCtaClickListener$lambda$9(DelegateClickEventListener delegateClickEventListener, Template454 template454, View view) {
        if (delegateClickEventListener != null) {
            delegateClickEventListener.onClickEvent(1124, template454 != null ? template454.getSecondaryCta() : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCtaClickListener$lambda$10(DelegateClickEventListener delegateClickEventListener, Template454 template454, View view) {
        if (delegateClickEventListener != null) {
            delegateClickEventListener.onClickEvent(1125, template454 != null ? template454.getLinkText() : null);
        }
    }
}
