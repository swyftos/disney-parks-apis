package b50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.recommender.core.di.Slider;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class i0 implements s9.a {
    public final TextView endTime;
    public final FrameLayout endTimeAccessibility;
    private final LinearLayoutCompat rootView;
    public final ConstraintLayout selectTimeItem;
    public final Group sliderGroup;
    public final Slider sliderView;
    public final TextView startTime;
    public final FrameLayout startTimeAccessibility;
    public final LinearLayoutCompat timePeriod;
    public final FrameLayout timeSliderText;

    private i0(LinearLayoutCompat linearLayoutCompat, TextView textView, FrameLayout frameLayout, ConstraintLayout constraintLayout, Group group, Slider slider, TextView textView2, FrameLayout frameLayout2, LinearLayoutCompat linearLayoutCompat2, FrameLayout frameLayout3) {
        this.rootView = linearLayoutCompat;
        this.endTime = textView;
        this.endTimeAccessibility = frameLayout;
        this.selectTimeItem = constraintLayout;
        this.sliderGroup = group;
        this.sliderView = slider;
        this.startTime = textView2;
        this.startTimeAccessibility = frameLayout2;
        this.timePeriod = linearLayoutCompat2;
        this.timeSliderText = frameLayout3;
    }

    public static i0 a(View view) {
        ConstraintLayout constraintLayoutA;
        Group groupA;
        int i = b40.f.end_time;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = b40.f.end_time_accessibility;
            FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
            if (frameLayout != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.select_time_item))) != null && (groupA = s9.b.a(view, (i = b40.f.slider_group))) != null) {
                i = b40.f.slider_view;
                Slider slider = (Slider) s9.b.a(view, i);
                if (slider != null) {
                    i = b40.f.start_time;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        i = b40.f.start_time_accessibility;
                        FrameLayout frameLayout2 = (FrameLayout) s9.b.a(view, i);
                        if (frameLayout2 != null) {
                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
                            i = b40.f.time_slider_text;
                            FrameLayout frameLayout3 = (FrameLayout) s9.b.a(view, i);
                            if (frameLayout3 != null) {
                                return new i0(linearLayoutCompat, textView, frameLayout, constraintLayoutA, groupA, slider, textView2, frameLayout2, linearLayoutCompat, frameLayout3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static i0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b40.h.time_period, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
