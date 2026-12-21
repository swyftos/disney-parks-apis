package p336z9;

import Ka.a;
import Ka.l;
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
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.ui.notice.OlcSnackbarContentLayout;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.N;
import p311xa.R0;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: OlcSnackbar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lz9/n;", "Lcom/google/android/material/snackbar/BaseTransientBottomBar;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "content", "Lcom/google/android/material/snackbar/a;", "contentViewCallback", "<init>", "(Landroid/view/ViewGroup;Landroid/view/View;Lcom/google/android/material/snackbar/a;)V", "Lkotlin/Function0;", "Lza/G;", "w", "LKa/a;", "a0", "()LKa/a;", "c0", "(LKa/a;)V", "onClosedListener", "x", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n extends BaseTransientBottomBar<n> {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private a<G> onClosedListener;

    /* JADX INFO: renamed from: z9.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OlcSnackbar.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lz9/n$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "a", "(Landroid/view/View;)Landroid/view/ViewGroup;", "Lz9/a;", "noticeData", "Lz9/n;", "b", "(Landroid/view/View;Lz9/a;)Lz9/n;", "", "RETRY_DELAY_MILLISECONDS", "J", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: z9.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ViewOnClickListenerC0602a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f62034a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n f62035b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f62036c;

            /* JADX INFO: renamed from: z9.n$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0603a implements l<Long, G> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f62037a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ ViewOnClickListenerC0602a f62038b;

                public C0603a(View view, ViewOnClickListenerC0602a viewOnClickListenerC0602a) {
                    this.f62037a = view;
                    this.f62038b = viewOnClickListenerC0602a;
                }

                public final void a(Long l10) {
                    this.f62037a.setOnClickListener(this.f62038b);
                }

                @Override // Ka.l
                public /* bridge */ /* synthetic */ G invoke(Long l10) {
                    a(l10);
                    return G.f62060a;
                }
            }

            public ViewOnClickListenerC0602a(View view, n nVar, a aVar) {
                this.f62034a = view;
                this.f62035b = nVar;
                this.f62036c = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v10) {
                this.f62034a.setOnClickListener(null);
                Tb.c.y(s1.o(this.f62034a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0603a(this.f62034a, this)));
                this.f62035b.a0().invoke();
                this.f62036c.c().invoke();
            }
        }

        /* JADX INFO: renamed from: z9.n$a$b */
        /* JADX INFO: compiled from: OlcSnackbar.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class b implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a<G> f62039a;

            b(a<G> aVar) {
                this.f62039a = aVar;
            }

            public final void a(Long l10) {
                this.f62039a.invoke();
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        /* JADX INFO: renamed from: z9.n$a$c */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f62040a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n f62041b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f62042c;

            /* JADX INFO: renamed from: z9.n$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0604a implements l<Long, G> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f62043a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ c f62044b;

                public C0604a(View view, c cVar) {
                    this.f62043a = view;
                    this.f62044b = cVar;
                }

                public final void a(Long l10) {
                    this.f62043a.setOnClickListener(this.f62044b);
                }

                @Override // Ka.l
                public /* bridge */ /* synthetic */ G invoke(Long l10) {
                    a(l10);
                    return G.f62060a;
                }
            }

            public c(View view, n nVar, a aVar) {
                this.f62040a = view;
                this.f62041b = nVar;
                this.f62042c = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v10) {
                this.f62040a.setOnClickListener(null);
                long jO = s1.o(this.f62040a);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                Tb.c.y(jO, timeUnit).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0604a(this.f62040a, this)));
                this.f62041b.a0().invoke();
                Tb.c.y(1000L, timeUnit).f(new E0()).v(new b(new b(this.f62042c)));
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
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
            C4448t.f(view, "view");
            C4448t.f(noticeData, "noticeData");
            ViewGroup viewGroupA = a(view);
            if (viewGroupA == null) {
                throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
            }
            View viewInflate = LayoutInflater.from(viewGroupA.getContext()).inflate(noticeData.getLayoutRes(), viewGroupA, false);
            C4448t.d(viewInflate, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.notice.OlcSnackbarContentLayout");
            OlcSnackbarContentLayout olcSnackbarContentLayout = (OlcSnackbarContentLayout) viewInflate;
            n nVar = new n(viewGroupA, olcSnackbarContentLayout, olcSnackbarContentLayout, 0 == true ? 1 : 0);
            BaseTransientBottomBar.s sVar = ((BaseTransientBottomBar) nVar).f31277c;
            C4448t.e(sVar, "access$getView$p$s1814043947(...)");
            N.l(olcSnackbarContentLayout, sVar);
            ((BaseTransientBottomBar) nVar).f31277c.setBackground(olcSnackbarContentLayout.getBackground());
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
            closeButton.setOnClickListener(new ViewOnClickListenerC0602a(closeButton, nVar, noticeData));
            a<G> aVarA = noticeData.a();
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
            int i10 = R$dimen.snack_bar_error_margin_bottom;
            Context context = viewGroupA.getContext();
            C4448t.e(context, "getContext(...)");
            s1.f(messageView, 0, 0, 0, R0.c(i10, context), 7, null);
            G g10 = G.f62060a;
            return nVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: OlcSnackbar.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements Xb.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f62045a;

        b(l function) {
            C4448t.f(function, "function");
            this.f62045a = function;
        }

        @Override // Xb.b
        public final /* synthetic */ void a(Object obj) {
            this.f62045a.invoke(obj);
        }
    }

    public /* synthetic */ n(ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar, C4440k c4440k) {
        this(viewGroup, view, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0() {
        return G.f62060a;
    }

    public final a<G> a0() {
        return this.onClosedListener;
    }

    public final void c0(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClosedListener = aVar;
    }

    private n(ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        super(viewGroup, view, aVar);
        this.onClosedListener = new a() { // from class: z9.m
            @Override // Ka.a
            public final Object invoke() {
                return n.b0();
            }
        };
    }
}
