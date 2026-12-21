package p284v9;

import Ka.l;
import X8.ShowBeforeLoginDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.id.android.Guest;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.Q1;
import p337za.G;

/* JADX INFO: compiled from: TutorialFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0007*\u0001;\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J)\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lv9/c;", "La7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "onPause", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Lv8/d;", "b", "Lv8/d;", "y", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "getSharedStore", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;)V", "sharedStore", "Lw8/Q1;", "d", "Lw8/Q1;", "z", "()Lw8/Q1;", "setSharedActionCreator", "(Lw8/Q1;)V", "sharedActionCreator", "Lv9/n;", "e", "Lv9/n;", "tutorial", "", "f", "Z", "isBeforeLoginDialogShowing", "v9/c$b", "g", "Lv9/c$b;", "beforeLoginDialogLifecycleCallbacks", "h", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c extends p008a7.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @a
    public MainScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @a
    public Q1 sharedActionCreator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private n tutorial;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isBeforeLoginDialogShowing;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b beforeLoginDialogLifecycleCallbacks = new b();

    /* JADX INFO: renamed from: v9.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TutorialFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lv9/c$a;", "", "<init>", "()V", "Lv9/c;", "a", "()Lv9/c;", "", "TAG", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final c a() {
            return new c();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TutorialFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"v9/c$b", "Landroidx/fragment/app/FragmentManager$k;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "f", "Lza/G;", "n", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends FragmentManager.k {
        b() {
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public void n(FragmentManager fm, Fragment f10) {
            C4448t.f(fm, "fm");
            C4448t.f(f10, "f");
            if (C4448t.a(f10.getTag(), "BeforeLoginDialogFragment") && c.this.isBeforeLoginDialogShowing) {
                c.this.isBeforeLoginDialogShowing = false;
                n nVar = c.this.tutorial;
                n nVar2 = null;
                if (nVar == null) {
                    C4448t.w("tutorial");
                    nVar = null;
                }
                nVar.d0();
                if (c.this.isResumed()) {
                    n nVar3 = c.this.tutorial;
                    if (nVar3 == null) {
                        C4448t.w("tutorial");
                    } else {
                        nVar2 = nVar3;
                    }
                    nVar2.b0();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A(c cVar, boolean z10) {
        d.c(cVar.y(), new ActionCreate[]{cVar.z().U(new jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded(z10 ? jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.SKIPPED : jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.COMPLETE))}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(c cVar) {
        cVar.isBeforeLoginDialogShowing = true;
        n nVar = cVar.tutorial;
        if (nVar == null) {
            C4448t.w("tutorial");
            nVar = null;
        }
        nVar.V();
        W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(701));
        return G.f62060a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 701 && resultCode == -1) {
            n nVar = this.tutorial;
            if (nVar == null) {
                C4448t.w("tutorial");
                nVar = null;
            }
            nVar.e0();
            d.c(y(), new ActionCreate[]{z().U(new jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded(jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.COMPLETE_WITH_LOGIN))}, null, null, 6, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        n nVar = new n(contextRequireContext, null, 0, 6, null);
        this.tutorial = nVar;
        return nVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        getParentFragmentManager().G1(this.beforeLoginDialogLifecycleCallbacks);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        n nVar = this.tutorial;
        if (nVar == null) {
            C4448t.w("tutorial");
            nVar = null;
        }
        nVar.a0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        n nVar = null;
        if (this.isBeforeLoginDialogShowing) {
            n nVar2 = this.tutorial;
            if (nVar2 == null) {
                C4448t.w("tutorial");
            } else {
                nVar = nVar2;
            }
            nVar.V();
            return;
        }
        n nVar3 = this.tutorial;
        if (nVar3 == null) {
            C4448t.w("tutorial");
            nVar3 = null;
        }
        nVar3.d0();
        n nVar4 = this.tutorial;
        if (nVar4 == null) {
            C4448t.w("tutorial");
        } else {
            nVar = nVar4;
        }
        nVar.b0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getParentFragmentManager().k1(this.beforeLoginDialogLifecycleCallbacks, false);
        n nVar = this.tutorial;
        if (nVar == null) {
            C4448t.w("tutorial");
            nVar = null;
        }
        nVar.setOnFinishListener(new l() { // from class: v9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return c.A(this.f57442a, ((Boolean) obj).booleanValue());
            }
        });
        nVar.setOnClickLogin(new Ka.a() { // from class: v9.b
            @Override // Ka.a
            public final Object invoke() {
                return c.C(this.f57443a);
            }
        });
    }

    public final d y() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final Q1 z() {
        Q1 q10 = this.sharedActionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }
}
