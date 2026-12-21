package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.profile_ui.R;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template203;
import com.go.disney.disneycruise.common.model.sdui.templates.Template453;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SquaredCardWithCTAs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/common/view/SquaredCardWithCTAs;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "", "onlyLabel", "daysLabel", "bannerLabel", "Landroid/text/Spannable;", "getBannerLabel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/text/Spannable;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template453;", "template453", "render", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template453;)V", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "delegateClickEventListener", "setCtaClickListener", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template453;)V", "Landroid/widget/TextView;", "scTitleText", "Landroid/widget/TextView;", "scBannerLabel", "scSubtitleText", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "scPrimaryButton", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "scSecondaryButton", "Landroidx/appcompat/widget/AppCompatImageView;", "scHeaderImage", "Landroidx/appcompat/widget/AppCompatImageView;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nSquaredCardWithCTAs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SquaredCardWithCTAs.kt\ncom/go/disney/disneycruise/common/view/SquaredCardWithCTAs\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
public final class SquaredCardWithCTAs extends CardView {
    private final TextView scBannerLabel;
    private final AppCompatImageView scHeaderImage;
    private final RoundedButton scPrimaryButton;
    private final RoundedButton scSecondaryButton;
    private final TextView scSubtitleText;
    private final TextView scTitleText;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SquaredCardWithCTAs(Context context, AttributeSet attributeSet) throws NoWhenBranchMatchedException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_square_card_with_cta, (ViewGroup) this, true);
        this.scTitleText = (TextView) findViewById(R$id.scTitleText);
        this.scBannerLabel = (TextView) findViewById(R$id.scBannerLabel);
        this.scSubtitleText = (TextView) findViewById(R$id.scSubtitleText);
        this.scPrimaryButton = (RoundedButton) findViewById(R$id.scPrimaryButton);
        this.scSecondaryButton = (RoundedButton) findViewById(R$id.scSecondaryButton);
        this.scHeaderImage = findViewById(R$id.scHeaderImage);
        readAttributes(attributeSet, 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) throws NoWhenBranchMatchedException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.SquaredCardWithCTAs, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.SquaredCardWithCTAs_SCHeaderImage);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.SquaredCardWithCTAs_SCBannerLabel);
        if (string2 == null) {
            string2 = "";
        }
        String str = string2;
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.SquaredCardWithCTAs_SCTitleText);
        String string4 = typedArrayObtainStyledAttributes.getString(R$styleable.SquaredCardWithCTAs_SCSubtitleText);
        String string5 = typedArrayObtainStyledAttributes.getString(R$styleable.SquaredCardWithCTAs_SCPrimaryButtonText);
        String string6 = typedArrayObtainStyledAttributes.getString(R$styleable.SquaredCardWithCTAs_SCSecondaryButtonText);
        typedArrayObtainStyledAttributes.recycle();
        render(new Template453(null, null, null, null, null, null, string4, new Media(null, null, string, null, null, 27, null), new Template203(null, string5, null, null, 13, null), new Template203(null, string6, null, null, 13, null), null, null, str, string3, null, null, 52287, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public final void render(Template453 template453) throws NoWhenBranchMatchedException {
        int i;
        int i2;
        int i3;
        String tagLabelTheme;
        Template203 secondaryCta;
        Template203 primaryCta;
        String bodyText;
        String title;
        Media media;
        String mediaPath;
        if (template453 != null && (media = template453.getMedia()) != null && (mediaPath = media.getMediaPath()) != null) {
            Picasso.get().load(mediaPath).placeholder(R$drawable.mb_header_image_placeholder).into(this.scHeaderImage);
        }
        if (template453 != null && (title = template453.getTitle()) != null) {
            this.scTitleText.setText(title);
        }
        if (template453 != null && (bodyText = template453.getBodyText()) != null) {
            this.scSubtitleText.setText(bodyText);
        }
        this.scTitleText.setContentDescription(template453 != null ? template453.getAccessibilityTitle() : null);
        this.scSubtitleText.setContentDescription(template453 != null ? template453.getAccessibilityBodyText() : null);
        this.scBannerLabel.setContentDescription(StringUtils.concatOnlyNotNull(template453 != null ? template453.getAccessibilityTagLabelOnlyContent() : null, template453 != null ? template453.getAccessibilityTagLabelHighlight() : null, template453 != null ? template453.getAccessibilityTagLabelContent() : null));
        TextView textView = this.scBannerLabel;
        if ((template453 != null ? template453.getTagLabelHighlight() : null) != null) {
            this.scBannerLabel.setText(getBannerLabel(template453.getTagLabelOnlyContent(), template453.getTagLabelHighlight(), template453.getTagLabelContent()));
            i = 0;
        } else {
            if ((template453 != null ? template453.getTagLabelContent() : null) == null) {
                i = 8;
            } else {
                this.scBannerLabel.setText(getBannerLabel(template453.getTagLabelOnlyContent(), template453.getTagLabelHighlight(), template453.getTagLabelContent()));
                i = 0;
            }
        }
        textView.setVisibility(i);
        AppCompatButton appCompatButton = this.scPrimaryButton;
        if (template453 == null || (primaryCta = template453.getPrimaryCta()) == null) {
            i2 = 8;
        } else {
            this.scPrimaryButton.render(GenericSectionsMapperUtilsKt.getRoundedButtonModel(primaryCta));
            i2 = 0;
        }
        appCompatButton.setVisibility(i2);
        AppCompatButton appCompatButton2 = this.scSecondaryButton;
        if (template453 == null || (secondaryCta = template453.getSecondaryCta()) == null) {
            i3 = 8;
        } else {
            this.scSecondaryButton.render(GenericSectionsMapperUtilsKt.getRoundedButtonModel(secondaryCta));
            i3 = 0;
        }
        appCompatButton2.setVisibility(i3);
        if (template453 != null && (tagLabelTheme = template453.getTagLabelTheme()) != null) {
            this.scBannerLabel.setVisibility(0);
            if (Intrinsics.areEqual(tagLabelTheme, "greenLabel")) {
                this.scBannerLabel.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bottom_right_rounded_corner_green));
                return;
            } else {
                this.scBannerLabel.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bottom_right_rounded_corner_blue));
                return;
            }
        }
        this.scBannerLabel.setVisibility(8);
    }

    public final void setCtaClickListener(final DelegateClickEventListener delegateClickEventListener, final Template453 template453) {
        this.scPrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.SquaredCardWithCTAs$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SquaredCardWithCTAs.setCtaClickListener$lambda$7(delegateClickEventListener, template453, view);
            }
        });
        this.scSecondaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.SquaredCardWithCTAs$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SquaredCardWithCTAs.setCtaClickListener$lambda$8(delegateClickEventListener, template453, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCtaClickListener$lambda$7(DelegateClickEventListener delegateClickEventListener, Template453 template453, View view) {
        Template203 primaryCta;
        if (delegateClickEventListener != null) {
            delegateClickEventListener.onClickEvent(1121, (template453 == null || (primaryCta = template453.getPrimaryCta()) == null) ? null : primaryCta.getAction());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCtaClickListener$lambda$8(DelegateClickEventListener delegateClickEventListener, Template453 template453, View view) {
        Template203 secondaryCta;
        if (delegateClickEventListener != null) {
            delegateClickEventListener.onClickEvent(1122, (template453 == null || (secondaryCta = template453.getSecondaryCta()) == null) ? null : secondaryCta.getAction());
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX WARN: Multi-variable type inference failed */
    private final Spannable getBannerLabel(String onlyLabel, String daysLabel, String bannerLabel) {
        Integer numValueOf;
        int length;
        final Typeface typefaceCreate = Typeface.create(ResourcesCompat.getFont(getContext(), R.font.twdc_font_heavy), 0);
        SpannableString spannableString = new SpannableString(StringUtils.concatOnlyNotNull(onlyLabel, daysLabel, bannerLabel));
        int i = onlyLabel != null ? 4 : 0;
        if (i == 0 || daysLabel == null) {
            if (daysLabel != null) {
                length = daysLabel.length();
            } else {
                numValueOf = null;
            }
            spannableString.setSpan(new TypefaceSpan() { // from class: com.go.disney.disneycruise.common.view.SquaredCardWithCTAs.getBannerLabel.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super((String) null);
                }

                @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setTypeface(typefaceCreate);
                }
            }, i, numValueOf != null ? numValueOf.intValue() : 0, 33);
            return spannableString;
        }
        length = 11;
        numValueOf = Integer.valueOf(length);
        spannableString.setSpan(new TypefaceSpan() { // from class: com.go.disney.disneycruise.common.view.SquaredCardWithCTAs.getBannerLabel.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((String) null);
            }

            @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setTypeface(typefaceCreate);
            }
        }, i, numValueOf != null ? numValueOf.intValue() : 0, 33);
        return spannableString;
    }
}
