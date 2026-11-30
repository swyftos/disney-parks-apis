package com.disney.wdpro.dine.mvvm.modify.search;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.DineAvailabilityPresenter;
import com.disney.wdpro.dine.model.DineSearchCalendarPresenter;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.model.TimeIntervalDineTime;
import com.disney.wdpro.dine.model.TimeSliderItem;
import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceDineReservation;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenAction;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.binder.CalendarViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.CenteredTextViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.EmptyViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.LoaderWithTextViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.SimpleTextViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.StepperNumberPickerViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.SubtitleViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.TimePickerViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.WarningMessageViewBinder;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderState;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.common.model.CalendarExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.TimeExtensionsUtil;
import com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel;
import com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModelExtKt;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailModel;
import com.disney.wdpro.dine.service.manager.DineAvailabilityStatus;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineSearchCalendarManager;
import com.disney.wdpro.dine.service.manager.SearchCalendarInfo;
import com.disney.wdpro.dine.service.manager.error.BookingApiErrorType;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.service.manager.error.ErrorMessage;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.DineUtils;
import com.disney.wdpro.dine.view.TimeSliderAdapter;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.disney.wdpro.service.business.dining.DineAvailabilityOffer;
import com.disney.wdpro.service.business.dining.Warning;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.ResortReservation;
import com.disney.wdpro.service.model.dining.addons.DiningItemAddOns;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.disney.wdpro.service.utils.Currency;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.common.base.p;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.ReaderJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u009a\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\b\u0006*\u0004ð\u0001ó\u0001\u0018\u0000 ö\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004÷\u0001ö\u0001Bi\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020#H\u0002¢\u0006\u0004\b+\u0010%J\u000f\u0010,\u001a\u00020#H\u0002¢\u0006\u0004\b,\u0010%J\u000f\u0010-\u001a\u00020#H\u0002¢\u0006\u0004\b-\u0010%J\u000f\u0010.\u001a\u00020#H\u0002¢\u0006\u0004\b.\u0010%J\u0013\u00100\u001a\u00020#*\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020#H\u0002¢\u0006\u0004\b2\u0010%J\u000f\u00103\u001a\u00020#H\u0002¢\u0006\u0004\b3\u0010%J\u000f\u00104\u001a\u00020#H\u0002¢\u0006\u0004\b4\u0010%J\u000f\u00105\u001a\u00020#H\u0002¢\u0006\u0004\b5\u0010%J\u000f\u00106\u001a\u00020#H\u0002¢\u0006\u0004\b6\u0010%J\u001f\u0010:\u001a\u00020#2\u000e\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u000107H\u0002¢\u0006\u0004\b:\u0010;J%\u0010?\u001a\u00020#2\u0014\u0010>\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<\u0018\u000107H\u0002¢\u0006\u0004\b?\u0010;J\u0019\u0010B\u001a\u0004\u0018\u00010&2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ#\u0010F\u001a\b\u0012\u0004\u0012\u00020=0E2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020=0<H\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020#H\u0002¢\u0006\u0004\bH\u0010%J\u001f\u0010K\u001a\u00020#2\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020I\u0018\u000107H\u0002¢\u0006\u0004\bK\u0010;J\u0019\u0010O\u001a\u00020N2\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bO\u0010PJ'\u0010V\u001a\u00020N2\f\u0010S\u001a\b\u0018\u00010QR\u00020R2\b\u0010U\u001a\u0004\u0018\u00010TH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020#2\u0006\u0010X\u001a\u00020&H\u0002¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020#H\u0002¢\u0006\u0004\b[\u0010%J)\u0010a\u001a\u00020`2\u0010\u0010^\u001a\f\u0012\b\u0012\u00060\\R\u00020]0E2\u0006\u0010_\u001a\u00020NH\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020#H\u0002¢\u0006\u0004\bc\u0010%J\u000f\u0010d\u001a\u00020 H\u0002¢\u0006\u0004\bd\u0010\"J\u001f\u0010h\u001a\u00020 2\u0006\u0010f\u001a\u00020e2\u0006\u0010g\u001a\u00020eH\u0002¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020#2\u0006\u0010j\u001a\u00020eH\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020#H\u0002¢\u0006\u0004\bm\u0010%J\u0017\u0010o\u001a\u00020e2\u0006\u0010n\u001a\u00020NH\u0002¢\u0006\u0004\bo\u0010pJ\u001b\u0010s\u001a\u00020#2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010qH\u0002¢\u0006\u0004\bs\u0010tJ\u0019\u0010x\u001a\u00020w2\b\u0010v\u001a\u0004\u0018\u00010uH\u0002¢\u0006\u0004\bx\u0010yJ\u0014\u0010{\u001a\u00020#*\u00020zH\u0086\u0002¢\u0006\u0004\b{\u0010|J\u0013\u0010~\u001a\b\u0012\u0004\u0012\u00020/0}¢\u0006\u0004\b~\u0010\u007fJ\u0015\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020N0}¢\u0006\u0005\b\u0080\u0001\u0010\u007fJ\u0018\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010}H\u0000¢\u0006\u0005\b\u0082\u0001\u0010\u007fJ\u000f\u0010\u0084\u0001\u001a\u00020#¢\u0006\u0005\b\u0084\u0001\u0010%J\u001a\u0010\u0087\u0001\u001a\u00020#2\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001a\u0010\u0089\u0001\u001a\u00020#2\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u0088\u0001J\u000f\u0010\u008a\u0001\u001a\u00020#¢\u0006\u0005\b\u008a\u0001\u0010%J\u001b\u0010\u008c\u0001\u001a\u00020#2\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010e¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001a\u0010\u008f\u0001\u001a\u00020#2\u0007\u0010\u008e\u0001\u001a\u00020eH\u0016¢\u0006\u0005\b\u008f\u0001\u0010lJ\u001a\u0010\u0090\u0001\u001a\u00020#2\u0007\u0010\u008e\u0001\u001a\u00020eH\u0016¢\u0006\u0005\b\u0090\u0001\u0010lJ)\u0010\u0094\u0001\u001a\u00020N2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010 2\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001d\u0010\u0097\u0001\u001a\u00020#2\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J:\u0010\u009f\u0001\u001a\u00020#2\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010\u009c\u0001\u001a\u00030\u009b\u00012\u0007\u0010\u009d\u0001\u001a\u00020`2\u0007\u0010\u009e\u0001\u001a\u00020eH\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001b\u0010¢\u0001\u001a\u00020#2\b\u0010r\u001a\u0004\u0018\u00010qH\u0000¢\u0006\u0005\b¡\u0001\u0010tJ0\u0010¥\u0001\u001a\u00020#2\u0007\u0010\u009d\u0001\u001a\u00020`2\n\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00012\u0007\u0010\u009e\u0001\u001a\u00020eH\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001b\u0010¨\u0001\u001a\u00020#2\u0007\u0010§\u0001\u001a\u00020`H\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010ª\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010«\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010¬\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u00ad\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010®\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010¯\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010°\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010±\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010²\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010³\u0001R\u0018\u0010r\u001a\u00030´\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\br\u0010µ\u0001R\u0019\u0010¶\u0001\u001a\u00020e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\"\u0010¹\u0001\u001a\u000b\u0012\u0005\u0012\u00030¸\u0001\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001b\u0010»\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R/\u0010½\u0001\u001a\u00020e8\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0006\b½\u0001\u0010·\u0001\u0012\u0005\bÁ\u0001\u0010%\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0005\bÀ\u0001\u0010lR(\u0010Â\u0001\u001a\u00020 8\u0000@\u0000X\u0080.¢\u0006\u0017\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0005\bÄ\u0001\u0010\"\"\u0006\bÅ\u0001\u0010Æ\u0001R)\u0010Ç\u0001\u001a\u00020=8\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010\u0098\u0001R!\u0010Ì\u0001\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010º\u0001R\u0017\u0010Í\u0001\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010¼\u0001R\u0017\u0010Î\u0001\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010¼\u0001R+\u0010Ò\u0001\u001a\u0016\u0012\u0005\u0012\u00030Ð\u00010Ï\u0001j\n\u0012\u0005\u0012\u00030Ð\u0001`Ñ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R!\u0010Ù\u0001\u001a\u00030Ô\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R\u001d\u0010Ú\u0001\u001a\b\u0012\u0004\u0012\u00020z0<8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010º\u0001R\u001f\u0010Ý\u0001\u001a\n\u0012\u0005\u0012\u00030Ü\u00010Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R#\u0010ß\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000208070}8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u001f\u0010á\u0001\u001a\n\u0012\u0005\u0012\u00030Ü\u00010Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010Þ\u0001R\u0080\u0001\u0010ã\u0001\u001ak\u0012g\u0012e\u0012+\u0012)\u0012\r\u0012\u000b â\u0001*\u0004\u0018\u00010=0= â\u0001*\u0013\u0012\r\u0012\u000b â\u0001*\u0004\u0018\u00010=0=\u0018\u00010E0< â\u0001*1\u0012+\u0012)\u0012\r\u0012\u000b â\u0001*\u0004\u0018\u00010=0= â\u0001*\u0013\u0012\r\u0012\u000b â\u0001*\u0004\u0018\u00010=0=\u0018\u00010E0<\u0018\u000107070}8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010à\u0001R\u001e\u0010å\u0001\u001a\t\u0012\u0004\u0012\u00020/0ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u001f\u0010ç\u0001\u001a\n\u0012\u0005\u0012\u00030Ü\u00010Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010Þ\u0001RD\u0010è\u0001\u001a/\u0012+\u0012)\u0012\r\u0012\u000b â\u0001*\u0004\u0018\u00010I0I â\u0001*\u0013\u0012\r\u0012\u000b â\u0001*\u0004\u0018\u00010I0I\u0018\u000107070}8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010à\u0001R'\u0010ê\u0001\u001a\n\u0012\u0005\u0012\u00030é\u00010Û\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bê\u0001\u0010Þ\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R\u001d\u0010í\u0001\u001a\b\u0012\u0004\u0012\u00020q0}8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0001\u0010à\u0001R\u001e\u0010î\u0001\u001a\t\u0012\u0004\u0012\u00020N0Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010Þ\u0001R\u001f\u0010ï\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010Þ\u0001R\u0018\u0010ñ\u0001\u001a\u00030ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u0018\u0010ô\u0001\u001a\u00030ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001¨\u0006ø\u0001"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/mvvm/common/view/DisneyCalendarDefaultOnDateSelectedListener;", "Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$ClickListener;", "Lcom/disney/wdpro/dine/view/TimeSliderAdapter$OnTimeClickedListener;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "dineBookingManager", "Lcom/disney/wdpro/dine/mvvm/modify/search/resources/ModifyResources;", "resources", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFlowNavigator;", "navigator", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "orderCreator", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;", "modifySessionProvider", "Lcom/disney/wdpro/dine/service/manager/DineSearchCalendarManager;", "dineSearchCalendarManager", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "dineCrashHelper", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "bookingErrorMessageHandler", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dine/service/manager/DineBookingManager;Lcom/disney/wdpro/dine/mvvm/modify/search/resources/ModifyResources;Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFlowNavigator;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;Lcom/disney/wdpro/dine/service/manager/DineSearchCalendarManager;Lcom/disney/wdpro/dine/util/DineCrashHelper;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;)V", "Ljava/util/Calendar;", "getOriginalReservationDateTime", "()Ljava/util/Calendar;", "", "bindStateWithSources", "()V", "", "text", "Lcom/disney/wdpro/dine/mvvm/common/binder/LoaderWithTextViewBinder$Model;", "createLoaderWithText", "(Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/common/binder/LoaderWithTextViewBinder$Model;", "addTimePickerTitle", "addTimePickerModel", "addSearchAvailabilityText", "resetFromTimePickerModel", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "sendAsStateLiveData", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;)V", "addStepperModel", "addCalendarViewBinderModel", "loadScreenMainState", "retrieveCalendarDays", "fetchAvailableTimes", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/dine/service/manager/SearchCalendarInfo;", "searchCalendarInfoEvent", "onSearchCalendarInfoRetrieved", "(Lcom/disney/wdpro/commons/t;)V", "", "Lcom/disney/wdpro/dine/model/TimeSliderItem;", "response", "onFetchedTimes", "Lcom/disney/wdpro/dine/model/DineSearchCalendarPresenter;", "calendarPresenter", "getFarthestReservationId", "(Lcom/disney/wdpro/dine/model/DineSearchCalendarPresenter;)Ljava/lang/String;", "timeList", "", "updateTimesWithSelectedOne", "(Ljava/util/List;)Ljava/util/List;", "fetchAvailability", "Lcom/disney/wdpro/dine/service/manager/DineAvailabilityStatus;", "event", "onFetchedAvailability", "Lcom/disney/wdpro/service/business/dining/Warning;", "unavailableAddOnWarning", "", "checkToShowAddOnsWarningMessage", "(Lcom/disney/wdpro/service/business/dining/Warning;)Z", "Lcom/disney/wdpro/service/business/dining/DineAvailabilityOffer$ExistingDiningReservation$AddOns;", "Lcom/disney/wdpro/service/business/dining/DineAvailabilityOffer$ExistingDiningReservation;", "currentReservationAddOns", "Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns;", "diningItemAddOns", "checkForAddOns", "(Lcom/disney/wdpro/service/business/dining/DineAvailabilityOffer$ExistingDiningReservation$AddOns;Lcom/disney/wdpro/service/model/dining/addons/DiningItemAddOns;)Z", "msg", "createAndAddUnavailableModel", "(Ljava/lang/String;)V", "cleanupModelsAfterTimePicker", "Lcom/disney/wdpro/dine/model/DineAvailabilityPresenter$Offer;", "Lcom/disney/wdpro/dine/model/DineAvailabilityPresenter;", "offers", "hasAddOnWarningMsg", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "createResultCardModel", "(Ljava/util/List;Z)Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "showFetchAvailabilityLoader", "buildSelectedDateAndTimeAsCalendar", "", "hours", "minutes", "buildSelectedSearchResultTimeAsCalendar", "(II)Ljava/util/Calendar;", "partySize", "updatePartySizeAndTimer", "(I)V", "trackUpdatePartySize", "showProgress", "updateUIWithCardLoader", "(Z)I", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "state", "showErrorBannerServiceError", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;)V", "", "eventThrowable", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "getErrorMessage", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "Lcom/disney/wdpro/commons/adapter/g;", "unaryPlus", "(Lcom/disney/wdpro/commons/adapter/g;)V", "Landroidx/lifecycle/m0;", "getStateLiveData", "()Landroidx/lifecycle/m0;", "getUpdateAnimationToCallForAssistance", "Lcom/disney/wdpro/dine/mvvm/modify/search/TimerAction;", "getTimerActionLiveData$dine_ui_release", "getTimerActionLiveData", "startFlow", "Landroid/os/Bundle;", "bundle", "onSaveInstance", "(Landroid/os/Bundle;)V", "onRestore", "onTimerFinished", "resultCode", "onLoginResult", "(Ljava/lang/Integer;)V", "value", "onStepperMinusClicked", "onStepperPlusClicked", "calendar", "Ln70/c;", "calendarCategoryInformation", "onDateSelected", "(Ljava/util/Calendar;Ln70/c;)Z", "timeItem", "onTimeClicked", "(Lcom/disney/wdpro/dine/model/TimeSliderItem;)V", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "product", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "searchResultTimeModel", "selectedResult", "position", "onResultTimeSelected", "(Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;I)V", "onModifyDineOrderResult$dine_ui_release", "onModifyDineOrderResult", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "waitTimeStatus", "onResultCardSelected", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;Lcom/disney/wdpro/facility/model/WaitTimeStatus;I)V", "item", "onViewAvailableOptionsSelected", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "Lcom/disney/wdpro/dine/mvvm/modify/search/resources/ModifyResources;", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFlowNavigator;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State;", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State;", "endCalendarDays", "I", "Lcom/disney/wdpro/service/model/dining/ResortReservation;", "resortReservations", "Ljava/util/List;", "reservationId", "Ljava/lang/String;", "selectedPartySize", "getSelectedPartySize$dine_ui_release", "()I", "setSelectedPartySize$dine_ui_release", "getSelectedPartySize$dine_ui_release$annotations", DineCrashHelper.DINE_SEARCH_SELECTED_DATE, "Ljava/util/Calendar;", "getSelectedDate$dine_ui_release", "setSelectedDate$dine_ui_release", "(Ljava/util/Calendar;)V", "selectedTime", "Lcom/disney/wdpro/dine/model/TimeSliderItem;", "getSelectedTime", "()Lcom/disney/wdpro/dine/model/TimeSliderItem;", "setSelectedTime", "itemTimes", "timePickerTitle", "partySizeTitle", "Ljava/util/Comparator;", "Lcom/disney/wdpro/dine/model/DineTime;", "Lkotlin/Comparator;", "dineTimeComparable", "Ljava/util/Comparator;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession$delegate", "Lkotlin/Lazy;", "getModifySession", "()Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession", "models", "Landroidx/lifecycle/r0;", "Ljava/lang/Void;", "requestSearchCalendarInfoLiveData", "Landroidx/lifecycle/r0;", "searchCalendarInfoLiveData", "Landroidx/lifecycle/m0;", "fetchAvailableTimesRequestLiveData", "kotlin.jvm.PlatformType", "fetchAvailableTimesLiveData", "Landroidx/lifecycle/p0;", "stateLiveData", "Landroidx/lifecycle/p0;", "fetchAvailabilityRequestLiveData", "fetchAvailabilityLiveData", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "createOrderRequestLiveData", "getCreateOrderRequestLiveData$dine_ui_release", "()Landroidx/lifecycle/r0;", "createOrderLiveData", "updateAnimationToCallForAssistance", "timerLiveData", "com/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$onFetchTimesErrorBannerListener$1", "onFetchTimesErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$onFetchTimesErrorBannerListener$1;", "com/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$onFetchAvailabilityErrorBannerListener$1", "onFetchAvailabilityErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$onFetchAvailabilityErrorBannerListener$1;", "Companion", "State", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifyReservationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyReservationViewModel.kt\ncom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,769:1\n1#2:770\n363#3,7:771\n391#3,7:778\n1586#3:785\n1661#3,3:786\n391#3,7:789\n391#3,7:796\n*S KotlinDebug\n*F\n+ 1 ModifyReservationViewModel.kt\ncom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel\n*L\n286#1:771,7\n550#1:778,7\n562#1:785\n562#1:786,3\n580#1:789,7\n716#1:796,7\n*E\n"})
public final class ModifyReservationViewModel extends r1 implements DisneyCalendarDefaultOnDateSelectedListener, StepperNumberPickerViewBinder.ClickListener, TimeSliderAdapter.OnTimeClickedListener, SearchResultCardDA.ActionListener {

