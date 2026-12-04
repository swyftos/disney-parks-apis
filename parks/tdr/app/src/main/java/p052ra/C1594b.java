package p052ra;

import Ua.p;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;

/* JADX INFO: renamed from: ra.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NicknameValidation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lra/b;", "", "<init>", "()V", "LUa/p;", "b", "LUa/p;", "a", "()LUa/p;", "regex", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1594b {
    public static final C1594b a = new C1594b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final p regex = new p(C1321q.v0(C1321q.n("u3040-\\u309F", "uFF65-\\uFF9F|\\u30A0-\\u30FF", "０-\\９|\\Ａ-\\Ｚ", "!-\\~", "①-\\⑳", "Ⅰ-\\Ⅹ", "㍉|\\㌔|\\㌢|\\㍍|\\㌘|\\㌧|\\㌃|\\㌶|\\㍑|\\㍗|\\㌍|\\㌦|\\㌣|\\㌫|\\㍊|\\㌻|\\㎜|\\㎝|\\㎞|\\㎎|\\㎏|\\㏄|\\㎡", "㍻|\\〝|\\〟|\\№|\\㏍|\\℡|\\㊤|\\㊥|\\㊦|\\㊧|\\㊨|\\㈱|\\㈲|\\㈹|\\㍾|\\㍽|\\㍼|\\≒|\\≡|\\∫|\\∮|\\∑|\\√|\\⊥|\\∠|\\∟|\\⊿|\\∵|\\∩|\\∪", "\u3000|\\、|\\。|\\，|\\．|\\・|\\：|\\；|\\？|\\！|\\゛|\\゜|\\´|\\｀|\\¨|\\＾|\\￣|\\＿|\\ヽ|\\ヾ|\\ゝ|\\ゞ|\\〃|\\仝|\\々|\\〆|\\〇|\\ー|\\―|\\‐|\\／|\\＼|\\～|\\∥|\\｜|\\…|\\‥|\\‘|\\’|\\“|\\”|\\（|\\）|\\〔|\\〕|\\［|\\］|\\｛|\\｝|\\〈|\\〉|\\《|\\》|\\「|\\」|\\『|\\』|\\【|\\】|\\＋|\\－|\\±|\\×|\\÷|\\＝|\\≠|\\＜|\\＞|\\≦|\\≧|\\∞|\\∴|\\♂|\\♀|\\°|\\′|\\″|\\℃|\\￥|\\＄|\\￠|\\￡|\\％|\\＃|\\＆|\\＊|\\＠|\\§|\\☆|\\★|\\○|\\●|\\◎|\\◇|\\◆|\\□|\\■|\\△|\\▲|\\▽|\\▼|\\※|\\〒|\\→|\\←|\\↑|\\↓|\\〓|\\∈|\\∋|\\⊆|\\⊇|\\⊂|\\⊃|\\∧|\\∨|\\￢|\\⇒|\\⇔|\\∀|\\∃|\\⌒|\\∂|\\∇|\\≪|\\≫|\\∽|\\∝|\\∬|\\Å|\\‰|\\♯|\\♭|\\♪|\\♡"), "\\|\\", "^[\\", "]+$", 0, null, null, 56, null));

    private C1594b() {
    }

    public final p a() {
        return regex;
    }
}
