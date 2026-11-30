package com.disney.cruise.disneycruise.activities;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$raw;
import com.disney.cruise.disneycruise.analytics.OBBookableWebViewAnalytics;
import com.disney.cruise.disneycruise.hybrid.plugin.AlertDataPlugin;
import com.disney.cruise.disneycruise.hybrid.plugin.AlertMessage;
import com.disney.cruise.disneycruise.hybrid.plugin.BookablesEventHandler;
import com.disney.cruise.disneycruise.hybrid.plugin.NativeAlertPlugin;
import com.disney.cruise.disneycruise.hybrid.plugin.NativeNavigateCmdData;
import com.disney.cruise.disneycruise.hybrid.plugin.NativeNavigationPlugin;
import com.disney.cruise.disneycruise.hybrid.plugin.NativeNavigationPluginHandler;
import com.disney.cruise.disneycruise.hybrid.plugin.NativeOfflineSDUICmdData;
import com.disney.cruise.disneycruise.hybrid.plugin.NativeOfflineSDUIPlugin;
import com.disney.cruise.disneycruise.hybrid.plugin.NativeOfflineSDUIPluginHandler;
import com.disney.cruise.disneycruise.manager.RefreshManagerWorker;
import com.disney.cruise.disneycruise.viewmodels.OnboardBookablesActivityViewModel;
import com.disney.cruise.disneycruise.viewmodels.OnboardBookablesActivityViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.viewstate.OnboardBookablesViewState;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.athome.AtHomeComponent;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.WebViewBaseActivity;
import com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler;
import com.go.disney.disneycruise.athome.hybrid.plugin.PageEventsPluginHandler;
import com.go.disney.disneycruise.athome.hybrid.plugin.WebViewLifecycleHandler;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.ContentLoadingDialogBuilder;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.data.model.ResponseData;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponentProvider;
import com.go.disney.disneycruise.onboard.eservices.ui.RoomServiceActivity;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.google.common.base.Strings;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.twilio.voice.EventKeys;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.commands.packet.AdHocCommandData;
import org.jivesoftware.smackx.json.packet.JsonPacketExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: OnboardBookablesActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u009d\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u009d\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\bJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00120\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u001b\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\bJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b$\u0010\"J\u001f\u0010'\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010\bJ\u0019\u0010,\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010*H\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0014¢\u0006\u0004\b.\u0010\bJ\u0019\u00101\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J1\u00108\u001a\u00020\t2\u0006\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u00182\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00107\u001a\u00020\u0018H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010:\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b:\u0010\u001eJ\u0017\u0010;\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001fH\u0016¢\u0006\u0004\b;\u0010\"J\u000f\u0010<\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010\bJ#\u0010=\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u00010\u00182\b\u00107\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b=\u0010(J\u0019\u0010>\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b>\u0010\u001eJ\u0017\u0010A\u001a\u00020\t2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ7\u0010H\u001a\u00020\t2\u0006\u0010D\u001a\u00020C2\b\u0010E\u001a\u0004\u0018\u00010\u00182\u0014\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020/\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IJ7\u0010J\u001a\u00020\t2\u0006\u0010D\u001a\u00020C2\b\u0010E\u001a\u0004\u0018\u00010\u00182\u0014\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020/\u0018\u00010FH\u0016¢\u0006\u0004\bJ\u0010IJ\u001f\u0010M\u001a\u00020\t2\u0006\u0010K\u001a\u00020\u00182\u0006\u00100\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010Q\u001a\u00020\t2\u0006\u0010O\u001a\u0002052\u0006\u0010P\u001a\u000205H\u0016¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020\t2\u0006\u0010K\u001a\u00020\u00182\u0006\u00100\u001a\u00020SH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u001fH\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\tH\u0014¢\u0006\u0004\bX\u0010\bR\u0016\u0010Y\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010ZR\u0016\u0010\\\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010ZR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010t\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010z\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010}\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010\u007f\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0081\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0080\u0001R\u001a\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u00103\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010ZR\u0018\u0010\u0085\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010ZR\u0016\u0010&\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010ZR\u0018\u0010\u0086\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010ZR\u0018\u0010\u0087\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010ZR*\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R*\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006\u009e\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/OnboardBookablesActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/DCLEventHandler;", "Lcom/disney/cruise/disneycruise/hybrid/plugin/BookablesEventHandler;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeNavigationPluginHandler;", "Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeOfflineSDUIPluginHandler;", "<init>", "()V", "", "observeViewModels", "getHybridCoordinator", "loadFragment", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getHybridWebConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "getPluginClasses", "()Ljava/util/List;", "Ljava/net/HttpCookie;", "setCookies", "", "", "setHeaders", "()Ljava/util/Map;", "loadUrl", JsonPacketExtension.ELEMENT, "loadSDUI", "(Ljava/lang/String;)V", "", "isTimeOutError", "showErrorBanner", "(Z)V", "show", "onProgressDialog", "title", "message", "setErrorResult", "(Ljava/lang/String;Ljava/lang/String;)V", "startRefreshManagerWorker", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "", "data", "showConfirmation", "(Ljava/lang/Object;)V", "correlationId", "description", "", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "url", "handleErrorFlow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "setUrl", "showProgressDialog", "safeFinish", "handleTimeout", "showExternalBrowserLink", "Lcom/disney/cruise/disneycruise/hybrid/plugin/AlertMessage;", "alertMessage", "showAlertMessage", "(Lcom/disney/cruise/disneycruise/hybrid/plugin/AlertMessage;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "plugin", "name", "", EventKeys.VALUES_KEY, "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "onReceivedTrackActionData", AdHocCommandData.ELEMENT, "Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeNavigateCmdData;", "onNativeNavigate", "(Ljava/lang/String;Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeNavigateCmdData;)V", "enterAnim", "exitAnim", "overridePendingTransition", "(II)V", "Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeOfflineSDUICmdData;", "onNativeOfflineSDUIMessage", "(Ljava/lang/String;Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeOfflineSDUICmdData;)V", "isOnBoardModule", "()Z", "onDestroy", "source", "Ljava/lang/String;", "dayOfVoyage", "action", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "bookableTitle", "Lcom/disney/cruise/disneycruise/hybrid/plugin/AlertDataPlugin;", "alertDataPlugin", "Lcom/disney/cruise/disneycruise/hybrid/plugin/AlertDataPlugin;", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/PageEventsPluginHandler;", "pageEventsPluginHandler", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/PageEventsPluginHandler;", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/WebViewLifecycleHandler;", "webViewLifecycleHandler", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/WebViewLifecycleHandler;", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "loadingDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "Lcom/go/disney/disneycruise/onboard/eservices/analytics/EservicesMetricsAnalytics;", "eservicesMetricsAnalytics", "Lcom/go/disney/disneycruise/onboard/eservices/analytics/EservicesMetricsAnalytics;", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "voyageShipData", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "Lcom/disney/cruise/disneycruise/analytics/OBBookableWebViewAnalytics;", "webViewAnalytics", "Lcom/disney/cruise/disneycruise/analytics/OBBookableWebViewAnalytics;", "forceStackDismiss", "Z", "trackLoadTime", "Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesActivityViewModel;", "viewModel", "Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesActivityViewModel;", "messageTitle", "errorCodeStr", "errorTypeStr", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "getOnBoardDclRouter", "()Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "setOnBoardDclRouter", "(Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;)V", "Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesActivityViewModelFactory;", "onboardBookablesActivityViewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesActivityViewModelFactory;", "getOnboardBookablesActivityViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesActivityViewModelFactory;", "setOnboardBookablesActivityViewModelFactory", "(Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesActivityViewModelFactory;)V", "Lcom/go/disney/disneycruise/util/ResponseErrorHelper;", "responseErrorHelper", "Lcom/go/disney/disneycruise/util/ResponseErrorHelper;", "getResponseErrorHelper", "()Lcom/go/disney/disneycruise/util/ResponseErrorHelper;", "setResponseErrorHelper", "(Lcom/go/disney/disneycruise/util/ResponseErrorHelper;)V", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOnboardBookablesActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardBookablesActivity.kt\ncom/disney/cruise/disneycruise/activities/OnboardBookablesActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,475:1\n1#2:476\n*E\n"})
public final class OnboardBookablesActivity extends DclActivity implements DCLEventHandler, BookablesEventHandler, WebAnalyticsPluginListener, NativeNavigationPluginHandler, NativeOfflineSDUIPluginHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AlertDataPlugin alertDataPlugin;
    private ApiHeaderProvider apiHeaderProvider;
    private AppMetricsHelper appMetricsHelper;
    private HybridCoordinator coordinator;
    private EservicesMetricsAnalytics eservicesMetricsAnalytics;
    private boolean forceStackDismiss;
    private GuestData guestData;
    private ContentLoadingDialog loadingDialog;
    public OnBoardDclRouter onBoardDclRouter;

    @Inject
    public OnboardBookablesActivityViewModelFactory onboardBookablesActivityViewModelFactory;
    private PageEventsPluginHandler pageEventsPluginHandler;
    public ResponseErrorHelper responseErrorHelper;
    private OnboardBookablesActivityViewModel viewModel;
    private VoyageShipData voyageShipData;
    private OBBookableWebViewAnalytics webViewAnalytics;
    private WebViewLifecycleHandler webViewLifecycleHandler;
    private String source = "";
    private String dayOfVoyage = "";
    private String action = "";
    private String bookableTitle = "";
    private boolean trackLoadTime = true;
    private String correlationId = "";
    private String messageTitle = "";
    private String message = "";
    private String errorCodeStr = "";
    private String errorTypeStr = "";

    @JvmStatic
    public static final IntentNavigationEntry getNavigationEntry(Context context, String str, String str2, String str3, int i, Uri uri) {
        return INSTANCE.getNavigationEntry(context, str, str2, str3, i, uri);
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public boolean isOnBoardModule() {
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void setUrl(String url) {
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void showConfirmation(Object data) {
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void showExternalBrowserLink(String url) {
    }

    public final OnBoardDclRouter getOnBoardDclRouter() {
        OnBoardDclRouter onBoardDclRouter = this.onBoardDclRouter;
        if (onBoardDclRouter != null) {
            return onBoardDclRouter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onBoardDclRouter");
        return null;
    }

    public final void setOnBoardDclRouter(OnBoardDclRouter onBoardDclRouter) {
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "<set-?>");
        this.onBoardDclRouter = onBoardDclRouter;
    }

    public final OnboardBookablesActivityViewModelFactory getOnboardBookablesActivityViewModelFactory() {
        OnboardBookablesActivityViewModelFactory onboardBookablesActivityViewModelFactory = this.onboardBookablesActivityViewModelFactory;
        if (onboardBookablesActivityViewModelFactory != null) {
            return onboardBookablesActivityViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onboardBookablesActivityViewModelFactory");
        return null;
    }

    public final ResponseErrorHelper getResponseErrorHelper() {
        ResponseErrorHelper responseErrorHelper = this.responseErrorHelper;
        if (responseErrorHelper != null) {
            return responseErrorHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("responseErrorHelper");
        return null;
    }

    public final void setResponseErrorHelper(ResponseErrorHelper responseErrorHelper) {
        Intrinsics.checkNotNullParameter(responseErrorHelper, "<set-?>");
        this.responseErrorHelper = responseErrorHelper;
    }

    /* JADX INFO: compiled from: OnboardBookablesActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\u000f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/OnboardBookablesActivity$Companion;", "", "<init>", "()V", "KEY_URL", "", "DAY_URL_PARAMETER", "BOOKABLES_TITLE", "BASE_URL", "ENTRY_POINT_ID", "GUEST_TOKEN", "SESSION_TIMEOUT", "DAY_OF_VOYAGE", "PASSIVE_ID", "OBB_WEB_VIEW", "", "OBB_WEB_VIEW_DETAILS", "OBB_WEB_VIEW_ERROR", "REQUEST_CODE", "URL_PARAMETER", "JSON_ERROR_KEY", "JSON_TITLE_KEY", "JSON_MESSAGE_KEY", "JSON_ERROR_CODE_KEY", "JSON_ERROR_TYPE_KEY", "JSON_TIMEOUT_ERROR_LABEL", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "bookableTitle", "dayOfVoyage", "action", "requestCode", OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, "Landroid/net/Uri;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOnboardBookablesActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardBookablesActivity.kt\ncom/disney/cruise/disneycruise/activities/OnboardBookablesActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,475:1\n1#2:476\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r1v6, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context, String bookableTitle, String dayOfVoyage, String action, int requestCode, Uri deeplink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) OnboardBookablesActivity.class);
            if (bookableTitle != null) {
                intent.putExtra("bookablesTitles", bookableTitle);
            }
            if (dayOfVoyage != null) {
                intent.putExtra("dayOfVoyage", dayOfVoyage);
            }
            if (action != null) {
                intent.putExtra("baseUrl", action);
            }
            intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
            String queryParameter = deeplink != null ? deeplink.getQueryParameter("source") : null;
            intent.putExtra("source", queryParameter);
            NavigationEntry.CustomAnimations customAnimations = new NavigationEntry.CustomAnimations(R$anim.pull_up_from_bottom, R$anim.do_nothing);
            if (Intrinsics.areEqual(queryParameter, "vga")) {
                customAnimations = new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left);
            }
            ?? Build2 = new IntentNavigationEntry.Builder(intent).withAnimations(customAnimations).withRequestCode(requestCode).build2();
            Intrinsics.checkNotNullExpressionValue(Build2, "build(...)");
            return Build2;
        }
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String upperCase;
        String correlationId;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_webview_base);
        String stringExtra = getIntent().getStringExtra("dayOfVoyage");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.dayOfVoyage = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("baseUrl");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.action = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("source");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.source = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("bookablesTitles");
        if (stringExtra4 == null || (upperCase = Uri.decode(stringExtra4)) == null) {
            upperCase = StringsKt.removePrefix((String) CollectionsKt.last(StringsKt.split$default((CharSequence) this.action, new String[]{"/"}, false, 0, 6, (Object) null)), (CharSequence) "-").toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        this.bookableTitle = upperCase;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        AtHomeComponent atHomeComponent = ((AtHomeComponentProvider) application).getAtHomeComponent();
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclOnBoardCommonsComponentProvider) application2).getDclOnBoardCommonsComponent();
        setOnBoardDclRouter(dclOnBoardCommonsComponent.provideOnBoardDclRouter());
        this.apiHeaderProvider = atHomeComponent.getApiHeaderProvider();
        this.webViewLifecycleHandler = new WebViewLifecycleHandler(this);
        this.pageEventsPluginHandler = new PageEventsPluginHandler(this);
        ComponentCallbacks2 application3 = getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        DclCommonsComponent dclCommonsComponent = ((DclCommonsComponentProvider) application3).getDclCommonsComponent();
        this.appMetricsHelper = dclCommonsComponent.provideAppMetricsHelper();
        setResponseErrorHelper(dclCommonsComponent.provideResponseErrorHelper());
        DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper = dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper();
        Intrinsics.checkNotNullExpressionValue(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper, "provideDclOnBoardAnalyticsHelper(...)");
        this.webViewAnalytics = new OBBookableWebViewAnalytics(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper);
        this.guestData = dclOnBoardCommonsComponent.provideGuestData();
        this.voyageShipData = dclOnBoardCommonsComponent.provideVoyageShipData();
        ComponentCallbacks2 application4 = getApplication();
        Intrinsics.checkNotNull(application4, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponentProvider");
        this.eservicesMetricsAnalytics = ((DclOnboardEServicesComponentProvider) application4).getDclOnboardEServicesComponent().provideEservicesMetricsAnalytics();
        Application application5 = getApplication();
        Intrinsics.checkNotNull(application5, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application5).getDclOnBoardAuthenticationComponent().plus().inject(this);
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel = (OnboardBookablesActivityViewModel) ViewModelProviders.of(this, getOnboardBookablesActivityViewModelFactory()).get(OnboardBookablesActivityViewModel.class);
        this.viewModel = onboardBookablesActivityViewModel;
        if (onboardBookablesActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            onboardBookablesActivityViewModel = null;
        }
        onboardBookablesActivityViewModel.setUrl(this.action);
        ApiHeaderProvider apiHeaderProvider = this.apiHeaderProvider;
        if (apiHeaderProvider != null && (correlationId = apiHeaderProvider.getCorrelationId()) != null) {
            str = correlationId;
        }
        this.correlationId = str;
        getHybridCoordinator();
        showProgressDialog(true);
        observeViewModels();
        loadFragment();
    }

    private final void observeViewModels() {
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel = this.viewModel;
        if (onboardBookablesActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            onboardBookablesActivityViewModel = null;
        }
        onboardBookablesActivityViewModel.getOnboardBookablesViewStateLiveData().observe(this, new OnboardBookablesActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.activities.OnboardBookablesActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OnboardBookablesActivity.observeViewModels$lambda$1(this.f$0, (OnboardBookablesViewState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModels$lambda$1(OnboardBookablesActivity onboardBookablesActivity, OnboardBookablesViewState onboardBookablesViewState) {
        if (Intrinsics.areEqual(onboardBookablesViewState, OnboardBookablesViewState.LoadURL.INSTANCE)) {
            onboardBookablesActivity.loadUrl();
        } else if (onboardBookablesViewState instanceof OnboardBookablesViewState.LoadSDUI) {
            onboardBookablesActivity.loadSDUI(((OnboardBookablesViewState.LoadSDUI) onboardBookablesViewState).getJson());
        } else {
            if (!(onboardBookablesViewState instanceof OnboardBookablesViewState.ShowErrorBanner)) {
                throw new NoWhenBranchMatchedException();
            }
            onboardBookablesActivity.showErrorBanner(((OnboardBookablesViewState.ShowErrorBanner) onboardBookablesViewState).getIsTimeOutError());
        }
        return Unit.INSTANCE;
    }

    private final void getHybridCoordinator() {
        if (this.coordinator == null) {
            HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, getHybridWebConfig(), getPluginClasses(), setCookies(), setHeaders());
            this.coordinator = hybridCoordinatorMakeCoordinator;
            Intrinsics.checkNotNull(hybridCoordinatorMakeCoordinator);
            Plugin plugin = hybridCoordinatorMakeCoordinator.getPlugin("PageEventsPlugin");
            Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin");
            ((PageEventsPlugin) plugin).setPageEventsPluginListener(this.pageEventsPluginHandler);
            HybridCoordinator hybridCoordinator = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            hybridCoordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(this.webViewLifecycleHandler);
            HybridCoordinator hybridCoordinator2 = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator2);
            Plugin plugin2 = hybridCoordinator2.getPlugin("NativeAlert");
            Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.cruise.disneycruise.hybrid.plugin.NativeAlertPlugin");
            ((NativeAlertPlugin) plugin2).setHandler(this);
            HybridCoordinator hybridCoordinator3 = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator3);
            Plugin plugin3 = hybridCoordinator3.getPlugin("AlertDataPlugin");
            Intrinsics.checkNotNull(plugin3, "null cannot be cast to non-null type com.disney.cruise.disneycruise.hybrid.plugin.AlertDataPlugin");
            this.alertDataPlugin = (AlertDataPlugin) plugin3;
            HybridCoordinator hybridCoordinator4 = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator4);
            Plugin plugin4 = hybridCoordinator4.getPlugin("NativeOfflineSDUIPlugin");
            Intrinsics.checkNotNull(plugin4, "null cannot be cast to non-null type com.disney.cruise.disneycruise.hybrid.plugin.NativeOfflineSDUIPlugin");
            ((NativeOfflineSDUIPlugin) plugin4).setHandler(this);
            HybridCoordinator hybridCoordinator5 = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator5);
            hybridCoordinator5.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
            HybridCoordinator hybridCoordinator6 = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator6);
            Plugin plugin5 = hybridCoordinator6.getPlugin("NativeNavigationPlugin");
            Intrinsics.checkNotNull(plugin5, "null cannot be cast to non-null type com.disney.cruise.disneycruise.hybrid.plugin.NativeNavigationPlugin");
            NativeNavigationPlugin nativeNavigationPlugin = (NativeNavigationPlugin) plugin5;
            nativeNavigationPlugin.setHandler(this);
            AppMetricsHelper appMetricsHelper = this.appMetricsHelper;
            if (appMetricsHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appMetricsHelper");
                appMetricsHelper = null;
            }
            nativeNavigationPlugin.setAppMetricsHelper(appMetricsHelper);
        }
    }

    private final void loadFragment() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R$id.fragment_container;
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        fragmentTransactionBeginTransaction.replace(i, hybridCoordinator.getHybridFragment()).commit();
    }

    private final HybridWebConfig getHybridWebConfig() {
        try {
            InputStream inputStreamOpenRawResource = getResources().openRawResource(R$raw.hybridconfigbooking);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            return (HybridWebConfig) GsonInstrumentation.fromJson(new Gson(), (Reader) new BufferedReader(new InputStreamReader(inputStreamOpenRawResource)), HybridWebConfig.class);
        } catch (Exception e) {
            EservicesMetricsAnalytics eservicesMetricsAnalytics = this.eservicesMetricsAnalytics;
            if (eservicesMetricsAnalytics != null) {
                eservicesMetricsAnalytics.recordHandledException(e);
            }
            e.printStackTrace();
            return null;
        }
    }

    private final List<Class<? extends Plugin>> getPluginClasses() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PageEventsPlugin.class);
        arrayList.add(CookiePlugin.class);
        arrayList.add(NativeAlertPlugin.class);
        arrayList.add(AlertDataPlugin.class);
        arrayList.add(NativeNavigationPlugin.class);
        arrayList.add(NativeOfflineSDUIPlugin.class);
        return arrayList;
    }

    private final List<HttpCookie> setCookies() {
        String conversationId;
        ArrayList arrayList = new ArrayList();
        String str = "";
        arrayList.add(new HttpCookie("SESSION_TIMEOUT", ""));
        GuestData guestData = this.guestData;
        Intrinsics.checkNotNull(guestData);
        String token = guestData.getToken();
        GuestData guestData2 = this.guestData;
        Intrinsics.checkNotNull(guestData2);
        arrayList.add(new HttpCookie(RoomServiceActivity.GUEST_TOKEN, token + ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR + guestData2.getPersonId()));
        ApiHeaderProvider apiHeaderProvider = this.apiHeaderProvider;
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel = null;
        arrayList.add(new HttpCookie(WebConstants.CONVERSATION_ID_KEY, apiHeaderProvider != null ? apiHeaderProvider.getConversationId() : null));
        arrayList.add(new HttpCookie(WebConstants.CORRELATION_ID_KEY, this.correlationId));
        arrayList.add(new HttpCookie("passiveId", ""));
        arrayList.add(new HttpCookie("bookablesTitles", this.bookableTitle));
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel2 = this.viewModel;
        if (onboardBookablesActivityViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            onboardBookablesActivityViewModel = onboardBookablesActivityViewModel2;
        }
        String str2 = this.bookableTitle;
        String str3 = this.correlationId;
        ApiHeaderProvider apiHeaderProvider2 = this.apiHeaderProvider;
        if (apiHeaderProvider2 != null && (conversationId = apiHeaderProvider2.getConversationId()) != null) {
            str = conversationId;
        }
        onboardBookablesActivityViewModel.trackCookiesSent(arrayList, str2, str3, str);
        return arrayList;
    }

    private final Map<String, String> setHeaders() {
        String voyageNumber;
        HashMap map = new HashMap();
        VoyageShipData voyageShipData = this.voyageShipData;
        VoyageShipData voyageShipData2 = null;
        if (voyageShipData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voyageShipData");
            voyageShipData = null;
        }
        String voyageNumber2 = voyageShipData.getVoyageNumber();
        Intrinsics.checkNotNullExpressionValue(voyageNumber2, "getVoyageNumber(...)");
        if (voyageNumber2.length() == 0) {
            voyageNumber = "N/A";
        } else {
            VoyageShipData voyageShipData3 = this.voyageShipData;
            if (voyageShipData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voyageShipData");
            } else {
                voyageShipData2 = voyageShipData3;
            }
            voyageNumber = voyageShipData2.getVoyageNumber();
        }
        map.put("X-Disney-Internal-VoyageNumber", voyageNumber);
        return map;
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel = this.viewModel;
        if (onboardBookablesActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            onboardBookablesActivityViewModel = null;
        }
        onboardBookablesActivityViewModel.onStart();
    }

    private final void loadUrl() {
        HashMap map = new HashMap();
        map.put("baseUrl", this.action);
        if (this.dayOfVoyage.length() > 0) {
            map.put("dayOfVoyage", "?day=" + this.dayOfVoyage);
        } else {
            map.put("dayOfVoyage", "");
        }
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        hybridCoordinator.load("port-adventures", map);
    }

    private final void loadSDUI(String json) {
        showProgressDialog(false);
        getSupportFragmentManager().beginTransaction().replace(R$id.fragment_container, GenericServiceDrivenFragment.Companion.newInstance$default(GenericServiceDrivenFragment.INSTANCE, json, null, 2, null)).commit();
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void handleErrorFlow(String correlationId, String description, Integer errorCode, String url) {
        String conversationId;
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            JSONArray jSONArray = new JSONObject(description).getJSONArray("errors");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                this.messageTitle = jSONObject.getString("messageTitle");
                this.message = jSONObject.getString("message");
                this.errorCodeStr = jSONObject.getString(AnalyticsConstants.WEB_FLOW_ERROR_CODE);
                this.errorTypeStr = jSONObject.getString(AnalyticsConstants.WEB_FLOW_ERROR_TYPE);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        RAHybridLog.d(WebViewBaseActivity.class.getSimpleName(), description);
        getResponseErrorHelper().saveResponseData(this.correlationId, new ResponseData(this.correlationId, this.errorCodeStr, description, url));
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel = null;
        if (StringsKt.contains$default((CharSequence) this.errorTypeStr, (CharSequence) "TimeoutError", false, 2, (Object) null)) {
            OnboardBookablesActivityViewModel onboardBookablesActivityViewModel2 = this.viewModel;
            if (onboardBookablesActivityViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                onboardBookablesActivityViewModel = onboardBookablesActivityViewModel2;
            }
            String str = this.bookableTitle;
            ApiHeaderProvider apiHeaderProvider = this.apiHeaderProvider;
            if (apiHeaderProvider == null || (conversationId = apiHeaderProvider.getConversationId()) == null) {
                conversationId = "";
            }
            onboardBookablesActivityViewModel.onTimeOut(str, correlationId, conversationId);
            return;
        }
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel3 = this.viewModel;
        if (onboardBookablesActivityViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            onboardBookablesActivityViewModel = onboardBookablesActivityViewModel3;
        }
        onboardBookablesActivityViewModel.onError(errorCode);
    }

    private final void showErrorBanner(boolean isTimeOutError) {
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel;
        String conversationId;
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel2;
        String conversationId2;
        if (isTimeOutError && this.message.length() > 0) {
            showProgressDialog(false);
            Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to("errorTitle", this.messageTitle), TuplesKt.to("errorMessage", this.message), TuplesKt.to(AnalyticsConstants.WEB_FLOW_ERROR_CODE, this.errorCodeStr), TuplesKt.to(AnalyticsConstants.WEB_FLOW_ERROR_TYPE, this.errorTypeStr));
            OnboardBookablesActivityViewModel onboardBookablesActivityViewModel3 = this.viewModel;
            if (onboardBookablesActivityViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                onboardBookablesActivityViewModel2 = null;
            } else {
                onboardBookablesActivityViewModel2 = onboardBookablesActivityViewModel3;
            }
            String str = this.bookableTitle;
            String str2 = this.correlationId;
            ApiHeaderProvider apiHeaderProvider = this.apiHeaderProvider;
            onboardBookablesActivityViewModel2.trackLoadTime(str, str2, (apiHeaderProvider == null || (conversationId2 = apiHeaderProvider.getConversationId()) == null) ? "" : conversationId2, this.messageTitle, mapMapOf);
            setErrorResult(this.messageTitle, this.message);
            return;
        }
        showProgressDialog(false);
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel4 = this.viewModel;
        if (onboardBookablesActivityViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            onboardBookablesActivityViewModel = null;
        } else {
            onboardBookablesActivityViewModel = onboardBookablesActivityViewModel4;
        }
        String str3 = this.bookableTitle;
        String str4 = this.correlationId;
        ApiHeaderProvider apiHeaderProvider2 = this.apiHeaderProvider;
        OnboardBookablesActivityViewModel.trackLoadTime$default(onboardBookablesActivityViewModel, str3, str4, (apiHeaderProvider2 == null || (conversationId = apiHeaderProvider2.getConversationId()) == null) ? "" : conversationId, AnalyticsConstants.WEB_FLOW_ERROR_MESSAGE, null, 16, null);
        String string = getResources().getString(R$string.banner_general_service_error_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getResources().getString(R$string.banner_general_service_error_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setErrorResult(string, string2);
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void showProgressDialog(final boolean show) {
        String conversationId;
        if (!show && this.trackLoadTime) {
            OnboardBookablesActivityViewModel onboardBookablesActivityViewModel = this.viewModel;
            if (onboardBookablesActivityViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                onboardBookablesActivityViewModel = null;
            }
            OnboardBookablesActivityViewModel onboardBookablesActivityViewModel2 = onboardBookablesActivityViewModel;
            String str = this.bookableTitle;
            String str2 = this.correlationId;
            ApiHeaderProvider apiHeaderProvider = this.apiHeaderProvider;
            if (apiHeaderProvider == null || (conversationId = apiHeaderProvider.getConversationId()) == null) {
                conversationId = "";
            }
            OnboardBookablesActivityViewModel.trackLoadTime$default(onboardBookablesActivityViewModel2, str, str2, conversationId, null, null, 24, null);
        }
        if (isFinishing()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.OnboardBookablesActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.onProgressDialog(show);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onProgressDialog(boolean show) {
        if (this.loadingDialog == null) {
            this.loadingDialog = new ContentLoadingDialogBuilder(this).setTextColor(R$color.polaris_active_dark_blue).setSpinnerColor(R$color.polaris_active_teal).setBackgroundColor(com.disney.wdpro.R$color.white).showHeader(true).setHeaderBackgroundColor(com.disney.wdpro.R$color.white).setHeaderTitle(R$string.loading_ellipsis).setTitleTextAppearance(R$style.Polaris_TextAvenir_S_4_N).setUpNavigatorButtonColor(getResources().getColorStateList(R$color.luxlite_button_up_navigation_icon_color)).setupNavigatorButtonlistener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.activities.OnboardBookablesActivity$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OnboardBookablesActivity.onProgressDialog$lambda$3(this.f$0, view);
                }
            }).create();
        }
        if (show) {
            ContentLoadingDialog contentLoadingDialog = this.loadingDialog;
            Intrinsics.checkNotNull(contentLoadingDialog);
            if (!contentLoadingDialog.isShowing()) {
                ContentLoadingDialog contentLoadingDialog2 = this.loadingDialog;
                Intrinsics.checkNotNull(contentLoadingDialog2);
                contentLoadingDialog2.show();
                return;
            }
        }
        if (show) {
            return;
        }
        ContentLoadingDialog contentLoadingDialog3 = this.loadingDialog;
        Intrinsics.checkNotNull(contentLoadingDialog3);
        if (contentLoadingDialog3.isShowing()) {
            ContentLoadingDialog contentLoadingDialog4 = this.loadingDialog;
            Intrinsics.checkNotNull(contentLoadingDialog4);
            contentLoadingDialog4.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onProgressDialog$lambda$3(OnboardBookablesActivity onboardBookablesActivity, View view) {
        onboardBookablesActivity.showProgressDialog(false);
        onboardBookablesActivity.finish();
    }

    private final void setErrorResult(String title, String message) {
        Intent intent = new Intent();
        intent.putExtra("errorTitle", title);
        intent.putExtra("errorMessage", message);
        setResult(3, intent);
        finish();
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void safeFinish() {
        runOnUiThread(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.OnboardBookablesActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.finish();
            }
        });
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void handleTimeout(String description, String url) {
        String conversationId;
        this.trackLoadTime = false;
        showProgressDialog(false);
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel = this.viewModel;
        if (onboardBookablesActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            onboardBookablesActivityViewModel = null;
        }
        String str = this.bookableTitle;
        String str2 = this.correlationId;
        ApiHeaderProvider apiHeaderProvider = this.apiHeaderProvider;
        if (apiHeaderProvider == null || (conversationId = apiHeaderProvider.getConversationId()) == null) {
            conversationId = "";
        }
        onboardBookablesActivityViewModel.onTimeOut(str, str2, conversationId);
    }

    @Override // com.disney.cruise.disneycruise.hybrid.plugin.BookablesEventHandler
    public void showAlertMessage(final AlertMessage alertMessage) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        runOnUiThread(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.OnboardBookablesActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OnboardBookablesActivity.showAlertMessage$lambda$7(this.f$0, alertMessage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlertMessage$lambda$7(final OnboardBookablesActivity onboardBookablesActivity, final AlertMessage alertMessage) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(onboardBookablesActivity).setTitle(alertMessage.getTitleKey()).setMessage(alertMessage.getSubtitleKey()).setPositiveButton(alertMessage.getPrimaryButtonKey(), new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.activities.OnboardBookablesActivity$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                OnboardBookablesActivity.showAlertMessage$lambda$7$lambda$5(this.f$0, alertMessage, dialogInterface, i);
            }
        }).setNegativeButton(alertMessage.getSecondaryButtonKey(), new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.activities.OnboardBookablesActivity$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                OnboardBookablesActivity.showAlertMessage$lambda$7$lambda$6(this.f$0, alertMessage, dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlertMessage$lambda$7$lambda$5(OnboardBookablesActivity onboardBookablesActivity, AlertMessage alertMessage, DialogInterface dialogInterface, int i) {
        AlertDataPlugin alertDataPlugin = onboardBookablesActivity.alertDataPlugin;
        if (alertDataPlugin != null) {
            alertDataPlugin.sendNewData(alertMessage.getPrimaryButtonKey());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlertMessage$lambda$7$lambda$6(OnboardBookablesActivity onboardBookablesActivity, AlertMessage alertMessage, DialogInterface dialogInterface, int i) {
        AlertDataPlugin alertDataPlugin = onboardBookablesActivity.alertDataPlugin;
        if (alertDataPlugin != null) {
            alertDataPlugin.sendNewData(alertMessage.getSecondaryButtonKey());
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedTrackStateData(WebAnalyticsPlugin plugin, String name, Map<String, Object> values) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        OBBookableWebViewAnalytics oBBookableWebViewAnalytics = this.webViewAnalytics;
        if (oBBookableWebViewAnalytics != null) {
            oBBookableWebViewAnalytics.trackState(name, values);
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedTrackActionData(WebAnalyticsPlugin plugin, String name, Map<String, Object> values) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        OBBookableWebViewAnalytics oBBookableWebViewAnalytics = this.webViewAnalytics;
        if (oBBookableWebViewAnalytics != null) {
            oBBookableWebViewAnalytics.trackAction(name, values);
        }
    }

    @Override // com.disney.cruise.disneycruise.hybrid.plugin.NativeNavigationPluginHandler
    public void onNativeNavigate(String command, NativeNavigateCmdData data) throws Throwable {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getRefreshContentKey()) {
            startRefreshManagerWorker();
        }
        if (data.getDismissWebFlowKey()) {
            this.forceStackDismiss = true;
            safeFinish();
        }
        if (Strings.isNullOrEmpty(data.getDeeplinkKey())) {
            return;
        }
        Navigator navigator = getNavigator();
        OnBoardDclRouter onBoardDclRouter = getOnBoardDclRouter();
        Uri uri = Uri.parse(data.getDeeplinkKey());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navigator.navigateTo(onBoardDclRouter.getNavigationEntry(uri));
    }

    @Override // android.app.Activity
    public void overridePendingTransition(int enterAnim, int exitAnim) {
        if (Intrinsics.areEqual(this.source, "vga")) {
            super.overridePendingTransition(R$anim.slide_in_from_right, R$anim.slide_out_to_right);
        } else if (this.forceStackDismiss) {
            super.overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
        } else {
            super.overridePendingTransition(enterAnim, exitAnim);
        }
    }

    @Override // com.disney.cruise.disneycruise.hybrid.plugin.NativeOfflineSDUIPluginHandler
    public void onNativeOfflineSDUIMessage(String command, NativeOfflineSDUICmdData data) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(data, "data");
        OnboardBookablesActivityViewModel onboardBookablesActivityViewModel = this.viewModel;
        if (onboardBookablesActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            onboardBookablesActivityViewModel = null;
        }
        onboardBookablesActivityViewModel.onNativeOfflineSDUIMessage(data);
    }

    private final void startRefreshManagerWorker() throws Throwable {
        OneTimeWorkRequest.Builder builder = new OneTimeWorkRequest.Builder(RefreshManagerWorker.class);
        Data.Builder builder2 = new Data.Builder();
        builder2.putInt("executionMode", 2);
        Data dataBuild = builder2.build();
        Intrinsics.checkNotNullExpressionValue(dataBuild, "build(...)");
        builder.setInputData(dataBuild);
        WorkManager.getInstance(this).enqueueUniqueWork("RefreshManagerWorker", ExistingWorkPolicy.APPEND_OR_REPLACE, builder.build());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            hybridCoordinator.setHybridFragment(null);
        }
        ContentLoadingDialog contentLoadingDialog = this.loadingDialog;
        if (contentLoadingDialog != null) {
            Intrinsics.checkNotNull(contentLoadingDialog);
            if (contentLoadingDialog.isShowing()) {
                ContentLoadingDialog contentLoadingDialog2 = this.loadingDialog;
                Intrinsics.checkNotNull(contentLoadingDialog2);
                contentLoadingDialog2.dismiss();
            }
        }
    }
}
