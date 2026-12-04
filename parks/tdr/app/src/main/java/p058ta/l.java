package p058ta;

import Ea.b;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: TicketDeleteType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lta/l;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "LA9/a$s;", "j", "(Landroid/content/Context;)LA9/a$s;", "a", "b", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public enum l {
    VOIDED,
    RETURNED,
    CHANGED;

    private static final /* synthetic */ Ea.a e = b.a(i());

    /* JADX INFO: compiled from: TicketDeleteType.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.VOIDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.RETURNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l.CHANGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m() {
        return G.a;
    }

    public final A9.a.TicketDeleteNotice j(Context context) {
        C1346t.f(context, "context");
        int i = a.a[ordinal()];
        if (i == 1) {
            String string = context.getString(R.string.label_ticket_deleted_title);
            C1346t.e(string, "getString(...)");
            String string2 = context.getString(R.string.label_ticket_deleted_description);
            C1346t.e(string2, "getString(...)");
            return new A9.a.TicketDeleteNotice(string, string2, new Ka.a() { // from class: ta.i
                @Override // Ka.a
                public final Object invoke() {
                    return l.k();
                }
            });
        }
        if (i == 2) {
            String string3 = context.getString(R.string.label_ticket_returned_title);
            C1346t.e(string3, "getString(...)");
            String string4 = context.getString(R.string.label_ticket_returned_description);
            C1346t.e(string4, "getString(...)");
            return new A9.a.TicketDeleteNotice(string3, string4, new Ka.a() { // from class: ta.j
                @Override // Ka.a
                public final Object invoke() {
                    return l.l();
                }
            });
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String string5 = context.getString(R.string.label_ticket_changed_title);
        C1346t.e(string5, "getString(...)");
        String string6 = context.getString(R.string.label_ticket_changed_description);
        C1346t.e(string6, "getString(...)");
        return new A9.a.TicketDeleteNotice(string5, string6, new Ka.a() { // from class: ta.k
            @Override // Ka.a
            public final Object invoke() {
                return l.m();
            }
        });
    }
}
