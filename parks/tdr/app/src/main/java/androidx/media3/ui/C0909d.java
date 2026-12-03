package androidx.media3.ui;

import K0.I;
import N0.C0574a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: androidx.media3.ui.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlayerControlView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0909d extends FrameLayout {

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private static final float[] f11697T0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final View f11698A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final String f11699A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final View f11700B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final String f11701B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final TextView f11702C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private K0.A f11703C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final TextView f11704D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private InterfaceC0122d f11705D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final G f11706E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private boolean f11707E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final StringBuilder f11708F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private boolean f11709F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Formatter f11710G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f11711G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final K0.E.b f11712H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private boolean f11713H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final K0.E.c f11714I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private boolean f11715I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Runnable f11716J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private boolean f11717J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f11718K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private int f11719L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private int f11720M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private long[] f11721N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private boolean[] f11722O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private long[] f11723P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private boolean[] f11724Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private long f11725R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f11726S0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Drawable f11727V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final Drawable f11728W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f11729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f11730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f11731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArrayList<m> f11732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RecyclerView f11733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f11734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f11735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j f11736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f11737i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Drawable f11738i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final N1.q f11739j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Drawable f11740j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PopupWindow f11741k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Drawable f11742k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f11743l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final String f11744l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ImageView f11745m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final String f11746m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ImageView f11747n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final String f11748n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ImageView f11749o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final Drawable f11750o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final View f11751p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Drawable f11752p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f11753q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final float f11754q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final TextView f11755r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final float f11756r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final TextView f11757s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final String f11758s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ImageView f11759t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final String f11760t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ImageView f11761u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final Drawable f11762u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ImageView f11763v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final Drawable f11764v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ImageView f11765w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final String f11766w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ImageView f11767x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final String f11768x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ImageView f11769y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final Drawable f11770y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final View f11771z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final Drawable f11772z0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$b */
    /* JADX INFO: compiled from: PlayerControlView.java */
    final class b extends l {
        private b() {
            super();
        }

        public static /* synthetic */ void p(b bVar, View view) {
            if (C0909d.this.f11703C0 == null || !C0909d.this.f11703C0.k0(29)) {
                return;
            }
            ((K0.A) N0.G.h(C0909d.this.f11703C0)).Y(C0909d.this.f11703C0.r0().a().D(1).J(1, false).C());
            C0909d.this.f11734f.m(1, C0909d.this.getResources().getString(R$string.exo_track_selection_auto));
            C0909d.this.f11741k.dismiss();
        }

        private boolean q(K0.H h5) {
            for (int i5 = 0; i5 < this.f11793a.size(); i5++) {
                if (h5.f1653A.containsKey(this.f11793a.get(i5).f11790a.a())) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.ui.C0909d.l
        public void m(i iVar) {
            iVar.f11787a.setText(R$string.exo_track_selection_auto);
            iVar.f11788b.setVisibility(q(((K0.A) C0574a.e(C0909d.this.f11703C0)).r0()) ? 4 : 0);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0909d.b.p(this.f11795a, view);
                }
            });
        }

        @Override // androidx.media3.ui.C0909d.l
        public void o(String str) {
            C0909d.this.f11734f.m(1, str);
        }

        public void r(List<k> list) {
            this.f11793a = list;
            K0.H hR0 = ((K0.A) C0574a.e(C0909d.this.f11703C0)).r0();
            if (list.isEmpty()) {
                C0909d.this.f11734f.m(1, C0909d.this.getResources().getString(R$string.exo_track_selection_none));
                return;
            }
            if (!q(hR0)) {
                C0909d.this.f11734f.m(1, C0909d.this.getResources().getString(R$string.exo_track_selection_auto));
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                k kVar = list.get(i5);
                if (kVar.a()) {
                    C0909d.this.f11734f.m(1, kVar.f11792c);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$c */
    /* JADX INFO: compiled from: PlayerControlView.java */
    private final class c implements K0.A.d, G.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private c() {
        }

        @Override // androidx.media3.ui.G.a
        public void B(G g5, long j5) {
            C0909d.this.f11717J0 = true;
            if (C0909d.this.f11704D != null) {
                C0909d.this.f11704D.setText(N0.G.k0(C0909d.this.f11708F, C0909d.this.f11710G, j5));
            }
            C0909d.this.f11729a.R();
        }

        @Override // androidx.media3.ui.G.a
        public void E(G g5, long j5) {
            if (C0909d.this.f11704D != null) {
                C0909d.this.f11704D.setText(N0.G.k0(C0909d.this.f11708F, C0909d.this.f11710G, j5));
            }
        }

        @Override // androidx.media3.ui.G.a
        public void G(G g5, long j5, boolean z4) {
            C0909d.this.f11717J0 = false;
            if (!z4 && C0909d.this.f11703C0 != null) {
                C0909d c0909d = C0909d.this;
                c0909d.l0(c0909d.f11703C0, j5);
            }
            C0909d.this.f11729a.S();
        }

        @Override // K0.A.d
        public void l0(K0.A a5, K0.A.c cVar) {
            if (cVar.a(4, 5, 13)) {
                C0909d.this.u0();
            }
            if (cVar.a(4, 5, 7, 13)) {
                C0909d.this.w0();
            }
            if (cVar.a(8, 13)) {
                C0909d.this.x0();
            }
            if (cVar.a(9, 13)) {
                C0909d.this.B0();
            }
            if (cVar.a(8, 9, 11, 0, 16, 17, 13)) {
                C0909d.this.t0();
            }
            if (cVar.a(11, 0, 13)) {
                C0909d.this.C0();
            }
            if (cVar.a(12, 13)) {
                C0909d.this.v0();
            }
            if (cVar.a(2, 13)) {
                C0909d.this.D0();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            K0.A a5 = C0909d.this.f11703C0;
            if (a5 == null) {
                return;
            }
            C0909d.this.f11729a.S();
            if (C0909d.this.f11747n == view) {
                if (a5.k0(9)) {
                    a5.s0();
                    return;
                }
                return;
            }
            if (C0909d.this.f11745m == view) {
                if (a5.k0(7)) {
                    a5.e0();
                    return;
                }
                return;
            }
            if (C0909d.this.f11751p == view) {
                if (a5.Q() == 4 || !a5.k0(12)) {
                    return;
                }
                a5.O0();
                return;
            }
            if (C0909d.this.f11753q == view) {
                if (a5.k0(11)) {
                    a5.P0();
                    return;
                }
                return;
            }
            if (C0909d.this.f11749o == view) {
                N0.G.t0(a5, C0909d.this.f11713H0);
                return;
            }
            if (C0909d.this.f11759t == view) {
                if (a5.k0(15)) {
                    a5.T(N0.w.a(a5.W(), C0909d.this.f11720M0));
                    return;
                }
                return;
            }
            if (C0909d.this.f11761u == view) {
                if (a5.k0(14)) {
                    a5.x0(!a5.M0());
                    return;
                }
                return;
            }
            if (C0909d.this.f11771z == view) {
                C0909d.this.f11729a.R();
                C0909d c0909d = C0909d.this;
                c0909d.V(c0909d.f11734f, C0909d.this.f11771z);
                return;
            }
            if (C0909d.this.f11698A == view) {
                C0909d.this.f11729a.R();
                C0909d c0909d2 = C0909d.this;
                c0909d2.V(c0909d2.f11735g, C0909d.this.f11698A);
            } else if (C0909d.this.f11700B == view) {
                C0909d.this.f11729a.R();
                C0909d c0909d3 = C0909d.this;
                c0909d3.V(c0909d3.f11737i, C0909d.this.f11700B);
            } else if (C0909d.this.f11765w == view) {
                C0909d.this.f11729a.R();
                C0909d c0909d4 = C0909d.this;
                c0909d4.V(c0909d4.f11736h, C0909d.this.f11765w);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C0909d.this.f11726S0) {
                C0909d.this.f11729a.S();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PlayerControlView.java */
    @Deprecated
    public interface InterfaceC0122d {
        void E(boolean z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$e */
    /* JADX INFO: compiled from: PlayerControlView.java */
    final class e extends RecyclerView.h<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f11775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f11776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11777c;

        public e(String[] strArr, float[] fArr) {
            this.f11775a = strArr;
            this.f11776b = fArr;
        }

        public static /* synthetic */ void j(e eVar, int i5, View view) {
            if (i5 != eVar.f11777c) {
                C0909d.this.setPlaybackSpeed(eVar.f11776b[i5]);
            }
            C0909d.this.f11741k.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemCount() {
            return this.f11775a.length;
        }

        public String k() {
            return this.f11775a[this.f11777c];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, final int i5) {
            String[] strArr = this.f11775a;
            if (i5 < strArr.length) {
                iVar.f11787a.setText(strArr[i5]);
            }
            if (i5 == this.f11777c) {
                iVar.itemView.setSelected(true);
                iVar.f11788b.setVisibility(0);
            } else {
                iVar.itemView.setSelected(false);
                iVar.f11788b.setVisibility(4);
            }
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0909d.e.j(this.f11796a, i5, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i5) {
            return new i(LayoutInflater.from(C0909d.this.getContext()).inflate(R$layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        public void n(float f5) {
            int i5 = 0;
            float f6 = Float.MAX_VALUE;
            int i6 = 0;
            while (true) {
                float[] fArr = this.f11776b;
                if (i5 >= fArr.length) {
                    this.f11777c = i6;
                    return;
                }
                float fAbs = Math.abs(f5 - fArr[i5]);
                if (fAbs < f6) {
                    i6 = i5;
                    f6 = fAbs;
                }
                i5++;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$f */
    /* JADX INFO: compiled from: PlayerControlView.java */
    public interface f {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$g */
    /* JADX INFO: compiled from: PlayerControlView.java */
    final class g extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f11779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f11780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImageView f11781c;

        public g(View view) {
            super(view);
            if (N0.G.f3052a < 26) {
                view.setFocusable(true);
            }
            this.f11779a = (TextView) view.findViewById(R$id.exo_main_text);
            this.f11780b = (TextView) view.findViewById(R$id.exo_sub_text);
            this.f11781c = (ImageView) view.findViewById(R$id.exo_icon);
            view.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C0909d.g gVar = this.f11798a;
                    C0909d.this.i0(gVar.getBindingAdapterPosition());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$h */
    /* JADX INFO: compiled from: PlayerControlView.java */
    class h extends RecyclerView.h<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f11783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f11784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Drawable[] f11785c;

        public h(String[] strArr, Drawable[] drawableArr) {
            this.f11783a = strArr;
            this.f11784b = new String[strArr.length];
            this.f11785c = drawableArr;
        }

        private boolean n(int i5) {
            if (C0909d.this.f11703C0 == null) {
                return false;
            }
            if (i5 == 0) {
                return C0909d.this.f11703C0.k0(13);
            }
            if (i5 != 1) {
                return true;
            }
            return C0909d.this.f11703C0.k0(30) && C0909d.this.f11703C0.k0(29);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemCount() {
            return this.f11783a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public long getItemId(int i5) {
            return i5;
        }

        public boolean j() {
            return n(1) || n(0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(g gVar, int i5) {
            if (n(i5)) {
                gVar.itemView.setLayoutParams(new RecyclerView.q(-1, -2));
            } else {
                gVar.itemView.setLayoutParams(new RecyclerView.q(0, 0));
            }
            gVar.f11779a.setText(this.f11783a[i5]);
            if (this.f11784b[i5] == null) {
                gVar.f11780b.setVisibility(8);
            } else {
                gVar.f11780b.setText(this.f11784b[i5]);
            }
            if (this.f11785c[i5] == null) {
                gVar.f11781c.setVisibility(8);
            } else {
                gVar.f11781c.setImageDrawable(this.f11785c[i5]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public g onCreateViewHolder(ViewGroup viewGroup, int i5) {
            return C0909d.this.new g(LayoutInflater.from(C0909d.this.getContext()).inflate(R$layout.exo_styled_settings_list_item, viewGroup, false));
        }

        public void m(int i5, String str) {
            this.f11784b[i5] = str;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$i */
    /* JADX INFO: compiled from: PlayerControlView.java */
    private static class i extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f11787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f11788b;

        public i(View view) {
            super(view);
            if (N0.G.f3052a < 26) {
                view.setFocusable(true);
            }
            this.f11787a = (TextView) view.findViewById(R$id.exo_text);
            this.f11788b = view.findViewById(R$id.exo_check);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$k */
    /* JADX INFO: compiled from: PlayerControlView.java */
    static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final I.a f11790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f11792c;

        public k(I i5, int i6, int i7, String str) {
            this.f11790a = (I.a) i5.a().get(i6);
            this.f11791b = i7;
            this.f11792c = str;
        }

        public boolean a() {
            return this.f11790a.g(this.f11791b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$l */
    /* JADX INFO: compiled from: PlayerControlView.java */
    abstract class l extends RecyclerView.h<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected List<k> f11793a = new ArrayList();

        protected l() {
        }

        public static /* synthetic */ void j(l lVar, K0.A a5, K0.F f5, k kVar, View view) {
            lVar.getClass();
            if (a5.k0(29)) {
                a5.Y(a5.r0().a().H(new K0.G(f5, v5.t.C(Integer.valueOf(kVar.f11791b)))).J(kVar.f11790a.c(), false).C());
                lVar.o(kVar.f11792c);
                C0909d.this.f11741k.dismiss();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemCount() {
            if (this.f11793a.isEmpty()) {
                return 0;
            }
            return this.f11793a.size() + 1;
        }

        protected void k() {
            this.f11793a = Collections.EMPTY_LIST;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: l */
        public void onBindViewHolder(i iVar, int i5) {
            final K0.A a5 = C0909d.this.f11703C0;
            if (a5 == null) {
                return;
            }
            if (i5 == 0) {
                m(iVar);
                return;
            }
            final k kVar = this.f11793a.get(i5 - 1);
            final K0.F fA = kVar.f11790a.a();
            boolean z4 = a5.r0().f1653A.get(fA) != null && kVar.a();
            iVar.f11787a.setText(kVar.f11792c);
            iVar.f11788b.setVisibility(z4 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0909d.l.j(this.f11800a, a5, fA, kVar, view);
                }
            });
        }

        protected abstract void m(i iVar);

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i5) {
            return new i(LayoutInflater.from(C0909d.this.getContext()).inflate(R$layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        protected abstract void o(String str);
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$m */
    /* JADX INFO: compiled from: PlayerControlView.java */
    @Deprecated
    public interface m {
        void B(int i5);
    }

    static {
        K0.v.a("media3.ui");
        f11697T0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public C0909d(Context context, AttributeSet attributeSet, int i5, AttributeSet attributeSet2) {
        final C0909d c0909d;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z10;
        boolean z11;
        int i19;
        TextView textView;
        Context context2;
        c cVar;
        final C0909d c0909d2;
        boolean z12;
        super(context, attributeSet, i5);
        int i20 = R$layout.exo_player_control_view;
        int resourceId = R$drawable.exo_styled_controls_play;
        int i21 = R$drawable.exo_styled_controls_pause;
        int resourceId2 = R$drawable.exo_styled_controls_next;
        int i22 = R$drawable.exo_styled_controls_simple_fastforward;
        int i23 = R$drawable.exo_styled_controls_previous;
        int i24 = R$drawable.exo_styled_controls_simple_rewind;
        int i25 = R$drawable.exo_styled_controls_fullscreen_exit;
        int resourceId3 = R$drawable.exo_styled_controls_fullscreen_enter;
        int i26 = R$drawable.exo_styled_controls_repeat_off;
        int resourceId4 = R$drawable.exo_styled_controls_repeat_one;
        int i27 = R$drawable.exo_styled_controls_repeat_all;
        int i28 = R$drawable.exo_styled_controls_shuffle_on;
        int i29 = R$drawable.exo_styled_controls_shuffle_off;
        int i30 = R$drawable.exo_styled_controls_subtitle_on;
        int i31 = R$drawable.exo_styled_controls_subtitle_off;
        int i32 = R$drawable.exo_styled_controls_vr;
        this.f11713H0 = true;
        this.f11718K0 = 5000;
        this.f11720M0 = 0;
        this.f11719L0 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.PlayerControlView, i5, 0);
            try {
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_controller_layout_id, i20);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_play_icon, resourceId);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_pause_icon, i21);
                resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_next_icon, resourceId2);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_fastforward_icon, i22);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_previous_icon, i23);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_rewind_icon, i24);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_fullscreen_exit_icon, i25);
                resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_fullscreen_enter_icon, resourceId3);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_repeat_off_icon, i26);
                resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_repeat_one_icon, resourceId4);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_repeat_all_icon, i27);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_shuffle_on_icon, i28);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_shuffle_off_icon, i29);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_subtitle_on_icon, i30);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_subtitle_off_icon, i31);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_vr_icon, i32);
                c0909d = this;
                c0909d.f11718K0 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerControlView_show_timeout, c0909d.f11718K0);
                c0909d.f11720M0 = X(typedArrayObtainStyledAttributes, c0909d.f11720M0);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_rewind_button, true);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_fastforward_button, true);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_previous_button, true);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_next_button, true);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_shuffle_button, false);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_subtitle_button, false);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_vr_button, false);
                c0909d.setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerControlView_time_bar_min_update_interval, c0909d.f11719L0));
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_animation_enabled, true);
                typedArrayObtainStyledAttributes.recycle();
                i10 = resourceId5;
                i11 = resourceId13;
                z9 = z20;
                i15 = resourceId8;
                i8 = resourceId10;
                i9 = resourceId12;
                i12 = resourceId14;
                i7 = resourceId15;
                i13 = resourceId16;
                i6 = resourceId17;
                z4 = z13;
                z10 = z14;
                z5 = z16;
                z6 = z17;
                z7 = z18;
                z8 = z19;
                i14 = resourceId7;
                i16 = resourceId9;
                i17 = resourceId11;
                i18 = resourceId6;
                z11 = z15;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            c0909d = this;
            i6 = i32;
            i7 = i30;
            i8 = i25;
            i9 = i27;
            i10 = i20;
            i11 = i28;
            i12 = i29;
            i13 = i31;
            z4 = true;
            z5 = true;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = true;
            i14 = i22;
            i15 = i23;
            i16 = i24;
            i17 = i26;
            i18 = i21;
            z10 = true;
            z11 = true;
        }
        int i33 = resourceId4;
        int i34 = resourceId2;
        int i35 = resourceId3;
        int i36 = resourceId;
        LayoutInflater.from(context).inflate(i10, c0909d);
        c0909d.setDescendantFocusability(262144);
        c cVar2 = new c();
        c0909d.f11731c = cVar2;
        c0909d.f11732d = new CopyOnWriteArrayList<>();
        c0909d.f11712H = new K0.E.b();
        c0909d.f11714I = new K0.E.c();
        StringBuilder sb = new StringBuilder();
        c0909d.f11708F = sb;
        c0909d.f11710G = new Formatter(sb, Locale.getDefault());
        c0909d.f11721N0 = new long[0];
        c0909d.f11722O0 = new boolean[0];
        c0909d.f11723P0 = new long[0];
        c0909d.f11724Q0 = new boolean[0];
        c0909d.f11716J = new Runnable() { // from class: N1.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f3148a.w0();
            }
        };
        c0909d.f11702C = (TextView) c0909d.findViewById(R$id.exo_duration);
        c0909d.f11704D = (TextView) c0909d.findViewById(R$id.exo_position);
        ImageView imageView = (ImageView) c0909d.findViewById(R$id.exo_subtitle);
        c0909d.f11765w = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(cVar2);
        }
        ImageView imageView2 = (ImageView) c0909d.findViewById(R$id.exo_fullscreen);
        c0909d.f11767x = imageView2;
        b0(imageView2, new View.OnClickListener() { // from class: N1.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f3149a.g0(view);
            }
        });
        ImageView imageView3 = (ImageView) c0909d.findViewById(R$id.exo_minimal_fullscreen);
        c0909d.f11769y = imageView3;
        b0(imageView3, new View.OnClickListener() { // from class: N1.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f3149a.g0(view);
            }
        });
        View viewFindViewById = c0909d.findViewById(R$id.exo_settings);
        c0909d.f11771z = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(cVar2);
        }
        View viewFindViewById2 = c0909d.findViewById(R$id.exo_playback_speed);
        c0909d.f11698A = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(cVar2);
        }
        View viewFindViewById3 = c0909d.findViewById(R$id.exo_audio_track);
        c0909d.f11700B = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(cVar2);
        }
        G g5 = (G) c0909d.findViewById(R$id.exo_progress);
        View viewFindViewById4 = c0909d.findViewById(R$id.exo_progress_placeholder);
        if (g5 != null) {
            c0909d.f11706E = g5;
            i19 = i17;
            textView = null;
            context2 = context;
            cVar = cVar2;
            c0909d2 = c0909d;
        } else if (viewFindViewById4 != null) {
            i19 = i17;
            c0909d2 = this;
            context2 = context;
            cVar = cVar2;
            textView = null;
            C0907b c0907b = new C0907b(context2, null, 0, attributeSet2, R$style.ExoStyledControls_TimeBar);
            c0907b.setId(R$id.exo_progress);
            c0907b.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(c0907b, iIndexOfChild);
            c0909d2.f11706E = c0907b;
        } else {
            i19 = i17;
            textView = null;
            context2 = context;
            cVar = cVar2;
            c0909d2 = c0909d;
            c0909d2.f11706E = null;
        }
        G g6 = c0909d2.f11706E;
        if (g6 != null) {
            g6.a(cVar);
        }
        Resources resources = context2.getResources();
        c0909d2.f11730b = resources;
        ImageView imageView4 = (ImageView) c0909d2.findViewById(R$id.exo_play_pause);
        c0909d2.f11749o = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(cVar);
        }
        ImageView imageView5 = (ImageView) c0909d2.findViewById(R$id.exo_prev);
        c0909d2.f11745m = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(N0.G.U(context2, resources, i15));
            imageView5.setOnClickListener(cVar);
        }
        ImageView imageView6 = (ImageView) c0909d2.findViewById(R$id.exo_next);
        c0909d2.f11747n = imageView6;
        if (imageView6 != null) {
            imageView6.setImageDrawable(N0.G.U(context2, resources, i34));
            imageView6.setOnClickListener(cVar);
        }
        Typeface typefaceH = p007b0.f.h(context2, R$font.roboto_medium_numbers);
        ImageView imageView7 = (ImageView) c0909d2.findViewById(R$id.exo_rew);
        TextView textView2 = (TextView) c0909d2.findViewById(R$id.exo_rew_with_amount);
        if (imageView7 != null) {
            imageView7.setImageDrawable(N0.G.U(context2, resources, i16));
            c0909d2.f11753q = imageView7;
            c0909d2.f11757s = textView;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceH);
            c0909d2.f11757s = textView2;
            c0909d2.f11753q = textView2;
        } else {
            c0909d2.f11757s = textView;
            c0909d2.f11753q = textView;
        }
        View view = c0909d2.f11753q;
        if (view != null) {
            view.setOnClickListener(cVar);
        }
        ImageView imageView8 = (ImageView) c0909d2.findViewById(R$id.exo_ffwd);
        TextView textView3 = (TextView) c0909d2.findViewById(R$id.exo_ffwd_with_amount);
        if (imageView8 != null) {
            imageView8.setImageDrawable(N0.G.U(context2, resources, i14));
            c0909d2.f11751p = imageView8;
            c0909d2.f11755r = textView;
        } else if (textView3 != null) {
            textView3.setTypeface(typefaceH);
            c0909d2.f11755r = textView3;
            c0909d2.f11751p = textView3;
        } else {
            c0909d2.f11755r = textView;
            c0909d2.f11751p = textView;
        }
        View view2 = c0909d2.f11751p;
        if (view2 != null) {
            view2.setOnClickListener(cVar);
        }
        ImageView imageView9 = (ImageView) c0909d2.findViewById(R$id.exo_repeat_toggle);
        c0909d2.f11759t = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(cVar);
        }
        ImageView imageView10 = (ImageView) c0909d2.findViewById(R$id.exo_shuffle);
        c0909d2.f11761u = imageView10;
        if (imageView10 != null) {
            imageView10.setOnClickListener(cVar);
        }
        c0909d2.f11754q0 = resources.getInteger(R$integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        c0909d2.f11756r0 = resources.getInteger(R$integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        ImageView imageView11 = (ImageView) c0909d2.findViewById(R$id.exo_vr);
        c0909d2.f11763v = imageView11;
        if (imageView11 != null) {
            imageView11.setImageDrawable(N0.G.U(context2, resources, i6));
            c0909d2.p0(false, imageView11);
        }
        w wVar = new w(c0909d2);
        c0909d2.f11729a = wVar;
        wVar.T(z9);
        h hVar = c0909d2.new h(new String[]{resources.getString(R$string.exo_controls_playback_speed), resources.getString(R$string.exo_track_selection_title_audio)}, new Drawable[]{N0.G.U(context2, resources, R$drawable.exo_styled_controls_speed), N0.G.U(context2, resources, R$drawable.exo_styled_controls_audiotrack)});
        c0909d2.f11734f = hVar;
        c0909d2.f11743l = resources.getDimensionPixelSize(R$dimen.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context2).inflate(R$layout.exo_styled_settings_list, (ViewGroup) null);
        c0909d2.f11733e = recyclerView;
        recyclerView.setAdapter(hVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(c0909d2.getContext()));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        c0909d2.f11741k = popupWindow;
        if (N0.G.f3052a < 23) {
            z12 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z12 = false;
        }
        popupWindow.setOnDismissListener(cVar);
        c0909d2.f11726S0 = true;
        c0909d2.f11739j = new N1.d(c0909d2.getResources());
        c0909d2.f11762u0 = N0.G.U(context2, resources, i7);
        c0909d2.f11764v0 = N0.G.U(context2, resources, i13);
        c0909d2.f11766w0 = resources.getString(R$string.exo_controls_cc_enabled_description);
        c0909d2.f11768x0 = resources.getString(R$string.exo_controls_cc_disabled_description);
        c0909d2.f11736h = new j();
        c0909d2.f11737i = new b();
        c0909d2.f11735g = c0909d2.new e(resources.getStringArray(R$array.exo_controls_playback_speeds), f11697T0);
        c0909d2.f11727V = N0.G.U(context2, resources, i36);
        c0909d2.f11728W = N0.G.U(context2, resources, i18);
        c0909d2.f11770y0 = N0.G.U(context2, resources, i8);
        c0909d2.f11772z0 = N0.G.U(context2, resources, i35);
        c0909d2.f11738i0 = N0.G.U(context2, resources, i19);
        c0909d2.f11740j0 = N0.G.U(context2, resources, i33);
        c0909d2.f11742k0 = N0.G.U(context2, resources, i9);
        c0909d2.f11750o0 = N0.G.U(context2, resources, i11);
        c0909d2.f11752p0 = N0.G.U(context2, resources, i12);
        c0909d2.f11699A0 = resources.getString(R$string.exo_controls_fullscreen_exit_description);
        c0909d2.f11701B0 = resources.getString(R$string.exo_controls_fullscreen_enter_description);
        c0909d2.f11744l0 = resources.getString(R$string.exo_controls_repeat_off_description);
        c0909d2.f11746m0 = resources.getString(R$string.exo_controls_repeat_one_description);
        c0909d2.f11748n0 = resources.getString(R$string.exo_controls_repeat_all_description);
        c0909d2.f11758s0 = resources.getString(R$string.exo_controls_shuffle_on_description);
        c0909d2.f11760t0 = resources.getString(R$string.exo_controls_shuffle_off_description);
        wVar.U((ViewGroup) c0909d2.findViewById(R$id.exo_bottom_bar), true);
        wVar.U(c0909d2.f11751p, z10);
        wVar.U(c0909d2.f11753q, z4);
        wVar.U(imageView5, z11);
        wVar.U(imageView6, z5);
        wVar.U(imageView10, z6);
        wVar.U(imageView, z7);
        wVar.U(imageView11, z8);
        wVar.U(imageView9, c0909d2.f11720M0 != 0 ? true : z12);
        c0909d2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: N1.g
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i37, int i38, int i39, int i40, int i41, int i42, int i43, int i44) {
                this.f3150a.h0(view3, i37, i38, i39, i40, i41, i42, i43, i44);
            }
        });
    }

    private void A0() {
        this.f11733e.measure(0, 0);
        this.f11741k.setWidth(Math.min(this.f11733e.getMeasuredWidth(), getWidth() - (this.f11743l * 2)));
        this.f11741k.setHeight(Math.min(getHeight() - (this.f11743l * 2), this.f11733e.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0() {
        ImageView imageView;
        if (e0() && this.f11709F0 && (imageView = this.f11761u) != null) {
            K0.A a5 = this.f11703C0;
            if (!this.f11729a.A(imageView)) {
                p0(false, this.f11761u);
                return;
            }
            if (a5 == null || !a5.k0(14)) {
                p0(false, this.f11761u);
                this.f11761u.setImageDrawable(this.f11752p0);
                this.f11761u.setContentDescription(this.f11760t0);
            } else {
                p0(true, this.f11761u);
                this.f11761u.setImageDrawable(a5.M0() ? this.f11750o0 : this.f11752p0);
                this.f11761u.setContentDescription(a5.M0() ? this.f11758s0 : this.f11760t0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public void C0() {
        int i5;
        long jL0;
        K0.E.c cVar;
        long j5;
        K0.A a5 = this.f11703C0;
        if (a5 == null) {
            return;
        }
        boolean z4 = true;
        this.f11715I0 = this.f11711G0 && T(a5, this.f11714I);
        long j6 = 0;
        this.f11725R0 = 0L;
        K0.E eP0 = a5.k0(17) ? a5.p0() : K0.E.f1561a;
        long j7 = -9223372036854775807L;
        if (!eP0.q()) {
            int iK0 = a5.K0();
            boolean z5 = this.f11715I0;
            int i6 = z5 ? 0 : iK0;
            int iP = z5 ? eP0.p() - 1 : iK0;
            i5 = 0;
            long j8 = 0;
            while (i6 <= iP) {
                if (i6 == iK0) {
                    this.f11725R0 = N0.G.h1(j8);
                }
                eP0.n(i6, this.f11714I);
                K0.E.c cVar2 = this.f11714I;
                boolean z6 = z4;
                long j9 = j6;
                if (cVar2.f1605m == j7) {
                    C0574a.g(this.f11715I0 ^ z6);
                    break;
                }
                int i7 = cVar2.f1606n;
                while (true) {
                    cVar = this.f11714I;
                    if (i7 <= cVar.f1607o) {
                        eP0.f(i7, this.f11712H);
                        int iO = this.f11712H.o();
                        int iC = this.f11712H.c();
                        while (iO < iC) {
                            long jF = this.f11712H.f(iO);
                            if (jF == Long.MIN_VALUE) {
                                j5 = j7;
                                long j10 = this.f11712H.f1573d;
                                if (j10 != j5) {
                                    jF = j10;
                                }
                                iO++;
                                j7 = j5;
                            } else {
                                j5 = j7;
                            }
                            long jN = jF + this.f11712H.n();
                            if (jN >= j9) {
                                long[] jArr = this.f11721N0;
                                if (i5 == jArr.length) {
                                    ?? length = jArr.length == 0 ? z6 : jArr.length * 2;
                                    this.f11721N0 = Arrays.copyOf(jArr, (int) length);
                                    this.f11722O0 = Arrays.copyOf(this.f11722O0, (int) length);
                                }
                                this.f11721N0[i5] = N0.G.h1(j8 + jN);
                                this.f11722O0[i5] = this.f11712H.p(iO);
                                i5++;
                            }
                            iO++;
                            j7 = j5;
                        }
                        i7++;
                    }
                }
                j8 += cVar.f1605m;
                i6++;
                z4 = z6;
                j6 = j9;
            }
            jL0 = j8;
        } else if (a5.k0(16)) {
            long jZ0 = a5.z0();
            if (jZ0 != -9223372036854775807L) {
                jL0 = N0.G.L0(jZ0);
                i5 = 0;
            } else {
                i5 = 0;
                jL0 = 0;
            }
        } else {
            i5 = 0;
            jL0 = 0;
        }
        long jH1 = N0.G.h1(jL0);
        TextView textView = this.f11702C;
        if (textView != null) {
            textView.setText(N0.G.k0(this.f11708F, this.f11710G, jH1));
        }
        G g5 = this.f11706E;
        if (g5 != null) {
            g5.setDuration(jH1);
            int length2 = this.f11723P0.length;
            int i8 = i5 + length2;
            long[] jArr2 = this.f11721N0;
            if (i8 > jArr2.length) {
                this.f11721N0 = Arrays.copyOf(jArr2, i8);
                this.f11722O0 = Arrays.copyOf(this.f11722O0, i8);
            }
            System.arraycopy(this.f11723P0, 0, this.f11721N0, i5, length2);
            System.arraycopy(this.f11724Q0, 0, this.f11722O0, i5, length2);
            this.f11706E.b(this.f11721N0, this.f11722O0, i8);
        }
        w0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0() {
        a0();
        p0(this.f11736h.getItemCount() > 0, this.f11765w);
        z0();
    }

    private static boolean T(K0.A a5, K0.E.c cVar) {
        K0.E eP0;
        int iP;
        if (!a5.k0(17) || (iP = (eP0 = a5.p0()).p()) <= 1 || iP > 100) {
            return false;
        }
        for (int i5 = 0; i5 < iP; i5++) {
            if (eP0.n(i5, cVar).f1605m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(RecyclerView.h<?> hVar, View view) {
        this.f11733e.setAdapter(hVar);
        A0();
        this.f11726S0 = false;
        this.f11741k.dismiss();
        this.f11726S0 = true;
        this.f11741k.showAsDropDown(view, (getWidth() - this.f11741k.getWidth()) - this.f11743l, (-this.f11741k.getHeight()) - this.f11743l);
    }

    private v5.t<k> W(I i5, int i6) {
        v5.t.a aVar = new v5.t.a();
        v5.t<I.a> tVarA = i5.a();
        for (int i7 = 0; i7 < tVarA.size(); i7++) {
            I.a aVar2 = (I.a) tVarA.get(i7);
            if (aVar2.c() == i6) {
                for (int i8 = 0; i8 < aVar2.f1726a; i8++) {
                    if (aVar2.h(i8)) {
                        K0.r rVarB = aVar2.b(i8);
                        if ((rVarB.f1899e & 2) == 0) {
                            aVar.h(new k(i5, i7, i8, this.f11739j.a(rVarB)));
                        }
                    }
                }
            }
        }
        return aVar.k();
    }

    private static int X(TypedArray typedArray, int i5) {
        return typedArray.getInt(R$styleable.PlayerControlView_repeat_toggle_modes, i5);
    }

    private void a0() {
        this.f11736h.k();
        this.f11737i.k();
        K0.A a5 = this.f11703C0;
        if (a5 != null && a5.k0(30) && this.f11703C0.k0(29)) {
            I iG0 = this.f11703C0.g0();
            this.f11737i.r(W(iG0, 1));
            if (this.f11729a.A(this.f11765w)) {
                this.f11736h.q(W(iG0, 3));
            } else {
                this.f11736h.q(v5.t.z());
            }
        }
    }

    private static void b0(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    @SuppressLint({"InlinedApi"})
    private static boolean d0(int i5) {
        return i5 == 90 || i5 == 89 || i5 == 85 || i5 == 79 || i5 == 126 || i5 == 127 || i5 == 87 || i5 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(View view) {
        if (this.f11705D0 == null) {
            return;
        }
        boolean z4 = !this.f11707E0;
        this.f11707E0 = z4;
        r0(this.f11767x, z4);
        r0(this.f11769y, this.f11707E0);
        InterfaceC0122d interfaceC0122d = this.f11705D0;
        if (interfaceC0122d != null) {
            interfaceC0122d.E(this.f11707E0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        int i13 = i8 - i6;
        int i14 = i12 - i10;
        if (!(i7 - i5 == i11 - i9 && i13 == i14) && this.f11741k.isShowing()) {
            A0();
            this.f11741k.update(view, (getWidth() - this.f11741k.getWidth()) - this.f11743l, (-this.f11741k.getHeight()) - this.f11743l, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(int i5) {
        if (i5 == 0) {
            V(this.f11735g, (View) C0574a.e(this.f11771z));
        } else if (i5 == 1) {
            V(this.f11737i, (View) C0574a.e(this.f11771z));
        } else {
            this.f11741k.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(K0.A a5, long j5) {
        if (this.f11715I0) {
            if (a5.k0(17) && a5.k0(10)) {
                K0.E eP0 = a5.p0();
                int iP = eP0.p();
                int i5 = 0;
                while (true) {
                    long jD = eP0.n(i5, this.f11714I).d();
                    if (j5 < jD) {
                        break;
                    }
                    if (i5 == iP - 1) {
                        j5 = jD;
                        break;
                    } else {
                        j5 -= jD;
                        i5++;
                    }
                }
                a5.u0(i5, j5);
            }
        } else if (a5.k0(5)) {
            a5.L(j5);
        }
        w0();
    }

    private boolean m0() {
        K0.A a5 = this.f11703C0;
        if (a5 == null || !a5.k0(1)) {
            return false;
        }
        return (this.f11703C0.k0(17) && this.f11703C0.p0().q()) ? false : true;
    }

    private void p0(boolean z4, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z4);
        view.setAlpha(z4 ? this.f11754q0 : this.f11756r0);
    }

    private void q0() {
        K0.A a5 = this.f11703C0;
        int iF0 = (int) ((a5 != null ? a5.F0() : 15000L) / 1000);
        TextView textView = this.f11755r;
        if (textView != null) {
            textView.setText(String.valueOf(iF0));
        }
        View view = this.f11751p;
        if (view != null) {
            view.setContentDescription(this.f11730b.getQuantityString(R$plurals.exo_controls_fastforward_by_amount_description, iF0, Integer.valueOf(iF0)));
        }
    }

    private void r0(ImageView imageView, boolean z4) {
        if (imageView == null) {
            return;
        }
        if (z4) {
            imageView.setImageDrawable(this.f11770y0);
            imageView.setContentDescription(this.f11699A0);
        } else {
            imageView.setImageDrawable(this.f11772z0);
            imageView.setContentDescription(this.f11701B0);
        }
    }

    private static void s0(View view, boolean z4) {
        if (view == null) {
            return;
        }
        if (z4) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f5) {
        K0.A a5 = this.f11703C0;
        if (a5 == null || !a5.k0(13)) {
            return;
        }
        K0.A a6 = this.f11703C0;
        a6.z(a6.o().b(f5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0() {
        boolean zK0;
        boolean zK1;
        boolean zK2;
        boolean zK3;
        boolean zK4;
        if (e0() && this.f11709F0) {
            K0.A a5 = this.f11703C0;
            if (a5 != null) {
                zK0 = (this.f11711G0 && T(a5, this.f11714I)) ? a5.k0(10) : a5.k0(5);
                zK2 = a5.k0(7);
                zK3 = a5.k0(11);
                zK4 = a5.k0(12);
                zK1 = a5.k0(9);
            } else {
                zK0 = false;
                zK1 = false;
                zK2 = false;
                zK3 = false;
                zK4 = false;
            }
            if (zK3) {
                y0();
            }
            if (zK4) {
                q0();
            }
            p0(zK2, this.f11745m);
            p0(zK3, this.f11753q);
            p0(zK4, this.f11751p);
            p0(zK1, this.f11747n);
            G g5 = this.f11706E;
            if (g5 != null) {
                g5.setEnabled(zK0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        if (e0() && this.f11709F0 && this.f11749o != null) {
            boolean zZ0 = N0.G.Z0(this.f11703C0, this.f11713H0);
            Drawable drawable = zZ0 ? this.f11727V : this.f11728W;
            int i5 = zZ0 ? R$string.exo_controls_play_description : R$string.exo_controls_pause_description;
            this.f11749o.setImageDrawable(drawable);
            this.f11749o.setContentDescription(this.f11730b.getString(i5));
            p0(m0(), this.f11749o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0() {
        K0.A a5 = this.f11703C0;
        if (a5 == null) {
            return;
        }
        this.f11735g.n(a5.o().f2225a);
        this.f11734f.m(0, this.f11735g.k());
        z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0() {
        long jG0;
        long jN0;
        if (e0() && this.f11709F0) {
            K0.A a5 = this.f11703C0;
            if (a5 == null || !a5.k0(16)) {
                jG0 = 0;
                jN0 = 0;
            } else {
                jG0 = this.f11725R0 + a5.G0();
                jN0 = this.f11725R0 + a5.N0();
            }
            TextView textView = this.f11704D;
            if (textView != null && !this.f11717J0) {
                textView.setText(N0.G.k0(this.f11708F, this.f11710G, jG0));
            }
            G g5 = this.f11706E;
            if (g5 != null) {
                g5.setPosition(jG0);
                this.f11706E.setBufferedPosition(jN0);
            }
            removeCallbacks(this.f11716J);
            int iQ = a5 == null ? 1 : a5.Q();
            if (a5 == null || !a5.J0()) {
                if (iQ == 4 || iQ == 1) {
                    return;
                }
                postDelayed(this.f11716J, 1000L);
                return;
            }
            G g6 = this.f11706E;
            long jMin = Math.min(g6 != null ? g6.getPreferredUpdateDelay() : 1000L, 1000 - (jG0 % 1000));
            float f5 = a5.o().f2225a;
            postDelayed(this.f11716J, N0.G.p(f5 > 0.0f ? (long) (jMin / f5) : 1000L, this.f11719L0, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0() {
        ImageView imageView;
        if (e0() && this.f11709F0 && (imageView = this.f11759t) != null) {
            if (this.f11720M0 == 0) {
                p0(false, imageView);
                return;
            }
            K0.A a5 = this.f11703C0;
            if (a5 == null || !a5.k0(15)) {
                p0(false, this.f11759t);
                this.f11759t.setImageDrawable(this.f11738i0);
                this.f11759t.setContentDescription(this.f11744l0);
                return;
            }
            p0(true, this.f11759t);
            int iW = a5.W();
            if (iW == 0) {
                this.f11759t.setImageDrawable(this.f11738i0);
                this.f11759t.setContentDescription(this.f11744l0);
            } else if (iW == 1) {
                this.f11759t.setImageDrawable(this.f11740j0);
                this.f11759t.setContentDescription(this.f11746m0);
            } else {
                if (iW != 2) {
                    return;
                }
                this.f11759t.setImageDrawable(this.f11742k0);
                this.f11759t.setContentDescription(this.f11748n0);
            }
        }
    }

    private void y0() {
        K0.A a5 = this.f11703C0;
        int iS0 = (int) ((a5 != null ? a5.S0() : 5000L) / 1000);
        TextView textView = this.f11757s;
        if (textView != null) {
            textView.setText(String.valueOf(iS0));
        }
        View view = this.f11753q;
        if (view != null) {
            view.setContentDescription(this.f11730b.getQuantityString(R$plurals.exo_controls_rewind_by_amount_description, iS0, Integer.valueOf(iS0)));
        }
    }

    private void z0() {
        p0(this.f11734f.j(), this.f11771z);
    }

    @Deprecated
    public void S(m mVar) {
        C0574a.e(mVar);
        this.f11732d.add(mVar);
    }

    public boolean U(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        K0.A a5 = this.f11703C0;
        if (a5 == null || !d0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (a5.Q() == 4 || !a5.k0(12)) {
                return true;
            }
            a5.O0();
            return true;
        }
        if (keyCode == 89 && a5.k0(11)) {
            a5.P0();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            N0.G.t0(a5, this.f11713H0);
            return true;
        }
        if (keyCode == 87) {
            if (!a5.k0(9)) {
                return true;
            }
            a5.s0();
            return true;
        }
        if (keyCode == 88) {
            if (!a5.k0(7)) {
                return true;
            }
            a5.e0();
            return true;
        }
        if (keyCode == 126) {
            N0.G.s0(a5);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        N0.G.r0(a5);
        return true;
    }

    public void Y() {
        this.f11729a.C();
    }

    public void Z() {
        this.f11729a.F();
    }

    public boolean c0() {
        return this.f11729a.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return U(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean e0() {
        return getVisibility() == 0;
    }

    void f0() {
        Iterator<m> it = this.f11732d.iterator();
        while (it.hasNext()) {
            it.next().B(getVisibility());
        }
    }

    public K0.A getPlayer() {
        return this.f11703C0;
    }

    public int getRepeatToggleModes() {
        return this.f11720M0;
    }

    public boolean getShowShuffleButton() {
        return this.f11729a.A(this.f11761u);
    }

    public boolean getShowSubtitleButton() {
        return this.f11729a.A(this.f11765w);
    }

    public int getShowTimeoutMs() {
        return this.f11718K0;
    }

    public boolean getShowVrButton() {
        return this.f11729a.A(this.f11763v);
    }

    @Deprecated
    public void j0(m mVar) {
        this.f11732d.remove(mVar);
    }

    void k0() {
        ImageView imageView = this.f11749o;
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    public void n0() {
        this.f11729a.X();
    }

    void o0() {
        u0();
        t0();
        x0();
        B0();
        D0();
        v0();
        C0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f11729a.K();
        this.f11709F0 = true;
        if (c0()) {
            this.f11729a.S();
        }
        o0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f11729a.L();
        this.f11709F0 = false;
        removeCallbacks(this.f11716J);
        this.f11729a.R();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        super.onLayout(z4, i5, i6, i7, i8);
        this.f11729a.M(z4, i5, i6, i7, i8);
    }

    public void setAnimationEnabled(boolean z4) {
        this.f11729a.T(z4);
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(InterfaceC0122d interfaceC0122d) {
        this.f11705D0 = interfaceC0122d;
        s0(this.f11767x, interfaceC0122d != null);
        s0(this.f11769y, interfaceC0122d != null);
    }

    public void setPlayer(K0.A a5) {
        C0574a.g(Looper.myLooper() == Looper.getMainLooper());
        C0574a.a(a5 == null || a5.q0() == Looper.getMainLooper());
        K0.A a6 = this.f11703C0;
        if (a6 == a5) {
            return;
        }
        if (a6 != null) {
            a6.l0(this.f11731c);
        }
        this.f11703C0 = a5;
        if (a5 != null) {
            a5.a0(this.f11731c);
        }
        o0();
    }

    public void setRepeatToggleModes(int i5) {
        this.f11720M0 = i5;
        K0.A a5 = this.f11703C0;
        if (a5 != null && a5.k0(15)) {
            int iW = this.f11703C0.W();
            if (i5 == 0 && iW != 0) {
                this.f11703C0.T(0);
            } else if (i5 == 1 && iW == 2) {
                this.f11703C0.T(1);
            } else if (i5 == 2 && iW == 1) {
                this.f11703C0.T(2);
            }
        }
        this.f11729a.U(this.f11759t, i5 != 0);
        x0();
    }

    public void setShowFastForwardButton(boolean z4) {
        this.f11729a.U(this.f11751p, z4);
        t0();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z4) {
        this.f11711G0 = z4;
        C0();
    }

    public void setShowNextButton(boolean z4) {
        this.f11729a.U(this.f11747n, z4);
        t0();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z4) {
        this.f11713H0 = z4;
        u0();
    }

    public void setShowPreviousButton(boolean z4) {
        this.f11729a.U(this.f11745m, z4);
        t0();
    }

    public void setShowRewindButton(boolean z4) {
        this.f11729a.U(this.f11753q, z4);
        t0();
    }

    public void setShowShuffleButton(boolean z4) {
        this.f11729a.U(this.f11761u, z4);
        B0();
    }

    public void setShowSubtitleButton(boolean z4) {
        this.f11729a.U(this.f11765w, z4);
    }

    public void setShowTimeoutMs(int i5) {
        this.f11718K0 = i5;
        if (c0()) {
            this.f11729a.S();
        }
    }

    public void setShowVrButton(boolean z4) {
        this.f11729a.U(this.f11763v, z4);
    }

    public void setTimeBarMinUpdateInterval(int i5) {
        this.f11719L0 = N0.G.o(i5, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f11763v;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            p0(onClickListener != null, this.f11763v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$j */
    /* JADX INFO: compiled from: PlayerControlView.java */
    final class j extends l {
        private j() {
            super();
        }

        public static /* synthetic */ void p(j jVar, View view) {
            if (C0909d.this.f11703C0 == null || !C0909d.this.f11703C0.k0(29)) {
                return;
            }
            C0909d.this.f11703C0.Y(C0909d.this.f11703C0.r0().a().D(3).G(-3).C());
            C0909d.this.f11741k.dismiss();
        }

        @Override // androidx.media3.ui.C0909d.l, androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, int i5) {
            super.onBindViewHolder(iVar, i5);
            if (i5 > 0) {
                iVar.f11788b.setVisibility(this.f11793a.get(i5 + (-1)).a() ? 0 : 4);
            }
        }

        @Override // androidx.media3.ui.C0909d.l
        public void m(i iVar) {
            boolean z4;
            iVar.f11787a.setText(R$string.exo_track_selection_none);
            int i5 = 0;
            while (true) {
                if (i5 >= this.f11793a.size()) {
                    z4 = true;
                    break;
                } else {
                    if (this.f11793a.get(i5).a()) {
                        z4 = false;
                        break;
                    }
                    i5++;
                }
            }
            iVar.f11788b.setVisibility(z4 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0909d.j.p(this.f11799a, view);
                }
            });
        }

        public void q(List<k> list) {
            boolean z4 = false;
            for (int i5 = 0; i5 < list.size(); i5++) {
                if (list.get(i5).a()) {
                    z4 = true;
                    break;
                }
            }
            if (C0909d.this.f11765w != null) {
                ImageView imageView = C0909d.this.f11765w;
                C0909d c0909d = C0909d.this;
                imageView.setImageDrawable(z4 ? c0909d.f11762u0 : c0909d.f11764v0);
                C0909d.this.f11765w.setContentDescription(z4 ? C0909d.this.f11766w0 : C0909d.this.f11768x0);
            }
            this.f11793a = list;
        }

        @Override // androidx.media3.ui.C0909d.l
        public void o(String str) {
        }
    }

    public void setProgressUpdateListener(f fVar) {
    }
}
