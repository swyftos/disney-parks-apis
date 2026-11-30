package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins;

import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0002\u001d\u001eB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J<\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0012H\u0016J\u0016\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/NavigationActionDecidable;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "ucUrlManagerPluginListener", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$UCUrlManagerPluginListener;", "getUcUrlManagerPluginListener", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$UCUrlManagerPluginListener;", "setUcUrlManagerPluginListener", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$UCUrlManagerPluginListener;)V", "isUCEnabled", "", "isDVICScreenActive", "isChaseScreenActive", "checkoutUrl", "", "webBaseUrl", "isUCLaunchedFromNative", "startUrl", "init", "", "getId", "decidePolicy", "", "url", "hasDifferentHostOrPath", "UCUrlManagerPluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class UCUrlManagerPlugin extends Plugin implements NavigationActionDecidable {

    @NotNull
    public static final String Id = "UCUrlManagerPlugin";

    @NotNull
    private static final String TAG;

    @Nullable
    private String checkoutUrl;

    @JvmField
    public boolean isChaseScreenActive;

    @JvmField
    public boolean isDVICScreenActive;
    private boolean isUCEnabled;
    private boolean isUCLaunchedFromNative;

    @Nullable
    private String startUrl;

    @Nullable
    private UCUrlManagerPluginListener ucUrlManagerPluginListener;

    @Nullable
    private String webBaseUrl;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCUrlManagerPlugin$UCUrlManagerPluginListener;", "", "onInterceptUrl", "", "url", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface UCUrlManagerPluginListener {
        void onInterceptUrl(@Nullable String url);
    }

    static {
        String simpleName = UCUrlManagerPlugin.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    public UCUrlManagerPlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:126:0x0212  */
    /* JADX WARN: Code duplicated, block: B:131:0x021f  */
    /* JADX WARN: Code duplicated, block: B:136:0x022c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0239  */
    /* JADX WARN: Code duplicated, block: B:147:0x0249  */
    /* JADX WARN: Code duplicated, block: B:154:0x025e  */
    /* JADX WARN: Code duplicated, block: B:179:0x028c  */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    public int decidePolicy(@NotNull String url) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        UCUrlManagerPluginListener uCUrlManagerPluginListener;
        String lowerCase;
        String lowerCase2;
        Intrinsics.checkNotNullParameter(url, "url");
        RAHybridLog.d(TAG, "decidePolicy URL : " + url + ", checkoutUrl: " + this.checkoutUrl);
        this.checkoutUrl = StringUtils.getStringWithoutLastCharacter(this.checkoutUrl, CommerceHybridConstants.TRAILING_SLASH);
        this.webBaseUrl = StringUtils.getStringWithoutLastCharacter(this.webBaseUrl, CommerceHybridConstants.TRAILING_SLASH);
        String stringWithoutLastCharacter = StringUtils.getStringWithoutLastCharacter(url, CommerceHybridConstants.TRAILING_SLASH);
        Intrinsics.checkNotNull(stringWithoutLastCharacter);
        Matcher matcher = Pattern.compile(UniversalCheckoutConstants.VALID_CHASE_URLS).matcher(stringWithoutLastCharacter);
        boolean z9 = (this.isDVICScreenActive || this.isChaseScreenActive) ? false : true;
        boolean z10 = !this.isUCEnabled && (StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.SECURE_CHECKOUT, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, HybridUtilities.BUNDLE_HOST_NAME, false, 2, (Object) null));
        boolean z11 = z9 && !StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.DINING_PLANS_LINK, false, 2, (Object) null) && StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.MY_PLANS_LINK, false, 2, (Object) null);
        boolean z12 = z9 && StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.TICKETS_AND_PASSES_LINK, false, 2, (Object) null);
        boolean z13 = z9 && StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.PHOTOPASS_LIST_LINK, false, 2, (Object) null);
        boolean zEndsWith$default = StringsKt.endsWith$default(stringWithoutLastCharacter, UniversalCheckoutConstants.AP_SALES_URL, false, 2, (Object) null);
        boolean z14 = StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.WDW_LINK_TNP_URL, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.DLR_LINK_TNP_URL, false, 2, (Object) null);
        boolean zEndsWith$default2 = StringsKt.endsWith$default(stringWithoutLastCharacter, "/my-hotel-reservation", false, 2, (Object) null);
        boolean zContains$default = StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.ENTRY_RESERVATION_URL, false, 2, (Object) null);
        boolean z15 = z9 && (StringsKt.contains$default(stringWithoutLastCharacter, TicketOrder.DEFAULT_RETURN_URL, false, 2, (Object) null) || StringsKt.equals(stringWithoutLastCharacter, this.webBaseUrl, true));
        boolean z16 = z9;
        boolean z17 = z9 && StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.VISA_CARD_PATH, false, 2, (Object) null);
        boolean z18 = this.isDVICScreenActive && StringsKt.equals(stringWithoutLastCharacter, this.webBaseUrl, true);
        boolean z19 = z17;
        boolean z20 = z14;
        boolean z21 = this.isChaseScreenActive && (StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.SECURE_CHECKOUT, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, HybridUtilities.BUNDLE_HOST_NAME, false, 2, (Object) null) || StringsKt.equals(stringWithoutLastCharacter, this.webBaseUrl, true));
        if (StringsKt.startsWith$default(stringWithoutLastCharacter, AdmissionOverviewConstants.HTTP, false, 2, (Object) null)) {
            z = z15;
            if (!StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.QUEUE_IT_WAITING_ROOM_URL, false, 2, (Object) null) && !StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.QUEUE_IT_NET_WAITING_ROOM_URL, false, 2, (Object) null) && !StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.DFM_URL, false, 2, (Object) null) && !StringsKt.contains$default(stringWithoutLastCharacter, "enchanting-extras-collection", false, 2, (Object) null) && !StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.ADMISSION_TICKETS, false, 2, (Object) null) && !StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.PASSES_BLOCKOUT_DATES, false, 2, (Object) null) && !StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.DINE_RES, false, 2, (Object) null)) {
                if (z16 && !StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.ERROR_CODE_PARAM, false, 2, (Object) null)) {
                    String str = this.startUrl;
                    Intrinsics.checkNotNull(str);
                    if (hasDifferentHostOrPath(str, stringWithoutLastCharacter)) {
                        String str2 = this.checkoutUrl;
                        Intrinsics.checkNotNull(str2);
                        if (StringsKt.contains$default(stringWithoutLastCharacter, str2, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, HybridUtilities.BUNDLE_HOST_NAME, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.DISNEY_LOGIN, false, 2, (Object) null)) {
                            if (this.isDVICScreenActive) {
                                if (StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.VISA_CARD_PATH, false, 2, (Object) null)) {
                                    Locale locale = Locale.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                                    lowerCase = stringWithoutLastCharacter.toLowerCase(locale);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    Locale locale2 = Locale.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                                    lowerCase2 = UniversalCheckoutConstants.SITE_ID_PARAM.toLowerCase(locale2);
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
                        if (StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.VISA_CARD_PATH, false, 2, (Object) null)) {
                            Locale locale3 = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                            lowerCase = stringWithoutLastCharacter.toLowerCase(locale3);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            Locale locale4 = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
                            lowerCase2 = UniversalCheckoutConstants.SITE_ID_PARAM.toLowerCase(locale4);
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
                    if (StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.VISA_CARD_PATH, false, 2, (Object) null)) {
                        Locale locale5 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale5, "getDefault(...)");
                        lowerCase = stringWithoutLastCharacter.toLowerCase(locale5);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        Locale locale6 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale6, "getDefault(...)");
                        lowerCase2 = UniversalCheckoutConstants.SITE_ID_PARAM.toLowerCase(locale6);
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
            if (this.isUCLaunchedFromNative || !((StringsKt.contains$default(stringWithoutLastCharacter, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, HybridUtilities.BUNDLE_HOST_NAME, false, 2, (Object) null)) && StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.ERROR_CODE_PARAM, false, 2, (Object) null))) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z16 || !StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.TICKET_SALES_URL, false, 2, (Object) null)) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z16 || !StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.MODS_URL, false, 2, (Object) null)) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z16 || !StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.MODS_HUB_URL, false, 2, (Object) null)) {
                z6 = false;
            } else {
                z6 = true;
            }
            boolean z22 = z3;
            if (z16 || !StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.TEL_CONSTANT, false, 2, (Object) null)) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!StringsKt.startsWith$default(stringWithoutLastCharacter, CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL, false, 2, (Object) null) || StringsKt.startsWith$default(stringWithoutLastCharacter, CommerceHybridConstants.DLR_DEEP_LINK_BASE_URL, false, 2, (Object) null)) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z10 && !z11 && !z12 && !z13 && !zEndsWith$default && !z20 && !zEndsWith$default2 && !zContains$default && !z7 && !z4 && !z5 && !z6 && !z && !z19 && !z18 && !z21 && !z22 && !z2 && !z8) {
                return 1;
            }
            uCUrlManagerPluginListener = this.ucUrlManagerPluginListener;
            if (uCUrlManagerPluginListener != null) {
                return 0;
            }
            uCUrlManagerPluginListener.onInterceptUrl(stringWithoutLastCharacter);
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
        if (StringsKt.startsWith$default(stringWithoutLastCharacter, CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL, false, 2, (Object) null)) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (z10) {
        }
        uCUrlManagerPluginListener = this.ucUrlManagerPluginListener;
        if (uCUrlManagerPluginListener != null) {
            return 0;
        }
        uCUrlManagerPluginListener.onInterceptUrl(stringWithoutLastCharacter);
        return 0;
    }

    @NotNull
    public String getId() {
        return "UCUrlManagerPlugin";
    }

    @Nullable
    protected final UCUrlManagerPluginListener getUcUrlManagerPluginListener() {
        return this.ucUrlManagerPluginListener;
    }

    public final boolean hasDifferentHostOrPath(@NotNull String startUrl, @NotNull String url) {
        Intrinsics.checkNotNullParameter(startUrl, "startUrl");
        Intrinsics.checkNotNullParameter(url, "url");
        return !StringsKt.contains$default(StringUtils.getHostAndBasePath(url), StringUtils.getHostAndBasePath(startUrl), false, 2, (Object) null);
    }

    public final void init(@NotNull UCUrlManagerPluginListener ucUrlManagerPluginListener, boolean isUCEnabled, @Nullable String checkoutUrl, boolean isUCLaunchedFromNative, @Nullable String webBaseUrl, @Nullable String startUrl) {
        Intrinsics.checkNotNullParameter(ucUrlManagerPluginListener, "ucUrlManagerPluginListener");
        this.ucUrlManagerPluginListener = ucUrlManagerPluginListener;
        this.isUCEnabled = isUCEnabled;
        this.checkoutUrl = checkoutUrl;
        this.isUCLaunchedFromNative = isUCLaunchedFromNative;
        this.webBaseUrl = webBaseUrl;
        this.startUrl = startUrl;
    }

    protected final void setUcUrlManagerPluginListener(@Nullable UCUrlManagerPluginListener uCUrlManagerPluginListener) {
        this.ucUrlManagerPluginListener = uCUrlManagerPluginListener;
    }
}
