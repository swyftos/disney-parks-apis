package bo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;

/* JADX INFO: loaded from: classes35.dex */
public final class a implements z9.a {
    public final ConstraintLayout itemsConstraintLayout;
    public final LinearLayout leftDescriptionLinearLayout;
    public final TextView leftDescriptionMiddleDining;
    public final TextView leftDescriptionTextView;
    public final ConstraintLayout leftItemConstrainLayout;
    public final View leftSeparatorView;
    public final TextView leftSubtitleTextView;
    public final TextView leftTitleOrIconTextView;
    public final LinearLayout middleDescriptionLinearLayout;
    public final TextView middleDescriptionMiddleDining;
    public final TextView middleDescriptionTextView;
    public final ConstraintLayout middleItemConstrainLayout;
    public final TextView middleSubtitleTextView;
    public final TextView middleTitleOrIconTextView;
    public final ConstraintLayout parentConstraintLayout;
    public final TextView rightDescriptionTextView;
    public final ConstraintLayout rightItemConstrainLayout;
    public final View rightSeparatorView;
    public final TextView rightTitleOrIconTextView;
    private final ConstraintLayout rootView;
    public final ConstraintLayout separatorsConstraintLayout;

    private a(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout, TextView textView, TextView textView2, ConstraintLayout constraintLayout3, View view, TextView textView3, TextView textView4, LinearLayout linearLayout2, TextView textView5, TextView textView6, ConstraintLayout constraintLayout4, TextView textView7, TextView textView8, ConstraintLayout constraintLayout5, TextView textView9, ConstraintLayout constraintLayout6, View view2, TextView textView10, ConstraintLayout constraintLayout7) {
        this.rootView = constraintLayout;
        this.itemsConstraintLayout = constraintLayout2;
        this.leftDescriptionLinearLayout = linearLayout;
        this.leftDescriptionMiddleDining = textView;
        this.leftDescriptionTextView = textView2;
        this.leftItemConstrainLayout = constraintLayout3;
        this.leftSeparatorView = view;
        this.leftSubtitleTextView = textView3;
        this.leftTitleOrIconTextView = textView4;
        this.middleDescriptionLinearLayout = linearLayout2;
        this.middleDescriptionMiddleDining = textView5;
        this.middleDescriptionTextView = textView6;
        this.middleItemConstrainLayout = constraintLayout4;
        this.middleSubtitleTextView = textView7;
        this.middleTitleOrIconTextView = textView8;
        this.parentConstraintLayout = constraintLayout5;
        this.rightDescriptionTextView = textView9;
        this.rightItemConstrainLayout = constraintLayout6;
        this.rightSeparatorView = view2;
        this.rightTitleOrIconTextView = textView10;
        this.separatorsConstraintLayout = constraintLayout7;
    }

    public static a a(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        View viewA2;
        ConstraintLayout constraintLayoutA4;
        int i = j2.items_constraint_layout;
        ConstraintLayout constraintLayoutA5 = z9.b.a(view, i);
        if (constraintLayoutA5 != null) {
            i = j2.left_description_linear_layout;
            LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
            if (linearLayout != null) {
                i = j2.left_description_middle_dining;
                TextView textView = (TextView) z9.b.a(view, i);
                if (textView != null) {
                    i = j2.left_description_text_view;
                    TextView textView2 = (TextView) z9.b.a(view, i);
                    if (textView2 != null && (constraintLayoutA = z9.b.a(view, (i = j2.left_item_constrain_layout))) != null && (viewA = z9.b.a(view, (i = j2.leftSeparatorView))) != null) {
                        i = j2.left_subtitle_text_view;
                        TextView textView3 = (TextView) z9.b.a(view, i);
                        if (textView3 != null) {
                            i = j2.left_title_or_icon_text_view;
                            TextView textView4 = (TextView) z9.b.a(view, i);
                            if (textView4 != null) {
                                i = j2.middle_description_linear_layout;
                                LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                                if (linearLayout2 != null) {
                                    i = j2.middle_description_middle_dining;
                                    TextView textView5 = (TextView) z9.b.a(view, i);
                                    if (textView5 != null) {
                                        i = j2.middle_description_text_view;
                                        TextView textView6 = (TextView) z9.b.a(view, i);
                                        if (textView6 != null && (constraintLayoutA2 = z9.b.a(view, (i = j2.middle_item_constrain_layout))) != null) {
                                            i = j2.middle_subtitle_text_view;
                                            TextView textView7 = (TextView) z9.b.a(view, i);
                                            if (textView7 != null) {
                                                i = j2.middle_title_or_icon_text_view;
                                                TextView textView8 = (TextView) z9.b.a(view, i);
                                                if (textView8 != null) {
                                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                    i = j2.right_description_text_view;
                                                    TextView textView9 = (TextView) z9.b.a(view, i);
                                                    if (textView9 != null && (constraintLayoutA3 = z9.b.a(view, (i = j2.right_item_constrain_layout))) != null && (viewA2 = z9.b.a(view, (i = j2.rightSeparatorView))) != null) {
                                                        i = j2.right_title_or_icon_text_view;
                                                        TextView textView10 = (TextView) z9.b.a(view, i);
                                                        if (textView10 != null && (constraintLayoutA4 = z9.b.a(view, (i = j2.separators_constraint_layout))) != null) {
                                                            return new a(constraintLayout, constraintLayoutA5, linearLayout, textView, textView2, constraintLayoutA, viewA, textView3, textView4, linearLayout2, textView5, textView6, constraintLayoutA2, textView7, textView8, constraintLayout, textView9, constraintLayoutA3, viewA2, textView10, constraintLayoutA4);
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

    public static a c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(l2.finder_details_tip_board, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
