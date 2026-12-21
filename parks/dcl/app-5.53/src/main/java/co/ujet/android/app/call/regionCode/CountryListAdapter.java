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
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lco/ujet/android/app/call/regionCode/CountryListAdapter;", "Landroid/widget/ArrayAdapter;", "Lco/ujet/android/app/call/regionCode/Country;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CountryListAdapter extends ArrayAdapter<Country> {
    public final UjetStyle a;
    public final Function1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountryListAdapter(FragmentActivity fragmentActivity, UjetStyle ujetStyle, ArrayList arrayList, Function1 function1) {
        super((Context) fragmentActivity, 0, (List) new ArrayList(arrayList));
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(arrayList, "countries");
        Intrinsics.checkNotNullParameter(function1, "dividerHeightCalculator");
        this.a = ujetStyle;
        this.b = function1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        return getItem(i) == null ? 0 : 1;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        this.b.invoke(Integer.valueOf(i));
        Country item = getItem(i);
        if (item == null) {
            if (view != null) {
                return view;
            }
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ujet_view_country_list_divider, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(la…t_divider, parent, false)");
            return viewInflate;
        }
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.ujet_view_country_list_item, viewGroup, false);
        }
        TextView textView = (TextView) view.findViewById(R.id.country_name);
        UjetStyle ujetStyle = this.a;
        Intrinsics.checkNotNullExpressionValue(textView, "countryNameTextView");
        UjetViewStyler.stylePrimaryText(ujetStyle, textView);
        UjetViewStyler.overrideTypeface(this.a, textView);
        textView.setText(item.b());
        AccessibilityUtil.INSTANCE.overrideContentDescription(textView, item.b);
        TextView textView2 = (TextView) view.findViewById(R.id.country_code);
        UjetStyle ujetStyle2 = this.a;
        Intrinsics.checkNotNullExpressionValue(textView2, "countryCodeTextView");
        UjetViewStyler.stylePrimaryText(ujetStyle2, textView2);
        UjetViewStyler.overrideTypeface(this.a, textView2);
        textView2.setText(item.c);
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.main_container);
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        Context context = constraintLayoutFindViewById.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context) && Degrees.b(Degrees.a(constraintLayoutFindViewById.getContext()))) {
            Context context2 = constraintLayoutFindViewById.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            int iDpToPx = (int) DesignUtil.dpToPx(context2, 10);
            Context context3 = constraintLayoutFindViewById.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            int iDpToPx2 = (int) DesignUtil.dpToPx(context3, 13);
            Context context4 = constraintLayoutFindViewById.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "context");
            int iDpToPx3 = (int) DesignUtil.dpToPx(context4, 10);
            Context context5 = constraintLayoutFindViewById.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "context");
            constraintLayoutFindViewById.setPadding(iDpToPx, iDpToPx2, iDpToPx3, (int) DesignUtil.dpToPx(context5, 13));
        }
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 2;
    }
}
