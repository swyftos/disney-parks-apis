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
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.google.common.collect.y0;
import e6.f0;
import e6.g0;
import e6.h0;
import e6.n0;
import h6.q0;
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

/* JADX INFO: loaded from: classes13.dex */
public class PlayerControlView extends FrameLayout {
    private static final float[] V0;
    private final ImageView A;
    private final Drawable A0;
    private final ImageView B;
    private final String B0;
    private final ImageView C;
    private final String C0;
    private final ImageView D;
    private e6.z D0;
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
    private final e6.d0.b O;
    private int O0;
    private long[] P0;
    private final e6.d0.c Q;
    private boolean[] Q0;
    private final Runnable R;
    private long[] R0;
    private final Drawable S;
    private boolean[] S0;
    private final Drawable T;
    private long T0;
    private boolean U0;
    private final Drawable V;
    private final Drawable W;
    private final u a;
    private final Resources b;
    private final Handler c;
    private final c d;
    private final Class<?> e;
    private final Method f;
    private final Method g;
    private final Class<?> h;
    private final Drawable h0;
    private final Method i;
    private final Method j;
    private final CopyOnWriteArrayList<m> k;
    private final RecyclerView l;
    private final h m;
    private final String m0;
    private final e n;
    private final String n0;
    private final j o;
    private final String o0;
    private final b p;
    private final Drawable p0;
    private final t8.x q;
    private final Drawable q0;
    private final PopupWindow r;
    private final float r0;
    private final int s;
    private final float s0;
    private final ImageView t;
    private final String t0;
    private final ImageView u;
    private final String u0;
    private final ImageView v;
    private final Drawable v0;
    private final View w;
    private final Drawable w0;
    private final View x;
    private final String x0;
    private final TextView y;
    private final String y0;
    private final TextView z;
    private final Drawable z0;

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
            view.setId(t8.q.exo_media_route_button_placeholder);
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

        public static /* synthetic */ void g0(b bVar, View view) {
            if (PlayerControlView.this.D0 == null || !PlayerControlView.this.D0.isCommandAvailable(29)) {
                return;
            }
            ((e6.z) q0.i(PlayerControlView.this.D0)).h(PlayerControlView.this.D0.getTrackSelectionParameters().a().K(1).U(1, false).J());
            PlayerControlView.this.m.e0(1, PlayerControlView.this.getResources().getString(t8.u.exo_track_selection_auto));
            PlayerControlView.this.r.dismiss();
        }

        private boolean h0(g0 g0Var) {
            for (int i = 0; i < this.a.size(); i++) {
                if (g0Var.H.containsKey(this.a.get(i).a.a())) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void d0(i iVar) {
            iVar.a.setText(t8.u.exo_track_selection_auto);
            iVar.b.setVisibility(h0(((e6.z) com.google.common.base.s.s(PlayerControlView.this.D0)).getTrackSelectionParameters()) ? 4 : 0);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.b.g0(this.a, view);
                }
            });
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void f0(String str) {
            PlayerControlView.this.m.e0(1, str);
        }

        public void i0(List<k> list) {
            this.a = list;
            g0 trackSelectionParameters = ((e6.z) com.google.common.base.s.s(PlayerControlView.this.D0)).getTrackSelectionParameters();
            if (list.isEmpty()) {
                PlayerControlView.this.m.e0(1, PlayerControlView.this.getResources().getString(t8.u.exo_track_selection_none));
                return;
            }
            if (!h0(trackSelectionParameters)) {
                PlayerControlView.this.m.e0(1, PlayerControlView.this.getResources().getString(t8.u.exo_track_selection_auto));
                return;
            }
            for (int i = 0; i < list.size(); i++) {
                k kVar = list.get(i);
                if (kVar.a()) {
                    PlayerControlView.this.m.e0(1, kVar.c);
                    return;
                }
            }
        }

