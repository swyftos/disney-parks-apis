package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import android.graphics.Bitmap;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsExtKt;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.WasabiPickupQrEncoder;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.WasabiQRDensity;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.AdaptiveBackoffExecutor;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.PickupMaterialBackoffPolicies;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.PickupMaterialBackoffPolicy;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.FoodPodPickupMaterialResult;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.FoodPodPickupQrData;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.c0;
import zm0.d0;
import zm0.h0;
import zm0.j0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 Ð\u00012\u00020\u0001:\u0006Ñ\u0001Ò\u0001Ð\u0001BC\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010!\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b!\u0010\"J \u0010$\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b$\u0010%J \u0010(\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b(\u0010)J \u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*2\u0006\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b,\u0010-J \u0010.\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*2\u0006\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b.\u0010-J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b/\u00100J \u00103\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0082@¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u0002072\u0006\u00102\u001a\u0002012\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J(\u0010>\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*2\u0006\u0010;\u001a\u0002072\u0006\u0010=\u001a\u00020<H\u0082@¢\u0006\u0004\b>\u0010?J\u0011\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bA\u0010BJ \u0010C\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*2\u0006\u0010;\u001a\u000207H\u0082@¢\u0006\u0004\bC\u0010DJ(\u0010G\u001a\u00020F2\u0006\u0010+\u001a\u00020*2\u0006\u0010;\u001a\u0002072\u0006\u0010E\u001a\u00020@H\u0082@¢\u0006\u0004\bG\u0010HJ \u0010K\u001a\u00020F2\u0006\u0010I\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020JH\u0082@¢\u0006\u0004\bK\u0010LJ \u0010M\u001a\u00020F2\u0006\u0010I\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020#H\u0082@¢\u0006\u0004\bM\u0010NJ\u0018\u0010O\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\u0014H\u0082@¢\u0006\u0004\bQ\u0010RJ\u0018\u0010S\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0004\bS\u0010PJ\u0017\u0010T\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\bT\u00100J\u000f\u0010U\u001a\u00020\u0014H\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u001fH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\u00142\u0006\u0010Y\u001a\u000207H\u0002¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u001f2\u0006\u0010Y\u001a\u000207H\u0002¢\u0006\u0004\b\\\u0010]J\u0010\u0010^\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b^\u0010RJ\u001f\u0010_\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b_\u0010`J\u0018\u0010b\u001a\u00020\u00142\u0006\u0010a\u001a\u000207H\u0082@¢\u0006\u0004\bb\u0010cJ \u0010d\u001a\u0002072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0082@¢\u0006\u0004\bd\u0010\u001dJ'\u0010k\u001a\u00020\u00142\u0006\u0010f\u001a\u00020e2\u0006\u0010h\u001a\u00020g2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bk\u0010lJ/\u0010o\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010n\u001a\u00020m2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\u0014H\u0002¢\u0006\u0004\bq\u0010VJ#\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180r2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\bs\u0010tJ\u0013\u0010v\u001a\u00020u*\u00020uH\u0002¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020<2\u0006\u0010x\u001a\u00020\u0018H\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b{\u00106J\u0017\u0010}\u001a\u00020\u00182\u0006\u0010|\u001a\u00020uH\u0002¢\u0006\u0004\b}\u0010~J\u001b\u0010\u0081\u0001\u001a\u00020\u00142\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u000f\u0010\u0083\u0001\u001a\u00020\u0014¢\u0006\u0005\b\u0083\u0001\u0010VJ\u000f\u0010\u0084\u0001\u001a\u00020\u001f¢\u0006\u0005\b\u0084\u0001\u0010XJ\u000f\u0010\u0085\u0001\u001a\u00020\u0014¢\u0006\u0005\b\u0085\u0001\u0010VJ\u0017\u0010\u0086\u0001\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0005\b\u0086\u0001\u0010\u0016J\u0017\u0010\u0087\u0001\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0005\b\u0087\u0001\u0010\u0016J!\u0010\u0089\u0001\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0007\u0010\u0088\u0001\u001a\u00020&¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J;\u0010\u008e\u0001\u001a\u00020\u00142\u0007\u0010\u008b\u0001\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010Y\u001a\u0002072\u0007\u0010\u008c\u0001\u001a\u00020\u001f2\u0007\u0010\u008d\u0001\u001a\u00020\u001f¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u000f\u0010\u0090\u0001\u001a\u00020\u0014¢\u0006\u0005\b\u0090\u0001\u0010VJ\u0017\u0010\u0091\u0001\u001a\u00020\u00142\u0006\u0010Y\u001a\u000207¢\u0006\u0005\b\u0091\u0001\u0010[J\u000f\u0010\u0092\u0001\u001a\u00020\u0014¢\u0006\u0005\b\u0092\u0001\u0010VJ\u000f\u0010\u0093\u0001\u001a\u00020\u0014¢\u0006\u0005\b\u0093\u0001\u0010VJ\u000f\u0010\u0094\u0001\u001a\u00020\u001f¢\u0006\u0005\b\u0094\u0001\u0010XJ\u000f\u0010\u0095\u0001\u001a\u00020\u001f¢\u0006\u0005\b\u0095\u0001\u0010XJ\u000f\u0010\u0096\u0001\u001a\u00020\u0014¢\u0006\u0005\b\u0096\u0001\u0010VJ\u001b\u0010\u0098\u0001\u001a\u00020\u00142\t\b\u0002\u0010\u0097\u0001\u001a\u00020\u001f¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\u0014¢\u0006\u0005\b\u009a\u0001\u0010VJ\u0018\u0010\u009c\u0001\u001a\u00020\u00142\u0007\u0010\u009b\u0001\u001a\u000207¢\u0006\u0005\b\u009c\u0001\u0010[J#\u0010 \u0001\u001a\u00020\u00142\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\u0007\u0010\u009f\u0001\u001a\u00020<¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0011\u0010¢\u0001\u001a\u00020\u0014H\u0014¢\u0006\u0005\b¢\u0001\u0010VR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010£\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010¤\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010¥\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010¦\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010§\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010¨\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010©\u0001R\u001e\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020u0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R#\u0010®\u0001\u001a\t\u0012\u0004\u0012\u00020u0\u00ad\u00018\u0006¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001f\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R$\u0010·\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010¶\u00018\u0006¢\u0006\u0010\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R\u001c\u0010¼\u0001\u001a\u0005\u0018\u00010»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001c\u0010¾\u0001\u001a\u0005\u0018\u00010»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010½\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010½\u0001R\u001c\u0010À\u0001\u001a\u0005\u0018\u00010»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010½\u0001R\u0018\u0010Â\u0001\u001a\u00030Á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0019\u0010Ä\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010Æ\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u0019\u0010È\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Ç\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0019\u0010Ë\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u0019\u0010Í\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u0019\u0010Ï\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Å\u0001¨\u0006Ó\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel;", "Landroidx/lifecycle/r1;", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/WasabiPickupQrEncoder;", "qrEncoder", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/FetchFoodPodPickupQrUseCase;", "fetchFoodPodPickupQrUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodRecordEventUseCase;", "wasabiFoodPodRecordEventUseCase", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/AdaptiveBackoffExecutor;", "adaptiveBackoffExecutor", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase;", "wasabiFoodPodAnalyticsUseCase", "<init>", "(Lyp/b;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/WasabiPickupQrEncoder;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/FetchFoodPodPickupQrUseCase;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodRecordEventUseCase;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/AdaptiveBackoffExecutor;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase;)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupArgs;", "args", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "applyArgs", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupArgs;)V", "initializeRecorder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_ID, "locationId", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult;", "issuePickupMaterialInternal", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", WasabiAnalyticsHelper.KEY_RESULT, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isRefresh", "handleMaterialResult", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult$TransportFailure;", "handleTransportFailure", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult$TransportFailure;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupQrData;", "data", "handleMaterialSuccess", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupQrData;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;", "error", "handleMaterialFailure", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleFullPageMaterialDeny", "startStatusErrorRetryLoop", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/PickupMaterialBackoffPolicy;", "policy", "runStatusErrorRetryLoop", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/PickupMaterialBackoffPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasReachedStatusErrorRetryLimit", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;)Z", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "attempt", "incrementExponentialAttemptIfNeeded", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/PickupMaterialBackoffPolicy;I)I", "retryNumber", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "delaySeconds", "awaitRetryDelayAndValidateState", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;IDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$RetryOrderContext;", "resolveRetryOrderContext", "()Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$RetryOrderContext;", "validateGeofenceForRetry", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retryContext", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$RetryLoopAction;", "performStatusErrorRetryAttempt", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;ILcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$RetryOrderContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expectedError", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult$Failure;", "handleStatusErrorRetryFailure", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult$Failure;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleStatusErrorRetryTransportFailure", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult$TransportFailure;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onStatusErrorRetryDeny", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showAutomaticRetryLoading", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreInlineErrorAfterRetryAttempt", "trackStatusErrorRetryDeny", "stopStatusErrorRetryLoop", "()V", "hasActivePickupWork", "()Z", WasabiAnalyticsHelper.KEY_ORDER_STATE, "stopPickupOperationsForTerminalOrderState", "(I)V", "isActiveFoodPodPickupOrderState", "(I)Z", "emitStandardOrderError", "applySuccessfulMaterial", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupQrData;Z)V", "seconds", "countdownSeconds", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchOnceAndGetDelaySeconds", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;", "podReadinessResult", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;", "errorScreenType", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvTrigger;", WasabiAnalyticsHelper.KEY_TRIGGER, "trackReadinessError", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvTrigger;)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;", "barcodeRefreshResult", "trackRefreshError", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;)V", "encodeIfReady", "Lkotlin/Pair;", "resolvePickupMaterialErrorCopy", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;)Lkotlin/Pair;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsUiState;", "withButtonFlags", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsUiState;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsUiState;", "content", "resolveBarcodeWidthRatio", "(Ljava/lang/String;)D", "errorIsCancellable", "state", "snapshotUiState", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsUiState;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGate;", "gate", "setGeofenceGate", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGate;)V", "markReturnGeofenceRequiredOnNextAppear", "consumeReturnGeofenceRequired", "clearReturnGeofenceRequired", "initLoadingPanel", "init", "initialData", "initWithInitialQrData", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupArgs;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupQrData;)V", "orderVnId", "arrivalWindowActive", "orderCancellable", "updateOrderContext", "(Ljava/lang/String;Ljava/lang/String;IZZ)V", "resetToPreQrIdle", "onAppear", "onDisappear", "onCancelTapped", "isMaterialFailureActive", "isStandardOrderErrorActive", "loadBarcode", "skipInitialFetch", "startQrRefreshLoop", "(Z)V", "stopQrRefreshLoop", "sizePx", "onQrViewportSizePx", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "screenWidthDp", "milPerPoint", "onScreenMetrics", "(FD)V", "onCleared", "Lyp/b;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/WasabiPickupQrEncoder;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/FetchFoodPodPickupQrUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodRecordEventUseCase;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/AdaptiveBackoffExecutor;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase;", "Lzm0/d0;", "_uiState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lzm0/c0;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsEvent;", "_events", "Lzm0/c0;", "Lzm0/h0;", "events", "Lzm0/h0;", "getEvents", "()Lzm0/h0;", "Lkotlinx/coroutines/f2;", "encodeJob", "Lkotlinx/coroutines/f2;", "refreshJob", "loadBarcodeJob", "statusErrorRetryJob", "Lgn0/a;", "fetchMutex", "Lgn0/a;", "lastViewportPx", "I", "lastScreenWidthDp", "D", "lastMilPerPoint", "facilityName", "Ljava/lang/String;", "geofenceGate", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodGeofenceGate;", "returnGeofenceRequiredOnNextAppear", "Z", "statusErrorRetryCount", "Companion", "RetryOrderContext", "RetryLoopAction", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVendedOrderDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VendedOrderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 5 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,1077:1\n230#2,5:1078\n230#2,5:1083\n230#2,5:1088\n230#2,3:1093\n233#2,2:1097\n230#2,5:1099\n230#2,5:1104\n230#2,5:1109\n230#2,5:1114\n230#2,5:1119\n230#2,5:1137\n230#2,5:1142\n230#2,5:1147\n230#2,5:1152\n230#2,5:1157\n230#2,5:1162\n1#3:1096\n375#4:1124\n375#4:1125\n116#5,11:1126\n*S KotlinDebug\n*F\n+ 1 VendedOrderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel\n*L\n98#1:1078,5\n120#1:1083,5\n142#1:1088,5\n171#1:1093,3\n171#1:1097,2\n193#1:1099,5\n242#1:1104,5\n403#1:1109,5\n410#1:1114,5\n563#1:1119,5\n745#1:1137,5\n773#1:1142,5\n837#1:1147,5\n860#1:1152,5\n879#1:1157,5\n898#1:1162,5\n595#1:1124\n646#1:1125\n687#1:1126,11\n*E\n"})
public final class VendedOrderDetailsViewModel extends r1 {

