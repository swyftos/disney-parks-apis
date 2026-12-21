package jp.tokyodisneyresort.portalapp.utils;

import android.view.View;
import java.util.concurrent.TimeUnit;
import p144kotlin.Metadata;
import p311xa.s1;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LambdaListeners.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/c0;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 176)
public final class ViewOnClickListenerC4365c0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f46858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Ka.a<p337za.G> f46859b;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.c0$a */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    public static final class a implements Ka.l<Long, p337za.G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewOnClickListenerC4365c0 f46861b;

        public a(View view, ViewOnClickListenerC4365c0 viewOnClickListenerC4365c0) {
            this.f46860a = view;
            this.f46861b = viewOnClickListenerC4365c0;
        }

        public final void a(Long l10) {
            this.f46860a.setOnClickListener(this.f46861b);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ p337za.G invoke(Long l10) {
            a(l10);
            return p337za.G.f62060a;
        }
    }

    public ViewOnClickListenerC4365c0(View view, Ka.a<p337za.G> aVar) {
        this.f46858a = view;
        this.f46859b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        this.f46858a.setOnClickListener(null);
        Tb.c.y(s1.o(this.f46858a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46858a, this)));
        this.f46859b.invoke();
    }
}