        /* synthetic */ b(PlayerControlView playerControlView, a aVar) {
            this();
        }
    }

    private final class c implements e6.z.d, e0.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private c() {
        }

        @Override // androidx.media3.ui.e0.a
        public void i(e0 e0Var, long j) {
            PlayerControlView.this.K0 = true;
            if (PlayerControlView.this.K != null) {
                PlayerControlView.this.K.setText(q0.r0(PlayerControlView.this.M, PlayerControlView.this.N, j));
            }
            PlayerControlView.this.a.S();
            if (PlayerControlView.this.D0 != null && PlayerControlView.this.M0) {
                PlayerControlView playerControlView = PlayerControlView.this;
                if (playerControlView.j0(playerControlView.D0)) {
                    try {
                        ((Method) com.google.common.base.s.s(PlayerControlView.this.f)).invoke(PlayerControlView.this.D0, Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    PlayerControlView playerControlView2 = PlayerControlView.this;
                    if (playerControlView2.i0(playerControlView2.D0)) {
                        try {
                            ((Method) com.google.common.base.s.s(PlayerControlView.this.i)).invoke(PlayerControlView.this.D0, Boolean.TRUE);
                        } catch (IllegalAccessException | InvocationTargetException e2) {
                            throw new RuntimeException(e2);
                        }
                    } else {
                        h6.t.h("PlayerControlView", "Time bar scrubbing is enabled, but player is not an ExoPlayer or CompositionPlayer instance, so ignoring (because we can't enable scrubbing mode). player.class=" + ((e6.z) com.google.common.base.s.s(PlayerControlView.this.D0)).getClass());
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
        public void k(e0 e0Var, long j) {
            if (PlayerControlView.this.K != null) {
                PlayerControlView.this.K.setText(q0.r0(PlayerControlView.this.M, PlayerControlView.this.N, j));
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            if (playerControlView.m0(playerControlView.D0)) {
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.u0(playerControlView2.D0, j);
            }
        }

        @Override // androidx.media3.ui.e0.a
        public void m(e0 e0Var, long j, boolean z) {
            PlayerControlView.this.K0 = false;
            if (PlayerControlView.this.D0 != null) {
                if (!z) {
                    PlayerControlView playerControlView = PlayerControlView.this;
                    playerControlView.u0(playerControlView.D0, j);
                }
                PlayerControlView playerControlView2 = PlayerControlView.this;
                if (playerControlView2.j0(playerControlView2.D0)) {
                    try {
                        ((Method) com.google.common.base.s.s(PlayerControlView.this.f)).invoke(PlayerControlView.this.D0, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    PlayerControlView playerControlView3 = PlayerControlView.this;
                    if (playerControlView3.i0(playerControlView3.D0)) {
                        try {
                            ((Method) com.google.common.base.s.s(PlayerControlView.this.i)).invoke(PlayerControlView.this.D0, Boolean.FALSE);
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
            e6.z zVar = PlayerControlView.this.D0;
            if (zVar == null) {
                return;
            }
            PlayerControlView.this.a.T();
            if (PlayerControlView.this.u == view) {
                if (zVar.isCommandAvailable(9)) {
                    zVar.seekToNext();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.t == view) {
                if (zVar.isCommandAvailable(7)) {
                    zVar.seekToPrevious();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.w == view) {
                if (zVar.getPlaybackState() == 4 || !zVar.isCommandAvailable(12)) {
                    return;
                }
                zVar.seekForward();
                return;
            }
            if (PlayerControlView.this.x == view) {
                if (zVar.isCommandAvailable(11)) {
                    zVar.seekBack();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.v == view) {
                q0.A0(zVar, PlayerControlView.this.I0);
                return;
            }
            if (PlayerControlView.this.A == view) {
                if (zVar.isCommandAvailable(15)) {
                    zVar.setRepeatMode(h6.d0.a(zVar.getRepeatMode(), PlayerControlView.this.O0));
                    return;
                }
                return;
            }
            if (PlayerControlView.this.B == view) {
                if (zVar.isCommandAvailable(14)) {
                    zVar.setShuffleModeEnabled(!zVar.getShuffleModeEnabled());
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

        @Override // e6.z.d
        public void onEvents(e6.z zVar, e6.z.c cVar) {
            if (cVar.a(4, 5, 13)) {
                PlayerControlView.this.D0();
            }
            if (cVar.a(4, 5, 7, 13)) {
                PlayerControlView.this.F0();
            }
            if (cVar.a(8, 13)) {
                PlayerControlView.this.G0();
            }
            if (cVar.a(9, 13)) {
                PlayerControlView.this.K0();
            }
            if (cVar.a(8, 9, 11, 0, 16, 17, 13)) {
                PlayerControlView.this.C0();
            }
            if (cVar.a(11, 0, 13)) {
                PlayerControlView.this.L0();
            }
            if (cVar.a(12, 13)) {
                PlayerControlView.this.E0();
            }
            if (cVar.a(2, 13)) {
                PlayerControlView.this.M0();
            }
        }

        /* synthetic */ c(PlayerControlView playerControlView, a aVar) {
            this();
        }
    }

    @Deprecated
    public interface d {
        void i(boolean z);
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

        public static /* synthetic */ void b0(e eVar, int i, View view) {
            if (i != eVar.c) {
                PlayerControlView.this.setPlaybackSpeed(eVar.b[i]);
            }
            PlayerControlView.this.r.dismiss();
        }

        public String c0() {
            return this.a[this.c];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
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
                    PlayerControlView.e.b0(this.a, i, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(t8.s.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        public void f0(float f) {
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
    final class g extends RecyclerView.g0 {
        private final TextView a;
        private final TextView b;
        private final ImageView c;

        public g(View view) {
            super(view);
            this.a = (TextView) view.findViewById(t8.q.exo_main_text);
            this.b = (TextView) view.findViewById(t8.q.exo_sub_text);
            this.c = (ImageView) view.findViewById(t8.q.exo_icon);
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

        private boolean f0(int i) {
            if (PlayerControlView.this.D0 == null) {
                return false;
            }
            if (i == 0) {
                return PlayerControlView.this.D0.isCommandAvailable(13);
            }
            if (i != 1) {
                return true;
            }
            return PlayerControlView.this.D0.isCommandAvailable(30) && PlayerControlView.this.D0.isCommandAvailable(29);
        }

        public boolean b0() {
            return f0(1) || f0(0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(g gVar, int i) {
            if (f0(i)) {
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
        /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
        public g onCreateViewHolder(ViewGroup viewGroup, int i) {
            return PlayerControlView.this.new g(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(t8.s.exo_styled_settings_list_item, viewGroup, false));
        }

        public void e0(int i, String str) {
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

    private static class i extends RecyclerView.g0 {
        public final TextView a;
        public final View b;

        public i(View view) {
            super(view);
            this.a = (TextView) view.findViewById(t8.q.exo_text);
            this.b = view.findViewById(t8.q.exo_check);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class j extends l {
        private j() {
            super();
        }

        public static /* synthetic */ void g0(j jVar, View view) {
            if (PlayerControlView.this.D0 == null || !PlayerControlView.this.D0.isCommandAvailable(29)) {
                return;
            }
            PlayerControlView.this.D0.h(PlayerControlView.this.D0.getTrackSelectionParameters().a().K(3).P(-3).R(null).T(0).J());
            PlayerControlView.this.r.dismiss();
        }

        @Override // androidx.media3.ui.PlayerControlView.l, androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, int i) {
            super.onBindViewHolder(iVar, i);
            if (i > 0) {
                iVar.b.setVisibility(this.a.get(i + (-1)).a() ? 0 : 4);
            }
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void d0(i iVar) {
            boolean z;
            iVar.a.setText(t8.u.exo_track_selection_none);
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
                    PlayerControlView.j.g0(this.a, view);
                }
            });
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void f0(String str) {
        }

        public void h0(List<k> list) {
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
                imageView.setImageDrawable(z ? playerControlView.v0 : playerControlView.w0);
                PlayerControlView.this.D.setContentDescription(z ? PlayerControlView.this.x0 : PlayerControlView.this.y0);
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
            return this.a.g(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    abstract class l extends RecyclerView.h<i> {
        protected List<k> a = new ArrayList();

        protected l() {
        }

        public static /* synthetic */ void b0(l lVar, e6.z zVar, e6.e0 e0Var, k kVar, View view) {
            lVar.getClass();
            if (zVar.isCommandAvailable(29)) {
                zVar.h(zVar.getTrackSelectionParameters().a().Q(new f0(e0Var, (List<Integer>) y0.y(Integer.valueOf(kVar.b)))).U(kVar.a.c(), false).J());
                lVar.f0(kVar.c);
                PlayerControlView.this.r.dismiss();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: c0 */
        public void onBindViewHolder(i iVar, int i) {
            final e6.z zVar = PlayerControlView.this.D0;
            if (zVar == null) {
                return;
            }
            if (i == 0) {
                d0(iVar);
                return;
            }
            final k kVar = this.a.get(i - 1);
            final e6.e0 e0VarA = kVar.a.a();
            boolean z = zVar.getTrackSelectionParameters().H.get(e0VarA) != null && kVar.a();
            iVar.a.setText(kVar.c);
            iVar.b.setVisibility(z ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.l.b0(this.a, zVar, e0VarA, kVar, view);
                }
            });
        }

        protected void clear() {
            this.a = Collections.EMPTY_LIST;
        }

        protected abstract void d0(i iVar);

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(t8.s.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        protected abstract void f0(String str);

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
        void k(int i);
    }

    static {
        e6.s.a("media3.ui");
        V0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:36:0x0282  */
    /* JADX WARN: Code duplicated, block: B:39:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:45:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:48:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x0306 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0308  */
    /* JADX WARN: Code duplicated, block: B:51:0x0355  */
    /* JADX WARN: Code duplicated, block: B:54:0x0375  */
    /* JADX WARN: Code duplicated, block: B:57:0x0392  */
    /* JADX WARN: Code duplicated, block: B:60:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x03df  */
    /* JADX WARN: Code duplicated, block: B:67:0x03eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:69:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:72:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:75:0x0414  */
    /* JADX WARN: Code duplicated, block: B:76:0x0420 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0422  */
    /* JADX WARN: Code duplicated, block: B:78:0x042a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0432  */
    /* JADX WARN: Code duplicated, block: B:84:0x0443  */
    /* JADX WARN: Code duplicated, block: B:87:0x0454  */
    /* JADX WARN: Code duplicated, block: B:90:0x047b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0487  */
    /* JADX WARN: Code duplicated, block: B:94:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x05ed  */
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
        boolean z10;
        boolean z11;
        boolean z12;
        int resourceId;
        int i19;
        boolean z13;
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
        boolean z14;
        super(context, attributeSet, i2);
        Class cls3 = Boolean.TYPE;
        int resourceId2 = t8.s.exo_player_control_view;
        int resourceId3 = t8.o.exo_styled_controls_play;
        int i20 = t8.o.exo_styled_controls_pause;
        int i21 = t8.o.exo_styled_controls_next;
        int i22 = t8.o.exo_styled_controls_simple_fastforward;
        int i23 = t8.o.exo_styled_controls_previous;
        int i24 = t8.o.exo_styled_controls_simple_rewind;
        int i25 = t8.o.exo_styled_controls_fullscreen_exit;
        int i26 = t8.o.exo_styled_controls_fullscreen_enter;
        int i27 = t8.o.exo_styled_controls_repeat_off;
        int i28 = t8.o.exo_styled_controls_repeat_one;
        int i29 = t8.o.exo_styled_controls_repeat_all;
        String str2 = "isScrubbingModeEnabled";
        int i30 = t8.o.exo_styled_controls_shuffle_on;
        int i31 = t8.o.exo_styled_controls_shuffle_off;
        int i32 = t8.o.exo_styled_controls_subtitle_on;
        int resourceId4 = t8.o.exo_styled_controls_subtitle_off;
        int i33 = t8.o.exo_styled_controls_vr;
        this.I0 = true;
        this.L0 = ReaderConnectionParams.DEFAULT_CONNECTION_TIMEOUT;
        this.O0 = 0;
        this.N0 = androidx.recyclerview.widget.l.e.DEFAULT_DRAG_ANIMATION_DURATION;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, t8.w.PlayerControlView, i2, 0);
            try {
                resourceId2 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_controller_layout_id, resourceId2);
                resourceId3 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_play_icon, resourceId3);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_pause_icon, i20);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_next_icon, i21);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_fastforward_icon, i22);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_previous_icon, i23);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_rewind_icon, i24);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_fullscreen_exit_icon, i25);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_fullscreen_enter_icon, i26);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_repeat_off_icon, i27);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_repeat_one_icon, i28);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_repeat_all_icon, i29);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_shuffle_on_icon, i30);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_shuffle_off_icon, i31);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_subtitle_on_icon, i32);
                resourceId4 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_subtitle_off_icon, resourceId4);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerControlView_vr_icon, i33);
                playerControlView = this;
                playerControlView.L0 = typedArrayObtainStyledAttributes.getInt(t8.w.PlayerControlView_show_timeout, playerControlView.L0);
                playerControlView.O0 = d0(typedArrayObtainStyledAttributes, playerControlView.O0);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerControlView_show_rewind_button, true);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerControlView_show_fastforward_button, true);
                z2 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerControlView_show_previous_button, true);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerControlView_show_next_button, true);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerControlView_show_shuffle_button, false);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerControlView_show_subtitle_button, false);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerControlView_show_vr_button, false);
                playerControlView.M0 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerControlView_time_bar_scrubbing_enabled, false);
                playerControlView.setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(t8.w.PlayerControlView_time_bar_min_update_interval, playerControlView.N0));
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerControlView_animation_enabled, true);
                typedArrayObtainStyledAttributes.recycle();
                z13 = z21;
                i19 = resourceId12;
                i4 = resourceId5;
                i5 = resourceId13;
                i10 = resourceId6;
                i11 = resourceId10;
                i12 = resourceId7;
                i13 = resourceId11;
                i14 = resourceId8;
                i15 = resourceId9;
                z3 = z15;
                z12 = z18;
                z4 = z16;
                z = z17;
                i3 = resourceId17;
                z10 = z20;
                i18 = resourceId14;
                i16 = resourceId16;
                z11 = z19;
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
            z10 = false;
            z11 = false;
            z12 = false;
            resourceId = i33;
            i19 = i27;
            z13 = true;
        }
        LayoutInflater.from(context).inflate(resourceId2, playerControlView);
        playerControlView.setDescendantFocusability(262144);
        playerControlView.d = new c(playerControlView, null);
        playerControlView.k = new CopyOnWriteArrayList<>();
        playerControlView.O = new e6.d0.b();
        playerControlView.Q = new e6.d0.c();
        StringBuilder sb = new StringBuilder();
        playerControlView.M = sb;
        int i34 = i3;
        playerControlView.N = new Formatter(sb, Locale.getDefault());
        playerControlView.P0 = new long[0];
        playerControlView.Q0 = new boolean[0];
        playerControlView.R0 = new long[0];
        playerControlView.S0 = new boolean[0];
        playerControlView.R = new Runnable() { // from class: t8.e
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
                    playerControlView.J = (TextView) playerControlView.findViewById(t8.q.exo_duration);
                    playerControlView.K = (TextView) playerControlView.findViewById(t8.q.exo_position);
                    imageView = (ImageView) playerControlView.findViewById(t8.q.exo_subtitle);
                    playerControlView.D = imageView;
                    if (imageView != null) {
                        imageView.setOnClickListener(playerControlView.d);
                    }
                    ImageView imageView11 = (ImageView) playerControlView.findViewById(t8.q.exo_fullscreen);
                    playerControlView.E = imageView11;
                    h0(imageView11, new View.OnClickListener() { // from class: t8.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            this.a.p0(view3);
                        }
                    });
                    ImageView imageView12 = (ImageView) playerControlView.findViewById(t8.q.exo_minimal_fullscreen);
                    playerControlView.F = imageView12;
                    h0(imageView12, new View.OnClickListener() { // from class: t8.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            this.a.p0(view3);
                        }
                    });
                    viewFindViewById = playerControlView.findViewById(t8.q.exo_settings);
                    playerControlView.G = viewFindViewById;
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(playerControlView.d);
                    }
                    viewFindViewById2 = playerControlView.findViewById(t8.q.exo_playback_speed);
                    playerControlView.H = viewFindViewById2;
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(playerControlView.d);
                    }
                    viewFindViewById3 = playerControlView.findViewById(t8.q.exo_audio_track);
                    playerControlView.I = viewFindViewById3;
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setOnClickListener(playerControlView.d);
                    }
                    e0Var = (e0) playerControlView.findViewById(t8.q.exo_progress);
                    viewFindViewById4 = playerControlView.findViewById(t8.q.exo_progress_placeholder);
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
                        DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context2, null, 0, attributeSet2, t8.v.ExoStyledControls_TimeBar);
                        defaultTimeBar.setId(t8.q.exo_progress);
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
                    playerControlView2.c = q0.z();
                    resources = context2.getResources();
                    playerControlView2.b = resources;
                    imageView3 = (ImageView) playerControlView2.findViewById(t8.q.exo_play_pause);
                    playerControlView2.v = imageView3;
                    if (imageView3 != null) {
                        imageView3.setOnClickListener(playerControlView2.d);
                    }
                    imageView4 = (ImageView) playerControlView2.findViewById(t8.q.exo_prev);
                    playerControlView2.t = imageView4;
                    if (imageView4 != null) {
                        imageView4.setImageDrawable(q0.b0(context2, resources, i14));
                        imageView4.setOnClickListener(playerControlView2.d);
                    }
                    imageView5 = (ImageView) playerControlView2.findViewById(t8.q.exo_next);
                    playerControlView2.u = imageView5;
                    if (imageView5 != null) {
                        imageView5.setImageDrawable(q0.b0(context2, resources, i10));
                        imageView5.setOnClickListener(playerControlView2.d);
                    }
                    typefaceH = l4.h.h(context2, t8.p.roboto_medium_numbers);
                    imageView6 = (ImageView) playerControlView2.findViewById(t8.q.exo_rew);
                    textView = (TextView) playerControlView2.findViewById(t8.q.exo_rew_with_amount);
                    if (imageView6 != null) {
                        imageView6.setImageDrawable(q0.b0(context2, resources, i15));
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
                    imageView7 = (ImageView) playerControlView2.findViewById(t8.q.exo_ffwd);
                    textView2 = (TextView) playerControlView2.findViewById(t8.q.exo_ffwd_with_amount);
                    if (imageView7 != null) {
                        imageView7.setImageDrawable(q0.b0(context2, resources, i12));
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
                    imageView8 = (ImageView) playerControlView2.findViewById(t8.q.exo_repeat_toggle);
                    playerControlView2.A = imageView8;
                    if (imageView8 != null) {
                        imageView8.setOnClickListener(playerControlView2.d);
                    }
                    imageView9 = (ImageView) playerControlView2.findViewById(t8.q.exo_shuffle);
                    playerControlView2.B = imageView9;
                    if (imageView9 != null) {
                        imageView9.setOnClickListener(playerControlView2.d);
                    }
                    playerControlView2.r0 = resources.getInteger(t8.r.exo_media_button_opacity_percentage_enabled) / 100.0f;
                    playerControlView2.s0 = resources.getInteger(t8.r.exo_media_button_opacity_percentage_disabled) / 100.0f;
                    imageView10 = (ImageView) playerControlView2.findViewById(t8.q.exo_vr);
                    playerControlView2.C = imageView10;
                    if (imageView10 != null) {
                        imageView10.setImageDrawable(q0.b0(context2, resources, resourceId));
                        playerControlView2.x0(false, imageView10);
                    }
                    u uVar = new u(playerControlView2);
                    playerControlView2.a = uVar;
                    uVar.U(z13);
                    h hVar = playerControlView2.new h(new String[]{resources.getString(t8.u.exo_controls_playback_speed), resources.getString(t8.u.exo_track_selection_title_audio)}, new Drawable[]{q0.b0(context2, resources, t8.o.exo_styled_controls_speed), q0.b0(context2, resources, t8.o.exo_styled_controls_audiotrack)});
                    playerControlView2.m = hVar;
                    playerControlView2.s = resources.getDimensionPixelSize(t8.n.exo_settings_offset);
                    RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context2).inflate(t8.s.exo_styled_settings_list, r10);
                    playerControlView2.l = recyclerView;
                    recyclerView.setAdapter(hVar);
                    recyclerView.setLayoutManager(new LinearLayoutManager(playerControlView2.getContext()));
                    PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
                    playerControlView2.r = popupWindow;
                    popupWindow.setOnDismissListener(playerControlView2.d);
                    playerControlView2.U0 = true;
                    playerControlView2.q = new t8.d(playerControlView2.getResources());
                    playerControlView2.v0 = q0.b0(context2, resources, i34);
                    playerControlView2.w0 = q0.b0(context2, resources, resourceId4);
                    playerControlView2.x0 = resources.getString(t8.u.exo_controls_cc_enabled_description);
                    playerControlView2.y0 = resources.getString(t8.u.exo_controls_cc_disabled_description);
                    playerControlView2.o = new j(playerControlView2, r10);
                    playerControlView2.p = new b(playerControlView2, r10);
                    playerControlView2.n = playerControlView2.new e(resources.getStringArray(t8.l.exo_controls_playback_speeds), V0);
                    playerControlView2.S = q0.b0(context2, resources, resourceId3);
                    playerControlView2.T = q0.b0(context2, resources, i4);
                    playerControlView2.z0 = q0.b0(context2, resources, i11);
                    playerControlView2.A0 = q0.b0(context2, resources, i13);
                    playerControlView2.V = q0.b0(context2, resources, i19);
                    playerControlView2.W = q0.b0(context2, resources, i5);
                    playerControlView2.h0 = q0.b0(context2, resources, i18);
                    playerControlView2.p0 = q0.b0(context2, resources, i17);
                    playerControlView2.q0 = q0.b0(context2, resources, i16);
                    playerControlView2.B0 = resources.getString(t8.u.exo_controls_fullscreen_exit_description);
                    playerControlView2.C0 = resources.getString(t8.u.exo_controls_fullscreen_enter_description);
                    playerControlView2.m0 = resources.getString(t8.u.exo_controls_repeat_off_description);
                    playerControlView2.n0 = resources.getString(t8.u.exo_controls_repeat_one_description);
                    playerControlView2.o0 = resources.getString(t8.u.exo_controls_repeat_all_description);
                    playerControlView2.t0 = resources.getString(t8.u.exo_controls_shuffle_on_description);
                    playerControlView2.u0 = resources.getString(t8.u.exo_controls_shuffle_off_description);
                    uVar.V((ViewGroup) playerControlView2.findViewById(t8.q.exo_bottom_bar), true);
                    uVar.V(playerControlView2.w, z4);
                    uVar.V(playerControlView2.x, z3);
                    uVar.V(imageView4, z2);
                    uVar.V(imageView5, z);
                    uVar.V(imageView9, z12);
                    uVar.V(imageView2, z11);
                    uVar.V(imageView10, z10);
                    if (playerControlView2.O0 != 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    uVar.V(imageView8, z14);
                    playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: t8.g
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
        playerControlView.J = (TextView) playerControlView.findViewById(t8.q.exo_duration);
        playerControlView.K = (TextView) playerControlView.findViewById(t8.q.exo_position);
        imageView = (ImageView) playerControlView.findViewById(t8.q.exo_subtitle);
        playerControlView.D = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(playerControlView.d);
        }
        ImageView imageView13 = (ImageView) playerControlView.findViewById(t8.q.exo_fullscreen);
        playerControlView.E = imageView13;
        h0(imageView13, new View.OnClickListener() { // from class: t8.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.p0(view3);
            }
        });
        ImageView imageView14 = (ImageView) playerControlView.findViewById(t8.q.exo_minimal_fullscreen);
        playerControlView.F = imageView14;
        h0(imageView14, new View.OnClickListener() { // from class: t8.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.p0(view3);
            }
        });
        viewFindViewById = playerControlView.findViewById(t8.q.exo_settings);
        playerControlView.G = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(playerControlView.d);
        }
        viewFindViewById2 = playerControlView.findViewById(t8.q.exo_playback_speed);
        playerControlView.H = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(playerControlView.d);
        }
        viewFindViewById3 = playerControlView.findViewById(t8.q.exo_audio_track);
        playerControlView.I = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(playerControlView.d);
        }
        e0Var = (e0) playerControlView.findViewById(t8.q.exo_progress);
        viewFindViewById4 = playerControlView.findViewById(t8.q.exo_progress_placeholder);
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
            DefaultTimeBar defaultTimeBar2 = new DefaultTimeBar(context2, null, 0, attributeSet2, t8.v.ExoStyledControls_TimeBar);
            defaultTimeBar2.setId(t8.q.exo_progress);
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
        playerControlView2.c = q0.z();
        resources = context2.getResources();
        playerControlView2.b = resources;
        imageView3 = (ImageView) playerControlView2.findViewById(t8.q.exo_play_pause);
        playerControlView2.v = imageView3;
        if (imageView3 != null) {
            imageView3.setOnClickListener(playerControlView2.d);
        }
        imageView4 = (ImageView) playerControlView2.findViewById(t8.q.exo_prev);
        playerControlView2.t = imageView4;
        if (imageView4 != null) {
            imageView4.setImageDrawable(q0.b0(context2, resources, i14));
            imageView4.setOnClickListener(playerControlView2.d);
        }
        imageView5 = (ImageView) playerControlView2.findViewById(t8.q.exo_next);
        playerControlView2.u = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(q0.b0(context2, resources, i10));
            imageView5.setOnClickListener(playerControlView2.d);
        }
        typefaceH = l4.h.h(context2, t8.p.roboto_medium_numbers);
        imageView6 = (ImageView) playerControlView2.findViewById(t8.q.exo_rew);
        textView = (TextView) playerControlView2.findViewById(t8.q.exo_rew_with_amount);
        if (imageView6 != null) {
            imageView6.setImageDrawable(q0.b0(context2, resources, i15));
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
        imageView7 = (ImageView) playerControlView2.findViewById(t8.q.exo_ffwd);
        textView2 = (TextView) playerControlView2.findViewById(t8.q.exo_ffwd_with_amount);
        if (imageView7 != null) {
            imageView7.setImageDrawable(q0.b0(context2, resources, i12));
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
        imageView8 = (ImageView) playerControlView2.findViewById(t8.q.exo_repeat_toggle);
        playerControlView2.A = imageView8;
        if (imageView8 != null) {
            imageView8.setOnClickListener(playerControlView2.d);
        }
        imageView9 = (ImageView) playerControlView2.findViewById(t8.q.exo_shuffle);
        playerControlView2.B = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(playerControlView2.d);
        }
        playerControlView2.r0 = resources.getInteger(t8.r.exo_media_button_opacity_percentage_enabled) / 100.0f;
        playerControlView2.s0 = resources.getInteger(t8.r.exo_media_button_opacity_percentage_disabled) / 100.0f;
        imageView10 = (ImageView) playerControlView2.findViewById(t8.q.exo_vr);
        playerControlView2.C = imageView10;
        if (imageView10 != null) {
            imageView10.setImageDrawable(q0.b0(context2, resources, resourceId));
            playerControlView2.x0(false, imageView10);
        }
        u uVar2 = new u(playerControlView2);
        playerControlView2.a = uVar2;
        uVar2.U(z13);
        h hVar2 = playerControlView2.new h(new String[]{resources.getString(t8.u.exo_controls_playback_speed), resources.getString(t8.u.exo_track_selection_title_audio)}, new Drawable[]{q0.b0(context2, resources, t8.o.exo_styled_controls_speed), q0.b0(context2, resources, t8.o.exo_styled_controls_audiotrack)});
        playerControlView2.m = hVar2;
        playerControlView2.s = resources.getDimensionPixelSize(t8.n.exo_settings_offset);
        RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context2).inflate(t8.s.exo_styled_settings_list, r10);
        playerControlView2.l = recyclerView2;
        recyclerView2.setAdapter(hVar2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(playerControlView2.getContext()));
        PopupWindow popupWindow2 = new PopupWindow((View) recyclerView2, -2, -2, true);
        playerControlView2.r = popupWindow2;
        popupWindow2.setOnDismissListener(playerControlView2.d);
        playerControlView2.U0 = true;
        playerControlView2.q = new t8.d(playerControlView2.getResources());
        playerControlView2.v0 = q0.b0(context2, resources, i34);
        playerControlView2.w0 = q0.b0(context2, resources, resourceId4);
        playerControlView2.x0 = resources.getString(t8.u.exo_controls_cc_enabled_description);
        playerControlView2.y0 = resources.getString(t8.u.exo_controls_cc_disabled_description);
        playerControlView2.o = new j(playerControlView2, r10);
        playerControlView2.p = new b(playerControlView2, r10);
        playerControlView2.n = playerControlView2.new e(resources.getStringArray(t8.l.exo_controls_playback_speeds), V0);
        playerControlView2.S = q0.b0(context2, resources, resourceId3);
        playerControlView2.T = q0.b0(context2, resources, i4);
        playerControlView2.z0 = q0.b0(context2, resources, i11);
        playerControlView2.A0 = q0.b0(context2, resources, i13);
        playerControlView2.V = q0.b0(context2, resources, i19);
        playerControlView2.W = q0.b0(context2, resources, i5);
        playerControlView2.h0 = q0.b0(context2, resources, i18);
        playerControlView2.p0 = q0.b0(context2, resources, i17);
        playerControlView2.q0 = q0.b0(context2, resources, i16);
        playerControlView2.B0 = resources.getString(t8.u.exo_controls_fullscreen_exit_description);
        playerControlView2.C0 = resources.getString(t8.u.exo_controls_fullscreen_enter_description);
        playerControlView2.m0 = resources.getString(t8.u.exo_controls_repeat_off_description);
        playerControlView2.n0 = resources.getString(t8.u.exo_controls_repeat_one_description);
        playerControlView2.o0 = resources.getString(t8.u.exo_controls_repeat_all_description);
        playerControlView2.t0 = resources.getString(t8.u.exo_controls_shuffle_on_description);
        playerControlView2.u0 = resources.getString(t8.u.exo_controls_shuffle_off_description);
        uVar2.V((ViewGroup) playerControlView2.findViewById(t8.q.exo_bottom_bar), true);
        uVar2.V(playerControlView2.w, z4);
        uVar2.V(playerControlView2.x, z3);
        uVar2.V(imageView4, z2);
        uVar2.V(imageView5, z);
        uVar2.V(imageView9, z12);
        uVar2.V(imageView2, z11);
        uVar2.V(imageView10, z10);
        if (playerControlView2.O0 != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        uVar2.V(imageView8, z14);
        playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: t8.g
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
        boolean zIsCommandAvailable;
        boolean zIsCommandAvailable2;
        boolean zIsCommandAvailable3;
        boolean zIsCommandAvailable4;
        boolean zIsCommandAvailable5;
        if (n0() && this.G0) {
            e6.z zVar = this.D0;
            if (zVar != null) {
                zIsCommandAvailable = (this.H0 && Z(zVar, this.Q)) ? zVar.isCommandAvailable(10) : zVar.isCommandAvailable(5);
                zIsCommandAvailable3 = zVar.isCommandAvailable(7);
                zIsCommandAvailable4 = zVar.isCommandAvailable(11);
                zIsCommandAvailable5 = zVar.isCommandAvailable(12);
                zIsCommandAvailable2 = zVar.isCommandAvailable(9);
            } else {
                zIsCommandAvailable = false;
                zIsCommandAvailable2 = false;
                zIsCommandAvailable3 = false;
                zIsCommandAvailable4 = false;
                zIsCommandAvailable5 = false;
            }
            if (zIsCommandAvailable4) {
                H0();
            }
            if (zIsCommandAvailable5) {
                y0();
            }
            x0(zIsCommandAvailable3, this.t);
            x0(zIsCommandAvailable4, this.x);
            x0(zIsCommandAvailable5, this.w);
            x0(zIsCommandAvailable2, this.u);
            e0 e0Var = this.L;
            if (e0Var != null) {
                e0Var.setEnabled(zIsCommandAvailable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0() {
        if (n0() && this.G0 && this.v != null) {
            boolean zR1 = q0.r1(this.D0, this.I0);
            Drawable drawable = zR1 ? this.S : this.T;
            int i2 = zR1 ? t8.u.exo_controls_play_description : t8.u.exo_controls_pause_description;
            this.v.setImageDrawable(drawable);
            this.v.setContentDescription(this.b.getString(i2));
            x0(q0.q1(this.D0), this.v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        e6.z zVar = this.D0;
        if (zVar == null) {
            return;
        }
        this.n.f0(zVar.getPlaybackParameters().a);
        this.m.e0(0, this.n.c0());
        I0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0() {
        long contentPosition;
        long contentBufferedPosition;
        if (n0() && this.G0) {
            e6.z zVar = this.D0;
            if (zVar == null || !zVar.isCommandAvailable(16)) {
                contentPosition = 0;
                contentBufferedPosition = 0;
            } else {
                contentPosition = this.T0 + zVar.getContentPosition();
                contentBufferedPosition = this.T0 + zVar.getContentBufferedPosition();
            }
            TextView textView = this.K;
            if (textView != null && !this.K0) {
                textView.setText(q0.r0(this.M, this.N, contentPosition));
            }
            e0 e0Var = this.L;
            if (e0Var != null) {
                e0Var.setPosition(contentPosition);
                e0 e0Var2 = this.L;
                if (m0(zVar)) {
                    contentBufferedPosition = contentPosition;
                }
                e0Var2.setBufferedPosition(contentBufferedPosition);
            }
            removeCallbacks(this.R);
            int playbackState = zVar == null ? 1 : zVar.getPlaybackState();
            if (zVar == null || !zVar.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.R, 1000L);
                return;
            }
            e0 e0Var3 = this.L;
            long jMin = Math.min(e0Var3 != null ? e0Var3.getPreferredUpdateDelay() : 1000L, 1000 - (contentPosition % 1000));
            float f2 = zVar.getPlaybackParameters().a;
            postDelayed(this.R, q0.p(f2 > 0.0f ? (long) (jMin / f2) : 1000L, this.N0, 1000L));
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
            e6.z zVar = this.D0;
            if (zVar == null || !zVar.isCommandAvailable(15)) {
                x0(false, this.A);
                this.A.setImageDrawable(this.V);
                this.A.setContentDescription(this.m0);
                return;
            }
            x0(true, this.A);
            int repeatMode = zVar.getRepeatMode();
            if (repeatMode == 0) {
                this.A.setImageDrawable(this.V);
                this.A.setContentDescription(this.m0);
            } else if (repeatMode == 1) {
                this.A.setImageDrawable(this.W);
                this.A.setContentDescription(this.n0);
            } else {
                if (repeatMode != 2) {
                    return;
                }
                this.A.setImageDrawable(this.h0);
                this.A.setContentDescription(this.o0);
            }
        }
    }

    private void H0() {
        e6.z zVar = this.D0;
        int seekBackIncrement = (int) ((zVar != null ? zVar.getSeekBackIncrement() : 5000L) / 1000);
        TextView textView = this.z;
        if (textView != null) {
            textView.setText(String.valueOf(seekBackIncrement));
        }
        View view = this.x;
        if (view != null) {
            view.setContentDescription(this.b.getQuantityString(t8.t.exo_controls_rewind_by_amount_description, seekBackIncrement, Integer.valueOf(seekBackIncrement)));
        }
    }

    private void I0() {
        x0(this.m.b0(), this.G);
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
            e6.z zVar = this.D0;
            if (!this.a.B(imageView)) {
                x0(false, this.B);
                return;
            }
            if (zVar == null || !zVar.isCommandAvailable(14)) {
                x0(false, this.B);
                this.B.setImageDrawable(this.q0);
                this.B.setContentDescription(this.u0);
            } else {
                x0(true, this.B);
                this.B.setImageDrawable(zVar.getShuffleModeEnabled() ? this.p0 : this.q0);
                this.B.setContentDescription(zVar.getShuffleModeEnabled() ? this.t0 : this.u0);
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
        e6.d0.c cVar;
        long j2;
        e6.z zVar = this.D0;
        if (zVar == null) {
            return;
        }
        boolean z = true;
        this.J0 = this.H0 && Z(zVar, this.Q);
        long j3 = 0;
        this.T0 = 0L;
        e6.d0 currentTimeline = zVar.isCommandAvailable(17) ? zVar.getCurrentTimeline() : e6.d0.a;
        long j4 = -9223372036854775807L;
        if (!currentTimeline.q()) {
            int currentMediaItemIndex = zVar.getCurrentMediaItemIndex();
            boolean z2 = this.J0;
            int i3 = z2 ? 0 : currentMediaItemIndex;
            int iP = z2 ? currentTimeline.p() - 1 : currentMediaItemIndex;
            i2 = 0;
            long j5 = 0;
            while (i3 <= iP) {
                if (i3 == currentMediaItemIndex) {
                    this.T0 = q0.A1(j5);
                }
                currentTimeline.n(i3, this.Q);
                e6.d0.c cVar2 = this.Q;
                boolean z3 = z;
                long j10 = j3;
                if (cVar2.m == j4) {
                    com.google.common.base.s.y(this.J0 ^ z3);
                    break;
                }
                int i4 = cVar2.n;
                while (true) {
                    cVar = this.Q;
                    if (i4 <= cVar.o) {
                        currentTimeline.f(i4, this.O);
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
                                this.P0[i2] = q0.A1(j5 + jO);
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
        } else if (zVar.isCommandAvailable(16)) {
            long contentDuration = zVar.getContentDuration();
            if (contentDuration != -9223372036854775807L) {
                jU0 = q0.U0(contentDuration);
                i2 = 0;
            } else {
                i2 = 0;
                jU0 = 0;
            }
        } else {
            i2 = 0;
            jU0 = 0;
        }
        long jA1 = q0.A1(jU0);
        TextView textView = this.J;
        if (textView != null) {
            textView.setText(q0.r0(this.M, this.N, jA1));
        }
        e0 e0Var = this.L;
        if (e0Var != null) {
            e0Var.setDuration(jA1);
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

    private static boolean Z(e6.z zVar, e6.d0.c cVar) {
        e6.d0 currentTimeline;
        int iP;
        if (!zVar.isCommandAvailable(17) || (iP = (currentTimeline = zVar.getCurrentTimeline()).p()) <= 1 || iP > 100) {
            return false;
        }
        for (int i2 = 0; i2 < iP; i2++) {
            if (currentTimeline.n(i2, cVar).m == -9223372036854775807L) {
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

    private y0<k> c0(h0 h0Var, int i2) {
        y0.a aVar = new y0.a();
        y0<h0.a> y0VarA = h0Var.a();
        for (int i3 = 0; i3 < y0VarA.size(); i3++) {
            h0.a aVar2 = (h0.a) y0VarA.get(i3);
            if (aVar2.c() == i2) {
                for (int i4 = 0; i4 < aVar2.a; i4++) {
                    if (aVar2.h(i4)) {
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
        return typedArray.getInt(t8.w.PlayerControlView_repeat_toggle_modes, i2);
    }

    private void g0() {
        this.o.clear();
        this.p.clear();
        e6.z zVar = this.D0;
        if (zVar != null && zVar.isCommandAvailable(30) && this.D0.isCommandAvailable(29)) {
            h0 h0VarD = this.D0.d();
            this.p.i0(c0(h0VarD, 1));
            if (this.a.B(this.D)) {
                this.o.h0(c0(h0VarD, 3));
            } else {
                this.o.h0(y0.x());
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
    public boolean i0(e6.z zVar) {
        Class<?> cls;
        return (zVar == null || (cls = this.h) == null || !cls.isAssignableFrom(zVar.getClass())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j0(e6.z zVar) {
        Class<?> cls;
        return (zVar == null || (cls = this.e) == null || !cls.isAssignableFrom(zVar.getClass())) ? false : true;
    }

    @SuppressLint({"InlinedApi"})
    private static boolean l0(int i2) {
        return i2 == 90 || i2 == 89 || i2 == 85 || i2 == 79 || i2 == 126 || i2 == 127 || i2 == 87 || i2 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m0(e6.z zVar) {
        try {
            if (j0(zVar) && ((Boolean) com.google.common.base.s.s(((Method) com.google.common.base.s.s(this.g)).invoke(zVar, null))).booleanValue()) {
                return true;
            }
            return i0(zVar) && ((Boolean) com.google.common.base.s.s(((Method) com.google.common.base.s.s(this.j)).invoke(zVar, null))).booleanValue();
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
            b0(this.n, (View) com.google.common.base.s.s(this.G));
        } else if (i2 == 1) {
            b0(this.p, (View) com.google.common.base.s.s(this.G));
        } else {
            this.r.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f2) {
        e6.z zVar = this.D0;
        if (zVar == null || !zVar.isCommandAvailable(13)) {
            return;
        }
        e6.z zVar2 = this.D0;
        zVar2.b(zVar2.getPlaybackParameters().b(f2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(e6.z zVar, long j2) {
        if (this.J0) {
            if (zVar.isCommandAvailable(17) && zVar.isCommandAvailable(10)) {
                e6.d0 currentTimeline = zVar.getCurrentTimeline();
                int iP = currentTimeline.p();
                int i2 = 0;
                while (true) {
                    long jD = currentTimeline.n(i2, this.Q).d();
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
                zVar.seekTo(i2, j2);
            }
        } else if (zVar.isCommandAvailable(5)) {
            zVar.seekTo(j2);
        }
        F0();
    }

    private void x0(boolean z, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.r0 : this.s0);
    }

    private void y0() {
        e6.z zVar = this.D0;
        int seekForwardIncrement = (int) ((zVar != null ? zVar.getSeekForwardIncrement() : 15000L) / 1000);
        TextView textView = this.y;
        if (textView != null) {
            textView.setText(String.valueOf(seekForwardIncrement));
        }
        View view = this.w;
        if (view != null) {
            view.setContentDescription(this.b.getQuantityString(t8.t.exo_controls_fastforward_by_amount_description, seekForwardIncrement, Integer.valueOf(seekForwardIncrement)));
        }
    }

    private void z0(ImageView imageView, boolean z) {
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageDrawable(this.z0);
            imageView.setContentDescription(this.B0);
        } else {
            imageView.setImageDrawable(this.A0);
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
            dVar.i(z);
        }
    }

    @Deprecated
    public void Y(m mVar) {
        com.google.common.base.s.s(mVar);
        this.k.add(mVar);
    }

    public boolean a0(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        e6.z zVar = this.D0;
        if (zVar == null || !l0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (zVar.getPlaybackState() == 4 || !zVar.isCommandAvailable(12)) {
                return true;
            }
            zVar.seekForward();
            return true;
        }
        if (keyCode == 89 && zVar.isCommandAvailable(11)) {
            zVar.seekBack();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            q0.A0(zVar, this.I0);
            return true;
        }
        if (keyCode == 87) {
            if (!zVar.isCommandAvailable(9)) {
                return true;
            }
            zVar.seekToNext();
            return true;
        }
        if (keyCode == 88) {
            if (!zVar.isCommandAvailable(7)) {
                return true;
            }
            zVar.seekToPrevious();
            return true;
        }
        if (keyCode == 126) {
            q0.z0(zVar);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        q0.y0(zVar);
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

    public e6.z getPlayer() {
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
            it.next().k(getVisibility());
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
        removeCallbacks(this.R);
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
        View viewFindViewById = findViewById(t8.q.exo_media_route_button_placeholder);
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
        com.google.common.util.concurrent.p<View> pVarA = n0Var.a(viewGroup);
        a aVar = new a(viewFindViewById, viewGroup);
        Handler handler = this.c;
        Objects.requireNonNull(handler);
        com.google.common.util.concurrent.i.a(pVarA, aVar, new n6.g0(handler));
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(d dVar) {
        this.E0 = dVar;
        A0(this.E, dVar != null);
        A0(this.F, dVar != null);
    }

    public void setPlayer(e6.z zVar) {
        com.google.common.base.s.y(Looper.myLooper() == Looper.getMainLooper());
        com.google.common.base.s.d(zVar == null || zVar.getApplicationLooper() == Looper.getMainLooper());
        e6.z zVar2 = this.D0;
        if (zVar2 == zVar) {
            return;
        }
        if (zVar2 != null) {
            zVar2.f(this.d);
        }
        this.D0 = zVar;
        if (zVar != null) {
            zVar.i(this.d);
        }
        w0();
    }

    public void setProgressUpdateListener(f fVar) {
    }

    public void setRepeatToggleModes(int i2) {
        this.O0 = i2;
        e6.z zVar = this.D0;
        if (zVar != null && zVar.isCommandAvailable(15)) {
            int repeatMode = this.D0.getRepeatMode();
            if (i2 == 0 && repeatMode != 0) {
                this.D0.setRepeatMode(0);
            } else if (i2 == 1 && repeatMode == 2) {
                this.D0.setRepeatMode(1);
            } else if (i2 == 2 && repeatMode == 1) {
                this.D0.setRepeatMode(2);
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
        this.N0 = q0.o(i2, 16, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT);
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
