package com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.di.manager.EntryPoint;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.commerce.hkdlcommercelib.domain.ConfigChangeUseCase;
import com.disney.commerce.hkdlcommercelib.domain.OnePlatformProductListUseCase;
import com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProductAvailabilityUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProductBasketUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityData;
import com.disney.commerce.hkdlcommercelib.domain.entity.ListingsInfo;
import com.disney.commerce.hkdlcommercelib.domain.entity.ProductDiscountPrice;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.OnePlatformActivity;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model.OnePlatformSection;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model.OnePlatformSectionItem;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.route.CheckoutRoute;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.route.ProductDetailRoute;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalogKt;
import com.disney.commerce.hkdlcommercelib.utilities.AnalyticsActionHelper;
import com.disney.commerce.hkdlcommercelib.utilities.AnalyticsPageHelper;
import com.disney.commerce.hkdlcommercelib.view.NoticeBarDisplayModel2;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.hkdlcore.couchbase.HKDLConfigInfo;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.model.AnalyticsKeys;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformTab;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.data.model.OnePlatformUiConfigKt;
import com.disney.hkdlcore.data.model.SalesConfig;
import com.disney.hkdlcore.data.model.TabAnalyticsKeys;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.DataResourceUseCase;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.bases.route.IRoute;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import h4.h;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.function.UnaryOperator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.i;
import ln0.j;
import ln0.k;
import ln0.s0;
import qm.n;
import ya.m;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 ä\u00012\u00020\u0001:\u0002ä\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ@\u0010\u001f\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b%\u0010$J\u0019\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b)\u0010*J$\u0010.\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u000e2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0082@¢\u0006\u0004\b.\u0010/J\u001a\u00100\u001a\u0004\u0018\u00010\u000e2\u0006\u0010+\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b0\u00101J%\u00106\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u000e2\f\u00105\u001a\b\u0012\u0004\u0012\u00020403H\u0002¢\u0006\u0004\b6\u00107J!\u0010;\u001a\u000209*\b\u0012\u0004\u0012\u000208032\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J%\u0010?\u001a\u00020\u00132\u0006\u0010=\u001a\u0002092\f\u0010>\u001a\b\u0012\u0004\u0012\u00020803H\u0002¢\u0006\u0004\b?\u0010@J6\u0010D\u001a\b\u0012\u0004\u0012\u000208032\f\u00105\u001a\b\u0012\u0004\u0012\u000204032\u0006\u0010B\u001a\u00020A2\b\u0010C\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\bD\u0010EJ\u0018\u0010F\u001a\u0002092\u0006\u0010B\u001a\u00020AH\u0082@¢\u0006\u0004\bF\u0010GJ3\u0010H\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bH\u0010IJ3\u0010J\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bJ\u0010IJ\u0015\u0010L\u001a\u00020\u00132\u0006\u0010K\u001a\u00020\u000e¢\u0006\u0004\bL\u0010MJ\u0015\u0010P\u001a\u00020\u00132\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020\u00132\u0006\u0010R\u001a\u000209¢\u0006\u0004\bS\u0010TJ-\u0010Y\u001a\u00020\u00132\u0006\u0010U\u001a\u0002092\u0006\u0010V\u001a\u0002092\u0006\u0010W\u001a\u0002092\u0006\u0010X\u001a\u00020(¢\u0006\u0004\bY\u0010ZJ\u001d\u0010]\u001a\u00020\u00132\u0006\u0010[\u001a\u0002092\u0006\u0010\\\u001a\u00020\u000e¢\u0006\u0004\b]\u0010^J2\u0010c\u001a\u0004\u0018\u00010b2\u0006\u0010B\u001a\u00020A2\u0006\u0010_\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020\u000e2\u0006\u0010a\u001a\u00020(H\u0086@¢\u0006\u0004\bc\u0010dJ\u0018\u0010f\u001a\u00020\u00132\u0006\u0010e\u001a\u000209H\u0086@¢\u0006\u0004\bf\u0010gJ\u0015\u0010i\u001a\u00020\u00132\u0006\u0010h\u001a\u00020\u000e¢\u0006\u0004\bi\u0010MJ\u0018\u0010j\u001a\u00020\u00132\u0006\u0010h\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bj\u00101J\u001a\u0010l\u001a\u00020\u00132\b\u0010k\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0004\bl\u00101J\u0010\u0010m\u001a\u00020\u0013H\u0086@¢\u0006\u0004\bm\u0010$J\r\u0010n\u001a\u00020\u0013¢\u0006\u0004\bn\u0010\"J)\u0010q\u001a\u00020p2\u0006\u0010o\u001a\u00020(2\u0006\u0010K\u001a\u00020\u000e2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bq\u0010rJ\u0015\u0010t\u001a\u00020s2\u0006\u00102\u001a\u00020\u000e¢\u0006\u0004\bt\u0010uJ\r\u0010v\u001a\u00020\u0013¢\u0006\u0004\bv\u0010\"J\r\u0010w\u001a\u00020\u0013¢\u0006\u0004\bw\u0010\"J\r\u0010x\u001a\u00020\u0013¢\u0006\u0004\bx\u0010\"J\u0015\u0010z\u001a\u00020(2\u0006\u0010y\u001a\u000209¢\u0006\u0004\bz\u0010{J\r\u0010|\u001a\u00020\u0013¢\u0006\u0004\b|\u0010\"J\r\u0010}\u001a\u00020\u0013¢\u0006\u0004\b}\u0010\"J\u0015\u0010\u007f\u001a\u00020\u00132\u0006\u0010~\u001a\u000209¢\u0006\u0004\b\u007f\u0010TR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0080\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0081\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0082\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0083\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0084\u0001R,\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008c\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0017\u0010\u0091\u0001\u001a\u0002098\u0002X\u0082D¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0093\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0092\u0001R&\u0010\u0095\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u000208\u0018\u0001030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R)\u0010>\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u000208\u0018\u0001030\u0097\u00018\u0006¢\u0006\u000f\n\u0005\b>\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R&\u0010\u009b\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u000204\u0018\u0001030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0096\u0001R \u0010\u009c\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010A0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0096\u0001R\u001e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0096\u0001R!\u0010\u009f\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u009e\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0096\u0001R!\u0010 \u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u009e\u00010\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u0098\u0001R1\u0010¢\u0001\u001a\u001c\u0012\u0017\u0012\u0015\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0¡\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010\u0096\u0001R\u001e\u0010V\u001a\t\u0012\u0004\u0012\u0002090\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bV\u0010\u0096\u0001R\u001e\u0010W\u001a\t\u0012\u0004\u0012\u0002090\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bW\u0010\u0096\u0001R \u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010\u0096\u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010\u0096\u0001R#\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b¨\u0001\u0010\u0098\u0001\u001a\u0006\b©\u0001\u0010\u009a\u0001R+\u0010«\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0ª\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010\u0096\u0001R0\u0010¬\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0ª\u00010\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u0098\u0001\u001a\u0006\b\u00ad\u0001\u0010\u009a\u0001R+\u0010®\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0ª\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010\u0096\u0001R0\u0010¯\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0ª\u00010\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b¯\u0001\u0010\u0098\u0001\u001a\u0006\b°\u0001\u0010\u009a\u0001R\u001e\u0010±\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010\u0096\u0001R#\u0010²\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010\u0098\u0001\u001a\u0006\b³\u0001\u0010\u009a\u0001R#\u0010´\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b´\u0001\u0010\u0098\u0001\u001a\u0006\bµ\u0001\u0010\u009a\u0001R\u0019\u0010¶\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010\u0092\u0001R\u0019\u0010·\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010\u0092\u0001R\u001e\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010\u0096\u0001R \u0010¹\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010\u0096\u0001R \u0010º\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010\u0096\u0001R\u001e\u0010»\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010\u0096\u0001R#\u0010¼\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b¼\u0001\u0010\u0098\u0001\u001a\u0006\b½\u0001\u0010\u009a\u0001R!\u0010À\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¿\u00010¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R!\u0010Ã\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Â\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010\u0096\u0001R&\u0010Ä\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Â\u00010\u0097\u00018\u0006¢\u0006\u0010\n\u0006\bÄ\u0001\u0010\u0098\u0001\u001a\u0006\bÅ\u0001\u0010\u009a\u0001R\u001f\u0010Æ\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Á\u0001R%\u0010Ç\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001090\u0094\u00018\u0006¢\u0006\u0010\n\u0006\bÇ\u0001\u0010\u0096\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001R\u001f\u0010Ë\u0001\u001a\n\u0012\u0005\u0012\u00030Ê\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010\u0096\u0001R$\u0010Ì\u0001\u001a\n\u0012\u0005\u0012\u00030Ê\u00010\u0097\u00018\u0006¢\u0006\u0010\n\u0006\bÌ\u0001\u0010\u0098\u0001\u001a\u0006\bÍ\u0001\u0010\u009a\u0001R\u001e\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020N0¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Á\u0001R\u001e\u0010Ð\u0001\u001a\t\u0012\u0004\u0012\u00020N0Ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R!\u0010Ó\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ò\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010\u0096\u0001R\u001f\u0010Õ\u0001\u001a\n\u0012\u0005\u0012\u00030Ô\u00010¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Á\u0001R$\u0010Ö\u0001\u001a\n\u0012\u0005\u0012\u00030Ô\u00010Ï\u00018\u0006¢\u0006\u0010\n\u0006\bÖ\u0001\u0010Ñ\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R\u001e\u0010Ù\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010Á\u0001R#\u0010Ú\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130Ï\u00018\u0006¢\u0006\u0010\n\u0006\bÚ\u0001\u0010Ñ\u0001\u001a\u0006\bÛ\u0001\u0010Ø\u0001R\u001e\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010\u0096\u0001R#\u0010Ý\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0097\u00018\u0006¢\u0006\u0010\n\u0006\bÝ\u0001\u0010\u0098\u0001\u001a\u0006\bÝ\u0001\u0010\u009a\u0001R\u001e\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010\u0096\u0001R#\u0010ß\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0097\u00018\u0006¢\u0006\u0010\n\u0006\bß\u0001\u0010\u0098\u0001\u001a\u0006\bß\u0001\u0010\u009a\u0001R\u001e\u0010á\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¿\u00010Ï\u00018F¢\u0006\b\u001a\u0006\bà\u0001\u0010Ø\u0001R\u001c\u0010ã\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010Ï\u00018F¢\u0006\b\u001a\u0006\bâ\u0001\u0010Ø\u0001¨\u0006å\u0001"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "commerceResourceManager", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "Lqm/n;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lqm/n;)V", C4Constants.LogDomain.DEFAULT, "keyPoi", "existingListingsId", OnePlatformActivity.KEY_SUB_FEATURE, "type", C4Constants.LogDomain.DEFAULT, "handleInitialisation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "throwable", "showSystemErrorView", "(Ljava/lang/Throwable;)V", MethodChannelParams.FACILITY_ID, "getProductIdFromConfigsPoi", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", "info", "proceedWhileReady", "(Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackPageEvent", "()V", "fetchAvailability", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPricing", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;", "availability", C4Constants.LogDomain.DEFAULT, "isStoreClosed", "(Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;)Z", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "Lcom/disney/commerce/hkdlcommercelib/di/manager/EntryPoint;", VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, "fetchProductListAndWriteToMemory", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/di/manager/EntryPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWaitTimeByPoiCode", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listingsId", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "productList", "refreshBasket", "(Ljava/lang/String;Ljava/util/List;)V", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem;", C4Constants.LogDomain.DEFAULT, "firstItemOnScreenPosition", "getFirstSectionIndexByFirstItemOnScreenPosition", "(Ljava/util/List;I)I", "firstItemPosition", "items", "handleSectionAutoScroll", "(ILjava/util/List;)V", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "config", "orderFlow", "getItemList", "(Ljava/util/List;Lcom/disney/hkdlcore/data/model/OnePlatformListing;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMaxQuantityPerTransaction", "(Lcom/disney/hkdlcore/data/model/OnePlatformListing;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onStart", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onErrorRefresh", "productId", "trackActionOnClickSelectButtonOrItem", "(Ljava/lang/String;)V", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Product;", "model", "addProduct", "(Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/model/OnePlatformSectionItem$Product;)V", "state", "onScrollStateChange", "(I)V", "deltaOffsetY", "firstCompletelyVisibleItemPosition", "firstVisibleItemPosition", "isReachedBottom", "onScrolled", "(IIIZ)V", "index", "tabName", "setSelectedSectionIndex", "(ILjava/lang/String;)V", "titleKey", "descriptionKey", "isNoticeBarDescExpanded", "Lcom/disney/commerce/hkdlcommercelib/view/NoticeBarDisplayModel2;", "getNoticeBar", "(Lcom/disney/hkdlcore/data/model/OnePlatformListing;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectedIndex", "updateFilterTabSelection", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", MethodChannelParams.ID, "onClickNoticeBar", "updateNoticeBarDescExpendStatus", "waitTimeText", "updateWaitTime", "updateShowTimeAndDescriptionMaxLines", "toggleDescExpansion", "asForwarder", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/route/ProductDetailRoute;", "routeToProductDetail", "(ZLjava/lang/String;Ljava/lang/String;)Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/route/ProductDetailRoute;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/route/CheckoutRoute;", "routeToCheckout", "(Ljava/lang/String;)Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/route/CheckoutRoute;", "refresh", "startPollingWaitTimeProperty", "stopPollingWaitTimeProperty", "firstVisibleItemIndex", "isItemListItemScrollToStickyHeader", "(I)Z", "onClickBackButton", "onClickViewBasket", "offsetY", "updateFilterTabSectionOffset", "Landroid/content/Context;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "Lqm/n;", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "productViewModel", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "getProductViewModel", "()Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "setProductViewModel", "(Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;)V", "didOnStartedCalled", "Z", "Lkotlinx/coroutines/f2;", "pollingWaitTimeJob", "Lkotlinx/coroutines/f2;", "defaultPollingWaitTimeInterval", "I", "pollingWaitTimeInterval", "Lln0/d0;", "_items", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "getItems", "()Lkotlinx/coroutines/flow/StateFlow;", "_productList", "_uiConfig", "_maxQuantityPerTransaction", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ListingsInfo;", "_listingsInfo", "listingsInfo", "Lkotlin/Triple;", "_selectedSectionIndex", "isCurrentScrollingReachedBottom", "Lcom/disney/hkdlcore/data/model/AnalyticsKeys;", "_analyticsKeys", "Lcom/disney/hkdlcore/data/model/AnalyticsKeys;", "_toolBarTitle", "toolBarTitle", "getToolBarTitle", "Lkotlin/Pair;", "_viewBasketRedDotText", "viewBasketRedDotText", "getViewBasketRedDotText", "_viewBasketText", "viewBasketText", "getViewBasketText", "_viewBasketContainerVisibility", "viewBasketContainerVisibility", "getViewBasketContainerVisibility", "viewBasketSeparatorVisibility", "getViewBasketSeparatorVisibility", "currentDeltaOffsetY", "filterTabSectionOffsetY", "_isDescExpanded", "_descText", "_headingText", "_viewContainerVisibility", "viewContainerVisibility", "getViewContainerVisibility", "Lkn0/g;", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "_errorEvent", "Lkn0/g;", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "_emptyViewState", "emptyViewState", "getEmptyViewState", "_routeToCheckoutEvent", "itemsScrollToPosition", "getItemsScrollToPosition", "()Lln0/d0;", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "_loadingState", "loadingState", "getLoadingState", "_addProductChannel", "Lln0/i;", "_addProductFlow", "Lln0/i;", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase$ProductResult;", "_addProductResult", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", "_routeChannel", "routeFlow", "getRouteFlow", "()Lln0/i;", "_finishActivityChannel", "finishActivityFlow", "getFinishActivityFlow", "_isInitializationReady", "isInitializationReady", "_isStickyHeaderVisible", "isStickyHeaderVisible", "getErrorEvent", "errorEvent", "getRouteToCheckoutEvent", "routeToCheckoutEvent", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOnePlatformListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,1288:1\n295#2,2:1289\n295#2,2:1291\n295#2,2:1293\n1583#2,11:1296\n1878#2,2:1307\n1880#2:1310\n1594#2:1311\n774#2:1312\n865#2,2:1313\n1056#2:1315\n1878#2,2:1316\n1869#2,2:1318\n1869#2,2:1320\n774#2:1322\n865#2,2:1323\n1880#2:1325\n808#2,11:1326\n1573#2:1337\n1604#2,4:1338\n360#2,7:1342\n1#3:1295\n1#3:1309\n32#4:1349\n69#4,2:1350\n*S KotlinDebug\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel\n*L\n414#1:1289,2\n678#1:1291,2\n706#1:1293,2\n1044#1:1296,11\n1044#1:1307,2\n1044#1:1310\n1044#1:1311\n1050#1:1312\n1050#1:1313,2\n1107#1:1315\n1153#1:1316,2\n1155#1:1318,2\n1216#1:1320,2\n1217#1:1322\n1217#1:1323,2\n1153#1:1325\n1224#1:1326,11\n1225#1:1337\n1225#1:1338,4\n1259#1:1342,7\n1044#1:1309\n85#1:1349\n86#1:1350,2\n*E\n"})
public final class OnePlatformListViewModel extends r1 {
    private static final u1.c Factory;
    private final kn0.g<OnePlatformSectionItem.Product> _addProductChannel;
    private final i<OnePlatformSectionItem.Product> _addProductFlow;
    private final d0<ProductBasketUseCase.ProductResult> _addProductResult;
    private AnalyticsKeys _analyticsKeys;
    private final d0<String> _descText;
    private final d0<EmptyStatus> _emptyViewState;
    private final kn0.g<CustomError> _errorEvent;
    private final kn0.g<Unit> _finishActivityChannel;
    private final d0<String> _headingText;
    private final d0<Boolean> _isDescExpanded;
    private final d0<Boolean> _isInitializationReady;
    private final d0<Boolean> _isStickyHeaderVisible;
    private final d0<List<OnePlatformSectionItem>> _items;
    private final d0<ListingsInfo> _listingsInfo;
    private final d0<LoadingState> _loadingState;
    private final d0<Integer> _maxQuantityPerTransaction;
    private final d0<List<HKDLProductCatalog>> _productList;
    private final kn0.g<IRoute> _routeChannel;
    private final kn0.g<ListingsInfo> _routeToCheckoutEvent;
    private final d0<Triple<Integer, Boolean, Boolean>> _selectedSectionIndex;
    private final d0<String> _toolBarTitle;
    private final d0<OnePlatformListing> _uiConfig;
    private final d0<Integer> _viewBasketContainerVisibility;
    private final d0<Pair<String, String>> _viewBasketRedDotText;
    private final d0<Pair<String, String>> _viewBasketText;
    private final d0<Integer> _viewContainerVisibility;
    private final AnalyticsTracker analyticsTracker;
    private final Context applicationContext;
    private final HKDLCommerceResourceManager commerceResourceManager;
    private final HKDLCommonResourceManager commonResourceManager;
    private final n crashHelper;
    private int currentDeltaOffsetY;
    private final int defaultPollingWaitTimeInterval;
    private boolean didOnStartedCalled;
    private final StateFlow<EmptyStatus> emptyViewState;
    private int filterTabSectionOffsetY;
    private final i<Unit> finishActivityFlow;
    private d0<Integer> firstCompletelyVisibleItemPosition;
    private d0<Integer> firstVisibleItemPosition;
    private d0<Boolean> isCurrentScrollingReachedBottom;
    private final StateFlow<Boolean> isInitializationReady;
    private final StateFlow<Boolean> isStickyHeaderVisible;
    private final StateFlow<List<OnePlatformSectionItem>> items;
    private final d0<Integer> itemsScrollToPosition;
    private final StateFlow<ListingsInfo> listingsInfo;
    private final StateFlow<LoadingState> loadingState;
    private int pollingWaitTimeInterval;
    private f2 pollingWaitTimeJob;
    private ProductViewModel productViewModel;
    private final i<IRoute> routeFlow;
    private final StateFlow<String> toolBarTitle;
    private final StateFlow<Integer> viewBasketContainerVisibility;
    private final StateFlow<Pair<String, String>> viewBasketRedDotText;
    private final StateFlow<Integer> viewBasketSeparatorVisibility;
    private final StateFlow<Pair<String, String>> viewBasketText;
    private final StateFlow<Integer> viewContainerVisibility;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$1", f = "OnePlatformListViewModel.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00651 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ OnePlatformListViewModel this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lkotlin/Triple;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$1$1", f = "OnePlatformListViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {207}, m = "invokeSuspend", n = {"it", "items", "selectedIndex", "isAutoScroll", "isCurrentScrollingReachedBottom", "lastFilterTabIndex"}, s = {"L$0", "L$1", "I$0", "Z$0", "Z$1", "I$1"}, v = 1)
            @SourceDebugExtension({"SMAP\nOnePlatformListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1288:1\n808#2,11:1289\n360#2,7:1300\n*S KotlinDebug\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$1$1$1\n*L\n202#1:1289,11\n221#1:1300,7\n*E\n"})
            static final class C00661 extends SuspendLambda implements Function2<Triple<? extends Integer, ? extends Boolean, ? extends Boolean>, Continuation<? super Unit>, Object> {
                int I$0;
                int I$1;
                /* synthetic */ Object L$0;
                Object L$1;
                boolean Z$0;
                boolean Z$1;
                int label;
                final /* synthetic */ OnePlatformListViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00661(OnePlatformListViewModel onePlatformListViewModel, Continuation<? super C00661> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListViewModel;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00661 c00661 = new C00661(this.this$0, continuation);
                    c00661.L$0 = obj;
                    return c00661;
                }

                /* JADX WARN: Code duplicated, block: B:21:0x0087  */
                public final Object invokeSuspend(Object obj) {
                    int iIntValue;
                    int lastIndex;
                    boolean z;
                    boolean z2;
                    List list;
                    List<OnePlatformSection> list2;
                    Integer numBoxInt;
                    Triple triple = (Triple) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 0;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        iIntValue = ((Number) triple.component1()).intValue();
                        boolean zBooleanValue = ((Boolean) triple.component2()).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) triple.component3()).booleanValue();
                        List list3 = (List) this.this$0.getItems().getValue();
                        if (list3 != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list3) {
                                if (obj2 instanceof OnePlatformSectionItem.ItemFilterTabSection) {
                                    arrayList.add(obj2);
                                }
                            }
                            OnePlatformSectionItem.ItemFilterTabSection itemFilterTabSection = (OnePlatformSectionItem.ItemFilterTabSection) CollectionsKt.firstOrNull(arrayList);
                            if (itemFilterTabSection == null || (list2 = itemFilterTabSection.getList()) == null) {
                                lastIndex = 0;
                            } else {
                                lastIndex = CollectionsKt.getLastIndex(list2);
                            }
                        } else {
                            lastIndex = 0;
                        }
                        OnePlatformListViewModel onePlatformListViewModel = this.this$0;
                        int i3 = zBooleanValue2 ? lastIndex : iIntValue;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(triple);
                        this.L$1 = list3;
                        this.I$0 = iIntValue;
                        this.Z$0 = zBooleanValue;
                        this.Z$1 = zBooleanValue2;
                        this.I$1 = lastIndex;
                        this.label = 1;
                        if (onePlatformListViewModel.updateFilterTabSelection(i3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z = zBooleanValue;
                        z2 = zBooleanValue2;
                        list = list3;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z2 = this.Z$1;
                        z = this.Z$0;
                        iIntValue = this.I$0;
                        list = (List) this.L$1;
                        ResultKt.throwOnFailure(obj);
                    }
                    d0<Integer> itemsScrollToPosition = this.this$0.getItemsScrollToPosition();
                    if (list == null || z || z2) {
                        numBoxInt = null;
                    } else {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = -1;
                                break;
                            }
                            OnePlatformSectionItem onePlatformSectionItem = (OnePlatformSectionItem) it.next();
                            if ((onePlatformSectionItem instanceof OnePlatformSectionItem.Section) && ((OnePlatformSectionItem.Section) onePlatformSectionItem).getSectionIndex() == iIntValue) {
                                break;
                            }
                            i2++;
                        }
                        numBoxInt = Boxing.boxInt(i2);
                    }
                    itemsScrollToPosition.setValue(numBoxInt);
                    return Unit.INSTANCE;
                }

                public final Object invoke(Triple<Integer, Boolean, Boolean> triple, Continuation<? super Unit> continuation) {
                    return create(triple, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00651(OnePlatformListViewModel onePlatformListViewModel, Continuation<? super C00651> continuation) {
                super(2, continuation);
                this.this$0 = onePlatformListViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00651(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    d0 d0Var = this.this$0._selectedSectionIndex;
                    C00661 c00661 = new C00661(this.this$0, null);
                    this.label = 1;
                    if (k.l(d0Var, c00661, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$2", f = "OnePlatformListViewModel.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ OnePlatformListViewModel this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$2$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ListingsInfo;", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "listings", "config"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$2$1", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00671 extends SuspendLambda implements Function3<ListingsInfo, OnePlatformListing, Continuation<? super Pair<? extends ListingsInfo, ? extends OnePlatformListing>>, Object> {
                /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                C00671(Continuation<? super C00671> continuation) {
                    super(3, continuation);
                }

                public final Object invoke(ListingsInfo listingsInfo, OnePlatformListing onePlatformListing, Continuation<? super Pair<ListingsInfo, OnePlatformListing>> continuation) {
                    C00671 c00671 = new C00671(continuation);
                    c00671.L$0 = listingsInfo;
                    c00671.L$1 = onePlatformListing;
                    return c00671.invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    ListingsInfo listingsInfo = (ListingsInfo) this.L$0;
                    OnePlatformListing onePlatformListing = (OnePlatformListing) this.L$1;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return new Pair(listingsInfo, onePlatformListing);
                }
            }

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$2$2, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "pair", "Lkotlin/Pair;", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ListingsInfo;", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$2$2", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nOnePlatformListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$1$2$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1288:1\n1056#2:1289\n360#2,7:1290\n*S KotlinDebug\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$1$2$2\n*L\n238#1:1289\n239#1:1290,7\n*E\n"})
            static final class C00682 extends SuspendLambda implements Function2<Pair<? extends ListingsInfo, ? extends OnePlatformListing>, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ OnePlatformListViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00682(OnePlatformListViewModel onePlatformListViewModel, Continuation<? super C00682> continuation) {
                    super(2, continuation);
                    this.this$0 = onePlatformListViewModel;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00682 c00682 = new C00682(this.this$0, continuation);
                    c00682.L$0 = obj;
                    return c00682;
                }

                public final Object invokeSuspend(Object obj) {
                    List listSortedWith;
                    Pair pair = (Pair) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    String preselectedSectionId = ((ListingsInfo) pair.getFirst()).getPreselectedSectionId();
                    if (preselectedSectionId != null) {
                        OnePlatformListViewModel onePlatformListViewModel = this.this$0;
                        List<OnePlatformTab> tabs = ((OnePlatformListing) pair.getSecond()).getTabs();
                        if (tabs != null && (listSortedWith = CollectionsKt.sortedWith(tabs, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$2$2$invokeSuspend$lambda$0$$inlined$sortedBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(Integer.valueOf(((OnePlatformTab) t).getOrder()), Integer.valueOf(((OnePlatformTab) t2).getOrder()));
                            }
                        })) != null) {
                            Iterator it = listSortedWith.iterator();
                            int i = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    i = -1;
                                    break;
                                }
                                if (Intrinsics.areEqual(((OnePlatformTab) it.next()).getProductTag(), preselectedSectionId)) {
                                    break;
                                }
                                i++;
                            }
                            if (i != -1) {
                                onePlatformListViewModel._selectedSectionIndex.setValue(new Triple(Boxing.boxInt(i), Boxing.boxBoolean(false), onePlatformListViewModel.isCurrentScrollingReachedBottom.getValue()));
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(Pair<ListingsInfo, OnePlatformListing> pair, Continuation<? super Unit> continuation) {
                    return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(OnePlatformListViewModel onePlatformListViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = onePlatformListViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    i iVarK = k.K(k.A(this.this$0._listingsInfo), k.A(this.this$0._uiConfig), new C00671(null));
                    C00682 c00682 = new C00682(this.this$0, null);
                    this.label = 1;
                    if (k.l(iVarK, c00682, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$3", f = "OnePlatformListViewModel.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ OnePlatformListViewModel this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$3$1, reason: invalid class name and collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nOnePlatformListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$1$3$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1288:1\n295#2,2:1289\n1#3:1291\n*S KotlinDebug\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$1$3$1\n*L\n309#1:1289,2\n*E\n"})
            static final class C00691<T> implements j {
                final /* synthetic */ OnePlatformListViewModel this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$1$3$1$WhenMappings */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                public static final /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[ProductBasketUseCase.ProductResult.values().length];
                        try {
                            iArr[ProductBasketUseCase.ProductResult.EXCEED_MAX_ALLOWED.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[ProductBasketUseCase.ProductResult.EXCEED_MAX_TRANSACTION_ALLOWED.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                C00691(OnePlatformListViewModel onePlatformListViewModel) {
                    this.this$0 = onePlatformListViewModel;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final OnePlatformSectionItem emit$lambda$0(OnePlatformSectionItem.Product product, OnePlatformSectionItem onePlatformSectionItem) {
                    Intrinsics.checkNotNullParameter(onePlatformSectionItem, "it");
                    if (onePlatformSectionItem instanceof OnePlatformSectionItem.Product) {
                        OnePlatformSectionItem.Product product2 = (OnePlatformSectionItem.Product) onePlatformSectionItem;
                        if (Intrinsics.areEqual(product2.getProductId(), product.getProductId())) {
                            OnePlatformSectionItem.Product productCopy = product2.copy();
                            productCopy.setMaxQuantityReached(true);
                            return productCopy;
                        }
                    }
                    return onePlatformSectionItem;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final OnePlatformSectionItem emit$lambda$1(OnePlatformSectionItem onePlatformSectionItem) {
                    Intrinsics.checkNotNullParameter(onePlatformSectionItem, "it");
                    if (!(onePlatformSectionItem instanceof OnePlatformSectionItem.Product)) {
                        return onePlatformSectionItem;
                    }
                    OnePlatformSectionItem.Product productCopy = ((OnePlatformSectionItem.Product) onePlatformSectionItem).copy();
                    productCopy.setMaxQuantityReached(true);
                    return productCopy;
                }

                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit((OnePlatformSectionItem.Product) obj, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(final OnePlatformSectionItem.Product product, Continuation<? super Unit> continuation) {
                    String listingsId;
                    List arrayList;
                    HKDLProductCatalog hKDLProductCatalog;
                    T next;
                    List arrayList2;
                    ListingsInfo listingsInfo = (ListingsInfo) this.this$0._listingsInfo.getValue();
                    if (listingsInfo == null || (listingsId = listingsInfo.getListingsId()) == null) {
                        return Unit.INSTANCE;
                    }
                    ProductBasketUseCase.ProductResult productResultAddProductToBasket = this.this$0.commerceResourceManager.getProductBasketUseCase().addProductToBasket(listingsId, product.getProductId(), product.getMaxQtyAllowedPerOrder(), (Integer) this.this$0._maxQuantityPerTransaction.getValue());
                    int i = WhenMappings.$EnumSwitchMapping$0[productResultAddProductToBasket.ordinal()];
                    if (i == 1) {
                        List list = (List) this.this$0._items.getValue();
                        if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.replaceAll(new UnaryOperator() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.b
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return OnePlatformListViewModel.AnonymousClass1.AnonymousClass3.C00691.emit$lambda$0(product, (OnePlatformSectionItem) obj);
                            }
                        });
                        this.this$0._items.setValue(arrayList);
                    } else if (i == 2) {
                        List list2 = (List) this.this$0._items.getValue();
                        if (list2 == null || (arrayList2 = CollectionsKt.toMutableList(list2)) == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.replaceAll(new UnaryOperator() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.c
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return OnePlatformListViewModel.AnonymousClass1.AnonymousClass3.C00691.emit$lambda$1((OnePlatformSectionItem) obj);
                            }
                        });
                        this.this$0._items.setValue(arrayList2);
                    }
                    this.this$0._addProductResult.setValue(productResultAddProductToBasket);
                    if (this.this$0._listingsInfo.getValue() != null && this.this$0._productList.getValue() != null) {
                        OnePlatformListViewModel onePlatformListViewModel = this.this$0;
                        Object value = onePlatformListViewModel._listingsInfo.getValue();
                        Intrinsics.checkNotNull(value);
                        String listingsId2 = ((ListingsInfo) value).getListingsId();
                        Object value2 = this.this$0._productList.getValue();
                        Intrinsics.checkNotNull(value2);
                        onePlatformListViewModel.refreshBasket(listingsId2, (List) value2);
                    }
                    AnalyticsActionHelper analyticsActionHelper = AnalyticsActionHelper.INSTANCE;
                    AnalyticsTracker analyticsTracker = this.this$0.analyticsTracker;
                    List list3 = (List) this.this$0._productList.getValue();
                    if (list3 != null) {
                        Iterator<T> it = list3.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = (T) null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), product.getProductId()));
                        hKDLProductCatalog = next;
                    } else {
                        hKDLProductCatalog = null;
                    }
                    analyticsActionHelper.trackActionOnClickProductListPlusButton(analyticsTracker, hKDLProductCatalog, listingsId, this.this$0.commerceResourceManager.getUiConfigUseCase().getUiConfig(), this.this$0.commonResourceManager.getFeatureConfig().getDecimalPlace());
                    ProductViewModel productViewModel = this.this$0.getProductViewModel();
                    if (productViewModel != null) {
                        productViewModel.updatePriceCalculateResponses(listingsId, null);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(OnePlatformListViewModel onePlatformListViewModel, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = onePlatformListViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    i iVar = this.this$0._addProductFlow;
                    C00691 c00691 = new C00691(this.this$0);
                    this.label = 1;
                    if (iVar.collect(c00691, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OnePlatformListViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OnePlatformListViewModel.this.commerceResourceManager.getMembershipUseCase().cleanCacheData();
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00651(OnePlatformListViewModel.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(OnePlatformListViewModel.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass3(OnePlatformListViewModel.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return OnePlatformListViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$addProduct$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$addProduct$1", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02521 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OnePlatformSectionItem.Product $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02521(OnePlatformSectionItem.Product product, Continuation<? super C02521> continuation) {
            super(2, continuation);
            this.$model = product;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02521(this.$model, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OnePlatformListViewModel.this._addProductChannel.d(this.$model);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$fetchAvailability$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel", f = "OnePlatformListViewModel.kt", i = {0, 0}, l = {784}, m = "fetchAvailability", n = {"productListingsId", "config"}, s = {"L$0", "L$1"}, v = 1)
    static final class C02531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C02531(Continuation<? super C02531> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnePlatformListViewModel.this.fetchAvailability(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$fetchPricing$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel", f = "OnePlatformListViewModel.kt", i = {}, l = {791}, m = "fetchPricing", n = {}, s = {}, v = 1)
    static final class C02541 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C02541(Continuation<? super C02541> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnePlatformListViewModel.this.fetchPricing(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$fetchProductListAndWriteToMemory$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel", f = "OnePlatformListViewModel.kt", i = {0, 0}, l = {971}, m = "fetchProductListAndWriteToMemory", n = {RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT}, s = {"L$0", "L$1"}, v = 1)
    static final class C02551 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C02551(Continuation<? super C02551> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnePlatformListViewModel.this.fetchProductListAndWriteToMemory(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$getItemList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel", f = "OnePlatformListViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {1112, 1121}, m = "getItemList", n = {"productList", "config", "orderFlow", "itemList", "relatedSectionIndex", "tabList", "titleLocalizeKey1", "descriptionLocalizeKey1", "productList", "config", "orderFlow", "itemList", "relatedSectionIndex", "tabList", "titleLocalizeKey1", "descriptionLocalizeKey1", "noticeBarDisplayModel1", "titleLocalizeKey2", "descriptionLocalizeKey2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10"}, v = 1)
    static final class C02561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02561(Continuation<? super C02561> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnePlatformListViewModel.this.getItemList(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$getMaxQuantityPerTransaction$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel", f = "OnePlatformListViewModel.kt", i = {0}, l = {1251}, m = "getMaxQuantityPerTransaction", n = {"config"}, s = {"L$0"}, v = 1)
    static final class C02571 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02571(Continuation<? super C02571> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnePlatformListViewModel.this.getMaxQuantityPerTransaction(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$getNoticeBar$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/commerce/hkdlcommercelib/view/NoticeBarDisplayModel2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/commerce/hkdlcommercelib/view/NoticeBarDisplayModel2;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$getNoticeBar$2", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super NoticeBarDisplayModel2>, Object> {
        final /* synthetic */ OnePlatformListing $config;
        final /* synthetic */ String $descriptionKey;
        final /* synthetic */ boolean $isNoticeBarDescExpanded;
        final /* synthetic */ String $titleKey;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, OnePlatformListing onePlatformListing, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$titleKey = str;
            this.$descriptionKey = str2;
            this.$config = onePlatformListing;
            this.$isNoticeBarDescExpanded = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = OnePlatformListViewModel.this.new AnonymousClass2(this.$titleKey, this.$descriptionKey, this.$config, this.$isNoticeBarDescExpanded, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OnePlatformListViewModel onePlatformListViewModel = OnePlatformListViewModel.this;
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(h.f(onePlatformListViewModel.applicationContext.getResources(), R.drawable.icon_info_purple, (Resources.Theme) null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            Drawable drawable = (Drawable) obj2;
            String strLocalize = ViewKt.localize(OnePlatformListViewModel.this.applicationContext, this.$titleKey);
            String strLocalize2 = ViewKt.localize(OnePlatformListViewModel.this.applicationContext, this.$descriptionKey);
            String storeCode = this.$config.getStoreCode();
            String storePropertyUrl = storeCode != null ? OnePlatformUiConfigKt.getStorePropertyUrl(storeCode) : null;
            if (StringsKt.isBlank(strLocalize) || Intrinsics.areEqual(strLocalize, this.$titleKey) || storePropertyUrl == null) {
                return null;
            }
            String value = AutomationID.GENERAL_CON_LISTING_ALERT.getValue();
            String value2 = AutomationID.GENERAL_CON_LISTING_ALERT_LBL_TITLE.getValue();
            String value3 = AutomationID.GENERAL_CON_LISTING_ALERT_BTN_SHOW_MORE.getValue();
            String value4 = AutomationID.GENERAL_CON_LISTING_ALERT_BTN_SHOW_LESS.getValue();
            String value5 = AutomationID.GENERAL_CON_LISTING_ALERT_LBL_DESCR.getValue();
            int i = R.dimen.font_size_14;
            return new NoticeBarDisplayModel2(null, value, value2, value3, value4, value5, drawable, Boxing.boxInt(R.color.hyperion_violet_100), null, strLocalize, this.$isNoticeBarDescExpanded, (StringsKt.isBlank(strLocalize2) || Intrinsics.areEqual(strLocalize2, this.$descriptionKey)) ? null : strLocalize2, ViewKt.localize(OnePlatformListViewModel.this.applicationContext, "page_intro.accordion.showmore.text"), ViewKt.localize(OnePlatformListViewModel.this.applicationContext, "page_intro.accordion.showless.text"), Boxing.boxInt(R.color.hyperion_violet_000), i, 0, 0, i, 0, 0, 0, i, 0, 12255489, null);
        }

        public final Object invoke(p0 p0Var, Continuation<? super NoticeBarDisplayModel2> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$getWaitTimeByPoiCode$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$getWaitTimeByPoiCode$2", f = "OnePlatformListViewModel.kt", i = {}, l = {983}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02582 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        final /* synthetic */ String $poiCode;
        int label;
        final /* synthetic */ OnePlatformListViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02582(String str, OnePlatformListViewModel onePlatformListViewModel, Continuation<? super C02582> continuation) {
            super(2, continuation);
            this.$poiCode = str;
            this.this$0 = onePlatformListViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02582(this.$poiCode, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$poiCode.length() <= 0) {
                    return null;
                }
                DataResourceUseCase dataResourceUseCase = this.this$0.commerceResourceManager.getDataResourceUseCase();
                String str = this.$poiCode;
                this.label = 1;
                obj = dataResourceUseCase.getWaitTimeContent(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (String) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$handleInitialisation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel", f = "OnePlatformListViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {383, 386, 389}, m = "handleInitialisation", n = {"keyPoi", "existingListingsId", OnePlatformActivity.KEY_SUB_FEATURE, "type", "$this$handleInitialisation_u24lambda_u240", "$i$a$-runCatching-OnePlatformListViewModel$handleInitialisation$2", "keyPoi", "existingListingsId", OnePlatformActivity.KEY_SUB_FEATURE, "type", "$this$handleInitialisation_u24lambda_u240", "$i$a$-runCatching-OnePlatformListViewModel$handleInitialisation$2", "keyPoi", "existingListingsId", OnePlatformActivity.KEY_SUB_FEATURE, "type", "$this$handleInitialisation_u24lambda_u240", "$i$a$-runCatching-OnePlatformListViewModel$handleInitialisation$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 1)
    static final class C02591 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C02591(Continuation<? super C02591> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnePlatformListViewModel.this.handleInitialisation(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onClickBackButton$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onClickBackButton$1", f = "OnePlatformListViewModel.kt", i = {}, l = {1266}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02601 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C02601(Continuation<? super C02601> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02601(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = OnePlatformListViewModel.this._finishActivityChannel;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (gVar.o(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OnePlatformListViewModel.this.commerceResourceManager.getMembershipUseCase().cleanCacheData();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onClickNoticeBar$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onClickNoticeBar$1", f = "OnePlatformListViewModel.kt", i = {}, l = {552}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02611 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02611(String str, Continuation<? super C02611> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02611(this.$id, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnePlatformListViewModel onePlatformListViewModel = OnePlatformListViewModel.this;
                String str = this.$id;
                this.label = 1;
                if (onePlatformListViewModel.updateNoticeBarDescExpendStatus(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onClickViewBasket$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onClickViewBasket$1", f = "OnePlatformListViewModel.kt", i = {0, 0}, l = {1279}, m = "invokeSuspend", n = {"it", "$i$a$-let-OnePlatformListViewModel$onClickViewBasket$1$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class C02621 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        C02621(Continuation<? super C02621> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02621(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ListingsInfo listingsInfo = (ListingsInfo) OnePlatformListViewModel.this._listingsInfo.getValue();
                if (listingsInfo != null) {
                    OnePlatformListViewModel onePlatformListViewModel = OnePlatformListViewModel.this;
                    AnalyticsActionHelper.INSTANCE.trackActionOnClickProductListViewBasket(onePlatformListViewModel.analyticsTracker, listingsInfo.getListingsId(), onePlatformListViewModel.commerceResourceManager.getUiConfigUseCase().getUiConfig());
                    kn0.g gVar = onePlatformListViewModel._routeToCheckoutEvent;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(listingsInfo);
                    this.I$0 = 0;
                    this.label = 1;
                    if (gVar.o(listingsInfo, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onErrorRefresh$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onErrorRefresh$1", f = "OnePlatformListViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {357, 362}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "listingsId", "$i$a$-runCatching-OnePlatformListViewModel$onErrorRefresh$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "listingsId", "$i$a$-runCatching-OnePlatformListViewModel$onErrorRefresh$1$1"}, s = {"L$0", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class C02631 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $existingListingsId;
        final /* synthetic */ String $keyPoi;
        final /* synthetic */ String $subFeature;
        final /* synthetic */ String $type;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02631(String str, String str2, String str3, String str4, Continuation<? super C02631> continuation) {
            super(2, continuation);
            this.$existingListingsId = str;
            this.$keyPoi = str2;
            this.$subFeature = str3;
            this.$type = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02631 c02631 = OnePlatformListViewModel.this.new C02631(this.$existingListingsId, this.$keyPoi, this.$subFeature, this.$type, continuation);
            c02631.L$0 = obj;
            return c02631;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0100, code lost:
        
            if (r7.handleInitialisation(r8, r9, r10, r11, r12) == r1) goto L42;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            C02631 c02631;
            Object obj2;
            String listingsId;
            String str;
            OnePlatformListViewModel onePlatformListViewModel;
            String str2;
            String str3;
            String str4;
            String str5;
            p0 p0Var;
            int i;
            ProductViewModel productViewModel;
            p0 p0Var2 = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            i = this.I$0;
                            str5 = (String) this.L$7;
                            p0Var = (p0) this.L$6;
                            String str6 = (String) this.L$5;
                            String str7 = (String) this.L$4;
                            String str8 = (String) this.L$3;
                            String str9 = (String) this.L$2;
                            OnePlatformListViewModel onePlatformListViewModel2 = (OnePlatformListViewModel) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            str = str6;
                            onePlatformListViewModel = onePlatformListViewModel2;
                            str2 = str7;
                            str3 = str8;
                            str4 = str9;
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            c02631 = this;
                        }
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        OnePlatformListViewModel onePlatformListViewModel3 = OnePlatformListViewModel.this;
                        Throwable th2 = Result.exceptionOrNull-impl(obj2);
                        if (th2 != null) {
                            onePlatformListViewModel3.showSystemErrorView(th2);
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    OnePlatformListViewModel onePlatformListViewModel4 = OnePlatformListViewModel.this;
                    String str10 = this.$existingListingsId;
                    String str11 = this.$keyPoi;
                    String str12 = this.$subFeature;
                    String str13 = this.$type;
                    try {
                        Result.Companion companion = Result.Companion;
                        onePlatformListViewModel4._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                        if (str10 == null) {
                            ListingsInfo listingsInfo = (ListingsInfo) onePlatformListViewModel4.listingsInfo.getValue();
                            listingsId = listingsInfo != null ? listingsInfo.getListingsId() : null;
                        } else {
                            listingsId = str10;
                        }
                        if (listingsId != null && (productViewModel = onePlatformListViewModel4.getProductViewModel()) != null) {
                            productViewModel.updatePriceCalculateResponses(listingsId, null);
                        }
                        OnePlatformListing onePlatformListing = (OnePlatformListing) onePlatformListViewModel4._uiConfig.getValue();
                        String storeCode = onePlatformListing != null ? onePlatformListing.getStoreCode() : null;
                        if (storeCode == null) {
                            storeCode = C4Constants.LogDomain.DEFAULT;
                        }
                        EntryPoint entryPoint = EntryPoint.PRODUCT_LIST;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.L$1 = onePlatformListViewModel4;
                        this.L$2 = str10;
                        this.L$3 = str11;
                        this.L$4 = str12;
                        this.L$5 = str13;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(listingsId);
                        this.I$0 = 0;
                        this.label = 1;
                        if (onePlatformListViewModel4.fetchProductListAndWriteToMemory(storeCode, entryPoint, this) != coroutine_suspended) {
                            str = str13;
                            onePlatformListViewModel = onePlatformListViewModel4;
                            str2 = str12;
                            str3 = str11;
                            str4 = str10;
                            str5 = listingsId;
                            p0Var = p0Var2;
                            i = 0;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        c02631 = this;
                        th = th;
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.L$6 = null;
                this.L$7 = null;
                this.I$0 = i;
                this.label = 2;
                c02631 = this;
            } catch (Throwable th5) {
                th = th5;
                c02631 = this;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onScrollStateChange$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onScrollStateChange$1", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02641 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02641(int i, Continuation<? super C02641> continuation) {
            super(2, continuation);
            this.$state = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02641(this.$state, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) OnePlatformListViewModel.this._items.getValue();
            if (list == null) {
                return Unit.INSTANCE;
            }
            if (this.$state == 0) {
                OnePlatformListViewModel onePlatformListViewModel = OnePlatformListViewModel.this;
                onePlatformListViewModel.handleSectionAutoScroll(((Number) onePlatformListViewModel.firstCompletelyVisibleItemPosition.getValue()).intValue(), list);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onScrolled$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onScrolled$1", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02651 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $deltaOffsetY;
        final /* synthetic */ int $firstCompletelyVisibleItemPosition;
        final /* synthetic */ int $firstVisibleItemPosition;
        final /* synthetic */ boolean $isReachedBottom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02651(int i, int i2, int i3, boolean z, Continuation<? super C02651> continuation) {
            super(2, continuation);
            this.$deltaOffsetY = i;
            this.$firstCompletelyVisibleItemPosition = i2;
            this.$firstVisibleItemPosition = i3;
            this.$isReachedBottom = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02651(this.$deltaOffsetY, this.$firstCompletelyVisibleItemPosition, this.$firstVisibleItemPosition, this.$isReachedBottom, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OnePlatformListViewModel.this.currentDeltaOffsetY = this.$deltaOffsetY;
            OnePlatformListViewModel.this.firstCompletelyVisibleItemPosition.setValue(Boxing.boxInt(this.$firstCompletelyVisibleItemPosition));
            OnePlatformListViewModel.this.firstVisibleItemPosition.setValue(Boxing.boxInt(this.$firstVisibleItemPosition));
            OnePlatformListViewModel.this._isStickyHeaderVisible.setValue(Boxing.boxBoolean(OnePlatformListViewModel.this.isItemListItemScrollToStickyHeader(this.$firstVisibleItemPosition)));
            OnePlatformListViewModel.this.isCurrentScrollingReachedBottom.setValue(Boxing.boxBoolean(this.$isReachedBottom));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onStart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$onStart$1", f = "OnePlatformListViewModel.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02661 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $existingListingsId;
        final /* synthetic */ String $keyPoi;
        final /* synthetic */ String $subFeature;
        final /* synthetic */ String $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02661(String str, String str2, String str3, String str4, Continuation<? super C02661> continuation) {
            super(2, continuation);
            this.$keyPoi = str;
            this.$existingListingsId = str2;
            this.$subFeature = str3;
            this.$type = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02661(this.$keyPoi, this.$existingListingsId, this.$subFeature, this.$type, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnePlatformListViewModel.this._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                OnePlatformListViewModel onePlatformListViewModel = OnePlatformListViewModel.this;
                String str = this.$keyPoi;
                String str2 = this.$existingListingsId;
                String str3 = this.$subFeature;
                String str4 = this.$type;
                this.label = 1;
                if (onePlatformListViewModel.handleInitialisation(str, str2, str3, str4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$proceedWhileReady$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel", f = "OnePlatformListViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {683, 710, 725, 759}, m = "proceedWhileReady", n = {"info", "keyPoi", "existingListingsId", OnePlatformActivity.KEY_SUB_FEATURE, "type", "listingItem", "poiLocationConfigUrl", "info", "keyPoi", "existingListingsId", OnePlatformActivity.KEY_SUB_FEATURE, "type", "listingItem", "poiLocationConfigUrl", "listingsId", "uiConfig", "info", "keyPoi", "existingListingsId", OnePlatformActivity.KEY_SUB_FEATURE, "type", "listingItem", "poiLocationConfigUrl", "listingsId", "uiConfig", "it", "productId", "$i$a$-let-OnePlatformListViewModel$proceedWhileReady$2", "$i$a$-let-OnePlatformListViewModel$proceedWhileReady$2$1", "info", "keyPoi", "existingListingsId", OnePlatformActivity.KEY_SUB_FEATURE, "type", "listingItem", "poiLocationConfigUrl"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 1)
    static final class C02671 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02671(Continuation<? super C02671> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnePlatformListViewModel.this.proceedWhileReady(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$refresh$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$refresh$1", f = "OnePlatformListViewModel.kt", i = {0}, l = {806}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    @Instrumented
    static final class C02681 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$refresh$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$refresh$1$1", f = "OnePlatformListViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {820, 855, 869, 881, 881}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "config", "productListingsId", "$i$a$-runCatching-OnePlatformListViewModel$refresh$1$1$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "config", "availability", "productListingsId", "$i$a$-runCatching-OnePlatformListViewModel$refresh$1$1$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "config", "availability", "productListingsId", "orderFLow", "productList", "$i$a$-runCatching-OnePlatformListViewModel$refresh$1$1$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "config", "availability", "productListingsId", "orderFLow", "productList", "itemsList", "it", "$i$a$-runCatching-OnePlatformListViewModel$refresh$1$1$1", "$i$a$-let-OnePlatformListViewModel$refresh$1$1$1$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "config", "availability", "productListingsId", "orderFLow", "productList", "itemsList", "it", "$i$a$-runCatching-OnePlatformListViewModel$refresh$1$1$1", "$i$a$-let-OnePlatformListViewModel$refresh$1$1$1$1"}, s = {"L$0", "L$2", "L$3", "L$4", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1"}, v = 1)
        @SourceDebugExtension({"SMAP\nOnePlatformListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$refresh$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1288:1\n808#2,11:1289\n*S KotlinDebug\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$refresh$1$1\n*L\n884#1:1289,11\n*E\n"})
        static final class C00701 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
            int I$0;
            int I$1;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$10;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            Object L$9;
            int label;
            final /* synthetic */ OnePlatformListViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00701(OnePlatformListViewModel onePlatformListViewModel, Continuation<? super C00701> continuation) {
                super(2, continuation);
                this.this$0 = onePlatformListViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00701 c00701 = new C00701(this.this$0, continuation);
                c00701.L$0 = obj;
                return c00701;
            }

            /* JADX WARN: Failed to calculate best type for var: r12v17 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v17 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r12v18 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v18 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r12v19 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v19 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r14v10 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v10 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r14v16 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v16 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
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
            /*  JADX ERROR: Types fix failed
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v2 ??, new type: boolean
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                Caused by: java.lang.NullPointerException
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                /*
                    Method dump skipped, instruction units count: 1138
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel.C02681.C00701.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        C02681(Continuation<? super C02681> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02681 c02681 = OnePlatformListViewModel.this.new C02681(continuation);
            c02681.L$0 = obj;
            return c02681;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                C00701 c00701 = new C00701(OnePlatformListViewModel.this, null);
                this.L$0 = p0Var;
                this.label = 1;
                obj = kotlinx.coroutines.i.g(l0VarB, c00701, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object obj3 = ((Result) obj).unbox-impl();
            OnePlatformListViewModel onePlatformListViewModel = OnePlatformListViewModel.this;
            if (Result.isSuccess-impl(obj3)) {
                onePlatformListViewModel._loadingState.setValue(LoadingState.Completed.INSTANCE);
                onePlatformListViewModel.trackPageEvent();
            }
            OnePlatformListViewModel onePlatformListViewModel2 = OnePlatformListViewModel.this;
            Throwable th = Result.exceptionOrNull-impl(obj3);
            if (th != null) {
                onePlatformListViewModel2._loadingState.setValue(LoadingState.Completed.INSTANCE);
                onePlatformListViewModel2._viewContainerVisibility.setValue(Boxing.boxInt(8));
                onePlatformListViewModel2._toolBarTitle.setValue(C4Constants.LogDomain.DEFAULT);
                th.toString();
                onePlatformListViewModel2._viewContainerVisibility.setValue(Boxing.boxInt(8));
                try {
                    obj2 = Result.constructor-impl((AkamaiUDSErrorResponse) GsonInstrumentation.fromJson(new Gson(), th.getLocalizedMessage(), AkamaiUDSErrorResponse.class));
                } catch (Throwable th2) {
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                AkamaiUDSErrorResponse akamaiUDSErrorResponse = (AkamaiUDSErrorResponse) (Result.isFailure-impl(obj2) ? null : obj2);
                if (akamaiUDSErrorResponse != null) {
                    Pair<String, String> errorTitleResAndDescriptionRes = HKDLCoreApiErrorHelper.INSTANCE.getErrorTitleResAndDescriptionRes(akamaiUDSErrorResponse, "listing");
                    String str = (String) errorTitleResAndDescriptionRes.component1();
                    String str2 = (String) errorTitleResAndDescriptionRes.component2();
                    d0 d0Var = onePlatformListViewModel2._emptyViewState;
                    EmptyStatus emptyStatus = EmptyStatus.SystemError;
                    emptyStatus.setTitle(str);
                    emptyStatus.setContent(str2);
                    d0Var.setValue(emptyStatus);
                    onePlatformListViewModel2.crashHelper.recordHandledException(new Exception("generic full page error"));
                    onePlatformListViewModel2._viewBasketContainerVisibility.setValue(Boxing.boxInt(0));
                    Integer httpCode = akamaiUDSErrorResponse.getHttpCode();
                    if (httpCode != null && httpCode.intValue() == 401) {
                        Intrinsics.areEqual(akamaiUDSErrorResponse.getErrorCode(), NetworkConstant.ERROR_DOWNSTREAM_AUTHENTICATION_FAILED);
                    }
                } else {
                    onePlatformListViewModel2._viewBasketContainerVisibility.setValue(Boxing.boxInt(0));
                    onePlatformListViewModel2._emptyViewState.setValue(EmptyStatus.SystemError);
                    onePlatformListViewModel2.crashHelper.recordHandledException(new Exception("generic full page unexpected error"));
                }
                onePlatformListViewModel2._isInitializationReady.setValue(Boxing.boxBoolean(false));
                if (onePlatformListViewModel2._emptyViewState.getValue() == EmptyStatus.SystemError) {
                    AnalyticsPageHelper.trackSystemErrorPageEvent$default(AnalyticsPageHelper.INSTANCE, onePlatformListViewModel2.analyticsTracker, null, null, null, 14, null);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$setSelectedSectionIndex$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$setSelectedSectionIndex$1", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02691 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $index;
        final /* synthetic */ String $tabName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02691(String str, int i, Continuation<? super C02691> continuation) {
            super(2, continuation);
            this.$tabName = str;
            this.$index = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02691(this.$tabName, this.$index, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AnalyticsActionHelper analyticsActionHelper = AnalyticsActionHelper.INSTANCE;
            AnalyticsTracker analyticsTracker = OnePlatformListViewModel.this.analyticsTracker;
            ListingsInfo listingsInfo = (ListingsInfo) OnePlatformListViewModel.this.listingsInfo.getValue();
            analyticsActionHelper.trackActionOnClickProductListCategoryTab(analyticsTracker, listingsInfo != null ? listingsInfo.getListingsId() : null, OnePlatformListViewModel.this.commerceResourceManager.getUiConfigUseCase().getUiConfig(), this.$tabName);
            OnePlatformListViewModel.this.isCurrentScrollingReachedBottom.setValue(Boxing.boxBoolean(false));
            OnePlatformListViewModel.this._selectedSectionIndex.setValue(new Triple(Boxing.boxInt(this.$index), Boxing.boxBoolean(false), OnePlatformListViewModel.this.isCurrentScrollingReachedBottom.getValue()));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$startPollingWaitTimeProperty$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$startPollingWaitTimeProperty$1", f = "OnePlatformListViewModel.kt", i = {0, 0, 1, 1, 2, 2}, l = {C4Constants.WebSocketError.DATA_ERROR, C4Constants.WebSocketError.DATA_ERROR, 1005}, m = "invokeSuspend", n = {"$this$launch", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "$this$launch", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "$this$launch", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class C02701 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C02701(Continuation<? super C02701> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02701 c02701 = OnePlatformListViewModel.this.new C02701(continuation);
            c02701.L$0 = obj;
            return c02701;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003c  */
        /* JADX WARN: Code duplicated, block: B:15:0x0042  */
        /* JADX WARN: Code duplicated, block: B:17:0x0052  */
        /* JADX WARN: Code duplicated, block: B:22:0x0063  */
        /* JADX WARN: Code duplicated, block: B:25:0x007c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0081  */
        /* JADX WARN: Code duplicated, block: B:28:0x0084  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00ce -> B:13:0x003c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 212
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel.C02701.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$toggleDescExpansion$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$toggleDescExpansion$1", f = "OnePlatformListViewModel.kt", i = {}, l = {620}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02711 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C02711(Continuation<? super C02711> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02711(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnePlatformListViewModel.this._isDescExpanded.setValue(Boxing.boxBoolean(!((Boolean) OnePlatformListViewModel.this._isDescExpanded.getValue()).booleanValue()));
                OnePlatformListViewModel onePlatformListViewModel = OnePlatformListViewModel.this;
                this.label = 1;
                if (onePlatformListViewModel.updateShowTimeAndDescriptionMaxLines(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$updateFilterTabSelection$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$updateFilterTabSelection$2", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOnePlatformListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$updateFilterTabSelection$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1288:1\n1563#2:1289\n1634#2,3:1290\n*S KotlinDebug\n*F\n+ 1 OnePlatformListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/viewmodel/OnePlatformListViewModel$updateFilterTabSelection$2\n*L\n540#1:1289\n540#1:1290,3\n*E\n"})
    static final class C02722 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $selectedIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02722(int i, Continuation<? super C02722> continuation) {
            super(2, continuation);
            this.$selectedIndex = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final OnePlatformSectionItem invokeSuspend$lambda$0(int i, OnePlatformSectionItem onePlatformSectionItem) {
            boolean z = onePlatformSectionItem instanceof OnePlatformSectionItem.ItemFilterTabSection;
            OnePlatformSectionItem onePlatformSectionItem2 = onePlatformSectionItem;
            if (z) {
                ArrayList arrayList = null;
                OnePlatformSectionItem.ItemFilterTabSection itemFilterTabSectionCopy$default = OnePlatformSectionItem.ItemFilterTabSection.copy$default((OnePlatformSectionItem.ItemFilterTabSection) onePlatformSectionItem, null, 1, null);
                List<OnePlatformSection> list = itemFilterTabSectionCopy$default.getList();
                if (list != null) {
                    List<OnePlatformSection> list2 = list;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    for (OnePlatformSection onePlatformSection : list2) {
                        arrayList.add(OnePlatformSection.copy$default(onePlatformSection, null, null, 0, null, onePlatformSection.getSectionIndex() == i, 15, null));
                    }
                }
                itemFilterTabSectionCopy$default.setList(arrayList);
                onePlatformSectionItem2 = itemFilterTabSectionCopy$default;
            }
            return onePlatformSectionItem2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02722(this.$selectedIndex, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List arrayList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) OnePlatformListViewModel.this._items.getValue();
            if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
                arrayList = new ArrayList();
            }
            final int i = this.$selectedIndex;
            arrayList.replaceAll(new UnaryOperator() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.d
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return OnePlatformListViewModel.C02722.invokeSuspend$lambda$0(i, (OnePlatformSectionItem) obj2);
                }
            });
            OnePlatformListViewModel.this._items.setValue(arrayList);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$updateNoticeBarDescExpendStatus$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$updateNoticeBarDescExpendStatus$2", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02732 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02732(String str, Continuation<? super C02732> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final OnePlatformSectionItem invokeSuspend$lambda$0(String str, OnePlatformSectionItem onePlatformSectionItem) {
            if (!(onePlatformSectionItem instanceof OnePlatformSectionItem.NoticeBar)) {
                return onePlatformSectionItem;
            }
            OnePlatformSectionItem.NoticeBar noticeBar = (OnePlatformSectionItem.NoticeBar) onePlatformSectionItem;
            if (!Intrinsics.areEqual(noticeBar.getNoticeBarDisplayModel().getId(), str)) {
                return onePlatformSectionItem;
            }
            OnePlatformSectionItem.NoticeBar noticeBarCopy$default = OnePlatformSectionItem.NoticeBar.copy$default(noticeBar, null, 1, null);
            noticeBarCopy$default.setNoticeBarDisplayModel(NoticeBarDisplayModel2.copy$default(noticeBarCopy$default.getNoticeBarDisplayModel(), null, null, null, null, null, null, null, null, null, null, !noticeBarCopy$default.getNoticeBarDisplayModel().isDescriptionVisible(), null, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16776191, null));
            return noticeBarCopy$default;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02732(this.$id, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List arrayList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) OnePlatformListViewModel.this._items.getValue();
            if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
                arrayList = new ArrayList();
            }
            final String str = this.$id;
            arrayList.replaceAll(new UnaryOperator() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.e
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return OnePlatformListViewModel.C02732.invokeSuspend$lambda$0(str, (OnePlatformSectionItem) obj2);
                }
            });
            OnePlatformListViewModel.this._items.setValue(arrayList);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$updateShowTimeAndDescriptionMaxLines$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$updateShowTimeAndDescriptionMaxLines$2", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02742 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C02742(Continuation<? super C02742> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final OnePlatformSectionItem invokeSuspend$lambda$0(boolean z, OnePlatformListViewModel onePlatformListViewModel, OnePlatformSectionItem onePlatformSectionItem) {
            boolean z2 = onePlatformSectionItem instanceof OnePlatformSectionItem.Header;
            OnePlatformSectionItem onePlatformSectionItem2 = onePlatformSectionItem;
            if (z2) {
                OnePlatformSectionItem.Header headerCopy$default = OnePlatformSectionItem.Header.copy$default((OnePlatformSectionItem.Header) onePlatformSectionItem, null, null, 0, null, null, null, 63, null);
                headerCopy$default.setShowMoreText(ViewKt.localize(onePlatformListViewModel.applicationContext, z ? "page_intro.accordion.showless.text" : "page_intro.accordion.showmore.text"));
                headerCopy$default.setDescMaxLines(z ? Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS : 2);
                onePlatformSectionItem2 = headerCopy$default;
            }
            return onePlatformSectionItem2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02742(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List arrayList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final boolean zBooleanValue = ((Boolean) OnePlatformListViewModel.this._isDescExpanded.getValue()).booleanValue();
            List list = (List) OnePlatformListViewModel.this._items.getValue();
            if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
                arrayList = new ArrayList();
            }
            final OnePlatformListViewModel onePlatformListViewModel = OnePlatformListViewModel.this;
            arrayList.replaceAll(new UnaryOperator() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.f
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return OnePlatformListViewModel.C02742.invokeSuspend$lambda$0(zBooleanValue, onePlatformListViewModel, (OnePlatformSectionItem) obj2);
                }
            });
            OnePlatformListViewModel.this._items.setValue(arrayList);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$updateWaitTime$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$updateWaitTime$2", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02752 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $waitTimeText;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02752(String str, Continuation<? super C02752> continuation) {
            super(2, continuation);
            this.$waitTimeText = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final OnePlatformSectionItem invokeSuspend$lambda$0(String str, OnePlatformSectionItem onePlatformSectionItem) {
            if (!(onePlatformSectionItem instanceof OnePlatformSectionItem.Header)) {
                return onePlatformSectionItem;
            }
            OnePlatformSectionItem.Header headerCopy$default = OnePlatformSectionItem.Header.copy$default((OnePlatformSectionItem.Header) onePlatformSectionItem, null, null, 0, null, null, null, 63, null);
            headerCopy$default.setWaitTime(str);
            return headerCopy$default;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePlatformListViewModel.this.new C02752(this.$waitTimeText, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List arrayList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) OnePlatformListViewModel.this._items.getValue();
            if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
                arrayList = new ArrayList();
            }
            final String str = this.$waitTimeText;
            arrayList.replaceAll(new UnaryOperator() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.g
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return OnePlatformListViewModel.C02752.invokeSuspend$lambda$0(str, (OnePlatformSectionItem) obj2);
                }
            });
            OnePlatformListViewModel.this._items.setValue(arrayList);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(OnePlatformListViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.a
            public final Object invoke(Object obj) {
                return OnePlatformListViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    @Inject
    public OnePlatformListViewModel(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCommerceResourceManager hKDLCommerceResourceManager, AnalyticsTracker analyticsTracker, n nVar) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(hKDLCommerceResourceManager, "commerceResourceManager");
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.applicationContext = context;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.commerceResourceManager = hKDLCommerceResourceManager;
        this.analyticsTracker = analyticsTracker;
        this.crashHelper = nVar;
        this.defaultPollingWaitTimeInterval = 300;
        this.pollingWaitTimeInterval = 300;
        d0<List<OnePlatformSectionItem>> d0VarA = s0.a((Object) null);
        this._items = d0VarA;
        this.items = d0VarA;
        this._productList = s0.a((Object) null);
        this._uiConfig = s0.a((Object) null);
        this._maxQuantityPerTransaction = s0.a(20);
        d0<ListingsInfo> d0VarA2 = s0.a((Object) null);
        this._listingsInfo = d0VarA2;
        this.listingsInfo = d0VarA2;
        Boolean bool = Boolean.FALSE;
        this._selectedSectionIndex = s0.a(new Triple(0, bool, bool));
        this.firstCompletelyVisibleItemPosition = s0.a(0);
        this.firstVisibleItemPosition = s0.a(0);
        this.isCurrentScrollingReachedBottom = s0.a(bool);
        d0<String> d0VarA3 = s0.a(C4Constants.LogDomain.DEFAULT);
        this._toolBarTitle = d0VarA3;
        this.toolBarTitle = d0VarA3;
        d0<Pair<String, String>> d0VarA4 = s0.a(new Pair(C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT));
        this._viewBasketRedDotText = d0VarA4;
        this.viewBasketRedDotText = d0VarA4;
        d0<Pair<String, String>> d0VarA5 = s0.a(new Pair(C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT));
        this._viewBasketText = d0VarA5;
        this.viewBasketText = d0VarA5;
        d0<Integer> d0VarA6 = s0.a(8);
        this._viewBasketContainerVisibility = d0VarA6;
        this.viewBasketContainerVisibility = d0VarA6;
        this.viewBasketSeparatorVisibility = d0VarA6;
        this._isDescExpanded = s0.a(Boolean.TRUE);
        this._descText = s0.a((Object) null);
        this._headingText = s0.a((Object) null);
        d0<Integer> d0VarA7 = s0.a(0);
        this._viewContainerVisibility = d0VarA7;
        this.viewContainerVisibility = d0VarA7;
        this._errorEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        d0<EmptyStatus> d0VarA8 = s0.a((Object) null);
        this._emptyViewState = d0VarA8;
        this.emptyViewState = d0VarA8;
        this._routeToCheckoutEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this.itemsScrollToPosition = s0.a(0);
        d0<LoadingState> d0VarA9 = s0.a(LoadingState.Completed.INSTANCE);
        this._loadingState = d0VarA9;
        this.loadingState = d0VarA9;
        kn0.g<OnePlatformSectionItem.Product> gVarB = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._addProductChannel = gVarB;
        this._addProductFlow = k.W(gVarB);
        this._addProductResult = s0.a((Object) null);
        kn0.g<IRoute> gVarB2 = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeChannel = gVarB2;
        this.routeFlow = k.W(gVarB2);
        kn0.g<Unit> gVarB3 = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._finishActivityChannel = gVarB3;
        this.finishActivityFlow = k.W(gVarB3);
        d0<Boolean> d0VarA10 = s0.a(bool);
        this._isInitializationReady = d0VarA10;
        this.isInitializationReady = k.c(d0VarA10);
        d0<Boolean> d0VarA11 = s0.a(bool);
        this._isStickyHeaderVisible = d0VarA11;
        this.isStickyHeaderVisible = k.c(d0VarA11);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnePlatformListViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        po.b bVar = (Application) objA;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        po.a aVarS = bVar.s();
        Object applicationContext = bVar.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider");
        HKDLCommerceComponent hKDLCommerceComponent = ((HKDLCommerceComponentProvider) applicationContext).getHKDLCommerceComponent();
        Context applicationContext2 = bVar.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        HKDLCommonResourceManager commonResourceManager = hKDLCommerceComponent.getCommonResourceManager();
        HKDLCommerceResourceManager commerceResourceManager = hKDLCommerceComponent.getCommerceResourceManager();
        AnalyticsTracker analyticsTracker = new AnalyticsTracker(aVarS.c());
        n nVarA = aVarS.a();
        Intrinsics.checkNotNullExpressionValue(nVarA, "getCrashHelper(...)");
        return new OnePlatformListViewModel(applicationContext2, commonResourceManager, commerceResourceManager, analyticsTracker, nVarA);
    }

    public static final /* synthetic */ AnalyticsTracker access$getAnalyticsTracker$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel.analyticsTracker;
    }

    public static final /* synthetic */ Context access$getApplicationContext$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel.applicationContext;
    }

    public static final /* synthetic */ HKDLCommerceResourceManager access$getCommerceResourceManager$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel.commerceResourceManager;
    }

    public static final /* synthetic */ HKDLCommonResourceManager access$getCommonResourceManager$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel.commonResourceManager;
    }

    public static final /* synthetic */ int access$getDefaultPollingWaitTimeInterval$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel.defaultPollingWaitTimeInterval;
    }

    public static final /* synthetic */ Object access$getItemList(OnePlatformListViewModel onePlatformListViewModel, List list, OnePlatformListing onePlatformListing, String str, Continuation continuation) {
        return onePlatformListViewModel.getItemList(list, onePlatformListing, str, continuation);
    }

    public static final /* synthetic */ StateFlow access$getListingsInfo$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel.listingsInfo;
    }

    public static final /* synthetic */ Object access$getMaxQuantityPerTransaction(OnePlatformListViewModel onePlatformListViewModel, OnePlatformListing onePlatformListing, Continuation continuation) {
        return onePlatformListViewModel.getMaxQuantityPerTransaction(onePlatformListing, continuation);
    }

    public static final /* synthetic */ Object access$getWaitTimeByPoiCode(OnePlatformListViewModel onePlatformListViewModel, String str, Continuation continuation) {
        return onePlatformListViewModel.getWaitTimeByPoiCode(str, continuation);
    }

    public static final /* synthetic */ d0 access$get_descText$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._descText;
    }

    public static final /* synthetic */ d0 access$get_emptyViewState$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._emptyViewState;
    }

    public static final /* synthetic */ d0 access$get_headingText$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._headingText;
    }

    public static final /* synthetic */ d0 access$get_items$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._items;
    }

    public static final /* synthetic */ d0 access$get_loadingState$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._loadingState;
    }

    public static final /* synthetic */ d0 access$get_maxQuantityPerTransaction$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._maxQuantityPerTransaction;
    }

    public static final /* synthetic */ d0 access$get_productList$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._productList;
    }

    public static final /* synthetic */ d0 access$get_toolBarTitle$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._toolBarTitle;
    }

    public static final /* synthetic */ d0 access$get_uiConfig$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._uiConfig;
    }

    public static final /* synthetic */ d0 access$get_viewBasketContainerVisibility$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._viewBasketContainerVisibility;
    }

    public static final /* synthetic */ d0 access$get_viewContainerVisibility$p(OnePlatformListViewModel onePlatformListViewModel) {
        return onePlatformListViewModel._viewContainerVisibility;
    }

    public static final /* synthetic */ boolean access$isStoreClosed(OnePlatformListViewModel onePlatformListViewModel, AvailabilityData availabilityData) {
        return onePlatformListViewModel.isStoreClosed(availabilityData);
    }

    public static final /* synthetic */ void access$refreshBasket(OnePlatformListViewModel onePlatformListViewModel, String str, List list) {
        onePlatformListViewModel.refreshBasket(str, list);
    }

    public static final /* synthetic */ void access$setPollingWaitTimeInterval$p(OnePlatformListViewModel onePlatformListViewModel, int i) {
        onePlatformListViewModel.pollingWaitTimeInterval = i;
    }

    public static final /* synthetic */ void access$set_analyticsKeys$p(OnePlatformListViewModel onePlatformListViewModel, AnalyticsKeys analyticsKeys) {
        onePlatformListViewModel._analyticsKeys = analyticsKeys;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchAvailability(Continuation<? super Unit> continuation) {
        C02531 c02531;
        String listingsId;
        ProductViewModel productViewModel;
        if (continuation instanceof C02531) {
            c02531 = (C02531) continuation;
            int i = c02531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02531.label = i - Integer.MIN_VALUE;
            } else {
                c02531 = new C02531(continuation);
            }
        } else {
            c02531 = new C02531(continuation);
        }
        Object availability = c02531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02531.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(availability);
            ListingsInfo listingsInfo = (ListingsInfo) this.listingsInfo.getValue();
            if (listingsInfo == null || (listingsId = listingsInfo.getListingsId()) == null) {
                listingsId = C4Constants.LogDomain.DEFAULT;
            }
            OnePlatformListing localConfig = this.commerceResourceManager.getConfigProductListUseCase().getLocalConfig(listingsId);
            if (localConfig == null) {
                return Unit.INSTANCE;
            }
            OnePlatformProductListUseCase onePlatformProductListUseCase = this.commerceResourceManager.getOnePlatformProductListUseCase();
            c02531.L$0 = SpillingKt.nullOutSpilledVariable(listingsId);
            c02531.L$1 = SpillingKt.nullOutSpilledVariable(localConfig);
            c02531.label = 1;
            availability = onePlatformProductListUseCase.getAvailability(localConfig, c02531);
            if (availability == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(availability);
        }
        AvailabilityData availabilityData = (AvailabilityData) availability;
        if (availabilityData != null && (productViewModel = this.productViewModel) != null) {
            productViewModel.updateAvailability(availabilityData);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchPricing(Continuation<? super Unit> continuation) {
        C02541 c02541;
        ProductViewModel productViewModel;
        if (continuation instanceof C02541) {
            c02541 = (C02541) continuation;
            int i = c02541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02541.label = i - Integer.MIN_VALUE;
            } else {
                c02541 = new C02541(continuation);
            }
        } else {
            c02541 = new C02541(continuation);
        }
        Object pricing = c02541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02541.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(pricing);
            OnePlatformProductListUseCase onePlatformProductListUseCase = this.commerceResourceManager.getOnePlatformProductListUseCase();
            c02541.label = 1;
            pricing = onePlatformProductListUseCase.getPricing(c02541);
            if (pricing == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(pricing);
        }
        List<ProductDiscountPrice> list = (List) pricing;
        if (list != null && (productViewModel = this.productViewModel) != null) {
            productViewModel.updatePricing(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchProductListAndWriteToMemory(String str, EntryPoint entryPoint, Continuation<? super Unit> continuation) {
        C02551 c02551;
        if (continuation instanceof C02551) {
            c02551 = (C02551) continuation;
            int i = c02551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02551.label = i - Integer.MIN_VALUE;
            } else {
                c02551 = new C02551(continuation);
            }
        } else {
            c02551 = new C02551(continuation);
        }
        Object objFetchProductList = c02551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02551.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchProductList);
            HKDLCommerceResourceManager hKDLCommerceResourceManager = this.commerceResourceManager;
            c02551.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c02551.L$1 = SpillingKt.nullOutSpilledVariable(entryPoint);
            c02551.label = 1;
            objFetchProductList = hKDLCommerceResourceManager.fetchProductList(str, entryPoint, c02551);
            if (objFetchProductList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFetchProductList);
        }
        List<HKDLProductCatalog> list = (List) objFetchProductList;
        ProductViewModel productViewModel = this.productViewModel;
        if (productViewModel != null) {
            productViewModel.updateProductList(list);
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object fetchProductListAndWriteToMemory$default(OnePlatformListViewModel onePlatformListViewModel, String str, EntryPoint entryPoint, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            entryPoint = null;
        }
        return onePlatformListViewModel.fetchProductListAndWriteToMemory(str, entryPoint, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int getFirstSectionIndexByFirstItemOnScreenPosition(List<? extends OnePlatformSectionItem> list, int i) throws NoWhenBranchMatchedException {
        OnePlatformSectionItem onePlatformSectionItem;
        int i2;
        List list2 = (List) this.items.getValue();
        if (list2 == null || (onePlatformSectionItem = (OnePlatformSectionItem) CollectionsKt.getOrNull(list2, i)) == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Integer numValueOf = ((OnePlatformSectionItem) next) instanceof OnePlatformSectionItem.Section ? Integer.valueOf(i3) : null;
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
            i3 = i4;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int iIntValue = ((Number) obj).intValue();
            if (onePlatformSectionItem instanceof OnePlatformSectionItem.Divider) {
                i2 = i + 1;
            } else {
                if (!(onePlatformSectionItem instanceof OnePlatformSectionItem.Product) && !(onePlatformSectionItem instanceof OnePlatformSectionItem.Section) && !(onePlatformSectionItem instanceof OnePlatformSectionItem.Header) && !(onePlatformSectionItem instanceof OnePlatformSectionItem.NoticeBar) && !(onePlatformSectionItem instanceof OnePlatformSectionItem.ItemFilterTabSection)) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = i;
            }
            if (iIntValue <= i2) {
                arrayList2.add(obj);
            }
        }
        Integer num = (Integer) CollectionsKt.maxOrNull(arrayList2);
        Object orNull = CollectionsKt.getOrNull(list, num != null ? num.intValue() : 0);
        OnePlatformSectionItem.Section section = orNull instanceof OnePlatformSectionItem.Section ? (OnePlatformSectionItem.Section) orNull : null;
        if (section != null) {
            return section.getSectionIndex();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x035d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0380  */
    /* JADX WARN: Code duplicated, block: B:110:0x0388  */
    /* JADX WARN: Code duplicated, block: B:113:0x039d  */
    /* JADX WARN: Code duplicated, block: B:114:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:118:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:128:0x032e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0314 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0133  */
    /* JADX WARN: Code duplicated, block: B:34:0x0141  */
    /* JADX WARN: Code duplicated, block: B:37:0x015b  */
    /* JADX WARN: Code duplicated, block: B:38:0x015d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0168  */
    /* JADX WARN: Code duplicated, block: B:42:0x016a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0175  */
    /* JADX WARN: Code duplicated, block: B:48:0x01af  */
    /* JADX WARN: Code duplicated, block: B:51:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:53:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01db  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:77:0x022d  */
    /* JADX WARN: Code duplicated, block: B:79:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:86:0x0301 A[LOOP:2: B:84:0x02fb->B:86:0x0301, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x031a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0328  */
    /* JADX WARN: Code duplicated, block: B:93:0x032a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0344  */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x0175, please report this as an issue */
    public final Object getItemList(List<HKDLProductCatalog> list, OnePlatformListing onePlatformListing, String str, Continuation<? super List<? extends OnePlatformSectionItem>> continuation) {
        C02561 c02561;
        Ref.IntRef intRef;
        List<HKDLProductCatalog> list2;
        Object noticeBar;
        String str2;
        String str3;
        ArrayList arrayList;
        List list3;
        String str4;
        OnePlatformListing onePlatformListing2;
        List list4;
        Ref.IntRef intRef2;
        String str5;
        List<HKDLProductCatalog> list5;
        ArrayList arrayList2;
        NoticeBarDisplayModel2 noticeBarDisplayModel2;
        NoticeBarDisplayModel2 noticeBarDisplayModel3;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        ArrayList arrayList3;
        boolean z;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i;
        List mutableList;
        boolean z2;
        int i2;
        OnePlatformTab onePlatformTab;
        ArrayList arrayList6;
        boolean z3;
        Iterator it;
        ArrayList arrayList7;
        boolean z4;
        List<String> productTag;
        boolean zContains;
        boolean z5;
        ListingsInfo listingsInfo;
        String listingsId;
        OnePlatformListViewModel onePlatformListViewModel = this;
        if (continuation instanceof C02561) {
            c02561 = (C02561) continuation;
            int i3 = c02561.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c02561.label = i3 - Integer.MIN_VALUE;
            } else {
                c02561 = onePlatformListViewModel.new C02561(continuation);
            }
        } else {
            c02561 = onePlatformListViewModel.new C02561(continuation);
        }
        C02561 c02562 = c02561;
        Object noticeBar2 = c02562.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c02562.label;
        String strLocalize = null;
        boolean z6 = true;
        if (i4 == 0) {
            ResultKt.throwOnFailure(noticeBar2);
            ArrayList arrayList8 = new ArrayList();
            intRef = new Ref.IntRef();
            List<OnePlatformTab> tabs = onePlatformListing.getTabs();
            List listSortedWith = tabs != null ? CollectionsKt.sortedWith(tabs, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$getItemList$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((OnePlatformTab) t).getOrder()), Integer.valueOf(((OnePlatformTab) t2).getOrder()));
                }
            }) : null;
            list2 = list;
            c02562.L$0 = list2;
            c02562.L$1 = onePlatformListing;
            c02562.L$2 = str;
            c02562.L$3 = arrayList8;
            c02562.L$4 = intRef;
            c02562.L$5 = listSortedWith;
            c02562.L$6 = SpillingKt.nullOutSpilledVariable("store_listing.title.alert_msg.text");
            c02562.L$7 = SpillingKt.nullOutSpilledVariable("store_listing.text.alert_msg.text");
            c02562.label = 1;
            noticeBar = onePlatformListViewModel.getNoticeBar(onePlatformListing, "store_listing.title.alert_msg.text", "store_listing.text.alert_msg.text", false, c02562);
            if (noticeBar != coroutine_suspended) {
                str2 = "store_listing.title.alert_msg.text";
                str3 = "store_listing.text.alert_msg.text";
                arrayList = arrayList8;
                list3 = listSortedWith;
                str4 = str;
                onePlatformListing2 = onePlatformListing;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            str3 = (String) c02562.L$7;
            str2 = (String) c02562.L$6;
            List list6 = (List) c02562.L$5;
            Ref.IntRef intRef3 = (Ref.IntRef) c02562.L$4;
            ArrayList arrayList9 = (ArrayList) c02562.L$3;
            str4 = (String) c02562.L$2;
            OnePlatformListing onePlatformListing3 = (OnePlatformListing) c02562.L$1;
            List<HKDLProductCatalog> list7 = (List) c02562.L$0;
            ResultKt.throwOnFailure(noticeBar2);
            noticeBar = noticeBar2;
            onePlatformListing2 = onePlatformListing3;
            list2 = list7;
            arrayList = arrayList9;
            intRef = intRef3;
            list3 = list6;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            noticeBarDisplayModel2 = (NoticeBarDisplayModel2) c02562.L$8;
            list4 = (List) c02562.L$5;
            intRef2 = (Ref.IntRef) c02562.L$4;
            arrayList2 = (ArrayList) c02562.L$3;
            str5 = (String) c02562.L$2;
            list5 = (List) c02562.L$0;
            ResultKt.throwOnFailure(noticeBar2);
        }
        noticeBarDisplayModel3 = (NoticeBarDisplayModel2) noticeBar2;
        if (noticeBarDisplayModel2 != null) {
            Boxing.boxBoolean(arrayList2.add(new OnePlatformSectionItem.NoticeBar(noticeBarDisplayModel2)));
        }
        if (noticeBarDisplayModel3 != null) {
            Boxing.boxBoolean(arrayList2.add(new OnePlatformSectionItem.NoticeBar(noticeBarDisplayModel3)));
        }
        str6 = (String) onePlatformListViewModel._headingText.getValue();
        str7 = C4Constants.LogDomain.DEFAULT;
        if (str6 == null) {
            str8 = C4Constants.LogDomain.DEFAULT;
        } else {
            str8 = str6;
        }
        str9 = (String) onePlatformListViewModel._descText.getValue();
        if (str9 == null) {
            str10 = C4Constants.LogDomain.DEFAULT;
        } else {
            str10 = str9;
        }
        String strLocalize2 = ViewKt.localize(onePlatformListViewModel.applicationContext, "page_intro.accordion.showless.text");
        if (str5 != null) {
            Context context = onePlatformListViewModel.applicationContext;
            String lowerCase = str5.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            strLocalize = ViewKt.localize(context, "page_heading.label." + lowerCase + "_service_type.text");
        }
        arrayList2.add(new OnePlatformSectionItem.Header(str8, str10, Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, strLocalize2, null, strLocalize));
        arrayList3 = new ArrayList();
        if (list4 != null) {
            i2 = 0;
            for (Object obj : list4) {
                int i5 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                onePlatformTab = (OnePlatformTab) obj;
                arrayList6 = new ArrayList();
                for (HKDLProductCatalog hKDLProductCatalog : list5) {
                    productTag = hKDLProductCatalog.getProductTag();
                    if (productTag != null) {
                        zContains = productTag.contains(onePlatformTab.getProductTag());
                    } else {
                        zContains = false;
                    }
                    if (!zContains) {
                        if (!HKDLProductCatalogKt.isTimeBoundDPA(hKDLProductCatalog.getProductDetail()) || hKDLProductCatalog.isItemOptionGroupNotEmpty() || HKDLProductCatalogKt.isDPAShowAndContainsTimeslot(hKDLProductCatalog.getProductDetail())) {
                            z5 = z6;
                        } else {
                            z5 = false;
                        }
                        ProductBasketUseCase productBasketUseCase = onePlatformListViewModel.commerceResourceManager.getProductBasketUseCase();
                        listingsInfo = (ListingsInfo) onePlatformListViewModel._listingsInfo.getValue();
                        if (listingsInfo != null || (listingsId = listingsInfo.getListingsId()) == null) {
                            listingsId = str7;
                        }
                        arrayList6.add(new OnePlatformSectionItem.Product(0, onePlatformTab.getProductTag(), hKDLProductCatalog.getProductId(), hKDLProductCatalog.getProductCode(), hKDLProductCatalog.getMaxQtyAllowedPerOrder(), hKDLProductCatalog.getProductName(), hKDLProductCatalog.getThumbnailURL(), hKDLProductCatalog.getProductDescription(), CoreXKt.toHKD(hKDLProductCatalog.getDisplayPrice(), onePlatformListViewModel.commonResourceManager.getFeatureConfig().getDecimalPlace()), hKDLProductCatalog.getUnit(), ViewXKt.applyValue(AutomationID.GENERAL_CON_CATALOGS_CON_PRODUCT_TAG_CON_PRODUCT_CODE_BTN_PLUS, MapsKt.mapOf(new Pair[]{TuplesKt.to("{productTag}", onePlatformTab.getProductTag()), TuplesKt.to("{productCode}", hKDLProductCatalog.getProductCode())})), ViewXKt.applyValue(AutomationID.GENERAL_CON_CATALOGS_CON_PRODUCT_TAG_CON_PRODUCT_CODE_BTN_SELECT, MapsKt.mapOf(new Pair[]{TuplesKt.to("{productTag}", onePlatformTab.getProductTag()), TuplesKt.to("{productCode}", hKDLProductCatalog.getProductCode())})), z5, productBasketUseCase.isReachedProductMaxLimit(listingsId, hKDLProductCatalog.getProductId(), hKDLProductCatalog.getMaxQtyAllowedPerOrder(), (Integer) onePlatformListViewModel._maxQuantityPerTransaction.getValue()), Intrinsics.areEqual(hKDLProductCatalog.getAvailableForSale(), Boxing.boxBoolean(false))));
                    }
                    str7 = str7;
                    z6 = true;
                }
                String str11 = str7;
                if (arrayList6.isEmpty()) {
                    z3 = true;
                } else {
                    arrayList3.add(new OnePlatformSectionItem.Section(onePlatformTab.getProductTag(), onePlatformTab.getTabKey(), intRef2.element, onePlatformTab.getAnalyticsKeys()));
                    it = arrayList6.iterator();
                    while (it.hasNext()) {
                        arrayList3.add((OnePlatformSectionItem) it.next());
                    }
                    arrayList7 = new ArrayList();
                    for (Object obj2 : arrayList3) {
                        if (((OnePlatformSectionItem) obj2).getItemType() == 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            arrayList7.add(obj2);
                        }
                    }
                    arrayList7.size();
                    arrayList3.add(new OnePlatformSectionItem.Divider());
                    z3 = true;
                    intRef2.element++;
                }
                str7 = str11;
                z6 = z3;
                i2 = i5;
            }
        }
        z = z6;
        arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (obj3 instanceof OnePlatformSectionItem.Section) {
                arrayList4.add(obj3);
            }
        }
        arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        i = 0;
        for (Object obj4 : arrayList4) {
            int i6 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OnePlatformSectionItem.Section section = (OnePlatformSectionItem.Section) obj4;
            String productTag2 = section.getProductTag();
            String title = section.getTitle();
            TabAnalyticsKeys analyticsKeys = section.getAnalyticsKeys();
            if (i == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            arrayList5.add(new OnePlatformSection(productTag2, title, i, analyticsKeys, z2));
            i = i6;
        }
        arrayList2.add(new OnePlatformSectionItem.ItemFilterTabSection(arrayList5));
        arrayList2.addAll(arrayList3);
        mutableList = CollectionsKt.toMutableList(arrayList2);
        if (CollectionsKt.lastOrNull(mutableList) instanceof OnePlatformSectionItem.Divider) {
            CollectionsKt.removeLastOrNull(mutableList);
        }
        return mutableList;
        NoticeBarDisplayModel2 noticeBarDisplayModel4 = (NoticeBarDisplayModel2) noticeBar;
        c02562.L$0 = list2;
        c02562.L$1 = SpillingKt.nullOutSpilledVariable(onePlatformListing2);
        c02562.L$2 = str4;
        c02562.L$3 = arrayList;
        c02562.L$4 = intRef;
        c02562.L$5 = list3;
        c02562.L$6 = SpillingKt.nullOutSpilledVariable(str2);
        c02562.L$7 = SpillingKt.nullOutSpilledVariable(str3);
        c02562.L$8 = noticeBarDisplayModel4;
        c02562.L$9 = SpillingKt.nullOutSpilledVariable("store_listing.title.alert_msg_last.text");
        c02562.L$10 = SpillingKt.nullOutSpilledVariable("store_listing.text.alert_msg_last.text");
        c02562.label = 2;
        onePlatformListViewModel = this;
        noticeBar2 = onePlatformListViewModel.getNoticeBar(onePlatformListing2, "store_listing.title.alert_msg_last.text", "store_listing.text.alert_msg_last.text", false, c02562);
        if (noticeBar2 != coroutine_suspended) {
            list4 = list3;
            intRef2 = intRef;
            str5 = str4;
            list5 = list2;
            arrayList2 = arrayList;
            noticeBarDisplayModel2 = noticeBarDisplayModel4;
            noticeBarDisplayModel3 = (NoticeBarDisplayModel2) noticeBar2;
            if (noticeBarDisplayModel2 != null) {
                Boxing.boxBoolean(arrayList2.add(new OnePlatformSectionItem.NoticeBar(noticeBarDisplayModel2)));
            }
            if (noticeBarDisplayModel3 != null) {
                Boxing.boxBoolean(arrayList2.add(new OnePlatformSectionItem.NoticeBar(noticeBarDisplayModel3)));
            }
            str6 = (String) onePlatformListViewModel._headingText.getValue();
            str7 = C4Constants.LogDomain.DEFAULT;
            if (str6 == null) {
                str8 = C4Constants.LogDomain.DEFAULT;
            } else {
                str8 = str6;
            }
            str9 = (String) onePlatformListViewModel._descText.getValue();
            if (str9 == null) {
                str10 = C4Constants.LogDomain.DEFAULT;
            } else {
                str10 = str9;
            }
            String strLocalize3 = ViewKt.localize(onePlatformListViewModel.applicationContext, "page_intro.accordion.showless.text");
            if (str5 != null) {
                Context context2 = onePlatformListViewModel.applicationContext;
                String lowerCase2 = str5.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                strLocalize = ViewKt.localize(context2, "page_heading.label." + lowerCase2 + "_service_type.text");
            }
            arrayList2.add(new OnePlatformSectionItem.Header(str8, str10, Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, strLocalize3, null, strLocalize));
            arrayList3 = new ArrayList();
            if (list4 != null) {
                i2 = 0;
                while (r3.hasNext()) {
                    int i7 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    onePlatformTab = (OnePlatformTab) obj;
                    arrayList6 = new ArrayList();
                    while (r12.hasNext()) {
                        productTag = hKDLProductCatalog.getProductTag();
                        if (productTag != null) {
                            zContains = productTag.contains(onePlatformTab.getProductTag());
                        } else {
                            zContains = false;
                        }
                        if (!zContains) {
                            if (!HKDLProductCatalogKt.isTimeBoundDPA(hKDLProductCatalog.getProductDetail())) {
                                z5 = z6;
                            } else {
                                z5 = false;
                            }
                            ProductBasketUseCase productBasketUseCase2 = onePlatformListViewModel.commerceResourceManager.getProductBasketUseCase();
                            listingsInfo = (ListingsInfo) onePlatformListViewModel._listingsInfo.getValue();
                            if (listingsInfo != null) {
                                listingsId = str7;
                            } else {
                                listingsId = str7;
                            }
                            arrayList6.add(new OnePlatformSectionItem.Product(0, onePlatformTab.getProductTag(), hKDLProductCatalog.getProductId(), hKDLProductCatalog.getProductCode(), hKDLProductCatalog.getMaxQtyAllowedPerOrder(), hKDLProductCatalog.getProductName(), hKDLProductCatalog.getThumbnailURL(), hKDLProductCatalog.getProductDescription(), CoreXKt.toHKD(hKDLProductCatalog.getDisplayPrice(), onePlatformListViewModel.commonResourceManager.getFeatureConfig().getDecimalPlace()), hKDLProductCatalog.getUnit(), ViewXKt.applyValue(AutomationID.GENERAL_CON_CATALOGS_CON_PRODUCT_TAG_CON_PRODUCT_CODE_BTN_PLUS, MapsKt.mapOf(new Pair[]{TuplesKt.to("{productTag}", onePlatformTab.getProductTag()), TuplesKt.to("{productCode}", hKDLProductCatalog.getProductCode())})), ViewXKt.applyValue(AutomationID.GENERAL_CON_CATALOGS_CON_PRODUCT_TAG_CON_PRODUCT_CODE_BTN_SELECT, MapsKt.mapOf(new Pair[]{TuplesKt.to("{productTag}", onePlatformTab.getProductTag()), TuplesKt.to("{productCode}", hKDLProductCatalog.getProductCode())})), z5, productBasketUseCase2.isReachedProductMaxLimit(listingsId, hKDLProductCatalog.getProductId(), hKDLProductCatalog.getMaxQtyAllowedPerOrder(), (Integer) onePlatformListViewModel._maxQuantityPerTransaction.getValue()), Intrinsics.areEqual(hKDLProductCatalog.getAvailableForSale(), Boxing.boxBoolean(false))));
                        }
                        str7 = str7;
                        z6 = true;
                    }
                    String str12 = str7;
                    if (arrayList6.isEmpty()) {
                        arrayList3.add(new OnePlatformSectionItem.Section(onePlatformTab.getProductTag(), onePlatformTab.getTabKey(), intRef2.element, onePlatformTab.getAnalyticsKeys()));
                        it = arrayList6.iterator();
                        while (it.hasNext()) {
                            arrayList3.add((OnePlatformSectionItem) it.next());
                        }
                        arrayList7 = new ArrayList();
                        while (r7.hasNext()) {
                            if (((OnePlatformSectionItem) obj2).getItemType() == 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                arrayList7.add(obj2);
                            }
                        }
                        arrayList7.size();
                        arrayList3.add(new OnePlatformSectionItem.Divider());
                        z3 = true;
                        intRef2.element++;
                    } else {
                        z3 = true;
                    }
                    str7 = str12;
                    z6 = z3;
                    i2 = i7;
                }
            }
            z = z6;
            arrayList4 = new ArrayList();
            while (r2.hasNext()) {
                if (obj3 instanceof OnePlatformSectionItem.Section) {
                    arrayList4.add(obj3);
                }
            }
            arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            i = 0;
            while (r0.hasNext()) {
                int i8 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OnePlatformSectionItem.Section section2 = (OnePlatformSectionItem.Section) obj4;
                String productTag3 = section2.getProductTag();
                String title2 = section2.getTitle();
                TabAnalyticsKeys analyticsKeys2 = section2.getAnalyticsKeys();
                if (i == 0) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                arrayList5.add(new OnePlatformSection(productTag3, title2, i, analyticsKeys2, z2));
                i = i8;
            }
            arrayList2.add(new OnePlatformSectionItem.ItemFilterTabSection(arrayList5));
            arrayList2.addAll(arrayList3);
            mutableList = CollectionsKt.toMutableList(arrayList2);
            if (CollectionsKt.lastOrNull(mutableList) instanceof OnePlatformSectionItem.Divider) {
                CollectionsKt.removeLastOrNull(mutableList);
            }
            return mutableList;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMaxQuantityPerTransaction(OnePlatformListing onePlatformListing, Continuation<? super Integer> continuation) {
        C02571 c02571;
        Integer maxQtyAllowedPerOrder;
        if (continuation instanceof C02571) {
            c02571 = (C02571) continuation;
            int i = c02571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02571.label = i - Integer.MIN_VALUE;
            } else {
                c02571 = new C02571(continuation);
            }
        } else {
            c02571 = new C02571(continuation);
        }
        Object salesConfig = c02571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02571.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(salesConfig);
            PoiLocationConfigUseCase poiLocationConfigUseCase = this.commerceResourceManager.getPoiLocationConfigUseCase();
            String storeCode = onePlatformListing.getStoreCode();
            String poiLocationConfigUrl = storeCode != null ? OnePlatformUiConfigKt.getPoiLocationConfigUrl(storeCode) : null;
            c02571.L$0 = SpillingKt.nullOutSpilledVariable(onePlatformListing);
            c02571.label = 1;
            salesConfig = poiLocationConfigUseCase.getSalesConfig(poiLocationConfigUrl, c02571);
            if (salesConfig == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(salesConfig);
        }
        SalesConfig salesConfig2 = (SalesConfig) salesConfig;
        return Boxing.boxInt((salesConfig2 == null || (maxQtyAllowedPerOrder = salesConfig2.getMaxQtyAllowedPerOrder()) == null) ? 20 : maxQtyAllowedPerOrder.intValue());
    }

    private final String getProductIdFromConfigsPoi(String facilityId) {
        String productIdBy;
        if (facilityId == null || (productIdBy = this.commonResourceManager.getProductIdBy(facilityId)) == null) {
            return null;
        }
        return productIdBy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getWaitTimeByPoiCode(String str, Continuation<? super String> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new C02582(str, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0109, code lost:
    
        if (ln0.k.l(r0, r7, r1) == r2) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleInitialisation(String str, String str2, String str3, String str4, Continuation<? super Unit> continuation) {
        C02591 c02591;
        Object obj;
        String str5;
        String str6;
        OnePlatformListViewModel onePlatformListViewModel;
        String str7;
        String str8;
        int i;
        String str9;
        String str10;
        OnePlatformListViewModel onePlatformListViewModel2;
        String str11;
        if (continuation instanceof C02591) {
            c02591 = (C02591) continuation;
            int i2 = c02591.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02591.label = i2 - Integer.MIN_VALUE;
            } else {
                c02591 = new C02591(continuation);
            }
        } else {
            c02591 = new C02591(continuation);
        }
        Object obj2 = c02591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c02591.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj2);
                Result.Companion companion = Result.Companion;
                c02591.L$0 = str;
                c02591.L$1 = str2;
                str5 = str3;
                c02591.L$2 = str5;
                str6 = str4;
                c02591.L$3 = str6;
                c02591.L$4 = this;
                c02591.I$0 = 0;
                c02591.label = 1;
                if (fetchPricing(c02591) != coroutine_suspended) {
                    onePlatformListViewModel = this;
                    str7 = str;
                    str8 = str2;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                i = c02591.I$0;
                OnePlatformListViewModel onePlatformListViewModel3 = (OnePlatformListViewModel) c02591.L$4;
                str6 = (String) c02591.L$3;
                String str12 = (String) c02591.L$2;
                str8 = (String) c02591.L$1;
                str7 = (String) c02591.L$0;
                ResultKt.throwOnFailure(obj2);
                onePlatformListViewModel = onePlatformListViewModel3;
                str5 = str12;
            } else if (i3 == 2) {
                i = c02591.I$0;
                OnePlatformListViewModel onePlatformListViewModel4 = (OnePlatformListViewModel) c02591.L$4;
                String str13 = (String) c02591.L$3;
                String str14 = (String) c02591.L$2;
                String str15 = (String) c02591.L$1;
                String str16 = (String) c02591.L$0;
                ResultKt.throwOnFailure(obj2);
                str8 = str15;
                str10 = str16;
                str9 = str13;
                str11 = str14;
                onePlatformListViewModel2 = onePlatformListViewModel4;
                i iVarD0 = k.d0(k.A((i) obj2), 1);
                OnePlatformListViewModel$handleInitialisation$2$1 onePlatformListViewModel$handleInitialisation$2$1 = new OnePlatformListViewModel$handleInitialisation$2$1(onePlatformListViewModel2, str10, str8, str11, str9, null);
                c02591.L$0 = SpillingKt.nullOutSpilledVariable(str10);
                c02591.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                c02591.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                c02591.L$3 = SpillingKt.nullOutSpilledVariable(str9);
                c02591.L$4 = SpillingKt.nullOutSpilledVariable(onePlatformListViewModel2);
                c02591.I$0 = i;
                c02591.label = 3;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
            }
            obj = Result.constructor-impl(Unit.INSTANCE);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                showSystemErrorView(th);
            }
            return Unit.INSTANCE;
            ConfigChangeUseCase configChangeUseCase = onePlatformListViewModel.commerceResourceManager.getConfigChangeUseCase();
            c02591.L$0 = str7;
            c02591.L$1 = str8;
            c02591.L$2 = str5;
            c02591.L$3 = str6;
            c02591.L$4 = onePlatformListViewModel;
            c02591.I$0 = i;
            c02591.label = 2;
            Object objConfigInfoChange = configChangeUseCase.configInfoChange(c02591);
            if (objConfigInfoChange != coroutine_suspended) {
                str9 = str6;
                str10 = str7;
                onePlatformListViewModel2 = onePlatformListViewModel;
                obj2 = objConfigInfoChange;
                str11 = str5;
                i iVarD1 = k.d0(k.A((i) obj2), 1);
                OnePlatformListViewModel$handleInitialisation$2$1 onePlatformListViewModel$handleInitialisation$2$2 = new OnePlatformListViewModel$handleInitialisation$2$1(onePlatformListViewModel2, str10, str8, str11, str9, null);
                c02591.L$0 = SpillingKt.nullOutSpilledVariable(str10);
                c02591.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                c02591.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                c02591.L$3 = SpillingKt.nullOutSpilledVariable(str9);
                c02591.L$4 = SpillingKt.nullOutSpilledVariable(onePlatformListViewModel2);
                c02591.I$0 = i;
                c02591.label = 3;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSectionAutoScroll(int firstItemPosition, List<? extends OnePlatformSectionItem> items) {
        Integer numValueOf = (firstItemPosition >= items.size() || firstItemPosition == -1) ? null : Integer.valueOf(getFirstSectionIndexByFirstItemOnScreenPosition(items, firstItemPosition));
        if (numValueOf == null) {
            return;
        }
        this._selectedSectionIndex.setValue(new Triple(numValueOf, Boolean.TRUE, this.isCurrentScrollingReachedBottom.getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isStoreClosed(AvailabilityData availability) {
        String status;
        if (availability == null || (status = availability.getStatus()) == null) {
            return false;
        }
        return !Intrinsics.areEqual(status, ProductAvailabilityUseCase.STATUS_ENABLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:106:0x0316  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:93:0x029f  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b4  */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0309, code lost:
    
        if (fetchAvailability(r3) == r4) goto L104;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object proceedWhileReady(HKDLConfigInfo hKDLConfigInfo, String str, String str2, String str3, String str4, Continuation<? super Unit> continuation) {
        C02671 c02671;
        OnePlatformListing onePlatformListing;
        String poiLocationConfigUrl;
        String str5;
        String str6;
        String str7;
        HKDLConfigInfo hKDLConfigInfo2;
        String storeCode;
        List<OnePlatformListing> listings;
        Object next;
        boolean z;
        List<OnePlatformListing> listings2;
        Object next2;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        OnePlatformListing onePlatformListing2;
        HKDLConfigInfo hKDLConfigInfo3;
        OnePlatformListing onePlatformListing3;
        String productIdFromConfigsPoi;
        boolean z2;
        String str13;
        String str14 = str2;
        if (continuation instanceof C02671) {
            c02671 = (C02671) continuation;
            int i = c02671.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02671.label = i - Integer.MIN_VALUE;
            } else {
                c02671 = new C02671(continuation);
            }
        } else {
            c02671 = new C02671(continuation);
        }
        Object obj = c02671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02671.label;
        boolean z3 = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            OnePlatformUiConfig uiConfig = this.commerceResourceManager.getUiConfigUseCase().getUiConfig();
            if (uiConfig == null || (listings = uiConfig.getListings()) == null) {
                onePlatformListing = null;
            } else {
                Iterator<T> it = listings.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((OnePlatformListing) next).getId(), str14));
                onePlatformListing = (OnePlatformListing) next;
            }
            poiLocationConfigUrl = (onePlatformListing == null || (storeCode = onePlatformListing.getStoreCode()) == null) ? null : OnePlatformUiConfigKt.getPoiLocationConfigUrl(storeCode);
            PoiLocationConfigUseCase poiLocationConfigUseCase = this.commerceResourceManager.getPoiLocationConfigUseCase();
            c02671.L$0 = hKDLConfigInfo;
            str5 = str;
            c02671.L$1 = str5;
            c02671.L$2 = str14;
            str6 = str3;
            c02671.L$3 = str6;
            c02671.L$4 = str4;
            c02671.L$5 = SpillingKt.nullOutSpilledVariable(onePlatformListing);
            c02671.L$6 = SpillingKt.nullOutSpilledVariable(poiLocationConfigUrl);
            c02671.label = 1;
            if (poiLocationConfigUseCase.validatePoiLocationConfig(poiLocationConfigUrl, c02671) != coroutine_suspended) {
                str7 = str4;
                hKDLConfigInfo2 = hKDLConfigInfo;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    z = true;
                    this._isInitializationReady.setValue(Boxing.boxBoolean(z));
                    return Unit.INSTANCE;
                }
                String str15 = (String) c02671.L$10;
                str13 = (String) c02671.L$7;
                ResultKt.throwOnFailure(obj);
                productIdFromConfigsPoi = str15;
                z = true;
                z2 = false;
                this._isInitializationReady.setValue(Boxing.boxBoolean(z));
                this._routeChannel.d(routeToProductDetail(z2, productIdFromConfigsPoi, str13));
                return Unit.INSTANCE;
            }
            onePlatformListing2 = (OnePlatformListing) c02671.L$8;
            str12 = (String) c02671.L$7;
            str11 = (String) c02671.L$6;
            onePlatformListing3 = (OnePlatformListing) c02671.L$5;
            str8 = (String) c02671.L$4;
            str9 = (String) c02671.L$3;
            str10 = (String) c02671.L$2;
            str5 = (String) c02671.L$1;
            hKDLConfigInfo3 = (HKDLConfigInfo) c02671.L$0;
            ResultKt.throwOnFailure(obj);
            z = true;
            if (str5 != null) {
                if (str12 == null && str12.length() == 0) {
                    kn0.g<Unit> gVar = this._finishActivityChannel;
                    Unit unit = Unit.INSTANCE;
                    gVar.d(unit);
                    this._isInitializationReady.setValue(Boxing.boxBoolean(z));
                    return unit;
                }
                productIdFromConfigsPoi = getProductIdFromConfigsPoi(str5);
                if (productIdFromConfigsPoi == null && m.b(productIdFromConfigsPoi)) {
                    c02671.L$0 = SpillingKt.nullOutSpilledVariable(hKDLConfigInfo3);
                    c02671.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                    c02671.L$2 = SpillingKt.nullOutSpilledVariable(str10);
                    c02671.L$3 = SpillingKt.nullOutSpilledVariable(str9);
                    c02671.L$4 = SpillingKt.nullOutSpilledVariable(str8);
                    c02671.L$5 = SpillingKt.nullOutSpilledVariable(onePlatformListing3);
                    c02671.L$6 = SpillingKt.nullOutSpilledVariable(str11);
                    c02671.L$7 = str12;
                    c02671.L$8 = SpillingKt.nullOutSpilledVariable(onePlatformListing2);
                    c02671.L$9 = SpillingKt.nullOutSpilledVariable(str5);
                    c02671.L$10 = productIdFromConfigsPoi;
                    z2 = false;
                    c02671.I$0 = 0;
                    c02671.I$1 = 0;
                    c02671.label = 3;
                    if (fetchAvailability(c02671) != coroutine_suspended) {
                        str13 = str12;
                        this._isInitializationReady.setValue(Boxing.boxBoolean(z));
                        this._routeChannel.d(routeToProductDetail(z2, productIdFromConfigsPoi, str13));
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
            str14 = str10;
            poiLocationConfigUrl = str11;
            onePlatformListing = onePlatformListing3;
            str7 = str8;
            str6 = str9;
            hKDLConfigInfo2 = hKDLConfigInfo3;
            if (hKDLConfigInfo2 != null) {
                if (str14 != null || StringsKt.isBlank(str14)) {
                    this._listingsInfo.setValue(this.commerceResourceManager.getNavigationUseCase().getNativeListingsInfo(hKDLConfigInfo2, str6, str7));
                    if (this._listingsInfo.getValue() == null) {
                        kn0.g<Unit> gVar2 = this._finishActivityChannel;
                        Unit unit2 = Unit.INSTANCE;
                        gVar2.d(unit2);
                        return unit2;
                    }
                } else {
                    this._listingsInfo.setValue(new ListingsInfo(str14, null, 2, null));
                }
                c02671.L$0 = SpillingKt.nullOutSpilledVariable(hKDLConfigInfo2);
                c02671.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                c02671.L$2 = SpillingKt.nullOutSpilledVariable(str14);
                c02671.L$3 = SpillingKt.nullOutSpilledVariable(str6);
                c02671.L$4 = SpillingKt.nullOutSpilledVariable(str7);
                c02671.L$5 = SpillingKt.nullOutSpilledVariable(onePlatformListing);
                c02671.L$6 = SpillingKt.nullOutSpilledVariable(poiLocationConfigUrl);
                c02671.L$7 = null;
                c02671.L$8 = null;
                c02671.label = 4;
            } else {
                this._isInitializationReady.setValue(Boxing.boxBoolean(z));
            }
            return Unit.INSTANCE;
        }
        String str16 = (String) c02671.L$6;
        OnePlatformListing onePlatformListing4 = (OnePlatformListing) c02671.L$5;
        str7 = (String) c02671.L$4;
        String str17 = (String) c02671.L$3;
        String str18 = (String) c02671.L$2;
        String str19 = (String) c02671.L$1;
        hKDLConfigInfo2 = (HKDLConfigInfo) c02671.L$0;
        ResultKt.throwOnFailure(obj);
        onePlatformListing = onePlatformListing4;
        poiLocationConfigUrl = str16;
        str14 = str18;
        str5 = str19;
        str6 = str17;
        if (this._productList.getValue() != null) {
            z = true;
            if (hKDLConfigInfo2 != null) {
                if (str14 != null) {
                    this._listingsInfo.setValue(this.commerceResourceManager.getNavigationUseCase().getNativeListingsInfo(hKDLConfigInfo2, str6, str7));
                    if (this._listingsInfo.getValue() == null) {
                        kn0.g<Unit> gVar3 = this._finishActivityChannel;
                        Unit unit3 = Unit.INSTANCE;
                        gVar3.d(unit3);
                        return unit3;
                    }
                } else {
                    this._listingsInfo.setValue(this.commerceResourceManager.getNavigationUseCase().getNativeListingsInfo(hKDLConfigInfo2, str6, str7));
                    if (this._listingsInfo.getValue() == null) {
                        kn0.g<Unit> gVar4 = this._finishActivityChannel;
                        Unit unit4 = Unit.INSTANCE;
                        gVar4.d(unit4);
                        return unit4;
                    }
                }
                c02671.L$0 = SpillingKt.nullOutSpilledVariable(hKDLConfigInfo2);
                c02671.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                c02671.L$2 = SpillingKt.nullOutSpilledVariable(str14);
                c02671.L$3 = SpillingKt.nullOutSpilledVariable(str6);
                c02671.L$4 = SpillingKt.nullOutSpilledVariable(str7);
                c02671.L$5 = SpillingKt.nullOutSpilledVariable(onePlatformListing);
                c02671.L$6 = SpillingKt.nullOutSpilledVariable(poiLocationConfigUrl);
                c02671.L$7 = null;
                c02671.L$8 = null;
                c02671.label = 4;
            } else {
                this._isInitializationReady.setValue(Boxing.boxBoolean(z));
            }
            return Unit.INSTANCE;
        }
        if (hKDLConfigInfo2 == null) {
            throw new IllegalArgumentException("Info not found");
        }
        this._listingsInfo.setValue(this.commerceResourceManager.getNavigationUseCase().getNativeListingsInfo(hKDLConfigInfo2, str6, str7));
        ListingsInfo listingsInfo = (ListingsInfo) this._listingsInfo.getValue();
        String listingsId = listingsInfo != null ? listingsInfo.getListingsId() : null;
        OnePlatformUiConfig uiConfig2 = this.commerceResourceManager.getUiConfigUseCase().getUiConfig();
        if (uiConfig2 != null && (listings2 = uiConfig2.getListings()) != null) {
            Iterator<T> it2 = listings2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = z3;
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                z = z3;
                if (Intrinsics.areEqual(((OnePlatformListing) next2).getId(), listingsId)) {
                    break;
                }
                z3 = z;
            }
            OnePlatformListing onePlatformListing5 = (OnePlatformListing) next2;
            if (onePlatformListing5 != null) {
                String storeCode2 = onePlatformListing5.getStoreCode();
                if (storeCode2 == null) {
                    storeCode2 = C4Constants.LogDomain.DEFAULT;
                }
                EntryPoint entryPoint = EntryPoint.PRODUCT_LIST;
                c02671.L$0 = hKDLConfigInfo2;
                c02671.L$1 = str5;
                c02671.L$2 = str14;
                c02671.L$3 = str6;
                c02671.L$4 = str7;
                c02671.L$5 = SpillingKt.nullOutSpilledVariable(onePlatformListing);
                c02671.L$6 = SpillingKt.nullOutSpilledVariable(poiLocationConfigUrl);
                c02671.L$7 = listingsId;
                c02671.L$8 = SpillingKt.nullOutSpilledVariable(onePlatformListing5);
                c02671.label = 2;
                if (fetchProductListAndWriteToMemory(storeCode2, entryPoint, c02671) != coroutine_suspended) {
                    str8 = str7;
                    str9 = str6;
                    str10 = str14;
                    str11 = poiLocationConfigUrl;
                    str12 = listingsId;
                    onePlatformListing2 = onePlatformListing5;
                    hKDLConfigInfo3 = hKDLConfigInfo2;
                    onePlatformListing3 = onePlatformListing;
                    if (str5 != null) {
                        if (str12 == null) {
                        }
                        productIdFromConfigsPoi = getProductIdFromConfigsPoi(str5);
                        if (productIdFromConfigsPoi == null) {
                        }
                    }
                    str14 = str10;
                    poiLocationConfigUrl = str11;
                    onePlatformListing = onePlatformListing3;
                    str7 = str8;
                    str6 = str9;
                    hKDLConfigInfo2 = hKDLConfigInfo3;
                    if (hKDLConfigInfo2 != null) {
                        if (str14 != null) {
                            this._listingsInfo.setValue(this.commerceResourceManager.getNavigationUseCase().getNativeListingsInfo(hKDLConfigInfo2, str6, str7));
                            if (this._listingsInfo.getValue() == null) {
                                kn0.g<Unit> gVar5 = this._finishActivityChannel;
                                Unit unit5 = Unit.INSTANCE;
                                gVar5.d(unit5);
                                return unit5;
                            }
                        } else {
                            this._listingsInfo.setValue(this.commerceResourceManager.getNavigationUseCase().getNativeListingsInfo(hKDLConfigInfo2, str6, str7));
                            if (this._listingsInfo.getValue() == null) {
                                kn0.g<Unit> gVar6 = this._finishActivityChannel;
                                Unit unit6 = Unit.INSTANCE;
                                gVar6.d(unit6);
                                return unit6;
                            }
                        }
                        c02671.L$0 = SpillingKt.nullOutSpilledVariable(hKDLConfigInfo2);
                        c02671.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                        c02671.L$2 = SpillingKt.nullOutSpilledVariable(str14);
                        c02671.L$3 = SpillingKt.nullOutSpilledVariable(str6);
                        c02671.L$4 = SpillingKt.nullOutSpilledVariable(str7);
                        c02671.L$5 = SpillingKt.nullOutSpilledVariable(onePlatformListing);
                        c02671.L$6 = SpillingKt.nullOutSpilledVariable(poiLocationConfigUrl);
                        c02671.L$7 = null;
                        c02671.L$8 = null;
                        c02671.label = 4;
                    } else {
                        this._isInitializationReady.setValue(Boxing.boxBoolean(z));
                    }
                    return Unit.INSTANCE;
                }
            }
        }
        throw new IllegalArgumentException("uiConfig not found");
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshBasket(String listingsId, List<HKDLProductCatalog> productList) {
        Pair pair;
        this._viewBasketRedDotText.setValue(TuplesKt.to(String.valueOf(this.commerceResourceManager.getProductBasketUseCase().count(listingsId)), "general_con_listing_btn_cart_lbl_quantity"));
        Double dSumOriginalPrice = this.commerceResourceManager.getProductBasketUseCase().sumOriginalPrice(listingsId, productList);
        String hkd = dSumOriginalPrice != null ? CoreXKt.toHKD(dSumOriginalPrice.doubleValue(), this.commonResourceManager.getFeatureConfig().getDecimalPlace()) : null;
        String strLocalize = ViewKt.localize(this.applicationContext, "product_listing.currency_unit.text");
        String strLocalize2 = ViewKt.localize(this.applicationContext, "view_basket.label.view.text");
        AutomationID automationID = AutomationID.GENERAL_CON_LISTING_BTN_CART;
        d0<Pair<String, String>> d0Var = this._viewBasketText;
        if (hkd != null) {
            pair = TuplesKt.to(strLocalize2 + " - " + strLocalize + hkd, automationID.getValue());
        } else {
            pair = TuplesKt.to(strLocalize2, automationID.getValue());
        }
        d0Var.setValue(pair);
    }

    public static /* synthetic */ ProductDetailRoute routeToProductDetail$default(OnePlatformListViewModel onePlatformListViewModel, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return onePlatformListViewModel.routeToProductDetail(z, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSystemErrorView(Throwable throwable) {
        this._emptyViewState.setValue(EmptyStatus.SystemError);
        this.didOnStartedCalled = false;
        this._loadingState.setValue(LoadingState.Completed.INSTANCE);
        this._isInitializationReady.setValue(Boolean.FALSE);
        AnalyticsPageHelper.trackSystemErrorPageEvent$default(AnalyticsPageHelper.INSTANCE, this.analyticsTracker, null, null, null, 14, null);
        if (throwable != null) {
            this.crashHelper.recordHandledException(new Exception(throwable));
        } else {
            this.crashHelper.recordHandledException(new Exception("unexpected error"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackPageEvent() {
        String listingsId;
        AnalyticsPageHelper analyticsPageHelper = AnalyticsPageHelper.INSTANCE;
        AnalyticsTracker analyticsTracker = this.analyticsTracker;
        List list = (List) this._productList.getValue();
        HKDLProductCatalog hKDLProductCatalog = list != null ? (HKDLProductCatalog) CollectionsKt.firstOrNull(list) : null;
        ListingsInfo listingsInfo = (ListingsInfo) this.listingsInfo.getValue();
        if (listingsInfo == null || (listingsId = listingsInfo.getListingsId()) == null) {
            listingsId = C4Constants.LogDomain.DEFAULT;
        }
        analyticsPageHelper.trackProductListingPageEvent(analyticsTracker, hKDLProductCatalog, listingsId, this.commerceResourceManager.getUiConfigUseCase().getUiConfig());
    }

    public final void addProduct(OnePlatformSectionItem.Product model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.isMaxQuantityReached()) {
            return;
        }
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02521(model, null), 3, (Object) null);
    }

    public final StateFlow<EmptyStatus> getEmptyViewState() {
        return this.emptyViewState;
    }

    public final i<CustomError> getErrorEvent() {
        return k.W(this._errorEvent);
    }

    public final i<Unit> getFinishActivityFlow() {
        return this.finishActivityFlow;
    }

    public final StateFlow<List<OnePlatformSectionItem>> getItems() {
        return this.items;
    }

    public final d0<Integer> getItemsScrollToPosition() {
        return this.itemsScrollToPosition;
    }

    public final StateFlow<LoadingState> getLoadingState() {
        return this.loadingState;
    }

    public final Object getNoticeBar(OnePlatformListing onePlatformListing, String str, String str2, boolean z, Continuation<? super NoticeBarDisplayModel2> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new AnonymousClass2(str, str2, onePlatformListing, z, null), continuation);
    }

    public final ProductViewModel getProductViewModel() {
        return this.productViewModel;
    }

    public final i<IRoute> getRouteFlow() {
        return this.routeFlow;
    }

    public final i<ListingsInfo> getRouteToCheckoutEvent() {
        return k.W(this._routeToCheckoutEvent);
    }

    public final StateFlow<String> getToolBarTitle() {
        return this.toolBarTitle;
    }

    public final StateFlow<Integer> getViewBasketContainerVisibility() {
        return this.viewBasketContainerVisibility;
    }

    public final StateFlow<Pair<String, String>> getViewBasketRedDotText() {
        return this.viewBasketRedDotText;
    }

    public final StateFlow<Integer> getViewBasketSeparatorVisibility() {
        return this.viewBasketSeparatorVisibility;
    }

    public final StateFlow<Pair<String, String>> getViewBasketText() {
        return this.viewBasketText;
    }

    public final StateFlow<Integer> getViewContainerVisibility() {
        return this.viewContainerVisibility;
    }

    public final StateFlow<Boolean> isInitializationReady() {
        return this.isInitializationReady;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x002d A[RETURN] */
    public final boolean isItemListItemScrollToStickyHeader(int firstVisibleItemIndex) {
        List list = (List) this.items.getValue();
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((OnePlatformSectionItem) it.next()).getItemType() == 5) {
                if (firstVisibleItemIndex >= i) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (firstVisibleItemIndex >= i) {
            return true;
        }
        return false;
    }

    public final StateFlow<Boolean> isStickyHeaderVisible() {
        return this.isStickyHeaderVisible;
    }

    public final void onClickBackButton() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02601(null), 3, (Object) null);
    }

    public final void onClickNoticeBar(String id) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02611(id, null), 3, (Object) null);
    }

    public final void onClickViewBasket() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02621(null), 3, (Object) null);
    }

    public final void onErrorRefresh(String keyPoi, String existingListingsId, String subFeature, String type) {
        Intrinsics.checkNotNullParameter(subFeature, OnePlatformActivity.KEY_SUB_FEATURE);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02631(existingListingsId, keyPoi, subFeature, type, null), 3, (Object) null);
    }

    public final void onScrollStateChange(int state) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02641(state, null), 3, (Object) null);
    }

    public final void onScrolled(int deltaOffsetY, int firstCompletelyVisibleItemPosition, int firstVisibleItemPosition, boolean isReachedBottom) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02651(deltaOffsetY, firstCompletelyVisibleItemPosition, firstVisibleItemPosition, isReachedBottom, null), 3, (Object) null);
    }

    public final void onStart(String keyPoi, String existingListingsId, String subFeature, String type) {
        Intrinsics.checkNotNullParameter(subFeature, OnePlatformActivity.KEY_SUB_FEATURE);
        if (this.didOnStartedCalled) {
            return;
        }
        this.didOnStartedCalled = true;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02661(keyPoi, existingListingsId, subFeature, type, null), 3, (Object) null);
    }

    public final void refresh() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02681(null), 3, (Object) null);
    }

    public final CheckoutRoute routeToCheckout(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return new CheckoutRoute(listingsId);
    }

    public final ProductDetailRoute routeToProductDetail(boolean asForwarder, String productId, String listingsId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        if (listingsId == null) {
            ListingsInfo listingsInfo = (ListingsInfo) this._listingsInfo.getValue();
            listingsId = listingsInfo != null ? listingsInfo.getListingsId() : null;
            if (listingsId == null) {
                listingsId = C4Constants.LogDomain.DEFAULT;
            }
        }
        return new ProductDetailRoute(productId, listingsId, false, asForwarder, null, 20, null);
    }

    public final void setProductViewModel(ProductViewModel productViewModel) {
        this.productViewModel = productViewModel;
    }

    public final void setSelectedSectionIndex(int index, String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02691(tabName, index, null), 3, (Object) null);
    }

    public final void startPollingWaitTimeProperty() {
        this.pollingWaitTimeJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02701(null), 3, (Object) null);
    }

    public final void stopPollingWaitTimeProperty() {
        f2 f2Var = this.pollingWaitTimeJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.pollingWaitTimeJob = null;
    }

    public final void toggleDescExpansion() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02711(null), 3, (Object) null);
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
    public final void trackActionOnClickSelectButtonOrItem(String productId) {
        String listingsId;
        Intrinsics.checkNotNullParameter(productId, "productId");
        AnalyticsActionHelper analyticsActionHelper = AnalyticsActionHelper.INSTANCE;
        AnalyticsTracker analyticsTracker = this.analyticsTracker;
        List list = (List) this._productList.getValue();
        HKDLProductCatalog hKDLProductCatalog = null;
        Object obj = null;
        if (list != null) {
            for (Object obj2 : list) {
                if (Intrinsics.areEqual(((HKDLProductCatalog) obj2).getProductId(), productId)) {
                    obj = obj2;
                    break;
                }
            }
            hKDLProductCatalog = (HKDLProductCatalog) obj;
        }
        ListingsInfo listingsInfo = (ListingsInfo) this.listingsInfo.getValue();
        if (listingsInfo == null || (listingsId = listingsInfo.getListingsId()) == null) {
            listingsId = C4Constants.LogDomain.DEFAULT;
        }
        analyticsActionHelper.trackActionOnClickProductListSelectButton(analyticsTracker, hKDLProductCatalog, listingsId, this.commerceResourceManager.getUiConfigUseCase().getUiConfig(), this.commonResourceManager.getFeatureConfig().getDecimalPlace());
    }

    public final void updateFilterTabSectionOffset(int offsetY) {
        this.filterTabSectionOffsetY = offsetY;
    }

    public final Object updateFilterTabSelection(int i, Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(g1.b(), new C02722(i, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    public final Object updateNoticeBarDescExpendStatus(String str, Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(g1.b(), new C02732(str, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    public final Object updateShowTimeAndDescriptionMaxLines(Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(g1.b(), new C02742(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    public final Object updateWaitTime(String str, Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(g1.b(), new C02752(str, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }
}
