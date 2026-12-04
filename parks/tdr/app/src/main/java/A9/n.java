package A9;

import U7.M;
import U7.P0;
import U7.q1;
import Ua.s;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.notice.OlcSnackbarContentLayout;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: OlcSnackbar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"LA9/n;", "Lcom/google/android/material/snackbar/BaseTransientBottomBar;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "content", "Lcom/google/android/material/snackbar/a;", "contentViewCallback", "<init>", "(Landroid/view/ViewGroup;Landroid/view/View;Lcom/google/android/material/snackbar/a;)V", "Lkotlin/Function0;", "Lza/G;", "w", "LKa/a;", "a0", "()LKa/a;", "c0", "(LKa/a;)V", "onClosedListener", "x", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class n extends BaseTransientBottomBar<n> {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Ka.a<G> onClosedListener;

    /* JADX INFO: renamed from: A9.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OlcSnackbar.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LA9/n$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "a", "(Landroid/view/View;)Landroid/view/ViewGroup;", "LA9/a;", "noticeData", "LA9/n;", "b", "(Landroid/view/View;LA9/a;)LA9/n;", "", "RETRY_DELAY_MILLISECONDS", "J", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: A9.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class ViewOnClickListenerC0006a implements View.OnClickListener {
            final /* synthetic */ View a;
            final /* synthetic */ n b;
            final /* synthetic */ a c;

            /* JADX INFO: renamed from: A9.n$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0007a implements Ka.l<Long, G> {
                final /* synthetic */ View a;
                final /* synthetic */ ViewOnClickListenerC0006a b;

                public C0007a(View view, ViewOnClickListenerC0006a viewOnClickListenerC0006a) {
                    this.a = view;
                    this.b = viewOnClickListenerC0006a;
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

            public ViewOnClickListenerC0006a(View view, n nVar, a aVar) {
                this.a = view;
                this.b = nVar;
                this.c = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.a.setOnClickListener(null);
                Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0007a(this.a, this)));
                this.b.a0().invoke();
                this.c.c().invoke();
            }
        }

        /* JADX INFO: renamed from: A9.n$a$b */
        /* JADX INFO: compiled from: OlcSnackbar.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        static final class b implements Ka.l<Long, G> {
            final /* synthetic */ Ka.a<G> a;

            b(Ka.a<G> aVar) {
                this.a = aVar;
            }

            public final void a(Long l) {
                this.a.invoke();
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        /* JADX INFO: renamed from: A9.n$a$c */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class c implements View.OnClickListener {
            final /* synthetic */ View a;
            final /* synthetic */ n b;
            final /* synthetic */ Ka.a c;

            /* JADX INFO: renamed from: A9.n$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0008a implements Ka.l<Long, G> {
                final /* synthetic */ View a;
                final /* synthetic */ c b;

                public C0008a(View view, c cVar) {
                    this.a = view;
                    this.b = cVar;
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

            public c(View view, n nVar, Ka.a aVar) {
                this.a = view;
                this.b = nVar;
                this.c = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.a.setOnClickListener(null);
                long jO = q1.o(this.a);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                Tb.c.y(jO, timeUnit).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0008a(this.a, this)));
                this.b.a0().invoke();
                Tb.c.y(1000L, timeUnit).f(new C0()).v(new b(new b(this.c)));
            }
        }

        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        private final ViewGroup a(View view) {
            ViewGroup viewGroup = null;
            do {
                if (view instanceof FrameLayout) {
                    if (((FrameLayout) view).getId() == 16908290) {
                        return (ViewGroup) view;
                    }
                    viewGroup = (ViewGroup) view;
                }
                if (view != null) {
                    Object parent = view.getParent();
                    view = parent instanceof View ? (View) parent : null;
                }
            } while (view != null);
            return viewGroup;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final n b(View view, a noticeData) {
            C1346t.f(view, "view");
            C1346t.f(noticeData, "noticeData");
            ViewGroup viewGroupA = a(view);
            if (viewGroupA == null) {
                throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
            }
            View viewInflate = LayoutInflater.from(viewGroupA.getContext()).inflate(noticeData.getLayoutRes(), viewGroupA, false);
            C1346t.d(viewInflate, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.notice.OlcSnackbarContentLayout");
            OlcSnackbarContentLayout olcSnackbarContentLayout = (OlcSnackbarContentLayout) viewInflate;
            n nVar = new n(viewGroupA, olcSnackbarContentLayout, olcSnackbarContentLayout, 0 == true ? 1 : 0);
            BaseTransientBottomBar.s sVar = ((BaseTransientBottomBar) nVar).c;
            C1346t.e(sVar, "access$getView$p$s1814043947(...)");
            M.l(olcSnackbarContentLayout, sVar);
            ((BaseTransientBottomBar) nVar).c.setBackground(olcSnackbarContentLayout.getBackground());
            nVar.M(-2);
            String title = noticeData.getTitle();
            if (s.i0(title)) {
                title = null;
            }
            if (title != null) {
                olcSnackbarContentLayout.getTitleView().setText(title);
            }
            TextView titleView = olcSnackbarContentLayout.getTitleView();
            CharSequence text = olcSnackbarContentLayout.getTitleView().getText();
            titleView.setVisibility(!(text == null || s.i0(text)) ? 0 : 8);
            String message = noticeData.getMessage();
            String str = s.i0(message) ? null : message;
            if (str != null) {
                olcSnackbarContentLayout.getMessageView().setText(str);
            }
            ImageButton closeButton = olcSnackbarContentLayout.getCloseButton();
            closeButton.setOnClickListener(new ViewOnClickListenerC0006a(closeButton, nVar, noticeData));
            Ka.a<G> aVarA = noticeData.a();
            if (aVarA != null) {
                TextView actionView = olcSnackbarContentLayout.getActionView();
                actionView.setVisibility(0);
                if (!s.i0(noticeData.getActionText())) {
                    actionView.setText(noticeData.getActionText());
                }
                actionView.setOnClickListener(new c(actionView, nVar, aVarA));
                return nVar;
            }
            TextView messageView = olcSnackbarContentLayout.getMessageView();
            int i = R.dimen.snack_bar_error_margin_bottom;
            Context context = viewGroupA.getContext();
            C1346t.e(context, "getContext(...)");
            q1.f(messageView, 0, 0, 0, P0.c(i, context), 7, null);
            G g = G.a;
            return nVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: OlcSnackbar.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class b implements Xb.b {
        private final /* synthetic */ Ka.l a;

        b(Ka.l function) {
            C1346t.f(function, "function");
            this.a = function;
        }

        @Override // Xb.b
        public final /* synthetic */ void a(Object obj) {
            this.a.invoke(obj);
        }
    }

    public /* synthetic */ n(ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar, C1338k c1338k) {
        this(viewGroup, view, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0() {
        return G.a;
    }

    public final Ka.a<G> a0() {
        return this.onClosedListener;
    }

    public final void c0(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClosedListener = aVar;
    }

    private n(ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        super(viewGroup, view, aVar);
        this.onClosedListener = new Ka.a() { // from class: A9.m
            @Override // Ka.a
            public final Object invoke() {
                return n.b0();
            }
        };
    }
}
