package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailModuleWaitTimesFastPassReturnTimesBinding implements ViewBinding {
    public final LinearLayout finderDetailFastpassContainer;
    public final TextView finderDetailFastpassErrorMessage;
    public final TextView finderDetailFastpassHeader;
    public final TextView finderDetailFastpassSubjectAvailability;
    public final TextView finderDetailFastpassTimes;
    private final LinearLayout rootView;

    private FinderDetailModuleWaitTimesFastPassReturnTimesBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.finderDetailFastpassContainer = linearLayout2;
        this.finderDetailFastpassErrorMessage = textView;
        this.finderDetailFastpassHeader = textView2;
        this.finderDetailFastpassSubjectAvailability = textView3;
        this.finderDetailFastpassTimes = textView4;
    }

    public static FinderDetailModuleWaitTimesFastPassReturnTimesBinding bind(View view) {
        int i = R.id.finder_detail_fastpass_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.finder_detail_fastpass_error_message;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.finder_detail_fastpass_header;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.finder_detail_fastpass_subject_availability;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.finder_detail_fastpass_times;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            return new FinderDetailModuleWaitTimesFastPassReturnTimesBinding((LinearLayout) view, linearLayout, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailModuleWaitTimesFastPassReturnTimesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailModuleWaitTimesFastPassReturnTimesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_module_wait_times_fast_pass_return_times, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
