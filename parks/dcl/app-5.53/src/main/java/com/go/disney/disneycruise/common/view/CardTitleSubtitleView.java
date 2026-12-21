package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.CardTitleSubtitle;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleViewState;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleWithTextAppearance;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CardTitleSubtitleView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R4\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u001b\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018R.\u0010\u001e\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R.\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u0010'\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0014\u001a\u0004\b(\u0010\u0016\"\u0004\b)\u0010\u0018R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\u0017\u0010.\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010,R\u0014\u00102\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CardTitleSubtitleView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "cardTitleSubtitleViewState", "render", "(Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;)V", "", "value", "titleText", "Ljava/lang/String;", "getTitleText", "()Ljava/lang/String;", "setTitleText", "(Ljava/lang/String;)V", "getTitleText$annotations", "()V", "subtitleText", "getSubtitleText", "setSubtitleText", "middleText", "getMiddleText", "setMiddleText", "titlePadding", "Ljava/lang/Integer;", "getTitlePadding", "()Ljava/lang/Integer;", "setTitlePadding", "(Ljava/lang/Integer;)V", "tittleIcon", "getTittleIcon", "setTittleIcon", "Landroid/widget/TextView;", "title_view", "Landroid/widget/TextView;", "tittleIconText", "subtitle_view", "getSubtitle_view", "()Landroid/widget/TextView;", "middle_text_view", "root_container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nCardTitleSubtitleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardTitleSubtitleView.kt\ncom/go/disney/disneycruise/common/view/CardTitleSubtitleView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,271:1\n1#2:272\n*E\n"})
public final class CardTitleSubtitleView extends ConstraintLayout {
    private String middleText;
    private final TextView middle_text_view;
    private final ConstraintLayout root_container;
    private String subtitleText;
    private final TextView subtitle_view;
    private Integer titlePadding;
    private String titleText;
    private final TextView title_view;
    private String tittleIcon;
    private final TextView tittleIconText;

