package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import U7.C1911O0;
import U7.q1;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: ReservationDetail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/t;", "", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface t {

    /* JADX INFO: compiled from: ReservationDetail.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.reservationdetails.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class ViewOnClickListenerC0157a implements View.OnClickListener {
            final /* synthetic */ View a;
            final /* synthetic */ View b;
            final /* synthetic */ String c;

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.reservationdetails.t$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0158a implements Ka.l<Long, G> {
                final /* synthetic */ View a;
                final /* synthetic */ ViewOnClickListenerC0157a b;

                public C0158a(View view, ViewOnClickListenerC0157a viewOnClickListenerC0157a) {
                    this.a = view;
                    this.b = viewOnClickListenerC0157a;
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

            public ViewOnClickListenerC0157a(View view, View view2, String str) {
                this.a = view;
                this.b = view2;
                this.c = str;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.a.setOnClickListener(null);
                Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0158a(this.a, this)));
                View view = this.b;
                Tvc2WebViewActivity.Companion companion = Tvc2WebViewActivity.INSTANCE;
                Context context = view.getContext();
                C1346t.e(context, "getContext(...)");
                q1.w(view, companion.c(context, this.c), 1000);
            }
        }

        public static void a(t tVar, View reservationView, Button reservationButton, P7.e reservation) {
            C1346t.f(reservationView, "reservationView");
            C1346t.f(reservationButton, "reservationButton");
            C1346t.f(reservation, "reservation");
            reservationButton.setVisibility(C1911O0.K(reservation) ? 0 : 8);
            String strE9 = reservation.e9();
            if (strE9 != null) {
                reservationButton.setOnClickListener(new ViewOnClickListenerC0157a(reservationButton, reservationView, strE9));
            }
        }
    }
}
