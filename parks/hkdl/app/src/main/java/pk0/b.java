package pk0;

import androidx.compose.runtime.Composer;
import j2.q;
import j2.r;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bN\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006R\u0014\u0010!\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0006R\u0014\u0010#\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0006R\u0014\u0010%\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0006R\u0014\u0010'\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0006R\u0014\u0010)\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0006R\u0014\u0010+\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0006R\u0014\u0010-\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0006R\u0014\u0010/\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0006R\u0014\u00101\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0006R\u0014\u00103\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0006R\u0014\u00105\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0006R\u0014\u00107\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0006R\u0014\u00109\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0006R\u0014\u0010;\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0006R\u0014\u0010=\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0006R\u0014\u0010?\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0006R\u0014\u0010A\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u0006R\u0014\u0010C\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0006R\u0014\u0010E\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u0006R\u0014\u0010G\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0006R\u0014\u0010I\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0006R\u0014\u0010K\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u0006R\u0014\u0010M\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0006R\u0014\u0010O\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u0006R\u0014\u0010Q\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0006¨\u0006R"}, d2 = {"Lpk0/b;", "", "<init>", "()V", "Li2/d;", "F", "(Landroidx/compose/runtime/Composer;I)Li2/d;", "send", "a", "add", "L", "userAvatar", "f", "botAvatar", "b", "agentAvatar", "C", "preChatCard", "w", "form", "j", "chevronEnd", "B", "placeholderImage", "m", "error", "G", "share", "l", "download", "x", "jumpTo", "E", "search", "y", "noSearch", "h", "cancel", "k", "delete", "z", "optionsMenu", "i", "check", "J", "statusSending", "K", "statusSent", "I", "statusRead", "H", "statusFailed", "A", "photo", "g", "camera", "n", "file", "e", "bannerConnection", "d", "bannerBusinessHours", "c", "arrowBack", "D", "scrollToBottom", "p", "fileCsv", "v", "fileXml", "u", "fileWord", "s", "fileTxt", "q", "fileExcel", "o", "fileAudio", "t", "fileVideo", "r", "fileOther", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class b {
    @JvmName(name = "getPhoto")
    public i2.d A(Composer composer, int i) {
        composer.v(353316142);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(353316142, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-photo> (SMIIcons.kt:38)");
        }
        i2.d dVarC = b3.d.c(kj0.g.b, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getPlaceholderImage")
    public i2.d B(Composer composer, int i) {
        composer.v(12579702);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(12579702, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-placeholderImage> (SMIIcons.kt:23)");
        }
        i2.d dVarC = b3.d.c(kj0.g.I, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getPreChatCard")
    public i2.d C(Composer composer, int i) {
        composer.v(-1514534788);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1514534788, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-preChatCard> (SMIIcons.kt:20)");
        }
        i2.d dVarC = b3.d.c(kj0.g.E, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getScrollToBottom")
    public i2.d D(Composer composer, int i) {
        composer.v(2004010774);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2004010774, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-scrollToBottom> (SMIIcons.kt:44)");
        }
        i2.d dVarC = b3.d.c(kj0.g.g, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getSearch")
    public i2.d E(Composer composer, int i) {
        composer.v(855954550);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(855954550, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-search> (SMIIcons.kt:28)");
        }
        i2.d dVarC = b3.d.c(kj0.g.h, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getSend")
    public i2.d F(Composer composer, int i) {
        composer.v(-1775829642);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1775829642, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-send> (SMIIcons.kt:15)");
        }
        i2.d dVarC = b3.d.c(kj0.g.i, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getShare")
    public i2.d G(Composer composer, int i) {
        composer.v(104255508);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(104255508, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-share> (SMIIcons.kt:25)");
        }
        i2.d dVarC = b3.d.c(kj0.g.j, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getStatusFailed")
    public i2.d H(Composer composer, int i) {
        composer.v(-1785792938);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1785792938, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-statusFailed> (SMIIcons.kt:37)");
        }
        i2.d dVarC = b3.d.c(kj0.g.t, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getStatusRead")
    public i2.d I(Composer composer, int i) {
        composer.v(-150209930);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-150209930, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-statusRead> (SMIIcons.kt:36)");
        }
        i2.d dVarC = b3.d.c(kj0.g.F, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getStatusSending")
    public i2.d J(Composer composer, int i) {
        composer.v(187562754);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(187562754, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-statusSending> (SMIIcons.kt:34)");
        }
        i2.d dVarC = b3.d.c(kj0.g.G, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getStatusSent")
    public i2.d K(Composer composer, int i) {
        composer.v(2082097974);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2082097974, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-statusSent> (SMIIcons.kt:35)");
        }
        i2.d dVarC = b3.d.c(kj0.g.H, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getUserAvatar")
    public i2.d L(Composer composer, int i) {
        composer.v(-2004157194);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-2004157194, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-userAvatar> (SMIIcons.kt:17)");
        }
        i2.d dVarC = b3.d.c(kj0.g.o, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getAdd")
    public i2.d a(Composer composer, int i) {
        composer.v(-1567384880);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1567384880, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-add> (SMIIcons.kt:16)");
        }
        i2.d dVarC = b3.d.c(kj0.g.l, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getAgentAvatar")
    public i2.d b(Composer composer, int i) {
        composer.v(-830503018);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-830503018, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-agentAvatar> (SMIIcons.kt:19)");
        }
        i2.d dVarC = b3.d.c(kj0.g.m, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getArrowBack")
    public i2.d c(Composer composer, int i) {
        composer.v(1673569778);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1673569778, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-arrowBack> (SMIIcons.kt:43)");
        }
        q qVarG = r.g(d1.a.a(c1.a.a), composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return qVarG;
    }

    @JvmName(name = "getBannerBusinessHours")
    public i2.d d(Composer composer, int i) {
        composer.v(2120505676);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2120505676, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-bannerBusinessHours> (SMIIcons.kt:42)");
        }
        i2.d dVarC = b3.d.c(kj0.g.r, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getBannerConnection")
    public i2.d e(Composer composer, int i) {
        composer.v(1801669302);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1801669302, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-bannerConnection> (SMIIcons.kt:41)");
        }
        i2.d dVarC = b3.d.c(kj0.g.D, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getBotAvatar")
    public i2.d f(Composer composer, int i) {
        composer.v(1143789330);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1143789330, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-botAvatar> (SMIIcons.kt:18)");
        }
        i2.d dVarC = b3.d.c(kj0.g.n, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getCamera")
    public i2.d g(Composer composer, int i) {
        composer.v(-48647722);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-48647722, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-camera> (SMIIcons.kt:39)");
        }
        i2.d dVarC = b3.d.c(kj0.g.k, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getCancel")
    public i2.d h(Composer composer, int i) {
        composer.v(-502387658);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-502387658, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-cancel> (SMIIcons.kt:30)");
        }
        i2.d dVarC = b3.d.c(kj0.g.c, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getCheck")
    public i2.d i(Composer composer, int i) {
        composer.v(-282710270);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-282710270, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-check> (SMIIcons.kt:33)");
        }
        i2.d dVarC = b3.d.c(kj0.g.q, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getChevronEnd")
    public i2.d j(Composer composer, int i) {
        composer.v(-1306806410);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1306806410, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-chevronEnd> (SMIIcons.kt:22)");
        }
        i2.d dVarC = b3.d.c(kj0.g.p, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getDelete")
    public i2.d k(Composer composer, int i) {
        composer.v(1748354838);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1748354838, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-delete> (SMIIcons.kt:31)");
        }
        i2.d dVarC = b3.d.c(kj0.g.d, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getDownload")
    public i2.d l(Composer composer, int i) {
        composer.v(882013046);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(882013046, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-download> (SMIIcons.kt:26)");
        }
        i2.d dVarC = b3.d.c(kj0.g.e, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getError")
    public i2.d m(Composer composer, int i) {
        composer.v(-1053125374);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1053125374, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-error> (SMIIcons.kt:24)");
        }
        i2.d dVarC = b3.d.c(kj0.g.s, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getFile")
    public i2.d n(Composer composer, int i) {
        composer.v(1689067510);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1689067510, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-file> (SMIIcons.kt:40)");
        }
        i2.d dVarC = b3.d.c(kj0.g.a, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getFileAudio")
    public i2.d o(Composer composer, int i) {
        composer.v(124048670);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(124048670, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileAudio> (SMIIcons.kt:50)");
        }
        i2.d dVarC = b3.d.c(kj0.g.u, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getFileCsv")
    public i2.d p(Composer composer, int i) {
        composer.v(-436776386);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-436776386, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileCsv> (SMIIcons.kt:45)");
        }
        i2.d dVarC = b3.d.c(kj0.g.v, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getFileExcel")
    public i2.d q(Composer composer, int i) {
        composer.v(-778031332);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-778031332, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileExcel> (SMIIcons.kt:49)");
        }
        i2.d dVarC = b3.d.c(kj0.g.w, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getFileOther")
    public i2.d r(Composer composer, int i) {
        composer.v(2050441258);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2050441258, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileOther> (SMIIcons.kt:52)");
        }
        i2.d dVarC = b3.d.c(kj0.g.x, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getFileTxt")
    public i2.d s(Composer composer, int i) {
        composer.v(-1191529366);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1191529366, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileTxt> (SMIIcons.kt:48)");
        }
        i2.d dVarC = b3.d.c(kj0.g.y, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getFileVideo")
    public i2.d t(Composer composer, int i) {
        composer.v(1076902548);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1076902548, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileVideo> (SMIIcons.kt:51)");
        }
        i2.d dVarC = b3.d.c(kj0.g.z, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getFileWord")
    public i2.d u(Composer composer, int i) {
        composer.v(-473825738);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-473825738, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileWord> (SMIIcons.kt:47)");
        }
        i2.d dVarC = b3.d.c(kj0.g.A, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getFileXml")
    public i2.d v(Composer composer, int i) {
        composer.v(1576061340);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1576061340, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileXml> (SMIIcons.kt:46)");
        }
        i2.d dVarC = b3.d.c(kj0.g.B, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getForm")
    public i2.d w(Composer composer, int i) {
        composer.v(-1528385290);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1528385290, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-form> (SMIIcons.kt:21)");
        }
        i2.d dVarC = b3.d.c(kj0.g.C, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getJumpTo")
    public i2.d x(Composer composer, int i) {
        composer.v(385880406);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(385880406, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-jumpTo> (SMIIcons.kt:27)");
        }
        i2.d dVarC = b3.d.c(kj0.g.f, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getNoSearch")
    public i2.d y(Composer composer, int i) {
        composer.v(217219094);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(217219094, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-noSearch> (SMIIcons.kt:29)");
        }
        i2.d dVarC = b3.d.c(kj0.g.J, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }

    @JvmName(name = "getOptionsMenu")
    public i2.d z(Composer composer, int i) {
        composer.v(329515736);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(329515736, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-optionsMenu> (SMIIcons.kt:32)");
        }
        i2.d dVarC = b3.d.c(kj0.g.K, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return dVarC;
    }
}
