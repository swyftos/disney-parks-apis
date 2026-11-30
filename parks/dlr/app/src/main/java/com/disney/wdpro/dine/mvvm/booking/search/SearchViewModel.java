package com.disney.wdpro.dine.mvvm.booking.search;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.di.DineBookingModule;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.model.DineAvailabilityPresenter;
import com.disney.wdpro.dine.model.DineBookingSearchResult;
import com.disney.wdpro.dine.model.DineSearchCalendarPresenter;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.model.DiningAvailabilitySearchCriteria;
import com.disney.wdpro.dine.model.MealPeriodDineTime;
import com.disney.wdpro.dine.model.NowDineTime;
import com.disney.wdpro.dine.mvvm.booking.adapter.KTimeSliderItem;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderState;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.model.CalendarExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.TimeExtensionsUtil;
import com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailModel;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManagerImpl;
import com.disney.wdpro.dine.service.manager.SearchCalendarInfo;
import com.disney.wdpro.dine.service.manager.SearchRestaurantDates;
import com.disney.wdpro.dine.service.manager.cms.GlobalResourceManager;
import com.disney.wdpro.dine.service.manager.error.BookingApiErrorType;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.service.manager.error.ErrorMessage;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.DiningTimesHelper;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.service.business.dining.DiningApiClientImpl;
import com.disney.wdpro.service.model.dining.ResortReservation;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningOffer;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.google.common.base.y;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u009d\u00022\u00020\u0001:\u0002\u009d\u0002B\u008b\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020)2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020)H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020)H\u0002¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020$H\u0002¢\u0006\u0004\b3\u0010&J\u001f\u00109\u001a\u0002082\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020;2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020)2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010H\u001a\u00020G2\b\u0010F\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020)H\u0002¢\u0006\u0004\bJ\u00101J\u000f\u0010K\u001a\u00020)H\u0002¢\u0006\u0004\bK\u00101J\u0019\u0010O\u001a\u00020N2\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bO\u0010PJ!\u0010S\u001a\u00020)2\b\u0010Q\u001a\u0004\u0018\u00010L2\u0006\u0010R\u001a\u00020,H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020)H\u0002¢\u0006\u0004\bU\u00101J#\u0010Y\u001a\b\u0012\u0004\u0012\u00020'0V2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020W0VH\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020'2\u0006\u0010[\u001a\u00020WH\u0002¢\u0006\u0004\b\\\u0010]J)\u0010a\u001a\u0014\u0012\u0004\u0012\u00020_\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0V0^2\u0006\u0010[\u001a\u00020WH\u0002¢\u0006\u0004\ba\u0010bJ;\u0010d\u001a\u0014\u0012\u0004\u0012\u00020,\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0V0^2\u0018\u0010c\u001a\u0014\u0012\u0004\u0012\u00020_\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0V0^H\u0002¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020,H\u0002¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020,H\u0002¢\u0006\u0004\bh\u0010gJ\u001b\u0010i\u001a\u00020)2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bi\u0010jJ\u001b\u0010k\u001a\u00020)2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\bk\u0010+J\u0019\u0010n\u001a\u00020)2\b\u0010m\u001a\u0004\u0018\u00010lH\u0002¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020)H\u0002¢\u0006\u0004\bp\u00101J\u0017\u0010r\u001a\u00020)2\u0006\u0010m\u001a\u00020qH\u0002¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020)2\u0006\u0010m\u001a\u00020tH\u0002¢\u0006\u0004\bu\u0010vJ\u0080\u0001\u0010\u007f\u001a\u00020)2\u0006\u0010x\u001a\u00020w2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010w2\n\b\u0002\u0010z\u001a\u0004\u0018\u00010,2\u001a\b\u0002\u0010c\u001a\u0014\u0012\u0004\u0012\u00020_\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0V0^2\u001a\b\u0002\u0010{\u001a\u0014\u0012\u0004\u0012\u00020,\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0V0^2\n\b\u0002\u0010}\u001a\u0004\u0018\u00010|2\n\b\u0002\u0010~\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0013\u0010\u0081\u0001\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0005\b\u0081\u0001\u0010gJ\u0011\u0010\u0082\u0001\u001a\u00020)H\u0002¢\u0006\u0005\b\u0082\u0001\u00101J\u0015\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u00020$H\u0002¢\u0006\u0005\b\u0086\u0001\u0010&J\u0011\u0010\u0087\u0001\u001a\u00020$H\u0002¢\u0006\u0005\b\u0087\u0001\u0010&J\u0011\u0010\u0088\u0001\u001a\u00020$H\u0002¢\u0006\u0005\b\u0088\u0001\u0010&J\u001c\u0010\u008d\u0001\u001a\u00020)2\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0010¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001c\u0010\u008f\u0001\u001a\u00020)2\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0010¢\u0006\u0006\b\u008e\u0001\u0010\u008c\u0001J\u0011\u0010\u0090\u0001\u001a\u00020)H\u0016¢\u0006\u0005\b\u0090\u0001\u00101J\u0017\u0010\u0091\u0001\u001a\u00020)2\u0006\u0010(\u001a\u00020'¢\u0006\u0005\b\u0091\u0001\u0010+J\"\u0010\u0094\u0001\u001a\u00020)2\u0007\u0010\u0092\u0001\u001a\u00020$2\u0007\u0010\u0093\u0001\u001a\u00020$¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0085\u0001\u0010\u009d\u0001\u001a\u00020)2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010,2\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010,2\u000b\b\u0002\u0010\u0098\u0001\u001a\u0004\u0018\u00010,2\f\b\u0002\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u00012\u000b\b\u0002\u0010\u009b\u0001\u001a\u0004\u0018\u00010$2\u000b\b\u0002\u0010\u009c\u0001\u001a\u0004\u0018\u00010$2\u000b\b\u0002\u0010\u0092\u0001\u001a\u0004\u0018\u00010$2\u000b\b\u0002\u0010\u0093\u0001\u001a\u0004\u0018\u00010$¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u000f\u0010\u009f\u0001\u001a\u00020)¢\u0006\u0005\b\u009f\u0001\u00101J%\u0010¥\u0001\u001a\u00020)2\u0011\u0010¢\u0001\u001a\f\u0012\u0005\u0012\u00030¡\u0001\u0018\u00010 \u0001H\u0001¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0019\u0010§\u0001\u001a\u00020)2\u0007\u0010¦\u0001\u001a\u00020E¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0018\u0010ª\u0001\u001a\u00020)2\u0007\u0010©\u0001\u001a\u00020>¢\u0006\u0005\bª\u0001\u0010AJ\u001c\u0010\u00ad\u0001\u001a\u00020)2\b\u0010¬\u0001\u001a\u00030«\u0001H\u0007¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001a\u0010°\u0001\u001a\u00020)2\b\u0010¯\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001c\u0010³\u0001\u001a\u00020)2\b\u0010¬\u0001\u001a\u00030²\u0001H\u0007¢\u0006\u0006\b³\u0001\u0010´\u0001J\u000f\u0010µ\u0001\u001a\u00020)¢\u0006\u0005\bµ\u0001\u00101J\u001a\u0010¸\u0001\u001a\u00020)2\b\u0010·\u0001\u001a\u00030¶\u0001¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u000f\u0010º\u0001\u001a\u00020)¢\u0006\u0005\bº\u0001\u00101J\u000f\u0010»\u0001\u001a\u00020)¢\u0006\u0005\b»\u0001\u00101J\u000f\u0010¼\u0001\u001a\u00020)¢\u0006\u0005\b¼\u0001\u00101J\u001c\u0010¾\u0001\u001a\u00020)2\b\u0010¬\u0001\u001a\u00030½\u0001H\u0007¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u000f\u0010À\u0001\u001a\u00020)¢\u0006\u0005\bÀ\u0001\u00101JD\u0010Å\u0001\u001a\u00020)2\t\u0010Á\u0001\u001a\u0004\u0018\u00010_2\u0007\u0010Â\u0001\u001a\u00020`2\u0006\u0010(\u001a\u00020'2\r\u0010Ã\u0001\u001a\b\u0012\u0004\u0012\u00020'0V2\u0007\u0010Ä\u0001\u001a\u00020E¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001b\u0010È\u0001\u001a\u00020)2\t\u0010Ç\u0001\u001a\u0004\u0018\u00010E¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u001b\u0010Ë\u0001\u001a\u00020)2\b\u0010m\u001a\u0004\u0018\u00010lH\u0001¢\u0006\u0005\bÊ\u0001\u0010oJ!\u0010Ì\u0001\u001a\u00020)2\u0006\u0010(\u001a\u00020'2\u0007\u0010Ä\u0001\u001a\u00020E¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0019\u0010Ï\u0001\u001a\u00020)2\u0007\u0010Î\u0001\u001a\u00020$¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001c\u0010Ó\u0001\u001a\u00020$2\b\u0010-\u001a\u0004\u0018\u00010,H\u0001¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u000f\u0010Ô\u0001\u001a\u00020)¢\u0006\u0005\bÔ\u0001\u00101J\u0019\u0010Ö\u0001\u001a\u00020)2\u0007\u0010Õ\u0001\u001a\u00020$¢\u0006\u0006\bÖ\u0001\u0010Ð\u0001J\u0018\u0010Ì\u0001\u001a\u00020)2\u0006\u0010}\u001a\u00020|¢\u0006\u0006\bÌ\u0001\u0010×\u0001J\u0010\u0010Ø\u0001\u001a\u00020E¢\u0006\u0006\bØ\u0001\u0010Ù\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010Ú\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010Û\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010Ü\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010Ý\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010Þ\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010ß\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010à\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010á\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010â\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010ã\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010ä\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010å\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010æ\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010ç\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010è\u0001R'\u0010ë\u0001\u001a\n\u0012\u0005\u0012\u00030ê\u00010é\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bë\u0001\u0010ì\u0001\u001a\u0006\bí\u0001\u0010î\u0001R&\u0010ð\u0001\u001a\t\u0012\u0004\u0012\u00020,0ï\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001R'\u0010ö\u0001\u001a\n\u0012\u0005\u0012\u00030õ\u00010ô\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bö\u0001\u0010÷\u0001\u001a\u0006\bø\u0001\u0010ù\u0001R'\u0010û\u0001\u001a\n\u0012\u0005\u0012\u00030ú\u00010ô\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bû\u0001\u0010÷\u0001\u001a\u0006\bü\u0001\u0010ù\u0001R.\u0010þ\u0001\u001a\n\u0012\u0005\u0012\u00030ý\u00010ï\u00018\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\bþ\u0001\u0010ñ\u0001\u0012\u0005\b\u0080\u0002\u00101\u001a\u0006\bÿ\u0001\u0010ó\u0001R\u001e\u0010\u0082\u0002\u001a\t\u0012\u0004\u0012\u00020l0\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R!\u0010\u0084\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ý\u00010ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0002\u0010ñ\u0001R&\u0010\u0085\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¡\u00010 \u00010\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0083\u0002R\u0019\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b-\u0010\u0086\u0002R\u0019\u0010\u009b\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0087\u0002R\u0019\u0010\u009c\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0087\u0002R\u0019\u0010\u0088\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0087\u0002R\u0019\u0010\u0092\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0087\u0002R\u0019\u0010\u0093\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0087\u0002R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0086\u0002R\u0019\u0010\u0096\u0001\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0089\u0002R\u001c\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u008a\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R\u001c\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u008d\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R\u001b\u0010\u0090\u0002\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u001c\u0010\u0092\u0002\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001b\u0010\u0094\u0002\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R\u001c\u0010\u0096\u0002\u001a\u0005\u0018\u00010¶\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010\u0098\u0002R\u0019\u0010\u0099\u0002\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0099\u0002\u0010\u009a\u0002R\u001b\u0010\u009b\u0002\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u009c\u0002¨\u0006\u009e\u0002"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchViewModel;", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/BaseViewModel;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "dineBookingManager", "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;", "dineFacilityManager", "Lcom/disney/wdpro/facilityui/manager/n;", "syncFacilityManager", "Lcom/disney/wdpro/dine/mvvm/booking/search/resources/SearchResourceWrapper;", "resourceWrapper", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchNavigateActions;", "navigateActions", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "orderCreator", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "dineCrashHelper", "Lcom/disney/wdpro/dine/service/manager/cms/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "bookingErrorMessageHandler", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dine/service/manager/DineBookingManager;Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/dine/mvvm/booking/search/resources/SearchResourceWrapper;Lcom/disney/wdpro/dine/host/DineConfiguration;Lcom/disney/wdpro/dine/mvvm/booking/search/SearchNavigateActions;Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/util/DineCrashHelper;Lcom/disney/wdpro/dine/service/manager/cms/GlobalResourceManager;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;)V", "", "hasFilter", "()Z", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "selectedResult", "", "navigateToDinePackageAvailableTimes", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;)V", "", "facilityId", "navigateToDinnerShowLanding", "(Ljava/lang/String;)V", "loadFacility", "()V", "retrieveCalendarDays", "needsToQueue", "Lcom/disney/wdpro/dine/service/manager/SearchRestaurantDates;", "searchRestaurantDates", "Ljava/util/GregorianCalendar;", "endDate", "Lcom/disney/wdpro/support/calendar/configurations/c;", "createOpenClosedDiningCalendarConfig", "(Lcom/disney/wdpro/dine/service/manager/SearchRestaurantDates;Ljava/util/GregorianCalendar;)Lcom/disney/wdpro/support/calendar/configurations/c;", "Lcom/disney/wdpro/support/calendar/a;", "createBookDiningAdapter", "(Lcom/disney/wdpro/dine/service/manager/SearchRestaurantDates;)Lcom/disney/wdpro/support/calendar/a;", "Ljava/util/Calendar;", "calendar", "searchTimesBySelectedCalendar", "(Ljava/util/Calendar;)V", "Lcom/disney/wdpro/dine/mvvm/booking/search/FetchingAvailabilityInfo;", "getFetchingAvailabilityInfo", "()Lcom/disney/wdpro/dine/mvvm/booking/search/FetchingAvailabilityInfo;", "", "timeType", "Lcom/disney/wdpro/service/business/dining/DiningApiClientImpl$TimeType;", "mapToRequestTimeType", "(Ljava/lang/Integer;)Lcom/disney/wdpro/service/business/dining/DiningApiClientImpl$TimeType;", "searchAvailability", "searchForReservations", "", "eventThrowable", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "getErrorMessage", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "throwable", "methodName", "recordDineSearchErrorEvent", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "mapAndFillResultList", "", "Lcom/disney/wdpro/dine/model/DineBookingSearchResult;", "searchResultList", "mapToSearchResultCardModelList", "(Ljava/util/List;)Ljava/util/List;", "result", "mapToSearchResultCardModel", "(Lcom/disney/wdpro/dine/model/DineBookingSearchResult;)Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "mapAvailableTimes", "(Lcom/disney/wdpro/dine/model/DineBookingSearchResult;)Ljava/util/Map;", "searchResultTimeMap", "mapAvailableTimesByCategory", "(Ljava/util/Map;)Ljava/util/Map;", "getNoAvailabilityMessage", "()Ljava/lang/String;", "getNoSchedulesMessage", "setServiceErrorState", "(Ljava/lang/Throwable;)V", "executeCreateDineOrder", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "status", "logErrorAndNotifyErrorState", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;)V", "handleAgeVerificationFail", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ConflictReservation;", "handleConflictReservation", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ConflictReservation;)V", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$Success;", "onCreateDineOrderSuccess", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$Success;)V", "Lro/x;", "finderItem", "childFinderItem", "adultPrice", "categoryMap", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "walkUpSearchResult", "showViewAvailableOptionsCTA", "onNavigateToRestaurantDetail", "(Lro/x;Lro/x;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;Ljava/lang/Boolean;)V", "getFarthestReservationId", "showWalkUpList", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderItem;", "nowTimeSliderItem", "()Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderItem;", "shouldShowNowCTA", "isTodaySelected", "isSelectedNowDineTime", "Landroid/os/Bundle;", "bundle", "onSaveInstance$dine_ui_release", "(Landroid/os/Bundle;)V", "onSaveInstance", "onRestore$dine_ui_release", "onRestore", "onResume", "onViewAvailableOptionsSelected", "isSignLanguageRequested", "isWheelchairRequested", "navigateToDinnerShowAvailableTimes", "(ZZ)V", "partySize", DineCrashHelper.DINE_RESERVATION_DATE, DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "Lcom/disney/wdpro/dine/model/DineTime;", "dineTime", "isDeepLink", "showAvailableTimesScreen", "startFlow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "onQueueComplete", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/dine/service/manager/SearchCalendarInfo;", "searchCalendarInfoEvent", "onSearchCalendarInfoRetrieved$dine_ui_release", "(Lcom/disney/wdpro/commons/t;)V", "onSearchCalendarInfoRetrieved", "newPartySize", "onPartySizeChanged", "(I)V", "newSelectedCalendar", "onDateSelected", "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager$FetchTimesForFacilityEvent;", "event", "onDineTimeInfoRetrieved", "(Lcom/disney/wdpro/dine/service/manager/DineFacilityManager$FetchTimesForFacilityEvent;)V", "timeItem", "onTimeSelected", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderItem;)V", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager$DineBookingSearchResultsEvent;", "onSearchAvailabilityResponse", "(Lcom/disney/wdpro/dine/service/manager/DineBookingManager$DineBookingSearchResultsEvent;)V", "onClearFilter", "Lro/q;", "facilityFilter", "onApplyFilter", "(Lro/q;)V", "onOpenFilter", "onCloseFilter", "onDoneFilter", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager$DiningSearchFilterEvent;", "onFilterAppliedResponse", "(Lcom/disney/wdpro/dine/service/manager/DineBookingManager$DiningSearchFilterEvent;)V", "onServiceErrorRetry", "product", "searchResultTimeModel", "resultList", "position", "onResultTimeSelected", "(Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;Ljava/util/List;I)V", "resultCode", "onLoginResult", "(Ljava/lang/Integer;)V", "onCreateOrderFinished$dine_ui_release", "onCreateOrderFinished", "onResultCardSelected", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;I)V", "resultsVisible", "onResultsScrollDetected", "(Z)V", "isPrepaymentRequired$dine_ui_release", "(Ljava/lang/String;)Z", "isPrepaymentRequired", "hideWalkUpList", "isEnableInputWidgets", "onLoadingState", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "getCalendarDays", "()I", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/dine/mvvm/booking/search/resources/SearchResourceWrapper;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchNavigateActions;", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "Lcom/disney/wdpro/dine/service/manager/cms/GlobalResourceManager;", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "searchStateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "getSearchStateLiveData$dine_ui_release", "()Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Landroidx/lifecycle/r0;", "facilityNameLiveData", "Landroidx/lifecycle/r0;", "getFacilityNameLiveData$dine_ui_release", "()Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState;", "filterIndicatorLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "getFilterIndicatorLiveData$dine_ui_release", "()Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchWalkUpState;", "searchWalkUpStateLiveData", "getSearchWalkUpStateLiveData$dine_ui_release", "Ljava/lang/Void;", "orderCreatorRequestLiveData", "getOrderCreatorRequestLiveData$dine_ui_release", "getOrderCreatorRequestLiveData$dine_ui_release$annotations", "Landroidx/lifecycle/m0;", "orderCreatorLiveData", "Landroidx/lifecycle/m0;", "requestSearchCalendarInfoLiveData", "searchCalendarInfoLiveData", "Ljava/lang/String;", "Z", "showDinnerShowLanding", "I", "Lcom/disney/wdpro/support/calendar/configurations/g;", "calendarConfiguration", "Lcom/disney/wdpro/support/calendar/configurations/g;", "Lcom/disney/wdpro/dine/model/DineSearchCalendarPresenter;", "dineSearchCalendarPresenter", "Lcom/disney/wdpro/dine/model/DineSearchCalendarPresenter;", "selectedCalendar", "Ljava/util/Calendar;", "selectedSearchTime", "Lcom/disney/wdpro/dine/model/DineTime;", "selectedResultTime", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "currentFilter", "Lro/q;", "Ljava/util/List;", "selectedResultCardModel", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "selectedProduct", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchViewModel.kt\ncom/disney/wdpro/dine/mvvm/booking/search/SearchViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1083:1\n1#2:1084\n296#3,2:1085\n1586#3:1087\n1661#3,3:1088\n777#3:1091\n873#3,2:1092\n777#3:1094\n873#3,2:1095\n1586#3:1097\n1661#3,3:1098\n1586#3:1101\n1661#3,3:1102\n1586#3:1106\n1661#3,3:1107\n1915#3,2:1120\n221#4:1105\n222#4:1110\n221#4,2:1118\n540#5:1111\n525#5,6:1112\n*S KotlinDebug\n*F\n+ 1 SearchViewModel.kt\ncom/disney/wdpro/dine/mvvm/booking/search/SearchViewModel\n*L\n424#1:1085,2\n511#1:1087\n511#1:1088,3\n611#1:1091\n611#1:1092,2\n612#1:1094\n612#1:1095,2\n612#1:1097\n612#1:1098,3\n722#1:1101\n722#1:1102,3\n739#1:1106\n739#1:1107,3\n829#1:1120,2\n738#1:1105\n738#1:1110\n765#1:1118,2\n765#1:1111\n765#1:1112,6\n*E\n"})
public final class SearchViewModel extends BaseViewModel {

