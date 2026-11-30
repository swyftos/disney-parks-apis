package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.r;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsManagerImpl;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.custom_views.SnowballHeader;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationResponse;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.google.common.base.y;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Calendar;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 È\u00012\u00020\u00012\u00020\u0002:\u0002È\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u001d\u0010\u0010\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J)\u0010.\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u0010\u0004J\r\u00102\u001a\u00020\n¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0005¢\u0006\u0004\b4\u0010\u0004J\r\u00105\u001a\u00020\n¢\u0006\u0004\b5\u00103J\r\u00106\u001a\u00020\u0005¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0004\b7\u0010\u0004J\u0017\u0010:\u001a\u00020\u00052\u0006\u00109\u001a\u000208H\u0007¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\n¢\u0006\u0004\b=\u0010>J1\u0010C\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u00010%2\u0006\u0010@\u001a\u00020\n2\u0006\u0010A\u001a\u00020)2\u0006\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0005H\u0016¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0016¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010\u0004J\u0017\u0010J\u001a\u00020\u00052\u0006\u0010I\u001a\u00020HH\u0007¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u0005¢\u0006\u0004\bL\u0010\u0004J\r\u0010M\u001a\u00020\u0005¢\u0006\u0004\bM\u0010\u0004J\u0017\u0010O\u001a\u00020\u00052\u0006\u0010I\u001a\u00020NH\u0007¢\u0006\u0004\bO\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010RR\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010f\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010lR\u0016\u0010n\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010lR\u0018\u0010o\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010RR\u0018\u0010q\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR \u0010u\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010t\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010w\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010lR\"\u0010y\u001a\u00020x8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R)\u0010\u0080\u0001\u001a\u00020\u007f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R*\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R*\u0010£\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R*\u0010ª\u0001\u001a\u00030©\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010±\u0001\u001a\u00030°\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¸\u0001\u001a\u00030·\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001c\u0010Â\u0001\u001a\u0005\u0018\u00010Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0016\u0010Ä\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0001\u00103R\u0016\u0010Å\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0001\u00103R\u0013\u0010Æ\u0001\u001a\u00020\n8F¢\u0006\u0007\u001a\u0005\bÆ\u0001\u00103R\u0013\u0010Ç\u0001\u001a\u00020\n8F¢\u0006\u0007\u001a\u0005\bÇ\u0001\u00103¨\u0006É\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutHelperListener;", "<init>", "()V", "", "checkResidencyValidation", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "affiliationTypeEnumSet", "", "needsFLValidation", "(Ljava/util/EnumSet;)Z", "removeTicketAffiliationElement", "removeItemsElement", "addRequestTypeElement", "userNeedsFLResident", "loadCheckout", "navigateToLogin", "fillTicketOrder", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onCreate", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "", "getAnalyticsPageName", "()Ljava/lang/String;", "initWebHybrid", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "canWebViewGoBack", "()Z", "webViewGoBack", HybridUtilities.KEY_NAME_SHOULD_SHOW_DISMISS_MODAL, "sendBackButtonEvent", "onDestroy", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$UserAffiliationsResponseEvent;", "responseEvent", "handleUserAffiliationsResponse", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$UserAffiliationsResponseEvent;)V", "isLoggedIn", "onLoginEvent", "(Z)V", "url", "showLoader", "progressValue", "onFinishedCalled", "updateWebViewUI", "(Ljava/lang/String;ZIZ)V", "finish", "onBackPressed", "onReadyForRequestItems", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;", "event", "onFetchJwtToken", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;)V", "dismiss", "sendMessageToShowDismissModal", "Lcom/disney/wdpro/commons/monitor/v$c;", "onNetworkReachabilityEvent", "(Lcom/disney/wdpro/commons/monitor/v$c;)V", "startUrl", "Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "ucConfiguration", "Ljava/util/Calendar;", "systemTime", "Ljava/util/Calendar;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsConfiguration;", "analyticsConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsConfiguration;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/custom_views/SnowballHeader;", "parkHeader", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/custom_views/SnowballHeader;", "hasCheckedResidencyValidation", "Z", "userNeedsFlValidation", "loadCheckoutAfterResidencyCheck", "customHelpPhoneNumberType", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder;", "ticketOrder", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder;", "", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item;", HybridUtilities.PARAM_KEY_ITEMS, "Ljava/util/List;", "isFirstLoad", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "commerceHybridConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "getCommerceHybridConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "setCommerceHybridConfiguration", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "getCommerceHybridSecretConfig", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "setCommerceHybridSecretConfig", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;)V", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/v;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/v;", "setReachabilityMonitor", "(Lcom/disney/wdpro/commons/monitor/v;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "profileNavEntriesBuilderProvider", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsManager;", "universalCheckoutAnalyticsManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsManager;", "isFloridaTicket", "isOrionFlow", "isConfirmationLoaded", "isModalOpened", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class UniversalCheckoutFragment extends f implements UniversalCheckoutHelper.UniversalCheckoutHelperListener {

    @NotNull
    private static final String ARG_UC_ANALYTICS_CONFIGURATION = "ARG_UC_ANALYTICS_CONFIGURATION";

    @NotNull
    private static final String ARG_UC_CONFIGURATION = "ARG_UC_CONFIGURATION";

    @NotNull
    private static final String ARG_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE = "ARG_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE";

    @NotNull
    private static final String ARG_UC_SYSTEM_TIME = "ARG_UC_SYSTEM_TIME";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private UniversalCheckoutAnalyticsConfiguration analyticsConfiguration;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    public CommerceHybridConfiguration commerceHybridConfiguration;

    @Inject
    public CommerceHybridSecretConfig commerceHybridSecretConfig;

    @Nullable
    private HybridCoordinator coordinator;

    @Nullable
    private String customHelpPhoneNumberType;

    @Inject
    public CommerceHybridEnvironment environment;

    @Inject
    public GlobalResourceManager globalResourceManager;
    private boolean hasCheckedResidencyValidation;
    private boolean isFirstLoad = true;

    @Nullable
    private List<TicketOrder.Item> items;
    private boolean loadCheckoutAfterResidencyCheck;

    @Nullable
    private VistaRadialLoader loader;

    @Nullable
    private View loaderContainer;

    @Nullable
    private SnowballHeader parkHeader;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public ProfileManager profileManager;

    @Nullable
    private ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;

    @Inject
    public v reachabilityMonitor;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @Nullable
    private String startUrl;

    @Nullable
    private Calendar systemTime;

    @Nullable
    private TicketOrder ticketOrder;

    @Nullable
    private String ucConfiguration;

    @Nullable
    private UniversalCheckoutAnalyticsManager universalCheckoutAnalyticsManager;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    @Nullable
    private UniversalCheckoutHelper universalCheckoutHelper;
    private boolean userNeedsFlValidation;

    @Nullable
    private WebView webView;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutFragment$Companion;", "", "<init>", "()V", UniversalCheckoutFragment.ARG_UC_CONFIGURATION, "", UniversalCheckoutFragment.ARG_UC_ANALYTICS_CONFIGURATION, UniversalCheckoutFragment.ARG_UC_SYSTEM_TIME, UniversalCheckoutFragment.ARG_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE, "newInstance", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutFragment;", "ucConfiguration", "systemTime", "Ljava/util/Calendar;", "analyticsConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsConfiguration;", "customHelpPhoneNumberType", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final UniversalCheckoutFragment newInstance(@Nullable String ucConfiguration, @Nullable Calendar systemTime, @Nullable UniversalCheckoutAnalyticsConfiguration analyticsConfiguration, @Nullable String customHelpPhoneNumberType) {
            UniversalCheckoutFragment universalCheckoutFragment = new UniversalCheckoutFragment();
            Bundle bundle = new Bundle();
            bundle.putString(UniversalCheckoutFragment.ARG_UC_CONFIGURATION, ucConfiguration);
            bundle.putSerializable(UniversalCheckoutFragment.ARG_UC_SYSTEM_TIME, systemTime);
            bundle.putSerializable(UniversalCheckoutFragment.ARG_UC_ANALYTICS_CONFIGURATION, analyticsConfiguration);
            bundle.putString(UniversalCheckoutFragment.ARG_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE, customHelpPhoneNumberType);
            universalCheckoutFragment.setArguments(bundle);
            return universalCheckoutFragment;
        }

        private Companion() {
        }
    }

    private final void addRequestTypeElement() {
        try {
            fillTicketOrder();
            if (this.ticketOrder != null) {
                Gson gson = new Gson();
                JsonObject asJsonObject = gson.toJsonTree(this.ticketOrder).getAsJsonObject();
                asJsonObject.addProperty("requestType", "native-items");
                String strEncode = URLEncoder.encode(GsonInstrumentation.toJson(gson, asJsonObject), ViewAndSignAgreementFragment.UTF_8);
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                this.ucConfiguration = StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
                this.ticketOrder = null;
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    private final void checkResidencyValidation() {
        if (this.hasCheckedResidencyValidation || !getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForResidencyValidationAndroid"), false)) {
            this.loadCheckoutAfterResidencyCheck = true;
        } else {
            getUniversalCheckoutDataManager().getUserAffiliations();
        }
    }

    private final void fillTicketOrder() {
        if (y.b(this.ucConfiguration)) {
            return;
        }
        try {
            String str = this.ucConfiguration;
            Intrinsics.checkNotNull(str);
            this.ticketOrder = (TicketOrder) GsonInstrumentation.fromJson(new Gson(), URLDecoder.decode(StringsKt.replace$default(str, "%20", "+", false, 4, (Object) null), ViewAndSignAgreementFragment.UTF_8), TicketOrder.class);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    private final boolean isFloridaTicket() {
        fillTicketOrder();
        TicketOrder ticketOrder = this.ticketOrder;
        if (ticketOrder != null) {
            Intrinsics.checkNotNull(ticketOrder);
            if (!Intrinsics.areEqual("MOD", ticketOrder.getOrderType())) {
                TicketOrder ticketOrder2 = this.ticketOrder;
                Intrinsics.checkNotNull(ticketOrder2);
                if (!Intrinsics.areEqual("UPGRADE", ticketOrder2.getOrderType())) {
                    TicketOrder ticketOrder3 = this.ticketOrder;
                    Intrinsics.checkNotNull(ticketOrder3);
                    if (ticketOrder3.getItems() != null) {
                        TicketOrder ticketOrder4 = this.ticketOrder;
                        Intrinsics.checkNotNull(ticketOrder4);
                        List<TicketOrder.Item> items = ticketOrder4.getItems();
                        if (items != null) {
                            for (TicketOrder.Item item : items) {
                                TicketOrder.Item.Configuration configuration = item.getConfiguration();
                                Intrinsics.checkNotNull(configuration);
                                if (!y.b(configuration.getTicketAffiliation()) && Intrinsics.areEqual("FL_RESIDENT", item.getConfiguration().getTicketAffiliation())) {
                                    removeTicketAffiliationElement();
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        removeTicketAffiliationElement();
        return false;
    }

    private final boolean isOrionFlow() {
        fillTicketOrder();
        TicketOrder ticketOrder = this.ticketOrder;
        if (ticketOrder == null) {
            return false;
        }
        Intrinsics.checkNotNull(ticketOrder);
        if (ticketOrder.getOrderConfiguration() == null) {
            return false;
        }
        TicketOrder ticketOrder2 = this.ticketOrder;
        Intrinsics.checkNotNull(ticketOrder2);
        TicketOrder.OrderConfiguration orderConfiguration = ticketOrder2.getOrderConfiguration();
        Intrinsics.checkNotNull(orderConfiguration);
        if (orderConfiguration.getGp() != null) {
            return true;
        }
        TicketOrder ticketOrder3 = this.ticketOrder;
        Intrinsics.checkNotNull(ticketOrder3);
        TicketOrder.OrderConfiguration orderConfiguration2 = ticketOrder3.getOrderConfiguration();
        Intrinsics.checkNotNull(orderConfiguration2);
        return orderConfiguration2.getEa() != null;
    }

    private final void loadCheckout() {
        if (this.webView == null) {
            if (this.loadCheckoutAfterResidencyCheck) {
                if (isOrionFlow()) {
                    removeItemsElement();
                    addRequestTypeElement();
                }
                initWebHybrid();
            }
            HybridCoordinator hybridCoordinator = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            this.webView = hybridCoordinator.getHybridFragment().webView;
            if (b0.INSTANCE.a()) {
                if (!this.authenticationManager.isUserAuthenticated() || (!this.authenticationManager.getTrustLevel().isHigh() && !isOrionFlow())) {
                    navigateToLogin();
                    return;
                }
                UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
                Intrinsics.checkNotNull(universalCheckoutHelper);
                universalCheckoutHelper.fetchJwtToken();
                return;
            }
            UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
            if (universalCheckoutHelper2 != null) {
                Intrinsics.checkNotNull(universalCheckoutHelper2);
                universalCheckoutHelper2.onFinishLoadingScreen(null, false);
                UniversalCheckoutHelper universalCheckoutHelper3 = this.universalCheckoutHelper;
                Intrinsics.checkNotNull(universalCheckoutHelper3);
                universalCheckoutHelper3.onDisabledWebView();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    private final void navigateToLogin() {
        LightBoxNavigationEntry lightBoxNavigationEntryBuild;
        LightBoxNavigationEntry.Builder builderWithCallbacks;
        ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = this.profileNavEntriesBuilderProvider;
        if (profileNavEntriesBuilderProvider != null) {
            r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            LightBoxNavigationEntry.Builder navigationEntryForSecondarySignIn = profileNavEntriesBuilderProvider.getNavigationEntryForSecondarySignIn(rVarRequireActivity);
            if (navigationEntryForSecondarySignIn == null || (builderWithCallbacks = navigationEntryForSecondarySignIn.withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutFragment.navigateToLogin.1
                public boolean onCancel() {
                    UniversalCheckoutFragment.this.finish();
                    return true;
                }

                public boolean onError() {
                    return false;
                }

                public boolean onSuccess() {
                    return false;
                }
            })) == null) {
                lightBoxNavigationEntryBuild = null;
            } else {
                lightBoxNavigationEntryBuild = builderWithCallbacks.build();
            }
        } else {
            lightBoxNavigationEntryBuild = null;
        }
        navigate(null, lightBoxNavigationEntryBuild);
    }

    private final boolean needsFLValidation(EnumSet<Affiliations.Affiliation.AffiliationType> affiliationTypeEnumSet) {
        this.userNeedsFlValidation = userNeedsFLResident(affiliationTypeEnumSet);
        return getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForResidencyValidationAndroid"), false) && isFloridaTicket() && this.userNeedsFlValidation;
    }

    @JvmStatic
    @NotNull
    public static final UniversalCheckoutFragment newInstance(@Nullable String str, @Nullable Calendar calendar, @Nullable UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration, @Nullable String str2) {
        return INSTANCE.newInstance(str, calendar, universalCheckoutAnalyticsConfiguration, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFetchJwtToken$lambda$0(UniversalCheckoutFragment universalCheckoutFragment, Boolean bool) {
        UniversalCheckoutHelper universalCheckoutHelper = universalCheckoutFragment.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.onReadyForSSO();
        }
    }

    private final void removeItemsElement() {
        try {
            fillTicketOrder();
            if (this.ticketOrder != null) {
                Gson gson = new Gson();
                JsonObject asJsonObject = gson.toJsonTree(this.ticketOrder).getAsJsonObject();
                this.items = (List) GsonInstrumentation.fromJson(gson, asJsonObject.getAsJsonArray(HybridUtilities.PARAM_KEY_ITEMS), new TypeToken<List<TicketOrder.Item>>() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutFragment.removeItemsElement.1
                }.getType());
                asJsonObject.remove(HybridUtilities.PARAM_KEY_ITEMS);
                String strEncode = URLEncoder.encode(GsonInstrumentation.toJson(gson, asJsonObject), ViewAndSignAgreementFragment.UTF_8);
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                this.ucConfiguration = StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    private final void removeTicketAffiliationElement() {
        try {
            fillTicketOrder();
            if (this.ticketOrder != null) {
                Gson gson = new Gson();
                JsonObject asJsonObject = gson.toJsonTree(this.ticketOrder).getAsJsonObject();
                JsonArray asJsonArray = asJsonObject.getAsJsonArray(HybridUtilities.PARAM_KEY_ITEMS);
                if (asJsonArray != null) {
                    Iterator it = asJsonArray.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        JsonObject asJsonObject2 = ((JsonElement) it.next()).getAsJsonObject();
                        if (asJsonObject2.has("configuration")) {
                            asJsonObject2.get("configuration").getAsJsonObject().remove("ticketAffiliation");
                        }
                    }
                }
                String strEncode = URLEncoder.encode(GsonInstrumentation.toJson(gson, asJsonObject), ViewAndSignAgreementFragment.UTF_8);
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                this.ucConfiguration = StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
                this.ticketOrder = null;
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    private final boolean userNeedsFLResident(EnumSet<Affiliations.Affiliation.AffiliationType> affiliationTypeEnumSet) {
        Iterator<Affiliations.Affiliation.AffiliationType> it = affiliationTypeEnumSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Affiliations.Affiliation.AffiliationType next = it.next();
            if (next == Affiliations.Affiliation.AffiliationType.RESIDENCY && next.getSubtypes().contains(Affiliations.Affiliation.AffiliationSubtype.FLORIDA)) {
                return false;
            }
        }
        return true;
    }

    public final boolean canWebViewGoBack() {
        String url;
        WebView webView;
        WebView webView2 = this.webView;
        if (webView2 != null && (url = webView2.getUrl()) != null) {
            String str = this.startUrl;
            Intrinsics.checkNotNull(str);
            if (!StringsKt.contains$default(url, str, false, 2, (Object) null) && (webView = this.webView) != null && webView.canGoBack()) {
                return true;
            }
        }
        return false;
    }

    public final void dismiss() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.dismiss();
        }
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        if (universalCheckoutHelper2 != null) {
            universalCheckoutHelper2.setConfirmationLoaded(false);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void finish() {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.disney.wdpro.commons.f
    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final CommerceHybridConfiguration getCommerceHybridConfiguration() {
        CommerceHybridConfiguration commerceHybridConfiguration = this.commerceHybridConfiguration;
        if (commerceHybridConfiguration != null) {
            return commerceHybridConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridConfiguration");
        return null;
    }

    @NotNull
    public final CommerceHybridSecretConfig getCommerceHybridSecretConfig() {
        CommerceHybridSecretConfig commerceHybridSecretConfig = this.commerceHybridSecretConfig;
        if (commerceHybridSecretConfig != null) {
            return commerceHybridSecretConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridSecretConfig");
        return null;
    }

    @NotNull
    public final CommerceHybridEnvironment getEnvironment() {
        CommerceHybridEnvironment commerceHybridEnvironment = this.environment;
        if (commerceHybridEnvironment != null) {
            return commerceHybridEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException(UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        return null;
    }

    @NotNull
    public final GlobalResourceManager getGlobalResourceManager() {
        GlobalResourceManager globalResourceManager = this.globalResourceManager;
        if (globalResourceManager != null) {
            return globalResourceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
        return null;
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    @NotNull
    public final v getReachabilityMonitor() {
        v vVar = this.reachabilityMonitor;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
        return null;
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    @NotNull
    public final UniversalCheckoutDataManager getUniversalCheckoutDataManager() {
        UniversalCheckoutDataManager universalCheckoutDataManager = this.universalCheckoutDataManager;
        if (universalCheckoutDataManager != null) {
            return universalCheckoutDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    @Subscribe
    public final void handleUserAffiliationsResponse(@NotNull UniversalCheckoutDataManager.UserAffiliationsResponseEvent responseEvent) {
        Intrinsics.checkNotNullParameter(responseEvent, "responseEvent");
        if (responseEvent.isSuccess()) {
            this.hasCheckedResidencyValidation = true;
            EnumSet<Affiliations.Affiliation.AffiliationType> payload = responseEvent.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            if (needsFLValidation(payload)) {
                NavigationEntry residencyVerificationNavigationEntry = null;
                getUniversalCheckoutDataManager().setJwt(null);
                UniversalCheckoutAnalyticsManager universalCheckoutAnalyticsManager = this.universalCheckoutAnalyticsManager;
                if (universalCheckoutAnalyticsManager != null) {
                    universalCheckoutAnalyticsManager.trackStartIdMeFlow();
                }
                com.disney.wdpro.aligator.c cVar = this.childNavigator;
                ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = this.profileNavEntriesBuilderProvider;
                if (profileNavEntriesBuilderProvider != null) {
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    residencyVerificationNavigationEntry = profileNavEntriesBuilderProvider.getResidencyVerificationNavigationEntry(contextRequireContext);
                }
                cVar.o(residencyVerificationNavigationEntry);
                return;
            }
        }
        removeTicketAffiliationElement();
        this.loadCheckoutAfterResidencyCheck = true;
        loadCheckout();
        this.loadCheckoutAfterResidencyCheck = false;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void initWebHybrid() {
        List entryPoints;
        EntryPointsConfig entryPointsConfig;
        if (b0.INSTANCE.a()) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            hybridUtilities.clearCookies(cookieManager);
        }
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper);
        universalCheckoutHelper.initWebHybrid(this.ucConfiguration, this.systemTime);
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper2);
        universalCheckoutHelper2.setUniversalCheckoutHelperListener(this);
        UniversalCheckoutHelper universalCheckoutHelper3 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper3);
        HybridCoordinator coordinator = universalCheckoutHelper3.getCoordinator();
        this.coordinator = coordinator;
        Intrinsics.checkNotNull(coordinator);
        PrintPlugin plugin = coordinator.getPlugin("PrintPlugin");
        if (plugin != null) {
            UniversalCheckoutActivity universalCheckoutActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(universalCheckoutActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity");
            plugin.setPrintContext(universalCheckoutActivityRequireActivity.getOriginalContext());
        }
        UniversalCheckoutHelper universalCheckoutHelper4 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(universalCheckoutHelper4);
        HybridWebConfig config = universalCheckoutHelper4.getConfig();
        this.startUrl = (config == null || (entryPoints = config.getEntryPoints()) == null || (entryPointsConfig = (EntryPointsConfig) entryPoints.get(0)) == null) ? null : entryPointsConfig.getStartUrl();
        com.disney.wdpro.aligator.c cVar = this.childNavigator;
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        cVar.v(hybridCoordinator.getHybridFragment()).o(R.id.hybridfragment).m().navigate();
    }

    public final boolean isConfirmationLoaded() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        return universalCheckoutHelper != null && universalCheckoutHelper.getIsConfirmationLoaded();
    }

    public final boolean isModalOpened() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        return universalCheckoutHelper != null && universalCheckoutHelper.getIsModalOpened();
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        String hybridText = getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.LOADING);
        g gVar = new g("genie_loader.json", new i(hybridText, hybridText, Integer.valueOf(getResources().getColor(R.color.black, requireActivity().getTheme()))), h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, d.LOTTIE, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.b
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.c
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        com.disney.wdpro.support.radial_spinner.a aVar = new com.disney.wdpro.support.radial_spinner.a("HybridPageLoad", UniversalCheckoutFragment.class.getSimpleName(), t.c.COMMERCE, t.b.FULL, MapsKt.emptyMap());
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.i(gVar, aVar);
        }
        VistaRadialLoader vistaRadialLoader2 = this.loader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
        this.profileNavEntriesBuilderProvider = getProfileConfiguration().getProfileNavEntriesBuilderProvider();
        k kVar = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
        UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration = this.analyticsConfiguration;
        Intrinsics.checkNotNull(universalCheckoutAnalyticsConfiguration);
        this.universalCheckoutAnalyticsManager = new UniversalCheckoutAnalyticsManagerImpl(new UniversalCheckoutAnalyticsHelper(kVar, universalCheckoutAnalyticsConfiguration));
        String helpDeskNumber = (y.b(this.customHelpPhoneNumberType) || !Intrinsics.areEqual(this.customHelpPhoneNumberType, UniversalCheckoutConstants.USE_ORION_HELP_PHONE_NUMBER)) ? null : getGlobalResourceManager().getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.TICKETS);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        CommerceHybridEnvironment environment = getEnvironment();
        com.disney.wdpro.aligator.c cVar = this.childNavigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "childNavigator");
        k kVar2 = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(kVar2, "analyticsHelper");
        AuthenticationManager authenticationManager = this.authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        this.universalCheckoutHelper = new UniversalCheckoutHelper(rVarRequireActivity, environment, cVar, kVar2, authenticationManager, true, getProfileManager(), getUniversalCheckoutDataManager(), getCommerceHybridConfiguration(), getRemoteConfiguration(), getAppVersionUtils(), getCommerceHybridSecretConfig(), getGlobalResourceManager(), helpDeskNumber);
        getReachabilityMonitor().z();
        getUniversalCheckoutDataManager().setLowTrustAllowed(isOrionFlow());
        checkResidencyValidation();
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1822) {
            if (resultCode != -1 || data == null || !data.hasExtra("ResidencyVerificationResponse")) {
                onBackPressed();
                return;
            }
            ResidencyVerificationResponse serializableExtra = data.getSerializableExtra("ResidencyVerificationResponse");
            UniversalCheckoutAnalyticsManager universalCheckoutAnalyticsManager = this.universalCheckoutAnalyticsManager;
            Intrinsics.checkNotNull(universalCheckoutAnalyticsManager);
            Intrinsics.checkNotNull(serializableExtra);
            universalCheckoutAnalyticsManager.trackIdMeFinishResult(serializableExtra.getStatus());
            this.loadCheckoutAfterResidencyCheck = true;
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void onBackPressed() {
        r activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            this.ucConfiguration = arguments != null ? arguments.getString(ARG_UC_CONFIGURATION) : null;
            Bundle arguments2 = getArguments();
            this.systemTime = (Calendar) (arguments2 != null ? arguments2.getSerializable(ARG_UC_SYSTEM_TIME) : null);
            Bundle arguments3 = getArguments();
            this.analyticsConfiguration = (UniversalCheckoutAnalyticsConfiguration) (arguments3 != null ? arguments3.getSerializable(ARG_UC_ANALYTICS_CONFIGURATION) : null);
            Bundle arguments4 = getArguments();
            this.customHelpPhoneNumberType = arguments4 != null ? arguments4.getString(ARG_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE) : null;
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.universal_checkout_fragment, container, false);
        this.loaderContainer = viewInflate.findViewById(R.id.commerce_hybrid_loader_container);
        this.loader = viewInflate.findViewById(R.id.commerce_hybrid_loader);
        this.parkHeader = (SnowballHeader) viewInflate.findViewById(R.id.park_header);
        if (Intrinsics.areEqual(getCommerceHybridConfiguration().getDestinationCode(), CommerceHybridConstants.DLR_DESTINATION_CODE)) {
            SnowballHeader snowballHeader = this.parkHeader;
            if (snowballHeader != null) {
                snowballHeader.setHeaderLogoImage(R.drawable.dlr_logo);
                return viewInflate;
            }
        } else {
            SnowballHeader snowballHeader2 = this.parkHeader;
            if (snowballHeader2 != null) {
                snowballHeader2.setHeaderLogoAnim(R.raw.wdw_park_header_logo);
            }
        }
        return viewInflate;
    }

    public void onDestroy() {
        if (b0.INSTANCE.a()) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            hybridUtilities.clearCookies(cookieManager);
        }
        super.onDestroy();
        WebView webView = this.webView;
        if (webView != null) {
            webView.stopLoading();
        }
    }

    public void onDetach() {
        super.onDetach();
    }

    @Subscribe
    public final void onFetchJwtToken(@NotNull UniversalCheckoutDataManager.JwtTokenResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getUniversalCheckoutDataManager().setJwt(event.getJwtToken());
        if (!this.isFirstLoad) {
            UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
            if (universalCheckoutHelper != null) {
                universalCheckoutHelper.onReadyForSSO();
                return;
            }
            return;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.a
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    UniversalCheckoutFragment.onFetchJwtToken$lambda$0(this.a, (Boolean) obj);
                }
            });
            return;
        }
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        if (universalCheckoutHelper2 != null) {
            universalCheckoutHelper2.onReadyForSSO();
        }
    }

    public final void onLoginEvent(boolean isLoggedIn) {
        if (isLoggedIn) {
            getUniversalCheckoutDataManager().setJwt(null);
            UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
            if (universalCheckoutHelper == null || universalCheckoutHelper == null) {
                return;
            }
            universalCheckoutHelper.fetchJwtToken();
            return;
        }
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(8);
        }
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        if (universalCheckoutHelper2 != null) {
            universalCheckoutHelper2.showErrorBanner(true);
        }
    }

    @Subscribe
    public final void onNetworkReachabilityEvent(@NotNull v.c event) {
        UniversalCheckoutHelper universalCheckoutHelper;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.b() || (universalCheckoutHelper = this.universalCheckoutHelper) == null) {
            return;
        }
        universalCheckoutHelper.showConnectivityErrorBanner();
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        super.onPause();
        getReachabilityMonitor().A();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void onReadyForRequestItems() {
        UniversalCheckoutHelper universalCheckoutHelper;
        if (this.items == null || (universalCheckoutHelper = this.universalCheckoutHelper) == null) {
            return;
        }
        universalCheckoutHelper.sendRequestItems(GsonInstrumentation.toJson(new Gson(), this.items));
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        UniversalCheckoutHelper universalCheckoutHelper;
        super.onResume();
        if (this.coordinator != null && (universalCheckoutHelper = this.universalCheckoutHelper) != null) {
            universalCheckoutHelper.updateScreenFlag();
        }
        if (this.loadCheckoutAfterResidencyCheck) {
            loadCheckout();
            this.loadCheckoutAfterResidencyCheck = false;
        }
    }

    public final void sendBackButtonEvent() {
        HybridFragment hybridFragment;
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null || (hybridFragment = hybridCoordinator.getHybridFragment()) == null) {
            return;
        }
        hybridFragment.sendBackButtonEvent();
    }

    public final void sendMessageToShowDismissModal() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.sendMessageToShowDismissModal();
        }
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setCommerceHybridConfiguration(@NotNull CommerceHybridConfiguration commerceHybridConfiguration) {
        Intrinsics.checkNotNullParameter(commerceHybridConfiguration, "<set-?>");
        this.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public final void setCommerceHybridSecretConfig(@NotNull CommerceHybridSecretConfig commerceHybridSecretConfig) {
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "<set-?>");
        this.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public final void setEnvironment(@NotNull CommerceHybridEnvironment commerceHybridEnvironment) {
        Intrinsics.checkNotNullParameter(commerceHybridEnvironment, "<set-?>");
        this.environment = commerceHybridEnvironment;
    }

    public final void setGlobalResourceManager(@NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(globalResourceManager, "<set-?>");
        this.globalResourceManager = globalResourceManager;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    public final void setReachabilityMonitor(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "<set-?>");
        this.reachabilityMonitor = vVar;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setUniversalCheckoutDataManager(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public final boolean shouldShowDismissModal() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        return universalCheckoutHelper != null && universalCheckoutHelper.getShouldShowDismissModal();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutHelperListener
    public void updateWebViewUI(@Nullable String url, boolean showLoader, int progressValue, boolean onFinishedCalled) {
        if (showLoader) {
            VistaRadialLoader vistaRadialLoader = this.loader;
            if (vistaRadialLoader != null) {
                vistaRadialLoader.u();
            }
            View view = this.loaderContainer;
            if (view != null) {
                view.setVisibility(0);
            }
            SnowballHeader snowballHeader = this.parkHeader;
            if (snowballHeader != null) {
                snowballHeader.setVisibility(0);
                return;
            }
            return;
        }
        VistaRadialLoader vistaRadialLoader2 = this.loader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.stop();
        }
        View view2 = this.loaderContainer;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        SnowballHeader snowballHeader2 = this.parkHeader;
        if (snowballHeader2 != null) {
            snowballHeader2.setVisibility(8);
        }
    }

    public final void webViewGoBack() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }
}
