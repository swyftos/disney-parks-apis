package com.disney.wdpro.opp.dine.mvvm.product.presentation;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.opp.dine.analytics.ItemDetailsScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.DinePlanBannerStatus;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNErrorWithUuidsWrapper;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNErrorWrapper;
import com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailUseCases;
import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductState;
import com.disney.wdpro.opp.dine.ui.model.ComboModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductWrapper;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModelsWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductCustomizationsHeaderRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductDetailsRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductInlineDisclaimerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductQuantityRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.RequiredModifierRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppDinePlanUtils;
import com.disney.wdpro.opp.dine.util.OptionalExtKt;
import com.disney.wdpro.opp.dine.util.TrackTimeAction;
import com.google.common.base.p;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 Ã\u00012\u00020\u00012\u00020\u0002:\u0006Ä\u0001Å\u0001Ã\u0001B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010\"2\b\u0010&\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010/J=\u00103\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010\"2\b\u0010&\u001a\u0004\u0018\u00010\"2\b\u00100\u001a\u0004\u0018\u00010\"2\u0006\u0010*\u001a\u00020)2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104JC\u0010<\u001a\u00020\u001f2\b\u00105\u001a\u0004\u0018\u00010\"2\b\u00106\u001a\u0004\u0018\u00010\"2\b\u00107\u001a\u0004\u0018\u00010\"2\f\u0010:\u001a\b\u0012\u0004\u0012\u000209082\u0006\u0010;\u001a\u00020)H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020)H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u001fH\u0002¢\u0006\u0004\b@\u0010!J\u0017\u0010B\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\"H\u0002¢\u0006\u0004\bB\u0010CJ=\u0010J\u001a\u001e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020H0Gj\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020H`I2\u0006\u0010E\u001a\u00020D2\b\u0010F\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bJ\u0010KJ=\u0010O\u001a\u00020\u001f2\b\u0010F\u001a\u0004\u0018\u00010\u00132\"\u0010N\u001a\u001e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020H0Lj\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020H`MH\u0002¢\u0006\u0004\bO\u0010PJ-\u0010T\u001a\u00020\u001f2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q082\u0006\u0010\u0017\u001a\u00020H2\u0006\u0010S\u001a\u000209H\u0002¢\u0006\u0004\bT\u0010UJ=\u0010V\u001a\u00020\u001f2\b\u0010F\u001a\u0004\u0018\u00010\u00132\"\u0010N\u001a\u001e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020H0Lj\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020H`MH\u0002¢\u0006\u0004\bV\u0010PJ7\u0010[\u001a\u00020\u001f2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020H0W2\b\u0010Y\u001a\u0004\u0018\u00010X2\b\u0010Z\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b[\u0010\\J-\u0010^\u001a\u0004\u0018\u00010H2\b\u0010\u0017\u001a\u0004\u0018\u00010Q2\u0006\u0010]\u001a\u00020\u001c2\b\u0010Z\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b^\u0010_J!\u0010a\u001a\u00020\"2\u0006\u0010`\u001a\u00020D2\b\u0010F\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020)2\u0006\u0010c\u001a\u00020\u001cH\u0002¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u001cH\u0002¢\u0006\u0004\bf\u0010\u001eJ\u000f\u0010g\u001a\u000209H\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010k\u001a\u00020\u001f2\u0006\u0010j\u001a\u00020iH\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u001f2\u0006\u0010j\u001a\u00020iH\u0016¢\u0006\u0004\bm\u0010lJ\u0017\u0010p\u001a\u00020\u001f2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u001f2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\br\u0010qJ\u000f\u0010s\u001a\u00020\u001fH\u0016¢\u0006\u0004\bs\u0010!J\u0015\u0010v\u001a\u00020\u001f2\u0006\u0010u\u001a\u00020t¢\u0006\u0004\bv\u0010wJ%\u0010x\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020\"2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u000108¢\u0006\u0004\bx\u0010yJ\u0015\u0010{\u001a\u00020\u001f2\u0006\u0010z\u001a\u00020)¢\u0006\u0004\b{\u0010|J+\u0010~\u001a\u00020\u001f2\u0006\u0010}\u001a\u00020)2\b\u0010\u0017\u001a\u0004\u0018\u00010Q2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b~\u0010\u007fJ#\u0010\u0081\u0001\u001a\u00020\u001f2\u0006\u0010}\u001a\u00020)2\t\u0010\u0017\u001a\u0005\u0018\u00010\u0080\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J-\u0010\u0083\u0001\u001a\u00020\u001f2\u0006\u0010}\u001a\u00020)2\b\u0010\u0017\u001a\u0004\u0018\u00010Q2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0005\b\u0083\u0001\u0010\u007fJ\u0011\u0010\u0084\u0001\u001a\u00020\u001cH&¢\u0006\u0005\b\u0084\u0001\u0010\u001eJ\u001b\u0010\u0086\u0001\u001a\u00020\u001f2\t\u0010\u0017\u001a\u0005\u0018\u00010\u0085\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J-\u0010\u0088\u0001\u001a\u00020\u001f2\u0006\u0010}\u001a\u00020)2\b\u0010\u0017\u001a\u0004\u0018\u00010Q2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0005\b\u0088\u0001\u0010\u007fJ\u0011\u0010\u0089\u0001\u001a\u00020)H$¢\u0006\u0005\b\u0089\u0001\u0010?J\u000f\u0010\u008a\u0001\u001a\u00020\u001f¢\u0006\u0005\b\u008a\u0001\u0010!J\u001a\u0010\u008d\u0001\u001a\u00020\u001f2\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0019\u0010\u0090\u0001\u001a\u00020\u001f2\u0007\u0010\u008f\u0001\u001a\u00020\u001c¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J$\u0010\u0092\u0001\u001a\u00020\u001f2\b\u0010\u0017\u001a\u0004\u0018\u00010Q2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0019\u0010\u0095\u0001\u001a\u00020\u001f2\u0007\u0010\u0094\u0001\u001a\u00020\u001c¢\u0006\u0006\b\u0095\u0001\u0010\u0091\u0001J\u000f\u0010\u0096\u0001\u001a\u00020\u001f¢\u0006\u0005\b\u0096\u0001\u0010!J\"\u0010\u0098\u0001\u001a\u00020\u001f2\u0006\u0010}\u001a\u00020)2\b\u0010\u008c\u0001\u001a\u00030\u0097\u0001¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\u001f¢\u0006\u0005\b\u009a\u0001\u0010!J\u001b\u0010\u009c\u0001\u001a\u00020\u001f2\t\u0010\u009b\u0001\u001a\u0004\u0018\u000109¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J#\u0010¡\u0001\u001a\u00020\u001f2\u0011\u0010 \u0001\u001a\f\u0018\u00010\u009e\u0001j\u0005\u0018\u0001`\u009f\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u000f\u0010£\u0001\u001a\u00020\u001f¢\u0006\u0005\b£\u0001\u0010!J\u0013\u0010¤\u0001\u001a\u0004\u0018\u000109H&¢\u0006\u0005\b¤\u0001\u0010hR\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010¥\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010¦\u0001R\u001d\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\b\b\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010ª\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010«\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010¬\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u00ad\u0001R\u001f\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030¯\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001f\u0010³\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010±\u0001R/\u0010´\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0006\b´\u0001\u0010µ\u0001\u0012\u0005\b·\u0001\u0010!\u001a\u0005\b´\u0001\u0010\u001e\"\u0006\b¶\u0001\u0010\u0091\u0001R/\u0010F\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\bF\u0010¸\u0001\u0012\u0005\b¼\u0001\u0010!\u001a\u0005\b¹\u0001\u0010\u0015\"\u0006\bº\u0001\u0010»\u0001R\u001c\u0010À\u0001\u001a\n\u0012\u0005\u0012\u00030¯\u00010½\u00018F¢\u0006\b\u001a\u0006\b¾\u0001\u0010¿\u0001R\u001c\u0010Â\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010½\u00018F¢\u0006\b\u001a\u0006\bÁ\u0001\u0010¿\u0001¨\u0006Æ\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager;", "itemDetailsScreenAnalyticsManager", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailUseCases;", "productDetailUseCases", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;", "productState", "<init>", "(Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailUseCases;Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;", "createProductDetailsRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;", "Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;", "modifier", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;", "selectedModifierItem", "handleComboMealSelection", "(Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;)Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "updateAddToCartState", "()Z", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "updateProduct", "()V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "createNewCartEntry", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "newUpdatedCartEntry", "currentCartEntry", "handleUpsellSelection", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;)Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "newQuantity", "checkForQuantityChanges", "(I)Z", "Lcom/disney/wdpro/opp/dine/common/DinePlanBannerStatus;", "getDinePlanBanner", "(Lcom/disney/wdpro/opp/dine/common/OppSession;)Lcom/disney/wdpro/opp/dine/common/DinePlanBannerStatus;", "linkedItemCartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "cart", "handleCartEntryUpdates", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;ILcom/disney/wdpro/opp/dine/data/services/order/model/Cart;)V", "oldCartEntry", "updateCartEntry", "linkedCartEntry", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuids", "selectedQuantity", "updateCartEntryWithUuids", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Ljava/util/List;I)V", "getQuantity", "()I", "addProduct", "cartEntry", "isSelectedProductUpsell", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;)Z", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "product", "productDetailsRecyclerModelWrapper", "Ljava/util/HashMap;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;", "Lkotlin/collections/HashMap;", "buildCartEntryModifiersHashMap", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;)Ljava/util/HashMap;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "selectedModifiers", "handleComboMealModifiers", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;Ljava/util/LinkedHashMap;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;", "requiredModifierRecyclerModels", "modifierId", "addRequiredModifiers", "(Ljava/util/List;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;Ljava/lang/String;)V", "handleNonComboMealModifiers", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;", "optionalModifierRecyclerModelsWrapper", "parentId", "buildOptionalModifiersHashMap", "(Ljava/util/Map;Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;Ljava/lang/String;)V", "isRequired", "createCartEntryModifier", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;ZLjava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;", "menuProduct", "createCartEntry", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;)Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "isComboMealModifier", "updateProductPriceView", "(Z)I", "shouldDisplayAlcoholWarningScreen", "getAlcoholWarningMessage", "()Ljava/lang/String;", "Landroidx/lifecycle/e0;", "owner", "onResume", "(Landroidx/lifecycle/e0;)V", "onPause", "Landroid/os/Bundle;", "session", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onRestore", "onAttachView", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "productWrapper", "createProductDetails", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;)V", "createProductDetailsForEditMode", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Ljava/util/List;)V", "quantity", "onQuantityChanged", "(I)V", "position", "onRequiredModifierSelected", "(ILcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "onViewMoreOptionsClicked", "(ILcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;)V", "onSingleRequiredModifierSelected", "hideProductSubtitle", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;", "onOptionalModifierContainerSelected", "(Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;)V", "onOptionalModifierSelected", "getRequiredModifierAdapterViewType", "onAddOrUpdateButtonClicked", "Lcom/disney/wdpro/opp/dine/ui/model/ProductCustomizationsHeaderRecyclerModel;", "recyclerModel", "onCustomizationsHeaderClicked", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductCustomizationsHeaderRecyclerModel;)V", "isUpsell", "onCartButtonClicked", "(Z)V", "onUpsellModifierSelected", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;)V", "hasInlineUpsell", "analyticsTrackStateItemDetail", "onDinePlanBalanceClick", "Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;", "onExpandInlineDisclaimer", "(ILcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;)V", "navigateBack", "errorDescription", "recordAddItemFailureEvent", "(Ljava/lang/String;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "recordLoadImageFailureEvent", "(Ljava/lang/Exception;)V", "showRequiredModifiersErrorBanner", "getCustomizationLabel", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/analytics/ItemDetailsScreenAnalyticsManager;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "getCopyProvider", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/monitoring/menu_item/MobileOrderMenuItemEventRecorder;", "Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailUseCases;", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsState;", "productDetailsMutableState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "productDetailsMutableEvent", "isFragmentInPauseState", "Z", "setFragmentInPauseState", "isFragmentInPauseState$annotations", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;", "getProductDetailsRecyclerModelWrapper", "setProductDetailsRecyclerModelWrapper", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;)V", "getProductDetailsRecyclerModelWrapper$annotations", "Landroidx/lifecycle/m0;", "getProductDetailsState", "()Landroidx/lifecycle/m0;", "productDetailsState", "getProductDetailsEvent", "productDetailsEvent", "Companion", "MobileOrderProductDetailsEvent", "MobileOrderProductDetailsState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderBaseProductViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderBaseProductViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel\n+ 2 BundleExt.kt\ncom/disney/wdpro/fnb/commons/util/BundleExtKt\n*L\n1#1,1004:1\n38#2,4:1005\n16#2,4:1009\n*S KotlinDebug\n*F\n+ 1 MobileOrderBaseProductViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel\n*L\n115#1:1005,4\n116#1:1009,4\n*E\n"})
public abstract class MobileOrderBaseProductViewModel extends r1 implements DefaultLifecycleObserver {