    @NotNull
    private static final String CURRENT_FILTER_KEY = "CURRENT_FILTER_KEY";

    @NotNull
    private static final String FACILITY_ID_KEY = "FACILITY_ID_KEY";

    @NotNull
    private static final String IS_DEEP_LINK_KEY = "IS_DEEP_LINK";

    @NotNull
    private static final String IS_SIGN_LANGUAGE_REQUESTED = "IS_SIGN_LANGUAGE_REQUESTED";

    @NotNull
    private static final String IS_WHEELCHAIR_REQUESTED = "IS_WHEELCHAIR_REQUESTED";

    @NotNull
    public static final String PARTY_SIZE_KEY = "PARTY_SIZE_KEY";

    @NotNull
    private static final String SELECTED_CALENDAR_KEY = "SELECTED_CALENDAR_KEY";

    @NotNull
    private static final String SELECTED_SEARCH_TIME_KEY = "SELECTED_SEARCH_TIME_KEY";

    @NotNull
    private static final String SHOW_AVAILABLE_TIMES_SCREEN_KEY = "SHOW_AVAILABLE_TIMES_SCREEN_KEY";

    @NotNull
    private static final String SHOW_DINNER_SHOW_LANDING = "SHOW_DINNER_SHOW_LANDING";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final BookingErrorMessageHandler bookingErrorMessageHandler;

    @Nullable
    private com.disney.wdpro.support.calendar.configurations.g calendarConfiguration;

    @Nullable
    private String completionDeepLink;

    @Nullable
    private ro.q currentFilter;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final DineBookingManager dineBookingManager;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @NotNull
    private final DineCrashHelper dineCrashHelper;

    @NotNull
    private final DineFacilityManager dineFacilityManager;

    @Nullable
    private DineSearchCalendarPresenter dineSearchCalendarPresenter;

    @Nullable
    private String facilityId;

    @NotNull
    private final r0<String> facilityNameLiveData;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<FilterIndicatorState> filterIndicatorLiveData;

    @NotNull
    private final GlobalResourceManager globalResourceManager;
    private boolean isDeepLink;
    private boolean isSignLanguageRequested;
    private boolean isWheelchairRequested;

    @NotNull
    private final SearchNavigateActions navigateActions;

    @NotNull
    private final OrderCreatorOrchestrator orderCreator;