    @NotNull
    private static final String LOAD_BARCODE_SKIP = "loadBarcode.skip";
    private static final long MILLIS_PER_SECOND = 1000;

    @NotNull
    private static final String ON_APPEAR_SKIP = "onAppear.skip";

    @NotNull
    private final c0<VendedOrderDetailsEvent> _events;

    @NotNull
    private final d0<VendedOrderDetailsUiState> _uiState;

    @NotNull
    private final AdaptiveBackoffExecutor adaptiveBackoffExecutor;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final yp.b dispatcherProvider;

    @Nullable
    private f2 encodeJob;

    @NotNull
    private final h0<VendedOrderDetailsEvent> events;

    @Nullable
    private String facilityName;

    @NotNull
    private final FetchFoodPodPickupQrUseCase fetchFoodPodPickupQrUseCase;

    @NotNull
    private final gn0.a fetchMutex;

    @NotNull
    private WasabiFoodPodGeofenceGate geofenceGate;
    private double lastMilPerPoint;
    private double lastScreenWidthDp;
    private int lastViewportPx;

    @Nullable
    private f2 loadBarcodeJob;

    @NotNull
    private final WasabiPickupQrEncoder qrEncoder;

    @Nullable
    private f2 refreshJob;
    private boolean returnGeofenceRequiredOnNextAppear;
    private int statusErrorRetryCount;

    @Nullable
    private f2 statusErrorRetryJob;

    @NotNull
    private final StateFlow<VendedOrderDetailsUiState> uiState;

    @NotNull
    private final WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase;

    @NotNull
    private final WasabiFoodPodRecordEventUseCase wasabiFoodPodRecordEventUseCase;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "MILLIS_PER_SECOND", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "ON_APPEAR_SKIP", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "LOAD_BARCODE_SKIP", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$RetryLoopAction;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "CONTINUE", "STOP", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum RetryLoopAction {
        CONTINUE,
        STOP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<RetryLoopAction> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$RetryOrderContext;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_ID, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "locationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getLocationId", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class RetryOrderContext {

        @NotNull
        private final String locationId;

        @NotNull
        private final String orderId;

        public RetryOrderContext(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, WasabiAnalyticsHelper.KEY_ORDER_ID);
            Intrinsics.checkNotNullParameter(str2, "locationId");
            this.orderId = str;
            this.locationId = str2;
        }

        public static /* synthetic */ RetryOrderContext copy$default(RetryOrderContext retryOrderContext, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = retryOrderContext.orderId;
            }
            if ((i & 2) != 0) {
                str2 = retryOrderContext.locationId;
            }
            return retryOrderContext.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLocationId() {
            return this.locationId;
        }

        @NotNull
        public final RetryOrderContext copy(@NotNull String orderId, @NotNull String locationId) {
            Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
            Intrinsics.checkNotNullParameter(locationId, "locationId");
            return new RetryOrderContext(orderId, locationId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RetryOrderContext)) {
                return false;
            }
            RetryOrderContext retryOrderContext = (RetryOrderContext) other;
            return Intrinsics.areEqual(this.orderId, retryOrderContext.orderId) && Intrinsics.areEqual(this.locationId, retryOrderContext.locationId);
        }

        @NotNull
        public final String getLocationId() {
            return this.locationId;
        }

