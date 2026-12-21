package p311xa;

import L7.K0;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: TicketSpecificCategoryExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LL7/K0;", "Landroid/content/Context;", "context", "Lz9/a$s;", "b", "(LL7/K0;Landroid/content/Context;)Lz9/a$s;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i1 {

    /* JADX INFO: compiled from: TicketSpecificCategoryExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60635a;

        static {
            int[] iArr = new int[K0.values().length];
            try {
                iArr[K0.SHELL_TICKET_FOR_SELECT_VP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f60635a = iArr;
        }
    }

    public static final p336z9.a.TicketDeleteNotice b(K0 k10, Context context) {
        C4448t.f(k10, "<this>");
        C4448t.f(context, "context");
        if (a.f60635a[k10.ordinal()] != 1) {
            return null;
        }
        String string = context.getString(R$string.label_ticket_selectvp_title);
        C4448t.e(string, "getString(...)");
        String string2 = context.getString(R$string.label_ticket_selectvp_description);
        C4448t.e(string2, "getString(...)");
        return new p336z9.a.TicketDeleteNotice(string, string2, new Ka.a() { // from class: xa.h1
            @Override // Ka.a
            public final Object invoke() {
                return i1.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c() {
        return G.f62060a;
    }
}
