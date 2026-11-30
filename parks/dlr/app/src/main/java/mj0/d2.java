package mj0;

import bk0.ChatFeedBranding;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType;
import i1.p7;
import i1.z7;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l2.C0120v;
import n1.b3;
import n1.w3;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\r\u0010\f\u001a+\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "mimeType", "contentDescription", "", "b", "(Landroidx/compose/ui/e;Ljava/lang/String;Ljava/lang/String;Ln1/m;I)V", "Lkotlin/Pair;", "Ll2/d;", "Landroidx/compose/ui/graphics/i0;", "d", "(Ljava/lang/String;Ln1/m;I)Lkotlin/Pair;", "f", "painter", "color", "e", "(Ll2/d;JLn1/m;I)Lkotlin/Pair;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[p003jj0.l1.values().length];
            try {
                iArr[p003jj0.l1.CSV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p003jj0.l1.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p003jj0.l1.EXCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p003jj0.l1.WORD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p003jj0.l1.XML.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
            int[] iArr2 = new int[AttachmentType.values().length];
            try {
                iArr2[AttachmentType.Video.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AttachmentType.Audio.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AttachmentType.Text.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    public static final void b(@NotNull androidx.compose.ui.e eVar, @NotNull final String str, @NotNull String str2, @Nullable n1.m mVar, final int i) {
        int i2;
        final androidx.compose.ui.e eVar2;
        final String str3;
        Intrinsics.checkNotNullParameter(eVar, "modifier");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        Intrinsics.checkNotNullParameter(str2, "contentDescription");
        n1.m mVarA = mVar.A(-154627712);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.changed(str2) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-154627712, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.FileIcon (FileIcon.kt:20)");
            }
            int i3 = i2 >> 3;
            Pair<l2.d, androidx.compose.ui.graphics.i0> pairD = d(str, mVarA, i3 & 14);
            eVar2 = eVar;
            str3 = str2;
            p7.d((l2.d) pairD.getFirst(), str3, eVar2, ((androidx.compose.ui.graphics.i0) pairD.getSecond()).A(), mVarA, (i3 & 112) | ((i2 << 6) & 896), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            eVar2 = eVar;
            str3 = str2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mj0.c2
                public final Object invoke(Object obj, Object obj2) {
                    return d2.c(eVar2, str, str3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.e eVar, String str, String str2, int i, n1.m mVar, int i2) {
        b(eVar, str, str2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final Pair<l2.d, androidx.compose.ui.graphics.i0> d(String str, n1.m mVar, int i) {
        Pair<l2.d, androidx.compose.ui.graphics.i0> pairE;
        if (n1.w.P()) {
            n1.w.Y(164082659, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.getIconAssets (FileIcon.kt:32)");
        }
        z7 z7Var = z7.a;
        int i2 = z7.b;
        zj0.b bVarK = zj0.k.k(z7Var, mVar, i2);
        ChatFeedBranding chatFeed = zj0.k.j(z7Var, mVar, i2).getChatFeed();
        p003jj0.l1 l1VarA = p003jj0.l1.INSTANCE.a(str);
        int i3 = l1VarA != null ? a.a[l1VarA.ordinal()] : -1;
        if (i3 == 1) {
            mVar.s(-1230346952);
            pairE = e(bVarK.p(mVar, 0), chatFeed.getFileIconCsv(), mVar, 0);
            mVar.q();
        } else if (i3 == 2) {
            mVar.s(-1230344136);
            pairE = e(bVarK.s(mVar, 0), chatFeed.getFileIconTxt(), mVar, 0);
            mVar.q();
        } else if (i3 == 3) {
            mVar.s(-1230341286);
            pairE = e(bVarK.q(mVar, 0), chatFeed.getFileIconXls(), mVar, 0);
            mVar.q();
        } else if (i3 == 4) {
            mVar.s(-1230338406);
            pairE = e(bVarK.u(mVar, 0), chatFeed.getFileIconWord(), mVar, 0);
            mVar.q();
        } else if (i3 != 5) {
            mVar.s(-1230333348);
            pairE = f(str, mVar, i & 14);
            mVar.q();
        } else {
            mVar.s(-1230335560);
            pairE = e(bVarK.v(mVar, 0), chatFeed.getFileIconXml(), mVar, 0);
            mVar.q();
        }
        if (n1.w.P()) {
            n1.w.X();
        }
        return pairE;
    }

    private static final Pair<l2.d, androidx.compose.ui.graphics.i0> e(l2.d dVar, long j, n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(1566200684, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.getIconResources (FileIcon.kt:64)");
        }
        Pair<l2.d, androidx.compose.ui.graphics.i0> pair = new Pair<>(dVar, androidx.compose.ui.graphics.i0.m(C0120v.b(j, dVar)));
        if (n1.w.P()) {
            n1.w.X();
        }
        return pair;
    }

    private static final Pair<l2.d, androidx.compose.ui.graphics.i0> f(String str, n1.m mVar, int i) {
        Pair<l2.d, androidx.compose.ui.graphics.i0> pairE;
        if (n1.w.P()) {
            n1.w.Y(-2096392814, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.getParentAssets (FileIcon.kt:47)");
        }
        AttachmentType attachmentTypeEnumValueOfOrDefault$default = AttachmentType.Companion.enumValueOfOrDefault$default(AttachmentType.Companion, zg0.a.a.f(str), (AttachmentType) null, 2, (Object) null);
        z7 z7Var = z7.a;
        int i2 = z7.b;
        zj0.b bVarK = zj0.k.k(z7Var, mVar, i2);
        ChatFeedBranding chatFeed = zj0.k.j(z7Var, mVar, i2).getChatFeed();
        int i3 = a.b[attachmentTypeEnumValueOfOrDefault$default.ordinal()];
        if (i3 == 1) {
            mVar.s(-293822521);
            pairE = e(bVarK.t(mVar, 0), chatFeed.getFileVideo(), mVar, 0);
            mVar.q();
        } else if (i3 == 2) {
            mVar.s(-293819769);
            pairE = e(bVarK.o(mVar, 0), chatFeed.getFileAudio(), mVar, 0);
            mVar.q();
        } else if (i3 != 3) {
            mVar.s(-293814809);
            pairE = e(bVarK.r(mVar, 0), chatFeed.getFileOther(), mVar, 0);
            mVar.q();
        } else {
            mVar.s(-293817049);
            pairE = e(bVarK.s(mVar, 0), chatFeed.getFileIconTxt(), mVar, 0);
            mVar.q();
        }
        if (n1.w.P()) {
            n1.w.X();
        }
        return pairE;
    }
}
