package com.disney.wdpro.sag.confirmation.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.model.BannerElement;
import com.disney.wdpro.sag.data.service.model.BannerElementValue;
import com.disney.wdpro.sag.data.service.model.DvicBannerContent;
import com.disney.wdpro.sag.databinding.OrderConfirmationDvicBannerLayoutBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.squareup.picasso.h0;
import com.squareup.picasso.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 .2\u00020\u0001:\u0004+,-.B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0019H\u0002J\u001a\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u00112\u0006\u0010(\u001a\u00020\nH\u0002J\f\u0010)\u001a\u00020\n*\u00020\nH\u0002J\u000e\u0010*\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/view/OrderConfirmationDvicBannerView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/sag/databinding/OrderConfirmationDvicBannerLayoutBinding;", "listener", "Lcom/disney/wdpro/sag/confirmation/view/OrderConfirmationDvicBannerView$Listener;", "analytics", "", "dvicBannerContent", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "initViews", "", "model", "addImage", "image", "Lcom/disney/wdpro/sag/data/service/model/BannerElement;", "addText", "text", "buildRowSeparatorTextView", "Landroid/widget/TextView;", "buildElementTextView", "textElement", "Lcom/disney/wdpro/sag/data/service/model/BannerElementValue;", "getTextTypeface", "Landroid/graphics/Typeface;", "fontName", "addRule", "rule", "parseSizeOrDefault", "size", "default", "toDimen", "setListener", "Listener", "ElementType", "ElementTypeFace", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderConfirmationDvicBannerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderConfirmationDvicBannerView.kt\ncom/disney/wdpro/sag/confirmation/view/OrderConfirmationDvicBannerView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,323:1\n404#2:324\n404#2:338\n404#2:339\n404#2:340\n1869#3,2:325\n827#3:327\n855#3,2:328\n1878#3,3:330\n1740#3,3:333\n295#3,2:336\n*S KotlinDebug\n*F\n+ 1 OrderConfirmationDvicBannerView.kt\ncom/disney/wdpro/sag/confirmation/view/OrderConfirmationDvicBannerView\n*L\n73#1:324\n223#1:338\n273#1:339\n275#1:340\n82#1:325,2\n152#1:327\n152#1:328,2\n152#1:330,3\n165#1:333,3\n175#1:336,2\n*E\n"})
public final class OrderConfirmationDvicBannerView extends LinearLayoutCompat {

    @NotNull
    private static final String BLANK = " ";

    @NotNull
    private static final String DEFAULT_RULE_COLOR = "#4DFFFFFF";
    private static final int MARGIN_16 = 16;

    @NotNull
    private String analytics;

    @NotNull
    private OrderConfirmationDvicBannerLayoutBinding binding;

    @Nullable
    private DvicBannerContent dvicBannerContent;

