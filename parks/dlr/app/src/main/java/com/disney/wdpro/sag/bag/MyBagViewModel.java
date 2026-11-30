package com.disney.wdpro.sag.bag;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.analytics.FnbCommonsAnalyticsModel;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.adapter.DvicBannerDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.FooterProp65WarningDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.bag.factory.MyBagViewModelFactory;
import com.disney.wdpro.sag.checkout.CheckoutViewModel;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.common.domain.usecase.IsTutorialAlreadySeenUseCase;
import com.disney.wdpro.sag.common.ext.BagItemsExtKt;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.common.ext.SessionExtKt;
import com.disney.wdpro.sag.data.configuration.ScanAndGoConfiguration;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.ServiceError;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.DviBannerPage;
import com.disney.wdpro.sag.data.service.model.DvicBannerContent;
import com.disney.wdpro.sag.data.service.model.Prop65Warning;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelperErrorDesc;
import com.disney.wdpro.service.model.ProfileEnvironment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 Þ\u00012\u00020\u0001:\u0010ß\u0001à\u0001á\u0001â\u0001ã\u0001ä\u0001Þ\u0001å\u0001B\u0089\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020$2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u00020$2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u00020$2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0002¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020804H\u0002¢\u0006\u0004\b9\u00107J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020:04H\u0002¢\u0006\u0004\b;\u00107J\u001f\u0010>\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b@\u0010?J\u000f\u0010A\u001a\u00020$H\u0002¢\u0006\u0004\bA\u0010&J\u000f\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020$H\u0002¢\u0006\u0004\bE\u0010&J\u001d\u0010H\u001a\u00020$2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020$0FH\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bK\u0010LJ'\u0010P\u001a\u00020B2\u0006\u0010N\u001a\u00020M2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020M\u0018\u000104H\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020$H\u0002¢\u0006\u0004\bR\u0010&J\u000f\u0010S\u001a\u00020BH\u0002¢\u0006\u0004\bS\u0010DJ\u0017\u0010V\u001a\u00020$2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ\u001b\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0XH\u0002¢\u0006\u0004\bY\u0010ZJ\u001d\u0010\\\u001a\u00020,2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020,04H\u0002¢\u0006\u0004\b\\\u0010]J#\u0010^\u001a\b\u0012\u0004\u0012\u00020,042\f\u0010[\u001a\b\u0012\u0004\u0012\u00020,04H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010b\u001a\u00020,2\u0006\u0010a\u001a\u00020`H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020$2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010h\u001a\u0004\u0018\u00010g*\u0004\u0018\u00010fH\u0002¢\u0006\u0004\bh\u0010iJ1\u0010l\u001a\u00020$2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\b\u0002\u0010j\u001a\u00020'2\b\b\u0002\u0010k\u001a\u00020'¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020$¢\u0006\u0004\bn\u0010&J\u0015\u0010q\u001a\u00020$2\u0006\u0010p\u001a\u00020o¢\u0006\u0004\bq\u0010rJ\r\u0010s\u001a\u00020B¢\u0006\u0004\bs\u0010DJ\r\u0010t\u001a\u00020$¢\u0006\u0004\bt\u0010&J\u0017\u0010w\u001a\u00020B2\u0006\u0010v\u001a\u00020uH\u0007¢\u0006\u0004\bw\u0010xJ\u0015\u0010{\u001a\u00020$2\u0006\u0010z\u001a\u00020y¢\u0006\u0004\b{\u0010|J\u0015\u0010~\u001a\u00020B2\u0006\u0010}\u001a\u00020M¢\u0006\u0004\b~\u0010\u007fJ!\u0010\u0081\u0001\u001a\u00020$2\u0006\u0010}\u001a\u00020M2\u0007\u0010\u0080\u0001\u001a\u00020`¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\"\u0010\u0085\u0001\u001a\u00020$2\u0006\u0010}\u001a\u00020M2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001b\u0010\u0088\u0001\u001a\u00020B2\t\b\u0002\u0010\u0087\u0001\u001a\u00020'¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001e\u0010\u008b\u0001\u001a\u00020$2\u000b\b\u0002\u0010\u008a\u0001\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0005\b\u008b\u0001\u0010/J\u000f\u0010\u008c\u0001\u001a\u00020$¢\u0006\u0005\b\u008c\u0001\u0010&J\u000f\u0010\u008d\u0001\u001a\u00020$¢\u0006\u0005\b\u008d\u0001\u0010&J\u000f\u0010\u008e\u0001\u001a\u00020$¢\u0006\u0005\b\u008e\u0001\u0010&J\u000f\u0010\u008f\u0001\u001a\u00020B¢\u0006\u0005\b\u008f\u0001\u0010DJ\u001b\u0010\u0091\u0001\u001a\u00020B2\t\b\u0002\u0010\u0090\u0001\u001a\u00020'¢\u0006\u0006\b\u0091\u0001\u0010\u0089\u0001J8\u0010\u0094\u0001\u001a\u00020B2\u0007\u0010\u0092\u0001\u001a\u00020,2\u0011\b\u0002\u0010\u0093\u0001\u001a\n\u0012\u0004\u0012\u00020,\u0018\u0001042\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J'\u0010\u0098\u0001\u001a\u00020B2\b\u0010\u0096\u0001\u001a\u00030\u0083\u00012\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010,¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0010\u0010\u009a\u0001\u001a\u00020,¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\"\u0010\u009c\u0001\u001a\u00020$2\u0006\u0010=\u001a\u00020<2\u0006\u0010)\u001a\u00020'H\u0007¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u000f\u0010\u009e\u0001\u001a\u00020$¢\u0006\u0005\b\u009e\u0001\u0010&J\u000f\u0010\u009f\u0001\u001a\u00020$¢\u0006\u0005\b\u009f\u0001\u0010&J\u000f\u0010 \u0001\u001a\u00020$¢\u0006\u0005\b \u0001\u0010&J\u000f\u0010¡\u0001\u001a\u00020$¢\u0006\u0005\b¡\u0001\u0010&J*\u0010¦\u0001\u001a\u00020$2\u000e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020,0¢\u00012\b\u0010¥\u0001\u001a\u00030¤\u0001¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u000f\u0010¨\u0001\u001a\u00020$¢\u0006\u0005\b¨\u0001\u0010&J\u000f\u0010©\u0001\u001a\u00020$¢\u0006\u0005\b©\u0001\u0010&J\u000f\u0010ª\u0001\u001a\u00020$¢\u0006\u0005\bª\u0001\u0010&J\u000f\u0010«\u0001\u001a\u00020$¢\u0006\u0005\b«\u0001\u0010&J\u000f\u0010¬\u0001\u001a\u00020$¢\u0006\u0005\b¬\u0001\u0010&J\u000f\u0010\u00ad\u0001\u001a\u00020$¢\u0006\u0005\b\u00ad\u0001\u0010&J\u000f\u0010®\u0001\u001a\u00020$¢\u0006\u0005\b®\u0001\u0010&J\u000f\u0010¯\u0001\u001a\u00020$¢\u0006\u0005\b¯\u0001\u0010&R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010°\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010±\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010²\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010³\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010´\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010µ\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010¶\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010·\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010¸\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010¹\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010º\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010»\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010¼\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010½\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010¾\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010¿\u0001R\u001f\u0010Â\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u001f\u0010Æ\u0001\u001a\n\u0012\u0005\u0012\u00030Å\u00010Ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R)\u0010[\u001a\u0014\u0012\u0004\u0012\u00020,0È\u0001j\t\u0012\u0004\u0012\u00020,`É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b[\u0010Ê\u0001R\u0019\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b=\u0010Ë\u0001R\u0019\u0010Ì\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010Î\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Í\u0001R0\u0010Ï\u0001\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\bÏ\u0001\u0010Í\u0001\u0012\u0005\bÔ\u0001\u0010&\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R!\u0010\u0093\u0001\u001a\n\u0012\u0004\u0012\u00020,\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010Õ\u0001R\u0019\u0010Ö\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010Í\u0001R\u0019\u0010×\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Í\u0001R\u001c\u0010Û\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010Ø\u00018F¢\u0006\b\u001a\u0006\bÙ\u0001\u0010Ú\u0001R\u001c\u0010Ý\u0001\u001a\n\u0012\u0005\u0012\u00030Å\u00010Ø\u00018F¢\u0006\b\u001a\u0006\bÜ\u0001\u0010Ú\u0001¨\u0006æ\u0001"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/sag/bag/factory/MyBagViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoStoresRepository;", "storesRepository", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "analyticsHelper", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "shoppingBagRepository", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "crashHelper", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "scanAndGoConfiguration", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "scannerEventRecorder", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;", "checkoutEventRecorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "eventRecorderResourceWrapper", "Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;", "isTutorialAlreadySeenUseCase", "<init>", "(Lcom/disney/wdpro/sag/ScanAndGoSession;Lcom/disney/wdpro/sag/bag/factory/MyBagViewModelFactory;Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoStoresRepository;Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;Lyn/l;Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;)V", "", "showFarAwaySomethingWentWrongScreen", "()V", "", "isQRcode", "locationPermissionGranted", "validateGeolocationToggle", "(ZZ)V", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "scannerAddItemSuccessEvent", "(Ljava/lang/String;)V", "", "throwable", "scannerAddItemFailureEvent", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "getGeolocationCoordinatesToValidate", "()Ljava/util/List;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "getContentOverridesForCheckoutGeolocationValidator", "Lcom/disney/wdpro/fnb/commons/analytics/FnbCommonsAnalyticsModel;", "getAnalyticsForGeolocationValidator", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "storeSettings", "skipQRCodeGeolocationValidation", "(ZLcom/disney/wdpro/sag/data/service/model/StoreSettings;)Z", "skipQRCodeGeolocationValidationForCheckout", "navigateToScannerOrCheckStoredCart", "Lkotlinx/coroutines/f2;", "checkForStoredCart", "()Lkotlinx/coroutines/f2;", "showRestoredCart", "Lkotlin/Function0;", "onRetry", "showRestoredCartError", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "getDisneyVisaDisclaimerState", "()Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "itemToRemove", "items", "removeItemFromBagAndRefresh", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;Ljava/util/List;)Lkotlinx/coroutines/f2;", "refreshCartSessionWithNewSkus", "validateStoreStatus", "Lcom/disney/wdpro/sag/data/model/BagItem;", "bagItem", "trackNewRelicContentError", "(Lcom/disney/wdpro/sag/data/model/BagItem;)V", "", "warningsIndicatorForItem", "()Ljava/util/Map;", "prop65Warnings", "prop65WarningsAsteriskWithSeparator", "(Ljava/util/List;)Ljava/lang/String;", "createAsteriskList", "(Ljava/util/List;)Ljava/util/List;", "", "count", "createAsteriskString", "(I)Ljava/lang/String;", "handleGetItemError", "(Ljava/lang/Throwable;)V", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;", "toDaModel", "(Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;)Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;", "isFromPriceCheck", "navigateDirectlyToScanner", "startFlow", "(ZZZZ)V", "validatePassToCheckout", "Landroidx/activity/result/ActivityResult;", "activityResult", "onCheckoutLocationValidatorResult", "(Landroidx/activity/result/ActivityResult;)V", "restoreCart", "openAppSettings", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "cartItem", "addItemToCart", "(Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "newCartSession", "updateCartSession", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;)V", ScanAndGoApiPathConstants.PATH_ITEM, "removeBagItem", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;)Lkotlinx/coroutines/f2;", "newQuantity", "onChangeQuantityItem", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;I)V", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$AnalyticsStatesAndActions;", "analyticsAction", "onAnalyticsSwipeableBagItem", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;Lcom/disney/wdpro/sag/bag/MyBagViewModel$AnalyticsStatesAndActions;)V", "itemWasRemoved", "clearBag", "(Z)Lkotlinx/coroutines/f2;", "newSkuItem", "fetchCartSession", "checkFeesDisclaimerVisibility", "keepBag", "notKeepingBag", "openScannerRequested", "dismissFlow", "checkCartEmpty", "facilityId", "externalSkus", "setSelectedStore", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/sag/data/service/model/StoreSettings;)Lkotlinx/coroutines/f2;", "analytic", "alertMessage", "handleAnalytics", "(Lcom/disney/wdpro/sag/bag/MyBagViewModel$AnalyticsStatesAndActions;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "getEnvironment", "()Ljava/lang/String;", "validateGeoLocation", "(Lcom/disney/wdpro/sag/data/service/model/StoreSettings;Z)V", "showLocationServiceDisabled", "showLocationPermissionsAreDenied", "showCameraPermissionsAreDenied", "showPrivacySettingsMessage", "", "permissions", "", "grantResults", "showEnableLocationMessage", "([Ljava/lang/String;[I)V", "updateProp65WarningsSection", "trackActionViewTutorial", "openDiscountsFaqLink", "checkForDvicBannerEligibility", "restoreCartIfNotEmpty", "recordDisplaySecondarySignInBegin", "recordDisplaySecondarySignInSuccess", "recordDisplaySecondarySignInFailure", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "Lcom/disney/wdpro/sag/bag/factory/MyBagViewModelFactory;", "Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoStoresRepository;", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "Lyn/l;", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "bagStatesMutableLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "bagEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "isQrCode", "Z", "dvicContentRequested", "refreshCartWhenRestore", "getRefreshCartWhenRestore", "()Z", "setRefreshCartWhenRestore", "(Z)V", "getRefreshCartWhenRestore$annotations", "Ljava/util/List;", "byPassGeolocationValidationForCheckout", "isPriceCheck", "Landroidx/lifecycle/m0;", "getBagStatesLiveData", "()Landroidx/lifecycle/m0;", "bagStatesLiveData", "getBagEventsLiveData", "bagEventsLiveData", "Companion", "EmptyCopyModel", "RestoredCartCopyModel", "LeaveCopyModel", "BagCheckoutModel", "BagStates", "BagEvents", "AnalyticsStatesAndActions", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyBagViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyBagViewModel.kt\ncom/disney/wdpro/sag/bag/MyBagViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1330:1\n1#2:1331\n774#3:1332\n865#3,2:1333\n1869#3:1335\n1869#3,2:1336\n1870#3:1338\n774#3:1339\n865#3,2:1340\n1869#3,2:1342\n774#3:1344\n865#3,2:1345\n1573#3:1347\n1604#3,4:1348\n1869#3,2:1352\n1563#3:1354\n1634#3,3:1355\n*S KotlinDebug\n*F\n+ 1 MyBagViewModel.kt\ncom/disney/wdpro/sag/bag/MyBagViewModel\n*L\n982#1:1332\n982#1:1333,2\n982#1:1335\n983#1:1336,2\n982#1:1338\n993#1:1339\n993#1:1340,2\n993#1:1342,2\n999#1:1344\n999#1:1345,2\n999#1:1347\n999#1:1348,4\n1016#1:1352,2\n1039#1:1354\n1039#1:1355,3\n*E\n"})
public final class MyBagViewModel extends r1 {

    @NotNull
    private static final String ASTERISK = "*";

    @NotNull
    private static final String ERROR_STORE_NOT_SELECTED = "Store not selected";
    public static final int MINIMUM_DISTANCE_IN_METERS = 150;

    @NotNull
    private final ScanAndGoAnalyticsHelper analyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<BagEvents> bagEventsMutableLiveData;

    @NotNull
    private final r0<BagStates> bagStatesMutableLiveData;
    private boolean byPassGeolocationValidationForCheckout;

    @NotNull
    private final MobileCheckoutCheckoutEventRecorder checkoutEventRecorder;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final ScanAndGoCrashHelper crashHelper;
    private boolean dvicContentRequested;

    @NotNull
    private final MobileCheckoutShoppingBagEventRecorder eventRecorder;

    @NotNull
    private final MobileCheckoutEventRecorderResourceWrapper eventRecorderResourceWrapper;

    @Nullable
    private List<String> externalSkus;

    @NotNull
    private final yn.l facilityRepository;
    private boolean isPriceCheck;
    private boolean isQrCode;

    @NotNull
    private final IsTutorialAlreadySeenUseCase isTutorialAlreadySeenUseCase;

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;

    @NotNull
    private final ProfileEnvironment profileEnvironment;

