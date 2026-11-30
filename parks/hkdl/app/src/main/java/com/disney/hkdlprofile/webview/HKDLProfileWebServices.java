package com.disney.hkdlprofile.webview;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.PersistableBundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.Toolbar;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.StandardRegexKey;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.scanner.ScannerTicketActivity;
import com.disney.hkdlcore.views.selfie.SelfieActivity;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.R;
import com.disney.hkdlprofile.WebViewLifecyclePluginActivity;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.apiHelper.HybridLoginResultListener;
import com.disney.hkdlprofile.constants.AutomationID;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlprofile.domain.ProfileUseCase;
import com.disney.hkdlprofile.domain.WebLoginUseCase;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.hkdlprofile.login.viewmodels.entity.TokenMigrationError;
import com.disney.hkdlprofile.login.views.SignInActivity;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import com.disney.hkdlprofile.network.ProfileApiService;
import com.disney.hkdlprofile.rahybrid.DeeplinkWhitelistPlugin;
import com.disney.hkdlprofile.rahybrid.HKDLLoginPlugin;
import com.disney.hkdlprofile.utils.ActivityExtKt;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.support.widget.Loader;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u0087\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0087\u0002B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0005JC\u0010\u001e\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0005J%\u0010\"\u001a\u00020\f2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\u00020\f2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0002¢\u0006\u0004\b$\u0010#J\u001f\u0010'\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\f2\b\b\u0002\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0003¢\u0006\u0004\b1\u0010\u0005J\u0017\u00102\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u0010\u0011J#\u00105\u001a\u00020\u00062\b\b\u0002\u00103\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109J'\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\u0010!\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u00020\f2\b\u0010=\u001a\u0004\u0018\u00010<H\u0015¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\f2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\bD\u00100J\u0017\u0010E\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\bE\u00100J\u0017\u0010G\u001a\u00020\f2\b\u0010F\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bG\u0010\u0011J\u001d\u0010J\u001a\u00020\f2\u0006\u0010F\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\u0015\u0010N\u001a\u00020\f2\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\fH\u0014¢\u0006\u0004\bP\u0010\u0005J\u000f\u0010Q\u001a\u00020\fH\u0014¢\u0006\u0004\bQ\u0010\u0005J\u000f\u0010R\u001a\u00020\fH\u0015¢\u0006\u0004\bR\u0010\u0005J\u000f\u0010S\u001a\u00020\fH\u0014¢\u0006\u0004\bS\u0010\u0005J\r\u0010T\u001a\u00020\f¢\u0006\u0004\bT\u0010\u0005J\u0017\u0010W\u001a\u00020\f2\b\u0010V\u001a\u0004\u0018\u00010U¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\f2\u0006\u0010Y\u001a\u00020<H\u0014¢\u0006\u0004\bZ\u0010?J#\u0010]\u001a\u00020\f2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010]\u001a\u00020\f2\u0006\u0010=\u001a\u00020<H\u0014¢\u0006\u0004\b]\u0010?J\u0017\u0010a\u001a\u00020)2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020)2\u0006\u0010d\u001a\u00020cH\u0016¢\u0006\u0004\be\u0010fJ\u0019\u0010g\u001a\u00020\f2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bg\u0010OJ\u0017\u0010i\u001a\u00020\f2\b\u0010h\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bi\u0010\u0011J\u0017\u0010k\u001a\u00020\f2\b\u0010j\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bk\u0010\u0011J\u0017\u0010m\u001a\u00020\f2\u0006\u0010l\u001a\u00020)H\u0016¢\u0006\u0004\bm\u0010,J#\u0010n\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bn\u0010(R\"\u0010p\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006X\u0086D¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R6\u0010\u009e\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0005\b¢\u0001\u0010#R6\u0010£\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b£\u0001\u0010\u009f\u0001\u001a\u0006\b¤\u0001\u0010¡\u0001\"\u0005\b¥\u0001\u0010#R6\u0010¦\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¦\u0001\u0010\u009f\u0001\u001a\u0006\b§\u0001\u0010¡\u0001\"\u0005\b¨\u0001\u0010#R,\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R,\u0010°\u0001\u001a\u0005\u0018\u00010©\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010«\u0001\u001a\u0006\b±\u0001\u0010\u00ad\u0001\"\u0006\b²\u0001\u0010¯\u0001R,\u0010´\u0001\u001a\u0005\u0018\u00010³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R,\u0010»\u0001\u001a\u0005\u0018\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R,\u0010Â\u0001\u001a\u0005\u0018\u00010Á\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R,\u0010É\u0001\u001a\u0005\u0018\u00010È\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R,\u0010Ï\u0001\u001a\u0005\u0018\u00010È\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010Ê\u0001\u001a\u0006\bÐ\u0001\u0010Ì\u0001\"\u0006\bÑ\u0001\u0010Î\u0001R*\u0010I\u001a\u0005\u0018\u00010Ò\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bI\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R*\u0010Ø\u0001\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0005\bÜ\u0001\u0010\u0011R(\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\t\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0005\bà\u0001\u0010\u000eR(\u0010á\u0001\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bá\u0001\u0010ã\u0001\"\u0005\bä\u0001\u0010,R\u001f\u0010ç\u0001\u001a\n\u0012\u0005\u0012\u00030æ\u00010å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u0018\u0010ê\u0001\u001a\u00030é\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R*\u0010í\u0001\u001a\u00030ì\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R*\u0010ô\u0001\u001a\u00030ó\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0006\bö\u0001\u0010÷\u0001\"\u0006\bø\u0001\u0010ù\u0001R+\u0010\u0080\u0002\u001a\r û\u0001*\u0005\u0018\u00010ú\u00010ú\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u0019\u0010\u0081\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010â\u0001R\u001f\u0010\u0082\u0002\u001a\n\u0012\u0005\u0012\u00030æ\u00010å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010è\u0001R\u001f\u0010\u0083\u0002\u001a\n\u0012\u0005\u0012\u00030æ\u00010å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010è\u0001R\u0017\u0010\u0086\u0002\u001a\u00020\f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002¨\u0006\u0088\u0002"}, d2 = {"Lcom/disney/hkdlprofile/webview/HKDLProfileWebServices;", "Lcom/disney/wdpro/support/activities/d;", "Lcom/disney/hkdlprofile/apiHelper/HybridLoginResultListener;", "Lcom/disney/hkdlprofile/rahybrid/HKDLLoginPlugin$HKDLLoginPluginWebMessageListener;", "<init>", "()V", "", "loginAndRedirectUrlFromServer", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "profileWebViewEntryPoint", "determineSignInRedirectLink", "(Ljava/lang/String;Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;)Ljava/lang/String;", "", "routeToWebViewEntry", "(Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;)V", "customPath", "loadCustomURLForWebViewLifeCycle", "(Ljava/lang/String;)V", "setAutomatedTestingTag", "", "Ljava/net/HttpCookie;", "setCookies", "()Ljava/util/List;", "checkConnection", "", "", "sourceDataMap", "dataName", "Lkotlin/Pair;", "additionalDataMap", "getWebMessageDataString", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/Pair;)Ljava/lang/String;", HKDLProfileConstants.APIConstants.ServerResponseKey.ON_TRIGGER_SELFIE_CAMERA, "data", HKDLProfileConstants.APIConstants.ServerResponseKey.ON_TRIGGER_SCANNER, "(Ljava/util/Map;)V", HKDLProfileConstants.APIConstants.ServerResponseKey.ON_TRIGGER_ADJUST_BRIGHTNESS, "webCommandName", "dataString", "sendWebMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "", "showDialog", "onCloseButtonClicked", "(Z)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "triggerLogoutDataEvent", "(Landroid/content/Context;)V", "setupToolbar", "sendErrorMessage", "errorCode", HKDLProfileWebServices.WEB_MESSAGE_PARAM_ERROR_DESCRIPTION, "getWebMessageErrorDataString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "commandName", "getLoginPluginCommandName", "(Ljava/lang/String;)Ljava/lang/String;", "getDataMapFromWebMessage", "(Ljava/lang/String;)Ljava/util/Map;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "visibility", "setBottomNavigationBarVisibility", "(I)V", "hideWebView", "showWebView", "statusCode", "triggerLoginDataEvent", "Landroid/app/Activity;", "myActivity", "triggerLoginErrorDataEvent", "(Ljava/lang/String;Landroid/app/Activity;)V", "Lcom/disney/hkdlprofile/apiHelper/HKDLDAPICallInterface;", "apiInterface", "getHKDLUserProfile", "(Lcom/disney/hkdlprofile/apiHelper/HKDLDAPICallInterface;)V", "onDestroy", "onPause", "onStart", "onResume", "showDismissNavigation", "Landroid/graphics/drawable/Drawable;", "d", "setNavigationDrawable", "(Landroid/graphics/drawable/Drawable;)V", "outState", "onSaveInstanceState", "Landroid/os/PersistableBundle;", "persistentState", "onRestoreInstanceState", "(Landroid/os/Bundle;Landroid/os/PersistableBundle;)V", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "signOut", "returnUrl", "signInNative", "key", "setPageTitle", "isSuccess", "onHybridLoginResult", "onWebMessage", "Lcom/disney/hkdlprofile/network/ProfileApiService;", "apiService", "Lcom/disney/hkdlprofile/network/ProfileApiService;", "getApiService", "()Lcom/disney/hkdlprofile/network/ProfileApiService;", "setApiService", "(Lcom/disney/hkdlprofile/network/ProfileApiService;)V", "Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "hkdlProfileEnvironment", "Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "getHkdlProfileEnvironment", "()Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "setHkdlProfileEnvironment", "(Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;)V", "Lcom/disney/hkdlprofile/domain/ProfileUseCase;", "profileUseCase", "Lcom/disney/hkdlprofile/domain/ProfileUseCase;", "getProfileUseCase", "()Lcom/disney/hkdlprofile/domain/ProfileUseCase;", "setProfileUseCase", "(Lcom/disney/hkdlprofile/domain/ProfileUseCase;)V", "Lcom/disney/hkdlprofile/domain/WebLoginUseCase;", "webLoginUseCase", "Lcom/disney/hkdlprofile/domain/WebLoginUseCase;", "getWebLoginUseCase", "()Lcom/disney/hkdlprofile/domain/WebLoginUseCase;", "setWebLoginUseCase", "(Lcom/disney/hkdlprofile/domain/WebLoginUseCase;)V", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "getCommonResourceManager", "()Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "setCommonResourceManager", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;)V", "", "diff", "J", "getDiff", "()J", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "updatedConfig", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getUpdatedConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "setUpdatedConfig", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;)V", "selfieData", "Ljava/util/Map;", "getSelfieData", "()Ljava/util/Map;", "setSelfieData", "scannerData", "getScannerData", "setScannerData", "adjustBrightnessData", "getAdjustBrightnessData", "setAdjustBrightnessData", "", "previousBrightness", "Ljava/lang/Float;", "getPreviousBrightness", "()Ljava/lang/Float;", "setPreviousBrightness", "(Ljava/lang/Float;)V", "expectedBrightness", "getExpectedBrightness", "setExpectedBrightness", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "getToolbar", "()Landroidx/appcompat/widget/Toolbar;", "setToolbar", "(Landroidx/appcompat/widget/Toolbar;)V", "Lcom/disney/wdpro/support/widget/Loader;", "progressLoader", "Lcom/disney/wdpro/support/widget/Loader;", "getProgressLoader", "()Lcom/disney/wdpro/support/widget/Loader;", "setProgressLoader", "(Lcom/disney/wdpro/support/widget/Loader;)V", "Landroid/widget/TextView;", "textView", "Landroid/widget/TextView;", "getTextView", "()Landroid/widget/TextView;", "setTextView", "(Landroid/widget/TextView;)V", "Landroid/widget/FrameLayout;", "myBottomNavigationBarFrame", "Landroid/widget/FrameLayout;", "getMyBottomNavigationBarFrame", "()Landroid/widget/FrameLayout;", "setMyBottomNavigationBarFrame", "(Landroid/widget/FrameLayout;)V", "webMessagingExample", "getWebMessagingExample", "setWebMessagingExample", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/wdpro/commons/d;", "getMyActivity", "()Lcom/disney/wdpro/commons/d;", "setMyActivity", "(Lcom/disney/wdpro/commons/d;)V", "loginStatusMessageReturnUrl", "Ljava/lang/String;", "getLoginStatusMessageReturnUrl", "()Ljava/lang/String;", "setLoginStatusMessageReturnUrl", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "getProfileWebViewEntryPoint", "()Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "setProfileWebViewEntryPoint", "isLoginStarted", "Z", "()Z", "setLoginStarted", "Lg/b;", "Landroid/content/Intent;", "signInActivityResult", "Lg/b;", "Landroid/os/CountDownTimer;", "myCountDownTimer", "Landroid/os/CountDownTimer;", "Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "lightBoxSessionManager", "Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "getLightBoxSessionManager", "()Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "setLightBoxSessionManager", "(Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;)V", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/v;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/v;", "setReachabilityMonitor", "(Lcom/disney/wdpro/commons/monitor/v;)V", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "kotlin.jvm.PlatformType", "coordinator$delegate", "Lkotlin/Lazy;", "getCoordinator", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "hasCreated", "selfieActivityResult", "scannerTicketActivityResult", "getWebViewLifeCycle", "()Lkotlin/Unit;", "webViewLifeCycle", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class HKDLProfileWebServices extends com.disney.wdpro.support.activities.d implements HybridLoginResultListener, HKDLLoginPlugin.HKDLLoginPluginWebMessageListener {
    public static final String ENTRY_POINT_WEB_VIEW = "hybridWebView";
    public static final String WEB_MESSAGE_PARAM_CALLBACK_DATA = "callbackData";
    public static final String WEB_MESSAGE_PARAM_CLOSE_BTN_CLICKED = "closeBtnClicked";
    public static final String WEB_MESSAGE_PARAM_DATA = "data";
    public static final String WEB_MESSAGE_PARAM_ERROR_CODE = "errorCode";
    public static final String WEB_MESSAGE_PARAM_ERROR_DESCRIPTION = "errorDescription";
    public static final String WEB_MESSAGE_PARAM_IMAGE = "image";
    public static final String WEB_MESSAGE_PARAM_IMAGE_TAKEN = "imageTaken";
    public static final String WEB_MESSAGE_PARAM_MANUAL_INPUT_BTN_CLICKED = "manualInputBtnClicked";
    public static final String WEB_MESSAGE_PARAM_REGEX = "regex";
    public static final String WEB_MESSAGE_PARAM_SCANNED = "scanned";
    public static final String WEB_MESSAGE_PARAM_SCANNED_VALUE = "scannedValue";
    public static final String WEB_MESSAGE_PARAM_SET_BRIGHTNESS = "setBrightness";
    public static final String WEB_MESSAGE_PARAM_VALUE = "value";
    public static final String WEB_MESSAGE_PARAM_VALUE_BAD_REQUEST = "BAD_REQUEST";
    public static final String WEB_MESSAGE_PARAM_VALUE_SOMETHING_WENT_WRONG = "Something went wrong";
    private static final String entryPointID = "messaging";

    @JvmField
    public static String entryPt;
    private static boolean forceToShowHeaderToolbar;
    private static HybridLoginResultListener resultListener;
    private Map<String, ? extends Object> adjustBrightnessData;

    @Inject
    public ProfileApiService apiService;

    @Inject
    public HKDLCommonResourceManager commonResourceManager;
    private Float expectedBrightness;
    private boolean hasCreated;

    @Inject
    public HKDLProfileEnvironment hkdlProfileEnvironment;
    private boolean isLoginStarted;

    @Inject
    public LightBoxSessionManager lightBoxSessionManager;
    private String loginStatusMessageReturnUrl;
    private com.disney.wdpro.commons.d myActivity;
    private FrameLayout myBottomNavigationBarFrame;
    private final CountDownTimer myCountDownTimer;
    private Float previousBrightness;

    @Inject
    public ProfileUseCase profileUseCase;
    private ProfileWebViewEntryPoint profileWebViewEntryPoint;
    private Loader progressLoader;

    @Inject
    public v reachabilityMonitor;
    private Map<String, ? extends Object> scannerData;
    private Map<String, ? extends Object> selfieData;
    private TextView textView;
    private Toolbar toolbar;

    @Inject
    public WebLoginUseCase webLoginUseCase;
    private FrameLayout webMessagingExample;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final String TAG = HKDLProfileWebServices.class.getSimpleName();

    @JvmField
    public static String CUSTOM_URL = "";
    private static String HTML_DATA = "";
    private static String headerToolbarTitle = "";
    private static LightBoxNavigationEntry myLightBoxNavigationEntry = LightBoxNavigationEntry.INSTANCE.getBuilderForSignIn().build2();
    private final long diff = 1000;
    private HybridWebConfig updatedConfig = new HybridWebConfig();
    private final g.b<Intent> signInActivityResult = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.hkdlprofile.webview.g
        public final void a(Object obj) {
            HKDLProfileWebServices.signInActivityResult$lambda$0(this.a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: coordinator$delegate, reason: from kotlin metadata */
    private final Lazy coordinator = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlprofile.webview.h
        public final Object invoke() {
            return HKDLProfileWebServices.coordinator_delegate$lambda$0(this.a);
        }
    });
    private final g.b<Intent> selfieActivityResult = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.hkdlprofile.webview.i
        public final void a(Object obj) {
            HKDLProfileWebServices.selfieActivityResult$lambda$0(this.a, (ActivityResult) obj);
        }
    });
    private final g.b<Intent> scannerTicketActivityResult = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.hkdlprofile.webview.j
        public final void a(Object obj) {
            HKDLProfileWebServices.scannerTicketActivityResult$lambda$0(this.a, (ActivityResult) obj);
        }
    });

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209J*\u0010:\u001a\u0006\u0012\u0002\b\u00030;2\b\u00106\u001a\u0004\u0018\u0001072\b\u0010<\u001a\u0004\u0018\u00010\u00052\b\u0010=\u001a\u0004\u0018\u00010.H\u0007J4\u0010:\u001a\u0006\u0012\u0002\b\u00030;2\b\u00106\u001a\u0004\u0018\u0001072\b\u0010<\u001a\u0004\u0018\u00010\u00052\b\u0010=\u001a\u0004\u0018\u00010.2\b\u0010>\u001a\u0004\u0018\u00010\u0018H\u0007J\u0012\u0010?\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107H\u0007J*\u0010@\u001a\u0002052\b\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020%2\u0006\u0010E\u001a\u00020\u0005H\u0007J\u0010\u0010F\u001a\u00020%2\u0006\u00106\u001a\u000207H\u0007J*\u0010G\u001a\u0002052\b\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010H\u001a\u00020\u00052\u0006\u0010D\u001a\u00020%2\u0006\u0010E\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0018\u0010\u0014\u001a\n \u0015*\u0004\u0018\u00010\u00050\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/disney/hkdlprofile/webview/HKDLProfileWebServices$Companion;", "", "<init>", "()V", "WEB_MESSAGE_PARAM_IMAGE_TAKEN", "", "WEB_MESSAGE_PARAM_CLOSE_BTN_CLICKED", "WEB_MESSAGE_PARAM_IMAGE", "WEB_MESSAGE_PARAM_REGEX", "WEB_MESSAGE_PARAM_SET_BRIGHTNESS", "WEB_MESSAGE_PARAM_VALUE", "WEB_MESSAGE_PARAM_SCANNED", "WEB_MESSAGE_PARAM_SCANNED_VALUE", "WEB_MESSAGE_PARAM_MANUAL_INPUT_BTN_CLICKED", "WEB_MESSAGE_PARAM_DATA", "WEB_MESSAGE_PARAM_CALLBACK_DATA", "WEB_MESSAGE_PARAM_ERROR_CODE", "WEB_MESSAGE_PARAM_ERROR_DESCRIPTION", "WEB_MESSAGE_PARAM_VALUE_BAD_REQUEST", "WEB_MESSAGE_PARAM_VALUE_SOMETHING_WENT_WRONG", "TAG", "kotlin.jvm.PlatformType", "entryPointID", "resultListener", "Lcom/disney/hkdlprofile/apiHelper/HybridLoginResultListener;", "getResultListener", "()Lcom/disney/hkdlprofile/apiHelper/HybridLoginResultListener;", "setResultListener", "(Lcom/disney/hkdlprofile/apiHelper/HybridLoginResultListener;)V", "entryPt", "CUSTOM_URL", "HTML_DATA", "getHTML_DATA", "()Ljava/lang/String;", "setHTML_DATA", "(Ljava/lang/String;)V", "forceToShowHeaderToolbar", "", "getForceToShowHeaderToolbar", "()Z", "setForceToShowHeaderToolbar", "(Z)V", "headerToolbarTitle", "getHeaderToolbarTitle", "setHeaderToolbarTitle", "myLightBoxNavigationEntry", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "getMyLightBoxNavigationEntry", "()Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "setMyLightBoxNavigationEntry", "(Lcom/disney/hkdlprofile/LightBoxNavigationEntry;)V", "ENTRY_POINT_WEB_VIEW", "createIntent", "Landroid/content/Intent;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "profileWebViewEntryPoint", "Lcom/disney/hkdlprofile/webview/ProfileWebViewEntryPoint;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "pageEntry", "lightBoxNavigationEntry", "listener", "getIntent", "getIntentForCustomURL", "activity", "Landroid/app/Activity;", "customURL", "showToolbar", ResortConfigurationModel.HEADER_TITLE_KEY, "isLoggedIn", "getIntentForLoadHTMLWeb", "htmlData", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, ProfileWebViewEntryPoint profileWebViewEntryPoint) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(profileWebViewEntryPoint, "profileWebViewEntryPoint");
            Intent intent = new Intent(context, (Class<?>) HKDLProfileWebServices.class);
            intent.putExtra(HKDLProfileConstants.BUNDLE_KEY_PROFILE_WEB_VIEW_ENTRY_POINT, profileWebViewEntryPoint);
            return intent;
        }

        @JvmStatic
        public final NavigationEntry<?> createNavigationEntry(Context context, String pageEntry, LightBoxNavigationEntry lightBoxNavigationEntry) {
            setMyLightBoxNavigationEntry(lightBoxNavigationEntry);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.b(getIntent(context)).build();
            HKDLProfileWebServices.entryPt = pageEntry;
            Intrinsics.checkNotNull(intentNavigationEntryBuild);
            return intentNavigationEntryBuild;
        }

        public final boolean getForceToShowHeaderToolbar() {
            return HKDLProfileWebServices.forceToShowHeaderToolbar;
        }

        public final String getHTML_DATA() {
            return HKDLProfileWebServices.HTML_DATA;
        }

        public final String getHeaderToolbarTitle() {
            return HKDLProfileWebServices.headerToolbarTitle;
        }

        @JvmStatic
        public final Intent getIntent(Context context) {
            setForceToShowHeaderToolbar(false);
            return new Intent(context, (Class<?>) HKDLProfileWebServices.class);
        }

        @JvmStatic
        public final Intent getIntentForCustomURL(Activity activity, String customURL, boolean showToolbar, String headerTitle) {
            Intrinsics.checkNotNullParameter(customURL, "customURL");
            Intrinsics.checkNotNullParameter(headerTitle, ResortConfigurationModel.HEADER_TITLE_KEY);
            HKDLProfileWebServices.CUSTOM_URL = customURL;
            setForceToShowHeaderToolbar(showToolbar);
            setHeaderToolbarTitle(headerTitle);
            return new Intent(activity, (Class<?>) HKDLProfileWebServices.class);
        }

        @JvmStatic
        public final Intent getIntentForLoadHTMLWeb(Activity activity, String htmlData, boolean showToolbar, String headerTitle) {
            Intrinsics.checkNotNullParameter(htmlData, "htmlData");
            Intrinsics.checkNotNullParameter(headerTitle, ResortConfigurationModel.HEADER_TITLE_KEY);
            setHTML_DATA(htmlData);
            setForceToShowHeaderToolbar(showToolbar);
            setHeaderToolbarTitle(headerTitle);
            return new Intent(activity, (Class<?>) HKDLProfileWebServices.class);
        }

        public final LightBoxNavigationEntry getMyLightBoxNavigationEntry() {
            return HKDLProfileWebServices.myLightBoxNavigationEntry;
        }

        public final HybridLoginResultListener getResultListener() {
            return HKDLProfileWebServices.resultListener;
        }

        @JvmStatic
        public final boolean isLoggedIn(Context context) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Boolean boolIsLoggedIn = HKDLProfileUtils.isLoggedIn(context);
            Intrinsics.checkNotNullExpressionValue(boolIsLoggedIn, "isLoggedIn(...)");
            return boolIsLoggedIn.booleanValue();
        }

        public final void setForceToShowHeaderToolbar(boolean z) {
            HKDLProfileWebServices.forceToShowHeaderToolbar = z;
        }

        public final void setHTML_DATA(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HKDLProfileWebServices.HTML_DATA = str;
        }

        public final void setHeaderToolbarTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HKDLProfileWebServices.headerToolbarTitle = str;
        }

        public final void setMyLightBoxNavigationEntry(LightBoxNavigationEntry lightBoxNavigationEntry) {
            HKDLProfileWebServices.myLightBoxNavigationEntry = lightBoxNavigationEntry;
        }

        public final void setResultListener(HybridLoginResultListener hybridLoginResultListener) {
            HKDLProfileWebServices.resultListener = hybridLoginResultListener;
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigationEntry<?> createNavigationEntry(Context context, String pageEntry, LightBoxNavigationEntry lightBoxNavigationEntry, HybridLoginResultListener listener) {
            setMyLightBoxNavigationEntry(lightBoxNavigationEntry);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.b(getIntent(context)).build();
            HKDLProfileWebServices.entryPt = pageEntry;
            setResultListener(listener);
            Intrinsics.checkNotNull(intentNavigationEntryBuild);
            return intentNavigationEntryBuild;
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.webview.HKDLProfileWebServices$getHKDLUserProfile$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.webview.HKDLProfileWebServices$getHKDLUserProfile$1", f = "HKDLProfileWebServices.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3}, l = {634, 639, 640, 655}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "$i$a$-runCatching-HKDLProfileWebServices$getHKDLUserProfile$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "$i$a$-runCatching-HKDLProfileWebServices$getHKDLUserProfile$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "returnUrl", "$i$a$-runCatching-HKDLProfileWebServices$getHKDLUserProfile$1$1", "$this$launch", "it", "$i$a$-onFailure-HKDLProfileWebServices$getHKDLUserProfile$1$2"}, s = {"L$0", "L$3", "L$4", "I$0", "L$0", "L$3", "L$4", "L$5", "I$0", "L$0", "L$2", "L$3", "L$4", "I$0", "L$0", "L$3", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HKDLDAPICallInterface $apiInterface;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(HKDLDAPICallInterface hKDLDAPICallInterface, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$apiInterface = hKDLDAPICallInterface;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HKDLProfileWebServices.this.new AnonymousClass1(this.$apiInterface, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0122  */
        /* JADX WARN: Code duplicated, block: B:36:0x0123 A[Catch: all -> 0x0047, PHI: r0
  0x0123: PHI (r0v21 com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface) = 
  (r0v20 com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface)
  (r0v34 com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface)
 binds: [B:34:0x0120, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0047, blocks: (B:12:0x0042, B:36:0x0123, B:17:0x0060, B:33:0x00f8, B:20:0x0079, B:29:0x00c5, B:23:0x0089, B:25:0x009b, B:37:0x012f, B:38:0x0136), top: B:58:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x014b  */
        /* JADX WARN: Code duplicated, block: B:44:0x014f  */
        /* JADX WARN: Code duplicated, block: B:45:0x015c  */
        /* JADX WARN: Code duplicated, block: B:47:0x0160  */
        /* JADX WARN: Code duplicated, block: B:48:0x016a  */
        /* JADX WARN: Code duplicated, block: B:50:0x016e  */
        /* JADX WARN: Code duplicated, block: B:53:0x018e  */
        /* JADX WARN: Code duplicated, block: B:55:0x019a  */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            HKDLProfileWebServices hKDLProfileWebServices;
            HKDLDAPICallInterface hKDLDAPICallInterface;
            Throwable th;
            WebLoginUseCase webLoginUseCase;
            HKDLDAPICallInterface hKDLDAPICallInterface2;
            Throwable th2;
            String standardRegex;
            Object objFetchReturnUrl;
            HKDLProfileWebServices hKDLProfileWebServices2;
            int i;
            HKDLDAPICallInterface hKDLDAPICallInterface3;
            p0 p0Var;
            int i2;
            String str;
            p0 p0Var2;
            HKDLDAPICallInterface hKDLDAPICallInterface4;
            HKDLProfileWebServices hKDLProfileWebServices3;
            WebLoginUseCase webLoginUseCase2;
            p0 p0Var3 = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    HKDLProfileWebServices hKDLProfileWebServices4 = HKDLProfileWebServices.this;
                    HKDLDAPICallInterface hKDLDAPICallInterface5 = this.$apiInterface;
                    Result.Companion companion = Result.Companion;
                    standardRegex = hKDLProfileWebServices4.getCommonResourceManager().getStandardRegex(StandardRegexKey.MobileGetA2sReturnUrl.INSTANCE);
                    if (StringsKt.isBlank(standardRegex)) {
                        throw new IllegalArgumentException("Blank regex");
                    }
                    WebLoginUseCase webLoginUseCase3 = hKDLProfileWebServices4.getWebLoginUseCase();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                    this.L$1 = hKDLProfileWebServices4;
                    this.L$2 = hKDLDAPICallInterface5;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(p0Var3);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(standardRegex);
                    this.I$0 = 0;
                    this.label = 1;
                    objFetchReturnUrl = webLoginUseCase3.fetchReturnUrl(standardRegex, this);
                    if (objFetchReturnUrl != coroutine_suspended) {
                        hKDLProfileWebServices2 = hKDLProfileWebServices4;
                        i = 0;
                        hKDLDAPICallInterface3 = hKDLDAPICallInterface5;
                        p0Var = p0Var3;
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    i = this.I$0;
                    standardRegex = (String) this.L$4;
                    p0 p0Var4 = (p0) this.L$3;
                    HKDLDAPICallInterface hKDLDAPICallInterface6 = (HKDLDAPICallInterface) this.L$2;
                    HKDLProfileWebServices hKDLProfileWebServices5 = (HKDLProfileWebServices) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    hKDLProfileWebServices2 = hKDLProfileWebServices5;
                    hKDLDAPICallInterface3 = hKDLDAPICallInterface6;
                    p0Var = p0Var4;
                    objFetchReturnUrl = obj;
                } else {
                    if (i3 == 2) {
                        int i4 = this.I$0;
                        str = (String) this.L$5;
                        standardRegex = (String) this.L$4;
                        p0Var2 = (p0) this.L$3;
                        HKDLDAPICallInterface hKDLDAPICallInterface7 = (HKDLDAPICallInterface) this.L$2;
                        hKDLProfileWebServices3 = (HKDLProfileWebServices) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        i2 = i4;
                        hKDLDAPICallInterface4 = hKDLDAPICallInterface7;
                        webLoginUseCase2 = hKDLProfileWebServices3.getWebLoginUseCase();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.L$1 = hKDLDAPICallInterface4;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(standardRegex);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$5 = null;
                        this.I$0 = i2;
                        this.label = 3;
                        if (webLoginUseCase2.getHKDLUserProfile(this) == coroutine_suspended) {
                            hKDLDAPICallInterface4.onSuccess("success");
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            hKDLProfileWebServices = HKDLProfileWebServices.this;
                            hKDLDAPICallInterface = this.$apiInterface;
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                if (th instanceof SessionExpiredError) {
                                    HKDLProfileWebServices.signOut$default(hKDLProfileWebServices, null, 1, null);
                                    hKDLDAPICallInterface.onFailure(((SessionExpiredError) th).getErrorMessage());
                                } else if (th instanceof GenericError) {
                                    hKDLDAPICallInterface.onFailure(((GenericError) th).getErrorMessage());
                                } else if (th instanceof TokenMigrationError) {
                                    webLoginUseCase = hKDLProfileWebServices.getWebLoginUseCase();
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.L$1 = obj2;
                                    this.L$2 = hKDLDAPICallInterface;
                                    this.L$3 = th;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.I$0 = 0;
                                    this.label = 4;
                                    if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                        hKDLDAPICallInterface2 = hKDLDAPICallInterface;
                                        th2 = th;
                                    }
                                } else {
                                    hKDLDAPICallInterface.onFailure(th.getMessage());
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    }
                    if (i3 == 3) {
                        hKDLDAPICallInterface4 = (HKDLDAPICallInterface) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        hKDLDAPICallInterface4.onSuccess("success");
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        hKDLProfileWebServices = HKDLProfileWebServices.this;
                        hKDLDAPICallInterface = this.$apiInterface;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            if (th instanceof SessionExpiredError) {
                                HKDLProfileWebServices.signOut$default(hKDLProfileWebServices, null, 1, null);
                                hKDLDAPICallInterface.onFailure(((SessionExpiredError) th).getErrorMessage());
                            } else if (th instanceof GenericError) {
                                hKDLDAPICallInterface.onFailure(((GenericError) th).getErrorMessage());
                            } else {
                                if (th instanceof TokenMigrationError) {
                                    webLoginUseCase = hKDLProfileWebServices.getWebLoginUseCase();
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.L$1 = obj2;
                                    this.L$2 = hKDLDAPICallInterface;
                                    this.L$3 = th;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.I$0 = 0;
                                    this.label = 4;
                                    if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                        hKDLDAPICallInterface2 = hKDLDAPICallInterface;
                                        th2 = th;
                                    }
                                    return coroutine_suspended;
                                }
                                hKDLDAPICallInterface.onFailure(th.getMessage());
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = (Throwable) this.L$3;
                    hKDLDAPICallInterface2 = (HKDLDAPICallInterface) this.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                hKDLDAPICallInterface2.onFailure(((TokenMigrationError) th2).getMessage());
                return Unit.INSTANCE;
                String str2 = (String) objFetchReturnUrl;
                WebLoginUseCase webLoginUseCase4 = hKDLProfileWebServices2.getWebLoginUseCase();
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                this.L$1 = hKDLProfileWebServices2;
                this.L$2 = hKDLDAPICallInterface3;
                this.L$3 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$4 = SpillingKt.nullOutSpilledVariable(standardRegex);
                this.L$5 = SpillingKt.nullOutSpilledVariable(str2);
                this.I$0 = i;
                this.label = 2;
                if (webLoginUseCase4.tokenMigration(str2, this) != coroutine_suspended) {
                    i2 = i;
                    str = str2;
                    p0Var2 = p0Var;
                    hKDLDAPICallInterface4 = hKDLDAPICallInterface3;
                    hKDLProfileWebServices3 = hKDLProfileWebServices2;
                    webLoginUseCase2 = hKDLProfileWebServices3.getWebLoginUseCase();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                    this.L$1 = hKDLDAPICallInterface4;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(standardRegex);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$5 = null;
                    this.I$0 = i2;
                    this.label = 3;
                    if (webLoginUseCase2.getHKDLUserProfile(this) == coroutine_suspended) {
                        hKDLDAPICallInterface4.onSuccess("success");
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        hKDLProfileWebServices = HKDLProfileWebServices.this;
                        hKDLDAPICallInterface = this.$apiInterface;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            if (th instanceof SessionExpiredError) {
                                HKDLProfileWebServices.signOut$default(hKDLProfileWebServices, null, 1, null);
                                hKDLDAPICallInterface.onFailure(((SessionExpiredError) th).getErrorMessage());
                            } else if (th instanceof GenericError) {
                                hKDLDAPICallInterface.onFailure(((GenericError) th).getErrorMessage());
                            } else if (th instanceof TokenMigrationError) {
                                webLoginUseCase = hKDLProfileWebServices.getWebLoginUseCase();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.L$1 = obj2;
                                this.L$2 = hKDLDAPICallInterface;
                                this.L$3 = th;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.I$0 = 0;
                                this.label = 4;
                                if (webLoginUseCase.cleanOldToken(this) != coroutine_suspended) {
                                    hKDLDAPICallInterface2 = hKDLDAPICallInterface;
                                    th2 = th;
                                    hKDLDAPICallInterface2.onFailure(((TokenMigrationError) th2).getMessage());
                                }
                            } else {
                                hKDLDAPICallInterface.onFailure(th.getMessage());
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.webview.HKDLProfileWebServices$onResume$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/disney/hkdlprofile/webview/HKDLProfileWebServices$onResume$2", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "onMessage", "", "commandName", "", "data", "onError", "cause", "", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass2 extends CallbackHandler<Object> {
        AnonymousClass2() {
        }

        public void onError(String commandName, Throwable cause) {
            Intrinsics.checkNotNullParameter(commandName, "commandName");
            Intrinsics.checkNotNullParameter(cause, "cause");
            Companion companion = HKDLProfileWebServices.INSTANCE;
            super.onError(commandName, cause);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity, com.disney.hkdlprofile.webview.HKDLProfileWebServices] */
        public void onMessage(String commandName, Object data) {
            Intrinsics.checkNotNullParameter(commandName, "commandName");
            Companion companion = HKDLProfileWebServices.INSTANCE;
            StringBuilder sb = new StringBuilder();
            sb.append("onMessage: ");
            sb.append(commandName);
            super.onMessage(commandName, data);
            final ?? r2 = HKDLProfileWebServices.this;
            r2.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.webview.n
                @Override // java.lang.Runnable
                public final void run() {
                    HKDLProfileWebServices.onCloseButtonClicked$default(r2, false, 1, null);
                }
            });
        }
    }

    @Inject
    public HKDLProfileWebServices() {
        final long j = 1000;
        this.myCountDownTimer = new CountDownTimer(j) { // from class: com.disney.hkdlprofile.webview.HKDLProfileWebServices$myCountDownTimer$1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                cancel();
                HKDLProfileUtils.showGeneralApiErrorMsnManualDismiss(this.this$0.getMyActivity());
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }
        };
    }

    private final void checkConnection() {
        if (getReachabilityMonitor() == null || getReachabilityMonitor().r().b()) {
            return;
        }
        HKDLProfileUtils.showWeakConnectionDialog(this.myActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final HybridCoordinator coordinator_delegate$lambda$0(HKDLProfileWebServices hKDLProfileWebServices) {
        return HybridFactory.makeCoordinator(hKDLProfileWebServices, hKDLProfileWebServices.updatedConfig, CollectionsKt.listOf(new Class[]{HKDLLoginPlugin.class, DeeplinkWhitelistPlugin.class}), hKDLProfileWebServices.setCookies(), new HKDLProfileUtils().getDeviceDataForLoginParamHashMap(hKDLProfileWebServices.getBaseContext()));
    }

    @JvmStatic
    public static final NavigationEntry<?> createNavigationEntry(Context context, String str, LightBoxNavigationEntry lightBoxNavigationEntry) {
        return INSTANCE.createNavigationEntry(context, str, lightBoxNavigationEntry);
    }

    private final String determineSignInRedirectLink(String loginAndRedirectUrlFromServer, ProfileWebViewEntryPoint profileWebViewEntryPoint) {
        if (ya.m.b(loginAndRedirectUrlFromServer)) {
            return loginAndRedirectUrlFromServer;
        }
        if (profileWebViewEntryPoint != null) {
            return profileWebViewEntryPoint.getPath();
        }
        return null;
    }

    private final HybridCoordinator getCoordinator() {
        return (HybridCoordinator) this.coordinator.getValue();
    }

    private final Map<String, Object> getDataMapFromWebMessage(String data) {
        Object obj = ((Map) GsonInstrumentation.fromJson(new Gson(), data, new com.google.common.reflect.f<Map<String, ? extends Object>>() { // from class: com.disney.hkdlprofile.webview.HKDLProfileWebServices$getDataMapFromWebMessage$typeToken$1
        }.getType())).get("data");
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @JvmStatic
    public static final Intent getIntent(Context context) {
        return INSTANCE.getIntent(context);
    }

    @JvmStatic
    public static final Intent getIntentForCustomURL(Activity activity, String str, boolean z, String str2) {
        return INSTANCE.getIntentForCustomURL(activity, str, z, str2);
    }

    @JvmStatic
    public static final Intent getIntentForLoadHTMLWeb(Activity activity, String str, boolean z, String str2) {
        return INSTANCE.getIntentForLoadHTMLWeb(activity, str, z, str2);
    }

    private final String getLoginPluginCommandName(String commandName) {
        return "HKDLLoginPlugin." + commandName;
    }

    private final String getWebMessageDataString(Map<String, ? extends Object> sourceDataMap, String dataName, Pair<String, ? extends Object> additionalDataMap) {
        Object message;
        try {
            Result.Companion companion = Result.Companion;
            Object obj = sourceDataMap.get(dataName);
            Map map = obj instanceof Map ? (Map) obj : null;
            Object objEmptyMap = map != null ? map.get(WEB_MESSAGE_PARAM_CALLBACK_DATA) : null;
            if (objEmptyMap == null) {
                objEmptyMap = MapsKt.emptyMap();
            }
            Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(WEB_MESSAGE_PARAM_CALLBACK_DATA, objEmptyMap)});
            if (additionalDataMap != null) {
                mapMutableMapOf.put((String) additionalDataMap.component1(), additionalDataMap.component2());
            }
            message = Result.constructor-impl(JSONObjectInstrumentation.toString(new JSONObject(MapsKt.mapOf(TuplesKt.to("data", mapMutableMapOf)))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            message = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(message);
        if (th2 != null) {
            th2.getMessage();
            message = th2.getMessage();
            if (message == null) {
                message = "";
            }
        }
        return (String) message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ String getWebMessageDataString$default(HKDLProfileWebServices hKDLProfileWebServices, Map map, String str, Pair pair, int i, Object obj) {
        if ((i & 4) != 0) {
            pair = null;
        }
        return hKDLProfileWebServices.getWebMessageDataString(map, str, pair);
    }

    private final String getWebMessageErrorDataString(String errorCode, String errorDescription) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("data", MapsKt.emptyMap()), TuplesKt.to("errorCode", errorCode), TuplesKt.to(WEB_MESSAGE_PARAM_ERROR_DESCRIPTION, errorDescription)}).toString();
    }

    static /* synthetic */ String getWebMessageErrorDataString$default(HKDLProfileWebServices hKDLProfileWebServices, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = WEB_MESSAGE_PARAM_VALUE_BAD_REQUEST;
        }
        if ((i & 2) != 0) {
            str2 = WEB_MESSAGE_PARAM_VALUE_SOMETHING_WENT_WRONG;
        }
        return hKDLProfileWebServices.getWebMessageErrorDataString(str, str2);
    }

    private final Unit getWebViewLifeCycle() {
        HybridCoordinator coordinator = getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        coordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(new WebViewLifecyclePluginActivity() { // from class: com.disney.hkdlprofile.webview.HKDLProfileWebServices$webViewLifeCycle$1
            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            protected void loadURLForWebViewLifeCycle(String entryPointID2) {
                Intrinsics.checkNotNullParameter(entryPointID2, "entryPointID");
                super.loadURLForWebViewLifeCycle(entryPointID2);
            }

            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            public void onCancel(WebView webView, int cancelType, String url) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url, "url");
                super.onCancel(webView, cancelType, url);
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
            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            protected void onCreate(Bundle savedInstanceState) {
                HKDLProfileWebServices hKDLProfileWebServices = this.this$0;
                hKDLProfileWebServices.hideWebView(hKDLProfileWebServices.getMyActivity());
                super.onCreate(savedInstanceState);
            }

            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            public void onDisabled() {
            }

            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
                Intrinsics.checkNotNullParameter(url, "url");
                if (StringsKt.equals(HKDLProfileWebServices.entryPt, "LOGIN", true)) {
                    HKDLProfileWebServices.signOut$default(this.this$0, null, 1, null);
                }
                HKDLProfileUtils.showGeneralApiErrorMsnManualDismiss(this.this$0.getMyActivity());
                super.onError(webView, errorType, errorCode, description, url);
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
            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            public void onFinish(WebView webView, String url) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url, "url");
                HKDLProfileWebServices hKDLProfileWebServices = this.this$0;
                hKDLProfileWebServices.showWebView(hKDLProfileWebServices.getMyActivity());
                super.onFinish(webView, url);
            }

            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            public void onLoading(WebView webView, int progressValue, String url) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url, "url");
                super.onLoading(webView, progressValue, url);
            }

            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            public void onReady(WebView webView, String jsonResponse, String url) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
                Intrinsics.checkNotNullParameter(url, "url");
                super.onReady(webView, jsonResponse, url);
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
            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            public void onStart(WebView webView, String url) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url, "url");
                HKDLProfileWebServices hKDLProfileWebServices = this.this$0;
                hKDLProfileWebServices.hideWebView(hKDLProfileWebServices.getMyActivity());
                super.onStart(webView, url);
            }

            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            public void onTimeout(WebView webView, int timeoutType, String description, String url) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
                Intrinsics.checkNotNullParameter(url, "url");
                super.onTimeout(webView, timeoutType, description, url);
            }

            @Override // com.disney.hkdlprofile.WebViewLifecyclePluginActivity
            protected void setupEntryPointIDSpinner() {
                super.setupEntryPointIDSpinner();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideWebView$lambda$0(HKDLProfileWebServices hKDLProfileWebServices) {
        Loader loader = hKDLProfileWebServices.progressLoader;
        if (loader != null) {
            loader.setVisibility(0);
        }
        hKDLProfileWebServices.myCountDownTimer.cancel();
        hKDLProfileWebServices.myCountDownTimer.start();
    }

    @JvmStatic
    public static final boolean isLoggedIn(Context context) {
        return INSTANCE.isLoggedIn(context);
    }

    private final void loadCustomURLForWebViewLifeCycle(String customPath) {
        HybridCoordinator coordinator = getCoordinator();
        if (coordinator != null) {
            HashMap map = new HashMap();
            map.put("webviewURL", customPath);
            coordinator.getCurrentEntryPointConfig().setStartUrl(customPath);
            coordinator.load(ENTRY_POINT_WEB_VIEW, map);
        }
    }

    private final void onAdjustBrightness(final Map<String, ? extends Object> data) {
        getCoordinator().getHybridFragment().webView.postDelayed(new Runnable() { // from class: com.disney.hkdlprofile.webview.f
            @Override // java.lang.Runnable
            public final void run() {
                HKDLProfileWebServices.onAdjustBrightness$lambda$0(data, this);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onAdjustBrightness$lambda$0(Map map, HKDLProfileWebServices hKDLProfileWebServices) {
        Object obj = map != null ? map.get(WEB_MESSAGE_PARAM_SET_BRIGHTNESS) : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        Object obj2 = map != null ? map.get("value") : null;
        Double d = obj2 instanceof Double ? (Double) obj2 : null;
        hKDLProfileWebServices.expectedBrightness = d != null ? Float.valueOf((float) d.doubleValue()) : null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            hKDLProfileWebServices.previousBrightness = Float.valueOf(ActivityExtKt.getCurrentBrightness(hKDLProfileWebServices));
            Float f = hKDLProfileWebServices.expectedBrightness;
            ActivityExtKt.setScreenBrightness(hKDLProfileWebServices, f != null ? f.floatValue() : 1.0f);
        } else {
            hKDLProfileWebServices.expectedBrightness = null;
            Float f2 = hKDLProfileWebServices.previousBrightness;
            if (f2 != null) {
                ActivityExtKt.setScreenBrightness(hKDLProfileWebServices, f2.floatValue());
            }
            hKDLProfileWebServices.previousBrightness = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCloseButtonClicked(boolean showDialog) {
        if (showDialog) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.TWDCAlertDialogTheme);
            builder.setTitle(ViewKt.localize(this, "pop_up_exit_session_title")).setMessage(ViewKt.localize(this, "pop_up_exit_session_content")).setPositiveButton(ViewKt.localize(this, "pop_up_exit_session_quit_button"), new DialogInterface.OnClickListener() { // from class: com.disney.hkdlprofile.webview.k
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    HKDLProfileWebServices.onCloseButtonClicked$lambda$0(this.a, dialogInterface, i);
                }
            }).setNegativeButton(ViewKt.localize(this, "generic_cancel"), new DialogInterface.OnClickListener() { // from class: com.disney.hkdlprofile.webview.l
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    HKDLProfileWebServices.onCloseButtonClicked$lambda$1(dialogInterface, i);
                }
            });
            final AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.hkdlprofile.webview.m
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    HKDLProfileWebServices.onCloseButtonClicked$lambda$2(alertDialogCreate, dialogInterface);
                }
            });
            alertDialogCreate.show();
            return;
        }
        i70.a aVar = this.myActivity;
        Intrinsics.checkNotNull(aVar);
        if (aVar.isDestroyed()) {
            return;
        }
        com.disney.wdpro.commons.d dVar = this.myActivity;
        Intrinsics.checkNotNull(dVar);
        dVar.onBackPressed();
        HybridLoginResultListener hybridLoginResultListener = resultListener;
        if (hybridLoginResultListener != null) {
            Intrinsics.checkNotNull(hybridLoginResultListener);
            hybridLoginResultListener.onHybridLoginResult(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void onCloseButtonClicked$default(HKDLProfileWebServices hKDLProfileWebServices, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        hKDLProfileWebServices.onCloseButtonClicked(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCloseButtonClicked$lambda$0(HKDLProfileWebServices hKDLProfileWebServices, DialogInterface dialogInterface, int i) {
        i70.a aVar = hKDLProfileWebServices.myActivity;
        Intrinsics.checkNotNull(aVar);
        if (aVar.isDestroyed()) {
            return;
        }
        com.disney.wdpro.commons.d dVar = hKDLProfileWebServices.myActivity;
        Intrinsics.checkNotNull(dVar);
        dVar.onBackPressed();
        HybridLoginResultListener hybridLoginResultListener = resultListener;
        if (hybridLoginResultListener != null) {
            Intrinsics.checkNotNull(hybridLoginResultListener);
            hybridLoginResultListener.onHybridLoginResult(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCloseButtonClicked$lambda$1(DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCloseButtonClicked$lambda$2(AlertDialog alertDialog, DialogInterface dialogInterface) {
        alertDialog.getButton(-2).setContentDescription(AutomationID.CANCEL_BTN.getValue());
        alertDialog.getButton(-1).setContentDescription(AutomationID.LEAVE_BTN.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onTriggerScanner(Map<String, ? extends Object> data) {
        Object obj = data != null ? data.get(WEB_MESSAGE_PARAM_REGEX) : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        g.b<Intent> bVar = this.scannerTicketActivityResult;
        Intent intent = new Intent(getBaseContext(), (Class<?>) ScannerTicketActivity.class);
        intent.putExtra("BUNDLE_KEY_REGEX", str);
        bVar.a(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onTriggerSelfieCamera() {
        this.selfieActivityResult.a(new Intent(getBaseContext(), (Class<?>) SelfieActivity.class));
    }

    private final void routeToWebViewEntry(ProfileWebViewEntryPoint profileWebViewEntryPoint) {
        if (this.hasCreated) {
            return;
        }
        this.hasCreated = true;
        if (profileWebViewEntryPoint == null) {
            getCoordinator().load(entryPointID, MapsKt.emptyMap());
        } else {
            loadCustomURLForWebViewLifeCycle(profileWebViewEntryPoint.getPath());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scannerTicketActivityResult$lambda$0(HKDLProfileWebServices hKDLProfileWebServices, ActivityResult activityResult) {
        Bundle extras;
        String[] stringArray;
        Intrinsics.checkNotNullParameter(activityResult, "it");
        Map<String, ? extends Object> map = hKDLProfileWebServices.scannerData;
        if (map == null) {
            return;
        }
        switch (activityResult.b()) {
            case 10001:
                hKDLProfileWebServices.sendWebMessage(WEB_MESSAGE_PARAM_CLOSE_BTN_CLICKED, getWebMessageDataString$default(hKDLProfileWebServices, map, WEB_MESSAGE_PARAM_CLOSE_BTN_CLICKED, null, 4, null));
                break;
            case 10002:
                try {
                    Result.Companion companion = Result.Companion;
                    Intent intentA = activityResult.a();
                    List list = (intentA == null || (extras = intentA.getExtras()) == null || (stringArray = extras.getStringArray("BUNDLE_KEY_QR_CODE")) == null) ? null : ArraysKt.toList(stringArray);
                    List list2 = list;
                    if (list2 != null && !list2.isEmpty()) {
                        hKDLProfileWebServices.sendWebMessage(WEB_MESSAGE_PARAM_SCANNED, hKDLProfileWebServices.getWebMessageDataString(map, WEB_MESSAGE_PARAM_SCANNED, TuplesKt.to(WEB_MESSAGE_PARAM_SCANNED_VALUE, list)));
                        Result.constructor-impl(Unit.INSTANCE);
                    }
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                    return;
                }
                break;
            case 10003:
                hKDLProfileWebServices.sendWebMessage(WEB_MESSAGE_PARAM_MANUAL_INPUT_BTN_CLICKED, getWebMessageDataString$default(hKDLProfileWebServices, map, WEB_MESSAGE_PARAM_MANUAL_INPUT_BTN_CLICKED, null, 4, null));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selfieActivityResult$lambda$0(HKDLProfileWebServices hKDLProfileWebServices, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        Map<String, ? extends Object> map = hKDLProfileWebServices.selfieData;
        if (map == null) {
            return;
        }
        int iB = activityResult.b();
        if (iB == 10001) {
            hKDLProfileWebServices.sendWebMessage(WEB_MESSAGE_PARAM_CLOSE_BTN_CLICKED, getWebMessageDataString$default(hKDLProfileWebServices, map, WEB_MESSAGE_PARAM_CLOSE_BTN_CLICKED, null, 4, null));
            return;
        }
        if (iB != 10002) {
            return;
        }
        Intent intentA = activityResult.a();
        String stringExtra = intentA != null ? intentA.getStringExtra("IMAGE") : null;
        if (stringExtra == null) {
            return;
        }
        hKDLProfileWebServices.sendWebMessage(WEB_MESSAGE_PARAM_IMAGE_TAKEN, hKDLProfileWebServices.getWebMessageDataString(map, WEB_MESSAGE_PARAM_IMAGE_TAKEN, TuplesKt.to(WEB_MESSAGE_PARAM_IMAGE, stringExtra)));
    }

    private final void sendErrorMessage(String webCommandName) {
        sendWebMessage(webCommandName, getWebMessageErrorDataString$default(this, null, null, 3, null));
    }

    private final void sendWebMessage(String webCommandName, String dataString) {
        try {
            Result.Companion companion = Result.Companion;
            Plugin plugin = getCoordinator().getPlugin(HKDLLoginPlugin.ID);
            Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.hkdlprofile.rahybrid.HKDLLoginPlugin");
            ((HKDLLoginPlugin) plugin).sendMessage(webCommandName, dataString);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void setAutomatedTestingTag() {
        if (entryPt == null) {
            return;
        }
        ((TextView) findViewById(R.id.toolbar_title)).setContentDescription("Pro_navBar");
        Toolbar toolbar = this.toolbar;
        if (toolbar != null) {
            toolbar.setNavigationContentDescription("Pro_btnClose");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final List<HttpCookie> setCookies() throws NoWhenBranchMatchedException {
        String portalToken;
        ArrayList arrayList = new ArrayList();
        Boolean boolIsLoggedIn = HKDLProfileUtils.isLoggedIn(this);
        if (Intrinsics.areEqual(boolIsLoggedIn, Boolean.TRUE)) {
            portalToken = HKDLProfileUtils.getPortalToken(this.myActivity);
        } else {
            if (!Intrinsics.areEqual(boolIsLoggedIn, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            portalToken = "";
        }
        if (portalToken != null && portalToken.length() != 0) {
            arrayList.add(new HttpCookie("__p", portalToken));
        }
        arrayList.add(new HttpCookie(HKDLProfileConstants.APIConstants.Cookie.COOKIES_KEY_HYBRID_NAV_BAR, HKDLProfileConstants.APIConstants.Cookie.HIDE_HYBRID_NAV_BAR));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPageTitle$lambda$0(HKDLProfileWebServices hKDLProfileWebServices, String str) {
        String strLocalize;
        Context context;
        TextView textView = hKDLProfileWebServices.textView;
        if (textView != null) {
            if (textView == null || (context = textView.getContext()) == null) {
                strLocalize = null;
            } else {
                Intrinsics.checkNotNull(str);
                strLocalize = ViewKt.localize(context, str);
            }
            textView.setText(strLocalize);
        }
    }

    @SuppressLint({"SetTextI18n"})
    private final void setupToolbar() {
        TextView textView;
        AppBarLayout appBarLayoutFindViewById = findViewById(R.id.header_container);
        Toolbar toolbarFindViewById = findViewById(R.id.toolbar);
        this.toolbar = toolbarFindViewById;
        if (toolbarFindViewById != null) {
            toolbarFindViewById.setBackgroundColor(-1);
        }
        this.textView = (TextView) findViewById(R.id.toolbar_title);
        Toolbar toolbar = this.toolbar;
        if (toolbar != null) {
            toolbar.setBackgroundColor(-1);
        }
        appBarLayoutFindViewById.setVisibility(0);
        if (this.textView != null) {
            if (StringsKt.equals$default(entryPt, "HOWTOPLAY_ENTRY", false, 2, (Object) null)) {
                TextView textView2 = this.textView;
                if (textView2 != null) {
                    textView2.setText("");
                }
            } else {
                TextView textView3 = this.textView;
                if (textView3 != null) {
                    textView3.setText("");
                }
            }
            if ((StringsKt.equals(entryPt, "CUSTOM_ENTRY", true) || StringsKt.equals(entryPt, "HKDL_LOAD_HTML_WEB_ENTRY", true)) && (textView = this.textView) != null) {
                textView.setText(headerToolbarTitle);
            }
        }
        showDismissNavigation();
        Toolbar toolbar2 = this.toolbar;
        if (toolbar2 != null) {
            toolbar2.setNavigationContentDescription(getResources().getString(R.string.close_button));
        }
        Toolbar toolbar3 = this.toolbar;
        if (toolbar3 != null) {
            toolbar3.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlprofile.webview.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.onCloseButtonClicked(true);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWebView$lambda$0(HKDLProfileWebServices hKDLProfileWebServices) {
        hKDLProfileWebServices.myCountDownTimer.cancel();
        Loader loader = hKDLProfileWebServices.progressLoader;
        if (loader != null) {
            loader.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void signInActivityResult$lambda$0(HKDLProfileWebServices hKDLProfileWebServices, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "o");
        hKDLProfileWebServices.isLoginStarted = false;
        if (activityResult.b() != -1) {
            hKDLProfileWebServices.finish();
            return;
        }
        hKDLProfileWebServices.getCoordinator().getCookiePlugin().setCookies(hKDLProfileWebServices.setCookies());
        String strDetermineSignInRedirectLink = hKDLProfileWebServices.determineSignInRedirectLink(hKDLProfileWebServices.loginStatusMessageReturnUrl, hKDLProfileWebServices.profileWebViewEntryPoint);
        if (strDetermineSignInRedirectLink != null) {
            hKDLProfileWebServices.loadCustomURLForWebViewLifeCycle(strDetermineSignInRedirectLink);
        } else {
            hKDLProfileWebServices.getCoordinator().load(entryPointID, MapsKt.emptyMap());
        }
    }

    public static /* synthetic */ void signOut$default(HKDLProfileWebServices hKDLProfileWebServices, HKDLDAPICallInterface hKDLDAPICallInterface, int i, Object obj) {
        if ((i & 1) != 0) {
            hKDLDAPICallInterface = null;
        }
        hKDLProfileWebServices.signOut(hKDLDAPICallInterface);
    }

    private final void triggerLogoutDataEvent(Context context) {
        getLightBoxSessionManager().triggerLogoutDataEvent(null);
    }

    public final Map<String, Object> getAdjustBrightnessData() {
        return this.adjustBrightnessData;
    }

    public final ProfileApiService getApiService() {
        ProfileApiService profileApiService = this.apiService;
        if (profileApiService != null) {
            return profileApiService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("apiService");
        return null;
    }

    public final HKDLCommonResourceManager getCommonResourceManager() {
        HKDLCommonResourceManager hKDLCommonResourceManager = this.commonResourceManager;
        if (hKDLCommonResourceManager != null) {
            return hKDLCommonResourceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonResourceManager");
        return null;
    }

    public final long getDiff() {
        return this.diff;
    }

    public final Float getExpectedBrightness() {
        return this.expectedBrightness;
    }

    public final void getHKDLUserProfile(HKDLDAPICallInterface apiInterface) {
        Intrinsics.checkNotNullParameter(apiInterface, "apiInterface");
        kotlinx.coroutines.i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new AnonymousClass1(apiInterface, null), 3, (Object) null);
    }

    public final HKDLProfileEnvironment getHkdlProfileEnvironment() {
        HKDLProfileEnvironment hKDLProfileEnvironment = this.hkdlProfileEnvironment;
        if (hKDLProfileEnvironment != null) {
            return hKDLProfileEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hkdlProfileEnvironment");
        return null;
    }

    public final LightBoxSessionManager getLightBoxSessionManager() {
        LightBoxSessionManager lightBoxSessionManager = this.lightBoxSessionManager;
        if (lightBoxSessionManager != null) {
            return lightBoxSessionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lightBoxSessionManager");
        return null;
    }

    public final String getLoginStatusMessageReturnUrl() {
        return this.loginStatusMessageReturnUrl;
    }

    public final com.disney.wdpro.commons.d getMyActivity() {
        return this.myActivity;
    }

    public final FrameLayout getMyBottomNavigationBarFrame() {
        return this.myBottomNavigationBarFrame;
    }

    public final Float getPreviousBrightness() {
        return this.previousBrightness;
    }

    public final ProfileUseCase getProfileUseCase() {
        ProfileUseCase profileUseCase = this.profileUseCase;
        if (profileUseCase != null) {
            return profileUseCase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileUseCase");
        return null;
    }

    public final ProfileWebViewEntryPoint getProfileWebViewEntryPoint() {
        return this.profileWebViewEntryPoint;
    }

    public final Loader getProgressLoader() {
        return this.progressLoader;
    }

    public final v getReachabilityMonitor() {
        v vVar = this.reachabilityMonitor;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
        return null;
    }

    public final Map<String, Object> getScannerData() {
        return this.scannerData;
    }

    public final Map<String, Object> getSelfieData() {
        return this.selfieData;
    }

    public final TextView getTextView() {
        return this.textView;
    }

    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public final HybridWebConfig getUpdatedConfig() {
        return this.updatedConfig;
    }

    public final WebLoginUseCase getWebLoginUseCase() {
        WebLoginUseCase webLoginUseCase = this.webLoginUseCase;
        if (webLoginUseCase != null) {
            return webLoginUseCase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webLoginUseCase");
        return null;
    }

    public final FrameLayout getWebMessagingExample() {
        return this.webMessagingExample;
    }

    public final void hideWebView(Context context) {
        Activity activity = (Activity) context;
        Intrinsics.checkNotNull(activity);
        activity.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.webview.b
            @Override // java.lang.Runnable
            public final void run() {
                HKDLProfileWebServices.hideWebView$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: renamed from: isLoginStarted, reason: from getter */
    public final boolean getIsLoginStarted() {
        return this.isLoginStarted;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        WebStorage.getInstance().deleteAllData();
        getWindow().setFlags(8192, 8192);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.hkdl_profile_webview);
        this.myActivity = this;
        checkConnection();
        this.progressLoader = findViewById(R.id.native_loader);
        this.myBottomNavigationBarFrame = (FrameLayout) findViewById(R.id.tabContainer);
        this.webMessagingExample = (FrameLayout) findViewById(R.id.web_messaging_example);
        FrameLayout frameLayout = this.myBottomNavigationBarFrame;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            if (extras.getString(HKDLProfileConstants.BUNDLE_KEY) != null) {
                entryPt = extras.getString(HKDLProfileConstants.BUNDLE_KEY);
            }
            if (extras.get(HKDLProfileConstants.BUNDLE_KEY_PROFILE_WEB_VIEW_ENTRY_POINT) != null) {
                this.profileWebViewEntryPoint = (ProfileWebViewEntryPoint) getIntent().getParcelableExtra(HKDLProfileConstants.BUNDLE_KEY_PROFILE_WEB_VIEW_ENTRY_POINT);
            }
        } else if (entryPt == null) {
            entryPt = "";
        }
        if (entryPt == null) {
            entryPt = "";
        }
        if (StringsKt.equals(entryPt, "PROFILE", true)) {
            overridePendingTransition(R.anim.slide_in_from_right, android.R.anim.fade_out);
        } else {
            overridePendingTransition(R.anim.pull_up_from_bottom, R.anim.do_nothing);
        }
        HybridWebConfig hybridWebConfig = HKDLProfileUtils.getHybridWebConfig(entryPt, this, this.analyticsHelper);
        Intrinsics.checkNotNullExpressionValue(hybridWebConfig, "getHybridWebConfig(...)");
        this.updatedConfig = hybridWebConfig;
        getWebViewLifeCycle();
        Plugin plugin = getCoordinator().getPlugin(HKDLLoginPlugin.ID);
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.hkdlprofile.rahybrid.HKDLLoginPlugin");
        ((HKDLLoginPlugin) plugin).myActivity = this;
        Plugin plugin2 = getCoordinator().getPlugin(HKDLLoginPlugin.ID);
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.hkdlprofile.rahybrid.HKDLLoginPlugin");
        ((HKDLLoginPlugin) plugin2).resultListener = this;
        Plugin plugin3 = getCoordinator().getPlugin(HKDLLoginPlugin.ID);
        Intrinsics.checkNotNull(plugin3, "null cannot be cast to non-null type com.disney.hkdlprofile.rahybrid.HKDLLoginPlugin");
        ((HKDLLoginPlugin) plugin3).webMessageListener = this;
        Plugin plugin4 = getCoordinator().getPlugin(DeeplinkWhitelistPlugin.ID);
        Intrinsics.checkNotNull(plugin4, "null cannot be cast to non-null type com.disney.hkdlprofile.rahybrid.DeeplinkWhitelistPlugin");
        ((DeeplinkWhitelistPlugin) plugin4).initAssignWebActivityReferenceInPlugin(this);
        getSupportFragmentManager().r().v(R.id.web_messaging_example, getCoordinator().getHybridFragment()).k();
        setupToolbar();
        setAutomatedTestingTag();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return true;
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        this.selfieData = null;
    }

    @Override // com.disney.hkdlprofile.apiHelper.HybridLoginResultListener
    public /* bridge */ /* synthetic */ void onHybridLoginResult(Boolean bool) {
        onHybridLoginResult(bool.booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return super/*android.app.Activity*/.onOptionsItemSelected(item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        Float f = this.previousBrightness;
        if (f != null) {
            ActivityExtKt.setScreenBrightness(this, f.floatValue());
        }
        if (StringsKt.equals(entryPt, "PROFILE", true)) {
            overridePendingTransition(android.R.anim.fade_in, R.anim.slide_out_to_right);
        } else {
            overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
        }
        setResult(-1, new Intent());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Bundle savedInstanceState, PersistableBundle persistentState) {
        super/*android.app.Activity*/.onRestoreInstanceState(savedInstanceState, persistentState);
        HybridCoordinator coordinator = getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        WebView webView = coordinator.getHybridFragment().getWebView();
        Intrinsics.checkNotNull(savedInstanceState);
        webView.restoreState(savedInstanceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        Float f = this.expectedBrightness;
        if (f != null) {
            ActivityExtKt.setScreenBrightness(this, f.floatValue());
        }
        HybridCoordinator coordinator = getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        HybridFragment hybridFragment = coordinator.getHybridFragment();
        hybridFragment.webView.getSettings().setCacheMode(2);
        routeToWebViewEntry(this.profileWebViewEntryPoint);
        hybridFragment.getInteractor().getNavigationInteractor().getWebViewBridge().addWebViewCustomHandler("disneyRAWebViewBridgeClose", new AnonymousClass2());
        if (StringsKt.equals(entryPt, "HKDL_LOAD_HTML_WEB_ENTRY", true)) {
            hybridFragment.getWebView().getSettings().setDomStorageEnabled(true);
            hybridFragment.getWebView().getSettings().setUseWideViewPort(true);
            hybridFragment.getWebView().getSettings().setLoadWithOverviewMode(true);
            hybridFragment.getWebView().getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
            hybridFragment.getWebView().loadData(HTML_DATA, "text/html", "UTF-8");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(outState);
        HybridCoordinator coordinator = getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        coordinator.getHybridFragment().getWebView().saveState(outState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super/*com.disney.wdpro.commons.d*/.onStart();
    }

    @Override // com.disney.hkdlprofile.rahybrid.HKDLLoginPlugin.HKDLLoginPluginWebMessageListener
    public void onWebMessage(String commandName, String data) {
        try {
            Result.Companion companion = Result.Companion;
            if (data == null) {
                return;
            }
            if (Intrinsics.areEqual(commandName, getLoginPluginCommandName(HKDLProfileConstants.APIConstants.ServerResponseKey.ON_TRIGGER_SELFIE_CAMERA))) {
                this.selfieData = getDataMapFromWebMessage(data);
                onTriggerSelfieCamera();
            } else if (Intrinsics.areEqual(commandName, getLoginPluginCommandName(HKDLProfileConstants.APIConstants.ServerResponseKey.ON_TRIGGER_SCANNER))) {
                Map<String, ? extends Object> dataMapFromWebMessage = getDataMapFromWebMessage(data);
                this.scannerData = dataMapFromWebMessage;
                onTriggerScanner(dataMapFromWebMessage);
            } else if (Intrinsics.areEqual(commandName, getLoginPluginCommandName(HKDLProfileConstants.APIConstants.ServerResponseKey.ON_TRIGGER_ADJUST_BRIGHTNESS))) {
                Map<String, ? extends Object> dataMapFromWebMessage2 = getDataMapFromWebMessage(data);
                this.adjustBrightnessData = dataMapFromWebMessage2;
                onAdjustBrightness(dataMapFromWebMessage2);
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void setAdjustBrightnessData(Map<String, ? extends Object> map) {
        this.adjustBrightnessData = map;
    }

    public final void setApiService(ProfileApiService profileApiService) {
        Intrinsics.checkNotNullParameter(profileApiService, "<set-?>");
        this.apiService = profileApiService;
    }

    public final void setBottomNavigationBarVisibility(int visibility) {
        FrameLayout frameLayout = this.myBottomNavigationBarFrame;
        if (frameLayout != null) {
            frameLayout.setVisibility(visibility);
        }
    }

    public final void setCommonResourceManager(HKDLCommonResourceManager hKDLCommonResourceManager) {
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "<set-?>");
        this.commonResourceManager = hKDLCommonResourceManager;
    }

    public final void setExpectedBrightness(Float f) {
        this.expectedBrightness = f;
    }

    public final void setHkdlProfileEnvironment(HKDLProfileEnvironment hKDLProfileEnvironment) {
        Intrinsics.checkNotNullParameter(hKDLProfileEnvironment, "<set-?>");
        this.hkdlProfileEnvironment = hKDLProfileEnvironment;
    }

    public final void setLightBoxSessionManager(LightBoxSessionManager lightBoxSessionManager) {
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "<set-?>");
        this.lightBoxSessionManager = lightBoxSessionManager;
    }

    public final void setLoginStarted(boolean z) {
        this.isLoginStarted = z;
    }

    public final void setLoginStatusMessageReturnUrl(String str) {
        this.loginStatusMessageReturnUrl = str;
    }

    public final void setMyActivity(com.disney.wdpro.commons.d dVar) {
        this.myActivity = dVar;
    }

    public final void setMyBottomNavigationBarFrame(FrameLayout frameLayout) {
        this.myBottomNavigationBarFrame = frameLayout;
    }

    public final void setNavigationDrawable(Drawable d) {
        Toolbar toolbar = this.toolbar;
        if (toolbar != null) {
            toolbar.setNavigationIcon(d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setPageTitle(final String key) {
        runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.webview.a
            @Override // java.lang.Runnable
            public final void run() {
                HKDLProfileWebServices.setPageTitle$lambda$0(this.a, key);
            }
        });
    }

    public final void setPreviousBrightness(Float f) {
        this.previousBrightness = f;
    }

    public final void setProfileUseCase(ProfileUseCase profileUseCase) {
        Intrinsics.checkNotNullParameter(profileUseCase, "<set-?>");
        this.profileUseCase = profileUseCase;
    }

    public final void setProfileWebViewEntryPoint(ProfileWebViewEntryPoint profileWebViewEntryPoint) {
        this.profileWebViewEntryPoint = profileWebViewEntryPoint;
    }

    public final void setProgressLoader(Loader loader) {
        this.progressLoader = loader;
    }

    public final void setReachabilityMonitor(v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "<set-?>");
        this.reachabilityMonitor = vVar;
    }

    public final void setScannerData(Map<String, ? extends Object> map) {
        this.scannerData = map;
    }

    public final void setSelfieData(Map<String, ? extends Object> map) {
        this.selfieData = map;
    }

    public final void setTextView(TextView textView) {
        this.textView = textView;
    }

    public final void setToolbar(Toolbar toolbar) {
        this.toolbar = toolbar;
    }

    public final void setUpdatedConfig(HybridWebConfig hybridWebConfig) {
        Intrinsics.checkNotNullParameter(hybridWebConfig, "<set-?>");
        this.updatedConfig = hybridWebConfig;
    }

    public final void setWebLoginUseCase(WebLoginUseCase webLoginUseCase) {
        Intrinsics.checkNotNullParameter(webLoginUseCase, "<set-?>");
        this.webLoginUseCase = webLoginUseCase;
    }

    public final void setWebMessagingExample(FrameLayout frameLayout) {
        this.webMessagingExample = frameLayout;
    }

    public final void showDismissNavigation() {
        setNavigationDrawable(getResources().getDrawable(R.drawable.x_toolbar_1x));
    }

    public final void showWebView(Context context) {
        Activity activity = (Activity) context;
        Intrinsics.checkNotNull(activity);
        activity.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.webview.e
            @Override // java.lang.Runnable
            public final void run() {
                HKDLProfileWebServices.showWebView$lambda$0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void signInNative(String returnUrl) {
        if (returnUrl == null || returnUrl.length() == 0) {
            finish();
        } else {
            if (this.isLoginStarted) {
                return;
            }
            this.isLoginStarted = true;
            Intent intent = new Intent((Context) this, (Class<?>) SignInActivity.class);
            this.loginStatusMessageReturnUrl = returnUrl;
            this.signInActivityResult.a(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void signOut(HKDLDAPICallInterface apiInterface) {
        HKDLProfileUtils.signOut(getBaseContext(), apiInterface);
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        triggerLogoutDataEvent(baseContext);
    }

    public final void triggerLoginDataEvent(String statusCode) {
        LightBoxSessionManager lightBoxSessionManager = getLightBoxSessionManager();
        Intrinsics.checkNotNull(lightBoxSessionManager);
        lightBoxSessionManager.triggerLoginDataEvent(statusCode, new Throwable());
        LightBoxNavigationEntry lightBoxNavigationEntry = myLightBoxNavigationEntry;
        if (lightBoxNavigationEntry != null) {
            Intrinsics.checkNotNull(lightBoxNavigationEntry);
            lightBoxNavigationEntry.getCallbacks().onSuccess();
        }
    }

    public final void triggerLoginErrorDataEvent(String statusCode, Activity myActivity) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(myActivity, "myActivity");
        if (Intrinsics.areEqual(statusCode, "ERROR_STATUS_GET_AVATAR_FAILED")) {
            myActivity.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.webview.c
                @Override // java.lang.Runnable
                public final void run() {
                    HKDLProfileWebServices.onCloseButtonClicked$default(this.a, false, 1, null);
                }
            });
        }
    }

    @JvmStatic
    public static final NavigationEntry<?> createNavigationEntry(Context context, String str, LightBoxNavigationEntry lightBoxNavigationEntry, HybridLoginResultListener hybridLoginResultListener) {
        return INSTANCE.createNavigationEntry(context, str, lightBoxNavigationEntry, hybridLoginResultListener);
    }

    public void onHybridLoginResult(boolean isSuccess) {
        HybridLoginResultListener hybridLoginResultListener = resultListener;
        if (hybridLoginResultListener != null) {
            Intrinsics.checkNotNull(hybridLoginResultListener);
            hybridLoginResultListener.onHybridLoginResult(Boolean.valueOf(isSuccess));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super/*android.app.Activity*/.onRestoreInstanceState(savedInstanceState);
        HybridCoordinator coordinator = getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        coordinator.getHybridFragment().getWebView().restoreState(savedInstanceState);
    }
}
