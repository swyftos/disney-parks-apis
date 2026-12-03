package jp.tokyodisneyresort.portalapp.ui.news;

import A8.AbstractC0269d;
import I8.q0;
import Ka.l;
import L8.Y;
import O7.i;
import O7.y0;
import P7.a;
import P9.j;
import T7.h;
import Tb.c;
import U7.C1946s;
import U7.C1960z0;
import U7.c1;
import Xb.b;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.BrazeWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1271b;
import jp.tokyodisneyresort.portalapp.utils.K;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.d;
import p066w8.u;
import p068wa.P0;
import p070x8.C1732g;
import p070x8.C1798o;
import p079za.G;

/* JADX INFO: compiled from: BrazeRoutingActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/BrazeRoutingActivity;", "LI8/q0;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "Ljp/tokyodisneyresort/portalapp/utils/b;", "a5", "(Ljp/tokyodisneyresort/portalapp/ui/news/a;)Ljp/tokyodisneyresort/portalapp/utils/b;", "", "b5", "(Ljp/tokyodisneyresort/portalapp/ui/news/a;)Ljava/lang/String;", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Lw8/d;", "F", "Lw8/d;", "N4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lx8/o;", "G", "Lx8/o;", "O4", "()Lx8/o;", "setStore", "(Lx8/o;)V", "store", "Lx8/g;", "H", "Lx8/g;", "M4", "()Lx8/g;", "setActionCreator", "(Lx8/g;)V", "actionCreator", "I", "Ljava/lang/String;", "itemCode", "J", "Ljp/tokyodisneyresort/portalapp/utils/b;", "actionType", "V", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class BrazeRoutingActivity extends q0 {

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public C1798o store;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public C1732g actionCreator;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private String itemCode;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private InterfaceC1271b actionType;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BrazeRoutingActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/BrazeRoutingActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "notificationEntry", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/news/a;)Landroid/content/Intent;", "", "KEY_NOTIFICATION_ENTRY", "Ljava/lang/String;", "ERROR_TAG_REQUEST_TPS_TOKEN", "ERROR_TAG_REQUEST_TPS_BASE_URL", "ERROR_TAG_BRAZE_FACILITY_DETAIL", "", "DELAY_EVENT_BUS", "J", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, a notificationEntry) {
            C1346t.f(context, "context");
            C1346t.f(notificationEntry, "notificationEntry");
            Intent intent = new Intent(context, (Class<?>) BrazeRoutingActivity.class);
            intent.putExtra("key_notification_entry", notificationEntry);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:132:0x02ec  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G P4(BrazeRoutingActivity brazeRoutingActivity, AbstractC0269d.BrazeActionTypeRouting notification) {
        C1346t.f(notification, "notification");
        a newsEntry = notification.getNewsEntry();
        if (newsEntry == null) {
            return G.a;
        }
        i.a aVarA5 = brazeRoutingActivity.a5(newsEntry);
        String strB5 = brazeRoutingActivity.b5(newsEntry);
        if (aVarA5 == C1277e.b.MESSAGE_DETAIL) {
            brazeRoutingActivity.startActivity(MessageDetailActivity.INSTANCE.a(brazeRoutingActivity, newsEntry.getId()));
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (aVarA5 == i.a.c || aVarA5 == i.a.d || aVarA5 == C1277e.b.WEB_VIEW || aVarA5 == C1277e.a.WEB_VIEW_TYPE_0 || aVarA5 == C1277e.a.WEB_VIEW_TYPE_1) {
            Uri uriK = c1.k(strB5);
            if (uriK != null) {
                BrazeWebViewActivity.Companion companion = BrazeWebViewActivity.INSTANCE;
                String string = uriK.toString();
                C1346t.e(string, "toString(...)");
                brazeRoutingActivity.startActivity(BrazeWebViewActivity.Companion.b(companion, brazeRoutingActivity, string, null, 4, null));
            }
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (aVarA5 == i.a.e || aVarA5 == C1277e.b.OPEN_BY_BROWSER || aVarA5 == C1277e.a.OPEN_BY_BROWSER) {
            final Uri uriK2 = c1.k(strB5);
            if (uriK2 != null) {
                final Y yG = P0.a.g(brazeRoutingActivity);
                yG.o(new l() { // from class: y9.j
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return BrazeRoutingActivity.Q4(yG, uriK2, (String) obj);
                    }
                });
                c<R> cVarF = c.y(300L, TimeUnit.MILLISECONDS).f(new C0());
                final l lVar = new l() { // from class: y9.k
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return BrazeRoutingActivity.R4(yG, (Long) obj);
                    }
                };
                cVarF.v(new b() { // from class: y9.b
                    @Override // Xb.b
                    public final void a(Object obj) {
                        BrazeRoutingActivity.S4(lVar, obj);
                    }
                });
            }
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (aVarA5 == i.a.f || aVarA5 == C1277e.b.WEB_VIEW_FOR_RESERVATION || aVarA5 == C1277e.a.WEB_VIEW_FOR_RESERVATION) {
            Uri uriK3 = c1.k(strB5);
            if (uriK3 != null) {
                Tvc2WebViewActivity.Companion companion2 = Tvc2WebViewActivity.INSTANCE;
                String string2 = uriK3.toString();
                C1346t.e(string2, "toString(...)");
                brazeRoutingActivity.startActivity(companion2.d(brazeRoutingActivity, string2, y0.b));
            }
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (aVarA5 == i.a.g || aVarA5 == C1277e.b.WEB_VIEW_DETAIL_TPS || aVarA5 == C1277e.a.WEB_VIEW_DETAIL_TPS) {
            if (strB5 == null) {
                brazeRoutingActivity.finish();
            } else {
                if (strB5.length() <= 0) {
                    strB5 = null;
                }
                if (strB5 != null) {
                    brazeRoutingActivity.itemCode = strB5;
                    brazeRoutingActivity.N4().b(new ActionCreate[]{brazeRoutingActivity.M4().h()}, u.FULL_SCREEN, "error_tag_request_tps_token");
                } else {
                    brazeRoutingActivity.finish();
                }
            }
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
        } else if (aVarA5 == i.a.h || aVarA5 == C1277e.b.FACILITY_DETAIL_ATTRACTION || aVarA5 == C1277e.a.FACILITY_DETAIL_ATTRACTION) {
            if (strB5 != null) {
                brazeRoutingActivity.actionType = aVarA5;
                d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().e(strB5, h.b)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
        } else if (aVarA5 == i.a.i || aVarA5 == C1277e.b.FACILITY_DETAIL_ENTERTAINMENT || aVarA5 == C1277e.a.FACILITY_DETAIL_ENTERTAINMENT) {
            if (strB5 != null) {
                brazeRoutingActivity.actionType = aVarA5;
                d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().e(strB5, h.c)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
        } else if (aVarA5 == i.a.j || aVarA5 == C1277e.b.FACILITY_DETAIL_GREETING || aVarA5 == C1277e.a.FACILITY_DETAIL_GREETING) {
            if (strB5 != null) {
                brazeRoutingActivity.actionType = aVarA5;
                d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().e(strB5, h.d)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
        } else if (aVarA5 == i.a.k || aVarA5 == C1277e.b.FACILITY_DETAIL_RESTAURANT || aVarA5 == C1277e.a.FACILITY_DETAIL_RESTAURANT) {
            if (strB5 != null) {
                brazeRoutingActivity.actionType = aVarA5;
                d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().e(strB5, h.e)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
        } else if (aVarA5 == i.a.l || aVarA5 == C1277e.b.FACILITY_DETAIL_SHOP || aVarA5 == C1277e.a.FACILITY_DETAIL_SHOP) {
            if (strB5 != null) {
                brazeRoutingActivity.actionType = aVarA5;
                d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().e(strB5, h.f)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
        } else if (aVarA5 == i.a.m || aVarA5 == C1277e.b.WEB_VIEW_FACILITY_RESTAURANT || aVarA5 == C1277e.a.WEB_VIEW_FACILITY_RESTAURANT) {
            if (strB5 != null) {
                brazeRoutingActivity.actionType = aVarA5;
                d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().e(strB5, h.e)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
        } else if (aVarA5 == i.a.n || aVarA5 == C1277e.b.PHOTO_LIST || aVarA5 == C1277e.a.PHOTO_LIST) {
            brazeRoutingActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, brazeRoutingActivity, j.MY_PHOTO, false, null, n.c.b, 12, null));
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (aVarA5 == i.a.o || aVarA5 == C1277e.b.BRAZE_CONTENT_CARDS || aVarA5 == C1277e.a.BRAZE_CONTENT_CARDS) {
            brazeRoutingActivity.startActivity(new Intent((Context) brazeRoutingActivity, (Class<?>) BrazeContentCardsActivity.class));
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (aVarA5 == null) {
            d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(Y y, Uri uri, String it) {
        C1346t.f(it, "it");
        y.startActivity(new Intent("android.intent.action.VIEW", uri));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(Y y, Long l) {
        X8.a.a.b(new ShowDialogEvent(y, "OlcBlurDialogFragment"));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S4(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(BrazeRoutingActivity brazeRoutingActivity, String it) {
        C1346t.f(it, "it");
        d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().g()}, null, "error_tag_request_tps_base_url", 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G U4(BrazeRoutingActivity brazeRoutingActivity, String it) {
        C1346t.f(it, "it");
        TpsWebViewActivity.Companion companion = TpsWebViewActivity.INSTANCE;
        String str = (String) brazeRoutingActivity.O4().O().e();
        String str2 = brazeRoutingActivity.itemCode;
        if (str2 == null) {
            C1346t.w("itemCode");
            str2 = null;
        }
        brazeRoutingActivity.startActivity(companion.b(brazeRoutingActivity, str, str2));
        brazeRoutingActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G V4(BrazeRoutingActivity brazeRoutingActivity, String it) {
        C1346t.f(it, "it");
        brazeRoutingActivity.startActivity(BrazeWebViewActivity.Companion.b(BrazeWebViewActivity.INSTANCE, brazeRoutingActivity, it, null, 4, null));
        brazeRoutingActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G W4(BrazeRoutingActivity brazeRoutingActivity, P7.a it) {
        h hVar;
        C1346t.f(it, "it");
        InterfaceC1271b interfaceC1271b = brazeRoutingActivity.actionType;
        i.a aVar = null;
        if (interfaceC1271b == null) {
            C1346t.w("actionType");
            interfaceC1271b = null;
        }
        if (interfaceC1271b != C1277e.a.WEB_VIEW_FACILITY_RESTAURANT) {
            InterfaceC1271b interfaceC1271b2 = brazeRoutingActivity.actionType;
            if (interfaceC1271b2 == null) {
                C1346t.w("actionType");
                interfaceC1271b2 = null;
            }
            if (interfaceC1271b2 != C1277e.b.WEB_VIEW_FACILITY_RESTAURANT) {
                InterfaceC1271b interfaceC1271b3 = brazeRoutingActivity.actionType;
                if (interfaceC1271b3 == null) {
                    C1346t.w("actionType");
                    interfaceC1271b3 = null;
                }
                if (interfaceC1271b3 != i.a.m) {
                    i.a aVar2 = brazeRoutingActivity.actionType;
                    if (aVar2 == null) {
                        C1346t.w("actionType");
                    } else {
                        aVar = aVar2;
                    }
                    if (aVar == i.a.h || aVar == C1277e.b.FACILITY_DETAIL_ATTRACTION || aVar == C1277e.a.FACILITY_DETAIL_ATTRACTION) {
                        hVar = h.b;
                    } else if (aVar == i.a.i || aVar == C1277e.b.FACILITY_DETAIL_ENTERTAINMENT || aVar == C1277e.a.FACILITY_DETAIL_ENTERTAINMENT) {
                        hVar = h.c;
                    } else if (aVar == i.a.j || aVar == C1277e.b.FACILITY_DETAIL_GREETING || aVar == C1277e.a.FACILITY_DETAIL_GREETING) {
                        hVar = h.d;
                    } else if (aVar == i.a.k || aVar == C1277e.b.FACILITY_DETAIL_RESTAURANT || aVar == C1277e.a.FACILITY_DETAIL_RESTAURANT) {
                        hVar = h.e;
                    } else {
                        if (aVar != i.a.l && aVar != C1277e.b.FACILITY_DETAIL_SHOP && aVar != C1277e.a.FACILITY_DETAIL_SHOP) {
                            throw new IllegalStateException("Unexpected Calls: " + brazeRoutingActivity);
                        }
                        hVar = h.f;
                    }
                    brazeRoutingActivity.startActivity(DetailActivity.Companion.b(DetailActivity.INSTANCE, brazeRoutingActivity, it.getId(), hVar, false, null, false, false, n.c.b, 120, null));
                    brazeRoutingActivity.finish();
                    return G.a;
                }
            }
        }
        d.c(brazeRoutingActivity.N4(), new ActionCreate[]{brazeRoutingActivity.M4().f(it.a4())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G X4(final BrazeRoutingActivity brazeRoutingActivity, B8.b it) {
        C1346t.f(it, "it");
        String errorTag = it.getErrorTag();
        if (C1346t.a(errorTag, "error_tag_request_tps_token")) {
            K.G(brazeRoutingActivity, null, C1946s.h(it.getError(), brazeRoutingActivity, false, null, 6, null), new Ka.a() { // from class: y9.h
                @Override // Ka.a
                public final Object invoke() {
                    return BrazeRoutingActivity.Y4(this.a);
                }
            });
        } else if (C1346t.a(errorTag, "error_tag_request_tps_base_url")) {
            Ka.a aVar = new Ka.a() { // from class: y9.i
                @Override // Ka.a
                public final Object invoke() {
                    return BrazeRoutingActivity.Z4(this.a);
                }
            };
            String string = brazeRoutingActivity.getString(R.string.label_tps_base_url_error_message);
            C1346t.e(string, "getString(...)");
            K.G(brazeRoutingActivity, null, string, aVar);
        } else {
            brazeRoutingActivity.finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Y4(BrazeRoutingActivity brazeRoutingActivity) {
        brazeRoutingActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Z4(BrazeRoutingActivity brazeRoutingActivity) {
        brazeRoutingActivity.finish();
        return G.a;
    }

    private final InterfaceC1271b a5(a aVar) {
        if (aVar instanceof a.BrazeNewsEntry) {
            return ((a.BrazeNewsEntry) aVar).getActionType();
        }
        if (aVar instanceof a.BrazeDeepLink) {
            return ((a.BrazeDeepLink) aVar).getActionType();
        }
        if (aVar instanceof a.BrazeBannerContentCard) {
            return ((a.BrazeBannerContentCard) aVar).getActionType();
        }
        return null;
    }

    private final String b5(a aVar) {
        if (aVar instanceof a.BrazeNewsEntry) {
            return ((a.BrazeNewsEntry) aVar).getUrl();
        }
        if (aVar instanceof a.BrazeDeepLink) {
            return ((a.BrazeDeepLink) aVar).getProcessValue();
        }
        if (aVar instanceof a.BrazeBannerContentCard) {
            return ((a.BrazeBannerContentCard) aVar).getProcessValue();
        }
        return null;
    }

    public final C1732g M4() {
        C1732g c1732g = this.actionCreator;
        if (c1732g != null) {
            return c1732g;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final d N4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final C1798o O4() {
        C1798o c1798o = this.store;
        if (c1798o != null) {
            return c1798o;
        }
        C1346t.w("store");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        C1960z0.z(O4().K(), this, new l() { // from class: y9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.P4(this.a, (AbstractC0269d.BrazeActionTypeRouting) obj);
            }
        });
        C1960z0.z(O4().O(), this, new l() { // from class: y9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.T4(this.a, (String) obj);
            }
        });
        C1960z0.z(O4().N(), this, new l() { // from class: y9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.U4(this.a, (String) obj);
            }
        });
        C1960z0.z(O4().M(), this, new l() { // from class: y9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.V4(this.a, (String) obj);
            }
        });
        C1960z0.z(O4().L(), this, new l() { // from class: y9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.W4(this.a, (a) obj);
            }
        });
        C1960z0.z(O4().a(), this, new l() { // from class: y9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.X4(this.a, (B8.b) obj);
            }
        });
        a aVar = (a) getIntent().getParcelableExtra("key_notification_entry");
        if (aVar == null) {
            finish();
            return;
        }
        if (aVar instanceof a.BrazeNewsEntry) {
            d.c(N4(), new ActionCreate[]{M4().k((a.BrazeNewsEntry) aVar)}, null, null, 6, null);
            return;
        }
        if (aVar instanceof a.BrazeDeepLink) {
            d.c(N4(), new ActionCreate[]{M4().j((a.BrazeDeepLink) aVar)}, null, null, 6, null);
        } else if (aVar instanceof a.BrazeBannerContentCard) {
            d.c(N4(), new ActionCreate[]{M4().i((a.BrazeBannerContentCard) aVar)}, null, null, 6, null);
        } else {
            finish();
        }
    }
}
