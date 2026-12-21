package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.guide;

import H9.OnlineCheckInGuideFragmentArgs;
import J9.SmartKeyFragmentArgs;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.viewpager.widget.ViewPager;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.domain.data.LocationType;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcLxIndicatorGroup;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.guide.OnlineCheckInGuideFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import kotlin.g;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p256t7.AbstractC5124z5;
import p283v8.ActionCreate;
import p296w8.C5617x3;
import p311xa.A0;
import p311xa.H;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: OnlineCheckInGuideFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u0010?\u001a\u0004\u0018\u00010:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/guide/OnlineCheckInGuideFragment;", "La7/b;", "<init>", "()V", "", "position", "", "positionOffset", "Lza/G;", "K", "(IF)V", "J", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/z5;", "b", "Lt7/z5;", "binding", "Lv8/d;", "c", "Lv8/d;", "A", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "E", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lw8/x3;", "e", "Lw8/x3;", "D", "()Lw8/x3;", "setSharedActionCreator", "(Lw8/x3;)V", "sharedActionCreator", "LH9/e;", "f", "LN1/g;", "z", "()LH9/e;", "args", "Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "g", "Lza/k;", "C", "()Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "locationType", "LH9/g;", "h", "LH9/g;", "onlineCheckInGuidePagerAdapter", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInGuideFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC5124z5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5617x3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final g args = new g(O.b(OnlineCheckInGuideFragmentArgs.class), new e(this));

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final k locationType = l.a(new Ka.a() { // from class: H9.a
        @Override // Ka.a
        public final Object invoke() {
            return OnlineCheckInGuideFragment.F(this.f2600a);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private H9.g onlineCheckInGuidePagerAdapter;

    /* JADX INFO: compiled from: OnlineCheckInGuideFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45586a;

        static {
            int[] iArr = new int[LocationType.values().length];
            try {
                iArr[LocationType.TOUCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationType.UNLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45586a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnlineCheckInGuideFragment f45588b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45589a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f45590b;

            public a(View view, b bVar) {
                this.f45589a = view;
                this.f45590b = bVar;
            }

            public final void a(Long l10) {
                this.f45589a.setOnClickListener(this.f45590b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, OnlineCheckInGuideFragment onlineCheckInGuideFragment) {
            this.f45587a = view;
            this.f45588b = onlineCheckInGuideFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45587a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45587a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45587a, this)));
            this.f45588b.J();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnlineCheckInGuideFragment.this.J();
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {2, 1, 0})
    public static final class e extends AbstractC4450v implements Ka.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f45593a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment) {
            super(0);
            this.f45593a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f45593a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f45593a + " has null arguments");
        }
    }

    private final LocationType C() {
        return (LocationType) this.locationType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocationType F(OnlineCheckInGuideFragment onlineCheckInGuideFragment) {
        Serializable locationType = onlineCheckInGuideFragment.z().getLocationType();
        if (locationType instanceof LocationType) {
            return (LocationType) locationType;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(OnlineCheckInGuideFragment onlineCheckInGuideFragment) {
        if (onlineCheckInGuideFragment.C() == null) {
            O1.d.a(onlineCheckInGuideFragment).R();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(OnlineCheckInGuideFragment onlineCheckInGuideFragment, List guides) {
        C4448t.f(guides, "guides");
        if (guides.isEmpty()) {
            onlineCheckInGuideFragment.J();
        } else {
            H9.g gVar = onlineCheckInGuideFragment.onlineCheckInGuidePagerAdapter;
            AbstractC5124z5 abstractC5124z5 = null;
            if (gVar == null) {
                C4448t.w("onlineCheckInGuidePagerAdapter");
                gVar = null;
            }
            gVar.u(guides);
            AbstractC5124z5 abstractC5124z6 = onlineCheckInGuideFragment.binding;
            if (abstractC5124z6 == null) {
                C4448t.w("binding");
                abstractC5124z6 = null;
            }
            OlcLxIndicatorGroup olcLxIndicatorGroup = abstractC5124z6.f54432z;
            H9.g gVar2 = onlineCheckInGuideFragment.onlineCheckInGuidePagerAdapter;
            if (gVar2 == null) {
                C4448t.w("onlineCheckInGuidePagerAdapter");
                gVar2 = null;
            }
            olcLxIndicatorGroup.c(gVar2.d(), R$drawable.indicator_circle);
            AbstractC5124z5 abstractC5124z7 = onlineCheckInGuideFragment.binding;
            if (abstractC5124z7 == null) {
                C4448t.w("binding");
                abstractC5124z7 = null;
            }
            ViewPager viewPager = abstractC5124z7.f54427A;
            AbstractC5124z5 abstractC5124z8 = onlineCheckInGuideFragment.binding;
            if (abstractC5124z8 == null) {
                C4448t.w("binding");
                abstractC5124z8 = null;
            }
            viewPager.c(abstractC5124z8.f54432z.getPositionSyncListener());
            AbstractC5124z5 abstractC5124z9 = onlineCheckInGuideFragment.binding;
            if (abstractC5124z9 == null) {
                C4448t.w("binding");
                abstractC5124z9 = null;
            }
            Button buttonOk = abstractC5124z9.f54429w;
            C4448t.e(buttonOk, "buttonOk");
            buttonOk.setVisibility(0);
            H9.g gVar3 = onlineCheckInGuideFragment.onlineCheckInGuidePagerAdapter;
            if (gVar3 == null) {
                C4448t.w("onlineCheckInGuidePagerAdapter");
                gVar3 = null;
            }
            if (gVar3.t().size() > 1) {
                AbstractC5124z5 abstractC5124z10 = onlineCheckInGuideFragment.binding;
                if (abstractC5124z10 == null) {
                    C4448t.w("binding");
                    abstractC5124z10 = null;
                }
                abstractC5124z10.f54429w.setClickable(false);
                AbstractC5124z5 abstractC5124z11 = onlineCheckInGuideFragment.binding;
                if (abstractC5124z11 == null) {
                    C4448t.w("binding");
                    abstractC5124z11 = null;
                }
                abstractC5124z11.f54429w.setAlpha(0.0f);
                AbstractC5124z5 abstractC5124z12 = onlineCheckInGuideFragment.binding;
                if (abstractC5124z12 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5124z5 = abstractC5124z12;
                }
                ViewPager pagerDescription = abstractC5124z5.f54427A;
                C4448t.e(pagerDescription, "pagerDescription");
                pagerDescription.c(onlineCheckInGuideFragment.new d());
            } else {
                AbstractC5124z5 abstractC5124z13 = onlineCheckInGuideFragment.binding;
                if (abstractC5124z13 == null) {
                    C4448t.w("binding");
                    abstractC5124z13 = null;
                }
                abstractC5124z13.f54429w.setClickable(true);
                AbstractC5124z5 abstractC5124z14 = onlineCheckInGuideFragment.binding;
                if (abstractC5124z14 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5124z5 = abstractC5124z14;
                }
                abstractC5124z5.f54429w.setAlpha(1.0f);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(OnlineCheckInGuideFragment onlineCheckInGuideFragment, OnlineCheckinGuide guide) {
        C4448t.f(guide, "guide");
        H9.g gVar = onlineCheckInGuideFragment.onlineCheckInGuidePagerAdapter;
        AbstractC5124z5 abstractC5124z5 = null;
        if (gVar == null) {
            C4448t.w("onlineCheckInGuidePagerAdapter");
            gVar = null;
        }
        gVar.u(C4423q.e(guide));
        AbstractC5124z5 abstractC5124z6 = onlineCheckInGuideFragment.binding;
        if (abstractC5124z6 == null) {
            C4448t.w("binding");
        } else {
            abstractC5124z5 = abstractC5124z6;
        }
        Button buttonOk = abstractC5124z5.f54429w;
        C4448t.e(buttonOk, "buttonOk");
        buttonOk.setVisibility(8);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J() {
        if (C() == LocationType.TOUCH) {
            O1.d.a(this).M(R$id.action_onlineCheckInGuideFragment_to_smartKeyFragment, new SmartKeyFragmentArgs(z().getId(), z().getSelectDate(), true).d());
        } else {
            O1.d.a(this).R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(int position, float positionOffset) {
        H9.g gVar = this.onlineCheckInGuidePagerAdapter;
        AbstractC5124z5 abstractC5124z5 = null;
        if (gVar == null) {
            C4448t.w("onlineCheckInGuidePagerAdapter");
            gVar = null;
        }
        if (position == C4423q.m(gVar.t())) {
            AbstractC5124z5 abstractC5124z6 = this.binding;
            if (abstractC5124z6 == null) {
                C4448t.w("binding");
                abstractC5124z6 = null;
            }
            abstractC5124z6.f54429w.setClickable(true);
            AbstractC5124z5 abstractC5124z7 = this.binding;
            if (abstractC5124z7 == null) {
                C4448t.w("binding");
                abstractC5124z7 = null;
            }
            abstractC5124z7.f54429w.setAlpha(1.0f);
            AbstractC5124z5 abstractC5124z8 = this.binding;
            if (abstractC5124z8 == null) {
                C4448t.w("binding");
            } else {
                abstractC5124z5 = abstractC5124z8;
            }
            abstractC5124z5.f54432z.setAlpha(0.0f);
            return;
        }
        H9.g gVar2 = this.onlineCheckInGuidePagerAdapter;
        if (gVar2 == null) {
            C4448t.w("onlineCheckInGuidePagerAdapter");
            gVar2 = null;
        }
        if (position != C4423q.m(gVar2.t()) - 1) {
            AbstractC5124z5 abstractC5124z9 = this.binding;
            if (abstractC5124z9 == null) {
                C4448t.w("binding");
                abstractC5124z9 = null;
            }
            abstractC5124z9.f54429w.setAlpha(0.0f);
            AbstractC5124z5 abstractC5124z10 = this.binding;
            if (abstractC5124z10 == null) {
                C4448t.w("binding");
            } else {
                abstractC5124z5 = abstractC5124z10;
            }
            abstractC5124z5.f54432z.setAlpha(1.0f);
            return;
        }
        AbstractC5124z5 abstractC5124z11 = this.binding;
        if (abstractC5124z11 == null) {
            C4448t.w("binding");
            abstractC5124z11 = null;
        }
        abstractC5124z11.f54429w.setClickable(false);
        AbstractC5124z5 abstractC5124z12 = this.binding;
        if (abstractC5124z12 == null) {
            C4448t.w("binding");
            abstractC5124z12 = null;
        }
        abstractC5124z12.f54429w.setAlpha(positionOffset);
        AbstractC5124z5 abstractC5124z13 = this.binding;
        if (abstractC5124z13 == null) {
            C4448t.w("binding");
        } else {
            abstractC5124z5 = abstractC5124z13;
        }
        abstractC5124z5.f54432z.setAlpha(1.0f - positionOffset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final OnlineCheckInGuideFragmentArgs z() {
        return (OnlineCheckInGuideFragmentArgs) this.args.getValue();
    }

    public final p283v8.d A() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final C5617x3 D() {
        C5617x3 c5617x3 = this.sharedActionCreator;
        if (c5617x3 != null) {
            return c5617x3;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore E() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC5124z5 abstractC5124z5D = AbstractC5124z5.D(inflater, container, false);
        this.binding = abstractC5124z5D;
        if (abstractC5124z5D == null) {
            C4448t.w("binding");
            abstractC5124z5D = null;
        }
        View viewO = abstractC5124z5D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        H.a(this, new Ka.a() { // from class: H9.b
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInGuideFragment.G(this.f2601a);
            }
        });
        AbstractC5124z5 abstractC5124z5 = this.binding;
        AbstractC5124z5 abstractC5124z6 = null;
        if (abstractC5124z5 == null) {
            C4448t.w("binding");
            abstractC5124z5 = null;
        }
        OlcToolbar olcToolbar = abstractC5124z5.f54428B;
        C4448t.c(olcToolbar);
        olcToolbar.setVisibility(C() == null ? 0 : 8);
        olcToolbar.setNavigationOnClickListener(new c());
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        this.onlineCheckInGuidePagerAdapter = new H9.g(contextRequireContext);
        AbstractC5124z5 abstractC5124z7 = this.binding;
        if (abstractC5124z7 == null) {
            C4448t.w("binding");
            abstractC5124z7 = null;
        }
        ViewPager viewPager = abstractC5124z7.f54427A;
        H9.g gVar = this.onlineCheckInGuidePagerAdapter;
        if (gVar == null) {
            C4448t.w("onlineCheckInGuidePagerAdapter");
            gVar = null;
        }
        viewPager.setAdapter(gVar);
        AbstractC5124z5 abstractC5124z8 = this.binding;
        if (abstractC5124z8 == null) {
            C4448t.w("binding");
        } else {
            abstractC5124z6 = abstractC5124z8;
        }
        Button buttonOk = abstractC5124z6.f54429w;
        C4448t.e(buttonOk, "buttonOk");
        buttonOk.setOnClickListener(new b(buttonOk, this));
        LiveData<List<OnlineCheckinGuide>> liveDataU = E().U();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataU, viewLifecycleOwner, new Ka.l() { // from class: H9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInGuideFragment.H(this.f2602a, (List) obj);
            }
        });
        LiveData<OnlineCheckinGuide> liveDataT = E().T();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataT, viewLifecycleOwner2, new Ka.l() { // from class: H9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInGuideFragment.I(this.f2603a, (OnlineCheckinGuide) obj);
            }
        });
        LocationType locationTypeC = C();
        int i10 = locationTypeC == null ? -1 : a.f45586a[locationTypeC.ordinal()];
        if (i10 == 1 || i10 == 2) {
            p283v8.d.c(A(), new ActionCreate[]{D().i(z().getId(), C())}, null, null, 6, null);
        } else {
            p283v8.d.c(A(), new ActionCreate[]{D().h(z().getGuideId())}, null, null, 6, null);
        }
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        c4877d.k(contextRequireContext2, EnumC4875b.ONLINE_CHECK_IN_GUIDE);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/guide/OnlineCheckInGuideFragment$d", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements ViewPager.j {
        public d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int position, float positionOffset, int positionOffsetPixels) {
            OnlineCheckInGuideFragment.this.K(position, positionOffset);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void e(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void f(int position) {
        }
    }
}