    @NotNull
    private static final String STATE_ADD_ANIM_IN_PROGRESS = "STATE_ADD_ANIM_IN_PROGRESS";

    @NotNull
    private static final String STATE_CART_ENTRY_ID = "STATE_PRODUCT_CART_ENTRY_ID";

    @NotNull
    private static final String STATE_CATEGORY_ID = "STATE_CATEGORY_ID";

    @NotNull
    private static final String STATE_CATEGORY_NAME = "STATE_CATEGORY_NAME";

    @NotNull
    private static final String STATE_IS_FEATURED_ITEM = "STATE_IS_FEATURED_ITEM";

    @NotNull
    private static final String STATE_PRODUCT_IS_CUSTOMIZED = "STATE_PRODUCT_IS_CUSTOMIZED";

    @NotNull
    private static final String STATE_PRODUCT_IS_IN_EDIT_MODE = "STATE_PRODUCT_IS_IN_EDIT_MODE";

    @NotNull
    private static final String STATE_PRODUCT_IS_PARENT_ITEM_UPSELL_SELECTED = "STATE_PRODUCT_IS_PARENT_ITEM_UPSELL_SELECTED";

    @NotNull
    private static final String STATE_PRODUCT_KEY = "STATE_PRODUCT_KEY";

    @NotNull
    private static final String STATE_PRODUCT_RECYCLER_MODEL = "STATE_PRODUCT_RECYCLER_MODEL";

    @NotNull
    private static final String STATE_SUB_CATEGORY_NAME = "STATE_SUB_CATEGORY_NAME";

    @NotNull
    private final OppAnalyticsHelper analyticsHelper;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderMenuItemEventRecorder eventRecorder;
    private boolean isFragmentInPauseState;

    @NotNull
    private final ItemDetailsScreenAnalyticsManager itemDetailsScreenAnalyticsManager;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final MobileOrderProductDetailUseCases productDetailUseCases;

    @NotNull
    private final r0<MobileOrderProductDetailsEvent> productDetailsMutableEvent;

    @NotNull
    private final r0<MobileOrderProductDetailsState> productDetailsMutableState;

    @Nullable
    private ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper;

    @NotNull
    private final ProductState productState;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0010\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0010\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "ShowVNErrorBanner", "ShowErrorBanner", "DisableScreenNavigationActions", "AddToCartAnimation", "AddItemAnimationEndTask", "NotifyProductFinished", "NotifyCustomizationsSection", "NotifyOpenCloseCustomizationsSection", "NavigateOneStepBack", "NavigateToCart", "NavigateToDinePlanBalanceScreen", "NotifyRequiredModifierSelected", "NotifyOptionalModifierSelected", "NotifyUpsellModifierSelected", "NotifySingleRequiredModifierSelected", "NotifyChangesToPosition", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$AddItemAnimationEndTask;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$AddToCartAnimation;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$DisableScreenNavigationActions;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NavigateOneStepBack;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NavigateToCart;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NavigateToDinePlanBalanceScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyChangesToPosition;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyCustomizationsSection;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyOpenCloseCustomizationsSection;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyOptionalModifierSelected;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyProductFinished;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyRequiredModifierSelected;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifySingleRequiredModifierSelected;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyUpsellModifierSelected;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$ShowErrorBanner;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$ShowVNErrorBanner;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderProductDetailsEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$AddItemAnimationEndTask;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AddItemAnimationEndTask extends MobileOrderProductDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            public static final AddItemAnimationEndTask INSTANCE = new AddItemAnimationEndTask();

