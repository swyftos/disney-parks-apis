package jp.tokyodisneyresort.portalapp.utils;

import U7.q1;
import android.view.View;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LambdaListeners.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/a0;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 176)
public final class ViewOnClickListenerC1270a0 implements View.OnClickListener {
    final /* synthetic */ View a;
    final /* synthetic */ Ka.a<p079za.G> b;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.a0$a */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 176)
    public static final class a implements Ka.l<Long, p079za.G> {
        final /* synthetic */ View a;
        final /* synthetic */ ViewOnClickListenerC1270a0 b;

        public a(View view, ViewOnClickListenerC1270a0 viewOnClickListenerC1270a0) {
            this.a = view;
            this.b = viewOnClickListenerC1270a0;
        }

        public final void a(Long l) {
            this.a.setOnClickListener(this.b);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
            a(l);
            return p079za.G.a;
        }
    }

    public ViewOnClickListenerC1270a0(View view, Ka.a<p079za.G> aVar) {
        this.a = view;
        this.b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        this.a.setOnClickListener(null);
        Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
        this.b.invoke();
    }
}
