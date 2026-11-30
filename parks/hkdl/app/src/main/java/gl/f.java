package gl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdluilib.view.labelcontent.LabelContentListView;
import com.disney.hkdluilib.view.labelcontent.LabelContentView;
import com.disney.hkdluilib.view.noticebar.NoticeBar;
import com.disney.hkdluilib.view.textbutton.TextIconButton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class f implements s9.a {
    public final ImageView A;
    public final LinearLayout B;
    public final View C;
    public final LinearLayout D;
    public final CardView E;
    public final TextView F;
    public final TextView G;
    public final LinearLayout H;
    public final TextView I;
    public final RecyclerView J;
    public final TextIconButton K;
    public final HKDLToolbar L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final TextView R;
    public final TextView S;
    public final TextView T;
    public final LabelContentListView U;
    public final LinearLayout V;
    private final LinearLayout a;
    public final ComposeView b;
    public final LabelContentListView c;
    public final View d;
    public final b e;
    public final TextIconButton f;
    public final View g;
    public final LinearLayout h;
    public final View i;
    public final ImageView j;
    public final LinearLayout k;
    public final TextView l;
    public final View m;
    public final TextView n;
    public final View o;
    public final LinearLayout p;
    public final LinearLayout q;
    public final LinearLayout r;
    public final NestedScrollView s;
    public final NoticeBar t;
    public final View u;
    public final LabelContentView v;
    public final LinearLayout w;
    public final LinearLayout x;
    public final LinearLayout y;
    public final View z;

    private f(LinearLayout linearLayout, ComposeView composeView, LabelContentListView labelContentListView, View view, b bVar, TextIconButton textIconButton, View view2, LinearLayout linearLayout2, View view3, ImageView imageView, LinearLayout linearLayout3, TextView textView, View view4, TextView textView2, View view5, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, NestedScrollView nestedScrollView, NoticeBar noticeBar, View view6, LabelContentView labelContentView, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, View view7, ImageView imageView2, LinearLayout linearLayout10, View view8, LinearLayout linearLayout11, CardView cardView, TextView textView3, TextView textView4, LinearLayout linearLayout12, TextView textView5, RecyclerView recyclerView, TextIconButton textIconButton2, HKDLToolbar hKDLToolbar, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, LabelContentListView labelContentListView2, LinearLayout linearLayout13) {
        this.a = linearLayout;
        this.b = composeView;
        this.c = labelContentListView;
        this.d = view;
        this.e = bVar;
        this.f = textIconButton;
        this.g = view2;
        this.h = linearLayout2;
        this.i = view3;
        this.j = imageView;
        this.k = linearLayout3;
        this.l = textView;
        this.m = view4;
        this.n = textView2;
        this.o = view5;
        this.p = linearLayout4;
        this.q = linearLayout5;
        this.r = linearLayout6;
        this.s = nestedScrollView;
        this.t = noticeBar;
        this.u = view6;
        this.v = labelContentView;
        this.w = linearLayout7;
        this.x = linearLayout8;
        this.y = linearLayout9;
        this.z = view7;
        this.A = imageView2;
        this.B = linearLayout10;
        this.C = view8;
        this.D = linearLayout11;
        this.E = cardView;
        this.F = textView3;
        this.G = textView4;
        this.H = linearLayout12;
        this.I = textView5;
        this.J = recyclerView;
        this.K = textIconButton2;
        this.L = hKDLToolbar;
        this.M = textView6;
        this.N = textView7;
        this.O = textView8;
        this.P = textView9;
        this.Q = textView10;
        this.R = textView11;
        this.S = textView12;
        this.T = textView13;
        this.U = labelContentListView2;
        this.V = linearLayout13;
    }

    public static f a(View view) {
        LabelContentListView labelContentListViewA;
        View viewA;
        View viewA2;
        View viewA3;
        View viewA4;
        View viewA5;
        View viewA6;
        NestedScrollView nestedScrollViewA;
        NoticeBar noticeBarA;
        View viewA7;
        LabelContentView labelContentViewA;
        View viewA8;
        View viewA9;
        CardView cardViewA;
        RecyclerView recyclerViewA;
        TextIconButton textIconButtonA;
        LabelContentListView labelContentListViewA2;
        int i = zk.c.a;
        ComposeView composeViewA = s9.b.a(view, i);
        if (composeViewA != null && (labelContentListViewA = s9.b.a(view, (i = zk.c.f))) != null && (viewA = s9.b.a(view, (i = zk.c.g))) != null && (viewA2 = s9.b.a(view, (i = zk.c.h))) != null) {
            b bVarA = b.a(viewA2);
            i = zk.c.k;
            TextIconButton textIconButtonA2 = s9.b.a(view, i);
            if (textIconButtonA2 != null && (viewA3 = s9.b.a(view, (i = zk.c.m))) != null) {
                i = zk.c.n;
                LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                if (linearLayout != null && (viewA4 = s9.b.a(view, (i = zk.c.o))) != null) {
                    i = zk.c.r;
                    ImageView imageView = (ImageView) s9.b.a(view, i);
                    if (imageView != null) {
                        i = zk.c.s;
                        LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
                        if (linearLayout2 != null) {
                            i = zk.c.t;
                            TextView textView = (TextView) s9.b.a(view, i);
                            if (textView != null && (viewA5 = s9.b.a(view, (i = zk.c.u))) != null) {
                                i = zk.c.v;
                                TextView textView2 = (TextView) s9.b.a(view, i);
                                if (textView2 != null && (viewA6 = s9.b.a(view, (i = zk.c.w))) != null) {
                                    i = zk.c.x;
                                    LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                                    if (linearLayout3 != null) {
                                        i = zk.c.y;
                                        LinearLayout linearLayout4 = (LinearLayout) s9.b.a(view, i);
                                        if (linearLayout4 != null) {
                                            i = zk.c.A;
                                            LinearLayout linearLayout5 = (LinearLayout) s9.b.a(view, i);
                                            if (linearLayout5 != null && (nestedScrollViewA = s9.b.a(view, (i = zk.c.B))) != null && (noticeBarA = s9.b.a(view, (i = zk.c.C))) != null && (viewA7 = s9.b.a(view, (i = zk.c.D))) != null && (labelContentViewA = s9.b.a(view, (i = zk.c.E))) != null) {
                                                i = zk.c.F;
                                                LinearLayout linearLayout6 = (LinearLayout) s9.b.a(view, i);
                                                if (linearLayout6 != null) {
                                                    i = zk.c.G;
                                                    LinearLayout linearLayout7 = (LinearLayout) s9.b.a(view, i);
                                                    if (linearLayout7 != null) {
                                                        i = zk.c.H;
                                                        LinearLayout linearLayout8 = (LinearLayout) s9.b.a(view, i);
                                                        if (linearLayout8 != null && (viewA8 = s9.b.a(view, (i = zk.c.J))) != null) {
                                                            i = zk.c.Q;
                                                            ImageView imageView2 = (ImageView) s9.b.a(view, i);
                                                            if (imageView2 != null) {
                                                                i = zk.c.R;
                                                                LinearLayout linearLayout9 = (LinearLayout) s9.b.a(view, i);
                                                                if (linearLayout9 != null && (viewA9 = s9.b.a(view, (i = zk.c.S))) != null) {
                                                                    i = zk.c.T;
                                                                    LinearLayout linearLayout10 = (LinearLayout) s9.b.a(view, i);
                                                                    if (linearLayout10 != null && (cardViewA = s9.b.a(view, (i = zk.c.U))) != null) {
                                                                        i = zk.c.V;
                                                                        TextView textView3 = (TextView) s9.b.a(view, i);
                                                                        if (textView3 != null) {
                                                                            i = zk.c.W;
                                                                            TextView textView4 = (TextView) s9.b.a(view, i);
                                                                            if (textView4 != null) {
                                                                                i = zk.c.X;
                                                                                LinearLayout linearLayout11 = (LinearLayout) s9.b.a(view, i);
                                                                                if (linearLayout11 != null) {
                                                                                    i = zk.c.Y;
                                                                                    TextView textView5 = (TextView) s9.b.a(view, i);
                                                                                    if (textView5 != null && (recyclerViewA = s9.b.a(view, (i = zk.c.c0))) != null && (textIconButtonA = s9.b.a(view, (i = zk.c.h0))) != null) {
                                                                                        i = zk.c.j0;
                                                                                        HKDLToolbar hKDLToolbar = (HKDLToolbar) s9.b.a(view, i);
                                                                                        if (hKDLToolbar != null) {
                                                                                            i = zk.c.l0;
                                                                                            TextView textView6 = (TextView) s9.b.a(view, i);
                                                                                            if (textView6 != null) {
                                                                                                i = zk.c.o0;
                                                                                                TextView textView7 = (TextView) s9.b.a(view, i);
                                                                                                if (textView7 != null) {
                                                                                                    i = zk.c.p0;
                                                                                                    TextView textView8 = (TextView) s9.b.a(view, i);
                                                                                                    if (textView8 != null) {
                                                                                                        i = zk.c.q0;
                                                                                                        TextView textView9 = (TextView) s9.b.a(view, i);
                                                                                                        if (textView9 != null) {
                                                                                                            i = zk.c.s0;
                                                                                                            TextView textView10 = (TextView) s9.b.a(view, i);
                                                                                                            if (textView10 != null) {
                                                                                                                i = zk.c.t0;
                                                                                                                TextView textView11 = (TextView) s9.b.a(view, i);
                                                                                                                if (textView11 != null) {
                                                                                                                    i = zk.c.u0;
                                                                                                                    TextView textView12 = (TextView) s9.b.a(view, i);
                                                                                                                    if (textView12 != null) {
                                                                                                                        i = zk.c.v0;
                                                                                                                        TextView textView13 = (TextView) s9.b.a(view, i);
                                                                                                                        if (textView13 != null && (labelContentListViewA2 = s9.b.a(view, (i = zk.c.w0))) != null) {
                                                                                                                            i = zk.c.x0;
                                                                                                                            LinearLayout linearLayout12 = (LinearLayout) s9.b.a(view, i);
                                                                                                                            if (linearLayout12 != null) {
                                                                                                                                return new f((LinearLayout) view, composeViewA, labelContentListViewA, viewA, bVarA, textIconButtonA2, viewA3, linearLayout, viewA4, imageView, linearLayout2, textView, viewA5, textView2, viewA6, linearLayout3, linearLayout4, linearLayout5, nestedScrollViewA, noticeBarA, viewA7, labelContentViewA, linearLayout6, linearLayout7, linearLayout8, viewA8, imageView2, linearLayout9, viewA9, linearLayout10, cardViewA, textView3, textView4, linearLayout11, textView5, recyclerViewA, textIconButtonA, hKDLToolbar, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, labelContentListViewA2, linearLayout12);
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

    public static f c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static f d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(zk.d.e, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
