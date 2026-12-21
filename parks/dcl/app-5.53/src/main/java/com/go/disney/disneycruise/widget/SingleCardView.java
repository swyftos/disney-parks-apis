package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.LifecycleOwner;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010 \u001a\u00020!2\b\b\u0001\u0010\"\u001a\u00020\u0007J\u0010\u0010#\u001a\u00020!2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\b\u0010$\u001a\u00020!H\u0002J\u0010\u0010%\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010\rJ\u0010\u0010'\u001a\u00020!2\b\u0010(\u001a\u0004\u0018\u00010\rJ\u0010\u0010)\u001a\u00020!2\b\u0010*\u001a\u0004\u0018\u00010\rJ\u0010\u0010+\u001a\u00020!2\b\u0010,\u001a\u0004\u0018\u00010\rJ\u0014\u0010-\u001a\u00020!2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/J\u0010\u00101\u001a\u00020!2\b\u00102\u001a\u0004\u0018\u00010\rJ\u0010\u00103\u001a\u00020!2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u00104\u001a\u00020!2\b\u00105\u001a\u0004\u0018\u000106J\u000e\u00107\u001a\u00020!2\u0006\u00108\u001a\u000209J\u000e\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020\u0018J\u000e\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020\u0018J \u0010>\u001a\u00020!2\b\u0010?\u001a\u0004\u0018\u00010\r2\u0006\u0010@\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007J\u0006\u0010A\u001a\u00020!J\u0012\u0010B\u001a\u00020\u00182\b\u0010C\u001a\u0004\u0018\u00010DH\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/go/disney/disneycruise/widget/SingleCardView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "imagePlaceholder", "Ljava/lang/Integer;", "heroImageUrl", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "heroHyperlink", "getHeroHyperlink", "()Ljava/lang/String;", "setHeroHyperlink", "(Ljava/lang/String;)V", "carouselUserInteractionEnabled", "", "numberPages", "carouselSingleCard", "Lcom/go/disney/disneycruise/widget/CarouselView;", "heroTitleTextView", "Landroid/widget/TextView;", "heroDescTextView", "heroHyperlinkTextView", "setImagePlaceholder", "", "heroImagePlaceholder", "setHeroImage", "loadHeroImage", "setHeroImageAltText", "heroImageAltText", "setHeroTitle", "heroTitle", "setHeroDescription", "heroDescription", "setHeroHyperlinkText", "hyperlinkText", "setCarouselPages", "pages", "", "Lcom/go/disney/disneycruise/widget/CarouselPage;", "setCarouselContentDescription", "contentDescription", "setLifecycleOwner", "setOnCarouselClickListener", "onClickListener", "Landroid/view/View$OnClickListener;", "setOnPageChangeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/widget/CarouselView$OnCarouselPageListener;", "setUserInteractionEnabledCarousel", "userInteractionEnabled", "showCarouselTitle", "showTitle", "carouselPageAccessibilitySetup", "carouselTitle", "carouselPage", "startCarousel", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class SingleCardView extends CardView {
    private final AccessibilityManager accessibilityManager;
    private final CarouselView carouselSingleCard;
    private boolean carouselUserInteractionEnabled;
    private final TextView heroDescTextView;
    private String heroHyperlink;
    private final TextView heroHyperlinkTextView;
    private String heroImageUrl;
    private final TextView heroTitleTextView;
    private Integer imagePlaceholder;
    private LifecycleOwner lifecycleOwner;
    private int numberPages;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SingleCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SingleCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SingleCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
        this.carouselUserInteractionEnabled = true;
        View.inflate(context, R$layout.view_single_image_card_view, this);
        this.carouselSingleCard = (CarouselView) findViewById(R$id.carouselSingleCard);
        this.heroTitleTextView = (TextView) findViewById(R$id.heroTitleTextView);
        this.heroDescTextView = (TextView) findViewById(R$id.heroDescTextView);
        this.heroHyperlinkTextView = (TextView) findViewById(R$id.heroHyperlinkTextView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SingleCardView, i, 0);
        setHeroImage(typedArrayObtainStyledAttributes.getString(R$styleable.SingleCardView_heroImageUrl));
        setHeroImageAltText(typedArrayObtainStyledAttributes.getString(R$styleable.SingleCardView_heroImageAltText));
        setHeroTitle(typedArrayObtainStyledAttributes.getString(R$styleable.SingleCardView_heroImageTitleText));
        setHeroDescription(typedArrayObtainStyledAttributes.getString(R$styleable.SingleCardView_heroImageDescriptionText));
        setHeroHyperlinkText(typedArrayObtainStyledAttributes.getString(R$styleable.SingleCardView_heroImageLinkText));
        this.heroHyperlink = typedArrayObtainStyledAttributes.getString(R$styleable.SingleCardView_heroImageLink);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final String getHeroHyperlink() {
        return this.heroHyperlink;
    }

    public final void setHeroHyperlink(String str) {
        this.heroHyperlink = str;
    }

    public final void setImagePlaceholder(int heroImagePlaceholder) {
        this.imagePlaceholder = Integer.valueOf(heroImagePlaceholder);
        loadHeroImage();
    }

    public final void setHeroImage(String heroImageUrl) {
        this.heroImageUrl = heroImageUrl;
        loadHeroImage();
    }

    private final void loadHeroImage() {
        if (this.imagePlaceholder == null || this.heroImageUrl == null) {
            return;
        }
        setCarouselPages(CollectionsKt.listOf(new CarouselPage("1", this.heroImageUrl, "", 0)));
    }

    public final void setHeroImageAltText(String heroImageAltText) {
        this.carouselSingleCard.setContentDescription(heroImageAltText);
    }

    public final void setHeroTitle(String heroTitle) {
        TextView textView = this.heroTitleTextView;
        textView.setText(heroTitle);
        textView.setContentDescription(textView.getResources().getString(R$string.accessibility_label_comma_separate_heading, heroTitle));
    }

    public final void setHeroDescription(String heroDescription) {
        TextView textView = this.heroDescTextView;
        textView.setText(heroDescription);
        textView.setContentDescription(heroDescription);
    }

    public final void setHeroHyperlinkText(String hyperlinkText) {
        this.heroHyperlinkTextView.setText(hyperlinkText);
        TextView textView = this.heroHyperlinkTextView;
        textView.setContentDescription(textView.getResources().getString(R$string.accessibility_button_double_tap, hyperlinkText));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, com.go.disney.disneycruise.widget.CarouselView] */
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
    public final void setCarouselPages(List<CarouselPage> pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        this.numberPages = pages.size();
        final ?? r0 = this.carouselSingleCard;
        if (!r0.getIsEmpty() || r0.getAnimStarted()) {
            return;
        }
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner != null) {
            r0.setLifecycleOwner(lifecycleOwner);
        }
        Integer num = this.imagePlaceholder;
        if (num != null) {
            r0.setPlaceholderResId(num.intValue());
        }
        r0.setPages(pages);
        r0.setProgressAnimationEnabled((this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled()) ? false : true);
        r0.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.widget.SingleCardView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                r0.sendAccessibilityEvent(8);
            }
        }, 250L);
    }

    public final void setCarouselContentDescription(String contentDescription) {
        this.carouselSingleCard.setContentDescription(contentDescription);
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.lifecycleOwner = lifecycleOwner;
    }

    public final void setOnCarouselClickListener(View.OnClickListener onClickListener) {
        this.carouselSingleCard.setOnClickListener(onClickListener);
    }

    public final void setOnPageChangeListener(CarouselView.OnCarouselPageListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.carouselSingleCard.setOnPageChangeListener(listener);
    }

    public final void setUserInteractionEnabledCarousel(boolean userInteractionEnabled) {
        this.carouselUserInteractionEnabled = userInteractionEnabled;
        this.carouselSingleCard.setUserInteractionEnabled(userInteractionEnabled);
    }

    public final void showCarouselTitle(boolean showTitle) {
        this.carouselSingleCard.setShowTitle(showTitle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void carouselPageAccessibilitySetup(String carouselTitle, int carouselPage, int pages) {
        String str = carouselTitle + ", " + getContext().getString(R$string.accessibility_carousel_gift_page, Integer.valueOf(carouselPage), Integer.valueOf(pages));
        if (this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(SingleCardView.class.getName());
            accessibilityEventObtain.setPackageName(getContext().getPackageName());
            accessibilityEventObtain.getText().add(str);
            this.accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
            this.carouselSingleCard.setProgressAnimationEnabled(false);
            return;
        }
        this.carouselSingleCard.setProgressAnimationEnabled(true);
    }

    public final void startCarousel() {
        this.carouselSingleCard.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (this.numberPages <= 1 || !this.carouselUserInteractionEnabled) {
            return true;
        }
        return super/*android.view.ViewGroup*/.onInterceptTouchEvent(ev);
    }
}
