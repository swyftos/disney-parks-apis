package sl0;

import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import m2.q;
import m2.r;
import n1.m;
import n1.w;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bN\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006R\u0014\u0010!\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0006R\u0014\u0010#\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0006R\u0014\u0010%\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0006R\u0014\u0010'\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0006R\u0014\u0010)\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0006R\u0014\u0010+\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0006R\u0014\u0010-\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0006R\u0014\u0010/\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0006R\u0014\u00101\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0006R\u0014\u00103\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0006R\u0014\u00105\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0006R\u0014\u00107\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0006R\u0014\u00109\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0006R\u0014\u0010;\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0006R\u0014\u0010=\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0006R\u0014\u0010?\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0006R\u0014\u0010A\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u0006R\u0014\u0010C\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0006R\u0014\u0010E\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u0006R\u0014\u0010G\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0006R\u0014\u0010I\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0006R\u0014\u0010K\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u0006R\u0014\u0010M\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0006R\u0014\u0010O\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u0006R\u0014\u0010Q\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0006¨\u0006R"}, d2 = {"Lsl0/b;", "", "<init>", "()V", "Ll2/d;", "F", "(Ln1/m;I)Ll2/d;", "send", "a", "add", "L", "userAvatar", "f", "botAvatar", "b", "agentAvatar", "C", "preChatCard", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "form", "j", "chevronEnd", "B", "placeholderImage", "m", "error", "G", "share", "l", "download", "x", "jumpTo", "E", "search", "y", "noSearch", "h", "cancel", "k", "delete", "z", "optionsMenu", "i", ExternalParsersConfigReaderMetKeys.CHECK_TAG, "J", "statusSending", "K", "statusSent", "I", "statusRead", "H", "statusFailed", "A", "photo", "g", "camera", "n", "file", "e", "bannerConnection", "d", "bannerBusinessHours", "c", "arrowBack", "D", "scrollToBottom", "p", "fileCsv", "v", "fileXml", "u", "fileWord", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "fileTxt", "q", "fileExcel", "o", "fileAudio", "t", "fileVideo", "r", "fileOther", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class b {
    @JvmName(name = "getPhoto")
    @NotNull
    public l2.d A(@Nullable m mVar, int i) {
        mVar.s(353316142);
        if (w.P()) {
            w.Y(353316142, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-photo> (SMIIcons.kt:38)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_attach_photo, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getPlaceholderImage")
    @NotNull
    public l2.d B(@Nullable m mVar, int i) {
        mVar.s(12579702);
        if (w.P()) {
            w.Y(12579702, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-placeholderImage> (SMIIcons.kt:23)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_image_icon, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getPreChatCard")
    @NotNull
    public l2.d C(@Nullable m mVar, int i) {
        mVar.s(-1514534788);
        if (w.P()) {
            w.Y(-1514534788, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-preChatCard> (SMIIcons.kt:20)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_pre_chat_receipt, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getScrollToBottom")
    @NotNull
    public l2.d D(@Nullable m mVar, int i) {
        mVar.s(2004010774);
        if (w.P()) {
            w.Y(2004010774, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-scrollToBottom> (SMIIcons.kt:44)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_scroll_to_bottom, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getSearch")
    @NotNull
    public l2.d E(@Nullable m mVar, int i) {
        mVar.s(855954550);
        if (w.P()) {
            w.Y(855954550, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-search> (SMIIcons.kt:28)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_search, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getSend")
    @NotNull
    public l2.d F(@Nullable m mVar, int i) {
        mVar.s(-1775829642);
        if (w.P()) {
            w.Y(-1775829642, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-send> (SMIIcons.kt:15)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_send, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getShare")
    @NotNull
    public l2.d G(@Nullable m mVar, int i) {
        mVar.s(104255508);
        if (w.P()) {
            w.Y(104255508, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-share> (SMIIcons.kt:25)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_share, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getStatusFailed")
    @NotNull
    public l2.d H(@Nullable m mVar, int i) {
        mVar.s(-1785792938);
        if (w.P()) {
            w.Y(-1785792938, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-statusFailed> (SMIIcons.kt:37)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_failed, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getStatusRead")
    @NotNull
    public l2.d I(@Nullable m mVar, int i) {
        mVar.s(-150209930);
        if (w.P()) {
            w.Y(-150209930, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-statusRead> (SMIIcons.kt:36)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_read, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getStatusSending")
    @NotNull
    public l2.d J(@Nullable m mVar, int i) {
        mVar.s(187562754);
        if (w.P()) {
            w.Y(187562754, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-statusSending> (SMIIcons.kt:34)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_sending, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getStatusSent")
    @NotNull
    public l2.d K(@Nullable m mVar, int i) {
        mVar.s(2082097974);
        if (w.P()) {
            w.Y(2082097974, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-statusSent> (SMIIcons.kt:35)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_sent, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getUserAvatar")
    @NotNull
    public l2.d L(@Nullable m mVar, int i) {
        mVar.s(-2004157194);
        if (w.P()) {
            w.Y(-2004157194, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-userAvatar> (SMIIcons.kt:17)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_avatar_user, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getAdd")
    @NotNull
    public l2.d a(@Nullable m mVar, int i) {
        mVar.s(-1567384880);
        if (w.P()) {
            w.Y(-1567384880, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-add> (SMIIcons.kt:16)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_add, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getAgentAvatar")
    @NotNull
    public l2.d b(@Nullable m mVar, int i) {
        mVar.s(-830503018);
        if (w.P()) {
            w.Y(-830503018, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-agentAvatar> (SMIIcons.kt:19)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_avatar_agent, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getArrowBack")
    @NotNull
    public l2.d c(@Nullable m mVar, int i) {
        mVar.s(1673569778);
        if (w.P()) {
            w.Y(1673569778, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-arrowBack> (SMIIcons.kt:43)");
        }
        q qVarG = r.g(f1.a.a(d1.b.a), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return qVarG;
    }

    @JvmName(name = "getBannerBusinessHours")
    @NotNull
    public l2.d d(@Nullable m mVar, int i) {
        mVar.s(2120505676);
        if (w.P()) {
            w.Y(2120505676, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-bannerBusinessHours> (SMIIcons.kt:42)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_clock, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getBannerConnection")
    @NotNull
    public l2.d e(@Nullable m mVar, int i) {
        mVar.s(1801669302);
        if (w.P()) {
            w.Y(1801669302, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-bannerConnection> (SMIIcons.kt:41)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_offline, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getBotAvatar")
    @NotNull
    public l2.d f(@Nullable m mVar, int i) {
        mVar.s(1143789330);
        if (w.P()) {
            w.Y(1143789330, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-botAvatar> (SMIIcons.kt:18)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_avatar_bot, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getCamera")
    @NotNull
    public l2.d g(@Nullable m mVar, int i) {
        mVar.s(-48647722);
        if (w.P()) {
            w.Y(-48647722, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-camera> (SMIIcons.kt:39)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_take_photo, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getCancel")
    @NotNull
    public l2.d h(@Nullable m mVar, int i) {
        mVar.s(-502387658);
        if (w.P()) {
            w.Y(-502387658, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-cancel> (SMIIcons.kt:30)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_cancel, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getCheck")
    @NotNull
    public l2.d i(@Nullable m mVar, int i) {
        mVar.s(-282710270);
        if (w.P()) {
            w.Y(-282710270, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-check> (SMIIcons.kt:33)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_check, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getChevronEnd")
    @NotNull
    public l2.d j(@Nullable m mVar, int i) {
        mVar.s(-1306806410);
        if (w.P()) {
            w.Y(-1306806410, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-chevronEnd> (SMIIcons.kt:22)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_chevron_right, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getDelete")
    @NotNull
    public l2.d k(@Nullable m mVar, int i) {
        mVar.s(1748354838);
        if (w.P()) {
            w.Y(1748354838, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-delete> (SMIIcons.kt:31)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_delete, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getDownload")
    @NotNull
    public l2.d l(@Nullable m mVar, int i) {
        mVar.s(882013046);
        if (w.P()) {
            w.Y(882013046, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-download> (SMIIcons.kt:26)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_download, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getError")
    @NotNull
    public l2.d m(@Nullable m mVar, int i) {
        mVar.s(-1053125374);
        if (w.P()) {
            w.Y(-1053125374, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-error> (SMIIcons.kt:24)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_error, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getFile")
    @NotNull
    public l2.d n(@Nullable m mVar, int i) {
        mVar.s(1689067510);
        if (w.P()) {
            w.Y(1689067510, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-file> (SMIIcons.kt:40)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_attach_file, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getFileAudio")
    @NotNull
    public l2.d o(@Nullable m mVar, int i) {
        mVar.s(124048670);
        if (w.P()) {
            w.Y(124048670, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileAudio> (SMIIcons.kt:50)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_file_audio, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getFileCsv")
    @NotNull
    public l2.d p(@Nullable m mVar, int i) {
        mVar.s(-436776386);
        if (w.P()) {
            w.Y(-436776386, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileCsv> (SMIIcons.kt:45)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_file_csv, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getFileExcel")
    @NotNull
    public l2.d q(@Nullable m mVar, int i) {
        mVar.s(-778031332);
        if (w.P()) {
            w.Y(-778031332, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileExcel> (SMIIcons.kt:49)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_file_excel, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getFileOther")
    @NotNull
    public l2.d r(@Nullable m mVar, int i) {
        mVar.s(2050441258);
        if (w.P()) {
            w.Y(2050441258, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileOther> (SMIIcons.kt:52)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_file_other, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getFileTxt")
    @NotNull
    public l2.d s(@Nullable m mVar, int i) {
        mVar.s(-1191529366);
        if (w.P()) {
            w.Y(-1191529366, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileTxt> (SMIIcons.kt:48)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_file_txt, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getFileVideo")
    @NotNull
    public l2.d t(@Nullable m mVar, int i) {
        mVar.s(1076902548);
        if (w.P()) {
            w.Y(1076902548, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileVideo> (SMIIcons.kt:51)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_file_video, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getFileWord")
    @NotNull
    public l2.d u(@Nullable m mVar, int i) {
        mVar.s(-473825738);
        if (w.P()) {
            w.Y(-473825738, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileWord> (SMIIcons.kt:47)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_file_word, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getFileXml")
    @NotNull
    public l2.d v(@Nullable m mVar, int i) {
        mVar.s(1576061340);
        if (w.P()) {
            w.Y(1576061340, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-fileXml> (SMIIcons.kt:46)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_file_xml, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getForm")
    @NotNull
    public l2.d w(@Nullable m mVar, int i) {
        mVar.s(-1528385290);
        if (w.P()) {
            w.Y(-1528385290, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-form> (SMIIcons.kt:21)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_icon_form, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getJumpTo")
    @NotNull
    public l2.d x(@Nullable m mVar, int i) {
        mVar.s(385880406);
        if (w.P()) {
            w.Y(385880406, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-jumpTo> (SMIIcons.kt:27)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_action_jump_to, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getNoSearch")
    @NotNull
    public l2.d y(@Nullable m mVar, int i) {
        mVar.s(217219094);
        if (w.P()) {
            w.Y(217219094, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-noSearch> (SMIIcons.kt:29)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_no_search_results, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }

    @JvmName(name = "getOptionsMenu")
    @NotNull
    public l2.d z(@Nullable m mVar, int i) {
        mVar.s(329515736);
        if (w.P()) {
            w.Y(329515736, i, -1, "com.salesforce.android.smi.ui.internal.theme.SMIIcons.<get-optionsMenu> (SMIIcons.kt:32)");
        }
        l2.d dVarC = e3.d.c(nk0.g.smi_options_menu_icon, mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return dVarC;
    }
}
