package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.use;

import Ka.a;
import L9.HowToUseOnlineCheckInFragmentArgs;
import O1.d;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import kotlin.g;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p256t7.AbstractC5071t5;

/* JADX INFO: compiled from: HowToUseOnlineCheckInFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/use/HowToUseOnlineCheckInFragment;", "La7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/t5;", "b", "Lt7/t5;", "u", "()Lt7/t5;", "v", "(Lt7/t5;)V", "binding", "LL9/a;", "c", "LN1/g;", "t", "()LL9/a;", "args", "d", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HowToUseOnlineCheckInFragment extends p008a7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<L9.b> f45683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<L9.b> f45684f;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public AbstractC5071t5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g args = new g(O.b(HowToUseOnlineCheckInFragmentArgs.class), new c(this));

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d.a(HowToUseOnlineCheckInFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {2, 1, 0})
    public static final class c extends AbstractC4450v implements a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f45688a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f45688a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f45688a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f45688a + " has null arguments");
        }
    }

    static {
        L9.b bVar = L9.b.HOW_TO_SHARE;
        L9.b bVar2 = L9.b.HOW_TO_CHECK_IN;
        L9.b bVar3 = L9.b.HOW_TO_UNLOCK;
        f45683e = C4423q.n(bVar, bVar2, bVar3);
        f45684f = C4423q.n(bVar2, bVar3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HowToUseOnlineCheckInFragmentArgs t() {
        return (HowToUseOnlineCheckInFragmentArgs) this.args.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        v(AbstractC5071t5.D(inflater, container, false));
        View viewO = u().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = u().f54119y;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        int i10 = 0;
        for (Object obj : t().getCanShare() ? f45683e : f45684f) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C4423q.u();
            }
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            L9.c cVar = new L9.c(contextRequireContext, null, 0, 6, null);
            cVar.H(i10, (L9.b) obj);
            u().f54117w.addView(cVar);
            i10 = i11;
        }
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        c4877d.k(contextRequireContext2, EnumC4875b.ONLINE_CHECK_IN_HOW_TO_USE_ONLINE_CHECK_IN);
    }

    public final AbstractC5071t5 u() {
        AbstractC5071t5 abstractC5071t5 = this.binding;
        if (abstractC5071t5 != null) {
            return abstractC5071t5;
        }
        C4448t.w("binding");
        return null;
    }

    public final void v(AbstractC5071t5 abstractC5071t5) {
        C4448t.f(abstractC5071t5, "<set-?>");
        this.binding = abstractC5071t5;
    }
}
