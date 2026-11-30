package com.disney.wdpro.my_plans_ui.decorator;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.util.MyPlansAccessibilityUtils;
import com.disney.wdpro.support.widget.b;
import com.google.common.base.y;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes10.dex */
public final class ViewHolderUtils {
    private ViewHolderUtils() {
    }

    public static void addAttribute(ViewGroup viewGroup, Context context, String str, String str2) {
        viewGroup.addView(createCardExtraItem(context, str, str2, false));
    }

    public static void addAttributeWithSeparator(ViewGroup viewGroup, Context context, String str, String str2) {
        viewGroup.addView(LayoutInflater.from(context).inflate(R.layout.view_separator, viewGroup, false));
        viewGroup.addView(createCardExtraItem(context, str, str2, false));
    }

    public static void addExtraView(LinearLayout linearLayout, View view) {
        linearLayout.addView(view);
    }

    public static void addNumericAttribute(ViewGroup viewGroup, Context context, String str, String str2) {
        viewGroup.addView(createCardExtraItem(context, str, str2, true));
    }

    private static View createCardExtraItem(Context context, String str, String str2, boolean z) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_my_plans_card_itinerary_items_extras, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_itinerary_card_attribute);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_itinerary_card_attribute_value);
        textView.setText(str);
        textView2.setText(str2);
        if (z) {
            textView2.setContentDescription(MyPlansAccessibilityUtils.readNumberByDigits(str2));
        }
        return viewInflate;
    }

    public static View getViewInflated(Context context, int i) {
        return LayoutInflater.from(context).inflate(i, (ViewGroup) null);
    }

    public static void setAvatarImage(ImageView imageView, String str) {
        if (y.b(str)) {
            imageView.setImageResource(R.drawable.defaut_avatar_selector);
        } else {
            Picasso.get().load(str).transform(new b()).placeholder(R.drawable.defaut_avatar_selector).into(imageView);
        }
    }

    public static void setText(TextView textView, String str) {
        if (y.b(str)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }
}
