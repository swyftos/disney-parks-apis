package androidx.media3.ui;

import J0.I;
import M0.C1466a;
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
import p267u5.AbstractC5173t;

/* JADX INFO: renamed from: androidx.media3.ui.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlayerControlView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2382d extends FrameLayout {

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private static final float[] f21049T0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final View f21050A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final String f21051A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final View f21052B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final String f21053B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final TextView f21054C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private J0.A f21055C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final TextView f21056D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private InterfaceC0238d f21057D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final G f21058E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private boolean f21059E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final StringBuilder f21060F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private boolean f21061F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Formatter f21062G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f21063G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final J0.E.b f21064H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private boolean f21065H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final J0.E.c f21066I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private boolean f21067I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Runnable f21068J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private boolean f21069J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f21070K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private int f21071L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private int f21072M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private long[] f21073N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private boolean[] f21074O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private long[] f21075P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private boolean[] f21076Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private long f21077R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f21078S0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Drawable f21079V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final Drawable f21080W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f21081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f21082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f21083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArrayList<m> f21084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RecyclerView f21085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f21086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f21087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j f21088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f21089i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Drawable f21090i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final M1.q f21091j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Drawable f21092j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PopupWindow f21093k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Drawable f21094k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f21095l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final String f21096l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ImageView f21097m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final String f21098m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ImageView f21099n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final String f21100n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ImageView f21101o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final Drawable f21102o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final View f21103p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Drawable f21104p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f21105q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final float f21106q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final TextView f21107r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final float f21108r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final TextView f21109s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final String f21110s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ImageView f21111t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final String f21112t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ImageView f21113u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final Drawable f21114u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ImageView f21115v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final Drawable f21116v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ImageView f21117w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final String f21118w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ImageView f21119x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final String f21120x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ImageView f21121y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final Drawable f21122y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final View f21123z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final Drawable f21124z0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$b */
    /* JADX INFO: compiled from: PlayerControlView.java */
    final class b extends l {
        private b() {
            super();
        }

        public static /* synthetic */ void p(b bVar, View view) {
            if (C2382d.this.f21055C0 == null || !C2382d.this.f21055C0.j0(29)) {
                return;
            }
            ((J0.A) M0.G.h(C2382d.this.f21055C0)).M0(C2382d.this.f21055C0.q0().a().D(1).J(1, false).C());
            C2382d.this.f21086f.m(1, C2382d.this.getResources().getString(R$string.exo_track_selection_auto));
            C2382d.this.f21093k.dismiss();
        }

        private boolean q(J0.H h10) {
            for (int i10 = 0; i10 < this.f21145a.size(); i10++) {
                if (h10.f3208A.containsKey(this.f21145a.get(i10).f21142a.a())) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.ui.C2382d.l
        public void m(i iVar) {
            iVar.f21139a.setText(R$string.exo_track_selection_auto);
            iVar.f21140b.setVisibility(q(((J0.A) C1466a.e(C2382d.this.f21055C0)).q0()) ? 4 : 0);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2382d.b.p(this.f21147a, view);
                }
            });
        }

        @Override // androidx.media3.ui.C2382d.l
        public void o(String str) {
            C2382d.this.f21086f.m(1, str);
        }

        public void r(List<k> list) {
            this.f21145a = list;
            J0.H hQ0 = ((J0.A) C1466a.e(C2382d.this.f21055C0)).q0();
            if (list.isEmpty()) {
                C2382d.this.f21086f.m(1, C2382d.this.getResources().getString(R$string.exo_track_selection_none));
                return;
            }
            if (!q(hQ0)) {
                C2382d.this.f21086f.m(1, C2382d.this.getResources().getString(R$string.exo_track_selection_auto));
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                k kVar = list.get(i10);
                if (kVar.a()) {
                    C2382d.this.f21086f.m(1, kVar.f21144c);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$c */
    /* JADX INFO: compiled from: PlayerControlView.java */
    private final class c implements J0.A.d, G.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private c() {
        }

        @Override // androidx.media3.ui.G.a
        public void A(G g10, long j10) {
            C2382d.this.f21069J0 = true;
            if (C2382d.this.f21056D != null) {
                C2382d.this.f21056D.setText(M0.G.k0(C2382d.this.f21060F, C2382d.this.f21062G, j10));
            }
            C2382d.this.f21081a.R();
        }

        @Override // androidx.media3.ui.G.a
        public void C(G g10, long j10) {
            if (C2382d.this.f21056D != null) {
                C2382d.this.f21056D.setText(M0.G.k0(C2382d.this.f21060F, C2382d.this.f21062G, j10));
            }
        }

        @Override // androidx.media3.ui.G.a
        public void D(G g10, long j10, boolean z10) {
            C2382d.this.f21069J0 = false;
            if (!z10 && C2382d.this.f21055C0 != null) {
                C2382d c2382d = C2382d.this;
                c2382d.l0(c2382d.f21055C0, j10);
            }
            C2382d.this.f21081a.S();
        }

        @Override // J0.A.d
        public void h0(J0.A a10, J0.A.c cVar) {
            if (cVar.a(4, 5, 13)) {
                C2382d.this.u0();
            }
            if (cVar.a(4, 5, 7, 13)) {
                C2382d.this.w0();
            }
            if (cVar.a(8, 13)) {
                C2382d.this.x0();
            }
            if (cVar.a(9, 13)) {
                C2382d.this.B0();
            }
            if (cVar.a(8, 9, 11, 0, 16, 17, 13)) {
                C2382d.this.t0();
            }
            if (cVar.a(11, 0, 13)) {
                C2382d.this.C0();
            }
            if (cVar.a(12, 13)) {
                C2382d.this.v0();
            }
            if (cVar.a(2, 13)) {
                C2382d.this.D0();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            J0.A a10 = C2382d.this.f21055C0;
            if (a10 == null) {
                return;
            }
            C2382d.this.f21081a.S();
            if (C2382d.this.f21099n == view) {
                if (a10.j0(9)) {
                    a10.r0();
                    return;
                }
                return;
            }
            if (C2382d.this.f21097m == view) {
                if (a10.j0(7)) {
                    a10.c0();
                    return;
                }
                return;
            }
            if (C2382d.this.f21103p == view) {
                if (a10.Q() == 4 || !a10.j0(12)) {
                    return;
                }
                a10.O0();
                return;
            }
            if (C2382d.this.f21105q == view) {
                if (a10.j0(11)) {
                    a10.P0();
                    return;
                }
                return;
            }
            if (C2382d.this.f21101o == view) {
                M0.G.t0(a10, C2382d.this.f21065H0);
                return;
            }
            if (C2382d.this.f21111t == view) {
                if (a10.j0(15)) {
                    a10.T(M0.w.a(a10.W(), C2382d.this.f21072M0));
                    return;
                }
                return;
            }
            if (C2382d.this.f21113u == view) {
                if (a10.j0(14)) {
                    a10.w0(!a10.L0());
                    return;
                }
                return;
            }
            if (C2382d.this.f21123z == view) {
                C2382d.this.f21081a.R();
                C2382d c2382d = C2382d.this;
                c2382d.V(c2382d.f21086f, C2382d.this.f21123z);
                return;
            }
            if (C2382d.this.f21050A == view) {
                C2382d.this.f21081a.R();
                C2382d c2382d2 = C2382d.this;
                c2382d2.V(c2382d2.f21087g, C2382d.this.f21050A);
            } else if (C2382d.this.f21052B == view) {
                C2382d.this.f21081a.R();
                C2382d c2382d3 = C2382d.this;
                c2382d3.V(c2382d3.f21089i, C2382d.this.f21052B);
            } else if (C2382d.this.f21117w == view) {
                C2382d.this.f21081a.R();
                C2382d c2382d4 = C2382d.this;
                c2382d4.V(c2382d4.f21088h, C2382d.this.f21117w);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C2382d.this.f21078S0) {
                C2382d.this.f21081a.S();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PlayerControlView.java */
    @Deprecated
    public interface InterfaceC0238d {
        void C(boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$e */
    /* JADX INFO: compiled from: PlayerControlView.java */
    final class e extends RecyclerView.h<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f21127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f21128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f21129c;

        public e(String[] strArr, float[] fArr) {
            this.f21127a = strArr;
            this.f21128b = fArr;
        }

        public static /* synthetic */ void j(e eVar, int i10, View view) {
            if (i10 != eVar.f21129c) {
                C2382d.this.setPlaybackSpeed(eVar.f21128b[i10]);
            }
            C2382d.this.f21093k.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: getItemCount */
        public int getGlobalSize() {
            return this.f21127a.length;
        }

        public String k() {
            return this.f21127a[this.f21129c];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, final int i10) {
            String[] strArr = this.f21127a;
            if (i10 < strArr.length) {
                iVar.f21139a.setText(strArr[i10]);
            }
            if (i10 == this.f21129c) {
                iVar.itemView.setSelected(true);
                iVar.f21140b.setVisibility(0);
            } else {
                iVar.itemView.setSelected(false);
                iVar.f21140b.setVisibility(4);
            }
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2382d.e.j(this.f21148a, i10, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(C2382d.this.getContext()).inflate(R$layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        public void n(float f10) {
            int i10 = 0;
            float f11 = Float.MAX_VALUE;
            int i11 = 0;
            while (true) {
                float[] fArr = this.f21128b;
                if (i10 >= fArr.length) {
                    this.f21129c = i11;
                    return;
                }
                float fAbs = Math.abs(f10 - fArr[i10]);
                if (fAbs < f11) {
                    i11 = i10;
                    f11 = fAbs;
                }
                i10++;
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
        private final TextView f21131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f21132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImageView f21133c;

        public g(View view) {
            super(view);
            if (M0.G.f7399a < 26) {
                view.setFocusable(true);
            }
            this.f21131a = (TextView) view.findViewById(R$id.exo_main_text);
            this.f21132b = (TextView) view.findViewById(R$id.exo_sub_text);
            this.f21133c = (ImageView) view.findViewById(R$id.exo_icon);
            view.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2382d.g gVar = this.f21150a;
                    C2382d.this.i0(gVar.getBindingAdapterPosition());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$h */
    /* JADX INFO: compiled from: PlayerControlView.java */
    class h extends RecyclerView.h<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f21135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f21136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Drawable[] f21137c;

        public h(String[] strArr, Drawable[] drawableArr) {
            this.f21135a = strArr;
            this.f21136b = new String[strArr.length];
            this.f21137c = drawableArr;
        }

        private boolean n(int i10) {
            if (C2382d.this.f21055C0 == null) {
                return false;
            }
            if (i10 == 0) {
                return C2382d.this.f21055C0.j0(13);
            }
            if (i10 != 1) {
                return true;
            }
            return C2382d.this.f21055C0.j0(30) && C2382d.this.f21055C0.j0(29);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: getItemCount */
        public int getGlobalSize() {
            return this.f21135a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public long getItemId(int i10) {
            return i10;
        }

        public boolean j() {
            return n(1) || n(0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(g gVar, int i10) {
            if (n(i10)) {
                gVar.itemView.setLayoutParams(new RecyclerView.q(-1, -2));
            } else {
                gVar.itemView.setLayoutParams(new RecyclerView.q(0, 0));
            }
            gVar.f21131a.setText(this.f21135a[i10]);
            if (this.f21136b[i10] == null) {
                gVar.f21132b.setVisibility(8);
            } else {
                gVar.f21132b.setText(this.f21136b[i10]);
            }
            if (this.f21137c[i10] == null) {
                gVar.f21133c.setVisibility(8);
            } else {
                gVar.f21133c.setImageDrawable(this.f21137c[i10]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public g onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return C2382d.this.new g(LayoutInflater.from(C2382d.this.getContext()).inflate(R$layout.exo_styled_settings_list_item, viewGroup, false));
        }

        public void m(int i10, String str) {
            this.f21136b[i10] = str;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$i */
    /* JADX INFO: compiled from: PlayerControlView.java */
    private static class i extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f21139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f21140b;

        public i(View view) {
            super(view);
            if (M0.G.f7399a < 26) {
                view.setFocusable(true);
            }
            this.f21139a = (TextView) view.findViewById(R$id.exo_text);
            this.f21140b = view.findViewById(R$id.exo_check);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$k */
    /* JADX INFO: compiled from: PlayerControlView.java */
    static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final I.a f21142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f21144c;

        public k(I i10, int i11, int i12, String str) {
            this.f21142a = i10.a().get(i11);
            this.f21143b = i12;
            this.f21144c = str;
        }

        public boolean a() {
            return this.f21142a.g(this.f21143b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$l */
    /* JADX INFO: compiled from: PlayerControlView.java */
    abstract class l extends RecyclerView.h<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected List<k> f21145a = new ArrayList();

        protected l() {
        }

        public static /* synthetic */ void j(l lVar, J0.A a10, J0.F f10, k kVar, View view) {
            lVar.getClass();
            if (a10.j0(29)) {
                a10.M0(a10.q0().a().H(new J0.G(f10, AbstractC5173t.C(Integer.valueOf(kVar.f21143b)))).J(kVar.f21142a.c(), false).C());
                lVar.o(kVar.f21144c);
                C2382d.this.f21093k.dismiss();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: getItemCount */
        public int getGlobalSize() {
            if (this.f21145a.isEmpty()) {
                return 0;
            }
            return this.f21145a.size() + 1;
        }

        protected void k() {
            this.f21145a = Collections.EMPTY_LIST;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: l */
        public void onBindViewHolder(i iVar, int i10) {
            final J0.A a10 = C2382d.this.f21055C0;
            if (a10 == null) {
                return;
            }
            if (i10 == 0) {
                m(iVar);
                return;
            }
            final k kVar = this.f21145a.get(i10 - 1);
            final J0.F fA = kVar.f21142a.a();
            boolean z10 = a10.q0().f3208A.get(fA) != null && kVar.a();
            iVar.f21139a.setText(kVar.f21144c);
            iVar.f21140b.setVisibility(z10 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2382d.l.j(this.f21152a, a10, fA, kVar, view);
                }
            });
        }

        protected abstract void m(i iVar);

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(C2382d.this.getContext()).inflate(R$layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        protected abstract void o(String str);
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$m */
    /* JADX INFO: compiled from: PlayerControlView.java */
    @Deprecated
    public interface m {
        void A(int i10);
    }

    static {
        J0.v.a("media3.ui");
        f21049T0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public C2382d(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2) {
        final C2382d c2382d;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z16;
        boolean z17;
        int i24;
        TextView textView;
        Context context2;
        c cVar;
        final C2382d c2382d2;
        boolean z18;
        super(context, attributeSet, i10);
        int i25 = R$layout.exo_player_control_view;
        int resourceId = R$drawable.exo_styled_controls_play;
        int i26 = R$drawable.exo_styled_controls_pause;
        int resourceId2 = R$drawable.exo_styled_controls_next;
        int i27 = R$drawable.exo_styled_controls_simple_fastforward;
        int i28 = R$drawable.exo_styled_controls_previous;
        int i29 = R$drawable.exo_styled_controls_simple_rewind;
        int i30 = R$drawable.exo_styled_controls_fullscreen_exit;
        int resourceId3 = R$drawable.exo_styled_controls_fullscreen_enter;
        int i31 = R$drawable.exo_styled_controls_repeat_off;
        int resourceId4 = R$drawable.exo_styled_controls_repeat_one;
        int i32 = R$drawable.exo_styled_controls_repeat_all;
        int i33 = R$drawable.exo_styled_controls_shuffle_on;
        int i34 = R$drawable.exo_styled_controls_shuffle_off;
        int i35 = R$drawable.exo_styled_controls_subtitle_on;
        int i36 = R$drawable.exo_styled_controls_subtitle_off;
        int i37 = R$drawable.exo_styled_controls_vr;
        this.f21065H0 = true;
        this.f21070K0 = 5000;
        this.f21072M0 = 0;
        this.f21071L0 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.PlayerControlView, i10, 0);
            try {
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_controller_layout_id, i25);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_play_icon, resourceId);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_pause_icon, i26);
                resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_next_icon, resourceId2);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_fastforward_icon, i27);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_previous_icon, i28);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_rewind_icon, i29);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_fullscreen_exit_icon, i30);
                resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_fullscreen_enter_icon, resourceId3);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_repeat_off_icon, i31);
                resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_repeat_one_icon, resourceId4);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_repeat_all_icon, i32);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_shuffle_on_icon, i33);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_shuffle_off_icon, i34);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_subtitle_on_icon, i35);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_subtitle_off_icon, i36);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_vr_icon, i37);
                c2382d = this;
                c2382d.f21070K0 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerControlView_show_timeout, c2382d.f21070K0);
                c2382d.f21072M0 = X(typedArrayObtainStyledAttributes, c2382d.f21072M0);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_rewind_button, true);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_fastforward_button, true);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_previous_button, true);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_next_button, true);
                boolean z23 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_shuffle_button, false);
                boolean z24 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_subtitle_button, false);
                boolean z25 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_vr_button, false);
                c2382d.setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerControlView_time_bar_min_update_interval, c2382d.f21071L0));
                boolean z26 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_animation_enabled, true);
                typedArrayObtainStyledAttributes.recycle();
                i15 = resourceId5;
                i16 = resourceId13;
                z15 = z26;
                i20 = resourceId8;
                i13 = resourceId10;
                i14 = resourceId12;
                i17 = resourceId14;
                i12 = resourceId15;
                i18 = resourceId16;
                i11 = resourceId17;
                z10 = z19;
                z16 = z20;
                z11 = z22;
                z12 = z23;
                z13 = z24;
                z14 = z25;
                i19 = resourceId7;
                i21 = resourceId9;
                i22 = resourceId11;
                i23 = resourceId6;
                z17 = z21;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            c2382d = this;
            i11 = i37;
            i12 = i35;
            i13 = i30;
            i14 = i32;
            i15 = i25;
            i16 = i33;
            i17 = i34;
            i18 = i36;
            z10 = true;
            z11 = true;
            z12 = false;
            z13 = false;
            z14 = false;
            z15 = true;
            i19 = i27;
            i20 = i28;
            i21 = i29;
            i22 = i31;
            i23 = i26;
            z16 = true;
            z17 = true;
        }
        int i38 = resourceId4;
        int i39 = resourceId2;
        int i40 = resourceId3;
        int i41 = resourceId;
        LayoutInflater.from(context).inflate(i15, c2382d);
        c2382d.setDescendantFocusability(262144);
        c cVar2 = new c();
        c2382d.f21083c = cVar2;
        c2382d.f21084d = new CopyOnWriteArrayList<>();
        c2382d.f21064H = new J0.E.b();
        c2382d.f21066I = new J0.E.c();
        StringBuilder sb2 = new StringBuilder();
        c2382d.f21060F = sb2;
        c2382d.f21062G = new Formatter(sb2, Locale.getDefault());
        c2382d.f21073N0 = new long[0];
        c2382d.f21074O0 = new boolean[0];
        c2382d.f21075P0 = new long[0];
        c2382d.f21076Q0 = new boolean[0];
        c2382d.f21068J = new Runnable() { // from class: M1.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f7495a.w0();
            }
        };
        c2382d.f21054C = (TextView) c2382d.findViewById(R$id.exo_duration);
        c2382d.f21056D = (TextView) c2382d.findViewById(R$id.exo_position);
        ImageView imageView = (ImageView) c2382d.findViewById(R$id.exo_subtitle);
        c2382d.f21117w = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(cVar2);
        }
        ImageView imageView2 = (ImageView) c2382d.findViewById(R$id.exo_fullscreen);
        c2382d.f21119x = imageView2;
        b0(imageView2, new View.OnClickListener() { // from class: M1.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7496a.g0(view);
            }
        });
        ImageView imageView3 = (ImageView) c2382d.findViewById(R$id.exo_minimal_fullscreen);
        c2382d.f21121y = imageView3;
        b0(imageView3, new View.OnClickListener() { // from class: M1.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7496a.g0(view);
            }
        });
        View viewFindViewById = c2382d.findViewById(R$id.exo_settings);
        c2382d.f21123z = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(cVar2);
        }
        View viewFindViewById2 = c2382d.findViewById(R$id.exo_playback_speed);
        c2382d.f21050A = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(cVar2);
        }
        View viewFindViewById3 = c2382d.findViewById(R$id.exo_audio_track);
        c2382d.f21052B = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(cVar2);
        }
        G g10 = (G) c2382d.findViewById(R$id.exo_progress);
        View viewFindViewById4 = c2382d.findViewById(R$id.exo_progress_placeholder);
        if (g10 != null) {
            c2382d.f21058E = g10;
            i24 = i22;
            textView = null;
            context2 = context;
            cVar = cVar2;
            c2382d2 = c2382d;
        } else if (viewFindViewById4 != null) {
            i24 = i22;
            c2382d2 = this;
            context2 = context;
            cVar = cVar2;
            textView = null;
            C2380b c2380b = new C2380b(context2, null, 0, attributeSet2, R$style.ExoStyledControls_TimeBar);
            c2380b.setId(R$id.exo_progress);
            c2380b.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(c2380b, iIndexOfChild);
            c2382d2.f21058E = c2380b;
        } else {
            i24 = i22;
            textView = null;
            context2 = context;
            cVar = cVar2;
            c2382d2 = c2382d;
            c2382d2.f21058E = null;
        }
        G g11 = c2382d2.f21058E;
        if (g11 != null) {
            g11.a(cVar);
        }
        Resources resources = context2.getResources();
        c2382d2.f21082b = resources;
        ImageView imageView4 = (ImageView) c2382d2.findViewById(R$id.exo_play_pause);
        c2382d2.f21101o = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(cVar);
        }
        ImageView imageView5 = (ImageView) c2382d2.findViewById(R$id.exo_prev);
        c2382d2.f21097m = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(M0.G.U(context2, resources, i20));
            imageView5.setOnClickListener(cVar);
        }
        ImageView imageView6 = (ImageView) c2382d2.findViewById(R$id.exo_next);
        c2382d2.f21099n = imageView6;
        if (imageView6 != null) {
            imageView6.setImageDrawable(M0.G.U(context2, resources, i39));
            imageView6.setOnClickListener(cVar);
        }
        Typeface typefaceH = p001a0.f.h(context2, R$font.roboto_medium_numbers);
        ImageView imageView7 = (ImageView) c2382d2.findViewById(R$id.exo_rew);
        TextView textView2 = (TextView) c2382d2.findViewById(R$id.exo_rew_with_amount);
        if (imageView7 != null) {
            imageView7.setImageDrawable(M0.G.U(context2, resources, i21));
            c2382d2.f21105q = imageView7;
            c2382d2.f21109s = textView;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceH);
            c2382d2.f21109s = textView2;
            c2382d2.f21105q = textView2;
        } else {
            c2382d2.f21109s = textView;
            c2382d2.f21105q = textView;
        }
        View view = c2382d2.f21105q;
        if (view != null) {
            view.setOnClickListener(cVar);
        }
        ImageView imageView8 = (ImageView) c2382d2.findViewById(R$id.exo_ffwd);
        TextView textView3 = (TextView) c2382d2.findViewById(R$id.exo_ffwd_with_amount);
        if (imageView8 != null) {
            imageView8.setImageDrawable(M0.G.U(context2, resources, i19));
            c2382d2.f21103p = imageView8;
            c2382d2.f21107r = textView;
        } else if (textView3 != null) {
            textView3.setTypeface(typefaceH);
            c2382d2.f21107r = textView3;
            c2382d2.f21103p = textView3;
        } else {
            c2382d2.f21107r = textView;
            c2382d2.f21103p = textView;
        }
        View view2 = c2382d2.f21103p;
        if (view2 != null) {
            view2.setOnClickListener(cVar);
        }
        ImageView imageView9 = (ImageView) c2382d2.findViewById(R$id.exo_repeat_toggle);
        c2382d2.f21111t = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(cVar);
        }
        ImageView imageView10 = (ImageView) c2382d2.findViewById(R$id.exo_shuffle);
        c2382d2.f21113u = imageView10;
        if (imageView10 != null) {
            imageView10.setOnClickListener(cVar);
        }
        c2382d2.f21106q0 = resources.getInteger(R$integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        c2382d2.f21108r0 = resources.getInteger(R$integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        ImageView imageView11 = (ImageView) c2382d2.findViewById(R$id.exo_vr);
        c2382d2.f21115v = imageView11;
        if (imageView11 != null) {
            imageView11.setImageDrawable(M0.G.U(context2, resources, i11));
            c2382d2.p0(false, imageView11);
        }
        w wVar = new w(c2382d2);
        c2382d2.f21081a = wVar;
        wVar.T(z15);
        h hVar = c2382d2.new h(new String[]{resources.getString(R$string.exo_controls_playback_speed), resources.getString(R$string.exo_track_selection_title_audio)}, new Drawable[]{M0.G.U(context2, resources, R$drawable.exo_styled_controls_speed), M0.G.U(context2, resources, R$drawable.exo_styled_controls_audiotrack)});
        c2382d2.f21086f = hVar;
        c2382d2.f21095l = resources.getDimensionPixelSize(R$dimen.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context2).inflate(R$layout.exo_styled_settings_list, (ViewGroup) null);
        c2382d2.f21085e = recyclerView;
        recyclerView.setAdapter(hVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(c2382d2.getContext()));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        c2382d2.f21093k = popupWindow;
        if (M0.G.f7399a < 23) {
            z18 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z18 = false;
        }
        popupWindow.setOnDismissListener(cVar);
        c2382d2.f21078S0 = true;
        c2382d2.f21091j = new M1.d(c2382d2.getResources());
        c2382d2.f21114u0 = M0.G.U(context2, resources, i12);
        c2382d2.f21116v0 = M0.G.U(context2, resources, i18);
        c2382d2.f21118w0 = resources.getString(R$string.exo_controls_cc_enabled_description);
        c2382d2.f21120x0 = resources.getString(R$string.exo_controls_cc_disabled_description);
        c2382d2.f21088h = new j();
        c2382d2.f21089i = new b();
        c2382d2.f21087g = c2382d2.new e(resources.getStringArray(R$array.exo_controls_playback_speeds), f21049T0);
        c2382d2.f21079V = M0.G.U(context2, resources, i41);
        c2382d2.f21080W = M0.G.U(context2, resources, i23);
        c2382d2.f21122y0 = M0.G.U(context2, resources, i13);
        c2382d2.f21124z0 = M0.G.U(context2, resources, i40);
        c2382d2.f21090i0 = M0.G.U(context2, resources, i24);
        c2382d2.f21092j0 = M0.G.U(context2, resources, i38);
        c2382d2.f21094k0 = M0.G.U(context2, resources, i14);
        c2382d2.f21102o0 = M0.G.U(context2, resources, i16);
        c2382d2.f21104p0 = M0.G.U(context2, resources, i17);
        c2382d2.f21051A0 = resources.getString(R$string.exo_controls_fullscreen_exit_description);
        c2382d2.f21053B0 = resources.getString(R$string.exo_controls_fullscreen_enter_description);
        c2382d2.f21096l0 = resources.getString(R$string.exo_controls_repeat_off_description);
        c2382d2.f21098m0 = resources.getString(R$string.exo_controls_repeat_one_description);
        c2382d2.f21100n0 = resources.getString(R$string.exo_controls_repeat_all_description);
        c2382d2.f21110s0 = resources.getString(R$string.exo_controls_shuffle_on_description);
        c2382d2.f21112t0 = resources.getString(R$string.exo_controls_shuffle_off_description);
        wVar.U((ViewGroup) c2382d2.findViewById(R$id.exo_bottom_bar), true);
        wVar.U(c2382d2.f21103p, z16);
        wVar.U(c2382d2.f21105q, z10);
        wVar.U(imageView5, z17);
        wVar.U(imageView6, z11);
        wVar.U(imageView10, z12);
        wVar.U(imageView, z13);
        wVar.U(imageView11, z14);
        wVar.U(imageView9, c2382d2.f21072M0 != 0 ? true : z18);
        c2382d2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: M1.g
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i42, int i43, int i44, int i45, int i46, int i47, int i48, int i49) {
                this.f7497a.h0(view3, i42, i43, i44, i45, i46, i47, i48, i49);
            }
        });
    }

    private void A0() {
        this.f21085e.measure(0, 0);
        this.f21093k.setWidth(Math.min(this.f21085e.getMeasuredWidth(), getWidth() - (this.f21095l * 2)));
        this.f21093k.setHeight(Math.min(getHeight() - (this.f21095l * 2), this.f21085e.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0() {
        ImageView imageView;
        if (e0() && this.f21061F0 && (imageView = this.f21113u) != null) {
            J0.A a10 = this.f21055C0;
            if (!this.f21081a.A(imageView)) {
                p0(false, this.f21113u);
                return;
            }
            if (a10 == null || !a10.j0(14)) {
                p0(false, this.f21113u);
                this.f21113u.setImageDrawable(this.f21104p0);
                this.f21113u.setContentDescription(this.f21112t0);
            } else {
                p0(true, this.f21113u);
                this.f21113u.setImageDrawable(a10.L0() ? this.f21102o0 : this.f21104p0);
                this.f21113u.setContentDescription(a10.L0() ? this.f21110s0 : this.f21112t0);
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
        int i10;
        long jL0;
        J0.E.c cVar;
        long j10;
        J0.A a10 = this.f21055C0;
        if (a10 == null) {
            return;
        }
        boolean z10 = true;
        this.f21067I0 = this.f21063G0 && T(a10, this.f21066I);
        long j11 = 0;
        this.f21077R0 = 0L;
        J0.E eO0 = a10.j0(17) ? a10.o0() : J0.E.f3116a;
        long j12 = -9223372036854775807L;
        if (!eO0.q()) {
            int iJ0 = a10.J0();
            boolean z11 = this.f21067I0;
            int i11 = z11 ? 0 : iJ0;
            int iP = z11 ? eO0.p() - 1 : iJ0;
            i10 = 0;
            long j13 = 0;
            while (i11 <= iP) {
                if (i11 == iJ0) {
                    this.f21077R0 = M0.G.h1(j13);
                }
                eO0.n(i11, this.f21066I);
                J0.E.c cVar2 = this.f21066I;
                boolean z12 = z10;
                long j14 = j11;
                if (cVar2.f3160m == j12) {
                    C1466a.g(this.f21067I0 ^ z12);
                    break;
                }
                int i12 = cVar2.f3161n;
                while (true) {
                    cVar = this.f21066I;
                    if (i12 <= cVar.f3162o) {
                        eO0.f(i12, this.f21064H);
                        int iO = this.f21064H.o();
                        int iC = this.f21064H.c();
                        while (iO < iC) {
                            long jF = this.f21064H.f(iO);
                            if (jF == Long.MIN_VALUE) {
                                j10 = j12;
                                long j15 = this.f21064H.f3128d;
                                if (j15 != j10) {
                                    jF = j15;
                                }
                                iO++;
                                j12 = j10;
                            } else {
                                j10 = j12;
                            }
                            long jN = jF + this.f21064H.n();
                            if (jN >= j14) {
                                long[] jArr = this.f21073N0;
                                if (i10 == jArr.length) {
                                    ?? length = jArr.length == 0 ? z12 : jArr.length * 2;
                                    this.f21073N0 = Arrays.copyOf(jArr, (int) length);
                                    this.f21074O0 = Arrays.copyOf(this.f21074O0, (int) length);
                                }
                                this.f21073N0[i10] = M0.G.h1(j13 + jN);
                                this.f21074O0[i10] = this.f21064H.p(iO);
                                i10++;
                            }
                            iO++;
                            j12 = j10;
                        }
                        i12++;
                    }
                }
                j13 += cVar.f3160m;
                i11++;
                z10 = z12;
                j11 = j14;
            }
            jL0 = j13;
        } else if (a10.j0(16)) {
            long jY0 = a10.y0();
            if (jY0 != -9223372036854775807L) {
                jL0 = M0.G.L0(jY0);
                i10 = 0;
            } else {
                i10 = 0;
                jL0 = 0;
            }
        } else {
            i10 = 0;
            jL0 = 0;
        }
        long jH1 = M0.G.h1(jL0);
        TextView textView = this.f21054C;
        if (textView != null) {
            textView.setText(M0.G.k0(this.f21060F, this.f21062G, jH1));
        }
        G g10 = this.f21058E;
        if (g10 != null) {
            g10.setDuration(jH1);
            int length2 = this.f21075P0.length;
            int i13 = i10 + length2;
            long[] jArr2 = this.f21073N0;
            if (i13 > jArr2.length) {
                this.f21073N0 = Arrays.copyOf(jArr2, i13);
                this.f21074O0 = Arrays.copyOf(this.f21074O0, i13);
            }
            System.arraycopy(this.f21075P0, 0, this.f21073N0, i10, length2);
            System.arraycopy(this.f21076Q0, 0, this.f21074O0, i10, length2);
            this.f21058E.b(this.f21073N0, this.f21074O0, i13);
        }
        w0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0() {
        a0();
        p0(this.f21088h.getGlobalSize() > 0, this.f21117w);
        z0();
    }

    private static boolean T(J0.A a10, J0.E.c cVar) {
        J0.E eO0;
        int iP;
        if (!a10.j0(17) || (iP = (eO0 = a10.o0()).p()) <= 1 || iP > 100) {
            return false;
        }
        for (int i10 = 0; i10 < iP; i10++) {
            if (eO0.n(i10, cVar).f3160m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(RecyclerView.h<?> hVar, View view) {
        this.f21085e.setAdapter(hVar);
        A0();
        this.f21078S0 = false;
        this.f21093k.dismiss();
        this.f21078S0 = true;
        this.f21093k.showAsDropDown(view, (getWidth() - this.f21093k.getWidth()) - this.f21095l, (-this.f21093k.getHeight()) - this.f21095l);
    }

    private AbstractC5173t<k> W(I i10, int i11) {
        AbstractC5173t.a aVar = new AbstractC5173t.a();
        AbstractC5173t<I.a> abstractC5173tA = i10.a();
        for (int i12 = 0; i12 < abstractC5173tA.size(); i12++) {
            I.a aVar2 = abstractC5173tA.get(i12);
            if (aVar2.c() == i11) {
                for (int i13 = 0; i13 < aVar2.f3281a; i13++) {
                    if (aVar2.h(i13)) {
                        J0.r rVarB = aVar2.b(i13);
                        if ((rVarB.f3454e & 2) == 0) {
                            aVar.a(new k(i10, i12, i13, this.f21091j.a(rVarB)));
                        }
                    }
                }
            }
        }
        return aVar.k();
    }

    private static int X(TypedArray typedArray, int i10) {
        return typedArray.getInt(R$styleable.PlayerControlView_repeat_toggle_modes, i10);
    }

    private void a0() {
        this.f21088h.k();
        this.f21089i.k();
        J0.A a10 = this.f21055C0;
        if (a10 != null && a10.j0(30) && this.f21055C0.j0(29)) {
            I iE0 = this.f21055C0.e0();
            this.f21089i.r(W(iE0, 1));
            if (this.f21081a.A(this.f21117w)) {
                this.f21088h.q(W(iE0, 3));
            } else {
                this.f21088h.q(AbstractC5173t.B());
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
    private static boolean d0(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(View view) {
        if (this.f21057D0 == null) {
            return;
        }
        boolean z10 = !this.f21059E0;
        this.f21059E0 = z10;
        r0(this.f21119x, z10);
        r0(this.f21121y, this.f21059E0);
        InterfaceC0238d interfaceC0238d = this.f21057D0;
        if (interfaceC0238d != null) {
            interfaceC0238d.C(this.f21059E0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i13 - i11;
        int i19 = i17 - i15;
        if (!(i12 - i10 == i16 - i14 && i18 == i19) && this.f21093k.isShowing()) {
            A0();
            this.f21093k.update(view, (getWidth() - this.f21093k.getWidth()) - this.f21095l, (-this.f21093k.getHeight()) - this.f21095l, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(int i10) {
        if (i10 == 0) {
            V(this.f21087g, (View) C1466a.e(this.f21123z));
        } else if (i10 == 1) {
            V(this.f21089i, (View) C1466a.e(this.f21123z));
        } else {
            this.f21093k.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(J0.A a10, long j10) {
        if (this.f21067I0) {
            if (a10.j0(17) && a10.j0(10)) {
                J0.E eO0 = a10.o0();
                int iP = eO0.p();
                int i10 = 0;
                while (true) {
                    long jD = eO0.n(i10, this.f21066I).d();
                    if (j10 < jD) {
                        break;
                    }
                    if (i10 == iP - 1) {
                        j10 = jD;
                        break;
                    } else {
                        j10 -= jD;
                        i10++;
                    }
                }
                a10.t0(i10, j10);
            }
        } else if (a10.j0(5)) {
            a10.L(j10);
        }
        w0();
    }

    private boolean m0() {
        J0.A a10 = this.f21055C0;
        if (a10 == null || !a10.j0(1)) {
            return false;
        }
        return (this.f21055C0.j0(17) && this.f21055C0.o0().q()) ? false : true;
    }

    private void p0(boolean z10, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z10);
        view.setAlpha(z10 ? this.f21106q0 : this.f21108r0);
    }

    private void q0() {
        J0.A a10 = this.f21055C0;
        int iE0 = (int) ((a10 != null ? a10.E0() : 15000L) / 1000);
        TextView textView = this.f21107r;
        if (textView != null) {
            textView.setText(String.valueOf(iE0));
        }
        View view = this.f21103p;
        if (view != null) {
            view.setContentDescription(this.f21082b.getQuantityString(R$plurals.exo_controls_fastforward_by_amount_description, iE0, Integer.valueOf(iE0)));
        }
    }

    private void r0(ImageView imageView, boolean z10) {
        if (imageView == null) {
            return;
        }
        if (z10) {
            imageView.setImageDrawable(this.f21122y0);
            imageView.setContentDescription(this.f21051A0);
        } else {
            imageView.setImageDrawable(this.f21124z0);
            imageView.setContentDescription(this.f21053B0);
        }
    }

    private static void s0(View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f10) {
        J0.A a10 = this.f21055C0;
        if (a10 == null || !a10.j0(13)) {
            return;
        }
        J0.A a11 = this.f21055C0;
        a11.n(a11.p().b(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0() {
        boolean zJ0;
        boolean zJ1;
        boolean zJ2;
        boolean zJ3;
        boolean zJ4;
        if (e0() && this.f21061F0) {
            J0.A a10 = this.f21055C0;
            if (a10 != null) {
                zJ0 = (this.f21063G0 && T(a10, this.f21066I)) ? a10.j0(10) : a10.j0(5);
                zJ2 = a10.j0(7);
                zJ3 = a10.j0(11);
                zJ4 = a10.j0(12);
                zJ1 = a10.j0(9);
            } else {
                zJ0 = false;
                zJ1 = false;
                zJ2 = false;
                zJ3 = false;
                zJ4 = false;
            }
            if (zJ3) {
                y0();
            }
            if (zJ4) {
                q0();
            }
            p0(zJ2, this.f21097m);
            p0(zJ3, this.f21105q);
            p0(zJ4, this.f21103p);
            p0(zJ1, this.f21099n);
            G g10 = this.f21058E;
            if (g10 != null) {
                g10.setEnabled(zJ0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        if (e0() && this.f21061F0 && this.f21101o != null) {
            boolean zZ0 = M0.G.Z0(this.f21055C0, this.f21065H0);
            Drawable drawable = zZ0 ? this.f21079V : this.f21080W;
            int i10 = zZ0 ? R$string.exo_controls_play_description : R$string.exo_controls_pause_description;
            this.f21101o.setImageDrawable(drawable);
            this.f21101o.setContentDescription(this.f21082b.getString(i10));
            p0(m0(), this.f21101o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0() {
        J0.A a10 = this.f21055C0;
        if (a10 == null) {
            return;
        }
        this.f21087g.n(a10.p().f3780a);
        this.f21086f.m(0, this.f21087g.k());
        z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0() {
        long jF0;
        long jN0;
        if (e0() && this.f21061F0) {
            J0.A a10 = this.f21055C0;
            if (a10 == null || !a10.j0(16)) {
                jF0 = 0;
                jN0 = 0;
            } else {
                jF0 = this.f21077R0 + a10.F0();
                jN0 = this.f21077R0 + a10.N0();
            }
            TextView textView = this.f21056D;
            if (textView != null && !this.f21069J0) {
                textView.setText(M0.G.k0(this.f21060F, this.f21062G, jF0));
            }
            G g10 = this.f21058E;
            if (g10 != null) {
                g10.setPosition(jF0);
                this.f21058E.setBufferedPosition(jN0);
            }
            removeCallbacks(this.f21068J);
            int iQ = a10 == null ? 1 : a10.Q();
            if (a10 == null || !a10.I0()) {
                if (iQ == 4 || iQ == 1) {
                    return;
                }
                postDelayed(this.f21068J, 1000L);
                return;
            }
            G g11 = this.f21058E;
            long jMin = Math.min(g11 != null ? g11.getPreferredUpdateDelay() : 1000L, 1000 - (jF0 % 1000));
            float f10 = a10.p().f3780a;
            postDelayed(this.f21068J, M0.G.p(f10 > 0.0f ? (long) (jMin / f10) : 1000L, this.f21071L0, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0() {
        ImageView imageView;
        if (e0() && this.f21061F0 && (imageView = this.f21111t) != null) {
            if (this.f21072M0 == 0) {
                p0(false, imageView);
                return;
            }
            J0.A a10 = this.f21055C0;
            if (a10 == null || !a10.j0(15)) {
                p0(false, this.f21111t);
                this.f21111t.setImageDrawable(this.f21090i0);
                this.f21111t.setContentDescription(this.f21096l0);
                return;
            }
            p0(true, this.f21111t);
            int iW = a10.W();
            if (iW == 0) {
                this.f21111t.setImageDrawable(this.f21090i0);
                this.f21111t.setContentDescription(this.f21096l0);
            } else if (iW == 1) {
                this.f21111t.setImageDrawable(this.f21092j0);
                this.f21111t.setContentDescription(this.f21098m0);
            } else {
                if (iW != 2) {
                    return;
                }
                this.f21111t.setImageDrawable(this.f21094k0);
                this.f21111t.setContentDescription(this.f21100n0);
            }
        }
    }

    private void y0() {
        J0.A a10 = this.f21055C0;
        int iS0 = (int) ((a10 != null ? a10.S0() : 5000L) / 1000);
        TextView textView = this.f21109s;
        if (textView != null) {
            textView.setText(String.valueOf(iS0));
        }
        View view = this.f21105q;
        if (view != null) {
            view.setContentDescription(this.f21082b.getQuantityString(R$plurals.exo_controls_rewind_by_amount_description, iS0, Integer.valueOf(iS0)));
        }
    }

    private void z0() {
        p0(this.f21086f.j(), this.f21123z);
    }

    @Deprecated
    public void S(m mVar) {
        C1466a.e(mVar);
        this.f21084d.add(mVar);
    }

    public boolean U(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        J0.A a10 = this.f21055C0;
        if (a10 == null || !d0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (a10.Q() == 4 || !a10.j0(12)) {
                return true;
            }
            a10.O0();
            return true;
        }
        if (keyCode == 89 && a10.j0(11)) {
            a10.P0();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            M0.G.t0(a10, this.f21065H0);
            return true;
        }
        if (keyCode == 87) {
            if (!a10.j0(9)) {
                return true;
            }
            a10.r0();
            return true;
        }
        if (keyCode == 88) {
            if (!a10.j0(7)) {
                return true;
            }
            a10.c0();
            return true;
        }
        if (keyCode == 126) {
            M0.G.s0(a10);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        M0.G.r0(a10);
        return true;
    }

    public void Y() {
        this.f21081a.C();
    }

    public void Z() {
        this.f21081a.F();
    }

    public boolean c0() {
        return this.f21081a.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return U(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean e0() {
        return getVisibility() == 0;
    }

    void f0() {
        Iterator<m> it = this.f21084d.iterator();
        while (it.hasNext()) {
            it.next().A(getVisibility());
        }
    }

    public J0.A getPlayer() {
        return this.f21055C0;
    }

    public int getRepeatToggleModes() {
        return this.f21072M0;
    }

    public boolean getShowShuffleButton() {
        return this.f21081a.A(this.f21113u);
    }

    public boolean getShowSubtitleButton() {
        return this.f21081a.A(this.f21117w);
    }

    public int getShowTimeoutMs() {
        return this.f21070K0;
    }

    public boolean getShowVrButton() {
        return this.f21081a.A(this.f21115v);
    }

    @Deprecated
    public void j0(m mVar) {
        this.f21084d.remove(mVar);
    }

    void k0() {
        ImageView imageView = this.f21101o;
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    public void n0() {
        this.f21081a.X();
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
        this.f21081a.K();
        this.f21061F0 = true;
        if (c0()) {
            this.f21081a.S();
        }
        o0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f21081a.L();
        this.f21061F0 = false;
        removeCallbacks(this.f21068J);
        this.f21081a.R();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f21081a.M(z10, i10, i11, i12, i13);
    }

    public void setAnimationEnabled(boolean z10) {
        this.f21081a.T(z10);
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(InterfaceC0238d interfaceC0238d) {
        this.f21057D0 = interfaceC0238d;
        s0(this.f21119x, interfaceC0238d != null);
        s0(this.f21121y, interfaceC0238d != null);
    }

    public void setPlayer(J0.A a10) {
        C1466a.g(Looper.myLooper() == Looper.getMainLooper());
        C1466a.a(a10 == null || a10.p0() == Looper.getMainLooper());
        J0.A a11 = this.f21055C0;
        if (a11 == a10) {
            return;
        }
        if (a11 != null) {
            a11.m0(this.f21083c);
        }
        this.f21055C0 = a10;
        if (a10 != null) {
            a10.h0(this.f21083c);
        }
        o0();
    }

    public void setRepeatToggleModes(int i10) {
        this.f21072M0 = i10;
        J0.A a10 = this.f21055C0;
        if (a10 != null && a10.j0(15)) {
            int iW = this.f21055C0.W();
            if (i10 == 0 && iW != 0) {
                this.f21055C0.T(0);
            } else if (i10 == 1 && iW == 2) {
                this.f21055C0.T(1);
            } else if (i10 == 2 && iW == 1) {
                this.f21055C0.T(2);
            }
        }
        this.f21081a.U(this.f21111t, i10 != 0);
        x0();
    }

    public void setShowFastForwardButton(boolean z10) {
        this.f21081a.U(this.f21103p, z10);
        t0();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z10) {
        this.f21063G0 = z10;
        C0();
    }

    public void setShowNextButton(boolean z10) {
        this.f21081a.U(this.f21099n, z10);
        t0();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z10) {
        this.f21065H0 = z10;
        u0();
    }

    public void setShowPreviousButton(boolean z10) {
        this.f21081a.U(this.f21097m, z10);
        t0();
    }

    public void setShowRewindButton(boolean z10) {
        this.f21081a.U(this.f21105q, z10);
        t0();
    }

    public void setShowShuffleButton(boolean z10) {
        this.f21081a.U(this.f21113u, z10);
        B0();
    }

    public void setShowSubtitleButton(boolean z10) {
        this.f21081a.U(this.f21117w, z10);
    }

    public void setShowTimeoutMs(int i10) {
        this.f21070K0 = i10;
        if (c0()) {
            this.f21081a.S();
        }
    }

    public void setShowVrButton(boolean z10) {
        this.f21081a.U(this.f21115v, z10);
    }

    public void setTimeBarMinUpdateInterval(int i10) {
        this.f21071L0 = M0.G.o(i10, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f21115v;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            p0(onClickListener != null, this.f21115v);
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
            if (C2382d.this.f21055C0 == null || !C2382d.this.f21055C0.j0(29)) {
                return;
            }
            C2382d.this.f21055C0.M0(C2382d.this.f21055C0.q0().a().D(3).G(-3).C());
            C2382d.this.f21093k.dismiss();
        }

        @Override // androidx.media3.ui.C2382d.l, androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, int i10) {
            super.onBindViewHolder(iVar, i10);
            if (i10 > 0) {
                iVar.f21140b.setVisibility(this.f21145a.get(i10 + (-1)).a() ? 0 : 4);
            }
        }

        @Override // androidx.media3.ui.C2382d.l
        public void m(i iVar) {
            boolean z10;
            iVar.f21139a.setText(R$string.exo_track_selection_none);
            int i10 = 0;
            while (true) {
                if (i10 >= this.f21145a.size()) {
                    z10 = true;
                    break;
                } else {
                    if (this.f21145a.get(i10).a()) {
                        z10 = false;
                        break;
                    }
                    i10++;
                }
            }
            iVar.f21140b.setVisibility(z10 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2382d.j.p(this.f21151a, view);
                }
            });
        }

        public void q(List<k> list) {
            boolean z10 = false;
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (list.get(i10).a()) {
                    z10 = true;
                    break;
                }
            }
            if (C2382d.this.f21117w != null) {
                ImageView imageView = C2382d.this.f21117w;
                C2382d c2382d = C2382d.this;
                imageView.setImageDrawable(z10 ? c2382d.f21114u0 : c2382d.f21116v0);
                C2382d.this.f21117w.setContentDescription(z10 ? C2382d.this.f21118w0 : C2382d.this.f21120x0);
            }
            this.f21145a = list;
        }

        @Override // androidx.media3.ui.C2382d.l
        public void o(String str) {
        }
    }

    public void setProgressUpdateListener(f fVar) {
    }
}
