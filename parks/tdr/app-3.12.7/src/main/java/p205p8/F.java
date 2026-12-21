package p205p8;

import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TicketValidateResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lp8/F;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)Ljava/lang/String;", "a", "c", "d", "e", "f", "g", "h", "i", "j", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum F {
    NONE { // from class: p8.F.e
        @Override // p205p8.F
        public String b(Context context) {
            C4448t.f(context, "context");
            return "";
        }
    },
    STILL { // from class: p8.F.f
        @Override // p205p8.F
        public String b(Context context) {
            C4448t.f(context, "context");
            return "";
        }
    },
    TO_REGISTER_CURRENT_DAY { // from class: p8.F.h
        @Override // p205p8.F
        public String b(Context context) {
            C4448t.f(context, "context");
            return "";
        }
    },
    TO_REGISTER_VALIDATE_DAY { // from class: p8.F.j
        @Override // p205p8.F
        public String b(Context context) {
            C4448t.f(context, "context");
            return "";
        }
    },
    TO_REGISTER_SPECIFIED_USED_DAY { // from class: p8.F.i
        @Override // p205p8.F
        public String b(Context context) {
            C4448t.f(context, "context");
            return "";
        }
    },
    TO_DATE_SELECT { // from class: p8.F.g
        @Override // p205p8.F
        public String b(Context context) {
            C4448t.f(context, "context");
            return "";
        }
    },
    ERROR_UNAVAILABLE_ALL_NIGHT_DAY { // from class: p8.F.d
        @Override // p205p8.F
        public String b(Context context) {
            C4448t.f(context, "context");
            String string = context.getString(R$string.label_error_unavailable_all_night_day);
            C4448t.e(string, "getString(...)");
            return string;
        }
    },
    ERROR_ALREADY_TAKEN_IN { // from class: p8.F.a
        @Override // p205p8.F
        public String b(Context context) {
            C4448t.f(context, "context");
            String string = context.getString(R$string.label_error_already_taken_in);
            C4448t.e(string, "getString(...)");
            return string;
        }
    },
    ERROR_NOT_ENTERED_TDL { // from class: p8.F.b
        @Override // p205p8.F
        public String b(Context context) {
            C4448t.f(context, "context");
            String string = context.getString(R$string.label_error_not_entered_tdl);
            C4448t.e(string, "getString(...)");
            return string;
        }
    },
    ERROR_NOT_ENTERED_TDS { // from class: p8.F.c
        @Override // p205p8.F
        public String b(Context context) {
            C4448t.f(context, "context");
            String string = context.getString(R$string.label_error_not_entered_tds);
            C4448t.e(string, "getString(...)");
            return string;
        }
    };


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f50088l = Ea.b.a(a());

    /* synthetic */ F(C4440k c4440k) {
        this();
    }

    public abstract String b(Context context);
}
