package s30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class e implements z9.a {
    public final LinearLayout aboutLegalElements;
    public final ImageView aboutLogo;
    public final TextView aboutPolicy;
    public final TextView blockedOutCalendarAssistance;
    public final LinearLayout blockedOutMessageContainer;
    public final Button btnEmailUs;
    public final TextView buildName;
    public final TextView buildNameLabel;
    public final LinearLayout disneylandVersionLayout;
    public final View dividerViewAbout;
    public final LinearLayout linearLayout;
    private final ScrollView rootView;
    public final TextView txtAppName;
    public final TextView txtCopyright;
    public final TextView txtLoveHearing;
    public final TextView versionName;
    public final TextView versionNameLabel;

    private e(ScrollView scrollView, LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout2, Button button, TextView textView3, TextView textView4, LinearLayout linearLayout3, View view, LinearLayout linearLayout4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        this.rootView = scrollView;
        this.aboutLegalElements = linearLayout;
        this.aboutLogo = imageView;
        this.aboutPolicy = textView;
        this.blockedOutCalendarAssistance = textView2;
        this.blockedOutMessageContainer = linearLayout2;
        this.btnEmailUs = button;
        this.buildName = textView3;
        this.buildNameLabel = textView4;
        this.disneylandVersionLayout = linearLayout3;
        this.dividerViewAbout = view;
        this.linearLayout = linearLayout4;
        this.txtAppName = textView5;
        this.txtCopyright = textView6;
        this.txtLoveHearing = textView7;
        this.versionName = textView8;
        this.versionNameLabel = textView9;
    }

    public static e a(View view) {
        View viewA;
        int i = w6.about_legal_elements;
        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
        if (linearLayout != null) {
            i = w6.about_logo;
            ImageView imageView = (ImageView) z9.b.a(view, i);
            if (imageView != null) {
                i = w6.about_policy;
                TextView textView = (TextView) z9.b.a(view, i);
                if (textView != null) {
                    i = w6.blocked_out_calendar_assistance;
                    TextView textView2 = (TextView) z9.b.a(view, i);
                    if (textView2 != null) {
                        i = w6.blocked_out_message_container;
                        LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                        if (linearLayout2 != null) {
                            i = w6.btn_email_us;
                            Button button = (Button) z9.b.a(view, i);
                            if (button != null) {
                                i = w6.build_name;
                                TextView textView3 = (TextView) z9.b.a(view, i);
                                if (textView3 != null) {
                                    i = w6.build_name_label;
                                    TextView textView4 = (TextView) z9.b.a(view, i);
                                    if (textView4 != null) {
                                        i = w6.disneyland_version_layout;
                                        LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                                        if (linearLayout3 != null && (viewA = z9.b.a(view, (i = w6.divider_view_about))) != null) {
                                            i = w6.linearLayout;
                                            LinearLayout linearLayout4 = (LinearLayout) z9.b.a(view, i);
                                            if (linearLayout4 != null) {
                                                i = w6.txt_app_name;
                                                TextView textView5 = (TextView) z9.b.a(view, i);
                                                if (textView5 != null) {
                                                    i = w6.txt_copyright;
                                                    TextView textView6 = (TextView) z9.b.a(view, i);
                                                    if (textView6 != null) {
                                                        i = w6.txt_love_hearing;
                                                        TextView textView7 = (TextView) z9.b.a(view, i);
                                                        if (textView7 != null) {
                                                            i = w6.version_name;
                                                            TextView textView8 = (TextView) z9.b.a(view, i);
                                                            if (textView8 != null) {
                                                                i = w6.version_name_label;
                                                                TextView textView9 = (TextView) z9.b.a(view, i);
                                                                if (textView9 != null) {
                                                                    return new e((ScrollView) view, linearLayout, imageView, textView, textView2, linearLayout2, button, textView3, textView4, linearLayout3, viewA, linearLayout4, textView5, textView6, textView7, textView8, textView9);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.fragment_about, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.rootView;
    }
}
