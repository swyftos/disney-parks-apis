package com.disney.wdpro.general_ticket_sales_ui.ui.providers;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.BrickTitleCreator;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.google.common.base.w;
import com.google.common.base.y;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.Calendar;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class GeneralBrickTitleCreator implements BrickTitleCreator {
    private static final int NO_RESOURCE = -1;
    private static final String TITLE_DATE_FORMAT = "MMMM dd";
    private static final HashMap<Integer, TitleUIAttributes> FRONT_TITLE_STYLES = createFrontBrickTitleStyles();
    private static final HashMap<Integer, TitleUIAttributes> BACK_TITLE_STYLES = createBackBrickTitleStyles();
    private static final HashMap<Integer, TitleUIAttributes> BELOW_OF_THE_BRICK_STYLES = createBelowOfBrickTitleStyles();

    /* JADX INFO: renamed from: com.disney.wdpro.general_ticket_sales_ui.ui.providers.GeneralBrickTitleCreator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$base_sales_ui_lib$ui$providers$BrickTitleCreator$BrickSection;

        static {
            int[] iArr = new int[BrickTitleCreator.BrickSection.values().length];
            $SwitchMap$com$disney$wdpro$base_sales_ui_lib$ui$providers$BrickTitleCreator$BrickSection = iArr;
            try {
                iArr[BrickTitleCreator.BrickSection.FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_sales_ui_lib$ui$providers$BrickTitleCreator$BrickSection[BrickTitleCreator.BrickSection.BACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_sales_ui_lib$ui$providers$BrickTitleCreator$BrickSection[BrickTitleCreator.BrickSection.BELOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class GeneralTitleSubCaptionViewHolder {
        TextView ticketTitleBullet;
        TextView ticketTitleSubCaption;

        private GeneralTitleSubCaptionViewHolder() {
        }
    }

    private static class GeneralTitleViewHolder {
        TextView numberOfDaysTextItem;
        BrickTitleCreator.BrickSection ticketBrickSection;
        TextView ticketNameTextItem;
        View ticketTitleLineSeparator;
        LinearLayout ticketTitleSubCaptionContainer;

        private GeneralTitleViewHolder() {
        }
    }

    private static final class TitleUIAttributes {
        int colorResId;
        int styleResId;

        private TitleUIAttributes(int i, int i2) {
            this.styleResId = i;
            this.colorResId = i2;
        }
    }

    private static HashMap<Integer, TitleUIAttributes> createBackBrickTitleStyles() {
        HashMap<Integer, TitleUIAttributes> mapT = q1.t();
        Integer numValueOf = Integer.valueOf(R.id.ticket_number_of_days_text_item);
        int i = R.style.TWDCFont_Light_C2_W;
        int i2 = NO_RESOURCE;
        mapT.put(numValueOf, new TitleUIAttributes(i, i2));
        mapT.put(Integer.valueOf(R.id.ticket_name_text_item), new TitleUIAttributes(R.style.TWDCFont_Heavy_H1H_W, i2));
        mapT.put(Integer.valueOf(R.id.title_subcaption_text_bullet), new TitleUIAttributes(R.style.TWDCFont_Heavy_C1_W, i2));
        mapT.put(Integer.valueOf(R.id.title_subcaption_text_content), new TitleUIAttributes(R.style.TWDCFont_Heavy_C1_W, i2));
        mapT.put(Integer.valueOf(R.id.title_line_separator), new TitleUIAttributes(i2, R.drawable.ts_divider_white));
        return mapT;
    }

    private static HashMap<Integer, TitleUIAttributes> createBelowOfBrickTitleStyles() {
        HashMap<Integer, TitleUIAttributes> mapT = q1.t();
        mapT.put(Integer.valueOf(R.id.ticket_number_of_days_text_item), new TitleUIAttributes(R.style.TWDCFont_Light_C2, R.color.snowball_native_blue));
        mapT.put(Integer.valueOf(R.id.ticket_name_text_item), new TitleUIAttributes(R.style.TWDCFont_Roman_H1, R.color.snowball_native_blue));
        mapT.put(Integer.valueOf(R.id.title_subcaption_text_bullet), new TitleUIAttributes(R.style.TWDCFont_Light_C2, R.color.snowball_native_blue));
        mapT.put(Integer.valueOf(R.id.title_subcaption_text_content), new TitleUIAttributes(R.style.TWDCFont_Light_C2, R.color.snowball_native_blue));
        mapT.put(Integer.valueOf(R.id.title_line_separator), new TitleUIAttributes(NO_RESOURCE, R.color.snowball_native_blue));
        return mapT;
    }

    private static HashMap<Integer, TitleUIAttributes> createFrontBrickTitleStyles() {
        HashMap<Integer, TitleUIAttributes> mapT = q1.t();
        mapT.put(Integer.valueOf(R.id.ticket_number_of_days_text_item), new TitleUIAttributes(R.style.TWDCFont_Light_C2, R.drawable.ts_park_name_color_selector));
        mapT.put(Integer.valueOf(R.id.ticket_name_text_item), new TitleUIAttributes(R.style.TWDCFont_Roman_H1, R.drawable.ts_park_name_color_selector));
        mapT.put(Integer.valueOf(R.id.title_subcaption_text_bullet), new TitleUIAttributes(R.style.TWDCFont_Light_C2, R.drawable.ts_card_text_color_selector));
        mapT.put(Integer.valueOf(R.id.title_subcaption_text_content), new TitleUIAttributes(R.style.TWDCFont_Light_C2, R.drawable.ts_card_text_color_selector));
        mapT.put(Integer.valueOf(R.id.title_line_separator), new TitleUIAttributes(NO_RESOURCE, R.drawable.ts_card_line_color_selector));
        return mapT;
    }

    private View createSubCaptionView(LayoutInflater layoutInflater, BrickTitleCreator.BrickSection brickSection) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_brick_bullet_description, (ViewGroup) null, false);
        GeneralTitleSubCaptionViewHolder generalTitleSubCaptionViewHolder = new GeneralTitleSubCaptionViewHolder();
        generalTitleSubCaptionViewHolder.ticketTitleBullet = (TextView) viewInflate.findViewById(R.id.title_subcaption_text_bullet);
        generalTitleSubCaptionViewHolder.ticketTitleSubCaption = (TextView) viewInflate.findViewById(R.id.title_subcaption_text_content);
        setStyleToTextView(brickSection, generalTitleSubCaptionViewHolder.ticketTitleBullet, R.id.title_subcaption_text_bullet);
        setStyleToTextView(brickSection, generalTitleSubCaptionViewHolder.ticketTitleSubCaption, R.id.title_subcaption_text_content);
        viewInflate.setTag(generalTitleSubCaptionViewHolder);
        return viewInflate;
    }

    private void populateNumberOfDays(GeneralTitleViewHolder generalTitleViewHolder, String str) {
        if (y.b(str)) {
            generalTitleViewHolder.numberOfDaysTextItem.setVisibility(8);
        } else {
            generalTitleViewHolder.numberOfDaysTextItem.setText(str);
        }
    }

    private void populateSubCaption(ViewGroup viewGroup, StringBuilder sb, String str, BrickTitleCreator.BrickSection brickSection, boolean z) {
        if (y.b(str)) {
            viewGroup.setVisibility(8);
            return;
        }
        Context context = viewGroup.getContext();
        viewGroup.setVisibility(0);
        String string = context.getString(R.string.ticket_sales_bullet_separator);
        for (String str2 : n1.j(w.g(string).h(str))) {
            View viewCreateSubCaptionView = createSubCaptionView((LayoutInflater) context.getSystemService("layout_inflater"), brickSection);
            ((GeneralTitleSubCaptionViewHolder) viewCreateSubCaptionView.getTag()).ticketTitleSubCaption.setText(str2);
            viewGroup.addView(viewCreateSubCaptionView);
        }
        viewGroup.setContentDescription(str.replace(string, System.lineSeparator()));
        if (z) {
            sb.append(str.replace(context.getString(R.string.ticket_sales_accessibility_fastpass_name), context.getString(R.string.ticket_sales_accessibility_fastpass_name_divided)));
            sb.append(context.getString(R.string.ticket_sales_newline));
        }
    }

    private void populateTicketTitle(GeneralTitleViewHolder generalTitleViewHolder, Spanned spanned) {
        if (spanned == null || spanned.length() <= 0) {
            generalTitleViewHolder.ticketNameTextItem.setVisibility(8);
        } else {
            generalTitleViewHolder.ticketNameTextItem.setText(spanned);
        }
    }

    private void setSeparatorVisibility(GeneralTitleViewHolder generalTitleViewHolder) {
        if (generalTitleViewHolder.ticketTitleSubCaptionContainer.getVisibility() == 0) {
            generalTitleViewHolder.ticketTitleLineSeparator.setVisibility(0);
        } else {
            generalTitleViewHolder.ticketTitleLineSeparator.setVisibility(8);
        }
    }

    private void setStyleToLine(BrickTitleCreator.BrickSection brickSection, View view, int i) {
        if (brickSection == BrickTitleCreator.BrickSection.FRONT) {
            setViewBackgroundColor(view, FRONT_TITLE_STYLES.get(Integer.valueOf(i)));
        } else {
            setViewBackgroundColor(view, BACK_TITLE_STYLES.get(Integer.valueOf(i)));
        }
    }

    private void setStyleToTextView(BrickTitleCreator.BrickSection brickSection, TextView textView, int i) {
        int i2 = AnonymousClass1.$SwitchMap$com$disney$wdpro$base_sales_ui_lib$ui$providers$BrickTitleCreator$BrickSection[brickSection.ordinal()];
        if (i2 == 1) {
            setTextAppearance(textView, FRONT_TITLE_STYLES.get(Integer.valueOf(i)));
            return;
        }
        if (i2 == 2) {
            setTextAppearance(textView, BACK_TITLE_STYLES.get(Integer.valueOf(i)));
        } else {
            if (i2 == 3) {
                setTextAppearance(textView, BELOW_OF_THE_BRICK_STYLES.get(Integer.valueOf(i)));
                return;
            }
            throw new UnsupportedOperationException(BrickTitleCreator.BrickSection.class.getSimpleName() + " not handled");
        }
    }

    private void setTextAppearance(TextView textView, TitleUIAttributes titleUIAttributes) {
        int i = titleUIAttributes.styleResId;
        if (i > NO_RESOURCE) {
            textView.setTextAppearance(i);
        }
        if (titleUIAttributes.colorResId > NO_RESOURCE) {
            textView.setTextColor(androidx.core.content.a.getColorStateList(textView.getContext(), titleUIAttributes.colorResId));
        }
    }

    private void setViewBackgroundColor(View view, TitleUIAttributes titleUIAttributes) {
        if (titleUIAttributes.colorResId > NO_RESOURCE) {
            view.setBackground(view.getContext().getDrawable(titleUIAttributes.colorResId));
        }
    }

    public View createTitleView(LayoutInflater layoutInflater, ViewGroup viewGroup, BrickTitleCreator.BrickSection brickSection) {
        GeneralTitleViewHolder generalTitleViewHolder = new GeneralTitleViewHolder();
        View viewInflate = layoutInflater.inflate(R.layout.general_ticket_brick_title, viewGroup, false);
        generalTitleViewHolder.numberOfDaysTextItem = (TextView) viewInflate.findViewById(R.id.ticket_number_of_days_text_item);
        generalTitleViewHolder.ticketNameTextItem = (TextView) viewInflate.findViewById(R.id.ticket_name_text_item);
        generalTitleViewHolder.ticketTitleSubCaptionContainer = (LinearLayout) viewInflate.findViewById(R.id.title_subcaption_container);
        generalTitleViewHolder.ticketTitleLineSeparator = viewInflate.findViewById(R.id.title_line_separator);
        generalTitleViewHolder.ticketBrickSection = brickSection;
        setStyleToTextView(brickSection, generalTitleViewHolder.numberOfDaysTextItem, R.id.ticket_number_of_days_text_item);
        setStyleToTextView(brickSection, generalTitleViewHolder.ticketNameTextItem, R.id.ticket_name_text_item);
        setStyleToLine(brickSection, generalTitleViewHolder.ticketTitleLineSeparator, R.id.title_line_separator);
        viewInflate.setTag(generalTitleViewHolder);
        return viewInflate;
    }

    public void populatePopulateBelowTheBrickContent(ViewGroup viewGroup, StringBuilder sb, SelectedTicketProducts selectedTicketProducts, boolean z) {
        DisplayNames displayNames = (DisplayNames) selectedTicketProducts.getTicketDisplayNames().c();
        if (displayNames.getTicketTitle().d()) {
            populateSubCaption(viewGroup, sb, ((DisplayNames.TicketTitle) displayNames.getTicketTitle().c()).getSubCaption(DisplayNameMap.Type.PLAIN_TEXT), BrickTitleCreator.BrickSection.BELOW, z);
        }
    }

    public void populateTitleView(View view, StringBuilder sb, SelectedTicketProducts selectedTicketProducts, boolean z, boolean z2) {
        Spanned spannedFromHtml;
        String caption;
        String subCaption;
        GeneralBrickTitleCreator generalBrickTitleCreator;
        GeneralTitleViewHolder generalTitleViewHolder = (GeneralTitleViewHolder) view.getTag();
        DisplayNames displayNames = (DisplayNames) selectedTicketProducts.getTicketDisplayNames().c();
        Context context = view.getContext();
        if (displayNames.getTicketTitle().d()) {
            DisplayNames.TicketTitle ticketTitle = (DisplayNames.TicketTitle) displayNames.getTicketTitle().c();
            spannedFromHtml = Html.fromHtml(ticketTitle.getTitle(DisplayNameMap.Type.HTML));
            if (selectedTicketProducts.getProductCategoryType() == ProductCategoryType.MAX_PASS && selectedTicketProducts.getResponseDateTime().d()) {
                spannedFromHtml = (Spanned) TextUtils.concat(spannedFromHtml, context.getString(R.string.ticket_sales_non_breaking_space), DateFormat.format(TITLE_DATE_FORMAT, ((Calendar) selectedTicketProducts.getResponseDateTime().h()).getTime()));
            }
            DisplayNameMap.Type type = DisplayNameMap.Type.PLAIN_TEXT;
            caption = ticketTitle.getCaption(type);
            subCaption = ticketTitle.getSubCaption(type);
        } else {
            spannedFromHtml = null;
            caption = null;
            subCaption = null;
        }
        populateNumberOfDays(generalTitleViewHolder, caption);
        populateTicketTitle(generalTitleViewHolder, spannedFromHtml);
        if (z) {
            generalBrickTitleCreator = this;
        } else {
            generalBrickTitleCreator = this;
            generalBrickTitleCreator.populateSubCaption(generalTitleViewHolder.ticketTitleSubCaptionContainer, sb, subCaption, generalTitleViewHolder.ticketBrickSection, true);
        }
        generalBrickTitleCreator.setSeparatorVisibility(generalTitleViewHolder);
    }
}
