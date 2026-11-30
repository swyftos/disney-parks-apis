package ck0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType;
import com.twobigears.audio360.AudioEngine;
import g1.k7;
import g1.u7;
import i2.C0108v;
import k1.d3;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import rk0.ChatFeedBranding;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\r\u0010\f\u001a+\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "mimeType", "contentDescription", "", "b", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Pair;", "Li2/d;", "Landroidx/compose/ui/graphics/i0;", "d", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Lkotlin/Pair;", "f", "painter", "color", "e", "(Li2/d;JLandroidx/compose/runtime/Composer;I)Lkotlin/Pair;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[p003zj0.l1.values().length];
            try {
                iArr[p003zj0.l1.CSV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p003zj0.l1.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p003zj0.l1.EXCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p003zj0.l1.WORD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p003zj0.l1.XML.ordinal()] = 5;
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

    public static final void b(Modifier modifier, final String str, String str2, Composer composer, final int i) {
        int i2;
        final Modifier modifier2;
        final String str3;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        Intrinsics.checkNotNullParameter(str2, "contentDescription");
        Composer composerD = composer.D(-154627712);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(str2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-154627712, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.FileIcon (FileIcon.kt:20)");
            }
            int i3 = i2 >> 3;
            Pair<i2.d, androidx.compose.ui.graphics.i0> pairD = d(str, composerD, i3 & 14);
            modifier2 = modifier;
            str3 = str2;
            k7.d((i2.d) pairD.getFirst(), str3, modifier2, ((androidx.compose.ui.graphics.i0) pairD.getSecond()).z(), composerD, (i3 & 112) | ((i2 << 6) & 896), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            modifier2 = modifier;
            str3 = str2;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.c2
                public final Object invoke(Object obj, Object obj2) {
                    return d2.c(modifier2, str, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Modifier modifier, String str, String str2, int i, Composer composer, int i2) {
        b(modifier, str, str2, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final Pair<i2.d, androidx.compose.ui.graphics.i0> d(String str, Composer composer, int i) {
        Pair<i2.d, androidx.compose.ui.graphics.i0> pairE;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(164082659, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.getIconAssets (FileIcon.kt:32)");
        }
        u7 u7Var = u7.a;
        int i2 = u7.b;
        pk0.b bVarK = pk0.k.k(u7Var, composer, i2);
        ChatFeedBranding chatFeed = pk0.k.j(u7Var, composer, i2).getChatFeed();
        p003zj0.l1 l1VarA = p003zj0.l1.INSTANCE.a(str);
        int i3 = l1VarA != null ? a.a[l1VarA.ordinal()] : -1;
        if (i3 == 1) {
            composer.v(-1230346952);
            pairE = e(bVarK.p(composer, 0), chatFeed.getFileIconCsv(), composer, 0);
            composer.t();
        } else if (i3 == 2) {
            composer.v(-1230344136);
            pairE = e(bVarK.s(composer, 0), chatFeed.getFileIconTxt(), composer, 0);
            composer.t();
        } else if (i3 == 3) {
            composer.v(-1230341286);
            pairE = e(bVarK.q(composer, 0), chatFeed.getFileIconXls(), composer, 0);
            composer.t();
        } else if (i3 == 4) {
            composer.v(-1230338406);
            pairE = e(bVarK.u(composer, 0), chatFeed.getFileIconWord(), composer, 0);
            composer.t();
        } else if (i3 != 5) {
            composer.v(-1230333348);
            pairE = f(str, composer, i & 14);
            composer.t();
        } else {
            composer.v(-1230335560);
            pairE = e(bVarK.v(composer, 0), chatFeed.getFileIconXml(), composer, 0);
            composer.t();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return pairE;
    }

    private static final Pair<i2.d, androidx.compose.ui.graphics.i0> e(i2.d dVar, long j, Composer composer, int i) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1566200684, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.getIconResources (FileIcon.kt:64)");
        }
        Pair<i2.d, androidx.compose.ui.graphics.i0> pair = new Pair<>(dVar, androidx.compose.ui.graphics.i0.l(C0108v.b(j, dVar)));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return pair;
    }

    private static final Pair<i2.d, androidx.compose.ui.graphics.i0> f(String str, Composer composer, int i) {
        Pair<i2.d, androidx.compose.ui.graphics.i0> pairE;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-2096392814, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.getParentAssets (FileIcon.kt:47)");
        }
        AttachmentType attachmentTypeEnumValueOfOrDefault$default = AttachmentType.Companion.enumValueOfOrDefault$default(AttachmentType.Companion, qh0.a.a.f(str), (AttachmentType) null, 2, (Object) null);
        u7 u7Var = u7.a;
        int i2 = u7.b;
        pk0.b bVarK = pk0.k.k(u7Var, composer, i2);
        ChatFeedBranding chatFeed = pk0.k.j(u7Var, composer, i2).getChatFeed();
        int i3 = a.b[attachmentTypeEnumValueOfOrDefault$default.ordinal()];
        if (i3 == 1) {
            composer.v(-293822521);
            pairE = e(bVarK.t(composer, 0), chatFeed.getFileVideo(), composer, 0);
            composer.t();
        } else if (i3 == 2) {
            composer.v(-293819769);
            pairE = e(bVarK.o(composer, 0), chatFeed.getFileAudio(), composer, 0);
            composer.t();
        } else if (i3 != 3) {
            composer.v(-293814809);
            pairE = e(bVarK.r(composer, 0), chatFeed.getFileOther(), composer, 0);
            composer.t();
        } else {
            composer.v(-293817049);
            pairE = e(bVarK.s(composer, 0), chatFeed.getFileIconTxt(), composer, 0);
            composer.t();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return pairE;
    }
}
