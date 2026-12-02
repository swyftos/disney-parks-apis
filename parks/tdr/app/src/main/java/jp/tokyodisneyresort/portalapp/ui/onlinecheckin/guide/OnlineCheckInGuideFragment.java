package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.guide;

import I9.OnlineCheckInGuideFragmentArgs;
import K9.SmartKeyFragmentArgs;
import O1.g;
import U7.C1960z0;
import U7.q1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.viewpager.widget.ViewPager;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.LocationType;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcLxIndicatorGroup;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.guide.OnlineCheckInGuideFragment;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p066w8.ActionCreate;
import p070x8.X2;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.B5;

/* JADX INFO: compiled from: OnlineCheckInGuideFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u0010?\u001a\u0004\u0018\u00010:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/guide/OnlineCheckInGuideFragment;", "Le7/b;", "<init>", "()V", "", "position", "", "positionOffset", "Lza/G;", "M", "(IF)V", "L", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/B5;", "b", "Lx7/B5;", "binding", "Lw8/d;", "c", "Lw8/d;", "B", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "F", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lx8/X2;", "e", "Lx8/X2;", "D", "()Lx8/X2;", "setSharedActionCreator", "(Lx8/X2;)V", "sharedActionCreator", "LI9/e;", "f", "LO1/g;", "A", "()LI9/e;", "args", "Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "g", "Lza/k;", "C", "()Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "locationType", "LI9/g;", "h", "LI9/g;", "onlineCheckInGuidePagerAdapter", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInGuideFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private B5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public X2 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final g args = new g(O.b(OnlineCheckInGuideFragmentArgs.class), new e(this));

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final k locationType = l.a(new Ka.a() { // from class: I9.a
        @Override // Ka.a
        public final Object invoke() {
            return OnlineCheckInGuideFragment.G(this.a);
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private I9.g onlineCheckInGuidePagerAdapter;

    /* JADX INFO: compiled from: OnlineCheckInGuideFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LocationType.values().length];
            try {
                iArr[LocationType.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationType.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ OnlineCheckInGuideFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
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

        public b(View view, OnlineCheckInGuideFragment onlineCheckInGuideFragment) {
            this.a = view;
            this.b = onlineCheckInGuideFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.L();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnlineCheckInGuideFragment.this.L();
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class e extends AbstractC1348v implements Ka.a<Bundle> {
        final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.a + " has null arguments");
        }
    }

    private final OnlineCheckInGuideFragmentArgs A() {
        return (OnlineCheckInGuideFragmentArgs) this.args.getValue();
    }

    private final LocationType C() {
        return (LocationType) this.locationType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocationType G(OnlineCheckInGuideFragment onlineCheckInGuideFragment) {
        LocationType locationType = onlineCheckInGuideFragment.A().getLocationType();
        if (locationType instanceof LocationType) {
            return locationType;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(OnlineCheckInGuideFragment onlineCheckInGuideFragment) {
        if (onlineCheckInGuideFragment.C() == null) {
            P1.d.a(onlineCheckInGuideFragment).R();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(OnlineCheckInGuideFragment onlineCheckInGuideFragment, List guides) {
        C1346t.f(guides, "guides");
        if (guides.isEmpty()) {
            onlineCheckInGuideFragment.L();
        } else {
            I9.g gVar = onlineCheckInGuideFragment.onlineCheckInGuidePagerAdapter;
            B5 b5 = null;
            if (gVar == null) {
                C1346t.w("onlineCheckInGuidePagerAdapter");
                gVar = null;
            }
            gVar.u(guides);
            B5 b6 = onlineCheckInGuideFragment.binding;
            if (b6 == null) {
                C1346t.w("binding");
                b6 = null;
            }
            OlcLxIndicatorGroup olcLxIndicatorGroup = b6.z;
            I9.g gVar2 = onlineCheckInGuideFragment.onlineCheckInGuidePagerAdapter;
            if (gVar2 == null) {
                C1346t.w("onlineCheckInGuidePagerAdapter");
                gVar2 = null;
            }
            olcLxIndicatorGroup.c(gVar2.d(), R.drawable.indicator_circle);
            B5 b7 = onlineCheckInGuideFragment.binding;
            if (b7 == null) {
                C1346t.w("binding");
                b7 = null;
            }
            ViewPager viewPager = b7.A;
            B5 b8 = onlineCheckInGuideFragment.binding;
            if (b8 == null) {
                C1346t.w("binding");
                b8 = null;
            }
            viewPager.c(b8.z.getPositionSyncListener());
            B5 b10 = onlineCheckInGuideFragment.binding;
            if (b10 == null) {
                C1346t.w("binding");
                b10 = null;
            }
            Button buttonOk = b10.w;
            C1346t.e(buttonOk, "buttonOk");
            buttonOk.setVisibility(0);
            I9.g gVar3 = onlineCheckInGuideFragment.onlineCheckInGuidePagerAdapter;
            if (gVar3 == null) {
                C1346t.w("onlineCheckInGuidePagerAdapter");
                gVar3 = null;
            }
            if (gVar3.t().size() > 1) {
                B5 b11 = onlineCheckInGuideFragment.binding;
                if (b11 == null) {
                    C1346t.w("binding");
                    b11 = null;
                }
                b11.w.setClickable(false);
                B5 b12 = onlineCheckInGuideFragment.binding;
                if (b12 == null) {
                    C1346t.w("binding");
                    b12 = null;
                }
                b12.w.setAlpha(0.0f);
                B5 b13 = onlineCheckInGuideFragment.binding;
                if (b13 == null) {
                    C1346t.w("binding");
                } else {
                    b5 = b13;
                }
                ViewPager pagerDescription = b5.A;
                C1346t.e(pagerDescription, "pagerDescription");
                pagerDescription.c(onlineCheckInGuideFragment.new d());
            } else {
                B5 b14 = onlineCheckInGuideFragment.binding;
                if (b14 == null) {
                    C1346t.w("binding");
                    b14 = null;
                }
                b14.w.setClickable(true);
                B5 b15 = onlineCheckInGuideFragment.binding;
                if (b15 == null) {
                    C1346t.w("binding");
                } else {
                    b5 = b15;
                }
                b5.w.setAlpha(1.0f);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(OnlineCheckInGuideFragment onlineCheckInGuideFragment, OnlineCheckinGuide guide) {
        C1346t.f(guide, "guide");
        I9.g gVar = onlineCheckInGuideFragment.onlineCheckInGuidePagerAdapter;
        B5 b5 = null;
        if (gVar == null) {
            C1346t.w("onlineCheckInGuidePagerAdapter");
            gVar = null;
        }
        gVar.u(C1321q.e(guide));
        B5 b6 = onlineCheckInGuideFragment.binding;
        if (b6 == null) {
            C1346t.w("binding");
        } else {
            b5 = b6;
        }
        Button buttonOk = b5.w;
        C1346t.e(buttonOk, "buttonOk");
        buttonOk.setVisibility(8);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L() {
        if (C() == LocationType.b) {
            P1.d.a(this).M(R.id.action_onlineCheckInGuideFragment_to_smartKeyFragment, new SmartKeyFragmentArgs(A().getId(), A().getSelectDate(), true).d());
        } else {
            P1.d.a(this).R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(int position, float positionOffset) {
        I9.g gVar = this.onlineCheckInGuidePagerAdapter;
        B5 b5 = null;
        if (gVar == null) {
            C1346t.w("onlineCheckInGuidePagerAdapter");
            gVar = null;
        }
        if (position == C1321q.m(gVar.t())) {
            B5 b6 = this.binding;
            if (b6 == null) {
                C1346t.w("binding");
                b6 = null;
            }
            b6.w.setClickable(true);
            B5 b7 = this.binding;
            if (b7 == null) {
                C1346t.w("binding");
                b7 = null;
            }
            b7.w.setAlpha(1.0f);
            B5 b8 = this.binding;
            if (b8 == null) {
                C1346t.w("binding");
            } else {
                b5 = b8;
            }
            b5.z.setAlpha(0.0f);
            return;
        }
        I9.g gVar2 = this.onlineCheckInGuidePagerAdapter;
        if (gVar2 == null) {
            C1346t.w("onlineCheckInGuidePagerAdapter");
            gVar2 = null;
        }
        if (position != C1321q.m(gVar2.t()) - 1) {
            B5 b10 = this.binding;
            if (b10 == null) {
                C1346t.w("binding");
                b10 = null;
            }
            b10.w.setAlpha(0.0f);
            B5 b11 = this.binding;
            if (b11 == null) {
                C1346t.w("binding");
            } else {
                b5 = b11;
            }
            b5.z.setAlpha(1.0f);
            return;
        }
        B5 b12 = this.binding;
        if (b12 == null) {
            C1346t.w("binding");
            b12 = null;
        }
        b12.w.setClickable(false);
        B5 b13 = this.binding;
        if (b13 == null) {
            C1346t.w("binding");
            b13 = null;
        }
        b13.w.setAlpha(positionOffset);
        B5 b14 = this.binding;
        if (b14 == null) {
            C1346t.w("binding");
        } else {
            b5 = b14;
        }
        b5.z.setAlpha(1.0f - positionOffset);
    }

    public final p066w8.d B() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final X2 D() {
        X2 x2 = this.sharedActionCreator;
        if (x2 != null) {
            return x2;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore F() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = B5.D(inflater, container, false);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        View viewO = viewDataBindingD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        U7.G.a(this, new Ka.a() { // from class: I9.b
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInGuideFragment.H(this.a);
            }
        });
        B5 b5 = this.binding;
        B5 b6 = null;
        if (b5 == null) {
            C1346t.w("binding");
            b5 = null;
        }
        Toolbar toolbar = b5.B;
        C1346t.c(toolbar);
        toolbar.setVisibility(C() == null ? 0 : 8);
        toolbar.setNavigationOnClickListener(new c());
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        this.onlineCheckInGuidePagerAdapter = new I9.g(contextRequireContext);
        B5 b7 = this.binding;
        if (b7 == null) {
            C1346t.w("binding");
            b7 = null;
        }
        ViewPager viewPager = b7.A;
        I9.g gVar = this.onlineCheckInGuidePagerAdapter;
        if (gVar == null) {
            C1346t.w("onlineCheckInGuidePagerAdapter");
            gVar = null;
        }
        viewPager.setAdapter(gVar);
        B5 b8 = this.binding;
        if (b8 == null) {
            C1346t.w("binding");
        } else {
            b6 = b8;
        }
        Button buttonOk = b6.w;
        C1346t.e(buttonOk, "buttonOk");
        buttonOk.setOnClickListener(new b(buttonOk, this));
        LiveData<List<OnlineCheckinGuide>> liveDataU = F().U();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataU, viewLifecycleOwner, new Ka.l() { // from class: I9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInGuideFragment.J(this.a, (List) obj);
            }
        });
        LiveData<OnlineCheckinGuide> liveDataT = F().T();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataT, viewLifecycleOwner2, new Ka.l() { // from class: I9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInGuideFragment.K(this.a, (OnlineCheckinGuide) obj);
            }
        });
        LocationType locationTypeC = C();
        int i = locationTypeC == null ? -1 : a.a[locationTypeC.ordinal()];
        if (i == 1 || i == 2) {
            p066w8.d.c(B(), new ActionCreate[]{D().i(A().getId(), C())}, null, null, 6, null);
        } else {
            p066w8.d.c(B(), new ActionCreate[]{D().h(A().getGuideId())}, null, null, 6, null);
        }
        w7.d dVar = w7.d.a;
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        dVar.k(contextRequireContext2, w7.b.s2);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/guide/OnlineCheckInGuideFragment$d", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements ViewPager.j {
        public d() {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
            OnlineCheckInGuideFragment.this.M(position, positionOffset);
        }

        public void e(int state) {
        }

        public void f(int position) {
        }
    }
}
