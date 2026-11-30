package nk0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import b3.h;
import com.salesforce.android.smi.network.data.domain.prechat.FormField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import kk0.q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l3.a0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0001*\u00020\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0001*\u00020\u0007H\u0001¢\u0006\u0004\b\r\u0010\f\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "", "e", "(Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Lkk0/q;", "f", "(Lkk0/q;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;", "", "a", "(Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;)Z", "d", "(Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "b", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "Ll3/a0;", "c", "(Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;)I", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormFieldExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormFieldExt.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/util/FormFieldExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: nk0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class C0024a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[PreChatErrorType.values().length];
            try {
                iArr[PreChatErrorType.RequiredField.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreChatErrorType.EmailFormat.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PreChatErrorType.NumberFormat.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PreChatErrorType.PhoneFormat.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PreChatErrorType.RequiresTermsAccepted.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
            int[] iArr2 = new int[q.values().length];
            try {
                iArr2[q.ConversationStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[q.SessionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[q.SubmissionReceipt.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
            int[] iArr3 = new int[PreChatFieldType.values().length];
            try {
                iArr3[PreChatFieldType.Text.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[PreChatFieldType.Email.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[PreChatFieldType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[PreChatFieldType.Phone.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            c = iArr3;
        }
    }

    public static final boolean a(FormField formField) {
        Intrinsics.checkNotNullParameter(formField, "<this>");
        return Intrinsics.areEqual(formField.getUserInput(), "true");
    }

    public static final String b(FormField formField, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(formField, "<this>");
        if (d.P()) {
            d.Y(1294740161, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.util.mapToContentDescription (FormFieldExt.kt:52)");
        }
        String strB = null;
        PreChatField preChatField = formField instanceof PreChatField ? (PreChatField) formField : null;
        if (preChatField == null || !preChatField.getRequired()) {
            preChatField = null;
        }
        if (preChatField == null) {
            composer.v(-1497043872);
        } else {
            composer.v(-1497043871);
            strB = h.b(kj0.h.W0, new Object[]{((PreChatField) formField).getLabels().getDisplay()}, composer, 0);
        }
        composer.t();
        if (strB == null) {
            composer.v(-1295214611);
            strB = d(formField, composer, i & 14);
            composer.t();
        } else {
            composer.v(-1295219230);
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        return strB;
    }

    public static final int c(PreChatField preChatField) {
        Intrinsics.checkNotNullParameter(preChatField, "<this>");
        int i = C0024a.c[preChatField.getType().ordinal()];
        if (i == 1) {
            return a0.b.h();
        }
        if (i == 2) {
            return a0.b.c();
        }
        if (i != 3) {
            return i != 4 ? a0.b.a() : a0.b.g();
        }
        return a0.b.d();
    }

    public static final String d(FormField formField, Composer composer, int i) {
        String strA;
        Intrinsics.checkNotNullParameter(formField, "<this>");
        if (d.P()) {
            d.Y(694911410, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.util.mapToLabel (FormFieldExt.kt:37)");
        }
        if (formField instanceof PreChatField) {
            composer.v(363527704);
            PreChatField preChatField = (PreChatField) formField;
            if (preChatField.getRequired()) {
                composer.v(363552690);
                strA = h.b(kj0.h.V0, new Object[]{preChatField.getLabels().getDisplay()}, composer, 0);
                composer.t();
            } else {
                composer.v(363650402);
                composer.t();
                strA = preChatField.getLabels().getDisplay();
            }
            composer.t();
        } else if (formField instanceof TermsAndConditions) {
            composer.v(2089943562);
            strA = h.a(kj0.h.r1, composer, 0);
            composer.t();
        } else {
            composer.v(363811724);
            composer.t();
            strA = "";
        }
        if (d.P()) {
            d.X();
        }
        return strA;
    }

    public static final String e(PreChatErrorType preChatErrorType, Composer composer, int i) {
        String strA;
        Intrinsics.checkNotNullParameter(preChatErrorType, "<this>");
        if (d.P()) {
            d.Y(1284657734, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.util.mapToString (FormFieldExt.kt:15)");
        }
        int i2 = C0024a.a[preChatErrorType.ordinal()];
        if (i2 == 1) {
            composer.v(1900471584);
            strA = h.a(kj0.h.R0, composer, 0);
            composer.t();
        } else if (i2 == 2) {
            composer.v(1900474756);
            strA = h.a(kj0.h.S0, composer, 0);
            composer.t();
        } else if (i2 == 3) {
            composer.v(1900478085);
            strA = h.a(kj0.h.T0, composer, 0);
            composer.t();
        } else if (i2 == 4) {
            composer.v(1900481412);
            strA = h.a(kj0.h.U0, composer, 0);
            composer.t();
        } else if (i2 != 5) {
            composer.v(-1214436649);
            composer.t();
            strA = null;
        } else {
            composer.v(1900485021);
            strA = h.a(kj0.h.t1, composer, 0);
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        return strA;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String f(q qVar, Composer composer, int i) throws NoWhenBranchMatchedException {
        String strA;
        Intrinsics.checkNotNullParameter(qVar, "<this>");
        if (d.P()) {
            d.Y(1493290182, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.util.mapToString (FormFieldExt.kt:26)");
        }
        int i2 = C0024a.b[qVar.ordinal()];
        if (i2 == 1 || i2 == 2) {
            composer.v(532792465);
            strA = h.a(kj0.h.a1, composer, 0);
            composer.t();
        } else {
            if (i2 != 3) {
                composer.v(532789572);
                composer.t();
                throw new NoWhenBranchMatchedException();
            }
            composer.v(532795363);
            strA = h.a(kj0.h.Y0, composer, 0);
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        return strA;
    }
}
