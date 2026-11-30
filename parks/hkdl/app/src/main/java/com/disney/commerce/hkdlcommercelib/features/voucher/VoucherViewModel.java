package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.app.Application;
import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.commerce.hkdlcommercelib.domain.VoucherUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.EligibilityEntity;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.extensions.StringXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoCheckboxItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoEntryPoint;
import com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.utilities.AnalyticsActionHelper;
import com.disney.commerce.hkdlcommercelib.utilities.AnalyticsPageHelper;
import com.disney.commerce.hkdlcommercelib.view.HyperionTextFieldDisplayModel;
import com.disney.commerce.hkdlcommercelib.view.HyperionTextFieldValidationResult;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.loading.LoadingState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Deprecated(message = "VoucherViewModel have v2 ")
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 À\u00012\u00020\u0001:\u0004À\u0001Á\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019*\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0019*\b\u0012\u0004\u0012\u00020\u001f0\u0019H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010%J\u0018\u0010*\u001a\u00020#2\u0006\u0010)\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020#2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0019¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020#¢\u0006\u0004\b3\u0010%J\r\u00104\u001a\u00020#¢\u0006\u0004\b4\u0010%J\u0015\u00105\u001a\u00020#2\u0006\u0010)\u001a\u00020\u0014¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020#2\b\u00107\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020#2\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u00020#2\u0006\u0010>\u001a\u00020\u0014¢\u0006\u0004\b?\u00106J\r\u0010@\u001a\u00020#¢\u0006\u0004\b@\u0010%J\r\u0010A\u001a\u00020#¢\u0006\u0004\bA\u0010%J\u0015\u0010C\u001a\u00020#2\u0006\u0010B\u001a\u00020\u0015¢\u0006\u0004\bC\u0010DJ%\u0010H\u001a\u00020#2\u0006\u0010E\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u00102\u0006\u0010G\u001a\u00020\u0014¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020#¢\u0006\u0004\bJ\u0010%J\u0015\u0010L\u001a\u00020#2\u0006\u0010K\u001a\u00020\u0014¢\u0006\u0004\bL\u00106J\u001d\u0010N\u001a\u00020#2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u0015¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010PR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010Q\u001a\u0004\bR\u0010SR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010UR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010V\u001a\u0004\bW\u0010XR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010YR\u001c\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001c\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010\\R\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010\\R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020_0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010\\R\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020_0a8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020g0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001c\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010\\R\u001f\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\f\n\u0004\bk\u0010c\u001a\u0004\bl\u0010eR\u001c\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010\\R\u001f\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\f\n\u0004\bn\u0010c\u001a\u0004\bo\u0010eR\u001c\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010\\R\u001f\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\f\n\u0004\bq\u0010c\u001a\u0004\br\u0010eR(\u0010t\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0014\u0018\u00010s0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010\\R+\u0010u\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0014\u0018\u00010s0a8\u0006¢\u0006\f\n\u0004\bu\u0010c\u001a\u0004\bv\u0010eR\u001c\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010\\R\u001f\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\f\n\u0004\bx\u0010c\u001a\u0004\by\u0010eR\u001c\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010\\R\u001f\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\f\n\u0004\b{\u0010c\u001a\u0004\b|\u0010eR\u001c\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010\\R\u001f\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\f\n\u0004\b~\u0010c\u001a\u0004\b\u007f\u0010eR\u001e\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\\R\"\u0010\u0081\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150a8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010c\u001a\u0005\b\u0081\u0001\u0010eR\u001e\u0010\u0082\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\\R\"\u0010\u0083\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010c\u001a\u0005\b\u0084\u0001\u0010eR\u001e\u0010\u0085\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\\R\"\u0010\u0086\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010c\u001a\u0005\b\u0087\u0001\u0010eR\u001e\u0010\u0088\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\\R\"\u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010c\u001a\u0005\b\u008a\u0001\u0010eR\u001e\u0010\u008b\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\\R\"\u0010\u008c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010c\u001a\u0005\b\u008d\u0001\u0010eR\u001f\u0010\u008f\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008e\u00010Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\\R#\u0010\u0090\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008e\u00010a8\u0006¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010c\u001a\u0005\b\u0091\u0001\u0010eR\u001e\u0010\u0092\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010\\R\"\u0010\u0093\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010c\u001a\u0005\b\u0094\u0001\u0010eR\u001e\u0010\u0095\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010\\R\"\u0010\u0096\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010c\u001a\u0005\b\u0097\u0001\u0010eR\u001e\u0010\u0098\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010\\R\"\u0010\u0099\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010c\u001a\u0005\b\u009a\u0001\u0010eR0\u0010\u009b\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140s\u0018\u00010\u00190Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010\\R4\u0010\u009c\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140s\u0018\u00010\u00190a8\u0006¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010c\u001a\u0005\b\u009d\u0001\u0010eR$\u0010\u009e\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00190Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010\\R(\u0010\u009f\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00190a8\u0006¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010c\u001a\u0005\b \u0001\u0010eR\u001e\u0010¡\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¡\u0001\u0010\\R\"\u0010¢\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140a8\u0006¢\u0006\u000e\n\u0005\b¢\u0001\u0010c\u001a\u0005\b£\u0001\u0010eR\"\u0010¤\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00190f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¤\u0001\u0010iR.\u0010¥\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u0019\u0012\u0004\u0012\u00020\u00140s0f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¥\u0001\u0010iR\u001c\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020#0f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¦\u0001\u0010iR\u001c\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020#0f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b§\u0001\u0010iR\u001e\u0010¨\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¨\u0001\u0010\\R\u001e\u0010©\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b©\u0001\u0010\\R\"\u0010ª\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00190Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bª\u0001\u0010\\R\"\u0010«\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00190Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b«\u0001\u0010\\R\"\u0010¬\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00190Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¬\u0001\u0010\\R\"\u0010\u00ad\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00190Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u00ad\u0001\u0010\\R\u001c\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020#0f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b®\u0001\u0010iR\u001c\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020#0f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¯\u0001\u0010iR\u001b\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020g0°\u00018F¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R!\u0010µ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00190°\u00018F¢\u0006\b\u001a\u0006\b´\u0001\u0010²\u0001R-\u0010·\u0001\u001a\u001b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u0019\u0012\u0004\u0012\u00020\u00140s0°\u00018F¢\u0006\b\u001a\u0006\b¶\u0001\u0010²\u0001R\u001b\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020#0°\u00018F¢\u0006\b\u001a\u0006\b¸\u0001\u0010²\u0001R\u001b\u0010»\u0001\u001a\t\u0012\u0004\u0012\u00020#0°\u00018F¢\u0006\b\u001a\u0006\bº\u0001\u0010²\u0001R\u001b\u0010½\u0001\u001a\t\u0012\u0004\u0012\u00020#0°\u00018F¢\u0006\b\u001a\u0006\b¼\u0001\u0010²\u0001R\u001b\u0010¿\u0001\u001a\t\u0012\u0004\u0012\u00020#0°\u00018F¢\u0006\b\u001a\u0006\b¾\u0001\u0010²\u0001¨\u0006Â\u0001"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "commerceResourceManager", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "maintenanceUseCase", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "Lqm/n;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;Lcom/disney/hkdlcore/domain/MaintenanceUseCase;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lqm/n;)V", C4Constants.LogDomain.DEFAULT, "validVoucherSize", "()I", "firstIndexOfEmptyVoucherCode", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "isValidVoucherCode", "(Ljava/lang/String;)Z", "isRepeatedQrCode", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/EligibilityEntity;", "voucherCode", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxItemDisplayModel;", "mapToEligibilityDisplayModelList", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoItemDisplayModel;", "mapToVoucherDisplayModelList", "(Ljava/util/List;)Ljava/util/List;", C4Constants.LogDomain.DEFAULT, "clearNotEligibilityItemList", "()V", "clearUserInputVoucherCode", "clearAllSelectedVoucherList", "cleanAllData", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, "retrieveVoucher", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint;", VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, "setToolbarTitleAndConfirmButtonText", "(Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint;)V", "Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldDisplayModel;", "getInitManualTextFieldDisplayModelList", "()Ljava/util/List;", "updateManualField", "onClickBack", "onClickApplyVoucher", "(Ljava/lang/String;)V", "position", "onChangeTab", "(Ljava/lang/Integer;)V", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherInfoPrerequisite;", "voucherInfoPrerequisite", "initVoucherInfo", "(Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherInfoPrerequisite;)V", MethodChannelParams.ID, "onClickEligibilityItem", "onClickConfirm", "onClickPermissionButton", "isGranted", "onCameraPermissionChanged", "(Z)V", "isValid", "index", "code", "onManualInputCode", "(ZILjava/lang/String;)V", "onPromptShown", "qrCode", "onScanQrCode", "isManualPage", "trackPageEvent", "(Ljava/lang/String;Z)V", "Landroid/content/Context;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "getCommonResourceManager", "()Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "getAnalyticsTracker", "()Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "Lqm/n;", "Lln0/d0;", "_listingId", "Lln0/d0;", "_currentTabPosition", "_entryPoint", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "_loadingState", "Lkotlinx/coroutines/flow/StateFlow;", "loadingState", "Lkotlinx/coroutines/flow/StateFlow;", "getLoadingState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkn0/g;", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "_errorEvent", "Lkn0/g;", "_selectedVoucherText", "selectedVoucherText", "getSelectedVoucherText", "_applyVoucherText", "applyVoucherText", "getApplyVoucherText", "_scanHintsText", "scanHintsText", "getScanHintsText", "Lkotlin/Pair;", "_scanPrompt", "scanPrompt", "getScanPrompt", "_cameraPermissionDeniedLabelText", "cameraPermissionDeniedLabelText", "getCameraPermissionDeniedLabelText", "_cameraPermissionDeniedButtonText", "cameraPermissionDeniedButtonText", "getCameraPermissionDeniedButtonText", "_cameraExceedLimitText", "cameraExceedLimitText", "getCameraExceedLimitText", "_isShowScanArea", "isShowScanArea", "_manualTitleText", "manualTitleText", "getManualTitleText", "_manualSubtitleText", "manualSubtitleText", "getManualSubtitleText", "_helpLinkText", "helpLinkText", "getHelpLinkText", "_voucherInfoToolbarText", "voucherInfoToolbarText", "getVoucherInfoToolbarText", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "_emptyPage", "emptyPage", "getEmptyPage", "_voucherInfoLabel", "voucherInfoLabel", "getVoucherInfoLabel", "_voucherInfoNotEligibleVoucherTitle", "voucherInfoNotEligibleVoucherTitle", "getVoucherInfoNotEligibleVoucherTitle", "_voucherInfoNotEligibleVoucherSubtitle", "voucherInfoNotEligibleVoucherSubtitle", "getVoucherInfoNotEligibleVoucherSubtitle", "_voucherInfoNotEligibleDisplayModelList", "voucherInfoNotEligibleDisplayModelList", "getVoucherInfoNotEligibleDisplayModelList", "_voucherInfoDisplayModelList", "voucherInfoDisplayModelList", "getVoucherInfoDisplayModelList", "_voucherInfoConfirmButtonText", "voucherInfoConfirmButtonText", "getVoucherInfoConfirmButtonText", "_updateManualFieldEvent", "_backToCheckoutPageEvent", "_routeToSettingEvent", "_routeToApplyVoucherEvent", "_cameraPermissionStatus", "_currentScanValue", "_voucherCodeList", "_voucherEntityList", "_confirmSelectedVoucher", "_selectedVoucher", "_requestCameraPermissionEvent", "_initCameraEvent", "Lln0/i;", "getErrorEvent", "()Lln0/i;", "errorEvent", "getUpdateManualFieldEvent", "updateManualFieldEvent", "getBackToCheckoutPageEvent", "backToCheckoutPageEvent", "getRouteToSettingEvent", "routeToSettingEvent", "getRouteToApplyVoucherEvent", "routeToApplyVoucherEvent", "getRequestCameraPermissionEvent", "requestCameraPermissionEvent", "getInitCameraEvent", "initCameraEvent", "Companion", "VoucherViewModelFactory", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVoucherViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,783:1\n1#2:784\n774#3:785\n865#3,2:786\n360#3,7:788\n1761#3,3:795\n1563#3:798\n1634#3,3:799\n1563#3:802\n1634#3,3:803\n1056#3:806\n32#4:807\n69#4,2:808\n*S KotlinDebug\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel\n*L\n172#1:785\n172#1:786,2\n174#1:788,7\n178#1:795,3\n331#1:798\n331#1:799,3\n357#1:802\n357#1:803,3\n371#1:806\n732#1:807\n733#1:808,2\n*E\n"})
public final class VoucherViewModel extends androidx.lifecycle.r1 {
    private static final androidx.lifecycle.u1.c Factory;
    private static final int MAX_VOUCHER = 5;
    private static final String VOUCHER_REGEX = "^\\d{19}$";
    private final ln0.d0<String> _applyVoucherText;
    private final kn0.g<Pair<List<VoucherEntity>, String>> _backToCheckoutPageEvent;
    private final ln0.d0<String> _cameraExceedLimitText;
    private final ln0.d0<String> _cameraPermissionDeniedButtonText;
    private final ln0.d0<String> _cameraPermissionDeniedLabelText;
    private final ln0.d0<Boolean> _cameraPermissionStatus;
    private final ln0.d0<List<VoucherEntity>> _confirmSelectedVoucher;
    private final ln0.d0<String> _currentScanValue;
    private final ln0.d0<Integer> _currentTabPosition;
    private final ln0.d0<EmptyStatus> _emptyPage;
    private final ln0.d0<VoucherInfoEntryPoint> _entryPoint;
    private final kn0.g<CustomError> _errorEvent;
    private final ln0.d0<String> _helpLinkText;
    private final kn0.g<Unit> _initCameraEvent;
    private final ln0.d0<Boolean> _isShowScanArea;
    private final ln0.d0<String> _listingId;
    private final ln0.d0<LoadingState> _loadingState;
    private final ln0.d0<String> _manualSubtitleText;
    private final ln0.d0<String> _manualTitleText;
    private final kn0.g<Unit> _requestCameraPermissionEvent;
    private final kn0.g<Unit> _routeToApplyVoucherEvent;
    private final kn0.g<Unit> _routeToSettingEvent;
    private final ln0.d0<String> _scanHintsText;
    private final ln0.d0<Pair<Boolean, String>> _scanPrompt;
    private final ln0.d0<List<VoucherEntity>> _selectedVoucher;
    private final ln0.d0<String> _selectedVoucherText;
    private final kn0.g<List<String>> _updateManualFieldEvent;
    private final ln0.d0<List<String>> _voucherCodeList;
    private final ln0.d0<List<VoucherEntity>> _voucherEntityList;
    private final ln0.d0<String> _voucherInfoConfirmButtonText;
    private final ln0.d0<List<VoucherInfoItemDisplayModel>> _voucherInfoDisplayModelList;
    private final ln0.d0<String> _voucherInfoLabel;
    private final ln0.d0<List<Pair<String, String>>> _voucherInfoNotEligibleDisplayModelList;
    private final ln0.d0<String> _voucherInfoNotEligibleVoucherSubtitle;
    private final ln0.d0<String> _voucherInfoNotEligibleVoucherTitle;
    private final ln0.d0<String> _voucherInfoToolbarText;
    private final AnalyticsTracker analyticsTracker;
    private final Context applicationContext;
    private final StateFlow<String> applyVoucherText;
    private final StateFlow<String> cameraExceedLimitText;
    private final StateFlow<String> cameraPermissionDeniedButtonText;
    private final StateFlow<String> cameraPermissionDeniedLabelText;
    private final HKDLCommerceResourceManager commerceResourceManager;
    private final HKDLCommonResourceManager commonResourceManager;
    private final qm.n crashHelper;
    private final StateFlow<EmptyStatus> emptyPage;
    private final StateFlow<String> helpLinkText;
    private final StateFlow<Boolean> isShowScanArea;
    private final StateFlow<LoadingState> loadingState;
    private final MaintenanceUseCase maintenanceUseCase;
    private final StateFlow<String> manualSubtitleText;
    private final StateFlow<String> manualTitleText;
    private final StateFlow<String> scanHintsText;
    private final StateFlow<Pair<Boolean, String>> scanPrompt;
    private final StateFlow<String> selectedVoucherText;
    private final StateFlow<String> voucherInfoConfirmButtonText;
    private final StateFlow<List<VoucherInfoItemDisplayModel>> voucherInfoDisplayModelList;
    private final StateFlow<String> voucherInfoLabel;
    private final StateFlow<List<Pair<String, String>>> voucherInfoNotEligibleDisplayModelList;
    private final StateFlow<String> voucherInfoNotEligibleVoucherSubtitle;
    private final StateFlow<String> voucherInfoNotEligibleVoucherTitle;
    private final StateFlow<String> voucherInfoToolbarText;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$1", f = "VoucherViewModel.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, "isPermissionGranted", "maintenance"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$1$1", f = "VoucherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00801 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Pair<? extends Boolean, ? extends Boolean>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            C00801(Continuation<? super C00801> continuation) {
                super(3, continuation);
            }