    @NotNull
    private static final String ENTITY_TYPE_TABLE_SERVICE = ";entityType=table-service";

    @NotNull
    private static final String KEY_SELECTED_DATE = "KEY_SELECTED_DATE";

    @NotNull
    private static final String KEY_SELECTED_PARTY_SIZE = "KEY_SELECTED_PARTY_SIZE";

    @NotNull
    private static final String KEY_SELECTED_TIME = "KEY_SELECTED_TIME";
    private static final int NO_POSITION = -1;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final BookingErrorMessageHandler bookingErrorMessageHandler;

    @NotNull
    private final m0<CreateOrderState> createOrderLiveData;

    @NotNull
    private final r0<CreateDineOrderModel> createOrderRequestLiveData;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final DineBookingManager dineBookingManager;

    @NotNull
    private final DineCrashHelper dineCrashHelper;

    @NotNull
    private final Comparator<DineTime> dineTimeComparable;
    private int endCalendarDays;

    @NotNull
    private final m0<t<DineAvailabilityStatus>> fetchAvailabilityLiveData;

    @NotNull
    private final r0<Void> fetchAvailabilityRequestLiveData;

    @NotNull
    private final m0<t<List<TimeSliderItem>>> fetchAvailableTimesLiveData;

    @NotNull
    private final r0<Void> fetchAvailableTimesRequestLiveData;