    @Nullable
    private Listener listener;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/view/OrderConfirmationDvicBannerView$Companion;", "", "<init>", "()V", "DEFAULT_RULE_COLOR", "", "MARGIN_16", "", "BLANK", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/view/OrderConfirmationDvicBannerView$ElementType;", "", "<init>", "(Ljava/lang/String;I)V", "text", "rule", "image", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    private enum ElementType {
        text,
        rule,
        image;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ElementType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/view/OrderConfirmationDvicBannerView$ElementTypeFace;", "", "typeFace", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTypeFace", "()Ljava/lang/String;", "TWDCFont", "TWDCFontBlack", "TWDCFontMedium", "TWDCFontRoman", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    private enum ElementTypeFace {
        TWDCFont("InspireTWDC"),
        TWDCFontBlack("InspireTWDC Black"),
        TWDCFontMedium("InspireTWDC Medium"),
        TWDCFontRoman("InspireTWDC Roman");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String typeFace;

        ElementTypeFace(String str) {
            this.typeFace = str;
        }

        @NotNull
        public static EnumEntries<ElementTypeFace> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getTypeFace() {
            return this.typeFace;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/view/OrderConfirmationDvicBannerView$Listener;", "", "onDvicBannerClick", "", "url", "", "analytics", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface Listener {
        void onDvicBannerClick(@NotNull String url, @NotNull String analytics);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OrderConfirmationDvicBannerView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        OrderConfirmationDvicBannerLayoutBinding orderConfirmationDvicBannerLayoutBindingInflate = OrderConfirmationDvicBannerLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(orderConfirmationDvicBannerLayoutBindingInflate, "inflate(...)");
        this.binding = orderConfirmationDvicBannerLayoutBindingInflate;
        this.analytics = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addImage(final BannerElement image) {
        String src = image.getSrc();
        if (src == null || StringsKt.isBlank(src)) {
            return;
        }
        final ImageView imageView = new ImageView(getContext());
        LinearLayoutCompat.a aVar = new LinearLayoutCompat.a(-1, -2);
        aVar.setMargins(0, 0, 0, 0);
        imageView.setLayoutParams(aVar);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setFocusable(1);
        v.h().l(image.getSrc()).l(new h0() { // from class: com.disney.wdpro.sag.confirmation.view.OrderConfirmationDvicBannerView.addImage.1
            public void onBitmapFailed(Exception e, Drawable errorDrawable) {
            }

            public void onBitmapLoaded(Bitmap bitmap, v.e from) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                ImageView imageView2 = imageView;
                LinearLayoutCompat linearLayoutCompat = this;
                BannerElement bannerElement = image;
                ViewExtKt.m(imageView2, linearLayoutCompat.getWidth() / com.disney.wdpro.fnb.commons.util.b.a(bitmap));
                imageView2.setImageBitmap(bitmap);
                String alt = bannerElement.getAlt();
                imageView2.setImportantForAccessibility(1);
                imageView2.setContentDescription(imageView2.getContext().getString(R.string.scanngo_accessibility_image_link, alt));
                this.binding.confirmationDvicBannerContainer.addView(imageView);
            }

            public void onPrepareLoad(Drawable placeHolderDrawable) {
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addRule(BannerElement rule) {
        int color;
        Float floatOrNull;
        View view = new View(getContext());
        view.setImportantForAccessibility(2);
        LinearLayoutCompat.a aVar = new LinearLayoutCompat.a(toDimen(parseSizeOrDefault(rule.getWidth(), 60)), toDimen(parseSizeOrDefault(rule.getHeight(), 1)));
        aVar.setMargins(MARGIN_16, MARGIN_16, MARGIN_16, MARGIN_16);
        view.setLayoutParams(aVar);
        try {
            String color2 = rule.getColor();
            if (color2 == null) {
                color2 = DEFAULT_RULE_COLOR;
            }
            color = Color.parseColor(color2);
        } catch (IllegalArgumentException unused) {
            color = Color.parseColor(DEFAULT_RULE_COLOR);
        }
        view.setBackgroundColor(color);
        String alpha = rule.getAlpha();
        view.setAlpha((alpha == null || (floatOrNull = StringsKt.toFloatOrNull(alpha)) == null) ? 1.0f : floatOrNull.floatValue());
        this.binding.confirmationDvicBannerContainer.addView(view);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:56:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void addText(BannerElement text) {
        int childCount;
        String str;
        View childAt;
        TextView textView;
        CharSequence text2;
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext());
        linearLayoutCompat.setImportantForAccessibility(1);
        LinearLayoutCompat.a aVar = new LinearLayoutCompat.a(-2, -2);
        linearLayoutCompat.setOrientation(0);
        aVar.setMargins(MARGIN_16, 0, MARGIN_16, MARGIN_16);
        linearLayoutCompat.setLayoutParams(aVar);
        List<BannerElementValue> values = text.getValues();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            String value = ((BannerElementValue) obj).getValue();
            if (value != null && !StringsKt.isBlank(value)) {
                arrayList.add(obj);
            }
        }
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            BannerElementValue bannerElementValue = (BannerElementValue) obj2;
            if (i > 0) {
                linearLayoutCompat.addView(buildRowSeparatorTextView());
            }
            linearLayoutCompat.addView(buildElementTextView(bannerElementValue));
            i = i2;
        }
        List<BannerElementValue> values2 = text.getValues();
        Object obj3 = null;
        if ((values2 instanceof Collection) && values2.isEmpty()) {
            childCount = linearLayoutCompat.getChildCount();
            str = "";
            for (int i3 = 0; i3 < childCount; i3++) {
                linearLayoutCompat.getChildAt(i3).setImportantForAccessibility(2);
                childAt = linearLayoutCompat.getChildAt(i3);
                if (childAt instanceof TextView) {
                    textView = (TextView) childAt;
                } else {
                    textView = null;
                }
                if (textView != null) {
                    text2 = textView.getText();
                } else {
                    text2 = null;
                }
                str = str + ((Object) text2);
            }
            linearLayoutCompat.setFocusable(1);
            linearLayoutCompat.setContentDescription(str);
        } else {
            Iterator<T> it = values2.iterator();
            while (it.hasNext()) {
                String href = ((BannerElementValue) it.next()).getHref();
                if (href != null && !StringsKt.isBlank(href)) {
                    for (Object obj4 : text.getValues()) {
                        String href2 = ((BannerElementValue) obj4).getHref();
                        if (!(href2 == null || StringsKt.isBlank(href2))) {
                            obj3 = obj4;
                            break;
                        }
                    }
                    final BannerElementValue bannerElementValue2 = (BannerElementValue) obj3;
                    if (bannerElementValue2 != null) {
                        this.binding.confirmationDvicBannerContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.confirmation.view.b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                OrderConfirmationDvicBannerView.addText$lambda$3$0(this.a, bannerElementValue2, view);
                            }
                        });
                    }
                }
            }
            childCount = linearLayoutCompat.getChildCount();
            str = "";
            while (i3 < childCount) {
                linearLayoutCompat.getChildAt(i3).setImportantForAccessibility(2);
                childAt = linearLayoutCompat.getChildAt(i3);
                if (childAt instanceof TextView) {
                    textView = (TextView) childAt;
                } else {
                    textView = null;
                }
                if (textView != null) {
                    text2 = textView.getText();
                } else {
                    text2 = null;
                }
                str = str + ((Object) text2);
            }
            linearLayoutCompat.setFocusable(1);
            linearLayoutCompat.setContentDescription(str);
        }
        this.binding.confirmationDvicBannerContainer.addView(linearLayoutCompat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addText$lambda$3$0(OrderConfirmationDvicBannerView orderConfirmationDvicBannerView, BannerElementValue bannerElementValue, View view) {
        Listener listener = orderConfirmationDvicBannerView.listener;
        if (listener != null) {
            String href = bannerElementValue.getHref();
            if (href == null) {
                href = "";
            }
            listener.onDvicBannerClick(href, orderConfirmationDvicBannerView.analytics);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TextView buildElementTextView(final BannerElementValue textElement) {
        CharSequence charSequenceB;
        String value = textElement.getValue();
        if (value == null || StringsKt.isBlank(value)) {
            charSequenceB = "";
        } else {
            String value2 = textElement.getValue();
            int sizeOrDefault = parseSizeOrDefault(textElement.getFontSize(), 12);
            String href = textElement.getHref();
            charSequenceB = y.b(value2, sizeOrDefault, !(href == null || StringsKt.isBlank(href)));
        }
        TextView textView = new TextView(getContext());
        String fontSize = textElement.getFontSize();
        textView.setTextSize((fontSize != null ? Float.parseFloat(fontSize) : 12.0f) * textView.getResources().getConfiguration().fontScale);
        String href2 = textElement.getHref();
        if (href2 != null && !StringsKt.isBlank(href2)) {
            textView.setPaintFlags(8);
        }
        textView.setGravity(17);
        textView.setText(y.m(charSequenceB.toString()));
        textView.setImportantForAccessibility(1);
        textView.setFocusable(1);
        String fontColor = textElement.getFontColor();
        int color = -1;
        if (fontColor != null && fontColor.length() != 0) {
            try {
                color = Color.parseColor(textElement.getFontColor());
            } catch (IllegalArgumentException unused) {
            }
        }
        textView.setTextColor(color);
        textView.setLayoutParams(new LinearLayoutCompat.a(-2, -2));
        textView.setTypeface(getTextTypeface(textElement.getFontName()));
        String href3 = textElement.getHref();
        if (href3 == null || StringsKt.isBlank(href3)) {
            textView.setContentDescription(charSequenceB);
        } else {
            textView.setFocusable(1);
            textView.setContentDescription(textView.getContext().getString(R.string.scanngo_accessibility_link, charSequenceB));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.confirmation.view.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OrderConfirmationDvicBannerView.buildElementTextView$lambda$0$0(this.a, textElement, view);
                }
            });
        }
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildElementTextView$lambda$0$0(OrderConfirmationDvicBannerView orderConfirmationDvicBannerView, BannerElementValue bannerElementValue, View view) {
        Listener listener = orderConfirmationDvicBannerView.listener;
        if (listener != null) {
            listener.onDvicBannerClick(bannerElementValue.getHref(), orderConfirmationDvicBannerView.analytics);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TextView buildRowSeparatorTextView() {
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setText(" ");
        textView.setImportantForAccessibility(2);
        textView.setFocusable(0);
        textView.setLayoutParams(new LinearLayoutCompat.a(-2, -2));
        return textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Typeface getTextTypeface(String fontName) {
        if (fontName == null || StringsKt.isBlank(fontName)) {
            DvicBannerContent dvicBannerContent = this.dvicBannerContent;
            fontName = dvicBannerContent != null ? dvicBannerContent.getFontName() : null;
            if (fontName == null) {
                fontName = "";
            }
        }
        if (Intrinsics.areEqual(fontName, ElementTypeFace.TWDCFont.getTypeFace())) {
            Typeface typefaceE = com.disney.wdpro.support.font.a.e(getContext());
            Intrinsics.checkNotNullExpressionValue(typefaceE, "getTWDCFontLightTypeface(...)");
            return typefaceE;
        }
        if (Intrinsics.areEqual(fontName, ElementTypeFace.TWDCFontRoman.getTypeFace())) {
            Typeface typefaceG = com.disney.wdpro.support.font.a.g(getContext());
            Intrinsics.checkNotNullExpressionValue(typefaceG, "getTWDCFontRomanTypeface(...)");
            return typefaceG;
        }
        if (Intrinsics.areEqual(fontName, ElementTypeFace.TWDCFontBlack.getTypeFace())) {
            Typeface typefaceC = com.disney.wdpro.support.font.a.c(getContext());
            Intrinsics.checkNotNullExpressionValue(typefaceC, "getTWDCFontBlack900Typeface(...)");
            return typefaceC;
        }
        if (Intrinsics.areEqual(fontName, ElementTypeFace.TWDCFontMedium.getTypeFace())) {
            Typeface typefaceF = com.disney.wdpro.support.font.a.f(getContext());
            Intrinsics.checkNotNullExpressionValue(typefaceF, "getTWDCFontMediumTypeface(...)");
            return typefaceF;
        }
        Typeface typefaceF2 = com.disney.wdpro.support.font.a.f(getContext());
        Intrinsics.checkNotNullExpressionValue(typefaceF2, "getTWDCFontMediumTypeface(...)");
        return typefaceF2;
    }

    private final int parseSizeOrDefault(String size, int i) {
        if (size != null && !StringsKt.isBlank(size)) {
            try {
                return Integer.parseInt(size);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int toDimen(int i) {
        return (int) TypedValue.applyDimension(2, i, getContext().getResources().getDisplayMetrics());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initViews(@Nullable DvicBannerContent model) {
        List<BannerElement> bannerElements;
        int color;
        this.dvicBannerContent = model;
        this.binding.confirmationDvicBannerContainer.removeAllViews();
        if (model == null || (bannerElements = model.getBannerElements()) == null || bannerElements.isEmpty()) {
            ViewExtKt.i(this.binding.confirmationDvicBannerContainer);
            return;
        }
        String analytics = model.getAnalytics();
        if (analytics == null) {
            analytics = "";
        }
        this.analytics = analytics;
        String backgroundColor = model.getBackgroundColor();
        if (backgroundColor != null && !StringsKt.isBlank(backgroundColor)) {
            LinearLayoutCompat linearLayoutCompat = this.binding.confirmationDvicBannerContainer;
            try {
                color = Color.parseColor(model.getBackgroundColor());
            } catch (IllegalArgumentException unused) {
                color = androidx.core.content.a.getColor(getContext(), R.color.scanngo_confirmation_dvic_banner_confirmation);
            }
            linearLayoutCompat.setBackgroundColor(color);
        }
        for (BannerElement bannerElement : model.getBannerElements()) {
            String type = bannerElement.getType();
            if (type != null) {
                int iHashCode = type.hashCode();
                if (iHashCode != 3512060) {
                    if (iHashCode != 3556653) {
                        if (iHashCode == 100313435 && type.equals("image")) {
                            addImage(bannerElement);
                        }
                    } else if (type.equals("text")) {
                        addText(bannerElement);
                    }
                } else if (type.equals("rule")) {
                    addRule(bannerElement);
                }
            }
        }
        ViewExtKt.j(this.binding.confirmationDvicBannerContainer);
    }

    public final void setListener(@NotNull Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OrderConfirmationDvicBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        OrderConfirmationDvicBannerLayoutBinding orderConfirmationDvicBannerLayoutBindingInflate = OrderConfirmationDvicBannerLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(orderConfirmationDvicBannerLayoutBindingInflate, "inflate(...)");
        this.binding = orderConfirmationDvicBannerLayoutBindingInflate;
        this.analytics = "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OrderConfirmationDvicBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OrderConfirmationDvicBannerLayoutBinding orderConfirmationDvicBannerLayoutBindingInflate = OrderConfirmationDvicBannerLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(orderConfirmationDvicBannerLayoutBindingInflate, "inflate(...)");
        this.binding = orderConfirmationDvicBannerLayoutBindingInflate;
        this.analytics = "";
    }
}
