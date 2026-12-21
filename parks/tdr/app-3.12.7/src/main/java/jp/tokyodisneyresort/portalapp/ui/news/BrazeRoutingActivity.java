package jp.tokyodisneyresort.portalapp.ui.news;

import H8.p0;
import K8.Z;
import Ka.l;
import L7.DataUtilization;
import L7.y0;
import M7.a;
import O9.j;
import Q7.h;
import Tb.c;
import X8.ShowDialogEvent;
import Xb.b;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.BrazeWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C4372g;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4366d;
import jp.tokyodisneyresort.portalapp.utils.M;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p246sa.n;
import p283v8.ActionCreate;
import p283v8.d;
import p283v8.v;
import p285va.P0;
import p296w8.C5515g;
import p296w8.C5563o;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.e1;
import p335z8.AbstractC5797d;
import p337za.G;

/* JADX INFO: compiled from: BrazeRoutingActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/BrazeRoutingActivity;", "LH8/p0;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "Ljp/tokyodisneyresort/portalapp/utils/d;", "Y4", "(Ljp/tokyodisneyresort/portalapp/ui/news/a;)Ljp/tokyodisneyresort/portalapp/utils/d;", "", "Z4", "(Ljp/tokyodisneyresort/portalapp/ui/news/a;)Ljava/lang/String;", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Lv8/d;", "E", "Lv8/d;", "L4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lw8/o;", "F", "Lw8/o;", "M4", "()Lw8/o;", "setStore", "(Lw8/o;)V", "store", "Lw8/g;", "G", "Lw8/g;", "K4", "()Lw8/g;", "setActionCreator", "(Lw8/g;)V", "actionCreator", "H", "Ljava/lang/String;", "itemCode", "I", "Ljp/tokyodisneyresort/portalapp/utils/d;", "actionType", "J", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrazeRoutingActivity extends p0 {

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5563o store;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5515g actionCreator;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private String itemCode;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private InterfaceC4366d actionType;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BrazeRoutingActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/BrazeRoutingActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "notificationEntry", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/news/a;)Landroid/content/Intent;", "", "KEY_NOTIFICATION_ENTRY", "Ljava/lang/String;", "ERROR_TAG_REQUEST_TPS_TOKEN", "ERROR_TAG_REQUEST_TPS_BASE_URL", "ERROR_TAG_BRAZE_FACILITY_DETAIL", "", "DELAY_EVENT_BUS", "J", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, a notificationEntry) {
            C4448t.f(context, "context");
            C4448t.f(notificationEntry, "notificationEntry");
            Intent intent = new Intent(context, (Class<?>) BrazeRoutingActivity.class);
            intent.putExtra("key_notification_entry", notificationEntry);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:132:0x02ec  */
    public static final G N4(BrazeRoutingActivity brazeRoutingActivity, AbstractC5797d.BrazeActionTypeRouting notification) {
        C4448t.f(notification, "notification");
        a newsEntry = notification.getNewsEntry();
        if (newsEntry == null) {
            return G.f62060a;
        }
        InterfaceC4366d interfaceC4366dY4 = brazeRoutingActivity.Y4(newsEntry);
        String strZ4 = brazeRoutingActivity.Z4(newsEntry);
        if (interfaceC4366dY4 == C4372g.b.MESSAGE_DETAIL) {
            brazeRoutingActivity.startActivity(MessageDetailActivity.INSTANCE.a(brazeRoutingActivity, newsEntry.getId()));
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (interfaceC4366dY4 == DataUtilization.a.WEB_VIEW_TYPE_0 || interfaceC4366dY4 == DataUtilization.a.WEB_VIEW_TYPE_1 || interfaceC4366dY4 == C4372g.b.WEB_VIEW || interfaceC4366dY4 == C4372g.a.WEB_VIEW_TYPE_0 || interfaceC4366dY4 == C4372g.a.WEB_VIEW_TYPE_1) {
            Uri uriL = e1.l(strZ4);
            if (uriL != null) {
                BrazeWebViewActivity.Companion companion = BrazeWebViewActivity.INSTANCE;
                String string = uriL.toString();
                C4448t.e(string, "toString(...)");
                brazeRoutingActivity.startActivity(BrazeWebViewActivity.Companion.b(companion, brazeRoutingActivity, string, null, 4, null));
            }
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (interfaceC4366dY4 == DataUtilization.a.OPEN_BY_BROWSER || interfaceC4366dY4 == C4372g.b.OPEN_BY_BROWSER || interfaceC4366dY4 == C4372g.a.OPEN_BY_BROWSER) {
            final Uri uriL2 = e1.l(strZ4);
            if (uriL2 != null) {
                final Z zG = P0.f57553a.g(brazeRoutingActivity);
                zG.p(new l() { // from class: x9.j
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return BrazeRoutingActivity.O4(zG, uriL2, (String) obj);
                    }
                });
                c<R> cVarF = c.y(300L, TimeUnit.MILLISECONDS).f(new E0());
                final l lVar = new l() { // from class: x9.k
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return BrazeRoutingActivity.P4(zG, (Long) obj);
                    }
                };
                cVarF.v(new b() { // from class: x9.b
                    @Override // Xb.b
                    public final void a(Object obj) {
                        BrazeRoutingActivity.Q4(lVar, obj);
                    }
                });
            }
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (interfaceC4366dY4 == DataUtilization.a.WEB_VIEW_FOR_RESERVATION || interfaceC4366dY4 == C4372g.b.WEB_VIEW_FOR_RESERVATION || interfaceC4366dY4 == C4372g.a.WEB_VIEW_FOR_RESERVATION) {
            Uri uriL3 = e1.l(strZ4);
            if (uriL3 != null) {
                Tvc2WebViewActivity.Companion companion2 = Tvc2WebViewActivity.INSTANCE;
                String string2 = uriL3.toString();
                C4448t.e(string2, "toString(...)");
                brazeRoutingActivity.startActivity(companion2.d(brazeRoutingActivity, string2, y0.TVC2_BUY_TICKET));
            }
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (interfaceC4366dY4 == DataUtilization.a.WEB_VIEW_DETAIL_TPS || interfaceC4366dY4 == C4372g.b.WEB_VIEW_DETAIL_TPS || interfaceC4366dY4 == C4372g.a.WEB_VIEW_DETAIL_TPS) {
            if (strZ4 == null) {
                brazeRoutingActivity.finish();
            } else {
                if (strZ4.length() <= 0) {
                    strZ4 = null;
                }
                if (strZ4 != null) {
                    brazeRoutingActivity.itemCode = strZ4;
                    brazeRoutingActivity.L4().b(new ActionCreate[]{brazeRoutingActivity.K4().h()}, v.FULL_SCREEN, "error_tag_request_tps_token");
                } else {
                    brazeRoutingActivity.finish();
                }
            }
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
        } else if (interfaceC4366dY4 == DataUtilization.a.FACILITY_DETAIL_ATTRACTION || interfaceC4366dY4 == C4372g.b.FACILITY_DETAIL_ATTRACTION || interfaceC4366dY4 == C4372g.a.FACILITY_DETAIL_ATTRACTION) {
            if (strZ4 != null) {
                brazeRoutingActivity.actionType = interfaceC4366dY4;
                d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().e(strZ4, h.ATTRACTION)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
        } else if (interfaceC4366dY4 == DataUtilization.a.FACILITY_DETAIL_ENTERTAINMENT || interfaceC4366dY4 == C4372g.b.FACILITY_DETAIL_ENTERTAINMENT || interfaceC4366dY4 == C4372g.a.FACILITY_DETAIL_ENTERTAINMENT) {
            if (strZ4 != null) {
                brazeRoutingActivity.actionType = interfaceC4366dY4;
                d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().e(strZ4, h.ENTERTAINMENT)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
        } else if (interfaceC4366dY4 == DataUtilization.a.FACILITY_DETAIL_GREETING || interfaceC4366dY4 == C4372g.b.FACILITY_DETAIL_GREETING || interfaceC4366dY4 == C4372g.a.FACILITY_DETAIL_GREETING) {
            if (strZ4 != null) {
                brazeRoutingActivity.actionType = interfaceC4366dY4;
                d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().e(strZ4, h.GREETING)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
        } else if (interfaceC4366dY4 == DataUtilization.a.FACILITY_DETAIL_RESTAURANT || interfaceC4366dY4 == C4372g.b.FACILITY_DETAIL_RESTAURANT || interfaceC4366dY4 == C4372g.a.FACILITY_DETAIL_RESTAURANT) {
            if (strZ4 != null) {
                brazeRoutingActivity.actionType = interfaceC4366dY4;
                d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().e(strZ4, h.RESTAURANT)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
        } else if (interfaceC4366dY4 == DataUtilization.a.FACILITY_DETAIL_SHOP || interfaceC4366dY4 == C4372g.b.FACILITY_DETAIL_SHOP || interfaceC4366dY4 == C4372g.a.FACILITY_DETAIL_SHOP) {
            if (strZ4 != null) {
                brazeRoutingActivity.actionType = interfaceC4366dY4;
                d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().e(strZ4, h.SHOP)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
        } else if (interfaceC4366dY4 == DataUtilization.a.WEB_VIEW_FACILITY_RESTAURANT || interfaceC4366dY4 == C4372g.b.WEB_VIEW_FACILITY_RESTAURANT || interfaceC4366dY4 == C4372g.a.WEB_VIEW_FACILITY_RESTAURANT) {
            if (strZ4 != null) {
                brazeRoutingActivity.actionType = interfaceC4366dY4;
                d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().e(strZ4, h.RESTAURANT)}, null, "error_tag_braze_facility_detail", 2, null);
            } else {
                brazeRoutingActivity.finish();
            }
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
        } else if (interfaceC4366dY4 == DataUtilization.a.PHOTO_LIST || interfaceC4366dY4 == C4372g.b.PHOTO_LIST || interfaceC4366dY4 == C4372g.a.PHOTO_LIST) {
            brazeRoutingActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, brazeRoutingActivity, j.MY_PHOTO, false, null, n.c.f51690b, 12, null));
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (interfaceC4366dY4 == DataUtilization.a.BRAZE_CONTENT_CARDS || interfaceC4366dY4 == C4372g.b.BRAZE_CONTENT_CARDS || interfaceC4366dY4 == C4372g.a.BRAZE_CONTENT_CARDS) {
            brazeRoutingActivity.startActivity(new Intent(brazeRoutingActivity, (Class<?>) BrazeContentCardsActivity.class));
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        } else if (interfaceC4366dY4 == null) {
            d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().d()}, null, null, 6, null);
            brazeRoutingActivity.finish();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(Z z10, Uri uri, String it) {
        C4448t.f(it, "it");
        z10.startActivity(new Intent("android.intent.action.VIEW", uri));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P4(Z z10, Long l10) {
        W8.a.f12775a.b(new ShowDialogEvent(z10, "OlcBlurDialogFragment"));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q4(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(BrazeRoutingActivity brazeRoutingActivity, String it) {
        C4448t.f(it, "it");
        d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().g()}, null, "error_tag_request_tps_base_url", 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(BrazeRoutingActivity brazeRoutingActivity, String it) {
        C4448t.f(it, "it");
        TpsWebViewActivity.Companion companion = TpsWebViewActivity.INSTANCE;
        String strE = brazeRoutingActivity.M4().O().e();
        String str = brazeRoutingActivity.itemCode;
        if (str == null) {
            C4448t.w("itemCode");
            str = null;
        }
        brazeRoutingActivity.startActivity(companion.b(brazeRoutingActivity, strE, str));
        brazeRoutingActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(BrazeRoutingActivity brazeRoutingActivity, String it) {
        C4448t.f(it, "it");
        brazeRoutingActivity.startActivity(BrazeWebViewActivity.Companion.b(BrazeWebViewActivity.INSTANCE, brazeRoutingActivity, it, null, 4, null));
        brazeRoutingActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(BrazeRoutingActivity brazeRoutingActivity, M7.a it) {
        h hVar;
        C4448t.f(it, "it");
        InterfaceC4366d interfaceC4366d = brazeRoutingActivity.actionType;
        InterfaceC4366d interfaceC4366d2 = null;
        if (interfaceC4366d == null) {
            C4448t.w("actionType");
            interfaceC4366d = null;
        }
        if (interfaceC4366d != C4372g.a.WEB_VIEW_FACILITY_RESTAURANT) {
            InterfaceC4366d interfaceC4366d3 = brazeRoutingActivity.actionType;
            if (interfaceC4366d3 == null) {
                C4448t.w("actionType");
                interfaceC4366d3 = null;
            }
            if (interfaceC4366d3 != C4372g.b.WEB_VIEW_FACILITY_RESTAURANT) {
                InterfaceC4366d interfaceC4366d4 = brazeRoutingActivity.actionType;
                if (interfaceC4366d4 == null) {
                    C4448t.w("actionType");
                    interfaceC4366d4 = null;
                }
                if (interfaceC4366d4 != DataUtilization.a.WEB_VIEW_FACILITY_RESTAURANT) {
                    InterfaceC4366d interfaceC4366d5 = brazeRoutingActivity.actionType;
                    if (interfaceC4366d5 == null) {
                        C4448t.w("actionType");
                    } else {
                        interfaceC4366d2 = interfaceC4366d5;
                    }
                    if (interfaceC4366d2 == DataUtilization.a.FACILITY_DETAIL_ATTRACTION || interfaceC4366d2 == C4372g.b.FACILITY_DETAIL_ATTRACTION || interfaceC4366d2 == C4372g.a.FACILITY_DETAIL_ATTRACTION) {
                        hVar = h.ATTRACTION;
                    } else if (interfaceC4366d2 == DataUtilization.a.FACILITY_DETAIL_ENTERTAINMENT || interfaceC4366d2 == C4372g.b.FACILITY_DETAIL_ENTERTAINMENT || interfaceC4366d2 == C4372g.a.FACILITY_DETAIL_ENTERTAINMENT) {
                        hVar = h.ENTERTAINMENT;
                    } else if (interfaceC4366d2 == DataUtilization.a.FACILITY_DETAIL_GREETING || interfaceC4366d2 == C4372g.b.FACILITY_DETAIL_GREETING || interfaceC4366d2 == C4372g.a.FACILITY_DETAIL_GREETING) {
                        hVar = h.GREETING;
                    } else if (interfaceC4366d2 == DataUtilization.a.FACILITY_DETAIL_RESTAURANT || interfaceC4366d2 == C4372g.b.FACILITY_DETAIL_RESTAURANT || interfaceC4366d2 == C4372g.a.FACILITY_DETAIL_RESTAURANT) {
                        hVar = h.RESTAURANT;
                    } else {
                        if (interfaceC4366d2 != DataUtilization.a.FACILITY_DETAIL_SHOP && interfaceC4366d2 != C4372g.b.FACILITY_DETAIL_SHOP && interfaceC4366d2 != C4372g.a.FACILITY_DETAIL_SHOP) {
                            throw new IllegalStateException("Unexpected Calls: " + brazeRoutingActivity);
                        }
                        hVar = h.SHOP;
                    }
                    brazeRoutingActivity.startActivity(DetailActivity.Companion.b(DetailActivity.INSTANCE, brazeRoutingActivity, it.getId(), hVar, false, null, false, false, n.c.f51690b, 120, null));
                    brazeRoutingActivity.finish();
                    return G.f62060a;
                }
            }
        }
        d.c(brazeRoutingActivity.L4(), new ActionCreate[]{brazeRoutingActivity.K4().f(it.a4())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(final BrazeRoutingActivity brazeRoutingActivity, A8.b it) {
        C4448t.f(it, "it");
        String errorTag = it.getErrorTag();
        if (C4448t.a(errorTag, "error_tag_request_tps_token")) {
            M.G(brazeRoutingActivity, null, C5742s.h(it.getError(), brazeRoutingActivity, false, null, 6, null), new Ka.a() { // from class: x9.h
                @Override // Ka.a
                public final Object invoke() {
                    return BrazeRoutingActivity.W4(this.f60500a);
                }
            });
        } else if (C4448t.a(errorTag, "error_tag_request_tps_base_url")) {
            Ka.a aVar = new Ka.a() { // from class: x9.i
                @Override // Ka.a
                public final Object invoke() {
                    return BrazeRoutingActivity.X4(this.f60501a);
                }
            };
            String string = brazeRoutingActivity.getString(R$string.label_tps_base_url_error_message);
            C4448t.e(string, "getString(...)");
            M.G(brazeRoutingActivity, null, string, aVar);
        } else {
            brazeRoutingActivity.finish();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(BrazeRoutingActivity brazeRoutingActivity) {
        brazeRoutingActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(BrazeRoutingActivity brazeRoutingActivity) {
        brazeRoutingActivity.finish();
        return G.f62060a;
    }

    private final InterfaceC4366d Y4(a aVar) {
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

    private final String Z4(a aVar) {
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

    public final C5515g K4() {
        C5515g c5515g = this.actionCreator;
        if (c5515g != null) {
            return c5515g;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final d L4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final C5563o M4() {
        C5563o c5563o = this.store;
        if (c5563o != null) {
            return c5563o;
        }
        C4448t.w("store");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        A0.z(M4().K(), this, new l() { // from class: x9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.N4(this.f60493a, (AbstractC5797d.BrazeActionTypeRouting) obj);
            }
        });
        A0.z(M4().O(), this, new l() { // from class: x9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.R4(this.f60495a, (String) obj);
            }
        });
        A0.z(M4().N(), this, new l() { // from class: x9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.S4(this.f60496a, (String) obj);
            }
        });
        A0.z(M4().M(), this, new l() { // from class: x9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.T4(this.f60497a, (String) obj);
            }
        });
        A0.z(M4().L(), this, new l() { // from class: x9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.U4(this.f60498a, (a) obj);
            }
        });
        A0.z(M4().a(), this, new l() { // from class: x9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeRoutingActivity.V4(this.f60499a, (A8.b) obj);
            }
        });
        a aVar = (a) getIntent().getParcelableExtra("key_notification_entry");
        if (aVar == null) {
            finish();
            return;
        }
        if (aVar instanceof a.BrazeNewsEntry) {
            d.c(L4(), new ActionCreate[]{K4().k((a.BrazeNewsEntry) aVar)}, null, null, 6, null);
            return;
        }
        if (aVar instanceof a.BrazeDeepLink) {
            d.c(L4(), new ActionCreate[]{K4().j((a.BrazeDeepLink) aVar)}, null, null, 6, null);
        } else if (aVar instanceof a.BrazeBannerContentCard) {
            d.c(L4(), new ActionCreate[]{K4().i((a.BrazeBannerContentCard) aVar)}, null, null, 6, null);
        } else {
            finish();
        }
    }
}
