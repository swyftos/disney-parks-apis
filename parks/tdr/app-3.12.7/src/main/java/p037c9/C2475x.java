package p037c9;

import K8.Z;
import L7.EnumC1456p;
import R7.FastPassNonStandardInfoV2;
import R7.FastPassStandardInfoV2;
import R7.c;
import X8.ShowDialogEvent;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import p088g8.f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: renamed from: c9.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCommonDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lc9/x;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LR7/c;", "fastPassInfo", "Lza/G;", "a", "(Landroid/content/Context;LR7/c;)V", "", "errorMessage", "b", "(Ljava/lang/String;)V", "c", "(Landroid/content/Context;)V", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2475x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2475x f23248a = new C2475x();

    /* JADX INFO: renamed from: c9.x$a */
    /* JADX INFO: compiled from: FastPassCommonDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23249a;

        static {
            int[] iArr = new int[EnumC1456p.values().length];
            try {
                iArr[EnumC1456p.DAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1456p.RDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1456p.LRT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1456p.ENTRY_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_STANDBY_PASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_FASTPASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_PRIORITY_PASS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f23249a = iArr;
        }
    }

    private C2475x() {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    public final void a(Context context, c fastPassInfo) {
        String string;
        C4448t.f(context, "context");
        C4448t.f(fastPassInfo, "fastPassInfo");
        if (fastPassInfo instanceof FastPassStandardInfoV2) {
            string = context.getString(R$string.label_fastpass_show_fastpass_unavailable);
        } else if (fastPassInfo instanceof f) {
            string = context.getString(R$string.label_permier_access_unavailable);
        } else if (fastPassInfo instanceof FastPassNonStandardInfoV2) {
            EnumC1456p fastPassNonStandardType = ((FastPassNonStandardInfoV2) fastPassInfo).getFastPassNonStandardType();
            switch (fastPassNonStandardType == null ? -1 : a.f23249a[fastPassNonStandardType.ordinal()]) {
                case 1:
                    string = context.getString(R$string.label_fastpass_show_fastpass_unavailable_das);
                    break;
                case 2:
                    string = context.getString(R$string.label_fastpass_show_fastpass_unavailable_rds);
                    break;
                case 3:
                    string = context.getString(R$string.label_fastpass_show_fastpass_unavailable_lrt);
                    break;
                case 4:
                case 5:
                    string = context.getString(R$string.label_fastpass_show_fastpass_unavailable);
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    string = context.getString(R$string.label_priority_pass_detail_unavailable);
                    break;
                default:
                    string = "";
                    break;
            }
        } else if (fastPassInfo instanceof p101h8.c) {
            string = context.getString(R$string.label_priority_pass_detail_unavailable);
        } else {
            string = "";
        }
        C4448t.c(string);
        W8.a.f12775a.b(new ShowDialogEvent(Z.INSTANCE.d(string), "OlcBlurDialogFragment"));
    }

    public final void b(String errorMessage) {
        C4448t.f(errorMessage, "errorMessage");
        W8.a.f12775a.b(new ShowDialogEvent(Z.INSTANCE.d(errorMessage), "OlcBlurDialogFragment"));
    }

    public final void c(Context context) {
        C4448t.f(context, "context");
        Z.Companion companion = Z.INSTANCE;
        String string = context.getString(R$string.label_fastpass_detail_cancel_fastpass_unavailable);
        C4448t.e(string, "getString(...)");
        W8.a.f12775a.b(new ShowDialogEvent(companion.d(string), "OlcBlurDialogFragment"));
    }

    public final void d(Context context) {
        C4448t.f(context, "context");
        Z.Companion companion = Z.INSTANCE;
        String string = context.getString(R$string.label_priority_pass_detail_cancel_unavailable);
        C4448t.e(string, "getString(...)");
        W8.a.f12775a.b(new ShowDialogEvent(companion.d(string), "OlcBlurDialogFragment"));
    }
}