            private AddItemAnimationEndTask() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$AddToCartAnimation;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "productName", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "animationEndRunnable", "Ljava/lang/Runnable;", "<init>", "(Ljava/lang/String;Ljava/lang/Runnable;)V", "getProductName", "()Ljava/lang/String;", "getAnimationEndRunnable", "()Ljava/lang/Runnable;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AddToCartAnimation extends MobileOrderProductDetailsEvent {
            public static final int $stable = 8;

            @NotNull
            private final Runnable animationEndRunnable;

            @NotNull
            private final String productName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AddToCartAnimation(@NotNull String str, @NotNull Runnable runnable) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "productName");
                Intrinsics.checkNotNullParameter(runnable, "animationEndRunnable");
                this.productName = str;
                this.animationEndRunnable = runnable;
            }

            @NotNull
            public final Runnable getAnimationEndRunnable() {
                return this.animationEndRunnable;
            }

            @NotNull
            public final String getProductName() {
                return this.productName;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$DisableScreenNavigationActions;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "text", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisableScreenNavigationActions extends MobileOrderProductDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            private final String text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisableScreenNavigationActions(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "text");
                this.text = str;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NavigateOneStepBack;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateOneStepBack extends MobileOrderProductDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateOneStepBack INSTANCE = new NavigateOneStepBack();

            private NavigateOneStepBack() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NavigateToCart;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToCart extends MobileOrderProductDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToCart INSTANCE = new NavigateToCart();

            private NavigateToCart() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NavigateToDinePlanBalanceScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToDinePlanBalanceScreen extends MobileOrderProductDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToDinePlanBalanceScreen INSTANCE = new NavigateToDinePlanBalanceScreen();

            private NavigateToDinePlanBalanceScreen() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyChangesToPosition;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "position", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(I)V", "getPosition", "()I", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotifyChangesToPosition extends MobileOrderProductDetailsEvent {
            public static final int $stable = 0;
            private final int position;

            public NotifyChangesToPosition(int i) {
                super(null);
                this.position = i;
            }

            public final int getPosition() {
                return this.position;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyCustomizationsSection;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "optionalModifierRecyclerModelsWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;)V", "getOptionalModifierRecyclerModelsWrapper", "()Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotifyCustomizationsSection extends MobileOrderProductDetailsEvent {
            public static final int $stable = 8;

            @Nullable
            private final OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper;

            public NotifyCustomizationsSection(@Nullable OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper) {
                super(null);
                this.optionalModifierRecyclerModelsWrapper = optionalModifierRecyclerModelsWrapper;
            }

            @Nullable
            public final OptionalModifierRecyclerModelsWrapper getOptionalModifierRecyclerModelsWrapper() {
                return this.optionalModifierRecyclerModelsWrapper;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyOpenCloseCustomizationsSection;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "isExpanded", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "optionalModifiersWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;", "<init>", "(ZLcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;)V", "()Z", "getOptionalModifiersWrapper", "()Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotifyOpenCloseCustomizationsSection extends MobileOrderProductDetailsEvent {
            public static final int $stable = 8;
            private final boolean isExpanded;

            @NotNull
            private final OptionalModifierRecyclerModelsWrapper optionalModifiersWrapper;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotifyOpenCloseCustomizationsSection(boolean z, @NotNull OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper) {
                super(null);
                Intrinsics.checkNotNullParameter(optionalModifierRecyclerModelsWrapper, "optionalModifiersWrapper");
                this.isExpanded = z;
                this.optionalModifiersWrapper = optionalModifierRecyclerModelsWrapper;
            }

            @NotNull
            public final OptionalModifierRecyclerModelsWrapper getOptionalModifiersWrapper() {
                return this.optionalModifiersWrapper;
            }

            /* JADX INFO: renamed from: isExpanded, reason: from getter */
            public final boolean getIsExpanded() {
                return this.isExpanded;
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyOptionalModifierSelected;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "menuProduct", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "price", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "position", "updateUpsellSelection", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "productSubtitleCustomized", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;IIZLjava/lang/String;)V", "getMenuProduct", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "getPrice", "()I", "getPosition", "getUpdateUpsellSelection", "()Z", "getProductSubtitleCustomized", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotifyOptionalModifierSelected extends MobileOrderProductDetailsEvent {
            public static final int $stable = 8;

            @Nullable
            private final MenuProduct menuProduct;
            private final int position;
            private final int price;

            @Nullable
            private final String productSubtitleCustomized;
            private final boolean updateUpsellSelection;

            public NotifyOptionalModifierSelected(@Nullable MenuProduct menuProduct, int i, int i2, boolean z, @Nullable String str) {
                super(null);
                this.menuProduct = menuProduct;
                this.price = i;
                this.position = i2;
                this.updateUpsellSelection = z;
                this.productSubtitleCustomized = str;
            }

            @Nullable
            public final MenuProduct getMenuProduct() {
                return this.menuProduct;
            }

            public final int getPosition() {
                return this.position;
            }

            public final int getPrice() {
                return this.price;
            }

            @Nullable
            public final String getProductSubtitleCustomized() {
                return this.productSubtitleCustomized;
            }

            public final boolean getUpdateUpsellSelection() {
                return this.updateUpsellSelection;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyProductFinished;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "contentDescription", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getContentDescription", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotifyProductFinished extends MobileOrderProductDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            private final String contentDescription;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotifyProductFinished(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "contentDescription");
                this.contentDescription = str;
            }

            @NotNull
            public final String getContentDescription() {
                return this.contentDescription;
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyRequiredModifierSelected;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "menuProduct", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "price", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "comboModifier", "Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;", "enabledPlusButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "productSubtitleCustomized", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "position", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;ILcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;ZLjava/lang/String;I)V", "getMenuProduct", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "getPrice", "()I", "getComboModifier", "()Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;", "getEnabledPlusButton", "()Z", "getProductSubtitleCustomized", "()Ljava/lang/String;", "getPosition", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotifyRequiredModifierSelected extends MobileOrderProductDetailsEvent {
            public static final int $stable = 8;

            @Nullable
            private final ComboModifierRecyclerModel comboModifier;
            private final boolean enabledPlusButton;

            @Nullable
            private final MenuProduct menuProduct;
            private final int position;
            private final int price;

            @Nullable
            private final String productSubtitleCustomized;

            public NotifyRequiredModifierSelected(@Nullable MenuProduct menuProduct, int i, @Nullable ComboModifierRecyclerModel comboModifierRecyclerModel, boolean z, @Nullable String str, int i2) {
                super(null);
                this.menuProduct = menuProduct;
                this.price = i;
                this.comboModifier = comboModifierRecyclerModel;
                this.enabledPlusButton = z;
                this.productSubtitleCustomized = str;
                this.position = i2;
            }

            @Nullable
            public final ComboModifierRecyclerModel getComboModifier() {
                return this.comboModifier;
            }

            public final boolean getEnabledPlusButton() {
                return this.enabledPlusButton;
            }

            @Nullable
            public final MenuProduct getMenuProduct() {
                return this.menuProduct;
            }

            public final int getPosition() {
                return this.position;
            }

            public final int getPrice() {
                return this.price;
            }

            @Nullable
            public final String getProductSubtitleCustomized() {
                return this.productSubtitleCustomized;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifySingleRequiredModifierSelected;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "enablePlusButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hideProductSubtitle", "<init>", "(ZZ)V", "getEnablePlusButton", "()Z", "getHideProductSubtitle", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotifySingleRequiredModifierSelected extends MobileOrderProductDetailsEvent {
            public static final int $stable = 0;
            private final boolean enablePlusButton;
            private final boolean hideProductSubtitle;

            public NotifySingleRequiredModifierSelected(boolean z, boolean z2) {
                super(null);
                this.enablePlusButton = z;
                this.hideProductSubtitle = z2;
            }

            public final boolean getEnablePlusButton() {
                return this.enablePlusButton;
            }

            public final boolean getHideProductSubtitle() {
                return this.hideProductSubtitle;
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyUpsellModifierSelected;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "menuProduct", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "price", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "productSubtitleCustomized", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;ILjava/lang/String;)V", "getMenuProduct", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "getPrice", "()I", "getProductSubtitleCustomized", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotifyUpsellModifierSelected extends MobileOrderProductDetailsEvent {
            public static final int $stable = 8;

            @Nullable
            private final MenuProduct menuProduct;
            private final int price;

            @Nullable
            private final String productSubtitleCustomized;

            public NotifyUpsellModifierSelected(@Nullable MenuProduct menuProduct, int i, @Nullable String str) {
                super(null);
                this.menuProduct = menuProduct;
                this.price = i;
                this.productSubtitleCustomized = str;
            }

            @Nullable
            public final MenuProduct getMenuProduct() {
                return this.menuProduct;
            }

            public final int getPrice() {
                return this.price;
            }

            @Nullable
            public final String getProductSubtitleCustomized() {
                return this.productSubtitleCustomized;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$ShowErrorBanner;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowErrorBanner extends MobileOrderProductDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowErrorBanner(@NotNull String str, @NotNull String str2) {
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

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$ShowVNErrorBanner;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "error", "Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;)V", "getError", "()Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowVNErrorBanner extends MobileOrderProductDetailsEvent {
            public static final int $stable = 8;

            @Nullable
            private final VNErrorWrapper error;

            public ShowVNErrorBanner(@Nullable VNErrorWrapper vNErrorWrapper) {
                super(null);
                this.error = vNErrorWrapper;
            }

            @Nullable
            public final VNErrorWrapper getError() {
                return this.error;
            }
        }

        public /* synthetic */ MobileOrderProductDetailsEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderProductDetailsEvent() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "InitUI", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsState$InitUI;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderProductDetailsState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsState$InitUI;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsState;", "recyclerModelsWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;", "priceSum", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "enabledPlusButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "textButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "alcoholWarningMessage", "isAddAnimInProgress", "addCartHeaderButton", "screenHeader", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;IZLjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "getRecyclerModelsWrapper", "()Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;", "getPriceSum", "()I", "getEnabledPlusButton", "()Z", "getTextButton", "()Ljava/lang/String;", "getAlcoholWarningMessage", "getAddCartHeaderButton", "getScreenHeader", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class InitUI extends MobileOrderProductDetailsState {
            public static final int $stable = 8;
            private final boolean addCartHeaderButton;

            @Nullable
            private final String alcoholWarningMessage;
            private final boolean enabledPlusButton;
            private final boolean isAddAnimInProgress;
            private final int priceSum;

            @Nullable
            private final ProductDetailsRecyclerModelWrapper recyclerModelsWrapper;

            @NotNull
            private final String screenHeader;

            @NotNull
            private final String textButton;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InitUI(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, int i, boolean z, @NotNull String str, @Nullable String str2, boolean z2, boolean z3, @NotNull String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "textButton");
                Intrinsics.checkNotNullParameter(str3, "screenHeader");
                this.recyclerModelsWrapper = productDetailsRecyclerModelWrapper;
                this.priceSum = i;
                this.enabledPlusButton = z;
                this.textButton = str;
                this.alcoholWarningMessage = str2;
                this.isAddAnimInProgress = z2;
                this.addCartHeaderButton = z3;
                this.screenHeader = str3;
            }

            public final boolean getAddCartHeaderButton() {
                return this.addCartHeaderButton;
            }

            @Nullable
            public final String getAlcoholWarningMessage() {
                return this.alcoholWarningMessage;
            }

            public final boolean getEnabledPlusButton() {
                return this.enabledPlusButton;
            }

            public final int getPriceSum() {
                return this.priceSum;
            }

            @Nullable
            public final ProductDetailsRecyclerModelWrapper getRecyclerModelsWrapper() {
                return this.recyclerModelsWrapper;
            }

            @NotNull
            public final String getScreenHeader() {
                return this.screenHeader;
            }

            @NotNull
            public final String getTextButton() {
                return this.textButton;
            }

            /* JADX INFO: renamed from: isAddAnimInProgress, reason: from getter */
            public final boolean getIsAddAnimInProgress() {
                return this.isAddAnimInProgress;
            }
        }

        public /* synthetic */ MobileOrderProductDetailsState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderProductDetailsState() {
        }
    }

    public MobileOrderBaseProductViewModel(@NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull ItemDetailsScreenAnalyticsManager itemDetailsScreenAnalyticsManager, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull OppSession oppSession, @NotNull MobileOrderMenuItemEventRecorder mobileOrderMenuItemEventRecorder, @NotNull MobileOrderProductDetailUseCases mobileOrderProductDetailUseCases, @NotNull ProductState productState) {
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(itemDetailsScreenAnalyticsManager, "itemDetailsScreenAnalyticsManager");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(mobileOrderMenuItemEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderProductDetailUseCases, "productDetailUseCases");
        Intrinsics.checkNotNullParameter(productState, "productState");
        this.analyticsHelper = oppAnalyticsHelper;
        this.itemDetailsScreenAnalyticsManager = itemDetailsScreenAnalyticsManager;
        this.copyProvider = mobileOrderCopyProvider;
        this.oppSession = oppSession;
        this.eventRecorder = mobileOrderMenuItemEventRecorder;
        this.productDetailUseCases = mobileOrderProductDetailUseCases;
        this.productState = productState;
        this.productDetailsMutableState = new r0<>();
        this.productDetailsMutableEvent = new com.disney.wdpro.commons.livedata.b();
    }

    private final void addProduct() {
        CartEntry cartEntry;
        MenuProduct product;
        MenuProduct product2 = this.productState.getProduct();
        String name = null;
        CartEntry cartEntryCreateCartEntry = product2 != null ? createCartEntry(product2, this.productDetailsRecyclerModelWrapper) : null;
        if (this.productState.isParentItemUpsellSelected() == 1) {
            MenuProduct linkedProduct = this.productState.getLinkedProduct();
            CartEntry cartEntryCreateCartEntry2 = linkedProduct != null ? createCartEntry(linkedProduct, this.productDetailUseCases.getRecyclerViewHandlerUseCase().createProductDetailsRecyclerModel(getCustomizationLabel(), this.oppSession.getGifLoopCount(), getDinePlanBanner(this.oppSession), this.productState, linkedProduct, null, null, getRequiredModifierAdapterViewType())) : null;
            if (cartEntryCreateCartEntry != null) {
                cartEntryCreateCartEntry.setLinkedUpsellCartEntryId(cartEntryCreateCartEntry2 != null ? cartEntryCreateCartEntry2.getId() : null);
            }
            if (cartEntryCreateCartEntry2 != null) {
                cartEntryCreateCartEntry2.setLinkedParentCartEntryId(cartEntryCreateCartEntry != null ? cartEntryCreateCartEntry.getId() : null);
            }
            cartEntry = cartEntryCreateCartEntry2;
        } else {
            cartEntry = null;
        }
        p pVarAddToCart = this.oppSession.addToCart(cartEntryCreateCartEntry, cartEntry, getQuantity());
        if (pVarAddToCart.d()) {
            this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.ShowVNErrorBanner((VNErrorWrapper) pVarAddToCart.c()));
        } else {
            this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.DisableScreenNavigationActions(this.copyProvider.getProductDetailAddProductLoaderText()));
            this.productState.setAddAnimInProgress(true);
            Runnable runnable = new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.a
                @Override // java.lang.Runnable
                public final void run() {
                    MobileOrderBaseProductViewModel.addProduct$lambda$2(this.a);
                }
            };
            if (this.productState.isUpsellProduct() && this.oppSession.getDinePlanStatus().hasDinePlan()) {
                this.oppSession.enablePendingCartOptimization();
            }
            r0<MobileOrderProductDetailsEvent> r0Var = this.productDetailsMutableEvent;
            if (cartEntryCreateCartEntry != null && (product = cartEntryCreateCartEntry.getProduct()) != null) {
                name = product.getName();
            }
            if (name == null) {
                name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            r0Var.postValue(new MobileOrderProductDetailsEvent.AddToCartAnimation(name, runnable));
        }
        if (cartEntryCreateCartEntry != null) {
            this.itemDetailsScreenAnalyticsManager.trackAddItemAction(cartEntryCreateCartEntry, getQuantity(), cartEntry, this.oppSession, isSelectedProductUpsell(cartEntryCreateCartEntry), this.productState.getCategoryName(), this.productState.getSubCategoryName());
        }
        this.analyticsHelper.endTimeTrackingAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addProduct$lambda$2(MobileOrderBaseProductViewModel mobileOrderBaseProductViewModel) {
        if (mobileOrderBaseProductViewModel.isFragmentInPauseState) {
            return;
        }
        mobileOrderBaseProductViewModel.productState.setAddAnimInProgress(false);
        mobileOrderBaseProductViewModel.productDetailsMutableEvent.postValue(MobileOrderProductDetailsEvent.AddItemAnimationEndTask.INSTANCE);
    }

    private final void addRequiredModifiers(List<? extends ProductModifierRecyclerModel> requiredModifierRecyclerModels, CartEntryModifier modifier, String modifierId) {
        Iterator<? extends ProductModifierRecyclerModel> it = requiredModifierRecyclerModels.iterator();
        while (it.hasNext()) {
            CartEntryModifier cartEntryModifierCreateCartEntryModifier = createCartEntryModifier(it.next(), true, modifierId);
            modifier.addModifier(cartEntryModifierCreateCartEntryModifier != null ? cartEntryModifierCreateCartEntryModifier.getId() : null, cartEntryModifierCreateCartEntryModifier);
        }
    }

    private final HashMap<String, CartEntryModifier> buildCartEntryModifiersHashMap(MenuProduct product, ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper) {
        LinkedHashMap<String, CartEntryModifier> linkedHashMap = new LinkedHashMap<>();
        if (product.isComboMeal()) {
            handleComboMealModifiers(productDetailsRecyclerModelWrapper, linkedHashMap);
            return linkedHashMap;
        }
        handleNonComboMealModifiers(productDetailsRecyclerModelWrapper, linkedHashMap);
        return linkedHashMap;
    }

    private final void buildOptionalModifiersHashMap(Map<String, CartEntryModifier> selectedModifiers, OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper, String parentId) {
        CartEntryModifier cartEntryModifierCreateCartEntryModifier;
        if (optionalModifierRecyclerModelsWrapper != null) {
            for (OptionalModifierRecyclerModel optionalModifierRecyclerModel : optionalModifierRecyclerModelsWrapper.getOptionalModifierRecyclerModels()) {
                if (optionalModifierRecyclerModel.isCustomized() && !optionalModifierRecyclerModel.isParentItemUpsell() && (cartEntryModifierCreateCartEntryModifier = createCartEntryModifier(optionalModifierRecyclerModel, false, parentId)) != null) {
                    selectedModifiers.put(cartEntryModifierCreateCartEntryModifier.getId(), cartEntryModifierCreateCartEntryModifier);
                }
            }
        }
    }

    private final boolean checkForQuantityChanges(int newQuantity) {
        return newQuantity == (this.productState.getUuids().isEmpty() ? 1 : this.productState.getUuids().size());
    }

    private final CartEntry createCartEntry(MenuProduct menuProduct, ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper) {
        CartEntry cartEntryBuild = new CartEntry.Builder(this.oppSession.getCart()).setMenuProduct(menuProduct).setModifierMap(buildCartEntryModifiersHashMap(menuProduct, productDetailsRecyclerModelWrapper)).setCategoryId(this.productState.getCategoryId()).setFeaturedItem(this.productState.isFeaturedItem()).build();
        Intrinsics.checkNotNullExpressionValue(cartEntryBuild, "build(...)");
        return cartEntryBuild;
    }

    private final CartEntryModifier createCartEntryModifier(ProductModifierRecyclerModel modifier, boolean isRequired, String parentId) {
        ProductModifierItemRecyclerModel selectedModifier;
        if (modifier == null || (selectedModifier = modifier.getSelectedModifier()) == null) {
            return null;
        }
        return new CartEntryModifier.Builder().setId(modifier.getId()).setName(modifier.getTitle()).setSkuId(modifier.getSkuId()).setProduct(new MenuProduct.Builder().setId(selectedModifier.getId()).setSkuId(selectedModifier.getSkuId()).setName(selectedModifier.getName()).setPriceInCents(selectedModifier.getPrice()).setUpsell(modifier.isUpsell()).build()).setRequired(isRequired).setParentId(parentId).build();
    }

    private final CartEntry createNewCartEntry() {
        MenuProduct product = this.productState.getProduct();
        if (product != null) {
            return createCartEntry(product, this.productDetailsRecyclerModelWrapper);
        }
        return null;
    }

    private final ProductDetailsRecyclerModelWrapper createProductDetailsRecyclerModel() {
        MobileOrderProductDetailsRecyclerViewHandlerUseCase recyclerViewHandlerUseCase = this.productDetailUseCases.getRecyclerViewHandlerUseCase();
        String customizationLabel = getCustomizationLabel();
        int gifLoopCount = this.oppSession.getGifLoopCount();
        DinePlanBannerStatus dinePlanBanner = getDinePlanBanner(this.oppSession);
        ProductState productState = this.productState;
        return recyclerViewHandlerUseCase.createProductDetailsRecyclerModel(customizationLabel, gifLoopCount, dinePlanBanner, productState, productState.getProduct(), this.productState.getLinkedProduct(), null, getRequiredModifierAdapterViewType());
    }

    private final String getAlcoholWarningMessage() {
        String alcoholWarningMessage;
        Facility facility = this.oppSession.getFacility();
        return (facility == null || facility.getFacilityMenu() == null || (alcoholWarningMessage = facility.getFacilityMenu().getAlcoholWarningMessage()) == null) ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : alcoholWarningMessage;
    }

    private final DinePlanBannerStatus getDinePlanBanner(OppSession oppSession) {
        if (oppSession.getDinePlanStatus().hasDinePlan()) {
            return OppDinePlanUtils.getDinePlanBannerStatus(oppSession);
        }
        return null;
    }

    public static /* synthetic */ void getProductDetailsRecyclerModelWrapper$annotations() {
    }

    private final int getQuantity() {
        ProductQuantityRecyclerModel productQuantityRecyclerModel;
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper;
        if (productDetailsRecyclerModelWrapper == null || (productQuantityRecyclerModel = productDetailsRecyclerModelWrapper.getProductQuantityRecyclerModel()) == null) {
            return 0;
        }
        return productQuantityRecyclerModel.getQuantity();
    }

    private final void handleCartEntryUpdates(CartEntry newUpdatedCartEntry, CartEntry currentCartEntry, CartEntry linkedItemCartEntry, int newQuantity, Cart cart) {
        if (!this.productState.getUuids().isEmpty() && newUpdatedCartEntry != null) {
            updateCartEntryWithUuids(currentCartEntry, newUpdatedCartEntry, linkedItemCartEntry, this.productState.getUuids(), newQuantity);
            return;
        }
        p pVarUpdateCartEntry = cart.updateCartEntry(this.productState.getCartEntryId(), newUpdatedCartEntry, linkedItemCartEntry, newQuantity);
        if (pVarUpdateCartEntry.d()) {
            this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.ShowVNErrorBanner((VNErrorWrapper) pVarUpdateCartEntry.c()));
            return;
        }
        if (this.oppSession.getDinePlanStatus().hasDinePlan()) {
            this.oppSession.enablePendingCartOptimization();
        }
        this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifyProductFinished(this.copyProvider.getProductDetailCartUpdatedContentDescription()));
    }

    private final void handleComboMealModifiers(ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, LinkedHashMap<String, CartEntryModifier> selectedModifiers) {
        List<ComboModifierRecyclerModel> comboModifierRecyclerModels = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getComboModifierRecyclerModels() : null;
        if (comboModifierRecyclerModels == null) {
            comboModifierRecyclerModels = CollectionsKt.emptyList();
        }
        for (ComboModifierRecyclerModel comboModifierRecyclerModel : comboModifierRecyclerModels) {
            CartEntryModifier cartEntryModifierCreateCartEntryModifier = createCartEntryModifier(comboModifierRecyclerModel, true, null);
            if (cartEntryModifierCreateCartEntryModifier != null) {
                String id = cartEntryModifierCreateCartEntryModifier.getId();
                List<? extends ProductModifierRecyclerModel> requiredModifierRecyclerModels = comboModifierRecyclerModel.getRequiredModifierRecyclerModels();
                Intrinsics.checkNotNullExpressionValue(requiredModifierRecyclerModels, "getRequiredModifierRecyclerModels(...)");
                Intrinsics.checkNotNull(id);
                addRequiredModifiers(requiredModifierRecyclerModels, cartEntryModifierCreateCartEntryModifier, id);
                HashMap modifiers = cartEntryModifierCreateCartEntryModifier.getModifiers();
                Intrinsics.checkNotNullExpressionValue(modifiers, "getModifiers(...)");
                buildOptionalModifiersHashMap(modifiers, comboModifierRecyclerModel.getOptionalModifierRecyclerModelsWrapper(), id);
                selectedModifiers.put(cartEntryModifierCreateCartEntryModifier.getId(), cartEntryModifierCreateCartEntryModifier);
            }
        }
    }

    private final ComboModifierRecyclerModel handleComboMealSelection(ComboModifierRecyclerModel modifier, ProductModifierItemRecyclerModel selectedModifierItem) {
        ComboModifierRecyclerModel comboModifierRecyclerModelHandleComboMealSelection = this.productDetailUseCases.getRecyclerViewHandlerUseCase().handleComboMealSelection(this.productState, modifier, selectedModifierItem, getRequiredModifierAdapterViewType());
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper;
        if (productDetailsRecyclerModelWrapper != null) {
            productDetailsRecyclerModelWrapper.updateComboModifier(modifier, comboModifierRecyclerModelHandleComboMealSelection);
        }
        return comboModifierRecyclerModelHandleComboMealSelection;
    }

    private final void handleNonComboMealModifiers(ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, LinkedHashMap<String, CartEntryModifier> selectedModifiers) {
        List requiredModifierRecyclerModels = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getRequiredModifierRecyclerModels() : null;
        if (requiredModifierRecyclerModels == null) {
            requiredModifierRecyclerModels = CollectionsKt.emptyList();
        }
        Iterator it = requiredModifierRecyclerModels.iterator();
        while (it.hasNext()) {
            CartEntryModifier cartEntryModifierCreateCartEntryModifier = createCartEntryModifier((RequiredModifierRecyclerModel) it.next(), true, null);
            if (cartEntryModifierCreateCartEntryModifier != null) {
                selectedModifiers.put(cartEntryModifierCreateCartEntryModifier.getId(), cartEntryModifierCreateCartEntryModifier);
            }
        }
        buildOptionalModifiersHashMap(selectedModifiers, productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getOptionalModifierRecyclerModelsWrapper() : null, null);
    }

    private final CartEntry handleUpsellSelection(CartEntry newUpdatedCartEntry, CartEntry currentCartEntry) {
        if (this.productState.isParentItemUpsellSelected() != 1) {
            String linkedParentCartEntryId = currentCartEntry != null ? currentCartEntry.getLinkedParentCartEntryId() : null;
            if (fb.m.b(linkedParentCartEntryId) && newUpdatedCartEntry != null) {
                newUpdatedCartEntry.setLinkedParentCartEntryId(linkedParentCartEntryId);
            }
            return null;
        }
        MenuProduct linkedProduct = this.productState.getLinkedProduct();
        CartEntry cartEntryCreateCartEntry = linkedProduct != null ? createCartEntry(linkedProduct, this.productDetailUseCases.getRecyclerViewHandlerUseCase().createProductDetailsRecyclerModel(getCustomizationLabel(), this.oppSession.getGifLoopCount(), getDinePlanBanner(this.oppSession), this.productState, linkedProduct, null, null, getRequiredModifierAdapterViewType())) : null;
        if (newUpdatedCartEntry != null) {
            newUpdatedCartEntry.setLinkedUpsellCartEntryId(cartEntryCreateCartEntry != null ? cartEntryCreateCartEntry.getId() : null);
        }
        if (cartEntryCreateCartEntry != null) {
            cartEntryCreateCartEntry.setLinkedParentCartEntryId(newUpdatedCartEntry != null ? newUpdatedCartEntry.getId() : null);
        }
        return cartEntryCreateCartEntry;
    }

    public static /* synthetic */ void isFragmentInPauseState$annotations() {
    }

    private final boolean isSelectedProductUpsell(CartEntry cartEntry) {
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper;
        return productDetailsRecyclerModelWrapper != null && productDetailsRecyclerModelWrapper.shouldDisplayUpsell() && fb.m.b(cartEntry.getLinkedUpsellCartEntryId());
    }

    private final boolean shouldDisplayAlcoholWarningScreen() {
        return this.productState.isAlcohol() && !this.oppSession.hasDisplayedAlcoholWarning() && getAlcoholWarningMessage().length() > 0;
    }

    private final boolean updateAddToCartState() {
        return this.productDetailUseCases.getRecyclerViewHandlerUseCase().checkAreAllModifiersSelected(this.productState, this.productDetailsRecyclerModelWrapper);
    }

    private final void updateCartEntryWithUuids(CartEntry oldCartEntry, CartEntry updateCartEntry, CartEntry linkedCartEntry, List<String> uuids, int selectedQuantity) {
        p pVarUpdateCartEntryQuantity = this.oppSession.getCart().updateCartEntryQuantity(oldCartEntry, updateCartEntry, linkedCartEntry, uuids, selectedQuantity);
        Intrinsics.checkNotNullExpressionValue(pVarUpdateCartEntryQuantity, "updateCartEntryQuantity(...)");
        Optional javaUtil = OptionalExtKt.toJavaUtil(pVarUpdateCartEntryQuantity);
        if (!javaUtil.isPresent() || ((VNErrorWithUuidsWrapper) javaUtil.get()).getVnErrorWrapper() == null) {
            this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifyProductFinished(this.copyProvider.getProductDetailCartUpdatedContentDescription()));
            return;
        }
        this.productState.getUuids().clear();
        this.productState.getUuids().addAll(((VNErrorWithUuidsWrapper) javaUtil.get()).getNewUuids());
        if (!uuids.isEmpty()) {
            this.productState.setCartEntryId(uuids.get(0));
        }
        this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.ShowVNErrorBanner(((VNErrorWithUuidsWrapper) javaUtil.get()).getVnErrorWrapper()));
    }

    private final void updateProduct() {
        this.itemDetailsScreenAnalyticsManager.trackModifyConfirmAction(this.oppSession);
        Cart cart = this.oppSession.getCart();
        int quantity = getQuantity();
        CartEntry cartEntry = cart.getCartEntry(this.productState.getCartEntryId());
        CartEntry cartEntryCreateNewCartEntry = createNewCartEntry();
        CartEntry cartEntryHandleUpsellSelection = handleUpsellSelection(cartEntryCreateNewCartEntry, cartEntry);
        if (checkForQuantityChanges(quantity) && Intrinsics.areEqual(cartEntryCreateNewCartEntry, cartEntry)) {
            this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifyProductFinished(this.copyProvider.getProductDetailCartUpdatedContentDescription()));
        } else {
            Intrinsics.checkNotNull(cart);
            handleCartEntryUpdates(cartEntryCreateNewCartEntry, cartEntry, cartEntryHandleUpsellSelection, quantity, cart);
        }
    }

    private final int updateProductPriceView(boolean isComboMealModifier) {
        int iUpdateProductPriceView = this.productDetailUseCases.getRecyclerViewHandlerUseCase().updateProductPriceView(this.productDetailsRecyclerModelWrapper, this.productState, isComboMealModifier);
        MenuProduct product = this.productState.getProduct();
        return (product != null ? product.getPrice() : 0) + iUpdateProductPriceView;
    }

    public final void analyticsTrackStateItemDetail(boolean hasInlineUpsell) {
        MenuProduct product = this.productState.getProduct();
        if (product != null) {
            this.itemDetailsScreenAnalyticsManager.trackState(new ItemDetailsScreenAnalyticsManager.TrackItemDetailsStateParams(this.oppSession, product, getQuantity(), hasInlineUpsell, this.productState.isFeaturedItem(), this.productState.isUpsellProduct(), this.productState.getCategoryName(), this.productState.getSubCategoryName()));
        }
    }

    public final void createProductDetails(@NotNull MenuProductWrapper productWrapper) {
        Intrinsics.checkNotNullParameter(productWrapper, "productWrapper");
        this.productState.createProductDetails(productWrapper, this.oppSession.getFacility().getFacilityMenu());
        this.productDetailsRecyclerModelWrapper = createProductDetailsRecyclerModel();
    }

    public final void createProductDetailsForEditMode(@NotNull CartEntry cartEntry, @Nullable List<String> uuids) {
        Intrinsics.checkNotNullParameter(cartEntry, "cartEntry");
        this.productState.createProductDetailsForEditMode(cartEntry, uuids, this.oppSession.getFacility().getFacilityMenu());
        HashMap<String, CartEntryModifier> modifierHashMap = cartEntry.getModifierHashMap();
        MobileOrderProductDetailsRecyclerViewHandlerUseCase recyclerViewHandlerUseCase = this.productDetailUseCases.getRecyclerViewHandlerUseCase();
        String customizationLabel = getCustomizationLabel();
        int gifLoopCount = this.oppSession.getGifLoopCount();
        DinePlanBannerStatus dinePlanBanner = getDinePlanBanner(this.oppSession);
        ProductState productState = this.productState;
        this.productDetailsRecyclerModelWrapper = recyclerViewHandlerUseCase.createProductDetailsRecyclerModel(customizationLabel, gifLoopCount, dinePlanBanner, productState, productState.getProduct(), this.productState.getLinkedProduct(), modifierHashMap, getRequiredModifierAdapterViewType());
        MobileOrderProductDetailsRecyclerViewHandlerUseCase recyclerViewHandlerUseCase2 = this.productDetailUseCases.getRecyclerViewHandlerUseCase();
        ProductState productState2 = this.productState;
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper;
        Intrinsics.checkNotNull(modifierHashMap);
        recyclerViewHandlerUseCase2.restoreSelectedModifiers(productState2, productDetailsRecyclerModelWrapper, modifierHashMap);
    }

    @NotNull
    protected final MobileOrderCopyProvider getCopyProvider() {
        return this.copyProvider;
    }

    @Nullable
    public abstract String getCustomizationLabel();

    @NotNull
    public final m0<MobileOrderProductDetailsEvent> getProductDetailsEvent() {
        return this.productDetailsMutableEvent;
    }

    @Nullable
    public final ProductDetailsRecyclerModelWrapper getProductDetailsRecyclerModelWrapper() {
        return this.productDetailsRecyclerModelWrapper;
    }

    @NotNull
    public final m0<MobileOrderProductDetailsState> getProductDetailsState() {
        return this.productDetailsMutableState;
    }

    protected abstract int getRequiredModifierAdapterViewType();

    public abstract boolean hideProductSubtitle();

    /* JADX INFO: renamed from: isFragmentInPauseState, reason: from getter */
    public final boolean getIsFragmentInPauseState() {
        return this.isFragmentInPauseState;
    }

    public final void navigateBack() {
        ItemDetailsScreenAnalyticsManager itemDetailsScreenAnalyticsManager = this.itemDetailsScreenAnalyticsManager;
        Facility facility = this.oppSession.getFacility();
        Intrinsics.checkNotNullExpressionValue(facility, "getFacility(...)");
        itemDetailsScreenAnalyticsManager.trackBackAction(facility);
        this.productDetailsMutableEvent.postValue(MobileOrderProductDetailsEvent.NavigateOneStepBack.INSTANCE);
    }

    public final void onAddOrUpdateButtonClicked() {
        this.productDetailsMutableEvent.setValue(new MobileOrderProductDetailsEvent.DisableScreenNavigationActions(this.copyProvider.getProductDetailAddProductLoaderText()));
        if (this.productState.isInEditMode()) {
            updateProduct();
        } else {
            addProduct();
        }
        this.analyticsHelper.startTimeTrackingAction(TrackTimeAction.addItem);
    }

    public void onAttachView() {
        String alcoholWarningMessage;
        boolean z = updateAddToCartState() || this.productState.isInEditMode();
        String productDetailUpdateButtonText = this.productState.isInEditMode() ? this.copyProvider.getProductDetailUpdateButtonText() : this.copyProvider.getProductDetailAddButtonText();
        int iUpdateProductPriceView = updateProductPriceView(this.productState.isComboMeal());
        if (shouldDisplayAlcoholWarningScreen()) {
            alcoholWarningMessage = getAlcoholWarningMessage();
            this.oppSession.disableAlcoholWarning();
        } else {
            alcoholWarningMessage = null;
        }
        this.productDetailsMutableState.postValue(new MobileOrderProductDetailsState.InitUI(this.productDetailsRecyclerModelWrapper, iUpdateProductPriceView, z, productDetailUpdateButtonText, alcoholWarningMessage, this.productState.isAddAnimInProgress(), this.productState.isUpsell() || this.productState.isInEditMode(), this.copyProvider.getProductDetailScreenHeader()));
    }

    public final void onCartButtonClicked(boolean isUpsell) {
        this.analyticsHelper.trackActionCartItemDetail();
        if (isUpsell) {
            this.productDetailsMutableEvent.postValue(MobileOrderProductDetailsEvent.NavigateOneStepBack.INSTANCE);
        } else {
            this.productDetailsMutableEvent.postValue(MobileOrderProductDetailsEvent.NavigateToCart.INSTANCE);
        }
    }

    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public final void onCustomizationsHeaderClicked(@NotNull ProductCustomizationsHeaderRecyclerModel recyclerModel) {
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        String parentId = recyclerModel.getParentId();
        MobileOrderProductDetailsRecyclerViewHandlerUseCase recyclerViewHandlerUseCase = this.productDetailUseCases.getRecyclerViewHandlerUseCase();
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper;
        Intrinsics.checkNotNull(parentId);
        OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper = recyclerViewHandlerUseCase.findOptionalModifiersWrapper(productDetailsRecyclerModelWrapper, parentId);
        if (optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper == null) {
            return;
        }
        this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifyOpenCloseCustomizationsSection(recyclerModel.isExpanded(), optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper));
    }

    public /* bridge */ /* synthetic */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public final void onDinePlanBalanceClick() {
        this.analyticsHelper.trackActionViewYourBalance("OPPDetail");
        this.productDetailsMutableEvent.postValue(MobileOrderProductDetailsEvent.NavigateToDinePlanBalanceScreen.INSTANCE);
    }

    public final void onExpandInlineDisclaimer(int position, @NotNull ProductInlineDisclaimerRecyclerModel recyclerModel) {
        List productInlineDisclaimerRecyclerModels;
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper;
        if (productDetailsRecyclerModelWrapper != null) {
            ProductInlineDisclaimerRecyclerModel productInlineDisclaimerRecyclerModel = null;
            Object obj = null;
            productInlineDisclaimerRecyclerModel = null;
            if (productDetailsRecyclerModelWrapper != null && (productInlineDisclaimerRecyclerModels = productDetailsRecyclerModelWrapper.getProductInlineDisclaimerRecyclerModels()) != null) {
                for (Object obj2 : productInlineDisclaimerRecyclerModels) {
                    if (StringsKt.equals(((ProductInlineDisclaimerRecyclerModel) obj2).getId(), recyclerModel.getId(), true)) {
                        obj = obj2;
                        break;
                    }
                }
                productInlineDisclaimerRecyclerModel = (ProductInlineDisclaimerRecyclerModel) obj;
            }
            if (productInlineDisclaimerRecyclerModel != null) {
                productInlineDisclaimerRecyclerModel.setExpanded(true);
                this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifyChangesToPosition(position));
                MenuProduct product = this.productState.getProduct();
                if (product != null) {
                    this.itemDetailsScreenAnalyticsManager.trackActionLearnMore(product, this.productState.isFeaturedItem(), this.productState.isUpsellProduct());
                }
            }
        }
    }

    public final void onOptionalModifierContainerSelected(@Nullable OptionalModifierRecyclerModel modifier) {
        this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifyCustomizationsSection(this.productDetailUseCases.getRecyclerViewHandlerUseCase().onOptionalModifierContainerSelected(this.productDetailsRecyclerModelWrapper, modifier)));
    }

    public void onOptionalModifierSelected(int position, @Nullable ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem) {
        boolean z;
        if (modifier != null) {
            modifier.setSelectedModifierId(selectedModifierItem != null ? selectedModifierItem.getId() : null);
        }
        boolean z2 = modifier != null && modifier.isComboMealModifier();
        int iUpdateProductPriceView = updateProductPriceView(z2);
        this.productDetailUseCases.getRecyclerViewHandlerUseCase().collapseAllModifiers(this.productDetailsRecyclerModelWrapper, modifier);
        if (modifier == null || !modifier.isUpsell()) {
            z = false;
        } else {
            this.productDetailUseCases.getRecyclerViewHandlerUseCase().selectModifierUpsell(this.productDetailsRecyclerModelWrapper, modifier, selectedModifierItem, z2);
            this.productState.setParentItemUpsellSelected(this.productDetailUseCases.getRecyclerViewHandlerUseCase().isParentItemUpsellOptionSelected(this.productState, selectedModifierItem));
            z = true;
        }
        this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifyOptionalModifierSelected(this.productState.getProduct(), iUpdateProductPriceView, position, z, getCustomizationLabel()));
    }

    public void onPause(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.isFragmentInPauseState = true;
        super.onPause(owner);
    }

    public final void onQuantityChanged(int quantity) {
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper;
        ProductQuantityRecyclerModel productQuantityRecyclerModel = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getProductQuantityRecyclerModel() : null;
        this.analyticsHelper.trackActionQuantityChanged(productQuantityRecyclerModel != null ? productQuantityRecyclerModel.getQuantity() : 0, quantity);
        if (productQuantityRecyclerModel != null) {
            productQuantityRecyclerModel.setQuantity(quantity);
        }
    }

    public void onRequiredModifierSelected(int position, @Nullable ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem) {
        if (modifier != null) {
            modifier.setSelectedModifierId(selectedModifierItem != null ? selectedModifierItem.getId() : null);
        }
        ComboModifierRecyclerModel comboModifierRecyclerModelHandleComboMealSelection = modifier instanceof ComboModifierRecyclerModel ? handleComboMealSelection((ComboModifierRecyclerModel) modifier, selectedModifierItem) : null;
        boolean z = false;
        if (modifier != null && modifier.isComboMealModifier()) {
            z = true;
        }
        this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifyRequiredModifierSelected(this.productState.getProduct(), updateProductPriceView(z), comboModifierRecyclerModelHandleComboMealSelection, updateAddToCartState(), getCustomizationLabel(), position));
    }

    public void onRestore(@NotNull Bundle session) {
        Serializable serializable;
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(session, "session");
        ProductState productState = this.productState;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            serializable = session.getSerializable(STATE_PRODUCT_KEY, MenuProduct.class);
        } else {
            Serializable serializable2 = session.getSerializable(STATE_PRODUCT_KEY);
            if (!(serializable2 instanceof MenuProduct)) {
                serializable2 = null;
            }
            serializable = (MenuProduct) serializable2;
        }
        productState.setProduct(serializable instanceof MenuProduct ? (MenuProduct) serializable : null);
        if (i >= 33) {
            parcelable = (Parcelable) session.getParcelable(STATE_PRODUCT_RECYCLER_MODEL, ProductDetailsRecyclerModelWrapper.class);
        } else {
            Parcelable parcelable2 = session.getParcelable(STATE_PRODUCT_RECYCLER_MODEL);
            parcelable = (ProductDetailsRecyclerModelWrapper) (parcelable2 instanceof ProductDetailsRecyclerModelWrapper ? parcelable2 : null);
        }
        this.productDetailsRecyclerModelWrapper = (ProductDetailsRecyclerModelWrapper) parcelable;
        productState.setCustomized(session.getBoolean(STATE_PRODUCT_IS_CUSTOMIZED, false));
        productState.setAddAnimInProgress(session.getBoolean(STATE_ADD_ANIM_IN_PROGRESS, false));
        productState.setInEditMode(session.getBoolean(STATE_PRODUCT_IS_IN_EDIT_MODE, false));
        productState.setCartEntryId(session.getString(STATE_CART_ENTRY_ID));
        productState.setParentItemUpsellSelected(session.getInt(STATE_PRODUCT_IS_PARENT_ITEM_UPSELL_SELECTED, 0));
        productState.setCategoryName(session.getString(STATE_CATEGORY_NAME));
        productState.setSubCategoryName(session.getString(STATE_SUB_CATEGORY_NAME));
        productState.setCategoryId(session.getString(STATE_CATEGORY_ID));
        productState.setFeaturedItem(session.getBoolean(STATE_IS_FEATURED_ITEM, false));
    }

    public void onResume(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.isFragmentInPauseState = false;
        super.onResume(owner);
    }

    public void onSaveInstanceState(@NotNull Bundle session) {
        Intrinsics.checkNotNullParameter(session, "session");
        ProductState productState = this.productState;
        session.putSerializable(STATE_PRODUCT_KEY, productState.getProduct());
        session.putParcelable(STATE_PRODUCT_RECYCLER_MODEL, this.productDetailsRecyclerModelWrapper);
        session.putBoolean(STATE_PRODUCT_IS_CUSTOMIZED, productState.isCustomized());
        session.putBoolean(STATE_ADD_ANIM_IN_PROGRESS, productState.isAddAnimInProgress());
        session.putBoolean(STATE_PRODUCT_IS_IN_EDIT_MODE, productState.isInEditMode());
        session.putString(STATE_CART_ENTRY_ID, productState.getCartEntryId());
        if (productState.isParentItemUpsellSelected() != 0) {
            session.putInt(STATE_PRODUCT_IS_PARENT_ITEM_UPSELL_SELECTED, productState.isParentItemUpsellSelected());
        }
        session.putString(STATE_CATEGORY_NAME, productState.getCategoryName());
        session.putString(STATE_SUB_CATEGORY_NAME, productState.getSubCategoryName());
        session.putString(STATE_CATEGORY_ID, productState.getCategoryId());
        session.putBoolean(STATE_IS_FEATURED_ITEM, productState.isFeaturedItem());
    }

    public void onSingleRequiredModifierSelected(int position, @Nullable ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem) {
        if (modifier != null) {
            modifier.setSelectedModifierId(selectedModifierItem != null ? selectedModifierItem.getId() : null);
        }
        this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifySingleRequiredModifierSelected(updateAddToCartState(), hideProductSubtitle()));
    }

    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }

    public final void onUpsellModifierSelected(@Nullable ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem) {
        this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifyUpsellModifierSelected(this.productState.getProduct(), updateProductPriceView(this.productDetailUseCases.getRecyclerViewHandlerUseCase().onUpsellModifierSelected(this.productState, this.productDetailsRecyclerModelWrapper, modifier, selectedModifierItem)), getCustomizationLabel()));
    }

    public final void onViewMoreOptionsClicked(int position, @Nullable RequiredModifierRecyclerModel modifier) {
        if (modifier != null) {
            modifier.expand();
        }
        this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.NotifyChangesToPosition(position));
    }

    public final void recordAddItemFailureEvent(@Nullable String errorDescription) {
        MobileOrderMenuItemEventRecorder mobileOrderMenuItemEventRecorder = this.eventRecorder;
        String id = this.oppSession.getFacility().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        MenuProduct product = this.productState.getProduct();
        String id2 = product != null ? product.getId() : null;
        if (id2 == null) {
            id2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String str = id2;
        MenuProduct product2 = this.productState.getProduct();
        mobileOrderMenuItemEventRecorder.addItem(new MobileOrderMenuItemEventRecorder.AddItemParams.Failure((hq.c) null, (hq.e) null, id, str, product2 != null ? product2.getName() : null, errorDescription, 3, (DefaultConstructorMarker) null));
    }

    public final void recordLoadImageFailureEvent(@Nullable Exception error) {
        MobileOrderMenuItemEventRecorder mobileOrderMenuItemEventRecorder = this.eventRecorder;
        String id = this.oppSession.getFacility().getId();
        String str = id == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : id;
        MenuProduct product = this.productState.getProduct();
        String name = product != null ? product.getName() : null;
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        MenuProduct product2 = this.productState.getProduct();
        String detailImageUrl = product2 != null ? product2.getDetailImageUrl() : null;
        if (detailImageUrl == null) {
            detailImageUrl = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        MenuProduct product3 = this.productState.getProduct();
        String id2 = product3 != null ? product3.getId() : null;
        mobileOrderMenuItemEventRecorder.loadImage(new MobileOrderMenuItemEventRecorder.LoadImageParams.Failure((hq.c) null, (hq.e) null, str, name, detailImageUrl, id2 == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : id2, error, 3, (DefaultConstructorMarker) null));
    }

    public final void setFragmentInPauseState(boolean z) {
        this.isFragmentInPauseState = z;
    }

    public final void setProductDetailsRecyclerModelWrapper(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper) {
        this.productDetailsRecyclerModelWrapper = productDetailsRecyclerModelWrapper;
    }

    public final void showRequiredModifiersErrorBanner() {
        this.productDetailsMutableEvent.postValue(new MobileOrderProductDetailsEvent.ShowErrorBanner(this.copyProvider.getProductDetailRequiredModifierTitle(), this.copyProvider.getProductDetailRequiredModifierMessage()));
    }
}
