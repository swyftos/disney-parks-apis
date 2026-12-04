package p067w9;

import Ka.l;
import Y8.ShowBeforeLoginDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.G1;
import p079za.G;

/* JADX INFO: compiled from: TutorialFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0007*\u0001;\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J)\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lw9/c;", "Le7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "onPause", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lw8/d;", "b", "Lw8/d;", "y", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "getSharedStore", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;)V", "sharedStore", "Lx8/G1;", "d", "Lx8/G1;", "A", "()Lx8/G1;", "setSharedActionCreator", "(Lx8/G1;)V", "sharedActionCreator", "Lw9/n;", "e", "Lw9/n;", "tutorial", "", "f", "Z", "isBeforeLoginDialogShowing", "w9/c$b", "g", "Lw9/c$b;", "beforeLoginDialogLifecycleCallbacks", "h", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c extends e7.b {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @a
    public MainScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @a
    public G1 sharedActionCreator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private n tutorial;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isBeforeLoginDialogShowing;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final b beforeLoginDialogLifecycleCallbacks = new b();

    /* JADX INFO: renamed from: w9.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TutorialFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lw9/c$a;", "", "<init>", "()V", "Lw9/c;", "a", "()Lw9/c;", "", "TAG", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final c a() {
            return new c();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TutorialFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"w9/c$b", "Landroidx/fragment/app/FragmentManager$k;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "f", "Lza/G;", "n", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends FragmentManager.k {
        b() {
        }

        public void n(FragmentManager fm, Fragment f) {
            C1346t.f(fm, "fm");
            C1346t.f(f, "f");
            if (C1346t.a(f.getTag(), "BeforeLoginDialogFragment") && c.this.isBeforeLoginDialogShowing) {
                c.this.isBeforeLoginDialogShowing = false;
                n nVar = c.this.tutorial;
                n nVar2 = null;
                if (nVar == null) {
                    C1346t.w("tutorial");
                    nVar = null;
                }
                nVar.b0();
                if (c.this.isResumed()) {
                    n nVar3 = c.this.tutorial;
                    if (nVar3 == null) {
                        C1346t.w("tutorial");
                    } else {
                        nVar2 = nVar3;
                    }
                    nVar2.Z();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B(c cVar, boolean z) {
        d.c(cVar.y(), new ActionCreate[]{cVar.A().P(new jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded(z ? jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.SKIPPED : jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.COMPLETE))}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(c cVar) {
        cVar.isBeforeLoginDialogShowing = true;
        n nVar = cVar.tutorial;
        if (nVar == null) {
            C1346t.w("tutorial");
            nVar = null;
        }
        nVar.T();
        X8.a.a.b(new ShowBeforeLoginDialogEvent(701));
        return G.a;
    }

    public final G1 A() {
        G1 g1 = this.sharedActionCreator;
        if (g1 != null) {
            return g1;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 701 && resultCode == -1) {
            n nVar = this.tutorial;
            if (nVar == null) {
                C1346t.w("tutorial");
                nVar = null;
            }
            nVar.c0();
            d.c(y(), new ActionCreate[]{A().P(new jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded(jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.COMPLETE_WITH_LOGIN))}, null, null, 6, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, w9.n] */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        ?? nVar = new n(contextRequireContext, null, 0, 6, null);
        this.tutorial = nVar;
        return nVar;
    }

    public void onDestroyView() {
        getParentFragmentManager().G1(this.beforeLoginDialogLifecycleCallbacks);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        n nVar = this.tutorial;
        if (nVar == null) {
            C1346t.w("tutorial");
            nVar = null;
        }
        nVar.Y();
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        n nVar = null;
        if (this.isBeforeLoginDialogShowing) {
            n nVar2 = this.tutorial;
            if (nVar2 == null) {
                C1346t.w("tutorial");
            } else {
                nVar = nVar2;
            }
            nVar.T();
            return;
        }
        n nVar3 = this.tutorial;
        if (nVar3 == null) {
            C1346t.w("tutorial");
            nVar3 = null;
        }
        nVar3.b0();
        n nVar4 = this.tutorial;
        if (nVar4 == null) {
            C1346t.w("tutorial");
        } else {
            nVar = nVar4;
        }
        nVar.Z();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        getParentFragmentManager().k1(this.beforeLoginDialogLifecycleCallbacks, false);
        n nVar = this.tutorial;
        if (nVar == null) {
            C1346t.w("tutorial");
            nVar = null;
        }
        nVar.setOnFinishListener(new l() { // from class: w9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return c.B(this.a, ((Boolean) obj).booleanValue());
            }
        });
        nVar.setOnClickLogin(new Ka.a() { // from class: w9.b
            @Override // Ka.a
            public final Object invoke() {
                return c.C(this.a);
            }
        });
    }

    public final d y() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }
}
