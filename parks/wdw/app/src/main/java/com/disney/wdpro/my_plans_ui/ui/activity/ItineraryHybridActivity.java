package com.disney.wdpro.my_plans_ui.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facilityui.util.y;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.databinding.ItineraryHybridActivityBinding;
import com.disney.wdpro.my_plans_ui.di.GenericViewModelFactory;
import com.disney.wdpro.my_plans_ui.ui.activity.plugin.ItineraryPlugin;
import com.disney.wdpro.my_plans_ui.ui.activity.plugin.ItineraryPluginListener;
import com.disney.wdpro.my_plans_ui.ui.activity.plugin.NavTitlePlugin;
import com.disney.wdpro.my_plans_ui.ui.activity.plugin.NavTitlePluginListener;
import com.disney.wdpro.my_plans_ui.ui.activity.plugin.OpenHybridPlugin;
import com.disney.wdpro.my_plans_ui.ui.activity.plugin.OpenHybridPluginListener;
import com.disney.wdpro.my_plans_ui.util.authentication.MyPlansLightboxUtils;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.support.activities.n;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.accesscontrol.AccessControlPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.io.Serializable;
import java.net.HttpCookie;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 ½\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002½\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001f2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u000bJ\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\b-\u0010.J#\u00102\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00101\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b2\u00103J#\u00106\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u00010/2\b\u00105\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b6\u00103J#\u00107\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u00010/2\b\u00105\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b7\u00103J\u001f\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u0002082\u0006\u00101\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010;J'\u0010=\u001a\u00020\f2\u0006\u00109\u001a\u0002082\u0006\u0010<\u001a\u00020$2\u0006\u00101\u001a\u00020\u0018H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\f2\u0006\u00109\u001a\u0002082\u0006\u00101\u001a\u00020\u0018H\u0016¢\u0006\u0004\b?\u0010;J'\u0010\u000f\u001a\u00020\f2\u0006\u00109\u001a\u0002082\u0006\u0010@\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u000f\u0010AJ'\u0010C\u001a\u00020\f2\u0006\u00109\u001a\u0002082\u0006\u0010B\u001a\u00020$2\u0006\u00101\u001a\u00020\u0018H\u0016¢\u0006\u0004\bC\u0010>J7\u0010#\u001a\u00020\f2\u0006\u00109\u001a\u0002082\u0006\u0010D\u001a\u00020$2\u0006\u0010E\u001a\u00020$2\u0006\u0010F\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0018H\u0016¢\u0006\u0004\b#\u0010GJ/\u0010I\u001a\u00020\f2\u0006\u00109\u001a\u0002082\u0006\u0010H\u001a\u00020$2\u0006\u0010F\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0018H\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\fH\u0016¢\u0006\u0004\bK\u0010\u000bJ\u000f\u0010L\u001a\u00020\fH\u0014¢\u0006\u0004\bL\u0010\u000bJ\u000f\u0010M\u001a\u00020\fH\u0014¢\u0006\u0004\bM\u0010\u000bJ\u000f\u0010N\u001a\u00020\fH\u0014¢\u0006\u0004\bN\u0010\u000bJ\u0019\u0010Q\u001a\u00020\f2\b\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bQ\u0010RJ7\u0010V\u001a\u00020\f2\u0006\u0010T\u001a\u00020S2\b\u0010U\u001a\u0004\u0018\u00010\u00182\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\bV\u0010WJ7\u0010Y\u001a\u00020\f2\u0006\u0010T\u001a\u00020S2\b\u0010X\u001a\u0004\u0018\u00010\u00182\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\bY\u0010WJ\u0017\u0010[\u001a\u00020\f2\u0006\u0010Z\u001a\u00020\u0018H\u0016¢\u0006\u0004\b[\u0010\u001bJ\u000f\u0010\\\u001a\u00020\fH\u0016¢\u0006\u0004\b\\\u0010\u000bJ\u000f\u0010]\u001a\u00020\fH\u0016¢\u0006\u0004\b]\u0010\u000bJ\u000f\u0010^\u001a\u00020\fH\u0016¢\u0006\u0004\b^\u0010\u000bJ\u0017\u0010_\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b_\u0010\u001bJ\u0017\u0010`\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b`\u0010\u001bJ\u0017\u0010a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\ba\u0010\u001bJ\u0017\u0010b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bb\u0010\u001bJ\u0017\u0010c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bc\u0010\u001bJ\u0017\u0010d\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bd\u0010\u001bJ\u0017\u0010g\u001a\u00020\f2\u0006\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\fH\u0016¢\u0006\u0004\bi\u0010\u000bR\u0016\u0010k\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010nR\u0016\u0010v\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010x\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010wR\u0016\u0010y\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010wR\u0016\u0010z\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010nR\u0016\u0010{\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010nR\u0016\u0010|\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010nR\u0016\u0010}\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010nR\u0016\u0010~\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010nR\u0016\u0010\u007f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010nR\u0018\u0010\u0080\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010nR\u0018\u0010\u0081\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010nR\u0018\u0010\u0082\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010nR\u0018\u0010\u0083\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010nR\u0018\u0010\u0084\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010nR\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u0088\u0001\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R*\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R*\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010 \u0001\u001a\u00030\u009f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R*\u0010§\u0001\u001a\u00030¦\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R1\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010\u00ad\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R!\u0010¹\u0001\u001a\u00030®\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R\u001e\u0010º\u0001\u001a\u00020$8\u0014X\u0094\u0004¢\u0006\u000f\n\u0006\bº\u0001\u0010»\u0001\u001a\u0005\b¼\u0001\u0010&¨\u0006¾\u0001"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/ItineraryHybridActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin$AccessControlPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/disney/wdpro/my_plans_ui/ui/activity/plugin/NavTitlePluginListener;", "Lcom/disney/wdpro/my_plans_ui/ui/activity/plugin/ItineraryPluginListener;", "Lcom/disney/wdpro/my_plans_ui/ui/activity/plugin/OpenHybridPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "", "setUpViewModel", "subscribeToWebClient", "onReady", "", "isVisible", "updateLoader", "(Z)V", "setUpHybridCoordinator", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getHybridWebConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "", "deepLink", "openLink", "(Ljava/lang/String;)V", "", "", "contextData", "", "processContext", "(Ljava/util/Map;)Ljava/util/Map;", "trackAnalytics", "onError", "", "getLayoutResourceId", "()I", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin;", "accessControlPlugin", ItineraryHybridActivity.URL_PARAM, "onIntentRequireOpeningForURL", "(Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin;Ljava/lang/String;)V", "p0", "p1", "onFailIntentWhitelistForURL", "onFailAccessWhitelistForURL", "Landroid/webkit/WebView;", "webView", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "jsonResponse", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "errorType", "errorCode", "description", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "onResume", "onPause", "onStop", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackState", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackAction", "onReceivedTrackActionData", ItineraryHybridActivity.TITlE_PARAM, "updateTitle", "clearCache", "enableSpinner", "disableSpinner", "unlockDoor", "olciCta", "olcoCta", "claimingCta", "chargeToRoomCta", "viewDetailsCta", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "onBackPressed", "Lcom/disney/wdpro/my_plans_ui/databinding/ItineraryHybridActivityBinding;", "binding", "Lcom/disney/wdpro/my_plans_ui/databinding/ItineraryHybridActivityBinding;", "pageTitle", "Ljava/lang/String;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "hybridCoordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/v;", "pageUrl", "hidePageTitle", "Z", "isPageLoadError", "isPageReady", "analyticsStateName", "exceptionMessage", "httpCookieName", "httpCookieValue", "accessControlPluginId", "hybridConfigId", "jwtCookieKey", "jwtCookieValue", "loginUrlRegExKey", "replaceReturnUrlKey", "replaceReturnUrlValue", "Lkotlinx/coroutines/f2;", "authRequestJob", "Lkotlinx/coroutines/f2;", "originalContext", "Landroid/content/Context;", "Lcom/disney/wdpro/my_plans_ui/ui/activity/ResortHybridEnvironment;", "resortHybridEnvironment", "Lcom/disney/wdpro/my_plans_ui/ui/activity/ResortHybridEnvironment;", "getResortHybridEnvironment", "()Lcom/disney/wdpro/my_plans_ui/ui/activity/ResortHybridEnvironment;", "setResortHybridEnvironment", "(Lcom/disney/wdpro/my_plans_ui/ui/activity/ResortHybridEnvironment;)V", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "getItineraryCacheApiClient", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "setItineraryCacheApiClient", "(Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;)V", "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/service/business/UserApiClient;", "getUserApiClient", "()Lcom/disney/wdpro/service/business/UserApiClient;", "setUserApiClient", "(Lcom/disney/wdpro/service/business/UserApiClient;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lx80/a;", "hybridLifecycleHandler", "Lx80/a;", "getHybridLifecycleHandler", "()Lx80/a;", "setHybridLifecycleHandler", "(Lx80/a;)V", "Lcom/disney/wdpro/my_plans_ui/di/GenericViewModelFactory;", "Lcom/disney/wdpro/my_plans_ui/ui/activity/ItineraryHybridViewModel;", "viewModelFactory", "Lcom/disney/wdpro/my_plans_ui/di/GenericViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/my_plans_ui/di/GenericViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/my_plans_ui/di/GenericViewModelFactory;)V", "itineraryHybridViewModel$delegate", "Lkotlin/Lazy;", "getItineraryHybridViewModel", "()Lcom/disney/wdpro/my_plans_ui/ui/activity/ItineraryHybridViewModel;", "itineraryHybridViewModel", "contentContainerId", "I", "getContentContainerId", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryHybridActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryHybridActivity.kt\ncom/disney/wdpro/my_plans_ui/ui/activity/ItineraryHybridActivity\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,527:1\n463#2:528\n413#2:529\n1252#3,4:530\n255#4:534\n*S KotlinDebug\n*F\n+ 1 ItineraryHybridActivity.kt\ncom/disney/wdpro/my_plans_ui/ui/activity/ItineraryHybridActivity\n*L\n408#1:528\n408#1:529\n408#1:530,4\n522#1:534\n*E\n"})
public final class ItineraryHybridActivity extends com.disney.wdpro.support.activities.f implements WebViewLifecyclePluginListener, AccessControlPlugin.AccessControlPluginListener, WebAnalyticsPluginListener, SSOPlugin.RequestTokenForSSOListener, NavTitlePluginListener, ItineraryPluginListener, OpenHybridPluginListener, SSOPlugin.GetOneIDAccessTokenForSSOListener {

