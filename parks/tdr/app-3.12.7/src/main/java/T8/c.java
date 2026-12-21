package T8;

import Ka.l;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$dimen;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p159m0.J;
import p159m0.e0;
import p256t7.AbstractC4909b4;
import p311xa.R0;
import p337za.G;

/* JADX INFO: compiled from: PhotoDeliveryDestinationDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R.\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"LT8/c;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "q", "Ljava/lang/Integer;", "scrollPosition", "Lkotlin/Function1;", "", "Lza/G;", "r", "LKa/l;", "getOnClickListenerCallback", "()LKa/l;", "V", "(LKa/l;)V", "onClickListenerCallback", "s", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Integer scrollPosition;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private l<? super String, G> onClickListenerCallback = new l() { // from class: T8.a
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return c.R((String) obj);
        }
    };

    /* JADX INFO: renamed from: T8.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoDeliveryDestinationDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"LT8/c$a;", "", "<init>", "()V", "", "prefecturesName", "LT8/c;", "a", "(Ljava/lang/String;)LT8/c;", "TAG", "Ljava/lang/String;", "KEY_PREFECTURES_NAME", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final c a(String prefecturesName) {
            C4448t.f(prefecturesName, "prefecturesName");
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
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c.this.w();
        }
    }

    /* JADX INFO: renamed from: T8.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class RunnableC0127c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f11335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecyclerView f11336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f11337c;

        public RunnableC0127c(View view, RecyclerView recyclerView, c cVar) {
            this.f11335a = view;
            this.f11336b = recyclerView;
            this.f11337c = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Window window;
            int height = this.f11336b.getHeight();
            Integer num = this.f11337c.scrollPosition;
            int i10 = R$dimen.item_photo_prefectures_height;
            Context contextRequireContext = this.f11337c.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            int iC = R0.c(i10, contextRequireContext);
            if (num != null) {
                int iIntValue = num.intValue();
                int i11 = (height / 2) - (iC / 2);
                RecyclerView.p layoutManager = this.f11336b.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.J2(iIntValue, i11);
                }
                this.f11337c.scrollPosition = null;
            }
            Dialog dialogZ = this.f11337c.z();
            if (dialogZ == null || (window = dialogZ.getWindow()) == null) {
                return;
            }
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            e0.b(window, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(String it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(c cVar, String prefecturesName) {
        C4448t.f(prefecturesName, "prefecturesName");
        cVar.onClickListenerCallback.invoke(prefecturesName);
        cVar.w();
        return G.f62060a;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle savedInstanceState) {
        super.C(savedInstanceState);
        return new Dialog(requireContext());
    }

    public final void V(l<? super String, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickListenerCallback = lVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        AbstractC4909b4 abstractC4909b4D = AbstractC4909b4.D(inflater, container, false);
        C4448t.e(abstractC4909b4D, "inflate(...)");
        RecyclerView recyclerView = abstractC4909b4D.f53182y;
        C4448t.e(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        e eVar = new e(contextRequireContext);
        this.scrollPosition = eVar.l(arguments.getString("key_prefectures_name"));
        eVar.p(new l() { // from class: T8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return c.T(this.f11330a, (String) obj);
            }
        });
        J.a(recyclerView, new RunnableC0127c(recyclerView, recyclerView, this));
        recyclerView.setAdapter(eVar);
        ImageButton buttonClose = abstractC4909b4D.f53180w;
        C4448t.e(buttonClose, "buttonClose");
        buttonClose.setOnClickListener(new b());
        return abstractC4909b4D.o();
    }
}
