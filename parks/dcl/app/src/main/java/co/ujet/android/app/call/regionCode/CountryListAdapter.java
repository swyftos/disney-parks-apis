package co.ujet.android.app.call.regionCode;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lco/ujet/android/app/call/regionCode/CountryListAdapter;", "Landroid/widget/ArrayAdapter;", "Lco/ujet/android/app/call/regionCode/Country;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CountryListAdapter extends ArrayAdapter<Country> {
    public final UjetStyle a;
    public final Function1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountryListAdapter(FragmentActivity context, UjetStyle ujetStyle, ArrayList countries, Function1 dividerHeightCalculator) {
        super(context, 0, new ArrayList(countries));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(countries, "countries");
        Intrinsics.checkNotNullParameter(dividerHeightCalculator, "dividerHeightCalculator");
        this.a = ujetStyle;
        this.b = dividerHeightCalculator;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        return getItem(i) == null ? 0 : 1;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.b.invoke(Integer.valueOf(i));
        Country item = getItem(i);
        if (item == null) {
            if (view != null) {
                return view;
            }
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ujet_view_country_list_divider, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(la…t_divider, parent, false)");
            return viewInflate;
        }
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.ujet_view_country_list_item, parent, false);
        }
        TextView countryNameTextView = (TextView) view.findViewById(R.id.country_name);
        UjetStyle ujetStyle = this.a;
        Intrinsics.checkNotNullExpressionValue(countryNameTextView, "countryNameTextView");
        UjetViewStyler.stylePrimaryText(ujetStyle, countryNameTextView);
        UjetViewStyler.overrideTypeface(this.a, countryNameTextView);
        countryNameTextView.setText(item.b());
        AccessibilityUtil.INSTANCE.overrideContentDescription(countryNameTextView, item.b);
        TextView countryCodeTextView = (TextView) view.findViewById(R.id.country_code);
        UjetStyle ujetStyle2 = this.a;
        Intrinsics.checkNotNullExpressionValue(countryCodeTextView, "countryCodeTextView");
        UjetViewStyler.stylePrimaryText(ujetStyle2, countryCodeTextView);
        UjetViewStyler.overrideTypeface(this.a, countryCodeTextView);
        countryCodeTextView.setText(item.c);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.main_container);
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        Context context = constraintLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context) && Degrees.b(Degrees.a(constraintLayout.getContext()))) {
            Context context2 = constraintLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            int iDpToPx = (int) DesignUtil.dpToPx(context2, 10);
            Context context3 = constraintLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            int iDpToPx2 = (int) DesignUtil.dpToPx(context3, 13);
            Context context4 = constraintLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "context");
            int iDpToPx3 = (int) DesignUtil.dpToPx(context4, 10);
            Context context5 = constraintLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "context");
            constraintLayout.setPadding(iDpToPx, iDpToPx2, iDpToPx3, (int) DesignUtil.dpToPx(context5, 13));
        }
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 2;
    }
}
