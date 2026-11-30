package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0016\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0002\u0011\u0019B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006JC\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010 R\u0016\u0010!\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010 R\u0016\u0010\"\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010#R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0016\u0010\r\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010 R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/NavigationActionDecidable;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$b;", "ucUrlManagerPluginListener", "", "isUCEnabled", "", "checkoutUrl", "isUCLaunchedFromNative", "webBaseUrl", "startUrl", "", "b", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$b;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "url", "", "decidePolicy", "(Ljava/lang/String;)I", "a", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$b;", "getUcUrlManagerPluginListener", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$b;", "setUcUrlManagerPluginListener", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$b;)V", "Z", "isDVICScreenActive", "isChaseScreenActive", "Ljava/lang/String;", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class UCUrlManagerPlugin extends Plugin implements NavigationActionDecidable {
    private static final String TAG;
    private String checkoutUrl;

    @JvmField
    public boolean isChaseScreenActive;

    @JvmField
    public boolean isDVICScreenActive;
    private boolean isUCEnabled;
    private boolean isUCLaunchedFromNative;
    private String startUrl;
    private b ucUrlManagerPluginListener;
    private String webBaseUrl;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$b;", "", "", "url", "", "k", "(Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void k(String url);
    }

    static {
        String simpleName = UCUrlManagerPlugin.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    public UCUrlManagerPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
    }

    public final boolean a(String startUrl, String url) {
        Intrinsics.checkNotNullParameter(startUrl, "startUrl");
        Intrinsics.checkNotNullParameter(url, "url");
        return !StringsKt.contains$default(mn.b.a(url), mn.b.a(startUrl), false, 2, (Object) null);
    }

    public final void b(b ucUrlManagerPluginListener, boolean isUCEnabled, String checkoutUrl, boolean isUCLaunchedFromNative, String webBaseUrl, String startUrl) {
        Intrinsics.checkNotNullParameter(ucUrlManagerPluginListener, "ucUrlManagerPluginListener");
        this.ucUrlManagerPluginListener = ucUrlManagerPluginListener;
        this.isUCEnabled = isUCEnabled;
        this.checkoutUrl = checkoutUrl;
        this.isUCLaunchedFromNative = isUCLaunchedFromNative;
        this.webBaseUrl = webBaseUrl;
        this.startUrl = startUrl;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:126:0x0214  */
    /* JADX WARN: Code duplicated, block: B:131:0x0221  */
    /* JADX WARN: Code duplicated, block: B:136:0x022e  */
    /* JADX WARN: Code duplicated, block: B:141:0x023b  */
    /* JADX WARN: Code duplicated, block: B:147:0x024b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0260  */
    /* JADX WARN: Code duplicated, block: B:179:0x028e  */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    public int decidePolicy(String url) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        b bVar;
        String lowerCase;
        String lowerCase2;
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "decidePolicy URL : " + url + ", checkoutUrl: " + this.checkoutUrl);
        this.checkoutUrl = mn.b.b(this.checkoutUrl, "/");
        this.webBaseUrl = mn.b.b(this.webBaseUrl, "/");
        String strB = mn.b.b(url, "/");
        Intrinsics.checkNotNull(strB);
        Matcher matcher = Pattern.compile("chase-gateway|chase.com/FlexAppWeb/verifyApp|chase.com/FlexAppWeb/samlLanding|chase.com/cigservices/disney|visa-card|chase.com/FlexAppWeb/SessionManagementAction|chase.com/FlexAppWeb/error|chase.com/web/oao/application/card").matcher(strB);
        boolean z9 = (this.isDVICScreenActive || this.isChaseScreenActive) ? false : true;
        boolean z10 = !this.isUCEnabled && (StringsKt.contains$default(strB, "secure-checkout", false, 2, (Object) null) || StringsKt.contains$default(strB, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(strB, "embedded.disney.go.com", false, 2, (Object) null));
        boolean z11 = z9 && !StringsKt.contains$default(strB, "/dining/plans", false, 2, (Object) null) && StringsKt.contains$default(strB, "/plan", false, 2, (Object) null);
        boolean z12 = z9 && StringsKt.contains$default(strB, "tickets/my-ticket-list", false, 2, (Object) null);
        boolean z13 = z9 && StringsKt.contains$default(strB, "tickets/photopass-list", false, 2, (Object) null);
        boolean zEndsWith$default = StringsKt.endsWith$default(strB, "/passes", false, 2, (Object) null);
        boolean z14 = StringsKt.contains$default(strB, "/link/tickets-passes", false, 2, (Object) null) || StringsKt.contains$default(strB, "/links/tickets-passes", false, 2, (Object) null);
        boolean zEndsWith$default2 = StringsKt.endsWith$default(strB, "/my-hotel-reservation", false, 2, (Object) null);
        boolean zContains$default = StringsKt.contains$default(strB, "/entry-reservation", false, 2, (Object) null);
        boolean z15 = z9 && (StringsKt.contains$default(strB, "/cart", false, 2, (Object) null) || StringsKt.equals(strB, this.webBaseUrl, true));
        boolean z16 = z9;
        boolean z17 = z9 && StringsKt.contains$default(strB, "visa-card", false, 2, (Object) null);
        boolean z18 = this.isDVICScreenActive && StringsKt.equals(strB, this.webBaseUrl, true);
        boolean z19 = z17;
        boolean z20 = z14;
        boolean z21 = this.isChaseScreenActive && (StringsKt.contains$default(strB, "secure-checkout", false, 2, (Object) null) || StringsKt.contains$default(strB, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(strB, "embedded.disney.go.com", false, 2, (Object) null) || StringsKt.equals(strB, this.webBaseUrl, true));
        if (StringsKt.startsWith$default(strB, "http", false, 2, (Object) null)) {
            z = z15;
            if (!StringsKt.contains$default(strB, "queue.disney", false, 2, (Object) null) && !StringsKt.contains$default(strB, "queue-it.net", false, 2, (Object) null) && !StringsKt.contains$default(strB, "down-for-maintenance", false, 2, (Object) null) && !StringsKt.contains$default(strB, "enchanting-extras-collection", false, 2, (Object) null) && !StringsKt.contains$default(strB, "admission/tickets", false, 2, (Object) null) && !StringsKt.contains$default(strB, "/passes/blockout-dates", false, 2, (Object) null) && !StringsKt.contains$default(strB, "dine-res", false, 2, (Object) null)) {
                if (z16 && !StringsKt.contains$default(strB, "error_code=", false, 2, (Object) null)) {
                    String str = this.startUrl;
                    Intrinsics.checkNotNull(str);
                    if (a(str, strB)) {
                        String str2 = this.checkoutUrl;
                        Intrinsics.checkNotNull(str2);
                        if (StringsKt.contains$default(strB, str2, false, 2, (Object) null) || StringsKt.contains$default(strB, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(strB, "embedded.disney.go.com", false, 2, (Object) null) || StringsKt.contains$default(strB, "disney.go.com/login", false, 2, (Object) null)) {
                            if (this.isDVICScreenActive) {
                                if (StringsKt.contains$default(strB, "visa-card", false, 2, (Object) null)) {
                                    Locale locale = Locale.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                                    lowerCase = strB.toLowerCase(locale);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    Locale locale2 = Locale.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                                    lowerCase2 = "SiteId=".toLowerCase(locale2);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                    if (StringsKt.contains$default(lowerCase, lowerCase2, false, 2, (Object) null)) {
                                        if (!this.isChaseScreenActive) {
                                        }
                                    }
                                }
                            } else if (!this.isChaseScreenActive) {
                            }
                        }
                        z2 = true;
                    } else if (this.isDVICScreenActive) {
                        if (StringsKt.contains$default(strB, "visa-card", false, 2, (Object) null)) {
                            Locale locale3 = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                            lowerCase = strB.toLowerCase(locale3);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            Locale locale4 = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
                            lowerCase2 = "SiteId=".toLowerCase(locale4);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            if (StringsKt.contains$default(lowerCase, lowerCase2, false, 2, (Object) null)) {
                                if (!this.isChaseScreenActive) {
                                }
                            }
                        }
                        z2 = true;
                    } else if (!this.isChaseScreenActive) {
                    }
                } else if (this.isDVICScreenActive) {
                    if (StringsKt.contains$default(strB, "visa-card", false, 2, (Object) null)) {
                        Locale locale5 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale5, "getDefault(...)");
                        lowerCase = strB.toLowerCase(locale5);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        Locale locale6 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale6, "getDefault(...)");
                        lowerCase2 = "SiteId=".toLowerCase(locale6);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (StringsKt.contains$default(lowerCase, lowerCase2, false, 2, (Object) null)) {
                            if (!this.isChaseScreenActive) {
                            }
                        }
                    }
                    z2 = true;
                } else if (!this.isChaseScreenActive && !matcher.find()) {
                    z2 = true;
                }
            }
            if (this.isUCLaunchedFromNative || !((StringsKt.contains$default(strB, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(strB, "embedded.disney.go.com", false, 2, (Object) null)) && StringsKt.contains$default(strB, "error_code=", false, 2, (Object) null))) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z16 || !StringsKt.contains$default(strB, "admission/tickets/theme-parks", false, 2, (Object) null)) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z16 || !StringsKt.contains$default(strB, "trip/my-vacation/modify-tickets/change-guests", false, 2, (Object) null)) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z16 || !StringsKt.contains$default(strB, "mods-start-over", false, 2, (Object) null)) {
                z6 = false;
            } else {
                z6 = true;
            }
            boolean z22 = z3;
            if (z16 || !StringsKt.contains$default(strB, "tel:", false, 2, (Object) null)) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!StringsKt.startsWith$default(strB, "mdx://", false, 2, (Object) null) || StringsKt.startsWith$default(strB, "dlr://", false, 2, (Object) null)) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z10 && !z11 && !z12 && !z13 && !zEndsWith$default && !z20 && !zEndsWith$default2 && !zContains$default && !z7 && !z4 && !z5 && !z6 && !z && !z19 && !z18 && !z21 && !z22 && !z2 && !z8) {
                return 1;
            }
            bVar = this.ucUrlManagerPluginListener;
            if (bVar != null) {
                return 0;
            }
            bVar.k(strB);
            return 0;
        }
        z = z15;
        z2 = false;
        if (this.isUCLaunchedFromNative) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (z16) {
            z4 = false;
        } else {
            z4 = false;
        }
        if (z16) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (z16) {
            z6 = false;
        } else {
            z6 = false;
        }
        boolean z23 = z3;
        if (z16) {
            z7 = false;
        } else {
            z7 = false;
        }
        if (StringsKt.startsWith$default(strB, "mdx://", false, 2, (Object) null)) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (z10) {
        }
        bVar = this.ucUrlManagerPluginListener;
        if (bVar != null) {
            return 0;
        }
        bVar.k(strB);
        return 0;
    }

    public String getId() {
        return "UCUrlManagerPlugin";
    }
}
