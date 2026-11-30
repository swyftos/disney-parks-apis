package com.disney.wdpro.photopass_plus.accessibility;

import android.content.Context;
import android.text.Spanned;
import com.disney.wdpro.base_sales_ui_lib.utils.DisplayPriceFormatter;
import com.disney.wdpro.photopass_plus.R;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 !2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000bJ\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0006\u0010\u001a\u001a\u00020\u0000J\u0012\u0010\u001b\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u001d\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0002J\u001a\u0010\u001e\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J\u0006\u0010 \u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00060\u0007j\u0002`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/photopass_plus/accessibility/FrontBrickItemContentDescriptionBuilder;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "stringBuilder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "brickValues", "", "", "appendProductName", "name", "Landroid/text/Spanned;", "appendProductCaption", "caption", "appendProductSubCaption", "subCaption", "appendPositionInList", "positionInList", "appendCaptureDate", "date", "appendPrice", PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PRICE, "Lcom/disney/wdpro/ticket_sales_base_lib/business/Price;", "appendButtonSuffix", "appendWithCommaSeparator", "text", "appendWithSpaceSeparator", "appendStringWithSeparator", "separator", "build", "Companion", "photopass-plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FrontBrickItemContentDescriptionBuilder {

    @NotNull
    private static final String CAPTURE_DATE_KEY = "CAPTURE_DATE";

    @NotNull
    private static final String POSITION_IN_LIST_KEY = "POSITION_IN_LIST";

    @NotNull
    private static final String PRODUCT_CAPTION_KEY = "PRODUCT_CAPTION";

    @NotNull
    private static final String PRODUCT_NAME_KEY = "PRODUCT_NAME";

    @NotNull
    private static final String PRODUCT_SUBCAPTION_KEY = "PRODUCT_SUBCAPTION";

    @NotNull
    private static final String SUFFIX_KEY = "SUFFIX";

    @NotNull
    private static final String TOTAL_PRICE_KEY = "TOTAL_PRICE";

    @NotNull
    private final Map<String, String> brickValues;

    @NotNull
    private final Context context;

    @NotNull
    private final StringBuilder stringBuilder;

    public FrontBrickItemContentDescriptionBuilder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.stringBuilder = new StringBuilder();
        this.brickValues = new HashMap();
    }

    private final FrontBrickItemContentDescriptionBuilder appendStringWithSeparator(String text, String separator) {
        if (text != null && text.length() != 0) {
            if (this.stringBuilder.length() > 0) {
                this.stringBuilder.append(separator);
            }
            this.stringBuilder.append(text);
        }
        return this;
    }

    private final FrontBrickItemContentDescriptionBuilder appendWithCommaSeparator(String text) {
        return appendStringWithSeparator(text, ", ");
    }

    private final FrontBrickItemContentDescriptionBuilder appendWithSpaceSeparator(String text) {
        return appendStringWithSeparator(text, " ");
    }

    @NotNull
    public final FrontBrickItemContentDescriptionBuilder appendButtonSuffix() {
        String string = this.context.getString(R.string.photo_pass_plus_button_suffix_accessibility);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.brickValues.put(SUFFIX_KEY, string);
        return this;
    }

    @NotNull
    public final FrontBrickItemContentDescriptionBuilder appendCaptureDate(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.brickValues.put(CAPTURE_DATE_KEY, date);
        return this;
    }

    @NotNull
    public final FrontBrickItemContentDescriptionBuilder appendPositionInList(@NotNull String positionInList) {
        Intrinsics.checkNotNullParameter(positionInList, "positionInList");
        this.brickValues.put(POSITION_IN_LIST_KEY, positionInList);
        return this;
    }

    @NotNull
    public final FrontBrickItemContentDescriptionBuilder appendPrice(@Nullable Price price) {
        String string = this.context.getString(R.string.photo_pass_plus_brick_total_price_accessibility, DisplayPriceFormatter.formatDisplayPrice(price).toString());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.brickValues.put(TOTAL_PRICE_KEY, string);
        return this;
    }

    @NotNull
    public final FrontBrickItemContentDescriptionBuilder appendProductCaption(@Nullable Spanned caption) {
        String string = this.context.getString(R.string.photo_pass_plus_brick_caption_accessibility, caption);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.brickValues.put(PRODUCT_CAPTION_KEY, string);
        return this;
    }

    @NotNull
    public final FrontBrickItemContentDescriptionBuilder appendProductName(@NotNull Spanned name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.brickValues.put(PRODUCT_NAME_KEY, name.toString());
        return this;
    }

    @NotNull
    public final FrontBrickItemContentDescriptionBuilder appendProductSubCaption(@NotNull Spanned subCaption) {
        Intrinsics.checkNotNullParameter(subCaption, "subCaption");
        this.brickValues.put(PRODUCT_SUBCAPTION_KEY, subCaption.toString());
        return this;
    }

    @NotNull
    public final String build() {
        appendWithCommaSeparator(this.brickValues.get(POSITION_IN_LIST_KEY));
        appendWithCommaSeparator(this.brickValues.get(PRODUCT_CAPTION_KEY));
        appendWithSpaceSeparator(this.brickValues.get(PRODUCT_NAME_KEY));
        appendWithCommaSeparator(this.brickValues.get(CAPTURE_DATE_KEY));
        appendWithCommaSeparator(this.brickValues.get(PRODUCT_SUBCAPTION_KEY));
        appendWithCommaSeparator(this.brickValues.get(TOTAL_PRICE_KEY));
        appendWithCommaSeparator(this.brickValues.get(SUFFIX_KEY));
        String string = this.stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
