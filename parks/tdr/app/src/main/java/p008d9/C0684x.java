package p008d9;

import L8.Y;
import O7.p;
import U7.c;
import U7.o;
import U7.q;
import Y8.ShowDialogEvent;
import android.content.Context;
import h8.f;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: d9.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCommonDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Ld9/x;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LU7/c;", "fastPassInfo", "Lza/G;", "a", "(Landroid/content/Context;LU7/c;)V", "", "errorMessage", "b", "(Ljava/lang/String;)V", "c", "(Landroid/content/Context;)V", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0684x {
    public static final C0684x a = new C0684x();

    /* JADX INFO: renamed from: d9.x$a */
    /* JADX INFO: compiled from: FastPassCommonDialog.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p.j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p.d.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p.f.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    private C0684x() {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    public final void a(Context context, c fastPassInfo) {
        String string;
        C1346t.f(context, "context");
        C1346t.f(fastPassInfo, "fastPassInfo");
        if (fastPassInfo instanceof q) {
            string = context.getString(R.string.label_fastpass_show_fastpass_unavailable);
        } else if (fastPassInfo instanceof f) {
            string = context.getString(R.string.label_permier_access_unavailable);
        } else if (fastPassInfo instanceof o) {
            p pVarB = ((o) fastPassInfo).b();
            switch (pVarB == null ? -1 : a.a[pVarB.ordinal()]) {
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    string = context.getString(R.string.label_fastpass_show_fastpass_unavailable_das);
                    break;
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                    string = context.getString(R.string.label_fastpass_show_fastpass_unavailable_rds);
                    break;
                case 3:
                    string = context.getString(R.string.label_fastpass_show_fastpass_unavailable_lrt);
                    break;
                case 4:
                case 5:
                    string = context.getString(R.string.label_fastpass_show_fastpass_unavailable);
                    break;
                case 6:
                case 7:
                    string = context.getString(R.string.label_priority_pass_detail_unavailable);
                    break;
                default:
                    string = "";
                    break;
            }
        } else if (fastPassInfo instanceof i8.c) {
            string = context.getString(R.string.label_priority_pass_detail_unavailable);
        } else {
            string = "";
        }
        C1346t.c(string);
        X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.d(string), "OlcBlurDialogFragment"));
    }

    public final void b(String errorMessage) {
        C1346t.f(errorMessage, "errorMessage");
        X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.d(errorMessage), "OlcBlurDialogFragment"));
    }

    public final void c(Context context) {
        C1346t.f(context, "context");
        Y.Companion companion = Y.INSTANCE;
        String string = context.getString(R.string.label_fastpass_detail_cancel_fastpass_unavailable);
        C1346t.e(string, "getString(...)");
        X8.a.a.b(new ShowDialogEvent(companion.d(string), "OlcBlurDialogFragment"));
    }

    public final void d(Context context) {
        C1346t.f(context, "context");
        Y.Companion companion = Y.INSTANCE;
        String string = context.getString(R.string.label_priority_pass_detail_cancel_unavailable);
        C1346t.e(string, "getString(...)");
        X8.a.a.b(new ShowDialogEvent(companion.d(string), "OlcBlurDialogFragment"));
    }
}