    public static /* synthetic */ void getTitleText$annotations() {
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final void setTitleText(String str) {
        int i;
        this.titleText = str;
        TextView textView = this.title_view;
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

    public final String getSubtitleText() {
        return this.subtitleText;
    }

    public final void setSubtitleText(String str) {
        int i;
        this.subtitleText = str;
        TextView textView = this.subtitle_view;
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

    public final String getMiddleText() {
        return this.middleText;
    }

    public final void setMiddleText(String str) {
        int i;
        this.middleText = str;
        TextView textView = this.middle_text_view;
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

    public final Integer getTitlePadding() {
        return this.titlePadding;
    }

    public final void setTitlePadding(Integer num) {
        this.titlePadding = num;
        TextView textView = this.subtitle_view;
        if (textView != null) {
            int paddingStart = textView != null ? textView.getPaddingStart() : 0;
            int iIntValue = num != null ? num.intValue() : 0;
            TextView textView2 = this.subtitle_view;
            int paddingEnd = textView2 != null ? textView2.getPaddingEnd() : 0;
            TextView textView3 = this.subtitle_view;
            textView.setPadding(paddingStart, iIntValue, paddingEnd, textView3 != null ? textView3.getPaddingBottom() : 0);
        }
    }

    public final String getTittleIcon() {
        return this.tittleIcon;
    }

    public final void setTittleIcon(String str) {
        int i;
        this.tittleIcon = str;
        TextView textView = this.tittleIconText;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CardTitleSubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_card_title_subtitle, (ViewGroup) this, true);
        this.title_view = (TextView) findViewById(R$id.title_view);
        this.tittleIconText = (TextView) findViewById(R$id.tittleIconText);
        this.subtitle_view = (TextView) findViewById(R$id.subtitle_view);
        this.middle_text_view = (TextView) findViewById(R$id.middle_text_view);
        this.root_container = findViewById(R$id.root_container);
        readAttributes(attributeSet, 0);
    }

    public final TextView getSubtitle_view() {
        return this.subtitle_view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.CardTitleSubtitleView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.CardTitleSubtitleView_titleText);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.CardTitleSubtitleView_subtitleText);
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.CardTitleSubtitleView_middleText);
        String string4 = typedArrayObtainStyledAttributes.getString(R$styleable.CardTitleSubtitleView_tittleIcon);
        int i = R$styleable.CardTitleSubtitleView_titlePadding;
        TextView textView = this.subtitle_view;
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(i, textView != null ? textView.getPaddingTop() : 0.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CardTitleSubtitleView_titlePaddingLeft, 0.0f);
        int dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CardTitleSubtitleView_titlePaddingRight, 0.0f);
        int dimension4 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CardTitleSubtitleView_titlePaddingTop, 0.0f);
        int dimension5 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CardTitleSubtitleView_titlePaddingBottom, 0.0f);
        int dimension6 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CardTitleSubtitleView_containerPaddingLeft, getResources().getDimensionPixelSize(R.dimen.margin_normal));
        int dimension7 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CardTitleSubtitleView_containerPaddingRight, getResources().getDimensionPixelSize(R.dimen.margin_normal));
        int dimension8 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CardTitleSubtitleView_containerPaddingTop, getResources().getDimensionPixelSize(R.dimen.margin_medium));
        int dimension9 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CardTitleSubtitleView_containerPaddingBottom, getResources().getDimensionPixelSize(R.dimen.margin_normal));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CardTitleSubtitleView_titleTextAppearance, R$style.Polaris_TextAvenir_S_4_A);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CardTitleSubtitleView_subtitleTextAppearance, R$style.Polaris_TextAvenir_B_4_A);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CardTitleSubtitleView_middleTextAppearance, R$style.Polaris_TextAvenir_B_4_A);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CardTitleSubtitleView_iconAppearance, R$style.CardTitleSubtitleViewTittleIconStyle);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CardTitleSubtitleView_middleTextVisibility, false);
        typedArrayObtainStyledAttributes.recycle();
        render(new CardTitleSubtitleWithTextAppearance(string, string2, string3, Integer.valueOf(resourceId), Integer.valueOf(resourceId2), Integer.valueOf(resourceId3), z, Integer.valueOf(dimension), Integer.valueOf(dimension2), Integer.valueOf(dimension3), Integer.valueOf(dimension4), Integer.valueOf(dimension5), null, false, false, string4, Integer.valueOf(resourceId4), Integer.valueOf(dimension6), Integer.valueOf(dimension7), Integer.valueOf(dimension8), Integer.valueOf(dimension9), null, null, null, 14708736, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(final CardTitleSubtitleViewState cardTitleSubtitleViewState) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Intrinsics.checkNotNullParameter(cardTitleSubtitleViewState, "cardTitleSubtitleViewState");
        if (cardTitleSubtitleViewState instanceof CardTitleSubtitle) {
            CardTitleSubtitle cardTitleSubtitle = (CardTitleSubtitle) cardTitleSubtitleViewState;
            setTitleText(cardTitleSubtitle.getTitle());
            setMiddleText(cardTitleSubtitle.getMiddleText());
            setSubtitleText(cardTitleSubtitle.getSubtitle());
            Integer background = cardTitleSubtitle.getBackground();
            if (background != null) {
                setBackground(ContextCompat.getDrawable(getContext(), background.intValue()));
            }
            boolean splitTitleAndSubTitleForAccessibility = cardTitleSubtitle.getSplitTitleAndSubTitleForAccessibility();
            this.root_container.setFocusable(!splitTitleAndSubTitleForAccessibility);
            this.title_view.setFocusable(splitTitleAndSubTitleForAccessibility);
            this.subtitle_view.setFocusable(splitTitleAndSubTitleForAccessibility);
            this.middle_text_view.setFocusable(splitTitleAndSubTitleForAccessibility);
            ViewCompat.setAccessibilityDelegate(this.title_view, new AccessibilityDelegateCompat() { // from class: com.go.disney.disneycruise.common.view.CardTitleSubtitleView.render.3
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setRoleDescription(((CardTitleSubtitle) cardTitleSubtitleViewState).getMarkTitleAsHeading() ? this.getResources().getString(R$string.accessibility_label_heading) : null);
                }
            });
            return;
        }
        if (!(cardTitleSubtitleViewState instanceof CardTitleSubtitleWithTextAppearance)) {
            throw new NoWhenBranchMatchedException();
        }
        CardTitleSubtitleWithTextAppearance cardTitleSubtitleWithTextAppearance = (CardTitleSubtitleWithTextAppearance) cardTitleSubtitleViewState;
        setTitleText(cardTitleSubtitleWithTextAppearance.getTitle());
        setSubtitleText(cardTitleSubtitleWithTextAppearance.getSubtitle());
        setMiddleText(cardTitleSubtitleWithTextAppearance.getMiddleText());
        setTittleIcon(cardTitleSubtitleWithTextAppearance.getTittleIcon());
        setTitlePadding(cardTitleSubtitleWithTextAppearance.getTitlePadding());
        Integer titleTextAppearance = cardTitleSubtitleWithTextAppearance.getTitleTextAppearance();
        if (titleTextAppearance != null) {
            int iIntValue5 = titleTextAppearance.intValue();
            TextView textView = this.title_view;
            if (textView != null) {
                textView.setTextAppearance(iIntValue5);
            }
        }
        Integer subtitleTextAppearance = cardTitleSubtitleWithTextAppearance.getSubtitleTextAppearance();
        if (subtitleTextAppearance != null) {
            int iIntValue6 = subtitleTextAppearance.intValue();
            TextView textView2 = this.subtitle_view;
            if (textView2 != null) {
                textView2.setTextAppearance(iIntValue6);
            }
        }
        Integer middleTextAppearance = cardTitleSubtitleWithTextAppearance.getMiddleTextAppearance();
        if (middleTextAppearance != null) {
            int iIntValue7 = middleTextAppearance.intValue();
            TextView textView3 = this.middle_text_view;
            if (textView3 != null) {
                textView3.setTextAppearance(iIntValue7);
            }
        }
        Integer titleIconAppearance = cardTitleSubtitleWithTextAppearance.getTitleIconAppearance();
        if (titleIconAppearance != null) {
            int iIntValue8 = titleIconAppearance.intValue();
            TextView textView4 = this.tittleIconText;
            if (textView4 != null) {
                textView4.setTextAppearance(iIntValue8);
            }
        }
        int dimensionPixelSize = 0;
        this.middle_text_view.setVisibility(cardTitleSubtitleWithTextAppearance.getMiddleTextVisibility() ? 0 : 8);
        Integer background2 = cardTitleSubtitleWithTextAppearance.getBackground();
        if (background2 != null) {
            setBackground(ContextCompat.getDrawable(getContext(), background2.intValue()));
        }
        final Resources resources = getContext().getResources();
        Integer titlePaddingLeft = cardTitleSubtitleWithTextAppearance.getTitlePaddingLeft();
        int dimensionPixelSize2 = (titlePaddingLeft == null || (iIntValue4 = titlePaddingLeft.intValue()) <= 0) ? 0 : resources.getDimensionPixelSize(iIntValue4);
        Integer titlePaddingTop = cardTitleSubtitleWithTextAppearance.getTitlePaddingTop();
        int dimensionPixelSize3 = (titlePaddingTop == null || (iIntValue3 = titlePaddingTop.intValue()) <= 0) ? 0 : resources.getDimensionPixelSize(iIntValue3);
        Integer titlePaddingRight = cardTitleSubtitleWithTextAppearance.getTitlePaddingRight();
        int dimensionPixelSize4 = (titlePaddingRight == null || (iIntValue2 = titlePaddingRight.intValue()) <= 0) ? 0 : resources.getDimensionPixelSize(iIntValue2);
        Integer titlePaddingBottom = cardTitleSubtitleWithTextAppearance.getTitlePaddingBottom();
        if (titlePaddingBottom != null && (iIntValue = titlePaddingBottom.intValue()) > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iIntValue);
        }
        this.title_view.setPadding(dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize);
        int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.margin_normal);
        int dimensionPixelSize6 = resources.getDimensionPixelSize(R.dimen.margin_medium);
        int dimensionPixelSize7 = resources.getDimensionPixelSize(R.dimen.margin_normal);
        int dimensionPixelSize8 = resources.getDimensionPixelSize(R.dimen.margin_normal);
        Integer containerPaddingLeft = cardTitleSubtitleWithTextAppearance.getContainerPaddingLeft();
        if (containerPaddingLeft != null) {
            dimensionPixelSize5 = containerPaddingLeft.intValue();
        }
        Integer containerPaddingRight = cardTitleSubtitleWithTextAppearance.getContainerPaddingRight();
        if (containerPaddingRight != null) {
            dimensionPixelSize7 = containerPaddingRight.intValue();
        }
        Integer containerPaddingTop = cardTitleSubtitleWithTextAppearance.getContainerPaddingTop();
        if (containerPaddingTop != null) {
            dimensionPixelSize6 = containerPaddingTop.intValue();
        }
        Integer containerPaddingBottom = cardTitleSubtitleWithTextAppearance.getContainerPaddingBottom();
        if (containerPaddingBottom != null) {
            dimensionPixelSize8 = containerPaddingBottom.intValue();
        }
        this.root_container.setPadding(dimensionPixelSize5, dimensionPixelSize6, dimensionPixelSize7, dimensionPixelSize8);
        boolean splitTitleAndSubTitleForAccessibility2 = cardTitleSubtitleWithTextAppearance.getSplitTitleAndSubTitleForAccessibility();
        this.root_container.setFocusable(!splitTitleAndSubTitleForAccessibility2);
        this.title_view.setFocusable(splitTitleAndSubTitleForAccessibility2);
        this.subtitle_view.setFocusable(splitTitleAndSubTitleForAccessibility2);
        this.middle_text_view.setFocusable(splitTitleAndSubTitleForAccessibility2);
        String contentDescription = cardTitleSubtitleWithTextAppearance.getContentDescription();
        if (contentDescription != null) {
            this.root_container.setContentDescription(contentDescription);
        }
        String titleContentDescription = cardTitleSubtitleWithTextAppearance.getTitleContentDescription();
        if (titleContentDescription != null) {
            this.title_view.setContentDescription(titleContentDescription);
        }
        String subTitleContentDescription = cardTitleSubtitleWithTextAppearance.getSubTitleContentDescription();
        if (subTitleContentDescription != null) {
            this.subtitle_view.setContentDescription(subTitleContentDescription);
        }
        ViewCompat.setAccessibilityDelegate(this.title_view, new AccessibilityDelegateCompat() { // from class: com.go.disney.disneycruise.common.view.CardTitleSubtitleView.render.18
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setRoleDescription(((CardTitleSubtitleWithTextAppearance) cardTitleSubtitleViewState).getMarkTitleAsHeading() ? resources.getString(R$string.accessibility_label_heading) : null);
            }
        });
    }
}