    @Nullable
    private List<? extends TimeSliderItem> itemTimes;

    @NotNull
    private final List<com.disney.wdpro.commons.adapter.g> models;

    /* JADX INFO: renamed from: modifySession$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy modifySession;

    @NotNull
    private final ModifyReservationFlowNavigator navigator;

    @NotNull
    private final ModifyReservationViewModel$onFetchAvailabilityErrorBannerListener$1 onFetchAvailabilityErrorBannerListener;

    @NotNull
    private final ModifyReservationViewModel$onFetchTimesErrorBannerListener$1 onFetchTimesErrorBannerListener;

    @NotNull
    private final OrderCreatorOrchestrator orderCreator;

    @NotNull
    private final String partySizeTitle;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final r0<Void> requestSearchCalendarInfoLiveData;

    @Nullable
    private String reservationId;

    @Nullable
    private List<? extends ResortReservation> resortReservations;

    @NotNull
    private final ModifyResources resources;

    @NotNull
    private final m0<t<SearchCalendarInfo>> searchCalendarInfoLiveData;
    public Calendar selectedDate;
    private int selectedPartySize;
    public TimeSliderItem selectedTime;

    @NotNull
    private State state;

    @NotNull
    private final p0<ScreenAction> stateLiveData;

    @NotNull
    private final x time;

    @NotNull
    private final String timePickerTitle;

    @NotNull
    private final r0<TimerAction> timerLiveData;

    @NotNull
    private final r0<Boolean> updateAnimationToCallForAssistance;

    @NotNull
    private static final HorizontalGrayLineDA.Model HORIZONTAL_LINE_DEFAULT_MARGINS = new HorizontalGrayLineDA.Model(null, null, null, null, 15, null);

    @NotNull
    private static final HorizontalGrayLineDA.Model HORIZONTAL_LINE_NO_BOTTOM_MARGIN = new HorizontalGrayLineDA.Model(null, 0, null, null, 13, null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State;", "", "<init>", "()V", "Starting", "Started", "Restoring", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State$Restoring;", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State$Started;", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State$Starting;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class State {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State$Restoring;", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Restoring extends State {

            @NotNull
            public static final Restoring INSTANCE = new Restoring();

            private Restoring() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State$Started;", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Started extends State {

            @NotNull
            public static final Started INSTANCE = new Started();

            private Started() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State$Starting;", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel$State;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Starting extends State {

            @NotNull
            public static final Starting INSTANCE = new Starting();

            private Starting() {
                super(null);
            }
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private State() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Warning.values().length];
            try {
                iArr[Warning.INELIGIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r2v22, types: [com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationViewModel$onFetchTimesErrorBannerListener$1] */
    /* JADX WARN: Type inference failed for: r2v23, types: [com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationViewModel$onFetchAvailabilityErrorBannerListener$1] */
    @Inject
    public ModifyReservationViewModel(@NotNull x xVar, @NotNull DineBookingManager dineBookingManager, @NotNull ModifyResources modifyResources, @NotNull ModifyReservationFlowNavigator modifyReservationFlowNavigator, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull OrderCreatorOrchestrator orderCreatorOrchestrator, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull final ModifySession.ModifySessionProvider modifySessionProvider, @NotNull DineSearchCalendarManager dineSearchCalendarManager, @NotNull DineCrashHelper dineCrashHelper, @NotNull BookingErrorMessageHandler bookingErrorMessageHandler) {
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        Intrinsics.checkNotNullParameter(dineBookingManager, "dineBookingManager");
        Intrinsics.checkNotNullParameter(modifyResources, "resources");
        Intrinsics.checkNotNullParameter(modifyReservationFlowNavigator, "navigator");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(orderCreatorOrchestrator, "orderCreator");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(modifySessionProvider, "modifySessionProvider");
        Intrinsics.checkNotNullParameter(dineSearchCalendarManager, "dineSearchCalendarManager");
        Intrinsics.checkNotNullParameter(dineCrashHelper, "dineCrashHelper");
        Intrinsics.checkNotNullParameter(bookingErrorMessageHandler, "bookingErrorMessageHandler");
        this.time = xVar;
        this.dineBookingManager = dineBookingManager;
        this.resources = modifyResources;
        this.navigator = modifyReservationFlowNavigator;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.orderCreator = orderCreatorOrchestrator;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.dineCrashHelper = dineCrashHelper;
        this.bookingErrorMessageHandler = bookingErrorMessageHandler;
        this.state = State.Starting.INSTANCE;
        this.endCalendarDays = dineSearchCalendarManager.retrieveDefaultCalendarDaysToDisplay();
        this.timePickerTitle = modifyResources.getTitleForTimePicker();
        this.partySizeTitle = modifyResources.getTitlePartySize();
        this.dineTimeComparable = ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.search.c
            public final Object invoke(Object obj) {
                return ModifyReservationViewModel.dineTimeComparable$lambda$0((DineTime) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.search.g
            public final Object invoke(Object obj) {
                return ModifyReservationViewModel.dineTimeComparable$lambda$1((DineTime) obj);
            }
        }});
        this.modifySession = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.search.h
            public final Object invoke() {
                return modifySessionProvider.getModifySession();
            }
        });
        this.models = new ArrayList();
        r0<Void> r0Var = new r0<>();
        this.requestSearchCalendarInfoLiveData = r0Var;
        this.searchCalendarInfoLiveData = com.disney.wdpro.commons.livedata.k.c(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.search.i
            public final Object invoke(Object obj) {
                return ModifyReservationViewModel.searchCalendarInfoLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        r0<Void> r0Var2 = new r0<>();
        this.fetchAvailableTimesRequestLiveData = r0Var2;
        this.fetchAvailableTimesLiveData = com.disney.wdpro.commons.livedata.k.c(r0Var2, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.search.j
            public final Object invoke(Object obj) {
                return ModifyReservationViewModel.fetchAvailableTimesLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        this.stateLiveData = new p0<>();
        r0<Void> r0Var3 = new r0<>();
        this.fetchAvailabilityRequestLiveData = r0Var3;
        this.fetchAvailabilityLiveData = com.disney.wdpro.commons.livedata.k.c(r0Var3, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.search.k
            public final Object invoke(Object obj) {
                return ModifyReservationViewModel.fetchAvailabilityLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        r0<CreateDineOrderModel> r0Var4 = new r0<>();
        this.createOrderRequestLiveData = r0Var4;
        this.createOrderLiveData = com.disney.wdpro.commons.livedata.k.c(r0Var4, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.search.l
            public final Object invoke(Object obj) {
                return ModifyReservationViewModel.createOrderLiveData$lambda$0(this.a, (CreateDineOrderModel) obj);
            }
        });
        this.updateAnimationToCallForAssistance = new com.disney.wdpro.commons.livedata.b();
        this.timerLiveData = new com.disney.wdpro.commons.livedata.b();
        bindStateWithSources();
        this.onFetchTimesErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationViewModel$onFetchTimesErrorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                this.this$0.fetchAvailableTimes();
            }
        };
        this.onFetchAvailabilityErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationViewModel$onFetchAvailabilityErrorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
            }
        };
    }

    private final void addCalendarViewBinderModel() {
        Calendar calendarI = this.time.i();
        Object objClone = calendarI.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        calendar.add(5, this.endCalendarDays);
        Intrinsics.checkNotNull(calendarI);
        unaryPlus(new CalendarViewBinder.Model(calendarI, calendar, getSelectedDate$dine_ui_release()));
    }

    private final void addSearchAvailabilityText() {
        unaryPlus(new SimpleTextViewBinder.Model(this.resources.getSearchAvailabilityMessage(this.endCalendarDays)));
    }

    private final void addStepperModel() {
        unaryPlus(new StepperNumberPickerViewBinder.Model(this.partySizeTitle, this.selectedPartySize, 1, 20, 0, 16, null));
    }

    private final void addTimePickerModel() {
        List<? extends TimeSliderItem> list = this.itemTimes;
        if (list != null && !list.isEmpty()) {
            unaryPlus(new TimePickerViewBinder.Model(list, getSelectedTime()));
            return;
        }
        unaryPlus(new CenteredTextViewBinder.Model(this.resources.getTimesNotAvailableMessage()));
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String timesNotAvailableMessage = this.resources.getTimesNotAvailableMessage();
        Calendar selectedDate$dine_ui_release = getSelectedDate$dine_ui_release();
        TimeSliderItem selectedTime = getSelectedTime();
        dineAnalyticsHelper.trackActionUserAlertForError("", timesNotAvailableMessage, selectedDate$dine_ui_release, selectedTime != null ? selectedTime.getDineTime() : null, this.selectedPartySize);
    }

    private final void addTimePickerTitle() {
        unaryPlus(new SubtitleViewBinder.Model(this.timePickerTitle));
    }

    private final void bindStateWithSources() {
        this.stateLiveData.addSource(this.searchCalendarInfoLiveData, new ModifyReservationViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.search.o
            public final Object invoke(Object obj) {
                return ModifyReservationViewModel.bindStateWithSources$lambda$0(this.a, (t) obj);
            }
        }));
        this.stateLiveData.addSource(this.fetchAvailableTimesLiveData, new ModifyReservationViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.search.d
            public final Object invoke(Object obj) {
                return ModifyReservationViewModel.bindStateWithSources$lambda$1(this.a, (t) obj);
            }
        }));
        this.stateLiveData.addSource(this.createOrderLiveData, new ModifyReservationViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.search.e
            public final Object invoke(Object obj) {
                return ModifyReservationViewModel.bindStateWithSources$lambda$2(this.a, (CreateOrderState) obj);
            }
        }));
        this.stateLiveData.addSource(this.fetchAvailabilityLiveData, new ModifyReservationViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.search.f
            public final Object invoke(Object obj) {
                return ModifyReservationViewModel.bindStateWithSources$lambda$3(this.a, (t) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindStateWithSources$lambda$0(ModifyReservationViewModel modifyReservationViewModel, t tVar) {
        modifyReservationViewModel.onSearchCalendarInfoRetrieved(tVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindStateWithSources$lambda$1(ModifyReservationViewModel modifyReservationViewModel, t tVar) {
        modifyReservationViewModel.onFetchedTimes(tVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindStateWithSources$lambda$2(ModifyReservationViewModel modifyReservationViewModel, CreateOrderState createOrderState) {
        modifyReservationViewModel.onModifyDineOrderResult$dine_ui_release(createOrderState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit bindStateWithSources$lambda$3(ModifyReservationViewModel modifyReservationViewModel, t tVar) throws NoWhenBranchMatchedException {
        modifyReservationViewModel.onFetchedAvailability(tVar);
        return Unit.INSTANCE;
    }

    private final Calendar buildSelectedDateAndTimeAsCalendar() {
        return TimeExtensionsUtil.buildDateTimeCalendar(this.time, getSelectedDate$dine_ui_release(), getSelectedTime().getDineTime().getHourOfDay(), getSelectedTime().getDineTime().getMinutes());
    }

    private final Calendar buildSelectedSearchResultTimeAsCalendar(int hours, int minutes) {
        return TimeExtensionsUtil.buildDateTimeCalendar(this.time, getSelectedDate$dine_ui_release(), hours, minutes);
    }

    private final boolean checkForAddOns(DineAvailabilityOffer.ExistingDiningReservation.AddOns currentReservationAddOns, DiningItemAddOns diningItemAddOns) {
        if (!this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false) || currentReservationAddOns == null) {
            return false;
        }
        getModifySession().setAddOnsModel(new ModifyFlowAddOnsModel(CollectionsKt.emptyList(), currentReservationAddOns, diningItemAddOns, null));
        return checkToShowAddOnsWarningMessage(currentReservationAddOns.getWarning());
    }

    private final boolean checkToShowAddOnsWarningMessage(Warning unavailableAddOnWarning) {
        if (unavailableAddOnWarning == null) {
            return false;
        }
        unaryPlus(new WarningMessageViewBinder.Model(WhenMappings.$EnumSwitchMapping$0[unavailableAddOnWarning.ordinal()] == 1 ? this.resources.getMealPeriodRuleWarningMessage() : this.resources.getTimeFrameRuleWarningMessage(), true, this.resources.getWarningPrefixMessage()));
        return true;
    }

    private final void cleanupModelsAfterTimePicker() {
        int iNextIndex;
        List<com.disney.wdpro.commons.adapter.g> list = this.models;
        ListIterator<com.disney.wdpro.commons.adapter.g> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else if (listIterator.previous().getViewType() == 602) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex == -1) {
            return;
        }
        int i = iNextIndex + 1;
        if (i < this.models.size()) {
            List<com.disney.wdpro.commons.adapter.g> list2 = this.models;
            list2.subList(i, list2.size()).clear();
        }
        unaryPlus(HORIZONTAL_LINE_DEFAULT_MARGINS);
    }

    private final void createAndAddUnavailableModel(String msg) {
        unaryPlus(new EmptyViewBinder.Model(0, 1, null));
        unaryPlus(new CenteredTextViewBinder.Model(msg));
        unaryPlus(new EmptyViewBinder.Model(0, 1, null));
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        Calendar selectedDate$dine_ui_release = getSelectedDate$dine_ui_release();
        TimeSliderItem selectedTime = getSelectedTime();
        dineAnalyticsHelper.trackActionUserAlertForError("", msg, selectedDate$dine_ui_release, selectedTime != null ? selectedTime.getDineTime() : null, this.selectedPartySize);
    }

    private final LoaderWithTextViewBinder.Model createLoaderWithText(String text) {
        return new LoaderWithTextViewBinder.Model(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 createOrderLiveData$lambda$0(ModifyReservationViewModel modifyReservationViewModel, CreateDineOrderModel createDineOrderModel) {
        OrderCreatorOrchestrator orderCreatorOrchestrator = modifyReservationViewModel.orderCreator;
        Intrinsics.checkNotNull(createDineOrderModel);
        return orderCreatorOrchestrator.createOrder(createDineOrderModel);
    }

    private final SearchResultCardRecyclerModel createResultCardModel(List<? extends DineAvailabilityPresenter.Offer> offers, boolean hasAddOnWarningMsg) {
        ro.x finderItem = getModifySession().getFinderItem();
        List<? extends DineAvailabilityPresenter.Offer> list = offers;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DineAvailabilityPresenter.Offer offer : list) {
            x xVar = this.time;
            Date time = offer.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            Calendar calendarConvertToCalendar = TimeExtensionsUtil.convertToCalendar(xVar, time);
            int hours = CalendarExtensionsKt.getHours(calendarConvertToCalendar);
            int minutes = CalendarExtensionsKt.getMinutes(calendarConvertToCalendar);
            String link = offer.getLink();
            Intrinsics.checkNotNullExpressionValue(link, "getLink(...)");
            String dineAvailabilityOfferTimeFormatted = this.resources.getDineAvailabilityOfferTimeFormatted(offer);
            List<String> unavailableAddOnIds = offer.getUnavailableAddOnIds();
            if (unavailableAddOnIds == null) {
                unavailableAddOnIds = CollectionsKt.emptyList();
            }
            arrayList.add(new SearchResultTimeModel(hours, minutes, link, dineAvailabilityOfferTimeFormatted, unavailableAddOnIds, null, new ExplorerDiningProduct(offer.getMealPeriod() + ENTITY_TYPE_TABLE_SERVICE, "", p.a()), 32, null));
        }
        return new SearchResultCardRecyclerModel(finderItem, null, arrayList, null, false, false, false, false, null, null, !hasAddOnWarningMsg, null, null, null, null, 31738, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable dineTimeComparable$lambda$0(DineTime dineTime) {
        Intrinsics.checkNotNullParameter(dineTime, "it");
        return Integer.valueOf(dineTime.getHourOfDay());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable dineTimeComparable$lambda$1(DineTime dineTime) {
        Intrinsics.checkNotNullParameter(dineTime, "it");
        return Integer.valueOf(dineTime.getMinutes());
    }

    private final void fetchAvailability() {
        sendAsStateLiveData(ScreenAction.ErrorBannerHide.INSTANCE);
        showFetchAvailabilityLoader();
        this.fetchAvailabilityRequestLiveData.setValue((Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 fetchAvailabilityLiveData$lambda$0(ModifyReservationViewModel modifyReservationViewModel, Void r5) {
        return new com.disney.wdpro.commons.livedata.a(modifyReservationViewModel.dineBookingManager.getDineAvailabilityAsync(modifyReservationViewModel.getModifySession().getDiningItem(), modifyReservationViewModel.buildSelectedDateAndTimeAsCalendar().getTime(), modifyReservationViewModel.selectedPartySize, modifyReservationViewModel.resortReservations));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchAvailableTimes() {
        this.fetchAvailableTimesRequestLiveData.setValue((Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 fetchAvailableTimesLiveData$lambda$0(ModifyReservationViewModel modifyReservationViewModel, Void r3) {
        return new com.disney.wdpro.commons.livedata.a(modifyReservationViewModel.dineBookingManager.getReservationTimesAvailableByDate(modifyReservationViewModel.getModifySession().getDiningItem().getFacilityId(), modifyReservationViewModel.buildSelectedDateAndTimeAsCalendar()));
    }

    private final ErrorMessage getErrorMessage(Throwable eventThrowable) {
        SearchResultTimeModel resultTimeModel;
        if (eventThrowable != null) {
            BookingErrorMessageHandler bookingErrorMessageHandler = this.bookingErrorMessageHandler;
            BookingErrorMessageHandler.BookingFlow bookingFlow = BookingErrorMessageHandler.BookingFlow.MODS_CREATE_ORDER;
            CreateDineOrderModel createDineOrderModel = (CreateDineOrderModel) this.createOrderRequestLiveData.getValue();
            ErrorMessage errorMessageProcessError = bookingErrorMessageHandler.processError(eventThrowable, bookingFlow, (createDineOrderModel == null || (resultTimeModel = createDineOrderModel.getResultTimeModel()) == null) ? null : resultTimeModel.getFormattedTime(), getSelectedTime().getDineTime());
            if (errorMessageProcessError != null) {
                return errorMessageProcessError;
            }
        }
        return BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.UNKNOWN_MODS_CREATE_ORDER_ERROR, null, null, 6, null);
    }

    private final String getFarthestReservationId(DineSearchCalendarPresenter calendarPresenter) {
        if (calendarPresenter == null || com.disney.wdpro.commons.utils.d.a(calendarPresenter.getResortReservations())) {
            return null;
        }
        List<ResortReservation> resortReservations = calendarPresenter.getResortReservations();
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.dine.mvvm.modify.search.m
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ModifyReservationViewModel.getFarthestReservationId$lambda$0((ResortReservation) obj, (ResortReservation) obj2));
            }
        };
        return ((ResortReservation) Collections.max(resortReservations, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.modify.search.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ModifyReservationViewModel.getFarthestReservationId$lambda$1(function2, obj, obj2);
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

    private final ModifySession getModifySession() {
        return (ModifySession) this.modifySession.getValue();
    }

    private final Calendar getOriginalReservationDateTime() {
        Calendar calendarI = this.time.i();
        calendarI.setTime(getModifySession().getDiningItem().getStartDateTime());
        return calendarI;
    }

    public static /* synthetic */ void getSelectedPartySize$dine_ui_release$annotations() {
    }

    private final void loadScreenMainState() {
        this.models.clear();
        addStepperModel();
        unaryPlus(HORIZONTAL_LINE_NO_BOTTOM_MARGIN);
        addCalendarViewBinderModel();
        HorizontalGrayLineDA.Model model = HORIZONTAL_LINE_DEFAULT_MARGINS;
        unaryPlus(model);
        addSearchAvailabilityText();
        unaryPlus(model);
        addTimePickerTitle();
        addTimePickerModel();
        unaryPlus(model);
        sendAsStateLiveData(new ScreenAction.UpdateModels(this.models));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:45:0x00f1  */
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
    private final void onFetchedAvailability(t<DineAvailabilityStatus> event) throws NoWhenBranchMatchedException {
        String dineAvailabilityNoAvailableTimesMessage;
        DineAvailabilityOffer.Restaurant.ReasonUnavailable reasonUnavailable;
        cleanupModelsAfterTimePicker();
        reasonCode = null;
        String reasonCode = null;
        if (event == null || !event.isSuccess()) {
            ErrorMessage message$default = BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.UNKNOWN_MODS_CREATE_ORDER_ERROR, null, null, 6, null);
            sendAsStateLiveData(new ScreenAction.ErrorBannerShow(message$default.getTitle(), message$default.getBody(), false, null, false, 28, null));
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            String title = message$default.getTitle();
            String body = message$default.getBody();
            Calendar selectedDate$dine_ui_release = getSelectedDate$dine_ui_release();
            TimeSliderItem selectedTime = getSelectedTime();
            dineAnalyticsHelper.trackActionUserAlertForError(title, body, selectedDate$dine_ui_release, selectedTime != null ? selectedTime.getDineTime() : null, this.selectedPartySize);
            this.dineCrashHelper.recordDineSearchAvailabilityErrorEvent(event != null ? event.getThrowable() : null, getModifySession().getDiningItem(), "onFetchedAvailability", "ModifyReservationViewModel");
        } else {
            DineAvailabilityStatus payload = event.getPayload();
            if (!(payload instanceof DineAvailabilityStatus.Success)) {
                if (!(payload instanceof DineAvailabilityStatus.TimeHasPassed)) {
                    throw new NoWhenBranchMatchedException();
                }
                sendAsStateLiveData(new ScreenAction.UpdateModels(this.models));
                sendAsStateLiveData(ScreenAction.EnableScreen.INSTANCE);
                this.updateAnimationToCallForAssistance.setValue(Boolean.TRUE);
                DiningItem diningItem = getModifySession().getDiningItem();
                ModifyReservationFlowNavigator modifyReservationFlowNavigator = this.navigator;
                String facilityId = diningItem.getFacilityId();
                Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
                String name = getModifySession().getFinderItem().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                int i = this.selectedPartySize;
                Date time = buildSelectedDateAndTimeAsCalendar().getTime();
                Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
                String confirmationNumber = diningItem.getConfirmationNumber();
                Intrinsics.checkNotNullExpressionValue(confirmationNumber, "getConfirmationNumber(...)");
                modifyReservationFlowNavigator.toTimeHasPassedScreen(new CallForAssistanceDineReservation(facilityId, name, i, time, confirmationNumber));
                return;
            }
            DineAvailabilityPresenter availabilityPresenter = ((DineAvailabilityStatus.Success) payload).getAvailabilityPresenter();
            List<DineAvailabilityPresenter.Offer> offers = availabilityPresenter.getOffers();
            boolean zCheckForAddOns = checkForAddOns(availabilityPresenter.getCurrentReservationAddOns(), getModifySession().getDiningItem().getAddOns());
            if (offers == null || !(!offers.isEmpty())) {
                List<DineAvailabilityOffer.Restaurant.ReasonUnavailable> reasonsUnavailable = availabilityPresenter.getReasonsUnavailable();
                if (reasonsUnavailable == null || !(!reasonsUnavailable.isEmpty())) {
                    ModifyResources modifyResources = this.resources;
                    DineTime dineTime = getSelectedTime().getDineTime();
                    Intrinsics.checkNotNullExpressionValue(dineTime, "getDineTime(...)");
                    createAndAddUnavailableModel(modifyResources.getDineAvailabilityNoAvailableTimesMessage(dineTime));
                } else {
                    List<DineAvailabilityOffer.Restaurant.ReasonUnavailable> reasonsUnavailable2 = availabilityPresenter.getReasonsUnavailable();
                    if (reasonsUnavailable2 != null && (reasonUnavailable = reasonsUnavailable2.get(0)) != null) {
                        reasonCode = reasonUnavailable.getReasonCode();
                    }
                    if (reasonCode == null) {
                        ModifyResources modifyResources2 = this.resources;
                        DineTime dineTime2 = getSelectedTime().getDineTime();
                        Intrinsics.checkNotNullExpressionValue(dineTime2, "getDineTime(...)");
                        dineAvailabilityNoAvailableTimesMessage = modifyResources2.getDineAvailabilityNoAvailableTimesMessage(dineTime2);
                    } else {
                        int iHashCode = reasonCode.hashCode();
                        if (iHashCode != -1743126759) {
                            if (iHashCode != -1702710978) {
                                if (iHashCode == 930471979 && reasonCode.equals(DineAvailabilityPresenter.REASON_PARTY_SIZE_TOO_LARGE)) {
                                    dineAvailabilityNoAvailableTimesMessage = this.resources.getPartySizeTooLargeErrorMessage();
                                } else {
                                    ModifyResources modifyResources3 = this.resources;
                                    DineTime dineTime3 = getSelectedTime().getDineTime();
                                    Intrinsics.checkNotNullExpressionValue(dineTime3, "getDineTime(...)");
                                    dineAvailabilityNoAvailableTimesMessage = modifyResources3.getDineAvailabilityNoAvailableTimesMessage(dineTime3);
                                }
                            } else if (reasonCode.equals(DineAvailabilityPresenter.REASON_NO_SCHEDULE_FOR_DATE_TIME)) {
                                dineAvailabilityNoAvailableTimesMessage = this.resources.getDineNoScheduleErrorMessage();
                            } else {
                                ModifyResources modifyResources4 = this.resources;
                                DineTime dineTime4 = getSelectedTime().getDineTime();
                                Intrinsics.checkNotNullExpressionValue(dineTime4, "getDineTime(...)");
                                dineAvailabilityNoAvailableTimesMessage = modifyResources4.getDineAvailabilityNoAvailableTimesMessage(dineTime4);
                            }
                        } else if (reasonCode.equals(DineAvailabilityPresenter.REASON_NO_AVAILABILITY)) {
                            ModifyResources modifyResources5 = this.resources;
                            DineTime dineTime5 = getSelectedTime().getDineTime();
                            Intrinsics.checkNotNullExpressionValue(dineTime5, "getDineTime(...)");
                            dineAvailabilityNoAvailableTimesMessage = modifyResources5.getDineAvailabilityNoAvailabilityErrorMessage(dineTime5);
                        } else {
                            ModifyResources modifyResources6 = this.resources;
                            DineTime dineTime6 = getSelectedTime().getDineTime();
                            Intrinsics.checkNotNullExpressionValue(dineTime6, "getDineTime(...)");
                            dineAvailabilityNoAvailableTimesMessage = modifyResources6.getDineAvailabilityNoAvailableTimesMessage(dineTime6);
                        }
                    }
                    createAndAddUnavailableModel(dineAvailabilityNoAvailableTimesMessage);
                }
            } else {
                unaryPlus(new SubtitleViewBinder.Model(this.resources.getTitleForAvailableCard()));
                if (!DineUtils.isSelectedTimeAvailable(this.time, buildSelectedDateAndTimeAsCalendar().getTime(), offers)) {
                    ModifyResources modifyResources7 = this.resources;
                    DineTime dineTime7 = getSelectedTime().getDineTime();
                    Intrinsics.checkNotNullExpressionValue(dineTime7, "getDineTime(...)");
                    createAndAddUnavailableModel(modifyResources7.getDineAvailabilityWarningNoAvailable(dineTime7));
                }
                unaryPlus(createResultCardModel(offers, zCheckForAddOns));
            }
        }
        sendAsStateLiveData(new ScreenAction.UpdateModels(this.models));
        sendAsStateLiveData(ScreenAction.EnableScreen.INSTANCE);
        sendAsStateLiveData(ScreenAction.ScrollScreenToBottom.INSTANCE);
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
    private final void onFetchedTimes(t<List<TimeSliderItem>> response) {
        sendAsStateLiveData(ScreenAction.EnableScreen.INSTANCE);
        List<TimeSliderItem> listUpdateTimesWithSelectedOne = null;
        if (response == null || !response.isSuccess()) {
            this.itemTimes = null;
            resetFromTimePickerModel();
            ErrorMessage message$default = BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.UNKNOWN_MODS_CREATE_ORDER_ERROR, null, null, 6, null);
            sendAsStateLiveData(new ScreenAction.ErrorBannerShow(message$default.getTitle(), message$default.getBody(), false, null, false, 28, null));
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            String title = message$default.getTitle();
            String body = message$default.getBody();
            Calendar selectedDate$dine_ui_release = getSelectedDate$dine_ui_release();
            TimeSliderItem selectedTime = getSelectedTime();
            dineAnalyticsHelper.trackActionUserAlertForError(title, body, selectedDate$dine_ui_release, selectedTime != null ? selectedTime.getDineTime() : null, this.selectedPartySize);
            return;
        }
        List<TimeSliderItem> payload = response.getPayload();
        if (!payload.isEmpty()) {
            Intrinsics.checkNotNull(payload);
            listUpdateTimesWithSelectedOne = updateTimesWithSelectedOne(payload);
        }
        this.itemTimes = listUpdateTimesWithSelectedOne;
        State state = this.state;
        if (state instanceof State.Starting) {
            this.state = State.Started.INSTANCE;
            loadScreenMainState();
            return;
        }
        if (!(state instanceof State.Restoring)) {
            resetFromTimePickerModel();
            if (this.itemTimes != null) {
                fetchAvailability();
                return;
            }
            return;
        }
        this.state = State.Started.INSTANCE;
        loadScreenMainState();
        if (this.itemTimes != null) {
            fetchAvailability();
        }
    }

    private final void onSearchCalendarInfoRetrieved(t<SearchCalendarInfo> searchCalendarInfoEvent) {
        if (searchCalendarInfoEvent != null && searchCalendarInfoEvent.isSuccess()) {
            DineSearchCalendarPresenter searchCalendarPresenter = searchCalendarInfoEvent.getPayload().getSearchCalendarPresenter();
            this.endCalendarDays = searchCalendarPresenter.getCalendarDays();
            this.resortReservations = searchCalendarPresenter.getResortReservations();
            this.reservationId = getFarthestReservationId(searchCalendarPresenter);
        } else if (searchCalendarInfoEvent != null) {
            searchCalendarInfoEvent.getThrowable();
        }
        fetchAvailableTimes();
    }

    private final void resetFromTimePickerModel() {
        int i;
        if (this.models.isEmpty()) {
            loadScreenMainState();
            return;
        }
        Iterator<com.disney.wdpro.commons.adapter.g> it = this.models.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            com.disney.wdpro.commons.adapter.g next = it.next();
            if (next.getViewType() == 603 && (next instanceof SubtitleViewBinder.Model) && Intrinsics.areEqual(((SubtitleViewBinder.Model) next).getText(), this.timePickerTitle)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1 && (i = i2 + 1) < this.models.size()) {
            List<com.disney.wdpro.commons.adapter.g> list = this.models;
            list.subList(i, list.size()).clear();
        }
        addTimePickerModel();
        unaryPlus(HORIZONTAL_LINE_DEFAULT_MARGINS);
        sendAsStateLiveData(new ScreenAction.UpdateModels(this.models));
    }

    private final void retrieveCalendarDays() {
        sendAsStateLiveData(new ScreenAction.DisableScreen(null, 1, null));
        this.requestSearchCalendarInfoLiveData.setValue((Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 searchCalendarInfoLiveData$lambda$0(ModifyReservationViewModel modifyReservationViewModel, Void r2) {
        return new com.disney.wdpro.commons.livedata.a(modifyReservationViewModel.dineBookingManager.retrieveSearchCalendarInfoAsync(modifyReservationViewModel.getModifySession().getDiningItem().getFacilityId()));
    }

    private final void sendAsStateLiveData(ScreenAction screenAction) {
        this.stateLiveData.setValue(screenAction);
    }

    private final void showErrorBannerServiceError(CreateOrderState state) {
        ErrorMessage message$default = (state == null || !(state instanceof CreateOrderState.CreateOrderFail)) ? BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.UNKNOWN_MODS_CREATE_ORDER_ERROR, null, null, 6, null) : getErrorMessage(((CreateOrderState.CreateOrderFail) state).getThrowable());
        sendAsStateLiveData(new ScreenAction.ErrorBannerShow(message$default.getTitle(), message$default.getBody(), false, null, false, 28, null));
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String title = message$default.getTitle();
        String body = message$default.getBody();
        Calendar selectedDate$dine_ui_release = getSelectedDate$dine_ui_release();
        TimeSliderItem selectedTime = getSelectedTime();
        dineAnalyticsHelper.trackActionUserAlertForError(title, body, selectedDate$dine_ui_release, selectedTime != null ? selectedTime.getDineTime() : null, this.selectedPartySize);
    }

    static /* synthetic */ void showErrorBannerServiceError$default(ModifyReservationViewModel modifyReservationViewModel, CreateOrderState createOrderState, int i, Object obj) {
        if ((i & 1) != 0) {
            createOrderState = null;
        }
        modifyReservationViewModel.showErrorBannerServiceError(createOrderState);
    }

    private final void showFetchAvailabilityLoader() {
        int iNextIndex;
        cleanupModelsAfterTimePicker();
        ModifyResources modifyResources = this.resources;
        int i = this.selectedPartySize;
        DineTime dineTime = getSelectedTime().getDineTime();
        Intrinsics.checkNotNullExpressionValue(dineTime, "getDineTime(...)");
        Date time = getSelectedDate$dine_ui_release().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        unaryPlus(createLoaderWithText(modifyResources.getDineAvailabilityLoadingMessage(i, dineTime, time)));
        sendAsStateLiveData(new ScreenAction.UpdateModels(this.models));
        sendAsStateLiveData(ScreenAction.ScrollScreenToBottom.INSTANCE);
        List<com.disney.wdpro.commons.adapter.g> list = this.models;
        ListIterator<com.disney.wdpro.commons.adapter.g> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else if (listIterator.previous().getViewType() == 604) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        sendAsStateLiveData(new ScreenAction.DisableScreen(iNextIndex != -1 ? CollectionsKt.listOf(Integer.valueOf(iNextIndex)) : CollectionsKt.emptyList()));
    }

    private final void trackUpdatePartySize() {
        List<Triple<String, Integer, Currency>> listEmptyList;
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String id = getModifySession().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ModifyFlowAddOnsModel addOnsModel = getModifySession().getAddOnsModel();
        if (addOnsModel == null || (listEmptyList = addOnsModel.toAnalyticsProductList(false)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Date startDateTime = getModifySession().getDiningItem().getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        dineAnalyticsHelper.trackActionModifyPartySize(id, listEmptyList, startDateTime);
    }

    private final void updatePartySizeAndTimer(int partySize) {
        this.selectedPartySize = partySize;
        this.timerLiveData.setValue(TimerAction.Start.INSTANCE);
    }

    private final List<TimeSliderItem> updateTimesWithSelectedOne(List<TimeSliderItem> timeList) {
        int iCompare;
        Calendar calendarBuildSelectedDateAndTimeAsCalendar = buildSelectedDateAndTimeAsCalendar();
        Iterator<T> it = timeList.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                int i2 = i + 1;
                DineTime dineTime = ((TimeSliderItem) it.next()).getDineTime();
                DineTime dineTime2 = getSelectedTime().getDineTime();
                if (!Intrinsics.areEqual(dineTime, dineTime2) && (iCompare = this.dineTimeComparable.compare(dineTime, dineTime2)) != 0) {
                    if (iCompare <= 0) {
                        i = i2;
                    } else if (i != 0) {
                        Object objClone = dineTime2.getCalendarTime().clone();
                        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
                        TimeIntervalDineTime timeIntervalDineTime = new TimeIntervalDineTime((Calendar) objClone);
                        if (!this.time.L(calendarBuildSelectedDateAndTimeAsCalendar.getTimeInMillis()) || timeIntervalDineTime.isValidAtTime(this.time.i())) {
                            break;
                            break;
                        }
                        break;
                    }
                }
            }
            i = -1;
            break;
        }
        if (i != -1) {
            TimeSliderItem timeSliderItem = new TimeSliderItem(getSelectedTime().getDineTime());
            if (i < timeList.size()) {
                timeList.add(i, timeSliderItem);
                return timeList;
            }
            timeList.add(timeSliderItem);
        }
        return timeList;
    }

    private final int updateUIWithCardLoader(boolean showProgress) {
        int iNextIndex;
        List<com.disney.wdpro.commons.adapter.g> list = this.models;
        ListIterator<com.disney.wdpro.commons.adapter.g> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (listIterator.previous().getViewType() == 201) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            com.disney.wdpro.commons.adapter.g gVarRemove = this.models.remove(iNextIndex);
            List<com.disney.wdpro.commons.adapter.g> list2 = this.models;
            Intrinsics.checkNotNull(gVarRemove, "null cannot be cast to non-null type com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardRecyclerModel");
            SearchResultCardRecyclerModel searchResultCardRecyclerModel = (SearchResultCardRecyclerModel) gVarRemove;
            list2.add(iNextIndex, searchResultCardRecyclerModel.copy((32751 & 1) != 0 ? searchResultCardRecyclerModel.finderItem : null, (32751 & 2) != 0 ? searchResultCardRecyclerModel.searchResultTimeMap : null, (32751 & 4) != 0 ? searchResultCardRecyclerModel.searchResultTimeList : null, (32751 & 8) != 0 ? searchResultCardRecyclerModel.categoryMap : null, (32751 & 16) != 0 ? searchResultCardRecyclerModel.showProgress : showProgress, (32751 & 32) != 0 ? searchResultCardRecyclerModel.enabled : false, (32751 & 64) != 0 ? searchResultCardRecyclerModel.isWalkUpList : false, (32751 & Uuid.SIZE_BITS) != 0 ? searchResultCardRecyclerModel.isCloseToLocation : false, (32751 & 256) != 0 ? searchResultCardRecyclerModel.waitTimeStatus : null, (32751 & 512) != 0 ? searchResultCardRecyclerModel.liveConfigurations : null, (32751 & 1024) != 0 ? searchResultCardRecyclerModel.focusOnAccessibility : false, (32751 & 2048) != 0 ? searchResultCardRecyclerModel.childFinderItem : null, (32751 & 4096) != 0 ? searchResultCardRecyclerModel.adultPrice : null, (32751 & 8192) != 0 ? searchResultCardRecyclerModel.childPrice : null, (32751 & ReaderJsonLexerKt.BATCH_SIZE) != 0 ? searchResultCardRecyclerModel.showViewAvailableOptionsCTA : null));
            sendAsStateLiveData(new ScreenAction.UpdateModels(this.models));
        }
        return iNextIndex;
    }

    @NotNull
    public final r0<CreateDineOrderModel> getCreateOrderRequestLiveData$dine_ui_release() {
        return this.createOrderRequestLiveData;
    }

    @NotNull
    public final Calendar getSelectedDate$dine_ui_release() {
        Calendar calendar = this.selectedDate;
        if (calendar != null) {
            return calendar;
        }
        Intrinsics.throwUninitializedPropertyAccessException(DineCrashHelper.DINE_SEARCH_SELECTED_DATE);
        return null;
    }

    /* JADX INFO: renamed from: getSelectedPartySize$dine_ui_release, reason: from getter */
    public final int getSelectedPartySize() {
        return this.selectedPartySize;
    }

    @NotNull
    public final TimeSliderItem getSelectedTime() {
        TimeSliderItem timeSliderItem = this.selectedTime;
        if (timeSliderItem != null) {
            return timeSliderItem;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedTime");
        return null;
    }

    @NotNull
    public final m0<ScreenAction> getStateLiveData() {
        return this.stateLiveData;
    }

    @NotNull
    public final m0<TimerAction> getTimerActionLiveData$dine_ui_release() {
        return this.timerLiveData;
    }

    @NotNull
    public final m0<Boolean> getUpdateAnimationToCallForAssistance() {
        return this.updateAnimationToCallForAssistance;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener
    public boolean onDateSelected(@Nullable Calendar calendar, @Nullable n70.c calendarCategoryInformation) {
        List<Triple<String, Integer, Currency>> listEmptyList;
        this.timerLiveData.setValue(TimerAction.Cancel.INSTANCE);
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String id = getModifySession().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ModifyFlowAddOnsModel addOnsModel = getModifySession().getAddOnsModel();
        if (addOnsModel == null || (listEmptyList = addOnsModel.toAnalyticsProductList(false)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Date startDateTime = getModifySession().getDiningItem().getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        dineAnalyticsHelper.trackActionModifyDateSelected(id, listEmptyList, startDateTime);
        if (calendar == null) {
            showErrorBannerServiceError$default(this, null, 1, null);
            return true;
        }
        setSelectedDate$dine_ui_release(calendar);
        fetchAvailableTimes();
        return true;
    }

    public final void onLoginResult(@Nullable Integer resultCode) {
        if (resultCode != null && resultCode.intValue() == -1) {
            retrieveCalendarDays();
        } else {
            showErrorBannerServiceError$default(this, null, 1, null);
        }
    }

    public final void onModifyDineOrderResult$dine_ui_release(@Nullable CreateOrderState state) {
        sendAsStateLiveData(ScreenAction.EnableScreen.INSTANCE);
        updateUIWithCardLoader(false);
        if (state instanceof CreateOrderState.Success) {
            this.navigator.toConfirm(((CreateOrderState.Success) state).getModel(), false);
            return;
        }
        if (state instanceof CreateOrderState.ConflictReservation) {
            this.navigator.toConflictResolution(((CreateOrderState.ConflictReservation) state).getModel());
        } else if (state instanceof CreateOrderState.ExperienceConflict) {
            this.navigator.toExperienceTypeConflict(ConflictExperienceModelExtKt.toConflictExperienceModel((CreateOrderState.ExperienceConflict) state));
        } else {
            showErrorBannerServiceError(state);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener
    public /* bridge */ void onNonSelectableDateTapped() {
        super.onNonSelectableDateTapped();
    }

    public final void onRestore(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.selectedPartySize = bundle.getInt(KEY_SELECTED_PARTY_SIZE);
        Serializable serializable = bundle.getSerializable(KEY_SELECTED_DATE);
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.Calendar");
        setSelectedDate$dine_ui_release((Calendar) serializable);
        Serializable serializable2 = bundle.getSerializable(KEY_SELECTED_TIME);
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.disney.wdpro.dine.model.TimeSliderItem");
        setSelectedTime((TimeSliderItem) serializable2);
        this.state = State.Restoring.INSTANCE;
        retrieveCalendarDays();
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA.ActionListener
    public void onResultCardSelected(@NotNull SearchResultCardRecyclerModel selectedResult, @Nullable WaitTimeStatus waitTimeStatus, int position) {
        Intrinsics.checkNotNullParameter(selectedResult, "selectedResult");
        ModifyReservationFlowNavigator modifyReservationFlowNavigator = this.navigator;
        ro.x finderItem = getModifySession().getFinderItem();
        int i = this.selectedPartySize;
        Calendar calendarBuildSelectedDateAndTimeAsCalendar = buildSelectedDateAndTimeAsCalendar();
        DineTime dineTime = getSelectedTime().getDineTime();
        Intrinsics.checkNotNullExpressionValue(dineTime, "getDineTime(...)");
        String str = this.reservationId;
        List<SearchResultTimeModel> searchResultTimeList = selectedResult.getSearchResultTimeList();
        Calendar originalReservationDateTime = getOriginalReservationDateTime();
        ModifyResources modifyResources = this.resources;
        DineTime dineTime2 = getSelectedTime().getDineTime();
        Intrinsics.checkNotNullExpressionValue(dineTime2, "getDineTime(...)");
        modifyReservationFlowNavigator.toRestaurantDetail(new RestaurantDetailModel(finderItem, null, null, i, calendarBuildSelectedDateAndTimeAsCalendar, dineTime, str, null, searchResultTimeList, modifyResources.getFormattedDineTimeLabel(dineTime2), originalReservationDateTime, getModifySession().getDiningItem().getConfirmationNumber(), null, null, getModifySession().getCompletionDeepLink(), null, null, null, null, 503814, null));
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA.ActionListener
    public void onResultTimeSelected(@Nullable ExplorerDiningProduct product, @NotNull SearchResultTimeModel searchResultTimeModel, @NotNull SearchResultCardRecyclerModel selectedResult, int position) {
        Intrinsics.checkNotNullParameter(searchResultTimeModel, "searchResultTimeModel");
        Intrinsics.checkNotNullParameter(selectedResult, "selectedResult");
        Calendar calendarBuildSelectedSearchResultTimeAsCalendar = buildSelectedSearchResultTimeAsCalendar(searchResultTimeModel.getHours(), searchResultTimeModel.getMinutes());
        ro.x finderItem = getModifySession().getFinderItem();
        int i = this.selectedPartySize;
        String str = this.reservationId;
        Calendar originalReservationDateTime = getOriginalReservationDateTime();
        String confirmationNumber = getModifySession().getDiningItem().getConfirmationNumber();
        String completionDeepLink = getModifySession().getCompletionDeepLink();
        ExplorerDiningProduct product2 = searchResultTimeModel.getProduct();
        String diningAsset = getModifySession().getDiningAsset();
        DiningItem diningItem = getModifySession().getDiningItem();
        CreateDineOrderModel createDineOrderModel = new CreateDineOrderModel(finderItem, null, i, calendarBuildSelectedSearchResultTimeAsCalendar, searchResultTimeModel, null, null, str, originalReservationDateTime, null, confirmationNumber, null, completionDeepLink, null, null, product2, new ExplorerDiningProduct(diningAsset, diningItem != null ? diningItem.getFacilityName() : null, p.a()), 27232, null);
        if (!searchResultTimeModel.getUnavailableAddOnIds().isEmpty() && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false)) {
            ModifyFlowAddOnsModel addOnsModel = getModifySession().getAddOnsModel();
            if (addOnsModel != null) {
                addOnsModel.setUnavailableAddOns(searchResultTimeModel.getUnavailableAddOnIds());
            }
            this.navigator.toNotSoFastScreen(createDineOrderModel);
            return;
        }
        int iUpdateUIWithCardLoader = updateUIWithCardLoader(true);
        sendAsStateLiveData(new ScreenAction.DisableScreen(CollectionsKt.listOf(new Integer[]{Integer.valueOf(iUpdateUIWithCardLoader - 1), Integer.valueOf(iUpdateUIWithCardLoader)})));
        this.createOrderRequestLiveData.setValue(createDineOrderModel);
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String name = getModifySession().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        DiningItem diningItem2 = getModifySession().getDiningItem();
        Date time = calendarBuildSelectedSearchResultTimeAsCalendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        dineAnalyticsHelper.trackActionModifyReservation(name, diningItem2, time, this.selectedPartySize);
    }

    public final void onSaveInstance(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putInt(KEY_SELECTED_PARTY_SIZE, this.selectedPartySize);
        bundle.putSerializable(KEY_SELECTED_DATE, getSelectedDate$dine_ui_release());
        bundle.putSerializable(KEY_SELECTED_TIME, getSelectedTime());
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener
    public /* bridge */ void onSelectionCleared() {
        super.onSelectionCleared();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.binder.StepperNumberPickerViewBinder.ClickListener
    public void onStepperMinusClicked(int value) {
        updatePartySizeAndTimer(value);
        trackUpdatePartySize();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.binder.StepperNumberPickerViewBinder.ClickListener
    public void onStepperPlusClicked(int value) {
        updatePartySizeAndTimer(value);
        trackUpdatePartySize();
    }

    @Override // com.disney.wdpro.dine.view.TimeSliderAdapter.OnTimeClickedListener
    public void onTimeClicked(@Nullable TimeSliderItem timeItem) {
        List<Triple<String, Integer, Currency>> listEmptyList;
        this.timerLiveData.setValue(TimerAction.Cancel.INSTANCE);
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String name = getModifySession().getFinderItem().getName();
        if (name == null) {
            name = getModifySession().getDiningItem().getFacilityName();
        }
        Intrinsics.checkNotNull(name);
        DiningItem diningItem = getModifySession().getDiningItem();
        ModifyFlowAddOnsModel addOnsModel = getModifySession().getAddOnsModel();
        if (addOnsModel == null || (listEmptyList = addOnsModel.toAnalyticsProductList(false)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        dineAnalyticsHelper.trackActionModifyTimeSelected(name, diningItem, listEmptyList);
        if (timeItem == null) {
            showErrorBannerServiceError$default(this, null, 1, null);
        } else {
            setSelectedTime(timeItem);
            fetchAvailability();
        }
    }

    public final void onTimerFinished() {
        retrieveCalendarDays();
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA.ActionListener
    public void onViewAvailableOptionsSelected(@NotNull SearchResultCardRecyclerModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final void setSelectedDate$dine_ui_release(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "<set-?>");
        this.selectedDate = calendar;
    }

    public final void setSelectedPartySize$dine_ui_release(int i) {
        this.selectedPartySize = i;
    }

    public final void setSelectedTime(@NotNull TimeSliderItem timeSliderItem) {
        Intrinsics.checkNotNullParameter(timeSliderItem, "<set-?>");
        this.selectedTime = timeSliderItem;
    }

    public final void startFlow() {
        String facilityId;
        String facilityName;
        if (this.state instanceof State.Starting) {
            DiningItem diningItem = getModifySession().getDiningItem();
            if (diningItem.getPartyMix() == null || diningItem.getStartDateTime() == null || (facilityId = diningItem.getFacilityId()) == null || facilityId.length() == 0 || (facilityName = diningItem.getFacilityName()) == null || facilityName.length() == 0) {
                showErrorBannerServiceError$default(this, null, 1, null);
                return;
            }
            this.selectedPartySize = diningItem.getPartyMix().getNumberOfGuests();
            Calendar calendarI = this.time.i();
            calendarI.setTime(diningItem.getStartDateTime());
            Intrinsics.checkNotNullExpressionValue(calendarI, "apply(...)");
            setSelectedDate$dine_ui_release(calendarI);
            Calendar calendarI2 = this.time.i();
            calendarI2.setTime(diningItem.getStartDateTime());
            TimeSliderItem timeSliderItem = new TimeSliderItem(new TimeIntervalDineTime(calendarI2));
            timeSliderItem.setSelected(true);
            setSelectedTime(timeSliderItem);
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            String name = getModifySession().getFinderItem().getName();
            if (name == null) {
                name = diningItem.getFacilityName();
            }
            Intrinsics.checkNotNull(name);
            dineAnalyticsHelper.trackStateModifyReservation(name, diningItem, getModifySession().getAddOnsModel() != null);
        }
        retrieveCalendarDays();
        this.dineAnalyticsHelper.trackModifyScreenLoadingTimeIfRequested();
    }

    public final void unaryPlus(@NotNull com.disney.wdpro.commons.adapter.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        this.models.add(gVar);
    }
}
