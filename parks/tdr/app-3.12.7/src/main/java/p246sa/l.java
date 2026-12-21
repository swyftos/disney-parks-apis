package p246sa;

import Ea.b;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: TicketDeleteType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lsa/l;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "Lz9/a$s;", "j", "(Landroid/content/Context;)Lz9/a$s;", "a", "b", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum l {
    VOIDED,
    RETURNED,
    CHANGED;


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f51679e = b.a(i());

    /* JADX INFO: compiled from: TicketDeleteType.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51680a;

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
            f51680a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m() {
        return G.f62060a;
    }

    public final p336z9.a.TicketDeleteNotice j(Context context) {
        C4448t.f(context, "context");
        int i10 = a.f51680a[ordinal()];
        if (i10 == 1) {
            String string = context.getString(R$string.label_ticket_deleted_title);
            C4448t.e(string, "getString(...)");
            String string2 = context.getString(R$string.label_ticket_deleted_description);
            C4448t.e(string2, "getString(...)");
            return new p336z9.a.TicketDeleteNotice(string, string2, new Ka.a() { // from class: sa.i
                @Override // Ka.a
                public final Object invoke() {
                    return l.k();
                }
            });
        }
        if (i10 == 2) {
            String string3 = context.getString(R$string.label_ticket_returned_title);
            C4448t.e(string3, "getString(...)");
            String string4 = context.getString(R$string.label_ticket_returned_description);
            C4448t.e(string4, "getString(...)");
            return new p336z9.a.TicketDeleteNotice(string3, string4, new Ka.a() { // from class: sa.j
                @Override // Ka.a
                public final Object invoke() {
                    return l.l();
                }
            });
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String string5 = context.getString(R$string.label_ticket_changed_title);
        C4448t.e(string5, "getString(...)");
        String string6 = context.getString(R$string.label_ticket_changed_description);
        C4448t.e(string6, "getString(...)");
        return new p336z9.a.TicketDeleteNotice(string5, string6, new Ka.a() { // from class: sa.k
            @Override // Ka.a
            public final Object invoke() {
                return l.m();
            }
        });
    }
}
