package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.app.Application;
import android.content.Context;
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
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase;
import com.disney.commerce.hkdlcommercelib.domain.PoiInformationEntity;
import com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProductBasketUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ProductDetailUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ShowInformationSummaryEntity;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityData;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityItemOption;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityItemOptionGroup;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityStatus;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketItem;
import com.disney.commerce.hkdlcommercelib.domain.entity.ProductDiscountPrice;
import com.disney.commerce.hkdlcommercelib.domain.mapper.FacilityMapper;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.extensions.OnePlatformUiConfigExtKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.AllergenAccessibility;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.AllergenDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.ProductTimeslot;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.ProductTimeslotGroup;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.TimeBoundDpaDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntityWithItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionGroup;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionGroupDetail;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionList;
import com.disney.commerce.hkdlcommercelib.models.ui.ExternalLink;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalogKt;
import com.disney.commerce.hkdlcommercelib.models.ui.Item;
import com.disney.commerce.hkdlcommercelib.models.ui.ItemDetail;
import com.disney.commerce.hkdlcommercelib.models.ui.POIInfo;
import com.disney.commerce.hkdlcommercelib.models.ui.ProductDetail;
import com.disney.commerce.hkdlcommercelib.utilities.AnalyticsActionHelper;
import com.disney.commerce.hkdlcommercelib.utilities.AnalyticsPageHelper;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.model.OnePlatformImportantDetail;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.data.model.OnePlatformUiConfigKt;
import com.disney.hkdlcore.data.model.PoiLocationConfig;
import com.disney.hkdlcore.data.model.SalesConfig;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.utilities.DateTimeUtils;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdluilib.view.noticebar.NoticeBarDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogItemAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogItemDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerComposeDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItemAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItemDisplayModel;
import com.disney.hkdluilib.view.selectquantity.SelectQuantityDisplayModel;
import com.disney.hkdluilib.view.textbutton.TextIconButtonDisplayModel;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u0082\u00022\u00020\u0001:\u0002\u0082\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0018JG\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJc\u0010)\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b)\u0010*Jc\u0010+\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b+\u0010*J\u001f\u0010.\u001a\u00020\u00162\u0006\u0010-\u001a\u00020,2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b.\u0010/J#\u00103\u001a\b\u0012\u0004\u0012\u0002020\u001a2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001aH\u0002¢\u0006\u0004\b3\u00104J\u0013\u00105\u001a\u00020\u0014*\u00020\u0010H\u0002¢\u0006\u0004\b5\u00106J\u008b\u0001\u0010<\u001a\u00020;2\u0006\u0010\u000f\u001a\u00020\u000e2r\u0010:\u001an\u0012\u0004\u0012\u00020\u0010\u0012,\u0012*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100807j\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001008`907j6\u0012\u0004\u0012\u00020\u0010\u0012,\u0012*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100807j\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001008`9`9H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0014H\u0002¢\u0006\u0004\bA\u0010BJ)\u0010D\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bD\u0010EJ\u0015\u0010H\u001a\u00020\u00162\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bJ\u0010KJ\u001d\u0010L\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\u00020\u00162\u0006\u0010N\u001a\u00020\"¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\u00020\u00162\u0006\u0010Q\u001a\u00020\u0010¢\u0006\u0004\bR\u0010@J\r\u0010S\u001a\u00020\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u00162\b\b\u0002\u0010U\u001a\u00020\u0014¢\u0006\u0004\bV\u0010WJ\u0015\u0010X\u001a\u00020\u00162\u0006\u0010Q\u001a\u00020\u0010¢\u0006\u0004\bX\u0010@J\u001d\u0010Z\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u00102\u0006\u0010Y\u001a\u00020\u0010¢\u0006\u0004\bZ\u0010[J%\u0010\\\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u00102\u0006\u0010Y\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020\u0010¢\u0006\u0004\b\\\u0010EJ\u001d\u0010^\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u00102\u0006\u0010]\u001a\u00020\u0010¢\u0006\u0004\b^\u0010[J\u001d\u0010_\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u00102\u0006\u0010]\u001a\u00020\u0010¢\u0006\u0004\b_\u0010[R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010`R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010dR$\u0010f\u001a\u0004\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020m0l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00100l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010oR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00100l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010oR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00100l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010oR,\u0010u\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020t\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u001a0s0l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010oR\u0016\u0010v\u001a\u0004\u0018\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR&\u0010x\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100s0l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010oR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00100l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010oR\u001d\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00100z8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00140l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010oR \u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140z8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010|\u001a\u0005\b\u0081\u0001\u0010~R\u001c\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160l8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010oR \u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160z8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010|\u001a\u0005\b\u0084\u0001\u0010~R\u001c\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\"0l8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010oR \u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\"0z8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010|\u001a\u0005\b\u0087\u0001\u0010~R!\u0010\u008a\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R&\u0010\u008d\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u008a\u0001\u0010\u0091\u0001\u001au\u0012p\u0012n\u0012\u0004\u0012\u00020\u0010\u0012,\u0012*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100807j\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001008`907j6\u0012\u0004\u0012\u00020\u0010\u0012,\u0012*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100807j\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001008`9`90\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008b\u0001R \u0010\u0092\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008b\u0001R&\u0010\u0093\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001a0z8\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010|\u001a\u0005\b\u0094\u0001\u0010~R3\u0010\u0096\u0001\u001a\f\u0012\u0005\u0012\u00030\u0095\u0001\u0018\u00010\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u008e\u0001\u001a\u0006\b\u0097\u0001\u0010\u0090\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R#\u0010\u009b\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009a\u00010z8\u0006¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010|\u001a\u0005\b\u009c\u0001\u0010~R!\u0010\u009d\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010z8\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010|\u001a\u0005\b\u009e\u0001\u0010~R!\u0010\u009f\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010z8\u0006¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010|\u001a\u0005\b \u0001\u0010~R#\u0010¡\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010z8\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010|\u001a\u0005\b¢\u0001\u0010~R#\u0010£\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010z8\u0006¢\u0006\u000e\n\u0005\b£\u0001\u0010|\u001a\u0005\b¤\u0001\u0010~R%\u0010¦\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¥\u00010\u001a0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010\u008b\u0001R*\u0010§\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¥\u00010\u001a0\u008c\u00018\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010\u008e\u0001\u001a\u0006\b¨\u0001\u0010\u0090\u0001R \u0010©\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010\u008b\u0001R \u0010ª\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010\u008b\u0001R \u0010«\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010\u008b\u0001R \u0010¬\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u008b\u0001R#\u0010\u00ad\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010z8\u0006¢\u0006\u000e\n\u0005\b\u00ad\u0001\u0010|\u001a\u0005\b®\u0001\u0010~R#\u0010¯\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010z8\u0006¢\u0006\u000e\n\u0005\b¯\u0001\u0010|\u001a\u0005\b°\u0001\u0010~R-\u0010±\u0001\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u0001\u0012\u0004\u0012\u00020\u00100s0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010\u008b\u0001R2\u0010²\u0001\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u0001\u0012\u0004\u0012\u00020\u00100s0\u008c\u00018\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010\u008e\u0001\u001a\u0006\b³\u0001\u0010\u0090\u0001R#\u0010´\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010z8\u0006¢\u0006\u000e\n\u0005\b´\u0001\u0010|\u001a\u0005\bµ\u0001\u0010~R-\u0010¶\u0001\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u0001\u0012\u0004\u0012\u00020\u00100s0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010\u008b\u0001R2\u0010·\u0001\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u0001\u0012\u0004\u0012\u00020\u00100s0\u008c\u00018\u0006¢\u0006\u0010\n\u0006\b·\u0001\u0010\u008e\u0001\u001a\u0006\b¸\u0001\u0010\u0090\u0001R2\u0010»\u0001\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030º\u00010\u001a\u0018\u00010¹\u00010z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b»\u0001\u0010|R)\u0010½\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030¼\u0001\u0018\u00010\u001a0z8\u0006¢\u0006\u000e\n\u0005\b½\u0001\u0010|\u001a\u0005\b¾\u0001\u0010~R!\u0010¿\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010\u008b\u0001R&\u0010À\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bÀ\u0001\u0010\u008e\u0001\u001a\u0006\bÁ\u0001\u0010\u0090\u0001R'\u0010Ã\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Â\u0001\u0018\u00010\u001a0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010\u008b\u0001R,\u0010Ä\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Â\u0001\u0018\u00010\u001a0\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bÄ\u0001\u0010\u008e\u0001\u001a\u0006\bÅ\u0001\u0010\u0090\u0001R)\u0010Ç\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Æ\u0001\u0018\u00010\u001a0z8\u0006¢\u0006\u000e\n\u0005\bÇ\u0001\u0010|\u001a\u0005\bÈ\u0001\u0010~R\u001e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\"0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010\u008b\u0001R#\u0010Ê\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010z8\u0006¢\u0006\u000e\n\u0005\bÊ\u0001\u0010|\u001a\u0005\bË\u0001\u0010~R!\u0010Í\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ì\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010\u008b\u0001R&\u0010Î\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ì\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bÎ\u0001\u0010\u008e\u0001\u001a\u0006\bÏ\u0001\u0010\u0090\u0001R!\u0010Ñ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ð\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010\u008b\u0001R&\u0010Ò\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ð\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bÒ\u0001\u0010\u008e\u0001\u001a\u0006\bÓ\u0001\u0010\u0090\u0001R-\u0010Ô\u0001\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0004\u0012\u00020\u0010\u0018\u00010s0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010\u008b\u0001R0\u0010V\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0004\u0012\u00020\u0010\u0018\u00010s0\u008c\u00018\u0006¢\u0006\u000f\n\u0005\bV\u0010\u008e\u0001\u001a\u0006\bÕ\u0001\u0010\u0090\u0001R\u001f\u0010×\u0001\u001a\n\u0012\u0005\u0012\u00030Ö\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010\u008b\u0001R$\u0010Ø\u0001\u001a\n\u0012\u0005\u0012\u00030Ö\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bØ\u0001\u0010\u008e\u0001\u001a\u0006\bÙ\u0001\u0010\u0090\u0001R!\u0010Ú\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010\u008b\u0001R&\u0010Û\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bÛ\u0001\u0010\u008e\u0001\u001a\u0006\bÜ\u0001\u0010\u0090\u0001R\u001e\u0010Ý\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010\u008b\u0001R#\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bÞ\u0001\u0010\u008e\u0001\u001a\u0006\bÞ\u0001\u0010\u0090\u0001R\u001e\u0010ß\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010\u008b\u0001R#\u0010à\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bà\u0001\u0010\u008e\u0001\u001a\u0006\bà\u0001\u0010\u0090\u0001R\u001f\u0010â\u0001\u001a\n\u0012\u0005\u0012\u00030á\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010\u008b\u0001R$\u0010ã\u0001\u001a\n\u0012\u0005\u0012\u00030á\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bã\u0001\u0010\u008e\u0001\u001a\u0006\bä\u0001\u0010\u0090\u0001R!\u0010æ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010å\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010\u008b\u0001R&\u0010ç\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010å\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bç\u0001\u0010\u008e\u0001\u001a\u0006\bè\u0001\u0010\u0090\u0001R!\u0010ê\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010é\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010\u008b\u0001R&\u0010ë\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010é\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\bë\u0001\u0010\u008e\u0001\u001a\u0006\bì\u0001\u0010\u0090\u0001R!\u0010î\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010í\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010\u008b\u0001R \u0010ï\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010\u008b\u0001R \u0010ð\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010\u008b\u0001R$\u0010ñ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001a0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010\u008b\u0001R$\u0010ò\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010\u008b\u0001R%\u0010ô\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ó\u00010\u001a0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010\u008b\u0001R%\u0010õ\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030í\u00010\u001a0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010\u008b\u0001R\u0019\u0010÷\u0001\u001a\b\u0012\u0004\u0012\u00020m0z8F¢\u0006\u0007\u001a\u0005\bö\u0001\u0010~R\u0019\u0010ù\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100z8F¢\u0006\u0007\u001a\u0005\bø\u0001\u0010~R\u0019\u0010û\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100z8F¢\u0006\u0007\u001a\u0005\bú\u0001\u0010~R\u0019\u0010ý\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100z8F¢\u0006\u0007\u001a\u0005\bü\u0001\u0010~R+\u0010ÿ\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020t\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u001a0s0z8F¢\u0006\u0007\u001a\u0005\bþ\u0001\u0010~R%\u0010\u0081\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100s0z8F¢\u0006\u0007\u001a\u0005\b\u0080\u0002\u0010~¨\u0006\u0083\u0002"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "commerceResourceManager", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "Lqm/n;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lqm/n;)V", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "product", C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, "Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;", "uiConfig", C4Constants.LogDomain.DEFAULT, "isUpdateItem", C4Constants.LogDomain.DEFAULT, "trackPageEvent", "(Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;Z)V", "trackDPAPageEvent", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/ProductTimeslotGroup;", "timeslotGroupList", "errorMessage", "trackTimeboundDPAPageEvent", "(Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;ZLjava/util/List;Ljava/lang/String;)V", "listingsId", "productId", C4Constants.LogDomain.DEFAULT, "eventId", "Ljava/util/Date;", "showtime", "showtimeTo", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "referenceId", "handleInsert", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)V", "insertBasketItem", C4Constants.LogDomain.DEFAULT, "basketItemLastInsertId", "insertOption", "(JLcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;)V", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "poiInfoList", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemDisplayModel;", "getShowInformationSummaryToDisplayList", "(Ljava/util/List;)Ljava/util/List;", "isValidLink", "(Ljava/lang/String;)Z", "Ljava/util/LinkedHashMap;", C4Constants.LogDomain.DEFAULT, "Lkotlin/collections/LinkedHashMap;", "selectionMap", C4Constants.LogDomain.DEFAULT, "optionPriceAdjustmentSumNewMap", "(Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;Ljava/util/LinkedHashMap;)D", "pickerId", "updatePickerCustomLabel", "(Ljava/lang/String;)V", "validatePickerRequiredItems", "()Z", "basketIds", "refresh", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductDetail;", "productDetail", "updateTimeBoundDpaSection", "(Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductDetail;)V", "isValidTimeBoundDPAList", "(Ljava/util/List;)Z", "updateBasketSection", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;)V", "quantity", "onQuantityUpdate", "(I)V", MethodChannelParams.ID, "onClickPoiInfoItem", "onViewLocationClick", "()V", "isBuyNow", "addToBasket", "(Z)V", "onTextIconButtonClick", "dialogId", "onClickOptionDialogConfirmCompose", "(Ljava/lang/String;Ljava/lang/String;)V", "onClickOptionDialogOptionCompose", "optionId", "onClickOptionCompose", "onClickOptionButtonCompose", "Landroid/content/Context;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "Lqm/n;", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "productViewModel", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "getProductViewModel", "()Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "setProductViewModel", "(Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;)V", "Lkn0/g;", "Lau/x;", "_routeToPoiEntityPageEvent", "Lkn0/g;", "_routeToViewLocationEvent", "_routeToNewActivityByUrlEvent", "_routeToExternalLinkUrlEvent", "Lkotlin/Pair;", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryContainerDisplayModel;", "_routeToShowtimePageEvent", "decimalPlace", "Ljava/lang/Integer;", "_routeToTextInstructionPageEvent", "_routeToCheckOut", "Lln0/i;", "routeToCheckOut", "Lln0/i;", "getRouteToCheckOut", "()Lln0/i;", "_routeBack", "routeBack", "getRouteBack", "_showFullBasketDialog", "showFullBasketDialog", "getShowFullBasketDialog", "_showFullProductDialog", "showFullProductDialog", "getShowFullProductDialog", "Lln0/d0;", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogDisplayModel;", "_optionDialogState", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "optionDialogState", "Lkotlinx/coroutines/flow/StateFlow;", "getOptionDialogState", "()Lkotlinx/coroutines/flow/StateFlow;", "_optionSelectionIdMap", "_product", "imageUrlList", "getImageUrlList", C4Constants.LogDomain.DEFAULT, "headerTitle", "getHeaderTitle", "setHeaderTitle", "(Lkotlinx/coroutines/flow/StateFlow;)V", "Lcom/disney/hkdluilib/view/noticebar/NoticeBarDisplayModel;", "noticeBar", "getNoticeBar", "headerSubtitle", "getHeaderSubtitle", "headerSubtitleLabel", "getHeaderSubtitleLabel", "viewLocationLabel", "getViewLocationLabel", "content", "getContent", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;", "_optionPickerComposeList", "optionPickerComposeList", "getOptionPickerComposeList", "_howToUseUrl", "_cancelPolicyUrl", "_tncUrl", "_externalLinkUrl", "importantNoteTitle", "getImportantNoteTitle", "importantNoteContent", "getImportantNoteContent", "_poiInformationTitle", "poiInformationTitle", "getPoiInformationTitle", "poiInformationContent", "getPoiInformationContent", "_poiInformationRemarks", "poiInformationRemarks", "getPoiInformationRemarks", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/PoiInformationEntity;", "_poiInformationEntityList", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationContainerDisplayModel;", "poiInformationContainerDisplayModelList", "getPoiInformationContainerDisplayModelList", "_additionalInformationTitle", "additionalInformationTitle", "getAdditionalInformationTitle", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/AdditionalInformationDisplayModel;", "_additionalInformationContentList", "additionalInformationContentList", "getAdditionalInformationContentList", "Lcom/disney/hkdluilib/view/textbutton/TextIconButtonDisplayModel;", "textIconButtonList", "getTextIconButtonList", "_quantity", "itemPrice", "getItemPrice", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/TimeBoundDpaDisplayModel;", "_timeBoundDpaDisplayModel", "timeBoundDpaDisplayModel", "getTimeBoundDpaDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenDisplayModel;", "_allergenDisplayModel", "allergenDisplayModel", "getAllergenDisplayModel", "_addToBasket", "getAddToBasket", "Lcom/disney/wdpro/support/views/HyperionButton$b;", "_addToBasketStyleType", "addToBasketStyleType", "getAddToBasketStyleType", "_buyNow", "buyNow", "getBuyNow", "_isBuyNowEnable", "isBuyNowEnable", "_isAddToBasketEnable", "isAddToBasketEnable", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "_loadingState", "loadingState", "getLoadingState", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "_emptyViewState", "emptyViewState", "getEmptyViewState", "Lcom/disney/hkdluilib/view/selectquantity/SelectQuantityDisplayModel;", "_quantityDisplayModel", "quantityDisplayModel", "getQuantityDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", "_existingOptionSelection", "_listingsId", "_productId", "_basketIds", "_timeslotGroupList", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketItem;", "_basketItemsIgnoredOption", "_existingBasketItems", "getRouteToPoiEntityPageEvent", "routeToPoiEntityPageEvent", "getRouteToViewLocationEvent", "routeToViewLocationEvent", "getRouteToNewActivityEvent", "routeToNewActivityEvent", "getRouteToExternalLinkEvent", "routeToExternalLinkEvent", "getRouteToShowtimePageEvent", "routeToShowtimePageEvent", "getRouteToTextInstructionPageEvent", "routeToTextInstructionPageEvent", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 8 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 9 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 10 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,1834:1\n49#2:1835\n51#2:1839\n49#2:1840\n51#2:1844\n49#2:1845\n51#2:1849\n49#2:1850\n51#2:1854\n49#2:1855\n51#2:1859\n49#2:1860\n51#2:1864\n49#2:1865\n51#2:1869\n49#2:1870\n51#2:1874\n49#2:1875\n51#2:1879\n49#2:1880\n51#2:1884\n49#2:1885\n51#2:1889\n49#2:1890\n51#2:1894\n46#3:1836\n51#3:1838\n46#3:1841\n51#3:1843\n46#3:1846\n51#3:1848\n46#3:1851\n51#3:1853\n46#3:1856\n51#3:1858\n46#3:1861\n51#3:1863\n46#3:1866\n51#3:1868\n46#3:1871\n51#3:1873\n46#3:1876\n51#3:1878\n46#3:1881\n51#3:1883\n46#3:1886\n51#3:1888\n46#3:1891\n51#3:1893\n105#4:1837\n105#4:1842\n105#4:1847\n105#4:1852\n105#4:1857\n105#4:1862\n105#4:1867\n105#4:1872\n105#4:1877\n105#4:1882\n105#4:1887\n105#4:1892\n1#5:1895\n1#5:1919\n1#5:1970\n1#5:1973\n1#5:2028\n1#5:2059\n1563#6:1896\n1634#6,3:1897\n774#6:1900\n865#6,2:1901\n295#6:1904\n295#6,2:1905\n296#6:1907\n1617#6,9:1909\n1869#6:1918\n1870#6:1920\n1626#6:1921\n774#6:1922\n865#6,2:1923\n1563#6:1925\n1634#6,3:1926\n295#6,2:1929\n1869#6,2:1931\n1563#6:1935\n1634#6,3:1936\n1761#6,3:1939\n295#6,2:1962\n774#6:1964\n865#6:1965\n1761#6,3:1966\n866#6:1969\n774#6:1976\n865#6,2:1977\n1563#6:1979\n1634#6,3:1980\n774#6:1983\n865#6,2:1984\n295#6,2:1988\n295#6,2:1990\n1563#6:1992\n1634#6,2:1993\n295#6,2:1995\n1636#6:1997\n774#6:1998\n865#6,2:1999\n295#6,2:2003\n295#6,2:2005\n1563#6:2007\n1634#6,2:2008\n1563#6:2010\n1634#6,2:2011\n1636#6:2016\n1636#6:2017\n1617#6,9:2018\n1869#6:2027\n1870#6:2029\n1626#6:2030\n295#6,2:2031\n295#6,2:2043\n1563#6:2045\n1634#6,3:2046\n774#6:2049\n865#6:2050\n1761#6,3:2051\n866#6:2054\n1563#6:2055\n1634#6,3:2056\n1563#6:2062\n1634#6,3:2063\n1563#6:2073\n1634#6,2:2074\n1636#6:2081\n1761#6,3:2082\n216#7:1903\n216#7:1908\n217#7:1933\n217#7:1934\n136#7,9:1942\n216#7:1951\n136#7,9:1952\n216#7:1961\n217#7:1971\n145#7:1972\n217#7:1974\n145#7:1975\n188#7,3:2013\n136#7,9:2033\n216#7:2042\n217#7:2060\n145#7:2061\n188#7,3:2078\n183#8,2:1986\n183#8,2:2001\n183#8,2:2076\n504#9,7:2066\n32#10:2085\n69#10,2:2086\n*S KotlinDebug\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n160#1:1835\n160#1:1839\n185#1:1840\n185#1:1844\n206#1:1845\n206#1:1849\n212#1:1850\n212#1:1854\n214#1:1855\n214#1:1859\n222#1:1860\n222#1:1864\n237#1:1865\n237#1:1869\n243#1:1870\n243#1:1874\n256#1:1875\n256#1:1879\n272#1:1880\n272#1:1884\n281#1:1885\n281#1:1889\n358#1:1890\n358#1:1894\n160#1:1836\n160#1:1838\n185#1:1841\n185#1:1843\n206#1:1846\n206#1:1848\n212#1:1851\n212#1:1853\n214#1:1856\n214#1:1858\n222#1:1861\n222#1:1863\n237#1:1866\n237#1:1868\n243#1:1871\n243#1:1873\n256#1:1876\n256#1:1878\n272#1:1881\n272#1:1883\n281#1:1886\n281#1:1888\n358#1:1891\n358#1:1893\n160#1:1837\n185#1:1842\n206#1:1847\n212#1:1852\n214#1:1857\n222#1:1862\n237#1:1867\n243#1:1872\n256#1:1877\n272#1:1882\n281#1:1887\n358#1:1892\n1383#1:1919\n1526#1:1970\n1525#1:1973\n1746#1:2028\n1751#1:2059\n1031#1:1896\n1031#1:1897,3\n1033#1:1900\n1033#1:1901,2\n1350#1:1904\n1351#1:1905,2\n1350#1:1907\n1383#1:1909,9\n1383#1:1918\n1383#1:1920\n1383#1:1921\n1384#1:1922\n1384#1:1923,2\n1386#1:1925\n1386#1:1926,3\n1388#1:1929,2\n1403#1:1931,2\n1429#1:1935\n1429#1:1936,3\n1504#1:1939,3\n1528#1:1962,2\n1534#1:1964\n1534#1:1965\n1535#1:1966,3\n1534#1:1969\n1552#1:1976\n1552#1:1977,2\n1553#1:1979\n1553#1:1980,3\n1575#1:1983\n1575#1:1984,2\n1586#1:1988,2\n1596#1:1990,2\n1623#1:1992\n1623#1:1993,2\n1625#1:1995,2\n1623#1:1997\n1639#1:1998\n1639#1:1999,2\n1662#1:2003,2\n1663#1:2005,2\n1698#1:2007\n1698#1:2008,2\n1704#1:2010\n1704#1:2011,2\n1704#1:2016\n1698#1:2017\n1746#1:2018,9\n1746#1:2027\n1746#1:2029\n1746#1:2030\n1748#1:2031,2\n1752#1:2043,2\n1755#1:2045\n1755#1:2046,3\n1757#1:2049\n1757#1:2050\n1758#1:2051,3\n1757#1:2054\n1760#1:2055\n1760#1:2056,3\n1777#1:2062\n1777#1:2063,3\n1804#1:2073\n1804#1:2074,2\n1804#1:2081\n1831#1:2082,3\n1348#1:1903\n1369#1:1908\n1369#1:1933\n1348#1:1934\n1525#1:1942,9\n1525#1:1951\n1526#1:1952,9\n1526#1:1961\n1526#1:1971\n1526#1:1972\n1525#1:1974\n1525#1:1975\n1705#1:2013,3\n1751#1:2033,9\n1751#1:2042\n1751#1:2060\n1751#1:2061\n1816#1:2078,3\n1582#1:1986,2\n1646#1:2001,2\n1806#1:2076,2\n1798#1:2066,7\n80#1:2085\n81#1:2086,2\n*E\n"})
public final class ProductDetailViewModel extends r1 {
    private static final u1.c Factory;
    public static final String REQUEST_KEY_PRODUCT_DETAIL_POP_UP = "REQUEST_KEY_PRODUCT_DETAIL_POP_UP";
    private final ln0.d0<Pair<CharSequence, String>> _addToBasket;
    private final ln0.d0<HyperionButton.b> _addToBasketStyleType;
    private final ln0.d0<List<AdditionalInformationDisplayModel>> _additionalInformationContentList;
    private final ln0.d0<CharSequence> _additionalInformationTitle;
    private final ln0.d0<AllergenDisplayModel> _allergenDisplayModel;
    private final ln0.d0<List<Integer>> _basketIds;
    private final ln0.d0<List<BasketItem>> _basketItemsIgnoredOption;
    private final ln0.d0<CharSequence> _buyNow;
    private final ln0.d0<String> _cancelPolicyUrl;
    private final ln0.d0<EmptyStatus> _emptyViewState;
    private final ln0.d0<List<BasketItemWithItemOptionGroupEntity>> _existingBasketItems;
    private final ln0.d0<BasketItemWithItemOptionGroupEntity> _existingOptionSelection;
    private final ln0.d0<String> _externalLinkUrl;
    private final ln0.d0<String> _howToUseUrl;
    private final ln0.d0<Boolean> _isAddToBasketEnable;
    private final ln0.d0<Boolean> _isBuyNowEnable;
    private final ln0.d0<String> _listingsId;
    private final ln0.d0<LoadingState> _loadingState;
    private final ln0.d0<OptionDialogDisplayModel> _optionDialogState;
    private final ln0.d0<List<OptionPickerComposeDisplayModel>> _optionPickerComposeList;
    private final ln0.d0<LinkedHashMap<String, LinkedHashMap<String, List<String>>>> _optionSelectionIdMap;
    private final ln0.i<Map<String, List<PoiInformationEntity>>> _poiInformationEntityList;
    private final ln0.d0<Pair<CharSequence, String>> _poiInformationRemarks;
    private final ln0.d0<Pair<CharSequence, String>> _poiInformationTitle;
    private final ln0.d0<HKDLProductCatalog> _product;
    private final ln0.d0<String> _productId;
    private final ln0.d0<Integer> _quantity;
    private final ln0.d0<SelectQuantityDisplayModel> _quantityDisplayModel;
    private final kn0.g<Boolean> _routeBack;
    private final kn0.g<String> _routeToCheckOut;
    private final kn0.g<String> _routeToExternalLinkUrlEvent;
    private final kn0.g<String> _routeToNewActivityByUrlEvent;
    private final kn0.g<au.x> _routeToPoiEntityPageEvent;
    private final kn0.g<Pair<ProductInformationSummaryContainerDisplayModel, List<ProductInformationSummaryItemDisplayModel>>> _routeToShowtimePageEvent;
    private final kn0.g<Pair<String, String>> _routeToTextInstructionPageEvent;
    private final kn0.g<String> _routeToViewLocationEvent;
    private final kn0.g<Unit> _showFullBasketDialog;
    private final kn0.g<Integer> _showFullProductDialog;
    private final ln0.d0<TimeBoundDpaDisplayModel> _timeBoundDpaDisplayModel;
    private final ln0.d0<List<ProductTimeslotGroup>> _timeslotGroupList;
    private final ln0.d0<String> _tncUrl;
    private final StateFlow<Pair<CharSequence, String>> addToBasket;
    private final StateFlow<HyperionButton.b> addToBasketStyleType;
    private final StateFlow<List<AdditionalInformationDisplayModel>> additionalInformationContentList;
    private final StateFlow<CharSequence> additionalInformationTitle;
    private final StateFlow<AllergenDisplayModel> allergenDisplayModel;
    private final AnalyticsTracker analyticsTracker;
    private final Context applicationContext;
    private final StateFlow<CharSequence> buyNow;
    private final HKDLCommerceResourceManager commerceResourceManager;
    private final HKDLCommonResourceManager commonResourceManager;
    private final ln0.i<CharSequence> content;
    private final qm.n crashHelper;
    private final Integer decimalPlace;
    private final StateFlow<EmptyStatus> emptyViewState;
    private final ln0.i<CharSequence> headerSubtitle;
    private final ln0.i<CharSequence> headerSubtitleLabel;
    private StateFlow<? extends CharSequence> headerTitle;
    private final ln0.i<List<String>> imageUrlList;
    private final ln0.i<CharSequence> importantNoteContent;
    private final ln0.i<CharSequence> importantNoteTitle;
    private final StateFlow<Boolean> isAddToBasketEnable;
    private final StateFlow<Boolean> isBuyNowEnable;
    private final ln0.i<CharSequence> itemPrice;
    private final StateFlow<LoadingState> loadingState;
    private final ln0.i<NoticeBarDisplayModel> noticeBar;
    private final StateFlow<OptionDialogDisplayModel> optionDialogState;
    private final StateFlow<List<OptionPickerComposeDisplayModel>> optionPickerComposeList;
    private final ln0.i<List<PoiInformationContainerDisplayModel>> poiInformationContainerDisplayModelList;
    private final ln0.i<CharSequence> poiInformationContent;
    private final StateFlow<Pair<CharSequence, String>> poiInformationRemarks;
    private final StateFlow<Pair<CharSequence, String>> poiInformationTitle;
    private ProductViewModel productViewModel;
    private final StateFlow<SelectQuantityDisplayModel> quantityDisplayModel;
    private final ln0.i<Boolean> routeBack;
    private final ln0.i<String> routeToCheckOut;
    private final ln0.i<Unit> showFullBasketDialog;
    private final ln0.i<Integer> showFullProductDialog;
    private final ln0.i<List<TextIconButtonDisplayModel>> textIconButtonList;
    private final StateFlow<TimeBoundDpaDisplayModel> timeBoundDpaDisplayModel;
    private final ln0.i<CharSequence> viewLocationLabel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1", f = "ProductDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$1", f = "ProductDetailViewModel.kt", i = {}, l = {494}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nProductDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,1834:1\n49#2:1835\n51#2:1839\n46#3:1836\n51#3:1838\n105#4:1837\n*S KotlinDebug\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$1$1\n*L\n494#1:1835\n494#1:1839\n494#1:1836\n494#1:1838\n494#1:1837\n*E\n"})
        static final class C00741 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            Object L$0;
            int label;
            final /* synthetic */ ProductDetailViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00741(ProductDetailViewModel productDetailViewModel, Continuation<? super C00741> continuation) {
                super(2, continuation);
                this.this$0 = productDetailViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00741(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                ProductDetailViewModel productDetailViewModel;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProductDetailViewModel productDetailViewModel2 = this.this$0;
                    final ln0.d0 d0Var = productDetailViewModel2._product;
                    ln0.i<String> iVar = new ln0.i<String>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$1$invokeSuspend$$inlined$map$1

                        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$1$1\n*L\n1#1,49:1\n50#2:50\n494#3:51\n*E\n"})
                        public static final class AnonymousClass2<T> implements ln0.j {
                            final /* synthetic */ ln0.j $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$1$invokeSuspend$$inlined$map$1$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                int I$0;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(ln0.j jVar) {
                                this.$this_unsafeFlow = jVar;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                String productName;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.label;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i2 = anonymousClass1.label;
                                if (i2 == 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    ln0.j jVar = this.$this_unsafeFlow;
                                    HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                                    if (hKDLProductCatalog == null || (productName = hKDLProductCatalog.getProductName()) == null) {
                                        productName = C4Constants.LogDomain.DEFAULT;
                                    }
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (jVar.emit(productName, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        public Object collect(ln0.j jVar, Continuation continuation) {
                            Object objCollect = d0Var.collect(new AnonymousClass2(jVar), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    };
                    p0 p0VarA = s1.a(this.this$0);
                    this.L$0 = productDetailViewModel2;
                    this.label = 1;
                    Object objB0 = ln0.k.b0(iVar, p0VarA, this);
                    if (objB0 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objB0;
                    productDetailViewModel = productDetailViewModel2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    productDetailViewModel = (ProductDetailViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                productDetailViewModel.setHeaderTitle((StateFlow) obj);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$2", f = "ProductDetailViewModel.kt", i = {}, l = {498}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProductDetailViewModel this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$2$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$2$1", f = "ProductDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00751 extends SuspendLambda implements Function2<CharSequence, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ ProductDetailViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00751(ProductDetailViewModel productDetailViewModel, Continuation<? super C00751> continuation) {
                    super(2, continuation);
                    this.this$0 = productDetailViewModel;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00751 c00751 = new C00751(this.this$0, continuation);
                    c00751.L$0 = obj;
                    return c00751;
                }

                public final Object invoke(CharSequence charSequence, Continuation<? super Unit> continuation) {
                    return create(charSequence, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    CharSequence charSequence = (CharSequence) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (charSequence != null) {
                        this.this$0._addToBasketStyleType.setValue(HyperionButton.b.SECONDARY);
                    } else {
                        this.this$0._addToBasketStyleType.setValue(HyperionButton.b.PRIMARY);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(ProductDetailViewModel productDetailViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = productDetailViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.d0 d0Var = this.this$0._buyNow;
                    C00751 c00751 = new C00751(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(d0Var, c00751, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$3", f = "ProductDetailViewModel.kt", i = {}, l = {510}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProductDetailViewModel this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$3$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "product", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$1$3$1", f = "ProductDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nProductDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$1$3$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,1834:1\n1617#2,9:1835\n1869#2:1844\n1870#2:1846\n1626#2:1847\n774#2:1848\n865#2,2:1849\n1617#2,9:1851\n1869#2:1860\n295#2,2:1861\n295#2,2:1863\n295#2,2:1865\n295#2,2:1867\n295#2,2:1869\n1870#2:1872\n1626#2:1873\n1573#2:1874\n1604#2,3:1875\n1563#2:1878\n1634#2,3:1879\n295#2,2:1882\n295#2,2:1884\n1869#2,2:1886\n1869#2,2:1888\n295#2,2:1890\n295#2,2:1892\n1563#2:1894\n1634#2,3:1895\n295#2,2:1898\n774#2:1900\n865#2:1901\n295#2,2:1902\n866#2:1904\n1761#2,3:1906\n1869#2,2:1910\n1193#2,2:1912\n1267#2,4:1914\n1607#2:1918\n1869#2,2:1919\n1#3:1845\n1#3:1871\n183#4:1905\n184#4:1909\n*S KotlinDebug\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$1$3$1\n*L\n555#1:1835,9\n555#1:1844\n555#1:1846\n555#1:1847\n562#1:1848\n562#1:1849,2\n563#1:1851,9\n563#1:1860\n567#1:1861,2\n578#1:1863,2\n583#1:1865,2\n589#1:1867,2\n594#1:1869,2\n563#1:1872\n563#1:1873\n643#1:1874\n643#1:1875,3\n647#1:1878\n647#1:1879,3\n651#1:1882,2\n653#1:1884,2\n670#1:1886,2\n676#1:1888,2\n694#1:1890,2\n699#1:1892,2\n701#1:1894\n701#1:1895,3\n705#1:1898,2\n713#1:1900\n713#1:1901\n714#1:1902,2\n713#1:1904\n723#1:1906,3\n732#1:1910,2\n744#1:1912,2\n744#1:1914,4\n643#1:1918\n763#1:1919,2\n555#1:1845\n563#1:1871\n722#1:1905\n722#1:1909\n*E\n"})
            static final class C00761 extends SuspendLambda implements Function2<HKDLProductCatalog, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ ProductDetailViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00761(ProductDetailViewModel productDetailViewModel, Continuation<? super C00761> continuation) {
                    super(2, continuation);
                    this.this$0 = productDetailViewModel;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00761 c00761 = new C00761(this.this$0, continuation);
                    c00761.L$0 = obj;
                    return c00761;
                }

                public final Object invoke(HKDLProductCatalog hKDLProductCatalog, Continuation<? super Unit> continuation) {
                    return create(hKDLProductCatalog, continuation).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:126:0x0288  */
                /* JADX WARN: Code duplicated, block: B:250:0x0540  */
                /* JADX WARN: Code duplicated, block: B:94:0x021e  */
                public final Object invokeSuspend(Object obj) {
                    List<OptionPickerComposeDisplayModel> normalProductOptionItemDisplayModelList;
                    StateFlow<AvailabilityData> availability;
                    List<ItemOptionGroupEntityWithItemOptionEntity> itemOptionGroups;
                    Object next;
                    ItemOptionGroup itemOptionGroup;
                    ItemOptionEntity itemOptionEntity;
                    Object next2;
                    ItemOptionList itemOptionList;
                    Iterator it;
                    ArrayList arrayList;
                    Object next3;
                    int i;
                    List<ItemOptionGroup> itemOptionGroups2;
                    ItemOptionGroup itemOptionGroup2;
                    List<ItemOptionList> itemOptions;
                    Iterator it2;
                    Object next4;
                    List<ItemOptionGroup> itemOptionGroups3;
                    Object next5;
                    List<ItemOptionEntity> itemOptions2;
                    Object next6;
                    List<ItemOptionGroup> itemOptionGroups4;
                    Object next7;
                    BasketItemEntity basketItem;
                    BasketItemEntity basketItem2;
                    String poi;
                    Pair pair;
                    Object next8;
                    String str;
                    AvailabilityItemOptionGroup availabilityItemOptionGroup;
                    boolean z;
                    AvailabilityItemOptionGroup availabilityItemOptionGroup2;
                    boolean z2;
                    List<AvailabilityItemOption> itemOptions3;
                    Object next9;
                    AvailabilityStatus currentDate;
                    List<AvailabilityItemOptionGroup> itemOptionGroups5;
                    Object next10;
                    List<AvailabilityItemOption> itemOptions4;
                    Object next11;
                    AvailabilityStatus currentDate2;
                    List<AvailabilityItemOptionGroup> itemOptionGroups6;
                    Object next12;
                    StateFlow<AvailabilityData> availability2;
                    List<ItemOptionGroup> itemOptionGroups7;
                    ItemOptionGroup itemOptionGroup3;
                    ItemOptionGroupDetail itemOptionGroupDetail;
                    HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    String allergenHighlight = this.this$0.commerceResourceManager.getProductDetailUseCase().getAllergenHighlight(hKDLProductCatalog);
                    if (allergenHighlight != null && !StringsKt.isBlank(allergenHighlight)) {
                        this.this$0._allergenDisplayModel.setValue(new AllergenDisplayModel(ViewKt.localize(this.this$0.applicationContext, "page.title.allergens.text"), allergenHighlight, new AllergenAccessibility(AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ALLERGEN.getValue(), AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ALLERGEN_LBL_TITLE.getValue(), AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ALLERGEN_DESCRIPTION.getValue())));
                    }
                    BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity = (BasketItemWithItemOptionGroupEntity) this.this$0._existingOptionSelection.getValue();
                    ln0.d0 d0Var = this.this$0._optionPickerComposeList;
                    if (HKDLProductCatalogKt.isDPAShowAndContainsTimeslot(hKDLProductCatalog.getProductDetail())) {
                        normalProductOptionItemDisplayModelList = this.this$0.commerceResourceManager.getProductDetailUseCase().getTimeslotListDisplayModelList(hKDLProductCatalog, (List) this.this$0._timeslotGroupList.getValue(), (BasketItemWithItemOptionGroupEntity) this.this$0._existingOptionSelection.getValue(), this.this$0.applicationContext);
                    } else {
                        ProductDetailUseCase productDetailUseCase = this.this$0.commerceResourceManager.getProductDetailUseCase();
                        ProductViewModel productViewModel = this.this$0.getProductViewModel();
                        normalProductOptionItemDisplayModelList = productDetailUseCase.getNormalProductOptionItemDisplayModelList((productViewModel == null || (availability = productViewModel.getAvailability()) == null) ? null : (AvailabilityData) availability.getValue(), hKDLProductCatalog, this.this$0.applicationContext, basketItemWithItemOptionGroupEntity, this.this$0.commonResourceManager.getFeatureConfig().getDecimalPlace());
                    }
                    d0Var.setValue(normalProductOptionItemDisplayModelList);
                    List<Item> items = hKDLProductCatalog.getItems();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it3 = items.iterator();
                    while (it3.hasNext()) {
                        List<ItemOptionGroup> itemOptionGroups8 = ((Item) it3.next()).getItemOptionGroups();
                        if (itemOptionGroups8 != null) {
                            arrayList2.add(itemOptionGroups8);
                        }
                    }
                    List listFlatten = CollectionsKt.flatten(arrayList2);
                    boolean zIsDPAShowAndContainsTimeslot = HKDLProductCatalogKt.isDPAShowAndContainsTimeslot(hKDLProductCatalog.getProductDetail());
                    String str2 = C4Constants.LogDomain.DEFAULT;
                    if (!zIsDPAShowAndContainsTimeslot) {
                        ArrayList<ItemOptionGroup> arrayList3 = new ArrayList();
                        for (Object obj2 : listFlatten) {
                            if (ya.m.b(((ItemOptionGroup) obj2).getItemOptionGroupDetail().getDefault())) {
                                arrayList3.add(obj2);
                            }
                        }
                        ProductDetailViewModel productDetailViewModel = this.this$0;
                        ArrayList arrayList4 = new ArrayList();
                        for (ItemOptionGroup itemOptionGroup4 : arrayList3) {
                            String str3 = itemOptionGroup4.getItemOptionGroupDetail().getDefault();
                            if (str3 != null) {
                                Iterator<T> it4 = itemOptionGroup4.getItemOptions().iterator();
                                do {
                                    if (!it4.hasNext()) {
                                        next8 = null;
                                        break;
                                    }
                                    next8 = it4.next();
                                } while (!Intrinsics.areEqual(((ItemOptionList) next8).getItemOptionId(), str3));
                                ItemOptionList itemOptionList2 = (ItemOptionList) next8;
                                if (itemOptionList2 == null || (itemOptionGroups7 = itemOptionList2.getItemOptionGroups()) == null || (itemOptionGroup3 = (ItemOptionGroup) CollectionsKt.firstOrNull(itemOptionGroups7)) == null || (itemOptionGroupDetail = itemOptionGroup3.getItemOptionGroupDetail()) == null || (str = itemOptionGroupDetail.getDefault()) == null) {
                                    str = C4Constants.LogDomain.DEFAULT;
                                }
                                ProductViewModel productViewModel2 = productDetailViewModel.getProductViewModel();
                                AvailabilityData availabilityData = (productViewModel2 == null || (availability2 = productViewModel2.getAvailability()) == null) ? null : (AvailabilityData) availability2.getValue();
                                if (availabilityData == null || (itemOptionGroups6 = availabilityData.getItemOptionGroups()) == null) {
                                    availabilityItemOptionGroup = null;
                                } else {
                                    Iterator<T> it5 = itemOptionGroups6.iterator();
                                    do {
                                        if (!it5.hasNext()) {
                                            next12 = null;
                                            break;
                                        }
                                        next12 = it5.next();
                                    } while (!Intrinsics.areEqual(((AvailabilityItemOptionGroup) next12).getItemOptionGroupId(), itemOptionGroup4.getItemOptionGroupId()));
                                    availabilityItemOptionGroup = (AvailabilityItemOptionGroup) next12;
                                }
                                if (availabilityItemOptionGroup == null || (itemOptions4 = availabilityItemOptionGroup.getItemOptions()) == null) {
                                    z = false;
                                } else {
                                    Iterator<T> it6 = itemOptions4.iterator();
                                    do {
                                        if (!it6.hasNext()) {
                                            next11 = null;
                                            break;
                                        }
                                        next11 = it6.next();
                                    } while (!Intrinsics.areEqual(((AvailabilityItemOption) next11).getItemOptionId(), str3));
                                    AvailabilityItemOption availabilityItemOption = (AvailabilityItemOption) next11;
                                    if (availabilityItemOption == null || (currentDate2 = availabilityItemOption.getCurrentDate()) == null || !currentDate2.getAvailableForDisplay()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                }
                                if (availabilityData == null || (itemOptionGroups5 = availabilityData.getItemOptionGroups()) == null) {
                                    availabilityItemOptionGroup2 = null;
                                } else {
                                    Iterator<T> it7 = itemOptionGroups5.iterator();
                                    do {
                                        if (!it7.hasNext()) {
                                            next10 = null;
                                            break;
                                        }
                                        next10 = it7.next();
                                    } while (!Intrinsics.areEqual(((AvailabilityItemOptionGroup) next10).getItemOptionGroupId(), str));
                                    availabilityItemOptionGroup2 = (AvailabilityItemOptionGroup) next10;
                                }
                                if (availabilityItemOptionGroup2 != null && (itemOptions3 = availabilityItemOptionGroup2.getItemOptions()) != null) {
                                    Iterator<T> it8 = itemOptions3.iterator();
                                    do {
                                        if (!it8.hasNext()) {
                                            next9 = null;
                                            break;
                                        }
                                        next9 = it8.next();
                                    } while (!Intrinsics.areEqual(((AvailabilityItemOption) next9).getItemOptionId(), str));
                                    AvailabilityItemOption availabilityItemOption2 = (AvailabilityItemOption) next9;
                                    z2 = (availabilityItemOption2 == null || (currentDate = availabilityItemOption2.getCurrentDate()) == null || !currentDate.getAvailableForDisplay() || StringsKt.isBlank(str)) ? false : true;
                                }
                                pair = (z && z2) ? TuplesKt.to(itemOptionGroup4.getItemOptionGroupId(), MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(str3, CollectionsKt.mutableListOf(new String[]{str}))})) : (!z || z2) ? TuplesKt.to(itemOptionGroup4.getItemOptionGroupId(), new LinkedHashMap()) : TuplesKt.to(itemOptionGroup4.getItemOptionGroupId(), MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(str3, new ArrayList())}));
                            } else {
                                pair = null;
                            }
                            if (pair != null) {
                                arrayList4.add(pair);
                            }
                        }
                        ((LinkedHashMap) this.this$0._optionSelectionIdMap.getValue()).putAll(MapsKt.toMap(arrayList4));
                    }
                    if ((basketItemWithItemOptionGroupEntity != null ? basketItemWithItemOptionGroupEntity.getItemOptionGroups() : null) != null) {
                        this.this$0._optionSelectionIdMap.setValue(new LinkedHashMap());
                    }
                    if (HKDLProductCatalogKt.isDPAShowAndContainsTimeslot(hKDLProductCatalog.getProductDetail())) {
                        if (basketItemWithItemOptionGroupEntity != null && (basketItem2 = basketItemWithItemOptionGroupEntity.getBasketItem()) != null && (poi = basketItem2.getPoi()) != null) {
                            str2 = poi;
                        }
                        String strValueOf = (basketItemWithItemOptionGroupEntity == null || (basketItem = basketItemWithItemOptionGroupEntity.getBasketItem()) == null) ? null : String.valueOf(basketItem.getEventID());
                        if (strValueOf != null) {
                            this.this$0._optionSelectionIdMap.setValue(MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(str2, MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(strValueOf, new ArrayList())}))}));
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                    if (basketItemWithItemOptionGroupEntity != null && (itemOptionGroups = basketItemWithItemOptionGroupEntity.getItemOptionGroups()) != null) {
                        List<ItemOptionGroupEntityWithItemOptionEntity> list = itemOptionGroups;
                        ProductDetailViewModel productDetailViewModel2 = this.this$0;
                        int i2 = 10;
                        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator it9 = list.iterator();
                        int i3 = 0;
                        while (it9.hasNext()) {
                            Object next13 = it9.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity = (ItemOptionGroupEntityWithItemOptionEntity) next13;
                            String parentItemOptionGroupId = itemOptionGroupEntityWithItemOptionEntity.getItemOptionGroup().getParentItemOptionGroupId();
                            List<ItemOptionEntity> itemOptions5 = itemOptionGroupEntityWithItemOptionEntity.getItemOptions();
                            ArrayList<String> arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(itemOptions5, i2));
                            Iterator<T> it10 = itemOptions5.iterator();
                            while (it10.hasNext()) {
                                arrayList6.add(((ItemOptionEntity) it10.next()).getItemOptionId());
                            }
                            Iterator<T> it11 = hKDLProductCatalog.getItems().iterator();
                            do {
                                if (!it11.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it11.next();
                            } while (!Intrinsics.areEqual(((Item) next).getItemId(), itemOptionGroupEntityWithItemOptionEntity.getItemOptionGroup().getParentItemId()));
                            Item item = (Item) next;
                            if (item == null || (itemOptionGroups4 = item.getItemOptionGroups()) == null) {
                                itemOptionGroup = null;
                            } else {
                                Iterator<T> it12 = itemOptionGroups4.iterator();
                                do {
                                    if (!it12.hasNext()) {
                                        next7 = null;
                                        break;
                                    }
                                    next7 = it12.next();
                                } while (!Intrinsics.areEqual(((ItemOptionGroup) next7).getItemOptionGroupId(), parentItemOptionGroupId));
                                itemOptionGroup = (ItemOptionGroup) next7;
                            }
                            if (itemOptionGroup == null) {
                                parentItemOptionGroupId = null;
                            }
                            if (parentItemOptionGroupId != null) {
                                LinkedHashMap linkedHashMap = (LinkedHashMap) ((LinkedHashMap) productDetailViewModel2._optionSelectionIdMap.getValue()).get(parentItemOptionGroupId);
                                if (linkedHashMap != null) {
                                    Iterator it13 = arrayList6.iterator();
                                    while (it13.hasNext()) {
                                        linkedHashMap.put((String) it13.next(), new ArrayList());
                                    }
                                } else {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    Iterator it14 = arrayList6.iterator();
                                    while (it14.hasNext()) {
                                        linkedHashMap2.put((String) it14.next(), new ArrayList());
                                    }
                                    ((Map) productDetailViewModel2._optionSelectionIdMap.getValue()).put(parentItemOptionGroupId, linkedHashMap2);
                                }
                                it = it9;
                                i = i2;
                            } else {
                                ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity2 = (ItemOptionGroupEntityWithItemOptionEntity) CollectionsKt.getOrNull(basketItemWithItemOptionGroupEntity.getItemOptionGroups(), i3 - 1);
                                if (itemOptionGroupEntityWithItemOptionEntity2 == null || (itemOptions2 = itemOptionGroupEntityWithItemOptionEntity2.getItemOptions()) == null) {
                                    itemOptionEntity = null;
                                } else {
                                    Iterator<T> it15 = itemOptions2.iterator();
                                    do {
                                        if (!it15.hasNext()) {
                                            next6 = null;
                                            break;
                                        }
                                        next6 = it15.next();
                                    } while (((ItemOptionEntity) next6).getItemOptionGroupEntityId() != itemOptionGroupEntityWithItemOptionEntity.getItemOptionGroup().getItemOptionGroupEntityId() - 1);
                                    itemOptionEntity = (ItemOptionEntity) next6;
                                }
                                Iterator<T> it16 = hKDLProductCatalog.getItems().iterator();
                                do {
                                    if (!it16.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it16.next();
                                } while (!Intrinsics.areEqual(((Item) next2).getItemId(), itemOptionGroupEntityWithItemOptionEntity.getItemOptionGroup().getParentItemId()));
                                Item item2 = (Item) next2;
                                if (item2 == null || (itemOptionGroups3 = item2.getItemOptionGroups()) == null) {
                                    itemOptionList = null;
                                } else {
                                    List<ItemOptionGroup> list2 = itemOptionGroups3;
                                    ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i2));
                                    Iterator<T> it17 = list2.iterator();
                                    while (it17.hasNext()) {
                                        arrayList7.add(((ItemOptionGroup) it17.next()).getItemOptions());
                                    }
                                    List listFlatten2 = CollectionsKt.flatten(arrayList7);
                                    if (listFlatten2 != null) {
                                        Iterator it18 = listFlatten2.iterator();
                                        do {
                                            if (!it18.hasNext()) {
                                                next5 = null;
                                                break;
                                            }
                                            next5 = it18.next();
                                        } while (!Intrinsics.areEqual(((ItemOptionList) next5).getItemOptionId(), itemOptionEntity != null ? itemOptionEntity.getItemOptionId() : null));
                                        itemOptionList = (ItemOptionList) next5;
                                    } else {
                                        itemOptionList = null;
                                    }
                                }
                                if (itemOptionList == null || (itemOptionGroups2 = itemOptionList.getItemOptionGroups()) == null || (itemOptionGroup2 = (ItemOptionGroup) CollectionsKt.firstOrNull(itemOptionGroups2)) == null || (itemOptions = itemOptionGroup2.getItemOptions()) == null) {
                                    it = it9;
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    for (Object obj3 : itemOptions) {
                                        ItemOptionList itemOptionList3 = (ItemOptionList) obj3;
                                        Iterator<T> it19 = itemOptionGroupEntityWithItemOptionEntity.getItemOptions().iterator();
                                        while (true) {
                                            if (!it19.hasNext()) {
                                                it2 = it9;
                                                next4 = null;
                                                break;
                                            }
                                            next4 = it19.next();
                                            it2 = it9;
                                            if (Intrinsics.areEqual(((ItemOptionEntity) next4).getItemOptionId(), itemOptionList3.getItemOptionId())) {
                                                break;
                                            }
                                            it9 = it2;
                                        }
                                        if (next4 != null) {
                                            arrayList.add(obj3);
                                        }
                                        it9 = it2;
                                    }
                                    it = it9;
                                }
                                Iterator it20 = SequencesKt.flattenSequenceOfIterable(SequencesKt.mapNotNull(CollectionsKt.asSequence(hKDLProductCatalog.getItems()), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.i0
                                    public final Object invoke(Object obj4) {
                                        return ((Item) obj4).getItemOptionGroups();
                                    }
                                })).iterator();
                                while (true) {
                                    if (!it20.hasNext()) {
                                        next3 = null;
                                        break;
                                    }
                                    next3 = it20.next();
                                    List<ItemOptionList> itemOptions6 = ((ItemOptionGroup) next3).getItemOptions();
                                    if (!(itemOptions6 instanceof Collection) || !itemOptions6.isEmpty()) {
                                        Iterator<T> it21 = itemOptions6.iterator();
                                        while (it21.hasNext()) {
                                            if (Intrinsics.areEqual(((ItemOptionList) it21.next()).getItemOptionId(), itemOptionEntity != null ? itemOptionEntity.getItemOptionId() : null)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                ItemOptionGroup itemOptionGroup5 = (ItemOptionGroup) next3;
                                if (arrayList == null || itemOptionGroup5 == null) {
                                    i = 10;
                                } else {
                                    LinkedHashMap linkedHashMap3 = (LinkedHashMap) ((LinkedHashMap) productDetailViewModel2._optionSelectionIdMap.getValue()).get(itemOptionGroup5.getItemOptionGroupId());
                                    if (linkedHashMap3 != null) {
                                        for (String str4 : arrayList6) {
                                            List list3 = (List) linkedHashMap3.get(itemOptionList.getItemOptionId());
                                            if (list3 != null) {
                                                Boxing.boxBoolean(list3.add(str4));
                                            } else {
                                                linkedHashMap3.put(itemOptionList.getItemOptionId(), CollectionsKt.mutableListOf(new String[]{str4}));
                                                Unit unit2 = Unit.INSTANCE;
                                            }
                                        }
                                        i = 10;
                                    } else {
                                        i = 10;
                                        LinkedHashMap linkedHashMap4 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList6, 10)), 16));
                                        Iterator it22 = arrayList6.iterator();
                                        while (it22.hasNext()) {
                                            Pair pair2 = new Pair(itemOptionGroup5.getItemOptionGroupId(), MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(itemOptionGroup5.getItemOptionGroupId(), CollectionsKt.mutableListOf(new String[]{(String) it22.next()}))}));
                                            linkedHashMap4.put(pair2.getFirst(), pair2.getSecond());
                                        }
                                        ((LinkedHashMap) productDetailViewModel2._optionSelectionIdMap.getValue()).putAll(linkedHashMap4);
                                    }
                                }
                            }
                            arrayList5.add(Unit.INSTANCE);
                            i2 = i;
                            i3 = i4;
                            it9 = it;
                        }
                    }
                    Set<String> setKeySet = ((LinkedHashMap) this.this$0._optionSelectionIdMap.getValue()).keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    ProductDetailViewModel productDetailViewModel3 = this.this$0;
                    for (String str5 : setKeySet) {
                        Intrinsics.checkNotNull(str5);
                        productDetailViewModel3.updatePickerCustomLabel(str5);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(ProductDetailViewModel productDetailViewModel, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = productDetailViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i iVarA = ln0.k.A(this.this$0._product);
                    C00761 c00761 = new C00761(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(iVarA, c00761, this) == coroutine_suspended) {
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
            AnonymousClass1 anonymousClass1 = ProductDetailViewModel.this.new AnonymousClass1(continuation);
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
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00741(ProductDetailViewModel.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(ProductDetailViewModel.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass3(ProductDetailViewModel.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", C4Constants.LogDomain.DEFAULT, ProductDetailViewModel.REQUEST_KEY_PRODUCT_DETAIL_POP_UP, "Ljava/lang/String;", "TextIconType", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$Companion$TextIconType;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "ShowTime", "HowToUse", "TermsAndConditions", "CancellationPolicy", "ExternalLink", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public enum TextIconType {
            ShowTime,
            HowToUse,
            TermsAndConditions,
            CancellationPolicy,
            ExternalLink;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<TextIconType> getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return ProductDetailViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$addToBasket$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$addToBasket$1", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {1126}, m = "invokeSuspend", n = {"listingsId", "productId", "product", "listingConfig", "isUpdating"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nProductDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$addToBasket$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1834:1\n295#2,2:1835\n1563#2:1837\n1634#2,3:1838\n295#2,2:1841\n1563#2:1843\n1634#2,3:1844\n1563#2:1848\n1634#2,3:1849\n1563#2:1852\n1634#2,3:1853\n1#3:1847\n*S KotlinDebug\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$addToBasket$1\n*L\n1123#1:1835,2\n1147#1:1837\n1147#1:1838,3\n1151#1:1841,2\n1162#1:1843\n1162#1:1844,3\n1229#1:1848\n1229#1:1849,3\n1231#1:1852\n1231#1:1853,3\n*E\n"})
    static final class C02761 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isBuyNow;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02761(boolean z, Continuation<? super C02761> continuation) {
            super(2, continuation);
            this.$isBuyNow = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailViewModel.this.new C02761(this.$isBuyNow, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            String str2;
            HKDLProductCatalog hKDLProductCatalog;
            List<OnePlatformListing> listings;
            Object next;
            Object poiLocationConfig;
            int i;
            HKDLProductCatalog hKDLProductCatalog2;
            String poiCode;
            Integer numBoxInt;
            Date from;
            Date to;
            String id;
            List listEmptyList;
            StateFlow<List<HKDLProductCatalog>> rawProductList;
            SalesConfig salesConfig;
            Integer maxQtyAllowedPerOrder;
            Object next2;
            String id2;
            Set setKeySet;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!ProductDetailViewModel.this.validatePickerRequiredItems()) {
                        return Unit.INSTANCE;
                    }
                    int i3 = !((Collection) ProductDetailViewModel.this._basketIds.getValue()).isEmpty() ? 1 : 0;
                    str = (String) ProductDetailViewModel.this._listingsId.getValue();
                    if (str != null && (str2 = (String) ProductDetailViewModel.this._productId.getValue()) != null && (hKDLProductCatalog = (HKDLProductCatalog) ProductDetailViewModel.this._product.getValue()) != null) {
                        OnePlatformUiConfig uiConfig = ProductDetailViewModel.this.commerceResourceManager.getUiConfigUseCase().getUiConfig();
                        if (uiConfig != null && (listings = uiConfig.getListings()) != null) {
                            Iterator<T> it = listings.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.areEqual(((OnePlatformListing) next).getId(), str));
                            OnePlatformListing onePlatformListing = (OnePlatformListing) next;
                            if (onePlatformListing != null) {
                                PoiLocationConfigUseCase poiLocationConfigUseCase = ProductDetailViewModel.this.commerceResourceManager.getPoiLocationConfigUseCase();
                                String storeCode = onePlatformListing.getStoreCode();
                                String poiLocationConfigUrl = storeCode != null ? OnePlatformUiConfigKt.getPoiLocationConfigUrl(storeCode) : null;
                                this.L$0 = str;
                                this.L$1 = str2;
                                this.L$2 = hKDLProductCatalog;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(onePlatformListing);
                                this.I$0 = i3;
                                this.label = 1;
                                poiLocationConfig = poiLocationConfigUseCase.getPoiLocationConfig(poiLocationConfigUrl, this);
                                if (poiLocationConfig == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                i = i3;
                                hKDLProductCatalog2 = hKDLProductCatalog;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                HKDLProductCatalog hKDLProductCatalog3 = (HKDLProductCatalog) this.L$2;
                str2 = (String) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                poiLocationConfig = obj;
                hKDLProductCatalog2 = hKDLProductCatalog3;
                String str3 = str2;
                String str4 = str;
                PoiLocationConfig poiLocationConfig2 = (PoiLocationConfig) poiLocationConfig;
                if (HKDLProductCatalogKt.isDPAShowAndContainsTimeslot(hKDLProductCatalog2.getProductDetail())) {
                    Set setKeySet2 = ((LinkedHashMap) ProductDetailViewModel.this._optionSelectionIdMap.getValue()).keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                    poiCode = (String) CollectionsKt.firstOrNull(setKeySet2);
                    Collection collectionValues = ((LinkedHashMap) ProductDetailViewModel.this._optionSelectionIdMap.getValue()).values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    LinkedHashMap linkedHashMap = (LinkedHashMap) CollectionsKt.firstOrNull(collectionValues);
                    String str5 = (linkedHashMap == null || (setKeySet = linkedHashMap.keySet()) == null) ? null : (String) CollectionsKt.firstOrNull(setKeySet);
                    Iterable iterable = (Iterable) ProductDetailViewModel.this._timeslotGroupList.getValue();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((ProductTimeslotGroup) it2.next()).getTimeslotList());
                    }
                    Iterator it3 = CollectionsKt.flatten(arrayList).iterator();
                    do {
                        if (!it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                    } while (!Intrinsics.areEqual(((ProductTimeslot) next2).getId(), str5));
                    ProductTimeslot productTimeslot = (ProductTimeslot) next2;
                    numBoxInt = (productTimeslot == null || (id2 = productTimeslot.getId()) == null) ? null : Boxing.boxInt(Integer.parseInt(id2));
                    from = productTimeslot != null ? productTimeslot.getFrom() : null;
                    to = productTimeslot != null ? productTimeslot.getTo() : null;
                } else if (HKDLProductCatalogKt.isTimeBoundDPA(hKDLProductCatalog2.getProductDetail())) {
                    Iterable iterable2 = (Iterable) ProductDetailViewModel.this._timeslotGroupList.getValue();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                    Iterator it4 = iterable2.iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(((ProductTimeslotGroup) it4.next()).getTimeslotList());
                    }
                    ProductTimeslot productTimeslot2 = (ProductTimeslot) CollectionsKt.firstOrNull(CollectionsKt.flatten(arrayList2));
                    numBoxInt = (productTimeslot2 == null || (id = productTimeslot2.getId()) == null) ? null : Boxing.boxInt(Integer.parseInt(id));
                    from = productTimeslot2 != null ? productTimeslot2.getFrom() : null;
                    to = productTimeslot2 != null ? productTimeslot2.getTo() : null;
                    ProductTimeslotGroup productTimeslotGroup = (ProductTimeslotGroup) CollectionsKt.firstOrNull((List) ProductDetailViewModel.this._timeslotGroupList.getValue());
                    poiCode = productTimeslotGroup != null ? productTimeslotGroup.getPoiCode() : null;
                } else {
                    poiCode = null;
                    numBoxInt = null;
                    from = null;
                    to = null;
                }
                Iterator it5 = ((Iterable) ProductDetailViewModel.this._basketItemsIgnoredOption.getValue()).iterator();
                int size = 0;
                while (it5.hasNext()) {
                    size += ((BasketItem) it5.next()).getBasketEntityIds().size();
                }
                int iIntValue = (poiLocationConfig2 == null || (salesConfig = poiLocationConfig2.getSalesConfig()) == null || (maxQtyAllowedPerOrder = salesConfig.getMaxQtyAllowedPerOrder()) == null) ? 20 : maxQtyAllowedPerOrder.intValue();
                int iCount = ProductDetailViewModel.this.commerceResourceManager.getProductBasketUseCase().count(str4);
                ProductBasketUseCase productBasketUseCase = ProductDetailViewModel.this.commerceResourceManager.getProductBasketUseCase();
                ProductViewModel productViewModel = ProductDetailViewModel.this.getProductViewModel();
                if (productViewModel == null || (rawProductList = productViewModel.getRawProductList()) == null || (listEmptyList = (List) rawProductList.getValue()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                Iterator it6 = ProductBasketUseCase.getBasketItemsWithGrouping$default(productBasketUseCase, str4, str3, listEmptyList, null, 8, null).iterator();
                int size2 = 0;
                while (it6.hasNext()) {
                    size2 += ((BasketItem) it6.next()).getBasketEntityIds().size();
                }
                int i4 = iIntValue - iCount;
                int maxQtyAllowedPerOrder2 = hKDLProductCatalog2.getMaxQtyAllowedPerOrder() - size2;
                if (i != 0) {
                    if (maxQtyAllowedPerOrder2 < 0) {
                        ProductDetailViewModel.this._showFullProductDialog.d(Boxing.boxInt(hKDLProductCatalog2.getMaxQtyAllowedPerOrder()));
                        return Unit.INSTANCE;
                    }
                } else if (maxQtyAllowedPerOrder2 <= 0) {
                    ProductDetailViewModel.this._showFullProductDialog.d(Boxing.boxInt(hKDLProductCatalog2.getMaxQtyAllowedPerOrder()));
                    return Unit.INSTANCE;
                }
                int iIntValue2 = i != 0 ? ((Number) ProductDetailViewModel.this._quantity.getValue()).intValue() - size : ((Number) ProductDetailViewModel.this._quantity.getValue()).intValue();
                boolean z = i4 > maxQtyAllowedPerOrder2;
                if (iIntValue2 > 0) {
                    if (z) {
                        if (maxQtyAllowedPerOrder2 - iIntValue2 < 0) {
                            ProductDetailViewModel.this._showFullProductDialog.d(Boxing.boxInt(hKDLProductCatalog2.getMaxQtyAllowedPerOrder()));
                            return Unit.INSTANCE;
                        }
                    } else if (i4 - iIntValue2 < 0) {
                        kn0.g gVar = ProductDetailViewModel.this._showFullBasketDialog;
                        Unit unit = Unit.INSTANCE;
                        gVar.d(unit);
                        return unit;
                    }
                }
                ProductDetailViewModel.this._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                List list = (List) ProductDetailViewModel.this._existingBasketItems.getValue();
                List list2 = list;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it7 = list2.iterator();
                while (it7.hasNext()) {
                    arrayList3.add(((BasketItemWithItemOptionGroupEntity) it7.next()).getBasketItem().getReferenceId());
                }
                String str6 = (String) CollectionsKt.firstOrNull(arrayList3);
                List list3 = list;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator it8 = list3.iterator();
                while (it8.hasNext()) {
                    arrayList4.add(Boxing.boxInt(((BasketItemWithItemOptionGroupEntity) it8.next()).getBasketItem().getId()));
                }
                ProductDetailViewModel.this.commerceResourceManager.getProductBasketUseCase().markBasketItemAsDeleted(arrayList4);
                HKDLProductCatalog hKDLProductCatalog4 = hKDLProductCatalog2;
                ProductDetailViewModel.this.handleInsert(str4, str3, hKDLProductCatalog4, numBoxInt, from, to, poiCode, str6);
                ProductViewModel productViewModel2 = ProductDetailViewModel.this.getProductViewModel();
                if (productViewModel2 != null) {
                    productViewModel2.updatePriceCalculateResponses(str4, null);
                }
                ProductDetailViewModel.this._loadingState.setValue(LoadingState.Completed.INSTANCE);
                if (i != 0) {
                    AnalyticsActionHelper.INSTANCE.trackActionOnClickProductListUpdateItem(ProductDetailViewModel.this.analyticsTracker, hKDLProductCatalog4, str4, ProductDetailViewModel.this.commerceResourceManager.getUiConfigUseCase().getUiConfig(), ProductDetailViewModel.this.commonResourceManager.getFeatureConfig().getDecimalPlace());
                    ProductDetailViewModel.this._routeBack.d(Boxing.boxBoolean(true));
                } else if (this.$isBuyNow) {
                    AnalyticsActionHelper.INSTANCE.trackActionOnClickProductListBuyNow(ProductDetailViewModel.this.analyticsTracker, hKDLProductCatalog4, str4, ProductDetailViewModel.this.commerceResourceManager.getUiConfigUseCase().getUiConfig(), poiLocationConfig2, ProductDetailViewModel.this.commonResourceManager.getFeatureConfig().getDecimalPlace());
                    ProductDetailViewModel.this._routeToCheckOut.d(str4);
                } else {
                    AnalyticsActionHelper.INSTANCE.trackActionOnClickProductListAddToBasket(ProductDetailViewModel.this.analyticsTracker, hKDLProductCatalog4, str4, ProductDetailViewModel.this.commerceResourceManager.getUiConfigUseCase().getUiConfig(), poiLocationConfig2, ProductDetailViewModel.this.commonResourceManager.getFeatureConfig().getDecimalPlace());
                    ProductDetailViewModel.this._routeBack.d(Boxing.boxBoolean(true));
                }
            } catch (Exception e) {
                e.toString();
                ProductDetailViewModel.this._loadingState.setValue(LoadingState.Completed.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$onClickOptionButtonCompose$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$onClickOptionButtonCompose$1", f = "ProductDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02771 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $optionId;
        final /* synthetic */ String $pickerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02771(String str, String str2, Continuation<? super C02771> continuation) {
            super(2, continuation);
            this.$pickerId = str;
            this.$optionId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailViewModel.this.new C02771(this.$pickerId, this.$optionId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            StateFlow<AvailabilityData> availability;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ln0.d0 d0Var = ProductDetailViewModel.this._optionDialogState;
            ProductDetailUseCase productDetailUseCase = ProductDetailViewModel.this.commerceResourceManager.getProductDetailUseCase();
            ProductViewModel productViewModel = ProductDetailViewModel.this.getProductViewModel();
            d0Var.setValue(productDetailUseCase.getOptionDialogDisplayModel((productViewModel == null || (availability = productViewModel.getAvailability()) == null) ? null : (AvailabilityData) availability.getValue(), this.$pickerId, this.$optionId, (LinkedHashMap) ProductDetailViewModel.this._optionSelectionIdMap.getValue(), (HKDLProductCatalog) ProductDetailViewModel.this._product.getValue(), ProductDetailViewModel.this.applicationContext, ProductDetailViewModel.this.commonResourceManager.getFeatureConfig().getDecimalPlace()));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$onClickPoiInfoItem$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$onClickPoiInfoItem$1", f = "ProductDetailViewModel.kt", i = {0, 0, 0}, l = {1093}, m = "invokeSuspend", n = {"facId", "facilityUIManager", "result"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nProductDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$onClickPoiInfoItem$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1834:1\n1#2:1835\n*E\n"})
    static final class C02781 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02781(String str, Continuation<? super C02781> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailViewModel.this.new C02781(this.$id, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List<Item> items;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) ProductDetailViewModel.this._product.getValue();
                if (hKDLProductCatalog != null && (items = hKDLProductCatalog.getItems()) != null) {
                    String strFindFacilityIdByPoiCode = FacilityMapper.INSTANCE.findFacilityIdByPoiCode(items, this.$id);
                    if (strFindFacilityIdByPoiCode != null) {
                        qt.m facilityUIManager = CommerceXKt.asCommerceComponent(ProductDetailViewModel.this.applicationContext).getFacilityUIManager();
                        au.v vVar = (au.v) facilityUIManager.f(strFindFacilityIdByPoiCode).get();
                        kn0.g gVar = ProductDetailViewModel.this._routeToPoiEntityPageEvent;
                        Intrinsics.checkNotNull(vVar);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(strFindFacilityIdByPoiCode);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(facilityUIManager);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(vVar);
                        this.label = 1;
                        if (gVar.o(vVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$onQuantityUpdate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$onQuantityUpdate$1", f = "ProductDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02791 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $quantity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02791(int i, Continuation<? super C02791> continuation) {
            super(2, continuation);
            this.$quantity = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailViewModel.this.new C02791(this.$quantity, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProductDetailViewModel.this._quantity.setValue(Boxing.boxInt(this.$quantity));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$onTextIconButtonClick$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$onTextIconButtonClick$1", f = "ProductDetailViewModel.kt", i = {0, 0, 1, 2, 3, 4}, l = {1452, 1468, 1473, 1483, 1494}, m = "invokeSuspend", n = {"it", "$i$a$-let-ProductDetailViewModel$onTextIconButtonClick$1$1", "howToUseUrl", "tncContent", "cancelPolicy", "externalLink"}, s = {"L$0", "I$0", "L$0", "L$0", "L$0", "L$0"}, v = 1)
    static final class C02801 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ ProductDetailViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02801(String str, ProductDetailViewModel productDetailViewModel, Continuation<? super C02801> continuation) {
            super(2, continuation);
            this.$id = str;
            this.this$0 = productDetailViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02801(this.$id, this.this$0, continuation);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
        
            if (r1.o(r12, r11) == r0) goto L73;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00e2, code lost:
        
            if (r2.o(r3, r11) == r0) goto L73;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0124, code lost:
        
            if (r1.o(r2, r11) == r0) goto L73;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0165, code lost:
        
            if (r1.o(r2, r11) == r0) goto L73;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x019c, code lost:
        
            if (r1.o(r12, r11) == r0) goto L73;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x019e, code lost:
        
            return r0;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            HKDLProductCatalog hKDLProductCatalog;
            Item item;
            ItemDetail itemDetail;
            List<POIInfo> poiList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$id;
                switch (str.hashCode()) {
                    case -1221853563:
                        if (str.equals("ExternalLink")) {
                            String str2 = (String) this.this$0._externalLinkUrl.getValue();
                            if (str2 == null) {
                                return Unit.INSTANCE;
                            }
                            if (this.this$0.isValidLink(str2)) {
                                kn0.g gVar = this.this$0._routeToExternalLinkUrlEvent;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                this.label = 5;
                            }
                        }
                        break;
                    case -987037240:
                        if (str.equals("TermsAndConditions")) {
                            String str3 = (String) this.this$0._tncUrl.getValue();
                            if (str3 == null) {
                                return Unit.INSTANCE;
                            }
                            kn0.g gVar2 = this.this$0._routeToTextInstructionPageEvent;
                            Pair pair = new Pair(ViewKt.localize(this.this$0.applicationContext, "product.title.tnc.text"), str3);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                            this.label = 3;
                        }
                        break;
                    case -366032843:
                        if (str.equals("CancellationPolicy")) {
                            String str4 = (String) this.this$0._cancelPolicyUrl.getValue();
                            if (str4 == null) {
                                return Unit.INSTANCE;
                            }
                            kn0.g gVar3 = this.this$0._routeToTextInstructionPageEvent;
                            Pair pair2 = new Pair(ViewKt.localize(this.this$0.applicationContext, "product.title.cancel_policy.text"), str4);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                            this.label = 4;
                        }
                        break;
                    case -274186358:
                        if (str.equals("ShowTime") && (hKDLProductCatalog = (HKDLProductCatalog) this.this$0._product.getValue()) != null && (item = hKDLProductCatalog.getItem()) != null && (itemDetail = item.getItemDetail()) != null && (poiList = itemDetail.getPoiList()) != null) {
                            ProductDetailViewModel productDetailViewModel = this.this$0;
                            kn0.g gVar4 = productDetailViewModel._routeToShowtimePageEvent;
                            Pair pair3 = new Pair(new ProductInformationSummaryContainerDisplayModel(ViewKt.localize(productDetailViewModel.applicationContext, "page_intro.title.product_info.text"), ViewKt.localize(productDetailViewModel.applicationContext, "page_item_detail.title.show_time.text"), ViewKt.localize(productDetailViewModel.applicationContext, "page_item_detail.text.show_time.text"), ViewKt.localize(productDetailViewModel.applicationContext, "page_item_detail.text.show_time_remark.text")), productDetailViewModel.getShowInformationSummaryToDisplayList(poiList));
                            this.L$0 = SpillingKt.nullOutSpilledVariable(poiList);
                            this.I$0 = 0;
                            this.label = 1;
                        }
                        break;
                    case -150177092:
                        if (str.equals("HowToUse")) {
                            String str5 = (String) this.this$0._howToUseUrl.getValue();
                            if (str5 == null) {
                                return Unit.INSTANCE;
                            }
                            kn0.g gVar5 = this.this$0._routeToNewActivityByUrlEvent;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                            this.label = 2;
                        }
                        break;
                }
            } else {
                if (i == 1) {
                } else {
                    if (i != 2 && i != 3 && i != 4 && i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$onViewLocationClick$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$onViewLocationClick$1", f = "ProductDetailViewModel.kt", i = {0}, l = {1101}, m = "invokeSuspend", n = {"facId"}, s = {"L$0"}, v = 1)
    static final class C02811 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C02811(Continuation<? super C02811> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailViewModel.this.new C02811(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            POIInfo singlePOIOrNull;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) ProductDetailViewModel.this._product.getValue();
                String facilityId = (hKDLProductCatalog == null || (singlePOIOrNull = hKDLProductCatalog.getSinglePOIOrNull()) == null) ? null : singlePOIOrNull.getFacilityId();
                if (facilityId != null && !StringsKt.isBlank(facilityId)) {
                    kn0.g gVar = ProductDetailViewModel.this._routeToViewLocationEvent;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(facilityId);
                    this.label = 1;
                    if (gVar.o(facilityId, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$refresh$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$refresh$1", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0}, l = {857}, m = "invokeSuspend", n = {"productList", "product", "config", "listingConfig"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nProductDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$refresh$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1834:1\n1#2:1835\n1#2:1852\n295#3,2:1836\n1563#3:1838\n1634#3,3:1839\n1617#3,9:1842\n1869#3:1851\n1870#3:1853\n1626#3:1854\n1563#3:1855\n1634#3,3:1856\n*S KotlinDebug\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel$refresh$1\n*L\n964#1:1852\n846#1:1836,2\n923#1:1838\n923#1:1839,3\n964#1:1842,9\n964#1:1851\n964#1:1853\n964#1:1854\n965#1:1855\n965#1:1856,3\n*E\n"})
    static final class C02821 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $basketIds;
        final /* synthetic */ String $listingsId;
        final /* synthetic */ String $productId;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02821(String str, String str2, String str3, Continuation<? super C02821> continuation) {
            super(2, continuation);
            this.$listingsId = str;
            this.$productId = str2;
            this.$basketIds = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductDetailViewModel.this.new C02821(this.$listingsId, this.$productId, this.$basketIds, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:113:0x0342 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:119:0x039c  */
        /* JADX WARN: Code duplicated, block: B:127:0x03f3 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:130:0x0404 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:136:0x042f A[Catch: all -> 0x002a, LOOP:2: B:134:0x0429->B:136:0x042f, LOOP_END, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:137:0x0482  */
        /* JADX WARN: Code duplicated, block: B:159:0x0416 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:161:0x03fe A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x0184 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:71:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:74:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:79:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:80:0x01c8  */
        /* JADX WARN: Code duplicated, block: B:82:0x01cd A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:83:0x01e8 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:85:0x01ee A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:86:0x01fc A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:89:0x024e A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:90:0x0253  */
        /* JADX WARN: Code duplicated, block: B:99:0x027e A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:6:0x0022, B:63:0x0175, B:64:0x0178, B:66:0x0184, B:68:0x0198, B:70:0x019e, B:72:0x01a6, B:75:0x01ba, B:77:0x01c0, B:82:0x01cd, B:87:0x0209, B:89:0x024e, B:91:0x0254, B:93:0x026d, B:95:0x0273, B:100:0x0283, B:102:0x029a, B:105:0x02a2, B:106:0x02c1, B:108:0x02c7, B:109:0x02d9, B:111:0x0307, B:114:0x0377, B:116:0x038f, B:118:0x0395, B:120:0x039d, B:123:0x03b3, B:125:0x03da, B:127:0x03f3, B:128:0x03fe, B:130:0x0404, B:132:0x0416, B:133:0x041a, B:134:0x0429, B:136:0x042f, B:138:0x0483, B:140:0x049a, B:142:0x04a3, B:143:0x04af, B:112:0x0338, B:113:0x0342, B:99:0x027e, B:83:0x01e8, B:85:0x01ee, B:86:0x01fc, B:13:0x0038, B:15:0x0074, B:17:0x007a, B:19:0x0082, B:21:0x008a, B:23:0x0090, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b2, B:33:0x00bf, B:35:0x00c5, B:39:0x00d8, B:41:0x00eb, B:43:0x00f1, B:44:0x00f9, B:46:0x00ff, B:50:0x0112, B:53:0x0119, B:57:0x0139, B:59:0x014b, B:145:0x04be, B:25:0x0098), top: B:156:0x000a }] */
        public final Object invokeSuspend(Object obj) {
            List<ProductDiscountPrice> listEmptyList;
            Object next;
            HKDLProductCatalog hKDLProductCatalog;
            OnePlatformUiConfig uiConfig;
            Unit unit;
            List<OnePlatformListing> listings;
            Object next2;
            OnePlatformListing onePlatformListing;
            Object timeslotGroupList;
            ln0.d0 d0Var;
            LoadingState.Completed completed;
            ln0.d0 d0Var2;
            StateFlow<AvailabilityData> availability;
            StateFlow<List<ProductDiscountPrice>> pricing;
            StateFlow<List<HKDLProductCatalog>> rawProductList;
            OnePlatformUiConfig onePlatformUiConfig;
            OnePlatformListing onePlatformListing2;
            boolean zIsTimeBoundDPA;
            String str;
            ExternalLink externalLink;
            String url;
            ProductViewModel productViewModel;
            List listEmptyList2;
            String str2;
            ProductViewModel productViewModel2;
            AvailabilityData availabilityData;
            List<String> importantDetails;
            ArrayList arrayList;
            List list;
            ArrayList<OnePlatformImportantDetail> arrayList2;
            Iterator<T> it;
            ProductDetailViewModel productDetailViewModel;
            OnePlatformImportantDetail onePlatformImportantDetail;
            StateFlow<AvailabilityData> availability2;
            StateFlow<List<HKDLProductCatalog>> rawProductList2;
            ProductTimeslotGroup productTimeslotGroup;
            ProductTimeslot productTimeslot;
            ProductDetailViewModel productDetailViewModel2;
            String strHhmmHongKong;
            Date from;
            List<ProductTimeslot> timeslotList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String strLocalize = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProductDetailViewModel.this._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                    ProductDetailViewModel.this._emptyViewState.setValue((Object) null);
                    ProductDetailViewModel.this._listingsId.setValue(this.$listingsId);
                    ProductDetailViewModel.this._productId.setValue(this.$productId);
                    CheckOutUseCase checkOutUseCase = ProductDetailViewModel.this.commerceResourceManager.getCheckOutUseCase();
                    ProductViewModel productViewModel3 = ProductDetailViewModel.this.getProductViewModel();
                    List<HKDLProductCatalog> list2 = (productViewModel3 == null || (rawProductList = productViewModel3.getRawProductList()) == null) ? null : (List) rawProductList.getValue();
                    ProductViewModel productViewModel4 = ProductDetailViewModel.this.getProductViewModel();
                    if (productViewModel4 == null || (pricing = productViewModel4.getPricing()) == null || (listEmptyList = (List) pricing.getValue()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    ProductViewModel productViewModel5 = ProductDetailViewModel.this.getProductViewModel();
                    List<HKDLProductCatalog> listCheckOutProductList = checkOutUseCase.checkOutProductList(list2, listEmptyList, (productViewModel5 == null || (availability = productViewModel5.getAvailability()) == null) ? null : (AvailabilityData) availability.getValue());
                    String str3 = this.$productId;
                    Iterator<T> it2 = listCheckOutProductList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), str3));
                    hKDLProductCatalog = (HKDLProductCatalog) next;
                    uiConfig = ProductDetailViewModel.this.commerceResourceManager.getUiConfigUseCase().getUiConfig();
                    if (uiConfig != null && (listings = uiConfig.getListings()) != null) {
                        String str4 = this.$listingsId;
                        Iterator<T> it3 = listings.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                        } while (!Intrinsics.areEqual(((OnePlatformListing) next2).getId(), str4));
                        onePlatformListing = (OnePlatformListing) next2;
                        if (onePlatformListing != null) {
                            if (hKDLProductCatalog == null) {
                                ProductDetailViewModel.this._product.setValue((Object) null);
                                ln0.d0 d0Var3 = ProductDetailViewModel.this._loadingState;
                                completed = LoadingState.Completed.INSTANCE;
                                d0Var3.setValue(completed);
                                unit = Unit.INSTANCE;
                                d0Var2 = ProductDetailViewModel.this._loadingState;
                            } else {
                                if (Intrinsics.areEqual(hKDLProductCatalog.getProductDetail().getIsTimeslotDPA(), Boxing.boxBoolean(true))) {
                                    ln0.d0 d0Var4 = ProductDetailViewModel.this._timeslotGroupList;
                                    ProductDetailUseCase productDetailUseCase = ProductDetailViewModel.this.commerceResourceManager.getProductDetailUseCase();
                                    String str5 = this.$productId;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(listCheckOutProductList);
                                    this.L$1 = hKDLProductCatalog;
                                    this.L$2 = uiConfig;
                                    this.L$3 = onePlatformListing;
                                    this.L$4 = d0Var4;
                                    this.label = 1;
                                    timeslotGroupList = productDetailUseCase.getTimeslotGroupList(str5, this);
                                    if (timeslotGroupList == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    d0Var = d0Var4;
                                }
                                onePlatformUiConfig = uiConfig;
                                onePlatformListing2 = onePlatformListing;
                                zIsTimeBoundDPA = HKDLProductCatalogKt.isTimeBoundDPA(hKDLProductCatalog.getProductDetail());
                                if (zIsTimeBoundDPA) {
                                    productTimeslotGroup = (ProductTimeslotGroup) CollectionsKt.firstOrNull((List) ProductDetailViewModel.this._timeslotGroupList.getValue());
                                    if (productTimeslotGroup != null || (timeslotList = productTimeslotGroup.getTimeslotList()) == null) {
                                        productTimeslot = null;
                                    } else {
                                        productTimeslot = (ProductTimeslot) CollectionsKt.firstOrNull(timeslotList);
                                    }
                                    productDetailViewModel2 = ProductDetailViewModel.this;
                                    if (!productDetailViewModel2.isValidTimeBoundDPAList((List) productDetailViewModel2._timeslotGroupList.getValue())) {
                                        strHhmmHongKong = "N/A";
                                    } else if (productTimeslot != null || (from = productTimeslot.getFrom()) == null) {
                                        str = null;
                                    } else {
                                        strHhmmHongKong = CoreXKt.hhmmHongKong(from);
                                    }
                                    str = strHhmmHongKong;
                                } else {
                                    str = null;
                                }
                                if (zIsTimeBoundDPA) {
                                    ProductDetailViewModel.this.trackTimeboundDPAPageEvent(hKDLProductCatalog, this.$listingsId, onePlatformUiConfig, ya.m.b(this.$basketIds), (List) ProductDetailViewModel.this._timeslotGroupList.getValue(), str);
                                } else if (OnePlatformUiConfigExtKt.isDPAListing(onePlatformListing2)) {
                                    ProductDetailViewModel.this.trackDPAPageEvent(hKDLProductCatalog, this.$listingsId, onePlatformUiConfig, ya.m.b(this.$basketIds));
                                } else {
                                    ProductDetailViewModel.this.trackPageEvent(hKDLProductCatalog, this.$listingsId, onePlatformUiConfig, ya.m.b(this.$basketIds));
                                }
                                HKDLCommonResourceManager.setPageDynamicProperties$default(ProductDetailViewModel.this.commonResourceManager, onePlatformListing2.getStoreCode(), null, 2, null);
                                ProductDetailViewModel.this._howToUseUrl.setValue(onePlatformListing2.getHowToUseDeeplink());
                                ProductDetailViewModel.this._tncUrl.setValue(hKDLProductCatalog.getTncUrl());
                                ProductDetailViewModel.this._cancelPolicyUrl.setValue(hKDLProductCatalog.getCancelPolicyUrl());
                                ln0.d0 d0Var5 = ProductDetailViewModel.this._externalLinkUrl;
                                externalLink = hKDLProductCatalog.getProductDetail().getExternalLink();
                                if (externalLink != null) {
                                    url = externalLink.getUrl();
                                } else {
                                    url = null;
                                }
                                d0Var5.setValue(url);
                                ProductBasketUseCase productBasketUseCase = ProductDetailViewModel.this.commerceResourceManager.getProductBasketUseCase();
                                String str6 = this.$listingsId;
                                String str7 = this.$productId;
                                productViewModel = ProductDetailViewModel.this.getProductViewModel();
                                if (productViewModel != null || (rawProductList2 = productViewModel.getRawProductList()) == null || (listEmptyList2 = (List) rawProductList2.getValue()) == null) {
                                    listEmptyList2 = CollectionsKt.emptyList();
                                }
                                ProductDetailViewModel.this._basketItemsIgnoredOption.setValue(ProductBasketUseCase.getBasketItemsGroupedByReferenceId$default(productBasketUseCase, str6, str7, listEmptyList2, null, 8, null));
                                str2 = this.$basketIds;
                                if (str2 != null || StringsKt.isBlank(str2)) {
                                    ProductDetailViewModel.this._basketIds.setValue(CollectionsKt.emptyList());
                                    ProductDetailViewModel.this._addToBasket.setValue(TuplesKt.to(ViewKt.localize(ProductDetailViewModel.this.applicationContext, "sticky_summary.btn.addbasket.text"), AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY_BTN_ADD_TO_BASKET.getValue()));
                                    ProductDetailViewModel.this._existingOptionSelection.setValue((Object) null);
                                } else {
                                    List listSplit$default = StringsKt.split$default(this.$basketIds, new String[]{","}, false, 0, 6, (Object) null);
                                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                                    Iterator it4 = listSplit$default.iterator();
                                    while (it4.hasNext()) {
                                        arrayList3.add(Boxing.boxInt(Integer.parseInt((String) it4.next())));
                                    }
                                    ProductDetailViewModel.this._basketIds.setValue(arrayList3);
                                    ProductDetailViewModel.this._addToBasket.setValue(TuplesKt.to(ViewKt.localize(ProductDetailViewModel.this.applicationContext, "basket.label.update_link.text"), AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY_BTN_UPDATE.getValue()));
                                    if (arrayList3.isEmpty()) {
                                        ProductDetailViewModel.this._existingOptionSelection.setValue((Object) null);
                                    } else {
                                        ProductDetailViewModel.this._existingBasketItems.setValue(ProductDetailViewModel.this.commerceResourceManager.getProductBasketUseCase().getBasketItemsWithOption(arrayList3));
                                        ProductDetailViewModel.this._existingOptionSelection.setValue(CollectionsKt.firstOrNull((List) ProductDetailViewModel.this._existingBasketItems.getValue()));
                                    }
                                }
                                ProductDetailViewModel.this.updateTimeBoundDpaSection(hKDLProductCatalog.getProductDetail());
                                ProductDetailViewModel.this.updateBasketSection(this.$listingsId, hKDLProductCatalog);
                                productViewModel2 = ProductDetailViewModel.this.getProductViewModel();
                                if (productViewModel2 != null || (availability2 = productViewModel2.getAvailability()) == null) {
                                    availabilityData = null;
                                } else {
                                    availabilityData = (AvailabilityData) availability2.getValue();
                                }
                                boolean zContains = CollectionsKt.contains(onePlatformUiConfig.getMobileOrder().getStoreCodes(), onePlatformListing2.getStoreCode());
                                if (availabilityData == null || !zContains) {
                                    ProductDetailViewModel.this._product.setValue(hKDLProductCatalog);
                                    ln0.d0 d0Var6 = ProductDetailViewModel.this._additionalInformationContentList;
                                    importantDetails = hKDLProductCatalog.getProductDetail().getImportantDetails();
                                    if (importantDetails != null) {
                                        arrayList2 = new ArrayList();
                                        it = importantDetails.iterator();
                                        while (it.hasNext()) {
                                            onePlatformImportantDetail = onePlatformUiConfig.getImportantDetails().get((String) it.next());
                                            if (onePlatformImportantDetail != null) {
                                                arrayList2.add(onePlatformImportantDetail);
                                            }
                                        }
                                        productDetailViewModel = ProductDetailViewModel.this;
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                                        for (OnePlatformImportantDetail onePlatformImportantDetail2 : arrayList2) {
                                            arrayList.add(new AdditionalInformationDisplayModel(ViewKt.localize(productDetailViewModel.applicationContext, onePlatformImportantDetail2.getTitleKey()), ViewKt.localize(productDetailViewModel.applicationContext, onePlatformImportantDetail2.getDescriptionKey()), ViewXKt.applyValue(AutomationID.GENERAL_CON_ADDITIONAL_INFO_CON_KEY_OF_ADDITIONAL_INFO_LBL_TITLE, MapsKt.mapOf(TuplesKt.to(onePlatformImportantDetail2.getTitleKey(), onePlatformImportantDetail2.getTitleKey()))), ViewXKt.applyValue(AutomationID.GENERAL_CON_ADDITIONAL_INFO_CON_KEY_OF_ADDITIONAL_INFO_LBL_DESCR, MapsKt.mapOf(TuplesKt.to(onePlatformImportantDetail2.getTitleKey(), onePlatformImportantDetail2.getTitleKey())))));
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                    d0Var6.setValue(arrayList);
                                    ln0.d0 d0Var7 = ProductDetailViewModel.this._additionalInformationTitle;
                                    list = (List) ProductDetailViewModel.this._additionalInformationContentList.getValue();
                                    if (list != null && (!list.isEmpty())) {
                                        strLocalize = ViewKt.localize(ProductDetailViewModel.this.applicationContext, "section_detail.accordion.section_title.text");
                                    }
                                    d0Var7.setValue(strLocalize);
                                    return Unit.INSTANCE;
                                }
                                ProductDetailViewModel.this._emptyViewState.setValue(EmptyStatus.SystemError);
                                ProductDetailViewModel.this.crashHelper.recordHandledException(new Exception("availability null and from mobile order"));
                                unit = Unit.INSTANCE;
                                d0Var2 = ProductDetailViewModel.this._loadingState;
                                completed = LoadingState.Completed.INSTANCE;
                            }
                        }
                        d0Var2.setValue(completed);
                        return unit;
                    }
                    unit = Unit.INSTANCE;
                    d0Var2 = ProductDetailViewModel.this._loadingState;
                    completed = LoadingState.Completed.INSTANCE;
                    d0Var2.setValue(completed);
                    return unit;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d0Var = (ln0.d0) this.L$4;
                OnePlatformListing onePlatformListing3 = (OnePlatformListing) this.L$3;
                uiConfig = (OnePlatformUiConfig) this.L$2;
                hKDLProductCatalog = (HKDLProductCatalog) this.L$1;
                ResultKt.throwOnFailure(obj);
                onePlatformListing = onePlatformListing3;
                timeslotGroupList = obj;
                d0Var.setValue(timeslotGroupList);
                onePlatformUiConfig = uiConfig;
                onePlatformListing2 = onePlatformListing;
                zIsTimeBoundDPA = HKDLProductCatalogKt.isTimeBoundDPA(hKDLProductCatalog.getProductDetail());
                if (zIsTimeBoundDPA) {
                    str = null;
                } else {
                    productTimeslotGroup = (ProductTimeslotGroup) CollectionsKt.firstOrNull((List) ProductDetailViewModel.this._timeslotGroupList.getValue());
                    if (productTimeslotGroup != null) {
                        productTimeslot = null;
                    } else {
                        productTimeslot = null;
                    }
                    productDetailViewModel2 = ProductDetailViewModel.this;
                    if (!productDetailViewModel2.isValidTimeBoundDPAList((List) productDetailViewModel2._timeslotGroupList.getValue())) {
                        if (productTimeslot != null) {
                        }
                        str = null;
                    } else {
                        strHhmmHongKong = "N/A";
                    }
                    str = strHhmmHongKong;
                }
                if (zIsTimeBoundDPA) {
                    ProductDetailViewModel.this.trackTimeboundDPAPageEvent(hKDLProductCatalog, this.$listingsId, onePlatformUiConfig, ya.m.b(this.$basketIds), (List) ProductDetailViewModel.this._timeslotGroupList.getValue(), str);
                } else if (OnePlatformUiConfigExtKt.isDPAListing(onePlatformListing2)) {
                    ProductDetailViewModel.this.trackDPAPageEvent(hKDLProductCatalog, this.$listingsId, onePlatformUiConfig, ya.m.b(this.$basketIds));
                } else {
                    ProductDetailViewModel.this.trackPageEvent(hKDLProductCatalog, this.$listingsId, onePlatformUiConfig, ya.m.b(this.$basketIds));
                }
                HKDLCommonResourceManager.setPageDynamicProperties$default(ProductDetailViewModel.this.commonResourceManager, onePlatformListing2.getStoreCode(), null, 2, null);
                ProductDetailViewModel.this._howToUseUrl.setValue(onePlatformListing2.getHowToUseDeeplink());
                ProductDetailViewModel.this._tncUrl.setValue(hKDLProductCatalog.getTncUrl());
                ProductDetailViewModel.this._cancelPolicyUrl.setValue(hKDLProductCatalog.getCancelPolicyUrl());
                ln0.d0 d0Var8 = ProductDetailViewModel.this._externalLinkUrl;
                externalLink = hKDLProductCatalog.getProductDetail().getExternalLink();
                if (externalLink != null) {
                    url = externalLink.getUrl();
                } else {
                    url = null;
                }
                d0Var8.setValue(url);
                ProductBasketUseCase productBasketUseCase2 = ProductDetailViewModel.this.commerceResourceManager.getProductBasketUseCase();
                String str8 = this.$listingsId;
                String str9 = this.$productId;
                productViewModel = ProductDetailViewModel.this.getProductViewModel();
                if (productViewModel != null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                ProductDetailViewModel.this._basketItemsIgnoredOption.setValue(ProductBasketUseCase.getBasketItemsGroupedByReferenceId$default(productBasketUseCase2, str8, str9, listEmptyList2, null, 8, null));
                str2 = this.$basketIds;
                if (str2 != null) {
                    ProductDetailViewModel.this._basketIds.setValue(CollectionsKt.emptyList());
                    ProductDetailViewModel.this._addToBasket.setValue(TuplesKt.to(ViewKt.localize(ProductDetailViewModel.this.applicationContext, "sticky_summary.btn.addbasket.text"), AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY_BTN_ADD_TO_BASKET.getValue()));
                    ProductDetailViewModel.this._existingOptionSelection.setValue((Object) null);
                } else {
                    ProductDetailViewModel.this._basketIds.setValue(CollectionsKt.emptyList());
                    ProductDetailViewModel.this._addToBasket.setValue(TuplesKt.to(ViewKt.localize(ProductDetailViewModel.this.applicationContext, "sticky_summary.btn.addbasket.text"), AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY_BTN_ADD_TO_BASKET.getValue()));
                    ProductDetailViewModel.this._existingOptionSelection.setValue((Object) null);
                }
                ProductDetailViewModel.this.updateTimeBoundDpaSection(hKDLProductCatalog.getProductDetail());
                ProductDetailViewModel.this.updateBasketSection(this.$listingsId, hKDLProductCatalog);
                productViewModel2 = ProductDetailViewModel.this.getProductViewModel();
                if (productViewModel2 != null) {
                    availabilityData = null;
                } else {
                    availabilityData = null;
                }
                boolean zContains2 = CollectionsKt.contains(onePlatformUiConfig.getMobileOrder().getStoreCodes(), onePlatformListing2.getStoreCode());
                if (availabilityData == null) {
                }
                ProductDetailViewModel.this._product.setValue(hKDLProductCatalog);
                ln0.d0 d0Var9 = ProductDetailViewModel.this._additionalInformationContentList;
                importantDetails = hKDLProductCatalog.getProductDetail().getImportantDetails();
                if (importantDetails != null) {
                    arrayList2 = new ArrayList();
                    it = importantDetails.iterator();
                    while (it.hasNext()) {
                        onePlatformImportantDetail = onePlatformUiConfig.getImportantDetails().get((String) it.next());
                        if (onePlatformImportantDetail != null) {
                            arrayList2.add(onePlatformImportantDetail);
                        }
                    }
                    productDetailViewModel = ProductDetailViewModel.this;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                    while (r5.hasNext()) {
                        arrayList.add(new AdditionalInformationDisplayModel(ViewKt.localize(productDetailViewModel.applicationContext, onePlatformImportantDetail2.getTitleKey()), ViewKt.localize(productDetailViewModel.applicationContext, onePlatformImportantDetail2.getDescriptionKey()), ViewXKt.applyValue(AutomationID.GENERAL_CON_ADDITIONAL_INFO_CON_KEY_OF_ADDITIONAL_INFO_LBL_TITLE, MapsKt.mapOf(TuplesKt.to(onePlatformImportantDetail2.getTitleKey(), onePlatformImportantDetail2.getTitleKey()))), ViewXKt.applyValue(AutomationID.GENERAL_CON_ADDITIONAL_INFO_CON_KEY_OF_ADDITIONAL_INFO_LBL_DESCR, MapsKt.mapOf(TuplesKt.to(onePlatformImportantDetail2.getTitleKey(), onePlatformImportantDetail2.getTitleKey())))));
                    }
                } else {
                    arrayList = null;
                }
                d0Var9.setValue(arrayList);
                ln0.d0 d0Var10 = ProductDetailViewModel.this._additionalInformationTitle;
                list = (List) ProductDetailViewModel.this._additionalInformationContentList.getValue();
                if (list != null) {
                    strLocalize = ViewKt.localize(ProductDetailViewModel.this.applicationContext, "section_detail.accordion.section_title.text");
                }
                d0Var10.setValue(strLocalize);
            } catch (Throwable th) {
                try {
                    th.toString();
                    ProductDetailViewModel.this.crashHelper.recordHandledException(new Exception(th));
                    ProductDetailViewModel.this._emptyViewState.setValue(EmptyStatus.SystemError);
                } finally {
                    ProductDetailViewModel.this._loadingState.setValue(LoadingState.Completed.INSTANCE);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(ProductDetailViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.g0
            public final Object invoke(Object obj) {
                return ProductDetailViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    @Inject
    public ProductDetailViewModel(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCommerceResourceManager hKDLCommerceResourceManager, AnalyticsTracker analyticsTracker, qm.n nVar) {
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
        this._routeToPoiEntityPageEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToViewLocationEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToNewActivityByUrlEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToExternalLinkUrlEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToShowtimePageEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this.decimalPlace = hKDLCommonResourceManager.getFeatureConfig().getDecimalPlace();
        this._routeToTextInstructionPageEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        kn0.g<String> gVarB = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToCheckOut = gVarB;
        this.routeToCheckOut = ln0.k.W(gVarB);
        kn0.g<Boolean> gVarB2 = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeBack = gVarB2;
        this.routeBack = ln0.k.W(gVarB2);
        kn0.g<Unit> gVarB3 = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._showFullBasketDialog = gVarB3;
        this.showFullBasketDialog = ln0.k.W(gVarB3);
        kn0.g<Integer> gVarB4 = kn0.j.b(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._showFullProductDialog = gVarB4;
        this.showFullProductDialog = ln0.k.W(gVarB4);
        ln0.d0<OptionDialogDisplayModel> d0VarA = s0.a((Object) null);
        this._optionDialogState = d0VarA;
        this.optionDialogState = d0VarA;
        this._optionSelectionIdMap = s0.a(new LinkedHashMap());
        final ln0.d0<HKDLProductCatalog> d0VarA2 = s0.a((Object) null);
        this._product = d0VarA2;
        this.imageUrlList = new ln0.i<List<? extends String>>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$1

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n161#3,6:51\n168#3:59\n169#3,2:64\n171#3:67\n172#3,4:69\n176#3:74\n178#3:76\n179#3:79\n180#3:81\n1869#4,2:57\n1563#4:60\n1634#4,3:61\n1869#4:66\n1869#4:68\n1870#4:73\n1870#4:75\n774#4:77\n865#4:78\n866#4:80\n*S KotlinDebug\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n166#1:57,2\n168#1:60\n168#1:61,3\n170#1:66\n171#1:68\n171#1:73\n170#1:75\n178#1:77\n178#1:78\n178#1:80\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;
                final /* synthetic */ ProductDetailViewModel this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$1$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar, ProductDetailViewModel productDetailViewModel) {
                    this.$this_unsafeFlow = jVar;
                    this.this$0 = productDetailViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    List arrayList;
                    String detailImageUrl;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        if (hKDLProductCatalog == null) {
                            arrayList = CollectionsKt.emptyList();
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(hKDLProductCatalog.getImageURL());
                            List<String> additionalImageURLs = hKDLProductCatalog.getAdditionalImageURLs();
                            if (additionalImageURLs != null) {
                                Iterator<T> it = additionalImageURLs.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add((String) it.next());
                                }
                            }
                            List<Item> items = hKDLProductCatalog.getItems();
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                            Iterator<T> it2 = items.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((Item) it2.next()).getItemDetail().getPoiList());
                            }
                            if (CollectionsKt.flatten(arrayList3).size() > 1) {
                                Iterator<T> it3 = hKDLProductCatalog.getItems().iterator();
                                while (it3.hasNext()) {
                                    Iterator<T> it4 = ((Item) it3.next()).getItemDetail().getPoiList().iterator();
                                    while (it4.hasNext()) {
                                        Facility facilityFacilityInfo = ((POIInfo) it4.next()).facilityInfo(this.this$0.applicationContext);
                                        if (facilityFacilityInfo != null && (detailImageUrl = facilityFacilityInfo.getDetailImageUrl()) != null) {
                                            arrayList2.add(detailImageUrl);
                                        }
                                    }
                                }
                            }
                            arrayList = new ArrayList();
                            for (T t : arrayList2) {
                                if (ya.m.b((String) t)) {
                                    arrayList.add(t);
                                }
                            }
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this.noticeBar = new ln0.i<NoticeBarDisplayModel>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$2

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$2$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n1#1,49:1\n50#2:50\n186#3,17:51\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;
                final /* synthetic */ ProductDetailViewModel this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$2$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar, ProductDetailViewModel productDetailViewModel) {
                    this.$this_unsafeFlow = jVar;
                    this.this$0 = productDetailViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    ItemDetail itemDetail;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        NoticeBarDisplayModel noticeBarDisplayModel = null;
                        if (hKDLProductCatalog != null) {
                            String strLocalize = ViewKt.localize(this.this$0.applicationContext, "page_item_detail.title.notice.text");
                            Item item = hKDLProductCatalog.getItem();
                            String notice = (item == null || (itemDetail = item.getItemDetail()) == null) ? null : itemDetail.getNotice();
                            if (notice != null && !StringsKt.isBlank(notice)) {
                                noticeBarDisplayModel = new NoticeBarDisplayModel((String) null, AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ALERT.getValue(), AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ALERT_LBL_TITLE.getValue(), AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ALERT_BTN_SHOW_MORE.getValue(), AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ALERT_BTN_SHOW_LESS.getValue(), AutomationID.GENERAL_CON_PRODUCT_SUMMARY_CON_ALERT_LBL_DESCR.getValue(), ViewKt.getDrawableOrNull(this.this$0.applicationContext, R.drawable.icon_info_purple), Boxing.boxInt(R.color.hyperion_violet_200), (String) null, strLocalize, notice, ViewKt.localize(this.this$0.applicationContext, "page_intro.accordion.showmore.text"), ViewKt.localize(this.this$0.applicationContext, "page_intro.accordion.showless.text"), (Integer) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8380673, (DefaultConstructorMarker) null);
                            }
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(noticeBarDisplayModel, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this.headerSubtitle = new ln0.i<String>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$3

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$3$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n1#1,49:1\n50#2:50\n207#3,3:51\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;
                final /* synthetic */ ProductDetailViewModel this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$3$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar, ProductDetailViewModel productDetailViewModel) {
                    this.$this_unsafeFlow = jVar;
                    this.this$0 = productDetailViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    String str;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        if (hKDLProductCatalog == null) {
                            str = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str = ViewKt.localize(this.this$0.applicationContext, "page_detail.label.hkd.text") + CoreXKt.toHKD(hKDLProductCatalog.getDisplayPrice(), this.this$0.decimalPlace);
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this.headerSubtitleLabel = new ln0.i<String>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$4

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$4$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n1#1,49:1\n50#2:50\n212#3:51\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$4$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar) {
                    this.$this_unsafeFlow = jVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    String unit;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        if (hKDLProductCatalog == null || (unit = hKDLProductCatalog.getUnit()) == null) {
                            unit = C4Constants.LogDomain.DEFAULT;
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(unit, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this.viewLocationLabel = new ln0.i<String>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$5

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$5$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n1#1,49:1\n50#2:50\n215#3,5:51\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;
                final /* synthetic */ ProductDetailViewModel this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$5$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$5$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar, ProductDetailViewModel productDetailViewModel) {
                    this.$this_unsafeFlow = jVar;
                    this.this$0 = productDetailViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        String strLocalize = (hKDLProductCatalog != null ? hKDLProductCatalog.getSinglePOIOrNull() : null) != null ? ViewKt.localize(this.this$0.applicationContext, "page_item_detail.title.view_location.text") : null;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(strLocalize, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this.content = new ln0.i<String>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$6

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$6$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n1#1,49:1\n50#2:50\n223#3:51\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$6$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$6$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar) {
                    this.$this_unsafeFlow = jVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    ProductDetail productDetail;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        String longDescription = (hKDLProductCatalog == null || (productDetail = hKDLProductCatalog.getProductDetail()) == null) ? null : productDetail.getLongDescription();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(longDescription, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        ln0.d0<List<OptionPickerComposeDisplayModel>> d0VarA3 = s0.a(CollectionsKt.emptyList());
        this._optionPickerComposeList = d0VarA3;
        this.optionPickerComposeList = d0VarA3;
        this._howToUseUrl = s0.a((Object) null);
        this._cancelPolicyUrl = s0.a((Object) null);
        this._tncUrl = s0.a((Object) null);
        this._externalLinkUrl = s0.a((Object) null);
        this.importantNoteTitle = new ln0.i<String>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$7

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$7$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n1#1,49:1\n50#2:50\n238#3,2:51\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;
                final /* synthetic */ ProductDetailViewModel this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$7$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$7$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar, ProductDetailViewModel productDetailViewModel) {
                    this.$this_unsafeFlow = jVar;
                    this.this$0 = productDetailViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    ProductDetail productDetail;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        String strLocalize = null;
                        String additionalInformation = (hKDLProductCatalog == null || (productDetail = hKDLProductCatalog.getProductDetail()) == null) ? null : productDetail.getAdditionalInformation();
                        if (additionalInformation != null && !StringsKt.isBlank(additionalInformation)) {
                            strLocalize = ViewKt.localize(this.this$0.applicationContext, "store_detail.title.add_info.text");
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(strLocalize, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this.importantNoteContent = new ln0.i<String>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$8

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$8$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n1#1,49:1\n50#2:50\n243#3:51\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$8$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$8$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar) {
                    this.$this_unsafeFlow = jVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    ProductDetail productDetail;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        String additionalInformation = (hKDLProductCatalog == null || (productDetail = hKDLProductCatalog.getProductDetail()) == null) ? null : productDetail.getAdditionalInformation();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(additionalInformation, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        ln0.d0<Pair<CharSequence, String>> d0VarA4 = s0.a(new Pair(ViewKt.localize(context, "page_item_detail.title.facilities_list.text"), "general_con_locations"));
        this._poiInformationTitle = d0VarA4;
        this.poiInformationTitle = d0VarA4;
        this.poiInformationContent = new ln0.i<String>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$9

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$9$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n1#1,49:1\n50#2:50\n257#3:51\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$9$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$9$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar) {
                    this.$this_unsafeFlow = jVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    Item item;
                    ItemDetail itemDetail;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        String productInclude = (hKDLProductCatalog == null || (item = hKDLProductCatalog.getItem()) == null || (itemDetail = item.getItemDetail()) == null) ? null : itemDetail.getProductInclude();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(productInclude, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        ln0.d0<Pair<CharSequence, String>> d0VarA5 = s0.a(new Pair(ViewKt.localize(context, "page_item_detail.text.facilities_list_remark.text"), AutomationID.GENERAL_CON_LOCATIONS_LBL_BUY_NOW.getValue()));
        this._poiInformationRemarks = d0VarA5;
        this.poiInformationRemarks = d0VarA5;
        final ln0.i iVar = new ln0.i<Map<String, ? extends List<? extends PoiInformationEntity>>>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$10

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$10$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n1#1,49:1\n50#2:50\n273#3,4:51\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;
                final /* synthetic */ ProductDetailViewModel this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$10$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$10$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar, ProductDetailViewModel productDetailViewModel) {
                    this.$this_unsafeFlow = jVar;
                    this.this$0 = productDetailViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        Map<String, List<PoiInformationEntity>> poiInformation = hKDLProductCatalog == null ? null : this.this$0.commerceResourceManager.getPoiInformationUseCase().getPoiInformation(this.this$0.applicationContext, hKDLProductCatalog);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(poiInformation, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this._poiInformationEntityList = iVar;
        this.poiInformationContainerDisplayModelList = new ln0.i<List<? extends PoiInformationContainerDisplayModel>>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$11

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$11$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n282#3,2:51\n285#3:56\n284#3,10:57\n294#3,39:71\n334#3,11:111\n345#3:123\n126#4:53\n153#4,2:54\n155#4:122\n1573#5:67\n1604#5,3:68\n1607#5:110\n*S KotlinDebug\n*F\n+ 1 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n*L\n283#1:53\n283#1:54,2\n283#1:122\n293#1:67\n293#1:68,3\n293#1:110\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;
                final /* synthetic */ ProductDetailViewModel this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$11$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$11$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar, ProductDetailViewModel productDetailViewModel) {
                    this.$this_unsafeFlow = jVar;
                    this.this$0 = productDetailViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    ArrayList arrayList;
                    AnonymousClass2<T> anonymousClass2 = this;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = anonymousClass2.new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = anonymousClass2.new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = anonymousClass2.$this_unsafeFlow;
                        Map map = (Map) obj;
                        if (map == null) {
                            arrayList = null;
                        } else {
                            ArrayList arrayList2 = new ArrayList(map.size());
                            for (Map.Entry entry : map.entrySet()) {
                                String upperCase = ((String) entry.getKey()).toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                String str = ((Collection) entry.getValue()).isEmpty() ? null : ((List) entry.getValue()).size() + " " + ViewKt.localize(anonymousClass2.this$0.applicationContext, "page_item_detail.title." + entry.getKey() + ".text");
                                Iterable iterable = (Iterable) entry.getValue();
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                                int i3 = 0;
                                for (T t : iterable) {
                                    int i4 = i3 + 1;
                                    if (i3 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    PoiInformationEntity poiInformationEntity = (PoiInformationEntity) t;
                                    arrayList3.add(new PoiInformationDisplayModel(poiInformationEntity.getId(), poiInformationEntity.getImageUrl(), poiInformationEntity.getLand(), poiInformationEntity.getFacilityName(), poiInformationEntity.getDuration() != null ? ViewKt.localize(anonymousClass2.this$0.applicationContext, "page_item_detail.text.show_time_duration.text") + " " + poiInformationEntity.getDuration() + " " + ViewKt.localize(anonymousClass2.this$0.applicationContext, "min.label.min.text") : null, ViewXKt.applyValue(AutomationID.GENERAL_CON_LOCATIONS_CON_POI_TYPE_CON_LOCATION_ITEM_NUM_OF_ITEM_IMG_LOCATION, MapsKt.mapOf(new Pair[]{TuplesKt.to("{poiType}", upperCase), TuplesKt.to("{# of item}", String.valueOf(i3))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_LOCATIONS_CON_POI_TYPE_CON_LOCATION_ITEM_NUM_OF_ITEM_LBL_AREA, MapsKt.mapOf(new Pair[]{TuplesKt.to("{poiType}", upperCase), TuplesKt.to("{# of item}", String.valueOf(i3))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_LOCATIONS_CON_POI_TYPE_CON_LOCATION_ITEM_NUM_OF_ITEM_LBL_NAME, MapsKt.mapOf(new Pair[]{TuplesKt.to("{poiType}", upperCase), TuplesKt.to("{# of item}", String.valueOf(i3))})), ViewXKt.applyValue(AutomationID.GENERAL_CON_LOCATIONS_CON_POI_TYPE_CON_LOCATION_ITEM_NUM_OF_ITEM_LBL_DURATION, MapsKt.mapOf(new Pair[]{TuplesKt.to("{poiType}", upperCase), TuplesKt.to("{# of item}", String.valueOf(i3))}))));
                                    anonymousClass2 = this;
                                    i3 = i4;
                                }
                                arrayList2.add(new PoiInformationContainerDisplayModel(str, arrayList3, ViewXKt.applyValue(AutomationID.GENERAL_CON_LOCATIONS_CON_POI_TYPE_LBL_TITLE, MapsKt.mapOf(TuplesKt.to("{poiType}", upperCase))), ViewXKt.applyValue(AutomationID.GENERAL_CON_LOCATIONS_CON_POI_TYPE, MapsKt.mapOf(TuplesKt.to("{poiType}", upperCase)))));
                                anonymousClass2 = this;
                            }
                            arrayList = arrayList2;
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = iVar.collect(new AnonymousClass2(jVar, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        ln0.d0<CharSequence> d0VarA6 = s0.a((Object) null);
        this._additionalInformationTitle = d0VarA6;
        this.additionalInformationTitle = d0VarA6;
        ln0.d0<List<AdditionalInformationDisplayModel>> d0VarA7 = s0.a((Object) null);
        this._additionalInformationContentList = d0VarA7;
        this.additionalInformationContentList = d0VarA7;
        this.textIconButtonList = new ln0.i<List<? extends TextIconButtonDisplayModel>>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$12

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$12$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ProductDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductDetailViewModel\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n50#2:50\n359#3,16:51\n378#3:68\n375#3,43:69\n1#4:67\n*E\n"})
            public static final class AnonymousClass2<T> implements ln0.j {
                final /* synthetic */ ln0.j $this_unsafeFlow;
                final /* synthetic */ ProductDetailViewModel this$0;

                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$12$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$special$$inlined$map$12$2", f = "ProductDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ln0.j jVar, ProductDetailViewModel productDetailViewModel) {
                    this.$this_unsafeFlow = jVar;
                    this.this$0 = productDetailViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
                /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    TextIconButtonDisplayModel textIconButtonDisplayModel;
                    ProductDetail productDetail;
                    Item item;
                    ItemDetail itemDetail;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        ln0.j jVar = this.$this_unsafeFlow;
                        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) obj;
                        Drawable drawableOrNull = ViewKt.getDrawableOrNull(this.this$0.applicationContext, R.drawable.next);
                        List<POIInfo> poiList = (hKDLProductCatalog == null || (item = hKDLProductCatalog.getItem()) == null || (itemDetail = item.getItemDetail()) == null) ? null : itemDetail.getPoiList();
                        ExternalLink externalLink = (hKDLProductCatalog == null || (productDetail = hKDLProductCatalog.getProductDetail()) == null) ? null : productDetail.getExternalLink();
                        List<ShowInformationSummaryEntity> showInformationSummaryList = poiList != null ? this.this$0.commerceResourceManager.getPoiInformationUseCase().getShowInformationSummaryList(this.this$0.applicationContext, poiList) : null;
                        if (externalLink == null) {
                            textIconButtonDisplayModel = null;
                        } else {
                            if (!ya.m.b(externalLink.getLabel()) || !ya.m.b(externalLink.getUrl())) {
                                externalLink = null;
                            }
                            if (externalLink != null) {
                                textIconButtonDisplayModel = new TextIconButtonDisplayModel("ExternalLink", (String) null, 0, externalLink.getLabel(), (Drawable) null, 0, 0, 0, 0, 0, drawableOrNull, 0, 0, 0, 15350, (DefaultConstructorMarker) null);
                            } else {
                                textIconButtonDisplayModel = null;
                            }
                        }
                        List<ShowInformationSummaryEntity> list = showInformationSummaryList;
                        TextIconButtonDisplayModel textIconButtonDisplayModel2 = (list == null || list.isEmpty()) ? null : new TextIconButtonDisplayModel("ShowTime", AutomationID.GENERAL_CON_PRODUCT_DETAIL_BUTTONS_BTN_SHOWTIME.getValue(), 0, ViewKt.localize(this.this$0.applicationContext, "page_item_detail.title.show_time.text"), (Drawable) null, 0, 0, 0, 0, 0, drawableOrNull, 0, 0, 0, 15348, (DefaultConstructorMarker) null);
                        TextIconButtonDisplayModel textIconButtonDisplayModel3 = new TextIconButtonDisplayModel("HowToUse", AutomationID.GENERAL_CON_PRODUCT_DETAIL_BUTTONS_BTN_HOW_TO_USE.getValue(), 0, ViewKt.localize(this.this$0.applicationContext, "product.title.how_to_use.text"), (Drawable) null, 0, 0, 0, 0, 0, drawableOrNull, 0, 0, 0, 15348, (DefaultConstructorMarker) null);
                        if (!ya.m.b((String) this.this$0._howToUseUrl.getValue())) {
                            textIconButtonDisplayModel3 = null;
                        }
                        TextIconButtonDisplayModel textIconButtonDisplayModel4 = textIconButtonDisplayModel3;
                        TextIconButtonDisplayModel textIconButtonDisplayModel5 = new TextIconButtonDisplayModel("TermsAndConditions", AutomationID.GENERAL_CON_PRODUCT_DETAIL_BUTTONS_BTN_TNC.getValue(), 0, ViewKt.localize(this.this$0.applicationContext, "product.title.tnc.text"), (Drawable) null, 0, 0, 0, 0, 0, drawableOrNull, 0, 0, 0, 15348, (DefaultConstructorMarker) null);
                        if (!ya.m.b((String) this.this$0._tncUrl.getValue())) {
                            textIconButtonDisplayModel5 = null;
                        }
                        TextIconButtonDisplayModel textIconButtonDisplayModel6 = textIconButtonDisplayModel5;
                        TextIconButtonDisplayModel textIconButtonDisplayModel7 = new TextIconButtonDisplayModel("CancellationPolicy", AutomationID.GENERAL_CON_PRODUCT_DETAIL_BUTTONS_BTN_CANCEL_POLICY.getValue(), 0, ViewKt.localize(this.this$0.applicationContext, "product.title.cancel_policy.text"), (Drawable) null, 0, 0, 0, 0, 0, drawableOrNull, 0, 0, 0, 15348, (DefaultConstructorMarker) null);
                        if (!ya.m.b((String) this.this$0._cancelPolicyUrl.getValue())) {
                            textIconButtonDisplayModel7 = null;
                        }
                        List listListOfNotNull = CollectionsKt.listOfNotNull(new TextIconButtonDisplayModel[]{textIconButtonDisplayModel, textIconButtonDisplayModel2, textIconButtonDisplayModel4, textIconButtonDisplayModel6, textIconButtonDisplayModel7});
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (jVar.emit(listListOfNotNull, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public Object collect(ln0.j jVar, Continuation continuation) {
                Object objCollect = d0VarA2.collect(new AnonymousClass2(jVar, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        ln0.d0<Integer> d0VarA8 = s0.a(0);
        this._quantity = d0VarA8;
        this.itemPrice = ln0.k.K(ln0.k.K(d0VarA2, d0VarA8, new ProductDetailViewModel$itemPrice$1(null)), d0VarA3, new ProductDetailViewModel$itemPrice$2(this, null));
        ln0.d0<TimeBoundDpaDisplayModel> d0VarA9 = s0.a((Object) null);
        this._timeBoundDpaDisplayModel = d0VarA9;
        this.timeBoundDpaDisplayModel = d0VarA9;
        ln0.d0<AllergenDisplayModel> d0VarA10 = s0.a((Object) null);
        this._allergenDisplayModel = d0VarA10;
        this.allergenDisplayModel = d0VarA10;
        ln0.d0<Pair<CharSequence, String>> d0VarA11 = s0.a((Object) null);
        this._addToBasket = d0VarA11;
        this.addToBasket = d0VarA11;
        ln0.d0<HyperionButton.b> d0VarA12 = s0.a(HyperionButton.b.PRIMARY);
        this._addToBasketStyleType = d0VarA12;
        this.addToBasketStyleType = d0VarA12;
        ln0.d0<CharSequence> d0VarA13 = s0.a((Object) null);
        this._buyNow = d0VarA13;
        this.buyNow = d0VarA13;
        Boolean bool = Boolean.FALSE;
        ln0.d0<Boolean> d0VarA14 = s0.a(bool);
        this._isBuyNowEnable = d0VarA14;
        this.isBuyNowEnable = d0VarA14;
        ln0.d0<Boolean> d0VarA15 = s0.a(bool);
        this._isAddToBasketEnable = d0VarA15;
        this.isAddToBasketEnable = d0VarA15;
        ln0.d0<LoadingState> d0VarA16 = s0.a(LoadingState.Completed.INSTANCE);
        this._loadingState = d0VarA16;
        this.loadingState = d0VarA16;
        ln0.d0<EmptyStatus> d0VarA17 = s0.a((Object) null);
        this._emptyViewState = d0VarA17;
        this.emptyViewState = d0VarA17;
        ln0.d0<SelectQuantityDisplayModel> d0VarA18 = s0.a((Object) null);
        this._quantityDisplayModel = d0VarA18;
        this.quantityDisplayModel = d0VarA18;
        this._existingOptionSelection = s0.a((Object) null);
        this._listingsId = s0.a((Object) null);
        this._productId = s0.a((Object) null);
        this._basketIds = s0.a(CollectionsKt.emptyList());
        this._timeslotGroupList = s0.a(CollectionsKt.emptyList());
        this._basketItemsIgnoredOption = s0.a(CollectionsKt.emptyList());
        this._existingBasketItems = s0.a(CollectionsKt.emptyList());
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductDetailViewModel Factory$lambda$0$0(t5.a aVar) {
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
        qm.n nVarA = aVarS.a();
        Intrinsics.checkNotNullExpressionValue(nVarA, "getCrashHelper(...)");
        return new ProductDetailViewModel(applicationContext2, commonResourceManager, commerceResourceManager, analyticsTracker, nVarA);
    }

    public static /* synthetic */ void addToBasket$default(ProductDetailViewModel productDetailViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        productDetailViewModel.addToBasket(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ProductInformationSummaryItemDisplayModel> getShowInformationSummaryToDisplayList(List<POIInfo> poiInfoList) {
        List<ShowInformationSummaryEntity> showInformationSummaryList = this.commerceResourceManager.getPoiInformationUseCase().getShowInformationSummaryList(this.applicationContext, poiInfoList);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(showInformationSummaryList, 10));
        for (ShowInformationSummaryEntity showInformationSummaryEntity : showInformationSummaryList) {
            arrayList.add(new ProductInformationSummaryItemDisplayModel(showInformationSummaryEntity.getId(), showInformationSummaryEntity.getImageUrl(), showInformationSummaryEntity.getLand(), showInformationSummaryEntity.getName(), ViewKt.localize(this.applicationContext, "page_item_detail.text.show_time_duration.text") + " " + showInformationSummaryEntity.getDuration() + " " + ViewKt.localize(this.applicationContext, "min.label.min.text"), ViewKt.localize(this.applicationContext, "page_item_detail.text.today_show_time.text"), showInformationSummaryEntity.getTimeslot()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleInsert(String listingsId, String productId, HKDLProductCatalog product, Integer eventId, Date showtime, Date showtimeTo, String poiCode, String referenceId) {
        int iIntValue = ((Number) this._quantity.getValue()).intValue();
        for (int i = 0; i < iIntValue; i++) {
            insertBasketItem(listingsId, productId, product, eventId, showtime, showtimeTo, poiCode, referenceId);
        }
    }

    static /* synthetic */ void handleInsert$default(ProductDetailViewModel productDetailViewModel, String str, String str2, HKDLProductCatalog hKDLProductCatalog, Integer num, Date date, Date date2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            date = null;
        }
        if ((i & 32) != 0) {
            date2 = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        if ((i & 128) != 0) {
            str4 = null;
        }
        productDetailViewModel.handleInsert(str, str2, hKDLProductCatalog, num, date, date2, str3, str4);
    }

    private final void insertBasketItem(String listingsId, String productId, HKDLProductCatalog product, Integer eventId, Date showtime, Date showtimeTo, String poiCode, String referenceId) {
        insertOption(this.commerceResourceManager.getProductBasketUseCase().insertBasketEntity(listingsId, productId, eventId, showtime, showtimeTo, poiCode, referenceId), product);
    }

    static /* synthetic */ void insertBasketItem$default(ProductDetailViewModel productDetailViewModel, String str, String str2, HKDLProductCatalog hKDLProductCatalog, Integer num, Date date, Date date2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            date = null;
        }
        if ((i & 32) != 0) {
            date2 = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        if ((i & 128) != 0) {
            str4 = null;
        }
        productDetailViewModel.insertBasketItem(str, str2, hKDLProductCatalog, num, date, date2, str3, str4);
    }

    private final void insertOption(long basketItemLastInsertId, HKDLProductCatalog product) {
        Object next;
        String itemId;
        Object next2;
        List<ItemOptionGroup> itemOptionGroups;
        ItemOptionGroup itemOptionGroup;
        ItemOptionGroup itemOptionGroup2;
        Object next3;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this._optionSelectionIdMap.getValue();
        if (linkedHashMap.isEmpty()) {
            return;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Iterator<T> it = product.getItems().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List<ItemOptionGroup> itemOptionGroups2 = ((Item) next).getItemOptionGroups();
                if (itemOptionGroups2 != null) {
                    Iterator<T> it2 = itemOptionGroups2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it2.next();
                    } while (!Intrinsics.areEqual(((ItemOptionGroup) next3).getItemOptionGroupId(), entry.getKey()));
                    itemOptionGroup2 = (ItemOptionGroup) next3;
                } else {
                    itemOptionGroup2 = null;
                }
            } while (itemOptionGroup2 == null);
            Item item = (Item) next;
            if (item != null && (itemId = item.getItemId()) != null && !((LinkedHashMap) entry.getValue()).isEmpty() && !StringsKt.isBlank((CharSequence) entry.getKey())) {
                int i = (int) basketItemLastInsertId;
                long jInsertItemOptionGroupEntity = this.commerceResourceManager.getProductBasketUseCase().insertItemOptionGroupEntity(i, itemId, (String) entry.getKey());
                for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                    if (!StringsKt.isBlank((CharSequence) entry2.getKey())) {
                        this.commerceResourceManager.getProductBasketUseCase().insertItemOptionEntity(jInsertItemOptionGroupEntity, (String) entry2.getKey());
                    }
                    if (!((Collection) entry2.getValue()).isEmpty()) {
                        List<Item> items = product.getItems();
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it3 = items.iterator();
                        while (it3.hasNext()) {
                            List<ItemOptionGroup> itemOptionGroups3 = ((Item) it3.next()).getItemOptionGroups();
                            if (itemOptionGroups3 != null) {
                                arrayList.add(itemOptionGroups3);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : arrayList) {
                            if (!((List) obj).isEmpty()) {
                                arrayList2.add(obj);
                            }
                        }
                        List listFlatten = CollectionsKt.flatten(arrayList2);
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFlatten, 10));
                        Iterator it4 = listFlatten.iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(((ItemOptionGroup) it4.next()).getItemOptions());
                        }
                        Iterator it5 = CollectionsKt.flatten(arrayList3).iterator();
                        do {
                            if (!it5.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it5.next();
                        } while (!Intrinsics.areEqual(((ItemOptionList) next2).getItemOptionId(), entry2.getKey()));
                        ItemOptionList itemOptionList = (ItemOptionList) next2;
                        String itemOptionGroupId = (itemOptionList == null || (itemOptionGroups = itemOptionList.getItemOptionGroups()) == null || (itemOptionGroup = (ItemOptionGroup) CollectionsKt.firstOrNull(itemOptionGroups)) == null) ? null : itemOptionGroup.getItemOptionGroupId();
                        if (itemOptionGroupId != null) {
                            long jInsertItemOptionGroupEntity2 = this.commerceResourceManager.getProductBasketUseCase().insertItemOptionGroupEntity(i, itemId, itemOptionGroupId);
                            for (String str : (Iterable) entry2.getValue()) {
                                if (!StringsKt.isBlank(str)) {
                                    this.commerceResourceManager.getProductBasketUseCase().insertItemOptionEntity(jInsertItemOptionGroupEntity2, str);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidLink(String str) {
        List listListOf = CollectionsKt.listOf(new String[]{"https://", "http://", "hkdl://"});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return false;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (StringsKt.startsWith$default(str, (String) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List onClickOptionCompose$lambda$1(Item item) {
        Intrinsics.checkNotNullParameter(item, "it");
        return item.getItemOptionGroups();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List onClickOptionDialogOptionCompose$lambda$1(Item item) {
        Intrinsics.checkNotNullParameter(item, "it");
        return item.getItemOptionGroups();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double optionPriceAdjustmentSumNewMap(HKDLProductCatalog product, LinkedHashMap<String, LinkedHashMap<String, List<String>>> selectionMap) {
        Object next;
        double d;
        double unitPriceAdjustment;
        ItemOptionGroup itemOptionGroup;
        List<ItemOptionList> itemOptions;
        List list = SequencesKt.toList(SequencesKt.flattenSequenceOfIterable(SequencesKt.map(SequencesKt.flattenSequenceOfIterable(SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(product.getItems()), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.b0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ProductDetailViewModel.optionPriceAdjustmentSumNewMap$lambda$0((Item) obj));
            }
        }), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.c0
            public final Object invoke(Object obj) {
                return ProductDetailViewModel.optionPriceAdjustmentSumNewMap$lambda$1((Item) obj);
            }
        })), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.d0
            public final Object invoke(Object obj) {
                return ProductDetailViewModel.optionPriceAdjustmentSumNewMap$lambda$2((ItemOptionGroup) obj);
            }
        })));
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, LinkedHashMap<String, List<String>>>> it = selectionMap.entrySet().iterator();
        while (it.hasNext()) {
            LinkedHashMap<String, List<String>> value = it.next().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry<String, List<String>> entry : value.entrySet()) {
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((ItemOptionList) next).getItemOptionId(), entry.getKey()));
                ItemOptionList itemOptionList = (ItemOptionList) next;
                if (itemOptionList != null) {
                    double unitPriceAdjustment2 = itemOptionList.getUnitPriceAdjustment();
                    List<ItemOptionGroup> itemOptionGroups = itemOptionList.getItemOptionGroups();
                    if (itemOptionGroups == null || (itemOptionGroup = (ItemOptionGroup) CollectionsKt.firstOrNull(itemOptionGroups)) == null || (itemOptions = itemOptionGroup.getItemOptions()) == null) {
                        unitPriceAdjustment = 0.0d;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : itemOptions) {
                            ItemOptionList itemOptionList2 = (ItemOptionList) obj;
                            List<String> value2 = entry.getValue();
                            if (!(value2 instanceof Collection) || !value2.isEmpty()) {
                                Iterator<T> it3 = value2.iterator();
                                while (it3.hasNext()) {
                                    if (Intrinsics.areEqual((String) it3.next(), itemOptionList2.getItemOptionId())) {
                                        arrayList3.add(obj);
                                        break;
                                    }
                                }
                            }
                        }
                        Iterator it4 = arrayList3.iterator();
                        unitPriceAdjustment = 0.0d;
                        while (it4.hasNext()) {
                            unitPriceAdjustment += ((ItemOptionList) it4.next()).getUnitPriceAdjustment();
                        }
                    }
                    d = unitPriceAdjustment + unitPriceAdjustment2;
                } else {
                    d = 0.0d;
                }
                arrayList2.add(Double.valueOf(d));
            }
            arrayList.add(arrayList2);
        }
        return CollectionsKt.sumOfDouble(CollectionsKt.flatten(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean optionPriceAdjustmentSumNewMap$lambda$0(Item item) {
        Intrinsics.checkNotNullParameter(item, "it");
        List<ItemOptionGroup> itemOptionGroups = item.getItemOptionGroups();
        return itemOptionGroups != null && (itemOptionGroups.isEmpty() ^ true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List optionPriceAdjustmentSumNewMap$lambda$1(Item item) {
        Intrinsics.checkNotNullParameter(item, "it");
        return item.getItemOptionGroups();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List optionPriceAdjustmentSumNewMap$lambda$2(ItemOptionGroup itemOptionGroup) {
        Intrinsics.checkNotNullParameter(itemOptionGroup, "it");
        return itemOptionGroup.getItemOptions();
    }

    public static /* synthetic */ void refresh$default(ProductDetailViewModel productDetailViewModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        productDetailViewModel.refresh(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackDPAPageEvent(HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, boolean isUpdateItem) {
        AnalyticsPageHelper.INSTANCE.trackDPADetailPageEvent(this.analyticsTracker, product, listingId, uiConfig, isUpdateItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackPageEvent(HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, boolean isUpdateItem) {
        AnalyticsPageHelper.INSTANCE.trackProductDetailPageEvent(this.analyticsTracker, product, listingId, uiConfig, isUpdateItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackTimeboundDPAPageEvent(HKDLProductCatalog product, String listingId, OnePlatformUiConfig uiConfig, boolean isUpdateItem, List<ProductTimeslotGroup> timeslotGroupList, String errorMessage) {
        AnalyticsPageHelper.INSTANCE.trackTimeboundDPAProductDetailPageEvent(this.analyticsTracker, product, listingId, uiConfig, isUpdateItem, timeslotGroupList, errorMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:66:0x0154  */
    public final void updatePickerCustomLabel(String pickerId) {
        HKDLProductCatalog hKDLProductCatalog;
        List<Item> items;
        Object next;
        List<ItemOptionList> itemOptions;
        Object next2;
        ArrayList arrayList;
        List<ItemOptionGroup> itemOptionGroups;
        LinkedHashMap linkedHashMap = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
        if (linkedHashMap == null || (hKDLProductCatalog = (HKDLProductCatalog) this._product.getValue()) == null || (items = hKDLProductCatalog.getItems()) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            List<ItemOptionGroup> itemOptionGroups2 = ((Item) it.next()).getItemOptionGroups();
            if (itemOptionGroups2 != null) {
                arrayList2.add(itemOptionGroups2);
            }
        }
        List listFlatten = CollectionsKt.flatten(arrayList2);
        if (listFlatten != null) {
            Iterator it2 = listFlatten.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((ItemOptionGroup) next).getItemOptionGroupId(), pickerId));
            ItemOptionGroup itemOptionGroup = (ItemOptionGroup) next;
            if (itemOptionGroup == null || (itemOptions = itemOptionGroup.getItemOptions()) == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Iterator<T> it3 = itemOptions.iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!Intrinsics.areEqual(entry.getKey(), ((ItemOptionList) next2).getItemOptionId()));
                ItemOptionList itemOptionList = (ItemOptionList) next2;
                if (itemOptionList == null || (itemOptionGroups = itemOptionList.getItemOptionGroups()) == null) {
                    arrayList = null;
                } else {
                    List<ItemOptionGroup> list = itemOptionGroups;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(((ItemOptionGroup) it4.next()).getItemOptions());
                    }
                    List listFlatten2 = CollectionsKt.flatten(arrayList4);
                    if (listFlatten2 != null) {
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj : listFlatten2) {
                            ItemOptionList itemOptionList2 = (ItemOptionList) obj;
                            Iterable iterable = (Iterable) entry.getValue();
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                Iterator it5 = iterable.iterator();
                                while (it5.hasNext()) {
                                    if (Intrinsics.areEqual(itemOptionList2.getItemOptionId(), (String) it5.next())) {
                                        arrayList5.add(obj);
                                        break;
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                        Iterator it6 = arrayList5.iterator();
                        while (it6.hasNext()) {
                            arrayList.add(((ItemOptionList) it6.next()).getItemOptionName());
                        }
                    } else {
                        arrayList = null;
                    }
                }
                if (arrayList != null) {
                    arrayList3.add(arrayList);
                }
            }
            List listFlatten3 = CollectionsKt.flatten(arrayList3);
            String str = listFlatten3.isEmpty() ? null : ViewKt.localize(this.applicationContext, "page_item_detail.btn.customize.text") + ": " + CollectionsKt.joinToString$default(listFlatten3, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            ln0.d0<List<OptionPickerComposeDisplayModel>> d0Var = this._optionPickerComposeList;
            List<OptionPickerComposeDisplayModel> mutableList = CollectionsKt.toMutableList((Collection) d0Var.getValue());
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(mutableList, 10));
            for (OptionPickerComposeDisplayModel optionPickerComposeDisplayModel : mutableList) {
                if (Intrinsics.areEqual(optionPickerComposeDisplayModel.getId(), pickerId)) {
                    optionPickerComposeDisplayModel = OptionPickerComposeDisplayModel.copy-c29r_Yw$default(optionPickerComposeDisplayModel, (String) null, false, 0, (String) null, (String) null, (String) null, 0, 0, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, str, 0L, (k3.d0) null, BitmapDescriptorFactory.HUE_RED, false, (List) null, (OptionPickerAccessibility) null, 520191, (Object) null);
                }
                arrayList6.add(optionPickerComposeDisplayModel);
            }
            d0Var.setValue(arrayList6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean validatePickerRequiredItems() {
        Object next;
        ItemOptionGroupDetail itemOptionGroupDetail;
        boolean z;
        List<ItemOptionList> itemOptions;
        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) this._product.getValue();
        boolean z2 = false;
        if (hKDLProductCatalog == null) {
            return false;
        }
        Sequence sequenceFlattenSequenceOfIterable = SequencesKt.flattenSequenceOfIterable(SequencesKt.mapNotNull(CollectionsKt.asSequence(hKDLProductCatalog.getItems()), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.h0
            public final Object invoke(Object obj) {
                return ProductDetailViewModel.validatePickerRequiredItems$lambda$0((Item) obj);
            }
        }));
        Map map = (Map) this._optionSelectionIdMap.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!((LinkedHashMap) entry.getValue()).isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ln0.d0<List<OptionPickerComposeDisplayModel>> d0Var = this._optionPickerComposeList;
        List mutableList = CollectionsKt.toMutableList((Collection) d0Var.getValue());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(mutableList, 10));
        Iterator it = mutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            OptionPickerComposeDisplayModel optionPickerComposeDisplayModel = (OptionPickerComposeDisplayModel) it.next();
            Iterator it2 = sequenceFlattenSequenceOfIterable.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((ItemOptionGroup) next).getItemOptionGroupId(), optionPickerComposeDisplayModel.getId()));
            ItemOptionGroup itemOptionGroup = (ItemOptionGroup) next;
            int minSelection = HKDLProductCatalogKt.isDPAShowAndContainsTimeslot(hKDLProductCatalog.getProductDetail()) ? 1 : (itemOptionGroup == null || (itemOptionGroupDetail = itemOptionGroup.getItemOptionGroupDetail()) == null) ? 0 : itemOptionGroupDetail.getMinSelection();
            if (linkedHashMap.isEmpty()) {
                z = false;
                break;
            }
            Iterator it3 = linkedHashMap.entrySet().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z = false;
                    break;
                }
                if (Intrinsics.areEqual(((Map.Entry) it3.next()).getKey(), optionPickerComposeDisplayModel.getId())) {
                    z = true;
                    break;
                }
            }
            arrayList.add(((minSelection <= 0 || z) && !((itemOptionGroup == null || (itemOptions = itemOptionGroup.getItemOptions()) == null || !itemOptions.isEmpty()) ? false : true)) ? OptionPickerComposeDisplayModel.copy-c29r_Yw$default(optionPickerComposeDisplayModel, (String) null, false, 0, (String) null, (String) null, (String) null, 0, 0, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (String) null, 0L, (k3.d0) null, BitmapDescriptorFactory.HUE_RED, false, (List) null, (OptionPickerAccessibility) null, 524285, (Object) null) : OptionPickerComposeDisplayModel.copy-c29r_Yw$default(optionPickerComposeDisplayModel, (String) null, true, 0, (String) null, (String) null, (String) null, 0, 0, BitmapDescriptorFactory.HUE_RED, 0, 0, Integer.valueOf(R.drawable.icon_alert), ViewKt.localize(this.applicationContext, "page_detail.label.required.text"), 0L, (k3.d0) null, BitmapDescriptorFactory.HUE_RED, false, (List) null, (OptionPickerAccessibility) null, 518141, (Object) null));
        }
        d0Var.setValue(arrayList);
        Iterable iterable = (Iterable) this._optionPickerComposeList.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it4 = iterable.iterator();
            while (it4.hasNext()) {
                if (((OptionPickerComposeDisplayModel) it4.next()).isError()) {
                    z2 = true;
                    break;
                }
            }
        }
        return !z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List validatePickerRequiredItems$lambda$0(Item item) {
        Intrinsics.checkNotNullParameter(item, "it");
        return item.getItemOptionGroups();
    }

    public final void addToBasket(boolean isBuyNow) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02761(isBuyNow, null), 3, (Object) null);
    }

    public final StateFlow<Pair<CharSequence, String>> getAddToBasket() {
        return this.addToBasket;
    }

    public final StateFlow<HyperionButton.b> getAddToBasketStyleType() {
        return this.addToBasketStyleType;
    }

    public final StateFlow<List<AdditionalInformationDisplayModel>> getAdditionalInformationContentList() {
        return this.additionalInformationContentList;
    }

    public final StateFlow<CharSequence> getAdditionalInformationTitle() {
        return this.additionalInformationTitle;
    }

    public final StateFlow<AllergenDisplayModel> getAllergenDisplayModel() {
        return this.allergenDisplayModel;
    }

    public final StateFlow<CharSequence> getBuyNow() {
        return this.buyNow;
    }

    public final ln0.i<CharSequence> getContent() {
        return this.content;
    }

    public final StateFlow<EmptyStatus> getEmptyViewState() {
        return this.emptyViewState;
    }

    public final ln0.i<CharSequence> getHeaderSubtitle() {
        return this.headerSubtitle;
    }

    public final ln0.i<CharSequence> getHeaderSubtitleLabel() {
        return this.headerSubtitleLabel;
    }

    public final StateFlow<CharSequence> getHeaderTitle() {
        return this.headerTitle;
    }

    public final ln0.i<List<String>> getImageUrlList() {
        return this.imageUrlList;
    }

    public final ln0.i<CharSequence> getImportantNoteContent() {
        return this.importantNoteContent;
    }

    public final ln0.i<CharSequence> getImportantNoteTitle() {
        return this.importantNoteTitle;
    }

    public final ln0.i<CharSequence> getItemPrice() {
        return this.itemPrice;
    }

    public final StateFlow<LoadingState> getLoadingState() {
        return this.loadingState;
    }

    public final ln0.i<NoticeBarDisplayModel> getNoticeBar() {
        return this.noticeBar;
    }

    public final StateFlow<OptionDialogDisplayModel> getOptionDialogState() {
        return this.optionDialogState;
    }

    public final StateFlow<List<OptionPickerComposeDisplayModel>> getOptionPickerComposeList() {
        return this.optionPickerComposeList;
    }

    public final ln0.i<List<PoiInformationContainerDisplayModel>> getPoiInformationContainerDisplayModelList() {
        return this.poiInformationContainerDisplayModelList;
    }

    public final ln0.i<CharSequence> getPoiInformationContent() {
        return this.poiInformationContent;
    }

    public final StateFlow<Pair<CharSequence, String>> getPoiInformationRemarks() {
        return this.poiInformationRemarks;
    }

    public final StateFlow<Pair<CharSequence, String>> getPoiInformationTitle() {
        return this.poiInformationTitle;
    }

    public final ProductViewModel getProductViewModel() {
        return this.productViewModel;
    }

    public final StateFlow<SelectQuantityDisplayModel> getQuantityDisplayModel() {
        return this.quantityDisplayModel;
    }

    public final ln0.i<Boolean> getRouteBack() {
        return this.routeBack;
    }

    public final ln0.i<String> getRouteToCheckOut() {
        return this.routeToCheckOut;
    }

    public final ln0.i<String> getRouteToExternalLinkEvent() {
        return ln0.k.W(this._routeToExternalLinkUrlEvent);
    }

    public final ln0.i<String> getRouteToNewActivityEvent() {
        return ln0.k.W(this._routeToNewActivityByUrlEvent);
    }

    public final ln0.i<au.x> getRouteToPoiEntityPageEvent() {
        return ln0.k.W(this._routeToPoiEntityPageEvent);
    }

    public final ln0.i<Pair<ProductInformationSummaryContainerDisplayModel, List<ProductInformationSummaryItemDisplayModel>>> getRouteToShowtimePageEvent() {
        return ln0.k.W(this._routeToShowtimePageEvent);
    }

    public final ln0.i<Pair<String, String>> getRouteToTextInstructionPageEvent() {
        return ln0.k.W(this._routeToTextInstructionPageEvent);
    }

    public final ln0.i<String> getRouteToViewLocationEvent() {
        return ln0.k.W(this._routeToViewLocationEvent);
    }

    public final ln0.i<Unit> getShowFullBasketDialog() {
        return this.showFullBasketDialog;
    }

    public final ln0.i<Integer> getShowFullProductDialog() {
        return this.showFullProductDialog;
    }

    public final ln0.i<List<TextIconButtonDisplayModel>> getTextIconButtonList() {
        return this.textIconButtonList;
    }

    public final StateFlow<TimeBoundDpaDisplayModel> getTimeBoundDpaDisplayModel() {
        return this.timeBoundDpaDisplayModel;
    }

    public final ln0.i<CharSequence> getViewLocationLabel() {
        return this.viewLocationLabel;
    }

    public final StateFlow<Boolean> isAddToBasketEnable() {
        return this.isAddToBasketEnable;
    }

    public final StateFlow<Boolean> isBuyNowEnable() {
        return this.isBuyNowEnable;
    }

    public final boolean isValidTimeBoundDPAList(List<ProductTimeslotGroup> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ProductTimeslotGroup> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProductTimeslotGroup) it.next()).getTimeslotList());
        }
        List listFlatten = CollectionsKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listFlatten) {
            ProductTimeslot productTimeslot = (ProductTimeslot) obj;
            if (productTimeslot.getFrom() != null && productTimeslot.getTo() != null) {
                arrayList2.add(obj);
            }
        }
        return !CollectionsKt.toList(arrayList2).isEmpty();
    }

    public final void onClickOptionButtonCompose(String pickerId, String optionId) {
        Intrinsics.checkNotNullParameter(pickerId, "pickerId");
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02771(pickerId, optionId, null), 3, (Object) null);
    }

    public final void onClickOptionCompose(String pickerId, String optionId) {
        ArrayList arrayList;
        Object next;
        String str;
        OptionPickerItemDisplayModel optionPickerItemDisplayModel;
        List arrayList2;
        LinkedHashMap linkedHashMap;
        Set setEntrySet;
        Map.Entry entry;
        LinkedHashMap linkedHashMap2;
        ItemOptionGroupDetail itemOptionGroupDetail;
        Set setKeySet;
        Set setKeySet2;
        Object next2;
        StateFlow<AvailabilityData> availability;
        Set setKeySet3;
        Intrinsics.checkNotNullParameter(pickerId, "pickerId");
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) this._product.getValue();
        if (hKDLProductCatalog == null) {
            return;
        }
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
        Object obj = null;
        if (linkedHashMap3 == null || (setKeySet3 = linkedHashMap3.keySet()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj2 : setKeySet3) {
                String str2 = (String) obj2;
                Intrinsics.checkNotNull(str2);
                if (str2.length() > 0) {
                    arrayList.add(obj2);
                }
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        Iterator it = SequencesKt.flattenSequenceOfIterable(SequencesKt.mapNotNull(CollectionsKt.asSequence(hKDLProductCatalog.getItems()), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.f0
            public final Object invoke(Object obj3) {
                return ProductDetailViewModel.onClickOptionCompose$lambda$1((Item) obj3);
            }
        })).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ItemOptionGroup) next).getItemOptionGroupId(), pickerId));
        ItemOptionGroup itemOptionGroup = (ItemOptionGroup) next;
        ProductDetailUseCase productDetailUseCase = this.commerceResourceManager.getProductDetailUseCase();
        ProductViewModel productViewModel = this.productViewModel;
        String level2DefaultSelectionId = productDetailUseCase.getLevel2DefaultSelectionId(itemOptionGroup, optionId, (productViewModel == null || (availability = productViewModel.getAvailability()) == null) ? null : (AvailabilityData) availability.getValue());
        LinkedHashMap linkedHashMap4 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
        if (linkedHashMap4 == null || (setKeySet2 = linkedHashMap4.keySet()) == null) {
            str = null;
        } else {
            Iterator it2 = setKeySet2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual((String) next2, optionId));
            str = (String) next2;
        }
        boolean z = str != null;
        LinkedHashMap linkedHashMap5 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
        if (linkedHashMap5 != null && (setKeySet = linkedHashMap5.keySet()) != null) {
            for (Object obj3 : setKeySet) {
                if (Intrinsics.areEqual((String) obj3, optionId)) {
                    obj = obj3;
                    break;
                }
            }
        }
        boolean z2 = size >= ((itemOptionGroup == null || (itemOptionGroupDetail = itemOptionGroup.getItemOptionGroupDetail()) == null) ? 1 : itemOptionGroupDetail.getMaxSelection());
        if (((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId) == null) {
            ((Map) this._optionSelectionIdMap.getValue()).put(pickerId, MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(optionId, ya.m.b(level2DefaultSelectionId) ? CollectionsKt.mutableListOf(new String[]{level2DefaultSelectionId}) : new ArrayList())}));
        } else if (z) {
            LinkedHashMap linkedHashMap6 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
            if (linkedHashMap6 != null) {
            }
        } else {
            if (z2 && (linkedHashMap = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId)) != null && (setEntrySet = linkedHashMap.entrySet()) != null && (entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet)) != null && (linkedHashMap2 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId)) != null) {
            }
            LinkedHashMap linkedHashMap7 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
            if (linkedHashMap7 == null || (arrayList2 = (List) linkedHashMap7.get(optionId)) == null) {
                arrayList2 = new ArrayList();
            }
            if (ya.m.b(level2DefaultSelectionId)) {
                arrayList2.add(level2DefaultSelectionId);
            }
            LinkedHashMap linkedHashMap8 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
            if (linkedHashMap8 != null) {
            }
        }
        ln0.d0<List<OptionPickerComposeDisplayModel>> d0Var = this._optionPickerComposeList;
        List<OptionPickerComposeDisplayModel> mutableList = CollectionsKt.toMutableList((Collection) d0Var.getValue());
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(mutableList, 10));
        for (OptionPickerComposeDisplayModel optionPickerComposeDisplayModel : mutableList) {
            if (Intrinsics.areEqual(optionPickerComposeDisplayModel.getId(), pickerId)) {
                List<OptionPickerItemDisplayModel> listOfOptionItem = optionPickerComposeDisplayModel.getListOfOptionItem();
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOfOptionItem, 10));
                for (OptionPickerItemDisplayModel optionPickerItemDisplayModel2 : listOfOptionItem) {
                    LinkedHashMap linkedHashMap9 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
                    if (linkedHashMap9 != null && !linkedHashMap9.isEmpty()) {
                        Iterator it3 = linkedHashMap9.entrySet().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (Intrinsics.areEqual(((Map.Entry) it3.next()).getKey(), optionPickerItemDisplayModel2.getId())) {
                                    optionPickerItemDisplayModel = OptionPickerItemDisplayModel.copy-gm-oKFY$default(optionPickerItemDisplayModel2, (String) null, true, (String) null, 0, BitmapDescriptorFactory.HUE_RED, (String) null, 0, (Integer) null, (Integer) null, (String) null, (Integer) null, (Object) null, (OptionPickerItemAccessibility) null, 0, 0, (Integer) null, (CharSequence) null, (Integer) null, 0, 0, false, 2097149, (Object) null);
                                    break;
                                }
                            } else {
                                optionPickerItemDisplayModel = OptionPickerItemDisplayModel.copy-gm-oKFY$default(optionPickerItemDisplayModel2, (String) null, false, (String) null, 0, BitmapDescriptorFactory.HUE_RED, (String) null, 0, (Integer) null, (Integer) null, (String) null, (Integer) null, (Object) null, (OptionPickerItemAccessibility) null, 0, 0, (Integer) null, (CharSequence) null, (Integer) null, 0, 0, false, 2097149, (Object) null);
                                break;
                                break;
                            }
                        }
                    } else {
                        optionPickerItemDisplayModel = OptionPickerItemDisplayModel.copy-gm-oKFY$default(optionPickerItemDisplayModel2, (String) null, false, (String) null, 0, BitmapDescriptorFactory.HUE_RED, (String) null, 0, (Integer) null, (Integer) null, (String) null, (Integer) null, (Object) null, (OptionPickerItemAccessibility) null, 0, 0, (Integer) null, (CharSequence) null, (Integer) null, 0, 0, false, 2097149, (Object) null);
                        break;
                    }
                    arrayList4.add(optionPickerItemDisplayModel);
                }
                optionPickerComposeDisplayModel = OptionPickerComposeDisplayModel.copy-c29r_Yw$default(optionPickerComposeDisplayModel, (String) null, false, 0, (String) null, (String) null, (String) null, 0, 0, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (String) null, 0L, (k3.d0) null, BitmapDescriptorFactory.HUE_RED, false, arrayList4, (OptionPickerAccessibility) null, 387069, (Object) null);
            }
            arrayList3.add(optionPickerComposeDisplayModel);
        }
        d0Var.setValue(arrayList3);
        if (HKDLProductCatalogKt.isDPAShowAndContainsTimeslot(hKDLProductCatalog.getProductDetail())) {
            return;
        }
        updatePickerCustomLabel(pickerId);
    }

    public final void onClickOptionDialogConfirmCompose(String pickerId, String dialogId) {
        Intrinsics.checkNotNullParameter(pickerId, "pickerId");
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        OptionDialogDisplayModel optionDialogDisplayModel = (OptionDialogDisplayModel) this._optionDialogState.getValue();
        if (optionDialogDisplayModel == null) {
            return;
        }
        List optionItemList = optionDialogDisplayModel.getOptionItemList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : optionItemList) {
            if (((OptionDialogItemDisplayModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((OptionDialogItemDisplayModel) it.next()).getId());
        }
        List mutableList = CollectionsKt.toMutableList(arrayList2);
        LinkedHashMap linkedHashMap = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
        if (linkedHashMap != null) {
            linkedHashMap.put(dialogId, mutableList);
        } else {
            ((Map) this._optionSelectionIdMap.getValue()).put(pickerId, MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(dialogId, mutableList)}));
        }
        this._optionDialogState.setValue(OptionDialogDisplayModel.copy$default(optionDialogDisplayModel, false, (String) null, (String) null, (String) null, (String) null, (List) null, (OptionDialogAccessibility) null, 126, (Object) null));
        updatePickerCustomLabel(pickerId);
    }

    public final void onClickOptionDialogOptionCompose(String pickerId, String dialogId, String id) {
        ArrayList arrayList;
        List<Item> items;
        Sequence sequenceAsSequence;
        Sequence sequenceMapNotNull;
        Sequence sequenceFlattenSequenceOfIterable;
        Object next;
        List<ItemOptionList> itemOptions;
        Object next2;
        List<ItemOptionGroup> itemOptionGroups;
        ItemOptionGroup itemOptionGroup;
        ItemOptionGroupDetail itemOptionGroupDetail;
        String str;
        List list;
        String str2;
        List list2;
        Object next3;
        List list3;
        LinkedHashMap linkedHashMap;
        List list4;
        List list5;
        List list6;
        Object next4;
        List list7;
        Intrinsics.checkNotNullParameter(pickerId, "pickerId");
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        OptionDialogDisplayModel optionDialogDisplayModel = (OptionDialogDisplayModel) this._optionDialogState.getValue();
        if (optionDialogDisplayModel == null) {
            return;
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
        if (linkedHashMap2 == null || (list7 = (List) linkedHashMap2.get(dialogId)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : list7) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
        }
        int size = arrayList != null ? arrayList.size() : 0;
        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) this._product.getValue();
        if (hKDLProductCatalog == null || (items = hKDLProductCatalog.getItems()) == null || (sequenceAsSequence = CollectionsKt.asSequence(items)) == null || (sequenceMapNotNull = SequencesKt.mapNotNull(sequenceAsSequence, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.e0
            public final Object invoke(Object obj2) {
                return ProductDetailViewModel.onClickOptionDialogOptionCompose$lambda$1((Item) obj2);
            }
        })) == null || (sequenceFlattenSequenceOfIterable = SequencesKt.flattenSequenceOfIterable(sequenceMapNotNull)) == null) {
            return;
        }
        Iterator it = sequenceFlattenSequenceOfIterable.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ItemOptionGroup) next).getItemOptionGroupId(), pickerId));
        ItemOptionGroup itemOptionGroup2 = (ItemOptionGroup) next;
        if (itemOptionGroup2 == null || (itemOptions = itemOptionGroup2.getItemOptions()) == null) {
            return;
        }
        Iterator<T> it2 = itemOptions.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.areEqual(((ItemOptionList) next2).getItemOptionId(), dialogId));
        ItemOptionList itemOptionList = (ItemOptionList) next2;
        if (itemOptionList == null || (itemOptionGroups = itemOptionList.getItemOptionGroups()) == null || (itemOptionGroup = (ItemOptionGroup) CollectionsKt.firstOrNull(itemOptionGroups)) == null || (itemOptionGroupDetail = itemOptionGroup.getItemOptionGroupDetail()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
        if (linkedHashMap3 == null || (list6 = (List) linkedHashMap3.get(dialogId)) == null) {
            str = null;
        } else {
            Iterator it3 = list6.iterator();
            do {
                if (!it3.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it3.next();
            } while (!Intrinsics.areEqual((String) next4, id));
            str = (String) next4;
        }
        boolean z = str != null;
        boolean z2 = size >= itemOptionGroupDetail.getMaxSelection();
        boolean z3 = (arrayList != null ? arrayList.size() : 0) > itemOptionGroupDetail.getMinSelection();
        LinkedHashMap linkedHashMap4 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
        if ((linkedHashMap4 != null ? (List) linkedHashMap4.get(dialogId) : null) == null) {
            LinkedHashMap linkedHashMap5 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
            if (linkedHashMap5 != null && (list = (List) linkedHashMap5.get(dialogId)) != null) {
                list.add(id);
            }
        } else if (z && z3) {
            LinkedHashMap linkedHashMap6 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
            if (linkedHashMap6 != null && (list5 = (List) linkedHashMap6.get(dialogId)) != null) {
                list5.remove(id);
            }
        } else {
            if (z2 && (linkedHashMap = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId)) != null && (list4 = (List) linkedHashMap.get(dialogId)) != null) {
            }
            LinkedHashMap linkedHashMap7 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
            if (linkedHashMap7 != null && (list3 = (List) linkedHashMap7.get(dialogId)) != null) {
                list3.add(id);
            }
        }
        ln0.d0<OptionDialogDisplayModel> d0Var = this._optionDialogState;
        List<OptionDialogItemDisplayModel> mutableList = CollectionsKt.toMutableList(optionDialogDisplayModel.getOptionItemList());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(mutableList, 10));
        for (OptionDialogItemDisplayModel optionDialogItemDisplayModel : mutableList) {
            LinkedHashMap linkedHashMap8 = (LinkedHashMap) ((LinkedHashMap) this._optionSelectionIdMap.getValue()).get(pickerId);
            if (linkedHashMap8 == null || (list2 = (List) linkedHashMap8.get(dialogId)) == null) {
                str2 = null;
            } else {
                Iterator it4 = list2.iterator();
                do {
                    if (!it4.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it4.next();
                } while (!Intrinsics.areEqual((String) next3, optionDialogItemDisplayModel.getId()));
                str2 = (String) next3;
            }
            arrayList2.add(str2 != null ? OptionDialogItemDisplayModel.copy$default(optionDialogItemDisplayModel, (String) null, (String) null, (String) null, true, (OptionDialogItemAccessibility) null, 23, (Object) null) : OptionDialogItemDisplayModel.copy$default(optionDialogItemDisplayModel, (String) null, (String) null, (String) null, false, (OptionDialogItemAccessibility) null, 23, (Object) null));
        }
        d0Var.setValue(OptionDialogDisplayModel.copy$default(optionDialogDisplayModel, false, (String) null, (String) null, (String) null, (String) null, arrayList2, (OptionDialogAccessibility) null, 95, (Object) null));
    }

    public final void onClickPoiInfoItem(String id) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02781(id, null), 3, (Object) null);
    }

    public final void onQuantityUpdate(int quantity) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02791(quantity, null), 3, (Object) null);
    }

    public final void onTextIconButtonClick(String id) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02801(id, this, null), 3, (Object) null);
    }

    public final void onViewLocationClick() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02811(null), 3, (Object) null);
    }

    public final void refresh(String productId, String listingsId, String basketIds) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02821(listingsId, productId, basketIds, null), 3, (Object) null);
    }

    public final void setHeaderTitle(StateFlow<? extends CharSequence> stateFlow) {
        this.headerTitle = stateFlow;
    }

    public final void setProductViewModel(ProductViewModel productViewModel) {
        this.productViewModel = productViewModel;
    }

    public final void updateBasketSection(String listingsId, HKDLProductCatalog product) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(product, "product");
        boolean z = false;
        boolean z2 = HKDLProductCatalogKt.isTimeBoundDPA(product.getProductDetail()) && !isValidTimeBoundDPAList((List) this._timeslotGroupList.getValue());
        int i = product.getMaxQtyAllowedPerOrder() >= 1 ? 1 : 0;
        this._quantity.setValue(Integer.valueOf(((List) this._basketIds.getValue()).isEmpty() ? i : ((List) this._basketIds.getValue()).size()));
        int iIntValue = z2 ? ((Number) this._quantity.getValue()).intValue() : product.getMaxQtyAllowedPerOrder();
        boolean z3 = this.commerceResourceManager.getProductBasketUseCase().count(listingsId) == 0 && ((List) this._basketIds.getValue()).isEmpty();
        boolean zAreEqual = Intrinsics.areEqual(product.getAvailableForSale(), Boolean.FALSE);
        this._isBuyNowEnable.setValue(Boolean.valueOf((z2 || zAreEqual) ? false : true));
        this._buyNow.setValue(z3 ? ViewKt.localize(this.applicationContext, "sticky_summary.btn.buynow.text") : null);
        ln0.d0<Boolean> d0Var = this._isAddToBasketEnable;
        if (!z2 && !zAreEqual) {
            z = true;
        }
        d0Var.setValue(Boolean.valueOf(z));
        this._quantityDisplayModel.setValue(new SelectQuantityDisplayModel((String) null, AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY_BTN_ADD.getValue(), AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY_BTN_MINUS.getValue(), AutomationID.GENERAL_CON_PRODUCT_DETAIL_PRICE_SUMMARY_LBL_QUANTITY.getValue(), ((Number) this._quantity.getValue()).intValue(), i, !zAreEqual ? iIntValue : i, R.dimen.select_quantity_container_large, R.dimen.select_quantity_button_large, 0, 513, (DefaultConstructorMarker) null));
    }

    public final void updateTimeBoundDpaSection(ProductDetail productDetail) {
        String time$default;
        TimeBoundDpaDisplayModel timeBoundDpaDisplayModel;
        Date to;
        String time$default2;
        Date from;
        List<ProductTimeslot> timeslotList;
        Intrinsics.checkNotNullParameter(productDetail, "productDetail");
        ProductTimeslot productTimeslot = null;
        if (!HKDLProductCatalogKt.isTimeBoundDPA(productDetail)) {
            this._timeBoundDpaDisplayModel.setValue((Object) null);
            return;
        }
        boolean zIsValidTimeBoundDPAList = isValidTimeBoundDPAList((List) this._timeslotGroupList.getValue());
        ProductTimeslotGroup productTimeslotGroup = (ProductTimeslotGroup) CollectionsKt.firstOrNull((List) this._timeslotGroupList.getValue());
        if (productTimeslotGroup != null && (timeslotList = productTimeslotGroup.getTimeslotList()) != null) {
            productTimeslot = (ProductTimeslot) CollectionsKt.firstOrNull(timeslotList);
        }
        String str = C4Constants.LogDomain.DEFAULT;
        if (productTimeslot == null || (from = productTimeslot.getFrom()) == null || (time$default = DateTimeUtils.formatTime$default(DateTimeUtils.INSTANCE, from, null, null, null, 14, null)) == null) {
            time$default = C4Constants.LogDomain.DEFAULT;
        }
        if (productTimeslot != null && (to = productTimeslot.getTo()) != null && (time$default2 = DateTimeUtils.formatTime$default(DateTimeUtils.INSTANCE, to, null, null, null, 14, null)) != null) {
            str = time$default2;
        }
        ln0.d0<TimeBoundDpaDisplayModel> d0Var = this._timeBoundDpaDisplayModel;
        if (zIsValidTimeBoundDPAList) {
            timeBoundDpaDisplayModel = new TimeBoundDpaDisplayModel(this.commerceResourceManager.getTranslationUseCase().localize("store_detail.label.available_timeslot.text"), time$default + " - " + str);
        } else {
            timeBoundDpaDisplayModel = new TimeBoundDpaDisplayModel(this.commerceResourceManager.getTranslationUseCase().localize("store_detail.label.available_timeslot.text"), this.commerceResourceManager.getTranslationUseCase().localize("store_detail.label.no_available_time.text"));
        }
        d0Var.setValue(timeBoundDpaDisplayModel);
    }
}
