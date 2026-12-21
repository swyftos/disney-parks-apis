package jp.tokyodisneyresort.portalapp.ui.details;

import android.widget.ImageButton;
import jp.tokyodisneyresort.portalapp.R$drawable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Detail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/v;", "", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC4219v {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.v$a */
    /* JADX INFO: compiled from: Detail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static void a(InterfaceC4219v interfaceC4219v, ImageButton receiver, p246sa.n nVar) {
            C4448t.f(receiver, "$receiver");
            receiver.setImageResource(nVar instanceof sa.n.e ? R$drawable.icon_back_01 : R$drawable.icon_close_03);
        }
    }
}
