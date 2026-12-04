package p067w9;

import Ka.l;
import Ta.j;
import Ta.m;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.Z;
import n0.W;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.L3;

/* JADX INFO: compiled from: TutorialView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J#\u0010\u001d\u001a\u00020\n2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\n0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R.\u0010-\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\n0\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u001eR(\u00105\u001a\b\u0012\u0004\u0012\u00020\n0.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010:\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00068\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b7\u00108\"\u0004\b9\u0010\u0014R\u0014\u0010>\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lw9/n;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onDetachedFromWindow", "()V", "Z", "Y", "c0", "T", "b0", "position", "setViewPagerPosition", "(I)V", "", "positionOffset", "e0", "(IF)V", "S", "Lkotlin/Function1;", "Lw9/g;", "block", "R", "(LKa/l;)V", "Lx7/L3;", "y", "Lx7/L3;", "binding", "Lw9/f;", "z", "Lw9/f;", "tutorialPagerAdapter", "", "A", "LKa/l;", "getOnFinishListener", "()LKa/l;", "setOnFinishListener", "onFinishListener", "Lkotlin/Function0;", "B", "LKa/a;", "getOnClickLogin", "()LKa/a;", "setOnClickLogin", "(LKa/a;)V", "onClickLogin", "value", "C", "I", "setCurrentPosition", "currentPosition", "Landroidx/viewpager/widget/ViewPager;", "getTutorialViewPager", "()Landroidx/viewpager/widget/ViewPager;", "tutorialViewPager", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class n extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private l<? super Boolean, G> onFinishListener;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Ka.a<G> onClickLogin;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int currentPosition;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final L3 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final p067w9.f tutorialPagerAdapter;

    /* JADX INFO: compiled from: TutorialView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class a implements l<p067w9.g, G> {
        public static final a a = new a();

        a() {
        }

        public final void a(p067w9.g it) {
            C1346t.f(it, "it");
            it.M();
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(p067w9.g gVar) {
            a(gVar);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: TutorialView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class b implements l<p067w9.g, G> {
        public static final b a = new b();

        b() {
        }

        public final void a(p067w9.g it) {
            C1346t.f(it, "it");
            it.M();
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(p067w9.g gVar) {
            a(gVar);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements l<Object, Boolean> {
        public static final c a = new c();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof p067w9.g);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ n b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ e b;

            public a(View view, e eVar) {
                this.a = view;
                this.b = eVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public e(View view, n nVar) {
            this.a = view;
            this.b = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.R(a.a);
            this.b.getOnFinishListener().invoke(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ n b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public f(View view, n nVar) {
            this.a = view;
            this.b = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.getOnClickLogin().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ n b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ g b;

            public a(View view, g gVar) {
                this.a = view;
                this.b = gVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public g(View view, n nVar) {
            this.a = view;
            this.b = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.R(b.a);
            this.b.getOnFinishListener().invoke(Boolean.FALSE);
        }
    }

    public /* synthetic */ n(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(l<? super p067w9.g, G> block) {
        j jVarY = m.y(W.a(getTutorialViewPager()), c.a);
        C1346t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator it = jVarY.iterator();
        while (it.hasNext()) {
            block.invoke((p067w9.g) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void S(int position, float positionOffset) {
        double d2 = positionOffset;
        if (d2 >= 0.5d) {
            position++;
        }
        p067w9.e eVar = this.tutorialPagerAdapter.getTutorialPages()[position];
        TextView textView = this.binding.C;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        textView.setText(eVar.g(context));
        TextView textView2 = this.binding.B;
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        textView2.setText(eVar.b(context2));
        float fAbs = (float) (Math.abs(d2 - 0.5d) * ((double) 2));
        this.binding.C.setAlpha(fAbs);
        this.binding.B.setAlpha(fAbs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U(p067w9.g it) {
        C1346t.f(it, "it");
        it.G();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W(p067w9.g it) {
        C1346t.f(it, "it");
        it.M();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(boolean z) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(int i, p067w9.g it) {
        C1346t.f(it, "it");
        if (Math.abs(it.getPagePosition() - i) < 2) {
            it.J();
            it.I();
            if (it.getPagePosition() == i) {
                it.K();
            } else {
                it.G();
            }
        } else {
            it.L();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(p067w9.g it) {
        C1346t.f(it, "it");
        it.M();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0(int position, float positionOffset) {
        int iH = C1314j.H(this.tutorialPagerAdapter.getTutorialPages());
        if (position == iH - 1) {
            Button buttonLogin = this.binding.w;
            C1346t.e(buttonLogin, "buttonLogin");
            buttonLogin.setVisibility(0);
            this.binding.w.setClickable(false);
            TextView buttonLoginLater = this.binding.x;
            C1346t.e(buttonLoginLater, "buttonLoginLater");
            buttonLoginLater.setVisibility(0);
            this.binding.x.setClickable(false);
            this.binding.y.setClickable(true);
            this.binding.w.setAlpha(positionOffset);
            this.binding.x.setAlpha(positionOffset);
            float f2 = 1.0f - positionOffset;
            this.binding.A.setAlpha(f2);
            this.binding.y.setAlpha(f2);
            return;
        }
        if (position != iH) {
            Button buttonLogin2 = this.binding.w;
            C1346t.e(buttonLogin2, "buttonLogin");
            buttonLogin2.setVisibility(8);
            TextView buttonLoginLater2 = this.binding.x;
            C1346t.e(buttonLoginLater2, "buttonLoginLater");
            buttonLoginLater2.setVisibility(8);
            return;
        }
        this.binding.w.setClickable(true);
        this.binding.x.setClickable(true);
        this.binding.y.setClickable(false);
        this.binding.w.setAlpha(1.0f);
        this.binding.x.setAlpha(1.0f);
        this.binding.A.setAlpha(0.0f);
        this.binding.y.setAlpha(0.0f);
    }

    private final ViewPager getTutorialViewPager() {
        ViewPager pagerTutorial = this.binding.D;
        C1346t.e(pagerTutorial, "pagerTutorial");
        return pagerTutorial;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrentPosition(int i) {
        if (this.currentPosition != i) {
            setViewPagerPosition(i);
        }
        this.currentPosition = i;
    }

    private final void setViewPagerPosition(final int position) {
        R(new l() { // from class: w9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return n.a0(position, (g) obj);
            }
        });
    }

    public final void T() {
        R(new l() { // from class: w9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return n.U((g) obj);
            }
        });
        getTutorialViewPager().setVisibility(4);
    }

    public final void Y() {
        p067w9.g primaryView = this.tutorialPagerAdapter.getPrimaryView();
        if (primaryView != null) {
            primaryView.G();
        }
    }

    public final void Z() {
        p067w9.g primaryView = this.tutorialPagerAdapter.getPrimaryView();
        if (primaryView != null) {
            primaryView.K();
        }
    }

    public final void b0() {
        getTutorialViewPager().setVisibility(0);
    }

    public final void c0() {
        R(new l() { // from class: w9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return n.d0((g) obj);
            }
        });
    }

    public final Ka.a<G> getOnClickLogin() {
        return this.onClickLogin;
    }

    public final l<Boolean, G> getOnFinishListener() {
        return this.onFinishListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        R(new l() { // from class: w9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return n.W((g) obj);
            }
        });
    }

    public final void setOnClickLogin(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickLogin = aVar;
    }

    public final void setOnFinishListener(l<? super Boolean, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onFinishListener = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        p067w9.f fVar = new p067w9.f(context);
        this.tutorialPagerAdapter = fVar;
        this.onFinishListener = new l() { // from class: w9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return n.X(((Boolean) obj).booleanValue());
            }
        };
        this.onClickLogin = new Ka.a() { // from class: w9.k
            @Override // Ka.a
            public final Object invoke() {
                return n.V();
            }
        };
        this.currentPosition = -1;
        L3 l3E = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_tutorial, this, true);
        this.binding = l3E;
        setBackgroundColor(androidx.core.content.a.c(context, R.color.tutorial_background));
        l3E.D.setOffscreenPageLimit(fVar.getTutorialPages().length - 1);
        l3E.D.setAdapter(fVar);
        l3E.A.c(fVar.d(), R.drawable.indicator_circle);
        l3E.D.c(l3E.A.getPositionSyncListener());
        ViewPager pagerTutorial = l3E.D;
        C1346t.e(pagerTutorial, "pagerTutorial");
        pagerTutorial.c(new d(context));
        TextView buttonSkip = l3E.y;
        C1346t.e(buttonSkip, "buttonSkip");
        buttonSkip.setOnClickListener(new e(buttonSkip, this));
        Button buttonLogin = l3E.w;
        C1346t.e(buttonLogin, "buttonLogin");
        buttonLogin.setOnClickListener(new f(buttonLogin, this));
        TextView buttonLoginLater = l3E.x;
        C1346t.e(buttonLoginLater, "buttonLoginLater");
        buttonLoginLater.setOnClickListener(new g(buttonLoginLater, this));
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"w9/n$d", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements ViewPager.j {
        final /* synthetic */ Context b;

        public d(Context context) {
            this.b = context;
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
            if (position != n.this.currentPosition) {
                w7.d.a.s(this.b, position);
            }
            n.this.setCurrentPosition(position);
            n.this.e0(position, positionOffset);
            n.this.S(position, positionOffset);
        }

        public void e(int state) {
        }

        public void f(int position) {
        }
    }
}