            public final Object invoke(Boolean bool, boolean z, Continuation<? super Pair<Boolean, Boolean>> continuation) {
                C00801 c00801 = new C00801(continuation);
                c00801.L$0 = bool;
                c00801.Z$0 = z;
                return c00801.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Boolean bool = (Boolean) this.L$0;
                boolean z = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Pair(bool, Boxing.boxBoolean(z));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((Boolean) obj, ((Boolean) obj2).booleanValue(), (Continuation<? super Pair<Boolean, Boolean>>) obj3);
            }
        }

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$1$2", f = "VoucherViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {232, 235}, m = "invokeSuspend", n = {"<destruct>", "isPermissionGranted", "maintenance", "<destruct>", "isPermissionGranted", "maintenance"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends Boolean>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            Object L$1;
            boolean Z$0;
            int label;
            final /* synthetic */ VoucherViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(VoucherViewModel voucherViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = voucherViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
            
                if (r3.o(r5, r6) == r1) goto L22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
            
                if (r4.o(r5, r6) == r1) goto L22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
            
                return r1;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Boolean bool = (Boolean) pair.component1();
                    boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                    if (bool == null) {
                        return Unit.INSTANCE;
                    }
                    if (bool.booleanValue()) {
                        kn0.g gVar = this.this$0._initCameraEvent;
                        Unit unit = Unit.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(bool);
                        this.Z$0 = zBooleanValue;
                        this.label = 1;
                    } else if (!zBooleanValue) {
                        kn0.g gVar2 = this.this$0._requestCameraPermissionEvent;
                        Unit unit2 = Unit.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(bool);
                        this.Z$0 = zBooleanValue;
                        this.label = 2;
                    }
                } else {
                    if (i != 1 && i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<Boolean, Boolean> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarK = ln0.k.K(VoucherViewModel.this._cameraPermissionStatus, VoucherViewModel.this.maintenanceUseCase.isCommerceMaintenance(), new C00801(null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(VoucherViewModel.this, null);
                this.label = 1;
                if (ln0.k.l(iVarK, anonymousClass2, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$2", f = "VoucherViewModel.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "entityList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$2$1", f = "VoucherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nVoucherViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,783:1\n774#2:784\n865#2,2:785\n774#2:787\n865#2,2:788\n1563#2:790\n1634#2,3:791\n*S KotlinDebug\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$2$1\n*L\n244#1:784\n244#1:785,2\n248#1:787\n248#1:788,2\n250#1:790\n250#1:791,3\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends VoucherEntity>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VoucherViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(VoucherViewModel voucherViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = voucherViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) {
                List list = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List list2 = list;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (!((VoucherEntity) obj2).getEligibilityList().isEmpty()) {
                        arrayList.add(obj2);
                    }
                }
                this.this$0._voucherInfoDisplayModelList.setValue(this.this$0.mapToVoucherDisplayModelList(arrayList));
                ArrayList<VoucherEntity> arrayList2 = new ArrayList();
                for (Object obj3 : list2) {
                    if (((VoucherEntity) obj3).getEligibilityList().isEmpty()) {
                        arrayList2.add(obj3);
                    }
                }
                if (arrayList2.isEmpty()) {
                    this.this$0.clearNotEligibilityItemList();
                } else {
                    ln0.d0 d0Var = this.this$0._voucherInfoNotEligibleDisplayModelList;
                    VoucherViewModel voucherViewModel = this.this$0;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                    for (VoucherEntity voucherEntity : arrayList2) {
                        arrayList3.add(TuplesKt.to(ViewKt.localize(voucherViewModel.applicationContext, "page_detail.label.voucher_item.text") + " (" + StringXKt.shortenStringWithEllipsis(voucherEntity.getCode()) + ")", ViewXKt.applyValue(AutomationID.GENERAL_CON_NON_USABLE_VOUCHER_CON_ELIGIBILITY_ID, MapsKt.mapOf(TuplesKt.to("{eligibilityId}", voucherEntity.getCode())))));
                    }
                    d0Var.setValue(arrayList3);
                    this.this$0._voucherInfoNotEligibleVoucherTitle.setValue(ViewKt.localize(this.this$0.applicationContext, "page_detail.label.not_eligible_voucher.text"));
                    this.this$0._voucherInfoNotEligibleVoucherSubtitle.setValue(ViewKt.localize(this.this$0.applicationContext, "page_detail.text.not_eligible_voucher.text"));
                }
                this.this$0._emptyPage.setValue((arrayList.isEmpty() || (!arrayList2.isEmpty() && arrayList2.size() == list.size())) ? EmptyStatus.VoucherEmpty : null);
                return Unit.INSTANCE;
            }

            public final Object invoke(List<VoucherEntity> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.d0 d0Var = VoucherViewModel.this._voucherEntityList;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(VoucherViewModel.this, null);
                this.label = 1;
                if (ln0.k.l(d0Var, anonymousClass1, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$3", f = "VoucherViewModel.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "voucherList", "permissionGranted"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$3$1", f = "VoucherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<List<? extends String>, Boolean, Continuation<? super Pair<? extends List<? extends String>, ? extends Boolean>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                List list = (List) this.L$0;
                Boolean bool = (Boolean) this.L$1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Pair(list, bool);
            }

            public final Object invoke(List<String> list, Boolean bool, Continuation<? super Pair<? extends List<String>, Boolean>> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = bool;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new AnonymousClass3(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarK = ln0.k.K(VoucherViewModel.this._voucherCodeList, VoucherViewModel.this._cameraPermissionStatus, new AnonymousClass1(null));
                final VoucherViewModel voucherViewModel = VoucherViewModel.this;
                ln0.j jVar = new ln0.j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel.3.2
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Pair<? extends List<String>, Boolean>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Pair<? extends List<String>, Boolean> pair, Continuation<? super Unit> continuation) {
                        List list = (List) pair.component1();
                        Boolean bool = (Boolean) pair.component2();
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                        boolean z = voucherViewModel.validVoucherSize() == list.size();
                        String strLocalize = null;
                        voucherViewModel._cameraExceedLimitText.setValue(z ? ViewKt.localize(voucherViewModel.applicationContext, "page_detail.label.scanner_tips_exceed.text") : null);
                        voucherViewModel._scanHintsText.setValue((z || !zBooleanValue) ? null : ViewKt.localize(voucherViewModel.applicationContext, "page_detail.label.scanner_tips.text"));
                        voucherViewModel._cameraPermissionDeniedButtonText.setValue((z || zBooleanValue) ? null : ViewKt.localize(voucherViewModel.applicationContext, "page_detail.btn.go_to_setting.text"));
                        ln0.d0 d0Var = voucherViewModel._cameraPermissionDeniedLabelText;
                        if (!z && !zBooleanValue) {
                            strLocalize = ViewKt.localize(voucherViewModel.applicationContext, "page_detail.label.scanner_tips_setting.text");
                        }
                        d0Var.setValue(strLocalize);
                        voucherViewModel._isShowScanArea.setValue(Boxing.boxBoolean(!z && zBooleanValue));
                        voucherViewModel._selectedVoucherText.setValue(voucherViewModel.validVoucherSize() + " " + ViewKt.localize(voucherViewModel.applicationContext, "page_detail.label.no_of_scanned.text") + " " + ViewKt.localize(voucherViewModel.applicationContext, "page_detail.label.scanned.text"));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (iVarK.collect(jVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$4", f = "VoucherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new AnonymousClass4(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VoucherViewModel.this._applyVoucherText.setValue(ViewKt.localize(VoucherViewModel.this.applicationContext, "page_detail.btn.query_voucher.text"));
            VoucherViewModel.this._helpLinkText.setValue(ViewKt.localize(VoucherViewModel.this.applicationContext, "page_detail.btn.where_is_voucher_code.text"));
            VoucherViewModel.this._manualTitleText.setValue(ViewKt.localize(VoucherViewModel.this.applicationContext, "page_detail.title.input_voucher.text"));
            VoucherViewModel.this._manualSubtitleText.setValue(ViewKt.localize(VoucherViewModel.this.applicationContext, "page_detail.text.input_voucher.text"));
            VoucherViewModel.this._voucherInfoLabel.setValue(ViewKt.localize(VoucherViewModel.this.applicationContext, "page_detail.text.voucher_info.text"));
            VoucherViewModel.this._voucherInfoConfirmButtonText.setValue(ViewKt.localize(VoucherViewModel.this.applicationContext, "page_detail.btn.apply_voucher.text"));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", C4Constants.LogDomain.DEFAULT, "VOUCHER_REGEX", "Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "MAX_VOUCHER", "I", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.lifecycle.u1.c getFactory() {
            return VoucherViewModel.Factory;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$VoucherViewModelFactory;", "Landroidx/lifecycle/u1$c;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "Landroid/app/Application;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class VoucherViewModelFactory implements androidx.lifecycle.u1.c {
        public static final int $stable = 8;
        private final Application application;

        public VoucherViewModelFactory(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.application = application;
        }

        public /* bridge */ <T extends androidx.lifecycle.r1> T create(Class<T> cls, t5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends androidx.lifecycle.r1> T create(KClass<T> kClass, t5.a aVar) {
            return (T) super.create(kClass, aVar);
        }

        public <T extends androidx.lifecycle.r1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            po.b bVar = this.application;
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
            po.a aVarS = bVar.s();
            Object applicationContext = this.application.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider");
            HKDLCommerceComponent hKDLCommerceComponent = ((HKDLCommerceComponentProvider) applicationContext).getHKDLCommerceComponent();
            Object applicationContext2 = this.application.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
            Context applicationContext3 = this.application.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            HKDLCommonResourceManager commonResourceManager = hKDLCommerceComponent.getCommonResourceManager();
            HKDLCommerceResourceManager commerceResourceManager = hKDLCommerceComponent.getCommerceResourceManager();
            MaintenanceUseCase maintenanceUseCase = ((HKDLCoreComponentProvider) applicationContext2).getHKDLCoreComponent().manager().getMaintenanceUseCase();
            AnalyticsTracker analyticsTracker = new AnalyticsTracker(aVarS.c());
            qm.n nVarA = aVarS.a();
            Intrinsics.checkNotNullExpressionValue(nVarA, "getCrashHelper(...)");
            return new VoucherViewModel(applicationContext3, commonResourceManager, commerceResourceManager, maintenanceUseCase, analyticsTracker, nVarA);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$clearAllSelectedVoucherList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$clearAllSelectedVoucherList$1", f = "VoucherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02831 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02831(Continuation<? super C02831> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new C02831(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VoucherViewModel.this._selectedVoucher.setValue(CollectionsKt.emptyList());
            VoucherViewModel.this._confirmSelectedVoucher.setValue(CollectionsKt.emptyList());
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$initVoucherInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$initVoucherInfo$1", f = "VoucherViewModel.kt", i = {0, 0}, l = {456}, m = "invokeSuspend", n = {VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nVoucherViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$initVoucherInfo$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,783:1\n1563#2:784\n1634#2,2:785\n1563#2:787\n1634#2,3:788\n1636#2:791\n*S KotlinDebug\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$initVoucherInfo$1\n*L\n443#1:784\n443#1:785,2\n448#1:787\n448#1:788,3\n443#1:791\n*E\n"})
    static final class C02841 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ VoucherInfoPrerequisite $voucherInfoPrerequisite;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VoucherViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02841(VoucherInfoPrerequisite voucherInfoPrerequisite, VoucherViewModel voucherViewModel, Continuation<? super C02841> continuation) {
            super(2, continuation);
            this.$voucherInfoPrerequisite = voucherInfoPrerequisite;
            this.this$0 = voucherViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02841(this.$voucherInfoPrerequisite, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            List<VoucherEntity> listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VoucherInfoPrerequisite voucherInfoPrerequisite = this.$voucherInfoPrerequisite;
                if (voucherInfoPrerequisite != null) {
                    VoucherViewModel voucherViewModel = this.this$0;
                    voucherViewModel._listingId.setValue(voucherInfoPrerequisite.getListingId());
                    voucherViewModel._entryPoint.setValue(voucherInfoPrerequisite.getEntryPoint());
                }
                VoucherInfoEntryPoint voucherInfoEntryPoint = (VoucherInfoEntryPoint) this.this$0._entryPoint.getValue();
                if (voucherInfoEntryPoint != null && (str = (String) this.this$0._listingId.getValue()) != null) {
                    this.this$0.setToolbarTitleAndConfirmButtonText(voucherInfoEntryPoint);
                    if (Intrinsics.areEqual(voucherInfoEntryPoint, VoucherInfoEntryPoint.ViewAppliedVoucher.INSTANCE)) {
                        VoucherInfoPrerequisite voucherInfoPrerequisite2 = this.$voucherInfoPrerequisite;
                        if (voucherInfoPrerequisite2 == null || (listEmptyList = voucherInfoPrerequisite2.getVoucherList()) == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        this.this$0._selectedVoucher.setValue(listEmptyList);
                        List<VoucherInfoItemDisplayModel> listMapToVoucherDisplayModelList = this.this$0.mapToVoucherDisplayModelList(CollectionsKt.toMutableList(listEmptyList));
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMapToVoucherDisplayModelList, 10));
                        for (VoucherInfoItemDisplayModel voucherInfoItemDisplayModel : listMapToVoucherDisplayModelList) {
                            List mutableList = CollectionsKt.toMutableList(voucherInfoItemDisplayModel.getVoucherInfoCheckboxItemDisplayModelList());
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(mutableList, 10));
                            Iterator it = mutableList.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(VoucherInfoCheckboxItemDisplayModel.copy$default((VoucherInfoCheckboxItemDisplayModel) it.next(), null, true, null, null, null, null, null, null, 253, null));
                            }
                            arrayList.add(VoucherInfoItemDisplayModel.copy$default(voucherInfoItemDisplayModel, null, 0, null, null, arrayList2, null, 47, null));
                        }
                        this.this$0._voucherInfoDisplayModelList.setValue(arrayList);
                    } else {
                        VoucherViewModel voucherViewModel2 = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(voucherInfoEntryPoint);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                        this.label = 1;
                        if (voucherViewModel2.retrieveVoucher(str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onCameraPermissionChanged$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onCameraPermissionChanged$1", f = "VoucherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02851 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isGranted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02851(boolean z, Continuation<? super C02851> continuation) {
            super(2, continuation);
            this.$isGranted = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new C02851(this.$isGranted, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VoucherViewModel.this._cameraPermissionStatus.setValue(Boxing.boxBoolean(this.$isGranted));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onClickApplyVoucher$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onClickApplyVoucher$1", f = "VoucherViewModel.kt", i = {}, l = {411}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02861 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $listingId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02861(String str, Continuation<? super C02861> continuation) {
            super(2, continuation);
            this.$listingId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new C02861(this.$listingId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (VoucherViewModel.this.validVoucherSize() > 0) {
                    AnalyticsActionHelper analyticsActionHelper = AnalyticsActionHelper.INSTANCE;
                    AnalyticsTracker analyticsTracker = VoucherViewModel.this.getAnalyticsTracker();
                    String str = this.$listingId;
                    OnePlatformUiConfig uiConfig = VoucherViewModel.this.commerceResourceManager.getUiConfigUseCase().getUiConfig();
                    Integer num = (Integer) VoucherViewModel.this._currentTabPosition.getValue();
                    boolean z = false;
                    if ((num == null || num.intValue() != 0) && num != null && num.intValue() == 1) {
                        z = true;
                    }
                    analyticsActionHelper.trackActionOnClickApplyVoucher(analyticsTracker, str, uiConfig, z);
                    kn0.g gVar = VoucherViewModel.this._routeToApplyVoucherEvent;
                    Unit unit = Unit.INSTANCE;
                    this.label = 1;
                    if (gVar.o(unit, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onClickConfirm$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onClickConfirm$1", f = "VoucherViewModel.kt", i = {0}, l = {633}, m = "invokeSuspend", n = {VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nVoucherViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$onClickConfirm$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,783:1\n1563#2:784\n1634#2,2:785\n1563#2:787\n1634#2,3:788\n1636#2:791\n*S KotlinDebug\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$onClickConfirm$1\n*L\n625#1:784\n625#1:785,2\n626#1:787\n626#1:788,3\n625#1:791\n*E\n"})
    static final class C02871 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C02871(Continuation<? super C02871> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new C02871(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VoucherInfoEntryPoint voucherInfoEntryPoint = (VoucherInfoEntryPoint) VoucherViewModel.this._entryPoint.getValue();
                if (voucherInfoEntryPoint == null) {
                    return Unit.INSTANCE;
                }
                VoucherViewModel.this._confirmSelectedVoucher.setValue(VoucherViewModel.this._selectedVoucher.getValue());
                if (Intrinsics.areEqual(voucherInfoEntryPoint, VoucherInfoEntryPoint.ApplyVoucher.INSTANCE) && ((List) VoucherViewModel.this._confirmSelectedVoucher.getValue()).isEmpty()) {
                    return Unit.INSTANCE;
                }
                AnalyticsActionHelper analyticsActionHelper = AnalyticsActionHelper.INSTANCE;
                AnalyticsTracker analyticsTracker = VoucherViewModel.this.getAnalyticsTracker();
                String str = (String) VoucherViewModel.this._listingId.getValue();
                OnePlatformUiConfig uiConfig = VoucherViewModel.this.commerceResourceManager.getUiConfigUseCase().getUiConfig();
                Iterable iterable = (Iterable) VoucherViewModel.this._confirmSelectedVoucher.getValue();
                VoucherViewModel voucherViewModel = VoucherViewModel.this;
                int i2 = 10;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    List<EligibilityEntity> eligibilityList = ((VoucherEntity) it.next()).getEligibilityList();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibilityList, i2));
                    for (EligibilityEntity eligibilityEntity : eligibilityList) {
                        arrayList2.add(ViewKt.localize(voucherViewModel.applicationContext, "type_id." + eligibilityEntity.getEligibilityTypeId() + ".name.text"));
                    }
                    arrayList.add(arrayList2);
                    i2 = 10;
                }
                analyticsActionHelper.trackActionOnClickConfirmVoucher(analyticsTracker, str, uiConfig, CollectionsKt.joinToString$default(CollectionsKt.flatten(arrayList), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                kn0.g gVar = VoucherViewModel.this._backToCheckoutPageEvent;
                Pair pair = new Pair(VoucherViewModel.this._confirmSelectedVoucher.getValue(), voucherInfoEntryPoint.getName());
                this.L$0 = SpillingKt.nullOutSpilledVariable(voucherInfoEntryPoint);
                this.label = 1;
                if (gVar.o(pair, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            VoucherViewModel.this.cleanAllData();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onClickEligibilityItem$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onClickEligibilityItem$1", f = "VoucherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nVoucherViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$onClickEligibilityItem$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,783:1\n295#2:784\n295#2,2:785\n296#2:787\n295#2,2:788\n295#2,2:790\n295#2,2:792\n827#2:794\n855#2,2:795\n*S KotlinDebug\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$onClickEligibilityItem$1\n*L\n545#1:784\n546#1:785,2\n545#1:787\n549#1:788,2\n553#1:790,2\n571#1:792,2\n573#1:794\n573#1:795,2\n*E\n"})
    static final class C02881 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02881(String str, Continuation<? super C02881> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VoucherEntity invokeSuspend$lambda$0$6(VoucherEntity voucherEntity, VoucherEntity voucherEntity2) {
            return Intrinsics.areEqual(voucherEntity2.getCode(), voucherEntity.getCode()) ? voucherEntity : voucherEntity2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0$7(VoucherEntity voucherEntity, VoucherEntity voucherEntity2) {
            return Intrinsics.areEqual(voucherEntity2.getCode(), voucherEntity.getCode());
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new C02881(this.$id, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object next;
            Object next2;
            Object next3;
            Object next4;
            List mutableList;
            Object next5;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ln0.d0 d0Var = VoucherViewModel.this._selectedVoucher;
            List mutableList2 = CollectionsKt.toMutableList((Collection) VoucherViewModel.this._selectedVoucher.getValue());
            VoucherViewModel voucherViewModel = VoucherViewModel.this;
            String str = this.$id;
            Iterator it = ((Iterable) voucherViewModel._voucherEntityList.getValue()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Iterator<T> it2 = ((VoucherEntity) next).getEligibilityList().iterator();
                do {
                    if (!it2.hasNext()) {
                        next5 = null;
                        break;
                    }
                    next5 = it2.next();
                } while (!Intrinsics.areEqual(((EligibilityEntity) next5).getEligibilityId(), str));
            } while (next5 == null);
            VoucherEntity voucherEntity = (VoucherEntity) next;
            if (voucherEntity == null) {
                return Unit.INSTANCE;
            }
            Iterator<T> it3 = voucherEntity.getEligibilityList().iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (!Intrinsics.areEqual(((EligibilityEntity) next2).getEligibilityId(), str));
            EligibilityEntity eligibilityEntity = (EligibilityEntity) next2;
            if (eligibilityEntity == null) {
                return Unit.INSTANCE;
            }
            Iterator it4 = mutableList2.iterator();
            do {
                if (!it4.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it4.next();
            } while (!Intrinsics.areEqual(((VoucherEntity) next3).getCode(), voucherEntity.getCode()));
            VoucherEntity voucherEntity2 = (VoucherEntity) next3;
            List<EligibilityEntity> eligibilityList = voucherEntity2 != null ? voucherEntity2.getEligibilityList() : null;
            if (voucherEntity2 == null) {
                Boxing.boxBoolean(mutableList2.add(new VoucherEntity(voucherEntity.getCode(), CollectionsKt.listOf(eligibilityEntity))));
            } else {
                if (eligibilityList == null) {
                    mutableList = CollectionsKt.listOf(eligibilityEntity);
                } else {
                    List<EligibilityEntity> list = eligibilityList;
                    Iterator<T> it5 = list.iterator();
                    do {
                        if (!it5.hasNext()) {
                            next4 = null;
                            break;
                        }
                        next4 = it5.next();
                    } while (!Intrinsics.areEqual(((EligibilityEntity) next4).getEligibilityId(), eligibilityEntity.getEligibilityId()));
                    if (next4 != null) {
                        mutableList = new ArrayList();
                        for (Object obj2 : list) {
                            if (!Intrinsics.areEqual(((EligibilityEntity) obj2).getEligibilityId(), eligibilityEntity.getEligibilityId())) {
                                mutableList.add(obj2);
                            }
                        }
                    } else {
                        mutableList = CollectionsKt.toMutableList(eligibilityList);
                        mutableList.add(eligibilityEntity);
                    }
                }
                final VoucherEntity voucherEntityCopy$default = VoucherEntity.copy$default(voucherEntity2, null, mutableList, 1, null);
                if (mutableList.isEmpty()) {
                    Boxing.boxBoolean(CollectionsKt.removeAll(mutableList2, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.z1
                        public final Object invoke(Object obj3) {
                            return Boolean.valueOf(VoucherViewModel.C02881.invokeSuspend$lambda$0$7(voucherEntityCopy$default, (VoucherEntity) obj3));
                        }
                    }));
                } else {
                    mutableList2.replaceAll(new UnaryOperator() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.y1
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            return VoucherViewModel.C02881.invokeSuspend$lambda$0$6(voucherEntityCopy$default, (VoucherEntity) obj3);
                        }
                    });
                    Unit unit = Unit.INSTANCE;
                }
            }
            d0Var.setValue(mutableList2);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onClickPermissionButton$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onClickPermissionButton$1", f = "VoucherViewModel.kt", i = {}, l = {645}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02891 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02891(Continuation<? super C02891> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new C02891(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = VoucherViewModel.this._routeToSettingEvent;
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
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onManualInputCode$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onManualInputCode$1", f = "VoucherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02901 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ int $index;
        final /* synthetic */ boolean $isValid;
        final /* synthetic */ List<String> $newList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02901(boolean z, List<String> list, int i, String str, Continuation<? super C02901> continuation) {
            super(2, continuation);
            this.$isValid = z;
            this.$newList = list;
            this.$index = i;
            this.$code = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new C02901(this.$isValid, this.$newList, this.$index, this.$code, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List<String> list;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ln0.d0 d0Var = VoucherViewModel.this._voucherCodeList;
            if (this.$isValid) {
                list = this.$newList;
                list.set(this.$index, this.$code);
            } else {
                list = this.$newList;
                list.set(this.$index, C4Constants.LogDomain.DEFAULT);
            }
            d0Var.setValue(list);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onPromptShown$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$onPromptShown$1", f = "VoucherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02911 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02911(Continuation<? super C02911> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new C02911(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VoucherViewModel.this._scanPrompt.setValue((Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$retrieveVoucher$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel", f = "VoucherViewModel.kt", i = {0, 1, 1, 1}, l = {482, 527}, m = "retrieveVoucher", n = {VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, "it", "$i$a$-onFailure-VoucherViewModel$retrieveVoucher$4"}, s = {"L$0", "L$0", "L$2", "I$0"}, v = 1)
    static final class C02921 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C02921(Continuation<? super C02921> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoucherViewModel.this.retrieveVoucher(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$retrieveVoucher$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$retrieveVoucher$2", f = "VoucherViewModel.kt", i = {0, 0, 0, 0, 0}, l = {496}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "voucherCodeList", "config", "$i$a$-runCatching-VoucherViewModel$retrieveVoucher$2$1"}, s = {"L$0", "L$2", "L$3", "L$4", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nVoucherViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$retrieveVoucher$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,783:1\n774#2:784\n865#2,2:785\n*S KotlinDebug\n*F\n+ 1 VoucherViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel$retrieveVoucher$2\n*L\n494#1:784\n494#1:785,2\n*E\n"})
    static final class C02932 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Result<? extends Unit>>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        C02932(Continuation<? super C02932> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02932 c02932 = VoucherViewModel.this.new C02932(continuation);
            c02932.L$0 = obj;
            return c02932;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            VoucherViewModel voucherViewModel;
            ln0.d0 d0Var;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    VoucherViewModel voucherViewModel2 = VoucherViewModel.this;
                    Result.Companion companion = Result.Companion;
                    voucherViewModel2._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                    OnePlatformUiConfig uiConfig = voucherViewModel2.commerceResourceManager.getUiConfigUseCase().getUiConfig();
                    if (uiConfig == null) {
                        throw new IllegalArgumentException("Configuration not found");
                    }
                    voucherViewModel2._voucherEntityList.setValue(CollectionsKt.emptyList());
                    Iterable iterable = (Iterable) voucherViewModel2._voucherCodeList.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : iterable) {
                        if (!StringsKt.isBlank((String) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    List<String> listDistinct = CollectionsKt.distinct(arrayList);
                    ln0.d0 d0Var2 = voucherViewModel2._voucherEntityList;
                    VoucherUseCase voucherUseCase = voucherViewModel2.commerceResourceManager.getVoucherUseCase();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = voucherViewModel2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(listDistinct);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(uiConfig);
                    this.L$5 = d0Var2;
                    this.I$0 = 0;
                    this.label = 1;
                    Object voucherList = voucherUseCase.getVoucherList(listDistinct, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, this);
                    if (voucherList == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = voucherList;
                    voucherViewModel = voucherViewModel2;
                    d0Var = d0Var2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d0Var = (ln0.d0) this.L$5;
                    voucherViewModel = (VoucherViewModel) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                d0Var.setValue(obj);
                voucherViewModel.clearUserInputVoucherCode();
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            return Result.box-impl(obj2);
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$setToolbarTitleAndConfirmButtonText$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$setToolbarTitleAndConfirmButtonText$1", f = "VoucherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02941 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ VoucherInfoEntryPoint $entryPoint;
        int label;
        final /* synthetic */ VoucherViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02941(VoucherInfoEntryPoint voucherInfoEntryPoint, VoucherViewModel voucherViewModel, Continuation<? super C02941> continuation) {
            super(2, continuation);
            this.$entryPoint = voucherInfoEntryPoint;
            this.this$0 = voucherViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02941(this.$entryPoint, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String strLocalize;
            String strLocalize2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VoucherInfoEntryPoint voucherInfoEntryPoint = this.$entryPoint;
            if (Intrinsics.areEqual(voucherInfoEntryPoint, VoucherInfoEntryPoint.ViewAppliedVoucher.INSTANCE)) {
                strLocalize = ViewKt.localize(this.this$0.applicationContext, "page_header.title.view_applied_voucher.text");
                strLocalize2 = ViewKt.localize(this.this$0.applicationContext, "page_detail.btn.update_voucher.text");
            } else {
                if (!Intrinsics.areEqual(voucherInfoEntryPoint, VoucherInfoEntryPoint.ApplyVoucher.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                strLocalize = ViewKt.localize(this.this$0.applicationContext, "page_header.title.voucher_info.text");
                strLocalize2 = ViewKt.localize(this.this$0.applicationContext, "page_detail.btn.apply_voucher.text");
            }
            this.this$0._voucherInfoToolbarText.setValue(strLocalize);
            this.this$0._voucherInfoConfirmButtonText.setValue(strLocalize2);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$updateManualField$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$updateManualField$1", f = "VoucherViewModel.kt", i = {}, l = {376}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02951 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02951(Continuation<? super C02951> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherViewModel.this.new C02951(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = VoucherViewModel.this._updateManualFieldEvent;
                Object value = VoucherViewModel.this._voucherCodeList.getValue();
                this.label = 1;
                if (gVar.o(value, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(VoucherViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.w1
            public final Object invoke(Object obj) {
                return VoucherViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    public VoucherViewModel(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCommerceResourceManager hKDLCommerceResourceManager, MaintenanceUseCase maintenanceUseCase, AnalyticsTracker analyticsTracker, qm.n nVar) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(hKDLCommerceResourceManager, "commerceResourceManager");
        Intrinsics.checkNotNullParameter(maintenanceUseCase, "maintenanceUseCase");
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.applicationContext = context;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.commerceResourceManager = hKDLCommerceResourceManager;
        this.maintenanceUseCase = maintenanceUseCase;
        this.analyticsTracker = analyticsTracker;
        this.crashHelper = nVar;
        this._listingId = ln0.s0.a((Object) null);
        this._currentTabPosition = ln0.s0.a((Object) null);
        this._entryPoint = ln0.s0.a((Object) null);
        ln0.d0<LoadingState> d0VarA = ln0.s0.a(LoadingState.Completed.INSTANCE);
        this._loadingState = d0VarA;
        this.loadingState = d0VarA;
        this._errorEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        ln0.d0<String> d0VarA2 = ln0.s0.a((Object) null);
        this._selectedVoucherText = d0VarA2;
        this.selectedVoucherText = d0VarA2;
        ln0.d0<String> d0VarA3 = ln0.s0.a((Object) null);
        this._applyVoucherText = d0VarA3;
        this.applyVoucherText = d0VarA3;
        ln0.d0<String> d0VarA4 = ln0.s0.a((Object) null);
        this._scanHintsText = d0VarA4;
        this.scanHintsText = d0VarA4;
        ln0.d0<Pair<Boolean, String>> d0VarA5 = ln0.s0.a((Object) null);
        this._scanPrompt = d0VarA5;
        this.scanPrompt = d0VarA5;
        ln0.d0<String> d0VarA6 = ln0.s0.a((Object) null);
        this._cameraPermissionDeniedLabelText = d0VarA6;
        this.cameraPermissionDeniedLabelText = d0VarA6;
        ln0.d0<String> d0VarA7 = ln0.s0.a((Object) null);
        this._cameraPermissionDeniedButtonText = d0VarA7;
        this.cameraPermissionDeniedButtonText = d0VarA7;
        ln0.d0<String> d0VarA8 = ln0.s0.a((Object) null);
        this._cameraExceedLimitText = d0VarA8;
        this.cameraExceedLimitText = d0VarA8;
        ln0.d0<Boolean> d0VarA9 = ln0.s0.a((Object) null);
        this._isShowScanArea = d0VarA9;
        this.isShowScanArea = d0VarA9;
        ln0.d0<String> d0VarA10 = ln0.s0.a((Object) null);
        this._manualTitleText = d0VarA10;
        this.manualTitleText = d0VarA10;
        ln0.d0<String> d0VarA11 = ln0.s0.a((Object) null);
        this._manualSubtitleText = d0VarA11;
        this.manualSubtitleText = d0VarA11;
        ln0.d0<String> d0VarA12 = ln0.s0.a((Object) null);
        this._helpLinkText = d0VarA12;
        this.helpLinkText = d0VarA12;
        ln0.d0<String> d0VarA13 = ln0.s0.a((Object) null);
        this._voucherInfoToolbarText = d0VarA13;
        this.voucherInfoToolbarText = d0VarA13;
        ln0.d0<EmptyStatus> d0VarA14 = ln0.s0.a((Object) null);
        this._emptyPage = d0VarA14;
        this.emptyPage = d0VarA14;
        ln0.d0<String> d0VarA15 = ln0.s0.a((Object) null);
        this._voucherInfoLabel = d0VarA15;
        this.voucherInfoLabel = d0VarA15;
        ln0.d0<String> d0VarA16 = ln0.s0.a((Object) null);
        this._voucherInfoNotEligibleVoucherTitle = d0VarA16;
        this.voucherInfoNotEligibleVoucherTitle = d0VarA16;
        ln0.d0<String> d0VarA17 = ln0.s0.a((Object) null);
        this._voucherInfoNotEligibleVoucherSubtitle = d0VarA17;
        this.voucherInfoNotEligibleVoucherSubtitle = d0VarA17;
        ln0.d0<List<Pair<String, String>>> d0VarA18 = ln0.s0.a((Object) null);
        this._voucherInfoNotEligibleDisplayModelList = d0VarA18;
        this.voucherInfoNotEligibleDisplayModelList = d0VarA18;
        ln0.d0<List<VoucherInfoItemDisplayModel>> d0VarA19 = ln0.s0.a((Object) null);
        this._voucherInfoDisplayModelList = d0VarA19;
        this.voucherInfoDisplayModelList = d0VarA19;
        ln0.d0<String> d0VarA20 = ln0.s0.a((Object) null);
        this._voucherInfoConfirmButtonText = d0VarA20;
        this.voucherInfoConfirmButtonText = d0VarA20;
        this._updateManualFieldEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._backToCheckoutPageEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToSettingEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToApplyVoucherEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._cameraPermissionStatus = ln0.s0.a(Boolean.TRUE);
        this._currentScanValue = ln0.s0.a((Object) null);
        ArrayList arrayList = new ArrayList(5);
        for (int i = 0; i < 5; i++) {
            arrayList.add(C4Constants.LogDomain.DEFAULT);
        }
        this._voucherCodeList = ln0.s0.a(arrayList);
        this._voucherEntityList = ln0.s0.a(CollectionsKt.emptyList());
        this._confirmSelectedVoucher = ln0.s0.a(CollectionsKt.emptyList());
        this._selectedVoucher = ln0.s0.a(CollectionsKt.emptyList());
        this._requestCameraPermissionEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._initCameraEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(null), 3, (Object) null);
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass4(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoucherViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(androidx.lifecycle.u1.a.e);
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        po.b bVar = (Application) objA;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        po.a aVarS = bVar.s();
        Object applicationContext = bVar.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider");
        HKDLCommerceComponent hKDLCommerceComponent = ((HKDLCommerceComponentProvider) applicationContext).getHKDLCommerceComponent();
        Object applicationContext2 = bVar.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        Context applicationContext3 = bVar.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
        HKDLCommonResourceManager commonResourceManager = hKDLCommerceComponent.getCommonResourceManager();
        HKDLCommerceResourceManager commerceResourceManager = hKDLCommerceComponent.getCommerceResourceManager();
        MaintenanceUseCase maintenanceUseCase = ((HKDLCoreComponentProvider) applicationContext2).getHKDLCoreComponent().manager().getMaintenanceUseCase();
        AnalyticsTracker analyticsTracker = new AnalyticsTracker(aVarS.c());
        qm.n nVarA = aVarS.a();
        Intrinsics.checkNotNullExpressionValue(nVarA, "getCrashHelper(...)");
        return new VoucherViewModel(applicationContext3, commonResourceManager, commerceResourceManager, maintenanceUseCase, analyticsTracker, nVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanAllData() {
        clearUserInputVoucherCode();
        clearAllSelectedVoucherList();
        clearNotEligibilityItemList();
        this._emptyPage.setValue((Object) null);
    }

    private final void clearAllSelectedVoucherList() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02831(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearNotEligibilityItemList() {
        this._voucherInfoNotEligibleDisplayModelList.setValue((Object) null);
        this._voucherInfoNotEligibleVoucherTitle.setValue((Object) null);
        this._voucherInfoNotEligibleVoucherSubtitle.setValue((Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearUserInputVoucherCode() {
        ln0.d0<List<String>> d0Var = this._voucherCodeList;
        ArrayList arrayList = new ArrayList(5);
        for (int i = 0; i < 5; i++) {
            arrayList.add(C4Constants.LogDomain.DEFAULT);
        }
        d0Var.setValue(arrayList);
    }

    private final int firstIndexOfEmptyVoucherCode() {
        Iterator it = ((List) this._voucherCodeList.getValue()).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (StringsKt.isBlank((String) it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HyperionTextFieldValidationResult getInitManualTextFieldDisplayModelList$lambda$0$0(VoucherViewModel voucherViewModel, String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        return new HyperionTextFieldValidationResult(voucherViewModel.isValidVoucherCode(str), ViewKt.localize(voucherViewModel.applicationContext, "popup.label.voucher_invalid_format.text"), 0, 0, 12, null);
    }

    private final boolean isRepeatedQrCode(String str) {
        if (Intrinsics.areEqual(this._currentScanValue.getValue(), str)) {
            return true;
        }
        Iterable iterable = (Iterable) this._voucherCodeList.getValue();
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual((String) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isValidVoucherCode(String str) {
        return new Regex("^\\d{19}$").matches(str);
    }

    private final List<VoucherInfoCheckboxItemDisplayModel> mapToEligibilityDisplayModelList(List<EligibilityEntity> list, String str) {
        List<EligibilityEntity> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (EligibilityEntity eligibilityEntity : list2) {
            Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("{voucherCode}", str), TuplesKt.to("{eligibilityId}", eligibilityEntity.getEligibilityId())});
            arrayList.add(new VoucherInfoCheckboxItemDisplayModel(eligibilityEntity.getEligibilityId(), false, ViewKt.localize(this.applicationContext, "type_id." + eligibilityEntity.getEligibilityTypeId() + ".name.text"), ViewKt.localize(this.applicationContext, "page_detail.label.voucher_valid_till.text") + " " + StringXKt.yyyyMmDd(eligibilityEntity.getExpiryDate()), ViewXKt.applyValue(AutomationID.GENERAL_CON_USABLE_VOUCHER_VOUCHER_CODE_CON_ELIGIBILITY_ID, mapMapOf), ViewXKt.applyValue(AutomationID.GENERAL_CON_USABLE_VOUCHER_VOUCHER_CODE_CON_ELIGIBILITY_ID_CON_CHK, mapMapOf), ViewXKt.applyValue(AutomationID.GENERAL_CON_USABLE_VOUCHER_VOUCHER_CODE_CON_ELIGIBILITY_ID_CON_LBL_TITLE, mapMapOf), ViewXKt.applyValue(AutomationID.GENERAL_CON_USABLE_VOUCHER_VOUCHER_CODE_CON_ELIGIBILITY_ID_CON_LBL_DESCR, mapMapOf), 2, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<VoucherInfoItemDisplayModel> mapToVoucherDisplayModelList(List<VoucherEntity> list) {
        List<VoucherEntity> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (VoucherEntity voucherEntity : list2) {
            arrayList.add(new VoucherInfoItemDisplayModel(voucherEntity.getCode(), 0, ViewKt.localize(this.applicationContext, "page_detail.label.voucher_item.text"), StringXKt.shortenStringWithEllipsis(voucherEntity.getCode()), mapToEligibilityDisplayModelList(voucherEntity.getEligibilityList(), voucherEntity.getCode()), ViewXKt.applyValue(AutomationID.GENERAL_CON_USABLE_VOUCHER_VOUCHER_CODE_CON_LBL_TITLE, MapsKt.mapOf(TuplesKt.to("{voucherCode}", voucherEntity.getCode()))), 2, null));
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel$mapToVoucherDisplayModelList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((VoucherInfoItemDisplayModel) t).getId(), ((VoucherInfoItemDisplayModel) t2).getId());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x012c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x011f, code lost:
    
        if (r4.o(r2, r0) == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object retrieveVoucher(String str, Continuation<? super Unit> continuation) {
        C02921 c02921;
        if (continuation instanceof C02921) {
            c02921 = (C02921) continuation;
            int i = c02921.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02921.label = i - Integer.MIN_VALUE;
            } else {
                c02921 = new C02921(continuation);
            }
        } else {
            c02921 = new C02921(continuation);
        }
        Object objG = c02921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02921.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
            C02932 c02932 = new C02932(null);
            c02921.L$0 = str;
            c02921.label = 1;
            objG = kotlinx.coroutines.i.g(l0VarB, c02932, c02921);
            if (objG != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str = (String) c02921.L$0;
            ResultKt.throwOnFailure(objG);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        if (this._emptyPage.getValue() == EmptyStatus.SystemError) {
            AnalyticsPageHelper.trackSystemErrorPageEvent$default(AnalyticsPageHelper.INSTANCE, this.analyticsTracker, null, null, null, 14, null);
        }
        return Unit.INSTANCE;
        Object obj = ((Result) objG).unbox-impl();
        if (Result.isSuccess-impl(obj)) {
            this._loadingState.setValue(LoadingState.Completed.INSTANCE);
            AnalyticsPageHelper.INSTANCE.trackVoucherApplyPageEvent(this.analyticsTracker, str, this.commerceResourceManager.getUiConfigUseCase().getUiConfig());
        }
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            this._loadingState.setValue(LoadingState.Completed.INSTANCE);
            if (!(th instanceof CustomError)) {
                return Unit.INSTANCE;
            }
            CustomError customError = (CustomError) th;
            if (customError instanceof GenericError) {
                GenericError genericError = (GenericError) th;
                AkamaiUDSErrorResponse<?> errorResponse = genericError.getErrorResponse();
                if (errorResponse != null) {
                    Pair<String, String> errorTitleResAndDescriptionRes = HKDLCoreApiErrorHelper.INSTANCE.getErrorTitleResAndDescriptionRes(errorResponse, "voucher_select");
                    String str2 = (String) errorTitleResAndDescriptionRes.component1();
                    String str3 = (String) errorTitleResAndDescriptionRes.component2();
                    ln0.d0<EmptyStatus> d0Var = this._emptyPage;
                    EmptyStatus emptyStatus = EmptyStatus.SystemError;
                    emptyStatus.setTitle(str2);
                    emptyStatus.setContent(str3);
                    d0Var.setValue(emptyStatus);
                    this.crashHelper.recordHandledException(new Exception("generic full page " + genericError.getLocalizedMessage()));
                }
            } else if ((customError instanceof SessionExpiredError) || (customError instanceof A2SAccessTokenNotFoundError)) {
                kn0.g<CustomError> gVar = this._errorEvent;
                c02921.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c02921.L$1 = obj;
                c02921.L$2 = SpillingKt.nullOutSpilledVariable(th);
                c02921.I$0 = 0;
                c02921.label = 2;
            } else {
                this._emptyPage.setValue(EmptyStatus.SystemError);
                this.crashHelper.recordHandledException(new Exception("generic full page unexpected error"));
            }
            if (this._emptyPage.getValue() == EmptyStatus.SystemError) {
                AnalyticsPageHelper.trackSystemErrorPageEvent$default(AnalyticsPageHelper.INSTANCE, this.analyticsTracker, null, null, null, 14, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setToolbarTitleAndConfirmButtonText(VoucherInfoEntryPoint entryPoint) {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02941(entryPoint, this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int validVoucherSize() {
        Iterable iterable = (Iterable) this._voucherCodeList.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public final AnalyticsTracker getAnalyticsTracker() {
        return this.analyticsTracker;
    }

    public final StateFlow<String> getApplyVoucherText() {
        return this.applyVoucherText;
    }

    public final ln0.i<Pair<List<VoucherEntity>, String>> getBackToCheckoutPageEvent() {
        return ln0.k.W(this._backToCheckoutPageEvent);
    }

    public final StateFlow<String> getCameraExceedLimitText() {
        return this.cameraExceedLimitText;
    }

    public final StateFlow<String> getCameraPermissionDeniedButtonText() {
        return this.cameraPermissionDeniedButtonText;
    }

    public final StateFlow<String> getCameraPermissionDeniedLabelText() {
        return this.cameraPermissionDeniedLabelText;
    }

    public final HKDLCommonResourceManager getCommonResourceManager() {
        return this.commonResourceManager;
    }

    public final StateFlow<EmptyStatus> getEmptyPage() {
        return this.emptyPage;
    }

    public final ln0.i<CustomError> getErrorEvent() {
        return ln0.k.W(this._errorEvent);
    }

    public final StateFlow<String> getHelpLinkText() {
        return this.helpLinkText;
    }

    public final ln0.i<Unit> getInitCameraEvent() {
        return ln0.k.W(this._initCameraEvent);
    }

    public final List<HyperionTextFieldDisplayModel> getInitManualTextFieldDisplayModelList() {
        ArrayList arrayList = new ArrayList(5);
        int i = 0;
        while (i < 5) {
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("{noOfInput}", String.valueOf(i)));
            i++;
            String str = ViewKt.localize(this.applicationContext, "page_detail.label.voucher_code.text") + " " + i;
            List listListOf = CollectionsKt.listOf(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.x1
                public final Object invoke(Object obj) {
                    return VoucherViewModel.getInitManualTextFieldDisplayModelList$lambda$0$0(this.a, (String) obj);
                }
            });
            String strApplyValue = ViewXKt.applyValue(AutomationID.GENERAL_CON_INPUT_CON_MANUAL_NO_OF_INPUT, mapMapOf);
            String strApplyValue2 = ViewXKt.applyValue(AutomationID.GENERAL_CON_INPUT_CON_MANUAL_NO_OF_INPUT_CON_TXT_PLACEHOLDER, mapMapOf);
            String strApplyValue3 = ViewXKt.applyValue(AutomationID.GENERAL_CON_INPUT_CON_MANUAL_NO_OF_INPUT_CON_TXT_INPUT_TEXT, mapMapOf);
            AutomationID automationID = AutomationID.GENERAL_CON_INPUT_CON_MANUAL_NO_OF_INPUT_CON_ERROR_TYPE_LBL;
            Map mutableMap = MapsKt.toMutableMap(mapMapOf);
            mutableMap.put("{errorType}", "invalidFormat");
            arrayList.add(new HyperionTextFieldDisplayModel(null, str, false, 19, 2, null, listListOf, strApplyValue, null, strApplyValue2, strApplyValue3, ViewXKt.applyValue(automationID, mutableMap), 292, null));
        }
        return arrayList;
    }

    public final StateFlow<LoadingState> getLoadingState() {
        return this.loadingState;
    }

    public final StateFlow<String> getManualSubtitleText() {
        return this.manualSubtitleText;
    }

    public final StateFlow<String> getManualTitleText() {
        return this.manualTitleText;
    }

    public final ln0.i<Unit> getRequestCameraPermissionEvent() {
        return ln0.k.W(this._requestCameraPermissionEvent);
    }

    public final ln0.i<Unit> getRouteToApplyVoucherEvent() {
        return ln0.k.W(this._routeToApplyVoucherEvent);
    }

    public final ln0.i<Unit> getRouteToSettingEvent() {
        return ln0.k.W(this._routeToSettingEvent);
    }

    public final StateFlow<String> getScanHintsText() {
        return this.scanHintsText;
    }

    public final StateFlow<Pair<Boolean, String>> getScanPrompt() {
        return this.scanPrompt;
    }

    public final StateFlow<String> getSelectedVoucherText() {
        return this.selectedVoucherText;
    }

    public final ln0.i<List<String>> getUpdateManualFieldEvent() {
        return ln0.k.W(this._updateManualFieldEvent);
    }

    public final StateFlow<String> getVoucherInfoConfirmButtonText() {
        return this.voucherInfoConfirmButtonText;
    }

    public final StateFlow<List<VoucherInfoItemDisplayModel>> getVoucherInfoDisplayModelList() {
        return this.voucherInfoDisplayModelList;
    }

    public final StateFlow<String> getVoucherInfoLabel() {
        return this.voucherInfoLabel;
    }

    public final StateFlow<List<Pair<String, String>>> getVoucherInfoNotEligibleDisplayModelList() {
        return this.voucherInfoNotEligibleDisplayModelList;
    }

    public final StateFlow<String> getVoucherInfoNotEligibleVoucherSubtitle() {
        return this.voucherInfoNotEligibleVoucherSubtitle;
    }

    public final StateFlow<String> getVoucherInfoNotEligibleVoucherTitle() {
        return this.voucherInfoNotEligibleVoucherTitle;
    }

    public final StateFlow<String> getVoucherInfoToolbarText() {
        return this.voucherInfoToolbarText;
    }

    public final void initVoucherInfo(VoucherInfoPrerequisite voucherInfoPrerequisite) {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02841(voucherInfoPrerequisite, this, null), 3, (Object) null);
    }

    public final StateFlow<Boolean> isShowScanArea() {
        return this.isShowScanArea;
    }

    public final void onCameraPermissionChanged(boolean isGranted) {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02851(isGranted, null), 3, (Object) null);
    }

    public final void onChangeTab(Integer position) {
        this._currentTabPosition.setValue(position);
    }

    public final void onClickApplyVoucher(String listingId) {
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02861(listingId, null), 3, (Object) null);
    }

    public final void onClickBack() {
        cleanAllData();
    }

    public final void onClickConfirm() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02871(null), 3, (Object) null);
    }

    public final void onClickEligibilityItem(String id) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02881(id, null), 3, (Object) null);
    }

    public final void onClickPermissionButton() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02891(null), 3, (Object) null);
    }

    public final void onManualInputCode(boolean isValid, int index, String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02901(isValid, CollectionsKt.toMutableList((Collection) this._voucherCodeList.getValue()), index, code, null), 3, (Object) null);
    }

    public final void onPromptShown() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02911(null), 3, (Object) null);
    }

    public final void onScanQrCode(String qrCode) {
        String strLocalize;
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        boolean zIsRepeatedQrCode = isRepeatedQrCode(qrCode);
        boolean z = false;
        boolean z2 = isValidVoucherCode(qrCode) && !zIsRepeatedQrCode;
        if (!isValidVoucherCode(qrCode) && !isRepeatedQrCode(qrCode)) {
            z = true;
        }
        if (z2) {
            strLocalize = ViewKt.localize(this.applicationContext, "page_detail.label.voucher_added.text");
        } else {
            strLocalize = z ? ViewKt.localize(this.applicationContext, "page_detail.label.invalid_voucher.text") : null;
        }
        if (z2) {
            ln0.d0<List<String>> d0Var = this._voucherCodeList;
            List mutableList = CollectionsKt.toMutableList((Collection) d0Var.getValue());
            int iFirstIndexOfEmptyVoucherCode = firstIndexOfEmptyVoucherCode();
            if (iFirstIndexOfEmptyVoucherCode >= 0 && iFirstIndexOfEmptyVoucherCode < mutableList.size()) {
                mutableList.set(iFirstIndexOfEmptyVoucherCode, qrCode);
            }
            d0Var.setValue(mutableList);
        }
        if (strLocalize != null) {
            this._scanPrompt.setValue(new Pair(Boolean.valueOf(z2), strLocalize));
        }
        ln0.d0<String> d0Var2 = this._currentScanValue;
        if (z2 || zIsRepeatedQrCode) {
            qrCode = null;
        }
        d0Var2.setValue(qrCode);
    }

    public final void trackPageEvent(String listingId, boolean isManualPage) {
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        AnalyticsPageHelper.INSTANCE.trackVoucherPageEvent(this.analyticsTracker, listingId, this.commerceResourceManager.getUiConfigUseCase().getUiConfig(), isManualPage);
    }

    public final void updateManualField() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02951(null), 3, (Object) null);
    }
}
