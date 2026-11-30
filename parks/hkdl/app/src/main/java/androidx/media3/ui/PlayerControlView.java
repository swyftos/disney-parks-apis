package androidx.media3.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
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
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.license.LicenseCode;
import com.google.common.collect.j0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import x5.g0;
import x5.h0;
import x5.n0;
import z5.f0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class PlayerControlView extends FrameLayout {
    private static final float[] V0;
    private final ImageView A;
    private final ImageView B;
    private final String B0;
    private final ImageView C;
    private final String C0;
    private final ImageView D;
    private x5.z D0;
    private final ImageView E;
    private d E0;
    private final ImageView F;
    private boolean F0;
    private final View G;
    private boolean G0;
    private final View H;
    private boolean H0;
    private final View I;
    private boolean I0;
    private final TextView J;
    private boolean J0;
    private final TextView K;
    private boolean K0;
    private final e0 L;
    private int L0;
    private final StringBuilder M;
    private boolean M0;
    private final Formatter N;
    private int N0;
    private final x5.d0.b O;
    private int O0;
    private final x5.d0.c P;
    private long[] P0;
    private final Runnable Q;
    private boolean[] Q0;
    private final Drawable R;
    private long[] R0;
    private final Drawable S;
    private boolean[] S0;
    private final Drawable T;
    private long T0;
    private final Drawable U;
    private boolean U0;
    private final Drawable V;
    private final String W;
    private final u a;
    private final String a0;
    private final Resources b;
    private final String b0;
    private final Handler c;
    private final Drawable c0;
    private final c d;
    private final Drawable d0;
    private final Class<?> e;
    private final float e0;
    private final Method f;
    private final float f0;
    private final Method g;
    private final String g0;
    private final Class<?> h;
    private final String h0;
    private final Method i;
    private final Drawable i0;
    private final Method j;
    private final Drawable j0;
    private final CopyOnWriteArrayList<m> k;
    private final String k0;
    private final RecyclerView l;
    private final String l0;
    private final h m;
    private final Drawable m0;
    private final e n;
    private final Drawable n0;
    private final j o;
    private final b p;
    private final o8.x q;
    private final PopupWindow r;
    private final int s;
    private final ImageView t;
    private final ImageView u;
    private final ImageView v;
    private final View w;
    private final View x;
    private final TextView y;
    private final TextView z;

    class a implements com.google.common.util.concurrent.h<View> {
        final /* synthetic */ View a;
        final /* synthetic */ ViewGroup b;

        a(View view, ViewGroup viewGroup) {
            this.a = view;
            this.b = viewGroup;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(View view) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            if (layoutParams == null) {
                throw new IllegalStateException("The media route button placeholder missing layout params.");
            }
            view.setId(o8.q.w);
            view.setLayoutParams(layoutParams);
            int iIndexOfChild = this.b.indexOfChild(this.a);
            this.b.removeView(this.a);
            this.b.addView(view, iIndexOfChild);
            view.setVisibility(0);
            PlayerControlView.this.a.V(view, true);
        }

        public void onFailure(Throwable th2) {
            this.a.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class b extends l {
        private b() {
            super();
        }

        public static /* synthetic */ void O(b bVar, View view) {
            if (PlayerControlView.this.D0 == null || !PlayerControlView.this.D0.p(29)) {
                return;
            }
            ((x5.z) t0.i(PlayerControlView.this.D0)).d0(PlayerControlView.this.D0.q().a().L(1).W(1, false).J());
            PlayerControlView.this.m.L(1, PlayerControlView.this.getResources().getString(o8.u.w));
            PlayerControlView.this.r.dismiss();
        }

        private boolean P(g0 g0Var) {
            for (int i = 0; i < this.a.size(); i++) {
                if (g0Var.H.containsKey(this.a.get(i).a.a())) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void L(i iVar) {
            iVar.a.setText(o8.u.w);
            iVar.b.setVisibility(P(((x5.z) com.google.common.base.p.s(PlayerControlView.this.D0)).q()) ? 4 : 0);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.b.O(this.a, view);
                }
            });
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void N(String str) {
            PlayerControlView.this.m.L(1, str);
        }

        public void Q(List<k> list) {
            this.a = list;
            g0 g0VarQ = ((x5.z) com.google.common.base.p.s(PlayerControlView.this.D0)).q();
            if (list.isEmpty()) {
                PlayerControlView.this.m.L(1, PlayerControlView.this.getResources().getString(o8.u.x));
                return;
            }
            if (!P(g0VarQ)) {
                PlayerControlView.this.m.L(1, PlayerControlView.this.getResources().getString(o8.u.w));
                return;
            }
            for (int i = 0; i < list.size(); i++) {
                k kVar = list.get(i);
                if (kVar.a()) {
                    PlayerControlView.this.m.L(1, kVar.c);
                    return;
                }
            }
        }

        /* synthetic */ b(PlayerControlView playerControlView, a aVar) {
            this();
        }
    }

    private final class c implements x5.z.d, e0.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private c() {
        }

        @Override // androidx.media3.ui.e0.a
        public void a(e0 e0Var, long j) {
            PlayerControlView.this.K0 = true;
            if (PlayerControlView.this.K != null) {
                PlayerControlView.this.K.setText(t0.r0(PlayerControlView.this.M, PlayerControlView.this.N, j));
            }
            PlayerControlView.this.a.S();
            if (PlayerControlView.this.D0 != null && PlayerControlView.this.M0) {
                PlayerControlView playerControlView = PlayerControlView.this;
                if (playerControlView.j0(playerControlView.D0)) {
                    try {
                        ((Method) com.google.common.base.p.s(PlayerControlView.this.f)).invoke(PlayerControlView.this.D0, Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    PlayerControlView playerControlView2 = PlayerControlView.this;
                    if (playerControlView2.i0(playerControlView2.D0)) {
                        try {
                            ((Method) com.google.common.base.p.s(PlayerControlView.this.i)).invoke(PlayerControlView.this.D0, Boolean.TRUE);
                        } catch (IllegalAccessException | InvocationTargetException e2) {
                            throw new RuntimeException(e2);
                        }
                    } else {
                        z5.v.h("PlayerControlView", "Time bar scrubbing is enabled, but player is not an ExoPlayer or CompositionPlayer instance, so ignoring (because we can't enable scrubbing mode). player.class=" + ((x5.z) com.google.common.base.p.s(PlayerControlView.this.D0)).getClass());
                    }
                }
            }
            PlayerControlView playerControlView3 = PlayerControlView.this;
            if (playerControlView3.m0(playerControlView3.D0)) {
                PlayerControlView playerControlView4 = PlayerControlView.this;
                playerControlView4.u0(playerControlView4.D0, j);
            }
        }

        @Override // androidx.media3.ui.e0.a
        public void m(e0 e0Var, long j) {
            if (PlayerControlView.this.K != null) {
                PlayerControlView.this.K.setText(t0.r0(PlayerControlView.this.M, PlayerControlView.this.N, j));
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            if (playerControlView.m0(playerControlView.D0)) {
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.u0(playerControlView2.D0, j);
            }
        }

        @Override // androidx.media3.ui.e0.a
        public void n(e0 e0Var, long j, boolean z) {
            PlayerControlView.this.K0 = false;
            if (PlayerControlView.this.D0 != null) {
                if (!z) {
                    PlayerControlView playerControlView = PlayerControlView.this;
                    playerControlView.u0(playerControlView.D0, j);
                }
                PlayerControlView playerControlView2 = PlayerControlView.this;
                if (playerControlView2.j0(playerControlView2.D0)) {
                    try {
                        ((Method) com.google.common.base.p.s(PlayerControlView.this.f)).invoke(PlayerControlView.this.D0, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    PlayerControlView playerControlView3 = PlayerControlView.this;
                    if (playerControlView3.i0(playerControlView3.D0)) {
                        try {
                            ((Method) com.google.common.base.p.s(PlayerControlView.this.i)).invoke(PlayerControlView.this.D0, Boolean.FALSE);
                        } catch (IllegalAccessException | InvocationTargetException e2) {
                            throw new RuntimeException(e2);
                        }
                    }
                }
            }
            PlayerControlView.this.a.T();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            x5.z zVar = PlayerControlView.this.D0;
            if (zVar == null) {
                return;
            }
            PlayerControlView.this.a.T();
            if (PlayerControlView.this.u == view) {
                if (zVar.p(9)) {
                    zVar.V();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.t == view) {
                if (zVar.p(7)) {
                    zVar.L();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.w == view) {
                if (zVar.i0() == 4 || !zVar.p(12)) {
                    return;
                }
                zVar.F();
                return;
            }
            if (PlayerControlView.this.x == view) {
                if (zVar.p(11)) {
                    zVar.o0();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.v == view) {
                t0.A0(zVar, PlayerControlView.this.I0);
                return;
            }
            if (PlayerControlView.this.A == view) {
                if (zVar.p(15)) {
                    zVar.k0(f0.a(zVar.D(), PlayerControlView.this.O0));
                    return;
                }
                return;
            }
            if (PlayerControlView.this.B == view) {
                if (zVar.p(14)) {
                    zVar.s(!zVar.n0());
                    return;
                }
                return;
            }
            if (PlayerControlView.this.G == view) {
                PlayerControlView.this.a.S();
                PlayerControlView playerControlView = PlayerControlView.this;
                playerControlView.b0(playerControlView.m, PlayerControlView.this.G);
                return;
            }
            if (PlayerControlView.this.H == view) {
                PlayerControlView.this.a.S();
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.b0(playerControlView2.n, PlayerControlView.this.H);
            } else if (PlayerControlView.this.I == view) {
                PlayerControlView.this.a.S();
                PlayerControlView playerControlView3 = PlayerControlView.this;
                playerControlView3.b0(playerControlView3.p, PlayerControlView.this.I);
            } else if (PlayerControlView.this.D == view) {
                PlayerControlView.this.a.S();
                PlayerControlView playerControlView4 = PlayerControlView.this;
                playerControlView4.b0(playerControlView4.o, PlayerControlView.this.D);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (PlayerControlView.this.U0) {
                PlayerControlView.this.a.T();
            }
        }

        public void onEvents(x5.z zVar, x5.z.c cVar) {
            if (cVar.a(new int[]{4, 5, 13})) {
                PlayerControlView.this.D0();
            }
            if (cVar.a(new int[]{4, 5, 7, 13})) {
                PlayerControlView.this.F0();
            }
            if (cVar.a(new int[]{8, 13})) {
                PlayerControlView.this.G0();
            }
            if (cVar.a(new int[]{9, 13})) {
                PlayerControlView.this.K0();
            }
            if (cVar.a(new int[]{8, 9, 11, 0, 16, 17, 13})) {
                PlayerControlView.this.C0();
            }
            if (cVar.a(new int[]{11, 0, 13})) {
                PlayerControlView.this.L0();
            }
            if (cVar.a(new int[]{12, 13})) {
                PlayerControlView.this.E0();
            }
            if (cVar.a(new int[]{2, 13})) {
                PlayerControlView.this.M0();
            }
        }

        /* synthetic */ c(PlayerControlView playerControlView, a aVar) {
            this();
        }
    }

    @Deprecated
    public interface d {
        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e extends RecyclerView.h<i> {
        private final String[] a;
        private final float[] b;
        private int c;

        public e(String[] strArr, float[] fArr) {
            this.a = strArr;
            this.b = fArr;
        }

        public static /* synthetic */ void I(e eVar, int i, View view) {
            if (i != eVar.c) {
                PlayerControlView.this.setPlaybackSpeed(eVar.b[i]);
            }
            PlayerControlView.this.r.dismiss();
        }

        public String J() {
            return this.a[this.c];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, final int i) {
            String[] strArr = this.a;
            if (i < strArr.length) {
                iVar.a.setText(strArr[i]);
            }
            if (i == this.c) {
                iVar.itemView.setSelected(true);
                iVar.b.setVisibility(0);
            } else {
                iVar.itemView.setSelected(false);
                iVar.b.setVisibility(4);
            }
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.e.I(this.a, i, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(o8.s.f, viewGroup, false));
        }

        public void M(float f) {
            int i = 0;
            float f2 = Float.MAX_VALUE;
            int i2 = 0;
            while (true) {
                float[] fArr = this.b;
                if (i >= fArr.length) {
                    this.c = i2;
                    return;
                }
                float fAbs = Math.abs(f - fArr[i]);
                if (fAbs < f2) {
                    i2 = i;
                    f2 = fAbs;
                }
                i++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemCount() {
            return this.a.length;
        }
    }

    public interface f {
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class g extends RecyclerView.f0 {
        private final TextView a;
        private final TextView b;
        private final ImageView c;

        public g(View view) {
            super(view);
            this.a = (TextView) view.findViewById(o8.q.v);
            this.b = (TextView) view.findViewById(o8.q.P);
            this.c = (ImageView) view.findViewById(o8.q.t);
            view.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PlayerControlView.g gVar = this.a;
                    PlayerControlView.this.r0(gVar.getBindingAdapterPosition());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class h extends RecyclerView.h<g> {
        private final String[] a;
        private final String[] b;
        private final Drawable[] c;

        public h(String[] strArr, Drawable[] drawableArr) {
            this.a = strArr;
            this.b = new String[strArr.length];
            this.c = drawableArr;
        }

        private boolean M(int i) {
            if (PlayerControlView.this.D0 == null) {
                return false;
            }
            if (i == 0) {
                return PlayerControlView.this.D0.p(13);
            }
            if (i != 1) {
                return true;
            }
            return PlayerControlView.this.D0.p(30) && PlayerControlView.this.D0.p(29);
        }

        public boolean I() {
            return M(1) || M(0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(g gVar, int i) {
            if (M(i)) {
                gVar.itemView.setLayoutParams(new RecyclerView.r(-1, -2));
            } else {
                gVar.itemView.setLayoutParams(new RecyclerView.r(0, 0));
            }
            gVar.a.setText(this.a[i]);
            if (this.b[i] == null) {
                gVar.b.setVisibility(8);
            } else {
                gVar.b.setText(this.b[i]);
            }
            if (this.c[i] == null) {
                gVar.c.setVisibility(8);
            } else {
                gVar.c.setImageDrawable(this.c[i]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public g onCreateViewHolder(ViewGroup viewGroup, int i) {
            return PlayerControlView.this.new g(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(o8.s.e, viewGroup, false));
        }

        public void L(int i, String str) {
            this.b[i] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemCount() {
            return this.a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public long getItemId(int i) {
            return i;
        }
    }

    private static class i extends RecyclerView.f0 {
        public final TextView a;
        public final View b;

        public i(View view) {
            super(view);
            this.a = (TextView) view.findViewById(o8.q.S);
            this.b = view.findViewById(o8.q.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class j extends l {
        private j() {
            super();
        }

        public static /* synthetic */ void O(j jVar, View view) {
            if (PlayerControlView.this.D0 == null || !PlayerControlView.this.D0.p(29)) {
                return;
            }
            PlayerControlView.this.D0.d0(PlayerControlView.this.D0.q().a().L(3).R(-3).T((String) null).V(0).J());
            PlayerControlView.this.r.dismiss();
        }

        @Override // androidx.media3.ui.PlayerControlView.l, androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, int i) {
            super.onBindViewHolder(iVar, i);
            if (i > 0) {
                iVar.b.setVisibility(this.a.get(i + (-1)).a() ? 0 : 4);
            }
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void L(i iVar) {
            boolean z;
            iVar.a.setText(o8.u.x);
            int i = 0;
            while (true) {
                if (i >= this.a.size()) {
                    z = true;
                    break;
                } else {
                    if (this.a.get(i).a()) {
                        z = false;
                        break;
                    }
                    i++;
                }
            }
            iVar.b.setVisibility(z ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.j.O(this.a, view);
                }
            });
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void N(String str) {
        }

        public void P(List<k> list) {
            boolean z = false;
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).a()) {
                    z = true;
                    break;
                }
            }
            if (PlayerControlView.this.D != null) {
                ImageView imageView = PlayerControlView.this.D;
                PlayerControlView playerControlView = PlayerControlView.this;
                imageView.setImageDrawable(z ? playerControlView.i0 : playerControlView.j0);
                PlayerControlView.this.D.setContentDescription(z ? PlayerControlView.this.k0 : PlayerControlView.this.l0);
            }
            this.a = list;
        }

        /* synthetic */ j(PlayerControlView playerControlView, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class k {
        public final h0.a a;
        public final int b;
        public final String c;

        public k(h0 h0Var, int i, int i2, String str) {
            this.a = (h0.a) h0Var.a().get(i);
            this.b = i2;
            this.c = str;
        }

        public boolean a() {
            return this.a.h(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    abstract class l extends RecyclerView.h<i> {
        protected List<k> a = new ArrayList();

        protected l() {
        }

        public static /* synthetic */ void I(l lVar, x5.z zVar, x5.e0 e0Var, k kVar, View view) {
            lVar.getClass();
            if (zVar.p(29)) {
                zVar.d0(zVar.q().a().S(new x5.f0(e0Var, j0.x(Integer.valueOf(kVar.b)))).W(kVar.a.d(), false).J());
                lVar.N(kVar.c);
                PlayerControlView.this.r.dismiss();
            }
        }

        protected void J() {
            this.a = Collections.EMPTY_LIST;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: K */
        public void onBindViewHolder(i iVar, int i) {
            final x5.z zVar = PlayerControlView.this.D0;
            if (zVar == null) {
                return;
            }
            if (i == 0) {
                L(iVar);
                return;
            }
            final k kVar = this.a.get(i - 1);
            final x5.e0 e0VarA = kVar.a.a();
            boolean z = zVar.q().H.get(e0VarA) != null && kVar.a();
            iVar.a.setText(kVar.c);
            iVar.b.setVisibility(z ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.l.I(this.a, zVar, e0VarA, kVar, view);
                }
            });
        }

        protected abstract void L(i iVar);

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(o8.s.f, viewGroup, false));
        }

        protected abstract void N(String str);

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemCount() {
            if (this.a.isEmpty()) {
                return 0;
            }
            return this.a.size() + 1;
        }
    }

    @Deprecated
    public interface m {
        void m(int i);
    }

    static {
        x5.s.a("media3.ui");
        V0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:36:0x0281  */
    /* JADX WARN: Code duplicated, block: B:39:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:45:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:48:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0305 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0307  */
    /* JADX WARN: Code duplicated, block: B:51:0x0354  */
    /* JADX WARN: Code duplicated, block: B:54:0x0374  */
    /* JADX WARN: Code duplicated, block: B:57:0x0391  */
    /* JADX WARN: Code duplicated, block: B:60:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x03de  */
    /* JADX WARN: Code duplicated, block: B:67:0x03ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:69:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:72:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:75:0x0413  */
    /* JADX WARN: Code duplicated, block: B:76:0x041f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0421  */
    /* JADX WARN: Code duplicated, block: B:78:0x0429  */
    /* JADX WARN: Code duplicated, block: B:81:0x0431  */
    /* JADX WARN: Code duplicated, block: B:84:0x0442  */
    /* JADX WARN: Code duplicated, block: B:87:0x0453  */
    /* JADX WARN: Code duplicated, block: B:90:0x047a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0486  */
    /* JADX WARN: Code duplicated, block: B:94:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:95:0x05ec  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v8, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.media3.ui.e0] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.view.View, android.view.ViewGroup, android.widget.TextView, androidx.media3.ui.PlayerControlView$a] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public PlayerControlView(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2) throws NoSuchMethodException {
        final PlayerControlView playerControlView;
        int i3;
        int i4;
        int i5;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i17;
        int i18;
        boolean z5;
        boolean z10;
        boolean z11;
        int resourceId;
        int i19;
        boolean z12;
        String str;
        Class<ExoPlayer> cls;
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Class<?> cls2;
        Method method5;
        ImageView imageView;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        e0 e0Var;
        View viewFindViewById4;
        ImageView imageView2;
        final PlayerControlView playerControlView2;
        Context context2;
        ?? r10;
        e0 e0Var2;
        Resources resources;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        Typeface typefaceH;
        ImageView imageView6;
        TextView textView;
        View view;
        ImageView imageView7;
        TextView textView2;
        View view2;
        ImageView imageView8;
        ImageView imageView9;
        ImageView imageView10;
        boolean z13;
        super(context, attributeSet, i2);
        Class cls3 = Boolean.TYPE;
        int resourceId2 = o8.s.b;
        int resourceId3 = o8.o.g;
        int i20 = o8.o.f;
        int i21 = o8.o.e;
        int i22 = o8.o.n;
        int i23 = o8.o.h;
        int i24 = o8.o.o;
        int i25 = o8.o.d;
        int i26 = o8.o.c;
        int i27 = o8.o.j;
        int i28 = o8.o.k;
        int i29 = o8.o.i;
        String str2 = "isScrubbingModeEnabled";
        int i30 = o8.o.m;
        int i31 = o8.o.l;
        int i32 = o8.o.r;
        int resourceId4 = o8.o.q;
        int i33 = o8.o.s;
        this.I0 = true;
        this.L0 = 5000;
        this.O0 = 0;
        this.N0 = LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, o8.w.s, i2, 0);
            try {
                resourceId2 = typedArrayObtainStyledAttributes.getResourceId(o8.w.u, resourceId2);
                resourceId3 = typedArrayObtainStyledAttributes.getResourceId(o8.w.A, resourceId3);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(o8.w.z, i20);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(o8.w.y, i21);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(o8.w.v, i22);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(o8.w.B, i23);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(o8.w.G, i24);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(o8.w.x, i25);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(o8.w.w, i26);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(o8.w.D, i27);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(o8.w.E, i28);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(o8.w.C, i29);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(o8.w.Q, i30);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(o8.w.P, i31);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(o8.w.S, i32);
                resourceId4 = typedArrayObtainStyledAttributes.getResourceId(o8.w.R, resourceId4);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(o8.w.V, i33);
                playerControlView = this;
                playerControlView.L0 = typedArrayObtainStyledAttributes.getInt(o8.w.N, playerControlView.L0);
                playerControlView.O0 = d0(typedArrayObtainStyledAttributes, playerControlView.O0);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(o8.w.K, true);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(o8.w.H, true);
                z2 = typedArrayObtainStyledAttributes.getBoolean(o8.w.J, true);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(o8.w.I, true);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(o8.w.L, false);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(o8.w.M, false);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(o8.w.O, false);
                playerControlView.M0 = typedArrayObtainStyledAttributes.getBoolean(o8.w.U, false);
                playerControlView.setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(o8.w.T, playerControlView.N0));
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(o8.w.t, true);
                typedArrayObtainStyledAttributes.recycle();
                z12 = z20;
                i19 = resourceId12;
                i4 = resourceId5;
                i5 = resourceId13;
                i10 = resourceId6;
                i11 = resourceId10;
                i12 = resourceId7;
                i13 = resourceId11;
                i14 = resourceId8;
                i15 = resourceId9;
                z3 = z14;
                z11 = z17;
                z4 = z15;
                z = z16;
                i3 = resourceId17;
                z5 = z19;
                i18 = resourceId14;
                i16 = resourceId16;
                z10 = z18;
                i17 = resourceId15;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            playerControlView = this;
            i3 = i32;
            i4 = i20;
            i5 = i28;
            i10 = i21;
            i11 = i25;
            i12 = i22;
            i13 = i26;
            i14 = i23;
            i15 = i24;
            i16 = i31;
            z = true;
            z2 = true;
            z3 = true;
            z4 = true;
            i17 = i30;
            i18 = i29;
            z5 = false;
            z10 = false;
            z11 = false;
            resourceId = i33;
            i19 = i27;
            z12 = true;
        }
        LayoutInflater.from(context).inflate(resourceId2, playerControlView);
        playerControlView.setDescendantFocusability(262144);
        playerControlView.d = new c(playerControlView, null);
        playerControlView.k = new CopyOnWriteArrayList<>();
        playerControlView.O = new x5.d0.b();
        playerControlView.P = new x5.d0.c();
        StringBuilder sb = new StringBuilder();
        playerControlView.M = sb;
        int i34 = i3;
        playerControlView.N = new Formatter(sb, Locale.getDefault());
        playerControlView.P0 = new long[0];
        playerControlView.Q0 = new boolean[0];
        playerControlView.R0 = new long[0];
        playerControlView.S0 = new boolean[0];
        playerControlView.Q = new Runnable() { // from class: o8.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.F0();
            }
        };
        try {
            cls = ExoPlayer.class;
            int i35 = ExoPlayer.a;
            try {
                Class<?>[] clsArr = {cls3};
                str = "setScrubbingModeEnabled";
                try {
                    method = cls.getMethod(str, clsArr);
                    str2 = str2;
                    try {
                        method2 = cls.getMethod(str2, null);
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        method2 = null;
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                    method = null;
                    method2 = null;
                    Method method6 = method;
                    playerControlView.e = cls;
                    playerControlView.f = method6;
                    playerControlView.g = method2;
                    cls2 = Class.forName("androidx.media3.transformer.CompositionPlayer");
                    try {
                        method4 = cls2.getMethod(str, cls3);
                        method3 = null;
                        method5 = cls2.getMethod(str2, null);
                    } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                        method3 = null;
                        method4 = null;
                    }
                    playerControlView.h = cls2;
                    playerControlView.i = method4;
                    playerControlView.j = method5;
                    playerControlView.J = (TextView) playerControlView.findViewById(o8.q.m);
                    playerControlView.K = (TextView) playerControlView.findViewById(o8.q.F);
                    imageView = (ImageView) playerControlView.findViewById(o8.q.Q);
                    playerControlView.D = imageView;
                    if (imageView != null) {
                        imageView.setOnClickListener(playerControlView.d);
                    }
                    ImageView imageView11 = (ImageView) playerControlView.findViewById(o8.q.s);
                    playerControlView.E = imageView11;
                    h0(imageView11, new View.OnClickListener() { // from class: o8.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            this.a.p0(view3);
                        }
                    });
                    ImageView imageView12 = (ImageView) playerControlView.findViewById(o8.q.y);
                    playerControlView.F = imageView12;
                    h0(imageView12, new View.OnClickListener() { // from class: o8.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            this.a.p0(view3);
                        }
                    });
                    viewFindViewById = playerControlView.findViewById(o8.q.M);
                    playerControlView.G = viewFindViewById;
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(playerControlView.d);
                    }
                    viewFindViewById2 = playerControlView.findViewById(o8.q.E);
                    playerControlView.H = viewFindViewById2;
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(playerControlView.d);
                    }
                    viewFindViewById3 = playerControlView.findViewById(o8.q.c);
                    playerControlView.I = viewFindViewById3;
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setOnClickListener(playerControlView.d);
                    }
                    e0Var = (e0) playerControlView.findViewById(o8.q.H);
                    viewFindViewById4 = playerControlView.findViewById(o8.q.I);
                    if (e0Var != null) {
                        playerControlView.L = e0Var;
                        imageView2 = imageView;
                        playerControlView2 = playerControlView;
                        r10 = method3;
                        context2 = context;
                    } else if (viewFindViewById4 != null) {
                        imageView2 = imageView;
                        playerControlView2 = this;
                        r10 = method3;
                        context2 = context;
                        DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context2, null, 0, attributeSet2, o8.v.a);
                        defaultTimeBar.setId(o8.q.H);
                        defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
                        ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
                        int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
                        viewGroup.removeView(viewFindViewById4);
                        viewGroup.addView(defaultTimeBar, iIndexOfChild);
                        playerControlView2.L = defaultTimeBar;
                    } else {
                        imageView2 = imageView;
                        playerControlView2 = playerControlView;
                        ?? r11 = method3;
                        context2 = context;
                        playerControlView2.L = r11;
                        r10 = r11;
                    }
                    e0Var2 = playerControlView2.L;
                    if (e0Var2 != null) {
                        e0Var2.b(playerControlView2.d);
                    }
                    playerControlView2.c = t0.z();
                    resources = context2.getResources();
                    playerControlView2.b = resources;
                    imageView3 = (ImageView) playerControlView2.findViewById(o8.q.D);
                    playerControlView2.v = imageView3;
                    if (imageView3 != null) {
                        imageView3.setOnClickListener(playerControlView2.d);
                    }
                    imageView4 = (ImageView) playerControlView2.findViewById(o8.q.G);
                    playerControlView2.t = imageView4;
                    if (imageView4 != null) {
                        imageView4.setImageDrawable(t0.b0(context2, resources, i14));
                        imageView4.setOnClickListener(playerControlView2.d);
                    }
                    imageView5 = (ImageView) playerControlView2.findViewById(o8.q.z);
                    playerControlView2.u = imageView5;
                    if (imageView5 != null) {
                        imageView5.setImageDrawable(t0.b0(context2, resources, i10));
                        imageView5.setOnClickListener(playerControlView2.d);
                    }
                    typefaceH = h4.h.h(context2, o8.p.a);
                    imageView6 = (ImageView) playerControlView2.findViewById(o8.q.K);
                    textView = (TextView) playerControlView2.findViewById(o8.q.L);
                    if (imageView6 != null) {
                        imageView6.setImageDrawable(t0.b0(context2, resources, i15));
                        playerControlView2.x = imageView6;
                        playerControlView2.z = r10;
                    } else if (textView != null) {
                        textView.setTypeface(typefaceH);
                        playerControlView2.z = textView;
                        playerControlView2.x = textView;
                    } else {
                        playerControlView2.z = r10;
                        playerControlView2.x = r10;
                    }
                    view = playerControlView2.x;
                    if (view != null) {
                        view.setOnClickListener(playerControlView2.d);
                    }
                    imageView7 = (ImageView) playerControlView2.findViewById(o8.q.q);
                    textView2 = (TextView) playerControlView2.findViewById(o8.q.r);
                    if (imageView7 != null) {
                        imageView7.setImageDrawable(t0.b0(context2, resources, i12));
                        playerControlView2.w = imageView7;
                        playerControlView2.y = r10;
                    } else if (textView2 != null) {
                        textView2.setTypeface(typefaceH);
                        playerControlView2.y = textView2;
                        playerControlView2.w = textView2;
                    } else {
                        playerControlView2.y = r10;
                        playerControlView2.w = r10;
                    }
                    view2 = playerControlView2.w;
                    if (view2 != null) {
                        view2.setOnClickListener(playerControlView2.d);
                    }
                    imageView8 = (ImageView) playerControlView2.findViewById(o8.q.J);
                    playerControlView2.A = imageView8;
                    if (imageView8 != null) {
                        imageView8.setOnClickListener(playerControlView2.d);
                    }
                    imageView9 = (ImageView) playerControlView2.findViewById(o8.q.N);
                    playerControlView2.B = imageView9;
                    if (imageView9 != null) {
                        imageView9.setOnClickListener(playerControlView2.d);
                    }
                    playerControlView2.e0 = resources.getInteger(o8.r.b) / 100.0f;
                    playerControlView2.f0 = resources.getInteger(o8.r.a) / 100.0f;
                    imageView10 = (ImageView) playerControlView2.findViewById(o8.q.V);
                    playerControlView2.C = imageView10;
                    if (imageView10 != null) {
                        imageView10.setImageDrawable(t0.b0(context2, resources, resourceId));
                        playerControlView2.x0(false, imageView10);
                    }
                    u uVar = new u(playerControlView2);
                    playerControlView2.a = uVar;
                    uVar.U(z12);
                    h hVar = playerControlView2.new h(new String[]{resources.getString(o8.u.h), resources.getString(o8.u.y)}, new Drawable[]{t0.b0(context2, resources, o8.o.p), t0.b0(context2, resources, o8.o.b)});
                    playerControlView2.m = hVar;
                    playerControlView2.s = resources.getDimensionPixelSize(o8.n.a);
                    RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context2).inflate(o8.s.d, r10);
                    playerControlView2.l = recyclerView;
                    recyclerView.setAdapter(hVar);
                    recyclerView.setLayoutManager(new LinearLayoutManager(playerControlView2.getContext()));
                    PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
                    playerControlView2.r = popupWindow;
                    popupWindow.setOnDismissListener(playerControlView2.d);
                    playerControlView2.U0 = true;
                    playerControlView2.q = new o8.d(playerControlView2.getResources());
                    playerControlView2.i0 = t0.b0(context2, resources, i34);
                    playerControlView2.j0 = t0.b0(context2, resources, resourceId4);
                    playerControlView2.k0 = resources.getString(o8.u.b);
                    playerControlView2.l0 = resources.getString(o8.u.a);
                    playerControlView2.o = new j(playerControlView2, r10);
                    playerControlView2.p = new b(playerControlView2, r10);
                    playerControlView2.n = playerControlView2.new e(resources.getStringArray(o8.l.a), V0);
                    playerControlView2.R = t0.b0(context2, resources, resourceId3);
                    playerControlView2.S = t0.b0(context2, resources, i4);
                    playerControlView2.m0 = t0.b0(context2, resources, i11);
                    playerControlView2.n0 = t0.b0(context2, resources, i13);
                    playerControlView2.T = t0.b0(context2, resources, i19);
                    playerControlView2.U = t0.b0(context2, resources, i5);
                    playerControlView2.V = t0.b0(context2, resources, i18);
                    playerControlView2.c0 = t0.b0(context2, resources, i17);
                    playerControlView2.d0 = t0.b0(context2, resources, i16);
                    playerControlView2.B0 = resources.getString(o8.u.d);
                    playerControlView2.C0 = resources.getString(o8.u.c);
                    playerControlView2.W = resources.getString(o8.u.j);
                    playerControlView2.a0 = resources.getString(o8.u.k);
                    playerControlView2.b0 = resources.getString(o8.u.i);
                    playerControlView2.g0 = resources.getString(o8.u.n);
                    playerControlView2.h0 = resources.getString(o8.u.m);
                    uVar.V((ViewGroup) playerControlView2.findViewById(o8.q.e), true);
                    uVar.V(playerControlView2.w, z4);
                    uVar.V(playerControlView2.x, z3);
                    uVar.V(imageView4, z2);
                    uVar.V(imageView5, z);
                    uVar.V(imageView9, z11);
                    uVar.V(imageView2, z10);
                    uVar.V(imageView10, z5);
                    if (playerControlView2.O0 != 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    uVar.V(imageView8, z13);
                    playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: o8.g
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view3, int i36, int i37, int i38, int i39, int i40, int i41, int i42, int i43) {
                            this.a.q0(view3, i36, i37, i38, i39, i40, i41, i42, i43);
                        }
                    });
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                str = "setScrubbingModeEnabled";
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused5) {
            str = "setScrubbingModeEnabled";
            cls = null;
        }
        Method method7 = method;
        playerControlView.e = cls;
        playerControlView.f = method7;
        playerControlView.g = method2;
        try {
            cls2 = Class.forName("androidx.media3.transformer.CompositionPlayer");
            method4 = cls2.getMethod(str, cls3);
            method3 = null;
            try {
                method5 = cls2.getMethod(str2, null);
            } catch (ClassNotFoundException | NoSuchMethodException unused6) {
                method5 = method3;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused7) {
            method3 = null;
            method4 = null;
            cls2 = null;
        }
        playerControlView.h = cls2;
        playerControlView.i = method4;
        playerControlView.j = method5;
        playerControlView.J = (TextView) playerControlView.findViewById(o8.q.m);
        playerControlView.K = (TextView) playerControlView.findViewById(o8.q.F);
        imageView = (ImageView) playerControlView.findViewById(o8.q.Q);
        playerControlView.D = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(playerControlView.d);
        }
        ImageView imageView13 = (ImageView) playerControlView.findViewById(o8.q.s);
        playerControlView.E = imageView13;
        h0(imageView13, new View.OnClickListener() { // from class: o8.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.p0(view3);
            }
        });
        ImageView imageView14 = (ImageView) playerControlView.findViewById(o8.q.y);
        playerControlView.F = imageView14;
        h0(imageView14, new View.OnClickListener() { // from class: o8.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.p0(view3);
            }
        });
        viewFindViewById = playerControlView.findViewById(o8.q.M);
        playerControlView.G = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(playerControlView.d);
        }
        viewFindViewById2 = playerControlView.findViewById(o8.q.E);
        playerControlView.H = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(playerControlView.d);
        }
        viewFindViewById3 = playerControlView.findViewById(o8.q.c);
        playerControlView.I = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(playerControlView.d);
        }
        e0Var = (e0) playerControlView.findViewById(o8.q.H);
        viewFindViewById4 = playerControlView.findViewById(o8.q.I);
        if (e0Var != null) {
            playerControlView.L = e0Var;
            imageView2 = imageView;
            playerControlView2 = playerControlView;
            r10 = method3;
            context2 = context;
        } else if (viewFindViewById4 != null) {
            imageView2 = imageView;
            playerControlView2 = this;
            r10 = method3;
            context2 = context;
            DefaultTimeBar defaultTimeBar2 = new DefaultTimeBar(context2, null, 0, attributeSet2, o8.v.a);
            defaultTimeBar2.setId(o8.q.H);
            defaultTimeBar2.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup2 = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild2 = viewGroup2.indexOfChild(viewFindViewById4);
            viewGroup2.removeView(viewFindViewById4);
            viewGroup2.addView(defaultTimeBar2, iIndexOfChild2);
            playerControlView2.L = defaultTimeBar2;
        } else {
            imageView2 = imageView;
            playerControlView2 = playerControlView;
            ?? r12 = method3;
            context2 = context;
            playerControlView2.L = r12;
            r10 = r12;
        }
        e0Var2 = playerControlView2.L;
        if (e0Var2 != null) {
            e0Var2.b(playerControlView2.d);
        }
        playerControlView2.c = t0.z();
        resources = context2.getResources();
        playerControlView2.b = resources;
        imageView3 = (ImageView) playerControlView2.findViewById(o8.q.D);
        playerControlView2.v = imageView3;
        if (imageView3 != null) {
            imageView3.setOnClickListener(playerControlView2.d);
        }
        imageView4 = (ImageView) playerControlView2.findViewById(o8.q.G);
        playerControlView2.t = imageView4;
        if (imageView4 != null) {
            imageView4.setImageDrawable(t0.b0(context2, resources, i14));
            imageView4.setOnClickListener(playerControlView2.d);
        }
        imageView5 = (ImageView) playerControlView2.findViewById(o8.q.z);
        playerControlView2.u = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(t0.b0(context2, resources, i10));
            imageView5.setOnClickListener(playerControlView2.d);
        }
        typefaceH = h4.h.h(context2, o8.p.a);
        imageView6 = (ImageView) playerControlView2.findViewById(o8.q.K);
        textView = (TextView) playerControlView2.findViewById(o8.q.L);
        if (imageView6 != null) {
            imageView6.setImageDrawable(t0.b0(context2, resources, i15));
            playerControlView2.x = imageView6;
            playerControlView2.z = r10;
        } else if (textView != null) {
            textView.setTypeface(typefaceH);
            playerControlView2.z = textView;
            playerControlView2.x = textView;
        } else {
            playerControlView2.z = r10;
            playerControlView2.x = r10;
        }
        view = playerControlView2.x;
        if (view != null) {
            view.setOnClickListener(playerControlView2.d);
        }
        imageView7 = (ImageView) playerControlView2.findViewById(o8.q.q);
        textView2 = (TextView) playerControlView2.findViewById(o8.q.r);
        if (imageView7 != null) {
            imageView7.setImageDrawable(t0.b0(context2, resources, i12));
            playerControlView2.w = imageView7;
            playerControlView2.y = r10;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceH);
            playerControlView2.y = textView2;
            playerControlView2.w = textView2;
        } else {
            playerControlView2.y = r10;
            playerControlView2.w = r10;
        }
        view2 = playerControlView2.w;
        if (view2 != null) {
            view2.setOnClickListener(playerControlView2.d);
        }
        imageView8 = (ImageView) playerControlView2.findViewById(o8.q.J);
        playerControlView2.A = imageView8;
        if (imageView8 != null) {
            imageView8.setOnClickListener(playerControlView2.d);
        }
        imageView9 = (ImageView) playerControlView2.findViewById(o8.q.N);
        playerControlView2.B = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(playerControlView2.d);
        }
        playerControlView2.e0 = resources.getInteger(o8.r.b) / 100.0f;
        playerControlView2.f0 = resources.getInteger(o8.r.a) / 100.0f;
        imageView10 = (ImageView) playerControlView2.findViewById(o8.q.V);
        playerControlView2.C = imageView10;
        if (imageView10 != null) {
            imageView10.setImageDrawable(t0.b0(context2, resources, resourceId));
            playerControlView2.x0(false, imageView10);
        }
        u uVar2 = new u(playerControlView2);
        playerControlView2.a = uVar2;
        uVar2.U(z12);
        h hVar2 = playerControlView2.new h(new String[]{resources.getString(o8.u.h), resources.getString(o8.u.y)}, new Drawable[]{t0.b0(context2, resources, o8.o.p), t0.b0(context2, resources, o8.o.b)});
        playerControlView2.m = hVar2;
        playerControlView2.s = resources.getDimensionPixelSize(o8.n.a);
        RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context2).inflate(o8.s.d, r10);
        playerControlView2.l = recyclerView2;
        recyclerView2.setAdapter(hVar2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(playerControlView2.getContext()));
        PopupWindow popupWindow2 = new PopupWindow((View) recyclerView2, -2, -2, true);
        playerControlView2.r = popupWindow2;
        popupWindow2.setOnDismissListener(playerControlView2.d);
        playerControlView2.U0 = true;
        playerControlView2.q = new o8.d(playerControlView2.getResources());
        playerControlView2.i0 = t0.b0(context2, resources, i34);
        playerControlView2.j0 = t0.b0(context2, resources, resourceId4);
        playerControlView2.k0 = resources.getString(o8.u.b);
        playerControlView2.l0 = resources.getString(o8.u.a);
        playerControlView2.o = new j(playerControlView2, r10);
        playerControlView2.p = new b(playerControlView2, r10);
        playerControlView2.n = playerControlView2.new e(resources.getStringArray(o8.l.a), V0);
        playerControlView2.R = t0.b0(context2, resources, resourceId3);
        playerControlView2.S = t0.b0(context2, resources, i4);
        playerControlView2.m0 = t0.b0(context2, resources, i11);
        playerControlView2.n0 = t0.b0(context2, resources, i13);
        playerControlView2.T = t0.b0(context2, resources, i19);
        playerControlView2.U = t0.b0(context2, resources, i5);
        playerControlView2.V = t0.b0(context2, resources, i18);
        playerControlView2.c0 = t0.b0(context2, resources, i17);
        playerControlView2.d0 = t0.b0(context2, resources, i16);
        playerControlView2.B0 = resources.getString(o8.u.d);
        playerControlView2.C0 = resources.getString(o8.u.c);
        playerControlView2.W = resources.getString(o8.u.j);
        playerControlView2.a0 = resources.getString(o8.u.k);
        playerControlView2.b0 = resources.getString(o8.u.i);
        playerControlView2.g0 = resources.getString(o8.u.n);
        playerControlView2.h0 = resources.getString(o8.u.m);
        uVar2.V((ViewGroup) playerControlView2.findViewById(o8.q.e), true);
        uVar2.V(playerControlView2.w, z4);
        uVar2.V(playerControlView2.x, z3);
        uVar2.V(imageView4, z2);
        uVar2.V(imageView5, z);
        uVar2.V(imageView9, z11);
        uVar2.V(imageView2, z10);
        uVar2.V(imageView10, z5);
        if (playerControlView2.O0 != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        uVar2.V(imageView8, z13);
        playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: o8.g
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i36, int i37, int i38, int i39, int i40, int i41, int i42, int i43) {
                this.a.q0(view3, i36, i37, i38, i39, i40, i41, i42, i43);
            }
        });
    }

    private static void A0(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0() {
        boolean zP;
        boolean zP2;
        boolean zP3;
        boolean zP4;
        boolean zP5;
        if (n0() && this.G0) {
            x5.z zVar = this.D0;
            if (zVar != null) {
                zP = (this.H0 && Z(zVar, this.P)) ? zVar.p(10) : zVar.p(5);
                zP3 = zVar.p(7);
                zP4 = zVar.p(11);
                zP5 = zVar.p(12);
                zP2 = zVar.p(9);
            } else {
                zP = false;
                zP2 = false;
                zP3 = false;
                zP4 = false;
                zP5 = false;
            }
            if (zP4) {
                H0();
            }
            if (zP5) {
                y0();
            }
            x0(zP3, this.t);
            x0(zP4, this.x);
            x0(zP5, this.w);
            x0(zP2, this.u);
            e0 e0Var = this.L;
            if (e0Var != null) {
                e0Var.setEnabled(zP);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0() {
        if (n0() && this.G0 && this.v != null) {
            boolean zS1 = t0.s1(this.D0, this.I0);
            Drawable drawable = zS1 ? this.R : this.S;
            int i2 = zS1 ? o8.u.g : o8.u.f;
            this.v.setImageDrawable(drawable);
            this.v.setContentDescription(this.b.getString(i2));
            x0(t0.r1(this.D0), this.v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        x5.z zVar = this.D0;
        if (zVar == null) {
            return;
        }
        this.n.M(zVar.c().a);
        this.m.L(0, this.n.J());
        I0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0() {
        long jG0;
        long jE;
        if (n0() && this.G0) {
            x5.z zVar = this.D0;
            if (zVar == null || !zVar.p(16)) {
                jG0 = 0;
                jE = 0;
            } else {
                jG0 = this.T0 + zVar.g0();
                jE = this.T0 + zVar.E();
            }
            TextView textView = this.K;
            if (textView != null && !this.K0) {
                textView.setText(t0.r0(this.M, this.N, jG0));
            }
            e0 e0Var = this.L;
            if (e0Var != null) {
                e0Var.setPosition(jG0);
                e0 e0Var2 = this.L;
                if (m0(zVar)) {
                    jE = jG0;
                }
                e0Var2.setBufferedPosition(jE);
            }
            removeCallbacks(this.Q);
            int iI0 = zVar == null ? 1 : zVar.i0();
            if (zVar == null || !zVar.isPlaying()) {
                if (iI0 == 4 || iI0 == 1) {
                    return;
                }
                postDelayed(this.Q, 1000L);
                return;
            }
            e0 e0Var3 = this.L;
            long jMin = Math.min(e0Var3 != null ? e0Var3.getPreferredUpdateDelay() : 1000L, 1000 - (jG0 % 1000));
            float f2 = zVar.c().a;
            postDelayed(this.Q, t0.p(f2 > 0.0f ? (long) (jMin / f2) : 1000L, this.N0, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0() {
        ImageView imageView;
        if (n0() && this.G0 && (imageView = this.A) != null) {
            if (this.O0 == 0) {
                x0(false, imageView);
                return;
            }
            x5.z zVar = this.D0;
            if (zVar == null || !zVar.p(15)) {
                x0(false, this.A);
                this.A.setImageDrawable(this.T);
                this.A.setContentDescription(this.W);
                return;
            }
            x0(true, this.A);
            int iD = zVar.D();
            if (iD == 0) {
                this.A.setImageDrawable(this.T);
                this.A.setContentDescription(this.W);
            } else if (iD == 1) {
                this.A.setImageDrawable(this.U);
                this.A.setContentDescription(this.a0);
            } else {
                if (iD != 2) {
                    return;
                }
                this.A.setImageDrawable(this.V);
                this.A.setContentDescription(this.b0);
            }
        }
    }

    private void H0() {
        x5.z zVar = this.D0;
        int iQ0 = (int) ((zVar != null ? zVar.q0() : 5000L) / 1000);
        TextView textView = this.z;
        if (textView != null) {
            textView.setText(String.valueOf(iQ0));
        }
        View view = this.x;
        if (view != null) {
            view.setContentDescription(this.b.getQuantityString(o8.t.b, iQ0, Integer.valueOf(iQ0)));
        }
    }

    private void I0() {
        x0(this.m.I(), this.G);
    }

    private void J0() {
        this.l.measure(0, 0);
        this.r.setWidth(Math.min(this.l.getMeasuredWidth(), getWidth() - (this.s * 2)));
        this.r.setHeight(Math.min(getHeight() - (this.s * 2), this.l.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0() {
        ImageView imageView;
        if (n0() && this.G0 && (imageView = this.B) != null) {
            x5.z zVar = this.D0;
            if (!this.a.B(imageView)) {
                x0(false, this.B);
                return;
            }
            if (zVar == null || !zVar.p(14)) {
                x0(false, this.B);
                this.B.setImageDrawable(this.d0);
                this.B.setContentDescription(this.h0);
            } else {
                x0(true, this.B);
                this.B.setImageDrawable(zVar.n0() ? this.c0 : this.d0);
                this.B.setContentDescription(zVar.n0() ? this.g0 : this.h0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public void L0() {
        int i2;
        long jU0;
        x5.d0.c cVar;
        long j2;
        x5.z zVar = this.D0;
        if (zVar == null) {
            return;
        }
        boolean z = true;
        this.J0 = this.H0 && Z(zVar, this.P);
        long j3 = 0;
        this.T0 = 0L;
        x5.d0 d0VarT = zVar.p(17) ? zVar.T() : x5.d0.a;
        long j4 = -9223372036854775807L;
        if (!d0VarT.q()) {
            int iJ0 = zVar.j0();
            boolean z2 = this.J0;
            int i3 = z2 ? 0 : iJ0;
            int iP = z2 ? d0VarT.p() - 1 : iJ0;
            i2 = 0;
            long j5 = 0;
            while (i3 <= iP) {
                if (i3 == iJ0) {
                    this.T0 = t0.F1(j5);
                }
                d0VarT.n(i3, this.P);
                x5.d0.c cVar2 = this.P;
                boolean z3 = z;
                long j10 = j3;
                if (cVar2.m == j4) {
                    com.google.common.base.p.y(this.J0 ^ z3);
                    break;
                }
                int i4 = cVar2.n;
                while (true) {
                    cVar = this.P;
                    if (i4 <= cVar.o) {
                        d0VarT.f(i4, this.O);
                        int iP2 = this.O.p();
                        int iC = this.O.c();
                        while (iP2 < iC) {
                            long jF = this.O.f(iP2);
                            if (jF == Long.MIN_VALUE) {
                                j2 = j4;
                                long j11 = this.O.d;
                                if (j11 != j2) {
                                    jF = j11;
                                }
                                iP2++;
                                j4 = j2;
                            } else {
                                j2 = j4;
                            }
                            long jO = jF + this.O.o();
                            if (jO >= j10) {
                                long[] jArr = this.P0;
                                if (i2 == jArr.length) {
                                    ?? length = jArr.length == 0 ? z3 : jArr.length * 2;
                                    this.P0 = Arrays.copyOf(jArr, (int) length);
                                    this.Q0 = Arrays.copyOf(this.Q0, (int) length);
                                }
                                this.P0[i2] = t0.F1(j5 + jO);
                                this.Q0[i2] = this.O.q(iP2);
                                i2++;
                            }
                            iP2++;
                            j4 = j2;
                        }
                        i4++;
                    }
                }
                j5 += cVar.m;
                i3++;
                z = z3;
                j3 = j10;
            }
            jU0 = j5;
        } else if (zVar.p(16)) {
            long jV = zVar.v();
            if (jV != -9223372036854775807L) {
                jU0 = t0.U0(jV);
                i2 = 0;
            } else {
                i2 = 0;
                jU0 = 0;
            }
        } else {
            i2 = 0;
            jU0 = 0;
        }
        long jF1 = t0.F1(jU0);
        TextView textView = this.J;
        if (textView != null) {
            textView.setText(t0.r0(this.M, this.N, jF1));
        }
        e0 e0Var = this.L;
        if (e0Var != null) {
            e0Var.setDuration(jF1);
            int length2 = this.R0.length;
            int i5 = i2 + length2;
            long[] jArr2 = this.P0;
            if (i5 > jArr2.length) {
                this.P0 = Arrays.copyOf(jArr2, i5);
                this.Q0 = Arrays.copyOf(this.Q0, i5);
            }
            System.arraycopy(this.R0, 0, this.P0, i2, length2);
            System.arraycopy(this.S0, 0, this.Q0, i2, length2);
            this.L.a(this.P0, this.Q0, i5);
        }
        F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0() {
        g0();
        x0(this.o.getItemCount() > 0, this.D);
        I0();
    }

    private static boolean Z(x5.z zVar, x5.d0.c cVar) {
        x5.d0 d0VarT;
        int iP;
        if (!zVar.p(17) || (iP = (d0VarT = zVar.T()).p()) <= 1 || iP > 100) {
            return false;
        }
        for (int i2 = 0; i2 < iP; i2++) {
            if (d0VarT.n(i2, cVar).m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(RecyclerView.h<?> hVar, View view) {
        this.l.setAdapter(hVar);
        J0();
        this.U0 = false;
        this.r.dismiss();
        this.U0 = true;
        this.r.showAsDropDown(view, (getWidth() - this.r.getWidth()) - this.s, (-this.r.getHeight()) - this.s);
    }

    private j0<k> c0(h0 h0Var, int i2) {
        j0.a aVar = new j0.a();
        j0 j0VarA = h0Var.a();
        for (int i3 = 0; i3 < j0VarA.size(); i3++) {
            h0.a aVar2 = (h0.a) j0VarA.get(i3);
            if (aVar2.d() == i2) {
                for (int i4 = 0; i4 < aVar2.a; i4++) {
                    if (aVar2.i(i4)) {
                        androidx.media3.common.a aVarB = aVar2.b(i4);
                        if ((aVarB.e & 2) == 0) {
                            aVar.i(new k(h0Var, i3, i4, this.q.a(aVarB)));
                        }
                    }
                }
            }
        }
        return aVar.m();
    }

    private static int d0(TypedArray typedArray, int i2) {
        return typedArray.getInt(o8.w.F, i2);
    }

    private void g0() {
        this.o.J();
        this.p.J();
        x5.z zVar = this.D0;
        if (zVar != null && zVar.p(30) && this.D0.p(29)) {
            h0 h0VarM = this.D0.m();
            this.p.Q(c0(h0VarM, 1));
            if (this.a.B(this.D)) {
                this.o.P(c0(h0VarM, 3));
            } else {
                this.o.P(j0.w());
            }
        }
    }

    private static void h0(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i0(x5.z zVar) {
        Class<?> cls;
        return (zVar == null || (cls = this.h) == null || !cls.isAssignableFrom(zVar.getClass())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j0(x5.z zVar) {
        Class<?> cls;
        return (zVar == null || (cls = this.e) == null || !cls.isAssignableFrom(zVar.getClass())) ? false : true;
    }

    @SuppressLint({"InlinedApi"})
    private static boolean l0(int i2) {
        return i2 == 90 || i2 == 89 || i2 == 85 || i2 == 79 || i2 == 126 || i2 == 127 || i2 == 87 || i2 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m0(x5.z zVar) {
        try {
            if (j0(zVar) && ((Boolean) com.google.common.base.p.s(((Method) com.google.common.base.p.s(this.g)).invoke(zVar, null))).booleanValue()) {
                return true;
            }
            return i0(zVar) && ((Boolean) com.google.common.base.p.s(((Method) com.google.common.base.p.s(this.j)).invoke(zVar, null))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(View view) {
        B0(!this.F0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0(View view, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13) {
        int i14 = i5 - i3;
        int i15 = i13 - i11;
        if (!(i4 - i2 == i12 - i10 && i14 == i15) && this.r.isShowing()) {
            J0();
            this.r.update(view, (getWidth() - this.r.getWidth()) - this.s, (-this.r.getHeight()) - this.s, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(int i2) {
        if (i2 == 0) {
            b0(this.n, (View) com.google.common.base.p.s(this.G));
        } else if (i2 == 1) {
            b0(this.p, (View) com.google.common.base.p.s(this.G));
        } else {
            this.r.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f2) {
        x5.z zVar = this.D0;
        if (zVar == null || !zVar.p(13)) {
            return;
        }
        x5.z zVar2 = this.D0;
        zVar2.b(zVar2.c().b(f2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(x5.z zVar, long j2) {
        if (this.J0) {
            if (zVar.p(17) && zVar.p(10)) {
                x5.d0 d0VarT = zVar.T();
                int iP = d0VarT.p();
                int i2 = 0;
                while (true) {
                    long jD = d0VarT.n(i2, this.P).d();
                    if (j2 < jD) {
                        break;
                    }
                    if (i2 == iP - 1) {
                        j2 = jD;
                        break;
                    } else {
                        j2 -= jD;
                        i2++;
                    }
                }
                zVar.Y(i2, j2);
            }
        } else if (zVar.p(5)) {
            zVar.seekTo(j2);
        }
        F0();
    }

    private void x0(boolean z, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.e0 : this.f0);
    }

    private void y0() {
        x5.z zVar = this.D0;
        int iA = (int) ((zVar != null ? zVar.A() : 15000L) / 1000);
        TextView textView = this.y;
        if (textView != null) {
            textView.setText(String.valueOf(iA));
        }
        View view = this.w;
        if (view != null) {
            view.setContentDescription(this.b.getQuantityString(o8.t.a, iA, Integer.valueOf(iA)));
        }
    }

    private void z0(ImageView imageView, boolean z) {
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageDrawable(this.m0);
            imageView.setContentDescription(this.B0);
        } else {
            imageView.setImageDrawable(this.n0);
            imageView.setContentDescription(this.C0);
        }
    }

    public void B0(boolean z) {
        if (this.F0 == z) {
            return;
        }
        this.F0 = z;
        z0(this.E, z);
        z0(this.F, z);
        d dVar = this.E0;
        if (dVar != null) {
            dVar.a(z);
        }
    }

    @Deprecated
    public void Y(m mVar) {
        com.google.common.base.p.s(mVar);
        this.k.add(mVar);
    }

    public boolean a0(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        x5.z zVar = this.D0;
        if (zVar == null || !l0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (zVar.i0() == 4 || !zVar.p(12)) {
                return true;
            }
            zVar.F();
            return true;
        }
        if (keyCode == 89 && zVar.p(11)) {
            zVar.o0();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            t0.A0(zVar, this.I0);
            return true;
        }
        if (keyCode == 87) {
            if (!zVar.p(9)) {
                return true;
            }
            zVar.V();
            return true;
        }
        if (keyCode == 88) {
            if (!zVar.p(7)) {
                return true;
            }
            zVar.L();
            return true;
        }
        if (keyCode == 126) {
            t0.z0(zVar);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        t0.y0(zVar);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a0(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public void e0() {
        this.a.D();
    }

    public void f0() {
        this.a.G();
    }

    public x5.z getPlayer() {
        return this.D0;
    }

    public int getRepeatToggleModes() {
        return this.O0;
    }

    public boolean getShowShuffleButton() {
        return this.a.B(this.B);
    }

    public boolean getShowSubtitleButton() {
        return this.a.B(this.D);
    }

    public int getShowTimeoutMs() {
        return this.L0;
    }

    public boolean getShowVrButton() {
        return this.a.B(this.C);
    }

    public boolean k0() {
        return this.a.J();
    }

    public boolean n0() {
        return getVisibility() == 0;
    }

    void o0() {
        Iterator<m> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().m(getVisibility());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.L();
        this.G0 = true;
        if (k0()) {
            this.a.T();
        }
        w0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.M();
        this.G0 = false;
        removeCallbacks(this.Q);
        this.a.S();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.a.N(z, i2, i3, i4, i5);
    }

    @Deprecated
    public void s0(m mVar) {
        this.k.remove(mVar);
    }

    public void setAnimationEnabled(boolean z) {
        this.a.U(z);
    }

    public void setMediaRouteButtonViewProvider(n0 n0Var) {
        View viewFindViewById = findViewById(o8.q.w);
        if (viewFindViewById == null) {
            throw new IllegalStateException("The media route button placeholder is missing.");
        }
        if (n0Var == null) {
            viewFindViewById.setVisibility(8);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
        if (viewGroup == null) {
            throw new IllegalStateException("The media route button placeholder has no parent view.");
        }
        com.google.common.util.concurrent.p pVarA = n0Var.a(viewGroup);
        a aVar = new a(viewFindViewById, viewGroup);
        Handler handler = this.c;
        Objects.requireNonNull(handler);
        com.google.common.util.concurrent.i.a(pVarA, aVar, new h6.g0(handler));
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(d dVar) {
        this.E0 = dVar;
        A0(this.E, dVar != null);
        A0(this.F, dVar != null);
    }

    public void setPlayer(x5.z zVar) {
        com.google.common.base.p.y(Looper.myLooper() == Looper.getMainLooper());
        com.google.common.base.p.d(zVar == null || zVar.U() == Looper.getMainLooper());
        x5.z zVar2 = this.D0;
        if (zVar2 == zVar) {
            return;
        }
        if (zVar2 != null) {
            zVar2.J(this.d);
        }
        this.D0 = zVar;
        if (zVar != null) {
            zVar.e0(this.d);
        }
        w0();
    }

    public void setProgressUpdateListener(f fVar) {
    }

    public void setRepeatToggleModes(int i2) {
        this.O0 = i2;
        x5.z zVar = this.D0;
        if (zVar != null && zVar.p(15)) {
            int iD = this.D0.D();
            if (i2 == 0 && iD != 0) {
                this.D0.k0(0);
            } else if (i2 == 1 && iD == 2) {
                this.D0.k0(1);
            } else if (i2 == 2 && iD == 1) {
                this.D0.k0(2);
            }
        }
        this.a.V(this.A, i2 != 0);
        G0();
    }

    public void setShowFastForwardButton(boolean z) {
        this.a.V(this.w, z);
        C0();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.H0 = z;
        L0();
    }

    public void setShowNextButton(boolean z) {
        this.a.V(this.u, z);
        C0();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.I0 = z;
        D0();
    }

    public void setShowPreviousButton(boolean z) {
        this.a.V(this.t, z);
        C0();
    }

    public void setShowRewindButton(boolean z) {
        this.a.V(this.x, z);
        C0();
    }

    public void setShowShuffleButton(boolean z) {
        this.a.V(this.B, z);
        K0();
    }

    public void setShowSubtitleButton(boolean z) {
        this.a.V(this.D, z);
    }

    public void setShowTimeoutMs(int i2) {
        this.L0 = i2;
        if (k0()) {
            this.a.T();
        }
    }

    public void setShowVrButton(boolean z) {
        this.a.V(this.C, z);
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        this.N0 = t0.o(i2, 16, 1000);
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        this.M0 = z;
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.C;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            x0(onClickListener != null, this.C);
        }
    }

    void t0() {
        ImageView imageView = this.v;
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    public void v0() {
        this.a.Y();
    }

    void w0() {
        D0();
        C0();
        G0();
        K0();
        M0();
        E0();
        L0();
    }
}
