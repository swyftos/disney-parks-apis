package jp.tokyodisneyresort.portalapp.ui.webview;

import B8.b;
import D8.LocationState;
import D8.User;
import I8.q0;
import O7.n0;
import O7.y0;
import T7.f;
import U7.C1960z0;
import U7.l1;
import U7.t1;
import Ua.p;
import Z7.g;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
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
import androidx.activity.B;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.t;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.u;
import androidx.lifecycle.m;
import com.disney.id.android.OneIDError;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import com.google.android.gms.maps.model.LatLng;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity;
import jp.tokyodisneyresort.portalapp.ui.tpsticketselect.TpsTicketSelectActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.l0;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.N;
import p039n9.C1423e;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.q;
import p066w8.s;
import p068wa.C1682t;
import p068wa.D;
import p068wa.P0;
import p070x8.N3;
import p070x8.o4;
import p079za.G;
import p079za.k;
import p079za.l;
import w7.U;

/* JADX INFO: compiled from: TpsWebViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 ã\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0003iä\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J'\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\nJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0005J'\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010!J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0005J7\u00100\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\u0005J\u0017\u00105\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\nJ\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\u0005J\u0017\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\nJ\u000f\u00109\u001a\u00020\bH\u0002¢\u0006\u0004\b9\u0010\u0005J'\u0010<\u001a\u00020\b2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b<\u0010!J\u0019\u0010?\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010=H\u0014¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020AH\u0014¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\bH\u0014¢\u0006\u0004\bE\u0010\u0005J\u000f\u0010F\u001a\u00020\bH\u0014¢\u0006\u0004\bF\u0010\u0005J\u000f\u0010G\u001a\u00020\bH\u0014¢\u0006\u0004\bG\u0010\u0005J)\u0010L\u001a\u00020\b2\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020H2\b\u0010K\u001a\u0004\u0018\u00010AH\u0014¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010\u0005J\u0011\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\bH\u0016¢\u0006\u0004\bR\u0010\u0005J3\u0010W\u001a\u00020\b2\u0006\u0010S\u001a\u00020H2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060T2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00060TH\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\bH\u0016¢\u0006\u0004\bY\u0010\u0005J\u000f\u0010Z\u001a\u00020\bH\u0016¢\u0006\u0004\bZ\u0010\u0005J\u000f\u0010[\u001a\u00020\bH\u0016¢\u0006\u0004\b[\u0010\u0005J\u000f\u0010\\\u001a\u00020\bH\u0016¢\u0006\u0004\b\\\u0010\u0005J7\u0010`\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010]\u001a\u00020H2\u0006\u0010^\u001a\u00020H2\u0006\u0010_\u001a\u00020\u0006H\u0016¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\bH\u0016¢\u0006\u0004\bb\u0010\u0005J\u000f\u0010c\u001a\u00020\bH\u0016¢\u0006\u0004\bc\u0010\u0005J\u000f\u0010d\u001a\u00020\bH\u0016¢\u0006\u0004\bd\u0010\u0005J\u000f\u0010e\u001a\u00020\bH\u0016¢\u0006\u0004\be\u0010\u0005J\u001f\u0010g\u001a\u00020\b2\u0006\u0010f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bg\u0010!J\u000f\u0010h\u001a\u00020\bH\u0016¢\u0006\u0004\bh\u0010\u0005J\u000f\u0010i\u001a\u00020\bH\u0016¢\u0006\u0004\bi\u0010\u0005J\u0017\u0010k\u001a\u00020\b2\u0006\u0010K\u001a\u00020jH\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\b2\u0006\u0010K\u001a\u00020jH\u0016¢\u0006\u0004\bm\u0010lJ\u0017\u0010o\u001a\u00020\b2\u0006\u0010K\u001a\u00020nH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\b2\u0006\u0010K\u001a\u00020nH\u0016¢\u0006\u0004\bq\u0010pR\u001b\u0010w\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u001b\u0010|\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010t\u001a\u0004\bz\u0010{R\u001c\u0010\u0080\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010t\u001a\u0004\b~\u0010\u007fR \u0010\u0085\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010t\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001e\u0010\u0088\u0001\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010t\u001a\u0005\b\u0087\u0001\u0010vR\u001f\u0010\u008c\u0001\u001a\u00030\u0089\u00018BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\bd\u0010t\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R)\u0010\u0093\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\bq\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u009b\u0001\u001a\u00030\u0094\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R*\u0010£\u0001\u001a\u00030\u009c\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R)\u0010ª\u0001\u001a\u00030¤\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\bW\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R8\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030¬\u00010«\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b\u00ad\u0001\u0010®\u0001\u0012\u0005\b³\u0001\u0010\u0005\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R*\u0010¼\u0001\u001a\u00030µ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R!\u0010À\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b½\u0001\u0010t\u001a\u0006\b¾\u0001\u0010¿\u0001R!\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÁ\u0001\u0010t\u001a\u0006\bÂ\u0001\u0010¿\u0001R!\u0010Æ\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÄ\u0001\u0010t\u001a\u0006\bÅ\u0001\u0010¿\u0001R\u001f\u0010Ê\u0001\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÇ\u0001\u0010t\u001a\u0006\bÈ\u0001\u0010É\u0001R!\u0010Í\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bË\u0001\u0010t\u001a\u0006\bÌ\u0001\u0010¿\u0001R \u0010Ï\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\bg\u0010t\u001a\u0006\bÎ\u0001\u0010¿\u0001R!\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÐ\u0001\u0010t\u001a\u0006\bÑ\u0001\u0010¿\u0001R \u0010\r\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÓ\u0001\u0010t\u001a\u0006\bÔ\u0001\u0010¿\u0001R\u001f\u0010\u000e\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\bZ\u0010t\u001a\u0006\bÕ\u0001\u0010¿\u0001R!\u0010Ù\u0001\u001a\u0005\u0018\u00010Ö\u00018BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\bo\u0010t\u001a\u0006\b×\u0001\u0010Ø\u0001R\u0017\u0010Ú\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010WR\u0018\u0010Ü\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÛ\u0001\u0010WR\u0018\u0010Þ\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÝ\u0001\u0010WR\u0018\u0010à\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bß\u0001\u0010WR\u0018\u0010â\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bá\u0001\u0010W¨\u0006å\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebViewActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView$c;", "Ljp/tokyodisneyresort/portalapp/utils/h0;", "<init>", "()V", "", "url", "Lza/G;", "A7", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "uri", "digestId", "digestPassword", "Lza/q;", "S5", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Lza/q;", "z7", "decoded", "u6", "g7", "e7", "cid", "ctoken", "refreshToken", "Q6", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "errorStatus", "M6", "lat", "lng", "a7", "(Ljava/lang/String;Ljava/lang/String;)V", "Y6", "", "isLoggedIn", "O6", "(ZLjava/lang/String;Ljava/lang/String;)V", "ticketNo", "encryptTicketNo", "n7", "p7", "osType", "osVersion", "deviceName", "appVersion", "language", "w6", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "K6", "I6", "r6", "W6", "c7", "qrCode", "U6", "S6", "swId", "accessToken", "M5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onStart", "onStop", "onDestroy", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "u0", "codeType", "", "locationCodes", "productNames", "Z", "(I[Ljava/lang/String;[Ljava/lang/String;)V", "H", "s0", "e", "n", "payment", "settlementAmount", "settlementDate", "T0", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "C", "c", "V", "t", "message", "p0", "F0", "a", "Lcom/disney/id/android/TokenCallbackData;", "j", "(Lcom/disney/id/android/TokenCallbackData;)V", "N0", "Lcom/disney/id/android/UpdateProfileCallbackData;", "t0", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "W", "Landroid/widget/RelativeLayout;", "F", "Lza/k;", "U5", "()Landroid/widget/RelativeLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "G", "h6", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "toolbar", "Landroid/widget/ProgressBar;", "d6", "()Landroid/widget/ProgressBar;", "progressBar", "Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView;", "I", "l6", "()Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebView;", "webView", "J", "Z5", "errorContent", "Landroid/widget/Button;", "f6", "()Landroid/widget/Button;", "retry", "Ljp/tokyodisneyresort/portalapp/flux/stores/TpsWebViewScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/TpsWebViewScreenStore;", "g6", "()Ljp/tokyodisneyresort/portalapp/flux/stores/TpsWebViewScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/TpsWebViewScreenStore;)V", "store", "Lx8/N3;", "X", "Lx8/N3;", "Q5", "()Lx8/N3;", "setActionCreator", "(Lx8/N3;)V", "actionCreator", "Lw8/d;", "Y", "Lw8/d;", "Y5", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lx8/o4;", "Lx8/o4;", "k6", "()Lx8/o4;", "setUserActionCreator", "(Lx8/o4;)V", "userActionCreator", "Lw8/q;", "LD8/O;", "i0", "Lw8/q;", "R5", "()Lw8/q;", "setAsyncUserDispatcher", "(Lw8/q;)V", "getAsyncUserDispatcher$annotations", "asyncUserDispatcher", "LT7/f;", "j0", "LT7/f;", "a6", "()LT7/f;", "setFacilityLogic", "(LT7/f;)V", "facilityLogic", "k0", "c6", "()Ljava/lang/String;", "keyword", "l0", "T5", "barcode", "m0", "V5", "deepLinkQuery", "n0", "m6", "()Z", "isPurchaseHistory", "o0", "e6", "recommendGoodsUrl", "i6", "tpsToken", "q0", "b6", "itemCode", "r0", "W5", "X5", "Lta/n;", "j6", "()Lta/n;", "transitionType", "shouldShowErrorContent", "v0", "isFinishedLoading", "w0", "isShowFirstCloseButton", "x0", "hasPurchased", "y0", "hasPassedHome", "z0", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TpsWebViewActivity extends q0 implements TpsWebView.c, InterfaceC1284h0 {

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @a
    public TpsWebViewScreenStore store;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @a
    public N3 actionCreator;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @a
    public o4 userActionCreator;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    @a
    public q<User> asyncUserDispatcher;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    @a
    public f facilityLogic;

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    private boolean isFinishedLoading;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    private boolean isShowFirstCloseButton;

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    private boolean hasPurchased;

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    private boolean hasPassedHome;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final k container = C1287j.d(this, R.id.container);

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k toolbar = C1287j.d(this, R.id.toolbar);

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final k progressBar = C1287j.d(this, R.id.progress_bar);

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k webView = C1287j.d(this, R.id.web_view);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k errorContent = C1287j.d(this, R.id.error_content);

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k retry = C1287j.d(this, R.id.retry);

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private final k keyword = l.a(new Ka.a() { // from class: wa.c0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.p6(this.a);
        }
    });

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private final k barcode = l.a(new Ka.a() { // from class: wa.d0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.I5(this.a);
        }
    });

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private final k deepLinkQuery = l.a(new Ka.a() { // from class: wa.e0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.J5(this.a);
        }
    });

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private final k isPurchaseHistory = l.a(new Ka.a() { // from class: wa.f0
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(TpsWebViewActivity.n6(this.a));
        }
    });

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private final k recommendGoodsUrl = l.a(new Ka.a() { // from class: wa.g0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.r7(this.a);
        }
    });

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    private final k tpsToken = l.a(new Ka.a() { // from class: wa.h0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.H7(this.a);
        }
    });

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    private final k itemCode = l.a(new Ka.a() { // from class: wa.i0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.o6(this.a);
        }
    });

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    private final k digestId = l.a(new Ka.a() { // from class: wa.j0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.K5(this.a);
        }
    });

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    private final k digestPassword = l.a(new Ka.a() { // from class: wa.k0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.L5(this.a);
        }
    });

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: wa.l0
        @Override // Ka.a
        public final Object invoke() {
            return TpsWebViewActivity.I7(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TpsWebViewActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\fJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\bJ-\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0014\u0010 \u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010!\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0014\u0010\"\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010#\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001cR\u0014\u0010$\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0014\u0010%\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u0014\u0010&\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0014\u0010'\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001cR\u0014\u0010(\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u0014\u0010)\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u001cR\u0014\u0010*\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u001cR\u0014\u0010,\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u0010/\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010-R\u0014\u00101\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010-R\u0014\u00102\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010-R\u0014\u00103\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010-¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "d", "(Landroid/content/Context;)Landroid/content/Intent;", "", "keyword", "g", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "barcodeValue", "a", "deepLinkQuery", "c", "e", "tpsToken", "articleUrl", "LO7/n0;", "recommendGoodsAuthentication", "f", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LO7/n0;)Landroid/content/Intent;", "itemCode", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "KEY_KEYWORD", "Ljava/lang/String;", "KEY_BARCODE_VALUE", "KEY_DEEP_LINK_QUERY", "KEY_PURCHASE_HISTORY_FLAG", "KEY_RECOMMEND_GOODS_URL", "KEY_TPS_TOKEN", "KEY_ITEM_CODE", "KEY_DIGEST_ID", "KEY_DIGEST_PASSWORD", "KEY_TRANSITION_TYPE", "REGEX_PATTERN_SHOPPING", "REGEX_PATTERN_SHOPPING_PURCHASE", "REGEX_PATTERN_IMAGE", "REGEX_PATTERN_OLC_FAIL_OVER", "JS_TYPE_SHOW_ADDRESS_EDIT", "", "REQUEST_CODE_BARCODE_SCAN", "I", "REQUEST_CODE_USER_INFO_EDIT", "REQUEST_CODE_CREDIT_CARD_EDIT", "REQUEST_CODE_LOGIN", "REQUEST_CODE_TICKET_SELECT", "REQUEST_CODE_SHARE", "REQUEST_CODE_QRCODE_SCAN", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, String barcodeValue) {
            C1346t.f(context, "context");
            C1346t.f(barcodeValue, "barcodeValue");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_barcode_value", barcodeValue);
            return intent;
        }

        public final Intent b(Context context, String tpsToken, String itemCode) {
            C1346t.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_tps_token", tpsToken);
            intent.putExtra("key_item_code", itemCode);
            return intent;
        }

        public final Intent c(Context context, String deepLinkQuery) {
            C1346t.f(context, "context");
            C1346t.f(deepLinkQuery, "deepLinkQuery");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_deep_link_query", deepLinkQuery);
            return intent;
        }

        public final Intent d(Context context) {
            C1346t.f(context, "context");
            return new Intent(context, (Class<?>) TpsWebViewActivity.class);
        }

        public final Intent e(Context context) {
            C1346t.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_purchase_history_flag", true);
            return intent;
        }

        public final Intent f(Context context, String tpsToken, String articleUrl, n0 recommendGoodsAuthentication) {
            C1346t.f(context, "context");
            C1346t.f(tpsToken, "tpsToken");
            C1346t.f(articleUrl, "articleUrl");
            C1346t.f(recommendGoodsAuthentication, "recommendGoodsAuthentication");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_recommend_goods_url", articleUrl);
            intent.putExtra("key_digest_id", recommendGoodsAuthentication.a());
            intent.putExtra("key_digest_password", recommendGoodsAuthentication.b());
            intent.putExtra("key_tps_token", tpsToken);
            intent.putExtra("key_transition_type", n.c.b);
            return intent;
        }

        public final Intent g(Context context, String keyword) {
            C1346t.f(context, "context");
            C1346t.f(keyword, "keyword");
            Intent intent = new Intent(context, (Class<?>) TpsWebViewActivity.class);
            intent.putExtra("key_keyword", keyword);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TpsWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebViewActivity$b;", "Lcom/disney/id/android/Q;", "", "jsBridgeType", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/webview/TpsWebViewActivity;Ljava/lang/String;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b implements Q {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String jsBridgeType;
        final /* synthetic */ TpsWebViewActivity b;

        public b(TpsWebViewActivity tpsWebViewActivity, String jsBridgeType) {
            C1346t.f(jsBridgeType, "jsBridgeType");
            this.b = tpsWebViewActivity;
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
        public void a(P state) {
            C1346t.f(state, "state");
            if (state == P.d || state == P.a) {
                if (C1346t.a(this.jsBridgeType, "js_type_show_address_edit")) {
                    this.b.r6();
                }
                u uVar = this.b;
                FragmentManager supportFragmentManager = uVar.getSupportFragmentManager();
                C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                uVar.G7(uVar, supportFragmentManager);
            }
        }

        public /* synthetic */ b(TpsWebViewActivity tpsWebViewActivity, String str, int i, C1338k c1338k) {
            this(tpsWebViewActivity, (i & 1) != 0 ? "" : str);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TpsWebViewActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TpsWebViewActivity.this.l6().reload();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G A6(TpsWebViewActivity tpsWebViewActivity, TpsWebView tpsWebView, String str) {
        WebHistoryItem currentItem;
        tpsWebViewActivity.l6().setVisibility(tpsWebViewActivity.shouldShowErrorContent ? 8 : 0);
        tpsWebViewActivity.Z5().setVisibility(tpsWebViewActivity.shouldShowErrorContent ? 0 : 8);
        tpsWebViewActivity.hasPurchased = str != null ? new p("\\.*WECBF01003").b(str) : false;
        OlcToolbar olcToolbarH6 = tpsWebViewActivity.h6();
        Drawable drawableF = null;
        if (tpsWebView.canGoBack() && !tpsWebViewActivity.hasPurchased && !tpsWebViewActivity.shouldShowErrorContent) {
            drawableF = b0.f.f(tpsWebView.getResources(), R.drawable.icon_back_01, (Resources.Theme) null);
        }
        olcToolbarH6.setNavigationIcon(drawableF);
        WebBackForwardList webBackForwardListCopyBackForwardList = tpsWebViewActivity.l6().copyBackForwardList();
        C1346t.e(webBackForwardListCopyBackForwardList, "copyBackForwardList(...)");
        if (webBackForwardListCopyBackForwardList.getCurrentIndex() > 0 && (currentItem = webBackForwardListCopyBackForwardList.getCurrentItem()) != null) {
            tpsWebViewActivity.hasPassedHome = currentItem.getTitle().equals(tpsWebViewActivity.getString(R.string.label_buy_shop_home));
        }
        tpsWebViewActivity.A7(str);
        tpsWebViewActivity.o();
        tpsWebViewActivity.isFinishedLoading = true;
        return G.a;
    }

    private final void A7(String url) {
        if (url != null) {
            if ((url.length() > 0 ? url : null) != null) {
                p pVar = new p("^(https)://(shopping|stg-shopping|st-dshopping)\\.tokyodisneyresort\\.jp/(TPS/blank\\.html|landing\\.html|index\\.html|WECBF01003\\.html)[\\w/:%#$&?()~.=+\\-]*");
                p pVar2 = new p("^(https)://image\\.shopping\\.tokyodisneyresort\\.jp/sorry/[inf/]*(sorryaccess\\.html|unavailable\\.html|maintenance\\.html)");
                p pVar3 = new p("^http://olcfailover\\.tokyodisneyresort\\.co\\.jp/shopping/index\\.html");
                if (pVar.b(url) || pVar2.b(url) || pVar3.b(url) || this.hasPassedHome || this.isShowFirstCloseButton || this.shouldShowErrorContent) {
                    Menu menu = h6().getMenu();
                    C1346t.e(menu, "getMenu(...)");
                    if (menu.size() == 0) {
                        h6().x(R.menu.toolbar_close_button_right);
                        h6().setOnMenuItemClickListener(new Toolbar.h() { // from class: wa.w0
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                return TpsWebViewActivity.B7(this.a, menuItem);
                            }
                        });
                    }
                } else {
                    h6().getMenu().clear();
                }
            }
        }
        if (this.isFinishedLoading) {
            this.isShowFirstCloseButton = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B6(TpsWebView tpsWebView, final TpsWebViewActivity tpsWebViewActivity, final Uri it) {
        C1346t.f(it, "it");
        try {
            P0 p0 = P0.a;
            Context context = tpsWebView.getContext();
            C1346t.e(context, "getContext(...)");
            p0.n(context, new Ka.a() { // from class: wa.C0
                @Override // Ka.a
                public final Object invoke() {
                    return TpsWebViewActivity.C6(this.a, it);
                }
            });
        } catch (ActivityNotFoundException unused) {
            P0 p1 = P0.a;
            Context context2 = tpsWebView.getContext();
            C1346t.e(context2, "getContext(...)");
            p1.n(context2, new Ka.a() { // from class: wa.D0
                @Override // Ka.a
                public final Object invoke() {
                    return TpsWebViewActivity.D6(it, tpsWebViewActivity);
                }
            });
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B7(TpsWebViewActivity tpsWebViewActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.close) {
            return false;
        }
        tpsWebViewActivity.z7();
        tpsWebViewActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G C6(TpsWebViewActivity tpsWebViewActivity, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/pdf", "application/x-pdf"});
        tpsWebViewActivity.startActivity(intent);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G C7(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.q6(tpsWebViewActivity, tpsWebViewActivity.X2());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G D6(Uri uri, TpsWebViewActivity tpsWebViewActivity) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "text/html");
        tpsWebViewActivity.startActivity(intent);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G D7(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.startActivityForResult(jp.tokyodisneyresort.portalapp.ui.login.a.INSTANCE.a(tpsWebViewActivity), 1003);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E6(TpsWebViewActivity tpsWebViewActivity, int i, int i2) {
        tpsWebViewActivity.d6().setVisibility(i < i2 ? 0 : 8);
        tpsWebViewActivity.d6().setProgress(i);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E7(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.M6(TpsWebView.a.CANCEL.getCode());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F6(TpsWebViewActivity tpsWebViewActivity, String title) {
        C1346t.f(title, "title");
        tpsWebViewActivity.h6().setTitle(title);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void F7(boolean z, TpsWebViewActivity tpsWebViewActivity, String[] strArr) {
        if (!z) {
            tpsWebViewActivity.e7();
        } else {
            tpsWebViewActivity.startActivity(DetailMapActivity.Companion.h(DetailMapActivity.INSTANCE, tpsWebViewActivity, strArr, null, 4, null));
            tpsWebViewActivity.g7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G6(TpsWebViewActivity tpsWebViewActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.close) {
            return false;
        }
        tpsWebViewActivity.z7();
        tpsWebViewActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H6(TpsWebViewActivity tpsWebViewActivity, B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        if (tpsWebViewActivity.hasPurchased) {
            return G.a;
        }
        if (tpsWebViewActivity.l6().canGoBack()) {
            tpsWebViewActivity.l6().goBack();
        } else {
            tpsWebViewActivity.finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String H7(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_tps_token");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String I5(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_barcode_value");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void I6() {
        String string = getString(R.string.tps_callback_on_credit_card_edit_failed);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.S
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.J6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n I7(TpsWebViewActivity tpsWebViewActivity) {
        Serializable serializableExtra = tpsWebViewActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String J5(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_deep_link_query");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String K5(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_digest_id");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void K6() {
        String string = getString(R.string.tps_callback_on_credit_card_edit_succeeded);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.Q
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.L6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String L5(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_digest_password");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void M5(String swId, String accessToken) {
        final String string = (accessToken == null || accessToken.length() == 0 || swId == null || swId.length() == 0) ? getString(R.string.api_callback_on_request_access_token_failed) : getString(R.string.api_callback_on_request_access_token_succeeded, swId, accessToken);
        C1346t.c(string);
        l6().post(new Runnable() { // from class: wa.B0
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.O5(this.a, string);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void M6(String errorStatus) {
        String string = getString(R.string.tps_callback_on_login_failed, errorStatus);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.Y
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.N6((String) obj);
            }
        });
    }

    static /* synthetic */ void N5(TpsWebViewActivity tpsWebViewActivity, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        tpsWebViewActivity.M5(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O5(TpsWebViewActivity tpsWebViewActivity, String str) {
        tpsWebViewActivity.l6().evaluateJavascript(str, new ValueCallback() { // from class: wa.E0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.P5((String) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void O6(boolean isLoggedIn, String cid, String ctoken) {
        String string = getString(R.string.tps_callback_on_login_status_received, Boolean.valueOf(isLoggedIn), cid, ctoken);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.z0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.P6((String) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Q6(String cid, String ctoken, String refreshToken) {
        String string = getString(R.string.tps_callback_on_login_succeeded, cid, ctoken, refreshToken);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.I
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.R6((String) obj);
            }
        });
    }

    private final p079za.q<String, String> S5(Uri uri, String digestId, String digestPassword) {
        return (digestId == null || digestId.length() <= 0 || digestPassword == null || digestPassword.length() <= 0) ? new p079za.q<>(l1.k(uri), l1.g(uri)) : new p079za.q<>(digestId, digestPassword);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void S6() {
        String string = getString(R.string.tps_callback_on_qrcode_detection_canceled);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.J
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.T6((String) obj);
            }
        });
    }

    private final String T5() {
        return (String) this.barcode.getValue();
    }

    private final RelativeLayout U5() {
        return (RelativeLayout) this.container.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void U6(String qrCode) {
        String string = getString(R.string.tps_callback_on_qrcode_detection_succeeded, qrCode);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.I0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.V6((String) obj);
            }
        });
    }

    private final String V5() {
        return (String) this.deepLinkQuery.getValue();
    }

    private final String W5() {
        return (String) this.digestId.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void W6(String refreshToken) {
        String string = getString(R.string.tps_callback_on_refresh_token_received, refreshToken);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.A0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.X6((String) obj);
            }
        });
    }

    private final String X5() {
        return (String) this.digestPassword.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Y6() {
        String string = getString(R.string.tps_callback_on_request_location_failed);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.p0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.Z6((String) obj);
            }
        });
    }

    private final RelativeLayout Z5() {
        return (RelativeLayout) this.errorContent.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a7(String lat, String lng) {
        String string = getString(R.string.tps_callback_on_request_location_succeeded, lat, lng);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.r0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.b7((String) obj);
            }
        });
    }

    private final String b6() {
        return (String) this.itemCode.getValue();
    }

    private final String c6() {
        return (String) this.keyword.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c7() {
        String string = getString(R.string.tps_callback_on_share_closed);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.a0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.d7((String) obj);
            }
        });
    }

    private final ProgressBar d6() {
        return (ProgressBar) this.progressBar.getValue();
    }

    private final String e6() {
        return (String) this.recommendGoodsUrl.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e7() {
        String string = getString(R.string.tps_callback_on_show_map_failed);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.s0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.f7((String) obj);
            }
        });
    }

    private final Button f6() {
        return (Button) this.retry.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g7() {
        String string = getString(R.string.tps_callback_on_show_map_succeeded);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.y0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.h7((String) obj);
            }
        });
    }

    private final OlcToolbar h6() {
        return (OlcToolbar) this.toolbar.getValue();
    }

    private final String i6() {
        return (String) this.tpsToken.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i7(TpsWebViewActivity tpsWebViewActivity, RequestStatus it) {
        String url;
        C1346t.f(it, "it");
        if (it.d() == s.REQUESTING && ((url = tpsWebViewActivity.l6().getUrl()) == null || url.length() == 0)) {
            tpsWebViewActivity.d6().setVisibility(0);
            tpsWebViewActivity.d6().setProgress(10);
        }
        return G.a;
    }

    private final n j6() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j7(TpsWebViewActivity tpsWebViewActivity, String it) {
        C1346t.f(it, "it");
        tpsWebViewActivity.l6().setVisibility(0);
        tpsWebViewActivity.Z5().setVisibility(8);
        if (!tpsWebViewActivity.isFinishedLoading && !C1346t.a(tpsWebViewActivity.l6().getUrl(), it)) {
            tpsWebViewActivity.l6().loadUrl(it);
        }
        tpsWebViewActivity.f6().setOnClickListener(tpsWebViewActivity.new d());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G k7(final TpsWebViewActivity tpsWebViewActivity, final B8.b it) {
        C1346t.f(it, "it");
        tpsWebViewActivity.o();
        K.s(tpsWebViewActivity, it.getError(), new Ka.a() { // from class: wa.u0
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.l7();
            }
        }, new Ka.a() { // from class: wa.v0
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.m7(this.a, it);
            }
        }, L.SNACKBAR, null, false, 96, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TpsWebView l6() {
        return (TpsWebView) this.webView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l7() {
        return G.a;
    }

    private final boolean m6() {
        return ((Boolean) this.isPurchaseHistory.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m7(TpsWebViewActivity tpsWebViewActivity, B8.b bVar) {
        p066w8.d dVarY5 = tpsWebViewActivity.Y5();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarY5, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean n6(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getBooleanExtra("key_purchase_history_flag", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void n7(String ticketNo, String encryptTicketNo) {
        String string = getString(R.string.tps_callback_on_ticket_selected, ticketNo, encryptTicketNo);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.n0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.o7((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String o6(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_item_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String p6(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_keyword");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p7() {
        String string = getString(R.string.tps_callback_on_ticket_selection_canceled);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.J0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.q7((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void r6() {
        final String string = getString(R.string.tps_callback_on_address_edit_closed);
        C1346t.e(string, "getString(...)");
        l6().post(new Runnable() { // from class: wa.H
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.s6(this.a, string);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String r7(TpsWebViewActivity tpsWebViewActivity) {
        return tpsWebViewActivity.getIntent().getStringExtra("key_recommend_goods_url");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s6(TpsWebViewActivity tpsWebViewActivity, String str) {
        tpsWebViewActivity.l6().evaluateJavascript(str, new ValueCallback() { // from class: wa.q0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.t6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s7(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.x7();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t7(TpsWebViewActivity tpsWebViewActivity, String str, String str2, String str3, String str4, String str5) {
        C1346t.c(str3);
        C1346t.c(str5);
        tpsWebViewActivity.w6(str, str2, str3, str4, str5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void u6(String decoded) {
        String string = getString(R.string.tps_callback_on_barcode_detection_succeeded, decoded);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.o0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.v6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u7(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.Y6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v7(TpsWebViewActivity tpsWebViewActivity, String str, String str2) {
        tpsWebViewActivity.a7(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void w6(String osType, String osVersion, String deviceName, String appVersion, String language) {
        String string = getString(R.string.tps_callback_on_common_info_received, osType, osVersion, deviceName, appVersion, language);
        C1346t.e(string, "getString(...)");
        l6().evaluateJavascript(string, new ValueCallback() { // from class: wa.t0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TpsWebViewActivity.x6((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void w7(TpsWebViewActivity tpsWebViewActivity, boolean z, N n, N n2) {
        tpsWebViewActivity.O6(z, (String) n.a, (String) n2.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y6(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.shouldShowErrorContent = false;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void y7(TpsWebViewActivity tpsWebViewActivity, N n) {
        tpsWebViewActivity.W6((String) n.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z6(TpsWebViewActivity tpsWebViewActivity) {
        tpsWebViewActivity.shouldShowErrorContent = true;
        return G.a;
    }

    private final void z7() {
        if (e6() == null || l6().canGoBack()) {
            return;
        }
        X2().L1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void C() {
        B7.a aVar = B7.a.a;
        final String strL = aVar.l();
        final String str = Build.DEVICE;
        final String strC = aVar.c(this);
        final String language = Locale.JAPANESE.getLanguage();
        final String str2 = "Android";
        l6().post(new Runnable() { // from class: wa.O
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.t7(this.a, str2, strL, str, strC, language);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void F0() {
        startActivityForResult(FunderfulQRScanActivity.INSTANCE.a(this), 1006);
    }

    public void G7(Context context, FragmentManager fragmentManager) {
        InterfaceC1284h0.b.h(this, context, fragmentManager);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void H() {
        C1423e c1423e = new C1423e(new Ka.a() { // from class: wa.W
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.D7(this.a);
            }
        });
        c1423e.c0(new Ka.a() { // from class: wa.X
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.E7(this.a);
            }
        });
        c1423e.N(getSupportFragmentManager(), "BeforeLoginDialogFragment");
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void N0(TokenCallbackData data) {
        C1346t.f(data, "data");
        N5(this, null, null, 3, null);
    }

    public final N3 Q5() {
        N3 n3 = this.actionCreator;
        if (n3 != null) {
            return n3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final q<User> R5() {
        q<User> qVar = this.asyncUserDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncUserDispatcher");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void T0(String cid, String ticketNo, int payment, int settlementAmount, String settlementDate) {
        C1346t.f(cid, "cid");
        C1346t.f(ticketNo, "ticketNo");
        C1346t.f(settlementDate, "settlementDate");
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void V() {
        l0.a.b(new b(this, "js_type_show_address_edit"), new Ka.a() { // from class: wa.Z
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.C7(this.a);
            }
        });
    }

    @Override // I8.q0
    public View V2() {
        return U5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void W(UpdateProfileCallbackData data) {
        C1346t.f(data, "data");
        List<String> listA = InterfaceC1284h0.INSTANCE.a();
        if (listA == null || !listA.isEmpty()) {
            for (String str : listA) {
                OneIDError error = data.getError();
                if (C1346t.a(str, error != null ? error.getCode() : null)) {
                    FragmentManager supportFragmentManager = getSupportFragmentManager();
                    C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                    G7(this, supportFragmentManager);
                    break;
                }
            }
        }
        r6();
    }

    public final p066w8.d Y5() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void Z(int codeType, final String[] locationCodes, String[] productNames) {
        C1346t.f(locationCodes, "locationCodes");
        C1346t.f(productNames, "productNames");
        ArrayList arrayList = new ArrayList();
        for (String str : locationCodes) {
            Shop shopK = a6().K(str);
            if (shopK != null) {
                arrayList.add(shopK);
            }
        }
        final boolean z = !arrayList.isEmpty();
        runOnUiThread(new Runnable() { // from class: wa.K
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.F7(z, this, locationCodes);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void a() {
        l0.a.b(new b(this, null, 1, 0 == true ? 1 : 0), new Ka.a() { // from class: wa.F
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.s7(this.a);
            }
        });
    }

    public final f a6() {
        f fVar = this.facilityLogic;
        if (fVar != null) {
            return fVar;
        }
        C1346t.w("facilityLogic");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void c() {
        startActivityForResult(CreditInfoActivity.Companion.b(CreditInfoActivity.INSTANCE, this, null, 2, null), 1002);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void e() {
        LatLng latlng = ((LocationState) Y2().getStore().b()).getLatlng();
        double d2 = latlng.a;
        if (d2 == 0.0d || latlng.b == 0.0d) {
            l6().post(new Runnable() { // from class: wa.M
                @Override // java.lang.Runnable
                public final void run() {
                    TpsWebViewActivity.u7(this.a);
                }
            });
            return;
        }
        final String strValueOf = String.valueOf(d2);
        final String strValueOf2 = String.valueOf(latlng.b);
        l6().post(new Runnable() { // from class: wa.N
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.v7(this.a, strValueOf, strValueOf2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarJ6 = j6();
        if (nVarJ6 != null) {
            nVarJ6.a(this);
        }
    }

    public final TpsWebViewScreenStore g6() {
        TpsWebViewScreenStore tpsWebViewScreenStore = this.store;
        if (tpsWebViewScreenStore != null) {
            return tpsWebViewScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void j(TokenCallbackData data) {
        C1346t.f(data, "data");
        Token token = data.getToken();
        String swid = token != null ? token.getSwid() : null;
        Token token2 = data.getToken();
        M5(swid, token2 != null ? token2.getAccessToken() : null);
    }

    public final o4 k6() {
        o4 o4Var = this.userActionCreator;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActionCreator");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void n() {
        startActivityForResult(new Intent((Context) this, (Class<?>) TpsTicketSelectActivity.class), 1004);
    }

    @Override // I8.q0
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
                    u6(string5);
                    break;
                }
                break;
            case 1001:
                r6();
                break;
            case 1002:
                if (resultCode != -1) {
                    I6();
                } else {
                    K6();
                }
                break;
            case 1003:
                Bundle extras4 = data != null ? data.getExtras() : null;
                if (resultCode != -1) {
                    if (extras4 == null || (code = extras4.getString("key_result_error_for_tps")) == null) {
                        code = TpsWebView.a.CANCEL.getCode();
                    }
                    M6(code);
                } else {
                    if (extras4 == null || (string = extras4.getString("key_result_cid")) == null) {
                        string = "";
                    }
                    if (C1346t.a(string, "NOT_INITIALIZED_ID")) {
                        string = "";
                    }
                    if (extras4 == null || (string2 = extras4.getString("key_result_ctoken")) == null) {
                        string2 = "";
                    }
                    if (C1346t.a(string2, "NOT_INITIALIZED_TOKEN")) {
                        string2 = "";
                    }
                    if (extras4 == null || (string3 = extras4.getString("key_result_refresh_token")) == null) {
                        string3 = "";
                    }
                    Q6(string, string2, C1346t.a(string3, "NOT_INITIALIZED_REFRESH_TOKEN") ? "" : string3);
                }
                break;
            case 1004:
                if (resultCode == -1) {
                    if (data == null || (extras = data.getExtras()) == null) {
                        p7();
                        break;
                    } else {
                        String string6 = extras.getString("result_ticket_no");
                        String string7 = extras.getString("result_encrypt_ticket_no");
                        if (string6 != null && !Ua.s.i0(string6) && string7 != null && !Ua.s.i0(string7)) {
                            n7(string6, string7);
                            break;
                        }
                    }
                } else {
                    p7();
                    break;
                }
                break;
            case 1005:
                c7();
                break;
            case 1006:
                if (resultCode != -1) {
                    S6();
                } else if (data == null || (extras2 = data.getExtras()) == null || (string4 = extras2.getString("key_result_qr_code")) == null) {
                    S6();
                } else {
                    U6(string4);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        androidx.databinding.f.g(this, R.layout.activity_tps_web_view);
        y0 y0Var = y0.j;
        Uri uri = Uri.parse(U7.y0.a(y0Var));
        C1346t.c(uri);
        String strB = l1.b(uri);
        t1.b(l6());
        CookieManager.getInstance().setAcceptThirdPartyCookies(l6(), true);
        final TpsWebView tpsWebViewL6 = l6();
        tpsWebViewL6.setJsListener(this);
        D d2 = new D();
        p079za.q<String, String> qVarS5 = S5(uri, W5(), X5());
        String strA = qVarS5.a();
        String strB2 = qVarS5.b();
        d2.D(strA);
        d2.C(strB2);
        d2.A(new Ka.a() { // from class: wa.E
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.y6(this.a);
            }
        });
        d2.u(new Ka.a() { // from class: wa.P
            @Override // Ka.a
            public final Object invoke() {
                return TpsWebViewActivity.z6(this.a);
            }
        });
        d2.v(new Ka.l() { // from class: wa.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.A6(this.a, tpsWebViewL6, (String) obj);
            }
        });
        d2.x(new Ka.l() { // from class: wa.m0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.B6(tpsWebViewL6, this, (Uri) obj);
            }
        });
        tpsWebViewL6.setWebViewClient(d2);
        C1682t c1682t = new C1682t();
        c1682t.l(new Ka.p() { // from class: wa.x0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TpsWebViewActivity.E6(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        c1682t.m(new Ka.l() { // from class: wa.F0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.F6(this.a, (String) obj);
            }
        });
        tpsWebViewL6.setWebChromeClient(c1682t);
        h6().setNavigationOnClickListener(new c());
        h6().x(R.menu.toolbar_close_button_right);
        h6().setOnMenuItemClickListener(new Toolbar.h() { // from class: wa.G0
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return TpsWebViewActivity.G6(this.a, menuItem);
            }
        });
        q.g(R5(), new Ka.a[]{k6().W()}, null, null, 6, null);
        String strV5 = V5();
        String strC6 = c6();
        String strT5 = T5();
        String strI6 = i6();
        String strE6 = e6();
        String strB6 = b6();
        if (strV5 != null && strV5.length() != 0) {
            p066w8.d.c(Y5(), new ActionCreate[]{Q5().d(strB, strV5)}, null, null, 6, null);
        } else if (strC6 != null && strC6.length() != 0) {
            p066w8.d.c(Y5(), new ActionCreate[]{Q5().g(strB, strC6)}, null, null, 6, null);
        } else if (strT5 != null && strT5.length() != 0) {
            p066w8.d.c(Y5(), new ActionCreate[]{Q5().b(strB, strT5)}, null, null, 6, null);
        } else if (m6()) {
            p066w8.d.c(Y5(), new ActionCreate[]{Q5().e(strB)}, null, null, 6, null);
        } else if (strI6 != null && strI6.length() > 0 && strE6 != null && strE6.length() > 0) {
            this.isShowFirstCloseButton = true;
            p066w8.d.c(Y5(), new ActionCreate[]{Q5().f(strI6, strE6)}, null, null, 6, null);
        } else if (strI6 == null || strI6.length() <= 0 || strB6 == null || strB6.length() <= 0) {
            p066w8.d.c(Y5(), new ActionCreate[]{Q5().h(strB)}, null, null, 6, null);
        } else {
            p066w8.d.c(Y5(), new ActionCreate[]{Q5().c(strI6, strB6, U7.y0.a(y0Var))}, null, null, 6, null);
        }
        x4(this);
        X2().w1("ParkShopping_Top");
        n nVarJ6 = j6();
        if (nVarJ6 != null) {
            nVarJ6.c(this);
        }
        androidx.activity.D.b(getOnBackPressedDispatcher(), (m) null, false, new Ka.l() { // from class: wa.H0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.H6(this.a, (B) obj);
            }
        }, 3, (Object) null);
    }

    protected void onDestroy() {
        t1.a(l6());
        super.onDestroy();
    }

    protected void onNewIntent(Intent intent) {
        C1346t.f(intent, "intent");
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        X2().w1("ParkShopping_Top");
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        C1960z0.z(g6().f(), this, new Ka.l() { // from class: wa.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.i7(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(g6().I(), this, new Ka.l() { // from class: wa.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.j7(this.a, (String) obj);
            }
        });
        C1960z0.z(g6().a(), this, new Ka.l() { // from class: wa.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsWebViewActivity.k7(this.a, (b) obj);
            }
        });
    }

    protected void onStop() {
        super.onStop();
        A4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void p0(String message, String url) {
        C1346t.f(message, "message");
        C1346t.f(url, "url");
        Intent intentB = t.a.c(this).e(getString(R.string.label_tps_share_message, message, url)).f("text/plain").b();
        C1346t.e(intentB, "createChooserIntent(...)");
        X2().N1();
        startActivityForResult(intentB, 1005);
    }

    public void q6(Context context, U u) {
        InterfaceC1284h0.b.b(this, context, u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void s0() {
        T t;
        T t2;
        String strD;
        String strA;
        g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        final boolean zF = loginSession != null ? loginSession.f() : false;
        final N n = new N();
        g loginSession2 = ((User) g3().getUserStore().b()).getLoginSession();
        if (loginSession2 == null || (strA = loginSession2.a()) == null) {
            t = strA;
            t = "";
        }
        t = strA;
        n.a = t;
        if (C1346t.a(t, "NOT_INITIALIZED_ID")) {
            n.a = "";
        }
        final N n2 = new N();
        g loginSession3 = ((User) g3().getUserStore().b()).getLoginSession();
        if (loginSession3 == null || (strD = loginSession3.d()) == null) {
            t2 = strD;
            t2 = "";
        }
        t2 = strD;
        n2.a = t2;
        if (C1346t.a(t2, "NOT_INITIALIZED_TOKEN")) {
            n2.a = "";
        }
        l6().post(new Runnable() { // from class: wa.L
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.w7(this.a, zF, n, n2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void t() {
        T t;
        String strC;
        final N n = new N();
        g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        if (loginSession == null || (strC = loginSession.c()) == null) {
            t = strC;
            t = "";
        }
        t = strC;
        n.a = t;
        if (C1346t.a(t, "NOT_INITIALIZED_REFRESH_TOKEN")) {
            n.a = "";
        }
        l6().post(new Runnable() { // from class: wa.G
            @Override // java.lang.Runnable
            public final void run() {
                TpsWebViewActivity.y7(this.a, n);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void t0(UpdateProfileCallbackData data) {
        C1346t.f(data, "data");
        r6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView.c
    public void u0() {
        startActivityForResult(new Intent(GoodsBarcodeScanActivity.INSTANCE.a(this, false)), 1000);
    }

    public void x7() {
        InterfaceC1284h0.b.g(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P5(String str) {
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
    public static final void h7(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o7(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q7(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v6(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x6(String str) {
    }
}