    @NotNull
    private final m0<CreateOrderState> orderCreatorLiveData;

    @NotNull
    private final r0<Void> orderCreatorRequestLiveData;
    private int partySize;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final r0<Void> requestSearchCalendarInfoLiveData;

    @NotNull
    private final SearchResourceWrapper resourceWrapper;

    @NotNull
    private final m0<com.disney.wdpro.commons.t<SearchCalendarInfo>> searchCalendarInfoLiveData;

    @NotNull
    private List<? extends DineBookingSearchResult> searchResultList;

    @NotNull
    private final SingleLiveEventMediator<SearchState> searchStateLiveData;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<SearchWalkUpState> searchWalkUpStateLiveData;

    @Nullable
    private Calendar selectedCalendar;

    @Nullable
    private ExplorerDiningProduct selectedProduct;
    private SearchResultCardRecyclerModel selectedResultCardModel;

    @Nullable
    private SearchResultTimeModel selectedResultTime;

    @Nullable
    private DineTime selectedSearchTime;
    private boolean showAvailableTimesScreen;
    private boolean showDinnerShowLanding;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n syncFacilityManager;

    @NotNull
    private final x time;
    private static final String TAG = SearchViewModel.class.getSimpleName();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull x xVar, @NotNull DineBookingManager dineBookingManager, @NotNull DineFacilityManager dineFacilityManager, @Named(DineBookingModule.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull SearchResourceWrapper searchResourceWrapper, @NotNull DineConfiguration dineConfiguration, @NotNull SearchNavigateActions searchNavigateActions, @NotNull OrderCreatorOrchestrator orderCreatorOrchestrator, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull DineCrashHelper dineCrashHelper, @NotNull GlobalResourceManager globalResourceManager, @NotNull BookingErrorMessageHandler bookingErrorMessageHandler) {
        super(stickyEventBus, null, 2, null);
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        Intrinsics.checkNotNullParameter(dineBookingManager, "dineBookingManager");
        Intrinsics.checkNotNullParameter(dineFacilityManager, "dineFacilityManager");
        Intrinsics.checkNotNullParameter(nVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(searchResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        Intrinsics.checkNotNullParameter(searchNavigateActions, "navigateActions");
        Intrinsics.checkNotNullParameter(orderCreatorOrchestrator, "orderCreator");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(dineCrashHelper, "dineCrashHelper");
        Intrinsics.checkNotNullParameter(globalResourceManager, "globalResourceManager");
        Intrinsics.checkNotNullParameter(bookingErrorMessageHandler, "bookingErrorMessageHandler");
        this.time = xVar;
        this.dineBookingManager = dineBookingManager;
        this.dineFacilityManager = dineFacilityManager;
        this.syncFacilityManager = nVar;
        this.resourceWrapper = searchResourceWrapper;
        this.dineConfiguration = dineConfiguration;
        this.navigateActions = searchNavigateActions;
        this.orderCreator = orderCreatorOrchestrator;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.authenticationManager = fVar;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.dineCrashHelper = dineCrashHelper;
        this.globalResourceManager = globalResourceManager;
        this.bookingErrorMessageHandler = bookingErrorMessageHandler;
        SingleLiveEventMediator<SearchState> singleLiveEventMediator = new SingleLiveEventMediator<>();
        this.searchStateLiveData = singleLiveEventMediator;
        this.facilityNameLiveData = new r0<>();
        this.filterIndicatorLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.searchWalkUpStateLiveData = new com.disney.wdpro.commons.livedata.b<>();
        r0<Void> r0Var = new r0<>();
        this.orderCreatorRequestLiveData = r0Var;
        m0<CreateOrderState> m0VarC = com.disney.wdpro.commons.livedata.k.c(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.search.r
            public final Object invoke(Object obj) {
                return SearchViewModel.orderCreatorLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        this.orderCreatorLiveData = m0VarC;
        r0<Void> r0Var2 = new r0<>();
        this.requestSearchCalendarInfoLiveData = r0Var2;
        m0<com.disney.wdpro.commons.t<SearchCalendarInfo>> m0VarC2 = com.disney.wdpro.commons.livedata.k.c(r0Var2, new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.search.s
            public final Object invoke(Object obj) {
                return SearchViewModel.searchCalendarInfoLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        this.searchCalendarInfoLiveData = m0VarC2;
        this.searchResultList = CollectionsKt.emptyList();
        singleLiveEventMediator.addSource(m0VarC, new SearchViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.search.t
            public final Object invoke(Object obj) {
                return SearchViewModel._init_$lambda$0(this.a, (CreateOrderState) obj);
            }
        }));
        singleLiveEventMediator.addSource(m0VarC2, new SearchViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.search.u
            public final Object invoke(Object obj) {
                return SearchViewModel._init_$lambda$1(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
        dineAnalyticsHelper.resetMakeReservationDineSearchLoggedStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(SearchViewModel searchViewModel, CreateOrderState createOrderState) {
        searchViewModel.onCreateOrderFinished$dine_ui_release(createOrderState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(SearchViewModel searchViewModel, com.disney.wdpro.commons.t tVar) {
        searchViewModel.onSearchCalendarInfoRetrieved$dine_ui_release(tVar);
        return Unit.INSTANCE;
    }

    private final com.disney.wdpro.support.calendar.a createBookDiningAdapter(final SearchRestaurantDates searchRestaurantDates) {
        return new com.disney.wdpro.support.calendar.a() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchViewModel.createBookDiningAdapter.1
            public List<n70.e> getDateRangeListForCategory(n70.c calendarCategoryInformation) {
                if (Intrinsics.areEqual(SearchViewModel.this.resourceWrapper.getOpenCalendarConfigName(), calendarCategoryInformation != null ? calendarCategoryInformation.d() : null)) {
                    return searchRestaurantDates.getOpenDates();
                }
                return Intrinsics.areEqual(SearchViewModel.this.resourceWrapper.getClosedCalendarConfigName(), calendarCategoryInformation != null ? calendarCategoryInformation.d() : null) ? searchRestaurantDates.getClosedDates() : CollectionsKt.emptyList();
            }
        };
    }

    private final com.disney.wdpro.support.calendar.configurations.c createOpenClosedDiningCalendarConfig(SearchRestaurantDates searchRestaurantDates, GregorianCalendar endDate) {
        com.disney.wdpro.support.calendar.configurations.c.a aVar = new com.disney.wdpro.support.calendar.configurations.c.a();
        if (!searchRestaurantDates.getOpenDates().isEmpty()) {
            aVar.h(new n70.c.a().j(this.resourceWrapper.getOpenCalendarConfigName()).i());
        }
        if (!searchRestaurantDates.getClosedDates().isEmpty()) {
            aVar.g(new n70.c.a().j(this.resourceWrapper.getClosedCalendarConfigName()).i());
        }
        com.disney.wdpro.support.calendar.configurations.c cVarF = aVar.b(endDate).e(this.time.F()).a(createBookDiningAdapter(searchRestaurantDates)).f();
        Intrinsics.checkNotNullExpressionValue(cVarF, "build(...)");
        return cVarF;
    }

    private final void executeCreateDineOrder(SearchResultCardRecyclerModel selectedResult) {
        String str = this.facilityId;
        SearchResultCardRecyclerModel searchResultCardRecyclerModel = null;
        if (str == null || !StringsKt.contains((CharSequence) str, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
            if (!this.authenticationManager.isUserAuthenticated() || !this.authenticationManager.getTrustLevel().isHigh()) {
                this.navigateActions.toLogIn();
                return;
            } else if (this.selectedResultCardModel != null) {
                this.orderCreatorRequestLiveData.setValue((Object) null);
                return;
            } else {
                setServiceErrorState$default(this, null, 1, null);
                return;
            }
        }
        this.searchStateLiveData.setValue(SearchState.CreateDineOrderSuccess.INSTANCE);
        SearchNavigateActions searchNavigateActions = this.navigateActions;
        Intrinsics.checkNotNull(selectedResult);
        ro.x childFinderItem = selectedResult.getChildFinderItem();
        if (childFinderItem == null) {
            childFinderItem = selectedResult.getFinderItem();
        }
        ro.x xVar = childFinderItem;
        String id = selectedResult.getChildFinderItem() != null ? selectedResult.getFinderItem().getId() : null;
        x xVar2 = this.time;
        Calendar calendar = this.selectedCalendar;
        SearchResultTimeModel searchResultTimeModel = this.selectedResultTime;
        Intrinsics.checkNotNull(searchResultTimeModel);
        int hours = searchResultTimeModel.getHours();
        SearchResultTimeModel searchResultTimeModel2 = this.selectedResultTime;
        Intrinsics.checkNotNull(searchResultTimeModel2);
        Calendar calendarBuildDateTimeCalendar = TimeExtensionsUtil.buildDateTimeCalendar(xVar2, calendar, hours, searchResultTimeModel2.getMinutes());
        int i = this.partySize;
        String farthestReservationId = getFarthestReservationId();
        SearchResultCardRecyclerModel searchResultCardRecyclerModel2 = this.selectedResultCardModel;
        if (searchResultCardRecyclerModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedResultCardModel");
        } else {
            searchResultCardRecyclerModel = searchResultCardRecyclerModel2;
        }
        boolean zIsPrepaymentRequired$dine_ui_release = isPrepaymentRequired$dine_ui_release(searchResultCardRecyclerModel.getFinderItem().getId());
        searchNavigateActions.toConfirm(new DineConfirmModel(null, xVar, id, i, calendarBuildDateTimeCalendar, DineFacilityManagerImpl.MEAL_TYPE_DINNER, null, farthestReservationId, null, Boolean.valueOf(zIsPrepaymentRequired$dine_ui_release), null, this.completionDeepLink, Boolean.valueOf(this.isSignLanguageRequested), Boolean.valueOf(this.isWheelchairRequested), selectedResult.getCategoryMap(), this.selectedProduct, 1345, null), false);
    }

    static /* synthetic */ void executeCreateDineOrder$default(SearchViewModel searchViewModel, SearchResultCardRecyclerModel searchResultCardRecyclerModel, int i, Object obj) {
        if ((i & 1) != 0) {
            searchResultCardRecyclerModel = null;
        }
        searchViewModel.executeCreateDineOrder(searchResultCardRecyclerModel);
    }

    private final ErrorMessage getErrorMessage(Throwable eventThrowable) {
        if (eventThrowable != null) {
            BookingErrorMessageHandler bookingErrorMessageHandler = this.bookingErrorMessageHandler;
            BookingErrorMessageHandler.BookingFlow bookingFlow = BookingErrorMessageHandler.BookingFlow.NEW_BOOKING_CREATE_ORDER;
            SearchResultTimeModel searchResultTimeModel = this.selectedResultTime;
            ErrorMessage errorMessageProcessError = bookingErrorMessageHandler.processError(eventThrowable, bookingFlow, searchResultTimeModel != null ? searchResultTimeModel.getFormattedTime() : null, this.selectedSearchTime);
            if (errorMessageProcessError != null) {
                return errorMessageProcessError;
            }
        }
        return BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.UNKNOWN_NEW_BOOKING_CREATE_ORDER_ERROR, null, null, 6, null);
    }

    private final String getFarthestReservationId() {
        DineSearchCalendarPresenter dineSearchCalendarPresenter = this.dineSearchCalendarPresenter;
        if (dineSearchCalendarPresenter == null || com.disney.wdpro.commons.utils.d.a(dineSearchCalendarPresenter.getResortReservations())) {
            return null;
        }
        List<ResortReservation> resortReservations = dineSearchCalendarPresenter.getResortReservations();
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.dine.mvvm.booking.search.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(SearchViewModel.getFarthestReservationId$lambda$0((ResortReservation) obj, (ResortReservation) obj2));
            }
        };
        return ((ResortReservation) Collections.max(resortReservations, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.booking.search.q
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SearchViewModel.getFarthestReservationId$lambda$1(function2, obj, obj2);
            }
        })).getReservationId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getFarthestReservationId$lambda$0(ResortReservation resortReservation, ResortReservation resortReservation2) {
        return resortReservation.getEndDate().compareTo(resortReservation2.getEndDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getFarthestReservationId$lambda$1(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    private final FetchingAvailabilityInfo getFetchingAvailabilityInfo() {
        Calendar calendar = this.selectedCalendar;
        DineTime dineTime = this.selectedSearchTime;
        if (dineTime == null || calendar == null) {
            return new FetchingAvailabilityInfo("", "");
        }
        String availabilityLoaderMealPeriodMessage = dineTime.getTimeType() == 0 ? this.resourceWrapper.getAvailabilityLoaderMealPeriodMessage(this.partySize, dineTime, calendar) : this.resourceWrapper.getAvailabilityLoaderTimeIntervalMessage(this.partySize, dineTime, calendar);
        return new FetchingAvailabilityInfo(availabilityLoaderMealPeriodMessage, this.resourceWrapper.getEllipsizedMessage(availabilityLoaderMealPeriodMessage));
    }

    private final String getNoAvailabilityMessage() {
        DineTime dineTime = this.selectedSearchTime;
        if (dineTime == null || dineTime.getCalendarTime() == null) {
            return "";
        }
        if (dineTime.getTimeType() == 0) {
            return this.resourceWrapper.getNoAvailabilityMealPeriodMessage(dineTime);
        }
        Calendar calendarI = this.time.i();
        calendarI.setTime(dineTime.getCalendarTime().getTime());
        calendarI.add(12, -this.dineConfiguration.getTimeRangeSearchResultsDisclaimerNumberOfMinutes());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dineTime.getCalendarTime().getTime());
        calendar.add(12, this.dineConfiguration.getTimeRangeSearchResultsDisclaimerNumberOfMinutes());
        SearchResourceWrapper searchResourceWrapper = this.resourceWrapper;
        Intrinsics.checkNotNull(calendarI);
        Intrinsics.checkNotNull(calendar);
        return searchResourceWrapper.getNoAvailabilityTimeIntervalMessage(calendarI, calendar);
    }

    private final String getNoSchedulesMessage() {
        return this.resourceWrapper.getNoSchedulesMessage(this.facilityId);
    }

    public static /* synthetic */ void getOrderCreatorRequestLiveData$dine_ui_release$annotations() {
    }

    private final void handleAgeVerificationFail() {
        this.navigateActions.toCallForAssistance();
    }

    private final void handleConflictReservation(CreateOrderState.ConflictReservation status) {
        this.navigateActions.toConflictResolution(status.getModel());
    }

    private final boolean hasFilter() {
        ro.q qVar = this.currentFilter;
        if (qVar != null) {
            return qVar.b();
        }
        return false;
    }

    private final boolean isSelectedNowDineTime() {
        DineTime dineTime = this.selectedSearchTime;
        return dineTime != null && dineTime.getTimeType() == 2;
    }

    private final boolean isTodaySelected() {
        Calendar calendar = this.selectedCalendar;
        if (calendar != null) {
            return CalendarExtensionsKt.isToday(calendar, this.time);
        }
        return false;
    }

    private final void loadFacility() {
        String str = this.facilityId;
        if (str == null || str.length() == 0) {
            this.facilityNameLiveData.setValue((Object) null);
            if (!this.isDeepLink) {
                retrieveCalendarDays();
                return;
            }
            SingleLiveEventMediator<SearchState> singleLiveEventMediator = this.searchStateLiveData;
            BookingErrorMessageHandler bookingErrorMessageHandler = this.bookingErrorMessageHandler;
            BookingApiErrorType bookingApiErrorType = BookingApiErrorType.UNKNOWN;
            singleLiveEventMediator.setValue(new SearchState.DeepLinkError(BookingErrorMessageHandler.getMessage$default(bookingErrorMessageHandler, bookingApiErrorType, null, null, 6, null).getBody()));
            this.dineAnalyticsHelper.trackActionUserAlertForError("", BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, bookingApiErrorType, null, null, 6, null).getBody(), this.selectedCalendar, this.selectedSearchTime, this.partySize);
            return;
        }
        com.disney.wdpro.facilityui.manager.n.e eVarJ = this.syncFacilityManager.j(this.facilityId);
        if (eVarJ.isSuccess()) {
            Facility facility = (Facility) eVarJ.getPayload();
            if (facility != null) {
                this.facilityNameLiveData.setValue(facility.getName());
            }
            retrieveCalendarDays();
            return;
        }
        if (!this.isDeepLink) {
            retrieveCalendarDays();
            return;
        }
        SingleLiveEventMediator<SearchState> singleLiveEventMediator2 = this.searchStateLiveData;
        BookingErrorMessageHandler bookingErrorMessageHandler2 = this.bookingErrorMessageHandler;
        BookingApiErrorType bookingApiErrorType2 = BookingApiErrorType.UNKNOWN;
        singleLiveEventMediator2.setValue(new SearchState.DeepLinkError(BookingErrorMessageHandler.getMessage$default(bookingErrorMessageHandler2, bookingApiErrorType2, null, null, 6, null).getBody()));
        this.dineAnalyticsHelper.trackActionUserAlertForError("", BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, bookingApiErrorType2, null, null, 6, null).getBody(), this.selectedCalendar, this.selectedSearchTime, this.partySize);
    }

    private final void logErrorAndNotifyErrorState(CreateOrderState status) {
        Objects.toString(status);
        if (status == null || !(status instanceof CreateOrderState.CreateOrderFail)) {
            setServiceErrorState$default(this, null, 1, null);
        } else {
            setServiceErrorState(((CreateOrderState.CreateOrderFail) status).getThrowable());
        }
    }

    private final void mapAndFillResultList() {
        this.searchStateLiveData.setValue(new SearchState.AvailabilitySuccess(this.resourceWrapper.getBookingSearchResultTitle(this.showAvailableTimesScreen, this.facilityId), mapToSearchResultCardModelList(this.searchResultList)));
        this.filterIndicatorLiveData.setValue(y.b(this.facilityId) ? FilterIndicatorState.Shown.INSTANCE : FilterIndicatorState.Hidden.INSTANCE);
        ro.q qVar = this.currentFilter;
        if (qVar != null) {
            onApplyFilter(qVar);
        }
    }

    private final Map<ExplorerDiningProduct, List<SearchResultTimeModel>> mapAvailableTimes(DineBookingSearchResult result) {
        HashMap map = new HashMap();
        Map<ExplorerDiningProduct, Map<DineTime, String>> availableTimes = result.getAvailableTimes();
        Intrinsics.checkNotNullExpressionValue(availableTimes, "getAvailableTimes(...)");
        for (Map.Entry<ExplorerDiningProduct, Map<DineTime, String>> entry : availableTimes.entrySet()) {
            ExplorerDiningProduct key = entry.getKey();
            Set<Map.Entry<DineTime, String>> setEntrySet = entry.getValue().entrySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                DineTime dineTime = (DineTime) entry2.getKey();
                int hourOfDay = dineTime.getHourOfDay();
                int minutes = dineTime.getMinutes();
                Object value = entry2.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                SearchResourceWrapper searchResourceWrapper = this.resourceWrapper;
                Intrinsics.checkNotNull(dineTime);
                arrayList.add(new SearchResultTimeModel(hourOfDay, minutes, (String) value, searchResourceWrapper.getFormattedDineTimeLabel(dineTime), CollectionsKt.emptyList(), CollectionsKt.emptyList(), key));
            }
            map.put(key, arrayList);
        }
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.dine.mvvm.booking.search.v
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(SearchViewModel.mapAvailableTimes$lambda$1((ExplorerDiningProduct) obj, (ExplorerDiningProduct) obj2));
            }
        };
        return MapsKt.toSortedMap(map, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.booking.search.w
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SearchViewModel.mapAvailableTimes$lambda$2(function2, obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int mapAvailableTimes$lambda$1(ExplorerDiningProduct explorerDiningProduct, ExplorerDiningProduct explorerDiningProduct2) {
        List list;
        ExplorerDiningOffer explorerDiningOffer;
        String time;
        List list2;
        ExplorerDiningOffer explorerDiningOffer2;
        String time2;
        List list3;
        ExplorerDiningOffer explorerDiningOffer3;
        String id = explorerDiningProduct.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        if (StringsKt.contains((CharSequence) id, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
            String name = explorerDiningProduct.getName();
            String name2 = explorerDiningProduct2.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            return name.compareTo(name2);
        }
        com.google.common.base.p offers = explorerDiningProduct2.getOffers();
        if (offers != null && (list = (List) offers.h()) != null && (explorerDiningOffer = (ExplorerDiningOffer) list.get(0)) != null && (time = explorerDiningOffer.getTime()) != null) {
            com.google.common.base.p offers2 = explorerDiningProduct.getOffers();
            Integer numValueOf = null;
            if (Intrinsics.areEqual((offers2 == null || (list3 = (List) offers2.h()) == null || (explorerDiningOffer3 = (ExplorerDiningOffer) list3.get(0)) == null) ? null : explorerDiningOffer3.getTime(), time)) {
                numValueOf = -1;
            } else {
                com.google.common.base.p offers3 = explorerDiningProduct.getOffers();
                if (offers3 != null && (list2 = (List) offers3.h()) != null && (explorerDiningOffer2 = (ExplorerDiningOffer) list2.get(0)) != null && (time2 = explorerDiningOffer2.getTime()) != null) {
                    numValueOf = Integer.valueOf(time2.compareTo(time));
                }
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        String name3 = explorerDiningProduct.getName();
        String name4 = explorerDiningProduct2.getName();
        Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
        return name3.compareTo(name4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int mapAvailableTimes$lambda$2(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    private final Map<String, List<SearchResultTimeModel>> mapAvailableTimesByCategory(Map<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>> searchResultTimeMap) {
        HashMap map = new HashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>> entry : searchResultTimeMap.entrySet()) {
            String name = entry.getKey().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.contains$default((CharSequence) name, (CharSequence) StringUtils.DASH_SYMBOL, false, 2, (Object) null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            ExplorerDiningProduct explorerDiningProduct = (ExplorerDiningProduct) entry2.getKey();
            List list = (List) entry2.getValue();
            String name2 = explorerDiningProduct.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            String name3 = explorerDiningProduct.getName();
            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) name3, StringUtils.DASH_SYMBOL, 0, false, 6, (Object) null) - 1;
            String name4 = explorerDiningProduct.getName();
            Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
            String strSubstring = name2.substring(iLastIndexOf$default, StringsKt.lastIndexOf$default((CharSequence) name4, StringUtils.DASH_SYMBOL, 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            ArrayList arrayList = new ArrayList();
            String name5 = explorerDiningProduct.getName();
            Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
            if (StringsKt.contains$default((CharSequence) name5, (CharSequence) strSubstring, false, 2, (Object) null)) {
                if (map.get(strSubstring) != null) {
                    Object obj = map.get(strSubstring);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel>");
                    arrayList.addAll((List) obj);
                    arrayList.addAll(list);
                    map.put(strSubstring, arrayList);
                } else {
                    map.put(strSubstring, list);
                }
            }
        }
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.dine.mvvm.booking.search.n
            public final Object invoke(Object obj2, Object obj3) {
                return Integer.valueOf(SearchViewModel.mapAvailableTimesByCategory$lambda$2((String) obj2, (String) obj3));
            }
        };
        return MapsKt.toSortedMap(map, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.booking.search.o
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return SearchViewModel.mapAvailableTimesByCategory$lambda$3(function2, obj2, obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int mapAvailableTimesByCategory$lambda$2(String str, String str2) {
        Intrinsics.checkNotNull(str2);
        return str.compareTo(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int mapAvailableTimesByCategory$lambda$3(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    private final DiningApiClientImpl.TimeType mapToRequestTimeType(Integer timeType) {
        if (timeType != null && timeType.intValue() == 0) {
            return DiningApiClientImpl.TimeType.MEAL_PERIOD;
        }
        return (timeType != null && timeType.intValue() == 1) ? DiningApiClientImpl.TimeType.TIME_INTERVAL : DiningApiClientImpl.TimeType.TIME_INTERVAL;
    }

    private final SearchResultCardRecyclerModel mapToSearchResultCardModel(DineBookingSearchResult result) {
        Map<ExplorerDiningProduct, List<SearchResultTimeModel>> mapMapAvailableTimes = mapAvailableTimes(result);
        Map<String, List<SearchResultTimeModel>> mapMapAvailableTimesByCategory = mapAvailableTimesByCategory(mapMapAvailableTimes);
        ro.x finderItem = result.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
        return new SearchResultCardRecyclerModel(finderItem, mapMapAvailableTimes, null, mapMapAvailableTimesByCategory, false, false, false, false, null, null, false, result.getChildFinderItem(), result.getAdultPrice(), result.getChildPrice(), Boolean.valueOf(result.isShowViewAvailableOptionsCTA()), 2036, null);
    }

    private final List<SearchResultCardRecyclerModel> mapToSearchResultCardModelList(List<? extends DineBookingSearchResult> searchResultList) {
        List<? extends DineBookingSearchResult> list = searchResultList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mapToSearchResultCardModel((DineBookingSearchResult) it.next()));
        }
        return arrayList;
    }

    private final void navigateToDinePackageAvailableTimes(SearchResultCardRecyclerModel selectedResult) {
        ro.x finderItem;
        Calendar calendar = this.selectedCalendar;
        if (calendar != null) {
            String serviceDateWithHyphenCalendar = TimeExtensionsUtil.formatServiceDateWithHyphenCalendar(this.time, calendar);
            DineTime dineTime = this.selectedSearchTime;
            if (dineTime != null) {
                SearchNavigateActions searchNavigateActions = this.navigateActions;
                String id = (selectedResult == null || (finderItem = selectedResult.getFinderItem()) == null) ? null : finderItem.getId();
                Intrinsics.checkNotNull(id);
                searchNavigateActions.toAvailableTimes(id, String.valueOf(this.partySize), serviceDateWithHyphenCalendar, dineTime, Boolean.valueOf(this.isSignLanguageRequested), Boolean.valueOf(this.isWheelchairRequested));
            }
        }
    }

    private final void navigateToDinnerShowLanding(String facilityId) {
        Calendar calendar = this.selectedCalendar;
        if (calendar == null || this.selectedSearchTime == null) {
            return;
        }
        x xVar = this.time;
        Intrinsics.checkNotNull(calendar);
        String serviceDateWithHyphenCalendar = TimeExtensionsUtil.formatServiceDateWithHyphenCalendar(xVar, calendar);
        SearchNavigateActions searchNavigateActions = this.navigateActions;
        String strValueOf = String.valueOf(this.partySize);
        DineTime dineTime = this.selectedSearchTime;
        Intrinsics.checkNotNull(dineTime);
        searchNavigateActions.toDinnerShowLanding(facilityId, strValueOf, serviceDateWithHyphenCalendar, dineTime);
    }

    private final boolean needsToQueue() {
        String asString;
        return (!this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineReservationsWaitingRoom"), false) || (asString = RemoteConfigurationKt.getAsString(this.remoteConfiguration, "dineReservationsWaitingRoomId")) == null || asString.length() == 0) ? false : true;
    }

    private final KTimeSliderItem nowTimeSliderItem() {
        if (!shouldShowNowCTA()) {
            return null;
        }
        NowDineTime nowDineTime = new NowDineTime();
        String bookingSearchTimeNow = this.resourceWrapper.getBookingSearchTimeNow();
        DineTime dineTime = this.selectedSearchTime;
        boolean z = false;
        if (dineTime != null && dineTime.getTimeType() == 2) {
            z = true;
        }
        return new KTimeSliderItem(nowDineTime, bookingSearchTimeNow, z);
    }

    private final void onCreateDineOrderSuccess(CreateOrderState.Success status) {
        this.searchStateLiveData.setValue(SearchState.CreateDineOrderSuccess.INSTANCE);
        this.navigateActions.toConfirm(status.getModel(), false);
    }

    private final void onNavigateToRestaurantDetail(ro.x finderItem, ro.x childFinderItem, String adultPrice, Map<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>> searchResultTimeMap, Map<String, ? extends List<SearchResultTimeModel>> categoryMap, WalkUpSearchResultDA.Model walkUpSearchResult, Boolean showViewAvailableOptionsCTA) {
        if (this.selectedCalendar == null || this.selectedSearchTime == null) {
            return;
        }
        SearchNavigateActions searchNavigateActions = this.navigateActions;
        int i = this.partySize;
        Calendar calendar = this.selectedCalendar;
        Intrinsics.checkNotNull(calendar);
        DineTime dineTime = this.selectedSearchTime;
        Intrinsics.checkNotNull(dineTime);
        String farthestReservationId = getFarthestReservationId();
        SearchResourceWrapper searchResourceWrapper = this.resourceWrapper;
        DineTime dineTime2 = this.selectedSearchTime;
        Intrinsics.checkNotNull(dineTime2);
        searchNavigateActions.toRestaurantDetail(new RestaurantDetailModel(finderItem, childFinderItem, adultPrice, i, calendar, dineTime, farthestReservationId, searchResultTimeMap, null, searchResourceWrapper.getFormattedDineTimeLabel(dineTime2), null, null, walkUpSearchResult, null, this.completionDeepLink, showViewAvailableOptionsCTA, Boolean.valueOf(this.isSignLanguageRequested), Boolean.valueOf(this.isWheelchairRequested), categoryMap, 11264, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void onNavigateToRestaurantDetail$default(SearchViewModel searchViewModel, ro.x xVar, ro.x xVar2, String str, Map map, Map map2, WalkUpSearchResultDA.Model model, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            xVar2 = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 16) != 0) {
            map2 = MapsKt.emptyMap();
        }
        if ((i & 32) != 0) {
            model = null;
        }
        if ((i & 64) != 0) {
            bool = Boolean.FALSE;
        }
        searchViewModel.onNavigateToRestaurantDetail(xVar, xVar2, str, map, map2, model, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 orderCreatorLiveData$lambda$0(SearchViewModel searchViewModel, Void r26) {
        OrderCreatorOrchestrator orderCreatorOrchestrator = searchViewModel.orderCreator;
        SearchResultCardRecyclerModel searchResultCardRecyclerModel = searchViewModel.selectedResultCardModel;
        SearchResultCardRecyclerModel searchResultCardRecyclerModel2 = null;
        if (searchResultCardRecyclerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedResultCardModel");
            searchResultCardRecyclerModel = null;
        }
        ro.x finderItem = searchResultCardRecyclerModel.getFinderItem();
        SearchResultCardRecyclerModel searchResultCardRecyclerModel3 = searchViewModel.selectedResultCardModel;
        if (searchResultCardRecyclerModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedResultCardModel");
            searchResultCardRecyclerModel3 = null;
        }
        ro.x childFinderItem = searchResultCardRecyclerModel3.getChildFinderItem();
        int i = searchViewModel.partySize;
        x xVar = searchViewModel.time;
        Calendar calendar = searchViewModel.selectedCalendar;
        SearchResultTimeModel searchResultTimeModel = searchViewModel.selectedResultTime;
        Intrinsics.checkNotNull(searchResultTimeModel);
        int hours = searchResultTimeModel.getHours();
        SearchResultTimeModel searchResultTimeModel2 = searchViewModel.selectedResultTime;
        Intrinsics.checkNotNull(searchResultTimeModel2);
        Calendar calendarBuildDateTimeCalendar = TimeExtensionsUtil.buildDateTimeCalendar(xVar, calendar, hours, searchResultTimeModel2.getMinutes());
        SearchResultTimeModel searchResultTimeModel3 = searchViewModel.selectedResultTime;
        Intrinsics.checkNotNull(searchResultTimeModel3);
        String farthestReservationId = searchViewModel.getFarthestReservationId();
        SearchResultCardRecyclerModel searchResultCardRecyclerModel4 = searchViewModel.selectedResultCardModel;
        if (searchResultCardRecyclerModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedResultCardModel");
            searchResultCardRecyclerModel4 = null;
        }
        boolean zIsPrepaymentRequired$dine_ui_release = searchViewModel.isPrepaymentRequired$dine_ui_release(searchResultCardRecyclerModel4.getFinderItem().getId());
        String str = searchViewModel.completionDeepLink;
        boolean z = searchViewModel.isSignLanguageRequested;
        boolean z2 = searchViewModel.isWheelchairRequested;
        SearchResultCardRecyclerModel searchResultCardRecyclerModel5 = searchViewModel.selectedResultCardModel;
        if (searchResultCardRecyclerModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedResultCardModel");
        } else {
            searchResultCardRecyclerModel2 = searchResultCardRecyclerModel5;
        }
        return orderCreatorOrchestrator.createOrder(new CreateDineOrderModel(finderItem, childFinderItem, i, calendarBuildDateTimeCalendar, searchResultTimeModel3, searchResultCardRecyclerModel2.getCategoryMap(), null, farthestReservationId, null, null, null, Boolean.valueOf(zIsPrepaymentRequired$dine_ui_release), str, Boolean.valueOf(z), Boolean.valueOf(z2), searchViewModel.selectedProduct, null, 67392, null));
    }

    private final void recordDineSearchErrorEvent(Throwable throwable, String methodName) {
        DineCrashHelper dineCrashHelper = this.dineCrashHelper;
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        dineCrashHelper.recordDineSearchErrorEvent(throwable, methodName, str);
    }

    private final void retrieveCalendarDays() {
        this.requestSearchCalendarInfoLiveData.setValue((Object) null);
    }

    private final void searchAvailability() {
        if (this.showDinnerShowLanding) {
            return;
        }
        if (isSelectedNowDineTime()) {
            showWalkUpList();
        } else {
            searchForReservations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 searchCalendarInfoLiveData$lambda$0(SearchViewModel searchViewModel, Void r2) {
        return new com.disney.wdpro.commons.livedata.a(searchViewModel.dineBookingManager.retrieveSearchCalendarInfoAsync(searchViewModel.facilityId));
    }

    private final void searchForReservations() {
        Calendar calendar = this.selectedCalendar;
        DineTime dineTime = this.selectedSearchTime;
        if (this.partySize == 0 || calendar == null || dineTime == null) {
            return;
        }
        if (this.isDeepLink && this.facilityId == null) {
            return;
        }
        this.searchStateLiveData.setValue(new SearchState.LoadingResults(getFetchingAvailabilityInfo(), this.showAvailableTimesScreen, this.showDinnerShowLanding));
        this.filterIndicatorLiveData.setValue(FilterIndicatorState.Unselected.INSTANCE);
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        if (!this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDinePackage"), false)) {
            sb.append(DineConstants.DINING_EVENT_ENTITY_TYPE);
        }
        if (!this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineShow"), false)) {
            StringExtensionsKt.appendCommaSeparated(sb, DineConstants.DINNER_SHOW_ENTITY_TYPE, false);
        }
        DiningAvailabilitySearchCriteria.Builder facilityId = new DiningAvailabilitySearchCriteria.Builder().setPartySize(String.valueOf(this.partySize)).setDate(calendar.getTime()).setTime(dineTime.getTimeTypeValue(this.time)).setTimeType(mapToRequestTimeType(Integer.valueOf(dineTime.getTimeType()))).setFacilityId(this.facilityId);
        DineSearchCalendarPresenter dineSearchCalendarPresenter = this.dineSearchCalendarPresenter;
        DiningAvailabilitySearchCriteria.Builder includePrepaid = facilityId.setResortReservations(dineSearchCalendarPresenter != null ? dineSearchCalendarPresenter.getResortReservations() : null).setExcludeEntityTypes(sb.toString()).setIncludePrepaid(this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForPrepaidDine"), false));
        if (!this.isDeepLink && this.facilityId == null) {
            z = true;
        }
        DiningAvailabilitySearchCriteria diningAvailabilitySearchCriteriaBuild = includePrepaid.setShowViewAvailableOptionsCTA(z).setGroupOffersByProduct(true).setWheelchairRequested(this.isWheelchairRequested).build();
        this.dineAnalyticsHelper.startTimeTrackingAction(DineAnalyticsHelper.CtaType.SEARCH);
        this.dineBookingManager.searchForExplorerDiningReservationsAvailability(diningAvailabilitySearchCriteriaBuild);
    }

    private final void searchTimesBySelectedCalendar(Calendar calendar) {
        String str = this.facilityId;
        if (str == null) {
            this.dineFacilityManager.fetchAllTimes(calendar);
        } else {
            this.dineFacilityManager.fetchTimesForFacilityByDate(str, calendar);
        }
    }

    private final void setServiceErrorState(Throwable throwable) {
        ErrorMessage errorMessage = getErrorMessage(throwable);
        this.searchStateLiveData.setValue(new SearchState.ServiceError(errorMessage.getTitle(), errorMessage.getBody()));
        this.dineAnalyticsHelper.trackActionUserAlertForError(errorMessage.getTitle(), errorMessage.getBody(), this.selectedCalendar, this.selectedSearchTime, this.partySize);
    }

    static /* synthetic */ void setServiceErrorState$default(SearchViewModel searchViewModel, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        searchViewModel.setServiceErrorState(th);
    }

    private final boolean shouldShowNowCTA() {
        return this.facilityId == null && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForDineWalkUpList"), false) && isTodaySelected();
    }

    private final void showWalkUpList() {
        this.searchStateLiveData.setValue(new SearchState.ShowWalkUpList(this.partySize));
    }

    public static /* synthetic */ void startFlow$default(SearchViewModel searchViewModel, String str, String str2, String str3, String str4, DineTime dineTime, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            dineTime = null;
        }
        if ((i & 32) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 64) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((i & Uuid.SIZE_BITS) != 0) {
            bool3 = Boolean.FALSE;
        }
        if ((i & 256) != 0) {
            bool4 = Boolean.FALSE;
        }
        searchViewModel.startFlow(str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4);
    }

    public final int getCalendarDays() {
        DineSearchCalendarPresenter dineSearchCalendarPresenter = this.dineSearchCalendarPresenter;
        if (dineSearchCalendarPresenter != null) {
            return dineSearchCalendarPresenter.getCalendarDays();
        }
        return 60;
    }

    @NotNull
    public final r0<String> getFacilityNameLiveData$dine_ui_release() {
        return this.facilityNameLiveData;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<FilterIndicatorState> getFilterIndicatorLiveData$dine_ui_release() {
        return this.filterIndicatorLiveData;
    }

    @NotNull
    public final r0<Void> getOrderCreatorRequestLiveData$dine_ui_release() {
        return this.orderCreatorRequestLiveData;
    }

    @NotNull
    public final SingleLiveEventMediator<SearchState> getSearchStateLiveData$dine_ui_release() {
        return this.searchStateLiveData;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<SearchWalkUpState> getSearchWalkUpStateLiveData$dine_ui_release() {
        return this.searchWalkUpStateLiveData;
    }

    public final void hideWalkUpList() {
        if (isSelectedNowDineTime()) {
            return;
        }
        this.searchStateLiveData.setValue(SearchState.HideWalkUpList.INSTANCE);
    }

    public final boolean isPrepaymentRequired$dine_ui_release(@Nullable String facilityId) {
        Facility facility;
        if (facilityId == null) {
            return false;
        }
        com.disney.wdpro.facilityui.manager.n.e eVarJ = this.syncFacilityManager.j(facilityId);
        if (!eVarJ.isSuccess() || (facility = (Facility) eVarJ.getPayload()) == null) {
            return false;
        }
        return facility.isPrePaid();
    }

    public final void navigateToDinnerShowAvailableTimes(boolean isSignLanguageRequested, boolean isWheelchairRequested) {
        Calendar calendar = this.selectedCalendar;
        if (calendar != null) {
            if (this.selectedSearchTime == null) {
                this.selectedSearchTime = new MealPeriodDineTime(this.time, R.string.meal_period_dinner, DiningTimesHelper.DINNER_SERVER_ID, 16, 30, 23, 59);
            }
            String serviceDateWithHyphenCalendar = TimeExtensionsUtil.formatServiceDateWithHyphenCalendar(this.time, calendar);
            SearchNavigateActions searchNavigateActions = this.navigateActions;
            String str = this.facilityId;
            Intrinsics.checkNotNull(str);
            String strValueOf = String.valueOf(this.partySize);
            DineTime dineTime = this.selectedSearchTime;
            Intrinsics.checkNotNull(dineTime, "null cannot be cast to non-null type com.disney.wdpro.dine.model.DineTime");
            searchNavigateActions.toAvailableTimes(str, strValueOf, serviceDateWithHyphenCalendar, dineTime, Boolean.valueOf(isSignLanguageRequested), Boolean.valueOf(isWheelchairRequested));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onApplyFilter(@NotNull ro.q facilityFilter) {
        Intrinsics.checkNotNullParameter(facilityFilter, "facilityFilter");
        this.currentFilter = facilityFilter;
        this.filterIndicatorLiveData.setValue(hasFilter() ? FilterIndicatorState.Selected.INSTANCE : FilterIndicatorState.Unselected.INSTANCE);
        this.dineBookingManager.filterDiningSearchResults(this.searchResultList, this.currentFilter);
    }

    public final void onClearFilter() {
        this.dineAnalyticsHelper.trackActionClearFilter(this.partySize, this.selectedCalendar, this.selectedSearchTime);
        this.currentFilter = null;
        this.filterIndicatorLiveData.setValue(FilterIndicatorState.Unselected.INSTANCE);
        this.searchStateLiveData.setValue(new SearchState.FilteredResults(this.resourceWrapper.getBookingSearchResultTitle(this.showAvailableTimesScreen, this.facilityId), mapToSearchResultCardModelList(this.searchResultList), hasFilter()));
    }

    public final void onCloseFilter() {
        SearchState searchState = (SearchState) this.searchStateLiveData.getValue();
        if (searchState instanceof SearchState.AvailabilitySuccess) {
            this.filterIndicatorLiveData.setValue(FilterIndicatorState.Shown.INSTANCE);
        } else if (searchState instanceof SearchState.FilteredResults) {
            this.filterIndicatorLiveData.setValue(FilterIndicatorState.Shown.INSTANCE);
        }
    }

    public final void onCreateOrderFinished$dine_ui_release(@Nullable CreateOrderState status) {
        if (status instanceof CreateOrderState.Success) {
            onCreateDineOrderSuccess((CreateOrderState.Success) status);
        } else if (status instanceof CreateOrderState.ConflictReservation) {
            handleConflictReservation((CreateOrderState.ConflictReservation) status);
        } else if (status instanceof CreateOrderState.AgeVerificationFail) {
            handleAgeVerificationFail();
        } else if (!(status instanceof CreateOrderState.FetchProfileFail)) {
            logErrorAndNotifyErrorState(status);
        }
        this.dineAnalyticsHelper.endTimeTrackingAction();
    }

    public final void onDateSelected(@NotNull Calendar newSelectedCalendar) {
        Intrinsics.checkNotNullParameter(newSelectedCalendar, "newSelectedCalendar");
        Calendar calendar = this.selectedCalendar;
        if (calendar == null || newSelectedCalendar.compareTo(calendar) != 0) {
            this.selectedCalendar = newSelectedCalendar;
            this.selectedSearchTime = null;
            searchTimesBySelectedCalendar(newSelectedCalendar);
            this.dineAnalyticsHelper.trackActionSearchCalendar(this.partySize, newSelectedCalendar, (String) this.facilityNameLiveData.getValue(), this.facilityId);
        }
    }

    @Subscribe
    public final void onDineTimeInfoRetrieved(@NotNull DineFacilityManager.FetchTimesForFacilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            List<DineTime> payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            List<DineTime> list = payload;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                DineTime dineTime = (DineTime) it.next();
                Intrinsics.checkNotNull(dineTime);
                String formattedDineTimeLabel = this.resourceWrapper.getFormattedDineTimeLabel(dineTime);
                DineTime dineTime2 = this.selectedSearchTime;
                if (dineTime2 != null && Intrinsics.areEqual(dineTime, dineTime2)) {
                    z = true;
                }
                arrayList.add(new KTimeSliderItem(dineTime, formattedDineTimeLabel, z));
            }
            List listAsMutableList = TypeIntrinsics.asMutableList(arrayList);
            KTimeSliderItem kTimeSliderItemNowTimeSliderItem = nowTimeSliderItem();
            if (kTimeSliderItemNowTimeSliderItem != null) {
                listAsMutableList.add(0, kTimeSliderItemNowTimeSliderItem);
            }
            SingleLiveEventMediator<SearchState> singleLiveEventMediator = this.searchStateLiveData;
            Calendar calendar = this.selectedCalendar;
            Intrinsics.checkNotNull(calendar);
            singleLiveEventMediator.setValue(new SearchState.DateSelected(calendar, listAsMutableList, this.showAvailableTimesScreen, this.showDinnerShowLanding));
        }
    }

    public final void onDoneFilter() {
        this.filterIndicatorLiveData.setValue(FilterIndicatorState.Shown.INSTANCE);
    }

    @Subscribe
    public final void onFilterAppliedResponse(@NotNull DineBookingManager.DiningSearchFilterEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            Objects.toString(event.getThrowable());
            return;
        }
        List<DineBookingSearchResult> payload = event.getPayload();
        this.dineAnalyticsHelper.trackActionApplyFilter(this.partySize, this.selectedCalendar, this.selectedSearchTime, this.facilityId, this.currentFilter, this.searchResultList.size(), Intrinsics.areEqual(this.filterIndicatorLiveData.getValue(), FilterIndicatorState.Shown.INSTANCE));
        if (com.disney.wdpro.commons.utils.d.a(payload)) {
            this.searchStateLiveData.setValue(new SearchState.FilteredResultsEmpty(this.resourceWrapper.getEmptyFilterMessage()));
            return;
        }
        SingleLiveEventMediator<SearchState> singleLiveEventMediator = this.searchStateLiveData;
        String bookingSearchResultTitle = this.resourceWrapper.getBookingSearchResultTitle(this.showAvailableTimesScreen, this.facilityId);
        Intrinsics.checkNotNull(payload);
        singleLiveEventMediator.setValue(new SearchState.FilteredResults(bookingSearchResultTitle, mapToSearchResultCardModelList(payload), hasFilter()));
    }

    public final void onLoadingState(boolean isEnableInputWidgets) {
        this.searchWalkUpStateLiveData.setValue(isEnableInputWidgets ? SearchWalkUpState.InputWidgetsEnabled.INSTANCE : SearchWalkUpState.InputWidgetsDisabled.INSTANCE);
    }

    public final void onLoginResult(@Nullable Integer resultCode) {
        if (resultCode == null || resultCode.intValue() != -1) {
            setServiceErrorState$default(this, null, 1, null);
        } else if (isSelectedNowDineTime()) {
            showWalkUpList();
        } else {
            executeCreateDineOrder$default(this, null, 1, null);
        }
    }

    public final void onOpenFilter() {
        this.filterIndicatorLiveData.setValue(FilterIndicatorState.Hidden.INSTANCE);
        this.dineAnalyticsHelper.trackActionSearchFilter(this.partySize, this.selectedCalendar, this.selectedSearchTime, this.facilityId);
        this.dineAnalyticsHelper.trackStateResultsFilter(this.partySize, this.selectedCalendar, this.selectedSearchTime);
    }

    public final void onPartySizeChanged(int newPartySize) {
        this.partySize = newPartySize;
        SearchState searchState = (SearchState) this.searchStateLiveData.getValue();
        if (searchState instanceof SearchState.StartSearch) {
            this.searchStateLiveData.setValue(new SearchState.PartySizeSelected(this.partySize));
            return;
        }
        if (searchState instanceof SearchState.PartySizeSelected) {
            this.searchStateLiveData.setValue(SearchState.PartySizeChangedPreSearch.INSTANCE);
            return;
        }
        if (searchState instanceof SearchState.PartySizeChangedPreSearch) {
            this.searchStateLiveData.setValue(SearchState.PartySizeChangedPreSearch.INSTANCE);
            return;
        }
        if (searchState instanceof SearchState.NoSchedulesFound) {
            searchAvailability();
            return;
        }
        if (searchState instanceof SearchState.NoAvailabilityFound) {
            searchAvailability();
            return;
        }
        if (searchState instanceof SearchState.AvailabilitySuccess) {
            searchAvailability();
            return;
        }
        if (searchState instanceof SearchState.AvailabilityError) {
            searchAvailability();
            return;
        }
        if (searchState instanceof SearchState.FilteredResults) {
            searchAvailability();
            return;
        }
        if (searchState instanceof SearchState.FilteredResultsEmpty) {
            searchAvailability();
            return;
        }
        if (searchState instanceof SearchState.DateSelected) {
            searchAvailability();
        } else if (searchState instanceof SearchState.ShowWalkUpList) {
            searchAvailability();
        } else if (searchState instanceof SearchState.HideWalkUpList) {
            searchAvailability();
        }
    }

    public final void onQueueComplete() {
        this.searchStateLiveData.setValue(SearchState.QueueItComplete.INSTANCE);
        this.dineAnalyticsHelper.startTimeTrackingAction(DineAnalyticsHelper.CtaType.RESERVE_DINING);
        this.dineAnalyticsHelper.trackStateSearch();
        loadFacility();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onRestore$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onRestore$dine_ui_release(bundle);
        this.facilityId = bundle.getString(FACILITY_ID_KEY);
        this.partySize = bundle.getInt(PARTY_SIZE_KEY, 0);
        this.isDeepLink = bundle.getBoolean(IS_DEEP_LINK_KEY);
        this.showAvailableTimesScreen = bundle.getBoolean(SHOW_AVAILABLE_TIMES_SCREEN_KEY);
        this.showDinnerShowLanding = bundle.getBoolean(SHOW_DINNER_SHOW_LANDING);
        this.isSignLanguageRequested = bundle.getBoolean(IS_SIGN_LANGUAGE_REQUESTED);
        this.isWheelchairRequested = bundle.getBoolean(IS_WHEELCHAIR_REQUESTED);
        if (bundle.containsKey(SELECTED_CALENDAR_KEY)) {
            Object obj = bundle.get(SELECTED_CALENDAR_KEY);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.Calendar");
            this.selectedCalendar = (Calendar) obj;
        }
        if (bundle.containsKey(SELECTED_SEARCH_TIME_KEY)) {
            Object obj2 = bundle.get(SELECTED_SEARCH_TIME_KEY);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.dine.model.DineTime");
            this.selectedSearchTime = (DineTime) obj2;
        }
        if (bundle.containsKey(CURRENT_FILTER_KEY)) {
            Object obj3 = bundle.get(CURRENT_FILTER_KEY);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FacilityFilter");
            this.currentFilter = (ro.q) obj3;
        }
    }

    public final void onResultCardSelected(@NotNull SearchResultCardRecyclerModel selectedResult, int position) {
        String str;
        Intrinsics.checkNotNullParameter(selectedResult, "selectedResult");
        Map<ExplorerDiningProduct, List<SearchResultTimeModel>> searchResultTimeMap = selectedResult.getSearchResultTimeMap();
        Intrinsics.checkNotNull(searchResultTimeMap);
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        int i = this.partySize;
        Calendar calendar = this.selectedCalendar;
        DineTime dineTime = this.selectedSearchTime;
        ro.x dinePackageFinderItem = selectedResult.getDinePackageFinderItem();
        if (dinePackageFinderItem == null || (name = dinePackageFinderItem.getName()) == null) {
            ro.x facilityFinderItem = selectedResult.getFacilityFinderItem();
            if (facilityFinderItem != null) {
                String name = facilityFinderItem.getName();
                str = name;
            } else {
                str = null;
            }
        } else {
            str = name;
        }
        ro.x dinePackageFinderItem2 = selectedResult.getDinePackageFinderItem();
        String name2 = dinePackageFinderItem2 != null ? dinePackageFinderItem2.getName() : null;
        ro.x facilityFinderItem2 = selectedResult.getFacilityFinderItem();
        String name3 = facilityFinderItem2 != null ? facilityFinderItem2.getName() : null;
        ro.x facilityFinderItem3 = selectedResult.getFacilityFinderItem();
        String id = facilityFinderItem3 != null ? facilityFinderItem3.getId() : null;
        ro.q qVar = this.currentFilter;
        Boolean showViewAvailableOptionsCTA = selectedResult.getShowViewAvailableOptionsCTA();
        Boolean bool = Boolean.TRUE;
        DineAnalyticsHelper.trackActionSearchResultsSelectBookTime$default(dineAnalyticsHelper, i, calendar, dineTime, null, str, name3, name2, id, qVar, position, DineAnalyticsHelper.DINE_SEARCH_LINK_TYPE_CONTENT, Intrinsics.areEqual(showViewAvailableOptionsCTA, bool), 8, null);
        ro.x finderItem = selectedResult.getFinderItem();
        ro.x childFinderItem = selectedResult.getChildFinderItem();
        String adultPrice = selectedResult.getAdultPrice();
        Map<String, List<SearchResultTimeModel>> categoryMap = selectedResult.getCategoryMap();
        Intrinsics.checkNotNull(categoryMap);
        onNavigateToRestaurantDetail$default(this, finderItem, childFinderItem, adultPrice, searchResultTimeMap, categoryMap, null, Boolean.valueOf(Intrinsics.areEqual(selectedResult.getShowViewAvailableOptionsCTA(), bool)), 32, null);
    }

    public final void onResultTimeSelected(@Nullable ExplorerDiningProduct product, @NotNull SearchResultTimeModel searchResultTimeModel, @NotNull SearchResultCardRecyclerModel selectedResult, @NotNull List<SearchResultCardRecyclerModel> resultList, int position) {
        String name;
        Intrinsics.checkNotNullParameter(searchResultTimeModel, "searchResultTimeModel");
        Intrinsics.checkNotNullParameter(selectedResult, "selectedResult");
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        this.selectedProduct = product;
        this.selectedResultCardModel = selectedResult;
        this.selectedResultTime = searchResultTimeModel;
        Iterator<T> it = resultList.iterator();
        while (it.hasNext()) {
            ((SearchResultCardRecyclerModel) it.next()).setEnabled(false);
        }
        selectedResult.setEnabled(true);
        selectedResult.setShowProgress(true);
        this.searchStateLiveData.setValue(SearchState.ResultTimeSelected.INSTANCE);
        executeCreateDineOrder(selectedResult);
        this.dineAnalyticsHelper.startTimeTrackingAction(DineAnalyticsHelper.CtaType.TIME_BRICK);
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        int i = this.partySize;
        Calendar calendar = this.selectedCalendar;
        if (product == null || (name = product.getName()) == null) {
            ro.x facilityFinderItem = selectedResult.getFacilityFinderItem();
            name = facilityFinderItem != null ? facilityFinderItem.getName() : null;
        }
        ro.x dinePackageFinderItem = selectedResult.getDinePackageFinderItem();
        String name2 = dinePackageFinderItem != null ? dinePackageFinderItem.getName() : null;
        ro.x facilityFinderItem2 = selectedResult.getFacilityFinderItem();
        String id = facilityFinderItem2 != null ? facilityFinderItem2.getId() : null;
        ro.x facilityFinderItem3 = selectedResult.getFacilityFinderItem();
        DineAnalyticsHelper.trackActionSearchResultsSelectBookTime$default(dineAnalyticsHelper, i, calendar, null, searchResultTimeModel, name, facilityFinderItem3 != null ? facilityFinderItem3.getName() : null, name2, id, this.currentFilter, position, DineAnalyticsHelper.DINE_SEARCH_LINK_TYPE_PRIMARY_BUTTON, Intrinsics.areEqual(selectedResult.getShowViewAvailableOptionsCTA(), Boolean.TRUE), 4, null);
    }

    public final void onResultsScrollDetected(boolean resultsVisible) {
        SearchState searchState = (SearchState) this.searchStateLiveData.getValue();
        if (y.b(this.facilityId)) {
            if ((searchState instanceof SearchState.AvailabilitySuccess) || (searchState instanceof SearchState.FilteredResults)) {
                this.filterIndicatorLiveData.setValue(resultsVisible ? FilterIndicatorState.Shown.INSTANCE : FilterIndicatorState.Hidden.INSTANCE);
            }
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onResume() {
        super.onResume();
        SearchState searchState = (SearchState) this.searchStateLiveData.getValue();
        if (searchState instanceof SearchState.CreateDineOrderSuccess) {
            searchAvailability();
        } else if (searchState instanceof SearchState.LoadingMain) {
            loadFacility();
        } else if (searchState == null) {
            loadFacility();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onSaveInstance$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onSaveInstance$dine_ui_release(bundle);
        bundle.putString(FACILITY_ID_KEY, this.facilityId);
        bundle.putInt(PARTY_SIZE_KEY, this.partySize);
        bundle.putBoolean(IS_DEEP_LINK_KEY, this.isDeepLink);
        bundle.putBoolean(SHOW_AVAILABLE_TIMES_SCREEN_KEY, this.showAvailableTimesScreen);
        bundle.putBoolean(SHOW_DINNER_SHOW_LANDING, this.showDinnerShowLanding);
        bundle.putBoolean(IS_SIGN_LANGUAGE_REQUESTED, this.isSignLanguageRequested);
        bundle.putBoolean(IS_WHEELCHAIR_REQUESTED, this.isWheelchairRequested);
        Calendar calendar = this.selectedCalendar;
        if (calendar != null) {
            bundle.putSerializable(SELECTED_CALENDAR_KEY, calendar);
        }
        DineTime dineTime = this.selectedSearchTime;
        if (dineTime != null) {
            bundle.putSerializable(SELECTED_SEARCH_TIME_KEY, dineTime);
        }
        ro.q qVar = this.currentFilter;
        if (qVar != null) {
            bundle.putSerializable(CURRENT_FILTER_KEY, qVar);
        }
    }

    @Subscribe
    public final void onSearchAvailabilityResponse(@NotNull DineBookingManager.DineBookingSearchResultsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Throwable throwable = event.getThrowable();
        if (event.isSuccess()) {
            List<DineBookingSearchResult> payload = event.getPayload();
            if (payload.isEmpty()) {
                this.searchStateLiveData.setValue(new SearchState.NoAvailabilityFound(getNoAvailabilityMessage()));
                this.dineAnalyticsHelper.trackActionUserAlertForError("", getNoAvailabilityMessage(), this.selectedCalendar, this.selectedSearchTime, this.partySize);
                recordDineSearchErrorEvent(throwable, "onSearchAvailabilityResponse");
            } else {
                Intrinsics.checkNotNull(payload);
                List<DineBookingSearchResult> list = payload;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((DineBookingSearchResult) obj).getAvailableTimes() != null) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (((DineBookingSearchResult) obj2).getUnavailableReason() != null) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((DineBookingSearchResult) it.next()).getUnavailableReason());
                }
                if (!arrayList.isEmpty()) {
                    this.searchResultList = arrayList;
                    mapAndFillResultList();
                } else if (this.facilityId == null || !arrayList3.contains(DineAvailabilityPresenter.REASON_NO_SCHEDULE_FOR_DATE_TIME)) {
                    this.searchStateLiveData.setValue(new SearchState.NoAvailabilityFound(getNoAvailabilityMessage()));
                    this.dineAnalyticsHelper.trackActionUserAlertForError("", getNoAvailabilityMessage(), this.selectedCalendar, this.selectedSearchTime, this.partySize);
                    recordDineSearchErrorEvent(throwable, "onSearchAvailabilityResponse");
                } else {
                    this.searchStateLiveData.setValue(new SearchState.NoSchedulesFound(getNoSchedulesMessage()));
                    this.dineAnalyticsHelper.trackActionUserAlertForError("", getNoSchedulesMessage(), this.selectedCalendar, this.selectedSearchTime, this.partySize);
                    recordDineSearchErrorEvent(throwable, "onSearchAvailabilityResponse");
                }
            }
            this.dineAnalyticsHelper.trackStateMakeReservationList(this.partySize, this.selectedCalendar, this.selectedSearchTime, this.facilityId, this.currentFilter, this.searchResultList, this.showAvailableTimesScreen);
        } else {
            recordDineSearchErrorEvent(throwable, "onSearchAvailabilityResponse");
            SingleLiveEventMediator<SearchState> singleLiveEventMediator = this.searchStateLiveData;
            BookingErrorMessageHandler bookingErrorMessageHandler = this.bookingErrorMessageHandler;
            BookingApiErrorType bookingApiErrorType = BookingApiErrorType.UNKNOWN_NEW_BOOKING_CREATE_ORDER_ERROR;
            singleLiveEventMediator.setValue(new SearchState.AvailabilityError(BookingErrorMessageHandler.getMessage$default(bookingErrorMessageHandler, bookingApiErrorType, null, null, 6, null).getBody()));
            this.dineAnalyticsHelper.trackActionUserAlertForError("", BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, bookingApiErrorType, null, null, 6, null).getBody(), this.selectedCalendar, this.selectedSearchTime, this.partySize);
        }
        this.dineAnalyticsHelper.endTimeTrackingAction();
    }

    public final void onSearchCalendarInfoRetrieved$dine_ui_release(@Nullable com.disney.wdpro.commons.t<SearchCalendarInfo> searchCalendarInfoEvent) {
        List<n70.e> openDates;
        SearchCalendarInfo payload;
        n70.e eVar = null;
        Object obj = null;
        eVar = null;
        if (searchCalendarInfoEvent == null || !searchCalendarInfoEvent.isSuccess()) {
            recordDineSearchErrorEvent(searchCalendarInfoEvent != null ? searchCalendarInfoEvent.getThrowable() : null, "onSearchCalendarInfoRetrieved");
            if (searchCalendarInfoEvent != null) {
                searchCalendarInfoEvent.getThrowable();
            }
        } else {
            this.dineSearchCalendarPresenter = searchCalendarInfoEvent.getPayload().getSearchCalendarPresenter();
        }
        DineSearchCalendarPresenter dineSearchCalendarPresenter = this.dineSearchCalendarPresenter;
        int calendarDays = dineSearchCalendarPresenter != null ? dineSearchCalendarPresenter.getCalendarDays() : 60;
        Calendar calendarI = this.time.i();
        Object objClone = calendarI.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.GregorianCalendar");
        GregorianCalendar gregorianCalendar = (GregorianCalendar) objClone;
        gregorianCalendar.add(5, calendarDays);
        SearchRestaurantDates searchRestaurantDates = (searchCalendarInfoEvent == null || (payload = searchCalendarInfoEvent.getPayload()) == null) ? null : payload.getSearchRestaurantDates();
        com.disney.wdpro.support.calendar.configurations.o oVarF = searchRestaurantDates == null ? new com.disney.wdpro.support.calendar.configurations.o.a().d(calendarI).b(gregorianCalendar).e(this.time.F()).h(this.resourceWrapper.getCalendarMainHeaderLabel()).f() : createOpenClosedDiningCalendarConfig(searchRestaurantDates, gregorianCalendar);
        this.calendarConfiguration = oVarF;
        if (oVarF == null) {
            if (searchCalendarInfoEvent != null) {
                searchCalendarInfoEvent.getThrowable();
            }
            recordDineSearchErrorEvent(searchCalendarInfoEvent != null ? searchCalendarInfoEvent.getThrowable() : null, "onSearchCalendarInfoRetrieved");
            return;
        }
        SingleLiveEventMediator<SearchState> singleLiveEventMediator = this.searchStateLiveData;
        Intrinsics.checkNotNull(oVarF);
        singleLiveEventMediator.setValue(new SearchState.StartSearch(oVarF, this.showAvailableTimesScreen, this.showDinnerShowLanding));
        int i = this.partySize;
        if (i > 0) {
            this.searchStateLiveData.setValue(new SearchState.PartySizeSelected(i));
        }
        Calendar calendar = this.selectedCalendar;
        if (calendar != null) {
            if (searchRestaurantDates != null && (openDates = searchRestaurantDates.getOpenDates()) != null) {
                for (Object obj2 : openDates) {
                    if (com.disney.wdpro.support.calendar.d.d((n70.e) obj2, calendar)) {
                        obj = obj2;
                        break;
                    }
                }
                eVar = (n70.e) obj;
            }
            if (this.facilityId == null || eVar != null) {
                searchTimesBySelectedCalendar(calendar);
            }
        }
        if (this.selectedSearchTime != null) {
            searchAvailability();
        }
        this.dineAnalyticsHelper.endTimeTrackingAction();
    }

    public final void onServiceErrorRetry() {
        searchAvailability();
    }

    public final void onTimeSelected(@NotNull KTimeSliderItem timeItem) {
        Intrinsics.checkNotNullParameter(timeItem, "timeItem");
        this.selectedSearchTime = timeItem.getDineTime();
        searchAvailability();
    }

    public final void onViewAvailableOptionsSelected(@NotNull SearchResultCardRecyclerModel selectedResult) {
        String id;
        Intrinsics.checkNotNullParameter(selectedResult, "selectedResult");
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        int i = this.partySize;
        Calendar calendar = this.selectedCalendar;
        DineTime dineTime = this.selectedSearchTime;
        ro.x finderItem = selectedResult.getFinderItem();
        String name = finderItem != null ? finderItem.getName() : null;
        ro.x finderItem2 = selectedResult.getFinderItem();
        DineAnalyticsHelper.trackActionViewAvailableOptions$default(dineAnalyticsHelper, i, calendar, dineTime, null, name, finderItem2 != null ? finderItem2.getId() : null, 0, DineAnalyticsHelper.DINE_SEARCH_DINE_PACKAGES_LINK_TYPE_PRIMARY_BUTTON, 72, null);
        ro.x finderItem3 = selectedResult.getFinderItem();
        if (finderItem3 == null || (id = finderItem3.getId()) == null) {
            return;
        }
        if (StringsKt.contains((CharSequence) id, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
            navigateToDinnerShowLanding(id);
        } else {
            navigateToDinePackageAvailableTimes(selectedResult);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    public final void startFlow(@Nullable String facilityId, @Nullable String partySize, @Nullable String date, @Nullable String completionDeepLink, @Nullable DineTime dineTime, @Nullable Boolean isDeepLink, @Nullable Boolean showAvailableTimesScreen, @Nullable Boolean isSignLanguageRequested, @Nullable Boolean isWheelchairRequested) {
        boolean z;
        int i;
        String string;
        this.facilityId = facilityId;
        this.completionDeepLink = completionDeepLink;
        Boolean bool = Boolean.TRUE;
        this.isDeepLink = Intrinsics.areEqual(isDeepLink, bool);
        this.showAvailableTimesScreen = Intrinsics.areEqual(showAvailableTimesScreen, bool);
        int i2 = 0;
        if (Intrinsics.areEqual(showAvailableTimesScreen, Boolean.FALSE)) {
            if (facilityId != null ? StringsKt.contains((CharSequence) facilityId, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true) : false) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.showDinnerShowLanding = z;
        this.isSignLanguageRequested = Intrinsics.areEqual(isSignLanguageRequested, bool);
        this.isWheelchairRequested = Intrinsics.areEqual(isWheelchairRequested, bool);
        if (Intrinsics.areEqual(isDeepLink, bool)) {
            if (!(facilityId == null || facilityId.length() == 0)) {
                if (!Intrinsics.areEqual(facilityId != null ? StringsKt.trim((CharSequence) facilityId).toString() : null, "")) {
                    if (partySize != null) {
                        try {
                            i = 20;
                            if (Integer.parseInt(partySize) <= 20) {
                                if (Integer.parseInt(partySize) > 0) {
                                    i = Integer.parseInt(partySize);
                                } else {
                                    i = 1;
                                }
                            }
                        } catch (NumberFormatException unused) {
                        }
                    } else {
                        i = 1;
                    }
                    this.partySize = i;
                    if (this.selectedCalendar == null) {
                        this.selectedCalendar = this.time.i();
                    }
                    if (date != null && (string = StringsKt.trim((CharSequence) date).toString()) != null) {
                        if (!(string.length() == 0)) {
                            i2 = 1;
                        }
                    }
                    if (i2 != 0) {
                        try {
                            try {
                                Calendar calendar = this.selectedCalendar;
                                Intrinsics.checkNotNull(calendar);
                                calendar.setTime(this.time.m().parse(date));
                            } catch (ParseException unused2) {
                                this.selectedCalendar = null;
                            }
                        } catch (ParseException unused3) {
                            Calendar calendar2 = this.selectedCalendar;
                            Intrinsics.checkNotNull(calendar2);
                            calendar2.setTime(this.time.y().parse(date));
                        }
                    }
                    if (dineTime != null) {
                        this.selectedSearchTime = dineTime;
                    }
                }
            }
            SingleLiveEventMediator<SearchState> singleLiveEventMediator = this.searchStateLiveData;
            BookingErrorMessageHandler bookingErrorMessageHandler = this.bookingErrorMessageHandler;
            BookingApiErrorType bookingApiErrorType = BookingApiErrorType.UNKNOWN;
            singleLiveEventMediator.setValue(new SearchState.DeepLinkError(BookingErrorMessageHandler.getMessage$default(bookingErrorMessageHandler, bookingApiErrorType, null, null, 6, null).getBody()));
            this.dineAnalyticsHelper.trackActionUserAlertForError("", BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, bookingApiErrorType, null, null, 6, null).getBody(), this.selectedCalendar, this.selectedSearchTime, partySize != null ? Integer.parseInt(partySize) : 0);
            return;
        }
        if (needsToQueue() && ((!Intrinsics.areEqual(isDeepLink, Boolean.TRUE) || !this.showDinnerShowLanding) && Intrinsics.areEqual(showAvailableTimesScreen, Boolean.FALSE))) {
            this.searchStateLiveData.setValue(SearchState.LoadingQueueIt.INSTANCE);
            return;
        }
        this.searchStateLiveData.setValue(SearchState.LoadingMain.INSTANCE);
        this.dineAnalyticsHelper.startTimeTrackingAction(DineAnalyticsHelper.CtaType.RESERVE_DINING);
        this.dineAnalyticsHelper.trackStateSearch();
    }

    public final void onResultCardSelected(@NotNull WalkUpSearchResultDA.Model walkUpSearchResult) {
        Intrinsics.checkNotNullParameter(walkUpSearchResult, "walkUpSearchResult");
        if (this.searchWalkUpStateLiveData.getValue() instanceof SearchWalkUpState.InputWidgetsEnabled) {
            this.searchWalkUpStateLiveData.setValue(null);
            onNavigateToRestaurantDetail$default(this, walkUpSearchResult.getFinderItem(), null, null, null, null, walkUpSearchResult, null, 94, null);
        }
    }
}
