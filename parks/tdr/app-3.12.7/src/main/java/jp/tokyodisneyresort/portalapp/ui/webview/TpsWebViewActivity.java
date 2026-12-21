package jp.tokyodisneyresort.portalapp.ui.webview;

import A8.b;
import C8.User;
import H8.p0;
import L7.RecommendGoodsAuthentication;
import L7.y0;
import Q7.f;
import Ua.p;
import Ua.s;
import Y7.LoginSession;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import androidx.view.B;
import com.disney.id.android.Guest;
import com.disney.id.android.OneIDError;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import com.google.android.gms.maps.model.LatLng;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity;
import jp.tokyodisneyresort.portalapp.ui.tpsticketselect.TpsTicketSelectActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.n0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p168m9.C4535e;
import p243s7.U;
import p246sa.n;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.r;
import p283v8.t;
import p285va.C5399t;
import p285va.D;
import p285va.P0;
import p296w8.C5568o4;
import p296w8.Q4;
import p311xa.A0;
import p311xa.Z0;
import p311xa.n1;
import p311xa.v1;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;

/* JADX INFO: compiled from: TpsWebViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ä\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0003iå\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J'\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\nJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0005J'\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010!J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0005J7\u00100\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\u0005J\u0017\u00105\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\nJ\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\u0005J\u0017\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\nJ\u000f\u00109\u001a\u00020\bH\u0002¢\u0006\u0004\b9\u0010\u0005J'\u0010<\u001a\u00020\b2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b<\u0010!J\u0019\u0010?\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010=H\u0014¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020AH\u0014¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\bH\u0014¢\u0006\u0004\bE\u0010\u0005J\u000f\u0010F\u001a\u00020\bH\u0014¢\u0006\u0004\bF\u0010\u0005J\u000f\u0010G\u001a\u00020\bH\u0014¢\u0006\u0004\bG\u0010\u0005J)\u0010L\u001a\u00020\b2\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020H2\b\u0010K\u001a\u0004\u0018\u00010AH\u0014¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010\u0005J\u0011\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\bH\u0016¢\u0006\u0004\bR\u0010\u0005J3\u0010W\u001a\u00020\b2\u0006\u0010S\u001a\u00020H2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060T2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00060TH\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\bH\u0016¢\u0006\u0004\bY\u0010\u0005J\u000f\u0010Z\u001a\u00020\bH\u0016¢\u0006\u0004\bZ\u0010\u0005J\u000f\u0010[\u001a\u00020\bH\u0016¢\u0006\u0004\b[\u0010\u0005J\u000f\u0010\\\u001a\u00020\bH\u0016¢\u0006\u0004\b\\\u0010\u0005J7\u0010`\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010]\u001a\u00020H2\u0006\u0010^\u001a\u00020H2\u0006\u0010_\u001a\u00020\u0006H\u0016¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\bH\u0016¢\u0006\u0004\bb\u0010\u0005J\u000f\u0010c\u001a\u00020\bH\u0016¢\u0006\u0004\bc\u0010\u0005J\u000f\u0010d\u001a\u00020\bH\u0016¢\u0006\u0004\bd\u0010\u0005J\u000f\u0010e\u001a\u00020\bH\u0016¢\u0006\u0004\be\u0010\u0005J\u001f\u0010g\u001a\u00020\b2\u0006\u0010f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bg\u0010!J\u000f\u0010h\u001a\u00020\bH\u0016¢\u0006\u0004\bh\u0010\u0005J\u000f\u0010i\u001a\u00020\bH\u0016¢\u0006\u0004\bi\u0010\u0005J\u0017\u0010k\u001a\u00020\b2\u0006\u0010K\u001a\u00020jH\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\b2\u0006\u0010K\u001a\u00020jH\u0016¢\u0006\u0004\bm\u0010lJ\u0017\u0010o\u001a\u00020\b2\u0006\u0010K\u001a\u00020nH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\b2\u0006\u0010K\u001a\u00020nH\u0016¢\u0006\u0004\bq\u0010pR\u001b\u0010v\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010s\u001a\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010s\u001a\u0004\by\u0010zR\u001c\u0010\u0080\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010s\u001a\u0004\b~\u0010\u007fR \u0010\u0085\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010s\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001d\u0010\u0087\u0001\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\bY\u0010s\u001a\u0005\b\u0086\u0001\u0010uR \u0010\u008c\u0001\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0089\u0001\u0010s\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R*\u0010\u0094\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010\u009c\u0001\u001a\u00030\u0095\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R*\u0010¤\u0001\u001a\u00030\u009d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R*\u0010¬\u0001\u001a\u00030¥\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R7\u0010µ\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010\u00ad\u00018\u0006@\u0006X\u0087.¢\u0006\u001e\n\u0005\bW\u0010¯\u0001\u0012\u0005\b´\u0001\u0010\u0005\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R*\u0010½\u0001\u001a\u00030¶\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R!\u0010Á\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¾\u0001\u0010s\u001a\u0006\b¿\u0001\u0010À\u0001R!\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÂ\u0001\u0010s\u001a\u0006\bÃ\u0001\u0010À\u0001R!\u0010Ç\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÅ\u0001\u0010s\u001a\u0006\bÆ\u0001\u0010À\u0001R\u001f\u0010Ë\u0001\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÈ\u0001\u0010s\u001a\u0006\bÉ\u0001\u0010Ê\u0001R!\u0010Î\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÌ\u0001\u0010s\u001a\u0006\bÍ\u0001\u0010À\u0001R!\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÏ\u0001\u0010s\u001a\u0006\bÐ\u0001\u0010À\u0001R!\u0010Ô\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÒ\u0001\u0010s\u001a\u0006\bÓ\u0001\u0010À\u0001R\u001f\u0010\r\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\bg\u0010s\u001a\u0006\bÕ\u0001\u0010À\u0001R \u0010\u000e\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÖ\u0001\u0010s\u001a\u0006\b×\u0001\u0010À\u0001R\"\u0010Ü\u0001\u001a\u0005\u0018\u00010Ø\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÙ\u0001\u0010s\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u0018\u0010Þ\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÝ\u0001\u0010WR\u0017\u0010ß\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010WR\u0017\u0010à\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010WR\u0017\u0010á\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010WR\u0018\u0010ã\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bâ\u0001\u0010W¨\u0006æ\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebViewActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView$c;", "Ljp/tokyodisneyresort/portalapp/utils/j0;", "<init>", "()V", "", "url", "Lza/G;", "y7", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "uri", "digestId", "digestPassword", "Lza/q;", "Q5", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Lza/q;", "x7", "decoded", "s6", "e7", "c7", "cid", "ctoken", "refreshToken", "O6", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "errorStatus", "K6", "lat", "lng", "Y6", "(Ljava/lang/String;Ljava/lang/String;)V", "W6", "", "isLoggedIn", "M6", "(ZLjava/lang/String;Ljava/lang/String;)V", "ticketNo", "encryptTicketNo", "l7", "n7", "osType", "osVersion", "deviceName", "appVersion", "language", "u6", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "I6", "G6", "p6", "U6", "a7", "qrCode", "S6", "Q6", "swId", "accessToken", "K5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onStart", "onStop", "onDestroy", "", "requestCode", "resultCode", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "w0", "codeType", "", "locationCodes", "productNames", "Z", "(I[Ljava/lang/String;[Ljava/lang/String;)V", "I", "u0", "e", "p", "payment", "settlementAmount", "settlementDate", "T0", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "E", "c", "R", "u", "message", "q0", "F0", "a", "Lcom/disney/id/android/TokenCallbackData;", "k", "(Lcom/disney/id/android/TokenCallbackData;)V", "M0", "Lcom/disney/id/android/UpdateProfileCallbackData;", "v0", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "S", "Landroid/widget/RelativeLayout;", "Lza/k;", "S5", "()Landroid/widget/RelativeLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "F", "f6", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "toolbar", "Landroid/widget/ProgressBar;", "G", "b6", "()Landroid/widget/ProgressBar;", "progressBar", "Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView;", "H", "j6", "()Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView;", "webView", "X5", "errorContent", "Landroid/widget/Button;", "J", "d6", "()Landroid/widget/Button;", "retry", "Ljp/tokyodisneyresort/portalapp/flux/stores/TpsWebViewScreenStore;", "V", "Ljp/tokyodisneyresort/portalapp/flux/stores/TpsWebViewScreenStore;", "e6", "()Ljp/tokyodisneyresort/portalapp/flux/stores/TpsWebViewScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/TpsWebViewScreenStore;)V", "store", "Lw8/o4;", "W", "Lw8/o4;", "O5", "()Lw8/o4;", "setActionCreator", "(Lw8/o4;)V", "actionCreator", "Lv8/d;", "X", "Lv8/d;", "W5", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lw8/Q4;", "Y", "Lw8/Q4;", "i6", "()Lw8/Q4;", "setUserActionCreator", "(Lw8/Q4;)V", "userActionCreator", "Lv8/r;", "LC8/P;", "Lv8/r;", "P5", "()Lv8/r;", "setAsyncUserDispatcher", "(Lv8/r;)V", "getAsyncUserDispatcher$annotations", "asyncUserDispatcher", "LQ7/f;", "i0", "LQ7/f;", "Y5", "()LQ7/f;", "setFacilityLogic", "(LQ7/f;)V", "facilityLogic", "j0", "a6", "()Ljava/lang/String;", "keyword", "k0", "R5", "barcode", "l0", "T5", "deepLinkQuery", "m0", "k6", "()Z", "isPurchaseHistory", "n0", "c6", "recommendGoodsUrl", "o0", "g6", "tpsToken", "p0", "Z5", "itemCode", "U5", "r0", "V5", "Lsa/n;", "s0", "h6", "()Lsa/n;", "transitionType", "t0", "shouldShowErrorContent", "isFinishedLoading", "isShowFirstCloseButton", "hasPurchased", "x0", "hasPassedHome", "y0", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TpsWebViewActivity extends p0 implements TpsWebView.c, InterfaceC4379j0 {

    /* JADX INFO: renamed from: y0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    @a
    public TpsWebViewScreenStore store;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    @a
    public C5568o4 actionCreator;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @a
    public Q4 userActionCreator;

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    @a
    public r<User> asyncUserDispatcher;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    @a
    public f facilityLogic;

    /* JADX INFO: renamed from: t0, reason: collision with root package name and from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: u0, reason: collision with root package name and from kotlin metadata */
    private boolean isFinishedLoading;

    /* JADX INFO: renamed from: v0, reason: collision with root package name and from kotlin metadata */
    private boolean isShowFirstCloseButton;

    /* JADX INFO: renamed from: w0, reason: collision with root package name and from kotlin metadata */
    private boolean hasPurchased;

    /* JADX INFO: renamed from: x0, reason: collision with root package name and from kotlin metadata */
    private boolean hasPassedHome;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final k container = C4382l.d(this, R$id.container);

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k toolbar = C4382l.d(this, R$id.toolbar);

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final k progressBar = C4382l.d(this, R$id.progress_bar);

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final k webView = C4382l.d(this, R$id.web_view);

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k errorContent = C4382l.d(this, R$id.error_content);

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k retry = C4382l.d(this, R$id.retry);

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private final k keyword = l.a(new Ka.a() { // from class: va.c0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.n6(this.f57582a);
        }
    });

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private final k barcode = l.a(new Ka.a() { // from class: va.d0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.G5(this.f57585a);
        }
    });

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private final k deepLinkQuery = l.a(new Ka.a() { // from class: va.e0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.H5(this.f57587a);
        }
    });

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private final k isPurchaseHistory = l.a(new Ka.a() { // from class: va.f0
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(TpsWebViewActivity.l6(this.f57590a));
        }
    });

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private final k recommendGoodsUrl = l.a(new Ka.a() { // from class: va.g0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.p7(this.f57593a);
        }
    });

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private final k tpsToken = l.a(new Ka.a() { // from class: va.h0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.F7(this.f57596a);
        }
    });

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final k itemCode = l.a(new Ka.a() { // from class: va.i0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.m6(this.f57598a);
        }
    });

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    private final k digestId = l.a(new Ka.a() { // from class: va.j0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.I5(this.f57602a);
        }
    });

    /* JADX INFO: renamed from: r0, reason: collision with root package name and from kotlin metadata */
    private final k digestPassword = l.a(new Ka.a() { // from class: va.k0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.J5(this.f57605a);
        }
    });

    /* JADX INFO: renamed from: s0, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: va.l0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.G7(this.f57608a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TpsWebViewActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\fJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\bJ-\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0014\u0010 \u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010!\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0014\u0010\"\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010#\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001cR\u0014\u0010$\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0014\u0010%\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u0014\u0010&\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0014\u0010'\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001cR\u0014\u0010(\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u0014\u0010)\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u001cR\u0014\u0010*\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u001cR\u0014\u0010,\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u0010/\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010-R\u0014\u00101\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010-R\u0014\u00102\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010-R\u0014\u00103\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010-¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "d", "(Landroid/content/Context;)Landroid/content/Intent;", "", "keyword", "g", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "barcodeValue", "a", "deepLinkQuery", "c", "e", "tpsToken", "articleUrl", "LL7/n0;", "recommendGoodsAuthentication", "f", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LL7/n0;)Landroid/content/Intent;", "itemCode", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "KEY_KEYWORD", "Ljava/lang/String;", "KEY_BARCODE_VALUE", "KEY_DEEP_LINK_QUERY", "KEY_PURCHASE_HISTORY_FLAG", "KEY_RECOMMEND_GOODS_URL", "KEY_TPS_TOKEN", "KEY_ITEM_CODE", "KEY_DIGEST_ID", "KEY_DIGEST_PASSWORD", "KEY_TRANSITION_TYPE", "REGEX_PATTERN_SHOPPING", "REGEX_PATTERN_SHOPPING_PURCHASE", "REGEX_PATTERN_IMAGE", "REGEX_PATTERN_OLC_FAIL_OVER", "JS_TYPE_SHOW_ADDRESS_EDIT", "", "REQUEST_CODE_BARCODE_SCAN", "I", "REQUEST_CODE_USER_INFO_EDIT", "REQUEST_CODE_CREDIT_CARD_EDIT", "REQUEST_CODE_LOGIN", "REQUEST_CODE_TICKET_SELECT", "REQUEST_CODE_SHARE", "REQUEST_CODE_QRCODE_SCAN", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, String barcodeValue) {
            C4448t.f(context, "context");
            C4448t.f(barcodeValue, "barcodeValue");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_barcode_value", barcodeValue);
            return intent;
        }

        public final Intent b(Context context, String tpsToken, String itemCode) {
            C4448t.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_tps_token", tpsToken);
            intent.putExtra("key_item_code", itemCode);
            return intent;
        }

        public final Intent c(Context context, String deepLinkQuery) {
            C4448t.f(context, "context");
            C4448t.f(deepLinkQuery, "deepLinkQuery");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_deep_link_query", deepLinkQuery);
            return intent;
        }

        public final Intent d(Context context) {
            C4448t.f(context, "context");
            return new Intent(context, (Class<?>) TpsWebViewActivity.class);
        }

        public final Intent e(Context context) {
            C4448t.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_purchase_history_flag", true);
            return intent;
        }

        public final Intent f(Context context, String tpsToken, String articleUrl, RecommendGoodsAuthentication recommendGoodsAuthentication) {
            C4448t.f(context, "context");
            C4448t.f(tpsToken, "tpsToken");
            C4448t.f(articleUrl, "articleUrl");
            C4448t.f(recommendGoodsAuthentication, "recommendGoodsAuthentication");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_recommend_goods_url", articleUrl);
            intent.putExtra("key_digest_id", recommendGoodsAuthentication.getId());
            intent.putExtra("key_digest_password", recommendGoodsAuthentication.getPassword());
            intent.putExtra("key_tps_token", tpsToken);
            intent.putExtra("key_transition_type", n.c.f51690b);
            return intent;
        }

        public final Intent g(Context context, String keyword) {
            C4448t.f(context, "context");
            C4448t.f(keyword, "keyword");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_keyword", keyword);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TpsWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebViewActivity$b;", "Lcom/disney/id/android/Q;", "", "jsBridgeType", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebViewActivity;Ljava/lang/String;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b implements Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String jsBridgeType;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TpsWebViewActivity f46743b;

        public b(TpsWebViewActivity tpsWebViewActivity, String jsBridgeType) {
            C4448t.f(jsBridgeType, "jsBridgeType");
            this.f46743b = tpsWebViewActivity;
            this.jsBridgeType = jsBridgeType;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.disney.id.android.Q
        public void a(P state) {
            C4448t.f(state, "state");
            if (state == P.PermanentFailure || state == P.Initializing) {
                if (C4448t.a(this.jsBridgeType, "js_type_show_address_edit")) {
                    this.f46743b.p6();
                }
                TpsWebViewActivity tpsWebViewActivity = this.f46743b;
                FragmentManager supportFragmentManager = tpsWebViewActivity.getSupportFragmentManager();
                C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                tpsWebViewActivity.E7(tpsWebViewActivity, supportFragmentManager);
            }
        }

        public /* synthetic */ b(TpsWebViewActivity tpsWebViewActivity, String str, int i10, C4440k c4440k) {
            this(tpsWebViewActivity, (i10 & 1) != 0 ? "" : str);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TpsWebViewActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TpsWebViewActivity.this.j6().reload();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A6(TpsWebViewActivity tpsWebViewActivity, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/pdf", "application/x-pdf"});
        tpsWebViewActivity.startActivity(intent);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A7(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.o6(tpsWebViewActivity, tpsWebViewActivity.W2());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B6(Uri uri, TpsWebViewActivity tpsWebViewActivity) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "text/html");
        tpsWebViewActivity.startActivity(intent);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B7(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.startActivityForResult(jp.tokyodisneyresort.portalapp.ui.login.a.INSTANCE.a(tpsWebViewActivity), 1003);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C6(TpsWebViewActivity tpsWebViewActivity, int i10, int i11) {
        tpsWebViewActivity.b6().setVisibility(i10 < i11 ? 0 : 8);
        tpsWebViewActivity.b6().setProgress(i10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C7(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.K6(TpsWebView.a.CANCEL.getCode());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D6(TpsWebViewActivity tpsWebViewActivity, String title) {
        C4448t.f(title, "title");
        tpsWebViewActivity.f6().setTitle(title);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D7(boolean z10, TpsWebViewActivity tpsWebViewActivity, String[] strArr) {
        if (!z10) {
            tpsWebViewActivity.c7();
        } else {
            tpsWebViewActivity.startActivity(DetailMapActivity.Companion.h(DetailMapActivity.INSTANCE, tpsWebViewActivity, strArr, null, 4, null));
            tpsWebViewActivity.e7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E6(TpsWebViewActivity tpsWebViewActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.close) {
            return false;
        }
        tpsWebViewActivity.x7();
        tpsWebViewActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F6(TpsWebViewActivity tpsWebViewActivity, B addCallback) {
        C4448t.f(addCallback, "$this$addCallback");
        if (tpsWebViewActivity.hasPurchased) {
            return G.f62060a;
        }
        if (tpsWebViewActivity.j6().canGoBack()) {
            tpsWebViewActivity.j6().goBack();
        } else {
            tpsWebViewActivity.finish();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String F7(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_tps_token");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String G5(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_barcode_value");
    }

    private final void G6() {
        String string = getString(R$string.tps_callback_on_credit_card_edit_failed);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.S
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.H6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n G7(TpsWebViewActivity tpsWebViewActivity) {
        Serializable serializableExtra = tpsWebViewActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String H5(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_deep_link_query");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String I5(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_digest_id");
    }

    private final void I6() {
        String string = getString(R$string.tps_callback_on_credit_card_edit_succeeded);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.Q
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.J6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String J5(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_digest_password");
    }

    private final void K5(String swId, String accessToken) {
        final String string = (accessToken == null || accessToken.length() == 0 || swId == null || swId.length() == 0) ? getString(R$string.api_callback_on_request_access_token_failed) : getString(R$string.api_callback_on_request_access_token_succeeded, swId, accessToken);
        C4448t.c(string);
        j6().post(new Runnable() { // from class: va.A0
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.M5(this.f57489a, string);
            }
        });
    }

    private final void K6(String errorStatus) {
        String string = getString(R$string.tps_callback_on_login_failed, errorStatus);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.Y
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.L6((String) obj);
            }
        });
    }

    static /* synthetic */ void L5(TpsWebViewActivity tpsWebViewActivity, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        tpsWebViewActivity.K5(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M5(TpsWebViewActivity tpsWebViewActivity, String str) {
        tpsWebViewActivity.j6().evaluateJavascript(str, new ValueCallback() { // from class: va.E0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.N5((String) obj);
            }
        });
    }

    private final void M6(boolean isLoggedIn, String cid, String ctoken) {
        String string = getString(R$string.tps_callback_on_login_status_received, Boolean.valueOf(isLoggedIn), cid, ctoken);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.y0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.N6((String) obj);
            }
        });
    }

    private final void O6(String cid, String ctoken, String refreshToken) {
        String string = getString(R$string.tps_callback_on_login_succeeded, cid, ctoken, refreshToken);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.I
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.P6((String) obj);
            }
        });
    }

    private final q<String, String> Q5(Uri uri, String digestId, String digestPassword) {
        return (digestId == null || digestId.length() <= 0 || digestPassword == null || digestPassword.length() <= 0) ? new q<>(n1.k(uri), n1.g(uri)) : new q<>(digestId, digestPassword);
    }

    private final void Q6() {
        String string = getString(R$string.tps_callback_on_qrcode_detection_canceled);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.J
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.R6((String) obj);
            }
        });
    }

    private final String R5() {
        return (String) this.barcode.getValue();
    }

    private final RelativeLayout S5() {
        return (RelativeLayout) this.container.getValue();
    }

    private final void S6(String qrCode) {
        String string = getString(R$string.tps_callback_on_qrcode_detection_succeeded, qrCode);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.I0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.T6((String) obj);
            }
        });
    }

    private final String T5() {
        return (String) this.deepLinkQuery.getValue();
    }

    private final String U5() {
        return (String) this.digestId.getValue();
    }

    private final void U6(String refreshToken) {
        String string = getString(R$string.tps_callback_on_refresh_token_received, refreshToken);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.z0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.V6((String) obj);
            }
        });
    }

    private final String V5() {
        return (String) this.digestPassword.getValue();
    }

    private final void W6() {
        String string = getString(R$string.tps_callback_on_request_location_failed);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.p0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.X6((String) obj);
            }
        });
    }

    private final RelativeLayout X5() {
        return (RelativeLayout) this.errorContent.getValue();
    }

    private final void Y6(String lat, String lng) {
        String string = getString(R$string.tps_callback_on_request_location_succeeded, lat, lng);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.q0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.Z6((String) obj);
            }
        });
    }

    private final String Z5() {
        return (String) this.itemCode.getValue();
    }

    private final String a6() {
        return (String) this.keyword.getValue();
    }

    private final void a7() {
        String string = getString(R$string.tps_callback_on_share_closed);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.a0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.b7((String) obj);
            }
        });
    }

    private final ProgressBar b6() {
        return (ProgressBar) this.progressBar.getValue();
    }

    private final String c6() {
        return (String) this.recommendGoodsUrl.getValue();
    }

    private final void c7() {
        String string = getString(R$string.tps_callback_on_show_map_failed);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.r0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.d7((String) obj);
            }
        });
    }

    private final Button d6() {
        return (Button) this.retry.getValue();
    }

    private final void e7() {
        String string = getString(R$string.tps_callback_on_show_map_succeeded);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.w0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.f7((String) obj);
            }
        });
    }

    private final OlcToolbar f6() {
        return (OlcToolbar) this.toolbar.getValue();
    }

    private final String g6() {
        return (String) this.tpsToken.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g7(TpsWebViewActivity tpsWebViewActivity, RequestStatus it) {
        String url;
        C4448t.f(it, "it");
        if (it.d() == t.REQUESTING && ((url = tpsWebViewActivity.j6().getUrl()) == null || url.length() == 0)) {
            tpsWebViewActivity.b6().setVisibility(0);
            tpsWebViewActivity.b6().setProgress(10);
        }
        return G.f62060a;
    }

    private final n h6() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h7(TpsWebViewActivity tpsWebViewActivity, String it) {
        C4448t.f(it, "it");
        tpsWebViewActivity.j6().setVisibility(0);
        tpsWebViewActivity.X5().setVisibility(8);
        if (!tpsWebViewActivity.isFinishedLoading && !C4448t.a(tpsWebViewActivity.j6().getUrl(), it)) {
            tpsWebViewActivity.j6().loadUrl(it);
        }
        tpsWebViewActivity.d6().setOnClickListener(tpsWebViewActivity.new d());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i7(final TpsWebViewActivity tpsWebViewActivity, final A8.b it) {
        C4448t.f(it, "it");
        tpsWebViewActivity.q();
        M.s(tpsWebViewActivity, it.getError(), new Ka.a() { // from class: va.t0
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.j7();
            }
        }, new Ka.a() { // from class: va.u0
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.k7(this.f57633a, it);
            }
        }, N.SNACKBAR, null, false, 96, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TpsWebView j6() {
        return (TpsWebView) this.webView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j7() {
        return G.f62060a;
    }

    private final boolean k6() {
        return ((Boolean) this.isPurchaseHistory.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k7(TpsWebViewActivity tpsWebViewActivity, A8.b bVar) {
        p283v8.d dVarW5 = tpsWebViewActivity.W5();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarW5, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l6(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getBooleanExtra("key_purchase_history_flag", false);
    }

    private final void l7(String ticketNo, String encryptTicketNo) {
        String string = getString(R$string.tps_callback_on_ticket_selected, ticketNo, encryptTicketNo);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.n0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.m7((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String m6(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_item_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String n6(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_keyword");
    }

    private final void n7() {
        String string = getString(R$string.tps_callback_on_ticket_selection_canceled);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.J0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.o7((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p6() {
        final String string = getString(R$string.tps_callback_on_address_edit_closed);
        C4448t.e(string, "getString(...)");
        j6().post(new Runnable() { // from class: va.H
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.q6(this.f57523a, string);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p7(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_recommend_goods_url");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q6(TpsWebViewActivity tpsWebViewActivity, String str) {
        tpsWebViewActivity.j6().evaluateJavascript(str, new ValueCallback() { // from class: va.B0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.r6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q7(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.v7();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r7(TpsWebViewActivity tpsWebViewActivity, String str, String str2, String str3, String str4, String str5) {
        C4448t.c(str3);
        C4448t.c(str5);
        tpsWebViewActivity.u6(str, str2, str3, str4, str5);
    }

    private final void s6(String decoded) {
        String string = getString(R$string.tps_callback_on_barcode_detection_succeeded, decoded);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.o0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.t6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s7(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.W6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t7(TpsWebViewActivity tpsWebViewActivity, String str, String str2) {
        tpsWebViewActivity.Y6(str, str2);
    }

    private final void u6(String osType, String osVersion, String deviceName, String appVersion, String language) {
        String string = getString(R$string.tps_callback_on_common_info_received, osType, osVersion, deviceName, appVersion, language);
        C4448t.e(string, "getString(...)");
        j6().evaluateJavascript(string, new ValueCallback() { // from class: va.s0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.v6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void u7(TpsWebViewActivity tpsWebViewActivity, boolean z10, p144kotlin.jvm.internal.N n10, p144kotlin.jvm.internal.N n11) {
        tpsWebViewActivity.M6(z10, (String) n10.f47257a, (String) n11.f47257a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w6(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.shouldShowErrorContent = false;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void w7(TpsWebViewActivity tpsWebViewActivity, p144kotlin.jvm.internal.N n10) {
        tpsWebViewActivity.U6((String) n10.f47257a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x6(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.shouldShowErrorContent = true;
        return G.f62060a;
    }

    private final void x7() {
        if (c6() == null || j6().canGoBack()) {
            return;
        }
        W2().M1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y6(TpsWebViewActivity tpsWebViewActivity, TpsWebView tpsWebView, String str) {
        WebHistoryItem currentItem;
        tpsWebViewActivity.j6().setVisibility(tpsWebViewActivity.shouldShowErrorContent ? 8 : 0);
        tpsWebViewActivity.X5().setVisibility(tpsWebViewActivity.shouldShowErrorContent ? 0 : 8);
        tpsWebViewActivity.hasPurchased = str != null ? new p("\\.*WECBF01003").b(str) : false;
        OlcToolbar olcToolbarF6 = tpsWebViewActivity.f6();
        Drawable drawableF = null;
        if (tpsWebView.canGoBack() && !tpsWebViewActivity.hasPurchased && !tpsWebViewActivity.shouldShowErrorContent) {
            drawableF = p001a0.f.f(tpsWebView.getResources(), R$drawable.icon_back_01, null);
        }
        olcToolbarF6.setNavigationIcon(drawableF);
        WebBackForwardList webBackForwardListCopyBackForwardList = tpsWebViewActivity.j6().copyBackForwardList();
        C4448t.e(webBackForwardListCopyBackForwardList, "copyBackForwardList(...)");
        if (webBackForwardListCopyBackForwardList.getCurrentIndex() > 0 && (currentItem = webBackForwardListCopyBackForwardList.getCurrentItem()) != null) {
            tpsWebViewActivity.hasPassedHome = currentItem.getTitle().equals(tpsWebViewActivity.getString(R$string.label_buy_shop_home));
        }
        tpsWebViewActivity.y7(str);
        tpsWebViewActivity.q();
        tpsWebViewActivity.isFinishedLoading = true;
        return G.f62060a;
    }

    private final void y7(String url) {
        if (url != null) {
            if ((url.length() > 0 ? url : null) != null) {
                p pVar = new p("^(https)://(shopping|stg-shopping|st-dshopping)\\.tokyodisneyresort\\.jp/(TPS/blank\\.html|landing\\.html|index\\.html|WECBF01003\\.html)[\\w/:%#$&?()~.=+\\-]*");
                p pVar2 = new p("^(https)://image\\.shopping\\.tokyodisneyresort\\.jp/sorry/[inf/]*(sorryaccess\\.html|unavailable\\.html|maintenance\\.html)");
                p pVar3 = new p("^http://olcfailover\\.tokyodisneyresort\\.co\\.jp/shopping/index\\.html");
                if (pVar.b(url) || pVar2.b(url) || pVar3.b(url) || this.hasPassedHome || this.isShowFirstCloseButton || this.shouldShowErrorContent) {
                    Menu menu = f6().getMenu();
                    C4448t.e(menu, "getMenu(...)");
                    if (menu.size() == 0) {
                        f6().x(R$menu.toolbar_close_button_right);
                        f6().setOnMenuItemClickListener(new Toolbar.h() { // from class: va.v0
                            @Override // androidx.appcompat.widget.Toolbar.h
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                return TpsWebViewActivity.z7(this.f57635a, menuItem);
                            }
                        });
                    }
                } else {
                    f6().getMenu().clear();
                }
            }
        }
        if (this.isFinishedLoading) {
            this.isShowFirstCloseButton = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z6(TpsWebView tpsWebView, final TpsWebViewActivity tpsWebViewActivity, final Uri it) {
        C4448t.f(it, "it");
        try {
            P0 p10 = P0.f57553a;
            Context context = tpsWebView.getContext();
            C4448t.e(context, "getContext(...)");
            p10.n(context, new Ka.a() { // from class: va.C0
                @Override // Ka.a
                public final Object invoke() {
                    return TpsWebViewActivity.A6(this.f57493a, it);
                }
            });
        } catch (ActivityNotFoundException unused) {
            P0 p11 = P0.f57553a;
            Context context2 = tpsWebView.getContext();
            C4448t.e(context2, "getContext(...)");
            p11.n(context2, new Ka.a() { // from class: va.D0
                @Override // Ka.a
                public final Object invoke() {
                    return TpsWebViewActivity.B6(it, tpsWebViewActivity);
                }
            });
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z7(TpsWebViewActivity tpsWebViewActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.close) {
            return false;
        }
        tpsWebViewActivity.x7();
        tpsWebViewActivity.finish();
        return true;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void E() {
        p308x7.a aVar = p308x7.a.f60394a;
        final String strL = aVar.l();
        final String str = Build.DEVICE;
        final String strC = aVar.c(this);
        final String language = Locale.JAPANESE.getLanguage();
        final String str2 = "Android";
        j6().post(new Runnable() { // from class: va.O
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.r7(this.f57545a, str2, strL, str, strC, language);
            }
        });
    }

    public void E7(Context context, FragmentManager fragmentManager) {
        InterfaceC4379j0.b.h(this, context, fragmentManager);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void F0() {
        startActivityForResult(FunderfulQRScanActivity.INSTANCE.a(this), 1006);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void I() {
        C4535e c4535e = new C4535e(new Ka.a() { // from class: va.W
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.B7(this.f57565a);
            }
        });
        c4535e.c0(new Ka.a() { // from class: va.X
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.C7(this.f57567a);
            }
        });
        c4535e.L(getSupportFragmentManager(), "BeforeLoginDialogFragment");
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void M0(TokenCallbackData data) {
        C4448t.f(data, "data");
        L5(this, null, null, 3, null);
    }

    public final C5568o4 O5() {
        C5568o4 c5568o4 = this.actionCreator;
        if (c5568o4 != null) {
            return c5568o4;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final r<User> P5() {
        r<User> rVar = this.asyncUserDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncUserDispatcher");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void R() {
        n0.f46936a.b(new b(this, "js_type_show_address_edit"), new Ka.a() { // from class: va.Z
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.A7(this.f57570a);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void S(UpdateProfileCallbackData data) {
        C4448t.f(data, "data");
        List<String> listA = InterfaceC4379j0.INSTANCE.a();
        if (listA == null || !listA.isEmpty()) {
            for (String str : listA) {
                OneIDError error = data.getError();
                if (C4448t.a(str, error != null ? error.getCode() : null)) {
                    FragmentManager supportFragmentManager = getSupportFragmentManager();
                    C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                    E7(this, supportFragmentManager);
                    break;
                }
            }
        }
        p6();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void T0(String cid, String ticketNo, int payment, int settlementAmount, String settlementDate) {
        C4448t.f(cid, "cid");
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(settlementDate, "settlementDate");
    }

    @Override // H8.p0
    public View U2() {
        return S5();
    }

    public final p283v8.d W5() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final f Y5() {
        f fVar = this.facilityLogic;
        if (fVar != null) {
            return fVar;
        }
        C4448t.w("facilityLogic");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void Z(int codeType, final String[] locationCodes, String[] productNames) throws IOException {
        C4448t.f(locationCodes, "locationCodes");
        C4448t.f(productNames, "productNames");
        ArrayList arrayList = new ArrayList();
        for (String str : locationCodes) {
            Shop shopM = Y5().M(str);
            if (shopM != null) {
                arrayList.add(shopM);
            }
        }
        final boolean z10 = !arrayList.isEmpty();
        runOnUiThread(new Runnable() { // from class: va.K
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.D7(z10, this, locationCodes);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void a() {
        n0.f46936a.b(new b(this, null, 1, 0 == true ? 1 : 0), new Ka.a() { // from class: va.F
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.q7(this.f57516a);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void c() {
        startActivityForResult(CreditInfoActivity.Companion.b(CreditInfoActivity.INSTANCE, this, null, 2, null), 1002);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void e() {
        LatLng latlng = X2().getStore().b().getLatlng();
        double d10 = latlng.f29389a;
        if (d10 == 0.0d || latlng.f29390b == 0.0d) {
            j6().post(new Runnable() { // from class: va.M
                @Override // java.lang.Runnable
                public final void run() {
                    TpsWebViewActivity.s7(this.f57539a);
                }
            });
            return;
        }
        final String strValueOf = String.valueOf(d10);
        final String strValueOf2 = String.valueOf(latlng.f29390b);
        j6().post(new Runnable() { // from class: va.N
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.t7(this.f57541a, strValueOf, strValueOf2);
            }
        });
    }

    public final TpsWebViewScreenStore e6() {
        TpsWebViewScreenStore tpsWebViewScreenStore = this.store;
        if (tpsWebViewScreenStore != null) {
            return tpsWebViewScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarH6 = h6();
        if (nVarH6 != null) {
            nVarH6.a(this);
        }
    }

    public final Q4 i6() {
        Q4 q10 = this.userActionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("userActionCreator");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void k(TokenCallbackData data) {
        C4448t.f(data, "data");
        Token token = data.getToken();
        String swid = token != null ? token.getSwid() : null;
        Token token2 = data.getToken();
        K5(swid, token2 != null ? token2.getAccessToken() : null);
    }

    public void o6(Context context, U u10) {
        InterfaceC4379j0.b.b(this, context, u10);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        String code;
        String string;
        String string2;
        String string3;
        Bundle extras;
        Bundle extras2;
        String string4;
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 1000:
                Bundle extras3 = data != null ? data.getExtras() : null;
                String string5 = extras3 != null ? extras3.getString("barcode_data") : null;
                if (resultCode == -1 && string5 != null && string5.length() != 0) {
                    s6(string5);
                    break;
                }
                break;
            case 1001:
                p6();
                break;
            case 1002:
                if (resultCode != -1) {
                    G6();
                } else {
                    I6();
                }
                break;
            case 1003:
                Bundle extras4 = data != null ? data.getExtras() : null;
                if (resultCode != -1) {
                    if (extras4 == null || (code = extras4.getString("key_result_error_for_tps")) == null) {
                        code = TpsWebView.a.CANCEL.getCode();
                    }
                    K6(code);
                } else {
                    if (extras4 == null || (string = extras4.getString("key_result_cid")) == null) {
                        string = "";
                    }
                    if (C4448t.a(string, "NOT_INITIALIZED_ID")) {
                        string = "";
                    }
                    if (extras4 == null || (string2 = extras4.getString("key_result_ctoken")) == null) {
                        string2 = "";
                    }
                    if (C4448t.a(string2, "NOT_INITIALIZED_TOKEN")) {
                        string2 = "";
                    }
                    if (extras4 == null || (string3 = extras4.getString("key_result_refresh_token")) == null) {
                        string3 = "";
                    }
                    O6(string, string2, C4448t.a(string3, "NOT_INITIALIZED_REFRESH_TOKEN") ? "" : string3);
                }
                break;
            case 1004:
                if (resultCode == -1) {
                    if (data == null || (extras = data.getExtras()) == null) {
                        n7();
                        break;
                    } else {
                        String string6 = extras.getString("result_ticket_no");
                        String string7 = extras.getString("result_encrypt_ticket_no");
                        if (string6 != null && !s.i0(string6) && string7 != null && !s.i0(string7)) {
                            l7(string6, string7);
                            break;
                        }
                    }
                } else {
                    n7();
                    break;
                }
                break;
            case 1005:
                a7();
                break;
            case 1006:
                if (resultCode != -1) {
                    Q6();
                } else if (data == null || (extras2 = data.getExtras()) == null || (string4 = extras2.getString("key_result_qr_code")) == null) {
                    Q6();
                } else {
                    S6(string4);
                }
                break;
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        androidx.databinding.f.g(this, R$layout.activity_tps_web_view);
        y0 y0Var = y0.TPS_BASE;
        Uri uri = Uri.parse(Z0.a(y0Var));
        C4448t.c(uri);
        String strB = n1.b(uri);
        v1.b(j6());
        CookieManager.getInstance().setAcceptThirdPartyCookies(j6(), true);
        final TpsWebView tpsWebViewJ6 = j6();
        tpsWebViewJ6.setJsListener(this);
        D d10 = new D();
        q<String, String> qVarQ5 = Q5(uri, U5(), V5());
        String strA = qVarQ5.a();
        String strB2 = qVarQ5.b();
        d10.D(strA);
        d10.C(strB2);
        d10.A(new Ka.a() { // from class: va.E
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.w6(this.f57514a);
            }
        });
        d10.u(new Ka.a() { // from class: va.P
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.x6(this.f57552a);
            }
        });
        d10.v(new Ka.l() { // from class: va.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.y6(this.f57575a, tpsWebViewJ6, (String) obj);
            }
        });
        d10.x(new Ka.l() { // from class: va.m0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.z6(tpsWebViewJ6, this, (Uri) obj);
            }
        });
        tpsWebViewJ6.setWebViewClient(d10);
        C5399t c5399t = new C5399t();
        c5399t.l(new Ka.p() { // from class: va.x0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TpsWebViewActivity.C6(this.f57636a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        c5399t.m(new Ka.l() { // from class: va.F0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.D6(this.f57517a, (String) obj);
            }
        });
        tpsWebViewJ6.setWebChromeClient(c5399t);
        f6().setNavigationOnClickListener(new c());
        f6().x(R$menu.toolbar_close_button_right);
        f6().setOnMenuItemClickListener(new Toolbar.h() { // from class: va.G0
            @Override // androidx.appcompat.widget.Toolbar.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return TpsWebViewActivity.E6(this.f57521a, menuItem);
            }
        });
        r.g(P5(), new Ka.a[]{i6().X()}, null, null, 6, null);
        String strT5 = T5();
        String strA6 = a6();
        String strR5 = R5();
        String strG6 = g6();
        String strC6 = c6();
        String strZ5 = Z5();
        if (strT5 != null && strT5.length() != 0) {
            p283v8.d.c(W5(), new ActionCreate[]{O5().d(strB, strT5)}, null, null, 6, null);
        } else if (strA6 != null && strA6.length() != 0) {
            p283v8.d.c(W5(), new ActionCreate[]{O5().g(strB, strA6)}, null, null, 6, null);
        } else if (strR5 != null && strR5.length() != 0) {
            p283v8.d.c(W5(), new ActionCreate[]{O5().b(strB, strR5)}, null, null, 6, null);
        } else if (k6()) {
            p283v8.d.c(W5(), new ActionCreate[]{O5().e(strB)}, null, null, 6, null);
        } else if (strG6 != null && strG6.length() > 0 && strC6 != null && strC6.length() > 0) {
            this.isShowFirstCloseButton = true;
            p283v8.d.c(W5(), new ActionCreate[]{O5().f(strG6, strC6)}, null, null, 6, null);
        } else if (strG6 == null || strG6.length() <= 0 || strZ5 == null || strZ5.length() <= 0) {
            p283v8.d.c(W5(), new ActionCreate[]{O5().h(strB)}, null, null, 6, null);
        } else {
            p283v8.d.c(W5(), new ActionCreate[]{O5().c(strG6, strZ5, Z0.a(y0Var))}, null, null, 6, null);
        }
        v4(this);
        U.x1(W2(), "ParkShopping_Top", null, 2, null);
        n nVarH6 = h6();
        if (nVarH6 != null) {
            nVarH6.c(this);
        }
        androidx.view.D.b(getOnBackPressedDispatcher(), null, false, new Ka.l() { // from class: va.H0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.F6(this.f57525a, (B) obj);
            }
        }, 3, null);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        v1.a(j6());
        super.onDestroy();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        C4448t.f(intent, "intent");
        super.onNewIntent(intent);
        U.x1(W2(), "ParkShopping_Top", null, 2, null);
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        A0.z(e6().f(), this, new Ka.l() { // from class: va.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.g7(this.f57559a, (RequestStatus) obj);
            }
        });
        A0.z(e6().I(), this, new Ka.l() { // from class: va.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.h7(this.f57562a, (String) obj);
            }
        });
        A0.z(e6().a(), this, new Ka.l() { // from class: va.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.i7(this.f57563a, (b) obj);
            }
        });
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void p() {
        Intent intent = new Intent(this, (Class<?>) TpsTicketSelectActivity.class);
        intent.putExtra("key_transition_type", n.e.f51692b);
        startActivityForResult(intent, 1004);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void q0(String message, String url) {
        C4448t.f(message, "message");
        C4448t.f(url, "url");
        Intent intentB = androidx.core.app.t.a.c(this).e(getString(R$string.label_tps_share_message, message, url)).f("text/plain").b();
        C4448t.e(intentB, "createChooserIntent(...)");
        W2().O1();
        startActivityForResult(intentB, 1005);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void u() {
        T t10;
        String refreshToken;
        final p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
        LoginSession loginSession = f3().getUserStore().b().getLoginSession();
        if (loginSession == null || (refreshToken = loginSession.getRefreshToken()) == null) {
            t10 = refreshToken;
            t10 = "";
        }
        t10 = refreshToken;
        n10.f47257a = t10;
        if (C4448t.a(t10, "NOT_INITIALIZED_REFRESH_TOKEN")) {
            n10.f47257a = "";
        }
        j6().post(new Runnable() { // from class: va.G
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.w7(this.f57519a, n10);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void u0() {
        T t10;
        T t11;
        String token;
        String cognitoId;
        LoginSession loginSession = f3().getUserStore().b().getLoginSession();
        final boolean zF = loginSession != null ? loginSession.f() : false;
        final p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
        LoginSession loginSession2 = f3().getUserStore().b().getLoginSession();
        if (loginSession2 == null || (cognitoId = loginSession2.getCognitoId()) == null) {
            t10 = cognitoId;
            t10 = "";
        }
        t10 = cognitoId;
        n10.f47257a = t10;
        if (C4448t.a(t10, "NOT_INITIALIZED_ID")) {
            n10.f47257a = "";
        }
        final p144kotlin.jvm.internal.N n11 = new p144kotlin.jvm.internal.N();
        LoginSession loginSession3 = f3().getUserStore().b().getLoginSession();
        if (loginSession3 == null || (token = loginSession3.getToken()) == null) {
            t11 = token;
            t11 = "";
        }
        t11 = token;
        n11.f47257a = t11;
        if (C4448t.a(t11, "NOT_INITIALIZED_TOKEN")) {
            n11.f47257a = "";
        }
        j6().post(new Runnable() { // from class: va.L
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.u7(this.f57533a, zF, n10, n11);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void v0(UpdateProfileCallbackData data) {
        C4448t.f(data, "data");
        p6();
    }

    public void v7() {
        InterfaceC4379j0.b.g(this);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void w0() {
        startActivityForResult(new Intent(GoodsBarcodeScanActivity.INSTANCE.a(this, false)), 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N5(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b7(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d7(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f7(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m7(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o7(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v6(String str) {
    }
}