        @NotNull
        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            return (this.orderId.hashCode() * 31) + this.locationId.hashCode();
        }

        @NotNull
        public String toString() {
            return "RetryOrderContext(orderId=" + this.orderId + ", locationId=" + this.locationId + ")";
        }
    }

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PickupMaterialError.values().length];
            try {
                iArr[PickupMaterialError.INVENTORY_INSUFFICIENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PickupMaterialError.POD_MAINTENANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PickupMaterialError.POD_UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PickupMaterialError.UPSTREAM_UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PickupMaterialError.DEPENDENCY_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PickupMaterialError.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$awaitRetryDelayAndValidateState$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel", f = "VendedOrderDetailsViewModel.kt", i = {0, 0, 0}, l = {645}, m = "awaitRetryDelayAndValidateState", n = {"error", "retryNumber", "delaySeconds"}, s = {"L$0", "I$0", "D$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendedOrderDetailsViewModel.this.awaitRetryDelayAndValidateState(null, 0, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$encodeIfReady$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$encodeIfReady$1", f = "VendedOrderDetailsViewModel.kt", i = {0}, l = {995}, m = "invokeSuspend", n = {"bitmap"}, s = {"L$0"}, v = 1)
    static final class C00721 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $payload;
        final /* synthetic */ int $sizePx;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$encodeIfReady$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$encodeIfReady$1$1", f = "VendedOrderDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nVendedOrderDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VendedOrderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$encodeIfReady$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,1077:1\n230#2,5:1078\n*S KotlinDebug\n*F\n+ 1 VendedOrderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$encodeIfReady$1$1\n*L\n996#1:1078,5\n*E\n"})
        static final class C00011 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Bitmap $bitmap;
            int label;
            final /* synthetic */ VendedOrderDetailsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00011(VendedOrderDetailsViewModel vendedOrderDetailsViewModel, Bitmap bitmap, Continuation<? super C00011> continuation) {
                super(2, continuation);
                this.this$0 = vendedOrderDetailsViewModel;
                this.$bitmap = bitmap;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00011(this.this$0, this.$bitmap, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object value;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                d0 d0Var = this.this$0._uiState;
                Bitmap bitmap = this.$bitmap;
                do {
                    value = d0Var.getValue();
                } while (!d0Var.b(value, VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, null, null, null, null, null, bitmap, false, false, 0, 0.0d, null, false, null, null, null, false, false, false, 0, false, false, 4194239, null)));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00721(String str, int i, Continuation<? super C00721> continuation) {
            super(2, continuation);
            this.$payload = str;
            this.$sizePx = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VendedOrderDetailsViewModel.this.new C00721(this.$payload, this.$sizePx, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmapEncode = VendedOrderDetailsViewModel.this.qrEncoder.encode(this.$payload, this.$sizePx);
                l0 l0VarMain = VendedOrderDetailsViewModel.this.dispatcherProvider.main();
                C00011 c00011 = new C00011(VendedOrderDetailsViewModel.this, bitmapEncode, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(bitmapEncode);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0VarMain, c00011, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$fetchOnceAndGetDelaySeconds$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel", f = "VendedOrderDetailsViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR}, l = {910, 913, 925, 937}, m = "fetchOnceAndGetDelaySeconds", n = {WasabiAnalyticsHelper.KEY_ORDER_ID, "locationId", "hadVisibleQr", WasabiAnalyticsHelper.KEY_ORDER_ID, "locationId", WasabiAnalyticsHelper.KEY_RESULT, "hadVisibleQr", WasabiAnalyticsHelper.KEY_ORDER_ID, "locationId", WasabiAnalyticsHelper.KEY_RESULT, "hadVisibleQr", WasabiAnalyticsHelper.KEY_ORDER_ID, "locationId", WasabiAnalyticsHelper.KEY_RESULT, "hadVisibleQr"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class C00731 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00731(Continuation<? super C00731> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendedOrderDetailsViewModel.this.fetchOnceAndGetDelaySeconds(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$handleFullPageMaterialDeny$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel", f = "VendedOrderDetailsViewModel.kt", i = {0, 0, 0, 0}, l = {569}, m = "handleFullPageMaterialDeny", n = {"error", "copy", "updatedState", "isRefresh"}, s = {"L$0", "L$1", "L$2", "Z$0"}, v = 1)
    static final class C00741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00741(Continuation<? super C00741> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendedOrderDetailsViewModel.this.handleFullPageMaterialDeny(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$handleStatusErrorRetryFailure$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel", f = "VendedOrderDetailsViewModel.kt", i = {0, 0, 1, 1}, l = {715, 718}, m = "handleStatusErrorRetryFailure", n = {"expectedError", WasabiAnalyticsHelper.KEY_RESULT, "expectedError", WasabiAnalyticsHelper.KEY_RESULT}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class C00751 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00751(Continuation<? super C00751> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendedOrderDetailsViewModel.this.handleStatusErrorRetryFailure(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$handleStatusErrorRetryTransportFailure$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel", f = "VendedOrderDetailsViewModel.kt", i = {0, 0, 1, 1}, l = {731, 734}, m = "handleStatusErrorRetryTransportFailure", n = {"expectedError", WasabiAnalyticsHelper.KEY_RESULT, "expectedError", WasabiAnalyticsHelper.KEY_RESULT}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class C00761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00761(Continuation<? super C00761> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendedOrderDetailsViewModel.this.handleStatusErrorRetryTransportFailure(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$issuePickupMaterialInternal$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$issuePickupMaterialInternal$2", f = "VendedOrderDetailsViewModel.kt", i = {}, l = {444}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super FoodPodPickupMaterialResult>, Object> {
        final /* synthetic */ String $locationId;
        final /* synthetic */ String $orderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$orderId = str;
            this.$locationId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VendedOrderDetailsViewModel.this.new AnonymousClass2(this.$orderId, this.$locationId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FetchFoodPodPickupQrUseCase fetchFoodPodPickupQrUseCase = VendedOrderDetailsViewModel.this.fetchFoodPodPickupQrUseCase;
            String str = this.$orderId;
            String str2 = this.$locationId;
            this.label = 1;
            Object objIssuePickupMaterial = fetchFoodPodPickupQrUseCase.issuePickupMaterial(str, str2, this);
            return objIssuePickupMaterial == coroutine_suspended ? coroutine_suspended : objIssuePickupMaterial;
        }

        public final Object invoke(p0 p0Var, Continuation<? super FoodPodPickupMaterialResult> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$loadBarcode$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$loadBarcode$1", f = "VendedOrderDetailsViewModel.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00771 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00771(Continuation<? super C00771> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VendedOrderDetailsViewModel.this.new C00771(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VendedOrderDetailsViewModel vendedOrderDetailsViewModel = VendedOrderDetailsViewModel.this;
                this.label = 1;
                if (vendedOrderDetailsViewModel.emitStandardOrderError(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$loadBarcode$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$loadBarcode$2", f = "VendedOrderDetailsViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2}, l = {1088, 350, 356}, m = "invokeSuspend", n = {"panelStyle", "$this$withLock_u24default$iv", "$i$f$withLock", "panelStyle", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-VendedOrderDetailsViewModel$loadBarcode$2$result$1", "panelStyle", WasabiAnalyticsHelper.KEY_RESULT}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nVendedOrderDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VendedOrderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$loadBarcode$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,1077:1\n230#2,5:1078\n116#3,11:1083\n*S KotlinDebug\n*F\n+ 1 VendedOrderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$loadBarcode$2\n*L\n337#1:1078,5\n349#1:1083,11\n*E\n"})
    static final class C00782 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $locationId;
        final /* synthetic */ String $orderId;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00782(String str, String str2, Continuation<? super C00782> continuation) {
            super(2, continuation);
            this.$orderId = str;
            this.$locationId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VendedOrderDetailsViewModel.this.new C00782(this.$orderId, this.$locationId, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0154, code lost:
        
            if (r2.handleMaterialResult(r3, false, r36) == r1) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v12, types: [gn0.a] */
        /* JADX WARN: Type inference failed for: r2v18 */
        /* JADX WARN: Type inference failed for: r2v19 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FoodPodInlinePanelStyle foodPodInlinePanelStyle;
            Object value;
            VendedOrderDetailsViewModel vendedOrderDetailsViewModel;
            String str;
            String str2;
            int i;
            gn0.a aVar;
            Object objExecute;
            FoodPodInlinePanelStyle foodPodInlinePanelStyle2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            gn0.a aVar2 = this.label;
            try {
                if (aVar2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    FoodPodInlinePanelStyle panelStyle = ((VendedOrderDetailsUiState) VendedOrderDetailsViewModel.this._uiState.getValue()).getPanelStyle();
                    FoodPodInlinePanelStyle foodPodInlinePanelStyle3 = FoodPodInlinePanelStyle.DARK_QR;
                    if (panelStyle != foodPodInlinePanelStyle3) {
                        foodPodInlinePanelStyle3 = FoodPodInlinePanelStyle.PURPLE_LOADING;
                    }
                    foodPodInlinePanelStyle = foodPodInlinePanelStyle3;
                    d0 d0Var = VendedOrderDetailsViewModel.this._uiState;
                    VendedOrderDetailsViewModel vendedOrderDetailsViewModel2 = VendedOrderDetailsViewModel.this;
                    do {
                        value = d0Var.getValue();
                    } while (!d0Var.b(value, vendedOrderDetailsViewModel2.withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, null, null, null, GetPickupMaterialState.Loading.INSTANCE, null, null, true, false, 0, 0.0d, foodPodInlinePanelStyle, false, null, null, null, false, false, false, 0, false, false, 4167183, null))));
                    gn0.a aVar3 = VendedOrderDetailsViewModel.this.fetchMutex;
                    vendedOrderDetailsViewModel = VendedOrderDetailsViewModel.this;
                    str = this.$orderId;
                    String str3 = this.$locationId;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(foodPodInlinePanelStyle);
                    this.L$1 = aVar3;
                    this.L$2 = vendedOrderDetailsViewModel;
                    this.L$3 = str;
                    this.L$4 = str3;
                    this.I$0 = 0;
                    this.label = 1;
                    if (aVar3.q((Object) null, this) != coroutine_suspended) {
                        str2 = str3;
                        i = 0;
                        aVar = aVar3;
                    }
                    return coroutine_suspended;
                }
                if (aVar2 == 1) {
                    int i2 = this.I$0;
                    str2 = (String) this.L$4;
                    str = (String) this.L$3;
                    vendedOrderDetailsViewModel = (VendedOrderDetailsViewModel) this.L$2;
                    gn0.a aVar4 = (gn0.a) this.L$1;
                    FoodPodInlinePanelStyle foodPodInlinePanelStyle4 = (FoodPodInlinePanelStyle) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i = i2;
                    aVar = aVar4;
                    foodPodInlinePanelStyle = foodPodInlinePanelStyle4;
                } else if (aVar2 == 2) {
                    gn0.a aVar5 = (gn0.a) this.L$1;
                    foodPodInlinePanelStyle2 = (FoodPodInlinePanelStyle) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objExecute = obj;
                    aVar2 = aVar5;
                    FoodPodPickupMaterialResult foodPodPickupMaterialResult = (FoodPodPickupMaterialResult) objExecute;
                    aVar2.u((Object) null);
                    VendedOrderDetailsViewModel vendedOrderDetailsViewModel3 = VendedOrderDetailsViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(foodPodInlinePanelStyle2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                    this.label = 3;
                } else {
                    if (aVar2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                AdaptiveBackoffExecutor adaptiveBackoffExecutor = vendedOrderDetailsViewModel.adaptiveBackoffExecutor;
                VendedOrderDetailsViewModel$loadBarcode$2$result$1$1 vendedOrderDetailsViewModel$loadBarcode$2$result$1$1 = new VendedOrderDetailsViewModel$loadBarcode$2$result$1$1(PickupMaterialBackoffPolicies.INSTANCE);
                VendedOrderDetailsViewModel$loadBarcode$2$result$1$2 vendedOrderDetailsViewModel$loadBarcode$2$result$1$2 = new VendedOrderDetailsViewModel$loadBarcode$2$result$1$2(vendedOrderDetailsViewModel, str, str2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(foodPodInlinePanelStyle);
                this.L$1 = aVar;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 2;
                objExecute = adaptiveBackoffExecutor.execute(vendedOrderDetailsViewModel$loadBarcode$2$result$1$1, vendedOrderDetailsViewModel$loadBarcode$2$result$1$2, this);
                if (objExecute != coroutine_suspended) {
                    foodPodInlinePanelStyle2 = foodPodInlinePanelStyle;
                    aVar2 = aVar;
                    FoodPodPickupMaterialResult foodPodPickupMaterialResult2 = (FoodPodPickupMaterialResult) objExecute;
                    aVar2.u((Object) null);
                    VendedOrderDetailsViewModel vendedOrderDetailsViewModel4 = VendedOrderDetailsViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(foodPodInlinePanelStyle2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult2);
                    this.label = 3;
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                aVar2.u((Object) null);
                throw th;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$onCancelTapped$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$onCancelTapped$1", f = "VendedOrderDetailsViewModel.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00791 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00791(Continuation<? super C00791> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VendedOrderDetailsViewModel.this.new C00791(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = VendedOrderDetailsViewModel.this._events;
                VendedOrderDetailsEvent.CancelTapped cancelTapped = VendedOrderDetailsEvent.CancelTapped.INSTANCE;
                this.label = 1;
                if (c0Var.emit(cancelTapped, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$performStatusErrorRetryAttempt$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel", f = "VendedOrderDetailsViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR, 4, 4, 4, 4, OppVnInitErrorType.VN_FM_MODULE_ERROR, OppVnInitErrorType.VN_FM_MODULE_ERROR, OppVnInitErrorType.VN_FM_MODULE_ERROR, OppVnInitErrorType.VN_FM_MODULE_ERROR}, l = {686, 1083, 688, 693, 698, 701}, m = "performStatusErrorRetryAttempt", n = {"error", "retryContext", "retryNumber", "error", "retryContext", "$this$withLock_u24default$iv", "retryNumber", "$i$f$withLock", "error", "retryContext", "$this$withLock_u24default$iv", "retryNumber", "$i$f$withLock", "$i$a$-withLock$default-VendedOrderDetailsViewModel$performStatusErrorRetryAttempt$result$1", "error", "retryContext", WasabiAnalyticsHelper.KEY_RESULT, "retryNumber", "error", "retryContext", WasabiAnalyticsHelper.KEY_RESULT, "retryNumber", "error", "retryContext", WasabiAnalyticsHelper.KEY_RESULT, "retryNumber"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class C00801 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00801(Continuation<? super C00801> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendedOrderDetailsViewModel.this.performStatusErrorRetryAttempt(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$runStatusErrorRetryLoop$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel", f = "VendedOrderDetailsViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {602, 606, 610}, m = "runStatusErrorRetryLoop", n = {"error", "policy", "exponentialAttempt", "delaySeconds", "retryNumber", "error", "policy", "retryContext", "exponentialAttempt", "delaySeconds", "retryNumber", "error", "policy", "retryContext", "exponentialAttempt", "delaySeconds", "retryNumber"}, s = {"L$0", "L$1", "I$0", "D$0", "I$1", "L$0", "L$1", "L$2", "I$0", "D$0", "I$1", "L$0", "L$1", "L$2", "I$0", "D$0", "I$1"}, v = 1)
    static final class C00811 extends ContinuationImpl {
        double D$0;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00811(Continuation<? super C00811> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendedOrderDetailsViewModel.this.runStatusErrorRetryLoop(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$startQrRefreshLoop$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$startQrRefreshLoop$1", f = "VendedOrderDetailsViewModel.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR}, l = {371, 1083, 376, 381}, m = "invokeSuspend", n = {"$this$launch", "initialDelay", "$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-VendedOrderDetailsViewModel$startQrRefreshLoop$1$delayAfter$1", "$this$launch", "delayAfter"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nVendedOrderDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VendedOrderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$startQrRefreshLoop$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,1077:1\n116#2,11:1078\n*S KotlinDebug\n*F\n+ 1 VendedOrderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel$startQrRefreshLoop$1\n*L\n375#1:1078,11\n*E\n"})
    static final class C00821 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $locationId;
        final /* synthetic */ String $orderId;
        final /* synthetic */ boolean $skipInitialFetch;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ VendedOrderDetailsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00821(boolean z, VendedOrderDetailsViewModel vendedOrderDetailsViewModel, String str, String str2, Continuation<? super C00821> continuation) {
            super(2, continuation);
            this.$skipInitialFetch = z;
            this.this$0 = vendedOrderDetailsViewModel;
            this.$orderId = str;
            this.$locationId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00821 c00821 = new C00821(this.$skipInitialFetch, this.this$0, this.$orderId, this.$locationId, continuation);
            c00821.L$0 = obj;
            return c00821;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0073  */
        /* JADX WARN: Code duplicated, block: B:27:0x0079  */
        /* JADX WARN: Code duplicated, block: B:30:0x009a  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b3 A[Catch: all -> 0x002c, PHI: r2 r13
  0x00b3: PHI (r2v6 gn0.a) = (r2v3 gn0.a), (r2v11 gn0.a) binds: [B:32:0x00b0, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r13v14 java.lang.Object) = (r13v9 java.lang.Object), (r13v0 java.lang.Object) binds: [B:32:0x00b0, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x002c, blocks: (B:12:0x0027, B:34:0x00b3, B:31:0x009c), top: B:45:0x0027 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
        /* JADX WARN: Path cross not found for [B:25:0x0073, B:22:0x0064], limit reached: 41 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00cd -> B:25:0x0073). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 215
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel.C00821.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$startStatusErrorRetryLoop$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$startStatusErrorRetryLoop$1", f = "VendedOrderDetailsViewModel.kt", i = {}, l = {586}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00831 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PickupMaterialError $error;
        final /* synthetic */ PickupMaterialBackoffPolicy $policy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00831(PickupMaterialError pickupMaterialError, PickupMaterialBackoffPolicy pickupMaterialBackoffPolicy, Continuation<? super C00831> continuation) {
            super(2, continuation);
            this.$error = pickupMaterialError;
            this.$policy = pickupMaterialBackoffPolicy;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VendedOrderDetailsViewModel.this.new C00831(this.$error, this.$policy, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VendedOrderDetailsViewModel vendedOrderDetailsViewModel = VendedOrderDetailsViewModel.this;
                PickupMaterialError pickupMaterialError = this.$error;
                PickupMaterialBackoffPolicy pickupMaterialBackoffPolicy = this.$policy;
                this.label = 1;
                if (vendedOrderDetailsViewModel.runStatusErrorRetryLoop(pickupMaterialError, pickupMaterialBackoffPolicy, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$stopPickupOperationsForTerminalOrderState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$stopPickupOperationsForTerminalOrderState$1", f = "VendedOrderDetailsViewModel.kt", i = {}, l = {826}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00841 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $orderState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00841(int i, Continuation<? super C00841> continuation) {
            super(2, continuation);
            this.$orderState = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VendedOrderDetailsViewModel.this.new C00841(this.$orderState, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = VendedOrderDetailsViewModel.this._events;
                VendedOrderDetailsEvent.PickupFlowTerminated pickupFlowTerminated = new VendedOrderDetailsEvent.PickupFlowTerminated(this.$orderState);
                this.label = 1;
                if (c0Var.emit(pickupFlowTerminated, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$validateGeofenceForRetry$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel", f = "VendedOrderDetailsViewModel.kt", i = {0, 0}, l = {671}, m = "validateGeofenceForRetry", n = {"error", "retryNumber"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00851 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00851(Continuation<? super C00851> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendedOrderDetailsViewModel.this.validateGeofenceForRetry(null, 0, this);
        }
    }

    @Inject
    public VendedOrderDetailsViewModel(@Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull yp.b bVar, @NotNull WasabiPickupQrEncoder wasabiPickupQrEncoder, @NotNull FetchFoodPodPickupQrUseCase fetchFoodPodPickupQrUseCase, @NotNull WasabiFoodPodRecordEventUseCase wasabiFoodPodRecordEventUseCase, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull AdaptiveBackoffExecutor adaptiveBackoffExecutor, @NotNull WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(wasabiPickupQrEncoder, "qrEncoder");
        Intrinsics.checkNotNullParameter(fetchFoodPodPickupQrUseCase, "fetchFoodPodPickupQrUseCase");
        Intrinsics.checkNotNullParameter(wasabiFoodPodRecordEventUseCase, "wasabiFoodPodRecordEventUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(adaptiveBackoffExecutor, "adaptiveBackoffExecutor");
        Intrinsics.checkNotNullParameter(wasabiFoodPodAnalyticsUseCase, "wasabiFoodPodAnalyticsUseCase");
        this.dispatcherProvider = bVar;
        this.qrEncoder = wasabiPickupQrEncoder;
        this.fetchFoodPodPickupQrUseCase = fetchFoodPodPickupQrUseCase;
        this.wasabiFoodPodRecordEventUseCase = wasabiFoodPodRecordEventUseCase;
        this.copyProvider = mobileOrderCopyProvider;
        this.adaptiveBackoffExecutor = adaptiveBackoffExecutor;
        this.wasabiFoodPodAnalyticsUseCase = wasabiFoodPodAnalyticsUseCase;
        d0<VendedOrderDetailsUiState> d0VarA = s0.a(new VendedOrderDetailsUiState(null, null, null, null, null, null, null, false, false, 0, 0.0d, null, false, null, null, null, false, false, false, 0, false, false, 4194303, null));
        this._uiState = d0VarA;
        this.uiState = zm0.k.c(d0VarA);
        c0<VendedOrderDetailsEvent> c0VarB = j0.b(0, 8, (ym0.a) null, 5, (Object) null);
        this._events = c0VarB;
        this.events = zm0.k.b(c0VarB);
        this.fetchMutex = gn0.g.b(false, 1, (Object) null);
        this.geofenceGate = WasabiFoodPodGeofenceGate.INSTANCE.getPASS_THROUGH();
    }

    private final void applyArgs(WasabiFoodPodPickupArgs args) {
        Object value;
        VendedOrderDetailsUiState vendedOrderDetailsUiState;
        String headerTitle;
        String instruction;
        String orderVnId;
        String locationId;
        Integer orderState;
        this.facilityName = args.getFacilityName();
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
            vendedOrderDetailsUiState = (VendedOrderDetailsUiState) value;
            headerTitle = args.getHeaderTitle();
            instruction = args.getInstruction();
            orderVnId = args.getOrderVnId();
            locationId = args.getLocationId();
            orderState = args.getOrderState();
        } while (!d0Var.b(value, VendedOrderDetailsUiState.copy$default(vendedOrderDetailsUiState, headerTitle, instruction, orderVnId, locationId, null, null, null, false, false, 0, 0.0d, null, false, null, null, null, false, false, false, orderState != null ? orderState.intValue() : -1, args.getArrivalWindowActive(), args.getOrderCancellable(), 524272, null)));
        this.wasabiFoodPodAnalyticsUseCase.trackStateRedeem(args.getFacilityName(), args.getLocationId());
    }

    private final void applySuccessfulMaterial(FoodPodPickupQrData data, boolean isRefresh) {
        Object value;
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, null, null, null, GetPickupMaterialState.Success.INSTANCE, data.getQrCodeData(), null, false, false, data.getRefreshIntervalSeconds(), resolveBarcodeWidthRatio(data.getQrCodeData()), FoodPodInlinePanelStyle.DARK_QR, isRefresh, null, null, DenySurface.NONE, false, false, false, 0, false, false, 4128847, null))));
        encodeIfReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitRetryDelayAndValidateState(PickupMaterialError pickupMaterialError, int i, double d, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            WasabiFoodPodDebugLog.event("statusErrorRetry.wait", "error=" + pickupMaterialError + " retry=" + i + " delaySec=" + d);
            long j = (long) (((double) MILLIS_PER_SECOND) * d);
            anonymousClass1.L$0 = pickupMaterialError;
            anonymousClass1.I$0 = i;
            anonymousClass1.D$0 = d;
            anonymousClass1.label = 1;
            if (z0.b(j, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pickupMaterialError = (PickupMaterialError) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (!i2.p(anonymousClass1.getContext())) {
            return Boxing.boxBoolean(false);
        }
        if (isActiveFoodPodPickupOrderState(((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderState())) {
            return Boxing.boxBoolean(true);
        }
        WasabiFoodPodDebugLog.event("statusErrorRetry.abort", "error=" + pickupMaterialError + " orderState=" + ((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderState());
        stopStatusErrorRetryLoop();
        resetToPreQrIdle();
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object countdownSeconds(int i, Continuation<? super Unit> continuation) {
        Object value;
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, null, null, null, GetPickupMaterialState.Expired.INSTANCE, null, null, false, false, 0, 0.0d, null, false, null, null, null, false, false, false, 0, false, false, 4194287, null)));
        Object objB = z0.b(((long) i) * MILLIS_PER_SECOND, continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emitStandardOrderError(Continuation<? super Unit> continuation) {
        Object value;
        stopStatusErrorRetryLoop();
        f2 f2Var = this.loadBarcodeJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.loadBarcodeJob = null;
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, null, null, null, GetPickupMaterialState.StandardOrderError.INSTANCE, null, null, false, false, 0, 0.0d, FoodPodInlinePanelStyle.HIDDEN, false, null, null, DenySurface.NONE, false, false, false, 0, false, false, 4130319, null))));
        stopQrRefreshLoop();
        Object objEmit = this._events.emit(new VendedOrderDetailsEvent.ErrorEncountered(this.copyProvider.getOrderDetailErrorMessaGenericError()), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    private final void encodeIfReady() {
        int i;
        String qrPayload = ((VendedOrderDetailsUiState) this._uiState.getValue()).getQrPayload();
        if (qrPayload != null && (i = this.lastViewportPx) > 0) {
            f2 f2Var = this.encodeJob;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            this.encodeJob = kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00721(qrPayload, i, null), 2, (Object) null);
        }
    }

    private final boolean errorIsCancellable(PickupMaterialError error) {
        return error == PickupMaterialError.INVENTORY_INSUFFICIENT || error == PickupMaterialError.POD_MAINTENANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0163, code lost:
    
        if (handleMaterialResult(r1, r13, r7) == r8) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01a0, code lost:
    
        if (handleMaterialResult(r1, r13, r7) == r8) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchOnceAndGetDelaySeconds(String str, String str2, Continuation<? super Integer> continuation) throws NoWhenBranchMatchedException {
        C00731 c00731;
        int i;
        Object value;
        boolean z;
        FoodPodPickupMaterialResult foodPodPickupMaterialResult;
        String str3 = str;
        String str4 = str2;
        if (continuation instanceof C00731) {
            c00731 = (C00731) continuation;
            int i2 = c00731.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00731.label = i2 - Integer.MIN_VALUE;
            } else {
                c00731 = new C00731(continuation);
            }
        } else {
            c00731 = new C00731(continuation);
        }
        C00731 c00732 = c00731;
        Object objIssuePickupMaterialInternal = c00732.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c00732.label;
        int refreshIntervalSeconds = 0;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objIssuePickupMaterialInternal);
            i = ((VendedOrderDetailsUiState) this._uiState.getValue()).getQrPayload() != null ? 1 : 0;
            if (i != 0) {
                this.wasabiFoodPodRecordEventUseCase.onPickupBarcodeExpired(str3, str4);
                this.wasabiFoodPodAnalyticsUseCase.trackActionAvBarcodeTtlExpired(str3, str4, this.facilityName, ((VendedOrderDetailsUiState) this._uiState.getValue()).getRefreshIntervalSeconds());
            }
            d0<VendedOrderDetailsUiState> d0Var = this._uiState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, null, null, null, GetPickupMaterialState.Loading.INSTANCE, null, null, true, false, 0, 0.0d, FoodPodInlinePanelStyle.DARK_QR, true, null, null, null, false, false, false, 0, false, false, 4187663, null))));
            c00732.L$0 = str3;
            c00732.L$1 = str4;
            c00732.I$0 = i;
            c00732.label = 1;
            objIssuePickupMaterialInternal = issuePickupMaterialInternal(str3, str4, c00732);
            if (objIssuePickupMaterialInternal != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            int i4 = c00732.I$0;
            str4 = (String) c00732.L$1;
            String str5 = (String) c00732.L$0;
            ResultKt.throwOnFailure(objIssuePickupMaterialInternal);
            i = i4;
            str3 = str5;
        } else if (i3 == 2) {
            foodPodPickupMaterialResult = (FoodPodPickupMaterialResult) c00732.L$2;
            ResultKt.throwOnFailure(objIssuePickupMaterialInternal);
            refreshIntervalSeconds = ((FoodPodPickupMaterialResult.Success) foodPodPickupMaterialResult).getData().getRefreshIntervalSeconds();
        } else {
            if (i3 != 3 && i3 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objIssuePickupMaterialInternal);
        }
        return Boxing.boxInt(refreshIntervalSeconds);
        FoodPodPickupMaterialResult foodPodPickupMaterialResult2 = (FoodPodPickupMaterialResult) objIssuePickupMaterialInternal;
        if (foodPodPickupMaterialResult2 instanceof FoodPodPickupMaterialResult.Success) {
            c00732.L$0 = SpillingKt.nullOutSpilledVariable(str3);
            c00732.L$1 = SpillingKt.nullOutSpilledVariable(str4);
            c00732.L$2 = foodPodPickupMaterialResult2;
            c00732.I$0 = i;
            c00732.label = 2;
            if (handleMaterialResult(foodPodPickupMaterialResult2, true, c00732) != coroutine_suspended) {
                foodPodPickupMaterialResult = foodPodPickupMaterialResult2;
                refreshIntervalSeconds = ((FoodPodPickupMaterialResult.Success) foodPodPickupMaterialResult).getData().getRefreshIntervalSeconds();
                return Boxing.boxInt(refreshIntervalSeconds);
            }
        } else if (foodPodPickupMaterialResult2 instanceof FoodPodPickupMaterialResult.Failure) {
            if (i != 0) {
                FoodPodPickupMaterialResult.Failure failure = (FoodPodPickupMaterialResult.Failure) foodPodPickupMaterialResult2;
                trackRefreshError(str3, str4, WasabiAnalyticsExtKt.toBarcodeRefreshResult(failure.getError()), WasabiAnalyticsExtKt.toPodReadinessResult(failure.getError()));
            }
            z = i != 0;
            c00732.L$0 = SpillingKt.nullOutSpilledVariable(str3);
            c00732.L$1 = SpillingKt.nullOutSpilledVariable(str4);
            c00732.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult2);
            c00732.I$0 = i;
            c00732.label = 3;
        } else {
            if (!(foodPodPickupMaterialResult2 instanceof FoodPodPickupMaterialResult.TransportFailure)) {
                throw new NoWhenBranchMatchedException();
            }
            if (i != 0) {
                FoodPodPickupMaterialResult.TransportFailure transportFailure = (FoodPodPickupMaterialResult.TransportFailure) foodPodPickupMaterialResult2;
                trackRefreshError(str3, str4, WasabiAnalyticsExtKt.toBarcodeRefreshResult(transportFailure.getCause()), WasabiAnalyticsExtKt.toPodReadinessResult(transportFailure.getCause()));
            }
            z = i != 0;
            c00732.L$0 = SpillingKt.nullOutSpilledVariable(str3);
            c00732.L$1 = SpillingKt.nullOutSpilledVariable(str4);
            c00732.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult2);
            c00732.I$0 = i;
            c00732.label = 4;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object handleFullPageMaterialDeny(PickupMaterialError pickupMaterialError, boolean z, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00741 c00741;
        Object value;
        PickupMaterialError pickupMaterialError2 = pickupMaterialError;
        if (continuation instanceof C00741) {
            c00741 = (C00741) continuation;
            int i = c00741.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00741.label = i - Integer.MIN_VALUE;
            } else {
                c00741 = new C00741(continuation);
            }
        } else {
            c00741 = new C00741(continuation);
        }
        Object obj = c00741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00741.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.statusErrorRetryCount = 0;
            Pair<String, String> pairResolvePickupMaterialErrorCopy = resolvePickupMaterialErrorCopy(pickupMaterialError);
            VendedOrderDetailsUiState vendedOrderDetailsUiStateWithButtonFlags = withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) this._uiState.getValue(), null, null, null, null, new GetPickupMaterialState.Failure(pickupMaterialError2), null, null, false, false, 0, 0.0d, FoodPodInlinePanelStyle.HIDDEN, false, (String) pairResolvePickupMaterialErrorCopy.getFirst(), (String) pairResolvePickupMaterialErrorCopy.getSecond(), DenySurface.STATUS_FULL_PAGE, false, false, false, 0, false, false, 4134415, null));
            d0<VendedOrderDetailsUiState> d0Var = this._uiState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, vendedOrderDetailsUiStateWithButtonFlags));
            stopQrRefreshLoop();
            WasabiFoodPodDebugLog.event("fullPageDeny.emit", "isRefresh=" + z + " error=" + pickupMaterialError2 + " title=" + pairResolvePickupMaterialErrorCopy.getFirst() + " " + snapshotUiState(vendedOrderDetailsUiStateWithButtonFlags));
            c0<VendedOrderDetailsEvent> c0Var = this._events;
            VendedOrderDetailsEvent.InlineErrorDisplayed inlineErrorDisplayed = new VendedOrderDetailsEvent.InlineErrorDisplayed((String) pairResolvePickupMaterialErrorCopy.getFirst(), (String) pairResolvePickupMaterialErrorCopy.getSecond(), vendedOrderDetailsUiStateWithButtonFlags.getShowCancelButton());
            c00741.L$0 = pickupMaterialError2;
            c00741.L$1 = SpillingKt.nullOutSpilledVariable(pairResolvePickupMaterialErrorCopy);
            c00741.L$2 = SpillingKt.nullOutSpilledVariable(vendedOrderDetailsUiStateWithButtonFlags);
            c00741.Z$0 = z;
            c00741.label = 1;
            if (c0Var.emit(inlineErrorDisplayed, c00741) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pickupMaterialError2 = (PickupMaterialError) c00741.L$0;
            ResultKt.throwOnFailure(obj);
        }
        startStatusErrorRetryLoop(pickupMaterialError2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object handleMaterialFailure(PickupMaterialError pickupMaterialError, boolean z, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        this.wasabiFoodPodRecordEventUseCase.onPickupMaterialFailed(pickupMaterialError, ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId());
        if (pickupMaterialError.showsInlineDenyScreen()) {
            trackReadinessError(WasabiAnalyticsExtKt.toPodReadinessResult(pickupMaterialError), WasabiAnalyticsExtKt.toErrorScreenType(pickupMaterialError), z ? WasabiFoodPodAnalyticsUseCase.AvTrigger.TTL_REFRESH : WasabiFoodPodAnalyticsUseCase.AvTrigger.INITIAL);
            Object objHandleFullPageMaterialDeny = handleFullPageMaterialDeny(pickupMaterialError, z, continuation);
            return objHandleFullPageMaterialDeny == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleFullPageMaterialDeny : Unit.INSTANCE;
        }
        trackReadinessError(WasabiAnalyticsExtKt.toPodReadinessResult(pickupMaterialError), WasabiAnalyticsExtKt.toErrorScreenType(pickupMaterialError), z ? WasabiFoodPodAnalyticsUseCase.AvTrigger.TTL_REFRESH : WasabiFoodPodAnalyticsUseCase.AvTrigger.INITIAL);
        Object objEmitStandardOrderError = emitStandardOrderError(continuation);
        return objEmitStandardOrderError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmitStandardOrderError : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object handleMaterialResult(FoodPodPickupMaterialResult foodPodPickupMaterialResult, boolean z, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        WasabiFoodPodDebugLog.event("handleMaterialResult", "isRefresh=" + z + " " + foodPodPickupMaterialResult.getClass().getSimpleName() + " " + snapshotUiState((VendedOrderDetailsUiState) this._uiState.getValue()));
        if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Success) {
            Object objHandleMaterialSuccess = handleMaterialSuccess(((FoodPodPickupMaterialResult.Success) foodPodPickupMaterialResult).getData(), z, continuation);
            return objHandleMaterialSuccess == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleMaterialSuccess : Unit.INSTANCE;
        }
        if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Failure) {
            Object objHandleMaterialFailure = handleMaterialFailure(((FoodPodPickupMaterialResult.Failure) foodPodPickupMaterialResult).getError(), z, continuation);
            return objHandleMaterialFailure == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleMaterialFailure : Unit.INSTANCE;
        }
        if (!(foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.TransportFailure)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objHandleTransportFailure = handleTransportFailure((FoodPodPickupMaterialResult.TransportFailure) foodPodPickupMaterialResult, z, continuation);
        return objHandleTransportFailure == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleTransportFailure : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleMaterialSuccess(FoodPodPickupQrData foodPodPickupQrData, boolean z, Continuation<? super Unit> continuation) {
        stopStatusErrorRetryLoop();
        this.wasabiFoodPodRecordEventUseCase.onPickupMaterialSucceeded(foodPodPickupQrData.getExpirationDate(), Boxing.boxInt(foodPodPickupQrData.getRefreshIntervalSeconds()), ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId());
        this.wasabiFoodPodAnalyticsUseCase.trackActionAvBarcodeRendered(((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderVnId(), ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId(), this.facilityName);
        if (z) {
            this.wasabiFoodPodAnalyticsUseCase.trackActionAvBarcodeRefreshResult(((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderVnId(), ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId(), this.facilityName, WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult.SUCCESS);
        }
        this.wasabiFoodPodAnalyticsUseCase.trackActionAvPodReadinessResult(((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderVnId(), ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId(), this.facilityName, WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.ALLOW, z ? WasabiFoodPodAnalyticsUseCase.AvTrigger.TTL_REFRESH : WasabiFoodPodAnalyticsUseCase.AvTrigger.INITIAL);
        applySuccessfulMaterial(foodPodPickupQrData, z);
        if (foodPodPickupQrData.getRefreshIntervalSeconds() > 0) {
            startQrRefreshLoop(true);
        }
        Object objEmit = this._events.emit(VendedOrderDetailsEvent.QrReady.INSTANCE, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0088, code lost:
    
        if (handleMaterialResult(r7, false, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a0, code lost:
    
        if (onStatusErrorRetryDeny(r6, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleStatusErrorRetryFailure(PickupMaterialError pickupMaterialError, FoodPodPickupMaterialResult.Failure failure, Continuation<? super RetryLoopAction> continuation) {
        C00751 c00751;
        if (continuation instanceof C00751) {
            c00751 = (C00751) continuation;
            int i = c00751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00751.label = i - Integer.MIN_VALUE;
            } else {
                c00751 = new C00751(continuation);
            }
        } else {
            c00751 = new C00751(continuation);
        }
        Object obj = c00751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00751.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                return RetryLoopAction.STOP;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return RetryLoopAction.CONTINUE;
        }
        ResultKt.throwOnFailure(obj);
        if (failure.getError() != pickupMaterialError) {
            WasabiFoodPodDebugLog.event("statusErrorRetry.autoRecoverCanceled", "expected=" + pickupMaterialError + " actual=" + failure.getError());
            this.statusErrorRetryCount = 0;
            c00751.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError);
            c00751.L$1 = SpillingKt.nullOutSpilledVariable(failure);
            c00751.label = 1;
        } else {
            c00751.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError);
            c00751.L$1 = SpillingKt.nullOutSpilledVariable(failure);
            c00751.label = 2;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
    
        if (handleMaterialResult(r7, false, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0097, code lost:
    
        if (onStatusErrorRetryDeny(r6, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleStatusErrorRetryTransportFailure(PickupMaterialError pickupMaterialError, FoodPodPickupMaterialResult.TransportFailure transportFailure, Continuation<? super RetryLoopAction> continuation) {
        C00761 c00761;
        if (continuation instanceof C00761) {
            c00761 = (C00761) continuation;
            int i = c00761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00761.label = i - Integer.MIN_VALUE;
            } else {
                c00761 = new C00761(continuation);
            }
        } else {
            c00761 = new C00761(continuation);
        }
        Object obj = c00761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00761.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                return RetryLoopAction.STOP;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return RetryLoopAction.CONTINUE;
        }
        ResultKt.throwOnFailure(obj);
        if (pickupMaterialError.isPodOfflineReachabilityError()) {
            c00761.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError);
            c00761.L$1 = SpillingKt.nullOutSpilledVariable(transportFailure);
            c00761.label = 2;
        } else {
            WasabiFoodPodDebugLog.event("statusErrorRetry.autoRecoverCanceled", "expected=" + pickupMaterialError + " actual=transport");
            c00761.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError);
            c00761.L$1 = SpillingKt.nullOutSpilledVariable(transportFailure);
            c00761.label = 1;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleTransportFailure(FoodPodPickupMaterialResult.TransportFailure transportFailure, boolean z, Continuation<? super Unit> continuation) {
        WasabiFoodPodRecordEventUseCase wasabiFoodPodRecordEventUseCase = this.wasabiFoodPodRecordEventUseCase;
        PickupMaterialError pickupMaterialError = PickupMaterialError.OTHER;
        wasabiFoodPodRecordEventUseCase.onPickupMaterialFailed(pickupMaterialError, ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId());
        trackReadinessError(WasabiAnalyticsExtKt.toPodReadinessResult(transportFailure.getCause()), WasabiAnalyticsExtKt.toErrorScreenType(pickupMaterialError), z ? WasabiFoodPodAnalyticsUseCase.AvTrigger.TTL_REFRESH : WasabiFoodPodAnalyticsUseCase.AvTrigger.INITIAL);
        Object objEmitStandardOrderError = emitStandardOrderError(continuation);
        return objEmitStandardOrderError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmitStandardOrderError : Unit.INSTANCE;
    }

    private final boolean hasActivePickupWork() {
        f2 f2Var;
        f2 f2Var2;
        f2 f2Var3 = this.statusErrorRetryJob;
        return (f2Var3 != null && f2Var3.isActive()) || ((f2Var = this.refreshJob) != null && f2Var.isActive()) || (((f2Var2 = this.loadBarcodeJob) != null && f2Var2.isActive()) || (((VendedOrderDetailsUiState) this._uiState.getValue()).getMaterialState() instanceof GetPickupMaterialState.Failure) || (((VendedOrderDetailsUiState) this._uiState.getValue()).getMaterialState() instanceof GetPickupMaterialState.Loading) || ((VendedOrderDetailsUiState) this._uiState.getValue()).getQrPayload() != null);
    }

    private final boolean hasReachedStatusErrorRetryLimit(PickupMaterialError error) {
        if (this.statusErrorRetryCount < this.adaptiveBackoffExecutor.getMaxRetries()) {
            return false;
        }
        WasabiFoodPodDebugLog.event("statusErrorRetry.maxRetriesReached", "error=" + error + " retries=" + this.statusErrorRetryCount);
        return true;
    }

    private final int incrementExponentialAttemptIfNeeded(PickupMaterialBackoffPolicy policy, int attempt) {
        return policy == PickupMaterialBackoffPolicy.EXPONENTIAL ? attempt + 1 : attempt;
    }

    private final void initializeRecorder(WasabiFoodPodPickupArgs args) {
        this.wasabiFoodPodRecordEventUseCase.initialize(args.getOrderState(), args.getPickupType(), args.getEntryPoint());
    }

    private final boolean isActiveFoodPodPickupOrderState(int orderState) {
        return orderState == 1 || orderState == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object issuePickupMaterialInternal(String str, String str2, Continuation<? super FoodPodPickupMaterialResult> continuation) {
        this.wasabiFoodPodRecordEventUseCase.onPickupMaterialStarted(str2, str);
        return kotlinx.coroutines.i.g(this.dispatcherProvider.io(), new AnonymousClass2(str, str2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object onStatusErrorRetryDeny(PickupMaterialError pickupMaterialError, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        this.statusErrorRetryCount++;
        trackStatusErrorRetryDeny(pickupMaterialError);
        Object objRestoreInlineErrorAfterRetryAttempt = restoreInlineErrorAfterRetryAttempt(pickupMaterialError, continuation);
        return objRestoreInlineErrorAfterRetryAttempt == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRestoreInlineErrorAfterRetryAttempt : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:28:0x00df  */
    /* JADX WARN: Code duplicated, block: B:32:0x0107  */
    /* JADX WARN: Code duplicated, block: B:36:0x0113  */
    /* JADX WARN: Code duplicated, block: B:41:0x0136  */
    /* JADX WARN: Code duplicated, block: B:43:0x013a  */
    /* JADX WARN: Code duplicated, block: B:46:0x015b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x015c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0160  */
    /* JADX WARN: Code duplicated, block: B:52:0x0181 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0182  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0130, code lost:
    
        if (handleMaterialResult(r13, false, r0) == r1) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object performStatusErrorRetryAttempt(PickupMaterialError pickupMaterialError, int i, RetryOrderContext retryOrderContext, Continuation<? super RetryLoopAction> continuation) throws Throwable {
        C00801 c00801;
        gn0.a aVar;
        PickupMaterialError pickupMaterialError2;
        int i2;
        RetryOrderContext retryOrderContext2;
        gn0.a aVar2;
        int i3;
        gn0.a aVar3;
        RetryOrderContext retryOrderContext3;
        PickupMaterialError pickupMaterialError3;
        FoodPodPickupMaterialResult foodPodPickupMaterialResult;
        Object objHandleStatusErrorRetryTransportFailure;
        Object objHandleStatusErrorRetryFailure;
        if (continuation instanceof C00801) {
            c00801 = (C00801) continuation;
            int i4 = c00801.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00801.label = i4 - Integer.MIN_VALUE;
            } else {
                c00801 = new C00801(continuation);
            }
        } else {
            c00801 = new C00801(continuation);
        }
        Object objIssuePickupMaterialInternal = c00801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00801.label) {
            case 0:
                ResultKt.throwOnFailure(objIssuePickupMaterialInternal);
                WasabiFoodPodDebugLog.event("statusErrorRetry.loadBarcode", "error=" + pickupMaterialError + " retry=" + i + " orderId=" + retryOrderContext.getOrderId());
                c00801.L$0 = pickupMaterialError;
                c00801.L$1 = retryOrderContext;
                c00801.I$0 = i;
                c00801.label = 1;
                if (showAutomaticRetryLoading(c00801) != coroutine_suspended) {
                    aVar = this.fetchMutex;
                    c00801.L$0 = pickupMaterialError;
                    c00801.L$1 = retryOrderContext;
                    c00801.L$2 = aVar;
                    c00801.I$0 = i;
                    c00801.I$1 = 0;
                    c00801.label = 2;
                    if (aVar.q((Object) null, c00801) != coroutine_suspended) {
                        pickupMaterialError2 = pickupMaterialError;
                        i2 = i;
                        retryOrderContext2 = retryOrderContext;
                        aVar2 = aVar;
                        i3 = 0;
                        try {
                            String orderId = retryOrderContext2.getOrderId();
                            String locationId = retryOrderContext2.getLocationId();
                            c00801.L$0 = pickupMaterialError2;
                            c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext2);
                            c00801.L$2 = aVar2;
                            c00801.I$0 = i2;
                            c00801.I$1 = i3;
                            c00801.I$2 = 0;
                            c00801.label = 3;
                            objIssuePickupMaterialInternal = issuePickupMaterialInternal(orderId, locationId, c00801);
                            if (objIssuePickupMaterialInternal != coroutine_suspended) {
                                aVar3 = aVar2;
                                retryOrderContext3 = retryOrderContext2;
                                pickupMaterialError3 = pickupMaterialError2;
                                foodPodPickupMaterialResult = (FoodPodPickupMaterialResult) objIssuePickupMaterialInternal;
                                aVar3.u((Object) null);
                                if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Success) {
                                    this.statusErrorRetryCount = 0;
                                    c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                                    c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                                    c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                                    c00801.I$0 = i2;
                                    c00801.label = 4;
                                    break;
                                } else if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Failure) {
                                    c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                                    c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                                    c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                                    c00801.I$0 = i2;
                                    c00801.label = 5;
                                    objHandleStatusErrorRetryFailure = handleStatusErrorRetryFailure(pickupMaterialError3, (FoodPodPickupMaterialResult.Failure) foodPodPickupMaterialResult, c00801);
                                    if (objHandleStatusErrorRetryFailure == coroutine_suspended) {
                                        return objHandleStatusErrorRetryFailure;
                                    }
                                } else {
                                    if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.TransportFailure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                                    c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                                    c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                                    c00801.I$0 = i2;
                                    c00801.label = 6;
                                    objHandleStatusErrorRetryTransportFailure = handleStatusErrorRetryTransportFailure(pickupMaterialError3, (FoodPodPickupMaterialResult.TransportFailure) foodPodPickupMaterialResult, c00801);
                                    if (objHandleStatusErrorRetryTransportFailure == coroutine_suspended) {
                                        return objHandleStatusErrorRetryTransportFailure;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            aVar3 = aVar2;
                            aVar3.u((Object) null);
                            throw th;
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                i = c00801.I$0;
                retryOrderContext = (RetryOrderContext) c00801.L$1;
                pickupMaterialError = (PickupMaterialError) c00801.L$0;
                ResultKt.throwOnFailure(objIssuePickupMaterialInternal);
                aVar = this.fetchMutex;
                c00801.L$0 = pickupMaterialError;
                c00801.L$1 = retryOrderContext;
                c00801.L$2 = aVar;
                c00801.I$0 = i;
                c00801.I$1 = 0;
                c00801.label = 2;
                if (aVar.q((Object) null, c00801) != coroutine_suspended) {
                    pickupMaterialError2 = pickupMaterialError;
                    i2 = i;
                    retryOrderContext2 = retryOrderContext;
                    aVar2 = aVar;
                    i3 = 0;
                    String orderId2 = retryOrderContext2.getOrderId();
                    String locationId2 = retryOrderContext2.getLocationId();
                    c00801.L$0 = pickupMaterialError2;
                    c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext2);
                    c00801.L$2 = aVar2;
                    c00801.I$0 = i2;
                    c00801.I$1 = i3;
                    c00801.I$2 = 0;
                    c00801.label = 3;
                    objIssuePickupMaterialInternal = issuePickupMaterialInternal(orderId2, locationId2, c00801);
                    if (objIssuePickupMaterialInternal != coroutine_suspended) {
                        aVar3 = aVar2;
                        retryOrderContext3 = retryOrderContext2;
                        pickupMaterialError3 = pickupMaterialError2;
                        foodPodPickupMaterialResult = (FoodPodPickupMaterialResult) objIssuePickupMaterialInternal;
                        aVar3.u((Object) null);
                        if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Success) {
                            this.statusErrorRetryCount = 0;
                            c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                            c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                            c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                            c00801.I$0 = i2;
                            c00801.label = 4;
                            break;
                        } else if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Failure) {
                            c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                            c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                            c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                            c00801.I$0 = i2;
                            c00801.label = 5;
                            objHandleStatusErrorRetryFailure = handleStatusErrorRetryFailure(pickupMaterialError3, (FoodPodPickupMaterialResult.Failure) foodPodPickupMaterialResult, c00801);
                            if (objHandleStatusErrorRetryFailure == coroutine_suspended) {
                                return objHandleStatusErrorRetryFailure;
                            }
                        } else {
                            if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.TransportFailure) {
                                throw new NoWhenBranchMatchedException();
                            }
                            c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                            c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                            c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                            c00801.I$0 = i2;
                            c00801.label = 6;
                            objHandleStatusErrorRetryTransportFailure = handleStatusErrorRetryTransportFailure(pickupMaterialError3, (FoodPodPickupMaterialResult.TransportFailure) foodPodPickupMaterialResult, c00801);
                            if (objHandleStatusErrorRetryTransportFailure == coroutine_suspended) {
                                return objHandleStatusErrorRetryTransportFailure;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 2:
                int i5 = c00801.I$1;
                int i6 = c00801.I$0;
                aVar2 = (gn0.a) c00801.L$2;
                retryOrderContext2 = (RetryOrderContext) c00801.L$1;
                pickupMaterialError2 = (PickupMaterialError) c00801.L$0;
                ResultKt.throwOnFailure(objIssuePickupMaterialInternal);
                i3 = i5;
                i2 = i6;
                String orderId3 = retryOrderContext2.getOrderId();
                String locationId3 = retryOrderContext2.getLocationId();
                c00801.L$0 = pickupMaterialError2;
                c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext2);
                c00801.L$2 = aVar2;
                c00801.I$0 = i2;
                c00801.I$1 = i3;
                c00801.I$2 = 0;
                c00801.label = 3;
                objIssuePickupMaterialInternal = issuePickupMaterialInternal(orderId3, locationId3, c00801);
                if (objIssuePickupMaterialInternal != coroutine_suspended) {
                    aVar3 = aVar2;
                    retryOrderContext3 = retryOrderContext2;
                    pickupMaterialError3 = pickupMaterialError2;
                    foodPodPickupMaterialResult = (FoodPodPickupMaterialResult) objIssuePickupMaterialInternal;
                    aVar3.u((Object) null);
                    if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Success) {
                        this.statusErrorRetryCount = 0;
                        c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                        c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                        c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                        c00801.I$0 = i2;
                        c00801.label = 4;
                        break;
                    } else if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Failure) {
                        c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                        c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                        c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                        c00801.I$0 = i2;
                        c00801.label = 5;
                        objHandleStatusErrorRetryFailure = handleStatusErrorRetryFailure(pickupMaterialError3, (FoodPodPickupMaterialResult.Failure) foodPodPickupMaterialResult, c00801);
                        if (objHandleStatusErrorRetryFailure == coroutine_suspended) {
                            return objHandleStatusErrorRetryFailure;
                        }
                    } else {
                        if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.TransportFailure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                        c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                        c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                        c00801.I$0 = i2;
                        c00801.label = 6;
                        objHandleStatusErrorRetryTransportFailure = handleStatusErrorRetryTransportFailure(pickupMaterialError3, (FoodPodPickupMaterialResult.TransportFailure) foodPodPickupMaterialResult, c00801);
                        if (objHandleStatusErrorRetryTransportFailure == coroutine_suspended) {
                            return objHandleStatusErrorRetryTransportFailure;
                        }
                    }
                }
                return coroutine_suspended;
            case OppVnInitErrorType.VN_CORE_MODULE_ERROR /* 3 */:
                i2 = c00801.I$0;
                aVar3 = (gn0.a) c00801.L$2;
                retryOrderContext3 = (RetryOrderContext) c00801.L$1;
                pickupMaterialError3 = (PickupMaterialError) c00801.L$0;
                try {
                    ResultKt.throwOnFailure(objIssuePickupMaterialInternal);
                    foodPodPickupMaterialResult = (FoodPodPickupMaterialResult) objIssuePickupMaterialInternal;
                    aVar3.u((Object) null);
                    if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Success) {
                        this.statusErrorRetryCount = 0;
                        c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                        c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                        c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                        c00801.I$0 = i2;
                        c00801.label = 4;
                        break;
                    } else if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Failure) {
                        c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                        c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                        c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                        c00801.I$0 = i2;
                        c00801.label = 5;
                        objHandleStatusErrorRetryFailure = handleStatusErrorRetryFailure(pickupMaterialError3, (FoodPodPickupMaterialResult.Failure) foodPodPickupMaterialResult, c00801);
                        if (objHandleStatusErrorRetryFailure == coroutine_suspended) {
                            return objHandleStatusErrorRetryFailure;
                        }
                    } else {
                        if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.TransportFailure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c00801.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError3);
                        c00801.L$1 = SpillingKt.nullOutSpilledVariable(retryOrderContext3);
                        c00801.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
                        c00801.I$0 = i2;
                        c00801.label = 6;
                        objHandleStatusErrorRetryTransportFailure = handleStatusErrorRetryTransportFailure(pickupMaterialError3, (FoodPodPickupMaterialResult.TransportFailure) foodPodPickupMaterialResult, c00801);
                        if (objHandleStatusErrorRetryTransportFailure == coroutine_suspended) {
                            return objHandleStatusErrorRetryTransportFailure;
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    aVar3.u((Object) null);
                    throw th;
                }
            case 4:
                ResultKt.throwOnFailure(objIssuePickupMaterialInternal);
                return RetryLoopAction.STOP;
            case OppVnInitErrorType.VN_FM_MODULE_ERROR /* 5 */:
            case OppVnInitErrorType.JWT_TOKEN /* 6 */:
                ResultKt.throwOnFailure(objIssuePickupMaterialInternal);
                return objIssuePickupMaterialInternal;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final double resolveBarcodeWidthRatio(String content) {
        if (this.lastScreenWidthDp <= 0.0d) {
            return 0.75d;
        }
        Double dValueOf = Double.valueOf(this.lastMilPerPoint);
        if (dValueOf.doubleValue() <= 0.0d) {
            dValueOf = null;
        }
        return WasabiQRDensity.INSTANCE.resolveBarcodeWidthRatio(content, this.lastScreenWidthDp, dValueOf != null ? dValueOf.doubleValue() : 6.15d);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Pair<String, String> resolvePickupMaterialErrorCopy(PickupMaterialError error) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[error.ordinal()]) {
            case 1:
                return TuplesKt.to(this.copyProvider.getWasabiFoodPodInventoryTitle(), this.copyProvider.getWasabiFoodPodInventoryBody());
            case 2:
                return TuplesKt.to(this.copyProvider.getWasabiFoodPodMaintenanceTitle(), this.copyProvider.getWasabiFoodPodMaintenanceBody());
            case OppVnInitErrorType.VN_CORE_MODULE_ERROR /* 3 */:
            case 4:
            case OppVnInitErrorType.VN_FM_MODULE_ERROR /* 5 */:
            case OppVnInitErrorType.JWT_TOKEN /* 6 */:
                return TuplesKt.to(this.copyProvider.getWasabiFoodPodCommunicationsTitle(), this.copyProvider.getWasabiFoodPodCommunicationsBody());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final RetryOrderContext resolveRetryOrderContext() {
        String orderVnId = ((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderVnId();
        String locationId = ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId();
        if (StringsKt.isBlank(orderVnId) || StringsKt.isBlank(locationId)) {
            return null;
        }
        return new RetryOrderContext(orderVnId, locationId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object restoreInlineErrorAfterRetryAttempt(PickupMaterialError pickupMaterialError, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        Object value;
        Pair<String, String> pairResolvePickupMaterialErrorCopy = resolvePickupMaterialErrorCopy(pickupMaterialError);
        VendedOrderDetailsUiState vendedOrderDetailsUiStateWithButtonFlags = withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) this._uiState.getValue(), null, null, null, null, new GetPickupMaterialState.Failure(pickupMaterialError), null, null, false, false, 0, 0.0d, FoodPodInlinePanelStyle.HIDDEN, false, (String) pairResolvePickupMaterialErrorCopy.getFirst(), (String) pairResolvePickupMaterialErrorCopy.getSecond(), DenySurface.STATUS_FULL_PAGE, false, false, false, 0, false, false, 4134415, null));
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, vendedOrderDetailsUiStateWithButtonFlags));
        Object objEmit = this._events.emit(new VendedOrderDetailsEvent.AutomaticRetryFailed((String) pairResolvePickupMaterialErrorCopy.getFirst(), (String) pairResolvePickupMaterialErrorCopy.getSecond(), vendedOrderDetailsUiStateWithButtonFlags.getShowCancelButton()), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0100 -> B:44:0x0107). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0123 -> B:49:0x0125). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object runStatusErrorRetryLoop(com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError r17, com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.PickupMaterialBackoffPolicy r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel.runStatusErrorRetryLoop(com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError, com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.PickupMaterialBackoffPolicy, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showAutomaticRetryLoading(Continuation<? super Unit> continuation) {
        Object value;
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, null, null, null, GetPickupMaterialState.Loading.INSTANCE, null, null, true, false, 0, 0.0d, FoodPodInlinePanelStyle.PURPLE_LOADING, false, null, null, null, false, false, false, 0, false, false, 4167183, null))));
        Object objEmit = this._events.emit(VendedOrderDetailsEvent.AutomaticRetryLoading.INSTANCE, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    private final String snapshotUiState(VendedOrderDetailsUiState state) {
        FoodPodInlinePanelStyle panelStyle = state.getPanelStyle();
        boolean zIsLoading = state.isLoading();
        GetPickupMaterialState materialState = state.getMaterialState();
        String inlineErrorTitle = state.getInlineErrorTitle();
        return "visiblePanel=" + panelStyle + " loading=" + zIsLoading + " material=" + materialState + " inlineTitle=" + (inlineErrorTitle != null ? StringsKt.take(inlineErrorTitle, 24) : null) + " qr=" + (state.getQrPayload() != null) + " orderState=" + state.getOrderState() + " orderId=" + StringsKt.takeLast(state.getOrderVnId(), 8);
    }

    public static /* synthetic */ void startQrRefreshLoop$default(VendedOrderDetailsViewModel vendedOrderDetailsViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        vendedOrderDetailsViewModel.startQrRefreshLoop(z);
    }

    private final void startStatusErrorRetryLoop(PickupMaterialError error) {
        PickupMaterialBackoffPolicy pickupMaterialBackoffPolicyPolicyForError = this.adaptiveBackoffExecutor.policyForError(error);
        if (pickupMaterialBackoffPolicyPolicyForError == PickupMaterialBackoffPolicy.NONE) {
            return;
        }
        stopStatusErrorRetryLoop();
        this.statusErrorRetryJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00831(error, pickupMaterialBackoffPolicyPolicyForError, null), 3, (Object) null);
    }

    private final void stopPickupOperationsForTerminalOrderState(int orderState) {
        WasabiFoodPodDebugLog.event("orderContext.terminalStop", "orderState=" + orderState + " " + snapshotUiState((VendedOrderDetailsUiState) this._uiState.getValue()));
        stopStatusErrorRetryLoop();
        stopQrRefreshLoop();
        f2 f2Var = this.loadBarcodeJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.loadBarcodeJob = null;
        this.statusErrorRetryCount = 0;
        resetToPreQrIdle();
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00841(orderState, null), 3, (Object) null);
    }

    private final void stopStatusErrorRetryLoop() {
        f2 f2Var = this.statusErrorRetryJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.statusErrorRetryJob = null;
    }

    private final void trackReadinessError(WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult podReadinessResult, WasabiFoodPodAnalyticsUseCase.AvErrorScreenType errorScreenType, WasabiFoodPodAnalyticsUseCase.AvTrigger trigger) {
        this.wasabiFoodPodAnalyticsUseCase.trackActionAvPodReadinessResult(((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderVnId(), ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId(), this.facilityName, podReadinessResult, trigger);
        this.wasabiFoodPodAnalyticsUseCase.trackActionAvErrorScreenShown(((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderVnId(), ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId(), this.facilityName, errorScreenType, trigger, ((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderState());
    }

    private final void trackRefreshError(String orderId, String locationId, WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult barcodeRefreshResult, WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult podReadinessResult) {
        this.wasabiFoodPodAnalyticsUseCase.trackActionAvBarcodeRefreshResult(orderId, locationId, this.facilityName, barcodeRefreshResult);
        this.wasabiFoodPodAnalyticsUseCase.trackActionAvPodReadinessResult(orderId, locationId, this.facilityName, podReadinessResult, WasabiFoodPodAnalyticsUseCase.AvTrigger.TTL_REFRESH);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void trackStatusErrorRetryDeny(PickupMaterialError error) throws NoWhenBranchMatchedException {
        WasabiFoodPodAnalyticsUseCase wasabiFoodPodAnalyticsUseCase = this.wasabiFoodPodAnalyticsUseCase;
        String orderVnId = ((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderVnId();
        String locationId = ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId();
        String str = this.facilityName;
        WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult podReadinessResult = WasabiAnalyticsExtKt.toPodReadinessResult(error);
        WasabiFoodPodAnalyticsUseCase.AvTrigger avTrigger = WasabiFoodPodAnalyticsUseCase.AvTrigger.RETRY;
        wasabiFoodPodAnalyticsUseCase.trackActionAvPodReadinessResult(orderVnId, locationId, str, podReadinessResult, avTrigger);
        this.wasabiFoodPodAnalyticsUseCase.trackActionAvErrorScreenShown(((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderVnId(), ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId(), this.facilityName, WasabiAnalyticsExtKt.toErrorScreenType(error), avTrigger, ((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object validateGeofenceForRetry(PickupMaterialError pickupMaterialError, int i, Continuation<? super Boolean> continuation) {
        C00851 c00851;
        if (continuation instanceof C00851) {
            c00851 = (C00851) continuation;
            int i2 = c00851.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00851.label = i2 - Integer.MIN_VALUE;
            } else {
                c00851 = new C00851(continuation);
            }
        } else {
            c00851 = new C00851(continuation);
        }
        Object objValidateGuestLocationForAutomaticRetry = c00851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c00851.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objValidateGuestLocationForAutomaticRetry);
            WasabiFoodPodGeofenceGate wasabiFoodPodGeofenceGate = this.geofenceGate;
            c00851.L$0 = SpillingKt.nullOutSpilledVariable(pickupMaterialError);
            c00851.I$0 = i;
            c00851.label = 1;
            objValidateGuestLocationForAutomaticRetry = wasabiFoodPodGeofenceGate.validateGuestLocationForAutomaticRetry(c00851);
            if (objValidateGuestLocationForAutomaticRetry == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objValidateGuestLocationForAutomaticRetry);
        }
        return ((Boolean) objValidateGuestLocationForAutomaticRetry).booleanValue() ? Boxing.boxBoolean(true) : Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VendedOrderDetailsUiState withButtonFlags(VendedOrderDetailsUiState vendedOrderDetailsUiState) {
        boolean z;
        boolean zErrorIsCancellable = false;
        boolean z2 = (vendedOrderDetailsUiState.getMaterialState() instanceof GetPickupMaterialState.Idle) && vendedOrderDetailsUiState.getOrderState() == 1 && vendedOrderDetailsUiState.getArrivalWindowActive() && vendedOrderDetailsUiState.getInlineErrorTitle() == null && vendedOrderDetailsUiState.getQrPayload() == null;
        GetPickupMaterialState materialState = vendedOrderDetailsUiState.getMaterialState();
        if (!(materialState instanceof GetPickupMaterialState.Failure)) {
            if ((materialState instanceof GetPickupMaterialState.Idle) && vendedOrderDetailsUiState.getOrderCancellable() && vendedOrderDetailsUiState.getInlineErrorTitle() == null) {
                z = true;
            }
            return VendedOrderDetailsUiState.copy$default(vendedOrderDetailsUiState, null, null, null, null, null, null, null, false, false, 0, 0.0d, null, false, null, null, null, z2, z2, z, 0, false, false, 3735551, null);
        }
        zErrorIsCancellable = errorIsCancellable(((GetPickupMaterialState.Failure) materialState).getError());
        z = zErrorIsCancellable;
        return VendedOrderDetailsUiState.copy$default(vendedOrderDetailsUiState, null, null, null, null, null, null, null, false, false, 0, 0.0d, null, false, null, null, null, z2, z2, z, 0, false, false, 3735551, null);
    }

    public final void clearReturnGeofenceRequired() {
        this.returnGeofenceRequiredOnNextAppear = false;
    }

    public final boolean consumeReturnGeofenceRequired() {
        if (!this.returnGeofenceRequiredOnNextAppear) {
            return false;
        }
        this.returnGeofenceRequiredOnNextAppear = false;
        return true;
    }

    @NotNull
    public final h0<VendedOrderDetailsEvent> getEvents() {
        return this.events;
    }

    @NotNull
    public final StateFlow<VendedOrderDetailsUiState> getUiState() {
        return this.uiState;
    }

    public final void init(@NotNull WasabiFoodPodPickupArgs args) {
        Object value;
        Intrinsics.checkNotNullParameter(args, "args");
        applyArgs(args);
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, args.getInstruction(), null, null, GetPickupMaterialState.Idle.INSTANCE, null, null, false, false, 0, 0.75d, FoodPodInlinePanelStyle.DARK_QR, false, null, null, DenySurface.NONE, false, false, false, 0, false, false, 4128781, null))));
        initializeRecorder(args);
    }

    public final void initLoadingPanel(@NotNull WasabiFoodPodPickupArgs args) {
        Object value;
        Intrinsics.checkNotNullParameter(args, "args");
        applyArgs(args);
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, args.getInstruction(), null, null, GetPickupMaterialState.Loading.INSTANCE, null, null, true, false, 0, 0.75d, FoodPodInlinePanelStyle.PURPLE_LOADING, false, null, null, DenySurface.NONE, false, false, false, 0, false, false, 4128781, null))));
        initializeRecorder(args);
    }

    public final void initWithInitialQrData(@NotNull WasabiFoodPodPickupArgs args, @NotNull FoodPodPickupQrData initialData) {
        Object value;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(initialData, "initialData");
        applyArgs(args);
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, args.getInstruction(), null, null, GetPickupMaterialState.Success.INSTANCE, initialData.getQrCodeData(), null, false, false, initialData.getRefreshIntervalSeconds(), resolveBarcodeWidthRatio(initialData.getQrCodeData()), FoodPodInlinePanelStyle.DARK_QR, false, null, null, DenySurface.NONE, false, false, false, 0, false, false, 4128781, null))));
        initializeRecorder(args);
        encodeIfReady();
    }

    public final boolean isMaterialFailureActive() {
        return ((VendedOrderDetailsUiState) this._uiState.getValue()).getMaterialState() instanceof GetPickupMaterialState.Failure;
    }

    public final boolean isStandardOrderErrorActive() {
        return ((VendedOrderDetailsUiState) this._uiState.getValue()).getMaterialState() instanceof GetPickupMaterialState.StandardOrderError;
    }

    public final void loadBarcode() {
        if (((VendedOrderDetailsUiState) this._uiState.getValue()).getMaterialState() instanceof GetPickupMaterialState.StandardOrderError) {
            WasabiFoodPodDebugLog.event(LOAD_BARCODE_SKIP, "standardOrderError " + snapshotUiState((VendedOrderDetailsUiState) this._uiState.getValue()));
            return;
        }
        String orderVnId = ((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderVnId();
        String locationId = ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId();
        if (StringsKt.isBlank(orderVnId) || StringsKt.isBlank(locationId)) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00771(null), 3, (Object) null);
            return;
        }
        if (!isActiveFoodPodPickupOrderState(((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderState())) {
            WasabiFoodPodDebugLog.event(LOAD_BARCODE_SKIP, "terminalOrderState=" + ((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderState() + " orderId=" + orderVnId);
            stopStatusErrorRetryLoop();
            return;
        }
        f2 f2Var = this.loadBarcodeJob;
        if (f2Var != null && f2Var.isActive()) {
            WasabiFoodPodDebugLog.event(LOAD_BARCODE_SKIP, "jobActive orderId=" + orderVnId + " " + snapshotUiState((VendedOrderDetailsUiState) this._uiState.getValue()));
            return;
        }
        stopStatusErrorRetryLoop();
        WasabiFoodPodDebugLog.event("loadBarcode.start", "orderId=" + orderVnId + " locationId=" + locationId + " " + snapshotUiState((VendedOrderDetailsUiState) this._uiState.getValue()));
        this.loadBarcodeJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00782(orderVnId, locationId, null), 3, (Object) null);
    }

    public final void markReturnGeofenceRequiredOnNextAppear() {
        this.returnGeofenceRequiredOnNextAppear = true;
    }

    public final void onAppear(int orderState) {
        f2 f2Var;
        f2 f2Var2;
        f2 f2Var3;
        Object value;
        if (orderState != 2) {
            return;
        }
        VendedOrderDetailsUiState vendedOrderDetailsUiState = (VendedOrderDetailsUiState) this._uiState.getValue();
        if (StringsKt.isBlank(vendedOrderDetailsUiState.getOrderVnId()) || StringsKt.isBlank(vendedOrderDetailsUiState.getLocationId())) {
            return;
        }
        if (vendedOrderDetailsUiState.getMaterialState() instanceof GetPickupMaterialState.Failure) {
            WasabiFoodPodDebugLog.event(ON_APPEAR_SKIP, "materialFailure orderState=" + orderState + " " + snapshotUiState(vendedOrderDetailsUiState));
            return;
        }
        if (vendedOrderDetailsUiState.getMaterialState() instanceof GetPickupMaterialState.StandardOrderError) {
            WasabiFoodPodDebugLog.event(ON_APPEAR_SKIP, "standardOrderError orderState=" + orderState + " " + snapshotUiState(vendedOrderDetailsUiState));
            return;
        }
        if (vendedOrderDetailsUiState.isLoading() && (((f2Var2 = this.loadBarcodeJob) == null || !f2Var2.isActive()) && ((f2Var3 = this.refreshJob) == null || !f2Var3.isActive()))) {
            WasabiFoodPodDebugLog.event("onAppear.clearStaleLoading", "orderState=" + orderState + " " + snapshotUiState(vendedOrderDetailsUiState));
            d0<VendedOrderDetailsUiState> d0Var = this._uiState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, null, null, null, GetPickupMaterialState.Idle.INSTANCE, null, null, false, false, 0, 0.0d, null, false, null, null, null, false, false, false, 0, false, false, 4194159, null)));
            loadBarcode();
            return;
        }
        if ((vendedOrderDetailsUiState.getMaterialState() instanceof GetPickupMaterialState.Idle) && vendedOrderDetailsUiState.getQrPayload() == null && !vendedOrderDetailsUiState.isLoading()) {
            WasabiFoodPodDebugLog.event("onAppear.loadBarcode", "orderState=" + orderState + " " + snapshotUiState(vendedOrderDetailsUiState));
            loadBarcode();
            return;
        }
        if (vendedOrderDetailsUiState.getQrPayload() == null || vendedOrderDetailsUiState.getRefreshIntervalSeconds() <= 0 || ((f2Var = this.refreshJob) != null && f2Var.isActive())) {
            WasabiFoodPodDebugLog.event(ON_APPEAR_SKIP, "orderState=" + orderState + " " + snapshotUiState(vendedOrderDetailsUiState));
            return;
        }
        WasabiFoodPodDebugLog.event("onAppear.restartRefreshLoop", "orderState=" + orderState + " " + snapshotUiState(vendedOrderDetailsUiState));
        startQrRefreshLoop(true);
    }

    public final void onCancelTapped() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00791(null), 3, (Object) null);
    }

    protected void onCleared() {
        onDisappear();
        f2 f2Var = this.encodeJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        super.onCleared();
    }

    public final void onDisappear() {
        WasabiFoodPodDebugLog.event("onDisappear", snapshotUiState((VendedOrderDetailsUiState) this._uiState.getValue()));
        if (((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderState() == 2) {
            markReturnGeofenceRequiredOnNextAppear();
        }
        stopQrRefreshLoop();
        stopStatusErrorRetryLoop();
        f2 f2Var = this.loadBarcodeJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.loadBarcodeJob = null;
    }

    public final void onQrViewportSizePx(int sizePx) {
        this.lastViewportPx = sizePx;
        encodeIfReady();
    }

    public final void onScreenMetrics(float screenWidthDp, double milPerPoint) {
        Object value;
        this.lastScreenWidthDp = screenWidthDp;
        this.lastMilPerPoint = milPerPoint;
        String qrPayload = ((VendedOrderDetailsUiState) this._uiState.getValue()).getQrPayload();
        if (qrPayload != null) {
            double dResolveBarcodeWidthRatio = resolveBarcodeWidthRatio(qrPayload);
            if (dResolveBarcodeWidthRatio == ((VendedOrderDetailsUiState) this._uiState.getValue()).getBarcodeWidthRatio()) {
                return;
            }
            d0<VendedOrderDetailsUiState> d0Var = this._uiState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, null, null, null, null, null, null, false, false, 0, dResolveBarcodeWidthRatio, null, false, null, null, null, false, false, false, 0, false, false, 4193279, null)));
        }
    }

    public final void resetToPreQrIdle() {
        Object value;
        WasabiFoodPodDebugLog.event("resetToPreQrIdle", snapshotUiState((VendedOrderDetailsUiState) this._uiState.getValue()));
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, withButtonFlags(VendedOrderDetailsUiState.copy$default((VendedOrderDetailsUiState) value, null, null, null, null, GetPickupMaterialState.Idle.INSTANCE, null, null, false, false, 0, 0.0d, FoodPodInlinePanelStyle.HIDDEN, false, null, null, DenySurface.NONE, false, false, false, 0, false, false, 4130319, null))));
    }

    public final void setGeofenceGate(@Nullable WasabiFoodPodGeofenceGate gate) {
        if (gate == null) {
            gate = WasabiFoodPodGeofenceGate.INSTANCE.getPASS_THROUGH();
        }
        this.geofenceGate = gate;
    }

    public final void startQrRefreshLoop(boolean skipInitialFetch) {
        String orderVnId = ((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderVnId();
        String locationId = ((VendedOrderDetailsUiState) this._uiState.getValue()).getLocationId();
        if (StringsKt.isBlank(orderVnId) || StringsKt.isBlank(locationId)) {
            return;
        }
        stopQrRefreshLoop();
        this.refreshJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00821(skipInitialFetch, this, orderVnId, locationId, null), 3, (Object) null);
    }

    public final void stopQrRefreshLoop() {
        f2 f2Var = this.refreshJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.refreshJob = null;
    }

    public final void updateOrderContext(@NotNull String orderVnId, @NotNull String locationId, int orderState, boolean arrivalWindowActive, boolean orderCancellable) {
        int i;
        String str = orderVnId;
        Intrinsics.checkNotNullParameter(str, "orderVnId");
        String str2 = locationId;
        Intrinsics.checkNotNullParameter(str2, "locationId");
        int orderState2 = ((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderState();
        d0<VendedOrderDetailsUiState> d0Var = this._uiState;
        while (true) {
            Object value = d0Var.getValue();
            i = orderState2;
            VendedOrderDetailsUiState vendedOrderDetailsUiState = (VendedOrderDetailsUiState) value;
            d0<VendedOrderDetailsUiState> d0Var2 = d0Var;
            if (d0Var2.b(value, withButtonFlags(VendedOrderDetailsUiState.copy$default(vendedOrderDetailsUiState, null, null, StringsKt.isBlank(str) ? vendedOrderDetailsUiState.getOrderVnId() : str, StringsKt.isBlank(str2) ? vendedOrderDetailsUiState.getLocationId() : str2, null, null, null, false, false, 0, 0.0d, null, false, null, null, null, false, false, false, orderState, arrivalWindowActive, orderCancellable, 524275, null)))) {
                break;
            }
            str = orderVnId;
            str2 = locationId;
            d0Var = d0Var2;
            orderState2 = i;
        }
        if (isActiveFoodPodPickupOrderState(orderState)) {
            return;
        }
        if (isActiveFoodPodPickupOrderState(i) || hasActivePickupWork()) {
            stopPickupOperationsForTerminalOrderState(orderState);
        }
    }
}