    @NotNull
    private ArrayList<String> prop65Warnings;
    private boolean refreshCartWhenRestore;

    @NotNull
    private final ScanAndGoConfiguration scanAndGoConfiguration;

    @NotNull
    private final MobileCheckoutScannerEventRecorder scannerEventRecorder;

    @NotNull
    private final ScanAndGoSession session;

    @NotNull
    private final ShoppingBagRepository shoppingBagRepository;

    @Nullable
    private StoreSettings storeSettings;

    @NotNull
    private final ScanAndGoStoresRepository storesRepository;

    @NotNull
    private final MyBagViewModelFactory viewModelFactory;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$AnalyticsStatesAndActions;", "", "<init>", "(Ljava/lang/String;I)V", "EMPTY_BAG_STATE", "OPEN_SCANNER", "MYBAG_WITH_ITEMS_STATE", "ACTION_CHECKOUT_CLICKED", "NOT_SO_FAST", "DISMISS", "CLOSE", "ENABLE_LOCATION_SERVICES", "DVIC_BANNER_CLICK", "BAG_ITEM_DIALOG_REMOVE_CONFIRM", "BAG_ITEM_DIALOG_REMOVE_CANCEL", "BAG_ITEM_REMOVE_FROM_SWIPE", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum AnalyticsStatesAndActions {
        EMPTY_BAG_STATE,
        OPEN_SCANNER,
        MYBAG_WITH_ITEMS_STATE,
        ACTION_CHECKOUT_CLICKED,
        NOT_SO_FAST,
        DISMISS,
        CLOSE,
        ENABLE_LOCATION_SERVICES,
        DVIC_BANNER_CLICK,
        BAG_ITEM_DIALOG_REMOVE_CONFIRM,
        BAG_ITEM_DIALOG_REMOVE_CANCEL,
        BAG_ITEM_REMOVE_FROM_SWIPE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AnalyticsStatesAndActions> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;", "", "checkout", "", "scanCTA", "subtotal", "whereIsMyDiscount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCheckout", "()Ljava/lang/String;", "getScanCTA", "getSubtotal", "getWhereIsMyDiscount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class BagCheckoutModel {
        public static final int $stable = 0;

        @NotNull
        private final String checkout;

        @NotNull
        private final String scanCTA;

        @NotNull
        private final String subtotal;

        @NotNull
        private final String whereIsMyDiscount;

        public BagCheckoutModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "checkout");
            Intrinsics.checkNotNullParameter(str2, "scanCTA");
            Intrinsics.checkNotNullParameter(str3, "subtotal");
            Intrinsics.checkNotNullParameter(str4, "whereIsMyDiscount");
            this.checkout = str;
            this.scanCTA = str2;
            this.subtotal = str3;
            this.whereIsMyDiscount = str4;
        }

        public static /* synthetic */ BagCheckoutModel copy$default(BagCheckoutModel bagCheckoutModel, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bagCheckoutModel.checkout;
            }
            if ((i & 2) != 0) {
                str2 = bagCheckoutModel.scanCTA;
            }
            if ((i & 4) != 0) {
                str3 = bagCheckoutModel.subtotal;
            }
            if ((i & 8) != 0) {
                str4 = bagCheckoutModel.whereIsMyDiscount;
            }
            return bagCheckoutModel.copy(str, str2, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCheckout() {
            return this.checkout;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScanCTA() {
            return this.scanCTA;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubtotal() {
            return this.subtotal;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getWhereIsMyDiscount() {
            return this.whereIsMyDiscount;
        }

        @NotNull
        public final BagCheckoutModel copy(@NotNull String checkout, @NotNull String scanCTA, @NotNull String subtotal, @NotNull String whereIsMyDiscount) {
            Intrinsics.checkNotNullParameter(checkout, "checkout");
            Intrinsics.checkNotNullParameter(scanCTA, "scanCTA");
            Intrinsics.checkNotNullParameter(subtotal, "subtotal");
            Intrinsics.checkNotNullParameter(whereIsMyDiscount, "whereIsMyDiscount");
            return new BagCheckoutModel(checkout, scanCTA, subtotal, whereIsMyDiscount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BagCheckoutModel)) {
                return false;
            }
            BagCheckoutModel bagCheckoutModel = (BagCheckoutModel) other;
            return Intrinsics.areEqual(this.checkout, bagCheckoutModel.checkout) && Intrinsics.areEqual(this.scanCTA, bagCheckoutModel.scanCTA) && Intrinsics.areEqual(this.subtotal, bagCheckoutModel.subtotal) && Intrinsics.areEqual(this.whereIsMyDiscount, bagCheckoutModel.whereIsMyDiscount);
        }

        @NotNull
        public final String getCheckout() {
            return this.checkout;
        }

        @NotNull
        public final String getScanCTA() {
            return this.scanCTA;
        }

        @NotNull
        public final String getSubtotal() {
            return this.subtotal;
        }

        @NotNull
        public final String getWhereIsMyDiscount() {
            return this.whereIsMyDiscount;
        }

        public int hashCode() {
            return (((((this.checkout.hashCode() * 31) + this.scanCTA.hashCode()) * 31) + this.subtotal.hashCode()) * 31) + this.whereIsMyDiscount.hashCode();
        }

        @NotNull
        public String toString() {
            return "BagCheckoutModel(checkout=" + this.checkout + ", scanCTA=" + this.scanCTA + ", subtotal=" + this.subtotal + ", whereIsMyDiscount=" + this.whereIsMyDiscount + ")";
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0010\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0010\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "", "<init>", "()V", MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_OPEN_SCAN, "NoStoreSelected", "NewProductScanned", "UpdateSubtotalAfterRemoveItem", "EmptyBag", "FeesDisclaimer", "DismissFlow", "Prop65Warnings", "RemoveItemError", "OpenCheckout", "ValidateCheckoutGeolocation", "OpenDiscountsFaqLink", "DvicBannerEvent", "ShowBannerError", "NavigateDirectlyToScanner", "OpenAppSettings", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$DismissFlow;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$DvicBannerEvent;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$EmptyBag;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$FeesDisclaimer;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$NavigateDirectlyToScanner;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$NewProductScanned;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$NoStoreSelected;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$OpenAppSettings;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$OpenCheckout;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$OpenDiscountsFaqLink;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$OpenScanner;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$Prop65Warnings;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$RemoveItemError;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$ShowBannerError;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$UpdateSubtotalAfterRemoveItem;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$ValidateCheckoutGeolocation;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class BagEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$DismissFlow;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "isBagEmpty", "", "leaveCopyModel", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$LeaveCopyModel;", "<init>", "(ZLcom/disney/wdpro/sag/bag/MyBagViewModel$LeaveCopyModel;)V", "()Z", "getLeaveCopyModel", "()Lcom/disney/wdpro/sag/bag/MyBagViewModel$LeaveCopyModel;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class DismissFlow extends BagEvents {
            public static final int $stable = 0;
            private final boolean isBagEmpty;

            @NotNull
            private final LeaveCopyModel leaveCopyModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DismissFlow(boolean z, @NotNull LeaveCopyModel leaveCopyModel) {
                super(null);
                Intrinsics.checkNotNullParameter(leaveCopyModel, "leaveCopyModel");
                this.isBagEmpty = z;
                this.leaveCopyModel = leaveCopyModel;
            }

            @NotNull
            public final LeaveCopyModel getLeaveCopyModel() {
                return this.leaveCopyModel;
            }

            /* JADX INFO: renamed from: isBagEmpty, reason: from getter */
            public final boolean getIsBagEmpty() {
                return this.isBagEmpty;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$DvicBannerEvent;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", com.disney.wdpro.ref_unify_messaging.model.b.EXTRA_CONTENT, "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;", "<init>", "(Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;)V", "getContent", "()Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class DvicBannerEvent extends BagEvents {
            public static final int $stable = 8;

            @Nullable
            private final DvicBannerDelegateAdapter.Model content;

            public DvicBannerEvent(@Nullable DvicBannerDelegateAdapter.Model model) {
                super(null);
                this.content = model;
            }

            @Nullable
            public final DvicBannerDelegateAdapter.Model getContent() {
                return this.content;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$EmptyBag;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "isBagEmpty", "", "<init>", "(Z)V", "()Z", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class EmptyBag extends BagEvents {
            public static final int $stable = 0;
            private final boolean isBagEmpty;

            public EmptyBag(boolean z) {
                super(null);
                this.isBagEmpty = z;
            }

            /* JADX INFO: renamed from: isBagEmpty, reason: from getter */
            public final boolean getIsBagEmpty() {
                return this.isBagEmpty;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$FeesDisclaimer;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "visible", "", "text", "", "<init>", "(ZLjava/lang/String;)V", "getVisible", "()Z", "getText", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class FeesDisclaimer extends BagEvents {
            public static final int $stable = 0;

            @Nullable
            private final String text;
            private final boolean visible;

            public FeesDisclaimer(boolean z, @Nullable String str) {
                super(null);
                this.visible = z;
                this.text = str;
            }

            @Nullable
            public final String getText() {
                return this.text;
            }

            public final boolean getVisible() {
                return this.visible;
            }

            public /* synthetic */ FeesDisclaimer(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, (i & 2) != 0 ? null : str);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$NavigateDirectlyToScanner;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NavigateDirectlyToScanner extends BagEvents {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateDirectlyToScanner INSTANCE = new NavigateDirectlyToScanner();

            private NavigateDirectlyToScanner() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$NewProductScanned;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "newItemAdded", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "items", "", "newSubtotal", "", "disneyVisaDiscountDisclaimerState", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "bagCheckoutModel", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;", "<init>", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;Ljava/util/List;FLcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;)V", "getNewItemAdded", "()Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "getItems", "()Ljava/util/List;", "getNewSubtotal", "()F", "getDisneyVisaDiscountDisclaimerState", "()Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "getBagCheckoutModel", "()Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NewProductScanned extends BagEvents {
            public static final int $stable = 8;

            @NotNull
            private final BagCheckoutModel bagCheckoutModel;

            @NotNull
            private final CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState;

            @NotNull
            private final List<MyBagItemDelegateAdapter.Model> items;

            @NotNull
            private final MyBagItemDelegateAdapter.Model newItemAdded;
            private final float newSubtotal;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NewProductScanned(@NotNull MyBagItemDelegateAdapter.Model model, @NotNull List<MyBagItemDelegateAdapter.Model> list, float f, @NotNull CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState, @NotNull BagCheckoutModel bagCheckoutModel) {
                super(null);
                Intrinsics.checkNotNullParameter(model, "newItemAdded");
                Intrinsics.checkNotNullParameter(list, "items");
                Intrinsics.checkNotNullParameter(disneyVisaDiscountDisclaimerState, "disneyVisaDiscountDisclaimerState");
                Intrinsics.checkNotNullParameter(bagCheckoutModel, "bagCheckoutModel");
                this.newItemAdded = model;
                this.items = list;
                this.newSubtotal = f;
                this.disneyVisaDiscountDisclaimerState = disneyVisaDiscountDisclaimerState;
                this.bagCheckoutModel = bagCheckoutModel;
            }

            @NotNull
            public final BagCheckoutModel getBagCheckoutModel() {
                return this.bagCheckoutModel;
            }

            @NotNull
            public final CheckoutViewModel.DisneyVisaDiscountDisclaimerState getDisneyVisaDiscountDisclaimerState() {
                return this.disneyVisaDiscountDisclaimerState;
            }

            @NotNull
            public final List<MyBagItemDelegateAdapter.Model> getItems() {
                return this.items;
            }

            @NotNull
            public final MyBagItemDelegateAdapter.Model getNewItemAdded() {
                return this.newItemAdded;
            }

            public final float getNewSubtotal() {
                return this.newSubtotal;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$NoStoreSelected;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NoStoreSelected extends BagEvents {
            public static final int $stable = 0;

            @NotNull
            public static final NoStoreSelected INSTANCE = new NoStoreSelected();

            private NoStoreSelected() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$OpenAppSettings;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class OpenAppSettings extends BagEvents {
            public static final int $stable = 0;

            @NotNull
            public static final OpenAppSettings INSTANCE = new OpenAppSettings();

            private OpenAppSettings() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$OpenCheckout;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class OpenCheckout extends BagEvents {
            public static final int $stable = 0;

            @NotNull
            public static final OpenCheckout INSTANCE = new OpenCheckout();

            private OpenCheckout() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$OpenDiscountsFaqLink;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "title", "", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getLink", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class OpenDiscountsFaqLink extends BagEvents {
            public static final int $stable = 0;

            @NotNull
            private final String link;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenDiscountsFaqLink(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "link");
                this.title = str;
                this.link = str2;
            }

            @NotNull
            public final String getLink() {
                return this.link;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$OpenScanner;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class OpenScanner extends BagEvents {
            public static final int $stable = 0;

            @NotNull
            public static final OpenScanner INSTANCE = new OpenScanner();

            private OpenScanner() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$Prop65Warnings;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "warnings", "", "Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter$Model;", "skuWithWarning", "", "", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "getWarnings", "()Ljava/util/List;", "getSkuWithWarning", "()Ljava/util/Map;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Prop65Warnings extends BagEvents {
            public static final int $stable = 8;

            @NotNull
            private final Map<String, String> skuWithWarning;

            @NotNull
            private final List<FooterProp65WarningDelegateAdapter.Model> warnings;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Prop65Warnings(@NotNull List<FooterProp65WarningDelegateAdapter.Model> list, @NotNull Map<String, String> map) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "warnings");
                Intrinsics.checkNotNullParameter(map, "skuWithWarning");
                this.warnings = list;
                this.skuWithWarning = map;
            }

            @NotNull
            public final Map<String, String> getSkuWithWarning() {
                return this.skuWithWarning;
            }

            @NotNull
            public final List<FooterProp65WarningDelegateAdapter.Model> getWarnings() {
                return this.warnings;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$RemoveItemError;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "itemToRemove", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "errorTitle", "", "errorMessage", "<init>", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;Ljava/lang/String;Ljava/lang/String;)V", "getItemToRemove", "()Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "getErrorTitle", "()Ljava/lang/String;", "getErrorMessage", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class RemoveItemError extends BagEvents {
            public static final int $stable = 8;

            @NotNull
            private final String errorMessage;

            @NotNull
            private final String errorTitle;

            @NotNull
            private final MyBagItemDelegateAdapter.Model itemToRemove;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RemoveItemError(@NotNull MyBagItemDelegateAdapter.Model model, @NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(model, "itemToRemove");
                Intrinsics.checkNotNullParameter(str, "errorTitle");
                Intrinsics.checkNotNullParameter(str2, "errorMessage");
                this.itemToRemove = model;
                this.errorTitle = str;
                this.errorMessage = str2;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @NotNull
            public final String getErrorTitle() {
                return this.errorTitle;
            }

            @NotNull
            public final MyBagItemDelegateAdapter.Model getItemToRemove() {
                return this.itemToRemove;
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$UpdateSubtotalAfterRemoveItem;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "itemToRemove", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "items", "", "newSubtotal", "", "disneyVisaDiscountDisclaimerState", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "bagCheckoutModel", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;", "<init>", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;Ljava/util/List;FLcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;)V", "getItemToRemove", "()Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "getItems", "()Ljava/util/List;", "getNewSubtotal", "()F", "getDisneyVisaDiscountDisclaimerState", "()Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "getBagCheckoutModel", "()Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class UpdateSubtotalAfterRemoveItem extends BagEvents {
            public static final int $stable = 8;

            @NotNull
            private final BagCheckoutModel bagCheckoutModel;

            @NotNull
            private final CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState;

            @NotNull
            private final MyBagItemDelegateAdapter.Model itemToRemove;

            @Nullable
            private final List<MyBagItemDelegateAdapter.Model> items;
            private final float newSubtotal;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateSubtotalAfterRemoveItem(@NotNull MyBagItemDelegateAdapter.Model model, @Nullable List<MyBagItemDelegateAdapter.Model> list, float f, @NotNull CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState, @NotNull BagCheckoutModel bagCheckoutModel) {
                super(null);
                Intrinsics.checkNotNullParameter(model, "itemToRemove");
                Intrinsics.checkNotNullParameter(disneyVisaDiscountDisclaimerState, "disneyVisaDiscountDisclaimerState");
                Intrinsics.checkNotNullParameter(bagCheckoutModel, "bagCheckoutModel");
                this.itemToRemove = model;
                this.items = list;
                this.newSubtotal = f;
                this.disneyVisaDiscountDisclaimerState = disneyVisaDiscountDisclaimerState;
                this.bagCheckoutModel = bagCheckoutModel;
            }

            @NotNull
            public final BagCheckoutModel getBagCheckoutModel() {
                return this.bagCheckoutModel;
            }

            @NotNull
            public final CheckoutViewModel.DisneyVisaDiscountDisclaimerState getDisneyVisaDiscountDisclaimerState() {
                return this.disneyVisaDiscountDisclaimerState;
            }

            @NotNull
            public final MyBagItemDelegateAdapter.Model getItemToRemove() {
                return this.itemToRemove;
            }

            @Nullable
            public final List<MyBagItemDelegateAdapter.Model> getItems() {
                return this.items;
            }

            public final float getNewSubtotal() {
                return this.newSubtotal;
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$ValidateCheckoutGeolocation;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "title", "", "distanceInMeters", "", "listOfCoordinates", "", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "contentOverride", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "analyticsModels", "Lcom/disney/wdpro/fnb/commons/analytics/FnbCommonsAnalyticsModel;", "<init>", "(Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getDistanceInMeters", "()I", "getListOfCoordinates", "()Ljava/util/List;", "getContentOverride", "getAnalyticsModels", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ValidateCheckoutGeolocation extends BagEvents {
            public static final int $stable = 8;

            @NotNull
            private final List<FnbCommonsAnalyticsModel> analyticsModels;

            @NotNull
            private final List<ContentModel> contentOverride;
            private final int distanceInMeters;

            @NotNull
            private final List<Coordinates> listOfCoordinates;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ValidateCheckoutGeolocation(@NotNull String str, int i, @NotNull List<Coordinates> list, @NotNull List<ContentModel> list2, @NotNull List<FnbCommonsAnalyticsModel> list3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(list, "listOfCoordinates");
                Intrinsics.checkNotNullParameter(list2, "contentOverride");
                Intrinsics.checkNotNullParameter(list3, "analyticsModels");
                this.title = str;
                this.distanceInMeters = i;
                this.listOfCoordinates = list;
                this.contentOverride = list2;
                this.analyticsModels = list3;
            }

            @NotNull
            public final List<FnbCommonsAnalyticsModel> getAnalyticsModels() {
                return this.analyticsModels;
            }

            @NotNull
            public final List<ContentModel> getContentOverride() {
                return this.contentOverride;
            }

            public final int getDistanceInMeters() {
                return this.distanceInMeters;
            }

            @NotNull
            public final List<Coordinates> getListOfCoordinates() {
                return this.listOfCoordinates;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        public /* synthetic */ BagEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private BagEvents() {
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$ShowBannerError;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "title", "", "message", "onRetry", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getOnRetry", "()Lkotlin/jvm/functions/Function0;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ShowBannerError extends BagEvents {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            @Nullable
            private final Function0<Unit> onRetry;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowBannerError(@NotNull String str, @NotNull String str2, @Nullable Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "message");
                this.title = str;
                this.message = str2;
                this.onRetry = function0;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final Function0<Unit> getOnRetry() {
                return this.onRetry;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public /* synthetic */ ShowBannerError(String str, String str2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : function0);
            }
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "", "<init>", "()V", "LoadingState", "ErrorState", "EmptyState", "RestoredCart", "StoreClosedState", "LocationServicesDisabled", "LocationPermissionsAreDenied", "CameraPermissionsAreDenied", "PrivacySettingsMessage", "EnableLocationMessage", "LocationTooFarAway", "RestoredCartError", "StoreSettingsError", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$CameraPermissionsAreDenied;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$EmptyState;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$EnableLocationMessage;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$ErrorState;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$LoadingState;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$LocationPermissionsAreDenied;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$LocationServicesDisabled;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$LocationTooFarAway;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$PrivacySettingsMessage;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$RestoredCart;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$RestoredCartError;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$StoreClosedState;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$StoreSettingsError;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class BagStates {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$CameraPermissionsAreDenied;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "title", "", "message", "settingsCta", "cancelCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getSettingsCta", "getCancelCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class CameraPermissionsAreDenied extends BagStates {
            public static final int $stable = 0;

            @NotNull
            private final String cancelCta;

            @NotNull
            private final String message;

            @NotNull
            private final String settingsCta;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CameraPermissionsAreDenied(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "message");
                Intrinsics.checkNotNullParameter(str3, "settingsCta");
                Intrinsics.checkNotNullParameter(str4, "cancelCta");
                this.title = str;
                this.message = str2;
                this.settingsCta = str3;
                this.cancelCta = str4;
            }

            @NotNull
            public final String getCancelCta() {
                return this.cancelCta;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final String getSettingsCta() {
                return this.settingsCta;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$EnableLocationMessage;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "message", "", "permissions", "", "grantResults", "", "<init>", "(Ljava/lang/String;[Ljava/lang/String;[I)V", "getMessage", "()Ljava/lang/String;", "getPermissions", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getGrantResults", "()[I", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class EnableLocationMessage extends BagStates {
            public static final int $stable = 8;

            @NotNull
            private final int[] grantResults;

            @NotNull
            private final String message;

            @NotNull
            private final String[] permissions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EnableLocationMessage(@NotNull String str, @NotNull String[] strArr, @NotNull int[] iArr) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                Intrinsics.checkNotNullParameter(strArr, "permissions");
                Intrinsics.checkNotNullParameter(iArr, "grantResults");
                this.message = str;
                this.permissions = strArr;
                this.grantResults = iArr;
            }

            @NotNull
            public final int[] getGrantResults() {
                return this.grantResults;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final String[] getPermissions() {
                return this.permissions;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$ErrorState;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "message", "", "errorTitle", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getErrorTitle", "getErrorMessage", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ErrorState extends BagStates {
            public static final int $stable = 0;

            @NotNull
            private final String errorMessage;

            @NotNull
            private final String errorTitle;

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorState(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                Intrinsics.checkNotNullParameter(str2, "errorTitle");
                Intrinsics.checkNotNullParameter(str3, "errorMessage");
                this.message = str;
                this.errorTitle = str2;
                this.errorMessage = str3;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @NotNull
            public final String getErrorTitle() {
                return this.errorTitle;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$LoadingState;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LoadingState extends BagStates {
            public static final int $stable = 0;

            @NotNull
            public static final LoadingState INSTANCE = new LoadingState();

            private LoadingState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$LocationPermissionsAreDenied;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "title", "", "message", "settingsCta", "cancelCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getSettingsCta", "getCancelCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LocationPermissionsAreDenied extends BagStates {
            public static final int $stable = 0;

            @NotNull
            private final String cancelCta;

            @NotNull
            private final String message;

            @NotNull
            private final String settingsCta;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocationPermissionsAreDenied(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "message");
                Intrinsics.checkNotNullParameter(str3, "settingsCta");
                Intrinsics.checkNotNullParameter(str4, "cancelCta");
                this.title = str;
                this.message = str2;
                this.settingsCta = str3;
                this.cancelCta = str4;
            }

            @NotNull
            public final String getCancelCta() {
                return this.cancelCta;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final String getSettingsCta() {
                return this.settingsCta;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$LocationServicesDisabled;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "title", "", "message", "enableLocationCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getEnableLocationCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LocationServicesDisabled extends BagStates {
            public static final int $stable = 0;

            @NotNull
            private final String enableLocationCta;

            @NotNull
            private final String message;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocationServicesDisabled(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "message");
                Intrinsics.checkNotNullParameter(str3, "enableLocationCta");
                this.title = str;
                this.message = str2;
                this.enableLocationCta = str3;
            }

            @NotNull
            public final String getEnableLocationCta() {
                return this.enableLocationCta;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$LocationTooFarAway;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "toolbarTitle", "", "farAwayTitle", "errorMessage", "closeCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getToolbarTitle", "()Ljava/lang/String;", "getFarAwayTitle", "getErrorMessage", "getCloseCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LocationTooFarAway extends BagStates {
            public static final int $stable = 0;

            @NotNull
            private final String closeCta;

            @NotNull
            private final String errorMessage;

            @NotNull
            private final String farAwayTitle;

            @NotNull
            private final String toolbarTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocationTooFarAway(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "toolbarTitle");
                Intrinsics.checkNotNullParameter(str2, "farAwayTitle");
                Intrinsics.checkNotNullParameter(str3, "errorMessage");
                Intrinsics.checkNotNullParameter(str4, "closeCta");
                this.toolbarTitle = str;
                this.farAwayTitle = str2;
                this.errorMessage = str3;
                this.closeCta = str4;
            }

            @NotNull
            public final String getCloseCta() {
                return this.closeCta;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @NotNull
            public final String getFarAwayTitle() {
                return this.farAwayTitle;
            }

            @NotNull
            public final String getToolbarTitle() {
                return this.toolbarTitle;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$PrivacySettingsMessage;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "title", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class PrivacySettingsMessage extends BagStates {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PrivacySettingsMessage(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "message");
                this.title = str;
                this.message = str2;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$RestoredCart;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "store", "Lcom/disney/wdpro/facility/model/Facility;", "itemList", "", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "subTotal", "", "disneyVisaDiscountDisclaimerState", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "showDialogToRestoreCart", "", "restoredCartCopies", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$RestoredCartCopyModel;", "bagCheckoutModel", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/util/List;FLcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;ZLcom/disney/wdpro/sag/bag/MyBagViewModel$RestoredCartCopyModel;Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;)V", "getStore", "()Lcom/disney/wdpro/facility/model/Facility;", "getItemList", "()Ljava/util/List;", "getSubTotal", "()F", "getDisneyVisaDiscountDisclaimerState", "()Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "getShowDialogToRestoreCart", "()Z", "getRestoredCartCopies", "()Lcom/disney/wdpro/sag/bag/MyBagViewModel$RestoredCartCopyModel;", "getBagCheckoutModel", "()Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class RestoredCart extends BagStates {
            public static final int $stable = 8;

            @NotNull
            private final BagCheckoutModel bagCheckoutModel;

            @NotNull
            private final CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState;

            @NotNull
            private final List<ScanAndGoParcelableViewType> itemList;

            @NotNull
            private final RestoredCartCopyModel restoredCartCopies;
            private final boolean showDialogToRestoreCart;

            @Nullable
            private final Facility store;
            private final float subTotal;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public RestoredCart(@Nullable Facility facility, @NotNull List<? extends ScanAndGoParcelableViewType> list, float f, @NotNull CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState, boolean z, @NotNull RestoredCartCopyModel restoredCartCopyModel, @NotNull BagCheckoutModel bagCheckoutModel) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "itemList");
                Intrinsics.checkNotNullParameter(disneyVisaDiscountDisclaimerState, "disneyVisaDiscountDisclaimerState");
                Intrinsics.checkNotNullParameter(restoredCartCopyModel, "restoredCartCopies");
                Intrinsics.checkNotNullParameter(bagCheckoutModel, "bagCheckoutModel");
                this.store = facility;
                this.itemList = list;
                this.subTotal = f;
                this.disneyVisaDiscountDisclaimerState = disneyVisaDiscountDisclaimerState;
                this.showDialogToRestoreCart = z;
                this.restoredCartCopies = restoredCartCopyModel;
                this.bagCheckoutModel = bagCheckoutModel;
            }

            @NotNull
            public final BagCheckoutModel getBagCheckoutModel() {
                return this.bagCheckoutModel;
            }

            @NotNull
            public final CheckoutViewModel.DisneyVisaDiscountDisclaimerState getDisneyVisaDiscountDisclaimerState() {
                return this.disneyVisaDiscountDisclaimerState;
            }

            @NotNull
            public final List<ScanAndGoParcelableViewType> getItemList() {
                return this.itemList;
            }

            @NotNull
            public final RestoredCartCopyModel getRestoredCartCopies() {
                return this.restoredCartCopies;
            }

            public final boolean getShowDialogToRestoreCart() {
                return this.showDialogToRestoreCart;
            }

            @Nullable
            public final Facility getStore() {
                return this.store;
            }

            public final float getSubTotal() {
                return this.subTotal;
            }
        }

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$RestoredCartError;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "store", "Lcom/disney/wdpro/facility/model/Facility;", "itemList", "", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "subTotal", "", "disneyVisaDiscountDisclaimerState", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "appBarTitle", "", "bagCheckoutModel", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;", "errorTitle", "errorMessage", "onRetry", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/util/List;FLcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;Ljava/lang/String;Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getStore", "()Lcom/disney/wdpro/facility/model/Facility;", "getItemList", "()Ljava/util/List;", "getSubTotal", "()F", "getDisneyVisaDiscountDisclaimerState", "()Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "getAppBarTitle", "()Ljava/lang/String;", "getBagCheckoutModel", "()Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;", "getErrorTitle", "getErrorMessage", "getOnRetry", "()Lkotlin/jvm/functions/Function0;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class RestoredCartError extends BagStates {
            public static final int $stable = 8;

            @NotNull
            private final String appBarTitle;

            @NotNull
            private final BagCheckoutModel bagCheckoutModel;

            @NotNull
            private final CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState;

            @NotNull
            private final String errorMessage;

            @NotNull
            private final String errorTitle;

            @NotNull
            private final List<ScanAndGoParcelableViewType> itemList;

            @Nullable
            private final Function0<Unit> onRetry;

            @Nullable
            private final Facility store;
            private final float subTotal;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public RestoredCartError(@Nullable Facility facility, @NotNull List<? extends ScanAndGoParcelableViewType> list, float f, @NotNull CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState, @NotNull String str, @NotNull BagCheckoutModel bagCheckoutModel, @NotNull String str2, @NotNull String str3, @Nullable Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "itemList");
                Intrinsics.checkNotNullParameter(disneyVisaDiscountDisclaimerState, "disneyVisaDiscountDisclaimerState");
                Intrinsics.checkNotNullParameter(str, "appBarTitle");
                Intrinsics.checkNotNullParameter(bagCheckoutModel, "bagCheckoutModel");
                Intrinsics.checkNotNullParameter(str2, "errorTitle");
                Intrinsics.checkNotNullParameter(str3, "errorMessage");
                this.store = facility;
                this.itemList = list;
                this.subTotal = f;
                this.disneyVisaDiscountDisclaimerState = disneyVisaDiscountDisclaimerState;
                this.appBarTitle = str;
                this.bagCheckoutModel = bagCheckoutModel;
                this.errorTitle = str2;
                this.errorMessage = str3;
                this.onRetry = function0;
            }

            @NotNull
            public final String getAppBarTitle() {
                return this.appBarTitle;
            }

            @NotNull
            public final BagCheckoutModel getBagCheckoutModel() {
                return this.bagCheckoutModel;
            }

            @NotNull
            public final CheckoutViewModel.DisneyVisaDiscountDisclaimerState getDisneyVisaDiscountDisclaimerState() {
                return this.disneyVisaDiscountDisclaimerState;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @NotNull
            public final String getErrorTitle() {
                return this.errorTitle;
            }

            @NotNull
            public final List<ScanAndGoParcelableViewType> getItemList() {
                return this.itemList;
            }

            @Nullable
            public final Function0<Unit> getOnRetry() {
                return this.onRetry;
            }

            @Nullable
            public final Facility getStore() {
                return this.store;
            }

            public final float getSubTotal() {
                return this.subTotal;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$StoreClosedState;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "store", "Lcom/disney/wdpro/facility/model/Facility;", "appBarTitle", "", "message", "findStoreCta", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStore", "()Lcom/disney/wdpro/facility/model/Facility;", "getAppBarTitle", "()Ljava/lang/String;", "getMessage", "getFindStoreCta", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class StoreClosedState extends BagStates {
            public static final int $stable = 8;

            @NotNull
            private final String appBarTitle;

            @NotNull
            private final String findStoreCta;

            @NotNull
            private final String message;

            @Nullable
            private final Facility store;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StoreClosedState(@Nullable Facility facility, @NotNull String str, @NotNull String str2, @NotNull String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "appBarTitle");
                Intrinsics.checkNotNullParameter(str2, "message");
                Intrinsics.checkNotNullParameter(str3, "findStoreCta");
                this.store = facility;
                this.appBarTitle = str;
                this.message = str2;
                this.findStoreCta = str3;
            }

            @NotNull
            public final String getAppBarTitle() {
                return this.appBarTitle;
            }

            @NotNull
            public final String getFindStoreCta() {
                return this.findStoreCta;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final Facility getStore() {
                return this.store;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$StoreSettingsError;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "errorTitle", "", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorTitle", "()Ljava/lang/String;", "getErrorMessage", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class StoreSettingsError extends BagStates {
            public static final int $stable = 0;

            @NotNull
            private final String errorMessage;

            @NotNull
            private final String errorTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StoreSettingsError(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "errorTitle");
                Intrinsics.checkNotNullParameter(str2, "errorMessage");
                this.errorTitle = str;
                this.errorMessage = str2;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @NotNull
            public final String getErrorTitle() {
                return this.errorTitle;
            }
        }

        public /* synthetic */ BagStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private BagStates() {
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates$EmptyState;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "wasItemRemoved", "", "store", "Lcom/disney/wdpro/facility/model/Facility;", "itemList", "", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "subTotal", "", "displayTutorial", "emptyCopies", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$EmptyCopyModel;", "<init>", "(ZLcom/disney/wdpro/facility/model/Facility;Ljava/util/List;FZLcom/disney/wdpro/sag/bag/MyBagViewModel$EmptyCopyModel;)V", "getWasItemRemoved", "()Z", "getStore", "()Lcom/disney/wdpro/facility/model/Facility;", "getItemList", "()Ljava/util/List;", "getSubTotal", "()F", "getDisplayTutorial", "getEmptyCopies", "()Lcom/disney/wdpro/sag/bag/MyBagViewModel$EmptyCopyModel;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class EmptyState extends BagStates {
            public static final int $stable = 8;
            private final boolean displayTutorial;

            @NotNull
            private final EmptyCopyModel emptyCopies;

            @NotNull
            private final List<ScanAndGoParcelableViewType> itemList;

            @Nullable
            private final Facility store;
            private final float subTotal;
            private final boolean wasItemRemoved;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public EmptyState(boolean z, @Nullable Facility facility, @NotNull List<? extends ScanAndGoParcelableViewType> list, float f, boolean z2, @NotNull EmptyCopyModel emptyCopyModel) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "itemList");
                Intrinsics.checkNotNullParameter(emptyCopyModel, "emptyCopies");
                this.wasItemRemoved = z;
                this.store = facility;
                this.itemList = list;
                this.subTotal = f;
                this.displayTutorial = z2;
                this.emptyCopies = emptyCopyModel;
            }

            public final boolean getDisplayTutorial() {
                return this.displayTutorial;
            }

            @NotNull
            public final EmptyCopyModel getEmptyCopies() {
                return this.emptyCopies;
            }

            @NotNull
            public final List<ScanAndGoParcelableViewType> getItemList() {
                return this.itemList;
            }

            @Nullable
            public final Facility getStore() {
                return this.store;
            }

            public final float getSubTotal() {
                return this.subTotal;
            }

            public final boolean getWasItemRemoved() {
                return this.wasItemRemoved;
            }

            public /* synthetic */ EmptyState(boolean z, Facility facility, List list, float f, boolean z2, EmptyCopyModel emptyCopyModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? false : z, facility, list, f, z2, emptyCopyModel);
            }
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$EmptyCopyModel;", "", "appBarTitle", "", "title", "description", "viewTutorial", "scanCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppBarTitle", "()Ljava/lang/String;", "getTitle", "getDescription", "getViewTutorial", "getScanCTA", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class EmptyCopyModel {
        public static final int $stable = 0;

        @NotNull
        private final String appBarTitle;

        @NotNull
        private final String description;

        @NotNull
        private final String scanCTA;

        @NotNull
        private final String title;

        @NotNull
        private final String viewTutorial;

        public EmptyCopyModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "appBarTitle");
            Intrinsics.checkNotNullParameter(str2, "title");
            Intrinsics.checkNotNullParameter(str3, "description");
            Intrinsics.checkNotNullParameter(str4, "viewTutorial");
            Intrinsics.checkNotNullParameter(str5, "scanCTA");
            this.appBarTitle = str;
            this.title = str2;
            this.description = str3;
            this.viewTutorial = str4;
            this.scanCTA = str5;
        }

        public static /* synthetic */ EmptyCopyModel copy$default(EmptyCopyModel emptyCopyModel, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = emptyCopyModel.appBarTitle;
            }
            if ((i & 2) != 0) {
                str2 = emptyCopyModel.title;
            }
            if ((i & 4) != 0) {
                str3 = emptyCopyModel.description;
            }
            if ((i & 8) != 0) {
                str4 = emptyCopyModel.viewTutorial;
            }
            if ((i & 16) != 0) {
                str5 = emptyCopyModel.scanCTA;
            }
            String str6 = str5;
            String str7 = str3;
            return emptyCopyModel.copy(str, str2, str7, str4, str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppBarTitle() {
            return this.appBarTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getViewTutorial() {
            return this.viewTutorial;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getScanCTA() {
            return this.scanCTA;
        }

        @NotNull
        public final EmptyCopyModel copy(@NotNull String appBarTitle, @NotNull String title, @NotNull String description, @NotNull String viewTutorial, @NotNull String scanCTA) {
            Intrinsics.checkNotNullParameter(appBarTitle, "appBarTitle");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(viewTutorial, "viewTutorial");
            Intrinsics.checkNotNullParameter(scanCTA, "scanCTA");
            return new EmptyCopyModel(appBarTitle, title, description, viewTutorial, scanCTA);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmptyCopyModel)) {
                return false;
            }
            EmptyCopyModel emptyCopyModel = (EmptyCopyModel) other;
            return Intrinsics.areEqual(this.appBarTitle, emptyCopyModel.appBarTitle) && Intrinsics.areEqual(this.title, emptyCopyModel.title) && Intrinsics.areEqual(this.description, emptyCopyModel.description) && Intrinsics.areEqual(this.viewTutorial, emptyCopyModel.viewTutorial) && Intrinsics.areEqual(this.scanCTA, emptyCopyModel.scanCTA);
        }

        @NotNull
        public final String getAppBarTitle() {
            return this.appBarTitle;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getScanCTA() {
            return this.scanCTA;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getViewTutorial() {
            return this.viewTutorial;
        }

        public int hashCode() {
            return (((((((this.appBarTitle.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.viewTutorial.hashCode()) * 31) + this.scanCTA.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmptyCopyModel(appBarTitle=" + this.appBarTitle + ", title=" + this.title + ", description=" + this.description + ", viewTutorial=" + this.viewTutorial + ", scanCTA=" + this.scanCTA + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$LeaveCopyModel;", "", "title", "", "message", "confirmCTA", "denyCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getConfirmCTA", "getDenyCTA", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class LeaveCopyModel {
        public static final int $stable = 0;

        @NotNull
        private final String confirmCTA;

        @NotNull
        private final String denyCTA;

        @NotNull
        private final String message;

        @NotNull
        private final String title;

        public LeaveCopyModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "message");
            Intrinsics.checkNotNullParameter(str3, "confirmCTA");
            Intrinsics.checkNotNullParameter(str4, "denyCTA");
            this.title = str;
            this.message = str2;
            this.confirmCTA = str3;
            this.denyCTA = str4;
        }

        public static /* synthetic */ LeaveCopyModel copy$default(LeaveCopyModel leaveCopyModel, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = leaveCopyModel.title;
            }
            if ((i & 2) != 0) {
                str2 = leaveCopyModel.message;
            }
            if ((i & 4) != 0) {
                str3 = leaveCopyModel.confirmCTA;
            }
            if ((i & 8) != 0) {
                str4 = leaveCopyModel.denyCTA;
            }
            return leaveCopyModel.copy(str, str2, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getConfirmCTA() {
            return this.confirmCTA;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDenyCTA() {
            return this.denyCTA;
        }

        @NotNull
        public final LeaveCopyModel copy(@NotNull String title, @NotNull String message, @NotNull String confirmCTA, @NotNull String denyCTA) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(confirmCTA, "confirmCTA");
            Intrinsics.checkNotNullParameter(denyCTA, "denyCTA");
            return new LeaveCopyModel(title, message, confirmCTA, denyCTA);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LeaveCopyModel)) {
                return false;
            }
            LeaveCopyModel leaveCopyModel = (LeaveCopyModel) other;
            return Intrinsics.areEqual(this.title, leaveCopyModel.title) && Intrinsics.areEqual(this.message, leaveCopyModel.message) && Intrinsics.areEqual(this.confirmCTA, leaveCopyModel.confirmCTA) && Intrinsics.areEqual(this.denyCTA, leaveCopyModel.denyCTA);
        }

        @NotNull
        public final String getConfirmCTA() {
            return this.confirmCTA;
        }

        @NotNull
        public final String getDenyCTA() {
            return this.denyCTA;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.confirmCTA.hashCode()) * 31) + this.denyCTA.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeaveCopyModel(title=" + this.title + ", message=" + this.message + ", confirmCTA=" + this.confirmCTA + ", denyCTA=" + this.denyCTA + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagViewModel$RestoredCartCopyModel;", "", "appBarTitle", "", "title", "message", "confirmCTA", "denyCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppBarTitle", "()Ljava/lang/String;", "getTitle", "getMessage", "getConfirmCTA", "getDenyCTA", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class RestoredCartCopyModel {
        public static final int $stable = 0;

        @NotNull
        private final String appBarTitle;

        @NotNull
        private final String confirmCTA;

        @NotNull
        private final String denyCTA;

        @NotNull
        private final String message;

        @NotNull
        private final String title;

        public RestoredCartCopyModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "appBarTitle");
            Intrinsics.checkNotNullParameter(str2, "title");
            Intrinsics.checkNotNullParameter(str3, "message");
            Intrinsics.checkNotNullParameter(str4, "confirmCTA");
            Intrinsics.checkNotNullParameter(str5, "denyCTA");
            this.appBarTitle = str;
            this.title = str2;
            this.message = str3;
            this.confirmCTA = str4;
            this.denyCTA = str5;
        }

        public static /* synthetic */ RestoredCartCopyModel copy$default(RestoredCartCopyModel restoredCartCopyModel, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = restoredCartCopyModel.appBarTitle;
            }
            if ((i & 2) != 0) {
                str2 = restoredCartCopyModel.title;
            }
            if ((i & 4) != 0) {
                str3 = restoredCartCopyModel.message;
            }
            if ((i & 8) != 0) {
                str4 = restoredCartCopyModel.confirmCTA;
            }
            if ((i & 16) != 0) {
                str5 = restoredCartCopyModel.denyCTA;
            }
            String str6 = str5;
            String str7 = str3;
            return restoredCartCopyModel.copy(str, str2, str7, str4, str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppBarTitle() {
            return this.appBarTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getConfirmCTA() {
            return this.confirmCTA;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDenyCTA() {
            return this.denyCTA;
        }

        @NotNull
        public final RestoredCartCopyModel copy(@NotNull String appBarTitle, @NotNull String title, @NotNull String message, @NotNull String confirmCTA, @NotNull String denyCTA) {
            Intrinsics.checkNotNullParameter(appBarTitle, "appBarTitle");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(confirmCTA, "confirmCTA");
            Intrinsics.checkNotNullParameter(denyCTA, "denyCTA");
            return new RestoredCartCopyModel(appBarTitle, title, message, confirmCTA, denyCTA);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RestoredCartCopyModel)) {
                return false;
            }
            RestoredCartCopyModel restoredCartCopyModel = (RestoredCartCopyModel) other;
            return Intrinsics.areEqual(this.appBarTitle, restoredCartCopyModel.appBarTitle) && Intrinsics.areEqual(this.title, restoredCartCopyModel.title) && Intrinsics.areEqual(this.message, restoredCartCopyModel.message) && Intrinsics.areEqual(this.confirmCTA, restoredCartCopyModel.confirmCTA) && Intrinsics.areEqual(this.denyCTA, restoredCartCopyModel.denyCTA);
        }

        @NotNull
        public final String getAppBarTitle() {
            return this.appBarTitle;
        }

        @NotNull
        public final String getConfirmCTA() {
            return this.confirmCTA;
        }

        @NotNull
        public final String getDenyCTA() {
            return this.denyCTA;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((this.appBarTitle.hashCode() * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.confirmCTA.hashCode()) * 31) + this.denyCTA.hashCode();
        }

        @NotNull
        public String toString() {
            return "RestoredCartCopyModel(appBarTitle=" + this.appBarTitle + ", title=" + this.title + ", message=" + this.message + ", confirmCTA=" + this.confirmCTA + ", denyCTA=" + this.denyCTA + ")";
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnalyticsStatesAndActions.values().length];
            try {
                iArr[AnalyticsStatesAndActions.BAG_ITEM_DIALOG_REMOVE_CONFIRM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnalyticsStatesAndActions.BAG_ITEM_DIALOG_REMOVE_CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnalyticsStatesAndActions.BAG_ITEM_REMOVE_FROM_SWIPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$addItemToCart$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$addItemToCart$1", f = "MyBagViewModel.kt", i = {0, 0, 0, 0, 0}, l = {488}, m = "invokeSuspend", n = {ScanAndGoApiPathConstants.PATH_FACILITY, "newBagItem", "bagItems", "viewTypes", "newSubtotal"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CartItemWithDiscounts $cartItem;
        float F$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CartItemWithDiscounts cartItemWithDiscounts, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cartItem = cartItemWithDiscounts;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new AnonymousClass1(this.$cartItem, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Facility facility;
            CartItemWithDiscounts cartItemWithDiscounts;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                facility = MyBagViewModel.this.session.getFacility();
                if (facility == null) {
                    return Unit.INSTANCE;
                }
                CartItemWithDiscounts cartItemWithDiscounts2 = (CartItemWithDiscounts) CollectionsKt.first(MyBagViewModel.this.session.getShoppingBag().getItems());
                List<CartItemWithDiscounts> items = MyBagViewModel.this.session.getShoppingBag().getItems();
                float subtotal = MyBagViewModel.this.session.getShoppingBag().getSubtotal();
                List<MyBagItemDelegateAdapter.Model> listCreateBagItemViewModels = MyBagViewModel.this.viewModelFactory.createBagItemViewModels(items);
                MyBagViewModel.this.bagEventsMutableLiveData.setValue(new BagEvents.NewProductScanned((MyBagItemDelegateAdapter.Model) CollectionsKt.first(listCreateBagItemViewModels), listCreateBagItemViewModels, subtotal, MyBagViewModel.this.getDisneyVisaDisclaimerState(), new BagCheckoutModel(MyBagViewModel.this.copyProvider.getBagCheckout(), MyBagViewModel.this.copyProvider.getBagScanCTA(), MyBagViewModel.this.copyProvider.getBagSubtotal(), MyBagViewModel.this.copyProvider.getBagWhereIsMyDiscount())));
                ShoppingBagRepository shoppingBagRepository = MyBagViewModel.this.shoppingBagRepository;
                this.L$0 = facility;
                this.L$1 = cartItemWithDiscounts2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(items);
                this.L$3 = SpillingKt.nullOutSpilledVariable(listCreateBagItemViewModels);
                this.F$0 = subtotal;
                this.label = 1;
                if (shoppingBagRepository.saveCart(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cartItemWithDiscounts = cartItemWithDiscounts2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cartItemWithDiscounts = (CartItemWithDiscounts) this.L$1;
                facility = (Facility) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            MyBagViewModel.this.analyticsHelper.trackActionSuccessfulAddToCart(facility, BagItemsExtKt.toBagItem(cartItemWithDiscounts), MyBagViewModel.this.session.getShoppingBag().totalQuantityOfItems());
            MyBagViewModel.handleAnalytics$default(MyBagViewModel.this, AnalyticsStatesAndActions.MYBAG_WITH_ITEMS_STATE, null, 2, null);
            MyBagViewModel.this.trackNewRelicContentError(BagItemsExtKt.toBagItem(this.$cartItem));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$checkCartEmpty$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$checkCartEmpty$1", f = "MyBagViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00251 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $dismissFlow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00251(boolean z, Continuation<? super C00251> continuation) {
            super(2, continuation);
            this.$dismissFlow = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00251(this.$dismissFlow, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean zIsEmpty = MyBagViewModel.this.session.getShoppingBag().isEmpty();
            if (this.$dismissFlow) {
                MyBagViewModel.this.bagEventsMutableLiveData.setValue(new BagEvents.DismissFlow(zIsEmpty, new LeaveCopyModel(MyBagViewModel.this.copyProvider.getBagLeaveDialogTitle(), MyBagViewModel.this.copyProvider.getBagLeaveDialogMessage(), MyBagViewModel.this.copyProvider.getBagLeaveDialogConfirmCTA(), MyBagViewModel.this.copyProvider.getBagLeaveDialogDenyCTA())));
            } else {
                MyBagViewModel.this.bagEventsMutableLiveData.setValue(new BagEvents.EmptyBag(zIsEmpty));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$checkForDvicBannerEligibility$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$checkForDvicBannerEligibility$1", f = "MyBagViewModel.kt", i = {}, l = {1080}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00261 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00261(Continuation<? super C00261> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00261(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String oneSourceId;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!MyBagViewModel.this.dvicContentRequested) {
                    MyBagViewModel.this.dvicContentRequested = true;
                    ShoppingBagRepository shoppingBagRepository = MyBagViewModel.this.shoppingBagRepository;
                    Facility facility = MyBagViewModel.this.session.getFacility();
                    if (facility == null || (oneSourceId = FacilityExtensionsKt.getOneSourceId(facility)) == null) {
                        oneSourceId = "";
                    }
                    DviBannerPage dviBannerPage = DviBannerPage.Cart;
                    this.label = 1;
                    obj = shoppingBagRepository.getDvicBannerContent(oneSourceId, dviBannerPage, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MyBagViewModel.this.bagEventsMutableLiveData.postValue(new BagEvents.DvicBannerEvent(MyBagViewModel.this.toDaModel((DvicBannerContent) obj)));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$checkForStoredCart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$checkForStoredCart$1", f = "MyBagViewModel.kt", i = {0}, l = {355}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    @SourceDebugExtension({"SMAP\nMyBagViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyBagViewModel.kt\ncom/disney/wdpro/sag/bag/MyBagViewModel$checkForStoredCart$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1330:1\n1#2:1331\n*E\n"})
    static final class C00271 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C00271(Continuation<? super C00271> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00271 c00271 = MyBagViewModel.this.new C00271(continuation);
            c00271.L$0 = obj;
            return c00271;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0066  */
        /* JADX WARN: Code duplicated, block: B:20:0x006c  */
        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (MyBagViewModel.this.session.getShoppingBag().isEmpty()) {
                    ShoppingBagRepository shoppingBagRepository = MyBagViewModel.this.shoppingBagRepository;
                    this.L$0 = p0Var;
                    this.label = 1;
                    obj = shoppingBagRepository.getSavedCart(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (MyBagViewModel.this.session.getShoppingBag().isEmpty()) {
                    MyBagViewModel.this.notKeepingBag();
                } else {
                    MyBagViewModel.this.restoreCart();
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CartSession cartSession = (CartSession) obj;
            if (cartSession != null) {
                MyBagViewModel myBagViewModel = MyBagViewModel.this;
                myBagViewModel.setRefreshCartWhenRestore(true);
                myBagViewModel.session.setCartSession(cartSession);
            } else {
                MyBagViewModel.this.setRefreshCartWhenRestore(false);
            }
            if (MyBagViewModel.this.session.getShoppingBag().isEmpty()) {
                MyBagViewModel.this.notKeepingBag();
            } else {
                MyBagViewModel.this.restoreCart();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$clearBag$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$clearBag$1", f = "MyBagViewModel.kt", i = {0}, l = {651}, m = "invokeSuspend", n = {ScanAndGoApiPathConstants.PATH_FACILITY}, s = {"L$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00281 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $itemWasRemoved;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00281(boolean z, Continuation<? super C00281> continuation) {
            super(2, continuation);
            this.$itemWasRemoved = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00281(this.$itemWasRemoved, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Facility facility;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MyBagViewModel.this.dvicContentRequested = false;
                Facility facility2 = MyBagViewModel.this.session.getFacility();
                MyBagViewModel.this.session.clearBag();
                ShoppingBagRepository shoppingBagRepository = MyBagViewModel.this.shoppingBagRepository;
                this.L$0 = facility2;
                this.label = 1;
                if (shoppingBagRepository.deleteCart(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                facility = facility2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Facility facility3 = (Facility) this.L$0;
                ResultKt.throwOnFailure(obj);
                facility = facility3;
            }
            MyBagViewModel.this.bagStatesMutableLiveData.setValue(new BagStates.EmptyState(this.$itemWasRemoved, facility, MyBagViewModel.this.viewModelFactory.createRecyclerViewModels(facility, null, 0.0f, MyBagViewModel.this.session.getEnableDiscountsInCart()), 0.0f, !MyBagViewModel.this.isTutorialAlreadySeenUseCase.invoke(), new EmptyCopyModel(MyBagViewModel.this.copyProvider.getBagNavBarTitle(), MyBagViewModel.this.copyProvider.getBagEmptyTitle(), MyBagViewModel.this.copyProvider.getBagEmptyDescription(), MyBagViewModel.this.copyProvider.getBagEmptyViewTutorial(), MyBagViewModel.this.copyProvider.getBagEmptyScanCTA())));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$fetchCartSession$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$fetchCartSession$1", f = "MyBagViewModel.kt", i = {0, 0}, l = {680, 681}, m = "invokeSuspend", n = {"it", "$i$a$-let-MyBagViewModel$fetchCartSession$1$1"}, s = {"L$0", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00291 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $newSkuItem;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00291(String str, Continuation<? super C00291> continuation) {
            super(2, continuation);
            this.$newSkuItem = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(MyBagViewModel myBagViewModel, String str) {
            myBagViewModel.fetchCartSession(str);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00291(this.$newSkuItem, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
        
            if (r6 == null) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        
            if (r6 == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CartSession cartSession;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    cartSession = (CartSession) obj;
                    if (MyBagViewModel.this.isPriceCheck) {
                        MyBagViewModel.this.scannerAddItemSuccessEvent(this.$newSkuItem);
                    }
                    if (cartSession != null) {
                        MyBagViewModel.this.session.setCartSession(cartSession);
                    }
                    MyBagViewModel.this.restoreCart();
                    MyBagViewModel.this.checkForDvicBannerEligibility();
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                MyBagViewModel.this.bagStatesMutableLiveData.postValue(BagStates.LoadingState.INSTANCE);
                String str = this.$newSkuItem;
                if (str != null) {
                    ShoppingBagRepository shoppingBagRepository = MyBagViewModel.this.shoppingBagRepository;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = shoppingBagRepository.addToCart(str, this);
                    if (obj == coroutine_suspended) {
                    }
                } else {
                    ShoppingBagRepository shoppingBagRepository2 = MyBagViewModel.this.shoppingBagRepository;
                    this.L$0 = null;
                    this.label = 2;
                    obj = shoppingBagRepository2.refreshCart(this);
                }
                return coroutine_suspended;
                cartSession = (CartSession) obj;
            } catch (Throwable th) {
                final MyBagViewModel myBagViewModel = MyBagViewModel.this;
                final String str2 = this.$newSkuItem;
                myBagViewModel.showRestoredCartError(new Function0() { // from class: com.disney.wdpro.sag.bag.j0
                    public final Object invoke() {
                        return MyBagViewModel.C00291.invokeSuspend$lambda$1(myBagViewModel, str2);
                    }
                });
                if (MyBagViewModel.this.isPriceCheck) {
                    MyBagViewModel.this.scannerAddItemFailureEvent(this.$newSkuItem, th);
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$handleAnalytics$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$handleAnalytics$1", f = "MyBagViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00301 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $alertMessage;
        final /* synthetic */ AnalyticsStatesAndActions $analytic;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$handleAnalytics$1$WhenMappings */
        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AnalyticsStatesAndActions.values().length];
                try {
                    iArr[AnalyticsStatesAndActions.EMPTY_BAG_STATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.OPEN_SCANNER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.MYBAG_WITH_ITEMS_STATE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.ACTION_CHECKOUT_CLICKED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.NOT_SO_FAST.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.DISMISS.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.CLOSE.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.ENABLE_LOCATION_SERVICES.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.DVIC_BANNER_CLICK.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00301(AnalyticsStatesAndActions analyticsStatesAndActions, String str, Continuation<? super C00301> continuation) {
            super(2, continuation);
            this.$analytic = analyticsStatesAndActions;
            this.$alertMessage = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00301(this.$analytic, this.$alertMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Facility facility = MyBagViewModel.this.session.getFacility();
            if (facility != null) {
                AnalyticsStatesAndActions analyticsStatesAndActions = this.$analytic;
                MyBagViewModel myBagViewModel = MyBagViewModel.this;
                String str = this.$alertMessage;
                switch (WhenMappings.$EnumSwitchMapping$0[analyticsStatesAndActions.ordinal()]) {
                    case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
                        ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper = myBagViewModel.analyticsHelper;
                        String id = facility.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        String name = facility.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        scanAndGoAnalyticsHelper.trackStateEmptyBag(id, name);
                        break;
                    case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                        ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper2 = myBagViewModel.analyticsHelper;
                        String id2 = facility.getId();
                        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                        String name2 = facility.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        scanAndGoAnalyticsHelper2.trackActionOpenScanner(id2, name2);
                        break;
                    case 3:
                        if (!myBagViewModel.session.getShoppingBag().getItems().isEmpty()) {
                            myBagViewModel.analyticsHelper.trackStateCart(myBagViewModel.session.getShoppingBag().getItems(), Boxing.boxFloat(myBagViewModel.session.getShoppingBag().getSubtotal()));
                        }
                        break;
                    case 4:
                        myBagViewModel.analyticsHelper.trackActionCheckout(facility, myBagViewModel.session.getShoppingBag().getItems());
                        break;
                    case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
                        ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper3 = myBagViewModel.analyticsHelper;
                        String id3 = facility.getId();
                        Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                        String name3 = facility.getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        if (str == null) {
                            str = "";
                        }
                        scanAndGoAnalyticsHelper3.trackStateLocationNotSoFast(id3, name3, str);
                        break;
                    case 6:
                        myBagViewModel.analyticsHelper.trackActionDismissMobileCheckout();
                        break;
                    case 7:
                        myBagViewModel.analyticsHelper.trackActionCloseMobileCheckout();
                        break;
                    case 8:
                        myBagViewModel.analyticsHelper.trackActionEnableLocationServices();
                        break;
                    case 9:
                        myBagViewModel.analyticsHelper.trackActionDvicShoppingBagBannerClick(facility.getName(), facility.getId(), str);
                        break;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$notKeepingBag$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$notKeepingBag$1", f = "MyBagViewModel.kt", i = {}, l = {748}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00311 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00311(Continuation<? super C00311> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00311(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MyBagViewModel.this.bagStatesMutableLiveData.postValue(BagStates.LoadingState.INSTANCE);
                MyBagViewModel.this.session.clearBag();
                ShoppingBagRepository shoppingBagRepository = MyBagViewModel.this.shoppingBagRepository;
                this.label = 1;
                if (shoppingBagRepository.deleteCart(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (MyBagViewModel.this.externalSkus != null) {
                MyBagViewModel.this.refreshCartSessionWithNewSkus();
            } else {
                MyBagViewModel.clearBag$default(MyBagViewModel.this, false, 1, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$onChangeQuantityItem$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$onChangeQuantityItem$1", f = "MyBagViewModel.kt", i = {0}, l = {576}, m = "invokeSuspend", n = {"bagItem"}, s = {"L$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    @SourceDebugExtension({"SMAP\nMyBagViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyBagViewModel.kt\ncom/disney/wdpro/sag/bag/MyBagViewModel$onChangeQuantityItem$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1330:1\n1#2:1331\n*E\n"})
    static final class C00321 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MyBagItemDelegateAdapter.Model $item;
        final /* synthetic */ int $newQuantity;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00321(MyBagItemDelegateAdapter.Model model, int i, Continuation<? super C00321> continuation) {
            super(2, continuation);
            this.$item = model;
            this.$newQuantity = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00321(this.$item, this.$newQuantity, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            CartItemWithDiscounts item;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MyBagViewModel.this.bagStatesMutableLiveData.postValue(BagStates.LoadingState.INSTANCE);
                    String uuid = this.$item.getUuid();
                    if (uuid == null || (item = MyBagViewModel.this.session.getShoppingBag().getItem(uuid)) == null) {
                        return Unit.INSTANCE;
                    }
                    MyBagViewModel.this.analyticsHelper.trackActionCartItemStepCounter(MyBagViewModel.this.session.getFacility(), BagItemsExtKt.toBagItem(item), this.$newQuantity);
                    ShoppingBagRepository shoppingBagRepository = MyBagViewModel.this.shoppingBagRepository;
                    String uuid2 = this.$item.getUuid();
                    int i2 = this.$newQuantity;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(item);
                    this.label = 1;
                    obj = shoppingBagRepository.changeQuantity(uuid2, i2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CartSession cartSession = (CartSession) obj;
                if (cartSession != null) {
                    MyBagViewModel.this.session.setCartSession(cartSession);
                }
                MyBagViewModel.this.restoreCart();
                MyBagViewModel.this.checkForDvicBannerEligibility();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                MyBagViewModel.this.showRestoredCart();
                MyBagViewModel.this.handleGetItemError(th);
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$openScannerRequested$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$openScannerRequested$1", f = "MyBagViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00331 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00331(Continuation<? super C00331> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00331(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MyBagViewModel.this.eventRecorder.scanItem(new MobileCheckoutShoppingBagEventRecorder.ScanItemParams.Begin(null, null, SessionExtKt.getFacilityId(MyBagViewModel.this.session), 3, null));
            MyBagViewModel.handleAnalytics$default(MyBagViewModel.this, AnalyticsStatesAndActions.OPEN_SCANNER, null, 2, null);
            MyBagViewModel.this.bagEventsMutableLiveData.setValue(MyBagViewModel.this.session.getFacility() != null ? BagEvents.OpenScanner.INSTANCE : BagEvents.NoStoreSelected.INSTANCE);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$removeBagItem$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$removeBagItem$1", f = "MyBagViewModel.kt", i = {0, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX}, l = {537, 552}, m = "invokeSuspend", n = {"bagItem", "bagItem", "recyclerViewItems"}, s = {"L$0", "L$0", "L$1"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    @SourceDebugExtension({"SMAP\nMyBagViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyBagViewModel.kt\ncom/disney/wdpro/sag/bag/MyBagViewModel$removeBagItem$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1330:1\n1#2:1331\n*E\n"})
    static final class C00341 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MyBagItemDelegateAdapter.Model $item;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ MyBagViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00341(MyBagItemDelegateAdapter.Model model, MyBagViewModel myBagViewModel, Continuation<? super C00341> continuation) {
            super(2, continuation);
            this.$item = model;
            this.this$0 = myBagViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00341(this.$item, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
        public final Object invokeSuspend(Object obj) {
            CartItemWithDiscounts item;
            List<MyBagItemDelegateAdapter.Model> listCreateBagItemViewModels;
            ShoppingBagRepository shoppingBagRepository;
            List<MyBagItemDelegateAdapter.Model> list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        item = (CartItemWithDiscounts) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list = (List) this.L$1;
                        item = (CartItemWithDiscounts) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    this.this$0.analyticsHelper.trackActionCartRemovalProduct(BagItemsExtKt.toBagItem(item));
                    this.this$0.removeItemFromBagAndRefresh(this.$item, list);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                String uuid = this.$item.getUuid();
                if (uuid == null || (item = this.this$0.session.getShoppingBag().getItem(uuid)) == null) {
                    return Unit.INSTANCE;
                }
                if (this.this$0.session.getShoppingBag().countItems() > 1) {
                    this.this$0.bagStatesMutableLiveData.setValue(BagStates.LoadingState.INSTANCE);
                    ShoppingBagRepository shoppingBagRepository2 = this.this$0.shoppingBagRepository;
                    String uuid2 = this.$item.getUuid();
                    this.L$0 = item;
                    this.label = 1;
                    obj = shoppingBagRepository2.removeFromCart(uuid2, this);
                    if (obj == coroutine_suspended) {
                    }
                } else {
                    Boxing.boxBoolean(this.this$0.session.getShoppingBag().remove(this.$item.getUuid()));
                    listCreateBagItemViewModels = null;
                    shoppingBagRepository = this.this$0.shoppingBagRepository;
                    this.L$0 = item;
                    this.L$1 = listCreateBagItemViewModels;
                    this.label = 2;
                    if (shoppingBagRepository.saveCart(this) != coroutine_suspended) {
                        list = listCreateBagItemViewModels;
                        this.this$0.analyticsHelper.trackActionCartRemovalProduct(BagItemsExtKt.toBagItem(item));
                        this.this$0.removeItemFromBagAndRefresh(this.$item, list);
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
                CartSession cartSession = (CartSession) obj;
                if (cartSession != null) {
                    this.this$0.session.setCartSession(cartSession);
                }
                listCreateBagItemViewModels = this.this$0.viewModelFactory.createBagItemViewModels(this.this$0.session.getShoppingBag().getItems());
                shoppingBagRepository = this.this$0.shoppingBagRepository;
                this.L$0 = item;
                this.L$1 = listCreateBagItemViewModels;
                this.label = 2;
                if (shoppingBagRepository.saveCart(this) != coroutine_suspended) {
                    list = listCreateBagItemViewModels;
                    this.this$0.analyticsHelper.trackActionCartRemovalProduct(BagItemsExtKt.toBagItem(item));
                    this.this$0.removeItemFromBagAndRefresh(this.$item, list);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable unused) {
                this.this$0.bagEventsMutableLiveData.postValue(new BagEvents.RemoveItemError(this.$item, this.this$0.copyProvider.getBagErrorsTitle(), this.this$0.copyProvider.getBagErrorsMessage()));
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$removeItemFromBagAndRefresh$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$removeItemFromBagAndRefresh$1", f = "MyBagViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00351 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MyBagItemDelegateAdapter.Model $itemToRemove;
        final /* synthetic */ List<MyBagItemDelegateAdapter.Model> $items;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00351(MyBagItemDelegateAdapter.Model model, List<MyBagItemDelegateAdapter.Model> list, Continuation<? super C00351> continuation) {
            super(2, continuation);
            this.$itemToRemove = model;
            this.$items = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00351(this.$itemToRemove, this.$items, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (MyBagViewModel.this.session.getShoppingBag().isEmpty()) {
                MyBagViewModel.this.clearBag(true);
            } else {
                MyBagViewModel.this.bagEventsMutableLiveData.setValue(new BagEvents.UpdateSubtotalAfterRemoveItem(this.$itemToRemove, this.$items, MyBagViewModel.this.session.getShoppingBag().getSubtotal(), MyBagViewModel.this.getDisneyVisaDisclaimerState(), new BagCheckoutModel(MyBagViewModel.this.copyProvider.getBagCheckout(), MyBagViewModel.this.copyProvider.getBagScanCTA(), MyBagViewModel.this.copyProvider.getBagSubtotal(), MyBagViewModel.this.copyProvider.getBagWhereIsMyDiscount())));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$restoreCart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$restoreCart$1", f = "MyBagViewModel.kt", i = {}, l = {387}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00361 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00361(Continuation<? super C00361> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00361(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (MyBagViewModel.this.session.getShoppingBag().isEmpty()) {
                    MyBagViewModel.clearBag$default(MyBagViewModel.this, false, 1, null);
                } else {
                    if (MyBagViewModel.this.getRefreshCartWhenRestore() && !MyBagViewModel.this.session.getEnableDiscountsInCart()) {
                        MyBagViewModel.this.session.getShoppingBag().removeDiscounts();
                    }
                    MyBagViewModel.this.showRestoredCart();
                    MyBagViewModel.this.checkForDvicBannerEligibility();
                    MyBagViewModel.this.checkFeesDisclaimerVisibility();
                }
                ShoppingBagRepository shoppingBagRepository = MyBagViewModel.this.shoppingBagRepository;
                this.label = 1;
                if (shoppingBagRepository.saveCart(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$setSelectedStore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$setSelectedStore$1", f = "MyBagViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00371 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $externalSkus;
        final /* synthetic */ String $facilityId;
        final /* synthetic */ StoreSettings $storeSettings;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00371(StoreSettings storeSettings, List<String> list, String str, Continuation<? super C00371> continuation) {
            super(2, continuation);
            this.$storeSettings = storeSettings;
            this.$externalSkus = list;
            this.$facilityId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00371(this.$storeSettings, this.$externalSkus, this.$facilityId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MyBagViewModel.this.storeSettings = this.$storeSettings;
            MyBagViewModel.this.externalSkus = this.$externalSkus;
            MyBagViewModel.this.session.start(MyBagViewModel.this.facilityRepository.findWithId(this.$facilityId));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$startFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$startFlow$1", f = "MyBagViewModel.kt", i = {0, 0, 0, 0}, l = {124}, m = "invokeSuspend", n = {"$this$launch", "facilityId", "it", "$i$a$-let-MyBagViewModel$startFlow$1$1"}, s = {"L$0", "L$1", "L$2", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00381 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isQRcode;
        final /* synthetic */ boolean $locationPermissionGranted;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00381(boolean z, boolean z2, Continuation<? super C00381> continuation) {
            super(2, continuation);
            this.$isQRcode = z;
            this.$locationPermissionGranted = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00381 c00381 = MyBagViewModel.this.new C00381(this.$isQRcode, this.$locationPermissionGranted, continuation);
            c00381.L$0 = obj;
            return c00381;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:32:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:43:0x0107  */
        /* JADX WARN: Code duplicated, block: B:45:0x0133  */
        public final Object invokeSuspend(Object obj) {
            String oneSourceId;
            String str;
            MyBagViewModel myBagViewModel;
            String name;
            StoreSettings storeSettings;
            boolean zBooleanValue;
            Boolean enableDiscountsInCart;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Facility facility = MyBagViewModel.this.session.getFacility();
                oneSourceId = facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null;
                MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder = MyBagViewModel.this.eventRecorder;
                Facility facility2 = MyBagViewModel.this.session.getFacility();
                mobileCheckoutShoppingBagEventRecorder.initialization(new MobileCheckoutShoppingBagEventRecorder.InitializationParams.Begin(null, null, (facility2 == null || (name = facility2.getName()) == null) ? null : name, 3, null));
                if (MyBagViewModel.this.storeSettings == null) {
                    if (oneSourceId == null) {
                        MyBagViewModel myBagViewModel2 = MyBagViewModel.this;
                        myBagViewModel2.eventRecorder.initialization(new MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure(null, null, "", "facilityDetails", 3, null));
                        myBagViewModel2.showFarAwaySomethingWentWrongScreen();
                        return Unit.INSTANCE;
                    }
                    MyBagViewModel myBagViewModel3 = MyBagViewModel.this;
                    ScanAndGoStoresRepository scanAndGoStoresRepository = myBagViewModel3.storesRepository;
                    this.L$0 = p0Var;
                    this.L$1 = oneSourceId;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(oneSourceId);
                    this.L$3 = myBagViewModel3;
                    this.I$0 = 0;
                    this.label = 1;
                    Object storeSettings2 = scanAndGoStoresRepository.getStoreSettings(oneSourceId, this);
                    if (storeSettings2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = oneSourceId;
                    obj = storeSettings2;
                    myBagViewModel = myBagViewModel3;
                }
                if (MyBagViewModel.this.storeSettings != null) {
                    ScanAndGoSession scanAndGoSession = MyBagViewModel.this.session;
                    StoreSettings storeSettings3 = MyBagViewModel.this.storeSettings;
                    scanAndGoSession.setContinuousScannerAutoDismissInSeconds(storeSettings3 != null ? storeSettings3.getContinuousScannerAutoDismissInSeconds() : null);
                    storeSettings = MyBagViewModel.this.storeSettings;
                    if (storeSettings != null || (enableDiscountsInCart = storeSettings.getEnableDiscountsInCart()) == null) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = enableDiscountsInCart.booleanValue();
                    }
                    MyBagViewModel myBagViewModel4 = MyBagViewModel.this;
                    myBagViewModel4.setRefreshCartWhenRestore(myBagViewModel4.session.getEnableDiscountsInCart() != zBooleanValue);
                    MyBagViewModel.this.session.setEnableDiscountsInCart(zBooleanValue);
                    MyBagViewModel.this.validateGeolocationToggle(this.$isQRcode, this.$locationPermissionGranted);
                } else {
                    MyBagViewModel.this.bagStatesMutableLiveData.setValue(new BagStates.StoreSettingsError(MyBagViewModel.this.copyProvider.getBagErrorsTitle(), MyBagViewModel.this.copyProvider.getBagErrorsMessage()));
                    MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder2 = MyBagViewModel.this.eventRecorder;
                    if (oneSourceId == null) {
                        oneSourceId = "";
                    }
                    mobileCheckoutShoppingBagEventRecorder2.initialization(new MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure(null, null, oneSourceId, "clientSettingsRequestFailed", 3, null));
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            myBagViewModel = (MyBagViewModel) this.L$3;
            str = (String) this.L$1;
            ResultKt.throwOnFailure(obj);
            myBagViewModel.storeSettings = (StoreSettings) obj;
            oneSourceId = str;
            if (MyBagViewModel.this.storeSettings != null) {
                ScanAndGoSession scanAndGoSession2 = MyBagViewModel.this.session;
                StoreSettings storeSettings4 = MyBagViewModel.this.storeSettings;
                scanAndGoSession2.setContinuousScannerAutoDismissInSeconds(storeSettings4 != null ? storeSettings4.getContinuousScannerAutoDismissInSeconds() : null);
                storeSettings = MyBagViewModel.this.storeSettings;
                if (storeSettings != null) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = false;
                }
                MyBagViewModel myBagViewModel5 = MyBagViewModel.this;
                myBagViewModel5.setRefreshCartWhenRestore(myBagViewModel5.session.getEnableDiscountsInCart() != zBooleanValue);
                MyBagViewModel.this.session.setEnableDiscountsInCart(zBooleanValue);
                MyBagViewModel.this.validateGeolocationToggle(this.$isQRcode, this.$locationPermissionGranted);
            } else {
                MyBagViewModel.this.bagStatesMutableLiveData.setValue(new BagStates.StoreSettingsError(MyBagViewModel.this.copyProvider.getBagErrorsTitle(), MyBagViewModel.this.copyProvider.getBagErrorsMessage()));
                MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder3 = MyBagViewModel.this.eventRecorder;
                if (oneSourceId == null) {
                    oneSourceId = "";
                }
                mobileCheckoutShoppingBagEventRecorder3.initialization(new MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure(null, null, oneSourceId, "clientSettingsRequestFailed", 3, null));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$validateGeoLocation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$validateGeoLocation$1", f = "MyBagViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00391 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $locationPermissionGranted;
        final /* synthetic */ StoreSettings $storeSettings;
        int label;
        final /* synthetic */ MyBagViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00391(boolean z, MyBagViewModel myBagViewModel, StoreSettings storeSettings, Continuation<? super C00391> continuation) {
            super(2, continuation);
            this.$locationPermissionGranted = z;
            this.this$0 = myBagViewModel;
            this.$storeSettings = storeSettings;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00391(this.$locationPermissionGranted, this.this$0, this.$storeSettings, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String bagErrorsTitle;
            String locationValidatorLocationServicesNotInRangeDefaultStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$locationPermissionGranted) {
                Location locationC = this.this$0.locationMonitor.c(true);
                Facility facility = this.this$0.session.getFacility();
                ScanAndGoStoresRepository scanAndGoStoresRepository = this.this$0.storesRepository;
                Integer distanceInMeters = this.$storeSettings.getDistanceInMeters();
                if (scanAndGoStoresRepository.isStoreInAllowedDistance(distanceInMeters != null ? distanceInMeters.intValue() : MyBagViewModel.MINIMUM_DISTANCE_IN_METERS, this.this$0.getGeolocationCoordinatesToValidate(), locationC)) {
                    this.this$0.validateStoreStatus();
                } else {
                    this.this$0.eventRecorder.initialization(new MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure(null, null, SessionExtKt.getFacilityId(this.this$0.session), "notInRange", 3, null));
                    r0 r0Var = this.this$0.bagStatesMutableLiveData;
                    if (facility == null || (bagErrorsTitle = facility.getName()) == null) {
                        bagErrorsTitle = this.this$0.copyProvider.getBagErrorsTitle();
                    }
                    String locationValidatorLocationServicesNotInRangeTitle = this.this$0.copyProvider.getLocationValidatorLocationServicesNotInRangeTitle();
                    ScanAndGoCopyProvider scanAndGoCopyProvider = this.this$0.copyProvider;
                    if (facility == null || (locationValidatorLocationServicesNotInRangeDefaultStore = facility.getName()) == null) {
                        locationValidatorLocationServicesNotInRangeDefaultStore = this.this$0.copyProvider.getLocationValidatorLocationServicesNotInRangeDefaultStore();
                    }
                    r0Var.postValue(new BagStates.LocationTooFarAway(bagErrorsTitle, locationValidatorLocationServicesNotInRangeTitle, scanAndGoCopyProvider.locationValidatorLocationServicesNotInRangeDetail(locationValidatorLocationServicesNotInRangeDefaultStore), this.this$0.copyProvider.getLocationValidatorLocationServicesNotInRangeCta()));
                }
            } else {
                this.this$0.eventRecorder.initialization(new MobileCheckoutShoppingBagEventRecorder.InitializationParams.Failure(null, null, SessionExtKt.getFacilityId(this.this$0.session), "locationServicesOff", 3, null));
                this.this$0.showLocationServiceDisabled();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.bag.MyBagViewModel$validateStoreStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.bag.MyBagViewModel$validateStoreStatus$1", f = "MyBagViewModel.kt", i = {0, 0}, l = {770}, m = "invokeSuspend", n = {ScanAndGoApiPathConstants.PATH_FACILITY, "idStore"}, s = {"L$0", "L$1"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00401 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C00401(Continuation<? super C00401> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBagViewModel.this.new C00401(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Facility facility;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Facility facility2 = MyBagViewModel.this.session.getFacility();
                String oneSourceId = facility2 != null ? FacilityExtensionsKt.getOneSourceId(facility2) : null;
                if (oneSourceId != null) {
                    MyBagViewModel.this.bagStatesMutableLiveData.postValue(BagStates.LoadingState.INSTANCE);
                    ScanAndGoStoresRepository scanAndGoStoresRepository = MyBagViewModel.this.storesRepository;
                    this.L$0 = facility2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(oneSourceId);
                    this.label = 1;
                    Object objIsStoreOpen = scanAndGoStoresRepository.isStoreOpen(oneSourceId, this);
                    if (objIsStoreOpen == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    facility = facility2;
                    obj = objIsStoreOpen;
                } else {
                    MyBagViewModel.this.bagStatesMutableLiveData.postValue(new BagStates.ErrorState(MyBagViewModel.ERROR_STORE_NOT_SELECTED, MyBagViewModel.this.copyProvider.getBagErrorsTitle(), MyBagViewModel.this.copyProvider.getBagErrorsMessage()));
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            facility = (Facility) this.L$0;
            ResultKt.throwOnFailure(obj);
            Boolean bool = (Boolean) obj;
            if (bool == null) {
                MyBagViewModel.this.bagStatesMutableLiveData.postValue(new BagStates.ErrorState(MyBagViewModel.ERROR_STORE_NOT_SELECTED, MyBagViewModel.this.copyProvider.getBagErrorsTitle(), MyBagViewModel.this.copyProvider.getBagErrorsMessage()));
            } else if (Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
                MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder = MyBagViewModel.this.eventRecorder;
                String name = facility.getName();
                String str = name == null ? "" : name;
                String id = facility.getId();
                mobileCheckoutShoppingBagEventRecorder.initialization(new MobileCheckoutShoppingBagEventRecorder.InitializationParams.Success(null, null, id == null ? "" : id, str, 3, null));
                MyBagViewModel.this.navigateToScannerOrCheckStoredCart();
            } else {
                if (!Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
                    throw new NoWhenBranchMatchedException();
                }
                MyBagViewModel.this.bagStatesMutableLiveData.postValue(new BagStates.StoreClosedState(facility, MyBagViewModel.this.copyProvider.getBagNavBarTitle(), MyBagViewModel.this.copyProvider.getBagErrorsLocationNotAvailable(), MyBagViewModel.this.copyProvider.getBagErrorsFindAnotherStoreCta()));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MyBagViewModel(@NotNull ScanAndGoSession scanAndGoSession, @NotNull MyBagViewModelFactory myBagViewModelFactory, @NotNull ScanAndGoStoresRepository scanAndGoStoresRepository, @NotNull ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, @NotNull yn.l lVar, @NotNull ShoppingBagRepository shoppingBagRepository, @NotNull ProfileEnvironment profileEnvironment, @NotNull ScanAndGoCrashHelper scanAndGoCrashHelper, @NotNull com.disney.wdpro.commons.monitor.l lVar2, @NotNull ScanAndGoConfiguration scanAndGoConfiguration, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @NotNull MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder, @NotNull MobileCheckoutScannerEventRecorder mobileCheckoutScannerEventRecorder, @NotNull MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, @NotNull IsTutorialAlreadySeenUseCase isTutorialAlreadySeenUseCase) {
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        Intrinsics.checkNotNullParameter(myBagViewModelFactory, "viewModelFactory");
        Intrinsics.checkNotNullParameter(scanAndGoStoresRepository, "storesRepository");
        Intrinsics.checkNotNullParameter(scanAndGoAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(shoppingBagRepository, "shoppingBagRepository");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(scanAndGoCrashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(lVar2, "locationMonitor");
        Intrinsics.checkNotNullParameter(scanAndGoConfiguration, "scanAndGoConfiguration");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileCheckoutShoppingBagEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutScannerEventRecorder, "scannerEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutCheckoutEventRecorder, "checkoutEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "eventRecorderResourceWrapper");
        Intrinsics.checkNotNullParameter(isTutorialAlreadySeenUseCase, "isTutorialAlreadySeenUseCase");
        this.session = scanAndGoSession;
        this.viewModelFactory = myBagViewModelFactory;
        this.storesRepository = scanAndGoStoresRepository;
        this.analyticsHelper = scanAndGoAnalyticsHelper;
        this.facilityRepository = lVar;
        this.shoppingBagRepository = shoppingBagRepository;
        this.profileEnvironment = profileEnvironment;
        this.crashHelper = scanAndGoCrashHelper;
        this.locationMonitor = lVar2;
        this.scanAndGoConfiguration = scanAndGoConfiguration;
        this.copyProvider = scanAndGoCopyProvider;
        this.eventRecorder = mobileCheckoutShoppingBagEventRecorder;
        this.scannerEventRecorder = mobileCheckoutScannerEventRecorder;
        this.checkoutEventRecorder = mobileCheckoutCheckoutEventRecorder;
        this.eventRecorderResourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.isTutorialAlreadySeenUseCase = isTutorialAlreadySeenUseCase;
        this.bagStatesMutableLiveData = new r0<>();
        this.bagEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.prop65Warnings = new ArrayList<>();
    }

    public static /* synthetic */ f2 checkCartEmpty$default(MyBagViewModel myBagViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return myBagViewModel.checkCartEmpty(z);
    }

    private final f2 checkForStoredCart() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00271(null), 3, (Object) null);
    }

    public static /* synthetic */ f2 clearBag$default(MyBagViewModel myBagViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return myBagViewModel.clearBag(z);
    }

    private final List<String> createAsteriskList(List<String> prop65Warnings) {
        if (this.prop65Warnings.size() == 1) {
            return CollectionsKt.emptyList();
        }
        List<String> list = prop65Warnings;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(createAsteriskString(this.prop65Warnings.indexOf((String) it.next()) + 1));
        }
        return arrayList;
    }

    private final String createAsteriskString(int count) {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        if (1 <= count) {
            while (true) {
                sb.append(ASTERISK);
                if (i == count) {
                    break;
                }
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ void fetchCartSession$default(MyBagViewModel myBagViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        myBagViewModel.fetchCartSession(str);
    }

    private final List<FnbCommonsAnalyticsModel> getAnalyticsForGeolocationValidator() {
        Facility facility = this.session.getFacility();
        return CollectionsKt.listOf(new FnbCommonsAnalyticsModel[]{this.analyticsHelper.getGeolocationCheckoutActionClose(facility), this.analyticsHelper.getGeolocationCheckoutActionDismiss(facility), this.analyticsHelper.getGeolocationCheckoutStateTooFar(facility), this.analyticsHelper.getGeolocationCheckoutStateLocationReminder(facility), this.analyticsHelper.getGeolocationCheckoutActionOpenSettings(facility), this.analyticsHelper.getGeolocationCheckoutActionUserSettings(facility), this.analyticsHelper.getGeolocationCheckoutActionDismissLocationReminder()});
    }

    private final List<ContentModel> getContentOverridesForCheckoutGeolocationValidator() {
        String name;
        Facility facility = this.session.getFacility();
        if (facility == null || (name = facility.getName()) == null) {
            name = "";
        }
        String str = name;
        return CollectionsKt.listOf(new ContentModel[]{new ContentModel(this.copyProvider.getCheckoutLocationServicesRequiredTitle(), this.copyProvider.getCheckoutLocationServicesRequiredHeader(), this.copyProvider.getCheckoutLocationServicesRequiredSubHeader(), this.copyProvider.getCheckoutLocationServicesRequiredButton(), (String) null, cq.a.LOCATION_DISABLED, 16, (DefaultConstructorMarker) null), new ContentModel(this.copyProvider.getCheckoutPreciseLocationTitle(), this.copyProvider.getCheckoutPreciseLocationHeader(), this.copyProvider.getCheckoutPreciseLocationSubHeader(), this.copyProvider.getCheckoutPreciseLocationButton(), (String) null, cq.a.PRECISE_LOCATION, 16, (DefaultConstructorMarker) null), new ContentModel(str, this.copyProvider.getCheckoutTooFarLocationHeader(), this.copyProvider.checkoutTooFarLocationSubHeader(str), this.copyProvider.getCheckoutTooFarLocationButton(), (String) null, cq.a.TOO_FAR, 16, (DefaultConstructorMarker) null)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckoutViewModel.DisneyVisaDiscountDisclaimerState getDisneyVisaDisclaimerState() {
        if (this.session.getEnableDiscountsInCart()) {
            return this.session.getShoppingBag().isDisneyVisaDiscountApplied() ? new CheckoutViewModel.DisneyVisaDiscountDisclaimerState.DiscountReminder(this.copyProvider.getCheckoutVisaNoSelectedDiscountRemainder()) : CheckoutViewModel.DisneyVisaDiscountDisclaimerState.Hide.INSTANCE;
        }
        return CheckoutViewModel.DisneyVisaDiscountDisclaimerState.NoAction.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Coordinates> getGeolocationCoordinatesToValidate() {
        List<StoreSettings.Coordinate> geolocationCoordinates;
        List listB;
        Coordinates locationValidatorCoordinates;
        ArrayList arrayList = new ArrayList();
        Facility facility = this.session.getFacility();
        if (facility != null && (locationValidatorCoordinates = FacilityExtensionsKt.getLocationValidatorCoordinates(facility)) != null) {
            arrayList.add(locationValidatorCoordinates);
        }
        StoreSettings storeSettings = this.storeSettings;
        arrayList.addAll((storeSettings == null || (geolocationCoordinates = storeSettings.getGeolocationCoordinates()) == null || (listB = b.b(geolocationCoordinates)) == null) ? CollectionsKt.emptyList() : listB);
        return arrayList;
    }

    public static /* synthetic */ void getRefreshCartWhenRestore$annotations() {
    }

    public static /* synthetic */ f2 handleAnalytics$default(MyBagViewModel myBagViewModel, AnalyticsStatesAndActions analyticsStatesAndActions, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return myBagViewModel.handleAnalytics(analyticsStatesAndActions, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleGetItemError(Throwable throwable) {
        String addItemConnectivityError;
        ServiceError serviceError = new ServiceError(throwable);
        String bagErrorsTitle = this.copyProvider.getBagErrorsTitle();
        if (serviceError.isMaxQuantityReachedError()) {
            addItemConnectivityError = this.copyProvider.getMaxQuantityError();
        } else {
            bagErrorsTitle = this.copyProvider.getBagErrorsTitle();
            addItemConnectivityError = this.copyProvider.getAddItemConnectivityError();
        }
        String str = bagErrorsTitle;
        String str2 = addItemConnectivityError;
        this.analyticsHelper.trackActionCartUserAlert(this.session.getFacility(), str, str2);
        this.bagEventsMutableLiveData.postValue(new BagEvents.ShowBannerError(str, str2, null, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToScannerOrCheckStoredCart() {
        if (!this.session.getNavigateDirectToScannerFromStoreList()) {
            checkForStoredCart();
        } else {
            this.refreshCartWhenRestore = false;
            this.bagEventsMutableLiveData.postValue(BagEvents.NavigateDirectlyToScanner.INSTANCE);
        }
    }

    private final String prop65WarningsAsteriskWithSeparator(List<String> prop65Warnings) {
        return CollectionsKt.joinToString$default(createAsteriskList(prop65Warnings), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshCartSessionWithNewSkus() {
        this.refreshCartWhenRestore = false;
        List<String> list = this.externalSkus;
        fetchCartSession(list != null ? (String) CollectionsKt.firstOrNull(list) : null);
        this.externalSkus = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 removeItemFromBagAndRefresh(MyBagItemDelegateAdapter.Model itemToRemove, List<MyBagItemDelegateAdapter.Model> items) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00351(itemToRemove, items, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scannerAddItemFailureEvent(String sku, Throwable throwable) {
        this.scannerEventRecorder.addItem(nq.a.PriceCheckScanner.getSection(), new MobileCheckoutScannerEventRecorder.AddItem.Failure(null, null, SessionExtKt.getFacilityId(this.session), sku, this.eventRecorderResourceWrapper.scannerAddItemLogFailure(sku), null, com.disney.wdpro.fnb.commons.util.z.a(throwable), 35, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scannerAddItemSuccessEvent(String sku) {
        this.scannerEventRecorder.addItem(nq.a.PriceCheckScanner.getSection(), new MobileCheckoutScannerEventRecorder.AddItem.Success(null, null, SessionExtKt.getFacilityId(this.session), sku, this.eventRecorderResourceWrapper.scannerAddItemLog(sku), 3, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ f2 setSelectedStore$default(MyBagViewModel myBagViewModel, String str, List list, StoreSettings storeSettings, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            storeSettings = null;
        }
        return myBagViewModel.setSelectedStore(str, list, storeSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFarAwaySomethingWentWrongScreen() {
        r0<BagStates> r0Var = this.bagStatesMutableLiveData;
        String bagErrorsTitle = this.copyProvider.getBagErrorsTitle();
        String locationValidatorLocationServicesNotInRangeTitle = this.copyProvider.getLocationValidatorLocationServicesNotInRangeTitle();
        ScanAndGoCopyProvider scanAndGoCopyProvider = this.copyProvider;
        r0Var.postValue(new BagStates.LocationTooFarAway(bagErrorsTitle, locationValidatorLocationServicesNotInRangeTitle, scanAndGoCopyProvider.locationValidatorLocationServicesNotInRangeDetail(scanAndGoCopyProvider.getLocationValidatorLocationServicesNotInRangeDefaultStore()), this.copyProvider.getLocationValidatorLocationServicesNotInRangeCta()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showRestoredCart() {
        List<ScanAndGoParcelableViewType> listCreateRecyclerViewModels = this.viewModelFactory.createRecyclerViewModels(this.session.getFacility(), this.session.getShoppingBag().getItems(), this.session.getShoppingBag().getSubtotal(), this.session.getEnableDiscountsInCart());
        this.dvicContentRequested = false;
        this.bagStatesMutableLiveData.postValue(new BagStates.RestoredCart(this.session.getFacility(), listCreateRecyclerViewModels, this.session.getShoppingBag().getSubtotal(), getDisneyVisaDisclaimerState(), this.refreshCartWhenRestore, new RestoredCartCopyModel(this.copyProvider.getBagNavBarTitle(), this.copyProvider.getBagRestoreDialogTitle(), this.copyProvider.getBagRestoreDialogMessage(), this.copyProvider.getBagRestoreDialogConfirmCTA(), this.copyProvider.getBagRestoreDialogDenyCTA()), new BagCheckoutModel(this.copyProvider.getBagCheckout(), this.copyProvider.getBagScanCTA(), this.copyProvider.getBagSubtotal(), this.copyProvider.getBagWhereIsMyDiscount())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showRestoredCartError(Function0<Unit> onRetry) {
        this.bagStatesMutableLiveData.postValue(new BagStates.RestoredCartError(this.session.getFacility(), this.viewModelFactory.createRecyclerViewModels(this.session.getFacility(), this.session.getShoppingBag().getItems(), this.session.getShoppingBag().getSubtotal(), this.session.getEnableDiscountsInCart()), this.session.getShoppingBag().getSubtotal(), getDisneyVisaDisclaimerState(), this.copyProvider.getBagNavBarTitle(), new BagCheckoutModel(this.copyProvider.getBagCheckout(), this.copyProvider.getBagScanCTA(), this.copyProvider.getBagSubtotal(), this.copyProvider.getBagWhereIsMyDiscount()), this.copyProvider.getBagErrorsTitle(), this.copyProvider.getBagErrorsMessage(), onRetry));
    }

    private final boolean skipQRCodeGeolocationValidation(boolean isQRcode, StoreSettings storeSettings) {
        return isQRcode && storeSettings.getEnableQRCodeBypassForGeolocationValidation();
    }

    private final boolean skipQRCodeGeolocationValidationForCheckout(boolean isQRcode, StoreSettings storeSettings) {
        return isQRcode && storeSettings.getEnableQRCodeBypassForCheckoutGeolocationValidation();
    }

    public static /* synthetic */ void startFlow$default(MyBagViewModel myBagViewModel, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            z4 = false;
        }
        myBagViewModel.startFlow(z, z2, z3, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DvicBannerDelegateAdapter.Model toDaModel(DvicBannerContent dvicBannerContent) {
        if (dvicBannerContent != null) {
            return new DvicBannerDelegateAdapter.Model(dvicBannerContent.getIconCode(), dvicBannerContent.getPromoText(), dvicBannerContent.getDisclaimerText(), dvicBannerContent.getLinkText(), dvicBannerContent.getAnalytics(), dvicBannerContent.getDeepLinkUrl());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackNewRelicContentError(BagItem bagItem) {
        String str;
        if (!bagItem.getHasImage()) {
            str = ScanAndGoCrashHelperErrorDesc.CONTENT_ERROR_NO_IMAGE;
        } else if (bagItem.getHasPrice()) {
            str = !bagItem.getHasName() ? ScanAndGoCrashHelperErrorDesc.CONTENT_ERROR_NO_DESCRIPTION : null;
        } else {
            str = ScanAndGoCrashHelperErrorDesc.CONTENT_ERROR_NO_PRICE;
        }
        if (str != null) {
            this.crashHelper.recordContentError(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateGeolocationToggle(boolean isQRcode, boolean locationPermissionGranted) {
        StoreSettings storeSettings = this.storeSettings;
        if (storeSettings != null) {
            if (!storeSettings.getEnableGeolocationValidation() || skipQRCodeGeolocationValidation(isQRcode, storeSettings)) {
                validateStoreStatus();
            } else {
                validateGeoLocation(storeSettings, locationPermissionGranted);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 validateStoreStatus() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00401(null), 3, (Object) null);
    }

    private final Map<String, String> warningsIndicatorForItem() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (CartItemWithDiscounts cartItemWithDiscounts : this.session.getShoppingBag().getItems()) {
            List<String> prop65Warnings = BagItemsExtKt.getProp65Warnings(cartItemWithDiscounts);
            List<String> list = prop65Warnings;
            if (list != null && !list.isEmpty()) {
                linkedHashMap.put(cartItemWithDiscounts.getSku(), prop65WarningsAsteriskWithSeparator(prop65Warnings));
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final f2 addItemToCart(@NotNull CartItemWithDiscounts cartItem) {
        Intrinsics.checkNotNullParameter(cartItem, "cartItem");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(cartItem, null), 3, (Object) null);
    }

    @NotNull
    public final f2 checkCartEmpty(boolean dismissFlow) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00251(dismissFlow, null), 3, (Object) null);
    }

    public final void checkFeesDisclaimerVisibility() {
        SignedCart cart;
        CartSession cartSession = this.session.getShoppingBag().getCartSession();
        String str = null;
        Float feeTotal = (cartSession == null || (cart = cartSession.getCart()) == null) ? null : cart.getFeeTotal();
        int i = 2;
        boolean z = false;
        if (feeTotal == null || feeTotal.floatValue() <= 0.0f) {
            this.bagEventsMutableLiveData.setValue(new BagEvents.FeesDisclaimer(z, str, i, str));
            return;
        }
        String bagFeesDisclaimer = this.copyProvider.getBagFeesDisclaimer();
        if (bagFeesDisclaimer == null || bagFeesDisclaimer.length() == 0) {
            this.bagEventsMutableLiveData.setValue(new BagEvents.FeesDisclaimer(z, str, i, str));
        } else {
            this.bagEventsMutableLiveData.setValue(new BagEvents.FeesDisclaimer(true, bagFeesDisclaimer));
        }
    }

    public final void checkForDvicBannerEligibility() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00261(null), 3, (Object) null);
    }

    @NotNull
    public final f2 clearBag(boolean itemWasRemoved) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00281(itemWasRemoved, null), 3, (Object) null);
    }

    public final void fetchCartSession(@Nullable String newSkuItem) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00291(newSkuItem, null), 3, (Object) null);
    }

    @NotNull
    public final m0<BagEvents> getBagEventsLiveData() {
        return this.bagEventsMutableLiveData;
    }

    @NotNull
    public final m0<BagStates> getBagStatesLiveData() {
        return this.bagStatesMutableLiveData;
    }

    @NotNull
    public final String getEnvironment() {
        String upperCase = ScanAndGoUtilsKt.getSiteOrEmpty(this.profileEnvironment).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final boolean getRefreshCartWhenRestore() {
        return this.refreshCartWhenRestore;
    }

    @NotNull
    public final f2 handleAnalytics(@NotNull AnalyticsStatesAndActions analytic, @Nullable String alertMessage) {
        Intrinsics.checkNotNullParameter(analytic, "analytic");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00301(analytic, alertMessage, null), 3, (Object) null);
    }

    public final void keepBag() {
        refreshCartSessionWithNewSkus();
    }

    public final void notKeepingBag() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00311(null), 3, (Object) null);
    }

    public final void onAnalyticsSwipeableBagItem(@NotNull MyBagItemDelegateAdapter.Model item, @NotNull AnalyticsStatesAndActions analyticsAction) {
        CartItemWithDiscounts item2;
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        Intrinsics.checkNotNullParameter(analyticsAction, "analyticsAction");
        String uuid = item.getUuid();
        if (uuid == null || (item2 = this.session.getShoppingBag().getItem(uuid)) == null) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[analyticsAction.ordinal()];
        if (i == 1) {
            this.analyticsHelper.trackActionCartItemStepCounterRemove(this.session.getFacility(), BagItemsExtKt.toBagItem(item2));
        } else if (i == 2) {
            this.analyticsHelper.trackActionCartItemStepCounterCancel(this.session.getFacility(), BagItemsExtKt.toBagItem(item2));
        } else {
            if (i != 3) {
                return;
            }
            this.analyticsHelper.trackActionSwipeRemove(this.session.getFacility(), BagItemsExtKt.toBagItem(item2));
        }
    }

    public final void onChangeQuantityItem(@NotNull MyBagItemDelegateAdapter.Model item, int newQuantity) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00321(item, newQuantity, null), 3, (Object) null);
    }

    public final void onCheckoutLocationValidatorResult(@NotNull ActivityResult activityResult) {
        MobileCheckoutCheckoutEventRecorder.ErrorType errorType;
        Bundle extras;
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        Intent intentA = activityResult.a();
        Integer numValueOf = (intentA == null || (extras = intentA.getExtras()) == null) ? null : Integer.valueOf(extras.getInt("LOCATION_VALIDATION_RESULT"));
        if (activityResult.b() == -1) {
            int iOrdinal = cq.b.InRange.ordinal();
            if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
                this.checkoutEventRecorder.initialization(new MobileCheckoutCheckoutEventRecorder.InitializationParams.Success(null, null, SessionExtKt.getFacilityId(this.session), !this.byPassGeolocationValidationForCheckout, 3, null));
                this.bagEventsMutableLiveData.postValue(BagEvents.OpenCheckout.INSTANCE);
                return;
            }
        }
        MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder = this.checkoutEventRecorder;
        String facilityId = SessionExtKt.getFacilityId(this.session);
        boolean z = !this.byPassGeolocationValidationForCheckout;
        int iOrdinal2 = cq.b.LocationPermissionDisabled.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal2) {
            errorType = MobileCheckoutCheckoutEventRecorder.ErrorType.LocationServicesOff;
        } else {
            int iOrdinal3 = cq.b.TooFar.ordinal();
            if (numValueOf != null && numValueOf.intValue() == iOrdinal3) {
                errorType = MobileCheckoutCheckoutEventRecorder.ErrorType.NotInRange;
            } else {
                errorType = (numValueOf != null && numValueOf.intValue() == cq.b.Dismiss.ordinal()) ? MobileCheckoutCheckoutEventRecorder.ErrorType.LocationValidationCancelled : MobileCheckoutCheckoutEventRecorder.ErrorType.Unknown;
            }
        }
        mobileCheckoutCheckoutEventRecorder.initialization(new MobileCheckoutCheckoutEventRecorder.InitializationParams.Failure(null, null, facilityId, errorType, z, 3, null));
    }

    public final void openAppSettings() {
        if (this.session.getNavigateDirectToScannerFromStoreList()) {
            restoreCart();
        }
        this.bagEventsMutableLiveData.setValue(BagEvents.OpenAppSettings.INSTANCE);
    }

    public final void openDiscountsFaqLink() {
        String discountFaqURL = this.scanAndGoConfiguration.getDiscountFaqURL();
        if (discountFaqURL == null || discountFaqURL.length() == 0) {
            return;
        }
        this.bagEventsMutableLiveData.setValue(new BagEvents.OpenDiscountsFaqLink(this.copyProvider.getBagWhereIsMyDiscount(), discountFaqURL));
    }

    @NotNull
    public final f2 openScannerRequested() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00331(null), 3, (Object) null);
    }

    public final void recordDisplaySecondarySignInBegin() {
        this.eventRecorder.displaySecondarySignIn(new MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Begin(null, null, SessionExtKt.getFacilityId(this.session), 3, null));
    }

    public final void recordDisplaySecondarySignInFailure() {
        this.eventRecorder.displaySecondarySignIn(new MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Failure(null, null, SessionExtKt.getFacilityId(this.session), null, 11, null));
    }

    public final void recordDisplaySecondarySignInSuccess() {
        this.eventRecorder.displaySecondarySignIn(new MobileCheckoutShoppingBagEventRecorder.DisplaySecondarySignInParams.Success(null, null, SessionExtKt.getFacilityId(this.session), 3, null));
    }

    @NotNull
    public final f2 removeBagItem(@NotNull MyBagItemDelegateAdapter.Model item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00341(item, this, null), 3, (Object) null);
    }

    @NotNull
    public final f2 restoreCart() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00361(null), 3, (Object) null);
    }

    public final void restoreCartIfNotEmpty() {
        if (this.session.getShoppingBag().isEmpty()) {
            return;
        }
        restoreCart();
    }

    public final void setRefreshCartWhenRestore(boolean z) {
        this.refreshCartWhenRestore = z;
    }

    @NotNull
    public final f2 setSelectedStore(@NotNull String facilityId, @Nullable List<String> externalSkus, @Nullable StoreSettings storeSettings) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00371(storeSettings, externalSkus, facilityId, null), 3, (Object) null);
    }

    public final void showCameraPermissionsAreDenied() {
        this.bagStatesMutableLiveData.postValue(new BagStates.CameraPermissionsAreDenied(this.copyProvider.getPriceCheckerDialogCameraSettingsTitle(), this.copyProvider.priceCheckerDialogCameraSettingsMessage(getEnvironment()), this.copyProvider.getPriceCheckerDialogCameraSettingsSettingsCTA(), this.copyProvider.getPriceCheckerDialogCameraSettingsDismissCTA()));
    }

    public final void showEnableLocationMessage(@NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        this.bagStatesMutableLiveData.postValue(new BagStates.EnableLocationMessage(this.copyProvider.getBagErrorsLocationPermissionDenied(), permissions, grantResults));
    }

    public final void showLocationPermissionsAreDenied() {
        this.bagStatesMutableLiveData.postValue(new BagStates.LocationPermissionsAreDenied(this.copyProvider.getLocationValidatorLocationServiceOffTitle(), this.copyProvider.getLocationValidatorLocationServiceOffDetail(), this.copyProvider.getLocationValidatorLocationServiceOffSettingsCta(), this.copyProvider.getLocationValidatorLocationServiceOffCancelCta()));
    }

    public final void showLocationServiceDisabled() {
        this.bagStatesMutableLiveData.postValue(new BagStates.LocationServicesDisabled(this.copyProvider.getLocationValidatorLocationServiceOffTitle(), this.copyProvider.getLocationValidatorLocationServiceOffDetail(), this.copyProvider.getLocationValidatorLocationServiceOffCta()));
    }

    public final void showPrivacySettingsMessage() {
        this.bagStatesMutableLiveData.postValue(new BagStates.PrivacySettingsMessage(this.copyProvider.getBagErrorsPrivacyErrorTitle(), this.copyProvider.getBagErrorsPrivacyErrorMessage()));
    }

    public final void startFlow(boolean isQRcode, boolean locationPermissionGranted, boolean isFromPriceCheck, boolean navigateDirectlyToScanner) {
        this.isQrCode = isQRcode;
        this.isPriceCheck = isFromPriceCheck;
        this.session.setNavigateDirectToScannerFromStoreList(navigateDirectlyToScanner);
        this.bagStatesMutableLiveData.setValue(BagStates.LoadingState.INSTANCE);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00381(isQRcode, locationPermissionGranted, null), 3, (Object) null);
    }

    public final void trackActionViewTutorial() {
        Facility facility = this.session.getFacility();
        this.analyticsHelper.trackActionViewTutorial(facility != null ? facility.getName() : null, facility != null ? facility.getId() : null);
        MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder = this.eventRecorder;
        String id = facility != null ? facility.getId() : null;
        if (id == null) {
            id = "";
        }
        mobileCheckoutShoppingBagEventRecorder.displayTutorial(new MobileCheckoutShoppingBagEventRecorder.DisplayTutorialParams.Begin(null, null, id, 3, null));
    }

    public final void updateCartSession(@NotNull CartSession newCartSession) {
        Intrinsics.checkNotNullParameter(newCartSession, "newCartSession");
        boolean z = newCartSession.getCart().getCartItems().size() > this.session.getShoppingBag().countItems();
        this.session.setCartSession(newCartSession);
        if (!z) {
            restoreCart();
            return;
        }
        CartItemWithDiscounts cartItemWithDiscounts = (CartItemWithDiscounts) CollectionsKt.firstOrNull(newCartSession.getCart().getCartItems());
        if (cartItemWithDiscounts != null) {
            addItemToCart(cartItemWithDiscounts);
        }
    }

    public final void updateProp65WarningsSection() {
        String text;
        if (this.scanAndGoConfiguration.getProp65Enabled()) {
            List<CartItemWithDiscounts> items = this.session.getShoppingBag().getItems();
            this.prop65Warnings.clear();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                List<Prop65Warning> prop65Warnings = ((CartItemWithDiscounts) next).getProp65Warnings();
                if (!(prop65Warnings == null || prop65Warnings.isEmpty())) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                List<Prop65Warning> prop65Warnings2 = ((CartItemWithDiscounts) it2.next()).getProp65Warnings();
                if (prop65Warnings2 != null) {
                    for (Prop65Warning prop65Warning : prop65Warnings2) {
                        if (!CollectionsKt.contains(arrayList, prop65Warning.getText()) && (text = prop65Warning.getText()) != null && text.length() != 0) {
                            arrayList.add(prop65Warning.getText());
                        }
                    }
                }
            }
            List listFilterNotNull = CollectionsKt.filterNotNull(arrayList);
            ArrayList<String> arrayList3 = new ArrayList();
            for (Object obj : listFilterNotNull) {
                if (((String) obj).length() > 0) {
                    arrayList3.add(obj);
                }
            }
            for (String str : arrayList3) {
                if (!this.prop65Warnings.contains(str)) {
                    this.prop65Warnings.add(str);
                }
            }
            List listFilterNotNull2 = CollectionsKt.filterNotNull(this.prop65Warnings);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : listFilterNotNull2) {
                if (((String) obj2).length() > 0) {
                    arrayList4.add(obj2);
                }
            }
            List arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            int i = 0;
            for (Object obj3 : arrayList4) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str2 = (String) obj3;
                arrayList5.add(new FooterProp65WarningDelegateAdapter.Model(str2, createAsteriskString(this.prop65Warnings.indexOf(str2) + 1), i != CollectionsKt.getLastIndex(this.prop65Warnings)));
                i = i2;
            }
            if (items.size() == 1 && this.prop65Warnings.size() == 1) {
                String str3 = this.prop65Warnings.get(0);
                Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                arrayList5 = CollectionsKt.listOf(new FooterProp65WarningDelegateAdapter.Model(str3, null, false, 6, null));
            }
            this.bagEventsMutableLiveData.setValue(new BagEvents.Prop65Warnings(arrayList5, warningsIndicatorForItem()));
        }
    }

    public final void validateGeoLocation(@NotNull StoreSettings storeSettings, boolean locationPermissionGranted) {
        Intrinsics.checkNotNullParameter(storeSettings, "storeSettings");
        this.bagStatesMutableLiveData.setValue(BagStates.LoadingState.INSTANCE);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00391(locationPermissionGranted, this, storeSettings, null), 3, (Object) null);
    }

    public final void validatePassToCheckout() {
        StoreSettings storeSettings = this.storeSettings;
        if (storeSettings != null) {
            this.eventRecorder.checkOut(new MobileCheckoutShoppingBagEventRecorder.CheckoutParams.Begin(null, null, SessionExtKt.getFacilityId(this.session), 3, null));
            this.byPassGeolocationValidationForCheckout = !storeSettings.getEnableCheckoutGeolocationValidation() || skipQRCodeGeolocationValidationForCheckout(this.isQrCode, storeSettings);
            this.checkoutEventRecorder.initialization(new MobileCheckoutCheckoutEventRecorder.InitializationParams.Begin(null, null, SessionExtKt.getFacilityId(this.session), !this.byPassGeolocationValidationForCheckout, 3, null));
            if (this.byPassGeolocationValidationForCheckout) {
                this.bagEventsMutableLiveData.postValue(BagEvents.OpenCheckout.INSTANCE);
                return;
            }
            com.disney.wdpro.commons.livedata.b<BagEvents> bVar = this.bagEventsMutableLiveData;
            String locationValidatorLocationServiceOffTitle = this.copyProvider.getLocationValidatorLocationServiceOffTitle();
            Integer distanceInMeters = storeSettings.getDistanceInMeters();
            bVar.postValue(new BagEvents.ValidateCheckoutGeolocation(locationValidatorLocationServiceOffTitle, distanceInMeters != null ? distanceInMeters.intValue() : MINIMUM_DISTANCE_IN_METERS, getGeolocationCoordinatesToValidate(), getContentOverridesForCheckoutGeolocationValidator(), getAnalyticsForGeolocationValidator()));
        }
    }
}