    @NotNull
    public static final String ALL_QUERY_PARAMS = "params";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DEFAULT_TITLE = "";

    @NotNull
    public static final String ENTRY_ID = "access";

    @NotNull
    public static final String HIDE_TITLE_PARAM = "hideTitle";

    @NotNull
    public static final String TITlE_PARAM = "title";

    @NotNull
    public static final String URL_PARAM = "url";

    @Nullable
    private f2 authRequestJob;

    @Inject
    public AuthenticationManager authenticationManager;
    private ItineraryHybridActivityBinding binding;
    private boolean hidePageTitle;
    private HybridCoordinator hybridCoordinator;

    @Inject
    public x80.a hybridLifecycleHandler;
    private boolean isPageLoadError;
    private boolean isPageReady;

    @Inject
    public ItineraryCacheApiClient itineraryCacheApiClient;
    private Context originalContext;
    private String pageTitle;

    @Nullable
    private String pageUrl;
    private v reachabilityMonitor;

    @Inject
    public ResortHybridEnvironment resortHybridEnvironment;

    @Inject
    public UserApiClient userApiClient;

    @Inject
    public GenericViewModelFactory<ItineraryHybridViewModel> viewModelFactory;

    @NotNull
    private String analyticsStateName = "content/resorthybridpage";

