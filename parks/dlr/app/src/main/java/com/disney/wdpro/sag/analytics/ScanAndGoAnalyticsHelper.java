package com.disney.wdpro.sag.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.analytics.FnbCommonsAnalyticsModel;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapper;
import com.disney.wdpro.sag.analytics.model.ProductAnalytic;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.ext.PaymentExtKt;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.data.datasource.database.orders.Order;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderItem;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderPaymentMethod;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderStore;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeViewModel;
import com.disney.wdpro.sag.stores.adapter.ScanAndGoStoreItemDelegateAdapter;
import com.disney.wdpro.sag.tutorial.model.TutorialAnalytics;
import com.disney.wdpro.sag.util.FacilityUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import dp.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 Ã\u00012\u00020\u0001:\u0002Ã\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u001eJ%\u0010$\u001a\u00020\u00142\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170!2\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%J%\u0010(\u001a\u00020\u00142\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)JK\u0010-\u001a\u00020\u00142\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010&2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170!2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010!H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u0010\u001eJ\u001f\u00104\u001a\u00020\u00142\u0006\u00103\u001a\u0002022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010\u001cJ[\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0?2\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010!2\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\n\b\u0002\u0010;\u001a\u0004\u0018\u0001092\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b@\u0010AJ7\u0010B\u001a\u00020\f2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010!2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bB\u0010CJ-\u0010D\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002070!2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010!H\u0002¢\u0006\u0004\bD\u0010EJ'\u0010F\u001a\u00020\f2\u0006\u0010\u0018\u001a\u0002072\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010!H\u0002¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\f2\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010!H\u0002¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\u0014¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00020\u00142\u0006\u0010L\u001a\u00020\n¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u0014¢\u0006\u0004\bO\u0010KJ\u001b\u0010Q\u001a\u00020\u00142\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\n0!¢\u0006\u0004\bQ\u0010RJ)\u0010U\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bU\u0010VJ1\u0010Z\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f2\b\u0010W\u001a\u0004\u0018\u00010\f2\u0006\u0010Y\u001a\u00020XH\u0016¢\u0006\u0004\bZ\u0010[J)\u0010]\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f2\b\u0010\\\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\b]\u0010^J\u001f\u0010_\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\fH\u0016¢\u0006\u0004\b_\u0010`J\u001f\u0010a\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\fH\u0016¢\u0006\u0004\ba\u0010`J\u001f\u0010b\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bb\u0010cJ\u001f\u0010d\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\bd\u0010eJ\u001f\u0010g\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010f\u001a\u00020\f¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bi\u0010\u001eJ)\u0010j\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bj\u0010VJ1\u0010l\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f2\b\u0010W\u001a\u0004\u0018\u00010\f2\u0006\u0010k\u001a\u00020XH\u0016¢\u0006\u0004\bl\u0010[J\u001f\u0010m\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\fH\u0016¢\u0006\u0004\bm\u0010`J\u001f\u0010n\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\fH\u0016¢\u0006\u0004\bn\u0010`J7\u0010q\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f2\u0006\u0010o\u001a\u00020\f2\u0006\u0010p\u001a\u00020\f2\u0006\u0010f\u001a\u00020\fH\u0016¢\u0006\u0004\bq\u0010rJ\u001f\u0010s\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bs\u0010cJ\u001f\u0010t\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\bt\u0010eJ\u001d\u0010u\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f¢\u0006\u0004\bu\u0010`J\u001d\u0010v\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f¢\u0006\u0004\bv\u0010`J%\u0010w\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f2\u0006\u0010p\u001a\u00020\f¢\u0006\u0004\bw\u0010xJ\r\u0010y\u001a\u00020\u0014¢\u0006\u0004\by\u0010KJ\r\u0010z\u001a\u00020\u0014¢\u0006\u0004\bz\u0010KJ\r\u0010{\u001a\u00020\u0014¢\u0006\u0004\b{\u0010KJ&\u0010\u007f\u001a\u00020\u00142\f\u0010}\u001a\b\u0012\u0004\u0012\u00020|0!2\b\u0010~\u001a\u0004\u0018\u000109¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0019\u0010\u0082\u0001\u001a\u00020\u00142\u0007\u0010\u0081\u0001\u001a\u00020\u0017¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J&\u0010\u0084\u0001\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020|0!¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J*\u0010\u0086\u0001\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J0\u0010\u008b\u0001\u001a\u00020\u00142\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\f¢\u0006\u0005\b\u008b\u0001\u0010xJ.\u0010\u008d\u0001\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010=2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\f2\u0007\u0010\u008c\u0001\u001a\u00020X¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J+\u0010\u0090\u0001\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0007\u0010\u008f\u0001\u001a\u00020\u0012¢\u0006\u0006\b\u0090\u0001\u0010\u0087\u0001J!\u0010\u0091\u0001\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0005\b\u0091\u0001\u0010eJ!\u0010\u0092\u0001\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0005\b\u0092\u0001\u0010eJ!\u0010\u0093\u0001\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0005\b\u0093\u0001\u0010eJ0\u0010\u0095\u0001\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\f¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0098\u0001\u001a\u00020\u00142\u0007\u0010\u0097\u0001\u001a\u00020X¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\u0014¢\u0006\u0005\b\u009a\u0001\u0010KJ\u000f\u0010\u009b\u0001\u001a\u00020\u0014¢\u0006\u0005\b\u009b\u0001\u0010KJH\u0010\u009c\u0001\u001a\u00020\u00142\f\u00108\u001a\b\u0012\u0004\u0012\u00020|0!2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002092\u000b\b\u0002\u0010\u0094\u0001\u001a\u0004\u0018\u00010\f2\u000b\b\u0002\u0010\u008a\u0001\u001a\u0004\u0018\u00010\f¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001f\u0010\u009e\u0001\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f¢\u0006\u0005\b\u009e\u0001\u0010`J\u001f\u0010\u009f\u0001\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f¢\u0006\u0005\b\u009f\u0001\u0010`J\u001f\u0010 \u0001\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f¢\u0006\u0005\b \u0001\u0010`J\u001a\u0010¡\u0001\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001a\u0010£\u0001\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0006\b£\u0001\u0010¢\u0001J%\u0010§\u0001\u001a\u00020\u00142\n\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u00012\u0007\u0010¦\u0001\u001a\u00020X¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001c\u0010©\u0001\u001a\u00020\u00142\n\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u0001¢\u0006\u0006\b©\u0001\u0010ª\u0001J&\u0010«\u0001\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u0001¢\u0006\u0006\b«\u0001\u0010¬\u0001J#\u0010\u00ad\u0001\u001a\u00020\u00142\b\u0010T\u001a\u0004\u0018\u00010\f2\b\u0010S\u001a\u0004\u0018\u00010\f¢\u0006\u0005\b\u00ad\u0001\u0010`J.\u0010®\u0001\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0?2\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\fH\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001JX\u0010²\u0001\u001a\u00020\u00142\u0006\u00103\u001a\u0002022\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010&2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170!2\u0012\b\u0002\u0010±\u0001\u001a\u000b\u0012\u0005\u0012\u00030°\u0001\u0018\u00010!¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001b\u0010µ\u0001\u001a\u00030´\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0011\u0010·\u0001\u001a\u00030´\u0001¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001b\u0010¹\u0001\u001a\u00030´\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0006\b¹\u0001\u0010¶\u0001J\u001b\u0010º\u0001\u001a\u00030´\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0006\bº\u0001\u0010¶\u0001J\u001b\u0010»\u0001\u001a\u00030´\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0006\b»\u0001\u0010¶\u0001J\u001b\u0010¼\u0001\u001a\u00030´\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0006\b¼\u0001\u0010¶\u0001J\u001b\u0010½\u0001\u001a\u00030´\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0006\b½\u0001\u0010¶\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010¾\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010¿\u0001R\u0017\u0010Â\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001¨\u0006Ä\u0001"}, d2 = {"Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "Lcom/disney/wdpro/sag/common/analytics/MMCPriceCheckBaseAnalytics;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapper;", "productMapper", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAppAnalytics;", "appAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapper;Lcom/disney/wdpro/sag/analytics/ScanAndGoAppAnalytics;)V", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;", "storeItem", "", "getStoreItemAnalytics", "(Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;)Ljava/lang/String;", "action", "Lcom/disney/wdpro/facility/model/Facility;", ScanAndGoApiPathConstants.PATH_FACILITY, "", "numberOfItemsInCart", "", "trackActionViewCart", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;I)V", "Lcom/disney/wdpro/sag/data/model/BagItem;", "product", "trackActionAddCartSuccess", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/sag/data/model/BagItem;)V", "trackActionMobileCheckout", "(Ljava/lang/String;)V", "trackActionAddCardManual", "(Lcom/disney/wdpro/facility/model/Facility;)V", "trackActionAddCardScan", "trackActionUseDifferentCard", "", "productList", "storeName", "trackDisneyCardAdd", "(Ljava/util/List;Ljava/lang/String;)V", "", "contextMap", "trackNotEnoughBalance", "(Ljava/util/Map;)V", "bagItems", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "orderPaymentMethods", "trackPaymentUnsuccessful", "(Ljava/util/Map;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/List;Ljava/util/List;)V", "trackActionDPay", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;)V", "trackStateScanDPay", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "paymentsAnalyticsEvent", "trackScanResultAnalyticsActionDPay", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Lcom/disney/wdpro/facility/model/Facility;)V", "trackPaymentAction", "Lcom/disney/wdpro/sag/analytics/model/ProductAnalytic;", RecommenderServiceConstants.PRODUCTS, "", "subtotal", "totalDiscount", "event", "Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", ScanAndGoApiPathConstants.PATH_ORDER, "", "getAnalyticsContext", "(Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;)Ljava/util/Map;", "getProductsStringFromProductAnalytic", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;)Ljava/lang/String;", "getProductsStringForPaymentError", "(Ljava/util/List;Ljava/util/List;)Ljava/lang/String;", "getProductStringForPaymentError", "(Lcom/disney/wdpro/sag/analytics/model/ProductAnalytic;Ljava/util/List;)Ljava/lang/String;", "getAnalyticDiscounts", "(Ljava/util/List;)Ljava/lang/String;", "trackStateStoreList", "()V", "storeItemSelected", "trackActionSelectedStore", "(Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;)V", "trackActionPurchaseHistory", "storesItemsShown", "trackActionModuleImpression", "(Ljava/util/List;)V", "facilityId", "facilityName", "trackStateScan", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "searchKeyword", "", "scanSuccessful", "trackActionScan", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toggle", "trackActionFlashlightToggle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "trackActionExitScanner", "(Ljava/lang/String;Ljava/lang/String;)V", "trackActionOpenManualSearch", "trackActionViewCartScanner", "(Lcom/disney/wdpro/facility/model/Facility;I)V", "trackActionScannerAddCartSuccess", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/sag/data/model/BagItem;)V", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "trackStateProductDetailsToast", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;)V", "trackActionCloseProductDetailsToast", "trackStateManualSearch", "searchSuccessful", "trackActionManualSearch", "trackActionOnOpenScanner", "trackActionExitManualSearch", "alertTitle", "alertMessage", "trackEnterBarcodeUserAlert", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionViewCartManual", "trackActionManualAddCartSuccess", "trackStateEmptyBag", "trackActionOpenScanner", "trackStateLocationNotSoFast", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionEnableLocationServices", "trackActionDismissMobileCheckout", "trackActionCloseMobileCheckout", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "cartItems", "subTotal", "trackStateCart", "(Ljava/util/List;Ljava/lang/Float;)V", "bagItem", "trackActionCartRemovalProduct", "(Lcom/disney/wdpro/sag/data/model/BagItem;)V", "trackActionCheckout", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/util/List;)V", "trackActionSuccessfulAddToCart", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/sag/data/model/BagItem;I)V", "pageDetailName", "oneSourceId", "message", "trackActionDvicShoppingBagBannerClick", "isPurchase", "trackActionDvicConfirmationBannerClick", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;Ljava/lang/String;Z)V", "newQuantity", "trackActionCartItemStepCounter", "trackActionCartItemStepCounterRemove", "trackActionCartItemStepCounterCancel", "trackActionSwipeRemove", "title", "trackActionCartUserAlert", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;Ljava/lang/String;)V", "hasPastOrders", "trackStatePurchaseHistory", "(Z)V", "trackActionViewOrderDetails", "trackStatePurchaseHistoryOrderDetails", "trackStateCheckout", "(Ljava/util/List;FFLjava/lang/String;Ljava/lang/String;)V", "trackActionExitCheckout", "trackActionDiscountHelp", "trackActionPurchaseButtonClicked", "trackStateOrderConfirmation", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;)V", "trackActionDoneShopping", "Lcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;", "model", "isFirstTimeLaunched", "trackStateTutorialStep", "(Lcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;Z)V", "trackActionTutorialNext", "(Lcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;)V", "trackActionTutorialDismiss", "(Ljava/lang/String;Lcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;)V", "trackActionViewTutorial", "getBaseFacilityContext", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "basicPaymentMethods", "trackPaymentsEvent", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/List;Ljava/util/List;)V", "Lcom/disney/wdpro/fnb/commons/analytics/FnbCommonsAnalyticsModel;", "getGeolocationCheckoutActionClose", "(Lcom/disney/wdpro/facility/model/Facility;)Lcom/disney/wdpro/fnb/commons/analytics/FnbCommonsAnalyticsModel;", "getGeolocationCheckoutActionDismissLocationReminder", "()Lcom/disney/wdpro/fnb/commons/analytics/FnbCommonsAnalyticsModel;", "getGeolocationCheckoutActionDismiss", "getGeolocationCheckoutStateTooFar", "getGeolocationCheckoutStateLocationReminder", "getGeolocationCheckoutActionOpenSettings", "getGeolocationCheckoutActionUserSettings", "Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapper;", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAppAnalytics;", "getTag", "()Ljava/lang/String;", "tag", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoAnalyticsHelper.kt\ncom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1060:1\n1563#2:1061\n1634#2,3:1062\n1563#2:1065\n1634#2,3:1066\n1563#2:1069\n1634#2,3:1070\n1563#2:1073\n1634#2,3:1074\n1563#2:1077\n1634#2,3:1078\n1563#2:1081\n1634#2,3:1082\n1563#2:1085\n1634#2,3:1086\n1563#2:1090\n1634#2,3:1091\n1563#2:1094\n1634#2,3:1095\n1563#2:1098\n1634#2,3:1099\n827#2:1102\n855#2,2:1103\n1#3:1089\n*S KotlinDebug\n*F\n+ 1 ScanAndGoAnalyticsHelper.kt\ncom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper\n*L\n86#1:1061\n86#1:1062,3\n304#1:1065\n304#1:1066,3\n324#1:1069\n324#1:1070,3\n500#1:1073\n500#1:1074,3\n542#1:1077\n542#1:1078,3\n566#1:1081\n566#1:1082,3\n591#1:1085\n591#1:1086,3\n761#1:1090\n761#1:1091,3\n767#1:1094\n767#1:1095,3\n794#1:1098\n794#1:1099,3\n795#1:1102\n795#1:1103,2\n*E\n"})
public final class ScanAndGoAnalyticsHelper extends MMCPriceCheckBaseAnalytics {

    @NotNull
    private static final String ANALYTICS_ACTION_ADD_CARD_MANUAL = "AddCardManual";

    @NotNull
    private static final String ANALYTICS_ACTION_ADD_CARD_SCAN = "AddCardScan";

    @NotNull
    private static final String ANALYTICS_ACTION_ADD_TO_CART_SUCCESS_MANUAL = "ManualSearchAddToCart_Success";

    @NotNull
    private static final String ANALYTICS_ACTION_ADD_TO_CART_SUCCESS_SCAN = "ScannerAddToCart_Success";

    @NotNull
    private static final String ANALYTICS_ACTION_CHECKOUT = "Checkout";

    @NotNull
    private static final String ANALYTICS_ACTION_CLOSE = "Close";

    @NotNull
    private static final String ANALYTICS_ACTION_DISCOUNT_HELP = "DiscountHelp";

    @NotNull
    private static final String ANALYTICS_ACTION_DISMISS = "Dismiss";

    @NotNull
    private static final String ANALYTICS_ACTION_DISNEY_REWARDS_CARD = "DisneyRewardsCard";

    @NotNull
    private static final String ANALYTICS_ACTION_ENABLE_LOCATION_SERVICES = "EnableLocationServices";

    @NotNull
    private static final String ANALYTICS_ACTION_EXIT_CHECKOUT = "Exit_ReviewPurchase";

    @NotNull
    private static final String ANALYTICS_ACTION_INVALID_INPUT = "InvalidInput";

    @NotNull
    private static final String ANALYTICS_ACTION_MODULE_IMPRESSION = "ModuleImpression";

    @NotNull
    private static final String ANALYTICS_ACTION_OPEN_SCANNER = "OpenScanner";

    @NotNull
    private static final String ANALYTICS_ACTION_OPEN_SETTINGS = "OpenSettings";

    @NotNull
    private static final String ANALYTICS_ACTION_PAYMENT_UNSUCCESSFUL = "PaymentUnsuccessful";

    @NotNull
    private static final String ANALYTICS_ACTION_PRODUCT_REMOVE = "ProductRemove";

    @NotNull
    private static final String ANALYTICS_ACTION_PURCHASE_BUTTON_CLICKED = "Purchase";

    @NotNull
    private static final String ANALYTICS_ACTION_PURCHASE_HISTORY = "ViewPurchaseHistory";

    @NotNull
    private static final String ANALYTICS_ACTION_SCAN = "Scan";

    @NotNull
    private static final String ANALYTICS_ACTION_SELECT_STORE = "SelectStore";

    @NotNull
    private static final String ANALYTICS_ACTION_SHOPPING_DONE = "Done";

    @NotNull
    private static final String ANALYTICS_ACTION_STEPPER_COUNTER_ADD = "StepCounter_Add";

    @NotNull
    private static final String ANALYTICS_ACTION_STEPPER_COUNTER_REMOVE = "StepCounter_Remove";

    @NotNull
    private static final String ANALYTICS_ACTION_STEPPER_REMOVE_CANCEL = "StepCounter_Remove_Cancel";

    @NotNull
    private static final String ANALYTICS_ACTION_STEPPER_REMOVE_CONFIRM = "StepCounter_Remove_Confirm";

    @NotNull
    private static final String ANALYTICS_ACTION_SWIPE_REMOVE = "Swipe_Remove";

    @NotNull
    private static final String ANALYTICS_ACTION_USER_ALERT = "UserAlert";

    @NotNull
    private static final String ANALYTICS_ACTION_USER_SETTINGS = "User Settings";

    @NotNull
    private static final String ANALYTICS_ACTION_USE_DIFFERENT_CARD = "UseDifferentCard";

    @NotNull
    private static final String ANALYTICS_ACTION_VIEW_CART_MANUAL = "ViewCartManualSearch";

    @NotNull
    private static final String ANALYTICS_ACTION_VIEW_CART_SCAN = "ViewCartScanner";

    @NotNull
    private static final String ANALYTICS_ACTION_VIEW_ORDER_DETAILS = "ViewOrderDetails";

    @NotNull
    private static final String ANALYTICS_EVENTS_VALUE_224 = "event224";

    @NotNull
    private static final String ANALYTICS_EVENTS_VALUE_225 = "event225";

    @NotNull
    private static final String ANALYTICS_EVENTS_VALUE_226 = "event226";

    @NotNull
    private static final String ANALYTICS_KEY_ALERT_MESSAGE = "alert.message";

    @NotNull
    private static final String ANALYTICS_KEY_ALERT_TITLE = "alert.title";

    @NotNull
    private static final String ANALYTICS_KEY_ASSET_ID = "assetid";

    @NotNull
    private static final String ANALYTICS_KEY_CART_ITEMS = "cartitems";

    @NotNull
    private static final String ANALYTICS_KEY_CART_REMOVE = "cart.remove";

    @NotNull
    private static final String ANALYTICS_KEY_CART_VALUE = "cart.value";

    @NotNull
    private static final String ANALYTICS_KEY_CONTENT_ID = "contentid";

    @NotNull
    private static final String ANALYTICS_KEY_DISCOUNT_AMOUNT = "discount.amount";

    @NotNull
    private static final String ANALYTICS_KEY_DISCOUNT_CODE = "discount.code";

    @NotNull
    private static final String ANALYTICS_KEY_DISCOUNT_LIST = "s.list3";

    @NotNull
    private static final String ANALYTICS_KEY_EVENTS = "&&events";

    @NotNull
    private static final String ANALYTICS_KEY_LINK_TYPE = "link.type";

    @NotNull
    private static final String ANALYTICS_KEY_PAGE_VARIANT = "page.variant";

    @NotNull
    private static final String ANALYTICS_KEY_PAYMENT_METHOD = "paymentmethod";

    @NotNull
    private static final String ANALYTICS_KEY_PRODUCTS = "&&products";

    @NotNull
    private static final String ANALYTICS_KEY_PURCHASE = "m.purchase";

    @NotNull
    private static final String ANALYTICS_KEY_PURCHASE_HISTORY_VIEW_TYPE = "view.type";

    @NotNull
    private static final String ANALYTICS_KEY_PURCHASE_ID = "m.purchaseid";

    @NotNull
    private static final String ANALYTICS_KEY_SEARCH_KEYWORD = "search.keyword";

    @NotNull
    private static final String ANALYTICS_KEY_SEARCH_RESULTS_NUMBER = "search.results.number";

    @NotNull
    private static final String ANALYTICS_KEY_STORE = "store";

    @NotNull
    private static final String ANALYTICS_KEY_STORES_LIST = "s.list1";

    @NotNull
    private static final String ANALYTICS_MY_BAG_SCREEN_WITH_PRODUCTS = "commerce/shop/bag";

    @NotNull
    private static final String ANALYTICS_SCANNER_GC_EXIT = "ExitGiftCardScanner";

    @NotNull
    private static final String ANALYTICS_SCANNER_GC_FLASH_OFF = "FlashlightGiftCardScanner_Off";

    @NotNull
    private static final String ANALYTICS_SCANNER_GC_FLASH_ON = "FlashlightGiftCardScanner_On";

    @NotNull
    private static final String ANALYTICS_SCANNER_GC_OPEN = "OpenGiftCardScanner";

    @NotNull
    private static final String ANALYTICS_SCANNER_GC_SCAN = "GiftCardScan";

    @NotNull
    private static final String ANALYTICS_STATE_CHECKOUT = "commerce/shop/checkout";

    @NotNull
    private static final String ANALYTICS_STATE_CHECKOUT_LOCATION_SERVICES_REQUIRED = "shop/permissions/mobilecheckout/locationreminder";

    @NotNull
    private static final String ANALYTICS_STATE_CHECKOUT_TOO_FAR = "commerce/mobilecheckout/toofaraway/error";

    @NotNull
    private static final String ANALYTICS_STATE_CONFIRMATION = "commerce/shop/confirmation";

    @NotNull
    private static final String ANALYTICS_STATE_CONFIRMATION_PURCHASE = "1";

    @NotNull
    private static final String ANALYTICS_STATE_DISNEY_CARD_ADD = "tools/shop/disneycardadd";

    @NotNull
    private static final String ANALYTICS_STATE_EMPTY_BAG = "content/shop/bag/empty";

    @NotNull
    private static final String ANALYTICS_STATE_MANUAL_SEARCH = "content/shop/search";

    @NotNull
    private static final String ANALYTICS_STATE_NOT_SO_FAST = "content/shop/notsofast";

    @NotNull
    private static final String ANALYTICS_STATE_PRODUCT_DETAILS_TOAST = "content/shop/scan/results";

    @NotNull
    private static final String ANALYTICS_STATE_PURCHASE_HISTORY = "content/shop/purchasehistory";

    @NotNull
    private static final String ANALYTICS_STATE_PURCHASE_HISTORY_ORDER_DETAILS = "content/shop/purchasehistory/orderdetails";

    @NotNull
    private static final String ANALYTICS_STATE_SCAN = "content/shop/scan";

    @NotNull
    private static final String ANALYTICS_STATE_SCAN_GC = "content/shop/scan/giftcard";

    @NotNull
    private static final String ANALYTICS_STATE_STORE_LIST = "content/shop/selectstore";

    @NotNull
    private static final String ANALYTICS_STATE_TUTORIAL_STEP = "content/shop/tutorial/";

    @NotNull
    private static final String ANALYTICS_STORE_KEY = "store";

    @NotNull
    private static final String ANALYTICS_STORE_VALUE = "merch";

    @NotNull
    private static final String ANALYTICS_TUTORIAL_ACTION_CLICK = "MCTutorial:Click";

    @NotNull
    private static final String ANALYTICS_TUTORIAL_ACTION_PREFIX = "MCTutorial:";

    @NotNull
    private static final String ANALYTICS_TUTORIAL_ACTION_VIEW_TUTORIAL = "ViewTutorial";

    @NotNull
    private static final String ANALYTICS_TUTORIAL_CONTENT_ID = "MobileCheckoutTutorial";

    @NotNull
    private static final String ANALYTICS_VALUE_ALL = "All";

    @NotNull
    private static final String ANALYTICS_VALUE_FIRST_TIME_USER = "FirstTimeUser";

    @NotNull
    private static final String ANALYTICS_VALUE_GIFT_REWARD_CARD = "GiftRewardCard";

    @NotNull
    private static final String ANALYTICS_VALUE_MOBILE_CHECKOUT = "MobileCheckout";

    @NotNull
    private static final String ANALYTICS_VALUE_RETURN_USER = "ReturnUser";

    @NotNull
    private static final String ANALYTICS_VALUE_SHOP_IN_STORE = "ShopInStore";

    @NotNull
    private static final String DVIC_BANNER_CLICK_CONFIRMATION = "DvicBannerClick_Confirmation";

    @NotNull
    private static final String DVIC_BANNER_CLICK_PURCHASE_HISTORY = "DvicBannerClick_PurchaseHistory";

    @NotNull
    private static final String DVIC_BANNER_CLICK_SHOPPING_BAG = "DvicBannerClick_Shoppingbag";

    @NotNull
    private static final String PURCHASE_HISTORY_NO_PREVIOUS_ORDERS = "No Previous Orders";

    @NotNull
    private static final String PURCHASE_HISTORY_PREVIOUS_ORDERS = "Previous Orders";

    @NotNull
    private final ScanAndGoAppAnalytics appAnalyticsHelper;

    @NotNull
    private final ProductAnalyticMapper productMapper;
    public static final int $stable = 8;

    @NotNull
    private static final Regex ANALYTICS_SPECIAL_CHARS_REGEX = new Regex("[\\p{P}\\p{S}&&[^.]]+");

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaymentsAnalyticsEvent.values().length];
            try {
                iArr[PaymentsAnalyticsEvent.disneycardadd.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.ScanCreditCard.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.AddDisneyCard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.AddCardManually.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.UseDifferentPaymentMethod.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.UseDifferentDisneyCard.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.UseDifferentCard.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.DisneyRewardsCard.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.InvalidInput.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.PaymentUnsuccessful.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.SCAN_CARD.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.OpenScanner.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Exit_Scanner.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Flashlight_On.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Flashlight_Off.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Failed_Scan.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.Scan.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.DvicSelected.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.CreditCardSelected.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.SaveDvicToProfileCheck.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.SaveDvicToProfileUncheck.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.DvicLimitAlert.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ScanAndGoAnalyticsHelper(@NotNull k kVar, @NotNull ProductAnalyticMapper productAnalyticMapper, @NotNull ScanAndGoAppAnalytics scanAndGoAppAnalytics) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(productAnalyticMapper, "productMapper");
        Intrinsics.checkNotNullParameter(scanAndGoAppAnalytics, "appAnalyticsHelper");
        this.productMapper = productAnalyticMapper;
        this.appAnalyticsHelper = scanAndGoAppAnalytics;
    }

    private final String getAnalyticDiscounts(List<ProductAnalytic> products) {
        Collection collectionEmptyList;
        if (products != null) {
            List<ProductAnalytic> list = products;
            collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                collectionEmptyList.add(getProductDiscount$scan_and_go_lib_release((ProductAnalytic) it.next()));
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionEmptyList) {
            String str = (String) obj;
            if (str != null && str.length() != 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final Map<String, String> getAnalyticsContext(List<ProductAnalytic> products, Float subtotal, Float totalDiscount, String event, Order order) {
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        String analyticDiscounts = getAnalyticDiscounts(products);
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("store", "merch");
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_DISCOUNT_AMOUNT, ScanAndGoExtensionsKt.toFormattedPrice$default(totalDiscount, false, 1, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&products", getProductsStringFromProductAnalytic(products, event, order));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_DISCOUNT_LIST, analyticDiscounts);
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_DISCOUNT_CODE, analyticDiscounts);
        if (order != null) {
            mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_PURCHASE, "1");
            mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_PURCHASE_ID, order.getConfirmationId());
            if (mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_PAYMENT_METHOD, MMCPriceCheckBaseAnalytics.getPaymentMethodsAnalytics$default(this, order.getPaymentMethods(), false, false, 6, null)) != null) {
                return mapCreateAnalyticsMap$scan_and_go_lib_release;
            }
        }
        if (event != null) {
            mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&events", event);
        }
        if (subtotal != null) {
            mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_CART_VALUE, ScanAndGoExtensionsKt.toFormattedPrice$default(subtotal, false, 1, null));
        }
        Unit unit = Unit.INSTANCE;
        return mapCreateAnalyticsMap$scan_and_go_lib_release;
    }

    static /* synthetic */ Map getAnalyticsContext$default(ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, List list, Float f, Float f2, String str, Order order, int i, Object obj) {
        if ((i & 2) != 0) {
            f = null;
        }
        if ((i & 4) != 0) {
            f2 = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            order = null;
        }
        return scanAndGoAnalyticsHelper.getAnalyticsContext(list, f, f2, str, order);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x002c  */
    private final String getProductStringForPaymentError(ProductAnalytic product, List<OrderPaymentMethod> orderPaymentMethods) {
        String str;
        String sku = product.getSku();
        String formattedPrice$default = ScanAndGoExtensionsKt.toFormattedPrice$default(Float.valueOf(product.getCost()), false, 1, null);
        if (orderPaymentMethods != null) {
            str = ";;evar20=" + getPaymentMethodsAnalytics(orderPaymentMethods, false, false);
            if (str == null) {
                str = ScanAndGoConstantsKt.SEMI_COLON_CHARACTER;
            }
        } else {
            str = ScanAndGoConstantsKt.SEMI_COLON_CHARACTER;
        }
        return "merch;" + sku + ";1;" + formattedPrice$default + str;
    }

    private final String getProductsStringForPaymentError(List<ProductAnalytic> productList, List<OrderPaymentMethod> orderPaymentMethods) {
        List<ProductAnalytic> list = productList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getProductStringForPaymentError((ProductAnalytic) it.next(), orderPaymentMethods));
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final String getProductsStringFromProductAnalytic(List<ProductAnalytic> productList, String event, Order order) {
        Collection collectionEmptyList;
        if (productList != null) {
            List<ProductAnalytic> list = productList;
            collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                collectionEmptyList.add(getProductStringFromProductAnalytic$scan_and_go_lib_release((ProductAnalytic) it.next(), event, order));
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        return CollectionsKt.joinToString$default(collectionEmptyList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    static /* synthetic */ String getProductsStringFromProductAnalytic$default(ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, List list, String str, Order order, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            order = null;
        }
        return scanAndGoAnalyticsHelper.getProductsStringFromProductAnalytic(list, str, order);
    }

    private final String getStoreItemAnalytics(ScanAndGoStoreItemDelegateAdapter.Model storeItem) {
        int indexInList = storeItem.getIndexInList() + 1;
        String sectionTitle = storeItem.getSectionTitle();
        Regex regex = ANALYTICS_SPECIAL_CHARS_REGEX;
        return indexInList + ScanAndGoConstantsKt.COLON_CHARACTER + y.j(ScanAndGoExtensionsKt.removeSpecialCharacters(sectionTitle, regex)) + ScanAndGoConstantsKt.COLON_CHARACTER + y.j(ScanAndGoExtensionsKt.removeSpecialCharacters(storeItem.getStoreName(), regex)) + ":All";
    }

    private final void trackActionAddCardManual(Facility facility) {
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_ADD_CARD_MANUAL, getBaseFacilityContext(id, name));
    }

    private final void trackActionAddCardScan(Facility facility) {
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_ADD_CARD_SCAN, getBaseFacilityContext(id, name));
    }

    private final void trackActionAddCartSuccess(String action, Facility facility, BagItem product) {
        String id = facility != null ? facility.getId() : null;
        String str = id == null ? "" : id;
        String name = facility != null ? facility.getName() : null;
        Map<String, String> facilityContext$scan_and_go_lib_release$default = MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, str, name == null ? "" : name, ANALYTICS_VALUE_SHOP_IN_STORE, null, false, 24, null);
        facilityContext$scan_and_go_lib_release$default.put("&&products", MMCPriceCheckBaseAnalytics.getProductStringFromProductAnalytic$scan_and_go_lib_release$default(this, this.productMapper.createProductAnalyticFromBagItem(product, MMCPriceCheckBaseAnalytics.ANALYTICS_EVENTS_VALUE_223), MMCPriceCheckBaseAnalytics.ANALYTICS_EVENTS_VALUE_223, null, 4, null));
        Unit unit = Unit.INSTANCE;
        trackAction$scan_and_go_lib_release(action, facilityContext$scan_and_go_lib_release$default);
    }

    private final void trackActionDPay(String action, Facility facility) {
        String oneSourceId = FacilityExtensionsKt.getOneSourceId(facility);
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        trackAction$scan_and_go_lib_release(action, MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, oneSourceId, name, ANALYTICS_VALUE_SHOP_IN_STORE, null, false, 24, null));
    }

    private final void trackActionMobileCheckout(String action) {
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_MOBILE_CHECKOUT);
        trackAction$scan_and_go_lib_release(action, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    private final void trackActionUseDifferentCard(Facility facility) {
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_USE_DIFFERENT_CARD, getBaseFacilityContext(id, name));
    }

    private final void trackActionViewCart(String action, Facility facility, int numberOfItemsInCart) {
        String id = facility != null ? facility.getId() : null;
        String str = id == null ? "" : id;
        String name = facility != null ? facility.getName() : null;
        Map<String, String> facilityContext$scan_and_go_lib_release$default = MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, str, name == null ? "" : name, ANALYTICS_VALUE_SHOP_IN_STORE, null, false, 24, null);
        facilityContext$scan_and_go_lib_release$default.put("cartitems", String.valueOf(numberOfItemsInCart));
        Unit unit = Unit.INSTANCE;
        trackAction$scan_and_go_lib_release(action, facilityContext$scan_and_go_lib_release$default);
    }

    private final void trackDisneyCardAdd(List<BagItem> productList, String storeName) {
        List<BagItem> list = productList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ProductAnalyticMapper.createProductAnalyticFromBagItem$default(this.productMapper, (BagItem) it.next(), null, 2, null));
        }
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_GIFT_REWARD_CARD);
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&products", getProductsStringFromProductAnalytic$default(this, arrayList, null, null, 6, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("cartitems", String.valueOf(arrayList.size()));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("store", "merch");
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, storeName);
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_DISNEY_CARD_ADD, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    private final void trackNotEnoughBalance(Map<String, String> contextMap) {
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_PURCHASE_HISTORY_VIEW_TYPE, ANALYTICS_VALUE_GIFT_REWARD_CARD);
        if (contextMap == null) {
            contextMap = MapsKt.emptyMap();
        }
        mapCreateAnalyticsMap$scan_and_go_lib_release.putAll(contextMap);
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_GIFT_REWARD_CARD);
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_INVALID_INPUT, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    private final void trackPaymentAction(String action) {
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_GIFT_REWARD_CARD);
        trackAction$scan_and_go_lib_release(action, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    private final void trackPaymentUnsuccessful(Map<String, String> contextMap, Facility facility, List<BagItem> bagItems, List<OrderPaymentMethod> orderPaymentMethods) {
        List<BagItem> list = bagItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ProductAnalyticMapper.createProductAnalyticFromBagItem$default(this.productMapper, (BagItem) it.next(), null, 2, null));
        }
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        if (contextMap == null) {
            contextMap = MapsKt.emptyMap();
        }
        mapCreateAnalyticsMap$scan_and_go_lib_release.putAll(contextMap);
        String oneSourceId = FacilityExtensionsKt.getOneSourceId(facility);
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        mapCreateAnalyticsMap$scan_and_go_lib_release.putAll(MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, oneSourceId, name, ANALYTICS_VALUE_SHOP_IN_STORE, null, false, 24, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&products", getProductsStringForPaymentError(arrayList, orderPaymentMethods));
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_PAYMENT_UNSUCCESSFUL, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackPaymentsEvent$default(ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, PaymentsAnalyticsEvent paymentsAnalyticsEvent, Map map, Facility facility, List list, List list2, int i, Object obj) {
        if ((i & 16) != 0) {
            list2 = null;
        }
        scanAndGoAnalyticsHelper.trackPaymentsEvent(paymentsAnalyticsEvent, map, facility, list, list2);
    }

    private final void trackScanResultAnalyticsActionDPay(PaymentsAnalyticsEvent paymentsAnalyticsEvent, Facility facility) {
        String oneSourceId = FacilityExtensionsKt.getOneSourceId(facility);
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        trackAction$scan_and_go_lib_release(ANALYTICS_SCANNER_GC_SCAN, MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, oneSourceId, name, ANALYTICS_VALUE_SHOP_IN_STORE, null, paymentsAnalyticsEvent == PaymentsAnalyticsEvent.Scan, 8, null));
    }

    public static /* synthetic */ void trackStateCheckout$default(ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, List list, float f, float f2, String str, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        scanAndGoAnalyticsHelper.trackStateCheckout(list, f, f2, str, str2);
    }

    private final void trackStateScanDPay(Facility facility) {
        String oneSourceId = FacilityExtensionsKt.getOneSourceId(facility);
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_SCAN_GC, MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, oneSourceId, name, null, null, false, 28, null));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    @NotNull
    public Map<String, String> getBaseFacilityContext(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        return MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, facilityId, facilityName, ANALYTICS_VALUE_SHOP_IN_STORE, null, false, 24, null);
    }

    @NotNull
    public final FnbCommonsAnalyticsModel getGeolocationCheckoutActionClose(@Nullable Facility facility) {
        c cVar = c.ACTION_CLOSE;
        Pair pair = TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        String name = facility != null ? facility.getName() : null;
        if (name == null) {
            name = "";
        }
        Pair pair2 = TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, name);
        String oneSourceId = facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null;
        return new FnbCommonsAnalyticsModel(cVar, MapsKt.mapOf(TuplesKt.to("Close", MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, oneSourceId != null ? oneSourceId : "")}))));
    }

    @NotNull
    public final FnbCommonsAnalyticsModel getGeolocationCheckoutActionDismiss(@Nullable Facility facility) {
        c cVar = c.ACTION_DISMISS;
        Pair pair = TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        String name = facility != null ? facility.getName() : null;
        if (name == null) {
            name = "";
        }
        Pair pair2 = TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, name);
        String oneSourceId = facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null;
        return new FnbCommonsAnalyticsModel(cVar, MapsKt.mapOf(TuplesKt.to("Dismiss", MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, oneSourceId != null ? oneSourceId : "")}))));
    }

    @NotNull
    public final FnbCommonsAnalyticsModel getGeolocationCheckoutActionDismissLocationReminder() {
        return new FnbCommonsAnalyticsModel(c.ACTION_DISMISS_LOCATION_REMINDER, MapsKt.mapOf(TuplesKt.to("Dismiss", MapsKt.mapOf(TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE)))));
    }

    @NotNull
    public final FnbCommonsAnalyticsModel getGeolocationCheckoutActionOpenSettings(@Nullable Facility facility) {
        c cVar = c.ACTION_OPEN_SETTINGS;
        Pair pair = TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        String name = facility != null ? facility.getName() : null;
        if (name == null) {
            name = "";
        }
        return new FnbCommonsAnalyticsModel(cVar, MapsKt.mapOf(TuplesKt.to(ANALYTICS_ACTION_OPEN_SETTINGS, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, name)}))));
    }

    @NotNull
    public final FnbCommonsAnalyticsModel getGeolocationCheckoutActionUserSettings(@Nullable Facility facility) {
        c cVar = c.ACTION_USER_SETTINGS;
        Pair pair = TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        String name = facility != null ? facility.getName() : null;
        if (name == null) {
            name = "";
        }
        return new FnbCommonsAnalyticsModel(cVar, MapsKt.mapOf(TuplesKt.to(ANALYTICS_ACTION_USER_SETTINGS, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, name)}))));
    }

    @NotNull
    public final FnbCommonsAnalyticsModel getGeolocationCheckoutStateLocationReminder(@Nullable Facility facility) {
        c cVar = c.STATE_LOCATION_REMINDER;
        String name = facility != null ? facility.getName() : null;
        if (name == null) {
            name = "";
        }
        Pair pair = TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, name);
        String oneSourceId = facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null;
        return new FnbCommonsAnalyticsModel(cVar, MapsKt.mapOf(TuplesKt.to(ANALYTICS_STATE_CHECKOUT_LOCATION_SERVICES_REQUIRED, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, oneSourceId != null ? oneSourceId : "")}))));
    }

    @NotNull
    public final FnbCommonsAnalyticsModel getGeolocationCheckoutStateTooFar(@Nullable Facility facility) {
        c cVar = c.STATE_TOO_FAR_AWAY;
        String name = facility != null ? facility.getName() : null;
        if (name == null) {
            name = "";
        }
        Pair pair = TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, name);
        String oneSourceId = facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null;
        return new FnbCommonsAnalyticsModel(cVar, MapsKt.mapOf(TuplesKt.to(ANALYTICS_STATE_CHECKOUT_TOO_FAR, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, oneSourceId != null ? oneSourceId : "")}))));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    @NotNull
    public String getTag() {
        return "ScanAndGoAnalyticsHelper";
    }

    public final void trackActionCartItemStepCounter(@Nullable Facility facility, @NotNull BagItem product, int newQuantity) {
        String str;
        Intrinsics.checkNotNullParameter(product, "product");
        if (newQuantity > product.getQuantity()) {
            str = ANALYTICS_ACTION_STEPPER_COUNTER_ADD;
        } else if (newQuantity >= product.getQuantity()) {
            return;
        } else {
            str = ANALYTICS_ACTION_STEPPER_COUNTER_REMOVE;
        }
        String id = facility != null ? facility.getId() : null;
        if (id == null) {
            id = "";
        }
        String name = facility != null ? facility.getName() : null;
        Map<String, String> baseFacilityContext = getBaseFacilityContext(id, name != null ? name : "");
        baseFacilityContext.put("&&products", MMCPriceCheckBaseAnalytics.getProductStringFromProductAnalytic$scan_and_go_lib_release$default(this, ProductAnalyticMapper.createProductAnalyticFromBagItem$default(this.productMapper, product, null, 2, null), null, null, 6, null));
        trackAction$scan_and_go_lib_release(str, baseFacilityContext);
    }

    public final void trackActionCartItemStepCounterCancel(@Nullable Facility facility, @NotNull BagItem product) {
        Intrinsics.checkNotNullParameter(product, "product");
        String id = facility != null ? facility.getId() : null;
        if (id == null) {
            id = "";
        }
        String name = facility != null ? facility.getName() : null;
        Map<String, String> baseFacilityContext = getBaseFacilityContext(id, name != null ? name : "");
        baseFacilityContext.put("&&products", MMCPriceCheckBaseAnalytics.getProductStringFromProductAnalytic$scan_and_go_lib_release$default(this, ProductAnalyticMapper.createProductAnalyticFromBagItem$default(this.productMapper, product, null, 2, null), null, null, 6, null));
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_STEPPER_REMOVE_CANCEL, baseFacilityContext);
    }

    public final void trackActionCartItemStepCounterRemove(@Nullable Facility facility, @NotNull BagItem product) {
        Intrinsics.checkNotNullParameter(product, "product");
        String id = facility != null ? facility.getId() : null;
        if (id == null) {
            id = "";
        }
        String name = facility != null ? facility.getName() : null;
        Map<String, String> baseFacilityContext = getBaseFacilityContext(id, name != null ? name : "");
        baseFacilityContext.put("&&products", MMCPriceCheckBaseAnalytics.getProductStringFromProductAnalytic$scan_and_go_lib_release$default(this, ProductAnalyticMapper.createProductAnalyticFromBagItem$default(this.productMapper, product, null, 2, null), null, null, 6, null));
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_STEPPER_REMOVE_CONFIRM, baseFacilityContext);
    }

    public final void trackActionCartRemovalProduct(@NotNull BagItem bagItem) {
        Intrinsics.checkNotNullParameter(bagItem, "bagItem");
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("store", "merch");
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_CART_REMOVE, "1");
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&products", MMCPriceCheckBaseAnalytics.getProductStringFromProductAnalytic$scan_and_go_lib_release$default(this, ProductAnalyticMapper.createProductAnalyticFromBagItem$default(this.productMapper, bagItem, null, 2, null), null, null, 6, null));
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_PRODUCT_REMOVE, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    public final void trackActionCartUserAlert(@Nullable Facility facility, @Nullable String title, @Nullable String message) {
        String id = facility != null ? facility.getId() : null;
        if (id == null) {
            id = "";
        }
        String name = facility != null ? facility.getName() : null;
        Map<String, String> baseFacilityContext = getBaseFacilityContext(id, name != null ? name : "");
        if (title != null) {
            baseFacilityContext.put("alert.title", title);
        }
        if (message != null) {
            baseFacilityContext.put("alert.message", message);
        }
        trackAction$scan_and_go_lib_release("UserAlert", baseFacilityContext);
    }

    public final void trackActionCheckout(@NotNull Facility facility, @NotNull List<CartItemWithDiscounts> productList) {
        Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
        Intrinsics.checkNotNullParameter(productList, "productList");
        List<CartItemWithDiscounts> list = productList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ProductAnalyticMapper.createProductAnalyticFromCartItemWithDiscount$default(this.productMapper, (CartItemWithDiscounts) it.next(), null, 2, null));
        }
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        mapCreateAnalyticsMap$scan_and_go_lib_release.putAll(MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, id, name, ANALYTICS_VALUE_SHOP_IN_STORE, null, false, 24, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&products", getProductsStringFromProductAnalytic$default(this, arrayList, ANALYTICS_EVENTS_VALUE_225, null, 4, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&events", ANALYTICS_EVENTS_VALUE_225);
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_CHECKOUT, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    public final void trackActionCloseMobileCheckout() {
        trackActionMobileCheckout("Close");
    }

    public final void trackActionCloseProductDetailsToast(@Nullable Facility facility) {
        String id = facility != null ? facility.getId() : null;
        String str = id == null ? "" : id;
        String name = facility != null ? facility.getName() : null;
        trackAction$scan_and_go_lib_release("Close", MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, str, name == null ? "" : name, ANALYTICS_VALUE_SHOP_IN_STORE, null, false, 24, null));
    }

    public final void trackActionDiscountHelp(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_DISCOUNT_HELP, getBaseFacilityContext(facilityId, facilityName));
    }

    public final void trackActionDismissMobileCheckout() {
        trackActionMobileCheckout("Dismiss");
    }

    public final void trackActionDoneShopping(@Nullable Order order) {
        OrderStore orderStore = order != null ? order.getOrderStore() : null;
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        String name = orderStore != null ? orderStore.getName() : null;
        if (name == null) {
            name = "";
        }
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, name);
        FacilityUtils facilityUtils = FacilityUtils.INSTANCE;
        String facilityId = orderStore != null ? orderStore.getFacilityId() : null;
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, facilityUtils.getOneSourceId(facilityId != null ? facilityId : ""));
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_SHOPPING_DONE, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    public final void trackActionDvicConfirmationBannerClick(@Nullable Order order, @Nullable String message, boolean isPurchase) {
        OrderStore orderStore = order != null ? order.getOrderStore() : null;
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        String name = orderStore != null ? orderStore.getName() : null;
        if (name == null) {
            name = "";
        }
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, name);
        FacilityUtils facilityUtils = FacilityUtils.INSTANCE;
        String facilityId = orderStore != null ? orderStore.getFacilityId() : null;
        if (facilityId == null) {
            facilityId = "";
        }
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, facilityUtils.getOneSourceId(facilityId));
        if (message == null) {
            message = "";
        }
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("alert.message", message);
        if (isPurchase) {
            trackAction$scan_and_go_lib_release(DVIC_BANNER_CLICK_CONFIRMATION, mapCreateAnalyticsMap$scan_and_go_lib_release);
        } else {
            trackAction$scan_and_go_lib_release(DVIC_BANNER_CLICK_PURCHASE_HISTORY, mapCreateAnalyticsMap$scan_and_go_lib_release);
        }
    }

    public final void trackActionDvicShoppingBagBannerClick(@Nullable String pageDetailName, @Nullable String oneSourceId, @Nullable String message) {
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        if (pageDetailName == null) {
            pageDetailName = "";
        }
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, pageDetailName);
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, y.e(oneSourceId));
        if (message == null) {
            message = "";
        }
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("alert.message", message);
        trackAction$scan_and_go_lib_release(DVIC_BANNER_CLICK_SHOPPING_BAG, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    public final void trackActionEnableLocationServices() {
        trackActionMobileCheckout(ANALYTICS_ACTION_ENABLE_LOCATION_SERVICES);
    }

    public final void trackActionExitCheckout(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_EXIT_CHECKOUT, getBaseFacilityContext(facilityId, facilityName));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionExitManualSearch(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_EXIT_MANUAL_SEARCH, getBaseFacilityContext(facilityId, facilityName));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionExitScanner(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_EXIT_SCANNER, getBaseFacilityContext(facilityId, facilityName));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionFlashlightToggle(@NotNull String facilityId, @NotNull String facilityName, @Nullable Boolean toggle) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        if (toggle != null) {
            trackAction$scan_and_go_lib_release(toggle.booleanValue() ? MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_FLASHLIGHT_ON : MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_FLASHLIGHT_OFF, getBaseFacilityContext(facilityId, facilityName));
        }
    }

    public final void trackActionManualAddCartSuccess(@Nullable Facility facility, @NotNull BagItem product) {
        Intrinsics.checkNotNullParameter(product, "product");
        trackActionAddCartSuccess(ANALYTICS_ACTION_ADD_TO_CART_SUCCESS_MANUAL, facility, product);
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionManualSearch(@NotNull String facilityId, @NotNull String facilityName, @Nullable String searchKeyword, boolean searchSuccessful) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_MANUAL_SCAN, getFacilityContext$scan_and_go_lib_release(facilityId, facilityName, ANALYTICS_VALUE_SHOP_IN_STORE, searchKeyword, searchSuccessful));
    }

    public final void trackActionModuleImpression(@NotNull List<ScanAndGoStoreItemDelegateAdapter.Model> storesItemsShown) {
        Intrinsics.checkNotNullParameter(storesItemsShown, "storesItemsShown");
        if (storesItemsShown.isEmpty()) {
            return;
        }
        List<ScanAndGoStoreItemDelegateAdapter.Model> list = storesItemsShown;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getStoreItemAnalytics((ScanAndGoStoreItemDelegateAdapter.Model) it.next()));
        }
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_STORES_LIST, CollectionsKt.joinToString$default(arrayList, ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_MODULE_IMPRESSION, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionOnOpenScanner(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release("OpenScanner", getBaseFacilityContext(facilityId, facilityName));
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionOpenManualSearch(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_OPEN_MANUAL_SEARCH, getBaseFacilityContext(facilityId, facilityName));
    }

    public final void trackActionOpenScanner(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release("OpenScanner", getBaseFacilityContext(facilityId, facilityName));
    }

    public final void trackActionPurchaseButtonClicked(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_PURCHASE_BUTTON_CLICKED, getBaseFacilityContext(facilityId, facilityName));
    }

    public final void trackActionPurchaseHistory() {
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_PURCHASE_HISTORY, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackActionScan(@NotNull String facilityId, @NotNull String facilityName, @Nullable String searchKeyword, boolean scanSuccessful) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_SCAN, getFacilityContext$scan_and_go_lib_release(facilityId, facilityName, ANALYTICS_VALUE_SHOP_IN_STORE, searchKeyword, scanSuccessful));
    }

    public final void trackActionScannerAddCartSuccess(@Nullable Facility facility, @NotNull BagItem product) {
        Intrinsics.checkNotNullParameter(product, "product");
        trackActionAddCartSuccess(ANALYTICS_ACTION_ADD_TO_CART_SUCCESS_SCAN, facility, product);
    }

    public final void trackActionSelectedStore(@NotNull ScanAndGoStoreItemDelegateAdapter.Model storeItemSelected) {
        Intrinsics.checkNotNullParameter(storeItemSelected, "storeItemSelected");
        Map<String, String> facilityContext$scan_and_go_lib_release$default = MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, storeItemSelected.getStoreId(), storeItemSelected.getStoreName(), ANALYTICS_VALUE_SHOP_IN_STORE, null, false, 24, null);
        facilityContext$scan_and_go_lib_release$default.put(ANALYTICS_KEY_STORES_LIST, getStoreItemAnalytics(storeItemSelected));
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_SELECT_STORE, facilityContext$scan_and_go_lib_release$default);
    }

    public final void trackActionSuccessfulAddToCart(@Nullable Facility facility, @NotNull BagItem product, int numberOfItemsInCart) {
        Intrinsics.checkNotNullParameter(product, "product");
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        String id = facility != null ? facility.getId() : null;
        String str = id == null ? "" : id;
        String name = facility != null ? facility.getName() : null;
        mapCreateAnalyticsMap$scan_and_go_lib_release.putAll(MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, str, name == null ? "" : name, ANALYTICS_VALUE_SHOP_IN_STORE, null, false, 24, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&products", MMCPriceCheckBaseAnalytics.getProductStringFromProductAnalytic$scan_and_go_lib_release$default(this, this.productMapper.createProductAnalyticFromBagItem(product, MMCPriceCheckBaseAnalytics.ANALYTICS_EVENTS_VALUE_223), MMCPriceCheckBaseAnalytics.ANALYTICS_EVENTS_VALUE_223, null, 4, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&events", MMCPriceCheckBaseAnalytics.ANALYTICS_EVENTS_VALUE_223);
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("cartitems", String.valueOf(numberOfItemsInCart));
        trackAction$scan_and_go_lib_release(MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_ADD_TO_CART, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    public final void trackActionSwipeRemove(@Nullable Facility facility, @NotNull BagItem product) {
        Intrinsics.checkNotNullParameter(product, "product");
        String id = facility != null ? facility.getId() : null;
        if (id == null) {
            id = "";
        }
        String name = facility != null ? facility.getName() : null;
        Map<String, String> baseFacilityContext = getBaseFacilityContext(id, name != null ? name : "");
        baseFacilityContext.put("&&products", MMCPriceCheckBaseAnalytics.getProductStringFromProductAnalytic$scan_and_go_lib_release$default(this, ProductAnalyticMapper.createProductAnalyticFromBagItem$default(this.productMapper, product, null, 2, null), null, null, 6, null));
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_SWIPE_REMOVE, baseFacilityContext);
    }

    public final void trackActionTutorialDismiss(@Nullable String action, @Nullable TutorialAnalytics model) {
        if (model == null || action == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, model.getPageDetailName());
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        trackAction$scan_and_go_lib_release(ANALYTICS_TUTORIAL_ACTION_PREFIX + action, MapsKt.toMap(mapCreateAnalyticsMap$scan_and_go_lib_release));
    }

    public final void trackActionTutorialNext(@Nullable TutorialAnalytics model) {
        if (model == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_LINK_TYPE, model.getLinkType());
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_CONTENT_ID, ANALYTICS_TUTORIAL_CONTENT_ID);
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, model.getPageDetailName());
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_ASSET_ID, model.getAssetId());
        trackAction$scan_and_go_lib_release(ANALYTICS_TUTORIAL_ACTION_CLICK, MapsKt.toMap(mapCreateAnalyticsMap$scan_and_go_lib_release));
    }

    public final void trackActionViewCartManual(@Nullable Facility facility, int numberOfItemsInCart) {
        trackActionViewCart(ANALYTICS_ACTION_VIEW_CART_MANUAL, facility, numberOfItemsInCart);
    }

    public final void trackActionViewCartScanner(@Nullable Facility facility, int numberOfItemsInCart) {
        trackActionViewCart(ANALYTICS_ACTION_VIEW_CART_SCAN, facility, numberOfItemsInCart);
    }

    public final void trackActionViewOrderDetails() {
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        trackAction$scan_and_go_lib_release(ANALYTICS_ACTION_VIEW_ORDER_DETAILS, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    public final void trackActionViewTutorial(@Nullable String facilityName, @Nullable String facilityId) {
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        if (facilityName == null) {
            facilityName = "";
        }
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, facilityName);
        FacilityUtils facilityUtils = FacilityUtils.INSTANCE;
        if (facilityId == null) {
            facilityId = "";
        }
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, facilityUtils.getOneSourceId(facilityId));
        trackAction$scan_and_go_lib_release(ANALYTICS_TUTORIAL_ACTION_VIEW_TUTORIAL, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackEnterBarcodeUserAlert(@NotNull String facilityId, @NotNull String facilityName, @NotNull String alertTitle, @NotNull String alertMessage, @NotNull String sku) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Map<String, String> baseFacilityContext = getBaseFacilityContext(facilityId, facilityName);
        baseFacilityContext.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, ANALYTICS_VALUE_SHOP_IN_STORE);
        baseFacilityContext.put("alert.title", alertTitle);
        baseFacilityContext.put("alert.message", alertMessage);
        baseFacilityContext.put("search.keyword", sku);
        trackAction$scan_and_go_lib_release("UserAlert", baseFacilityContext);
    }

    public final void trackPaymentsEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @Nullable Map<String, String> contextMap, @NotNull Facility facility, @NotNull List<BagItem> bagItems, @Nullable List<BasicCardDetails> basicPaymentMethods) {
        Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "paymentsAnalyticsEvent");
        Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
        Intrinsics.checkNotNullParameter(bagItems, "bagItems");
        switch (WhenMappings.$EnumSwitchMapping$0[paymentsAnalyticsEvent.ordinal()]) {
            case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
                String name = facility.getName();
                if (name == null) {
                    name = "";
                }
                trackDisneyCardAdd(bagItems, name);
                break;
            case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                trackActionAddCardScan(facility);
                break;
            case 3:
            case 4:
                trackActionAddCardManual(facility);
                break;
            case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
            case 6:
            case 7:
                trackActionUseDifferentCard(facility);
                break;
            case 8:
                trackPaymentAction(ANALYTICS_ACTION_DISNEY_REWARDS_CARD);
                break;
            case 9:
                trackNotEnoughBalance(contextMap);
                break;
            case 10:
                trackPaymentUnsuccessful(contextMap, facility, bagItems, basicPaymentMethods != null ? PaymentExtKt.toOrderPaymentMethods(basicPaymentMethods) : null);
                break;
            case 11:
                trackStateScanDPay(facility);
                break;
            case 12:
                trackActionDPay(ANALYTICS_SCANNER_GC_OPEN, facility);
                break;
            case 13:
                trackActionDPay(ANALYTICS_SCANNER_GC_EXIT, facility);
                break;
            case 14:
                trackActionDPay(ANALYTICS_SCANNER_GC_FLASH_ON, facility);
                break;
            case 15:
                trackActionDPay(ANALYTICS_SCANNER_GC_FLASH_OFF, facility);
                break;
            case 16:
            case 17:
                trackScanResultAnalyticsActionDPay(paymentsAnalyticsEvent, facility);
                break;
            case 18:
                this.appAnalyticsHelper.trackActionDvicSelected(facility);
                break;
            case 19:
                this.appAnalyticsHelper.trackActionCreditCardSelected(facility);
                break;
            case ManualEnterCodeViewModel.BARCODE_MAX_CHARS_LENGTH /* 20 */:
            case 21:
                this.appAnalyticsHelper.trackActionSaveToProfile(paymentsAnalyticsEvent == PaymentsAnalyticsEvent.SaveDvicToProfileCheck, facility);
                break;
            case 22:
                this.appAnalyticsHelper.trackActionDvicLimitAlert(contextMap, facility);
                break;
        }
    }

    public final void trackStateCart(@NotNull List<CartItemWithDiscounts> cartItems, @Nullable Float subTotal) {
        Intrinsics.checkNotNullParameter(cartItems, "cartItems");
        List<CartItemWithDiscounts> list = cartItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ProductAnalyticMapper.createProductAnalyticFromCartItemWithDiscount$default(this.productMapper, (CartItemWithDiscounts) it.next(), null, 2, null));
        }
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("store", "merch");
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_CART_VALUE, ScanAndGoExtensionsKt.toFormattedPrice$default(subTotal, false, 1, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&products", getProductsStringFromProductAnalytic$default(this, arrayList, ANALYTICS_EVENTS_VALUE_224, null, 4, null));
        mapCreateAnalyticsMap$scan_and_go_lib_release.put("&&events", ANALYTICS_EVENTS_VALUE_224);
        trackState$scan_and_go_lib_release(ANALYTICS_MY_BAG_SCREEN_WITH_PRODUCTS, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    public final void trackStateCheckout(@NotNull List<CartItemWithDiscounts> products, float subtotal, float totalDiscount, @Nullable String title, @Nullable String message) {
        String strRemoveSpecialCharacters;
        Intrinsics.checkNotNullParameter(products, RecommenderServiceConstants.PRODUCTS);
        List<CartItemWithDiscounts> list = products;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ProductAnalyticMapper.createProductAnalyticFromCartItemWithDiscount$default(this.productMapper, (CartItemWithDiscounts) it.next(), null, 2, null));
        }
        Map<String, String> analyticsContext$default = getAnalyticsContext$default(this, arrayList, Float.valueOf(subtotal), Float.valueOf(totalDiscount), ANALYTICS_EVENTS_VALUE_226, null, 16, null);
        if (message == null || (strRemoveSpecialCharacters = ScanAndGoExtensionsKt.removeSpecialCharacters(message, ANALYTICS_SPECIAL_CHARS_REGEX)) == null) {
            strRemoveSpecialCharacters = "";
        }
        analyticsContext$default.put("alert.message", strRemoveSpecialCharacters);
        if (title == null) {
            title = "";
        }
        analyticsContext$default.put("alert.title", title);
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_CHECKOUT, analyticsContext$default);
    }

    public final void trackStateEmptyBag(@NotNull String facilityId, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_EMPTY_BAG, MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, facilityId, facilityName, null, null, false, 28, null));
    }

    public final void trackStateLocationNotSoFast(@NotNull String facilityId, @NotNull String facilityName, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Map<String, String> facilityContext$scan_and_go_lib_release$default = MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, facilityId, facilityName, null, null, false, 28, null);
        facilityContext$scan_and_go_lib_release$default.put("store", "merch");
        facilityContext$scan_and_go_lib_release$default.put("alert.message", alertMessage);
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_NOT_SO_FAST, facilityContext$scan_and_go_lib_release$default);
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackStateManualSearch(@NotNull String facilityId, @NotNull String facilityName, @Nullable Integer numberOfItemsInCart) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Map<String, String> facilityContext$scan_and_go_lib_release$default = MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, facilityId, facilityName, null, null, false, 28, null);
        if (numberOfItemsInCart != null) {
            facilityContext$scan_and_go_lib_release$default.put("cartitems", String.valueOf(numberOfItemsInCart.intValue()));
        }
        Unit unit = Unit.INSTANCE;
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_MANUAL_SEARCH, facilityContext$scan_and_go_lib_release$default);
    }

    public final void trackStateOrderConfirmation(@Nullable Order order) {
        ArrayList arrayList;
        String facilityId;
        String name;
        OrderStore orderStore;
        OrderStore orderStore2;
        List<OrderItem> items;
        if (order == null || (items = order.getItems()) == null) {
            arrayList = null;
        } else {
            List<OrderItem> list = items;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(ProductAnalyticMapper.createProductAnalyticFromOrderItem$default(this.productMapper, (OrderItem) it.next(), null, 2, null));
            }
            arrayList = arrayList2;
        }
        Map<String, String> analyticsContext$default = getAnalyticsContext$default(this, arrayList, null, order != null ? Float.valueOf(order.getTotalDiscount()) : null, null, order, 10, null);
        if (order == null || (orderStore2 = order.getOrderStore()) == null || (facilityId = orderStore2.getFacilityId()) == null) {
            facilityId = "";
        }
        if (order == null || (orderStore = order.getOrderStore()) == null || (name = orderStore.getName()) == null) {
            name = "";
        }
        analyticsContext$default.putAll(MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, facilityId, name, null, null, false, 28, null));
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_CONFIRMATION, analyticsContext$default);
    }

    public final void trackStateProductDetailsToast(@Nullable Facility facility, @NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        String id = facility != null ? facility.getId() : null;
        String str = id == null ? "" : id;
        String name = facility != null ? facility.getName() : null;
        Map<String, String> facilityContext$scan_and_go_lib_release$default = MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, str, name == null ? "" : name, null, null, false, 28, null);
        facilityContext$scan_and_go_lib_release$default.put("search.results.number", "1");
        facilityContext$scan_and_go_lib_release$default.put("search.keyword", sku);
        Unit unit = Unit.INSTANCE;
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_PRODUCT_DETAILS_TOAST, facilityContext$scan_and_go_lib_release$default);
    }

    public final void trackStatePurchaseHistory(boolean hasPastOrders) {
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_PURCHASE_HISTORY_VIEW_TYPE, hasPastOrders ? PURCHASE_HISTORY_PREVIOUS_ORDERS : PURCHASE_HISTORY_NO_PREVIOUS_ORDERS);
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_PURCHASE_HISTORY, mapCreateAnalyticsMap$scan_and_go_lib_release);
    }

    public final void trackStatePurchaseHistoryOrderDetails() {
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_PURCHASE_HISTORY_ORDER_DETAILS, createAnalyticsMap$scan_and_go_lib_release());
    }

    @Override // com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics
    public void trackStateScan(@NotNull String facilityId, @NotNull String facilityName, @Nullable Integer numberOfItemsInCart) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Map<String, String> facilityContext$scan_and_go_lib_release$default = MMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release$default(this, facilityId, facilityName, null, null, false, 28, null);
        if (numberOfItemsInCart != null) {
            facilityContext$scan_and_go_lib_release$default.put("cartitems", String.valueOf(numberOfItemsInCart.intValue()));
        }
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_SCAN, facilityContext$scan_and_go_lib_release$default);
    }

    public final void trackStateStoreList() {
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_STORE_LIST, createAnalyticsMap$scan_and_go_lib_release());
    }

    public final void trackStateTutorialStep(@Nullable TutorialAnalytics model, boolean isFirstTimeLaunched) {
        if (model == null) {
            return;
        }
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, model.getPageDetailName());
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_PAGE_VARIANT, isFirstTimeLaunched ? ANALYTICS_VALUE_FIRST_TIME_USER : ANALYTICS_VALUE_RETURN_USER);
        Map<String, String> map = MapsKt.toMap(mapCreateAnalyticsMap$scan_and_go_lib_release);
        String lowerCase = y.j(model.getStep()).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        trackState$scan_and_go_lib_release(ANALYTICS_STATE_TUTORIAL_STEP + lowerCase, map);
    }
}
