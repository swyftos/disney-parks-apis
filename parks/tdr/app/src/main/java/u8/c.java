package U8;

import Ka.l;
import U7.P0;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import androidx.fragment.app.o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R;
import n0.J;
import n0.e0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.d4;

/* JADX INFO: compiled from: PhotoDeliveryDestinationDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R.\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"LU8/c;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "q", "Ljava/lang/Integer;", "scrollPosition", "Lkotlin/Function1;", "", "Lza/G;", "r", "LKa/l;", "getOnClickListenerCallback", "()LKa/l;", "X", "(LKa/l;)V", "onClickListenerCallback", "s", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c extends o {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Integer scrollPosition;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private l<? super String, G> onClickListenerCallback = new l() { // from class: U8.a
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return c.S((String) obj);
        }
    };

    /* JADX INFO: renamed from: U8.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoDeliveryDestinationDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"LU8/c$a;", "", "<init>", "()V", "", "prefecturesName", "LU8/c;", "a", "(Ljava/lang/String;)LU8/c;", "TAG", "Ljava/lang/String;", "KEY_PREFECTURES_NAME", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final c a(String prefecturesName) {
            C1346t.f(prefecturesName, "prefecturesName");
            Bundle bundle = new Bundle();
            bundle.putString("key_prefectures_name", prefecturesName);
            c cVar = new c();
            cVar.setArguments(bundle);
            return cVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c.this.w();
        }
    }

    /* JADX INFO: renamed from: U8.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class RunnableC0049c implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ RecyclerView b;
        final /* synthetic */ c c;

        public RunnableC0049c(View view, RecyclerView recyclerView, c cVar) {
            this.a = view;
            this.b = recyclerView;
            this.c = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Window window;
            int height = this.b.getHeight();
            Integer num = this.c.scrollPosition;
            int i = R.dimen.item_photo_prefectures_height;
            Context contextRequireContext = this.c.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            int iC = P0.c(i, contextRequireContext);
            if (num != null) {
                int iIntValue = num.intValue();
                int i2 = (height / 2) - (iC / 2);
                LinearLayoutManager layoutManager = this.b.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.J2(iIntValue, i2);
                }
                this.c.scrollPosition = null;
            }
            Dialog dialogA = this.c.A();
            if (dialogA == null || (window = dialogA.getWindow()) == null) {
                return;
            }
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            e0.b(window, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(c cVar, String prefecturesName) {
        C1346t.f(prefecturesName, "prefecturesName");
        cVar.onClickListenerCallback.invoke(prefecturesName);
        cVar.w();
        return G.a;
    }

    public Dialog C(Bundle savedInstanceState) {
        super.C(savedInstanceState);
        return new Dialog(requireContext());
    }

    public final void X(l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickListenerCallback = lVar;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        d4 d4VarD = d4.D(inflater, container, false);
        C1346t.e(d4VarD, "inflate(...)");
        RecyclerView recyclerView = d4VarD.y;
        C1346t.e(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        e eVar = new e(contextRequireContext);
        this.scrollPosition = eVar.l(arguments.getString("key_prefectures_name"));
        eVar.p(new l() { // from class: U8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return c.V(this.a, (String) obj);
            }
        });
        J.a(recyclerView, new RunnableC0049c(recyclerView, recyclerView, this));
        recyclerView.setAdapter(eVar);
        ImageButton buttonClose = d4VarD.w;
        C1346t.e(buttonClose, "buttonClose");
        buttonClose.setOnClickListener(new b());
        return d4VarD.o();
    }
}