    @NotNull
    private String exceptionMessage = "Unable to load the hybrid page, the activity couldn't get the page url.";

    @NotNull
    private String httpCookieName = "advancedFinder";

    @NotNull
    private String httpCookieValue = "true";

    @NotNull
    private String accessControlPluginId = "AccessControlPlugin";

    @NotNull
    private String hybridConfigId = "access-control";

    @NotNull
    private String jwtCookieKey = "jwtCookieName";

    @NotNull
    private String jwtCookieValue = "pep_jwt_token";

    @NotNull
    private String loginUrlRegExKey = "loginUrlRegEx";

    @NotNull
    private String replaceReturnUrlKey = "replaceReturnUrlKey";

    @NotNull
    private String replaceReturnUrlValue = "/login/?returnUrl=";

    /* JADX INFO: renamed from: itineraryHybridViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itineraryHybridViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.c
        public final Object invoke() {
            return ItineraryHybridActivity.itineraryHybridViewModel_delegate$lambda$0(this.a);
        }
    });
    private final int contentContainerId = R.id.container;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\"\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0012H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/ItineraryHybridActivity$Companion;", "", "<init>", "()V", "TITlE_PARAM", "", "HIDE_TITLE_PARAM", "ENTRY_ID", "DEFAULT_TITLE", "URL_PARAM", "ALL_QUERY_PARAMS", "createIntentForUrl", "Landroid/content/Intent;", "context", "Landroid/content/Context;", ItineraryHybridActivity.URL_PARAM, ItineraryHybridActivity.ALL_QUERY_PARAMS, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntentForUrl(@NotNull Context context, @NotNull String url, @NotNull HashMap<String, String> params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, ItineraryHybridActivity.URL_PARAM);
            Intrinsics.checkNotNullParameter(params, ItineraryHybridActivity.ALL_QUERY_PARAMS);
            Intent intent = new Intent(context, (Class<?>) ItineraryHybridActivity.class);
            intent.putExtra(ItineraryHybridActivity.URL_PARAM, url);
            intent.putExtra(ItineraryHybridActivity.ALL_QUERY_PARAMS, params);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity$subscribeToWebClient$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity$subscribeToWebClient$1", f = "ItineraryHybridActivity.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryHybridActivity.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<ItineraryHybridUiState> uiState = ItineraryHybridActivity.this.getItineraryHybridViewModel().getUiState();
                final ItineraryHybridActivity itineraryHybridActivity = ItineraryHybridActivity.this;
                po0.j jVar = new po0.j() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity.subscribeToWebClient.1.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ItineraryHybridUiState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object emit(ItineraryHybridUiState itineraryHybridUiState, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        if (!(itineraryHybridUiState instanceof ItineraryHybridUiState.Default)) {
                            if (!(itineraryHybridUiState instanceof ItineraryHybridUiState.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            itineraryHybridActivity.onError();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (uiState.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void chargeToRoomCta$lambda$0(DeepLinkNavigationEntry deepLinkNavigationEntry, ItineraryHybridActivity itineraryHybridActivity) {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) itineraryHybridActivity).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        MyPlansLightboxUtils.navigateHighTrust(deepLinkNavigationEntry, cVar, itineraryHybridActivity.getAuthenticationManager().getTrustLevel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void claimingCta$lambda$0(ItineraryHybridActivity itineraryHybridActivity, DeepLinkNavigationEntry deepLinkNavigationEntry) {
        ((com.disney.wdpro.commons.d) itineraryHybridActivity).navigator.o(deepLinkNavigationEntry);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForUrl(@NotNull Context context, @NotNull String str, @NotNull HashMap<String, String> map) {
        return INSTANCE.createIntentForUrl(context, str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HybridWebConfig getHybridWebConfig() {
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId(ENTRY_ID);
        entryPointsConfig.setStartUrl(this.pageUrl);
        entryPointsConfig.setRequiresSSO(true);
        PluginConfig pluginConfig = new PluginConfig();
        pluginConfig.setId(this.accessControlPluginId);
        PluginConfig pluginConfig2 = new PluginConfig("SSOPlugin", MapsKt.mapOf(new Pair[]{TuplesKt.to(this.jwtCookieKey, this.jwtCookieValue), TuplesKt.to(this.loginUrlRegExKey, getResortHybridEnvironment().getLoginUrlRegex()), TuplesKt.to(this.replaceReturnUrlKey, this.replaceReturnUrlValue)}));
        PluginConfig pluginConfig3 = new PluginConfig(NavTitlePlugin.ID, MapsKt.emptyMap());
        PluginConfig pluginConfig4 = new PluginConfig(ItineraryPlugin.ID, MapsKt.emptyMap());
        PluginConfig pluginConfig5 = new PluginConfig(OpenHybridPlugin.ID, MapsKt.emptyMap());
        y.a aVar = y.Companion;
        pluginConfig.setConfig(MapsKt.mapOf(new Pair[]{TuplesKt.to(ENTRY_ID, aVar.b(this)), TuplesKt.to("intent", aVar.c(this))}));
        hybridWebConfig.setId(this.hybridConfigId);
        hybridWebConfig.setEntryPoints(CollectionsKt.listOf(entryPointsConfig));
        hybridWebConfig.setPlugins(CollectionsKt.mutableListOf(new PluginConfig[]{pluginConfig2, pluginConfig, pluginConfig3, pluginConfig4, pluginConfig5}));
        x80.a hybridLifecycleHandler = getHybridLifecycleHandler();
        List plugins = hybridWebConfig.getPlugins();
        Intrinsics.checkNotNullExpressionValue(plugins, "getPlugins(...)");
        hybridLifecycleHandler.registerPluginConfigs(plugins);
        return hybridWebConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ItineraryHybridViewModel getItineraryHybridViewModel() {
        return (ItineraryHybridViewModel) this.itineraryHybridViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItineraryHybridViewModel itineraryHybridViewModel_delegate$lambda$0(ItineraryHybridActivity itineraryHybridActivity) {
        return (ItineraryHybridViewModel) new u1(itineraryHybridActivity, itineraryHybridActivity.getViewModelFactory()).a(ItineraryHybridViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void olciCta$lambda$0(ItineraryHybridActivity itineraryHybridActivity, DeepLinkNavigationEntry deepLinkNavigationEntry) {
        ((com.disney.wdpro.commons.d) itineraryHybridActivity).navigator.o(deepLinkNavigationEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void olcoCta$lambda$0(ItineraryHybridActivity itineraryHybridActivity, DeepLinkNavigationEntry deepLinkNavigationEntry) {
        ((com.disney.wdpro.commons.d) itineraryHybridActivity).navigator.o(deepLinkNavigationEntry);
    }

    private final void openLink(String deepLink) {
        if (deepLink != null) {
            ((com.disney.wdpro.commons.d) this).navigator.t(Uri.parse(deepLink)).navigate();
        }
    }

    private final Map<String, String> processContext(Map<String, Object> contextData) {
        if (contextData == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(contextData.size()));
        Iterator<T> it = contextData.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setUpHybridCoordinator() {
        List listListOf = CollectionsKt.listOf(new HttpCookie(this.httpCookieName, this.httpCookieValue));
        List listMutableListOf = CollectionsKt.mutableListOf(new Class[]{CookiePlugin.class, WebAnalyticsPlugin.class, SSOPlugin.class, NavTitlePlugin.class, ItineraryPlugin.class, OpenHybridPlugin.class});
        getHybridLifecycleHandler().registerPlugins(listMutableListOf);
        HybridWebConfig hybridWebConfig = getHybridWebConfig();
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, hybridWebConfig, listMutableListOf, listListOf);
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        this.hybridCoordinator = hybridCoordinatorMakeCoordinator;
        HybridCoordinator hybridCoordinator = null;
        if (hybridCoordinatorMakeCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
            hybridCoordinatorMakeCoordinator = null;
        }
        hybridCoordinatorMakeCoordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(new com.disney.wdpro.support.util.y(this, (String) null, this, 2, (DefaultConstructorMarker) null));
        HybridCoordinator hybridCoordinator2 = this.hybridCoordinator;
        if (hybridCoordinator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
            hybridCoordinator2 = null;
        }
        hybridCoordinator2.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        HybridCoordinator hybridCoordinator3 = this.hybridCoordinator;
        if (hybridCoordinator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
            hybridCoordinator3 = null;
        }
        AccessControlPlugin accessControlPlugin = hybridCoordinator3.getAccessControlPlugin();
        Intrinsics.checkNotNullExpressionValue(accessControlPlugin, "getAccessControlPlugin(...)");
        accessControlPlugin.setActivity(this);
        accessControlPlugin.setAccessControlPluginListener(this);
        HybridCoordinator hybridCoordinator4 = this.hybridCoordinator;
        if (hybridCoordinator4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
            hybridCoordinator4 = null;
        }
        SSOPlugin sSOPlugin = hybridCoordinator4.getSSOPlugin();
        sSOPlugin.setRequestTokenForSSOListener(this);
        sSOPlugin.setGetOneIdAccessTokenForSSOListener(this);
        HybridCoordinator hybridCoordinator5 = this.hybridCoordinator;
        if (hybridCoordinator5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
            hybridCoordinator5 = null;
        }
        Plugin plugin = hybridCoordinator5.getPlugin(NavTitlePlugin.ID);
        NavTitlePlugin navTitlePlugin = plugin instanceof NavTitlePlugin ? (NavTitlePlugin) plugin : null;
        if (navTitlePlugin != null) {
            navTitlePlugin.setListener(this);
        }
        HybridCoordinator hybridCoordinator6 = this.hybridCoordinator;
        if (hybridCoordinator6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
            hybridCoordinator6 = null;
        }
        Plugin plugin2 = hybridCoordinator6.getPlugin(ItineraryPlugin.ID);
        ItineraryPlugin itineraryPlugin = plugin2 instanceof ItineraryPlugin ? (ItineraryPlugin) plugin2 : null;
        if (itineraryPlugin != null) {
            itineraryPlugin.setListener(this);
        }
        HybridCoordinator hybridCoordinator7 = this.hybridCoordinator;
        if (hybridCoordinator7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
            hybridCoordinator7 = null;
        }
        Plugin plugin3 = hybridCoordinator7.getPlugin(OpenHybridPlugin.ID);
        OpenHybridPlugin openHybridPlugin = plugin3 instanceof OpenHybridPlugin ? (OpenHybridPlugin) plugin3 : null;
        if (openHybridPlugin != null) {
            openHybridPlugin.setListener(this);
        }
        x80.a hybridLifecycleHandler = getHybridLifecycleHandler();
        Context context = this.originalContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalContext");
            context = null;
        }
        HybridCoordinator hybridCoordinator8 = this.hybridCoordinator;
        if (hybridCoordinator8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
        } else {
            hybridCoordinator = hybridCoordinator8;
        }
        hybridLifecycleHandler.registerPluginListeners(context, hybridCoordinator, hybridWebConfig, ENTRY_ID);
    }

    private final void setUpViewModel() {
        ItineraryHybridViewModel itineraryHybridViewModel = getItineraryHybridViewModel();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        itineraryHybridViewModel.setNavigator(cVar);
    }

    private final void subscribeToWebClient() {
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    private final void trackAnalytics() {
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.d) this).analyticsHelper;
        String str = this.analyticsStateName;
        String simpleName = ItineraryHybridActivity.class.getSimpleName();
        Map mapR = ((com.disney.wdpro.commons.d) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("page.url", this.pageUrl);
        String str2 = this.pageTitle;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
            str2 = null;
        }
        mapR.put("page.title", str2);
        Unit unit = Unit.INSTANCE;
        kVar.d(str, simpleName, mapR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unlockDoor$lambda$0(ItineraryHybridActivity itineraryHybridActivity, DeepLinkNavigationEntry deepLinkNavigationEntry) {
        ((com.disney.wdpro.commons.d) itineraryHybridActivity).navigator.o(deepLinkNavigationEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLoader(boolean isVisible) {
        ItineraryHybridActivityBinding itineraryHybridActivityBinding = this.binding;
        ItineraryHybridActivityBinding itineraryHybridActivityBinding2 = null;
        if (itineraryHybridActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itineraryHybridActivityBinding = null;
        }
        itineraryHybridActivityBinding.webviewLoader.setVisibility(isVisible ? 0 : 8);
        ItineraryHybridActivityBinding itineraryHybridActivityBinding3 = this.binding;
        if (itineraryHybridActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itineraryHybridActivityBinding3 = null;
        }
        itineraryHybridActivityBinding3.viewHybridError.getRoot().setVisibility(8);
        ItineraryHybridActivityBinding itineraryHybridActivityBinding4 = this.binding;
        if (itineraryHybridActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itineraryHybridActivityBinding2 = itineraryHybridActivityBinding4;
        }
        itineraryHybridActivityBinding2.fragmentContainer.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateTitle$lambda$0(SnowballHeader snowballHeader, String str) {
        if (snowballHeader != null) {
            snowballHeader.setHeaderTitle(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewDetailsCta$lambda$0(ItineraryHybridActivity itineraryHybridActivity, DeepLinkNavigationEntry deepLinkNavigationEntry) {
        ((com.disney.wdpro.commons.d) itineraryHybridActivity).navigator.o(deepLinkNavigationEntry);
    }

    public void attachBaseContext(@NotNull Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        this.originalContext = base;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.my_plans_ui.ui.activity.plugin.OpenHybridPluginListener
    public void chargeToRoomCta(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        final DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(Uri.parse(deepLink)).k();
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.f
            @Override // java.lang.Runnable
            public final void run() {
                ItineraryHybridActivity.chargeToRoomCta$lambda$0(deepLinkNavigationEntryK, this);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.my_plans_ui.ui.activity.plugin.OpenHybridPluginListener
    public void claimingCta(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        final DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(Uri.parse(deepLink)).k();
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.b
            @Override // java.lang.Runnable
            public final void run() {
                ItineraryHybridActivity.claimingCta$lambda$0(this.a, deepLinkNavigationEntryK);
            }
        });
    }

    @Override // com.disney.wdpro.my_plans_ui.ui.activity.plugin.ItineraryPluginListener
    public void clearCache() {
        getItineraryCacheApiClient().invalidateCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.my_plans_ui.ui.activity.plugin.ItineraryPluginListener
    public void disableSpinner() {
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.g
            @Override // java.lang.Runnable
            public final void run() {
                this.a.updateLoader(false);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.my_plans_ui.ui.activity.plugin.ItineraryPluginListener
    public void enableSpinner() {
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.j
            @Override // java.lang.Runnable
            public final void run() {
                this.a.updateLoader(true);
            }
        });
    }

    @NotNull
    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    protected int getContentContainerId() {
        return this.contentContainerId;
    }

    @NotNull
    public final x80.a getHybridLifecycleHandler() {
        x80.a aVar = this.hybridLifecycleHandler;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hybridLifecycleHandler");
        return null;
    }

    @NotNull
    public final ItineraryCacheApiClient getItineraryCacheApiClient() {
        ItineraryCacheApiClient itineraryCacheApiClient = this.itineraryCacheApiClient;
        if (itineraryCacheApiClient != null) {
            return itineraryCacheApiClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryCacheApiClient");
        return null;
    }

    public int getLayoutResourceId() {
        return R.layout.itinerary_hybrid_activity;
    }

    public void getOneIDAccessTokenForSSO(@NotNull SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        Intrinsics.checkNotNullParameter(getOneIDAccessTokenReadyForSSOListener, "getOneIDAccessTokenReadyForSSOListener");
        if (getAuthenticationManager().isUserAuthenticated()) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(getAuthenticationManager().getAccessToken(), getAuthenticationManager().getGuestData());
        } else {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
        }
    }

    @NotNull
    public final ResortHybridEnvironment getResortHybridEnvironment() {
        ResortHybridEnvironment resortHybridEnvironment = this.resortHybridEnvironment;
        if (resortHybridEnvironment != null) {
            return resortHybridEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resortHybridEnvironment");
        return null;
    }

    @NotNull
    public final UserApiClient getUserApiClient() {
        UserApiClient userApiClient = this.userApiClient;
        if (userApiClient != null) {
            return userApiClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userApiClient");
        return null;
    }

    @NotNull
    public final GenericViewModelFactory<ItineraryHybridViewModel> getViewModelFactory() {
        GenericViewModelFactory<ItineraryHybridViewModel> genericViewModelFactory = this.viewModelFactory;
        if (genericViewModelFactory != null) {
            return genericViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.my_plans_ui.ui.activity.plugin.OpenHybridPluginListener
    public void olciCta(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        final DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(Uri.parse(deepLink)).k();
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.i
            @Override // java.lang.Runnable
            public final void run() {
                ItineraryHybridActivity.olciCta$lambda$0(this.a, deepLinkNavigationEntryK);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.my_plans_ui.ui.activity.plugin.OpenHybridPluginListener
    public void olcoCta(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        final DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(Uri.parse(deepLink)).k();
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.d
            @Override // java.lang.Runnable
            public final void run() {
                ItineraryHybridActivity.olcoCta$lambda$0(this.a, deepLinkNavigationEntryK);
            }
        });
    }

    public void onBackPressed() {
        x80.a hybridLifecycleHandler = getHybridLifecycleHandler();
        HybridCoordinator hybridCoordinator = this.hybridCoordinator;
        ItineraryHybridActivityBinding itineraryHybridActivityBinding = null;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
            hybridCoordinator = null;
        }
        HybridFragment hybridFragment = hybridCoordinator.getHybridFragment();
        ItineraryHybridActivityBinding itineraryHybridActivityBinding2 = this.binding;
        if (itineraryHybridActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itineraryHybridActivityBinding = itineraryHybridActivityBinding2;
        }
        SnowballHeader snowballHeader = itineraryHybridActivityBinding.toolbar;
        Intrinsics.checkNotNullExpressionValue(snowballHeader, "toolbar");
        if (hybridLifecycleHandler.onBackPressed(hybridFragment, snowballHeader.getVisibility() == 0, getResortHybridEnvironment().getResortSummaryListUrl())) {
            return;
        }
        super.onBackPressed();
    }

    public void onCancel(@NotNull WebView webView, int cancelType, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, URL_PARAM);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.disney.wdpro.facilityui.b applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        v reachabilityMonitor = applicationContext.q().getReachabilityMonitor();
        Intrinsics.checkNotNullExpressionValue(reachabilityMonitor, "getReachabilityMonitor(...)");
        this.reachabilityMonitor = reachabilityMonitor;
        ItineraryHybridActivityBinding itineraryHybridActivityBindingInflate = ItineraryHybridActivityBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(itineraryHybridActivityBindingInflate, "inflate(...)");
        this.binding = itineraryHybridActivityBindingInflate;
        setUpViewModel();
        this.pageUrl = getIntent().getStringExtra(URL_PARAM);
        Serializable serializableExtra = getIntent().getSerializableExtra(ALL_QUERY_PARAMS);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        final HashMap map = (HashMap) serializableExtra;
        String str = this.pageUrl;
        if (str == null || str.length() == 0) {
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new Exception(this.exceptionMessage));
            finish();
        }
        String stringExtra = getIntent().getStringExtra(TITlE_PARAM);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.pageTitle = stringExtra;
        this.hidePageTitle = getIntent().getBooleanExtra(HIDE_TITLE_PARAM, false);
        x80.a hybridLifecycleHandler = getHybridLifecycleHandler();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        hybridLifecycleHandler.onCreate(this, cVar);
        setUpHybridCoordinator();
        HybridCoordinator hybridCoordinator = null;
        if (getType() == com.disney.wdpro.aligator.d.STACK) {
            if (this.hidePageTitle) {
                getStackComponent().hideHeaderNoAnimation();
            } else {
                n stackComponent = getStackComponent();
                String str2 = this.pageTitle;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
                    str2 = null;
                }
                stackComponent.v(str2);
            }
            findViewById(R.id.tabContainer).setVisibility(8);
        } else {
            SnowballHeader snowballHeaderFindViewById = findViewById(R.id.toolbar);
            SnowballHeader snowballHeader = snowballHeaderFindViewById instanceof SnowballHeader ? snowballHeaderFindViewById : null;
            if (snowballHeader != null) {
                if (this.hidePageTitle) {
                    snowballHeader.setVisibility(8);
                } else {
                    String str3 = this.pageTitle;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
                        str3 = null;
                    }
                    snowballHeader.setHeaderTitle(str3);
                    String str4 = this.pageTitle;
                    if (str4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
                        str4 = null;
                    }
                    snowballHeader.setTitleContentDescription(str4);
                }
            }
        }
        n0 n0VarR = getSupportFragmentManager().r();
        int i = R.id.fragment_container;
        HybridCoordinator hybridCoordinator2 = this.hybridCoordinator;
        if (hybridCoordinator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
        } else {
            hybridCoordinator = hybridCoordinator2;
        }
        n0VarR.v(i, hybridCoordinator.getHybridFragment()).k();
        getSupportFragmentManager().u1(new FragmentManager.m() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity.onCreate.2
            public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState2) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, savedInstanceState2);
                if (f instanceof HybridFragment) {
                    x80.a hybridLifecycleHandler2 = ItineraryHybridActivity.this.getHybridLifecycleHandler();
                    WebView webView = ((HybridFragment) f).getWebView();
                    Intrinsics.checkNotNullExpressionValue(webView, "getWebView(...)");
                    hybridLifecycleHandler2.onFragmentCreated(webView);
                    HybridCoordinator hybridCoordinator3 = ItineraryHybridActivity.this.hybridCoordinator;
                    HybridCoordinator hybridCoordinator4 = null;
                    if (hybridCoordinator3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
                        hybridCoordinator3 = null;
                    }
                    hybridCoordinator3.load(ItineraryHybridActivity.ENTRY_ID, map);
                    Objects.toString(map);
                    HybridCoordinator hybridCoordinator5 = ItineraryHybridActivity.this.hybridCoordinator;
                    if (hybridCoordinator5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
                    } else {
                        hybridCoordinator4 = hybridCoordinator5;
                    }
                    EntryPointsConfig currentEntryPointConfig = hybridCoordinator4.getCurrentEntryPointConfig();
                    if (currentEntryPointConfig != null) {
                        currentEntryPointConfig.getStartUrl();
                    }
                }
            }
        }, false);
        updateLoader(true);
        trackAnalytics();
        subscribeToWebClient();
    }

    public void onDisabled() {
    }

    public void onError(@NotNull WebView webView, int errorType, int errorCode, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, URL_PARAM);
        if (errorType == 4002 && errorCode == 403) {
            ItineraryHybridActivityBinding itineraryHybridActivityBinding = this.binding;
            ItineraryHybridActivityBinding itineraryHybridActivityBinding2 = null;
            if (itineraryHybridActivityBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itineraryHybridActivityBinding = null;
            }
            itineraryHybridActivityBinding.viewHybridError.hybridErrorTitle.setText(m.a(getResources().getString(R.string.hybrid_web_access_denied_error)));
            ItineraryHybridActivityBinding itineraryHybridActivityBinding3 = this.binding;
            if (itineraryHybridActivityBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                itineraryHybridActivityBinding2 = itineraryHybridActivityBinding3;
            }
            itineraryHybridActivityBinding2.viewHybridError.hybridErrorBody.setText(getResources().getText(R.string.empty_string));
        }
        onError();
    }

    public void onFailAccessWhitelistForURL(@Nullable AccessControlPlugin p0, @Nullable String p1) {
    }

    public void onFailIntentWhitelistForURL(@Nullable AccessControlPlugin p0, @Nullable String p1) {
    }

    public void onFinish(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, URL_PARAM);
        onReady();
    }

    public void onIntentRequireOpeningForURL(@Nullable AccessControlPlugin accessControlPlugin, @Nullable String url) {
        openLink(url);
    }

    public void onLoading(@NotNull WebView webView, int progressValue, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, URL_PARAM);
    }

    protected void onPause() {
        v vVar = this.reachabilityMonitor;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
            vVar = null;
        }
        vVar.A();
        super/*com.disney.wdpro.commons.d*/.onPause();
    }

    public void onReady(@NotNull WebView webView, @NotNull String jsonResponse, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, URL_PARAM);
        onReady();
    }

    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackAction, @Nullable Map<String, Object> contextData) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (trackAction == null || trackAction.length() == 0) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).analyticsHelper.b(trackAction, processContext(contextData));
    }

    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackState, @Nullable Map<String, Object> contextData) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (trackState == null || trackState.length() == 0) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).analyticsHelper.d(trackState, ItineraryHybridActivity.class.getSimpleName(), processContext(contextData));
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        v vVar = this.reachabilityMonitor;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
            vVar = null;
        }
        vVar.z();
        vVar.q();
        getHybridLifecycleHandler().onResume();
    }

    public void onStart(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, URL_PARAM);
        boolean zShouldHideToolbar = getHybridLifecycleHandler().shouldHideToolbar(url);
        ItineraryHybridActivityBinding itineraryHybridActivityBinding = null;
        if (zShouldHideToolbar) {
            ItineraryHybridActivityBinding itineraryHybridActivityBinding2 = this.binding;
            if (itineraryHybridActivityBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itineraryHybridActivityBinding2 = null;
            }
            itineraryHybridActivityBinding2.toolbar.hide();
            ItineraryHybridActivityBinding itineraryHybridActivityBinding3 = this.binding;
            if (itineraryHybridActivityBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                itineraryHybridActivityBinding = itineraryHybridActivityBinding3;
            }
            itineraryHybridActivityBinding.tabContainer.setVisibility(8);
            return;
        }
        ItineraryHybridActivityBinding itineraryHybridActivityBinding4 = this.binding;
        if (itineraryHybridActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itineraryHybridActivityBinding4 = null;
        }
        itineraryHybridActivityBinding4.toolbar.show();
        ItineraryHybridActivityBinding itineraryHybridActivityBinding5 = this.binding;
        if (itineraryHybridActivityBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itineraryHybridActivityBinding = itineraryHybridActivityBinding5;
        }
        itineraryHybridActivityBinding.tabContainer.setVisibility(0);
    }

    protected void onStop() {
        f2 f2Var;
        super/*com.disney.wdpro.commons.d*/.onStop();
        f2 f2Var2 = this.authRequestJob;
        if (f2Var2 == null || !f2Var2.isActive() || (f2Var = this.authRequestJob) == null) {
            return;
        }
        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
    }

    public void onTimeout(@NotNull WebView webView, int timeoutType, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, URL_PARAM);
        onError();
    }

    public void requestTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        getItineraryHybridViewModel().requestTokenForSSO(requestTokenReadyForSSOListener);
    }

    public final void setAuthenticationManager(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setHybridLifecycleHandler(@NotNull x80.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.hybridLifecycleHandler = aVar;
    }

    public final void setItineraryCacheApiClient(@NotNull ItineraryCacheApiClient itineraryCacheApiClient) {
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "<set-?>");
        this.itineraryCacheApiClient = itineraryCacheApiClient;
    }

    public final void setResortHybridEnvironment(@NotNull ResortHybridEnvironment resortHybridEnvironment) {
        Intrinsics.checkNotNullParameter(resortHybridEnvironment, "<set-?>");
        this.resortHybridEnvironment = resortHybridEnvironment;
    }

    public final void setUserApiClient(@NotNull UserApiClient userApiClient) {
        Intrinsics.checkNotNullParameter(userApiClient, "<set-?>");
        this.userApiClient = userApiClient;
    }

    public final void setViewModelFactory(@NotNull GenericViewModelFactory<ItineraryHybridViewModel> genericViewModelFactory) {
        Intrinsics.checkNotNullParameter(genericViewModelFactory, "<set-?>");
        this.viewModelFactory = genericViewModelFactory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.my_plans_ui.ui.activity.plugin.ItineraryPluginListener
    public void unlockDoor(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        final DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(Uri.parse(deepLink)).k();
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.h
            @Override // java.lang.Runnable
            public final void run() {
                ItineraryHybridActivity.unlockDoor$lambda$0(this.a, deepLinkNavigationEntryK);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.my_plans_ui.ui.activity.plugin.NavTitlePluginListener
    public void updateTitle(@NotNull final String title) {
        Intrinsics.checkNotNullParameter(title, TITlE_PARAM);
        SnowballHeader snowballHeaderFindViewById = findViewById(R.id.toolbar);
        final SnowballHeader snowballHeader = snowballHeaderFindViewById instanceof SnowballHeader ? snowballHeaderFindViewById : null;
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.e
            @Override // java.lang.Runnable
            public final void run() {
                ItineraryHybridActivity.updateTitle$lambda$0(snowballHeader, title);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.my_plans_ui.ui.activity.plugin.OpenHybridPluginListener
    public void viewDetailsCta(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        final DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(Uri.parse(deepLink)).k();
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.a
            @Override // java.lang.Runnable
            public final void run() {
                ItineraryHybridActivity.viewDetailsCta$lambda$0(this.a, deepLinkNavigationEntryK);
            }
        });
    }

    private final void onReady() {
        this.isPageReady = true;
        updateLoader(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onError() {
        this.isPageLoadError = true;
        ItineraryHybridActivityBinding itineraryHybridActivityBinding = this.binding;
        ItineraryHybridActivityBinding itineraryHybridActivityBinding2 = null;
        if (itineraryHybridActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itineraryHybridActivityBinding = null;
        }
        itineraryHybridActivityBinding.webviewLoader.setVisibility(8);
        ItineraryHybridActivityBinding itineraryHybridActivityBinding3 = this.binding;
        if (itineraryHybridActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itineraryHybridActivityBinding3 = null;
        }
        itineraryHybridActivityBinding3.viewHybridError.getRoot().setVisibility(0);
        ItineraryHybridActivityBinding itineraryHybridActivityBinding4 = this.binding;
        if (itineraryHybridActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itineraryHybridActivityBinding2 = itineraryHybridActivityBinding4;
        }
        itineraryHybridActivityBinding2.fragmentContainer.setVisibility(8);
    }
}
